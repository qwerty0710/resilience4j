# Retry metrics investigation

Reviewed against commit `5124242c` (`Retry with jitter addition for retry configuration`).

This investigation describes the current source, including additive jitter support. Findings are derived from static control-flow inspection. No successful runtime verification was obtained during the investigation; no builds, tests, or application execution were used to prepare this document. The regression scenarios below are recommendations, not passing test results.

## Current recording and export mechanisms

[RetryImpl](resilience4j-retry/src/main/java/io/github/resilience4j/retry/internal/RetryImpl.java) owns five `LongAdder` counters. Its synchronous `ContextImpl` and asynchronous `AsyncContextImpl` update them independently. [Retry.Metrics](resilience4j-retry/src/main/java/io/github/resilience4j/retry/Retry.java) exposes the values through these methods:

| Method | Intended meaning |
| --- | --- |
| `getNumberOfSuccessfulCallsWithoutRetryAttempt()` | Successful invocation without retry |
| `getNumberOfSuccessfulCallsWithRetryAttempt()` | Successful invocation after retry |
| `getNumberOfFailedCallsWithoutRetryAttempt()` | Failed invocation without retry |
| `getNumberOfFailedCallsWithRetryAttempt()` | Failed invocation after retry attempts |
| `getNumberOfTotalCalls()` | Total calls; its distinction from invocations and attempts needs clarification |

The counters accumulate over the lifetime of a retry instance. They are not a sliding-window view of recent behavior. Keeping `LongAdder` is reasonable for aggregate concurrent updates, although reads of separate counters do not form an atomic snapshot.

The exporters currently expose only the four outcomes:

- [Micrometer's AbstractRetryMetrics](resilience4j-micrometer/src/main/java/io/github/resilience4j/micrometer/tagged/AbstractRetryMetrics.java) registers function counters under the default name `resilience4j.retry.calls`, with `name`, custom tags, and `kind`. The kinds are `successful_without_retry`, `successful_with_retry`, `failed_without_retry`, and `failed_with_retry`.
- [Dropwizard RetryMetrics](resilience4j-metrics/src/main/java/io/github/resilience4j/metrics/RetryMetrics.java) and [RetryMetricsPublisher](resilience4j-metrics/src/main/java/io/github/resilience4j/metrics/publisher/RetryMetricsPublisher.java) export the same four values as gauges.
- Neither adapter exports `getNumberOfTotalCalls()`.

Metrics and diagnostic logging are separate mechanisms. `RetryImpl.publishRetryEvent()` constructs and publishes events only when consumers are registered. The core does not automatically write a log entry for every retry. Events distinguish retry, success after retry, error, and ignored error; an initial success increments its counter without emitting a success event. Consequently, counting success events does not replace the outcome metrics.

## Accounting findings

All branches in this section are in `RetryImpl` unless a decorator is explicitly mentioned. Numerical examples assume one invocation and no concurrent activity.

### High: result exhaustion counts an extra execution

Both contexts increment `totalAttemptsCounter` when `onResult()` rejects a result. On the last permitted result, `onResult()` stops retrying and the caller invokes `onComplete()`, which increments the same counter again.

With `maxAttempts=3`, an always-rejected result, and `failAfterMaxAttempts=false`, three supplier executions therefore produce a total count of four. The terminal result has already been counted. This makes the value unsuitable as an accurate attempt count, independently of the ambiguous public method description.

### High: synchronous exhaustion can record two terminal failures

Synchronous decorators such as `Retry.decorateSupplier()` place the supplier call, result handling, and `context.onComplete()` inside the same `try` block. With `failAfterMaxAttempts=true`, `onComplete()` records a failure and throws `MaxRetriesExceededException`. The decorator catches that internal exception and passes it to `onRuntimeError()` as though the application had failed again.

Under the default exception predicate, this increments the total counter again and records another failure after retry. Three rejected results can therefore produce a total of five and two `failed_with_retry` outcomes for one invocation. A custom exception predicate can change the second outcome classification, but the internal terminal exception still re-enters application-error accounting.

The CompletionStage decorator handles an exception from `onComplete()` by completing its promise exceptionally, so this particular double-terminal path should not be generalized to that decorator.

### High: early termination can omit a terminal outcome

For an asynchronous exception, `handleOnError()` publishes an error and returns a negative interval when the interval function stops retrying before exhaustion. It does not increment a failed-outcome counter. `AsyncRetryBlock.onError()` then completes the promise exceptionally, leaving the invocation absent from the four exported outcomes.

For synchronous exception retries, a negative interval reaches the sleep function. With the default `Thread.sleep`, that fails and the original exception is rethrown without terminal-outcome accounting in that wait path. An interrupted wait after a retryable exception similarly restores interruption and throws the stored exception without recording a terminal failure.

Result-triggered negative intervals are also inconsistent: asynchronous `onResult()` publishes a retry event even for a negative interval, and CompletionStage handling proceeds to `onComplete()`. Normalize stop semantics and event classification before using retry/error event counts as authoritative telemetry.

### Medium: outcome labels do not consistently reflect executed retries

An exception excluded by the exception predicate always increments `failedWithoutRetryCounter`, even if earlier attempts were retried. For example, a retryable exception followed by an ignored exception is labeled `failed_without_retry` after two executions.

Conversely, a retryable exception with `maxAttempts=1` increments `failedAfterRetryCounter` even though no retry executed. The labels currently mix retry eligibility with actual retry history.

Result exhaustion is recorded as a failed outcome even when `failAfterMaxAttempts=false` returns the final result normally. This may be appropriate for a rejected business result, but documentation must distinguish policy failure from an exception observed by the caller.

## Observability gaps and recommended improvements

### Correct accounting before expanding exports

Separate the following concepts explicitly:

- An invocation: one logical decorated operation, including all retries.
- An attempt: one execution of the underlying operation, including the initial execution.
- A retry: an additional execution after the initial attempt.

Centralize terminal recording so each completed invocation contributes exactly one outcome. Count executions independently of result validation and terminal completion. Prevent internally generated exhaustion exceptions from re-entering application-error handling. Base the with/without-retry distinction on executed retry history, while retaining termination reason separately.

Expose clearly documented invocation and attempt counts after correcting their sources. Do not export the existing total getter as a new authoritative attempt metric without resolving its accounting and compatibility implications. Preserve existing metric names where possible and document corrections to their semantics. Cancellation and aborted execution need an explicit terminal policy rather than silently disappearing or being labeled success.

### Make backoff and jitter observable

[RetryConfig](resilience4j-retry/src/main/java/io/github/resilience4j/retry/RetryConfig.java) adds jitter to the interval policy's output, leaving negative stop values unchanged. [RetryOnRetryEvent](resilience4j-retry/src/main/java/io/github/resilience4j/retry/event/RetryOnRetryEvent.java) carries the resulting interval, so event consumers can already observe the final scheduled delay including jitter.

Current metrics expose no distribution of scheduled delays or overall invocation durations. Add a scheduled-delay histogram and an elapsed-invocation timer covering attempts and waits. Keep scheduled delay distinct from actual elapsed waiting: scheduler contention, interruption, and cancellation can make them differ. A retry event is emitted before sleeping or scheduling and does not prove the next attempt executed.

The [RetryEventDTOFactory](resilience4j-framework-common/src/main/java/io/github/resilience4j/common/retry/monitoring/endpoint/RetryEventDTOFactory.java) omits the wait interval when mapping a retry event to the [endpoint DTO](resilience4j-framework-common/src/main/java/io/github/resilience4j/common/retry/monitoring/endpoint/RetryEventDTO.java). Add an optional delay field with documented units to the DTO and its builder. Measuring base delay and added jitter separately would require capturing both values where the interval is calculated; they cannot be recovered reliably from the final event interval.

### Isolate reactive execution state

[Reactor RetryOperator](resilience4j-reactor/src/main/java/io/github/resilience4j/reactor/retry/RetryOperator.java) creates its mutable retry context when the operator is applied, outside subscription scope. Reusing that resulting publisher can share attempt history across subscriptions, affecting retry budgets and outcome classification. Create fresh state for each subscription while retaining the retry instance's aggregate counters.

[Kotlin Flow.retry](resilience4j-kotlin/src/main/kotlin/io/github/resilience4j/kotlin/retry/FlowRetry.kt) similarly creates its context outside collection scope. Apply the same isolation principle per collection. Verify repeated and concurrent executions before treating their metrics as independent invocation outcomes.

### Keep diagnostics useful and bounded

Use structured event consumers for retry name, attempt, trigger category, and scheduled delay. Result-predicate retries may have no throwable, so a null exception must not be interpreted as success. Keep request identifiers and exception messages in logs or traces rather than metric tags. Use bounded labels for aggregate outcomes and reasons.

## Suggested regression coverage and acceptance criteria

These scenarios should be implemented as follow-up validation; they were not executed for this investigation.

| Scenario | Acceptance criterion |
| --- | --- |
| Initial success | One invocation, one attempt, zero retries, one successful-without-retry outcome |
| Retryable exception followed by success | Two attempts, one retry, one successful-with-retry outcome |
| Three rejected results, `failAfterMaxAttempts=false` | Three attempts and one policy-failure outcome; returning the final result does not add an attempt |
| Three rejected results, `failAfterMaxAttempts=true` | Three attempts, one failure outcome, and one terminal error event; the internal exception adds no execution |
| Retryable exception with `maxAttempts=1` | One attempt, zero retries, one failed-without-retry outcome |
| Retryable exception followed by ignored exception | Two attempts, one retry, one failed-with-retry outcome with ignored-exception termination distinguishable |
| Negative interval before exhaustion | Consistent stop behavior and one terminal outcome; no retry event advertises a negative wait |
| Interrupted retry wait | Interruption remains observable and the documented abort/failure outcome is recorded once |
| Jitter enabled and disabled | Scheduled-delay observation matches the interval used for scheduling, without resampling jitter |
| Retry event endpoint mapping | Final scheduled delay survives DTO conversion with documented units |
| Repeated or concurrent subscriptions/collections | Each execution receives a fresh retry budget; aggregate outcomes count each invocation once |

Exercise equivalent synchronous and asynchronous paths where supported, and confirm that both exporters reflect corrected core counters. Compare aggregate totals after operations finish; independent `LongAdder` reads during concurrent execution are not an atomic invariant check.

Recommended order: correct terminal and attempt accounting, isolate reactive state, preserve delay in endpoint events, then add attempt and timing telemetry. This keeps additional observability grounded in consistent retry behavior.
