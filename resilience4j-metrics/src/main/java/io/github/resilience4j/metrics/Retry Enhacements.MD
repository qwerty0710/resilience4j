# Codex conversation

## User

This is a repository for a request resiliance SDK which can be used with any framework. I want you you to analayze the given repository where the retry mechasim is configued.

## Assistant

I’ll trace how retry settings are defined and applied, then point you to the relevant files and explain the execution flow.

## Activity

    $ Get-Location; rg --files -g AGENTS.md -g '*Retry*' -g '*retry*' -g '*gradle*' -g 'pom.xml' -g 'README*'

    settings.gradle
    gradlew
    gradle.properties
    resilience4j-vavr\src\test\java\io\github\resilience4j\retry\VavrRetryTest.java
    resilience4j-vavr\src\test\java\io\github\resilience4j\retry\SupplierVavrRetryTest.java
    gradle\wrapper\gradle-wrapper.properties
    gradle\wrapper\gradle-wrapper.jar
    build.gradle
    resilience4j-circularbuffer\build.gradle
    resilience4j-retry\src\test\java\io\github\resilience4j\retry\RetryRegistryTest.java
    resilience4j-retry\src\test\java\io\github\resilience4j\retry\RetryEventPublisherTest.java
    resilience4j-retry\src\test\java\io\github\resilience4j\retry\RetryConfigBuilderTest.java
    resilience4j-retry\src\test\java\io\github\resilience4j\retry\internal\SupplierRetryTest.java
    resilience4j-retry\src\test\java\io\github\resilience4j\retry\internal\RunnableRetryTest.java
    resilience4j-retry\src\test\java\io\github\resilience4j\retry\internal\RetryThreadModeTest.java
    resilience4j-retry\src\test\java\io\github\resilience4j\retry\internal\InMemoryRetryRegistryTest.java
    resilience4j-retry\src\test\java\io\github\resilience4j\retry\internal\ConsumerRetryTest.java
    resilience4j-retry\src\test\java\io\github\resilience4j\retry\internal\CompletionStageRetryTest.java
    resilience4j-retry\src\test\java\io\github\resilience4j\retry\event\RetryEventTest.java
    resilience4j-retry\src\main\java\io\github\resilience4j\retry\RetryRegistry.java
    resilience4j-retry\src\main\java\io\github\resilience4j\retry\RetryConfig.java
    resilience4j-retry\src\main\java\io\github\resilience4j\retry\Retry.java
    resilience4j-vavr\src\main\java\io\github\resilience4j\retry\VavrRetry.java
    resilience4j-retry\src\main\java\io\github\resilience4j\retry\internal\RetryImpl.java
    resilience4j-retry\src\main\java\io\github\resilience4j\retry\internal\InMemoryRetryRegistry.java
    resilience4j-retry\src\main\java\io\github\resilience4j\retry\event\RetryOnSuccessEvent.java
    resilience4j-retry\src\main\java\io\github\resilience4j\retry\event\RetryOnRetryEvent.java
    resilience4j-retry\src\main\java\io\github\resilience4j\retry\event\RetryOnIgnoredErrorEvent.java
    resilience4j-retry\src\main\java\io\github\resilience4j\retry\event\RetryOnErrorEvent.java
    resilience4j-retry\src\main\java\io\github\resilience4j\retry\event\RetryEvent.java
    resilience4j-retry\src\main\java\io\github\resilience4j\retry\event\AbstractRetryEvent.java
    resilience4j-retry\build.gradle
    resilience4j-feign\src\test\java\io\github\resilience4j\feign\Resilience4jFeignRetryTest.java
    resilience4j-spring6\src\test\java\io\github\resilience4j\spring6\RetryDummyService.java
    resilience4j-vavr\build.gradle
    resilience4j-consumer\build.gradle
    resilience4j-feign\build.gradle
    resilience4j-cache\build.gradle
    resilience4j-micrometer\src\test\java\io\github\resilience4j\micrometer\tagged\TaggedRetryMetricsTest.java
    resilience4j-micrometer\src\test\java\io\github\resilience4j\micrometer\tagged\TaggedRetryMetricsPublisherTest.java
    resilience4j-reactor\src\test\java\io\github\resilience4j\reactor\retry\RetryOperatorTest.java
    resilience4j-feign\README.adoc
    resilience4j-spring6\src\test\java\io\github\resilience4j\spring6\retry\configure\RxJava3RetryAspectExtTest.java
    resilience4j-spring6\src\test\java\io\github\resilience4j\spring6\retry\configure\RxJava2RetryAspectExtTest.java
    resilience4j-spring6\src\test\java\io\github\resilience4j\spring6\retry\configure\RetryRecoveryTest.java
    resilience4j-spring6\src\test\java\io\github\resilience4j\spring6\retry\configure\RetryInitializationInAspectTest.java
    resilience4j-spring6\src\test\java\io\github\resilience4j\spring6\retry\configure\RetryConfigurationTest.java
    resilience4j-spring6\src\test\java\io\github\resilience4j\spring6\retry\configure\RetryConfigurationSpringTest.java
    resilience4j-spring6\src\test\java\io\github\resilience4j\spring6\retry\configure\RetryAspectSpelResolverTest.java
    resilience4j-spring6\src\test\java\io\github\resilience4j\spring6\retry\configure\ReactorRetryAspectExtTest.java
    resilience4j-bulkhead\build.gradle
    resilience4j-bom\README.adoc
    resilience4j-bom\build.gradle
    resilience4j-circuitbreaker\build.gradle
    resilience4j-commons-configuration\src\test\java\io\github\resilience4j\commons\configuration\retry\configure\CommonsConfigurationRetryRegistryTest.java
    resilience4j-commons-configuration\src\test\java\io\github\resilience4j\commons\configuration\retry\configure\CommonsConfigurationRetryConfigurationTest.java
    resilience4j-timelimiter\build.gradle
    README.adoc
    publishing.gradle
    gradlew.bat
    resilience4j-micrometer\src\main\java\io\github\resilience4j\micrometer\tagged\TaggedRetryMetricsPublisher.java
    resilience4j-micrometer\src\main\java\io\github\resilience4j\micrometer\tagged\TaggedRetryMetrics.java
    resilience4j-micrometer\src\main\java\io\github\resilience4j\micrometer\tagged\RetryMetricNames.java
    resilience4j-micrometer\src\main\java\io\github\resilience4j\micrometer\tagged\AbstractRetryMetrics.java
    resilience4j-reactor\src\main\java\io\github\resilience4j\reactor\retry\RetryOperator.java
    resilience4j-kotlin\build.gradle
    resilience4j-test\build.gradle
    resilience4j-all\build.gradle
    resilience4j-micrometer\README.adoc
    resilience4j-micrometer\build.gradle
    resilience4j-commons-configuration\src\main\java\io\github\resilience4j\commons\configuration\retry\configure\CommonsConfigurationRetryRegistry.java
    resilience4j-commons-configuration\src\main\java\io\github\resilience4j\commons\configuration\retry\configure\CommonsConfigurationRetryConfiguration.java
    resilience4j-commons-configuration\build.gradle
    resilience4j-annotations\build.gradle
    resilience4j-reactor\build.gradle
    resilience4j-kotlin\src\test\kotlin\io\github\resilience4j\kotlin\retry\RetryTest.kt
    resilience4j-kotlin\src\test\kotlin\io\github\resilience4j\kotlin\retry\FlowRetryTest.kt
    resilience4j-kotlin\src\test\kotlin\io\github\resilience4j\kotlin\retry\CoroutineRetryTest.kt
    resilience4j-spring6\src\main\java\io\github\resilience4j\spring6\retry\configure\RxJava3RetryAspectExt.java
    resilience4j-spring6\src\main\java\io\github\resilience4j\spring6\retry\configure\RxJava2RetryAspectExt.java
    resilience4j-spring6\src\main\java\io\github\resilience4j\spring6\retry\configure\RetryConfigurationProperties.java
    resilience4j-spring6\src\main\java\io\github\resilience4j\spring6\retry\configure\RetryConfiguration.java
    resilience4j-spring6\src\main\java\io\github\resilience4j\spring6\retry\configure\RetryAspectExt.java
    resilience4j-spring6\src\main\java\io\github\resilience4j\spring6\retry\configure\RetryAspect.java
    resilience4j-spring6\src\main\java\io\github\resilience4j\spring6\retry\configure\ReactorRetryAspectExt.java
    resilience4j-annotations\src\main\java\io\github\resilience4j\retry\annotation\Retry.java
    resilience4j-hedge\build.gradle
    resilience4j-metrics\README.adoc
    resilience4j-metrics\build.gradle
    resilience4j-framework-common\build.gradle
    resilience4j-core\build.gradle
    resilience4j-kotlin\src\main\kotlin\io\github\resilience4j\kotlin\retry\RetryRegistry.kt
    resilience4j-kotlin\src\main\kotlin\io\github\resilience4j\kotlin\retry\RetryConfig.kt
    resilience4j-kotlin\src\main\kotlin\io\github\resilience4j\kotlin\retry\Retry.kt
    resilience4j-kotlin\src\main\kotlin\io\github\resilience4j\kotlin\retry\FlowRetry.kt
    resilience4j-ratelimiter\build.gradle
    resilience4j-metrics\src\test\java\io\github\resilience4j\metrics\RetryMetricsTest.java
    resilience4j-micronaut-annotation\build.gradle
    resilience4j-metrics\src\test\java\io\github\resilience4j\metrics\AbstractRetryMetricsTest.java
    resilience4j-metrics\src\test\java\io\github\resilience4j\metrics\publisher\RetryMetricsPublisherTest.java
    resilience4j-metrics\src\main\java\io\github\resilience4j\metrics\RetryMetrics.java
    resilience4j-micronaut\build.gradle
    resilience4j-spring-boot4\build.gradle
    resilience4j-spring-boot4\README.adoc
    resilience4j-spring6\build.gradle
    resilience4j-metrics\src\main\java\io\github\resilience4j\metrics\publisher\RetryMetricsPublisher.java
    resilience4j-spring6\README.adoc
    resilience4j-rxjava3\build.gradle
    resilience4j-micronaut-annotation\src\main\java\io\github\resilience4j\micronaut\processor\RetryAnnotationRemapper.java
    resilience4j-spring-boot3\build.gradle
    resilience4j-spring-boot3\README.adoc
    resilience4j-rxjava2\src\test\java\io\github\resilience4j\retry\transformer\RetryTransformerTest.java
    resilience4j-rxjava3\src\test\java\io\github\resilience4j\rxjava3\retry\transformer\RetryTransformerTest.java
    resilience4j-framework-common\src\test\java\io\github\resilience4j\retry\monitoring\endpoint\RetryEventDTOFactoryTest.java
    resilience4j-rxjava3\src\main\java\io\github\resilience4j\rxjava3\retry\transformer\RetryTransformer.java
    resilience4j-micronaut\src\test\groovy\io\github\resilience4j\micronaut\retry\RetryRegistrySpec.groovy
    resilience4j-micronaut\src\test\groovy\io\github\resilience4j\micronaut\retry\RetryRecoverySpec.groovy
    resilience4j-micronaut\src\test\groovy\io\github\resilience4j\micronaut\retry\RetryNonRecoverySpec.groovy
    resilience4j-micronaut\src\test\groovy\io\github\resilience4j\micronaut\retry\RetryInitializationViaInterceptorSpec.groovy
    resilience4j-framework-common\src\main\java\io\github\resilience4j\common\retry\monitoring\endpoint\RetryEventsEndpointResponse.java
    resilience4j-framework-common\src\main\java\io\github\resilience4j\common\retry\monitoring\endpoint\RetryEventDTOFactory.java
    resilience4j-framework-common\src\main\java\io\github\resilience4j\common\retry\monitoring\endpoint\RetryEventDTOBuilder.java
    resilience4j-framework-common\src\main\java\io\github\resilience4j\common\retry\monitoring\endpoint\RetryEventDTO.java
    resilience4j-framework-common\src\main\java\io\github\resilience4j\common\retry\monitoring\endpoint\RetryEndpointResponse.java
    resilience4j-framework-common\src\main\java\io\github\resilience4j\common\retry\configuration\RetryConfigCustomizer.java
    resilience4j-framework-common\src\main\java\io\github\resilience4j\common\retry\configuration\CommonRetryConfigurationProperties.java
    resilience4j-framework-common\src\test\java\io\github\resilience4j\common\utils\ConsumeResultBeforeRetryAttempt.java
    resilience4j-spring-boot3\src\test\java\io\github\resilience4j\springboot3\service\test\retry\RetryDummyServiceImpl.java
    resilience4j-spring-boot3\src\test\java\io\github\resilience4j\springboot3\service\test\retry\RetryDummyService.java
    resilience4j-spring-boot3\src\test\java\io\github\resilience4j\springboot3\service\test\retry\RetryDummyFeignClient.java
    resilience4j-spring-boot3\src\test\java\io\github\resilience4j\springboot3\service\test\retry\ReactiveRetryDummyServiceImpl.java
    resilience4j-spring-boot3\src\test\java\io\github\resilience4j\springboot3\service\test\retry\ReactiveRetryDummyService.java
    resilience4j-spring-boot3\src\test\java\io\github\resilience4j\springboot3\retry\RetryAutoConfigurationTest.java
    resilience4j-spring-boot3\src\test\java\io\github\resilience4j\springboot3\retry\RetryAutoConfigurationRxJavaTest.java
    resilience4j-spring-boot3\src\test\java\io\github\resilience4j\springboot3\retry\RetryAutoConfigurationReactorTest.java
    resilience4j-spring-boot3\src\test\java\io\github\resilience4j\springboot3\retry\RetryAutoConfigurationAsyncTest.java
    resilience4j-spring-boot4\src\test\java\io\github\resilience4j\springboot\service\test\retry\RetryDummyServiceImpl.java
    resilience4j-spring-boot4\src\test\java\io\github\resilience4j\springboot\service\test\retry\RetryDummyService.java
    resilience4j-spring-boot4\src\test\java\io\github\resilience4j\springboot\service\test\retry\RetryDummyFeignClient.java
    resilience4j-spring-boot4\src\test\java\io\github\resilience4j\springboot\service\test\retry\ReactiveRetryDummyServiceImpl.java
    resilience4j-spring-boot4\src\test\java\io\github\resilience4j\springboot\service\test\retry\ReactiveRetryDummyService.java
    resilience4j-spring-boot3\src\test\java\io\github\resilience4j\springboot3\retry\autoconfigure\RetryConfigurationOnMissingBeanTest.java
    resilience4j-spring-boot3\src\test\java\io\github\resilience4j\springboot3\retry\autoconfigure\RetryAutoConfigurationCustomizerTest.java
    resilience4j-rxjava2\src\main\java\io\github\resilience4j\retry\transformer\RetryTransformer.java
    resilience4j-framework-common\src\test\java\io\github\resilience4j\common\retry\configuration\RetryConfigurationPropertiesTest.java
    resilience4j-framework-common\src\test\java\io\github\resilience4j\common\retry\configuration\CommonRetryConfigurationPropertiesTest.java
    resilience4j-spring-boot4\src\main\java\io\github\resilience4j\springboot\retry\monitoring\endpoint\RetryEventsEndpoint.java
    resilience4j-spring-boot4\src\test\java\io\github\resilience4j\springboot\retry\RetryAutoConfigurationTest.java
    resilience4j-spring-boot4\src\test\java\io\github\resilience4j\springboot\retry\RetryAutoConfigurationRxJavaTest.java
    resilience4j-spring-boot4\src\main\java\io\github\resilience4j\springboot\retry\monitoring\endpoint\RetryEndpoint.java
    resilience4j-spring-boot4\src\test\java\io\github\resilience4j\springboot\retry\RetryAutoConfigurationReactorTest.java
    resilience4j-spring-boot4\src\test\java\io\github\resilience4j\springboot\retry\RetryAutoConfigurationAsyncTest.java
    resilience4j-spring-boot3\src\main\java\io\github\resilience4j\springboot3\retry\monitoring\endpoint\RetryEventsEndpoint.java
    resilience4j-spring-boot3\src\main\java\io\github\resilience4j\springboot3\retry\monitoring\endpoint\RetryEndpoint.java
    resilience4j-micronaut\src\main\java\io\github\resilience4j\micronaut\annotation\Retry.java
    resilience4j-spring-boot4\src\test\java\io\github\resilience4j\springboot\retry\autoconfigure\RetryConfigurationOnMissingBeanTest.java
    resilience4j-spring-boot4\src\test\java\io\github\resilience4j\springboot\retry\autoconfigure\RetryAutoConfigurationCustomizerTest.java
    resilience4j-spring-boot3\src\main\java\io\github\resilience4j\springboot3\retry\autoconfigure\RetryProperties.java
    resilience4j-spring-boot3\src\main\java\io\github\resilience4j\springboot3\retry\autoconfigure\RetryMetricsAutoConfiguration.java
    resilience4j-spring-boot3\src\main\java\io\github\resilience4j\springboot3\retry\autoconfigure\RetryConfigurationOnMissingBean.java
    resilience4j-spring-boot3\src\main\java\io\github\resilience4j\springboot3\retry\autoconfigure\RetryAutoConfiguration.java
    resilience4j-spring-boot3\src\main\java\io\github\resilience4j\springboot3\retry\autoconfigure\AbstractRetryConfigurationOnMissingBean.java
    resilience4j-rxjava2\build.gradle
    resilience4j-micronaut\src\main\java\io\github\resilience4j\micronaut\retry\RetryRegistryFactory.java
    resilience4j-micronaut\src\main\java\io\github\resilience4j\micronaut\retry\RetryQualifier.java
    resilience4j-micronaut\src\main\java\io\github\resilience4j\micronaut\retry\RetryProperties.java
    resilience4j-micronaut\src\main\java\io\github\resilience4j\micronaut\retry\RetryInterceptor.java
    resilience4j-spring-boot4\src\main\java\io\github\resilience4j\springboot\retry\autoconfigure\RetryRefreshScopedRegistryAutoConfiguration.java
    resilience4j-spring-boot4\src\main\java\io\github\resilience4j\springboot\retry\autoconfigure\RetryProperties.java
    resilience4j-spring-boot4\src\main\java\io\github\resilience4j\springboot\retry\autoconfigure\RetryMetricsAutoConfiguration.java
    resilience4j-spring-boot4\src\main\java\io\github\resilience4j\springboot\retry\autoconfigure\RetryAutoConfiguration.java
    Path
    ----
    C:\Users\Adithya\OneDrive\Desktop\test\resilience4j

    ✓ • 1.18s

## Activity

    $ Get-Content resilience4j-retry/src/main/java/io/github/resilience4j/retry/RetryConfig.java; Get-Content resilience4j-retry/src/main/java/io/github/resilience4j/retry/internal/RetryImpl.java
    /*
     *
     *  Copyright 2016 Robert Winkler
     *
     *  Licensed under the Apache License, Version 2.0 (the "License");
     *  you may not use this file except in compliance with the License.
     *  You may obtain a copy of the License at
     *
     *         http://www.apache.org/licenses/LICENSE-2.0
     *
     *  Unless required by applicable law or agreed to in writing, software
     *  distributed under the License is distributed on an "AS IS" BASIS,
     *  WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
     *  See the License for the specific language governing permissions and
     *  limitations under the License.
     *
     *
     */
    package io.github.resilience4j.retry;


    import io.github.resilience4j.core.IntervalBiFunction;
    import io.github.resilience4j.core.IntervalFunction;
    import io.github.resilience4j.core.lang.Nullable;
    import io.github.resilience4j.core.predicate.PredicateCreator;

    import java.io.Serializable;
    import java.time.Duration;
    import java.util.Arrays;
    import java.util.Optional;
    import java.util.function.BiConsumer;
    import java.util.function.Function;
    import java.util.function.Predicate;

    public class RetryConfig implements Serializable {

        private static final long serialVersionUID = 3522903275067138911L;

        public static final long DEFAULT_WAIT_DURATION = 500;
        public static final int DEFAULT_MAX_ATTEMPTS = 3;
        private static final IntervalFunction DEFAULT_INTERVAL_FUNCTION = numOfAttempts -> DEFAULT_WAIT_DURATION;
        private static final IntervalBiFunction DEFAULT_INTERVAL_BI_FUNCTION = IntervalBiFunction.ofIntervalFunction(DEFAULT_INTERVAL_FUNCTION);
        private static final Predicate<Throwable> DEFAULT_RECORD_FAILURE_PREDICATE = throwable -> true;


        @SuppressWarnings("unchecked")
        private Class<? extends Throwable>[] retryExceptions = new Class[0];
        @SuppressWarnings("unchecked")
        private Class<? extends Throwable>[] ignoreExceptions = new Class[0];

        @Nullable
        private transient Predicate<Throwable> retryOnExceptionPredicate;

        @Nullable
        private transient Predicate retryOnResultPredicate;

        @Nullable
        private BiConsumer consumeResultBeforeRetryAttempt;

        private int maxAttempts = DEFAULT_MAX_ATTEMPTS;
        private boolean failAfterMaxAttempts = false;
        private boolean writableStackTraceEnabled = true;

        @Nullable
        private transient IntervalFunction intervalFunction;

        private transient IntervalBiFunction intervalBiFunction = DEFAULT_INTERVAL_BI_FUNCTION;

        // The final exception predicate
        private transient Predicate<Throwable> exceptionPredicate;

        private RetryConfig() {
        }

        /**
         * Returns a builder to create a custom RetryConfig.
         *
         * @param <T> The type being built.
         * @return a {@link Builder}
         */
        public static <T> Builder<T> custom() {
            return new Builder<>();
        }

        public static <T> Builder<T> from(RetryConfig baseConfig) {
            return new Builder<>(baseConfig);
        }

        /**
         * Creates a default Retry configuration.
         *
         * @return a default Retry configuration.
         */
        public static RetryConfig ofDefaults() {
            return new Builder().build();
        }

        /**
         * @return the maximum allowed attempts to make.
         */
        public int getMaxAttempts() {
            return maxAttempts;
        }

        /**
         * @return if exception should be thrown after max attempts are made with no satisfactory result
         */
        public boolean isFailAfterMaxAttempts() {
            return failAfterMaxAttempts;
        }

        /**
         * @return if any thrown {@link MaxRetriesExceededException} should contain a stacktrace
         */
        public boolean isWritableStackTraceEnabled() {
            return writableStackTraceEnabled;
        }

        /**
         * Use {@link RetryConfig#intervalBiFunction} instead, this method is kept for backwards compatibility
         */
        @Nullable
        @Deprecated
        public Function<Integer, Long> getIntervalFunction() {
            return intervalFunction;
        }

        /**
         * Return the IntervalBiFunction which calculates wait interval based on result or exception
         *
         * @param <T> The type of result.
         * @return the interval bi function
         */
        @SuppressWarnings("unchecked")
        public <T> IntervalBiFunction<T> getIntervalBiFunction() {
            return intervalBiFunction;
        }

        public Predicate<Throwable> getExceptionPredicate() {
            return exceptionPredicate;
        }

        /**
         * Return the Predicate which evaluates if a result should be retried. The Predicate must
         * return true if the result should be retried, otherwise it must return false.
         *
         * @param <T> The type of result.
         * @return the result predicate
         */
        @SuppressWarnings("unchecked")
        @Nullable
        public <T> Predicate<T> getResultPredicate() {
            return retryOnResultPredicate;
        }

        /**
         * Return the BiConsumer which performs post actions if the result should be retried.
         *
         * @param <T> The type of result.
         * @return the onFailureBiConsumer
         */
        public <T> BiConsumer<Integer, T> getConsumeResultBeforeRetryAttempt(){
            return consumeResultBeforeRetryAttempt;
        }

        @Override
        public String toString() {
            return "RetryConfig{" +
                "maxAttempts=" + maxAttempts +
                ", failAfterMaxAttempts=" + failAfterMaxAttempts +
                ", writableStackTraceEnabled=" + writableStackTraceEnabled +
                ", intervalFunction=" + intervalFunction +
                ", retryOnExceptionPredicate=" + retryOnExceptionPredicate +
                ", retryOnResultPredicate=" + retryOnResultPredicate +
                ", intervalBiFunction=" + intervalBiFunction +
                ", consumeResultBeforeRetryAttempt=" + consumeResultBeforeRetryAttempt +
                ", retryExceptions=" + Arrays.toString(retryExceptions) +
                ", ignoreExceptions=" + Arrays.toString(ignoreExceptions) +
                "}";
        }

        public static class Builder<T> {

            private int maxAttempts = DEFAULT_MAX_ATTEMPTS;
            private boolean failAfterMaxAttempts = false;
            private boolean writableStackTraceEnabled = true;

            @Nullable
            private IntervalFunction intervalFunction;

            @Nullable
            private Predicate<Throwable> retryOnExceptionPredicate;
            @Nullable
            private Predicate<T> retryOnResultPredicate;

            @Nullable
            private IntervalBiFunction<T> intervalBiFunction;

            @Nullable
            BiConsumer<Integer, T> consumeResultBeforeRetryAttempt;

            @SuppressWarnings("unchecked")
            private Class<? extends Throwable>[] retryExceptions = new Class[0];
            @SuppressWarnings("unchecked")
            private Class<? extends Throwable>[] ignoreExceptions = new Class[0];

            public Builder() {
            }

            @SuppressWarnings("unchecked")
            public Builder(RetryConfig baseConfig) {
                this.maxAttempts = baseConfig.maxAttempts;
                this.retryOnExceptionPredicate = baseConfig.retryOnExceptionPredicate;
                this.retryOnResultPredicate = baseConfig.retryOnResultPredicate;
                this.consumeResultBeforeRetryAttempt = baseConfig.consumeResultBeforeRetryAttempt;
                this.failAfterMaxAttempts = baseConfig.failAfterMaxAttempts;
                this.writableStackTraceEnabled = baseConfig.writableStackTraceEnabled;
                this.retryExceptions = baseConfig.retryExceptions;
                this.ignoreExceptions = baseConfig.ignoreExceptions;
                if (baseConfig.intervalFunction != null) {
                    this.intervalFunction = baseConfig.intervalFunction;
                } else {
                    this.intervalBiFunction = baseConfig.intervalBiFunction;
                }
            }

            public Builder<T> maxAttempts(int maxAttempts) {
                if (maxAttempts < 1) {
                    throw new IllegalArgumentException(
                        "maxAttempts must be greater than or equal to 1");
                }
                this.maxAttempts = maxAttempts;
                return this;
            }

            public Builder<T> waitDuration(Duration waitDuration) {
                if (waitDuration.toMillis() >= 0) {
                    this.intervalBiFunction((attempt, either) -> waitDuration.toMillis());
                } else {
                    throw new IllegalArgumentException(
                        "waitDuration must be a positive value");
                }
                return this;
            }

            /**
             * Configures a Predicate which evaluates if an result should be retried. The Predicate must
             * return true if the result should be retried, otherwise it must return false.
             *
             * @param predicate the Predicate which evaluates if an result should be retried or not.
             * @return the RetryConfig.Builder
             */
            public Builder<T> retryOnResult(Predicate<T> predicate) {
                this.retryOnResultPredicate = predicate;
                return this;
            }

            /**
             * Configure a BiConsumer which performs post actions if a result should be retried.
             *
             * @param consumeResultBeforeRetryAttempt the BiConsumer which performs post actions if a result should be retried.
             * @return the RetryConfig.Builder
             */
            public Builder<T> consumeResultBeforeRetryAttempt(BiConsumer<Integer, T> consumeResultBeforeRetryAttempt){
                this.consumeResultBeforeRetryAttempt = consumeResultBeforeRetryAttempt;
                return this;
            }

            /**
             * Configures the Retry to throw a {@link MaxRetriesExceeded} exception once {@link #maxAttempts} has been reached,
             * and the result is still not satisfactory (according to {@link #retryOnResultPredicate})
             *
             * @param bool a boolean flag to enable or disable throwing. (Default is {@code false}
             * @return the RetryConfig.Builder
             */
            public Builder<T> failAfterMaxAttempts(boolean bool) {
                this.failAfterMaxAttempts = bool;
                return this;
            }

            /**
             * Enables writable stack traces. When set to false, {@link Exception#getStackTrace()}
             * returns a zero length array. This may be used to reduce log spam when the Retry
             * has exceeded the maximum nbr of attempts, and flag {@link #failAfterMaxAttempts} has been enabled.
             * The thrown {@link MaxRetriesExceededException} will then have no stacktrace.
             *
             * @param bool the flag to enable writable stack traces.
             * @return the RetryConfig.Builder
             */
            public Builder<T> writableStackTraceEnabled(boolean bool) {
                this.writableStackTraceEnabled = bool;
                return this;
            }

            /**
             * Set a function to modify the waiting interval after a failure. By default the interval
             * stays the same.
             *
             * @param f Function to modify the interval after a failure
             * @return the RetryConfig.Builder
             */
            public Builder<T> intervalFunction(IntervalFunction f) {
                this.intervalFunction = f;
                this.intervalBiFunction = null;
                return this;
            }

            /**
             * Set a function to modify the waiting interval after a failure based on attempt number and result or exception.
             *
             * @param f Function to modify the interval after a failure
             * @return the RetryConfig.Builder
             */
            public Builder<T> intervalBiFunction(IntervalBiFunction<T> f) {
                this.intervalBiFunction = f;
                this.intervalFunction = null;
                return this;
            }

            /**
             * Configures a Predicate which evaluates if an exception should be retried. The Predicate
             * must return true if the exception should be retried, otherwise it must return false.
             *
             * @param predicate the Predicate which evaluates if an exception should be retried or not.
             * @return the RetryConfig.Builder
             */
            public Builder<T> retryOnException(Predicate<Throwable> predicate) {
                this.retryOnExceptionPredicate = predicate;
                return this;
            }

            /**
             * Configures a list of error classes that are recorded as a failure and thus are retried.
             * Any exception matching or inheriting from one of the list will be retried, unless ignored
             * via
             *
             * @param errorClasses the error classes that are retried
             * @return the RetryConfig.Builder
             * @see #ignoreExceptions(Class[]) ). Ignoring an exception has priority over retrying an
             * exception.
             * <p>
             * Example: retryOnExceptions(Throwable.class) and ignoreExceptions(RuntimeException.class)
             * would retry all Errors and checked Exceptions, and ignore unchecked
             * <p>
             * For a more sophisticated exception management use the
             * @see #retryOnException(Predicate) method
             */
            @SuppressWarnings("unchecked")
            @SafeVarargs
            public final Builder<T> retryExceptions(
                @Nullable Class<? extends Throwable>... errorClasses) {
                this.retryExceptions = errorClasses != null ? errorClasses : new Class[0];
                return this;
            }

            /**
             * Configures a list of error classes that are ignored and thus are not retried. Any
             * exception matching or inheriting from one of the list will not be retried, even if marked
             * via
             *
             * @param errorClasses the error classes that are retried
             * @return the RetryConfig.Builder
             * @see #retryExceptions(Class[]) . Ignoring an exception has priority over retrying an
             * exception.
             * <p>
             * Example: ignoreExceptions(Throwable.class) and retryOnExceptions(Exception.class) would
             * capture nothing
             * <p>
             * Example: ignoreExceptions(Exception.class) and retryOnExceptions(Throwable.class) would
             * capture Errors
             * <p>
             * For a more sophisticated exception management use the
             * @see #retryOnException(Predicate) method
             */
            @SuppressWarnings("unchecked")
            @SafeVarargs
            public final Builder<T> ignoreExceptions(
                @Nullable Class<? extends Throwable>... errorClasses) {
                this.ignoreExceptions = errorClasses != null ? errorClasses : new Class[0];
                return this;
            }

            public RetryConfig build() {
                if (intervalFunction != null && intervalBiFunction != null) {
                    throw new IllegalStateException("The intervalFunction was configured twice which could result in an" +
                        " undesired state. Please use either intervalFunction or intervalBiFunction.");
                }
                RetryConfig config = new RetryConfig();
                config.maxAttempts = maxAttempts;
                config.failAfterMaxAttempts = failAfterMaxAttempts;
                config.writableStackTraceEnabled = writableStackTraceEnabled;
                config.retryOnExceptionPredicate = retryOnExceptionPredicate;
                config.retryOnResultPredicate = retryOnResultPredicate;
                config.consumeResultBeforeRetryAttempt = consumeResultBeforeRetryAttempt;
                config.retryExceptions = retryExceptions;
                config.ignoreExceptions = ignoreExceptions;
                config.exceptionPredicate = createExceptionPredicate();
                config.intervalFunction = createIntervalFunction();
                config.intervalBiFunction = Optional.ofNullable(intervalBiFunction)
                    .orElse(IntervalBiFunction.ofIntervalFunction(config.intervalFunction));
                return config;
            }

            @Nullable
            private IntervalFunction createIntervalFunction() {
                if (intervalFunction == null && intervalBiFunction == null) {
                    return IntervalFunction.ofDefaults();
                }
                return intervalFunction;
            }

            private Predicate<Throwable> createExceptionPredicate() {
                return createRetryOnExceptionPredicate()
                    .and(PredicateCreator.createNegatedExceptionsPredicate(ignoreExceptions)
                        .orElse(DEFAULT_RECORD_FAILURE_PREDICATE));
            }

            private Predicate<Throwable> createRetryOnExceptionPredicate() {
                return PredicateCreator.createExceptionsPredicate(retryOnExceptionPredicate, retryExceptions)
                    .orElse(DEFAULT_RECORD_FAILURE_PREDICATE);
            }
        }
    }
    /*
     *
     *  Copyright 2016 Robert Winkler
     *
     *  Licensed under the Apache License, Version 2.0 (the "License");
     *  you may not use this file except in compliance with the License.
     *  You may obtain a copy of the License at
     *
     *         http://www.apache.org/licenses/LICENSE-2.0
     *
     *  Unless required by applicable law or agreed to in writing, software
     *  distributed under the License is distributed on an "AS IS" BASIS,
     *  WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
     *  See the License for the specific language governing permissions and
     *  limitations under the License.
     *
     *
     */
    package io.github.resilience4j.retry.internal;

    import io.github.resilience4j.core.EventConsumer;
    import io.github.resilience4j.core.EventProcessor;
    import io.github.resilience4j.core.IntervalBiFunction;
    import io.github.resilience4j.core.functions.CheckedConsumer;
    import io.github.resilience4j.core.functions.Either;
    import io.github.resilience4j.core.lang.Nullable;
    import io.github.resilience4j.retry.MaxRetriesExceeded;
    import io.github.resilience4j.retry.MaxRetriesExceededException;
    import io.github.resilience4j.retry.Retry;
    import io.github.resilience4j.retry.RetryConfig;
    import io.github.resilience4j.retry.event.*;

    import java.util.Collections;
    import java.util.Map;
    import java.util.Optional;
    import java.util.concurrent.CancellationException;
    import java.util.concurrent.CompletionException;
    import java.util.concurrent.ExecutionException;
    import java.util.concurrent.atomic.AtomicInteger;
    import java.util.concurrent.atomic.AtomicReference;
    import java.util.concurrent.atomic.LongAdder;
    import java.util.function.BiConsumer;
    import java.util.function.Predicate;
    import java.util.function.Supplier;

    public class RetryImpl<T> implements Retry {


        /*package*/ static CheckedConsumer<Long> sleepFunction = Thread::sleep;
        private final Metrics metrics;
        private final RetryEventProcessor eventProcessor;
        @Nullable
        private final Predicate<T> resultPredicate;

        @Nullable
        private final BiConsumer<Integer, T> consumeResultBeforeRetryAttempt;

        private final String name;
        private final RetryConfig config;
        private final Map<String, String> tags;

        private final int maxAttempts;
        private final boolean failAfterMaxAttempts;
        private final IntervalBiFunction<T> intervalBiFunction;
        private final Predicate<Throwable> exceptionPredicate;
        private final LongAdder succeededAfterRetryCounter;
        private final LongAdder failedAfterRetryCounter;
        private final LongAdder succeededWithoutRetryCounter;
        private final LongAdder failedWithoutRetryCounter;
        private final LongAdder totalAttemptsCounter;

        public RetryImpl(String name, RetryConfig config) {
            this(name, config, Collections.emptyMap());
        }

        public RetryImpl(String name, RetryConfig config, Map<String, String> tags) {
            this.name = name;
            this.config = config;
            this.tags = tags;
            this.maxAttempts = config.getMaxAttempts();
            this.failAfterMaxAttempts = config.isFailAfterMaxAttempts();
            this.intervalBiFunction = config.getIntervalBiFunction();
            this.exceptionPredicate = config.getExceptionPredicate();
            this.resultPredicate = config.getResultPredicate();
            this.consumeResultBeforeRetryAttempt = config.getConsumeResultBeforeRetryAttempt();
            this.metrics = this.new RetryMetrics();
            this.eventProcessor = new RetryEventProcessor();
            succeededAfterRetryCounter = new LongAdder();
            failedAfterRetryCounter = new LongAdder();
            succeededWithoutRetryCounter = new LongAdder();
            failedWithoutRetryCounter = new LongAdder();
            totalAttemptsCounter = new LongAdder();
        }

        public static void setSleepFunction(CheckedConsumer<Long> sleepFunction) {
            RetryImpl.sleepFunction = sleepFunction;
        }

        /**
         * {@inheritDoc}
         */
        @Override
        public String getName() {
            return name;
        }

        @Override
        @SuppressWarnings("unchecked")
        public Context context() {
            return new ContextImpl();
        }

        @Override
        @SuppressWarnings("unchecked")
        public AsyncContext asyncContext() {
            return new AsyncContextImpl();
        }

        @Override
        public RetryConfig getRetryConfig() {
            return config;
        }

        public Map<String, String> getTags() {
            return tags;
        }

        private void publishRetryEvent(Supplier<RetryEvent> event) {
            if (eventProcessor.hasConsumers()) {
                eventProcessor.consumeEvent(event.get());
            }
        }

        @Override
        public EventPublisher getEventPublisher() {
            return eventProcessor;
        }

        /**
         * {@inheritDoc}
         */
        @Override
        public Metrics getMetrics() {
            return this.metrics;
        }

        public final class ContextImpl implements Retry.Context<T> {

            private final AtomicInteger numOfAttempts = new AtomicInteger(0);
            private final AtomicReference<Exception> lastException = new AtomicReference<>();
            private final AtomicReference<RuntimeException> lastRuntimeException = new AtomicReference<>();

            private ContextImpl() {
            }

            @Override
            public void onComplete() {
                totalAttemptsCounter.increment();
                int currentNumOfAttempts = numOfAttempts.get();
                if (currentNumOfAttempts > 0 && currentNumOfAttempts < maxAttempts) {
                    succeededAfterRetryCounter.increment();
                    Throwable throwable = Optional.ofNullable(lastException.get())
                        .orElse(lastRuntimeException.get());
                    publishRetryEvent(
                        () -> new RetryOnSuccessEvent(getName(), currentNumOfAttempts, throwable));
                } else {
                    if (currentNumOfAttempts >= maxAttempts) {
                        failedAfterRetryCounter.increment();
                        Throwable throwable = Optional.ofNullable(lastException.get())
                            .or(() -> Optional.ofNullable(lastRuntimeException.get()))
                            .filter(p -> !failAfterMaxAttempts)
                            .orElse(new MaxRetriesExceeded(
                                "max retries is reached out for the result predicate check"
                            ));
                        publishRetryEvent(() -> new RetryOnErrorEvent(name, currentNumOfAttempts, throwable));

                        if (failAfterMaxAttempts) {
                            throw MaxRetriesExceededException.createMaxRetriesExceededException(RetryImpl.this);
                        }
                    } else {
                        succeededWithoutRetryCounter.increment();
                    }
                }
            }

            @Override
            public boolean onResult(T result) {
                if (null != resultPredicate && resultPredicate.test(result)) {
                    totalAttemptsCounter.increment();
                    int currentNumOfAttempts = numOfAttempts.incrementAndGet();
                    if (currentNumOfAttempts >= maxAttempts) {
                        return false;
                    }

                    if (consumeResultBeforeRetryAttempt != null) {
                        consumeResultBeforeRetryAttempt.accept(currentNumOfAttempts, result);
                    }
                    waitIntervalAfterRuntimeException(currentNumOfAttempts, Either.right(result));
                    return true;
                }

                return false;
            }

            @Override
            public void onError(Exception exception) throws Exception {
                totalAttemptsCounter.increment();
                if (exceptionPredicate.test(exception)) {
                    lastException.set(exception);
                    throwOrSleepAfterException();
                } else {
                    failedWithoutRetryCounter.increment();
                    publishRetryEvent(() -> new RetryOnIgnoredErrorEvent(getName(), exception));
                    throw exception;
                }
            }

            @Override
            public void onRuntimeError(RuntimeException runtimeException) {
                totalAttemptsCounter.increment();
                if (exceptionPredicate.test(runtimeException)) {
                    lastRuntimeException.set(runtimeException);
                    throwOrSleepAfterRuntimeException();
                } else {
                    failedWithoutRetryCounter.increment();
                    publishRetryEvent(() -> new RetryOnIgnoredErrorEvent(getName(), runtimeException));
                    throw runtimeException;
                }
            }

            private void throwOrSleepAfterException() throws Exception {
                int currentNumOfAttempts = numOfAttempts.incrementAndGet();
                Exception throwable = lastException.get();
                if (currentNumOfAttempts >= maxAttempts) {
                    failedAfterRetryCounter.increment();
                    publishRetryEvent(
                        () -> new RetryOnErrorEvent(getName(), currentNumOfAttempts, throwable));
                    throw throwable;
                } else {
                    waitIntervalAfterException(currentNumOfAttempts, Either.left(throwable));
                }
            }

            private void throwOrSleepAfterRuntimeException() {
                int currentNumOfAttempts = numOfAttempts.incrementAndGet();
                RuntimeException throwable = lastRuntimeException.get();
                if (currentNumOfAttempts >= maxAttempts) {
                    failedAfterRetryCounter.increment();
                    publishRetryEvent(
                        () -> new RetryOnErrorEvent(getName(), currentNumOfAttempts, throwable));
                    throw throwable;
                } else {
                    waitIntervalAfterRuntimeException(currentNumOfAttempts, Either.left(throwable));
                }
            }

            private void waitIntervalAfterException(int currentNumOfAttempts, Either<Throwable, T> either) throws Exception{
                // wait interval until the next attempt should start
                long interval = intervalBiFunction.apply(numOfAttempts.get(), either);

                if (interval < 0) {
                    publishRetryEvent(() -> new RetryOnErrorEvent(getName(), currentNumOfAttempts, either.swap().getOrNull()));
                } else {
                    publishRetryEvent(() -> new RetryOnRetryEvent(getName(), currentNumOfAttempts, either.swap().getOrNull(), interval));
                }

                try {
                    sleepFunction.accept(interval);
                } catch (InterruptedException ex) {
                    Thread.currentThread().interrupt();
                    throw lastException.get();
                } catch (Throwable ex) {
                    throw lastException.get();
                }
            }

            private void waitIntervalAfterRuntimeException(int currentNumOfAttempts, Either<Throwable, T> either) {
                // wait interval until the next attempt should start
                long interval = intervalBiFunction.apply(numOfAttempts.get(), either);

                if (interval < 0) {
                    publishRetryEvent(() -> new RetryOnErrorEvent(getName(), currentNumOfAttempts, either.swap().getOrNull()));
                } else {
                    publishRetryEvent(() -> new RetryOnRetryEvent(getName(), currentNumOfAttempts, either.swap().getOrNull(), interval));
                }

                try {
                    sleepFunction.accept(interval);
                } catch (InterruptedException ex) {
                    Thread.currentThread().interrupt();
                    RuntimeException last = lastRuntimeException.get();
                    if (last != null) {
                        throw last;
                    }
                    CancellationException cancellationException = new CancellationException(
                        "Thread was interrupted during retry wait interval");
                    cancellationException.initCause(ex);
                    throw cancellationException;
                }
                catch (Throwable ex) {
                    RuntimeException last = lastRuntimeException.get();
                    if (last != null) {
                        throw last;
                    }
                    throw new IllegalStateException("Unexpected exception during retry wait interval", ex);
                }
            }

        }

        public final class AsyncContextImpl implements Retry.AsyncContext<T> {

            private final AtomicInteger numOfAttempts = new AtomicInteger(0);
            private final AtomicReference<Throwable> lastException = new AtomicReference<>();

            @Override
            public void onComplete() {
                totalAttemptsCounter.increment();
                int currentNumOfAttempts = numOfAttempts.get();
                if (currentNumOfAttempts > 0 && currentNumOfAttempts < maxAttempts) {
                    succeededAfterRetryCounter.increment();
                    publishRetryEvent(
                        () -> new RetryOnSuccessEvent(name, currentNumOfAttempts, lastException.get()));
                } else {
                    if (currentNumOfAttempts >= maxAttempts) {
                        failedAfterRetryCounter.increment();
                        Throwable throwable = Optional.ofNullable(lastException.get())
                            .filter(p -> !failAfterMaxAttempts)
                            .orElse(new MaxRetriesExceeded(
                                "max retries is reached out for the result predicate check"
                            ));

                        publishRetryEvent(() -> new RetryOnErrorEvent(name, currentNumOfAttempts, throwable));

                        if (failAfterMaxAttempts) {
                            throw MaxRetriesExceededException.createMaxRetriesExceededException(RetryImpl.this);
                        }
                    } else {
                        succeededWithoutRetryCounter.increment();

                    }
                }
            }

            @Override
            public long onError(Throwable throwable) {
                totalAttemptsCounter.increment();
                // Handle the case if the completable future throw CompletionException wrapping the original exception
                // where original exception is the one to retry not the CompletionException.
                if (throwable instanceof CompletionException || throwable instanceof ExecutionException) {
                    Throwable cause = throwable.getCause();
                    return handleThrowable(cause);
                } else {
                    return handleThrowable(throwable);
                }

            }

            private long handleThrowable(Throwable throwable) {
                if (!exceptionPredicate.test(throwable)) {
                    failedWithoutRetryCounter.increment();
                    publishRetryEvent(() -> new RetryOnIgnoredErrorEvent(getName(), throwable));
                    return -1;
                }
                return handleOnError(throwable);
            }

            private long handleOnError(Throwable throwable) {
                lastException.set(throwable);
                int attempt = numOfAttempts.incrementAndGet();
                if (attempt >= maxAttempts) {
                    failedAfterRetryCounter.increment();
                    publishRetryEvent(() -> new RetryOnErrorEvent(name, attempt, throwable));
                    return -1;
                }

                long interval = intervalBiFunction.apply(attempt, Either.left(throwable));

                if (interval < 0) {
                    publishRetryEvent(() -> new RetryOnErrorEvent(getName(), attempt, throwable));
                } else {
                    publishRetryEvent(() -> new RetryOnRetryEvent(getName(), attempt, throwable, interval));
                }

                return interval;
            }

            @Override
            public long onResult(T result) {
                if (null != resultPredicate && resultPredicate.test(result)) {
                    totalAttemptsCounter.increment();
                    int currentNumOfAttempts = numOfAttempts.incrementAndGet();
                    if (currentNumOfAttempts >= maxAttempts) {
                        return -1;
                    }

                    if(consumeResultBeforeRetryAttempt != null){
                        consumeResultBeforeRetryAttempt.accept(currentNumOfAttempts, result);
                    }
                    Long interval = intervalBiFunction.apply(currentNumOfAttempts, Either.right(result));
                    publishRetryEvent(() -> new RetryOnRetryEvent(getName(), currentNumOfAttempts, null, interval));
                    return interval;
                }

                return -1;
            }
        }

        public final class RetryMetrics implements Metrics {

            private RetryMetrics() {
            }

            @Override
            public long getNumberOfSuccessfulCallsWithoutRetryAttempt() {
                return succeededWithoutRetryCounter.longValue();
            }

            @Override
            public long getNumberOfFailedCallsWithoutRetryAttempt() {
                return failedWithoutRetryCounter.longValue();
            }

            @Override
            public long getNumberOfSuccessfulCallsWithRetryAttempt() {
                return succeededAfterRetryCounter.longValue();
            }

            @Override
            public long getNumberOfFailedCallsWithRetryAttempt() {
                return failedAfterRetryCounter.longValue();
            }

            @Override
            public long getNumberOfTotalCalls() {
                return totalAttemptsCounter.longValue();
            }
        }

        private class RetryEventProcessor extends EventProcessor<RetryEvent> implements
            EventConsumer<RetryEvent>, EventPublisher {

            @Override
            public void consumeEvent(RetryEvent event) {
                super.processEvent(event);
            }

            @Override
            public EventPublisher onRetry(EventConsumer<RetryOnRetryEvent> onRetryEventConsumer) {
                registerConsumer(RetryOnRetryEvent.class.getName(), onRetryEventConsumer);
                return this;
            }

            @Override
            public EventPublisher onSuccess(EventConsumer<RetryOnSuccessEvent> onSuccessEventConsumer) {
                registerConsumer(RetryOnSuccessEvent.class.getName(), onSuccessEventConsumer);
                return this;
            }

            @Override
            public EventPublisher onError(EventConsumer<RetryOnErrorEvent> onErrorEventConsumer) {
                registerConsumer(RetryOnErrorEvent.class.getName(), onErrorEventConsumer);
                return this;
            }

            @Override
            public EventPublisher onIgnoredError(
                EventConsumer<RetryOnIgnoredErrorEvent> onIgnoredErrorEventConsumer) {
                registerConsumer(RetryOnIgnoredErrorEvent.class.getName(), onIgnoredErrorEventConsumer);
                return this;
            }
        }
    }
    ✓ • 909ms

## Activity

    $ rg -n 'static .*of|decorateSupplier|decorateCheckedSupplier|decorateCompletionStage|scheduler.schedule|executeSupplier' resilience4j-retry/src/main/java/io/github/resilience4j/retry/Retry.java; rg -n 'retry\(|computeIfAbsent|getConfiguration' resilience4j-retry/src/main/java/io/github/resilience4j/retry/internal/InMemoryRetryRegistry.java; rg -n 'createRetryConfig|baseConfig|buildConfig|configureRetry|exponential|randomized|maxAttempts|waitDuration' resilience4j-framework-common/src/main/java/io/github/resilience4j/common/retry/configuration/CommonRetryConfigurationProperties.java; Get-Content resilience4j-spring6/src/main/java/io/github/resilience4j/spring6/retry/configure/RetryConfiguration.java; Get-Content resilience4j-spring-boot3/src/main/java/io/github/resilience4j/springboot3/retry/autoconfigure/RetryProperties.java; rg -n 'resilience4j.retry|retry:|maxAttempts:|waitDuration:|baseConfig:' resilience4j-spring-boot3/src/test/resources; Get-Content resilience4j-core/src/main/java/io/github/resilience4j/core/predicate/PredicateCreator.java
    48:    static Retry of(String name, RetryConfig retryConfig) {
    60:    static Retry of(String name, RetryConfig retryConfig, Map<String, String> tags) {
    71:    static Retry of(String name, Supplier<RetryConfig> retryConfigSupplier) {
    83:    static Retry of(String name, Supplier<RetryConfig> retryConfigSupplier,
    94:    static Retry ofDefaults(String name) {
    107:    static <T> Supplier<CompletionStage<T>> decorateCompletionStage(
    131:    default <T> Supplier<CompletionStage<T>> decorateCompletionStage(
    135:        return decorateCompletionStage(this, scheduler, supplier);
    146:    static <T> CheckedSupplier<T> decorateCheckedSupplier(Retry retry,
    172:    default <T> CheckedSupplier<T> decorateCheckedSupplier(CheckedSupplier<T> supplier) {
    173:        return decorateCheckedSupplier(this, supplier);
    296:    static <T> Supplier<T> decorateSupplier(Retry retry, Supplier<T> supplier) {
    321:    default <T> Supplier<T> decorateSupplier(Supplier<T> supplier) {
    322:        return decorateSupplier(this, supplier);
    512:        return decorateCheckedSupplier(this, checkedSupplier).get();
    522:    default <T> T executeSupplier(Supplier<T> supplier) {
    523:        return decorateSupplier(this, supplier).get();
    557:        return decorateCompletionStage(this, scheduler, supplier).get();
    738:                scheduler.schedule(this, delay, TimeUnit.MILLISECONDS);
    753:                scheduler.schedule(this, delay, TimeUnit.MILLISECONDS);
    134:    public Retry retry(String name) {
    135:        return retry(name, getDefaultConfig());
    142:    public Retry retry(String name, Map<String, String> tags) {
    143:        return retry(name, getDefaultConfig(), tags);
    150:    public Retry retry(String name, RetryConfig config) {
    151:        return retry(name, config, Collections.emptyMap());
    155:    public Retry retry(String name, RetryConfig config, Map<String, String> tags) {
    156:        return computeIfAbsent(name, () -> Retry
    164:    public Retry retry(String name, Supplier<RetryConfig> retryConfigSupplier) {
    165:        return retry(name, retryConfigSupplier, Collections.emptyMap());
    169:    public Retry retry(String name, Supplier<RetryConfig> retryConfigSupplier, Map<String, String> tags) {
    170:        return computeIfAbsent(name, () -> Retry.of(name, Objects.requireNonNull(
    179:    public Retry retry(String name, String configName) {
    180:        return retry(name, configName, Collections.emptyMap());
    184:    public Retry retry(String name, String configName, Map<String, String> tags) {
    185:        return computeIfAbsent(name, () -> Retry.of(name, getConfiguration(configName)
    48:    public RetryConfig createRetryConfig(String backend,
    50:        return createRetryConfig(instances.get(backend), compositeRetryCustomizer, backend);
    93:    public RetryConfig createRetryConfig(@Nullable InstanceProperties instanceProperties,
    95:        RetryConfig baseConfig = null;
    102:            baseConfig = createRetryConfig(baseProperties, compositeRetryCustomizer, instanceProperties.getBaseConfig());
    107:            baseConfig = createRetryConfig(configs.get(DEFAULT), compositeRetryCustomizer, DEFAULT);
    109:        return buildConfig(baseConfig != null ? from(baseConfig) : custom(), instanceProperties, compositeRetryCustomizer, instanceName);
    117:    private RetryConfig buildConfig(RetryConfig.Builder builder,
    122:            configureRetryIntervalFunction(properties, builder);
    125:                builder.maxAttempts(properties.getMaxAttempts());
    175:    private void configureRetryIntervalFunction(InstanceProperties properties, RetryConfig.Builder<Object> builder) {
    177:        Duration waitDuration = properties.getWaitDuration();
    178:        if (waitDuration != null && waitDuration.toMillis() >= 0) {
    187:                builder.waitDuration(waitDuration);
    193:        Duration waitDuration = properties.getWaitDuration();
    195:        Double randomizedWaitFactor = properties.getRandomizedWaitFactor();
    198:            randomizedWaitFactor != null &&
    201:                    IntervalFunction.ofExponentialRandomBackoff(waitDuration, backoffMultiplier, randomizedWaitFactor, maxWaitDuration));
    202:        } else if (randomizedWaitFactor != null &&
    205:                    IntervalFunction.ofExponentialRandomBackoff(waitDuration, backoffMultiplier, randomizedWaitFactor));
    207:            withIntervalBiFunction(builder, IntervalFunction.ofExponentialRandomBackoff(waitDuration, backoffMultiplier));
    209:            withIntervalBiFunction(builder, IntervalFunction.ofExponentialRandomBackoff(waitDuration));
    214:        Duration waitDuration = properties.getWaitDuration();
    219:            withIntervalBiFunction(builder, IntervalFunction.ofExponentialBackoff(waitDuration, backoffMultiplier, maxWaitDuration));
    221:            withIntervalBiFunction(builder, IntervalFunction.ofExponentialBackoff(waitDuration, backoffMultiplier));
    223:            withIntervalBiFunction(builder, IntervalFunction.ofExponentialBackoff(waitDuration));
    228:        Duration waitDuration = properties.getWaitDuration();
    229:        Double randomizedWaitFactor = properties.getRandomizedWaitFactor();
    230:        if (randomizedWaitFactor != null) {
    231:            withIntervalBiFunction(builder, IntervalFunction.ofRandomized(waitDuration, randomizedWaitFactor));
    233:            withIntervalBiFunction(builder, IntervalFunction.ofRandomized(waitDuration));
    251:        private Duration waitDuration;
    260:        private Integer maxAttempts;
    305:         * exponential backoff multiplier value
    307:        private Double exponentialBackoffMultiplier;
    310:         * exponential max interval value
    312:        private Duration exponentialMaxWaitDuration;
    315:         * flag to enable randomized delay  policy or not for retry policy delay
    321:         * randomized delay factor value
    323:        private Double randomizedWaitFactor;
    332:        private String baseConfig;
    336:            return waitDuration;
    339:        public InstanceProperties setWaitDuration(Duration waitDuration) {
    340:            Objects.requireNonNull(waitDuration);
    341:            if (waitDuration.isNegative()) {
    343:                    "Illegal argument waitDuration: " + waitDuration + " is negative");
    346:            this.waitDuration = waitDuration;
    361:            return maxAttempts;
    364:        public InstanceProperties setMaxAttempts(Integer maxAttempts) {
    365:            Objects.requireNonNull(maxAttempts);
    366:            if (maxAttempts < 1) {
    368:                    "maxAttempts must be greater than or equal to 1.");
    371:            this.maxAttempts = maxAttempts;
    454:            return exponentialBackoffMultiplier;
    457:        public InstanceProperties setExponentialBackoffMultiplier(Double exponentialBackoffMultiplier) {
    458:            if (exponentialBackoffMultiplier <= 0) {
    460:                    "Illegal argument exponentialBackoffMultiplier: " + exponentialBackoffMultiplier + " is less or equal 0");
    462:            this.exponentialBackoffMultiplier = exponentialBackoffMultiplier;
    468:            return exponentialMaxWaitDuration;
    471:        public InstanceProperties setExponentialMaxWaitDuration(Duration exponentialMaxWaitDuration) {
    472:            if (exponentialMaxWaitDuration.isNegative()) {
    474:                    "Illegal argument exponentialMaxWaitDuration: " + exponentialMaxWaitDuration + " is negative");
    476:            this.exponentialMaxWaitDuration = exponentialMaxWaitDuration;
    492:            return randomizedWaitFactor;
    495:        public InstanceProperties setRandomizedWaitFactor(Double randomizedWaitFactor) {
    496:            if (randomizedWaitFactor < 0 || randomizedWaitFactor >= 1) {
    498:                    "Illegal argument randomizedWaitFactor: " + randomizedWaitFactor + " is not in range [0..1)");
    500:            this.randomizedWaitFactor = randomizedWaitFactor;
    520:            return baseConfig;
    527:         * @param baseConfig The shared configuration name.
    529:        public InstanceProperties setBaseConfig(String baseConfig) {
    530:            this.baseConfig = baseConfig;
    /*
     * Copyright 2019 Mahmoud Romeh
     *
     * Licensed under the Apache License, Version 2.0 (the "License");
     * you may not use this file except in compliance with the License.
     * You may obtain a copy of the License at
     *
     *        http://www.apache.org/licenses/LICENSE-2.0
     *
     * Unless required by applicable law or agreed to in writing, software
     * distributed under the License is distributed on an "AS IS" BASIS,
     * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
     * See the License for the specific language governing permissions and
     * limitations under the License.
     */
    package io.github.resilience4j.spring6.retry.configure;

    import io.github.resilience4j.bulkhead.ThreadPoolBulkhead;
    import io.github.resilience4j.bulkhead.event.BulkheadEvent;
    import io.github.resilience4j.common.CompositeCustomizer;
    import io.github.resilience4j.common.retry.configuration.RetryConfigCustomizer;
    import io.github.resilience4j.common.retry.configuration.CommonRetryConfigurationProperties.InstanceProperties;
    import io.github.resilience4j.consumer.DefaultEventConsumerRegistry;
    import io.github.resilience4j.consumer.EventConsumerRegistry;
    import io.github.resilience4j.core.ContextAwareScheduledThreadPoolExecutor;
    import io.github.resilience4j.core.registry.CompositeRegistryEventConsumer;
    import io.github.resilience4j.core.registry.RegistryEventConsumer;
    import io.github.resilience4j.spring6.fallback.FallbackExecutor;
    import io.github.resilience4j.spring6.fallback.configure.FallbackConfiguration;
    import io.github.resilience4j.retry.Retry;
    import io.github.resilience4j.retry.RetryConfig;
    import io.github.resilience4j.retry.RetryRegistry;
    import io.github.resilience4j.retry.event.RetryEvent;
    import io.github.resilience4j.spring6.spelresolver.SpelResolver;
    import io.github.resilience4j.spring6.spelresolver.configure.SpelResolverConfiguration;
    import io.github.resilience4j.spring6.utils.AspectJOnClasspathCondition;
    import io.github.resilience4j.spring6.utils.ReactorOnClasspathCondition;
    import io.github.resilience4j.spring6.utils.RxJava2OnClasspathCondition;
    import io.github.resilience4j.spring6.utils.RxJava3OnClasspathCondition;
    import org.springframework.beans.factory.annotation.Autowired;
    import org.springframework.beans.factory.annotation.Qualifier;
    import org.springframework.context.annotation.*;

    import java.util.ArrayList;
    import java.util.List;
    import java.util.Map;
    import java.util.Optional;
    import java.util.stream.Collectors;

    /**
     * {@link Configuration Configuration} for resilience4j-retry.
     */
    @Configuration
    @Import({FallbackConfiguration.class, SpelResolverConfiguration.class})
    public class RetryConfiguration {


        @Bean
        @Qualifier("compositeRetryCustomizer")
        public CompositeCustomizer<RetryConfigCustomizer> compositeRetryCustomizer(
            @Autowired(required = false) List<RetryConfigCustomizer> configCustomizers) {
            return new CompositeCustomizer<>(configCustomizers);
        }

        /**
         * @param retryConfigurationProperties retryConfigurationProperties retry configuration spring
         *                                     properties
         * @param retryEventConsumerRegistry   the event retry registry
         * @return the retry definition registry
         */
        @Bean
        public RetryRegistry retryRegistry(RetryConfigurationProperties retryConfigurationProperties,
            EventConsumerRegistry<RetryEvent> retryEventConsumerRegistry,
            RegistryEventConsumer<Retry> retryRegistryEventConsumer,
            @Qualifier("compositeRetryCustomizer") CompositeCustomizer<RetryConfigCustomizer> compositeRetryCustomizer) {
            RetryRegistry retryRegistry = createRetryRegistry(retryConfigurationProperties,
                retryRegistryEventConsumer, compositeRetryCustomizer);
            registerEventConsumer(retryRegistry, retryEventConsumerRegistry,
                retryConfigurationProperties);
            initRetryRegistry(retryConfigurationProperties, compositeRetryCustomizer, retryRegistry);
            return retryRegistry;
        }
        /**
         * Initializes the Retry registry with resilience4j instances.
         *
         * @param retryRegistry The retry registry.
         * @param compositeRetryCustomizer customizers for instances and configs
         */
        private void initRetryRegistry(RetryConfigurationProperties retryConfigurationProperties,
            CompositeCustomizer<RetryConfigCustomizer> compositeRetryCustomizer, RetryRegistry retryRegistry) {
            retryConfigurationProperties.getInstances().forEach((name, properties) ->
                retryRegistry.retry(name, retryConfigurationProperties.createRetryConfig(name, compositeRetryCustomizer)));

            compositeRetryCustomizer.instanceNames()
                .stream()
                .filter(name -> retryRegistry.getConfiguration(name).isEmpty())
                .forEach(name ->
                    retryRegistry.retry(name, retryConfigurationProperties.createRetryConfig(name, compositeRetryCustomizer)));
        }

        @Bean
        @Primary
        public RegistryEventConsumer<Retry> retryRegistryEventConsumer(
            Optional<List<RegistryEventConsumer<Retry>>> optionalRegistryEventConsumers) {
            return new CompositeRegistryEventConsumer<>(
                optionalRegistryEventConsumers.orElseGet(ArrayList::new));
        }

        /**
         * Initializes a retry registry.
         *
         * @param retryConfigurationProperties The retry configuration properties.
         * @return a RetryRegistry
         */
        private RetryRegistry createRetryRegistry(
            RetryConfigurationProperties retryConfigurationProperties,
            RegistryEventConsumer<Retry> retryRegistryEventConsumer,
            CompositeCustomizer<RetryConfigCustomizer> compositeRetryCustomizer) {
            Map<String, RetryConfig> configs = retryConfigurationProperties.getConfigs()
                .entrySet().stream().collect(Collectors.toMap(Map.Entry::getKey,
                    entry -> retryConfigurationProperties
                        .createRetryConfig(entry.getValue(), compositeRetryCustomizer,
                            entry.getKey())));

            return RetryRegistry.of(configs, retryRegistryEventConsumer, Map.copyOf(retryConfigurationProperties.getTags()));
        }

        /**
         * Registers the post creation consumer function that registers the consumer events to the
         * retries.
         *
         * @param retryRegistry         The retry registry.
         * @param eventConsumerRegistry The event consumer registry.
         */
        private void registerEventConsumer(RetryRegistry retryRegistry,
            EventConsumerRegistry<RetryEvent> eventConsumerRegistry,
            RetryConfigurationProperties properties) {
            retryRegistry.getEventPublisher()
                .onEntryAdded(event -> registerEventConsumer(eventConsumerRegistry, event.getAddedEntry(), properties))
                .onEntryReplaced(event -> registerEventConsumer(eventConsumerRegistry, event.getNewEntry(), properties))
                .onEntryRemoved(event -> unregisterEventConsumer(eventConsumerRegistry, event.getRemovedEntry()));
        }

        private void unregisterEventConsumer(EventConsumerRegistry<RetryEvent> eventConsumerRegistry, Retry retry) {
            eventConsumerRegistry.removeEventConsumer(retry.getName());
        }

        private void registerEventConsumer(EventConsumerRegistry<RetryEvent> eventConsumerRegistry,
            Retry retry, RetryConfigurationProperties retryConfigurationProperties) {
            int eventConsumerBufferSize = Optional
                .ofNullable(retryConfigurationProperties.getBackendProperties(retry.getName()))
                .map(InstanceProperties::getEventConsumerBufferSize)
                .orElse(100);
            retry.getEventPublisher().onEvent(
                eventConsumerRegistry.createEventConsumer(retry.getName(), eventConsumerBufferSize));
        }

        /**
         * @param retryConfigurationProperties retry configuration spring properties
         * @param retryRegistry                retry in memory registry
         * @return the spring retry AOP aspect
         */
        @Bean
        @Conditional(value = {AspectJOnClasspathCondition.class})
        public RetryAspect retryAspect(
            RetryConfigurationProperties retryConfigurationProperties,
            RetryRegistry retryRegistry,
            @Autowired(required = false) List<RetryAspectExt> retryAspectExtList,
            FallbackExecutor fallbackExecutor,
            SpelResolver spelResolver,
            @Autowired(required = false) ContextAwareScheduledThreadPoolExecutor contextAwareScheduledThreadPoolExecutor
        ) {
            return new RetryAspect(retryConfigurationProperties, retryRegistry, retryAspectExtList,
                fallbackExecutor, spelResolver, contextAwareScheduledThreadPoolExecutor);
        }

        @Bean
        @Conditional(value = {RxJava2OnClasspathCondition.class, AspectJOnClasspathCondition.class})
        public RxJava2RetryAspectExt rxJava2RetryAspectExt() {
            return new RxJava2RetryAspectExt();
        }

        @Bean
        @Conditional(value = {RxJava3OnClasspathCondition.class, AspectJOnClasspathCondition.class})
        public RxJava3RetryAspectExt rxJava3RetryAspectExt() {
            return new RxJava3RetryAspectExt();
        }

        @Bean
        @Conditional(value = {ReactorOnClasspathCondition.class, AspectJOnClasspathCondition.class})
        public ReactorRetryAspectExt reactorRetryAspectExt() {
            return new ReactorRetryAspectExt();
        }

        /**
         * The EventConsumerRegistry is used to manage EventConsumer instances. The
         * EventConsumerRegistry is used by the Retry events monitor to show the latest RetryEvent
         * events for each Retry instance.
         *
         * @return a default EventConsumerRegistry {@link DefaultEventConsumerRegistry}
         */
        @Bean
        public EventConsumerRegistry<RetryEvent> retryEventConsumerRegistry() {
            return new DefaultEventConsumerRegistry<>();
        }

    }
    /*
     * Copyright 2019 Mahmoud Romeh
     *
     * Licensed under the Apache License, Version 2.0 (the "License");
     * you may not use this file except in compliance with the License.
     * You may obtain a copy of the License at
     *
     *        http://www.apache.org/licenses/LICENSE-2.0
     *
     * Unless required by applicable law or agreed to in writing, software
     * distributed under the License is distributed on an "AS IS" BASIS,
     * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
     * See the License for the specific language governing permissions and
     * limitations under the License.
     */
    package io.github.resilience4j.springboot3.retry.autoconfigure;

    import io.github.resilience4j.spring6.retry.configure.RetryConfigurationProperties;
    import org.springframework.boot.context.properties.ConfigurationProperties;

    /**
     * Spring boot retry properties starter
     */
    @ConfigurationProperties(prefix = "resilience4j.retry")
    public class RetryProperties extends RetryConfigurationProperties {


    }
    resilience4j-spring-boot3/src/test/resources\application.yaml:5:resilience4j.retry:
    resilience4j-spring-boot3/src/test/resources\application.yaml:12:      maxAttempts: 4
    resilience4j-spring-boot3/src/test/resources\application.yaml:13:      waitDuration: 100ms
    resilience4j-spring-boot3/src/test/resources\application.yaml:22:      baseConfig: sharedConfig
    resilience4j-spring-boot3/src/test/resources\application.yaml:24:      baseConfig: sharedConfig
    resilience4j-spring-boot3/src/test/resources\application.yaml:26:      maxAttempts: 3
    resilience4j-spring-boot3/src/test/resources\application.yaml:27:      waitDuration: 100ms
    resilience4j-spring-boot3/src/test/resources\application.yaml:37:      baseConfig: sharedConfig
    resilience4j-spring-boot3/src/test/resources\application.yaml:39:      baseConfig: sharedConfig
    resilience4j-spring-boot3/src/test/resources\application.yaml:90:      baseConfig: default
    resilience4j-spring-boot3/src/test/resources\application.yaml:93:      baseConfig: default
    resilience4j-spring-boot3/src/test/resources\application.yaml:96:      baseConfig: default
    resilience4j-spring-boot3/src/test/resources\application.yaml:115:      baseConfig: default
    resilience4j-spring-boot3/src/test/resources\application.yaml:125:      baseConfig: default
    resilience4j-spring-boot3/src/test/resources\application.yaml:140:      baseConfig: default
    resilience4j-spring-boot3/src/test/resources\application.yaml:142:      baseConfig: default
    resilience4j-spring-boot3/src/test/resources\application.yaml:164:      baseConfig: default
    resilience4j-spring-boot3/src/test/resources\application.yaml:211:      baseConfig: shared
    resilience4j-spring-boot3/src/test/resources\application.yaml:213:      baseConfig: shared
    resilience4j-spring-boot3/src/test/resources\application.yaml:216:      baseConfig: shared
    resilience4j-spring-boot3/src/test/resources\application.yaml:219:      baseConfig: shared
    resilience4j-spring-boot3/src/test/resources\application.yaml:223:      baseConfig: shared
    resilience4j-spring-boot3/src/test/resources\application.yaml:225:      baseConfig: shared
    package io.github.resilience4j.core.predicate;

    import java.util.Arrays;
    import java.util.Optional;
    import java.util.function.Predicate;

    public class PredicateCreator {

        private PredicateCreator() {
        }

        @SafeVarargs
        public static Optional<Predicate<Throwable>> createExceptionsPredicate(
            Predicate<Throwable> exceptionPredicate,
            Class<? extends Throwable>... exceptions) {
            return PredicateCreator.createExceptionsPredicate(exceptions)
                .map(predicate -> exceptionPredicate == null ? predicate : predicate.or(exceptionPredicate))
                .or(() -> Optional.ofNullable(exceptionPredicate));
        }

        @SafeVarargs
        public static Optional<Predicate<Throwable>> createExceptionsPredicate(
            Class<? extends Throwable>... recordExceptions) {
            return exceptionPredicate(recordExceptions);
        }

        @SafeVarargs
        public static Optional<Predicate<Throwable>> createNegatedExceptionsPredicate(
            Class<? extends Throwable>... ignoreExceptions) {
            return exceptionPredicate(ignoreExceptions)
                .map(Predicate::negate);
        }

        private static Optional<Predicate<Throwable>> exceptionPredicate(
            Class<? extends Throwable>[] recordExceptions) {
            return Arrays.stream(recordExceptions)
                .distinct()
                .map(PredicateCreator::makePredicate)
                .reduce(Predicate::or);
        }

        private static Predicate<Throwable> makePredicate(Class<? extends Throwable> exClass) {
            return (Throwable e) -> exClass.isAssignableFrom(e.getClass());
        }
    }
    ✓ • 802ms

## Activity

    $ Get-Content resilience4j-framework-common/src/main/java/io/github/resilience4j/common/retry/configuration/CommonRetryConfigurationProperties.java | Select-Object -Skip 90 -First 85; Get-Content resilience4j-retry/src/main/java/io/github/resilience4j/retry/Retry.java | Select-Object -Skip 290 -First 30; Get-Content resilience4j-spring-boot3/src/test/resources/application.yaml | Select-Object -First 42; rg -n 'getOrCreateRetry|retryRegistry.retry|executeCheckedSupplier|retryAroundAdvice' resilience4j-spring6/src/main/java/io/github/resilience4j/spring6/retry/configure/RetryAspect.java; rg -n 'ofExponential|ofRandomized' resilience4j-core/src/main/java/io/github/resilience4j/core/IntervalFunction.java; Get-Content resilience4j-retry/build.gradle
         * @return the retry configuration
         */
        public RetryConfig createRetryConfig(@Nullable InstanceProperties instanceProperties,
            CompositeCustomizer<RetryConfigCustomizer> compositeRetryCustomizer, String instanceName) {
            RetryConfig baseConfig = null;
            if (instanceProperties != null && StringUtils.isNotEmpty(instanceProperties.getBaseConfig())) {
                InstanceProperties baseProperties = configs.get(instanceProperties.getBaseConfig());
                if (baseProperties == null) {
                    throw new ConfigurationNotFoundException(instanceProperties.getBaseConfig());
                }
                ConfigUtils.mergePropertiesIfAny(baseProperties, instanceProperties);
                baseConfig = createRetryConfig(baseProperties, compositeRetryCustomizer, instanceProperties.getBaseConfig());
            } else if (!instanceName.equals(DEFAULT) && configs.get(DEFAULT) != null) {
                if (instanceProperties != null) {
                    ConfigUtils.mergePropertiesIfAny(configs.get(DEFAULT), instanceProperties);
                }
                baseConfig = createRetryConfig(configs.get(DEFAULT), compositeRetryCustomizer, DEFAULT);
            }
            return buildConfig(baseConfig != null ? from(baseConfig) : custom(), instanceProperties, compositeRetryCustomizer, instanceName);
        }

        /**
         * @param properties the configured spring backend properties
         * @return retry config builder instance
         */
        @SuppressWarnings("unchecked")
        private RetryConfig buildConfig(RetryConfig.Builder builder,
                                        @Nullable InstanceProperties properties,
                                        CompositeCustomizer<RetryConfigCustomizer> compositeRetryCustomizer,
                                        String backend) {
            if (properties != null) {
                configureRetryIntervalFunction(properties, builder);

                if (properties.getMaxAttempts() != null && properties.getMaxAttempts() != 0) {
                    builder.maxAttempts(properties.getMaxAttempts());
                }

                if (properties.getRetryExceptionPredicate() != null) {
                    Predicate<Throwable> predicate = ClassUtils
                        .instantiatePredicateClass(properties.getRetryExceptionPredicate());
                    builder.retryOnException(predicate);
                }

                if (properties.getIgnoreExceptions() != null) {
                    builder.ignoreExceptions(properties.getIgnoreExceptions());
                }

                if (properties.getRetryExceptions() != null) {
                    builder.retryExceptions(properties.getRetryExceptions());
                }

                if (properties.getResultPredicate() != null) {
                    Predicate<Object> predicate = ClassUtils
                        .instantiatePredicateClass(properties.getResultPredicate());
                    builder.retryOnResult(predicate);
                }

                if(properties.getConsumeResultBeforeRetryAttempt() != null){
                    BiConsumer<Integer, Object> biConsumer = ClassUtils.instantiateBiConsumer(properties.getConsumeResultBeforeRetryAttempt());
                    builder.consumeResultBeforeRetryAttempt(biConsumer);
                }

                if (properties.getIntervalBiFunction() != null) {
                    IntervalBiFunction<Object> intervalBiFunction = ClassUtils
                        .instantiateIntervalBiFunctionClass(properties.getIntervalBiFunction());
                    builder.intervalBiFunction(intervalBiFunction);
                }
                if(properties.getFailAfterMaxAttempts() != null) {
                    builder.failAfterMaxAttempts(properties.getFailAfterMaxAttempts());
                }
            }

            compositeRetryCustomizer.getCustomizer(backend)
                .ifPresent(customizer -> customizer.customize(builder));

            return builder.build();
        }

        /**
         * decide which retry delay policy will be configured based into the configured properties
         *
         * @param properties the backend retry properties
         * @param builder    the retry config builder
         */
        private void configureRetryIntervalFunction(InstanceProperties properties, RetryConfig.Builder<Object> builder) {
         * @param retry    the retry context
         * @param supplier the original function
         * @param <T>      the type of results supplied by this supplier
         * @return a retryable function
         */
        static <T> Supplier<T> decorateSupplier(Retry retry, Supplier<T> supplier) {
            return () -> {
                Retry.Context<T> context = retry.context();
                do {
                    try {
                        T result = supplier.get();
                        final boolean validationOfResult = context.onResult(result);
                        if (!validationOfResult) {
                            context.onComplete();
                            return result;
                        }
                    } catch (RuntimeException runtimeException) {
                        context.onRuntimeError(runtimeException);
                    }
                } while (true);
            };
        }

        /**
         * Creates a retryable supplier using current instance as context.
         *
         * @param supplier the original function
         * @param <T>      the type of results supplied by this supplier
         * @return a retryable function
         */
    resilience4j.scheduled.executor:
      corePoolSize: 10
      contextPropagators:
        - io.github.resilience4j.test.TestContextPropagators.TestThreadLocalContextPropagatorWithHolder
    resilience4j.retry:
      retryAspectOrder: 399
      tags:
        tag1: tag1Value
        tag2: tag2Value
      configs:
        sharedConfig:
          maxAttempts: 4
          waitDuration: 100ms
          retryExceptionPredicate: io.github.resilience4j.springboot3.circuitbreaker.RecordFailurePredicate
          retryExceptions:
            - java.io.IOException
            - feign.FeignException
          ignoreExceptions:
            - io.github.resilience4j.springboot3.circuitbreaker.IgnoredException
      backends:
        retryBackendA:
          baseConfig: sharedConfig
        retryBackendB:
          baseConfig: sharedConfig
        retryBackendC:
          maxAttempts: 3
          waitDuration: 100ms
          enableExponentialBackoff: true
          exponentialBackoffMultiplier: 2
          exponentialMaxWaitDuration: 222ms
          retryExceptionPredicate: io.github.resilience4j.springboot3.circuitbreaker.RecordFailurePredicate
          retryExceptions:
            - java.lang.IllegalArgumentException
          ignoreExceptions:
            - io.github.resilience4j.springboot3.circuitbreaker.IgnoredException
        retryDummyFeignClient:
          baseConfig: sharedConfig
        retryBackendD:
          baseConfig: sharedConfig

    resilience4j.circuitbreaker:
      circuitBreakerAspectOrder: 400
    104:    public Object retryAroundAdvice(ProceedingJoinPoint proceedingJoinPoint,
    116:        var retry = getOrCreateRetry(methodName, backend, configKey);
    143:    private io.github.resilience4j.retry.Retry getOrCreateRetry(String methodName, String backend, String configKey) {
    145:        var retry = retryRegistry.retry(backend, config);
    179:        return retry.executeCheckedSupplier(proceedingJoinPoint::proceed);
    71:    static IntervalFunction ofRandomized(long intervalMillis, double randomizationFactor) {
    80:    static IntervalFunction ofRandomized(Duration interval, double randomizationFactor) {
    81:        return ofRandomized(interval.toMillis(), randomizationFactor);
    84:    static IntervalFunction ofRandomized(long intervalMillis) {
    85:        return ofRandomized(intervalMillis, DEFAULT_RANDOMIZATION_FACTOR);
    88:    static IntervalFunction ofRandomized(Duration interval) {
    89:        return ofRandomized(interval.toMillis(), DEFAULT_RANDOMIZATION_FACTOR);
    92:    static IntervalFunction ofRandomized() {
    93:        return ofRandomized(DEFAULT_INITIAL_INTERVAL, DEFAULT_RANDOMIZATION_FACTOR);
    96:    static IntervalFunction ofExponentialBackoff(long initialIntervalMillis, double multiplier, long maxIntervalMillis) {
    100:            final long interval = ofExponentialBackoff(initialIntervalMillis, multiplier)
    106:    static IntervalFunction ofExponentialBackoff(Duration initialInterval, double multiplier, Duration maxInterval) {
    107:        return ofExponentialBackoff(initialInterval.toMillis(), multiplier, maxInterval.toMillis());
    110:    static IntervalFunction ofExponentialBackoff(long initialIntervalMillis, double multiplier) {
    114:    static IntervalFunction ofExponentialBackoff(Duration initialInterval, double multiplier) {
    115:        return ofExponentialBackoff(initialInterval.toMillis(), multiplier);
    118:    static IntervalFunction ofExponentialBackoff(long initialIntervalMillis) {
    119:        return ofExponentialBackoff(initialIntervalMillis, DEFAULT_MULTIPLIER);
    122:    static IntervalFunction ofExponentialBackoff(Duration initialInterval) {
    123:        return ofExponentialBackoff(initialInterval.toMillis(), DEFAULT_MULTIPLIER);
    126:    static IntervalFunction ofExponentialBackoff() {
    127:        return ofExponentialBackoff(DEFAULT_INITIAL_INTERVAL, DEFAULT_MULTIPLIER);
    130:    static IntervalFunction ofExponentialRandomBackoff(
    140:            final long interval = ofExponentialRandomBackoff(initialIntervalMillis, multiplier, randomizationFactor)
    146:    static IntervalFunction ofExponentialRandomBackoff(
    161:    static IntervalFunction ofExponentialRandomBackoff(
    167:        return ofExponentialRandomBackoff(initialInterval.toMillis(), multiplier,
    171:    static IntervalFunction ofExponentialRandomBackoff(
    176:        return ofExponentialRandomBackoff(initialInterval.toMillis(), multiplier,
    180:    static IntervalFunction ofExponentialRandomBackoff(
    185:        return ofExponentialRandomBackoff(initialIntervalMillis, multiplier,
    189:    static IntervalFunction ofExponentialRandomBackoff(
    193:        return ofExponentialRandomBackoff(initialIntervalMillis, multiplier,
    197:    static IntervalFunction ofExponentialRandomBackoff(
    202:        return ofExponentialRandomBackoff(initialInterval.toMillis(), multiplier,
    206:    static IntervalFunction ofExponentialRandomBackoff(
    210:        return ofExponentialRandomBackoff(initialInterval.toMillis(), multiplier,
    214:    static IntervalFunction ofExponentialRandomBackoff(
    217:        return ofExponentialRandomBackoff(initialIntervalMillis, DEFAULT_MULTIPLIER);
    220:    static IntervalFunction ofExponentialRandomBackoff(
    223:        return ofExponentialRandomBackoff(initialInterval.toMillis(), DEFAULT_MULTIPLIER);
    226:    static IntervalFunction ofExponentialRandomBackoff() {
    227:        return ofExponentialRandomBackoff(DEFAULT_INITIAL_INTERVAL, DEFAULT_MULTIPLIER,
    dependencies {
        api(project(":resilience4j-core"))

        testImplementation(libs.vavr)
        testImplementation(project(":resilience4j-test"))
        testImplementation(libs.rxjava2)
        testImplementation(testFixtures(project(":resilience4j-core")))
    }
    ext.moduleName = "io.github.resilience4j.retry"
    ✓ • 809ms

## Assistant

The retry mechanism is configured primarily in **`resilience4j-retry`**, which works independently of a framework. Spring and other integrations translate their settings into this same core implementation.

**1. Retry policy and defaults**

[RetryConfig.java](C:/Users/Adithya/OneDrive/Desktop/test/resilience4j/resilience4j-retry/src/main/java/io/github/resilience4j/retry/RetryConfig.java:39) defines the settings:

| Setting                                | Default                                                | Purpose                                                                      |
| -------------------------------------- | ------------------------------------------------------ | ---------------------------------------------------------------------------- |
| `maxAttempts`                          | `3`                                                    | Total calls, including the initial call—at most two retries                  |
| `waitDuration`                         | `500 ms`                                               | Fixed delay between attempts                                                 |
| `retryOnException` / `retryExceptions` | All exceptions handled by the chosen decorator qualify | Determines which failures to retry                                           |
| `ignoreExceptions`                     | None                                                   | Excludes exceptions; takes priority over retry rules                         |
| `retryOnResult`                        | Unset                                                  | Retries an otherwise successful call when its result matches a predicate     |
| `failAfterMaxAttempts`                 | `false`                                                | Throws `MaxRetriesExceededException` when result-based retries are exhausted |

For exception-based retries, exhausting attempts propagates the last exception regardless of `failAfterMaxAttempts`.

**2. Framework-independent configuration**

A client application can configure retry directly:

```java
RetryConfig config = RetryConfig.custom()
    .maxAttempts(4)
    .waitDuration(Duration.ofMillis(200))
    .retryExceptions(IOException.class)
    .ignoreExceptions(IllegalArgumentException.class)
    .build();

Retry retry = Retry.of("paymentService", config);

String response = retry.executeCheckedSupplier(
    () -> paymentClient.call()
);
```

This allows up to **four calls**, waiting **200 ms** between failed attempts that qualify for retry.

For exponential backoff, replace `waitDuration(...)` with:

```java
.intervalFunction(
    IntervalFunction.ofExponentialBackoff(
        Duration.ofMillis(200), 2.0
    )
)
```

The waits would be 200 ms, 400 ms, and 800 ms. Randomized backoff is also supported.

**3. Where retries actually execute**

The execution flow is:

```text
RetryConfig → Retry instance → decorated operation
            → evaluate exception/result
            → check attempt limit → wait → invoke again
```

- [Retry.java](C:/Users/Adithya/OneDrive/Desktop/test/resilience4j/resilience4j-retry/src/main/java/io/github/resilience4j/retry/Retry.java:146) wraps suppliers, runnables, and asynchronous operations.
- [RetryImpl.java](C:/Users/Adithya/OneDrive/Desktop/test/resilience4j/resilience4j-retry/src/main/java/io/github/resilience4j/retry/internal/RetryImpl.java:73) reads the configuration and implements attempt counting, predicate checks, delays, and events.
- Synchronous retries use `Thread.sleep`; `CompletionStage` retries schedule another attempt using a scheduler.
- [InMemoryRetryRegistry.java](C:/Users/Adithya/OneDrive/Desktop/test/resilience4j/resilience4j-retry/src/main/java/io/github/resilience4j/retry/internal/InMemoryRetryRegistry.java:150) manages named retry instances. Reusing an existing name returns the existing instance, so passing a different configuration does not automatically reconfigure it.

**4. Configuration through Spring Boot**

Spring Boot binds settings under `resilience4j.retry`, declared in [RetryProperties.java](C:/Users/Adithya/OneDrive/Desktop/test/resilience4j/resilience4j-spring-boot3/src/main/java/io/github/resilience4j/springboot3/retry/autoconfigure/RetryProperties.java:27).

```yaml
resilience4j:
  retry:
    instances:
      paymentService:
        maxAttempts: 4
        waitDuration: 200ms
        retryExceptions:
          - java.io.IOException
```

[CommonRetryConfigurationProperties.java](C:/Users/Adithya/OneDrive/Desktop/test/resilience4j/resilience4j-framework-common/src/main/java/io/github/resilience4j/common/retry/configuration/CommonRetryConfigurationProperties.java:93) converts these properties into `RetryConfig`. It supports shared configurations through `baseConfig`, instance overrides, and customizers applied before building the final configuration.

The repository contains concrete Spring Boot examples in [application.yaml](C:/Users/Adithya/OneDrive/Desktop/test/resilience4j/resilience4j-spring-boot3/src/test/resources/application.yaml:5). These are **test configurations**; an SDK consumer supplies its own policy.

This was a source review; no files were changed or tests run.

## User

Now i want you to identify all the issues with the retryConfig validation in the SDK to see what can be improved.

## Assistant

I’ll review validation in the core retry builder and configuration adapters, then check the existing tests for gaps and inconsistent behavior.

## Activity

    $ rg --files -g AGENTS.md; Get-Content resilience4j-core/src/main/java/io/github/resilience4j/core/IntervalFunction.java; Get-Content resilience4j-core/src/main/java/io/github/resilience4j/core/IntervalBiFunction.java; Get-Content resilience4j-retry/src/test/java/io/github/resilience4j/retry/RetryConfigBuilderTest.java
    package io.github.resilience4j.core;

    import java.time.Duration;
    import java.util.function.Function;
    import java.util.stream.LongStream;

    import static io.github.resilience4j.core.IntervalFunctionCompanion.*;
    import static java.util.Objects.requireNonNull;

    /**
     * An IntervalFunction which can be used to calculate the wait interval. The input parameter of the
     * function is the number of attempts (attempt), the output parameter the wait interval in
     * milliseconds. The attempt parameter starts at 1 and increases with every further attempt.
     */
    @FunctionalInterface
    public interface IntervalFunction extends Function<Integer, Long> {

        long DEFAULT_INITIAL_INTERVAL = 500;
        double DEFAULT_MULTIPLIER = 1.5;
        double DEFAULT_RANDOMIZATION_FACTOR = 0.5;

        /**
         * Creates an IntervalFunction which returns a fixed default interval of 500 [ms].
         *
         * @return returns an IntervalFunction which returns a fixed default interval of 500 [ms]
         */
        static IntervalFunction ofDefaults() {
            return of(DEFAULT_INITIAL_INTERVAL);
        }

        static IntervalFunction of(long intervalMillis, Function<Long, Long> backoffFunction) {
            checkInterval(intervalMillis);
            requireNonNull(backoffFunction);

            return (attempt) -> {
                checkAttempt(attempt);
                return LongStream.iterate(intervalMillis, n -> backoffFunction.apply(n)).skip(attempt - 1L).findFirst().getAsLong();
            };
        }

        static IntervalFunction of(Duration interval, Function<Long, Long> backoffFunction) {
            return of(interval.toMillis(), backoffFunction);
        }


        /**
         * Creates an IntervalFunction which returns a fixed interval in milliseconds.
         *
         * @param intervalMillis the interval in milliseconds
         * @return an IntervalFunction which returns a fixed interval in milliseconds.
         */
        static IntervalFunction of(long intervalMillis) {
            checkInterval(intervalMillis);
            return attempt -> {
                checkAttempt(attempt);
                return intervalMillis;
            };
        }

        /**
         * Creates an IntervalFunction which returns a fixed interval specified by a given {@link Duration}.
         *
         * @param interval the interval
         * @return an IntervalFunction which returns a fixed interval specified by a given {@link Duration}.
         */
        static IntervalFunction of(Duration interval) {
            return of(interval.toMillis());
        }


        static IntervalFunction ofRandomized(long intervalMillis, double randomizationFactor) {
            checkInterval(intervalMillis);
            checkRandomizationFactor(randomizationFactor);
            return attempt -> {
                checkAttempt(attempt);
                return (long) randomize(intervalMillis, randomizationFactor);
            };
        }

        static IntervalFunction ofRandomized(Duration interval, double randomizationFactor) {
            return ofRandomized(interval.toMillis(), randomizationFactor);
        }

        static IntervalFunction ofRandomized(long intervalMillis) {
            return ofRandomized(intervalMillis, DEFAULT_RANDOMIZATION_FACTOR);
        }

        static IntervalFunction ofRandomized(Duration interval) {
            return ofRandomized(interval.toMillis(), DEFAULT_RANDOMIZATION_FACTOR);
        }

        static IntervalFunction ofRandomized() {
            return ofRandomized(DEFAULT_INITIAL_INTERVAL, DEFAULT_RANDOMIZATION_FACTOR);
        }

        static IntervalFunction ofExponentialBackoff(long initialIntervalMillis, double multiplier, long maxIntervalMillis) {
            checkInterval(maxIntervalMillis);
            return attempt -> {
                checkAttempt(attempt);
                final long interval = ofExponentialBackoff(initialIntervalMillis, multiplier)
                    .apply(attempt);
                return Math.min(interval, maxIntervalMillis);
            };
        }

        static IntervalFunction ofExponentialBackoff(Duration initialInterval, double multiplier, Duration maxInterval) {
            return ofExponentialBackoff(initialInterval.toMillis(), multiplier, maxInterval.toMillis());
        }

        static IntervalFunction ofExponentialBackoff(long initialIntervalMillis, double multiplier) {
            return of(initialIntervalMillis, x -> (long) (x * multiplier));
        }

        static IntervalFunction ofExponentialBackoff(Duration initialInterval, double multiplier) {
            return ofExponentialBackoff(initialInterval.toMillis(), multiplier);
        }

        static IntervalFunction ofExponentialBackoff(long initialIntervalMillis) {
            return ofExponentialBackoff(initialIntervalMillis, DEFAULT_MULTIPLIER);
        }

        static IntervalFunction ofExponentialBackoff(Duration initialInterval) {
            return ofExponentialBackoff(initialInterval.toMillis(), DEFAULT_MULTIPLIER);
        }

        static IntervalFunction ofExponentialBackoff() {
            return ofExponentialBackoff(DEFAULT_INITIAL_INTERVAL, DEFAULT_MULTIPLIER);
        }

        static IntervalFunction ofExponentialRandomBackoff(
            long initialIntervalMillis,
            double multiplier,
            double randomizationFactor,
            long maxIntervalMillis
        ) {
            checkInterval(maxIntervalMillis);
            checkRandomizationFactor(randomizationFactor);
            return attempt -> {
                checkAttempt(attempt);
                final long interval = ofExponentialRandomBackoff(initialIntervalMillis, multiplier, randomizationFactor)
                    .apply(attempt);
                return Math.min(interval, maxIntervalMillis);
            };
        }

        static IntervalFunction ofExponentialRandomBackoff(
            long initialIntervalMillis,
            double multiplier,
            double randomizationFactor
        ) {
            checkInterval(initialIntervalMillis);
            checkRandomizationFactor(randomizationFactor);
            return attempt -> {
                checkAttempt(attempt);
                final long interval = of(initialIntervalMillis, x -> (long) (x * multiplier))
                    .apply(attempt);
                return (long) randomize(interval, randomizationFactor);
            };
        }

        static IntervalFunction ofExponentialRandomBackoff(
            Duration initialInterval,
            double multiplier,
            double randomizationFactor,
            Duration maxInterval
        ) {
            return ofExponentialRandomBackoff(initialInterval.toMillis(), multiplier,
                randomizationFactor, maxInterval.toMillis());
        }

        static IntervalFunction ofExponentialRandomBackoff(
            Duration initialInterval,
            double multiplier,
            double randomizationFactor
        ) {
            return ofExponentialRandomBackoff(initialInterval.toMillis(), multiplier,
                randomizationFactor);
        }

        static IntervalFunction ofExponentialRandomBackoff(
            long initialIntervalMillis,
            double multiplier,
            long maxIntervalMillis
        ) {
            return ofExponentialRandomBackoff(initialIntervalMillis, multiplier,
                DEFAULT_RANDOMIZATION_FACTOR, maxIntervalMillis);
        }

        static IntervalFunction ofExponentialRandomBackoff(
            long initialIntervalMillis,
            double multiplier
        ) {
            return ofExponentialRandomBackoff(initialIntervalMillis, multiplier,
                DEFAULT_RANDOMIZATION_FACTOR);
        }

        static IntervalFunction ofExponentialRandomBackoff(
            Duration initialInterval,
            double multiplier,
            Duration maxInterval
        ) {
            return ofExponentialRandomBackoff(initialInterval.toMillis(), multiplier,
                DEFAULT_RANDOMIZATION_FACTOR, maxInterval.toMillis());
        }

        static IntervalFunction ofExponentialRandomBackoff(
            Duration initialInterval,
            double multiplier
        ) {
            return ofExponentialRandomBackoff(initialInterval.toMillis(), multiplier,
                DEFAULT_RANDOMIZATION_FACTOR);
        }

        static IntervalFunction ofExponentialRandomBackoff(
            long initialIntervalMillis
        ) {
            return ofExponentialRandomBackoff(initialIntervalMillis, DEFAULT_MULTIPLIER);
        }

        static IntervalFunction ofExponentialRandomBackoff(
            Duration initialInterval
        ) {
            return ofExponentialRandomBackoff(initialInterval.toMillis(), DEFAULT_MULTIPLIER);
        }

        static IntervalFunction ofExponentialRandomBackoff() {
            return ofExponentialRandomBackoff(DEFAULT_INITIAL_INTERVAL, DEFAULT_MULTIPLIER,
                DEFAULT_RANDOMIZATION_FACTOR);
        }

    }

    final class IntervalFunctionCompanion {

        private IntervalFunctionCompanion() {
        }

        @SuppressWarnings("squid:S2245") // this is not security-sensitive code
        static double randomize(final double current, final double randomizationFactor) {
            final double delta = randomizationFactor * current;
            final double min = current - delta;
            final double max = current + delta;
            final double randomizedValue = min + (Math.random() * (max - min + 1));

            return Math.max(1.0, randomizedValue);
        }

        static void checkInterval(long intervalMillis) {
            if (intervalMillis < 1) {
                throw new IllegalArgumentException(
                    "Illegal argument interval: " + intervalMillis + " millis is less than 1");
            }
        }

        static void checkRandomizationFactor(double randomizationFactor) {
            if (randomizationFactor < 0.0 || randomizationFactor > 1.0) {
                throw new IllegalArgumentException(
                    "Illegal argument randomizationFactor: " + randomizationFactor);
            }
        }

        static void checkAttempt(long attempt) {
            if (attempt < 1) {
                throw new IllegalArgumentException("Illegal argument attempt: " + attempt);
            }
        }
    }
    package io.github.resilience4j.core;

    import io.github.resilience4j.core.functions.Either;

    import java.util.function.BiFunction;

    /**
     * An IntervalBiFunction which can be used to calculate the wait interval. The input parameters of the bi
     * function is the number of attempts (attempt) and either result or exception, the output parameter is the wait interval in
     * milliseconds. The attempt parameter starts at 1 and increases with every further attempt.
     */
    @FunctionalInterface
    public interface IntervalBiFunction<T> extends BiFunction<Integer, Either<Throwable, T>, Long> {

        static <T> IntervalBiFunction<T> ofIntervalFunction(IntervalFunction f) {
            return (attempt, either) -> f.apply(attempt);
        }
    }
    /*
     *
     *  Copyright 2026 Robert Winkler
     *
     *  Licensed under the Apache License, Version 2.0 (the "License");
     *  you may not use this file except in compliance with the License.
     *  You may obtain a copy of the License at
     *
     *         http://www.apache.org/licenses/LICENSE-2.0
     *
     *  Unless required by applicable law or agreed to in writing, software
     *  distributed under the License is distributed on an "AS IS" BASIS,
     *  WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
     *  See the License for the specific language governing permissions and
     *  limitations under the License.
     *
     *
     */
    package io.github.resilience4j.retry;

    import io.github.resilience4j.core.IntervalBiFunction;
    import io.github.resilience4j.core.IntervalFunction;
    import org.junit.jupiter.api.Test;

    import java.time.Duration;
    import java.util.function.BiConsumer;
    import java.util.function.Predicate;

    import static org.assertj.core.api.Assertions.assertThat;
    import static org.assertj.core.api.Assertions.assertThatThrownBy;
    import static org.assertj.core.api.BDDAssertions.then;

    class RetryConfigBuilderTest {

        private static final Predicate<Throwable> TEST_PREDICATE = e -> "test".equals(e.getMessage());

        @Test
        void zeroMaxAttemptsShouldFail() {
            assertThatThrownBy(() -> RetryConfig.custom().maxAttempts(0).build())
                .isInstanceOf(IllegalArgumentException.class);
        }

        @Test
        void zeroWaitInterval() {
            final RetryConfig config = RetryConfig.custom().waitDuration(Duration.ofMillis(0)).build();
            assertThat(config.getIntervalBiFunction().apply(1, null)).isZero();
        }

        @Test
        void waitIntervalUnderTenMillisShouldSucceed() {
            RetryConfig config = RetryConfig.custom().waitDuration(Duration.ofMillis(5)).build();
            assertThat(config.getIntervalBiFunction().apply(1, null)).isEqualTo(5L);
        }

        @Test
        void waitIntervalUnderZeroShouldFail() {
            assertThatThrownBy(() -> RetryConfig.custom().waitDuration(Duration.ofMillis(-1)).build())
                .isInstanceOf(IllegalArgumentException.class);
        }

        @Test
        void waitIntervalOfTenMillisShouldSucceed() {
            RetryConfig config = RetryConfig.custom().waitDuration(Duration.ofMillis(10)).build();
            assertThat(config).isNotNull();
        }

        @Test
        void testCreateFromConfigurationWithNoPredicateCalculations() {
            RetryConfig config = RetryConfig
                .from(RetryConfig.custom().retryOnException(e -> e instanceof IllegalArgumentException)
                    .build()).build();
            assertThat(config).isNotNull();
            assertThat(config.getExceptionPredicate().test(new IllegalArgumentException())).isTrue();
            assertThat(config.getExceptionPredicate().test(new IllegalStateException())).isFalse();
        }

        @Test
        void testCreateFromConfigurationShouldCopyIntervalBiFunction() {
            IntervalBiFunction<Object> biFunction = IntervalBiFunction.ofIntervalFunction(IntervalFunction.ofDefaults());
            RetryConfig config = RetryConfig
                .from(RetryConfig.custom()
                    .intervalBiFunction(biFunction)
                    .build()).build();
            assertThat(config).isNotNull();
            assertThat(config.getIntervalBiFunction()).isNotNull();
            assertThat(config.getIntervalBiFunction()).isEqualTo(biFunction);
        }

        @Test
        void testCreateFromConfigurationShouldUseIntervalFunction() {
            RetryConfig config = RetryConfig
                .from(RetryConfig.custom()
                    .intervalFunction(IntervalFunction.of(100L))
                    .build()).build();
            assertThat(config).isNotNull();
            assertThat(config.getIntervalBiFunction()).isNotNull();
            assertThat(config.getIntervalBiFunction().apply(1, null)).isEqualTo(100L);
        }

        @Test
        void testCreateFromDefaultConfigurationShouldUseIntervalFunction() {
            RetryConfig baseConfig = RetryConfig.ofDefaults();
            RetryConfig retryConfig = RetryConfig.from(baseConfig)
                .intervalFunction(IntervalFunction.of(100L))
                .build();

            assertThat(retryConfig).isNotNull();
            assertThat(retryConfig.getIntervalBiFunction()).isNotNull();
            assertThat(retryConfig.getIntervalFunction().apply(1)).isEqualTo(100L);
        }

        @Test
        void testConsumeResultBeforeRetryAttemptCanBeConfigured(){
            BiConsumer<Integer, String> biConsumer = (attempt, resultObject) -> {};
            RetryConfig.Builder<String> builder = RetryConfig.custom();
            RetryConfig retryConfig = builder.consumeResultBeforeRetryAttempt(biConsumer).build();

            assertThat(retryConfig).isNotNull();
            assertThat(retryConfig.getConsumeResultBeforeRetryAttempt()).isNotNull();
            assertThat(retryConfig.getConsumeResultBeforeRetryAttempt()).isEqualTo(biConsumer);
        }

        @Test
        void waitIntervalOverTenMillisShouldSucceed() {
            RetryConfig config = RetryConfig.custom().waitDuration(Duration.ofSeconds(10)).build();
            assertThat(config).isNotNull();
        }

        @Test()
        void shouldUseIgnoreExceptionToBuildPredicate() {
            RetryConfig retryConfig = RetryConfig.custom()
                .ignoreExceptions(RuntimeException.class, ExtendsExtendsException.class).build();
            final Predicate<? super Throwable> failurePredicate = retryConfig.getExceptionPredicate();
            then(failurePredicate.test(new Exception())).isTrue(); // not explicitly excluded
            then(failurePredicate.test(new ExtendsError())).isTrue(); // not explicitly excluded
            then(failurePredicate.test(new ExtendsException()))
                .isTrue(); // not explicitly excluded
            then(failurePredicate.test(new ExtendsException2()))
                .isTrue(); // not explicitly excluded
            then(failurePredicate.test(new RuntimeException())).isFalse(); // explicitly excluded
            then(failurePredicate.test(new ExtendsRuntimeException()))
                .isFalse(); // inherits excluded from ExtendsException
            then(failurePredicate.test(new ExtendsExtendsException()))
                .isFalse(); // explicitly excluded
        }

        @Test()
        void shouldUseRecordExceptionToBuildPredicate() {
            RetryConfig retryConfig = RetryConfig.custom()
                .retryExceptions(RuntimeException.class, ExtendsExtendsException.class).build();
            final Predicate<? super Throwable> failurePredicate = retryConfig.getExceptionPredicate();
            then(failurePredicate.test(new Exception())).isFalse(); // not explicitly included
            then(failurePredicate.test(new ExtendsError())).isFalse(); // not explicitly included
            then(failurePredicate.test(new ExtendsException()))
                .isFalse(); // not explicitly included
            then(failurePredicate.test(new ExtendsException2()))
                .isFalse(); // not explicitly included
            then(failurePredicate.test(new RuntimeException())).isTrue(); // explicitly included
            then(failurePredicate.test(new ExtendsRuntimeException()))
                .isTrue(); // inherits included from ExtendsException
            then(failurePredicate.test(new ExtendsExtendsException()))
                .isTrue(); // explicitly included
        }

        @Test()
        void shouldUseIgnoreExceptionOverRecordToBuildPredicate() {
            RetryConfig retryConfig = RetryConfig.custom()
                .retryExceptions(RuntimeException.class, ExtendsExtendsException.class)
                .ignoreExceptions(ExtendsException.class, ExtendsRuntimeException.class)
                .build();
            final Predicate<? super Throwable> failurePredicate = retryConfig.getExceptionPredicate();
            then(failurePredicate.test(new Exception())).isFalse(); // not explicitly included
            then(failurePredicate.test(new ExtendsError())).isFalse(); // not explicitly included
            then(failurePredicate.test(new ExtendsException()))
                .isFalse();  // explicitly excluded
            then(failurePredicate.test(new ExtendsException2()))
                .isFalse(); // not explicitly included
            then(failurePredicate.test(new RuntimeException())).isTrue(); // explicitly included
            then(failurePredicate.test(new ExtendsRuntimeException()))
                .isFalse(); // explicitly excluded
            then(failurePredicate.test(new ExtendsExtendsException()))
                .isFalse(); // inherits excluded from ExtendsException
        }

        @Test()
        void shouldUseBothRecordToBuildPredicate() {
            RetryConfig retryConfig = RetryConfig.custom()
                .retryOnException(TEST_PREDICATE) //1
                .retryExceptions(RuntimeException.class, ExtendsExtendsException.class) //2
                .ignoreExceptions(ExtendsException.class, ExtendsRuntimeException.class) //3
                .build();
            final Predicate<? super Throwable> failurePredicate = retryConfig.getExceptionPredicate();
            then(failurePredicate.test(new Exception())).isFalse(); // not explicitly included
            then(failurePredicate.test(new Exception("test")))
                .isTrue(); // explicitly included by 1
            then(failurePredicate.test(new ExtendsError())).isFalse(); // ot explicitly included
            then(failurePredicate.test(new ExtendsException()))
                .isFalse();  // explicitly excluded by 3
            then(failurePredicate.test(new ExtendsException("test")))
                .isFalse();  // explicitly excluded by 3 even if included by 1
            then(failurePredicate.test(new ExtendsException2()))
                .isFalse(); // not explicitly included
            then(failurePredicate.test(new RuntimeException()))
                .isTrue(); // explicitly included by 2
            then(failurePredicate.test(new ExtendsRuntimeException()))
                .isFalse(); // explicitly excluded by 3
            then(failurePredicate.test(new ExtendsExtendsException()))
                .isFalse(); // inherits excluded from ExtendsException by 3
        }

        @Test()
        void shouldBuilderCreateConfigEveryTime() {
            final RetryConfig.Builder<Object> builder = RetryConfig.custom();
            builder.maxAttempts(5);
            final RetryConfig config1 = builder.build();
            builder.maxAttempts(3);
            final RetryConfig config2 = builder.build();
            assertThat(config2.getMaxAttempts()).isEqualTo(3);
            assertThat(config1.getMaxAttempts()).isEqualTo(5);
        }

        @Test()
        void intervalFunctionClearIntervalBiFunction() {
            IntervalBiFunction<Object> biFunction = (attempt, either) -> 100L;
            IntervalFunction function = IntervalFunction.ofDefaults();
            RetryConfig config = RetryConfig.custom().intervalBiFunction(biFunction)
                    .intervalFunction(function)
                    .build();
            assertThat(config).isNotNull();
            assertThat(config.getIntervalFunction()).isEqualTo(function);
            assertThat(config.getIntervalBiFunction()).isNotEqualTo(biFunction);
        }

        @Test
        void intervalBiFunctionClearIntervalFunction() {
            IntervalBiFunction<Object> biFunction = (attempt, either) -> 100L;
            IntervalFunction function = IntervalFunction.ofDefaults();
            RetryConfig config = RetryConfig.custom().intervalFunction(function)
                    .intervalBiFunction(biFunction)
                    .build();
            assertThat(config).isNotNull();
            assertThat(config.getIntervalFunction()).isNull();
            assertThat(config.getIntervalFunction()).isNotEqualTo(function);
            assertThat(config.getIntervalBiFunction()).isEqualTo(biFunction);
        }

        @Test
        void shouldUseDefaultIntervalFunction() {
            RetryConfig retryConfig = RetryConfig.ofDefaults();

            assertThat(retryConfig.getIntervalFunction()).isNotNull();
            assertThat(retryConfig.getIntervalBiFunction()).isNotNull();
            assertThat(retryConfig.getIntervalBiFunction().apply(1, null)).isEqualTo(IntervalFunction.ofDefaults().apply(1));
        }

        @Test
        void shouldUseSetIntervalFunction() {
            RetryConfig retryConfig = RetryConfig.custom()
                .intervalFunction(IntervalFunction.of(100L))
                .build();

            assertThat(retryConfig.getIntervalFunction()).isNotNull();
            assertThat(retryConfig.getIntervalBiFunction()).isNotNull();
            assertThat(retryConfig.getIntervalBiFunction().apply(1, null)).isEqualTo(100L);
        }

        @Test
        void shouldUseSetIntervalBiFunction() {
            RetryConfig retryConfig = RetryConfig.custom()
                .intervalBiFunction(IntervalBiFunction.ofIntervalFunction(IntervalFunction.of(105L)))
                .build();

            assertThat(retryConfig.getIntervalFunction()).isNull();
            assertThat(retryConfig.getIntervalBiFunction()).isNotNull();
            assertThat(retryConfig.getIntervalBiFunction().apply(1, null)).isEqualTo(105L);
        }

        private static class ExtendsException extends Exception {

            ExtendsException() {
            }

            ExtendsException(String message) {
                super(message);
            }
        }

        private static class ExtendsRuntimeException extends RuntimeException {

        }

        private static class ExtendsExtendsException extends ExtendsException {

        }

        private static class ExtendsException2 extends Exception {

        }

        private static class ExtendsError extends Error {

        }

    }
    ✓ • 884ms

## Activity

    $ Get-Content resilience4j-framework-common/src/main/java/io/github/resilience4j/common/retry/configuration/CommonRetryConfigurationProperties.java; Get-Content resilience4j-commons-configuration/src/main/java/io/github/resilience4j/commons/configuration/retry/configure/CommonsConfigurationRetryConfiguration.java; Get-Content resilience4j-core/src/main/java/io/github/resilience4j/core/ConfigUtils.java; java -version; rg -n 'NaN|Infinity|null|negative|Zero|zero|Exponential|Random|baseConfig|circular' resilience4j-framework-common/src/test/java/io/github/resilience4j/common/retry/configuration/* resilience4j-core/src/test/java/io/github/resilience4j/core/IntervalFunctionTest.java
    /*
     * Copyright 2019 Dan Maas, Mahmoud Romeh
     *
     * Licensed under the Apache License, Version 2.0 (the "License");
     * you may not use this file except in compliance with the License.
     * You may obtain a copy of the License at
     *
     *        http://www.apache.org/licenses/LICENSE-2.0
     *
     * Unless required by applicable law or agreed to in writing, software
     * distributed under the License is distributed on an "AS IS" BASIS,
     * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
     * See the License for the specific language governing permissions and
     * limitations under the License.
     */
    package io.github.resilience4j.common.retry.configuration;

    import io.github.resilience4j.common.CommonProperties;
    import io.github.resilience4j.common.CompositeCustomizer;
    import io.github.resilience4j.common.utils.ConfigUtils;
    import io.github.resilience4j.core.*;
    import io.github.resilience4j.core.lang.Nullable;
    import io.github.resilience4j.retry.RetryConfig;

    import java.time.Duration;
    import java.util.HashMap;
    import java.util.Map;
    import java.util.Objects;
    import java.util.function.BiConsumer;
    import java.util.function.Predicate;

    import static io.github.resilience4j.retry.RetryConfig.custom;
    import static io.github.resilience4j.retry.RetryConfig.from;

    /**
     * Main spring properties for retry configuration
     */
    public class CommonRetryConfigurationProperties extends CommonProperties {

        private static final String DEFAULT = "default";
        private final Map<String, InstanceProperties> instances = new HashMap<>();
        private Map<String, InstanceProperties> configs = new HashMap<>();

        /**
         * @param backend backend name
         * @return the retry configuration
         */
        public RetryConfig createRetryConfig(String backend,
            CompositeCustomizer<RetryConfigCustomizer> compositeRetryCustomizer) {
            return createRetryConfig(instances.get(backend), compositeRetryCustomizer, backend);
        }

        /**
         * @param backend retry backend name
         * @return the configured spring backend properties
         */
        @Nullable
        public InstanceProperties getBackendProperties(String backend) {
            InstanceProperties instanceProperties = instances.get(backend);
            if (instanceProperties == null) {
                instanceProperties = configs.get(DEFAULT);
            } else if (configs.get(DEFAULT) != null) {
                ConfigUtils.mergePropertiesIfAny(configs.get(DEFAULT), instanceProperties);
            }
            return instanceProperties;
        }

        /**
         * @return the configured retry backend properties
         */
        public Map<String, InstanceProperties> getInstances() {
            return instances;
        }

        /**
         * For backwards compatibility when setting backends in configuration properties.
         */
        public Map<String, InstanceProperties> getBackends() {
            return instances;
        }

        /**
         * @return common configuration for retry backend
         */
        public Map<String, InstanceProperties> getConfigs() {
            return configs;
        }

        /**
         * @param instanceProperties the retry backend spring properties
         * @return the retry configuration
         */
        public RetryConfig createRetryConfig(@Nullable InstanceProperties instanceProperties,
            CompositeCustomizer<RetryConfigCustomizer> compositeRetryCustomizer, String instanceName) {
            RetryConfig baseConfig = null;
            if (instanceProperties != null && StringUtils.isNotEmpty(instanceProperties.getBaseConfig())) {
                InstanceProperties baseProperties = configs.get(instanceProperties.getBaseConfig());
                if (baseProperties == null) {
                    throw new ConfigurationNotFoundException(instanceProperties.getBaseConfig());
                }
                ConfigUtils.mergePropertiesIfAny(baseProperties, instanceProperties);
                baseConfig = createRetryConfig(baseProperties, compositeRetryCustomizer, instanceProperties.getBaseConfig());
            } else if (!instanceName.equals(DEFAULT) && configs.get(DEFAULT) != null) {
                if (instanceProperties != null) {
                    ConfigUtils.mergePropertiesIfAny(configs.get(DEFAULT), instanceProperties);
                }
                baseConfig = createRetryConfig(configs.get(DEFAULT), compositeRetryCustomizer, DEFAULT);
            }
            return buildConfig(baseConfig != null ? from(baseConfig) : custom(), instanceProperties, compositeRetryCustomizer, instanceName);
        }

        /**
         * @param properties the configured spring backend properties
         * @return retry config builder instance
         */
        @SuppressWarnings("unchecked")
        private RetryConfig buildConfig(RetryConfig.Builder builder,
                                        @Nullable InstanceProperties properties,
                                        CompositeCustomizer<RetryConfigCustomizer> compositeRetryCustomizer,
                                        String backend) {
            if (properties != null) {
                configureRetryIntervalFunction(properties, builder);

                if (properties.getMaxAttempts() != null && properties.getMaxAttempts() != 0) {
                    builder.maxAttempts(properties.getMaxAttempts());
                }

                if (properties.getRetryExceptionPredicate() != null) {
                    Predicate<Throwable> predicate = ClassUtils
                        .instantiatePredicateClass(properties.getRetryExceptionPredicate());
                    builder.retryOnException(predicate);
                }

                if (properties.getIgnoreExceptions() != null) {
                    builder.ignoreExceptions(properties.getIgnoreExceptions());
                }

                if (properties.getRetryExceptions() != null) {
                    builder.retryExceptions(properties.getRetryExceptions());
                }

                if (properties.getResultPredicate() != null) {
                    Predicate<Object> predicate = ClassUtils
                        .instantiatePredicateClass(properties.getResultPredicate());
                    builder.retryOnResult(predicate);
                }

                if(properties.getConsumeResultBeforeRetryAttempt() != null){
                    BiConsumer<Integer, Object> biConsumer = ClassUtils.instantiateBiConsumer(properties.getConsumeResultBeforeRetryAttempt());
                    builder.consumeResultBeforeRetryAttempt(biConsumer);
                }

                if (properties.getIntervalBiFunction() != null) {
                    IntervalBiFunction<Object> intervalBiFunction = ClassUtils
                        .instantiateIntervalBiFunctionClass(properties.getIntervalBiFunction());
                    builder.intervalBiFunction(intervalBiFunction);
                }
                if(properties.getFailAfterMaxAttempts() != null) {
                    builder.failAfterMaxAttempts(properties.getFailAfterMaxAttempts());
                }
            }

            compositeRetryCustomizer.getCustomizer(backend)
                .ifPresent(customizer -> customizer.customize(builder));

            return builder.build();
        }

        /**
         * decide which retry delay policy will be configured based into the configured properties
         *
         * @param properties the backend retry properties
         * @param builder    the retry config builder
         */
        private void configureRetryIntervalFunction(InstanceProperties properties, RetryConfig.Builder<Object> builder) {
            // these take precedence over deprecated properties. Setting one or the other will still work.
            Duration waitDuration = properties.getWaitDuration();
            if (waitDuration != null && waitDuration.toMillis() >= 0) {
                if (Boolean.TRUE.equals(properties.getEnableExponentialBackoff()) &&
                    Boolean.TRUE.equals(properties.getEnableRandomizedWait())) {
                    configureExponentialBackoffAndRandomizedWait(properties, builder);
                } else if (Boolean.TRUE.equals(properties.getEnableExponentialBackoff())) {
                    configureExponentialBackoff(properties, builder);
                } else if (Boolean.TRUE.equals(properties.getEnableRandomizedWait())) {
                    configureRandomizedWait(properties, builder);
                } else {
                    builder.waitDuration(waitDuration);
                }
            }
        }

        private void configureExponentialBackoffAndRandomizedWait(InstanceProperties properties, RetryConfig.Builder<Object> builder) {
            Duration waitDuration = properties.getWaitDuration();
            Double backoffMultiplier = properties.getExponentialBackoffMultiplier();
            Double randomizedWaitFactor = properties.getRandomizedWaitFactor();
            Duration maxWaitDuration = properties.getExponentialMaxWaitDuration();
            if (maxWaitDuration != null &&
                randomizedWaitFactor != null &&
                backoffMultiplier != null) {
                withIntervalBiFunction(builder,
                        IntervalFunction.ofExponentialRandomBackoff(waitDuration, backoffMultiplier, randomizedWaitFactor, maxWaitDuration));
            } else if (randomizedWaitFactor != null &&
                backoffMultiplier != null) {
                withIntervalBiFunction(builder,
                        IntervalFunction.ofExponentialRandomBackoff(waitDuration, backoffMultiplier, randomizedWaitFactor));
            } else if (backoffMultiplier != null) {
                withIntervalBiFunction(builder, IntervalFunction.ofExponentialRandomBackoff(waitDuration, backoffMultiplier));
            } else {
                withIntervalBiFunction(builder, IntervalFunction.ofExponentialRandomBackoff(waitDuration));
            }
        }

        private void configureExponentialBackoff(InstanceProperties properties, RetryConfig.Builder<Object> builder) {
            Duration waitDuration = properties.getWaitDuration();
            Double backoffMultiplier = properties.getExponentialBackoffMultiplier();
            Duration maxWaitDuration = properties.getExponentialMaxWaitDuration();
            if (maxWaitDuration != null &&
                backoffMultiplier != null) {
                withIntervalBiFunction(builder, IntervalFunction.ofExponentialBackoff(waitDuration, backoffMultiplier, maxWaitDuration));
            } else if (backoffMultiplier != null) {
                withIntervalBiFunction(builder, IntervalFunction.ofExponentialBackoff(waitDuration, backoffMultiplier));
            } else {
                withIntervalBiFunction(builder, IntervalFunction.ofExponentialBackoff(waitDuration));
            }
        }

        private void configureRandomizedWait(InstanceProperties properties, RetryConfig.Builder<Object> builder) {
            Duration waitDuration = properties.getWaitDuration();
            Double randomizedWaitFactor = properties.getRandomizedWaitFactor();
            if (randomizedWaitFactor != null) {
                withIntervalBiFunction(builder, IntervalFunction.ofRandomized(waitDuration, randomizedWaitFactor));
            } else {
                withIntervalBiFunction(builder, IntervalFunction.ofRandomized(waitDuration));
            }
        }

        private void withIntervalBiFunction(RetryConfig.Builder<Object> builder, IntervalFunction intervalFunction) {
            builder.intervalBiFunction(IntervalBiFunction.ofIntervalFunction(intervalFunction));
        }

        /**
         * Class storing property values for configuring {@link io.github.resilience4j.retry.Retry}
         * instances.
         */
        public static class InstanceProperties {

            /*
             * wait long value for the next try
             */
            @Nullable
            private Duration waitDuration;

            /*
             * retry intervalBiFunction class to be used to calculate wait based on exception or result
             */
            @Nullable
            private Class<? extends IntervalBiFunction<Object>> intervalBiFunction;

            @Nullable
            private Integer maxAttempts;

            /**
             * retry exception predicate class to be used to evaluate the exception to retry or not
             */
            @Nullable
            private Class<? extends Predicate<Throwable>> retryExceptionPredicate;

            /**
             * retry setResultPredicate predicate class to be used to evaluate the result to retry or not
             */
            @Nullable
            private Class<? extends Predicate<Object>> resultPredicate;

            /**
             * class to be used to perform post actions on the object if it needs to be retried
             */
            @Nullable
            private Class<? extends BiConsumer<Integer, Object>> consumeResultBeforeRetryAttempt;

            /**
             * list of retry exception classes
             */
            @Nullable
            private Class<? extends Throwable>[] retryExceptions;

            /**
             * list of retry ignored exception classes
             */
            @Nullable
            private Class<? extends Throwable>[] ignoreExceptions;

            /**
             * event buffer size for generated retry events
             */
            @Nullable
            private Integer eventConsumerBufferSize;

            /**
             * flag to enable Exponential backoff policy or not for retry policy delay
             */
            @Nullable
            private Boolean enableExponentialBackoff;

            /**
             * exponential backoff multiplier value
             */
            private Double exponentialBackoffMultiplier;

            /**
             * exponential max interval value
             */
            private Duration exponentialMaxWaitDuration;

            /**
             * flag to enable randomized delay  policy or not for retry policy delay
             */
            @Nullable
            private Boolean enableRandomizedWait;

            /**
             * randomized delay factor value
             */
            private Double randomizedWaitFactor;

            /**
             * flag to enable explicit MaxRetriesExceededException to be thrown when max retries are exceeded
             */
            @Nullable
            private Boolean failAfterMaxAttempts;

            @Nullable
            private String baseConfig;

            @Nullable
            public Duration getWaitDuration() {
                return waitDuration;
            }

            public InstanceProperties setWaitDuration(Duration waitDuration) {
                Objects.requireNonNull(waitDuration);
                if (waitDuration.isNegative()) {
                    throw new IllegalArgumentException(
                        "Illegal argument waitDuration: " + waitDuration + " is negative");
                }

                this.waitDuration = waitDuration;
                return this;
            }

            @Nullable
            public Class<? extends IntervalBiFunction<Object>> getIntervalBiFunction() {
                return intervalBiFunction;
            }

            public void setIntervalBiFunction(Class<? extends IntervalBiFunction<Object>> intervalBiFunction) {
                this.intervalBiFunction = intervalBiFunction;
            }

            @Nullable
            public Integer getMaxAttempts() {
                return maxAttempts;
            }

            public InstanceProperties setMaxAttempts(Integer maxAttempts) {
                Objects.requireNonNull(maxAttempts);
                if (maxAttempts < 1) {
                    throw new IllegalArgumentException(
                        "maxAttempts must be greater than or equal to 1.");
                }

                this.maxAttempts = maxAttempts;
                return this;
            }

            @Nullable
            public Class<? extends Predicate<Throwable>> getRetryExceptionPredicate() {
                return retryExceptionPredicate;
            }

            public InstanceProperties setRetryExceptionPredicate(
                Class<? extends Predicate<Throwable>> retryExceptionPredicate) {
                this.retryExceptionPredicate = retryExceptionPredicate;
                return this;
            }

            @Nullable
            public Class<? extends Predicate<Object>> getResultPredicate() {
                return resultPredicate;
            }

            public InstanceProperties setResultPredicate(
                Class<? extends Predicate<Object>> resultPredicate) {
                this.resultPredicate = resultPredicate;
                return this;
            }

            @Nullable
            Class<? extends BiConsumer<Integer, Object>> getConsumeResultBeforeRetryAttempt(){
                return consumeResultBeforeRetryAttempt;
            }

            public InstanceProperties setConsumeResultBeforeRetryAttempt(Class<? extends BiConsumer<Integer, Object>> consumer){
                this.consumeResultBeforeRetryAttempt = consumer;
                return this;
            }

            @Nullable
            public Class<? extends Throwable>[] getRetryExceptions() {
                return retryExceptions;
            }

            public InstanceProperties setRetryExceptions(Class<? extends Throwable>[] retryExceptions) {
                this.retryExceptions = retryExceptions;
                return this;
            }

            @Nullable
            public Class<? extends Throwable>[] getIgnoreExceptions() {
                return ignoreExceptions;
            }

            public InstanceProperties setIgnoreExceptions(
                Class<? extends Throwable>[] ignoreExceptions) {
                this.ignoreExceptions = ignoreExceptions;
                return this;
            }

            public Integer getEventConsumerBufferSize() {
                return eventConsumerBufferSize;
            }

            public InstanceProperties setEventConsumerBufferSize(Integer eventConsumerBufferSize) {
                Objects.requireNonNull(eventConsumerBufferSize);
                if (eventConsumerBufferSize < 1) {
                    throw new IllegalArgumentException(
                        "eventConsumerBufferSize must be greater than or equal to 1.");
                }

                this.eventConsumerBufferSize = eventConsumerBufferSize;
                return this;
            }

            public Boolean getEnableExponentialBackoff() {
                return enableExponentialBackoff;
            }

            public InstanceProperties setEnableExponentialBackoff(Boolean enableExponentialBackoff) {
                this.enableExponentialBackoff = enableExponentialBackoff;
                return this;
            }

            @Nullable
            public Double getExponentialBackoffMultiplier() {
                return exponentialBackoffMultiplier;
            }

            public InstanceProperties setExponentialBackoffMultiplier(Double exponentialBackoffMultiplier) {
                if (exponentialBackoffMultiplier <= 0) {
                    throw new IllegalArgumentException(
                        "Illegal argument exponentialBackoffMultiplier: " + exponentialBackoffMultiplier + " is less or equal 0");
                }
                this.exponentialBackoffMultiplier = exponentialBackoffMultiplier;
                return this;
            }

            @Nullable
            public Duration getExponentialMaxWaitDuration() {
                return exponentialMaxWaitDuration;
            }

            public InstanceProperties setExponentialMaxWaitDuration(Duration exponentialMaxWaitDuration) {
                if (exponentialMaxWaitDuration.isNegative()) {
                    throw new IllegalArgumentException(
                        "Illegal argument exponentialMaxWaitDuration: " + exponentialMaxWaitDuration + " is negative");
                }
                this.exponentialMaxWaitDuration = exponentialMaxWaitDuration;
                return this;
            }

            @Nullable
            public Boolean getEnableRandomizedWait() {
                return enableRandomizedWait;
            }

            public InstanceProperties setEnableRandomizedWait(Boolean enableRandomizedWait) {
                this.enableRandomizedWait = enableRandomizedWait;
                return this;
            }

            @Nullable
            public Double getRandomizedWaitFactor() {
                return randomizedWaitFactor;
            }

            public InstanceProperties setRandomizedWaitFactor(Double randomizedWaitFactor) {
                if (randomizedWaitFactor < 0 || randomizedWaitFactor >= 1) {
                    throw new IllegalArgumentException(
                        "Illegal argument randomizedWaitFactor: " + randomizedWaitFactor + " is not in range [0..1)");
                }
                this.randomizedWaitFactor = randomizedWaitFactor;
                return this;
            }

            @Nullable
            public Boolean getFailAfterMaxAttempts() { return failAfterMaxAttempts; }

            public InstanceProperties setFailAfterMaxAttempts(Boolean failAfterMaxAttempts) {
                this.failAfterMaxAttempts = failAfterMaxAttempts;
                return this;
            }

            /**
             * Gets the shared configuration name. If this is set, the configuration builder will use
             * the shared configuration backend over this one.
             *
             * @return The shared configuration name.
             */
            @Nullable
            public String getBaseConfig() {
                return baseConfig;
            }

            /**
             * Sets the shared configuration name. If this is set, the configuration builder will use
             * the shared configuration backend over this one.
             *
             * @param baseConfig The shared configuration name.
             */
            public InstanceProperties setBaseConfig(String baseConfig) {
                this.baseConfig = baseConfig;
                return this;
            }
        }

    }
    /*
     *   Copyright 2023: Deepak Kumar
     *
     *   Licensed under the Apache License, Version 2.0 (the "License");
     *   you may not use this file except in compliance with the License.
     *   You may obtain a copy of the License at
     *
     *          http://www.apache.org/licenses/LICENSE-2.0
     *
     *   Unless required by applicable law or agreed to in writing, software
     *   distributed under the License is distributed on an "AS IS" BASIS,
     *   WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
     *   See the License for the specific language governing permissions and
     *   limitations under the License.
     */

    package io.github.resilience4j.commons.configuration.retry.configure;

    import io.github.resilience4j.common.retry.configuration.CommonRetryConfigurationProperties;
    import io.github.resilience4j.commons.configuration.exception.ConfigParseException;
    import io.github.resilience4j.commons.configuration.util.ClassParseUtil;
    import io.github.resilience4j.commons.configuration.util.Constants;
    import io.github.resilience4j.commons.configuration.util.StringParseUtil;
    import io.github.resilience4j.core.IntervalBiFunction;
    import org.apache.commons.configuration2.Configuration;

    import java.util.HashMap;
    import java.util.Map;
    import java.util.Set;
    import java.util.function.BiConsumer;
    import java.util.function.Function;
    import java.util.function.Predicate;

    public class CommonsConfigurationRetryConfiguration extends CommonRetryConfigurationProperties {
        private static final String RETRY_CONFIGS_PREFIX = "resilience4j.retry.configs";
        private static final String RETRY_INSTANCES_PREFIX = "resilience4j.retry.instances";
        private static final String WAIT_DURATION = "waitDuration";
        private static final String INTERVAL_BI_FUNCTION = "intervalBiFunction";
        private static final String MAX_ATTEMPTS = "maxAttempts";
        private static final String RETRY_EXCEPTION_PREDICATE = "retryExceptionPredicate";
        private static final String RESULT_PREDICATE = "resultPredicate";
        private static final String CONSUME_RESULT_BEFORE_RETRY_ATTEMPT = "consumeResultBeforeRetryAttempt";
        private static final String RETRY_EXCEPTIONS = "retryExceptions";
        private static final String IGNORE_EXCEPTIONS = "ignoreExceptions";
        private static final String EVENT_CONSUMER_BUFFER_SIZE = "eventConsumerBufferSize";
        private static final String ENABLE_EXPO_BACKOFF = "enableExponentialBackoff";
        private static final String EXPO_BACKOFF_MULTIPLIER = "exponentialBackoffMultiplier";
        private static final String EXPO_MAX_WAIT_DURATION = "exponentialMaxWaitDuration";
        private static final String ENABLE_RANDOMIZED_WAIT = "enableRandomizedWait";
        private static final String RANDOMIZED_WAIT_FACTOR = "randomizedWaitFactor";
        private static final String FAIL_AFTER_MAX_ATTEMPTS = "failAfterMaxAttempts";
        private CommonsConfigurationRetryConfiguration(){
        }

        /**
         * Initializes a retry configuration from a {@link Configuration} configuration
         * @param configuration the configuration to read from
         * @return a {@link CommonsConfigurationRetryConfiguration} object
         * @throws ConfigParseException if the configuration is invalid
         */
        public static CommonsConfigurationRetryConfiguration of(final Configuration configuration) throws ConfigParseException {
            CommonsConfigurationRetryConfiguration obj = new CommonsConfigurationRetryConfiguration();
            try{
                obj.getConfigs().putAll(obj.getProperties(configuration.subset(RETRY_CONFIGS_PREFIX)));
                obj.getInstances().putAll(obj.getProperties(configuration.subset(RETRY_INSTANCES_PREFIX)));
                return obj;
            }catch (Exception ex){
                throw new ConfigParseException("Error creating retry configuration", ex);
            }
        }

        private Map<String, InstanceProperties> getProperties(final Configuration configuration) {
            Set<String> uniqueInstances = StringParseUtil.extractUniquePrefixes(configuration.getKeys(), Constants.PROPERTIES_KEY_DELIMITER);
            Map<String, InstanceProperties> instanceConfigsMap = new HashMap<>();
            uniqueInstances.forEach(instance -> {
                instanceConfigsMap.put(instance, mapConfigurationToInstanceProperties.apply(configuration.subset(instance)));
            });
            return instanceConfigsMap;
        }

        private final Function<Configuration, InstanceProperties> mapConfigurationToInstanceProperties = configuration -> {
            InstanceProperties instanceProperties = new InstanceProperties();
            if(configuration.containsKey(Constants.BASE_CONFIG)){
                instanceProperties.setBaseConfig(configuration.getString(Constants.BASE_CONFIG));
            }
            if(configuration.containsKey(WAIT_DURATION)){
                instanceProperties.setWaitDuration(configuration.getDuration(WAIT_DURATION));
            }
            if(configuration.containsKey(INTERVAL_BI_FUNCTION)){
                instanceProperties.setIntervalBiFunction((Class<? extends IntervalBiFunction<Object>>)
                        ClassParseUtil.convertStringToClassType(configuration.getString(INTERVAL_BI_FUNCTION), IntervalBiFunction.class));
            }
            if(configuration.containsKey(MAX_ATTEMPTS)){
                instanceProperties.setMaxAttempts(configuration.getInt(MAX_ATTEMPTS));
            }
            if(configuration.containsKey(RETRY_EXCEPTION_PREDICATE)){
                instanceProperties.setRetryExceptionPredicate((Class<? extends Predicate<Throwable>>)
                        ClassParseUtil.convertStringToClassType(configuration.getString(RETRY_EXCEPTION_PREDICATE), Predicate.class));
            }
            if(configuration.containsKey(RESULT_PREDICATE)){
                instanceProperties.setResultPredicate((Class<? extends Predicate<Object>>)
                        ClassParseUtil.convertStringToClassType(configuration.getString(RESULT_PREDICATE), Predicate.class));
            }
            if(configuration.containsKey(CONSUME_RESULT_BEFORE_RETRY_ATTEMPT)){
                instanceProperties.setConsumeResultBeforeRetryAttempt((Class<? extends BiConsumer<Integer, Object>>)
                        ClassParseUtil.convertStringToClassType(configuration.getString(CONSUME_RESULT_BEFORE_RETRY_ATTEMPT), BiConsumer.class));
            }
            if(configuration.containsKey(RETRY_EXCEPTIONS)){
                instanceProperties.setRetryExceptions(ClassParseUtil.convertStringListToClassTypeArray(
                        configuration.getList(String.class, RETRY_EXCEPTIONS), Throwable.class));
            }
            if(configuration.containsKey(IGNORE_EXCEPTIONS)){
                instanceProperties.setIgnoreExceptions(ClassParseUtil.convertStringListToClassTypeArray(
                        configuration.getList(String.class, IGNORE_EXCEPTIONS), Throwable.class));
            }
            if(configuration.containsKey(EVENT_CONSUMER_BUFFER_SIZE)){
                instanceProperties.setEventConsumerBufferSize(configuration.getInt(EVENT_CONSUMER_BUFFER_SIZE));
            }
            if(configuration.containsKey(ENABLE_EXPO_BACKOFF)){
                instanceProperties.setEnableExponentialBackoff(configuration.getBoolean(ENABLE_EXPO_BACKOFF));
            }
            if(configuration.containsKey(EXPO_BACKOFF_MULTIPLIER)){
                instanceProperties.setExponentialBackoffMultiplier(configuration.getDouble(EXPO_BACKOFF_MULTIPLIER));
            }
            if(configuration.containsKey(EXPO_MAX_WAIT_DURATION)){
                instanceProperties.setExponentialMaxWaitDuration(configuration.getDuration(EXPO_MAX_WAIT_DURATION));
            }
            if(configuration.containsKey(ENABLE_RANDOMIZED_WAIT)){
                instanceProperties.setEnableRandomizedWait(configuration.getBoolean(ENABLE_RANDOMIZED_WAIT));
            }
            if(configuration.containsKey(RANDOMIZED_WAIT_FACTOR)){
                instanceProperties.setRandomizedWaitFactor(configuration.getDouble(RANDOMIZED_WAIT_FACTOR));
            }
            if(configuration.containsKey(FAIL_AFTER_MAX_ATTEMPTS)){
                instanceProperties.setFailAfterMaxAttempts(configuration.getBoolean(FAIL_AFTER_MAX_ATTEMPTS));
            }
            return instanceProperties;
        };
    }
    Get-Content:
    Line |
       2 |  … ation.java; Get-Content resilience4j-core/src/main/java/io/github/res …
         |                ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
         | Cannot find path 'C:\Users\Adithya\OneDrive\Desktop\test\resilience4j\resilience4j-core\src\main\java\io\github\resilience4j\core\ConfigUtils.java' because it does not exist.
    java:
    Line |
       2 |  … /main/java/io/github/resilience4j/core/ConfigUtils.java; java -versio …
         |                                                             ~~~~
         | The term 'java' is not recognized as a name of a cmdlet, function, script file, or executable program.
    Check the spelling of the name, or if a path was included, verify that the path is correct and try again.
    rg: resilience4j-framework-common/src/test/java/io/github/resilience4j/common/retry/configuration/*: The filename, directory name, or volume label syntax is incorrect. (os error 123)
    resilience4j-core/src/test/java/io/github/resilience4j/core/IntervalFunctionTest.java:31:        final Duration negativeDuration = Duration.ofMillis(0);
    resilience4j-core/src/test/java/io/github/resilience4j/core/IntervalFunctionTest.java:32:        final Duration zeroDuration = Duration.ofMillis(0);
    resilience4j-core/src/test/java/io/github/resilience4j/core/IntervalFunctionTest.java:34:        final long negativeInterval = -1;
    resilience4j-core/src/test/java/io/github/resilience4j/core/IntervalFunctionTest.java:35:        final long zeroInterval = 0;
    resilience4j-core/src/test/java/io/github/resilience4j/core/IntervalFunctionTest.java:38:        assertThatThrownBy(() -> IntervalFunction.of(negativeDuration)).isInstanceOf(IllegalArgumentException.class);
    resilience4j-core/src/test/java/io/github/resilience4j/core/IntervalFunctionTest.java:39:        assertThatThrownBy(() -> IntervalFunction.of(zeroDuration)).isInstanceOf(IllegalArgumentException.class);
    resilience4j-core/src/test/java/io/github/resilience4j/core/IntervalFunctionTest.java:41:        assertThatThrownBy(() -> IntervalFunction.of(negativeInterval)).isInstanceOf(IllegalArgumentException.class);
    resilience4j-core/src/test/java/io/github/resilience4j/core/IntervalFunctionTest.java:42:        assertThatThrownBy(() -> IntervalFunction.of(zeroInterval)).isInstanceOf(IllegalArgumentException.class);
    resilience4j-core/src/test/java/io/github/resilience4j/core/IntervalFunctionTest.java:44:        assertThatThrownBy(() -> IntervalFunction.ofExponentialBackoff(positiveDuration, 1, negativeDuration)).isInstanceOf(IllegalArgumentException.class);
    resilience4j-core/src/test/java/io/github/resilience4j/core/IntervalFunctionTest.java:45:        assertThatThrownBy(() -> IntervalFunction.ofExponentialBackoff(positiveDuration, 1, zeroDuration)).isInstanceOf(IllegalArgumentException.class);
    resilience4j-core/src/test/java/io/github/resilience4j/core/IntervalFunctionTest.java:47:        assertThatThrownBy(() -> IntervalFunction.ofExponentialBackoff(positiveInterval, 1, negativeInterval)).isInstanceOf(IllegalArgumentException.class);
    resilience4j-core/src/test/java/io/github/resilience4j/core/IntervalFunctionTest.java:48:        assertThatThrownBy(() -> IntervalFunction.ofExponentialBackoff(positiveInterval, 1, zeroInterval)).isInstanceOf(IllegalArgumentException.class);
    resilience4j-core/src/test/java/io/github/resilience4j/core/IntervalFunctionTest.java:50:        assertThatThrownBy(() -> IntervalFunction.ofExponentialRandomBackoff(positiveDuration, 1, negativeDuration)).isInstanceOf(IllegalArgumentException.class);
    resilience4j-core/src/test/java/io/github/resilience4j/core/IntervalFunctionTest.java:51:        assertThatThrownBy(() -> IntervalFunction.ofExponentialRandomBackoff(positiveDuration, 1, zeroDuration)).isInstanceOf(IllegalArgumentException.class);
    resilience4j-core/src/test/java/io/github/resilience4j/core/IntervalFunctionTest.java:53:        assertThatThrownBy(() -> IntervalFunction.ofExponentialRandomBackoff(positiveInterval, 1, negativeInterval)).isInstanceOf(IllegalArgumentException.class);
    resilience4j-core/src/test/java/io/github/resilience4j/core/IntervalFunctionTest.java:54:        assertThatThrownBy(() -> IntervalFunction.ofExponentialRandomBackoff(positiveInterval, 1, zeroInterval)).isInstanceOf(IllegalArgumentException.class);
    resilience4j-core/src/test/java/io/github/resilience4j/core/IntervalFunctionTest.java:66:        positiveDurations.forEach(IntervalFunction::ofRandomized);
    resilience4j-core/src/test/java/io/github/resilience4j/core/IntervalFunctionTest.java:67:        positiveIntervals.forEach(IntervalFunction::ofRandomized);
    resilience4j-core/src/test/java/io/github/resilience4j/core/IntervalFunctionTest.java:68:        positiveDurations.forEach(IntervalFunction::ofExponentialBackoff);
    resilience4j-core/src/test/java/io/github/resilience4j/core/IntervalFunctionTest.java:69:        positiveIntervals.forEach(IntervalFunction::ofExponentialBackoff);
    resilience4j-core/src/test/java/io/github/resilience4j/core/IntervalFunctionTest.java:70:        positiveDurations.forEach(IntervalFunction::ofExponentialRandomBackoff);
    resilience4j-core/src/test/java/io/github/resilience4j/core/IntervalFunctionTest.java:71:        positiveIntervals.forEach(IntervalFunction::ofExponentialRandomBackoff);
    resilience4j-core/src/test/java/io/github/resilience4j/core/IntervalFunctionTest.java:72:        positiveDurations.forEach(d -> IntervalFunction.ofExponentialBackoff(d, 1, d));
    resilience4j-core/src/test/java/io/github/resilience4j/core/IntervalFunctionTest.java:73:        positiveIntervals.forEach(i -> IntervalFunction.ofExponentialBackoff(i, 1, i));
    resilience4j-core/src/test/java/io/github/resilience4j/core/IntervalFunctionTest.java:74:        positiveDurations.forEach(d -> IntervalFunction.ofExponentialRandomBackoff(d, 1, d));
    resilience4j-core/src/test/java/io/github/resilience4j/core/IntervalFunctionTest.java:75:        positiveIntervals.forEach(i -> IntervalFunction.ofExponentialRandomBackoff(i, 1, i));
    resilience4j-core/src/test/java/io/github/resilience4j/core/IntervalFunctionTest.java:84:            IntervalFunction.ofRandomized(),
    resilience4j-core/src/test/java/io/github/resilience4j/core/IntervalFunctionTest.java:85:            IntervalFunction.ofExponentialBackoff(),
    resilience4j-core/src/test/java/io/github/resilience4j/core/IntervalFunctionTest.java:86:            IntervalFunction.ofExponentialRandomBackoff()
    resilience4j-core/src/test/java/io/github/resilience4j/core/IntervalFunctionTest.java:95:    void shouldPassAttemptGreaterThenZero() {
    resilience4j-core/src/test/java/io/github/resilience4j/core/IntervalFunctionTest.java:98:            IntervalFunction.ofRandomized(),
    resilience4j-core/src/test/java/io/github/resilience4j/core/IntervalFunctionTest.java:99:            IntervalFunction.ofExponentialBackoff(),
    resilience4j-core/src/test/java/io/github/resilience4j/core/IntervalFunctionTest.java:100:            IntervalFunction.ofExponentialRandomBackoff()
    resilience4j-core/src/test/java/io/github/resilience4j/core/IntervalFunctionTest.java:110:    void shouldRejectOutOfBoundsRandomizationFactor() {
    resilience4j-core/src/test/java/io/github/resilience4j/core/IntervalFunctionTest.java:113:        final float negativeFactor = -0.0001f;
    resilience4j-core/src/test/java/io/github/resilience4j/core/IntervalFunctionTest.java:116:        assertThatThrownBy(() -> IntervalFunction.ofRandomized(duration, negativeFactor)).isInstanceOf(IllegalArgumentException.class);
    resilience4j-core/src/test/java/io/github/resilience4j/core/IntervalFunctionTest.java:117:        assertThatThrownBy(() -> IntervalFunction.ofRandomized(duration, greaterThanOneFactor)).isInstanceOf(IllegalArgumentException.class);
    resilience4j-core/src/test/java/io/github/resilience4j/core/IntervalFunctionTest.java:121:    void shouldPassPositiveRandomizationFactor() {
    resilience4j-core/src/test/java/io/github/resilience4j/core/IntervalFunctionTest.java:126:        correctFactors.forEach(v -> IntervalFunction.ofRandomized(duration, v));
    resilience4j-core/src/test/java/io/github/resilience4j/core/IntervalFunctionTest.java:127:        correctFactors.forEach(v -> IntervalFunction.ofExponentialRandomBackoff(duration, multiplier, v));
    resilience4j-core/src/test/java/io/github/resilience4j/core/IntervalFunctionTest.java:137:        IntervalFunction.ofExponentialBackoff(duration, greaterThanOneMultiplier);
    resilience4j-core/src/test/java/io/github/resilience4j/core/IntervalFunctionTest.java:138:        IntervalFunction.ofExponentialRandomBackoff(duration, greaterThanOneMultiplier);
    resilience4j-core/src/test/java/io/github/resilience4j/core/IntervalFunctionTest.java:144:    void generatesRandomizedIntervals() {
    resilience4j-core/src/test/java/io/github/resilience4j/core/IntervalFunctionTest.java:145:        final IntervalFunction f = IntervalFunction.ofRandomized(100, 0.5);
    resilience4j-core/src/test/java/io/github/resilience4j/core/IntervalFunctionTest.java:155:    void generatesExponentialIntervals() {
    resilience4j-core/src/test/java/io/github/resilience4j/core/IntervalFunctionTest.java:156:        final IntervalFunction f = IntervalFunction.ofExponentialBackoff(100, 1.5);
    resilience4j-core/src/test/java/io/github/resilience4j/core/IntervalFunctionTest.java:168:    void generatesCappedExponentialIntervals() {
    resilience4j-core/src/test/java/io/github/resilience4j/core/IntervalFunctionTest.java:169:        final IntervalFunction f = IntervalFunction.ofExponentialBackoff(100, 2, 100_000);
    resilience4j-core/src/test/java/io/github/resilience4j/core/IntervalFunctionTest.java:184:    void generatesExponentialRandomIntervals() {
    resilience4j-core/src/test/java/io/github/resilience4j/core/IntervalFunctionTest.java:185:        final IntervalFunction f = IntervalFunction.ofExponentialRandomBackoff(100, 1.5, 0.5);
    resilience4j-core/src/test/java/io/github/resilience4j/core/IntervalFunctionTest.java:199:    void generatesCappedExponentialRandomIntervals() {
    resilience4j-core/src/test/java/io/github/resilience4j/core/IntervalFunctionTest.java:200:        final IntervalFunction f = IntervalFunction.ofExponentialRandomBackoff(100, 1.5, 0.5,100_000);
    ✗ (1) • 3.84s

## Assistant

I found several gaps: invalid numeric values can reach backoff functions, some configured options are silently ignored, and shared configurations have no cycle detection. Existing tests explicitly support “last interval setting wins,” so I’ll treat that as a design choice rather than a bug. Java is unavailable on this machine, so the findings will be based on source and test inspection.

## Activity

    $ Get-Content resilience4j-framework-common/src/main/java/io/github/resilience4j/common/utils/ConfigUtils.java; Get-Content resilience4j-framework-common/src/main/java/io/github/resilience4j/common/retry/configuration/CommonRetryConfigurationProperties.java | Select-Object -Skip 450 -First 60; rg -n 'null|NaN|Infinity|cycle|circular|Multiplier|MaxWait|Randomized|waitDuration' resilience4j-framework-common/src/test/java/io/github/resilience4j/common/retry/configuration; rg -n 'waitDuration|intervalFunction\(|intervalBiFunction\(|retryExceptions =|ignoreExceptions =|build\(|createExceptionPredicate' resilience4j-retry/src/main/java/io/github/resilience4j/retry/RetryConfig.java; Get-Content resilience4j-core/src/main/java/io/github/resilience4j/core/ClassUtils.java; Get-Content resilience4j-micronaut/src/main/java/io/github/resilience4j/micronaut/retry/RetryProperties.java; rg -n 'intervalBiFunction.apply|interval < 0|sleepFunction.accept' resilience4j-retry/src/main/java/io/github/resilience4j/retry/internal/RetryImpl.java
    /*
     * Copyright 2019 Mahmoud Romeh
     *
     * Licensed under the Apache License, Version 2.0 (the "License");
     * you may not use this file except in compliance with the License.
     * You may obtain a copy of the License at
     *
     *        http://www.apache.org/licenses/LICENSE-2.0
     *
     * Unless required by applicable law or agreed to in writing, software
     * distributed under the License is distributed on an "AS IS" BASIS,
     * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
     * See the License for the specific language governing permissions and
     * limitations under the License.
     */
    package io.github.resilience4j.common.utils;

    import io.github.resilience4j.common.bulkhead.configuration.CommonBulkheadConfigurationProperties;
    import io.github.resilience4j.common.bulkhead.configuration.CommonThreadPoolBulkheadConfigurationProperties;
    import io.github.resilience4j.common.circuitbreaker.configuration.CommonCircuitBreakerConfigurationProperties;
    import io.github.resilience4j.common.micrometer.configuration.CommonTimerConfigurationProperties;
    import io.github.resilience4j.common.ratelimiter.configuration.CommonRateLimiterConfigurationProperties;
    import io.github.resilience4j.common.retry.configuration.CommonRetryConfigurationProperties;
    import io.github.resilience4j.common.timelimiter.configuration.CommonTimeLimiterConfigurationProperties;

    /**
     * resilience4j configuration util
     */
    public class ConfigUtils {

        private ConfigUtils() {
        }

        /**
         * merge only properties that are not part of retry config if any match the conditions of merge
         *
         * @param baseProperties     base config properties
         * @param instanceProperties instance properties
         */
        public static void mergePropertiesIfAny(
            CommonCircuitBreakerConfigurationProperties.InstanceProperties instanceProperties,
            CommonCircuitBreakerConfigurationProperties.InstanceProperties baseProperties) {
            if (instanceProperties.getRegisterHealthIndicator() == null &&
                baseProperties.getRegisterHealthIndicator() != null) {
                instanceProperties.setRegisterHealthIndicator(baseProperties.getRegisterHealthIndicator());
            }
            if (instanceProperties.getAllowHealthIndicatorToFail() == null &&
                baseProperties.getAllowHealthIndicatorToFail() != null) {
                instanceProperties.setAllowHealthIndicatorToFail(baseProperties.getAllowHealthIndicatorToFail());
            }
            if (instanceProperties.getEventConsumerBufferSize() == null &&
                baseProperties.getEventConsumerBufferSize() != null) {
                instanceProperties.setEventConsumerBufferSize(baseProperties.getEventConsumerBufferSize());
            }
            if (instanceProperties.getIgnoreClassBindingExceptions() == null &&
                baseProperties.getIgnoreClassBindingExceptions() != null) {
                instanceProperties.setIgnoreClassBindingExceptions(baseProperties.getIgnoreClassBindingExceptions());
            }
        }

        /**
         * merge only properties that are not part of retry config if any match the conditions of merge
         *
         * @param baseProperties     base config properties
         * @param instanceProperties instance properties
         */
        public static void mergePropertiesIfAny(
            CommonBulkheadConfigurationProperties.InstanceProperties baseProperties,
            CommonBulkheadConfigurationProperties.InstanceProperties instanceProperties) {
            if (instanceProperties.getEventConsumerBufferSize() == null &&
                baseProperties.getEventConsumerBufferSize() != null) {
                    instanceProperties.setEventConsumerBufferSize(baseProperties.getEventConsumerBufferSize());
            }
        }

        /**
         * merge only properties that are not part of retry config if any match the conditions of merge
         *
         * @param baseProperties     base config properties
         * @param instanceProperties instance properties
         */
        public static void mergePropertiesIfAny(
            CommonThreadPoolBulkheadConfigurationProperties.InstanceProperties baseProperties,
            CommonThreadPoolBulkheadConfigurationProperties.InstanceProperties instanceProperties) {
            if (instanceProperties.getEventConsumerBufferSize() == null &&
                baseProperties.getEventConsumerBufferSize() != null) {
                    instanceProperties.setEventConsumerBufferSize(baseProperties.getEventConsumerBufferSize());
            }
        }

        /**
         * merge only properties that are not part of retry config if any match the conditions of merge
         *
         * @param baseProperties     base config properties
         * @param instanceProperties instance properties
         */
        public static void mergePropertiesIfAny(
            CommonRateLimiterConfigurationProperties.InstanceProperties baseProperties,
            CommonRateLimiterConfigurationProperties.InstanceProperties instanceProperties) {
            if (instanceProperties.getRegisterHealthIndicator() == null &&
                baseProperties.getRegisterHealthIndicator() != null) {
                instanceProperties.setRegisterHealthIndicator(baseProperties.getRegisterHealthIndicator());
            }
            if (instanceProperties.getAllowHealthIndicatorToFail() == null &&
                baseProperties.getAllowHealthIndicatorToFail() != null) {
                instanceProperties.setAllowHealthIndicatorToFail(baseProperties.getAllowHealthIndicatorToFail());
            }
            if (instanceProperties.getSubscribeForEvents() == null &&
                baseProperties.getSubscribeForEvents() != null) {
                instanceProperties.setSubscribeForEvents(baseProperties.getSubscribeForEvents());
            }
            if (instanceProperties.getEventConsumerBufferSize() == null &&
                baseProperties.getEventConsumerBufferSize() != null) {
                instanceProperties.setEventConsumerBufferSize(baseProperties.getEventConsumerBufferSize());
            }
        }

        /**
         * merge only properties that are not part of retry config if any match the conditions of merge
         *
         * @param baseProperties     base config properties
         * @param instanceProperties instance properties
         */
        public static void mergePropertiesIfAny(
            CommonRetryConfigurationProperties.InstanceProperties baseProperties,
            CommonRetryConfigurationProperties.InstanceProperties instanceProperties) {
            if (instanceProperties.getEnableExponentialBackoff() == null &&
                baseProperties.getEnableExponentialBackoff() != null) {
                instanceProperties.setEnableExponentialBackoff(baseProperties.getEnableExponentialBackoff());
            }
            if (instanceProperties.getEnableRandomizedWait() == null &&
                baseProperties.getEnableRandomizedWait() != null) {
                instanceProperties.setEnableRandomizedWait(baseProperties.getEnableRandomizedWait());
            }
            if (instanceProperties.getExponentialBackoffMultiplier() == null &&
                baseProperties.getExponentialBackoffMultiplier() != null) {
                instanceProperties.setExponentialBackoffMultiplier(baseProperties.getExponentialBackoffMultiplier());
            }
            if (instanceProperties.getExponentialMaxWaitDuration() == null &&
                baseProperties.getExponentialMaxWaitDuration() != null) {
                instanceProperties.setExponentialMaxWaitDuration(baseProperties.getExponentialMaxWaitDuration());
            }
            if (instanceProperties.getEventConsumerBufferSize() == null &&
                baseProperties.getEventConsumerBufferSize() != null) {
                instanceProperties.setEventConsumerBufferSize(baseProperties.getEventConsumerBufferSize());
            }
        }

        /**
         * merge only properties that are not part of timeLimiter config if any match the conditions of merge
         *
         * @param baseProperties     base config properties
         * @param instanceProperties instance properties
         */
        public static void mergePropertiesIfAny(CommonTimeLimiterConfigurationProperties.InstanceProperties baseProperties,
                                                CommonTimeLimiterConfigurationProperties.InstanceProperties instanceProperties) {
            if (instanceProperties.getEventConsumerBufferSize() == null
                && baseProperties.getEventConsumerBufferSize() != null) {
                instanceProperties.setEventConsumerBufferSize(baseProperties.getEventConsumerBufferSize());
            }
        }

        /**
         * merge only properties that are not part of timer config if any match the conditions of merge
         *
         * @param baseProperties     base config properties
         * @param instanceProperties instance properties
         */
        public static void mergePropertiesIfAny(CommonTimerConfigurationProperties.InstanceProperties baseProperties,
                                                CommonTimerConfigurationProperties.InstanceProperties instanceProperties) {
            if (instanceProperties.getEventConsumerBufferSize() == null
                && baseProperties.getEventConsumerBufferSize() != null) {
                instanceProperties.setEventConsumerBufferSize(baseProperties.getEventConsumerBufferSize());
            }
        }
    }

            @Nullable
            public Double getExponentialBackoffMultiplier() {
                return exponentialBackoffMultiplier;
            }

            public InstanceProperties setExponentialBackoffMultiplier(Double exponentialBackoffMultiplier) {
                if (exponentialBackoffMultiplier <= 0) {
                    throw new IllegalArgumentException(
                        "Illegal argument exponentialBackoffMultiplier: " + exponentialBackoffMultiplier + " is less or equal 0");
                }
                this.exponentialBackoffMultiplier = exponentialBackoffMultiplier;
                return this;
            }

            @Nullable
            public Duration getExponentialMaxWaitDuration() {
                return exponentialMaxWaitDuration;
            }

            public InstanceProperties setExponentialMaxWaitDuration(Duration exponentialMaxWaitDuration) {
                if (exponentialMaxWaitDuration.isNegative()) {
                    throw new IllegalArgumentException(
                        "Illegal argument exponentialMaxWaitDuration: " + exponentialMaxWaitDuration + " is negative");
                }
                this.exponentialMaxWaitDuration = exponentialMaxWaitDuration;
                return this;
            }

            @Nullable
            public Boolean getEnableRandomizedWait() {
                return enableRandomizedWait;
            }

            public InstanceProperties setEnableRandomizedWait(Boolean enableRandomizedWait) {
                this.enableRandomizedWait = enableRandomizedWait;
                return this;
            }

            @Nullable
            public Double getRandomizedWaitFactor() {
                return randomizedWaitFactor;
            }

            public InstanceProperties setRandomizedWaitFactor(Double randomizedWaitFactor) {
                if (randomizedWaitFactor < 0 || randomizedWaitFactor >= 1) {
                    throw new IllegalArgumentException(
                        "Illegal argument randomizedWaitFactor: " + randomizedWaitFactor + " is not in range [0..1)");
                }
                this.randomizedWaitFactor = randomizedWaitFactor;
                return this;
            }

            @Nullable
            public Boolean getFailAfterMaxAttempts() { return failAfterMaxAttempts; }

            public InstanceProperties setFailAfterMaxAttempts(Boolean failAfterMaxAttempts) {
                this.failAfterMaxAttempts = failAfterMaxAttempts;
                return this;
            }
    resilience4j-framework-common/src/test/java/io/github/resilience4j/common/retry/configuration\CommonRetryConfigurationPropertiesTest.java:34:    private static final Consumer<CommonRetryConfigurationProperties.InstanceProperties> WITH_BACKOFF_MULTIPLIER = instanceProperties -> instanceProperties.setExponentialBackoffMultiplier(2.0);
    resilience4j-framework-common/src/test/java/io/github/resilience4j/common/retry/configuration\CommonRetryConfigurationPropertiesTest.java:35:    private static final Consumer<CommonRetryConfigurationProperties.InstanceProperties> WITH_EXPONENTIAL_MAX_WAIT_DURATION = instanceProperties -> instanceProperties.setExponentialMaxWaitDuration(Duration.ofSeconds(5));
    resilience4j-framework-common/src/test/java/io/github/resilience4j/common/retry/configuration\CommonRetryConfigurationPropertiesTest.java:36:    private static final Consumer<CommonRetryConfigurationProperties.InstanceProperties> ENABLE_RANDOMIZED_WAIT = instanceProperties -> instanceProperties.setEnableRandomizedWait(true);
    resilience4j-framework-common/src/test/java/io/github/resilience4j/common/retry/configuration\CommonRetryConfigurationPropertiesTest.java:37:    private static final Consumer<CommonRetryConfigurationProperties.InstanceProperties> WITH_RANDOMIZED_FACTOR = instanceProperties -> instanceProperties.setRandomizedWaitFactor(0.5);
    resilience4j-framework-common/src/test/java/io/github/resilience4j/common/retry/configuration\CommonRetryConfigurationPropertiesTest.java:55:    void createRetryConfig_withBackoffMultiplier() {
    resilience4j-framework-common/src/test/java/io/github/resilience4j/common/retry/configuration\CommonRetryConfigurationPropertiesTest.java:60:    void createRetryConfig_withExponentialMaxWaitDuration() {
    resilience4j-framework-common/src/test/java/io/github/resilience4j/common/retry/configuration\CommonRetryConfigurationPropertiesTest.java:65:    void createRetryConfig_withRandomizedWait() {
    resilience4j-framework-common/src/test/java/io/github/resilience4j/common/retry/configuration\CommonRetryConfigurationPropertiesTest.java:70:    void createRetryConfig_withRandomizedFactor() {
    resilience4j-framework-common/src/test/java/io/github/resilience4j/common/retry/configuration\CommonRetryConfigurationPropertiesTest.java:75:    void createRetryConfig_withRandomizedExponentialBackoff() {
    resilience4j-framework-common/src/test/java/io/github/resilience4j/common/retry/configuration\CommonRetryConfigurationPropertiesTest.java:80:    void createRetryConfig_withRandomizedExponentialBackoffMultiplier() {
    resilience4j-framework-common/src/test/java/io/github/resilience4j/common/retry/configuration\CommonRetryConfigurationPropertiesTest.java:85:    void createRetryConfig_withRandomizedFactorExponentialBackoffMultiplier() {
    resilience4j-framework-common/src/test/java/io/github/resilience4j/common/retry/configuration\CommonRetryConfigurationPropertiesTest.java:90:    void createRetryConfig_withRandomizedExponentialMaxWaitDuration() {
    resilience4j-framework-common/src/test/java/io/github/resilience4j/common/retry/configuration\RetryConfigurationPropertiesTest.java:49:        instanceProperties1.setEnableRandomizedWait(false);
    resilience4j-framework-common/src/test/java/io/github/resilience4j/common/retry/configuration\RetryConfigurationPropertiesTest.java:60:        instanceProperties2.setExponentialBackoffMultiplier(1.0);
    resilience4j-framework-common/src/test/java/io/github/resilience4j/common/retry/configuration\RetryConfigurationPropertiesTest.java:62:        instanceProperties2.setExponentialMaxWaitDuration(Duration.ofMillis(99L));
    resilience4j-framework-common/src/test/java/io/github/resilience4j/common/retry/configuration\RetryConfigurationPropertiesTest.java:87:        assertThat(retry2.getIntervalBiFunction().apply(1, null)).isEqualTo(99L);
    resilience4j-framework-common/src/test/java/io/github/resilience4j/common/retry/configuration\RetryConfigurationPropertiesTest.java:88:        assertThat(retry2.getIntervalBiFunction().apply(2, null)).isEqualTo(99L);
    resilience4j-framework-common/src/test/java/io/github/resilience4j/common/retry/configuration\RetryConfigurationPropertiesTest.java:100:        instanceProperties1.setEnableRandomizedWait(true);
    resilience4j-framework-common/src/test/java/io/github/resilience4j/common/retry/configuration\RetryConfigurationPropertiesTest.java:101:        instanceProperties1.setRandomizedWaitFactor(0.5D);
    resilience4j-framework-common/src/test/java/io/github/resilience4j/common/retry/configuration\RetryConfigurationPropertiesTest.java:102:        instanceProperties1.setExponentialBackoffMultiplier(2.0D);
    resilience4j-framework-common/src/test/java/io/github/resilience4j/common/retry/configuration\RetryConfigurationPropertiesTest.java:103:        instanceProperties1.setExponentialMaxWaitDuration(Duration.ofMillis(3000L));
    resilience4j-framework-common/src/test/java/io/github/resilience4j/common/retry/configuration\RetryConfigurationPropertiesTest.java:110:        assertThat(retry1.getIntervalBiFunction().apply(1, null)).isBetween(500L, 1500L);
    resilience4j-framework-common/src/test/java/io/github/resilience4j/common/retry/configuration\RetryConfigurationPropertiesTest.java:111:        assertThat(retry1.getIntervalBiFunction().apply(2, null)).isBetween(1000L, 3000L);
    resilience4j-framework-common/src/test/java/io/github/resilience4j/common/retry/configuration\RetryConfigurationPropertiesTest.java:112:        assertThat(retry1.getIntervalBiFunction().apply(3, null)).isBetween(2000L, 3000L);
    resilience4j-framework-common/src/test/java/io/github/resilience4j/common/retry/configuration\RetryConfigurationPropertiesTest.java:145:        assertThat(retry1.getIntervalBiFunction().apply(1, null)).isEqualTo(200L);
    resilience4j-framework-common/src/test/java/io/github/resilience4j/common/retry/configuration\RetryConfigurationPropertiesTest.java:152:        assertThat(retry2.getIntervalBiFunction().apply(1, null)).isEqualTo(300L);
    resilience4j-framework-common/src/test/java/io/github/resilience4j/common/retry/configuration\RetryConfigurationPropertiesTest.java:190:        assertThat(retry1.getIntervalBiFunction().apply(1, null)).isEqualTo(200L);
    resilience4j-framework-common/src/test/java/io/github/resilience4j/common/retry/configuration\RetryConfigurationPropertiesTest.java:197:        assertThat(retry2.getIntervalBiFunction().apply(1, null)).isEqualTo(300L);
    resilience4j-framework-common/src/test/java/io/github/resilience4j/common/retry/configuration\RetryConfigurationPropertiesTest.java:204:        assertThat(retry3.getIntervalBiFunction().apply(1, null)).isEqualTo(100L);
    resilience4j-framework-common/src/test/java/io/github/resilience4j/common/retry/configuration\RetryConfigurationPropertiesTest.java:230:        assertThat(retry.getIntervalBiFunction().apply(1, null)).isZero();
    resilience4j-framework-common/src/test/java/io/github/resilience4j/common/retry/configuration\RetryConfigurationPropertiesTest.java:255:    void illegalArgumentOnExponentialBackoffMultiplierZeroOrLess() {
    resilience4j-framework-common/src/test/java/io/github/resilience4j/common/retry/configuration\RetryConfigurationPropertiesTest.java:257:        assertThatThrownBy(() -> defaultProperties.setExponentialBackoffMultiplier(0.0))
    resilience4j-framework-common/src/test/java/io/github/resilience4j/common/retry/configuration\RetryConfigurationPropertiesTest.java:262:    void illegalArgumentOnExponentialMaxWaitDurationNegative() {
    resilience4j-framework-common/src/test/java/io/github/resilience4j/common/retry/configuration\RetryConfigurationPropertiesTest.java:264:        assertThatThrownBy(() -> defaultProperties.setExponentialMaxWaitDuration(Duration.ofNanos(-1)))
    resilience4j-framework-common/src/test/java/io/github/resilience4j/common/retry/configuration\RetryConfigurationPropertiesTest.java:269:    void illegalArgumentOnRandomizedWaitFactorNegative() {
    resilience4j-framework-common/src/test/java/io/github/resilience4j/common/retry/configuration\RetryConfigurationPropertiesTest.java:271:        assertThatThrownBy(() -> defaultProperties.setRandomizedWaitFactor(-0.001))
    resilience4j-framework-common/src/test/java/io/github/resilience4j/common/retry/configuration\RetryConfigurationPropertiesTest.java:276:    void illegalArgumentOnRandomizedWaitFactorBiggerOrEqualOne() {
    resilience4j-framework-common/src/test/java/io/github/resilience4j/common/retry/configuration\RetryConfigurationPropertiesTest.java:278:        assertThatThrownBy(() -> defaultProperties.setRandomizedWaitFactor(1.0))
    resilience4j-framework-common/src/test/java/io/github/resilience4j/common/retry/configuration\RetryConfigurationPropertiesTest.java:321:        assertThat(instance.getIntervalBiFunction().apply(1, null)).isEqualTo(1000L);
    resilience4j-framework-common/src/test/java/io/github/resilience4j/common/retry/configuration\RetryConfigurationPropertiesTest.java:340:        assertThat(retryProperties.getEnableRandomizedWait()).isNull();
    resilience4j-framework-common/src/test/java/io/github/resilience4j/common/retry/configuration\RetryConfigurationPropertiesTest.java:358:        // Should get default config and overwrite enableExponentialBackoff but not enableRandomizedWait
    resilience4j-framework-common/src/test/java/io/github/resilience4j/common/retry/configuration\RetryConfigurationPropertiesTest.java:363:        assertThat(retryProperties.getEnableRandomizedWait()).isNull();
    47:    private Class<? extends Throwable>[] retryExceptions = new Class[0];
    49:    private Class<? extends Throwable>[] ignoreExceptions = new Class[0];
    95:        return new Builder().build();
    203:        private Class<? extends Throwable>[] retryExceptions = new Class[0];
    205:        private Class<? extends Throwable>[] ignoreExceptions = new Class[0];
    218:            this.retryExceptions = baseConfig.retryExceptions;
    219:            this.ignoreExceptions = baseConfig.ignoreExceptions;
    236:        public Builder<T> waitDuration(Duration waitDuration) {
    237:            if (waitDuration.toMillis() >= 0) {
    238:                this.intervalBiFunction((attempt, either) -> waitDuration.toMillis());
    241:                    "waitDuration must be a positive value");
    302:        public Builder<T> intervalFunction(IntervalFunction f) {
    314:        public Builder<T> intervalBiFunction(IntervalBiFunction<T> f) {
    352:            this.retryExceptions = errorClasses != null ? errorClasses : new Class[0];
    379:            this.ignoreExceptions = errorClasses != null ? errorClasses : new Class[0];
    383:        public RetryConfig build() {
    395:            config.retryExceptions = retryExceptions;
    396:            config.ignoreExceptions = ignoreExceptions;
    397:            config.exceptionPredicate = createExceptionPredicate();
    412:        private Predicate<Throwable> createExceptionPredicate() {
    /*
     *
     *  Copyright 2020: Robert Winkler
     *
     *  Licensed under the Apache License, Version 2.0 (the "License");
     *  you may not use this file except in compliance with the License.
     *  You may obtain a copy of the License at
     *
     *         http://www.apache.org/licenses/LICENSE-2.0
     *
     *  Unless required by applicable law or agreed to in writing, software
     *  distributed under the License is distributed on an "AS IS" BASIS,
     *  WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
     *  See the License for the specific language governing permissions and
     *  limitations under the License.
     *
     *
     */
    package io.github.resilience4j.core;

    import java.lang.reflect.Constructor;
    import java.util.Arrays;
    import java.util.Objects;
    import java.util.function.BiConsumer;
    import java.util.function.Function;
    import java.util.function.Predicate;

    public final class ClassUtils {

        private static final String INSTANTIATION_ERROR_PREFIX = "Unable to create instance of class: ";

        private ClassUtils() {
            // utils
        }

        public static <T> IntervalBiFunction<T> instantiateIntervalBiFunctionClass(
            Class<? extends IntervalBiFunction<T>> clazz) {
            try {
                Constructor<? extends IntervalBiFunction<T>> c = clazz.getConstructor();
                if (c != null) {
                    return c.newInstance();
                } else {
                    throw new InstantiationException(INSTANTIATION_ERROR_PREFIX + clazz.getName());
                }
            } catch (Exception e) {
                throw new InstantiationException(INSTANTIATION_ERROR_PREFIX + clazz.getName(), e);
            }
        }

        public static <T> Predicate<T> instantiatePredicateClass(Class<? extends Predicate<T>> clazz) {
            try {
                Constructor<? extends Predicate<T>> c = clazz.getConstructor();
                if (c != null) {
                    return c.newInstance();
                } else {
                    throw new InstantiationException(INSTANTIATION_ERROR_PREFIX + clazz.getName());
                }
            } catch (Exception e) {
                throw new InstantiationException(INSTANTIATION_ERROR_PREFIX + clazz.getName(), e);
            }
        }

        public static <T> BiConsumer<Integer, T> instantiateBiConsumer(Class<? extends BiConsumer<Integer, T>> clazz) {
            try {
                Constructor<? extends BiConsumer<Integer, T>> c = clazz.getConstructor();
                if (c != null) {
                    return c.newInstance();
                } else {
                    throw new InstantiationException(INSTANTIATION_ERROR_PREFIX + clazz.getName());
                }
            } catch (Exception e) {
                throw new InstantiationException(INSTANTIATION_ERROR_PREFIX + clazz.getName(), e);
            }
        }

        public static <T, R> Function<T, R> instantiateFunction(Class<? extends Function<T, R>> clazz) {
            try {
                Constructor<? extends Function<T, R>> c = clazz.getConstructor();
                if (c != null) {
                    return c.newInstance();
                } else {
                    throw new InstantiationException(INSTANTIATION_ERROR_PREFIX + clazz.getName());
                }
            } catch (Exception e) {
                throw new InstantiationException(INSTANTIATION_ERROR_PREFIX + clazz.getName(), e);
            }
        }

        public static <T> T instantiateClassDefConstructor(Class<T> clazz) {
            //if constructor present then it should have a no arg constructor
            //if not present then default constructor is already their
            Objects.requireNonNull(clazz, "class to instantiate should not be null");
            if (clazz.getConstructors().length > 0
                && Arrays.stream(clazz.getConstructors()).noneMatch(c -> c.getParameterCount() == 0)) {
                throw new InstantiationException(
                    "Default constructor is required to create instance of public class: " + clazz
                        .getName());
            }
            try {
                return clazz.getConstructor().newInstance();
            } catch (Exception e) {
                throw new InstantiationException(INSTANTIATION_ERROR_PREFIX + clazz.getName(), e);
            }
        }
    }
    /*
     * Copyright 2019 Michael Pollind
     *
     * Licensed under the Apache License, Version 2.0 (the "License");
     * you may not use this file except in compliance with the License.
     * You may obtain a copy of the License at
     *
     *        http://www.apache.org/licenses/LICENSE-2.0
     *
     * Unless required by applicable law or agreed to in writing, software
     * distributed under the License is distributed on an "AS IS" BASIS,
     * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
     * See the License for the specific language governing permissions and
     * limitations under the License.
     */
    package io.github.resilience4j.micronaut.retry;

    import io.github.resilience4j.common.retry.configuration.CommonRetryConfigurationProperties;
    import io.micronaut.context.annotation.ConfigurationProperties;
    import io.micronaut.context.annotation.EachProperty;
    import io.micronaut.context.annotation.Parameter;
    import io.micronaut.core.naming.Named;
    import io.micronaut.core.util.Toggleable;

    import java.util.List;

    /**
     * Configuration for generic retry registry.
     *
     */
    @ConfigurationProperties("resilience4j.retry")
    public class RetryProperties extends CommonRetryConfigurationProperties implements Toggleable {
        private boolean enabled;

        public RetryProperties(
            List<RetryProperties.InstancePropertiesConfigs> configs,
            List<RetryProperties.InstancePropertiesInstances> instances) {
            for (RetryProperties.InstancePropertiesConfigs config : configs) {
                this.getConfigs().put(config.getName(), config);
            }
            for (RetryProperties.InstancePropertiesInstances instance : instances) {
                this.getInstances().put(instance.getName(), instance);
            }
        }

        public void setEnabled(boolean enabled) {
            this.enabled = enabled;
        }

        @Override
        public boolean isEnabled() {
            return enabled;
        }

        @EachProperty(value = "configs", primary = "default")
        public static class InstancePropertiesConfigs extends CommonRetryConfigurationProperties.InstanceProperties implements Named {
            private final String name;

            public InstancePropertiesConfigs(@Parameter String name) {
                this.name = name;
            }

            @Override
            public String getName() {
                return name;
            }
        }

        @EachProperty(value = "instances", primary = "default")
        public static class InstancePropertiesInstances extends CommonRetryConfigurationProperties.InstanceProperties implements Named {
            private final String name;

            public InstancePropertiesInstances(@Parameter String name) {
                this.name = name;
            }

            @Override
            public String getName() {
                return name;
            }
        }
    }
    259:            long interval = intervalBiFunction.apply(numOfAttempts.get(), either);
    261:            if (interval < 0) {
    268:                sleepFunction.accept(interval);
    279:            long interval = intervalBiFunction.apply(numOfAttempts.get(), either);
    281:            if (interval < 0) {
    288:                sleepFunction.accept(interval);
    377:            long interval = intervalBiFunction.apply(attempt, Either.left(throwable));
    379:            if (interval < 0) {
    400:                Long interval = intervalBiFunction.apply(currentNumOfAttempts, Either.right(result));
    ✓ • 952ms

## Assistant

I found **validation gaps in the core builder, backoff helpers, and shared configuration layer**. The most important failures are invalid values reaching execution, configured options being silently ignored, and recursive configuration references causing stack overflow.

These findings come from source and existing test inspection. I couldn’t execute Java tests because `java` is unavailable in this environment.

**1. Exponential multipliers accept invalid values — high priority**

In [IntervalFunction.java](C:/Users/Adithya/OneDrive/Desktop/test/resilience4j/resilience4j-core/src/main/java/io/github/resilience4j/core/IntervalFunction.java:110), exponential backoff never validates the multiplier.

```java
IntervalFunction.ofExponentialBackoff(100, -2);
IntervalFunction.ofExponentialBackoff(100, Double.NaN);
IntervalFunction.ofExponentialBackoff(100, Double.POSITIVE_INFINITY);
```

All are accepted. Depending on the value, subsequent delays become negative, zero, or `Long.MAX_VALUE`.

The property adapter rejects values `<= 0`, but still accepts `NaN` and positive infinity in [CommonRetryConfigurationProperties.java](C:/Users/Adithya/OneDrive/Desktop/test/resilience4j/resilience4j-framework-common/src/main/java/io/github/resilience4j/common/retry/configuration/CommonRetryConfigurationProperties.java:457).

**Improve:** Centralize validation using `Double.isFinite(multiplier)` and an explicit supported range. Decide whether multipliers below `1` intentionally support decreasing delays.

**2. Randomization validation accepts `NaN` and differs between APIs**

In [IntervalFunction.java](C:/Users/Adithya/OneDrive/Desktop/test/resilience4j/resilience4j-core/src/main/java/io/github/resilience4j/core/IntervalFunction.java:259), comparisons against the bounds do not reject `NaN`.

Additionally:

- Core helpers accept randomization factor `1.0`.
- The property adapter rejects `1.0`.

**Improve:** Reject non-finite values and use the same documented interval across both APIs.

**3. Capped backoff delays validation until execution**

The capped factory in [IntervalFunction.java](C:/Users/Adithya/OneDrive/Desktop/test/resilience4j/resilience4j-core/src/main/java/io/github/resilience4j/core/IntervalFunction.java:96) validates the maximum immediately, but creates the underlying backoff function inside the returned lambda.

```java
// Construction succeeds; applying the function fails.
IntervalFunction.ofExponentialBackoff(-100, 2, 1000);
```

The capped randomized variant has the same problem.

**Improve:** Validate every factory argument and construct the underlying function before returning the lambda.

**4. Backoff options can be silently ignored — high priority**

In [CommonRetryConfigurationProperties.java](C:/Users/Adithya/OneDrive/Desktop/test/resilience4j/resilience4j-framework-common/src/main/java/io/github/resilience4j/common/retry/configuration/CommonRetryConfigurationProperties.java:175), backoff configuration is processed only when that properties object has a `waitDuration`.

```yaml
instances:
  service:
    enableExponentialBackoff: true
    exponentialBackoffMultiplier: 2
```

Without an explicit or locally available duration, this can retain the fixed default policy. The same problem occurs when a child configuration only overrides the multiplier while inheriting its wait duration through the built base configuration.

Other silently ignored combinations:

- `exponentialMaxWaitDuration` is ignored unless a multiplier is explicitly available.
- With exponential randomized backoff, a supplied randomization factor is ignored when the multiplier is absent.
- With both features enabled, the maximum is ignored unless both multiplier and randomization factor are available.

**Improve:** Resolve inherited values and defaults first, then construct the policy once. Optional parameters should work independently.

**5. Shared configurations have no cycle detection — high priority**

[CommonRetryConfigurationProperties.java](C:/Users/Adithya/OneDrive/Desktop/test/resilience4j/resilience4j-framework-common/src/main/java/io/github/resilience4j/common/retry/configuration/CommonRetryConfigurationProperties.java:93) recursively resolves `baseConfig` without tracking visited configurations.

```yaml
configs:
  a:
    baseConfig: b
  b:
    baseConfig: a
```

Self-reference and indirect cycles lead to `StackOverflowError`. An implicit fallback to `default` can also participate in a cycle.

**Improve:** Track the resolution path and reject cycles with an error such as `Circular retry configuration: a → b → a`.

**6. Duration validation is inconsistent and lacks clear overflow handling**

[RetryConfig.java](C:/Users/Adithya/OneDrive/Desktop/test/resilience4j/resilience4j-retry/src/main/java/io/github/resilience4j/retry/RetryConfig.java:236) validates `waitDuration.toMillis()`:

- Zero is intentionally accepted, but the error says “positive.”
- Positive durations below one millisecond become zero.
- Durations too large for milliseconds throw a raw `ArithmeticException`.
- `null` produces an unlabelled `NullPointerException`.

The property adapter checks `Duration.isNegative()`, while interval factories require at least one millisecond. Consequently, zero duration works for fixed waits but fails when randomized or exponential policies are enabled.

**Improve:** Define duration precision and zero-delay behavior explicitly, validate overflow, and report the property name and supported range.

**7. Exception arrays allow null elements and retain caller-owned arrays**

[RetryConfig.java](C:/Users/Adithya/OneDrive/Desktop/test/resilience4j/resilience4j-retry/src/main/java/io/github/resilience4j/retry/RetryConfig.java:349) accepts:

```java
RetryConfig.custom()
    .retryExceptions(IOException.class, null)
    .build();
```

The null entry becomes a predicate that fails when evaluated.

Arrays also aren’t defensively copied. Mutating an input array after building can make a later `RetryConfig.from(config).build()` produce different exception rules from the original configuration.

**Improve:** Validate each element, include its index in errors, and copy arrays when accepting and copying configurations. Preserve the currently supported nullable _array_ behavior if compatibility requires it.

**8. Null interval functions silently reset the policy**

In [RetryConfig.java](C:/Users/Adithya/OneDrive/Desktop/test/resilience4j/resilience4j-retry/src/main/java/io/github/resilience4j/retry/RetryConfig.java:302), both interval setters accept null and clear the alternative function:

```java
RetryConfig.custom()
    .waitDuration(Duration.ofSeconds(5))
    .intervalFunction(null)
    .build();
```

This silently falls back to the default 500 ms delay.

**Improve:** Reject null interval functions with named errors. If resetting is useful, expose an explicit reset operation.

Optional predicates and consumers need a documented null policy too; accepting null there may reasonably mean disabling the feature.

**9. Custom interval outputs lack a consistent runtime contract**

[RetryImpl.java](C:/Users/Adithya/OneDrive/Desktop/test/resilience4j/resilience4j-retry/src/main/java/io/github/resilience4j/retry/internal/RetryImpl.java:259) uses custom function outputs without a common validation boundary.

- Null output fails through unboxing.
- Negative output stops asynchronous retries.
- Synchronous retries still pass a negative output to `Thread.sleep`, then handle the resulting exception through a different path.

A builder cannot validate every possible callback result ahead of time.

**Improve:** Validate outputs when evaluated. Define whether negative values mean “stop retrying” or are invalid, and apply that rule consistently across execution types.

**10. Inheritance does not preserve all policy parameters consistently**

[ConfigUtils.java](C:/Users/Adithya/OneDrive/Desktop/test/resilience4j/resilience4j-framework-common/src/main/java/io/github/resilience4j/common/utils/ConfigUtils.java:129) merges backoff flags, multiplier, and maximum, but omits `randomizedWaitFactor`.

A child overriding the wait duration can therefore rebuild the inherited randomized policy using the default factor instead of the base factor.

**Improve:** Resolve all policy parameters consistently before validation and construction, preferably without mutating the source property objects.

**11. Conflict validation is misleading**

[RetryConfig.java](C:/Users/Adithya/OneDrive/Desktop/test/resilience4j/resilience4j-retry/src/main/java/io/github/resilience4j/retry/RetryConfig.java:383) checks whether both interval functions are configured, but their setters clear one another. Through the normal builder API, this check cannot detect conflicting calls.

Existing tests explicitly require **the last setter to win**, so this behavior is intentional.

**Improve:** Preserve and document that behavior, then remove or revise the misleading check. Property-based configuration also silently lets a custom `intervalBiFunction` replace configured backoff settings; document that precedence or diagnose conflicting settings.

**Recommended order:** fix numeric validation, ignored policy parameters, and configuration cycles first; then unify duration rules, null handling, and runtime interval validation. Add focused regression tests for these boundaries—the existing tests largely cover ordinary values and expected builder behavior.

No files were changed.

## User

point out the high priority issues which need to be fixed and create a plan for fixing them

## Assistant

I’ll focus the plan on issues that can cause execution failures or silently apply the wrong retry policy, and check the existing contracts before choosing fixes.

## Activity

    $ Get-Content resilience4j-core/src/test/java/io/github/resilience4j/core/IntervalFunctionTest.java | Select-Object -Skip 105 -First 40; Get-Content resilience4j-framework-common/src/test/java/io/github/resilience4j/common/retry/configuration/RetryConfigurationPropertiesTest.java | Select-Object -Skip 190 -First 110; Get-Content build.gradle | Select-Object -First 110; rg -n 'toolchain|languageVersion|JavaVersion|jvm' build.gradle gradle.properties; rg -n 'baseConfig|Exponential|Randomized|MaxWait' resilience4j-framework-common/src/test/java/io/github/resilience4j/common/retry/configuration/CommonRetryConfigurationPropertiesTest.java
            }
        }

        @Test
        void shouldRejectOutOfBoundsRandomizationFactor() {
            final Duration duration = Duration.ofMillis(100);

            final float negativeFactor = -0.0001f;
            final float greaterThanOneFactor = 1.0001f;

            assertThatThrownBy(() -> IntervalFunction.ofRandomized(duration, negativeFactor)).isInstanceOf(IllegalArgumentException.class);
            assertThatThrownBy(() -> IntervalFunction.ofRandomized(duration, greaterThanOneFactor)).isInstanceOf(IllegalArgumentException.class);
        }

        @Test
        void shouldPassPositiveRandomizationFactor() {
            final Duration duration = Duration.ofMillis(100);
            final float multiplier = 1.5f;
            final List<Float> correctFactors = List.of(0.0f, 0.1f, 0.25f, 0.5f, 0.75f, 1.0f);

            correctFactors.forEach(v -> IntervalFunction.ofRandomized(duration, v));
            correctFactors.forEach(v -> IntervalFunction.ofExponentialRandomBackoff(duration, multiplier, v));

            assertThat(true).isTrue();
        }

        @Test
        void shouldPassPositiveMultiplier() {
            final Duration duration = Duration.ofMillis(100);
            final float greaterThanOneMultiplier = 1.0001f;

            IntervalFunction.ofExponentialBackoff(duration, greaterThanOneMultiplier);
            IntervalFunction.ofExponentialRandomBackoff(duration, greaterThanOneMultiplier);

            assertThat(true).isTrue();
        }

        @Test
        void generatesRandomizedIntervals() {
            final IntervalFunction f = IntervalFunction.ofRandomized(100, 0.5);

            // Should get shared config and overwrite wait time
            RetryConfig retry2 = retryConfigurationProperties
                .createRetryConfig("backendWithSharedConfig", compositeRetryCustomizer());
            assertThat(retry2).isNotNull();
            assertThat(retry2.getMaxAttempts()).isEqualTo(2);
            assertThat(retry2.getIntervalBiFunction().apply(1, null)).isEqualTo(300L);

            // Unknown backend should get default config of Registry
            RetryConfig retry3 = retryConfigurationProperties
                .createRetryConfig("unknownBackend", compositeRetryCustomizer());
            assertThat(retry3).isNotNull();
            assertThat(retry3.getMaxAttempts()).isEqualTo(3);
            assertThat(retry3.getIntervalBiFunction().apply(1, null)).isEqualTo(100L);
        }

        @Test
        void createPropertiesWithUnknownConfig() {
            CommonRetryConfigurationProperties retryConfigurationProperties = new CommonRetryConfigurationProperties();
            CommonRetryConfigurationProperties.InstanceProperties instanceProperties = new CommonRetryConfigurationProperties.InstanceProperties();
            instanceProperties.setBaseConfig("unknownConfig");
            retryConfigurationProperties.getInstances().put("backend", instanceProperties);
            CompositeCustomizer<RetryConfigCustomizer> customizer = compositeRetryCustomizer();

            assertThatThrownBy(() -> retryConfigurationProperties.createRetryConfig("backend", customizer))
                .isInstanceOf(ConfigurationNotFoundException.class)
                .hasMessage("Configuration with name 'unknownConfig' does not exist");
        }

        @Test
        void createRetryPropertiesWithWaitDurationSetToZero() {
            CommonRetryConfigurationProperties retryConfigurationProperties = new CommonRetryConfigurationProperties();
            CommonRetryConfigurationProperties.InstanceProperties instanceProperties = new CommonRetryConfigurationProperties.InstanceProperties();
            instanceProperties.setWaitDuration(Duration.ZERO);
            retryConfigurationProperties.getInstances().put("backend", instanceProperties);

            RetryConfig retry = retryConfigurationProperties
                .createRetryConfig("backend", compositeRetryCustomizer());

            assertThat(retry.getIntervalBiFunction().apply(1, null)).isZero();
        }

        @Test
        void illegalArgumentOnEventConsumerBufferSizeLessThanOne() {
            CommonRetryConfigurationProperties.InstanceProperties defaultProperties = new CommonRetryConfigurationProperties.InstanceProperties();
            assertThatThrownBy(() -> defaultProperties.setEventConsumerBufferSize(0))
                .isInstanceOf(IllegalArgumentException.class);
        }

        @Test
        void illegalArgumentOnWaitDurationIsNegative() {
            CommonRetryConfigurationProperties.InstanceProperties defaultProperties = new CommonRetryConfigurationProperties.InstanceProperties();
            assertThatThrownBy(() -> defaultProperties.setWaitDuration(Duration.ofNanos(-1)))
                .isInstanceOf(IllegalArgumentException.class);
        }

        @Test
        void illegalArgumentOnMaxAttempts() {
            CommonRetryConfigurationProperties.InstanceProperties defaultProperties = new CommonRetryConfigurationProperties.InstanceProperties();
            assertThatThrownBy(() -> defaultProperties.setMaxAttempts(0))
                .isInstanceOf(IllegalArgumentException.class);
        }

        @Test
        void illegalArgumentOnExponentialBackoffMultiplierZeroOrLess() {
            CommonRetryConfigurationProperties.InstanceProperties defaultProperties = new CommonRetryConfigurationProperties.InstanceProperties();
            assertThatThrownBy(() -> defaultProperties.setExponentialBackoffMultiplier(0.0))
                .isInstanceOf(IllegalArgumentException.class);
        }

        @Test
        void illegalArgumentOnExponentialMaxWaitDurationNegative() {
            CommonRetryConfigurationProperties.InstanceProperties defaultProperties = new CommonRetryConfigurationProperties.InstanceProperties();
            assertThatThrownBy(() -> defaultProperties.setExponentialMaxWaitDuration(Duration.ofNanos(-1)))
                .isInstanceOf(IllegalArgumentException.class);
        }

        @Test
        void illegalArgumentOnRandomizedWaitFactorNegative() {
            CommonRetryConfigurationProperties.InstanceProperties defaultProperties = new CommonRetryConfigurationProperties.InstanceProperties();
            assertThatThrownBy(() -> defaultProperties.setRandomizedWaitFactor(-0.001))
                .isInstanceOf(IllegalArgumentException.class);
        }

        @Test
        void illegalArgumentOnRandomizedWaitFactorBiggerOrEqualOne() {
            CommonRetryConfigurationProperties.InstanceProperties defaultProperties = new CommonRetryConfigurationProperties.InstanceProperties();
            assertThatThrownBy(() -> defaultProperties.setRandomizedWaitFactor(1.0))
                .isInstanceOf(IllegalArgumentException.class);
        }

        @Test
        void intervalBiFunctionConfig() {
            CommonRetryConfigurationProperties.InstanceProperties instanceProperties = new CommonRetryConfigurationProperties.InstanceProperties();
            instanceProperties.setIntervalBiFunction(TestIntervalBiFunction.class);

            CommonRetryConfigurationProperties retryConfigurationProperties = new CommonRetryConfigurationProperties();
            retryConfigurationProperties.getInstances().put("backend", instanceProperties);

            RetryConfig retryConfig = retryConfigurationProperties
                .createRetryConfig("backend", compositeRetryCustomizer());

            assertThat(retryConfig.getIntervalBiFunction()).isNotNull();
            assertThat(retryConfig.getIntervalBiFunction()).isExactlyInstanceOf(TestIntervalBiFunction.class);
        }

        @Test
        void retryConfigWithBaseConfig() {
            CommonRetryConfigurationProperties.InstanceProperties defaultConfig = new CommonRetryConfigurationProperties.InstanceProperties();
            defaultConfig.setMaxAttempts(10);
    plugins {
        alias(libs.plugins.sonarqube)
        alias(libs.plugins.asciidoctor)
        alias(libs.plugins.test.retry)
        alias(libs.plugins.nexus.publish)
        alias(libs.plugins.bnd.builder) apply false
        alias(libs.plugins.jmh)
        id("idea")
        id("jacoco-report-aggregation")
        id("jvm-test-suite")
    }

    allprojects {
        apply plugin: "jacoco"

        version = version == "unspecified" ? "0.1.0-SNAPSHOT" : version
        group = "io.github.resilience4j"
        description = "Resilience4j is a lightweight, easy-to-use fault tolerance library designed for Java8 and functional programming"

        repositories {
            mavenCentral()
        }

        jacoco {
            toolVersion = "0.8.12"
        }
    }

    ext {
        coreProjects = subprojects.findAll {
            p -> !p.name.endsWith("-bom")
        }
    }

    normalization {
        runtimeClasspath {
            metaInf {
                ignoreAttribute("Build-Time")
                ignoreAttribute("Build-Date")
            }
        }
    }

    dependencies {
        coreProjects.each { jacocoAggregation(project(":${it.name}")) }
    }

    nexusPublishing {
        repositories {
            sonatype {
                nexusUrl = uri("https://ossrh-staging-api.central.sonatype.com/service/local/")
                snapshotRepositoryUrl = uri("https://central.sonatype.com/repository/maven-snapshots/")
            }
        }
    }

    configure(project.coreProjects) {
        apply plugin: "java"
        apply plugin: "java-library"
        apply plugin: "maven-publish"
        apply plugin: "signing"
        apply from: "${rootDir}/publishing.gradle"
        apply plugin: "org.gradle.test-retry"
        apply plugin: "me.champeau.jmh"

        tasks.withType(Test).all {
            if (JavaVersion.current().isCompatibleWith(JavaVersion.VERSION_17)) {
                jvmArgs += [
                        "--add-opens=java.base/java.lang=ALL-UNNAMED",
                        "--add-opens=java.base/java.util.concurrent.locks=ALL-UNNAMED",
                        "--add-opens=java.base/java.time=ALL-UNNAMED",
                        "--add-opens=java.base/java.io=ALL-UNNAMED",
                ]
            }
            if (JavaVersion.current().isCompatibleWith(JavaVersion.VERSION_21)) {
                jvmArgs += ["-XX:+EnableDynamicAgentLoading"]
            }
        }

        dependencies {
            implementation(libs.slf4j)

            // JSR-305 only used for non-required meta-annotations
            compileOnly(libs.jsr305)

            testImplementation(platform(libs.junit.bom))
            testRuntimeOnly(libs.junit.platform.launcher)
            testImplementation(libs.bundles.testing)
        }

        tasks.withType(JavaCompile) {
            sourceCompatibility = JavaVersion.VERSION_21
            targetCompatibility = JavaVersion.VERSION_21
            options.deprecation = true
            options.encoding = "UTF-8"
            options.compilerArgs += ["-Xlint:unchecked", "-parameters"]
        }

        test {
            retry {
                maxRetries = 3
                maxFailures = 20
                failOnPassedAfterRetry = true
            }
            useJUnitPlatform()
        }

        jacocoTestReport {
            reports {
                xml.required.set(true)
    build.gradle:10:    id("jvm-test-suite")
    build.gradle:67:        if (JavaVersion.current().isCompatibleWith(JavaVersion.VERSION_17)) {
    build.gradle:68:            jvmArgs += [
    build.gradle:75:        if (JavaVersion.current().isCompatibleWith(JavaVersion.VERSION_21)) {
    build.gradle:76:            jvmArgs += ["-XX:+EnableDynamicAgentLoading"]
    build.gradle:92:        sourceCompatibility = JavaVersion.VERSION_21
    build.gradle:93:        targetCompatibility = JavaVersion.VERSION_21
    33:    private static final Consumer<CommonRetryConfigurationProperties.InstanceProperties> ENABLE_EXPONENTIAL_BACKOFF = instanceProperties -> instanceProperties.setEnableExponentialBackoff(true);
    34:    private static final Consumer<CommonRetryConfigurationProperties.InstanceProperties> WITH_BACKOFF_MULTIPLIER = instanceProperties -> instanceProperties.setExponentialBackoffMultiplier(2.0);
    35:    private static final Consumer<CommonRetryConfigurationProperties.InstanceProperties> WITH_EXPONENTIAL_MAX_WAIT_DURATION = instanceProperties -> instanceProperties.setExponentialMaxWaitDuration(Duration.ofSeconds(5));
    36:    private static final Consumer<CommonRetryConfigurationProperties.InstanceProperties> ENABLE_RANDOMIZED_WAIT = instanceProperties -> instanceProperties.setEnableRandomizedWait(true);
    37:    private static final Consumer<CommonRetryConfigurationProperties.InstanceProperties> WITH_RANDOMIZED_FACTOR = instanceProperties -> instanceProperties.setRandomizedWaitFactor(0.5);
    50:    void createRetryConfig_withExponentialBackoff() {
    60:    void createRetryConfig_withExponentialMaxWaitDuration() {
    65:    void createRetryConfig_withRandomizedWait() {
    70:    void createRetryConfig_withRandomizedFactor() {
    75:    void createRetryConfig_withRandomizedExponentialBackoff() {
    80:    void createRetryConfig_withRandomizedExponentialBackoffMultiplier() {
    85:    void createRetryConfig_withRandomizedFactorExponentialBackoffMultiplier() {
    90:    void createRetryConfig_withRandomizedExponentialMaxWaitDuration() {
    ✓ • 831ms

## Plan

# Fix high-priority retry configuration defects

## Summary

Prioritize these four issues:

| Priority | Issue                                                                    | Impact                                                                |
| -------- | ------------------------------------------------------------------------ | --------------------------------------------------------------------- |
| High     | Invalid backoff multipliers and `NaN` randomization factors are accepted | Retries can receive negative, zero, or extremely large delays         |
| High     | Capped backoff validates some inputs only during execution               | An invalid policy builds successfully and fails during a request      |
| High     | Backoff parameters are silently ignored or incorrectly inherited         | Applications execute a different retry policy from the one configured |
| High     | Shared configurations allow recursive references                         | Configuration initialization can fail with `StackOverflowError`       |

Preserve existing valid configuration contracts, as requested. This includes zero fixed waits, last interval setter wins, and the currently different randomization upper bounds across APIs.

## Implementation changes

### 1. Validate numeric inputs when policies are constructed

In `IntervalFunction`, add shared internal validation for exponential multipliers and apply it to every exponential factory.

- Require a finite multiplier greater than zero. Preserve positive multipliers below `1`.
- Reject `NaN` randomization factors in core factories and property setters.
- Reject infinite multipliers in property setters as well as core factories.
- Preserve core randomization bounds `[0, 1]` and property bounds `[0, 1)`.
- Report invalid values through `IllegalArgumentException` with the parameter name and supported range.
- Add explicit named null checks to the boxed numeric property setters touched by this change.

No public methods or signatures change.

### 2. Make capped backoff validation eager

Construct the underlying exponential function before returning the capped lambda.

- Validate initial interval, multiplier, randomization factor, and maximum at factory invocation.
- Retain existing cap behavior: a maximum smaller than the initial interval remains valid and clamps the first delay.
- Preserve existing interval minimums and calculation behavior.

Invalid policies must fail before a `Retry` begins executing.

### 3. Resolve effective backoff parameters before building the policy

In `CommonRetryConfigurationProperties`, resolve delay parameters through the existing base/default configuration chain before constructing the interval function.

- Resolve wait duration, enable flags, multiplier, randomization factor, and maximum together.
- Use child values when supplied, otherwise inherited values, otherwise SDK defaults.
- Keep resolved values local; avoid writing newly resolved policy values into source property objects.
- Rebuild the generated delay policy when a child overrides any delay parameter, even without a child `waitDuration`.
- Honor a maximum without requiring an explicit multiplier.
- Honor a randomization factor without requiring an explicit multiplier.
- Honor the maximum in combined exponential/randomized mode independently of the other optional parameters.
- Use the SDK’s 500 ms default when a generated policy has no configured or inherited duration.
- Preserve custom `intervalBiFunction` precedence and customizer ordering. An inherited custom interval function remains in effect unless the child supplies a delay-policy override or its own function.
- Preserve fixed zero waits; generated backoff policies continue to require at least one millisecond.

Retain the existing fallback to `default` and existing missing-configuration exception behavior.

### 4. Detect configuration cycles

Add a resolution path scoped to each configuration-resolution operation.

- Track shared configurations by name; distinguish instance names from configuration names.
- Detect self-reference, indirect cycles, and cycles involving implicit `default` fallback.
- Throw `IllegalArgumentException` with the reference path, for example `Circular retry configuration: a -> b -> a`.
- Use path-local tracking so unrelated configurations can safely share the same base.

No new public exception type is required.

## Test plan

Add focused regression tests covering:

- Multipliers: negative, zero, `NaN`, both infinities, positive fractions, `1`, and values above `1`.
- Randomization: `NaN`, infinities, and existing accepted/rejected boundaries.
- Every capped factory rejects invalid initial intervals and numeric parameters immediately, without calling `apply`.
- Generated policies with omitted wait duration use the default interval.
- Maximum-only and randomization-factor-only overrides take effect.
- Child overrides retain inherited duration and randomization settings.
- Custom function precedence and customizer ordering remain unchanged.
- Self-reference, two-node cycles, default-fallback cycles, missing bases, and valid shared bases.
- Representative Spring Boot and Commons Configuration binding cases exercise the corrected shared resolver.

Run the core, retry, framework-common, Spring Boot 3, and Commons Configuration module tests using the Gradle wrapper and JDK 21. Assert delays directly; avoid real sleeps and probabilistic timing assertions.

## Acceptance and boundaries

Invalid numeric policies fail during configuration, cycles produce actionable errors, and every supported active backoff parameter affects the resulting policy.

Runtime validation of arbitrary callback outputs, exception-array copying, broad null-policy changes, and unifying API boundaries are deferred to separate changes. Java is currently unavailable locally; executing the test suite requires a JDK 21 environment.

## User

also try to make minimal fixes and try to reuse modules. Avoid modifying the files which are nto related to the current task

## Plan

# Minimal fixes for high-priority retry validation issues

## Summary

Fix four defects: invalid numeric backoff inputs, delayed validation in capped factories, silently ignored backoff settings, and circular configuration references.

Keep changes within the existing retry configuration and interval helper modules. Reuse their factories, validators, and exception conventions; add no dependencies or public APIs.

## Implementation changes

### Numeric and capped-backoff validation

Limit production edits to `IntervalFunction.java` and the existing retry property setters.

- Add one internal multiplier validator requiring a finite value greater than zero; preserve positive fractions.
- Extend the existing randomization validator to reject `NaN`.
- Apply equivalent finite-value checks in the property setters, preserving their existing bounds.
- Construct the underlying function outside capped factory lambdas so invalid inputs fail immediately.
- Preserve existing delay calculations, interval minimums, and cap behavior.

### Backoff configuration and inheritance

Make focused changes in `CommonRetryConfigurationProperties.java`.

- Replace conditional overload selection with resolved local parameters and the existing interval factories.
- Apply default multiplier and randomization values independently, so specifying a maximum or factor does not require unrelated parameters.
- Resolve delay parameters from child, existing base/default chain, then SDK defaults.
- Rebuild a generated policy only when needed to apply configured delay overrides.
- Preserve custom interval-function precedence and customizer ordering.
- Keep effective parameters local rather than expanding or rewriting the shared `ConfigUtils` merge mechanism.
- Use a private helper or private internal value holder only if necessary; introduce no reusable framework or new module.

### Circular configuration references

Extend the existing recursive resolver with private path tracking.

- Detect direct, indirect, and implicit-default cycles.
- Throw `IllegalArgumentException` containing the configuration reference path.
- Preserve missing-base exceptions and allow independent configurations to share a base.

## Tests and acceptance

Extend existing test classes in the affected modules; add no new testing infrastructure.

- Reject invalid multipliers and `NaN` factors at construction.
- Verify capped factories fail before `apply`.
- Verify maximum-only and factor-only settings affect the generated policy.
- Verify inherited delay parameters survive child overrides.
- Verify omitted duration uses the 500 ms SDK default when a generated policy is requested.
- Verify cycles fail with useful messages and valid inheritance still works.
- Retain regression coverage for zero fixed waits, interval setter precedence, custom functions, and customizers.

Run the core, retry, and framework-common tests with JDK 21. Run existing adapter tests only where they exercise the modified resolver; avoid adapter production changes unless a demonstrated defect requires them.

Acceptance requires immediate validation failures and correct effective retry policies, with existing supported contracts preserved.

## Constraints and deferred work

- Expected production footprint: **two files**, plus their existing tests. Expand only if a regression demonstrates necessity.
- No unrelated formatting, cleanup, dependency changes, or changes to other resilience features.
- Preserve different existing randomization bounds across APIs.
- Defer arbitrary callback-output validation, exception-array copying, and broad null-handling changes.
- Java is currently unavailable locally; test execution requires JDK 21.

## User

Implement the plan.

## Assistant

I’ll implement the fixes in the interval helper and shared retry configuration class, add focused regression tests, and check whether a JDK is available to run them.

## Activity

    $ git status --short; Get-Content resilience4j-framework-common/src/test/java/io/github/resilience4j/common/retry/configuration/CommonRetryConfigurationPropertiesTest.java; Get-Content resilience4j-framework-common/src/main/java/io/github/resilience4j/common/retry/configuration/CommonRetryConfigurationProperties.java | Select-Object -First 245; Get-ChildItem 'C:/Program Files/Java','C:/Program Files/Eclipse Adoptium' -ErrorAction SilentlyContinue
    /*
     *
     * Copyright 2026
     *
     * Licensed under the Apache License, Version 2.0 (the "License"); you may not use this file except
     * in compliance with the License. You may obtain a copy of the License at
     *
     * http://www.apache.org/licenses/LICENSE-2.0
     *
     * Unless required by applicable law or agreed to in writing, software distributed under the License
     * is distributed on an "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express
     * or implied. See the License for the specific language governing permissions and limitations under
     * the License.
     *
     *
     */
    package io.github.resilience4j.common.retry.configuration;

    import io.github.resilience4j.common.CompositeCustomizer;
    import io.github.resilience4j.retry.RetryConfig;
    import org.junit.jupiter.api.Test;

    import static org.assertj.core.api.Assertions.assertThat;

    import java.time.Duration;
    import java.util.Arrays;
    import java.util.List;
    import java.util.function.Consumer;

    class CommonRetryConfigurationPropertiesTest {

        private static final Consumer<CommonRetryConfigurationProperties.InstanceProperties> WITH_WAIT_DURATION = instanceProperties -> instanceProperties.setWaitDuration(Duration.ofSeconds(1));
        private static final Consumer<CommonRetryConfigurationProperties.InstanceProperties> ENABLE_EXPONENTIAL_BACKOFF = instanceProperties -> instanceProperties.setEnableExponentialBackoff(true);
        private static final Consumer<CommonRetryConfigurationProperties.InstanceProperties> WITH_BACKOFF_MULTIPLIER = instanceProperties -> instanceProperties.setExponentialBackoffMultiplier(2.0);
        private static final Consumer<CommonRetryConfigurationProperties.InstanceProperties> WITH_EXPONENTIAL_MAX_WAIT_DURATION = instanceProperties -> instanceProperties.setExponentialMaxWaitDuration(Duration.ofSeconds(5));
        private static final Consumer<CommonRetryConfigurationProperties.InstanceProperties> ENABLE_RANDOMIZED_WAIT = instanceProperties -> instanceProperties.setEnableRandomizedWait(true);
        private static final Consumer<CommonRetryConfigurationProperties.InstanceProperties> WITH_RANDOMIZED_FACTOR = instanceProperties -> instanceProperties.setRandomizedWaitFactor(0.5);

        @Test
        void createRetryConfig_withDefault() {
            testCreateRetryConfig();
        }

        @Test
        void createRetryConfig_withWaitDuration() {
            testCreateRetryConfig(WITH_WAIT_DURATION);
        }

        @Test
        void createRetryConfig_withExponentialBackoff() {
            testCreateRetryConfig(WITH_WAIT_DURATION, ENABLE_EXPONENTIAL_BACKOFF);
        }

        @Test
        void createRetryConfig_withBackoffMultiplier() {
            testCreateRetryConfig(WITH_WAIT_DURATION, ENABLE_EXPONENTIAL_BACKOFF, WITH_BACKOFF_MULTIPLIER);
        }

        @Test
        void createRetryConfig_withExponentialMaxWaitDuration() {
            testCreateRetryConfig(WITH_WAIT_DURATION, ENABLE_EXPONENTIAL_BACKOFF, WITH_BACKOFF_MULTIPLIER, WITH_EXPONENTIAL_MAX_WAIT_DURATION);
        }

        @Test
        void createRetryConfig_withRandomizedWait() {
            testCreateRetryConfig(WITH_WAIT_DURATION, ENABLE_RANDOMIZED_WAIT);
        }

        @Test
        void createRetryConfig_withRandomizedFactor() {
            testCreateRetryConfig(WITH_WAIT_DURATION, ENABLE_RANDOMIZED_WAIT, WITH_RANDOMIZED_FACTOR);
        }

        @Test
        void createRetryConfig_withRandomizedExponentialBackoff() {
            testCreateRetryConfig(WITH_WAIT_DURATION, ENABLE_RANDOMIZED_WAIT, ENABLE_EXPONENTIAL_BACKOFF);
        }

        @Test
        void createRetryConfig_withRandomizedExponentialBackoffMultiplier() {
            testCreateRetryConfig(WITH_WAIT_DURATION, ENABLE_RANDOMIZED_WAIT, ENABLE_EXPONENTIAL_BACKOFF, WITH_BACKOFF_MULTIPLIER);
        }

        @Test
        void createRetryConfig_withRandomizedFactorExponentialBackoffMultiplier() {
            testCreateRetryConfig(WITH_WAIT_DURATION, ENABLE_RANDOMIZED_WAIT, WITH_RANDOMIZED_FACTOR, ENABLE_EXPONENTIAL_BACKOFF, WITH_BACKOFF_MULTIPLIER);
        }

        @Test
        void createRetryConfig_withRandomizedExponentialMaxWaitDuration() {
            testCreateRetryConfig(WITH_WAIT_DURATION, ENABLE_RANDOMIZED_WAIT, WITH_RANDOMIZED_FACTOR, ENABLE_EXPONENTIAL_BACKOFF, WITH_BACKOFF_MULTIPLIER, WITH_EXPONENTIAL_MAX_WAIT_DURATION);
        }

        @SafeVarargs
        private void testCreateRetryConfig(Consumer<CommonRetryConfigurationProperties.InstanceProperties>... customizers) {
            String defaultConfigurationName = "default";
            String testConfigurationName = "test";

            CommonRetryConfigurationProperties properties = new CommonRetryConfigurationProperties();
            properties.getConfigs().put(defaultConfigurationName, new CommonRetryConfigurationProperties.InstanceProperties().setWaitDuration(Duration.ofSeconds(1)));

            CommonRetryConfigurationProperties.InstanceProperties instanceProperties = new CommonRetryConfigurationProperties.InstanceProperties().setBaseConfig(defaultConfigurationName);
            Arrays.stream(customizers).forEachOrdered(customizer -> customizer.accept(instanceProperties));
            properties.getInstances().put(testConfigurationName, instanceProperties);

            RetryConfig retryConfig = properties.createRetryConfig(testConfigurationName, new CompositeCustomizer<>(List.of()));

            assertThat(retryConfig).isNotNull(); // assert that retryConfig does not throw an exception
            assertThat(retryConfig.getIntervalFunction()).isNull();
            assertThat(retryConfig.getIntervalBiFunction()).isNotNull();
        }

    }
    /*
     * Copyright 2019 Dan Maas, Mahmoud Romeh
     *
     * Licensed under the Apache License, Version 2.0 (the "License");
     * you may not use this file except in compliance with the License.
     * You may obtain a copy of the License at
     *
     *        http://www.apache.org/licenses/LICENSE-2.0
     *
     * Unless required by applicable law or agreed to in writing, software
     * distributed under the License is distributed on an "AS IS" BASIS,
     * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
     * See the License for the specific language governing permissions and
     * limitations under the License.
     */
    package io.github.resilience4j.common.retry.configuration;

    import io.github.resilience4j.common.CommonProperties;
    import io.github.resilience4j.common.CompositeCustomizer;
    import io.github.resilience4j.common.utils.ConfigUtils;
    import io.github.resilience4j.core.*;
    import io.github.resilience4j.core.lang.Nullable;
    import io.github.resilience4j.retry.RetryConfig;

    import java.time.Duration;
    import java.util.HashMap;
    import java.util.Map;
    import java.util.Objects;
    import java.util.function.BiConsumer;
    import java.util.function.Predicate;

    import static io.github.resilience4j.retry.RetryConfig.custom;
    import static io.github.resilience4j.retry.RetryConfig.from;

    /**
     * Main spring properties for retry configuration
     */
    public class CommonRetryConfigurationProperties extends CommonProperties {

        private static final String DEFAULT = "default";
        private final Map<String, InstanceProperties> instances = new HashMap<>();
        private Map<String, InstanceProperties> configs = new HashMap<>();

        /**
         * @param backend backend name
         * @return the retry configuration
         */
        public RetryConfig createRetryConfig(String backend,
            CompositeCustomizer<RetryConfigCustomizer> compositeRetryCustomizer) {
            return createRetryConfig(instances.get(backend), compositeRetryCustomizer, backend);
        }

        /**
         * @param backend retry backend name
         * @return the configured spring backend properties
         */
        @Nullable
        public InstanceProperties getBackendProperties(String backend) {
            InstanceProperties instanceProperties = instances.get(backend);
            if (instanceProperties == null) {
                instanceProperties = configs.get(DEFAULT);
            } else if (configs.get(DEFAULT) != null) {
                ConfigUtils.mergePropertiesIfAny(configs.get(DEFAULT), instanceProperties);
            }
            return instanceProperties;
        }

        /**
         * @return the configured retry backend properties
         */
        public Map<String, InstanceProperties> getInstances() {
            return instances;
        }

        /**
         * For backwards compatibility when setting backends in configuration properties.
         */
        public Map<String, InstanceProperties> getBackends() {
            return instances;
        }

        /**
         * @return common configuration for retry backend
         */
        public Map<String, InstanceProperties> getConfigs() {
            return configs;
        }

        /**
         * @param instanceProperties the retry backend spring properties
         * @return the retry configuration
         */
        public RetryConfig createRetryConfig(@Nullable InstanceProperties instanceProperties,
            CompositeCustomizer<RetryConfigCustomizer> compositeRetryCustomizer, String instanceName) {
            RetryConfig baseConfig = null;
            if (instanceProperties != null && StringUtils.isNotEmpty(instanceProperties.getBaseConfig())) {
                InstanceProperties baseProperties = configs.get(instanceProperties.getBaseConfig());
                if (baseProperties == null) {
                    throw new ConfigurationNotFoundException(instanceProperties.getBaseConfig());
                }
                ConfigUtils.mergePropertiesIfAny(baseProperties, instanceProperties);
                baseConfig = createRetryConfig(baseProperties, compositeRetryCustomizer, instanceProperties.getBaseConfig());
            } else if (!instanceName.equals(DEFAULT) && configs.get(DEFAULT) != null) {
                if (instanceProperties != null) {
                    ConfigUtils.mergePropertiesIfAny(configs.get(DEFAULT), instanceProperties);
                }
                baseConfig = createRetryConfig(configs.get(DEFAULT), compositeRetryCustomizer, DEFAULT);
            }
            return buildConfig(baseConfig != null ? from(baseConfig) : custom(), instanceProperties, compositeRetryCustomizer, instanceName);
        }

        /**
         * @param properties the configured spring backend properties
         * @return retry config builder instance
         */
        @SuppressWarnings("unchecked")
        private RetryConfig buildConfig(RetryConfig.Builder builder,
                                        @Nullable InstanceProperties properties,
                                        CompositeCustomizer<RetryConfigCustomizer> compositeRetryCustomizer,
                                        String backend) {
            if (properties != null) {
                configureRetryIntervalFunction(properties, builder);

                if (properties.getMaxAttempts() != null && properties.getMaxAttempts() != 0) {
                    builder.maxAttempts(properties.getMaxAttempts());
                }

                if (properties.getRetryExceptionPredicate() != null) {
                    Predicate<Throwable> predicate = ClassUtils
                        .instantiatePredicateClass(properties.getRetryExceptionPredicate());
                    builder.retryOnException(predicate);
                }

                if (properties.getIgnoreExceptions() != null) {
                    builder.ignoreExceptions(properties.getIgnoreExceptions());
                }

                if (properties.getRetryExceptions() != null) {
                    builder.retryExceptions(properties.getRetryExceptions());
                }

                if (properties.getResultPredicate() != null) {
                    Predicate<Object> predicate = ClassUtils
                        .instantiatePredicateClass(properties.getResultPredicate());
                    builder.retryOnResult(predicate);
                }

                if(properties.getConsumeResultBeforeRetryAttempt() != null){
                    BiConsumer<Integer, Object> biConsumer = ClassUtils.instantiateBiConsumer(properties.getConsumeResultBeforeRetryAttempt());
                    builder.consumeResultBeforeRetryAttempt(biConsumer);
                }

                if (properties.getIntervalBiFunction() != null) {
                    IntervalBiFunction<Object> intervalBiFunction = ClassUtils
                        .instantiateIntervalBiFunctionClass(properties.getIntervalBiFunction());
                    builder.intervalBiFunction(intervalBiFunction);
                }
                if(properties.getFailAfterMaxAttempts() != null) {
                    builder.failAfterMaxAttempts(properties.getFailAfterMaxAttempts());
                }
            }

            compositeRetryCustomizer.getCustomizer(backend)
                .ifPresent(customizer -> customizer.customize(builder));

            return builder.build();
        }

        /**
         * decide which retry delay policy will be configured based into the configured properties
         *
         * @param properties the backend retry properties
         * @param builder    the retry config builder
         */
        private void configureRetryIntervalFunction(InstanceProperties properties, RetryConfig.Builder<Object> builder) {
            // these take precedence over deprecated properties. Setting one or the other will still work.
            Duration waitDuration = properties.getWaitDuration();
            if (waitDuration != null && waitDuration.toMillis() >= 0) {
                if (Boolean.TRUE.equals(properties.getEnableExponentialBackoff()) &&
                    Boolean.TRUE.equals(properties.getEnableRandomizedWait())) {
                    configureExponentialBackoffAndRandomizedWait(properties, builder);
                } else if (Boolean.TRUE.equals(properties.getEnableExponentialBackoff())) {
                    configureExponentialBackoff(properties, builder);
                } else if (Boolean.TRUE.equals(properties.getEnableRandomizedWait())) {
                    configureRandomizedWait(properties, builder);
                } else {
                    builder.waitDuration(waitDuration);
                }
            }
        }

        private void configureExponentialBackoffAndRandomizedWait(InstanceProperties properties, RetryConfig.Builder<Object> builder) {
            Duration waitDuration = properties.getWaitDuration();
            Double backoffMultiplier = properties.getExponentialBackoffMultiplier();
            Double randomizedWaitFactor = properties.getRandomizedWaitFactor();
            Duration maxWaitDuration = properties.getExponentialMaxWaitDuration();
            if (maxWaitDuration != null &&
                randomizedWaitFactor != null &&
                backoffMultiplier != null) {
                withIntervalBiFunction(builder,
                        IntervalFunction.ofExponentialRandomBackoff(waitDuration, backoffMultiplier, randomizedWaitFactor, maxWaitDuration));
            } else if (randomizedWaitFactor != null &&
                backoffMultiplier != null) {
                withIntervalBiFunction(builder,
                        IntervalFunction.ofExponentialRandomBackoff(waitDuration, backoffMultiplier, randomizedWaitFactor));
            } else if (backoffMultiplier != null) {
                withIntervalBiFunction(builder, IntervalFunction.ofExponentialRandomBackoff(waitDuration, backoffMultiplier));
            } else {
                withIntervalBiFunction(builder, IntervalFunction.ofExponentialRandomBackoff(waitDuration));
            }
        }

        private void configureExponentialBackoff(InstanceProperties properties, RetryConfig.Builder<Object> builder) {
            Duration waitDuration = properties.getWaitDuration();
            Double backoffMultiplier = properties.getExponentialBackoffMultiplier();
            Duration maxWaitDuration = properties.getExponentialMaxWaitDuration();
            if (maxWaitDuration != null &&
                backoffMultiplier != null) {
                withIntervalBiFunction(builder, IntervalFunction.ofExponentialBackoff(waitDuration, backoffMultiplier, maxWaitDuration));
            } else if (backoffMultiplier != null) {
                withIntervalBiFunction(builder, IntervalFunction.ofExponentialBackoff(waitDuration, backoffMultiplier));
            } else {
                withIntervalBiFunction(builder, IntervalFunction.ofExponentialBackoff(waitDuration));
            }
        }

        private void configureRandomizedWait(InstanceProperties properties, RetryConfig.Builder<Object> builder) {
            Duration waitDuration = properties.getWaitDuration();
            Double randomizedWaitFactor = properties.getRandomizedWaitFactor();
            if (randomizedWaitFactor != null) {
                withIntervalBiFunction(builder, IntervalFunction.ofRandomized(waitDuration, randomizedWaitFactor));
            } else {
                withIntervalBiFunction(builder, IntervalFunction.ofRandomized(waitDuration));
            }
        }

        private void withIntervalBiFunction(RetryConfig.Builder<Object> builder, IntervalFunction intervalFunction) {
            builder.intervalBiFunction(IntervalBiFunction.ofIntervalFunction(intervalFunction));
        }

        /**
         * Class storing property values for configuring {@link io.github.resilience4j.retry.Retry}
         * instances.
         */
        public static class InstanceProperties {
    ✗ (1) • 904ms

## Activity

    $ Get-Command python, javac -ErrorAction SilentlyContinue; Get-ChildItem Env:JAVA_HOME -ErrorAction SilentlyContinue; Get-Content resilience4j-framework-common/src/test/java/io/github/resilience4j/common/retry/configuration/RetryConfigurationPropertiesTest.java | Select-Object -Skip 300 -First 85; Get-Content resilience4j-core/src/main/java/io/github/resilience4j/core/IntervalFunction.java | Select-Object -Skip 90 -First 70

    CommandType     Name                                               Version    Source
    -----------     ----                                               -------    ------
    Application     python.exe                                         3.11.5150… C:\ProgramData\anaconda3\python.exe
            defaultConfig.setWaitDuration(Duration.ofMillis(100L));

            CommonRetryConfigurationProperties.InstanceProperties sharedConfigWithDefaultConfig = new CommonRetryConfigurationProperties.InstanceProperties();
            sharedConfigWithDefaultConfig.setWaitDuration(Duration.ofMillis(1000L));
            sharedConfigWithDefaultConfig.setBaseConfig("defaultConfig");

            CommonRetryConfigurationProperties.InstanceProperties instanceWithSharedConfig = new CommonRetryConfigurationProperties.InstanceProperties();
            instanceWithSharedConfig.setBaseConfig("sharedConfig");


            CommonRetryConfigurationProperties retryConfigurationProperties = new CommonRetryConfigurationProperties();
            retryConfigurationProperties.getConfigs().put("defaultConfig", defaultConfig);
            retryConfigurationProperties.getConfigs().put("sharedConfig", sharedConfigWithDefaultConfig);
            retryConfigurationProperties.getInstances().put("instanceWithSharedConfig", instanceWithSharedConfig);


            RetryConfig instance = retryConfigurationProperties
                .createRetryConfig("instanceWithSharedConfig", compositeRetryCustomizer());
            assertThat(instance).isNotNull();
            assertThat(instance.getMaxAttempts()).isEqualTo(10);
            assertThat(instance.getIntervalBiFunction().apply(1, null)).isEqualTo(1000L);
        }

        @Test
        void getBackendPropertiesPropertiesWithoutDefaultConfig() {
            //Given
            CommonRetryConfigurationProperties.InstanceProperties backendWithoutBaseConfig = new CommonRetryConfigurationProperties.InstanceProperties();

            CommonRetryConfigurationProperties retryConfigurationProperties = new CommonRetryConfigurationProperties();
            retryConfigurationProperties.getInstances().put("backendWithoutBaseConfig", backendWithoutBaseConfig);

            //Then
            assertThat(retryConfigurationProperties.getInstances()).hasSize(1);

            // Should get defaults
            CommonRetryConfigurationProperties.InstanceProperties retryProperties =
                retryConfigurationProperties.getBackendProperties("backendWithoutBaseConfig");
            assertThat(retryProperties).isNotNull();
            assertThat(retryProperties.getEnableExponentialBackoff()).isNull();
            assertThat(retryProperties.getEnableRandomizedWait()).isNull();
        }

        @Test
        void getBackendPropertiesPropertiesWithDefaultConfig() {
            //Given
            CommonRetryConfigurationProperties.InstanceProperties defaultProperties = new CommonRetryConfigurationProperties.InstanceProperties();
            defaultProperties.setEnableExponentialBackoff(true);

            CommonRetryConfigurationProperties.InstanceProperties backendWithoutBaseConfig = new CommonRetryConfigurationProperties.InstanceProperties();

            CommonRetryConfigurationProperties retryConfigurationProperties = new CommonRetryConfigurationProperties();
            retryConfigurationProperties.getConfigs().put("default", defaultProperties);
            retryConfigurationProperties.getInstances().put("backendWithoutBaseConfig", backendWithoutBaseConfig);

            //Then
            assertThat(retryConfigurationProperties.getInstances()).hasSize(1);

            // Should get default config and overwrite enableExponentialBackoff but not enableRandomizedWait
            CommonRetryConfigurationProperties.InstanceProperties retryProperties =
                retryConfigurationProperties.getBackendProperties("backendWithoutBaseConfig");
            assertThat(retryProperties).isNotNull();
            assertThat(retryProperties.getEnableExponentialBackoff()).isTrue();
            assertThat(retryProperties.getEnableRandomizedWait()).isNull();
        }

        private CompositeCustomizer<RetryConfigCustomizer> compositeRetryCustomizer() {
            return new CompositeCustomizer<>(Collections.emptyList());
        }
    }

        static IntervalFunction ofRandomized() {
            return ofRandomized(DEFAULT_INITIAL_INTERVAL, DEFAULT_RANDOMIZATION_FACTOR);
        }

        static IntervalFunction ofExponentialBackoff(long initialIntervalMillis, double multiplier, long maxIntervalMillis) {
            checkInterval(maxIntervalMillis);
            return attempt -> {
                checkAttempt(attempt);
                final long interval = ofExponentialBackoff(initialIntervalMillis, multiplier)
                    .apply(attempt);
                return Math.min(interval, maxIntervalMillis);
            };
        }

        static IntervalFunction ofExponentialBackoff(Duration initialInterval, double multiplier, Duration maxInterval) {
            return ofExponentialBackoff(initialInterval.toMillis(), multiplier, maxInterval.toMillis());
        }

        static IntervalFunction ofExponentialBackoff(long initialIntervalMillis, double multiplier) {
            return of(initialIntervalMillis, x -> (long) (x * multiplier));
        }

        static IntervalFunction ofExponentialBackoff(Duration initialInterval, double multiplier) {
            return ofExponentialBackoff(initialInterval.toMillis(), multiplier);
        }

        static IntervalFunction ofExponentialBackoff(long initialIntervalMillis) {
            return ofExponentialBackoff(initialIntervalMillis, DEFAULT_MULTIPLIER);
        }

        static IntervalFunction ofExponentialBackoff(Duration initialInterval) {
            return ofExponentialBackoff(initialInterval.toMillis(), DEFAULT_MULTIPLIER);
        }

        static IntervalFunction ofExponentialBackoff() {
            return ofExponentialBackoff(DEFAULT_INITIAL_INTERVAL, DEFAULT_MULTIPLIER);
        }

        static IntervalFunction ofExponentialRandomBackoff(
            long initialIntervalMillis,
            double multiplier,
            double randomizationFactor,
            long maxIntervalMillis
        ) {
            checkInterval(maxIntervalMillis);
            checkRandomizationFactor(randomizationFactor);
            return attempt -> {
                checkAttempt(attempt);
                final long interval = ofExponentialRandomBackoff(initialIntervalMillis, multiplier, randomizationFactor)
                    .apply(attempt);
                return Math.min(interval, maxIntervalMillis);
            };
        }

        static IntervalFunction ofExponentialRandomBackoff(
            long initialIntervalMillis,
            double multiplier,
            double randomizationFactor
        ) {
            checkInterval(initialIntervalMillis);
            checkRandomizationFactor(randomizationFactor);
            return attempt -> {
                checkAttempt(attempt);
                final long interval = of(initialIntervalMillis, x -> (long) (x * multiplier))
                    .apply(attempt);
                return (long) randomize(interval, randomizationFactor);
            };
        }


    ✓ • 2.11s

## Activity

    $ rg -n 'getEnable|getExponential|getEventConsumer|getRandomized|getBackendProperties' resilience4j-framework-common/src/test/java/io/github/resilience4j/common/retry/configuration; Get-Content resilience4j-framework-common/src/main/java/io/github/resilience4j/common/retry/configuration/CommonRetryConfigurationProperties.java | Select-Object -Skip 465 -First 40; Get-Content resilience4j-core/src/test/java/io/github/resilience4j/core/IntervalFunctionTest.java | Select-Object -First 30; Get-Content resilience4j-framework-common/src/main/java/io/github/resilience4j/common/retry/configuration/RetryConfigCustomizer.java
    resilience4j-framework-common/src/test/java/io/github/resilience4j/common/retry/configuration\RetryConfigurationPropertiesTest.java:325:    void getBackendPropertiesPropertiesWithoutDefaultConfig() {
    resilience4j-framework-common/src/test/java/io/github/resilience4j/common/retry/configuration\RetryConfigurationPropertiesTest.java:337:            retryConfigurationProperties.getBackendProperties("backendWithoutBaseConfig");
    resilience4j-framework-common/src/test/java/io/github/resilience4j/common/retry/configuration\RetryConfigurationPropertiesTest.java:339:        assertThat(retryProperties.getEnableExponentialBackoff()).isNull();
    resilience4j-framework-common/src/test/java/io/github/resilience4j/common/retry/configuration\RetryConfigurationPropertiesTest.java:340:        assertThat(retryProperties.getEnableRandomizedWait()).isNull();
    resilience4j-framework-common/src/test/java/io/github/resilience4j/common/retry/configuration\RetryConfigurationPropertiesTest.java:344:    void getBackendPropertiesPropertiesWithDefaultConfig() {
    resilience4j-framework-common/src/test/java/io/github/resilience4j/common/retry/configuration\RetryConfigurationPropertiesTest.java:360:            retryConfigurationProperties.getBackendProperties("backendWithoutBaseConfig");
    resilience4j-framework-common/src/test/java/io/github/resilience4j/common/retry/configuration\RetryConfigurationPropertiesTest.java:362:        assertThat(retryProperties.getEnableExponentialBackoff()).isTrue();
    resilience4j-framework-common/src/test/java/io/github/resilience4j/common/retry/configuration\RetryConfigurationPropertiesTest.java:363:        assertThat(retryProperties.getEnableRandomizedWait()).isNull();
            @Nullable
            public Duration getExponentialMaxWaitDuration() {
                return exponentialMaxWaitDuration;
            }

            public InstanceProperties setExponentialMaxWaitDuration(Duration exponentialMaxWaitDuration) {
                if (exponentialMaxWaitDuration.isNegative()) {
                    throw new IllegalArgumentException(
                        "Illegal argument exponentialMaxWaitDuration: " + exponentialMaxWaitDuration + " is negative");
                }
                this.exponentialMaxWaitDuration = exponentialMaxWaitDuration;
                return this;
            }

            @Nullable
            public Boolean getEnableRandomizedWait() {
                return enableRandomizedWait;
            }

            public InstanceProperties setEnableRandomizedWait(Boolean enableRandomizedWait) {
                this.enableRandomizedWait = enableRandomizedWait;
                return this;
            }

            @Nullable
            public Double getRandomizedWaitFactor() {
                return randomizedWaitFactor;
            }

            public InstanceProperties setRandomizedWaitFactor(Double randomizedWaitFactor) {
                if (randomizedWaitFactor < 0 || randomizedWaitFactor >= 1) {
                    throw new IllegalArgumentException(
                        "Illegal argument randomizedWaitFactor: " + randomizedWaitFactor + " is not in range [0..1)");
                }
                this.randomizedWaitFactor = randomizedWaitFactor;
                return this;
            }

            @Nullable
            public Boolean getFailAfterMaxAttempts() { return failAfterMaxAttempts; }
    /*
     *
     * Copyright 2026
     *
     * Licensed under the Apache License, Version 2.0 (the "License"); you may not use this file except
     * in compliance with the License. You may obtain a copy of the License at
     *
     * http://www.apache.org/licenses/LICENSE-2.0
     *
     * Unless required by applicable law or agreed to in writing, software distributed under the License
     * is distributed on an "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express
     * or implied. See the License for the specific language governing permissions and limitations under
     * the License.
     *
     *
     */
    package io.github.resilience4j.core;

    import java.time.Duration;
    import java.util.List;

    import org.junit.jupiter.api.Test;

    import static org.assertj.core.api.Assertions.assertThat;
    import static org.assertj.core.api.Assertions.assertThatThrownBy;

    class IntervalFunctionTest {

        @Test
        void shouldRejectNonPositiveDuration() {
    package io.github.resilience4j.common.retry.configuration;

    import io.github.resilience4j.common.CustomizerWithName;
    import io.github.resilience4j.core.lang.NonNull;
    import io.github.resilience4j.retry.RetryConfig;

    import java.util.function.Consumer;

    /**
     * Enable customization retry configuration builders programmatically.
     */
    public interface RetryConfigCustomizer extends CustomizerWithName {

        /**
         * Retry configuration builder.
         *
         * @param configBuilder to be customized
         */
        void customize(RetryConfig.Builder configBuilder);

        /**
         * A convenient method to create RetryConfigCustomizer using {@link Consumer}
         *
         * @param instanceName the name of the instance
         * @param consumer     delegate call to Consumer when  {@link RetryConfigCustomizer#customize(RetryConfig.Builder)}
         *                     is called
         * @return Customizer instance
         */
        static RetryConfigCustomizer of(@NonNull String instanceName,
            @NonNull Consumer<RetryConfig.Builder> consumer) {
            return new RetryConfigCustomizer() {

                @Override
                public void customize(RetryConfig.Builder builder) {
                    consumer.accept(builder);
                }

                @Override
                public String name() {
                    return instanceName;
                }
            };
        }
    }
    ✓ • 773ms

## Activity

    file changes: Completed · 1 changes
    Update { move_path: None }: C:\Users\Adithya\OneDrive\Desktop\test\resilience4j\resilience4j-core\src\main\java\io\github\resilience4j\core\IntervalFunction.java
    @@ -97,6 +97,5 @@
             checkInterval(maxIntervalMillis);
    +        final IntervalFunction backoff = ofExponentialBackoff(initialIntervalMillis, multiplier);
             return attempt -> {
    -            checkAttempt(attempt);
    -            final long interval = ofExponentialBackoff(initialIntervalMillis, multiplier)
    -                .apply(attempt);
    +            final long interval = backoff.apply(attempt);
                 return Math.min(interval, maxIntervalMillis);
    @@ -110,2 +109,3 @@
         static IntervalFunction ofExponentialBackoff(long initialIntervalMillis, double multiplier) {
    +        checkMultiplier(multiplier);
             return of(initialIntervalMillis, x -> (long) (x * multiplier));
    @@ -136,7 +136,5 @@
             checkInterval(maxIntervalMillis);
    -        checkRandomizationFactor(randomizationFactor);
    +        final IntervalFunction backoff = ofExponentialRandomBackoff(initialIntervalMillis, multiplier, randomizationFactor);
             return attempt -> {
    -            checkAttempt(attempt);
    -            final long interval = ofExponentialRandomBackoff(initialIntervalMillis, multiplier, randomizationFactor)
    -                .apply(attempt);
    +            final long interval = backoff.apply(attempt);
                 return Math.min(interval, maxIntervalMillis);
    @@ -151,2 +149,3 @@
             checkInterval(initialIntervalMillis);
    +        checkMultiplier(multiplier);
             checkRandomizationFactor(randomizationFactor);
    @@ -255,5 +254,12 @@
         static void checkRandomizationFactor(double randomizationFactor) {
    -        if (randomizationFactor < 0.0 || randomizationFactor > 1.0) {
    +        if (!Double.isFinite(randomizationFactor) || randomizationFactor < 0.0 || randomizationFactor > 1.0) {
    +            throw new IllegalArgumentException(
    +                "Illegal argument randomizationFactor: " + randomizationFactor + " must be finite and in range [0..1]");
    +        }
    +    }
    +
    +    static void checkMultiplier(double multiplier) {
    +        if (!Double.isFinite(multiplier) || multiplier <= 0.0) {
                 throw new IllegalArgumentException(
    -                "Illegal argument randomizationFactor: " + randomizationFactor);
    +                "Illegal argument multiplier: " + multiplier + " must be finite and greater than 0");
             }

## Activity

    file changes: Completed · 1 changes
    Update { move_path: None }: C:\Users\Adithya\OneDrive\Desktop\test\resilience4j\resilience4j-framework-common\src\main\java\io\github\resilience4j\common\retry\configuration\CommonRetryConfigurationProperties.java
    @@ -26,4 +26,6 @@
     import java.util.HashMap;
    +import java.util.LinkedHashSet;
     import java.util.Map;
     import java.util.Objects;
    +import java.util.Set;
     import java.util.function.BiConsumer;
    @@ -94,19 +96,61 @@
             CompositeCustomizer<RetryConfigCustomizer> compositeRetryCustomizer, String instanceName) {
    -        RetryConfig baseConfig = null;
    +        return resolveRetryConfig(instanceProperties, compositeRetryCustomizer, instanceName,
    +            new LinkedHashSet<>()).config();
    +    }
    +
    +    private ResolvedRetryConfig resolveRetryConfig(@Nullable InstanceProperties instanceProperties,
    +        CompositeCustomizer<RetryConfigCustomizer> compositeRetryCustomizer, String instanceName,
    +        Set<String> path) {
    +        ResolvedRetryConfig base = null;
    +        String baseName = null;
             if (instanceProperties != null && StringUtils.isNotEmpty(instanceProperties.getBaseConfig())) {
    -            InstanceProperties baseProperties = configs.get(instanceProperties.getBaseConfig());
    +            baseName = instanceProperties.getBaseConfig();
    +        } else if (!instanceName.equals(DEFAULT) && configs.get(DEFAULT) != null) {
    +            baseName = DEFAULT;
    +        }
    +        if (baseName != null) {
    +            InstanceProperties baseProperties = configs.get(baseName);
                 if (baseProperties == null) {
    -                throw new ConfigurationNotFoundException(instanceProperties.getBaseConfig());
    +                throw new ConfigurationNotFoundException(baseName);
                 }
    -            ConfigUtils.mergePropertiesIfAny(baseProperties, instanceProperties);
    -            baseConfig = createRetryConfig(baseProperties, compositeRetryCustomizer, instanceProperties.getBaseConfig());
    -        } else if (!instanceName.equals(DEFAULT) && configs.get(DEFAULT) != null) {
    -            if (instanceProperties != null) {
    -                ConfigUtils.mergePropertiesIfAny(configs.get(DEFAULT), instanceProperties);
    +            if (!path.add(baseName)) {
    +                throw new IllegalArgumentException("Circular retry configuration: "
    +                    + String.join(" -> ", path) + " -> " + baseName);
    +            }
    +            base = resolveRetryConfig(baseProperties, compositeRetryCustomizer, baseName, path);
    +            path.remove(baseName);
    +            if (instanceProperties != null && instanceProperties.getEventConsumerBufferSize() == null
    +                && baseProperties.getEventConsumerBufferSize() != null) {
    +                instanceProperties.setEventConsumerBufferSize(baseProperties.getEventConsumerBufferSize());
                 }
    -            baseConfig = createRetryConfig(configs.get(DEFAULT), compositeRetryCustomizer, DEFAULT);
             }
    -        return buildConfig(baseConfig != null ? from(baseConfig) : custom(), instanceProperties, compositeRetryCustomizer, instanceName);
    +        InstanceProperties intervalProperties = resolveIntervalProperties(
    +            base != null ? base.intervalProperties() : new InstanceProperties(), instanceProperties);
    +        RetryConfig config = buildConfig(base != null ? from(base.config()) : custom(),
    +            instanceProperties, intervalProperties, compositeRetryCustomizer, instanceName);
    +        return new ResolvedRetryConfig(config, intervalProperties);
         }

    +    private record ResolvedRetryConfig(RetryConfig config, InstanceProperties intervalProperties) {}
    +
    +    private InstanceProperties resolveIntervalProperties(InstanceProperties base,
    +        @Nullable InstanceProperties properties) {
    +        if (properties == null) {
    +            return base;
    +        }
    +        InstanceProperties resolved = new InstanceProperties();
    +        resolved.waitDuration = properties.waitDuration != null ? properties.waitDuration : base.waitDuration;
    +        resolved.enableExponentialBackoff = properties.enableExponentialBackoff != null
    +            ? properties.enableExponentialBackoff : base.enableExponentialBackoff;
    +        resolved.enableRandomizedWait = properties.enableRandomizedWait != null
    +            ? properties.enableRandomizedWait : base.enableRandomizedWait;
    +        resolved.exponentialBackoffMultiplier = properties.exponentialBackoffMultiplier != null
    +            ? properties.exponentialBackoffMultiplier : base.exponentialBackoffMultiplier;
    +        resolved.randomizedWaitFactor = properties.randomizedWaitFactor != null
    +            ? properties.randomizedWaitFactor : base.randomizedWaitFactor;
    +        resolved.exponentialMaxWaitDuration = properties.exponentialMaxWaitDuration != null
    +            ? properties.exponentialMaxWaitDuration : base.exponentialMaxWaitDuration;
    +        return resolved;
    +    }
    +
         /**
    @@ -118,2 +162,3 @@
                                         @Nullable InstanceProperties properties,
    +                                    InstanceProperties intervalProperties,
                                         CompositeCustomizer<RetryConfigCustomizer> compositeRetryCustomizer,
    @@ -121,3 +166,7 @@
             if (properties != null) {
    -            configureRetryIntervalFunction(properties, builder);
    +            if (properties.waitDuration != null || properties.enableExponentialBackoff != null
    +                || properties.enableRandomizedWait != null || properties.exponentialBackoffMultiplier != null
    +                || properties.randomizedWaitFactor != null || properties.exponentialMaxWaitDuration != null) {
    +                configureRetryIntervalFunction(intervalProperties, builder);
    +            }


## Activity

    $ @'
        from pathlib import Path
        p = Path('resilience4j-framework-common/src/main/java/io/github/resilience4j/common/retry/configuration/CommonRetryConfigurationProperties.java')
        s = p.read_text()
        a = s.index('        // these take precedence')
        b = s.index('    private void withIntervalBiFunction', a)
        s = s[:a] + '''        Duration waitDuration = properties.getWaitDuration() != null
                    ? properties.getWaitDuration() : Duration.ofMillis(RetryConfig.DEFAULT_WAIT_DURATION);
                double multiplier = properties.getExponentialBackoffMultiplier() != null
                    ? properties.getExponentialBackoffMultiplier() : IntervalFunction.DEFAULT_MULTIPLIER;
                double factor = properties.getRandomizedWaitFactor() != null
                    ? properties.getRandomizedWaitFactor() : IntervalFunction.DEFAULT_RANDOMIZATION_FACTOR;
                Duration maximum = properties.getExponentialMaxWaitDuration();
                boolean exponential = Boolean.TRUE.equals(properties.getEnableExponentialBackoff());
                boolean randomized = Boolean.TRUE.equals(properties.getEnableRandomizedWait());
                if (exponential && randomized) {
                    withIntervalBiFunction(builder, maximum != null
                        ? IntervalFunction.ofExponentialRandomBackoff(waitDuration, multiplier, factor, maximum)
                        : IntervalFunction.ofExponentialRandomBackoff(waitDuration, multiplier, factor));
                } else if (exponential) {
                    withIntervalBiFunction(builder, maximum != null
                        ? IntervalFunction.ofExponentialBackoff(waitDuration, multiplier, maximum)
                        : IntervalFunction.ofExponentialBackoff(waitDuration, multiplier));
                } else if (randomized) {
                    withIntervalBiFunction(builder, IntervalFunction.ofRandomized(waitDuration, factor));
                } else {
                    builder.waitDuration(waitDuration);
                }
            }

        ''' + s[b:]
        s = s.replace('''            if (exponentialBackoffMultiplier <= 0) {''', '''            Objects.requireNonNull(exponentialBackoffMultiplier, "exponentialBackoffMultiplier");
                    if (!Double.isFinite(exponentialBackoffMultiplier) || exponentialBackoffMultiplier <= 0) {''')
        s = s.replace(' + " is less or equal 0");', ' + " must be finite and greater than 0");')
        s = s.replace('''            if (randomizedWaitFactor < 0 || randomizedWaitFactor >= 1) {''', '''            Objects.requireNonNull(randomizedWaitFactor, "randomizedWaitFactor");
                    if (!Double.isFinite(randomizedWaitFactor) || randomizedWaitFactor < 0 || randomizedWaitFactor >= 1) {''')
        p.write_text(s)
        '@ | python -
    ✓ • 733ms

## Assistant

The core validation fixes are in place. The shared resolver now carries inherited delay settings separately from the built configuration, so a child can override one setting without losing the others. I’ll add regressions for those cases, configuration cycles, and custom function precedence.

## Activity

    file changes: Completed · 1 changes
    Update { move_path: None }: C:\Users\Adithya\OneDrive\Desktop\test\resilience4j\resilience4j-core\src\test\java\io\github\resilience4j\core\IntervalFunctionTest.java
    @@ -29,2 +29,51 @@
         @Test
    +    void shouldRejectInvalidMultipliersAtConstruction() {
    +        for (double multiplier : new double[] { -1, 0, Double.NaN,
    +            Double.NEGATIVE_INFINITY, Double.POSITIVE_INFINITY }) {
    +            assertThatThrownBy(() -> IntervalFunction.ofExponentialBackoff(100, multiplier))
    +                .isInstanceOf(IllegalArgumentException.class).hasMessageContaining("multiplier");
    +            assertThatThrownBy(() -> IntervalFunction.ofExponentialBackoff(100, multiplier, 1000))
    +                .isInstanceOf(IllegalArgumentException.class).hasMessageContaining("multiplier");
    +            assertThatThrownBy(() -> IntervalFunction.ofExponentialRandomBackoff(100, multiplier, 0.5))
    +                .isInstanceOf(IllegalArgumentException.class).hasMessageContaining("multiplier");
    +            assertThatThrownBy(() -> IntervalFunction.ofExponentialRandomBackoff(100, multiplier, 0.5, 1000))
    +                .isInstanceOf(IllegalArgumentException.class).hasMessageContaining("multiplier");
    +        }
    +    }
    +
    +    @Test
    +    void shouldRejectNonFiniteRandomizationAtConstruction() {
    +        for (double factor : new double[] { Double.NaN, Double.NEGATIVE_INFINITY, Double.POSITIVE_INFINITY }) {
    +            assertThatThrownBy(() -> IntervalFunction.ofRandomized(100, factor))
    +                .isInstanceOf(IllegalArgumentException.class).hasMessageContaining("randomizationFactor");
    +            assertThatThrownBy(() -> IntervalFunction.ofExponentialRandomBackoff(100, 2, factor))
    +                .isInstanceOf(IllegalArgumentException.class).hasMessageContaining("randomizationFactor");
    +            assertThatThrownBy(() -> IntervalFunction.ofExponentialRandomBackoff(100, 2, factor, 1000))
    +                .isInstanceOf(IllegalArgumentException.class).hasMessageContaining("randomizationFactor");
    +        }
    +    }
    +
    +    @Test
    +    void cappedFactoriesShouldValidateInitialIntervalImmediately() {
    +        for (long initial : new long[] { -1, 0 }) {
    +            assertThatThrownBy(() -> IntervalFunction.ofExponentialBackoff(initial, 2, 1000))
    +                .isInstanceOf(IllegalArgumentException.class);
    +            assertThatThrownBy(() -> IntervalFunction.ofExponentialRandomBackoff(initial, 2, 0.5, 1000))
    +                .isInstanceOf(IllegalArgumentException.class);
    +            assertThatThrownBy(() -> IntervalFunction.ofExponentialBackoff(Duration.ofMillis(initial), 2, Duration.ofSeconds(1)))
    +                .isInstanceOf(IllegalArgumentException.class);
    +            assertThatThrownBy(() -> IntervalFunction.ofExponentialRandomBackoff(Duration.ofMillis(initial), 2, 0.5, Duration.ofSeconds(1)))
    +                .isInstanceOf(IllegalArgumentException.class);
    +        }
    +    }
    +
    +    @Test
    +    void shouldPreservePositiveMultipliersAndCapsBelowInitialInterval() {
    +        assertThat(IntervalFunction.ofExponentialBackoff(100, 0.5).apply(2)).isEqualTo(50L);
    +        assertThat(IntervalFunction.ofExponentialBackoff(100, 1).apply(2)).isEqualTo(100L);
    +        assertThat(IntervalFunction.ofExponentialBackoff(100, 2, 50).apply(1)).isEqualTo(50L);
    +        assertThat(IntervalFunction.ofExponentialRandomBackoff(100, 2, 0, 50).apply(1)).isEqualTo(50L);
    +    }
    +
    +    @Test
         void shouldRejectNonPositiveDuration() {

## Activity

    $ Get-ChildItem 'C:/Users/Adithya/.jdks','C:/Users/Adithya/.gradle/jdks','C:/Program Files/Microsoft','C:/Program Files/Android/Android Studio/jbr/bin' -ErrorAction SilentlyContinue | Select-Object FullName; git diff --stat; Get-Content resilience4j-framework-common/src/main/java/io/github/resilience4j/common/retry/configuration/CommonRetryConfigurationProperties.java | Select-Object -Skip 90 -First 125

     .../github/resilience4j/core/IntervalFunction.java |  24 ++--
     .../resilience4j/core/IntervalFunctionTest.java    |  49 +++++++
     .../CommonRetryConfigurationProperties.java        | 156 +++++++++++----------
     3 files changed, 149 insertions(+), 80 deletions(-)
    FullName
    --------
    C:\Program Files\Microsoft\OneDrive
        /**
         * @param instanceProperties the retry backend spring properties
         * @return the retry configuration
         */
        public RetryConfig createRetryConfig(@Nullable InstanceProperties instanceProperties,
            CompositeCustomizer<RetryConfigCustomizer> compositeRetryCustomizer, String instanceName) {
            return resolveRetryConfig(instanceProperties, compositeRetryCustomizer, instanceName,
                new LinkedHashSet<>()).config();
        }

        private ResolvedRetryConfig resolveRetryConfig(@Nullable InstanceProperties instanceProperties,
            CompositeCustomizer<RetryConfigCustomizer> compositeRetryCustomizer, String instanceName,
            Set<String> path) {
            ResolvedRetryConfig base = null;
            String baseName = null;
            if (instanceProperties != null && StringUtils.isNotEmpty(instanceProperties.getBaseConfig())) {
                baseName = instanceProperties.getBaseConfig();
            } else if (!instanceName.equals(DEFAULT) && configs.get(DEFAULT) != null) {
                baseName = DEFAULT;
            }
            if (baseName != null) {
                InstanceProperties baseProperties = configs.get(baseName);
                if (baseProperties == null) {
                    throw new ConfigurationNotFoundException(baseName);
                }
                if (!path.add(baseName)) {
                    throw new IllegalArgumentException("Circular retry configuration: "
                        + String.join(" -> ", path) + " -> " + baseName);
                }
                base = resolveRetryConfig(baseProperties, compositeRetryCustomizer, baseName, path);
                path.remove(baseName);
                if (instanceProperties != null && instanceProperties.getEventConsumerBufferSize() == null
                    && baseProperties.getEventConsumerBufferSize() != null) {
                    instanceProperties.setEventConsumerBufferSize(baseProperties.getEventConsumerBufferSize());
                }
            }
            InstanceProperties intervalProperties = resolveIntervalProperties(
                base != null ? base.intervalProperties() : new InstanceProperties(), instanceProperties);
            RetryConfig config = buildConfig(base != null ? from(base.config()) : custom(),
                instanceProperties, intervalProperties, compositeRetryCustomizer, instanceName);
            return new ResolvedRetryConfig(config, intervalProperties);
        }

        private record ResolvedRetryConfig(RetryConfig config, InstanceProperties intervalProperties) {}

        private InstanceProperties resolveIntervalProperties(InstanceProperties base,
            @Nullable InstanceProperties properties) {
            if (properties == null) {
                return base;
            }
            InstanceProperties resolved = new InstanceProperties();
            resolved.waitDuration = properties.waitDuration != null ? properties.waitDuration : base.waitDuration;
            resolved.enableExponentialBackoff = properties.enableExponentialBackoff != null
                ? properties.enableExponentialBackoff : base.enableExponentialBackoff;
            resolved.enableRandomizedWait = properties.enableRandomizedWait != null
                ? properties.enableRandomizedWait : base.enableRandomizedWait;
            resolved.exponentialBackoffMultiplier = properties.exponentialBackoffMultiplier != null
                ? properties.exponentialBackoffMultiplier : base.exponentialBackoffMultiplier;
            resolved.randomizedWaitFactor = properties.randomizedWaitFactor != null
                ? properties.randomizedWaitFactor : base.randomizedWaitFactor;
            resolved.exponentialMaxWaitDuration = properties.exponentialMaxWaitDuration != null
                ? properties.exponentialMaxWaitDuration : base.exponentialMaxWaitDuration;
            return resolved;
        }

        /**
         * @param properties the configured spring backend properties
         * @return retry config builder instance
         */
        @SuppressWarnings("unchecked")
        private RetryConfig buildConfig(RetryConfig.Builder builder,
                                        @Nullable InstanceProperties properties,
                                        InstanceProperties intervalProperties,
                                        CompositeCustomizer<RetryConfigCustomizer> compositeRetryCustomizer,
                                        String backend) {
            if (properties != null) {
                if (properties.waitDuration != null || properties.enableExponentialBackoff != null
                    || properties.enableRandomizedWait != null || properties.exponentialBackoffMultiplier != null
                    || properties.randomizedWaitFactor != null || properties.exponentialMaxWaitDuration != null) {
                    configureRetryIntervalFunction(intervalProperties, builder);
                }

                if (properties.getMaxAttempts() != null && properties.getMaxAttempts() != 0) {
                    builder.maxAttempts(properties.getMaxAttempts());
                }

                if (properties.getRetryExceptionPredicate() != null) {
                    Predicate<Throwable> predicate = ClassUtils
                        .instantiatePredicateClass(properties.getRetryExceptionPredicate());
                    builder.retryOnException(predicate);
                }

                if (properties.getIgnoreExceptions() != null) {
                    builder.ignoreExceptions(properties.getIgnoreExceptions());
                }

                if (properties.getRetryExceptions() != null) {
                    builder.retryExceptions(properties.getRetryExceptions());
                }

                if (properties.getResultPredicate() != null) {
                    Predicate<Object> predicate = ClassUtils
                        .instantiatePredicateClass(properties.getResultPredicate());
                    builder.retryOnResult(predicate);
                }

                if(properties.getConsumeResultBeforeRetryAttempt() != null){
                    BiConsumer<Integer, Object> biConsumer = ClassUtils.instantiateBiConsumer(properties.getConsumeResultBeforeRetryAttempt());
                    builder.consumeResultBeforeRetryAttempt(biConsumer);
                }

                if (properties.getIntervalBiFunction() != null) {
                    IntervalBiFunction<Object> intervalBiFunction = ClassUtils
                        .instantiateIntervalBiFunctionClass(properties.getIntervalBiFunction());
                    builder.intervalBiFunction(intervalBiFunction);
                }
                if(properties.getFailAfterMaxAttempts() != null) {
                    builder.failAfterMaxAttempts(properties.getFailAfterMaxAttempts());
                }
            }

            compositeRetryCustomizer.getCustomizer(backend)
                .ifPresent(customizer -> customizer.customize(builder));

            return builder.build();

    ✓ • 877ms

## Activity

    file changes: Completed · 1 changes
    Update { move_path: None }: C:\Users\Adithya\OneDrive\Desktop\test\resilience4j\resilience4j-framework-common\src\test\java\io\github\resilience4j\common\retry\configuration\CommonRetryConfigurationPropertiesTest.java
    @@ -19,2 +19,6 @@
     import io.github.resilience4j.common.CompositeCustomizer;
    +import io.github.resilience4j.common.retry.configuration.CommonRetryConfigurationProperties.InstanceProperties;
    +import io.github.resilience4j.core.ConfigurationNotFoundException;
    +import io.github.resilience4j.core.IntervalBiFunction;
    +import io.github.resilience4j.core.functions.Either;
     import io.github.resilience4j.retry.RetryConfig;
    @@ -23,2 +27,3 @@
     import static org.assertj.core.api.Assertions.assertThat;
    +import static org.assertj.core.api.Assertions.assertThatThrownBy;

    @@ -31,2 +36,129 @@

    +    @Test
    +    void shouldRejectNonFiniteNumericProperties() {
    +        InstanceProperties properties = new InstanceProperties();
    +        for (double value : new double[] { Double.NaN, Double.NEGATIVE_INFINITY, Double.POSITIVE_INFINITY }) {
    +            assertThatThrownBy(() -> properties.setExponentialBackoffMultiplier(value))
    +                .isInstanceOf(IllegalArgumentException.class).hasMessageContaining("exponentialBackoffMultiplier");
    +            assertThatThrownBy(() -> properties.setRandomizedWaitFactor(value))
    +                .isInstanceOf(IllegalArgumentException.class).hasMessageContaining("randomizedWaitFactor");
    +        }
    +        assertThatThrownBy(() -> properties.setExponentialBackoffMultiplier(null))
    +            .isInstanceOf(NullPointerException.class).hasMessage("exponentialBackoffMultiplier");
    +        assertThatThrownBy(() -> properties.setRandomizedWaitFactor(null))
    +            .isInstanceOf(NullPointerException.class).hasMessage("randomizedWaitFactor");
    +        assertThat(properties.setExponentialBackoffMultiplier(0.5).getExponentialBackoffMultiplier()).isEqualTo(0.5);
    +    }
    +
    +    @Test
    +    void shouldUseDefaultDurationWhenBackoffIsEnabled() {
    +        InstanceProperties instance = new InstanceProperties().setEnableExponentialBackoff(true);
    +        RetryConfig config = createConfig(new CommonRetryConfigurationProperties(), instance);
    +        assertThat(config.getIntervalBiFunction().apply(1, null)).isEqualTo(500L);
    +        assertThat(config.getIntervalBiFunction().apply(2, null)).isEqualTo(750L);
    +    }
    +
    +    @Test
    +    void shouldHonorMaximumWithoutExplicitMultiplierOrFactor() {
    +        for (boolean randomized : new boolean[] { false, true }) {
    +            InstanceProperties instance = new InstanceProperties().setWaitDuration(Duration.ofMillis(100))
    +                .setEnableExponentialBackoff(true).setEnableRandomizedWait(randomized)
    +                .setExponentialMaxWaitDuration(Duration.ofMillis(50));
    +            assertThat(createConfig(new CommonRetryConfigurationProperties(), instance)
    +                .getIntervalBiFunction().apply(10, null)).isEqualTo(50L);
    +        }
    +    }
    +
    +    @Test
    +    void shouldHonorRandomizationFactorWithoutExplicitMultiplier() {
    +        InstanceProperties instance = new InstanceProperties().setWaitDuration(Duration.ofMillis(100))
    +            .setEnableExponentialBackoff(true).setEnableRandomizedWait(true).setRandomizedWaitFactor(0.0);
    +        assertThat(createConfig(new CommonRetryConfigurationProperties(), instance)
    +            .getIntervalBiFunction().apply(2, null)).isEqualTo(150L);
    +    }
    +
    +    @Test
    +    void shouldResolveInheritedDelayParametersWithoutMutatingProperties() {
    +        CommonRetryConfigurationProperties properties = new CommonRetryConfigurationProperties();
    +        InstanceProperties base = new InstanceProperties().setWaitDuration(Duration.ofMillis(100))
    +            .setEnableExponentialBackoff(true).setEnableRandomizedWait(true).setRandomizedWaitFactor(0.0);
    +        properties.getConfigs().put("base", base);
    +        InstanceProperties instance = new InstanceProperties().setBaseConfig("base")
    +            .setExponentialBackoffMultiplier(2.0);
    +        assertThat(createConfig(properties, instance).getIntervalBiFunction().apply(2, null)).isEqualTo(200L);
    +        instance.setWaitDuration(Duration.ofMillis(300));
    +        assertThat(createConfig(properties, instance).getIntervalBiFunction().apply(2, null)).isEqualTo(600L);
    +        assertThat(instance.getEnableRandomizedWait()).isNull();
    +        assertThat(instance.getRandomizedWaitFactor()).isNull();
    +        assertThat(base.getWaitDuration()).isEqualTo(Duration.ofMillis(100));
    +    }
    +
    +    @Test
    +    void shouldRejectDirectIndirectAndDefaultFallbackCycles() {
    +        CommonRetryConfigurationProperties properties = new CommonRetryConfigurationProperties();
    +        properties.getConfigs().put("a", new InstanceProperties().setBaseConfig("a"));
    +        assertThatThrownBy(() -> createConfig(properties, new InstanceProperties().setBaseConfig("a")))
    +            .isInstanceOf(IllegalArgumentException.class).hasMessageContaining("a -> a");
    +        properties.getConfigs().put("a", new InstanceProperties().setBaseConfig("b"));
    +        properties.getConfigs().put("b", new InstanceProperties().setBaseConfig("a"));
    +        assertThatThrownBy(() -> createConfig(properties, new InstanceProperties().setBaseConfig("a")))
    +            .isInstanceOf(IllegalArgumentException.class).hasMessageContaining("a -> b -> a");
    +        properties.getConfigs().clear();
    +        properties.getConfigs().put("default", new InstanceProperties().setBaseConfig("a"));
    +        properties.getConfigs().put("a", new InstanceProperties());
    +        assertThatThrownBy(() -> createConfig(properties, new InstanceProperties()))
    +            .isInstanceOf(IllegalArgumentException.class).hasMessageContaining("default -> a -> default");
    +    }
    +
    +    @Test
    +    void shouldAllowSharedBasesAndInstanceNamesMatchingConfigNames() {
    +        CommonRetryConfigurationProperties properties = new CommonRetryConfigurationProperties();
    +        properties.getConfigs().put("service", new InstanceProperties().setWaitDuration(Duration.ofMillis(100)));
    +        for (String name : List.of("service", "other")) {
    +            properties.getInstances().put(name, new InstanceProperties().setBaseConfig("service"));
    +            assertThat(properties.createRetryConfig(name, new CompositeCustomizer<>(List.of()))
    +                .getIntervalBiFunction().apply(1, null)).isEqualTo(100L);
    +        }
    +        assertThatThrownBy(() -> createConfig(properties, new InstanceProperties().setBaseConfig("missing")))
    +            .isInstanceOf(ConfigurationNotFoundException.class);
    +    }
    +
    +    @Test
    +    void shouldPreserveCustomFunctionPrecedenceAndAllowChildDelayOverrides() {
    +        CommonRetryConfigurationProperties properties = new CommonRetryConfigurationProperties();
    +        properties.getConfigs().put("base", new InstanceProperties().setIntervalBiFunction(FixedInterval.class));
    +        InstanceProperties instance = new InstanceProperties().setBaseConfig("base");
    +        assertThat(createConfig(properties, instance).getIntervalBiFunction().apply(1, null)).isEqualTo(42L);
    +        instance.setWaitDuration(Duration.ofMillis(100));
    +        assertThat(createConfig(properties, instance).getIntervalBiFunction().apply(1, null)).isEqualTo(100L);
    +        instance.setIntervalBiFunction(FixedInterval.class);
    +        assertThat(createConfig(properties, instance).getIntervalBiFunction().apply(1, null)).isEqualTo(42L);
    +    }
    +
    +    @Test
    +    void shouldApplyCustomizerAfterResolvedPolicy() {
    +        CommonRetryConfigurationProperties properties = new CommonRetryConfigurationProperties();
    +        properties.getConfigs().put("base", new InstanceProperties().setEnableExponentialBackoff(true));
    +        properties.getInstances().put("service", new InstanceProperties().setBaseConfig("base"));
    +        CompositeCustomizer<RetryConfigCustomizer> customizers = new CompositeCustomizer<>(List.of(
    +            RetryConfigCustomizer.of("base", builder -> builder.waitDuration(Duration.ofMillis(75))),
    +            RetryConfigCustomizer.of("service", builder -> builder.waitDuration(Duration.ofMillis(25)))));
    +        assertThat(properties.createRetryConfig("service", customizers)
    +            .getIntervalBiFunction().apply(2, null)).isEqualTo(25L);
    +        assertThat(properties.createRetryConfig("base", customizers)
    +            .getIntervalBiFunction().apply(2, null)).isEqualTo(75L);
    +    }
    +
    +    private RetryConfig createConfig(CommonRetryConfigurationProperties properties, InstanceProperties instance) {
    +        properties.getInstances().put("service", instance);
    +        return properties.createRetryConfig("service", new CompositeCustomizer<>(List.of()));
    +    }
    +
    +    public static class FixedInterval implements IntervalBiFunction<Object> {
    +        @Override
    +        public Long apply(Integer attempt, Either<Throwable, Object> result) {
    +            return 42L;
    +        }
    +    }
    +
         private static final Consumer<CommonRetryConfigurationProperties.InstanceProperties> WITH_WAIT_DURATION = instanceProperties -> instanceProperties.setWaitDuration(Duration.ofSeconds(1));
    @@ -112,2 +244,2 @@

    -}
    \ No newline at end of file
    +}

## Activity

    $ .\gradlew.bat :resilience4j-core:test :resilience4j-retry:test :resilience4j-framework-common:test

    ERROR: JAVA_HOME is not set and no 'java' command could be found in your PATH.

    Please set the JAVA_HOME variable in your environment to match the
    location of your Java installation.
    ✗ (1) • 557ms

## Activity

    $ git diff --check; git diff -- resilience4j-core/src/main/java/io/github/resilience4j/core/IntervalFunction.java resilience4j-framework-common/src/main/java/io/github/resilience4j/common/retry/configuration/CommonRetryConfigurationProperties.java; rg --files -g java.exe -g javac.exe 'C:/Program Files' 'C:/Users/Adithya/.jdks' 'C:/Users/Adithya/.gradle/jdks'
    diff --git a/resilience4j-core/src/main/java/io/github/resilience4j/core/IntervalFunction.java b/resilience4j-core/src/main/java/io/github/resilience4j/core/IntervalFunction.java
    index bcc92794..2e46bd23 100644
    --- a/resilience4j-core/src/main/java/io/github/resilience4j/core/IntervalFunction.java
    +++ b/resilience4j-core/src/main/java/io/github/resilience4j/core/IntervalFunction.java
    @@ -95,10 +95,9 @@ public interface IntervalFunction extends Function<Integer, Long> {

         static IntervalFunction ofExponentialBackoff(long initialIntervalMillis, double multiplier, long maxIntervalMillis) {
             checkInterval(maxIntervalMillis);
    +        final IntervalFunction backoff = ofExponentialBackoff(initialIntervalMillis, multiplier);
             return attempt -> {
    -            checkAttempt(attempt);
    -            final long interval = ofExponentialBackoff(initialIntervalMillis, multiplier)
    -                .apply(attempt);
    +            final long interval = backoff.apply(attempt);
                 return Math.min(interval, maxIntervalMillis);
             };
         }
    @@ -108,6 +107,7 @@ public interface IntervalFunction extends Function<Integer, Long> {
         }

         static IntervalFunction ofExponentialBackoff(long initialIntervalMillis, double multiplier) {
    +        checkMultiplier(multiplier);
             return of(initialIntervalMillis, x -> (long) (x * multiplier));
         }

    @@ -134,11 +134,9 @@ public interface IntervalFunction extends Function<Integer, Long> {
             long maxIntervalMillis
         ) {
             checkInterval(maxIntervalMillis);
    -        checkRandomizationFactor(randomizationFactor);
    +        final IntervalFunction backoff = ofExponentialRandomBackoff(initialIntervalMillis, multiplier, randomizationFactor);
             return attempt -> {
    -            checkAttempt(attempt);
    -            final long interval = ofExponentialRandomBackoff(initialIntervalMillis, multiplier, randomizationFactor)
    -                .apply(attempt);
    +            final long interval = backoff.apply(attempt);
                 return Math.min(interval, maxIntervalMillis);
             };
         }
    @@ -149,6 +147,7 @@ public interface IntervalFunction extends Function<Integer, Long> {
             double randomizationFactor
         ) {
             checkInterval(initialIntervalMillis);
    +        checkMultiplier(multiplier);
             checkRandomizationFactor(randomizationFactor);
             return attempt -> {
                 checkAttempt(attempt);
    @@ -253,9 +252,16 @@ final class IntervalFunctionCompanion {
         }

         static void checkRandomizationFactor(double randomizationFactor) {
    -        if (randomizationFactor < 0.0 || randomizationFactor > 1.0) {
    +        if (!Double.isFinite(randomizationFactor) || randomizationFactor < 0.0 || randomizationFactor > 1.0) {
    +            throw new IllegalArgumentException(
    +                "Illegal argument randomizationFactor: " + randomizationFactor + " must be finite and in range [0..1]");
    +        }
    +    }
    +
    +    static void checkMultiplier(double multiplier) {
    +        if (!Double.isFinite(multiplier) || multiplier <= 0.0) {
                 throw new IllegalArgumentException(
    -                "Illegal argument randomizationFactor: " + randomizationFactor);
    +                "Illegal argument multiplier: " + multiplier + " must be finite and greater than 0");
             }
         }

    diff --git a/resilience4j-framework-common/src/main/java/io/github/resilience4j/common/retry/configuration/CommonRetryConfigurationProperties.java b/resilience4j-framework-common/src/main/java/io/github/resilience4j/common/retry/configuration/CommonRetryConfigurationProperties.java
    index 27535ff9..e60ee1f1 100644
    --- a/resilience4j-framework-common/src/main/java/io/github/resilience4j/common/retry/configuration/CommonRetryConfigurationProperties.java
    +++ b/resilience4j-framework-common/src/main/java/io/github/resilience4j/common/retry/configuration/CommonRetryConfigurationProperties.java
    @@ -24,8 +24,10 @@ import io.github.resilience4j.retry.RetryConfig;

     import java.time.Duration;
     import java.util.HashMap;
    +import java.util.LinkedHashSet;
     import java.util.Map;
     import java.util.Objects;
    +import java.util.Set;
     import java.util.function.BiConsumer;
     import java.util.function.Predicate;

    @@ -92,21 +94,63 @@ public class CommonRetryConfigurationProperties extends CommonProperties {
          */
         public RetryConfig createRetryConfig(@Nullable InstanceProperties instanceProperties,
             CompositeCustomizer<RetryConfigCustomizer> compositeRetryCustomizer, String instanceName) {
    -        RetryConfig baseConfig = null;
    +        return resolveRetryConfig(instanceProperties, compositeRetryCustomizer, instanceName,
    +            new LinkedHashSet<>()).config();
    +    }
    +
    +    private ResolvedRetryConfig resolveRetryConfig(@Nullable InstanceProperties instanceProperties,
    +        CompositeCustomizer<RetryConfigCustomizer> compositeRetryCustomizer, String instanceName,
    +        Set<String> path) {
    +        ResolvedRetryConfig base = null;
    +        String baseName = null;
             if (instanceProperties != null && StringUtils.isNotEmpty(instanceProperties.getBaseConfig())) {
    -            InstanceProperties baseProperties = configs.get(instanceProperties.getBaseConfig());
    +            baseName = instanceProperties.getBaseConfig();
    +        } else if (!instanceName.equals(DEFAULT) && configs.get(DEFAULT) != null) {
    +            baseName = DEFAULT;
    +        }
    +        if (baseName != null) {
    +            InstanceProperties baseProperties = configs.get(baseName);
                 if (baseProperties == null) {
    -                throw new ConfigurationNotFoundException(instanceProperties.getBaseConfig());
    +                throw new ConfigurationNotFoundException(baseName);
                 }
    -            ConfigUtils.mergePropertiesIfAny(baseProperties, instanceProperties);
    -            baseConfig = createRetryConfig(baseProperties, compositeRetryCustomizer, instanceProperties.getBaseConfig());
    -        } else if (!instanceName.equals(DEFAULT) && configs.get(DEFAULT) != null) {
    -            if (instanceProperties != null) {
    -                ConfigUtils.mergePropertiesIfAny(configs.get(DEFAULT), instanceProperties);
    +            if (!path.add(baseName)) {
    +                throw new IllegalArgumentException("Circular retry configuration: "
    +                    + String.join(" -> ", path) + " -> " + baseName);
    +            }
    +            base = resolveRetryConfig(baseProperties, compositeRetryCustomizer, baseName, path);
    +            path.remove(baseName);
    +            if (instanceProperties != null && instanceProperties.getEventConsumerBufferSize() == null
    +                && baseProperties.getEventConsumerBufferSize() != null) {
    +                instanceProperties.setEventConsumerBufferSize(baseProperties.getEventConsumerBufferSize());
                 }
    -            baseConfig = createRetryConfig(configs.get(DEFAULT), compositeRetryCustomizer, DEFAULT);
             }
    -        return buildConfig(baseConfig != null ? from(baseConfig) : custom(), instanceProperties, compositeRetryCustomizer, instanceName);
    +        InstanceProperties intervalProperties = resolveIntervalProperties(
    +            base != null ? base.intervalProperties() : new InstanceProperties(), instanceProperties);
    +        RetryConfig config = buildConfig(base != null ? from(base.config()) : custom(),
    +            instanceProperties, intervalProperties, compositeRetryCustomizer, instanceName);
    +        return new ResolvedRetryConfig(config, intervalProperties);
    +    }
    +
    +    private record ResolvedRetryConfig(RetryConfig config, InstanceProperties intervalProperties) {}
    +
    +    private InstanceProperties resolveIntervalProperties(InstanceProperties base,
    +        @Nullable InstanceProperties properties) {
    +        if (properties == null) {
    +            return base;
    +        }
    +        InstanceProperties resolved = new InstanceProperties();
    +        resolved.waitDuration = properties.waitDuration != null ? properties.waitDuration : base.waitDuration;
    +        resolved.enableExponentialBackoff = properties.enableExponentialBackoff != null
    +            ? properties.enableExponentialBackoff : base.enableExponentialBackoff;
    +        resolved.enableRandomizedWait = properties.enableRandomizedWait != null
    +            ? properties.enableRandomizedWait : base.enableRandomizedWait;
    +        resolved.exponentialBackoffMultiplier = properties.exponentialBackoffMultiplier != null
    +            ? properties.exponentialBackoffMultiplier : base.exponentialBackoffMultiplier;
    +        resolved.randomizedWaitFactor = properties.randomizedWaitFactor != null
    +            ? properties.randomizedWaitFactor : base.randomizedWaitFactor;
    +        resolved.exponentialMaxWaitDuration = properties.exponentialMaxWaitDuration != null
    +            ? properties.exponentialMaxWaitDuration : base.exponentialMaxWaitDuration;
    +        return resolved;
         }

         /**
    @@ -116,10 +160,15 @@ public class CommonRetryConfigurationProperties extends CommonProperties {
         @SuppressWarnings("unchecked")
         private RetryConfig buildConfig(RetryConfig.Builder builder,
                                         @Nullable InstanceProperties properties,
    +                                    InstanceProperties intervalProperties,
                                         CompositeCustomizer<RetryConfigCustomizer> compositeRetryCustomizer,
                                         String backend) {
             if (properties != null) {
    -            configureRetryIntervalFunction(properties, builder);
    +            if (properties.waitDuration != null || properties.enableExponentialBackoff != null
    +                || properties.enableRandomizedWait != null || properties.exponentialBackoffMultiplier != null
    +                || properties.randomizedWaitFactor != null || properties.exponentialMaxWaitDuration != null) {
    +                configureRetryIntervalFunction(intervalProperties, builder);
    +            }

                 if (properties.getMaxAttempts() != null && properties.getMaxAttempts() != 0) {
                     builder.maxAttempts(properties.getMaxAttempts());
    @@ -173,64 +222,27 @@ public class CommonRetryConfigurationProperties extends CommonProperties {
          * @param builder    the retry config builder
          */
         private void configureRetryIntervalFunction(InstanceProperties properties, RetryConfig.Builder<Object> builder) {
    -        // these take precedence over deprecated properties. Setting one or the other will still work.
    -        Duration waitDuration = properties.getWaitDuration();
    -        if (waitDuration != null && waitDuration.toMillis() >= 0) {
    -            if (Boolean.TRUE.equals(properties.getEnableExponentialBackoff()) &&
    -                Boolean.TRUE.equals(properties.getEnableRandomizedWait())) {
    -                configureExponentialBackoffAndRandomizedWait(properties, builder);
    -            } else if (Boolean.TRUE.equals(properties.getEnableExponentialBackoff())) {
    -                configureExponentialBackoff(properties, builder);
    -            } else if (Boolean.TRUE.equals(properties.getEnableRandomizedWait())) {
    -                configureRandomizedWait(properties, builder);
    -            } else {
    -                builder.waitDuration(waitDuration);
    -            }
    -        }
    -    }
    -
    -    private void configureExponentialBackoffAndRandomizedWait(InstanceProperties properties, RetryConfig.Builder<Object> builder) {
    -        Duration waitDuration = properties.getWaitDuration();
    -        Double backoffMultiplier = properties.getExponentialBackoffMultiplier();
    -        Double randomizedWaitFactor = properties.getRandomizedWaitFactor();
    -        Duration maxWaitDuration = properties.getExponentialMaxWaitDuration();
    -        if (maxWaitDuration != null &&
    -            randomizedWaitFactor != null &&
    -            backoffMultiplier != null) {
    -            withIntervalBiFunction(builder,
    -                    IntervalFunction.ofExponentialRandomBackoff(waitDuration, backoffMultiplier, randomizedWaitFactor, maxWaitDuration));
    -        } else if (randomizedWaitFactor != null &&
    -            backoffMultiplier != null) {
    -            withIntervalBiFunction(builder,
    -                    IntervalFunction.ofExponentialRandomBackoff(waitDuration, backoffMultiplier, randomizedWaitFactor));
    -        } else if (backoffMultiplier != null) {
    -            withIntervalBiFunction(builder, IntervalFunction.ofExponentialRandomBackoff(waitDuration, backoffMultiplier));
    -        } else {
    -            withIntervalBiFunction(builder, IntervalFunction.ofExponentialRandomBackoff(waitDuration));
    -        }
    -    }
    -
    -    private void configureExponentialBackoff(InstanceProperties properties, RetryConfig.Builder<Object> builder) {
    -        Duration waitDuration = properties.getWaitDuration();
    -        Double backoffMultiplier = properties.getExponentialBackoffMultiplier();
    -        Duration maxWaitDuration = properties.getExponentialMaxWaitDuration();
    -        if (maxWaitDuration != null &&
    -            backoffMultiplier != null) {
    -            withIntervalBiFunction(builder, IntervalFunction.ofExponentialBackoff(waitDuration, backoffMultiplier, maxWaitDuration));
    -        } else if (backoffMultiplier != null) {
    -            withIntervalBiFunction(builder, IntervalFunction.ofExponentialBackoff(waitDuration, backoffMultiplier));
    -        } else {
    -            withIntervalBiFunction(builder, IntervalFunction.ofExponentialBackoff(waitDuration));
    -        }
    -    }
    -
    -    private void configureRandomizedWait(InstanceProperties properties, RetryConfig.Builder<Object> builder) {
    -        Duration waitDuration = properties.getWaitDuration();
    -        Double randomizedWaitFactor = properties.getRandomizedWaitFactor();
    -        if (randomizedWaitFactor != null) {
    -            withIntervalBiFunction(builder, IntervalFunction.ofRandomized(waitDuration, randomizedWaitFactor));
    +        Duration waitDuration = properties.getWaitDuration() != null
    +            ? properties.getWaitDuration() : Duration.ofMillis(RetryConfig.DEFAULT_WAIT_DURATION);
    +        double multiplier = properties.getExponentialBackoffMultiplier() != null
    +            ? properties.getExponentialBackoffMultiplier() : IntervalFunction.DEFAULT_MULTIPLIER;
    +        double factor = properties.getRandomizedWaitFactor() != null
    +            ? properties.getRandomizedWaitFactor() : IntervalFunction.DEFAULT_RANDOMIZATION_FACTOR;
    +        Duration maximum = properties.getExponentialMaxWaitDuration();
    +        boolean exponential = Boolean.TRUE.equals(properties.getEnableExponentialBackoff());
    +        boolean randomized = Boolean.TRUE.equals(properties.getEnableRandomizedWait());
    +        if (exponential && randomized) {
    +            withIntervalBiFunction(builder, maximum != null
    +                ? IntervalFunction.ofExponentialRandomBackoff(waitDuration, multiplier, factor, maximum)
    +                : IntervalFunction.ofExponentialRandomBackoff(waitDuration, multiplier, factor));
    +        } else if (exponential) {
    +            withIntervalBiFunction(builder, maximum != null
    +                ? IntervalFunction.ofExponentialBackoff(waitDuration, multiplier, maximum)
    +                : IntervalFunction.ofExponentialBackoff(waitDuration, multiplier));
    +        } else if (randomized) {
    +            withIntervalBiFunction(builder, IntervalFunction.ofRandomized(waitDuration, factor));
             } else {
    -            withIntervalBiFunction(builder, IntervalFunction.ofRandomized(waitDuration));
    +            builder.waitDuration(waitDuration);
             }
         }

    @@ -455,9 +467,10 @@ public class CommonRetryConfigurationProperties extends CommonProperties {
             }

             public InstanceProperties setExponentialBackoffMultiplier(Double exponentialBackoffMultiplier) {
    -            if (exponentialBackoffMultiplier <= 0) {
    +            Objects.requireNonNull(exponentialBackoffMultiplier, "exponentialBackoffMultiplier");
    +            if (!Double.isFinite(exponentialBackoffMultiplier) || exponentialBackoffMultiplier <= 0) {
                     throw new IllegalArgumentException(
    -                    "Illegal argument exponentialBackoffMultiplier: " + exponentialBackoffMultiplier + " is less or equal 0");
    +                    "Illegal argument exponentialBackoffMultiplier: " + exponentialBackoffMultiplier + " must be finite and greater than 0");
                 }
                 this.exponentialBackoffMultiplier = exponentialBackoffMultiplier;
                 return this;
    @@ -493,7 +506,8 @@ public class CommonRetryConfigurationProperties extends CommonProperties {
             }

             public InstanceProperties setRandomizedWaitFactor(Double randomizedWaitFactor) {
    -            if (randomizedWaitFactor < 0 || randomizedWaitFactor >= 1) {
    +            Objects.requireNonNull(randomizedWaitFactor, "randomizedWaitFactor");
    +            if (!Double.isFinite(randomizedWaitFactor) || randomizedWaitFactor < 0 || randomizedWaitFactor >= 1) {
                     throw new IllegalArgumentException(
                         "Illegal argument randomizedWaitFactor: " + randomizedWaitFactor + " is not in range [0..1)");
                 }
    rg: C:/Users/Adithya/.jdks: The system cannot find the file specified. (os error 2)
    rg: C:/Users/Adithya/.gradle/jdks: The system cannot find the path specified. (os error 3)
    rg: C:/Program Files\WireGuard\Data: Access is denied. (os error 5)
    C:/Program Files\JetBrains\PyCharm 2024.1\jbr\bin\javac.exe
    C:/Program Files\JetBrains\PyCharm 2024.1\jbr\bin\java.exe
    C:/Program Files\MATLAB\R2023b\sys\java\jre\win64\jre\bin\java.exe
    ✗ (1) • 2.81s

## Activity

    $ & 'C:/Program Files/JetBrains/PyCharm 2024.1/jbr/bin/java.exe' -version; Get-Content gradle/wrapper/gradle-wrapper.properties; Get-ChildItem 'C:/Users/Adithya/.gradle' -ErrorAction SilentlyContinue | Select-Object Name; git diff --check
    openjdk version "17.0.10" 2024-01-16
    OpenJDK Runtime Environment JBR-17.0.10+8-1207.12-jcef (build 17.0.10+8-b1207.12)
    OpenJDK 64-Bit Server VM JBR-17.0.10+8-1207.12-jcef (build 17.0.10+8-b1207.12, mixed mode)
    distributionBase=GRADLE_USER_HOME
    distributionPath=wrapper/dists
    distributionUrl=https\://services.gradle.org/distributions/gradle-9.4.1-bin.zip
    networkTimeout=10000
    validateDistributionUrl=true
    zipStoreBase=GRADLE_USER_HOME
    zipStorePath=wrapper/dists
    ✓ • 1.16s

## Assistant

The regression tests are added, and the changes are limited to two production files and two test files. Gradle could not start because Java isn’t configured. I found a bundled JDK 17, but the project requires JDK 21; I’ll use it for a core validation smoke check and report the full test suite as blocked.

## Activity

    file changes: Completed · 2 changes
    Update { move_path: None }: C:\Users\Adithya\OneDrive\Desktop\test\resilience4j\resilience4j-framework-common\src\main\java\io\github\resilience4j\common\retry\configuration\CommonRetryConfigurationProperties.java
    @@ -133,2 +133,3 @@

    +    // Keep delay parameters alongside the built config so child overrides can reuse inherited values.
         private record ResolvedRetryConfig(RetryConfig config, InstanceProperties intervalProperties) {}
    @@ -166,2 +167,3 @@
             if (properties != null) {
    +            // Preserve an inherited custom function unless this level overrides the delay policy.
                 if (properties.waitDuration != null || properties.enableExponentialBackoff != null
    Update { move_path: None }: C:\Users\Adithya\OneDrive\Desktop\test\resilience4j\resilience4j-framework-common\src\test\java\io\github\resilience4j\common\retry\configuration\CommonRetryConfigurationPropertiesTest.java
    @@ -96,2 +96,13 @@
         @Test
    +    void shouldResolveDefaultPolicyAndAllowDisablingInheritedBackoff() {
    +        CommonRetryConfigurationProperties properties = new CommonRetryConfigurationProperties();
    +        properties.getConfigs().put("default", new InstanceProperties().setWaitDuration(Duration.ofMillis(100))
    +            .setEnableExponentialBackoff(true).setExponentialBackoffMultiplier(2.0));
    +        InstanceProperties instance = new InstanceProperties().setExponentialMaxWaitDuration(Duration.ofMillis(150));
    +        assertThat(createConfig(properties, instance).getIntervalBiFunction().apply(2, null)).isEqualTo(150L);
    +        instance.setEnableExponentialBackoff(false);
    +        assertThat(createConfig(properties, instance).getIntervalBiFunction().apply(2, null)).isEqualTo(100L);
    +    }
    +
    +    @Test
         void shouldRejectDirectIndirectAndDefaultFallbackCycles() {
    @@ -149,2 +160,5 @@
                 .getIntervalBiFunction().apply(2, null)).isEqualTo(75L);
    +        properties.getInstances().put("other", new InstanceProperties().setBaseConfig("base"));
    +        assertThat(properties.createRetryConfig("other", customizers)
    +            .getIntervalBiFunction().apply(2, null)).isEqualTo(75L);
         }

## Activity

    $ $retryCheckDir = Join-Path $env:TEMP ('resilience4j-retry-check-' + [guid]::NewGuid().ToString('N'))
        New-Item -ItemType Directory -Path $retryCheckDir | Out-Null
        $retryCheckSource = @'
        import io.github.resilience4j.core.IntervalFunction;
        public class RetryValidationCheck {
            private static int checks;
            private static void rejects(Runnable action) {
                try { action.run(); } catch (IllegalArgumentException expected) { checks++; return; }
                throw new AssertionError("Expected construction-time rejection");
            }
            private static void equals(long actual, long expected) {
                if (actual != expected) throw new AssertionError(actual + " != " + expected);
                checks++;
            }
            public static void main(String[] args) {
                for (double multiplier : new double[] {-1, 0, Double.NaN, Double.NEGATIVE_INFINITY, Double.POSITIVE_INFINITY}) {
                    rejects(() -> IntervalFunction.ofExponentialBackoff(100, multiplier));
                    rejects(() -> IntervalFunction.ofExponentialBackoff(100, multiplier, 1000));
                    rejects(() -> IntervalFunction.ofExponentialRandomBackoff(100, multiplier, 0.5));
                    rejects(() -> IntervalFunction.ofExponentialRandomBackoff(100, multiplier, 0.5, 1000));
                }
                for (double factor : new double[] {Double.NaN, Double.NEGATIVE_INFINITY, Double.POSITIVE_INFINITY}) {
                    rejects(() -> IntervalFunction.ofRandomized(100, factor));
                    rejects(() -> IntervalFunction.ofExponentialRandomBackoff(100, 2, factor));
                    rejects(() -> IntervalFunction.ofExponentialRandomBackoff(100, 2, factor, 1000));
                }
                for (long initial : new long[] {-1, 0}) {
                    rejects(() -> IntervalFunction.ofExponentialBackoff(initial, 2, 1000));
                    rejects(() -> IntervalFunction.ofExponentialRandomBackoff(initial, 2, 0.5, 1000));
                }
                equals(IntervalFunction.ofExponentialBackoff(100, 0.5).apply(2), 50);
                equals(IntervalFunction.ofExponentialBackoff(100, 1).apply(2), 100);
                equals(IntervalFunction.ofExponentialBackoff(100, 2, 50).apply(1), 50);
                equals(IntervalFunction.ofExponentialRandomBackoff(100, 2, 0, 50).apply(1), 50);
                IntervalFunction.ofRandomized(100, 1);
                System.out.println("Passed " + checks + " core validation smoke checks");
            }
        }
        '@
        $retryCheckFile = Join-Path $retryCheckDir 'RetryValidationCheck.java'
        Set-Content -LiteralPath $retryCheckFile -Value $retryCheckSource
        & 'C:/Program Files/JetBrains/PyCharm 2024.1/jbr/bin/javac.exe' -d $retryCheckDir resilience4j-core/src/main/java/io/github/resilience4j/core/IntervalFunction.java $retryCheckFile
        if ($LASTEXITCODE -eq 0) { & 'C:/Program Files/JetBrains/PyCharm 2024.1/jbr/bin/java.exe' -cp $retryCheckDir RetryValidationCheck }
        git diff --check
        git status --short
    Passed 37 core validation smoke checks
     M resilience4j-core/src/main/java/io/github/resilience4j/core/IntervalFunction.java
     M resilience4j-core/src/test/java/io/github/resilience4j/core/IntervalFunctionTest.java
     M resilience4j-framework-common/src/main/java/io/github/resilience4j/common/retry/configuration/CommonRetryConfigurationProperties.java
     M resilience4j-framework-common/src/test/java/io/github/resilience4j/common/retry/configuration/CommonRetryConfigurationPropertiesTest.java
    ✓ • 1.89s

## Activity

    $ Get-Content resilience4j-framework-common/src/main/java/io/github/resilience4j/common/CommonProperties.java; Get-Content resilience4j-framework-common/src/main/java/io/github/resilience4j/common/CompositeCustomizer.java; Get-Content resilience4j-core/src/main/java/io/github/resilience4j/core/functions/Either.java | Select-Object -First 55; Get-Content resilience4j-retry/src/main/java/io/github/resilience4j/retry/MaxRetriesExceededException.java; Get-Content resilience4j-core/src/main/java/io/github/resilience4j/core/lang/Nullable.java; rg -n 'org.slf4j|javax|jakarta|ofVirtual|ofPlatform' resilience4j-core/src/main/java/io/github/resilience4j/core/registry resilience4j-core/src/main/java/io/github/resilience4j/core/AbstractRegistry.java resilience4j-retry/src/main/java
    /*
     * Copyright Mahmoud Romeh
     *
     * Licensed under the Apache License, Version 2.0 (the "License");
     * you may not use this file except in compliance with the License.
     * You may obtain a copy of the License at
     *
     *        http://www.apache.org/licenses/LICENSE-2.0
     *
     * Unless required by applicable law or agreed to in writing, software
     * distributed under the License is distributed on an "AS IS" BASIS,
     * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
     * See the License for the specific language governing permissions and
     * limitations under the License.
     */
    package io.github.resilience4j.common;

    import java.util.HashMap;
    import java.util.Map;

    /**
     * common properties between different spring resilience4j supported types
     */
    public class CommonProperties {

        /**
         * The Optional configured global registry tags if any that can be used with the exported
         * metrics
         */
        Map<String, String> tags = new HashMap<>();

        /**
         * @return the Optional configured registry global tags if any that can be used with the
         * exported metrics
         */
        public Map<String, String> getTags() {
            return tags;
        }

        /**
         * @param tags the optional configured tags values into registry
         */
        public void setTags(Map<String, String> tags) {
            this.tags = tags;
        }
    }
    /*
     * Copyright Mahmoud Romeh
     *
     * Licensed under the Apache License, Version 2.0 (the "License");
     * you may not use this file except in compliance with the License.
     * You may obtain a copy of the License at
     *
     *        http://www.apache.org/licenses/LICENSE-2.0
     *
     * Unless required by applicable law or agreed to in writing, software
     * distributed under the License is distributed on an "AS IS" BASIS,
     * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
     * See the License for the specific language governing permissions and
     * limitations under the License.
     */
    package io.github.resilience4j.common;

    import java.util.Collections;
    import java.util.HashMap;
    import java.util.List;
    import java.util.Map;
    import java.util.Optional;
    import java.util.Set;

    /**
     * The composite of any spring resilience4j type config customizer implementations.
     */
    public class CompositeCustomizer<T extends CustomizerWithName> {

        private final Map<String, T> customizerMap = new HashMap<>();

        public CompositeCustomizer(List<T> customizers) {
            if (customizers != null && !customizers.isEmpty()) {
                customizers.forEach(customizer -> {
                    if (customizerMap.containsKey(customizer.name())) {
                        throw new IllegalStateException(
                            "It is not possible to define more than one customizer per instance name "
                                + customizer.name());
                    } else {
                        customizerMap.put(customizer.name(), customizer);
                    }

                });
            }
        }

        /**
         * @param instanceName the resilience4j instance name
         * @return the found spring customizer if any.
         */
        public Optional<T> getCustomizer(String instanceName) {
            return Optional.ofNullable(customizerMap.get(instanceName));
        }

        /**
         * @return the resilience4j instance/config names composite customizer can be applied to.
         */
        public Set<String> instanceNames() {
            return Collections.unmodifiableSet(customizerMap.keySet());
        }

    }
    /*  __    __  __  __    __  ___
     * \  \  /  /    \  \  /  /  __/
     *  \  \/  /  /\  \  \/  /  /
     *   \____/__/  \__\____/__/
     *
     * Copyright 2014-2019 Vavr, http://vavr.io
     *
     * Licensed under the Apache License, Version 2.0 (the "License");
     * you may not use this file except in compliance with the License.
     * You may obtain a copy of the License at
     *
     *     http://www.apache.org/licenses/LICENSE-2.0
     *
     * Unless required by applicable law or agreed to in writing, software
     * distributed under the License is distributed on an "AS IS" BASIS,
     * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
     * See the License for the specific language governing permissions and
     * limitations under the License.
     */
    package io.github.resilience4j.core.functions;

    import java.io.Serializable;
    import java.util.NoSuchElementException;
    import java.util.Objects;
    import java.util.function.Function;

    /*
     * Either represents a value of two possible types. An Either is either a {@link Left} or a
     * {@link Right}.
     * This interface is similar to {@link io.vavr.control.Either}.
     */
    public interface Either<L, R> {

        /**
         * Constructs a {@link Right}
         *
         * @param right The value.
         * @param <L>   Type of left value.
         * @param <R>   Type of right value.
         * @return A new {@code Right} instance.
         */
        static <L, R> Either<L, R> right(R right) {
            return new Right<>(right);
        }

        /**
         * Constructs a {@link Left}
         *
         * @param left The value.
         * @param <L>  Type of left value.
         * @param <R>  Type of right value.
         * @return A new {@code Left} instance.
         */
        static <L, R> Either<L, R> left(L left) {
            return new Left<>(left);
    package io.github.resilience4j.retry;

    /**
     * A {@link MaxRetriesExceededException} signals that a {@link Retry} has exhausted all attempts,
     * and the result is still not satisfactory to {@link RetryConfig#getResultPredicate()}
     */
    public class MaxRetriesExceededException extends RuntimeException {

        private final transient String causingRetryName;

        private MaxRetriesExceededException(String causingRetryName, String message, boolean writeableStackTrace) {
            super(message, null, false, writeableStackTrace);
            this.causingRetryName = causingRetryName;
        }

        /**
         * Static method to construct a {@link MaxRetriesExceededException}
         * @param retry the Retry which failed
         */
        public static MaxRetriesExceededException createMaxRetriesExceededException(Retry retry) {
            boolean writeStackTrace = retry.getRetryConfig().isWritableStackTraceEnabled();
            String message = String.format(
                "Retry '%s' has exhausted all attempts (%d)",
                retry.getName(),
                retry.getRetryConfig().getMaxAttempts()
            );
            return new MaxRetriesExceededException(retry.getName(), message, writeStackTrace);
        }

        /**
         * @return the name of the {@link Retry} that caused this exception
         */
        public String getCausingRetryName() {
            return causingRetryName;
        }
    }
    /*
     * Copyright 2002-2019 the original author or authors.
     *
     * Licensed under the Apache License, Version 2.0 (the "License");
     * you may not use this file except in compliance with the License.
     * You may obtain a copy of the License at
     *
     *      https://www.apache.org/licenses/LICENSE-2.0
     *
     * Unless required by applicable law or agreed to in writing, software
     * distributed under the License is distributed on an "AS IS" BASIS,
     * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
     * See the License for the specific language governing permissions and
     * limitations under the License.
     */

    package io.github.resilience4j.core.lang;

    import javax.annotation.Nonnull;
    import javax.annotation.meta.TypeQualifierNickname;
    import javax.annotation.meta.When;
    import java.lang.annotation.*;

    /**
     * A common Spring annotation to declare that annotated elements can be {@code null} under
     * some circumstance.
     *
     * <p>Leverages JSR-305 meta-annotations to indicate nullability in Java to common
     * tools with JSR-305 support and used by Kotlin to infer nullability of Spring API.
     *
     * <p>Should be used at parameter, return value, and field level. Methods override should
     * repeat parent {@code @Nullable} annotations unless they behave differently.
     *
     * <p>Can be used in association with {@code @NonNullApi} or {@code @NonNullFields} to
     * override the default non-nullable semantic to nullable.
     *
     * @author Sebastien Deleuze
     * @author Juergen Hoeller
     * @since 5.0
     * @see NonNullApi
     * @see NonNullFields
     * @see NonNull
     */
    @Target({ElementType.METHOD, ElementType.PARAMETER, ElementType.FIELD})
    @Retention(RetentionPolicy.CLASS)
    @Documented
    @Nonnull(when = When.MAYBE)
    @TypeQualifierNickname
    public @interface Nullable {
    }
    rg: resilience4j-core/src/main/java/io/github/resilience4j/core/AbstractRegistry.java: The system cannot find the file specified. (os error 2)
    ✗ (1) • 875ms

## Activity

    $ git diff --check; git diff --stat; rg -n 'resolveRetryConfig|resolveIntervalProperties|configureRetryIntervalFunction|setExponentialBackoffMultiplier|setRandomizedWaitFactor' resilience4j-framework-common/src/main/java/io/github/resilience4j/common/retry/configuration/CommonRetryConfigurationProperties.java; rg -n 'checkMultiplier|checkRandomizationFactor|final IntervalFunction backoff' resilience4j-core/src/main/java/io/github/resilience4j/core/IntervalFunction.java
     .../github/resilience4j/core/IntervalFunction.java |  24 ++--
     .../resilience4j/core/IntervalFunctionTest.java    |  49 +++++++
     .../CommonRetryConfigurationProperties.java        | 158 ++++++++++++---------
     .../CommonRetryConfigurationPropertiesTest.java    | 148 ++++++++++++++++++-
     4 files changed, 298 insertions(+), 81 deletions(-)
    97:        return resolveRetryConfig(instanceProperties, compositeRetryCustomizer, instanceName,
    101:    private ResolvedRetryConfig resolveRetryConfig(@Nullable InstanceProperties instanceProperties,
    120:            base = resolveRetryConfig(baseProperties, compositeRetryCustomizer, baseName, path);
    127:        InstanceProperties intervalProperties = resolveIntervalProperties(
    137:    private InstanceProperties resolveIntervalProperties(InstanceProperties base,
    172:                configureRetryIntervalFunction(intervalProperties, builder);
    226:    private void configureRetryIntervalFunction(InstanceProperties properties, RetryConfig.Builder<Object> builder) {
    471:        public InstanceProperties setExponentialBackoffMultiplier(Double exponentialBackoffMultiplier) {
    510:        public InstanceProperties setRandomizedWaitFactor(Double randomizedWaitFactor) {
    73:        checkRandomizationFactor(randomizationFactor);
    98:        final IntervalFunction backoff = ofExponentialBackoff(initialIntervalMillis, multiplier);
    110:        checkMultiplier(multiplier);
    137:        final IntervalFunction backoff = ofExponentialRandomBackoff(initialIntervalMillis, multiplier, randomizationFactor);
    150:        checkMultiplier(multiplier);
    151:        checkRandomizationFactor(randomizationFactor);
    254:    static void checkRandomizationFactor(double randomizationFactor) {
    261:    static void checkMultiplier(double multiplier) {
    ✓ • 670ms

## Assistant

Implemented in **two production files and two existing test files**:

- Reject invalid numeric backoff inputs immediately.
- Validate capped policies during construction.
- Honor optional and inherited backoff settings.
- Detect circular configuration references with clear errors.

Reused existing interval factories; no dependencies, public APIs, or unrelated files changed.

Validation: **37 core smoke checks passed**, and `git diff --check` passed. Regression tests were added, but the full Gradle suite remains blocked by the missing JDK 21.

## User

Now I want you to analyse how you would add a jitter to be able to accomodate multiple concurrent requests so that it gives a breathing room for the calling microservices to be able to complete the requests. Identify where you can add this feature and give me the plan

## Assistant

I’ll trace the existing randomized backoff support and how delays are applied to concurrent calls, then identify whether this needs a new feature or an extension of what’s already there.

## Activity

    $ Get-Content resilience4j-core/src/main/java/io/github/resilience4j/core/IntervalFunction.java; Get-Content resilience4j-reactor/src/main/java/io/github/resilience4j/reactor/retry/RetryOperator.java; Get-Content resilience4j-kotlin/src/main/kotlin/io/github/resilience4j/kotlin/retry/RetryConfig.kt; rg -n 'random|jitter|backoff' README.adoc resilience4j-spring-boot3/README.adoc resilience4j-retry resilience4j-core/src/test/java/io/github/resilience4j/core/IntervalFunctionTest.java; Get-Content resilience4j-retry/src/main/java/io/github/resilience4j/retry/Retry.java | Select-Object -Skip 700 -First 65
    package io.github.resilience4j.core;

    import java.time.Duration;
    import java.util.function.Function;
    import java.util.stream.LongStream;

    import static io.github.resilience4j.core.IntervalFunctionCompanion.*;
    import static java.util.Objects.requireNonNull;

    /**
     * An IntervalFunction which can be used to calculate the wait interval. The input parameter of the
     * function is the number of attempts (attempt), the output parameter the wait interval in
     * milliseconds. The attempt parameter starts at 1 and increases with every further attempt.
     */
    @FunctionalInterface
    public interface IntervalFunction extends Function<Integer, Long> {

        long DEFAULT_INITIAL_INTERVAL = 500;
        double DEFAULT_MULTIPLIER = 1.5;
        double DEFAULT_RANDOMIZATION_FACTOR = 0.5;

        /**
         * Creates an IntervalFunction which returns a fixed default interval of 500 [ms].
         *
         * @return returns an IntervalFunction which returns a fixed default interval of 500 [ms]
         */
        static IntervalFunction ofDefaults() {
            return of(DEFAULT_INITIAL_INTERVAL);
        }

        static IntervalFunction of(long intervalMillis, Function<Long, Long> backoffFunction) {
            checkInterval(intervalMillis);
            requireNonNull(backoffFunction);

            return (attempt) -> {
                checkAttempt(attempt);
                return LongStream.iterate(intervalMillis, n -> backoffFunction.apply(n)).skip(attempt - 1L).findFirst().getAsLong();
            };
        }

        static IntervalFunction of(Duration interval, Function<Long, Long> backoffFunction) {
            return of(interval.toMillis(), backoffFunction);
        }


        /**
         * Creates an IntervalFunction which returns a fixed interval in milliseconds.
         *
         * @param intervalMillis the interval in milliseconds
         * @return an IntervalFunction which returns a fixed interval in milliseconds.
         */
        static IntervalFunction of(long intervalMillis) {
            checkInterval(intervalMillis);
            return attempt -> {
                checkAttempt(attempt);
                return intervalMillis;
            };
        }

        /**
         * Creates an IntervalFunction which returns a fixed interval specified by a given {@link Duration}.
         *
         * @param interval the interval
         * @return an IntervalFunction which returns a fixed interval specified by a given {@link Duration}.
         */
        static IntervalFunction of(Duration interval) {
            return of(interval.toMillis());
        }


        static IntervalFunction ofRandomized(long intervalMillis, double randomizationFactor) {
            checkInterval(intervalMillis);
            checkRandomizationFactor(randomizationFactor);
            return attempt -> {
                checkAttempt(attempt);
                return (long) randomize(intervalMillis, randomizationFactor);
            };
        }

        static IntervalFunction ofRandomized(Duration interval, double randomizationFactor) {
            return ofRandomized(interval.toMillis(), randomizationFactor);
        }

        static IntervalFunction ofRandomized(long intervalMillis) {
            return ofRandomized(intervalMillis, DEFAULT_RANDOMIZATION_FACTOR);
        }

        static IntervalFunction ofRandomized(Duration interval) {
            return ofRandomized(interval.toMillis(), DEFAULT_RANDOMIZATION_FACTOR);
        }

        static IntervalFunction ofRandomized() {
            return ofRandomized(DEFAULT_INITIAL_INTERVAL, DEFAULT_RANDOMIZATION_FACTOR);
        }

        static IntervalFunction ofExponentialBackoff(long initialIntervalMillis, double multiplier, long maxIntervalMillis) {
            checkInterval(maxIntervalMillis);
            final IntervalFunction backoff = ofExponentialBackoff(initialIntervalMillis, multiplier);
            return attempt -> {
                final long interval = backoff.apply(attempt);
                return Math.min(interval, maxIntervalMillis);
            };
        }

        static IntervalFunction ofExponentialBackoff(Duration initialInterval, double multiplier, Duration maxInterval) {
            return ofExponentialBackoff(initialInterval.toMillis(), multiplier, maxInterval.toMillis());
        }

        static IntervalFunction ofExponentialBackoff(long initialIntervalMillis, double multiplier) {
            checkMultiplier(multiplier);
            return of(initialIntervalMillis, x -> (long) (x * multiplier));
        }

        static IntervalFunction ofExponentialBackoff(Duration initialInterval, double multiplier) {
            return ofExponentialBackoff(initialInterval.toMillis(), multiplier);
        }

        static IntervalFunction ofExponentialBackoff(long initialIntervalMillis) {
            return ofExponentialBackoff(initialIntervalMillis, DEFAULT_MULTIPLIER);
        }

        static IntervalFunction ofExponentialBackoff(Duration initialInterval) {
            return ofExponentialBackoff(initialInterval.toMillis(), DEFAULT_MULTIPLIER);
        }

        static IntervalFunction ofExponentialBackoff() {
            return ofExponentialBackoff(DEFAULT_INITIAL_INTERVAL, DEFAULT_MULTIPLIER);
        }

        static IntervalFunction ofExponentialRandomBackoff(
            long initialIntervalMillis,
            double multiplier,
            double randomizationFactor,
            long maxIntervalMillis
        ) {
            checkInterval(maxIntervalMillis);
            final IntervalFunction backoff = ofExponentialRandomBackoff(initialIntervalMillis, multiplier, randomizationFactor);
            return attempt -> {
                final long interval = backoff.apply(attempt);
                return Math.min(interval, maxIntervalMillis);
            };
        }

        static IntervalFunction ofExponentialRandomBackoff(
            long initialIntervalMillis,
            double multiplier,
            double randomizationFactor
        ) {
            checkInterval(initialIntervalMillis);
            checkMultiplier(multiplier);
            checkRandomizationFactor(randomizationFactor);
            return attempt -> {
                checkAttempt(attempt);
                final long interval = of(initialIntervalMillis, x -> (long) (x * multiplier))
                    .apply(attempt);
                return (long) randomize(interval, randomizationFactor);
            };
        }

        static IntervalFunction ofExponentialRandomBackoff(
            Duration initialInterval,
            double multiplier,
            double randomizationFactor,
            Duration maxInterval
        ) {
            return ofExponentialRandomBackoff(initialInterval.toMillis(), multiplier,
                randomizationFactor, maxInterval.toMillis());
        }

        static IntervalFunction ofExponentialRandomBackoff(
            Duration initialInterval,
            double multiplier,
            double randomizationFactor
        ) {
            return ofExponentialRandomBackoff(initialInterval.toMillis(), multiplier,
                randomizationFactor);
        }

        static IntervalFunction ofExponentialRandomBackoff(
            long initialIntervalMillis,
            double multiplier,
            long maxIntervalMillis
        ) {
            return ofExponentialRandomBackoff(initialIntervalMillis, multiplier,
                DEFAULT_RANDOMIZATION_FACTOR, maxIntervalMillis);
        }

        static IntervalFunction ofExponentialRandomBackoff(
            long initialIntervalMillis,
            double multiplier
        ) {
            return ofExponentialRandomBackoff(initialIntervalMillis, multiplier,
                DEFAULT_RANDOMIZATION_FACTOR);
        }

        static IntervalFunction ofExponentialRandomBackoff(
            Duration initialInterval,
            double multiplier,
            Duration maxInterval
        ) {
            return ofExponentialRandomBackoff(initialInterval.toMillis(), multiplier,
                DEFAULT_RANDOMIZATION_FACTOR, maxInterval.toMillis());
        }

        static IntervalFunction ofExponentialRandomBackoff(
            Duration initialInterval,
            double multiplier
        ) {
            return ofExponentialRandomBackoff(initialInterval.toMillis(), multiplier,
                DEFAULT_RANDOMIZATION_FACTOR);
        }

        static IntervalFunction ofExponentialRandomBackoff(
            long initialIntervalMillis
        ) {
            return ofExponentialRandomBackoff(initialIntervalMillis, DEFAULT_MULTIPLIER);
        }

        static IntervalFunction ofExponentialRandomBackoff(
            Duration initialInterval
        ) {
            return ofExponentialRandomBackoff(initialInterval.toMillis(), DEFAULT_MULTIPLIER);
        }

        static IntervalFunction ofExponentialRandomBackoff() {
            return ofExponentialRandomBackoff(DEFAULT_INITIAL_INTERVAL, DEFAULT_MULTIPLIER,
                DEFAULT_RANDOMIZATION_FACTOR);
        }

    }

    final class IntervalFunctionCompanion {

        private IntervalFunctionCompanion() {
        }

        @SuppressWarnings("squid:S2245") // this is not security-sensitive code
        static double randomize(final double current, final double randomizationFactor) {
            final double delta = randomizationFactor * current;
            final double min = current - delta;
            final double max = current + delta;
            final double randomizedValue = min + (Math.random() * (max - min + 1));

            return Math.max(1.0, randomizedValue);
        }

        static void checkInterval(long intervalMillis) {
            if (intervalMillis < 1) {
                throw new IllegalArgumentException(
                    "Illegal argument interval: " + intervalMillis + " millis is less than 1");
            }
        }

        static void checkRandomizationFactor(double randomizationFactor) {
            if (!Double.isFinite(randomizationFactor) || randomizationFactor < 0.0 || randomizationFactor > 1.0) {
                throw new IllegalArgumentException(
                    "Illegal argument randomizationFactor: " + randomizationFactor + " must be finite and in range [0..1]");
            }
        }

        static void checkMultiplier(double multiplier) {
            if (!Double.isFinite(multiplier) || multiplier <= 0.0) {
                throw new IllegalArgumentException(
                    "Illegal argument multiplier: " + multiplier + " must be finite and greater than 0");
            }
        }

        static void checkAttempt(long attempt) {
            if (attempt < 1) {
                throw new IllegalArgumentException("Illegal argument attempt: " + attempt);
            }
        }
    }
    /*
     * Copyright 2019 Mahmoud Romeh
     *
     * Licensed under the Apache License, Version 2.0 (the "License");
     * you may not use this file except in compliance with the License.
     * You may obtain a copy of the License at
     *
     *        http://www.apache.org/licenses/LICENSE-2.0
     *
     * Unless required by applicable law or agreed to in writing, software
     * distributed under the License is distributed on an "AS IS" BASIS,
     * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
     * See the License for the specific language governing permissions and
     * limitations under the License.
     */
    package io.github.resilience4j.reactor.retry;

    import io.github.resilience4j.reactor.IllegalPublisherException;
    import io.github.resilience4j.retry.Retry;
    import org.reactivestreams.Publisher;
    import reactor.core.publisher.Flux;
    import reactor.core.publisher.Mono;

    import java.time.Duration;
    import java.util.function.UnaryOperator;

    /**
     * A Reactor Retry operator which wraps a reactive type in a Retry.
     *
     * @param <T> the value type of the upstream and downstream
     */
    public class RetryOperator<T> implements UnaryOperator<Publisher<T>> {

        private final Retry retry;

        private RetryOperator(Retry retry) {
            this.retry = retry;
        }

        /**
         * Creates a retry.
         *
         * @param <T>   the value type of the upstream and downstream
         * @param retry the retry
         * @return a RetryOperator
         */
        public static <T> RetryOperator<T> of(Retry retry) {
            return new RetryOperator<>(retry);
        }

        @Override
        public Publisher<T> apply(Publisher<T> publisher) {
            if (publisher instanceof Mono) {
                Context<T> context = new Context<>(retry.asyncContext());
                Mono<T> upstream = (Mono<T>) publisher;
                return upstream.doOnNext(context::handleResult)
                    .retryWhen(reactor.util.retry.Retry.withThrowable(errors -> errors.flatMap(context::handleErrors)))
                    .doOnSuccess(t -> context.onComplete());
            } else if (publisher instanceof Flux) {
                Context<T> context = new Context<>(retry.asyncContext());
                Flux<T> upstream = (Flux<T>) publisher;
                return upstream.doOnNext(context::handleResult)
                    .retryWhen(reactor.util.retry.Retry.withThrowable(errors -> errors.flatMap(context::handleErrors)))
                    .doOnComplete(context::onComplete);
            } else {
                throw new IllegalPublisherException(publisher);
            }
        }

        private static class Context<T> {

            private final Retry.AsyncContext<T> retryContext;

            Context(Retry.AsyncContext<T> retryContext) {
                this.retryContext = retryContext;
            }

            void onComplete() {
                this.retryContext.onComplete();
            }

            void handleResult(T result) {
                long waitDurationMillis = retryContext.onResult(result);
                if (waitDurationMillis != -1) {
                    throw new RetryDueToResultException(waitDurationMillis);
                }
            }

            Publisher<Long> handleErrors(Throwable throwable) {
                if (throwable instanceof RetryDueToResultException) {
                    long waitDurationMillis = ((RetryDueToResultException) throwable).waitDurationMillis;
                    return Mono.delay(Duration.ofMillis(waitDurationMillis));
                }
                // Filter Error to not retry on it
                if (throwable instanceof Error) {
                    throw (Error) throwable;
                }

                long waitDurationMillis = retryContext.onError(throwable);

                if (waitDurationMillis == -1) {
                    return Mono.error(throwable);
                }

                return Mono.delay(Duration.ofMillis(waitDurationMillis));
            }

            private static class RetryDueToResultException extends RuntimeException {
                private final long waitDurationMillis;

                RetryDueToResultException(long waitDurationMillis) {
                    super("retry due to retryOnResult predicate");
                    this.waitDurationMillis = waitDurationMillis;
                }
            }
        }
    }
    /*
     *
     * Copyright 2020
     *
     * Licensed under the Apache License, Version 2.0 (the "License"); you may not use this file except
     * in compliance with the License. You may obtain a copy of the License at
     *
     * http://www.apache.org/licenses/LICENSE-2.0
     *
     * Unless required by applicable law or agreed to in writing, software distributed under the License
     * is distributed on an "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express
     * or implied. See the License for the specific language governing permissions and limitations under
     * the License.
     *
     *
     */
    @file:Suppress("FunctionName")

    package io.github.resilience4j.kotlin.retry

    import io.github.resilience4j.retry.RetryConfig

    /**
     * Creates new custom [RetryConfig].
     *
     * ```kotlin
     * val retryConfig = RetryConfig<String> {
     *     waitDuration(Duration.ofMillis(10))
     *     retryOnResult { result -> result == "ERROR" }
     * }
     * ```
     *
     * @param config methods of [RetryConfig.Builder] that customize resulting `RetryConfig`
     * @param T input parameter type of `retryOnResult` predicate
     */
    inline fun <T> RetryConfig(
        config: RetryConfig.Builder<T>.() -> Unit
    ): RetryConfig {
        return RetryConfig.custom<T>().apply(config).build()
    }

    /**
     * Creates new custom [RetryConfig].
     *
     * ```kotlin
     * val retryConfig = RetryConfig {
     *     waitDuration(Duration.ofMillis(10))
     * }
     * ```
     *
     * @param config methods of [RetryConfig.Builder] that customize resulting `RetryConfig`
     */
    @JvmName("UntypedRetryConfig")
    inline fun RetryConfig(
        config: RetryConfig.Builder<Any?>.() -> Unit
    ): RetryConfig {
        return RetryConfig.custom<Any?>().apply(config).build()
    }

    /**
     * Creates new custom [RetryConfig] based on [baseConfig].
     *
     * ```kotlin
     * val retryConfig = RetryConfig<String>(baseRetryConfig) {
     *     waitDuration(Duration.ofMillis(10))
     *     retryOnResult { result -> result == "ERROR" }
     * }
     * ```
     *
     * @param baseConfig base `RetryConfig`
     * @param config methods of [RetryConfig.Builder] that customize resulting `RetryConfig`
     * @param T input parameter type of `retryOnResult` predicate
     */
    inline fun <T> RetryConfig(
        baseConfig: RetryConfig,
        config: RetryConfig.Builder<T>.() -> Unit
    ): RetryConfig {
        return RetryConfig.from<T>(baseConfig).apply(config).build()
    }

    /**
     * Creates new custom [RetryConfig] based on [baseConfig].
     *
     * ```kotlin
     * val retryConfig = RetryConfig(baseRetryConfig) {
     *     waitDuration(Duration.ofMillis(10))
     * }
     * ```
     *
     * @param baseConfig base `RetryConfig`
     * @param config methods of [RetryConfig.Builder] that customize resulting `RetryConfig`
     */
    @JvmName("UntypedRetryConfig")
    inline fun RetryConfig(
        baseConfig: RetryConfig,
        config: RetryConfig.Builder<Any?>.() -> Unit
    ): RetryConfig {
        return RetryConfig.from<Any?>(baseConfig).apply(config).build()
    }
    resilience4j-core/src/test/java/io/github/resilience4j/core/IntervalFunctionTest.java:48:                .isInstanceOf(IllegalArgumentException.class).hasMessageContaining("randomizationFactor");
    resilience4j-core/src/test/java/io/github/resilience4j/core/IntervalFunctionTest.java:50:                .isInstanceOf(IllegalArgumentException.class).hasMessageContaining("randomizationFactor");
    resilience4j-core/src/test/java/io/github/resilience4j/core/IntervalFunctionTest.java:52:                .isInstanceOf(IllegalArgumentException.class).hasMessageContaining("randomizationFactor");
    README.adoc:425:You can configure the wait interval between retries and also configure a custom backoff algorithm.
    resilience4j-retry\src\main\java\io\github\resilience4j\retry\IntervalFunction.java:10:    static double randomize(final double current, final double randomizationFactor) {
    resilience4j-retry\src\main\java\io\github\resilience4j\retry\IntervalFunction.java:11:        final double delta = randomizationFactor * current;
    resilience4j-retry\src\main\java\io\github\resilience4j\retry\IntervalFunction.java:15:        return (min + (Math.random() * (max - min + 1)));
    resilience4j-retry\src\main\java\io\github\resilience4j\retry\IntervalFunction.java:31:    static void checkRandomizationFactor(double randomizationFactor) {
    resilience4j-retry\src\main\java\io\github\resilience4j\retry\IntervalFunction.java:32:        if (randomizationFactor < 0.0 || randomizationFactor >= 1.0) {
    resilience4j-retry\src\main\java\io\github\resilience4j\retry\IntervalFunction.java:34:                "Illegal argument randomizationFactor: " + randomizationFactor);
                Retry.AsyncContext<T> retryContext,
                Supplier<CompletionStage<T>> supplier,
                CompletableFuture<T> promise
            ) {
                this.scheduler = scheduler;
                this.retryContext = retryContext;
                this.supplier = supplier;
                this.promise = promise;
            }

            @Override
            public void run() {
                final CompletionStage<T> stage = supplier.get();

                stage.whenComplete((result, throwable) -> {
                    try {
                        if (throwable != null) {
                            if (throwable instanceof Exception) {
                                onError((Exception) throwable);
                            } else {
                                promise.completeExceptionally(throwable);
                            }
                        } else {
                            onResult(result);
                        }
                    } catch (Throwable unknownTh) {
                        promise.completeExceptionally(unknownTh);
                    }
                });
            }

            private void onError(Exception t) {
                final long delay = retryContext.onError(t);

                if (delay < 0) {
                    promise.completeExceptionally(t);
                } else {
                    scheduler.schedule(this, delay, TimeUnit.MILLISECONDS);
                }
            }

            private void onResult(T result) {
                final long delay = retryContext.onResult(result);

                if (delay < 0) {
                    try {
                        retryContext.onComplete();
                        promise.complete(result);
                    } catch (Exception e) {
                        promise.completeExceptionally(e);
                    }
                } else {
                    scheduler.schedule(this, delay, TimeUnit.MILLISECONDS);
                }
            }
        }
    }
    ✓ • 836ms

## Assistant

Jitter already exists through `ofRandomized` and `ofExponentialRandomBackoff`, and the framework properties expose it as `enableRandomizedWait`. Each retry samples its own delay, which spreads retries from concurrent callers.

There is a weakness in capped exponential jitter: it randomizes first, then clamps to the maximum. Once backoff grows enough, many callers receive exactly the same capped delay and can synchronize again. Jitter also only spreads retries; limiting the initial number of concurrent calls would require a bulkhead or rate limiter.

## Assistant

I’ll plan this as an optional positive delay added after a retryable failure: `retry delay = existing backoff delay + random extra delay`. That preserves the recovery pause and leaves the request’s execution timeout unchanged. Enabling it will require an explicit maximum extra delay.

I’ll check how to expose it consistently through the Java builder and framework configuration while preserving existing randomized backoff behavior.

## Activity

    $ Get-Content resilience4j-retry/src/main/java/io/github/resilience4j/retry/RetryConfig.java | Select-Object -Skip 35 -First 205; Get-Content resilience4j-retry/src/main/java/io/github/resilience4j/retry/RetryConfig.java | Select-Object -Skip 285 -First 145; Get-Content README.adoc | Select-Object -Skip 410 -First 75; Get-Content resilience4j-spring-boot3/README.adoc | Select-Object -First 100; rg -n 'FAIL_AFTER|RANDOMIZED|mapConfiguration' resilience4j-commons-configuration/src/main/java/io/github/resilience4j/commons/configuration/retry/configure/CommonsConfigurationRetryConfiguration.java; Get-Content resilience4j-core/src/main/java/io/github/resilience4j/core/IntervalBiFunction.java; rg -n 'intervalBiFunction.apply|consumeResultBeforeRetryAttempt' resilience4j-retry/src/main/java/io/github/resilience4j/retry/internal/RetryImpl.java; Get-Content resilience4j-commons-configuration/src/test/java/io/github/resilience4j/commons/configuration/retry/configure/CommonsConfigurationRetryConfigurationTest.java | Select-Object -First 95

        private static final long serialVersionUID = 3522903275067138911L;

        public static final long DEFAULT_WAIT_DURATION = 500;
        public static final int DEFAULT_MAX_ATTEMPTS = 3;
        private static final IntervalFunction DEFAULT_INTERVAL_FUNCTION = numOfAttempts -> DEFAULT_WAIT_DURATION;
        private static final IntervalBiFunction DEFAULT_INTERVAL_BI_FUNCTION = IntervalBiFunction.ofIntervalFunction(DEFAULT_INTERVAL_FUNCTION);
        private static final Predicate<Throwable> DEFAULT_RECORD_FAILURE_PREDICATE = throwable -> true;


        @SuppressWarnings("unchecked")
        private Class<? extends Throwable>[] retryExceptions = new Class[0];
        @SuppressWarnings("unchecked")
        private Class<? extends Throwable>[] ignoreExceptions = new Class[0];

        @Nullable
        private transient Predicate<Throwable> retryOnExceptionPredicate;

        @Nullable
        private transient Predicate retryOnResultPredicate;

        @Nullable
        private BiConsumer consumeResultBeforeRetryAttempt;

        private int maxAttempts = DEFAULT_MAX_ATTEMPTS;
        private boolean failAfterMaxAttempts = false;
        private boolean writableStackTraceEnabled = true;

        @Nullable
        private transient IntervalFunction intervalFunction;

        private transient IntervalBiFunction intervalBiFunction = DEFAULT_INTERVAL_BI_FUNCTION;

        // The final exception predicate
        private transient Predicate<Throwable> exceptionPredicate;

        private RetryConfig() {
        }

        /**
         * Returns a builder to create a custom RetryConfig.
         *
         * @param <T> The type being built.
         * @return a {@link Builder}
         */
        public static <T> Builder<T> custom() {
            return new Builder<>();
        }

        public static <T> Builder<T> from(RetryConfig baseConfig) {
            return new Builder<>(baseConfig);
        }

        /**
         * Creates a default Retry configuration.
         *
         * @return a default Retry configuration.
         */
        public static RetryConfig ofDefaults() {
            return new Builder().build();
        }

        /**
         * @return the maximum allowed attempts to make.
         */
        public int getMaxAttempts() {
            return maxAttempts;
        }

        /**
         * @return if exception should be thrown after max attempts are made with no satisfactory result
         */
        public boolean isFailAfterMaxAttempts() {
            return failAfterMaxAttempts;
        }

        /**
         * @return if any thrown {@link MaxRetriesExceededException} should contain a stacktrace
         */
        public boolean isWritableStackTraceEnabled() {
            return writableStackTraceEnabled;
        }

        /**
         * Use {@link RetryConfig#intervalBiFunction} instead, this method is kept for backwards compatibility
         */
        @Nullable
        @Deprecated
        public Function<Integer, Long> getIntervalFunction() {
            return intervalFunction;
        }

        /**
         * Return the IntervalBiFunction which calculates wait interval based on result or exception
         *
         * @param <T> The type of result.
         * @return the interval bi function
         */
        @SuppressWarnings("unchecked")
        public <T> IntervalBiFunction<T> getIntervalBiFunction() {
            return intervalBiFunction;
        }

        public Predicate<Throwable> getExceptionPredicate() {
            return exceptionPredicate;
        }

        /**
         * Return the Predicate which evaluates if a result should be retried. The Predicate must
         * return true if the result should be retried, otherwise it must return false.
         *
         * @param <T> The type of result.
         * @return the result predicate
         */
        @SuppressWarnings("unchecked")
        @Nullable
        public <T> Predicate<T> getResultPredicate() {
            return retryOnResultPredicate;
        }

        /**
         * Return the BiConsumer which performs post actions if the result should be retried.
         *
         * @param <T> The type of result.
         * @return the onFailureBiConsumer
         */
        public <T> BiConsumer<Integer, T> getConsumeResultBeforeRetryAttempt(){
            return consumeResultBeforeRetryAttempt;
        }

        @Override
        public String toString() {
            return "RetryConfig{" +
                "maxAttempts=" + maxAttempts +
                ", failAfterMaxAttempts=" + failAfterMaxAttempts +
                ", writableStackTraceEnabled=" + writableStackTraceEnabled +
                ", intervalFunction=" + intervalFunction +
                ", retryOnExceptionPredicate=" + retryOnExceptionPredicate +
                ", retryOnResultPredicate=" + retryOnResultPredicate +
                ", intervalBiFunction=" + intervalBiFunction +
                ", consumeResultBeforeRetryAttempt=" + consumeResultBeforeRetryAttempt +
                ", retryExceptions=" + Arrays.toString(retryExceptions) +
                ", ignoreExceptions=" + Arrays.toString(ignoreExceptions) +
                "}";
        }

        public static class Builder<T> {

            private int maxAttempts = DEFAULT_MAX_ATTEMPTS;
            private boolean failAfterMaxAttempts = false;
            private boolean writableStackTraceEnabled = true;

            @Nullable
            private IntervalFunction intervalFunction;

            @Nullable
            private Predicate<Throwable> retryOnExceptionPredicate;
            @Nullable
            private Predicate<T> retryOnResultPredicate;

            @Nullable
            private IntervalBiFunction<T> intervalBiFunction;

            @Nullable
            BiConsumer<Integer, T> consumeResultBeforeRetryAttempt;

            @SuppressWarnings("unchecked")
            private Class<? extends Throwable>[] retryExceptions = new Class[0];
            @SuppressWarnings("unchecked")
            private Class<? extends Throwable>[] ignoreExceptions = new Class[0];

            public Builder() {
            }

            @SuppressWarnings("unchecked")
            public Builder(RetryConfig baseConfig) {
                this.maxAttempts = baseConfig.maxAttempts;
                this.retryOnExceptionPredicate = baseConfig.retryOnExceptionPredicate;
                this.retryOnResultPredicate = baseConfig.retryOnResultPredicate;
                this.consumeResultBeforeRetryAttempt = baseConfig.consumeResultBeforeRetryAttempt;
                this.failAfterMaxAttempts = baseConfig.failAfterMaxAttempts;
                this.writableStackTraceEnabled = baseConfig.writableStackTraceEnabled;
                this.retryExceptions = baseConfig.retryExceptions;
                this.ignoreExceptions = baseConfig.ignoreExceptions;
                if (baseConfig.intervalFunction != null) {
                    this.intervalFunction = baseConfig.intervalFunction;
                } else {
                    this.intervalBiFunction = baseConfig.intervalBiFunction;
                }
            }

            public Builder<T> maxAttempts(int maxAttempts) {
                if (maxAttempts < 1) {
                    throw new IllegalArgumentException(
                        "maxAttempts must be greater than or equal to 1");
                }
                this.maxAttempts = maxAttempts;
                return this;
            }

            public Builder<T> waitDuration(Duration waitDuration) {
                if (waitDuration.toMillis() >= 0) {
                    this.intervalBiFunction((attempt, either) -> waitDuration.toMillis());
                } else {
                    throw new IllegalArgumentException(
             *
             * @param bool the flag to enable writable stack traces.
             * @return the RetryConfig.Builder
             */
            public Builder<T> writableStackTraceEnabled(boolean bool) {
                this.writableStackTraceEnabled = bool;
                return this;
            }

            /**
             * Set a function to modify the waiting interval after a failure. By default the interval
             * stays the same.
             *
             * @param f Function to modify the interval after a failure
             * @return the RetryConfig.Builder
             */
            public Builder<T> intervalFunction(IntervalFunction f) {
                this.intervalFunction = f;
                this.intervalBiFunction = null;
                return this;
            }

            /**
             * Set a function to modify the waiting interval after a failure based on attempt number and result or exception.
             *
             * @param f Function to modify the interval after a failure
             * @return the RetryConfig.Builder
             */
            public Builder<T> intervalBiFunction(IntervalBiFunction<T> f) {
                this.intervalBiFunction = f;
                this.intervalFunction = null;
                return this;
            }

            /**
             * Configures a Predicate which evaluates if an exception should be retried. The Predicate
             * must return true if the exception should be retried, otherwise it must return false.
             *
             * @param predicate the Predicate which evaluates if an exception should be retried or not.
             * @return the RetryConfig.Builder
             */
            public Builder<T> retryOnException(Predicate<Throwable> predicate) {
                this.retryOnExceptionPredicate = predicate;
                return this;
            }

            /**
             * Configures a list of error classes that are recorded as a failure and thus are retried.
             * Any exception matching or inheriting from one of the list will be retried, unless ignored
             * via
             *
             * @param errorClasses the error classes that are retried
             * @return the RetryConfig.Builder
             * @see #ignoreExceptions(Class[]) ). Ignoring an exception has priority over retrying an
             * exception.
             * <p>
             * Example: retryOnExceptions(Throwable.class) and ignoreExceptions(RuntimeException.class)
             * would retry all Errors and checked Exceptions, and ignore unchecked
             * <p>
             * For a more sophisticated exception management use the
             * @see #retryOnException(Predicate) method
             */
            @SuppressWarnings("unchecked")
            @SafeVarargs
            public final Builder<T> retryExceptions(
                @Nullable Class<? extends Throwable>... errorClasses) {
                this.retryExceptions = errorClasses != null ? errorClasses : new Class[0];
                return this;
            }

            /**
             * Configures a list of error classes that are ignored and thus are not retried. Any
             * exception matching or inheriting from one of the list will not be retried, even if marked
             * via
             *
             * @param errorClasses the error classes that are retried
             * @return the RetryConfig.Builder
             * @see #retryExceptions(Class[]) . Ignoring an exception has priority over retrying an
             * exception.
             * <p>
             * Example: ignoreExceptions(Throwable.class) and retryOnExceptions(Exception.class) would
             * capture nothing
             * <p>
             * Example: ignoreExceptions(Exception.class) and retryOnExceptions(Throwable.class) would
             * capture Errors
             * <p>
             * For a more sophisticated exception management use the
             * @see #retryOnException(Predicate) method
             */
            @SuppressWarnings("unchecked")
            @SafeVarargs
            public final Builder<T> ignoreExceptions(
                @Nullable Class<? extends Throwable>... errorClasses) {
                this.ignoreExceptions = errorClasses != null ? errorClasses : new Class[0];
                return this;
            }

            public RetryConfig build() {
                if (intervalFunction != null && intervalBiFunction != null) {
                    throw new IllegalStateException("The intervalFunction was configured twice which could result in an" +
                        " undesired state. Please use either intervalFunction or intervalBiFunction.");
                }
                RetryConfig config = new RetryConfig();
                config.maxAttempts = maxAttempts;
                config.failAfterMaxAttempts = failAfterMaxAttempts;
                config.writableStackTraceEnabled = writableStackTraceEnabled;
                config.retryOnExceptionPredicate = retryOnExceptionPredicate;
                config.retryOnResultPredicate = retryOnResultPredicate;
                config.consumeResultBeforeRetryAttempt = consumeResultBeforeRetryAttempt;
                config.retryExceptions = retryExceptions;
                config.ignoreExceptions = ignoreExceptions;
                config.exceptionPredicate = createExceptionPredicate();
                config.intervalFunction = createIntervalFunction();
                config.intervalBiFunction = Optional.ofNullable(intervalBiFunction)
                    .orElse(IntervalBiFunction.ofIntervalFunction(config.intervalFunction));
                return config;
            }

            @Nullable
            private IntervalFunction createIntervalFunction() {
                if (intervalFunction == null && intervalBiFunction == null) {
                    return IntervalFunction.ofDefaults();
                }
                return intervalFunction;
            }

            private Predicate<Throwable> createExceptionPredicate() {
                return createRetryOnExceptionPredicate()
                    .and(PredicateCreator.createNegatedExceptionsPredicate(ignoreExceptions)
                        .orElse(DEFAULT_RECORD_FAILURE_PREDICATE));
            }

            private Predicate<Throwable> createRetryOnExceptionPredicate() {
                return PredicateCreator.createExceptionsPredicate(retryOnExceptionPredicate, retryExceptions)
                    .orElse(DEFAULT_RECORD_FAILURE_PREDICATE);
            }
        }
    }
    The same can also be enabled via JVM argument:

    ```
    -Dresilience4j.thread.type=virtual
    ```

    If the property (or system property) is omitted the library falls back to regular *platform* threads.

    == Usage examples

    [[circuitbreaker-retry-fallback]]
    === CircuitBreaker, Retry and Fallback

    The following example shows how to decorate a lambda expression (Supplier) with a CircuitBreaker and how to retry the call at most 3 times when an exception occurs.
    You can configure the wait interval between retries and also configure a custom backoff algorithm.

    The example uses Vavr's Try Monad to recover from an exception and invoke another lambda expression as a fallback, when even all retries have failed.

    [source,java]
    ----
    // Simulates a Backend Service
    public interface BackendService {
        String doSomething();
    }

    // Create a CircuitBreaker (use default configuration)
    CircuitBreaker circuitBreaker = CircuitBreaker.ofDefaults("backendName");
    // Create a Retry with at most 3 attempts (1 initial call + 2 retries) and a fixed wait interval of 500ms before each retry
    Retry retry = Retry.ofDefaults("backendName");

    // Decorate your call to BackendService.doSomething() with a CircuitBreaker
    Supplier<String> decoratedSupplier = CircuitBreaker
        .decorateSupplier(circuitBreaker, backendService::doSomething);

    // Decorate your call with automatic retry
    decoratedSupplier = Retry
        .decorateSupplier(retry, decoratedSupplier);

    // Use of Vavr's Try to
    // execute the decorated supplier and recover from any exception
    String result = Try.ofSupplier(decoratedSupplier)
        .recover(throwable -> "Hello from Recovery").get();

    // When you don't want to decorate your lambda expression,
    // but just execute it and protect the call by a CircuitBreaker.
    String result = circuitBreaker.executeSupplier(backendService::doSomething);
    ----

    ==== CircuitBreaker and RxJava2

    The following example shows how to decorate an Observable by using the custom RxJava operator.

    [source,java]
    ----
    CircuitBreaker circuitBreaker = CircuitBreaker.ofDefaults("testName");
    Observable.fromCallable(backendService::doSomething)
        .compose(CircuitBreakerOperator.of(circuitBreaker))
    ----

    NOTE: Resilience4j also provides RxJava operators for `+RateLimiter+`, `+Bulkhead+`, `+TimeLimiter+` and `+Retry+`.
    Find out more in our *https://resilience4j.readme.io/docs/getting-started-2[User Guide]*.

    ==== CircuitBreaker and Spring Reactor

    The following example shows how to decorate a Mono by using the custom Reactor operator.

    [source,java]
    ----
    CircuitBreaker circuitBreaker = CircuitBreaker.ofDefaults("testName");
    Mono.fromCallable(backendService::doSomething)
        .transformDeferred(CircuitBreakerOperator.of(circuitBreaker))
    ----

    NOTE: Resilience4j also provides Reactor operators for `+RateLimiter+`, `+Bulkhead+`, `+TimeLimiter+` and `+Retry+`.
    Find out more in our *https://resilience4j.readme.io/docs/getting-started-1[User Guide]*.
    = resilience4j-spring-boot3

    This add-on gives simple to use and highly configurable Spring Boot 3 starter.
    With this starter you can apply rate limiters and circuit breakers to any of your beans by using annotations and configuration files.

    NOTE: For detailed documentation look at our *https://resilience4j.readme.io/docs/getting-started-3[Usage Guide]*

    === Virtual Thread configuration

    Starting with Resilience4j 3 the Spring Boot 3 starter can switch the internal schedulers
    (CircuitBreaker, RateLimiter, etc.) to Java *virtual threads* (Project Loom).

    [source,yaml]
    ----
    resilience4j:
      thread:
        type: virtual
    ----

    NOTE: The setting above **only switches the internal schedulers of Resilience4j** to
    virtual threads. If you also want your Spring Boot application (TaskExecutor,
    `@Scheduled`, Servlet container, etc.) to run on virtual threads, activate the
    following Spring properties as well:

    [source,yaml]
    ----
    spring:
      threads:
        virtual:
          enabled: true
    server:
      virtual-threads:
        enabled: true
    ----

    You can achieve the same via a JVM flag:

    ```
    -Dresilience4j.thread.type=virtual
    ```

    If the property (or system property) is omitted, Resilience4j falls back to regular *platform* threads.

    === Thread Metrics

    When virtual threads are enabled, you might want to monitor their usage. Resilience4j provides metrics to track whether virtual threads are enabled or not. These metrics are automatically registered when using Spring Boot with Micrometer.

    [source,yaml]
    ----
    resilience4j:
      thread:
        metrics:
          enabled: true  # default is true
    ----

    When enabled, the following metric is available:
    - `resilience4j.thread.virtual_thread_enabled`: A gauge that reports whether virtual threads are enabled (1.0) or disabled (0.0)

    This is especially useful in environments where you want to verify the actual configuration is applied correctly across your services.

    [WARNING]
    ====
    **Important Note on Aspect Order**

    In Spring Boot 3, the default Aspect Order may cause `@Retry` to run *before* (outside) `@CircuitBreaker`. This means a single logical operation with multiple retries will be recorded as **multiple failures** by the CircuitBreaker, potentially opening the circuit too aggressively.

    To ensure the CircuitBreaker wraps the entire Retry operation (recording only 1 failure per total attempt), explicitly configure the aspect order so that the CircuitBreaker has a higher priority (lower value):

    [source,properties]
    ----
    # Ensure CircuitBreaker runs first (Outer)
    resilience4j.circuitbreaker.circuitBreakerAspectOrder=1
    # Ensure Retry runs second (Inner)
    resilience4j.retry.retryAspectOrder=2
    ----
    ====

    == License

    Copyright 2017 Robert Winkler and Bohdan Storozhuk

    Licensed under the Apache License, Version 2.0 (the "License"); you may not use this file except in compliance with the License. You may obtain a copy of the License at

        http://www.apache.org/licenses/LICENSE-2.0

    Unless required by applicable law or agreed to in writing, software distributed under the License is distributed on an "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied. See the License for the specific language governing permissions and limitations under the License.
    49:    private static final String ENABLE_RANDOMIZED_WAIT = "enableRandomizedWait";
    50:    private static final String RANDOMIZED_WAIT_FACTOR = "randomizedWaitFactor";
    51:    private static final String FAIL_AFTER_MAX_ATTEMPTS = "failAfterMaxAttempts";
    76:            instanceConfigsMap.put(instance, mapConfigurationToInstanceProperties.apply(configuration.subset(instance)));
    81:    private final Function<Configuration, InstanceProperties> mapConfigurationToInstanceProperties = configuration -> {
    128:        if(configuration.containsKey(ENABLE_RANDOMIZED_WAIT)){
    129:            instanceProperties.setEnableRandomizedWait(configuration.getBoolean(ENABLE_RANDOMIZED_WAIT));
    131:        if(configuration.containsKey(RANDOMIZED_WAIT_FACTOR)){
    132:            instanceProperties.setRandomizedWaitFactor(configuration.getDouble(RANDOMIZED_WAIT_FACTOR));
    134:        if(configuration.containsKey(FAIL_AFTER_MAX_ATTEMPTS)){
    135:            instanceProperties.setFailAfterMaxAttempts(configuration.getBoolean(FAIL_AFTER_MAX_ATTEMPTS));
    package io.github.resilience4j.core;

    import io.github.resilience4j.core.functions.Either;

    import java.util.function.BiFunction;

    /**
     * An IntervalBiFunction which can be used to calculate the wait interval. The input parameters of the bi
     * function is the number of attempts (attempt) and either result or exception, the output parameter is the wait interval in
     * milliseconds. The attempt parameter starts at 1 and increases with every further attempt.
     */
    @FunctionalInterface
    public interface IntervalBiFunction<T> extends BiFunction<Integer, Either<Throwable, T>, Long> {

        static <T> IntervalBiFunction<T> ofIntervalFunction(IntervalFunction f) {
            return (attempt, either) -> f.apply(attempt);
        }
    }
    56:    private final BiConsumer<Integer, T> consumeResultBeforeRetryAttempt;
    85:        this.consumeResultBeforeRetryAttempt = config.getConsumeResultBeforeRetryAttempt();
    195:                if (consumeResultBeforeRetryAttempt != null) {
    196:                    consumeResultBeforeRetryAttempt.accept(currentNumOfAttempts, result);
    259:            long interval = intervalBiFunction.apply(numOfAttempts.get(), either);
    279:            long interval = intervalBiFunction.apply(numOfAttempts.get(), either);
    377:            long interval = intervalBiFunction.apply(attempt, Either.left(throwable));
    397:                if(consumeResultBeforeRetryAttempt != null){
    398:                    consumeResultBeforeRetryAttempt.accept(currentNumOfAttempts, result);
    400:                Long interval = intervalBiFunction.apply(currentNumOfAttempts, Either.right(result));
    /*
     *   Copyright 2026: Deepak Kumar
     *
     *   Licensed under the Apache License, Version 2.0 (the "License");
     *   you may not use this file except in compliance with the License.
     *   You may obtain a copy of the License at
     *
     *          http://www.apache.org/licenses/LICENSE-2.0
     *
     *   Unless required by applicable law or agreed to in writing, software
     *   distributed under the License is distributed on an "AS IS" BASIS,
     *   WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
     *   See the License for the specific language governing permissions and
     *   limitations under the License.
     */

    package io.github.resilience4j.commons.configuration.retry.configure;

    import io.github.resilience4j.common.retry.configuration.CommonRetryConfigurationProperties;
    import io.github.resilience4j.commons.configuration.dummy.DummyIgnoredException;
    import io.github.resilience4j.commons.configuration.dummy.DummyPredicateObject;
    import io.github.resilience4j.commons.configuration.dummy.DummyPredicateThrowable;
    import io.github.resilience4j.commons.configuration.util.CommonsConfigurationUtil;
    import io.github.resilience4j.commons.configuration.util.TestConstants;
    import org.apache.commons.configuration2.Configuration;
    import org.apache.commons.configuration2.PropertiesConfiguration;
    import org.apache.commons.configuration2.YAMLConfiguration;
    import org.junit.jupiter.api.Test;

    import java.io.IOException;
    import java.time.Duration;
    import java.util.Map;
    import java.util.concurrent.TimeoutException;

    import static org.assertj.core.api.Assertions.assertThat;

    class CommonsConfigurationRetryConfigurationTest {

        @Test
        void fromPropertiesFile() throws Exception {
            Configuration config = CommonsConfigurationUtil.getConfiguration(PropertiesConfiguration.class, TestConstants.RESILIENCE_CONFIG_PROPERTIES_FILE_NAME);

            CommonsConfigurationRetryConfiguration retryConfiguration = CommonsConfigurationRetryConfiguration.of(config);

            assertConfigs(retryConfiguration.getConfigs());
            assertInstances(retryConfiguration.getInstances());
        }

        @Test
        void fromYamlFile() throws Exception {
            Configuration config = CommonsConfigurationUtil.getConfiguration(YAMLConfiguration.class, TestConstants.RESILIENCE_CONFIG_YAML_FILE_NAME);

            CommonsConfigurationRetryConfiguration retryConfiguration = CommonsConfigurationRetryConfiguration.of(config);

            assertConfigs(retryConfiguration.getConfigs());
            assertInstances(retryConfiguration.getInstances());
        }

        private void assertConfigs(Map<String, CommonRetryConfigurationProperties.InstanceProperties> configs) {
            assertThat(configs)
                    .hasSize(1)
                    .containsKey(TestConstants.DEFAULT);
            assertConfigDefault(configs.get(TestConstants.DEFAULT));
        }

        private void assertConfigDefault(CommonRetryConfigurationProperties.InstanceProperties instanceProperties) {
            assertThat(instanceProperties.getMaxAttempts()).isEqualTo(3);
            assertThat(instanceProperties.getWaitDuration()).isEqualTo(Duration.ofSeconds(10));
            assertThat(instanceProperties.getRetryExceptions()).containsExactlyInAnyOrder(TimeoutException.class,
                    IOException.class);
            assertThat(instanceProperties.getIgnoreExceptions()).containsExactlyInAnyOrder(DummyIgnoredException.class, RuntimeException.class);
        }

        private void assertInstances(Map<String, CommonRetryConfigurationProperties.InstanceProperties> instances) {
            assertThat(instances)
                    .hasSize(2)
                    .containsKey(TestConstants.BACKEND_A)
                    .containsKey(TestConstants.BACKEND_B);
            assertInstanceBackendA(instances.get(TestConstants.BACKEND_A));
            assertInstanceBackendB(instances.get(TestConstants.BACKEND_B));
        }

        private void assertInstanceBackendA(CommonRetryConfigurationProperties.InstanceProperties instanceBackendA) {
            assertThat(instanceBackendA.getBaseConfig()).isEqualTo(TestConstants.DEFAULT);
            assertThat(instanceBackendA.getMaxAttempts()).isNull();
            assertThat(instanceBackendA.getWaitDuration()).isNull();
            assertThat(instanceBackendA.getIgnoreExceptions()).isNull();
            assertThat(instanceBackendA.getRetryExceptions()).isNull();
            ;
        }

        private void assertInstanceBackendB(CommonRetryConfigurationProperties.InstanceProperties instanceBackendB) {
            assertThat(instanceBackendB.getBaseConfig()).isNull();
            assertThat(instanceBackendB.getMaxAttempts()).isEqualTo(5);
            assertThat(instanceBackendB.getRetryExceptionPredicate()).isEqualTo(DummyPredicateThrowable.class);
    ✓ • 882ms

## Plan

# Add optional additive jitter to retry delays

## Summary

The SDK already supports randomized backoff. Add a separate, optional **extra random delay** that preserves the existing recovery pause:

```text
actual retry delay = existing retry delay + random(0, maxJitterDuration)
```

For example, a 500 ms retry delay with a 200 ms maximum jitter produces a wait between **500 and 700 ms**, sampled independently for each retry.

Apply jitter to all scheduled retries, including exceptions and unsuccessful results selected by `retryOnResult`. The initial request runs immediately. Request execution timeouts remain unchanged.

## Public configuration

Extend the existing `RetryConfig` builder:

```java
RetryConfig config = RetryConfig.custom()
    .maxAttempts(4)
    .waitDuration(Duration.ofMillis(500))
    .enableJitter(true)
    .maxJitterDuration(Duration.ofMillis(200))
    .build();
```

Expose the same optional properties through shared framework configuration:

```yaml
resilience4j:
  retry:
    instances:
      paymentService:
        maxAttempts: 4
        waitDuration: 500ms
        enableJitter: true
        maxJitterDuration: 200ms
```

- Default: jitter disabled, maximum unset.
- Add `isJitterEnabled()` and `getMaxJitterDuration()` configuration accessors.
- When enabled, require an explicitly configured or inherited maximum.
- Validate supplied maxima even when disabled: reject null setter arguments, negative durations, durations below one millisecond, and millisecond conversion overflow.
- Missing maximum when enabled fails at `build()` with `IllegalArgumentException` naming `maxJitterDuration`.
- Supplying a maximum alone does not enable jitter.

## Implementation

### Retry configuration owns the feature

Implement the behavior in `RetryConfig.java`, where every framework ultimately obtains its delay policy.

- Retain the original interval functions internally and expose jitter-decorated functions through the existing interval getters.
- Decorate both the primary `IntervalBiFunction` and the legacy interval getter consistently.
- Sample once per interval evaluation using `ThreadLocalRandom`, with an inclusive millisecond range from zero to the configured maximum.
- Support fixed delays, exponential backoff, existing randomized backoff, and custom interval functions.
- Add jitter after the existing policy’s cap. Thus, a 2-second backoff cap plus 200 ms jitter allows up to 2.2 seconds total.
- Preserve negative delay values used to stop retries.
- Saturate addition at `Long.MAX_VALUE` rather than allowing overflow to become a negative delay.
- Copy the raw interval functions and jitter settings in `RetryConfig.from(...)` so rebuilding never adds jitter twice.
- Include the settings in `toString()` and document their behavior in Javadoc.

This reuses the current synchronous, asynchronous, Reactor, and other retry paths. Their schedulers and execution loops need no changes.

### Configuration adapters

Extend `CommonRetryConfigurationProperties.java` with nullable jitter properties and forward explicit values to the builder.

- Reuse existing base/default configuration inheritance through `RetryConfig.from(...)`.
- Allow a child to enable jitter using an inherited maximum, override the maximum, or explicitly disable inherited jitter.
- Keep jitter properties separate from backoff-parameter resolution so enabling jitter does not rebuild or replace a custom delay policy.
- Add the two property mappings to the existing Commons Configuration parser.
- Spring Boot and Micronaut reuse the shared properties; add no duplicate adapter implementations.

### Concurrent-traffic documentation

Update the main README’s retry section with Java and YAML examples.

Explain that each caller samples a fresh extra delay, helping spread retries after simultaneous failures. Show exponential backoff combined with additive jitter, explain the total delay beyond the backoff cap, and distinguish the new option from `enableRandomizedWait`.

Document that jitter spreads retry traffic; concurrency limits require the existing bulkhead or rate limiter. Synchronous waits continue to occupy the caller’s thread.

## Tests and acceptance

Extend existing tests in the affected modules:

- Disabled jitter preserves existing behavior.
- Enabled jitter requires a valid maximum, regardless of builder setter order.
- Maximum-only configuration remains disabled.
- Samples stay within the base delay and base-plus-maximum bounds.
- Negative stop values are preserved; extreme additions cannot overflow.
- Copying and rebuilding configurations never adds jitter twice.
- Base/default inheritance, child overrides, explicit disablement, and customizers work correctly.
- Exception retries and result-based retries use the decorated delay; initial calls and exhausted attempts schedule no additional wait.
- Shared configuration and Commons parsing accept both properties and reject enabled jitter without a maximum.
- Concurrent callers can share one configuration safely without mutable random state in the policy.

Use bounds assertions and recorded scheduler delays instead of wall-clock timing or assertions requiring every random sample to differ. Run the affected module tests with JDK 21.

## Constraints

Preserve the prior validation fixes and existing randomized-backoff behavior. Add no dependencies, new modules, global concurrency state, or changes to timeout handling. Restrict edits to retry configuration, the necessary parser mappings, related tests, and retry documentation.

## User

Implement the plan.

## Assistant

I’ll add jitter in `RetryConfig` so the existing retry execution paths can share it, then wire the settings into configuration adapters and add tests and documentation. I’ll preserve the earlier validation fixes.

## Activity

    $ git status --short; Get-Content resilience4j-retry/src/main/java/io/github/resilience4j/retry/RetryConfig.java; Get-Content resilience4j-framework-common/src/main/java/io/github/resilience4j/common/retry/configuration/CommonRetryConfigurationProperties.java; Get-Content resilience4j-commons-configuration/src/main/java/io/github/resilience4j/commons/configuration/retry/configure/CommonsConfigurationRetryConfiguration.java
    /*
     *
     *  Copyright 2016 Robert Winkler
     *
     *  Licensed under the Apache License, Version 2.0 (the "License");
     *  you may not use this file except in compliance with the License.
     *  You may obtain a copy of the License at
     *
     *         http://www.apache.org/licenses/LICENSE-2.0
     *
     *  Unless required by applicable law or agreed to in writing, software
     *  distributed under the License is distributed on an "AS IS" BASIS,
     *  WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
     *  See the License for the specific language governing permissions and
     *  limitations under the License.
     *
     *
     */
    package io.github.resilience4j.retry;


    import io.github.resilience4j.core.IntervalBiFunction;
    import io.github.resilience4j.core.IntervalFunction;
    import io.github.resilience4j.core.lang.Nullable;
    import io.github.resilience4j.core.predicate.PredicateCreator;

    import java.io.Serializable;
    import java.time.Duration;
    import java.util.Arrays;
    import java.util.Optional;
    import java.util.function.BiConsumer;
    import java.util.function.Function;
    import java.util.function.Predicate;

    public class RetryConfig implements Serializable {

        private static final long serialVersionUID = 3522903275067138911L;

        public static final long DEFAULT_WAIT_DURATION = 500;
        public static final int DEFAULT_MAX_ATTEMPTS = 3;
        private static final IntervalFunction DEFAULT_INTERVAL_FUNCTION = numOfAttempts -> DEFAULT_WAIT_DURATION;
        private static final IntervalBiFunction DEFAULT_INTERVAL_BI_FUNCTION = IntervalBiFunction.ofIntervalFunction(DEFAULT_INTERVAL_FUNCTION);
        private static final Predicate<Throwable> DEFAULT_RECORD_FAILURE_PREDICATE = throwable -> true;


        @SuppressWarnings("unchecked")
        private Class<? extends Throwable>[] retryExceptions = new Class[0];
        @SuppressWarnings("unchecked")
        private Class<? extends Throwable>[] ignoreExceptions = new Class[0];

        @Nullable
        private transient Predicate<Throwable> retryOnExceptionPredicate;

        @Nullable
        private transient Predicate retryOnResultPredicate;

        @Nullable
        private BiConsumer consumeResultBeforeRetryAttempt;

        private int maxAttempts = DEFAULT_MAX_ATTEMPTS;
        private boolean failAfterMaxAttempts = false;
        private boolean writableStackTraceEnabled = true;

        @Nullable
        private transient IntervalFunction intervalFunction;

        private transient IntervalBiFunction intervalBiFunction = DEFAULT_INTERVAL_BI_FUNCTION;

        // The final exception predicate
        private transient Predicate<Throwable> exceptionPredicate;

        private RetryConfig() {
        }

        /**
         * Returns a builder to create a custom RetryConfig.
         *
         * @param <T> The type being built.
         * @return a {@link Builder}
         */
        public static <T> Builder<T> custom() {
            return new Builder<>();
        }

        public static <T> Builder<T> from(RetryConfig baseConfig) {
            return new Builder<>(baseConfig);
        }

        /**
         * Creates a default Retry configuration.
         *
         * @return a default Retry configuration.
         */
        public static RetryConfig ofDefaults() {
            return new Builder().build();
        }

        /**
         * @return the maximum allowed attempts to make.
         */
        public int getMaxAttempts() {
            return maxAttempts;
        }

        /**
         * @return if exception should be thrown after max attempts are made with no satisfactory result
         */
        public boolean isFailAfterMaxAttempts() {
            return failAfterMaxAttempts;
        }

        /**
         * @return if any thrown {@link MaxRetriesExceededException} should contain a stacktrace
         */
        public boolean isWritableStackTraceEnabled() {
            return writableStackTraceEnabled;
        }

        /**
         * Use {@link RetryConfig#intervalBiFunction} instead, this method is kept for backwards compatibility
         */
        @Nullable
        @Deprecated
        public Function<Integer, Long> getIntervalFunction() {
            return intervalFunction;
        }

        /**
         * Return the IntervalBiFunction which calculates wait interval based on result or exception
         *
         * @param <T> The type of result.
         * @return the interval bi function
         */
        @SuppressWarnings("unchecked")
        public <T> IntervalBiFunction<T> getIntervalBiFunction() {
            return intervalBiFunction;
        }

        public Predicate<Throwable> getExceptionPredicate() {
            return exceptionPredicate;
        }

        /**
         * Return the Predicate which evaluates if a result should be retried. The Predicate must
         * return true if the result should be retried, otherwise it must return false.
         *
         * @param <T> The type of result.
         * @return the result predicate
         */
        @SuppressWarnings("unchecked")
        @Nullable
        public <T> Predicate<T> getResultPredicate() {
            return retryOnResultPredicate;
        }

        /**
         * Return the BiConsumer which performs post actions if the result should be retried.
         *
         * @param <T> The type of result.
         * @return the onFailureBiConsumer
         */
        public <T> BiConsumer<Integer, T> getConsumeResultBeforeRetryAttempt(){
            return consumeResultBeforeRetryAttempt;
        }

        @Override
        public String toString() {
            return "RetryConfig{" +
                "maxAttempts=" + maxAttempts +
                ", failAfterMaxAttempts=" + failAfterMaxAttempts +
                ", writableStackTraceEnabled=" + writableStackTraceEnabled +
                ", intervalFunction=" + intervalFunction +
                ", retryOnExceptionPredicate=" + retryOnExceptionPredicate +
                ", retryOnResultPredicate=" + retryOnResultPredicate +
                ", intervalBiFunction=" + intervalBiFunction +
                ", consumeResultBeforeRetryAttempt=" + consumeResultBeforeRetryAttempt +
                ", retryExceptions=" + Arrays.toString(retryExceptions) +
                ", ignoreExceptions=" + Arrays.toString(ignoreExceptions) +
                "}";
        }

        public static class Builder<T> {

            private int maxAttempts = DEFAULT_MAX_ATTEMPTS;
            private boolean failAfterMaxAttempts = false;
            private boolean writableStackTraceEnabled = true;

            @Nullable
            private IntervalFunction intervalFunction;

            @Nullable
            private Predicate<Throwable> retryOnExceptionPredicate;
            @Nullable
            private Predicate<T> retryOnResultPredicate;

            @Nullable
            private IntervalBiFunction<T> intervalBiFunction;

            @Nullable
            BiConsumer<Integer, T> consumeResultBeforeRetryAttempt;

            @SuppressWarnings("unchecked")
            private Class<? extends Throwable>[] retryExceptions = new Class[0];
            @SuppressWarnings("unchecked")
            private Class<? extends Throwable>[] ignoreExceptions = new Class[0];

            public Builder() {
            }

            @SuppressWarnings("unchecked")
            public Builder(RetryConfig baseConfig) {
                this.maxAttempts = baseConfig.maxAttempts;
                this.retryOnExceptionPredicate = baseConfig.retryOnExceptionPredicate;
                this.retryOnResultPredicate = baseConfig.retryOnResultPredicate;
                this.consumeResultBeforeRetryAttempt = baseConfig.consumeResultBeforeRetryAttempt;
                this.failAfterMaxAttempts = baseConfig.failAfterMaxAttempts;
                this.writableStackTraceEnabled = baseConfig.writableStackTraceEnabled;
                this.retryExceptions = baseConfig.retryExceptions;
                this.ignoreExceptions = baseConfig.ignoreExceptions;
                if (baseConfig.intervalFunction != null) {
                    this.intervalFunction = baseConfig.intervalFunction;
                } else {
                    this.intervalBiFunction = baseConfig.intervalBiFunction;
                }
            }

            public Builder<T> maxAttempts(int maxAttempts) {
                if (maxAttempts < 1) {
                    throw new IllegalArgumentException(
                        "maxAttempts must be greater than or equal to 1");
                }
                this.maxAttempts = maxAttempts;
                return this;
            }

            public Builder<T> waitDuration(Duration waitDuration) {
                if (waitDuration.toMillis() >= 0) {
                    this.intervalBiFunction((attempt, either) -> waitDuration.toMillis());
                } else {
                    throw new IllegalArgumentException(
                        "waitDuration must be a positive value");
                }
                return this;
            }

            /**
             * Configures a Predicate which evaluates if an result should be retried. The Predicate must
             * return true if the result should be retried, otherwise it must return false.
             *
             * @param predicate the Predicate which evaluates if an result should be retried or not.
             * @return the RetryConfig.Builder
             */
            public Builder<T> retryOnResult(Predicate<T> predicate) {
                this.retryOnResultPredicate = predicate;
                return this;
            }

            /**
             * Configure a BiConsumer which performs post actions if a result should be retried.
             *
             * @param consumeResultBeforeRetryAttempt the BiConsumer which performs post actions if a result should be retried.
             * @return the RetryConfig.Builder
             */
            public Builder<T> consumeResultBeforeRetryAttempt(BiConsumer<Integer, T> consumeResultBeforeRetryAttempt){
                this.consumeResultBeforeRetryAttempt = consumeResultBeforeRetryAttempt;
                return this;
            }

            /**
             * Configures the Retry to throw a {@link MaxRetriesExceeded} exception once {@link #maxAttempts} has been reached,
             * and the result is still not satisfactory (according to {@link #retryOnResultPredicate})
             *
             * @param bool a boolean flag to enable or disable throwing. (Default is {@code false}
             * @return the RetryConfig.Builder
             */
            public Builder<T> failAfterMaxAttempts(boolean bool) {
                this.failAfterMaxAttempts = bool;
                return this;
            }

            /**
             * Enables writable stack traces. When set to false, {@link Exception#getStackTrace()}
             * returns a zero length array. This may be used to reduce log spam when the Retry
             * has exceeded the maximum nbr of attempts, and flag {@link #failAfterMaxAttempts} has been enabled.
             * The thrown {@link MaxRetriesExceededException} will then have no stacktrace.
             *
             * @param bool the flag to enable writable stack traces.
             * @return the RetryConfig.Builder
             */
            public Builder<T> writableStackTraceEnabled(boolean bool) {
                this.writableStackTraceEnabled = bool;
                return this;
            }

            /**
             * Set a function to modify the waiting interval after a failure. By default the interval
             * stays the same.
             *
             * @param f Function to modify the interval after a failure
             * @return the RetryConfig.Builder
             */
            public Builder<T> intervalFunction(IntervalFunction f) {
                this.intervalFunction = f;
                this.intervalBiFunction = null;
                return this;
            }

            /**
             * Set a function to modify the waiting interval after a failure based on attempt number and result or exception.
             *
             * @param f Function to modify the interval after a failure
             * @return the RetryConfig.Builder
             */
            public Builder<T> intervalBiFunction(IntervalBiFunction<T> f) {
                this.intervalBiFunction = f;
                this.intervalFunction = null;
                return this;
            }

            /**
             * Configures a Predicate which evaluates if an exception should be retried. The Predicate
             * must return true if the exception should be retried, otherwise it must return false.
             *
             * @param predicate the Predicate which evaluates if an exception should be retried or not.
             * @return the RetryConfig.Builder
             */
            public Builder<T> retryOnException(Predicate<Throwable> predicate) {
                this.retryOnExceptionPredicate = predicate;
                return this;
            }

            /**
             * Configures a list of error classes that are recorded as a failure and thus are retried.
             * Any exception matching or inheriting from one of the list will be retried, unless ignored
             * via
             *
             * @param errorClasses the error classes that are retried
             * @return the RetryConfig.Builder
             * @see #ignoreExceptions(Class[]) ). Ignoring an exception has priority over retrying an
             * exception.
             * <p>
             * Example: retryOnExceptions(Throwable.class) and ignoreExceptions(RuntimeException.class)
             * would retry all Errors and checked Exceptions, and ignore unchecked
             * <p>
             * For a more sophisticated exception management use the
             * @see #retryOnException(Predicate) method
             */
            @SuppressWarnings("unchecked")
            @SafeVarargs
            public final Builder<T> retryExceptions(
                @Nullable Class<? extends Throwable>... errorClasses) {
                this.retryExceptions = errorClasses != null ? errorClasses : new Class[0];
                return this;
            }

            /**
             * Configures a list of error classes that are ignored and thus are not retried. Any
             * exception matching or inheriting from one of the list will not be retried, even if marked
             * via
             *
             * @param errorClasses the error classes that are retried
             * @return the RetryConfig.Builder
             * @see #retryExceptions(Class[]) . Ignoring an exception has priority over retrying an
             * exception.
             * <p>
             * Example: ignoreExceptions(Throwable.class) and retryOnExceptions(Exception.class) would
             * capture nothing
             * <p>
             * Example: ignoreExceptions(Exception.class) and retryOnExceptions(Throwable.class) would
             * capture Errors
             * <p>
             * For a more sophisticated exception management use the
             * @see #retryOnException(Predicate) method
             */
            @SuppressWarnings("unchecked")
            @SafeVarargs
            public final Builder<T> ignoreExceptions(
                @Nullable Class<? extends Throwable>... errorClasses) {
                this.ignoreExceptions = errorClasses != null ? errorClasses : new Class[0];
                return this;
            }

            public RetryConfig build() {
                if (intervalFunction != null && intervalBiFunction != null) {
                    throw new IllegalStateException("The intervalFunction was configured twice which could result in an" +
                        " undesired state. Please use either intervalFunction or intervalBiFunction.");
                }
                RetryConfig config = new RetryConfig();
                config.maxAttempts = maxAttempts;
                config.failAfterMaxAttempts = failAfterMaxAttempts;
                config.writableStackTraceEnabled = writableStackTraceEnabled;
                config.retryOnExceptionPredicate = retryOnExceptionPredicate;
                config.retryOnResultPredicate = retryOnResultPredicate;
                config.consumeResultBeforeRetryAttempt = consumeResultBeforeRetryAttempt;
                config.retryExceptions = retryExceptions;
                config.ignoreExceptions = ignoreExceptions;
                config.exceptionPredicate = createExceptionPredicate();
                config.intervalFunction = createIntervalFunction();
                config.intervalBiFunction = Optional.ofNullable(intervalBiFunction)
                    .orElse(IntervalBiFunction.ofIntervalFunction(config.intervalFunction));
                return config;
            }

            @Nullable
            private IntervalFunction createIntervalFunction() {
                if (intervalFunction == null && intervalBiFunction == null) {
                    return IntervalFunction.ofDefaults();
                }
                return intervalFunction;
            }

            private Predicate<Throwable> createExceptionPredicate() {
                return createRetryOnExceptionPredicate()
                    .and(PredicateCreator.createNegatedExceptionsPredicate(ignoreExceptions)
                        .orElse(DEFAULT_RECORD_FAILURE_PREDICATE));
            }

            private Predicate<Throwable> createRetryOnExceptionPredicate() {
                return PredicateCreator.createExceptionsPredicate(retryOnExceptionPredicate, retryExceptions)
                    .orElse(DEFAULT_RECORD_FAILURE_PREDICATE);
            }
        }
    }
    /*
     * Copyright 2019 Dan Maas, Mahmoud Romeh
     *
     * Licensed under the Apache License, Version 2.0 (the "License");
     * you may not use this file except in compliance with the License.
     * You may obtain a copy of the License at
     *
     *        http://www.apache.org/licenses/LICENSE-2.0
     *
     * Unless required by applicable law or agreed to in writing, software
     * distributed under the License is distributed on an "AS IS" BASIS,
     * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
     * See the License for the specific language governing permissions and
     * limitations under the License.
     */
    package io.github.resilience4j.common.retry.configuration;

    import io.github.resilience4j.common.CommonProperties;
    import io.github.resilience4j.common.CompositeCustomizer;
    import io.github.resilience4j.common.utils.ConfigUtils;
    import io.github.resilience4j.core.*;
    import io.github.resilience4j.core.lang.Nullable;
    import io.github.resilience4j.retry.RetryConfig;

    import java.time.Duration;
    import java.util.HashMap;
    import java.util.LinkedHashSet;
    import java.util.Map;
    import java.util.Objects;
    import java.util.Set;
    import java.util.function.BiConsumer;
    import java.util.function.Predicate;

    import static io.github.resilience4j.retry.RetryConfig.custom;
    import static io.github.resilience4j.retry.RetryConfig.from;

    /**
     * Main spring properties for retry configuration
     */
    public class CommonRetryConfigurationProperties extends CommonProperties {

        private static final String DEFAULT = "default";
        private final Map<String, InstanceProperties> instances = new HashMap<>();
        private Map<String, InstanceProperties> configs = new HashMap<>();

        /**
         * @param backend backend name
         * @return the retry configuration
         */
        public RetryConfig createRetryConfig(String backend,
            CompositeCustomizer<RetryConfigCustomizer> compositeRetryCustomizer) {
            return createRetryConfig(instances.get(backend), compositeRetryCustomizer, backend);
        }

        /**
         * @param backend retry backend name
         * @return the configured spring backend properties
         */
        @Nullable
        public InstanceProperties getBackendProperties(String backend) {
            InstanceProperties instanceProperties = instances.get(backend);
            if (instanceProperties == null) {
                instanceProperties = configs.get(DEFAULT);
            } else if (configs.get(DEFAULT) != null) {
                ConfigUtils.mergePropertiesIfAny(configs.get(DEFAULT), instanceProperties);
            }
            return instanceProperties;
        }

        /**
         * @return the configured retry backend properties
         */
        public Map<String, InstanceProperties> getInstances() {
            return instances;
        }

        /**
         * For backwards compatibility when setting backends in configuration properties.
         */
        public Map<String, InstanceProperties> getBackends() {
            return instances;
        }

        /**
         * @return common configuration for retry backend
         */
        public Map<String, InstanceProperties> getConfigs() {
            return configs;
        }

        /**
         * @param instanceProperties the retry backend spring properties
         * @return the retry configuration
         */
        public RetryConfig createRetryConfig(@Nullable InstanceProperties instanceProperties,
            CompositeCustomizer<RetryConfigCustomizer> compositeRetryCustomizer, String instanceName) {
            return resolveRetryConfig(instanceProperties, compositeRetryCustomizer, instanceName,
                new LinkedHashSet<>()).config();
        }

        private ResolvedRetryConfig resolveRetryConfig(@Nullable InstanceProperties instanceProperties,
            CompositeCustomizer<RetryConfigCustomizer> compositeRetryCustomizer, String instanceName,
            Set<String> path) {
            ResolvedRetryConfig base = null;
            String baseName = null;
            if (instanceProperties != null && StringUtils.isNotEmpty(instanceProperties.getBaseConfig())) {
                baseName = instanceProperties.getBaseConfig();
            } else if (!instanceName.equals(DEFAULT) && configs.get(DEFAULT) != null) {
                baseName = DEFAULT;
            }
            if (baseName != null) {
                InstanceProperties baseProperties = configs.get(baseName);
                if (baseProperties == null) {
                    throw new ConfigurationNotFoundException(baseName);
                }
                if (!path.add(baseName)) {
                    throw new IllegalArgumentException("Circular retry configuration: "
                        + String.join(" -> ", path) + " -> " + baseName);
                }
                base = resolveRetryConfig(baseProperties, compositeRetryCustomizer, baseName, path);
                path.remove(baseName);
                if (instanceProperties != null && instanceProperties.getEventConsumerBufferSize() == null
                    && baseProperties.getEventConsumerBufferSize() != null) {
                    instanceProperties.setEventConsumerBufferSize(baseProperties.getEventConsumerBufferSize());
                }
            }
            InstanceProperties intervalProperties = resolveIntervalProperties(
                base != null ? base.intervalProperties() : new InstanceProperties(), instanceProperties);
            RetryConfig config = buildConfig(base != null ? from(base.config()) : custom(),
                instanceProperties, intervalProperties, compositeRetryCustomizer, instanceName);
            return new ResolvedRetryConfig(config, intervalProperties);
        }

        // Keep delay parameters alongside the built config so child overrides can reuse inherited values.
        private record ResolvedRetryConfig(RetryConfig config, InstanceProperties intervalProperties) {}

        private InstanceProperties resolveIntervalProperties(InstanceProperties base,
            @Nullable InstanceProperties properties) {
            if (properties == null) {
                return base;
            }
            InstanceProperties resolved = new InstanceProperties();
            resolved.waitDuration = properties.waitDuration != null ? properties.waitDuration : base.waitDuration;
            resolved.enableExponentialBackoff = properties.enableExponentialBackoff != null
                ? properties.enableExponentialBackoff : base.enableExponentialBackoff;
            resolved.enableRandomizedWait = properties.enableRandomizedWait != null
                ? properties.enableRandomizedWait : base.enableRandomizedWait;
            resolved.exponentialBackoffMultiplier = properties.exponentialBackoffMultiplier != null
                ? properties.exponentialBackoffMultiplier : base.exponentialBackoffMultiplier;
            resolved.randomizedWaitFactor = properties.randomizedWaitFactor != null
                ? properties.randomizedWaitFactor : base.randomizedWaitFactor;
            resolved.exponentialMaxWaitDuration = properties.exponentialMaxWaitDuration != null
                ? properties.exponentialMaxWaitDuration : base.exponentialMaxWaitDuration;
            return resolved;
        }

        /**
         * @param properties the configured spring backend properties
         * @return retry config builder instance
         */
        @SuppressWarnings("unchecked")
        private RetryConfig buildConfig(RetryConfig.Builder builder,
                                        @Nullable InstanceProperties properties,
                                        InstanceProperties intervalProperties,
                                        CompositeCustomizer<RetryConfigCustomizer> compositeRetryCustomizer,
                                        String backend) {
            if (properties != null) {
                // Preserve an inherited custom function unless this level overrides the delay policy.
                if (properties.waitDuration != null || properties.enableExponentialBackoff != null
                    || properties.enableRandomizedWait != null || properties.exponentialBackoffMultiplier != null
                    || properties.randomizedWaitFactor != null || properties.exponentialMaxWaitDuration != null) {
                    configureRetryIntervalFunction(intervalProperties, builder);
                }

                if (properties.getMaxAttempts() != null && properties.getMaxAttempts() != 0) {
                    builder.maxAttempts(properties.getMaxAttempts());
                }

                if (properties.getRetryExceptionPredicate() != null) {
                    Predicate<Throwable> predicate = ClassUtils
                        .instantiatePredicateClass(properties.getRetryExceptionPredicate());
                    builder.retryOnException(predicate);
                }

                if (properties.getIgnoreExceptions() != null) {
                    builder.ignoreExceptions(properties.getIgnoreExceptions());
                }

                if (properties.getRetryExceptions() != null) {
                    builder.retryExceptions(properties.getRetryExceptions());
                }

                if (properties.getResultPredicate() != null) {
                    Predicate<Object> predicate = ClassUtils
                        .instantiatePredicateClass(properties.getResultPredicate());
                    builder.retryOnResult(predicate);
                }

                if(properties.getConsumeResultBeforeRetryAttempt() != null){
                    BiConsumer<Integer, Object> biConsumer = ClassUtils.instantiateBiConsumer(properties.getConsumeResultBeforeRetryAttempt());
                    builder.consumeResultBeforeRetryAttempt(biConsumer);
                }

                if (properties.getIntervalBiFunction() != null) {
                    IntervalBiFunction<Object> intervalBiFunction = ClassUtils
                        .instantiateIntervalBiFunctionClass(properties.getIntervalBiFunction());
                    builder.intervalBiFunction(intervalBiFunction);
                }
                if(properties.getFailAfterMaxAttempts() != null) {
                    builder.failAfterMaxAttempts(properties.getFailAfterMaxAttempts());
                }
            }

            compositeRetryCustomizer.getCustomizer(backend)
                .ifPresent(customizer -> customizer.customize(builder));

            return builder.build();
        }

        /**
         * decide which retry delay policy will be configured based into the configured properties
         *
         * @param properties the backend retry properties
         * @param builder    the retry config builder
         */
        private void configureRetryIntervalFunction(InstanceProperties properties, RetryConfig.Builder<Object> builder) {
            Duration waitDuration = properties.getWaitDuration() != null
                ? properties.getWaitDuration() : Duration.ofMillis(RetryConfig.DEFAULT_WAIT_DURATION);
            double multiplier = properties.getExponentialBackoffMultiplier() != null
                ? properties.getExponentialBackoffMultiplier() : IntervalFunction.DEFAULT_MULTIPLIER;
            double factor = properties.getRandomizedWaitFactor() != null
                ? properties.getRandomizedWaitFactor() : IntervalFunction.DEFAULT_RANDOMIZATION_FACTOR;
            Duration maximum = properties.getExponentialMaxWaitDuration();
            boolean exponential = Boolean.TRUE.equals(properties.getEnableExponentialBackoff());
            boolean randomized = Boolean.TRUE.equals(properties.getEnableRandomizedWait());
            if (exponential && randomized) {
                withIntervalBiFunction(builder, maximum != null
                    ? IntervalFunction.ofExponentialRandomBackoff(waitDuration, multiplier, factor, maximum)
                    : IntervalFunction.ofExponentialRandomBackoff(waitDuration, multiplier, factor));
            } else if (exponential) {
                withIntervalBiFunction(builder, maximum != null
                    ? IntervalFunction.ofExponentialBackoff(waitDuration, multiplier, maximum)
                    : IntervalFunction.ofExponentialBackoff(waitDuration, multiplier));
            } else if (randomized) {
                withIntervalBiFunction(builder, IntervalFunction.ofRandomized(waitDuration, factor));
            } else {
                builder.waitDuration(waitDuration);
            }
        }

        private void withIntervalBiFunction(RetryConfig.Builder<Object> builder, IntervalFunction intervalFunction) {
            builder.intervalBiFunction(IntervalBiFunction.ofIntervalFunction(intervalFunction));
        }

        /**
         * Class storing property values for configuring {@link io.github.resilience4j.retry.Retry}
         * instances.
         */
        public static class InstanceProperties {

            /*
             * wait long value for the next try
             */
            @Nullable
            private Duration waitDuration;

            /*
             * retry intervalBiFunction class to be used to calculate wait based on exception or result
             */
            @Nullable
            private Class<? extends IntervalBiFunction<Object>> intervalBiFunction;

            @Nullable
            private Integer maxAttempts;

            /**
             * retry exception predicate class to be used to evaluate the exception to retry or not
             */
            @Nullable
            private Class<? extends Predicate<Throwable>> retryExceptionPredicate;

            /**
             * retry setResultPredicate predicate class to be used to evaluate the result to retry or not
             */
            @Nullable
            private Class<? extends Predicate<Object>> resultPredicate;

            /**
             * class to be used to perform post actions on the object if it needs to be retried
             */
            @Nullable
            private Class<? extends BiConsumer<Integer, Object>> consumeResultBeforeRetryAttempt;

            /**
             * list of retry exception classes
             */
            @Nullable
            private Class<? extends Throwable>[] retryExceptions;

            /**
             * list of retry ignored exception classes
             */
            @Nullable
            private Class<? extends Throwable>[] ignoreExceptions;

            /**
             * event buffer size for generated retry events
             */
            @Nullable
            private Integer eventConsumerBufferSize;

            /**
             * flag to enable Exponential backoff policy or not for retry policy delay
             */
            @Nullable
            private Boolean enableExponentialBackoff;

            /**
             * exponential backoff multiplier value
             */
            private Double exponentialBackoffMultiplier;

            /**
             * exponential max interval value
             */
            private Duration exponentialMaxWaitDuration;

            /**
             * flag to enable randomized delay  policy or not for retry policy delay
             */
            @Nullable
            private Boolean enableRandomizedWait;

            /**
             * randomized delay factor value
             */
            private Double randomizedWaitFactor;

            /**
             * flag to enable explicit MaxRetriesExceededException to be thrown when max retries are exceeded
             */
            @Nullable
            private Boolean failAfterMaxAttempts;

            @Nullable
            private String baseConfig;

            @Nullable
            public Duration getWaitDuration() {
                return waitDuration;
            }

            public InstanceProperties setWaitDuration(Duration waitDuration) {
                Objects.requireNonNull(waitDuration);
                if (waitDuration.isNegative()) {
                    throw new IllegalArgumentException(
                        "Illegal argument waitDuration: " + waitDuration + " is negative");
                }

                this.waitDuration = waitDuration;
                return this;
            }

            @Nullable
            public Class<? extends IntervalBiFunction<Object>> getIntervalBiFunction() {
                return intervalBiFunction;
            }

            public void setIntervalBiFunction(Class<? extends IntervalBiFunction<Object>> intervalBiFunction) {
                this.intervalBiFunction = intervalBiFunction;
            }

            @Nullable
            public Integer getMaxAttempts() {
                return maxAttempts;
            }

            public InstanceProperties setMaxAttempts(Integer maxAttempts) {
                Objects.requireNonNull(maxAttempts);
                if (maxAttempts < 1) {
                    throw new IllegalArgumentException(
                        "maxAttempts must be greater than or equal to 1.");
                }

                this.maxAttempts = maxAttempts;
                return this;
            }

            @Nullable
            public Class<? extends Predicate<Throwable>> getRetryExceptionPredicate() {
                return retryExceptionPredicate;
            }

            public InstanceProperties setRetryExceptionPredicate(
                Class<? extends Predicate<Throwable>> retryExceptionPredicate) {
                this.retryExceptionPredicate = retryExceptionPredicate;
                return this;
            }

            @Nullable
            public Class<? extends Predicate<Object>> getResultPredicate() {
                return resultPredicate;
            }

            public InstanceProperties setResultPredicate(
                Class<? extends Predicate<Object>> resultPredicate) {
                this.resultPredicate = resultPredicate;
                return this;
            }

            @Nullable
            Class<? extends BiConsumer<Integer, Object>> getConsumeResultBeforeRetryAttempt(){
                return consumeResultBeforeRetryAttempt;
            }

            public InstanceProperties setConsumeResultBeforeRetryAttempt(Class<? extends BiConsumer<Integer, Object>> consumer){
                this.consumeResultBeforeRetryAttempt = consumer;
                return this;
            }

            @Nullable
            public Class<? extends Throwable>[] getRetryExceptions() {
                return retryExceptions;
            }

            public InstanceProperties setRetryExceptions(Class<? extends Throwable>[] retryExceptions) {
                this.retryExceptions = retryExceptions;
                return this;
            }

            @Nullable
            public Class<? extends Throwable>[] getIgnoreExceptions() {
                return ignoreExceptions;
            }

            public InstanceProperties setIgnoreExceptions(
                Class<? extends Throwable>[] ignoreExceptions) {
                this.ignoreExceptions = ignoreExceptions;
                return this;
            }

            public Integer getEventConsumerBufferSize() {
                return eventConsumerBufferSize;
            }

            public InstanceProperties setEventConsumerBufferSize(Integer eventConsumerBufferSize) {
                Objects.requireNonNull(eventConsumerBufferSize);
                if (eventConsumerBufferSize < 1) {
                    throw new IllegalArgumentException(
                        "eventConsumerBufferSize must be greater than or equal to 1.");
                }

                this.eventConsumerBufferSize = eventConsumerBufferSize;
                return this;
            }

            public Boolean getEnableExponentialBackoff() {
                return enableExponentialBackoff;
            }

            public InstanceProperties setEnableExponentialBackoff(Boolean enableExponentialBackoff) {
                this.enableExponentialBackoff = enableExponentialBackoff;
                return this;
            }

            @Nullable
            public Double getExponentialBackoffMultiplier() {
                return exponentialBackoffMultiplier;
            }

            public InstanceProperties setExponentialBackoffMultiplier(Double exponentialBackoffMultiplier) {
                Objects.requireNonNull(exponentialBackoffMultiplier, "exponentialBackoffMultiplier");
                if (!Double.isFinite(exponentialBackoffMultiplier) || exponentialBackoffMultiplier <= 0) {
                    throw new IllegalArgumentException(
                        "Illegal argument exponentialBackoffMultiplier: " + exponentialBackoffMultiplier + " must be finite and greater than 0");
                }
                this.exponentialBackoffMultiplier = exponentialBackoffMultiplier;
                return this;
            }

            @Nullable
            public Duration getExponentialMaxWaitDuration() {
                return exponentialMaxWaitDuration;
            }

            public InstanceProperties setExponentialMaxWaitDuration(Duration exponentialMaxWaitDuration) {
                if (exponentialMaxWaitDuration.isNegative()) {
                    throw new IllegalArgumentException(
                        "Illegal argument exponentialMaxWaitDuration: " + exponentialMaxWaitDuration + " is negative");
                }
                this.exponentialMaxWaitDuration = exponentialMaxWaitDuration;
                return this;
            }

            @Nullable
            public Boolean getEnableRandomizedWait() {
                return enableRandomizedWait;
            }

            public InstanceProperties setEnableRandomizedWait(Boolean enableRandomizedWait) {
                this.enableRandomizedWait = enableRandomizedWait;
                return this;
            }

            @Nullable
            public Double getRandomizedWaitFactor() {
                return randomizedWaitFactor;
            }

            public InstanceProperties setRandomizedWaitFactor(Double randomizedWaitFactor) {
                Objects.requireNonNull(randomizedWaitFactor, "randomizedWaitFactor");
                if (!Double.isFinite(randomizedWaitFactor) || randomizedWaitFactor < 0 || randomizedWaitFactor >= 1) {
                    throw new IllegalArgumentException(
                        "Illegal argument randomizedWaitFactor: " + randomizedWaitFactor + " is not in range [0..1)");
                }
                this.randomizedWaitFactor = randomizedWaitFactor;
                return this;
            }

            @Nullable
            public Boolean getFailAfterMaxAttempts() { return failAfterMaxAttempts; }

            public InstanceProperties setFailAfterMaxAttempts(Boolean failAfterMaxAttempts) {
                this.failAfterMaxAttempts = failAfterMaxAttempts;
                return this;
            }

            /**
             * Gets the shared configuration name. If this is set, the configuration builder will use
             * the shared configuration backend over this one.
             *
             * @return The shared configuration name.
             */
            @Nullable
            public String getBaseConfig() {
                return baseConfig;
            }

            /**
             * Sets the shared configuration name. If this is set, the configuration builder will use
             * the shared configuration backend over this one.
             *
             * @param baseConfig The shared configuration name.
             */
            public InstanceProperties setBaseConfig(String baseConfig) {
                this.baseConfig = baseConfig;
                return this;
            }
        }

    }
    /*
     *   Copyright 2023: Deepak Kumar
     *
     *   Licensed under the Apache License, Version 2.0 (the "License");
     *   you may not use this file except in compliance with the License.
     *   You may obtain a copy of the License at
     *
     *          http://www.apache.org/licenses/LICENSE-2.0
     *
     *   Unless required by applicable law or agreed to in writing, software
     *   distributed under the License is distributed on an "AS IS" BASIS,
     *   WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
     *   See the License for the specific language governing permissions and
     *   limitations under the License.
     */

    package io.github.resilience4j.commons.configuration.retry.configure;

    import io.github.resilience4j.common.retry.configuration.CommonRetryConfigurationProperties;
    import io.github.resilience4j.commons.configuration.exception.ConfigParseException;
    import io.github.resilience4j.commons.configuration.util.ClassParseUtil;
    import io.github.resilience4j.commons.configuration.util.Constants;
    import io.github.resilience4j.commons.configuration.util.StringParseUtil;
    import io.github.resilience4j.core.IntervalBiFunction;
    import org.apache.commons.configuration2.Configuration;

    import java.util.HashMap;
    import java.util.Map;
    import java.util.Set;
    import java.util.function.BiConsumer;
    import java.util.function.Function;
    import java.util.function.Predicate;

    public class CommonsConfigurationRetryConfiguration extends CommonRetryConfigurationProperties {
        private static final String RETRY_CONFIGS_PREFIX = "resilience4j.retry.configs";
        private static final String RETRY_INSTANCES_PREFIX = "resilience4j.retry.instances";
        private static final String WAIT_DURATION = "waitDuration";
        private static final String INTERVAL_BI_FUNCTION = "intervalBiFunction";
        private static final String MAX_ATTEMPTS = "maxAttempts";
        private static final String RETRY_EXCEPTION_PREDICATE = "retryExceptionPredicate";
        private static final String RESULT_PREDICATE = "resultPredicate";
        private static final String CONSUME_RESULT_BEFORE_RETRY_ATTEMPT = "consumeResultBeforeRetryAttempt";
        private static final String RETRY_EXCEPTIONS = "retryExceptions";
        private static final String IGNORE_EXCEPTIONS = "ignoreExceptions";
        private static final String EVENT_CONSUMER_BUFFER_SIZE = "eventConsumerBufferSize";
        private static final String ENABLE_EXPO_BACKOFF = "enableExponentialBackoff";
        private static final String EXPO_BACKOFF_MULTIPLIER = "exponentialBackoffMultiplier";
        private static final String EXPO_MAX_WAIT_DURATION = "exponentialMaxWaitDuration";
        private static final String ENABLE_RANDOMIZED_WAIT = "enableRandomizedWait";
        private static final String RANDOMIZED_WAIT_FACTOR = "randomizedWaitFactor";
        private static final String FAIL_AFTER_MAX_ATTEMPTS = "failAfterMaxAttempts";
        private CommonsConfigurationRetryConfiguration(){
        }

        /**
         * Initializes a retry configuration from a {@link Configuration} configuration
         * @param configuration the configuration to read from
         * @return a {@link CommonsConfigurationRetryConfiguration} object
         * @throws ConfigParseException if the configuration is invalid
         */
        public static CommonsConfigurationRetryConfiguration of(final Configuration configuration) throws ConfigParseException {
            CommonsConfigurationRetryConfiguration obj = new CommonsConfigurationRetryConfiguration();
            try{
                obj.getConfigs().putAll(obj.getProperties(configuration.subset(RETRY_CONFIGS_PREFIX)));
                obj.getInstances().putAll(obj.getProperties(configuration.subset(RETRY_INSTANCES_PREFIX)));
                return obj;
            }catch (Exception ex){
                throw new ConfigParseException("Error creating retry configuration", ex);
            }
        }

        private Map<String, InstanceProperties> getProperties(final Configuration configuration) {
            Set<String> uniqueInstances = StringParseUtil.extractUniquePrefixes(configuration.getKeys(), Constants.PROPERTIES_KEY_DELIMITER);
            Map<String, InstanceProperties> instanceConfigsMap = new HashMap<>();
            uniqueInstances.forEach(instance -> {
                instanceConfigsMap.put(instance, mapConfigurationToInstanceProperties.apply(configuration.subset(instance)));
            });
            return instanceConfigsMap;
        }

        private final Function<Configuration, InstanceProperties> mapConfigurationToInstanceProperties = configuration -> {
            InstanceProperties instanceProperties = new InstanceProperties();
            if(configuration.containsKey(Constants.BASE_CONFIG)){
                instanceProperties.setBaseConfig(configuration.getString(Constants.BASE_CONFIG));
            }
            if(configuration.containsKey(WAIT_DURATION)){
                instanceProperties.setWaitDuration(configuration.getDuration(WAIT_DURATION));
            }
            if(configuration.containsKey(INTERVAL_BI_FUNCTION)){
                instanceProperties.setIntervalBiFunction((Class<? extends IntervalBiFunction<Object>>)
                        ClassParseUtil.convertStringToClassType(configuration.getString(INTERVAL_BI_FUNCTION), IntervalBiFunction.class));
            }
            if(configuration.containsKey(MAX_ATTEMPTS)){
                instanceProperties.setMaxAttempts(configuration.getInt(MAX_ATTEMPTS));
            }
            if(configuration.containsKey(RETRY_EXCEPTION_PREDICATE)){
                instanceProperties.setRetryExceptionPredicate((Class<? extends Predicate<Throwable>>)
                        ClassParseUtil.convertStringToClassType(configuration.getString(RETRY_EXCEPTION_PREDICATE), Predicate.class));
            }
            if(configuration.containsKey(RESULT_PREDICATE)){
                instanceProperties.setResultPredicate((Class<? extends Predicate<Object>>)
                        ClassParseUtil.convertStringToClassType(configuration.getString(RESULT_PREDICATE), Predicate.class));
            }
            if(configuration.containsKey(CONSUME_RESULT_BEFORE_RETRY_ATTEMPT)){
                instanceProperties.setConsumeResultBeforeRetryAttempt((Class<? extends BiConsumer<Integer, Object>>)
                        ClassParseUtil.convertStringToClassType(configuration.getString(CONSUME_RESULT_BEFORE_RETRY_ATTEMPT), BiConsumer.class));
            }
            if(configuration.containsKey(RETRY_EXCEPTIONS)){
                instanceProperties.setRetryExceptions(ClassParseUtil.convertStringListToClassTypeArray(
                        configuration.getList(String.class, RETRY_EXCEPTIONS), Throwable.class));
            }
            if(configuration.containsKey(IGNORE_EXCEPTIONS)){
                instanceProperties.setIgnoreExceptions(ClassParseUtil.convertStringListToClassTypeArray(
                        configuration.getList(String.class, IGNORE_EXCEPTIONS), Throwable.class));
            }
            if(configuration.containsKey(EVENT_CONSUMER_BUFFER_SIZE)){
                instanceProperties.setEventConsumerBufferSize(configuration.getInt(EVENT_CONSUMER_BUFFER_SIZE));
            }
            if(configuration.containsKey(ENABLE_EXPO_BACKOFF)){
                instanceProperties.setEnableExponentialBackoff(configuration.getBoolean(ENABLE_EXPO_BACKOFF));
            }
            if(configuration.containsKey(EXPO_BACKOFF_MULTIPLIER)){
                instanceProperties.setExponentialBackoffMultiplier(configuration.getDouble(EXPO_BACKOFF_MULTIPLIER));
            }
            if(configuration.containsKey(EXPO_MAX_WAIT_DURATION)){
                instanceProperties.setExponentialMaxWaitDuration(configuration.getDuration(EXPO_MAX_WAIT_DURATION));
            }
            if(configuration.containsKey(ENABLE_RANDOMIZED_WAIT)){
                instanceProperties.setEnableRandomizedWait(configuration.getBoolean(ENABLE_RANDOMIZED_WAIT));
            }
            if(configuration.containsKey(RANDOMIZED_WAIT_FACTOR)){
                instanceProperties.setRandomizedWaitFactor(configuration.getDouble(RANDOMIZED_WAIT_FACTOR));
            }
            if(configuration.containsKey(FAIL_AFTER_MAX_ATTEMPTS)){
                instanceProperties.setFailAfterMaxAttempts(configuration.getBoolean(FAIL_AFTER_MAX_ATTEMPTS));
            }
            return instanceProperties;
        };
    }
    ✓ • 1.01s

## Activity

    file changes: Completed · 1 changes
    Update { move_path: None }: C:\Users\Adithya\OneDrive\Desktop\test\resilience4j\resilience4j-retry\src\main\java\io\github\resilience4j\retry\RetryConfig.java
    @@ -29,3 +29,5 @@
     import java.util.Arrays;
    +import java.util.Objects;
     import java.util.Optional;
    +import java.util.concurrent.ThreadLocalRandom;
     import java.util.function.BiConsumer;
    @@ -62,2 +64,5 @@
         private boolean writableStackTraceEnabled = true;
    +    private boolean jitterEnabled = false;
    +    @Nullable
    +    private Duration maxJitterDuration;

    @@ -119,2 +124,17 @@
         /**
    +     * @return whether an independent extra random delay is added to each scheduled retry
    +     */
    +    public boolean isJitterEnabled() {
    +        return jitterEnabled;
    +    }
    +
    +    /**
    +     * @return the inclusive maximum extra delay, or null if it has not been configured
    +     */
    +    @Nullable
    +    public Duration getMaxJitterDuration() {
    +        return maxJitterDuration;
    +    }
    +
    +    /**
          * Use {@link RetryConfig#intervalBiFunction} instead, this method is kept for backwards compatibility
    @@ -124,3 +144,7 @@
         public Function<Integer, Long> getIntervalFunction() {
    -        return intervalFunction;
    +        if (!jitterEnabled || intervalFunction == null) {
    +            return intervalFunction;
    +        }
    +        long maximum = maxJitterDuration.toMillis();
    +        return attempt -> addJitter(intervalFunction.apply(attempt), maximum);
         }
    @@ -135,3 +159,17 @@
         public <T> IntervalBiFunction<T> getIntervalBiFunction() {
    -        return intervalBiFunction;
    +        if (!jitterEnabled) {
    +            return intervalBiFunction;
    +        }
    +        long maximum = maxJitterDuration.toMillis();
    +        return (attempt, either) -> addJitter((Long) intervalBiFunction.apply(attempt, either), maximum);
    +    }
    +
    +    private static long addJitter(long interval, long maximum) {
    +        if (interval < 0) {
    +            return interval;
    +        }
    +        // Avoid overflowing the exclusive bound when the configured maximum is Long.MAX_VALUE.
    +        long extra = maximum == Long.MAX_VALUE ? ThreadLocalRandom.current().nextLong() >>> 1
    +            : ThreadLocalRandom.current().nextLong(maximum + 1);
    +        return interval > Long.MAX_VALUE - extra ? Long.MAX_VALUE : interval + extra;
         }
    @@ -171,2 +209,4 @@
                 ", writableStackTraceEnabled=" + writableStackTraceEnabled +
    +            ", jitterEnabled=" + jitterEnabled +
    +            ", maxJitterDuration=" + maxJitterDuration +
                 ", intervalFunction=" + intervalFunction +
    @@ -186,2 +226,5 @@
             private boolean writableStackTraceEnabled = true;
    +        private boolean jitterEnabled = false;
    +        @Nullable
    +        private Duration maxJitterDuration;

    @@ -217,2 +260,4 @@
                 this.writableStackTraceEnabled = baseConfig.writableStackTraceEnabled;
    +            this.jitterEnabled = baseConfig.jitterEnabled;
    +            this.maxJitterDuration = baseConfig.maxJitterDuration;
                 this.retryExceptions = baseConfig.retryExceptions;
    @@ -246,2 +291,37 @@
             /**
    +         * Adds an independent random delay between zero and {@link #maxJitterDuration(Duration)}
    +         * to every scheduled retry, after the existing interval policy and its cap. Disabled by
    +         * default. This does not delay the initial call or change request execution timeouts.
    +         *
    +         * @param enabled whether additive jitter is enabled
    +         * @return the RetryConfig.Builder
    +         */
    +        public Builder<T> enableJitter(boolean enabled) {
    +            this.jitterEnabled = enabled;
    +            return this;
    +        }
    +
    +        /**
    +         * Sets the inclusive maximum extra jitter. Required when jitter is enabled. Supplying a
    +         * maximum alone does not enable jitter. Durations are converted to whole milliseconds.
    +         *
    +         * @param maximum maximum extra delay, at least one millisecond and representable in milliseconds
    +         * @return the RetryConfig.Builder
    +         */
    +        public Builder<T> maxJitterDuration(Duration maximum) {
    +            Objects.requireNonNull(maximum, "maxJitterDuration");
    +            long millis;
    +            try {
    +                millis = maximum.toMillis();
    +            } catch (ArithmeticException exception) {
    +                throw new IllegalArgumentException("maxJitterDuration must be representable in milliseconds", exception);
    +            }
    +            if (millis < 1) {
    +                throw new IllegalArgumentException("maxJitterDuration must be at least 1 millisecond");
    +            }
    +            this.maxJitterDuration = maximum;
    +            return this;
    +        }
    +
    +        /**
              * Configures a Predicate which evaluates if an result should be retried. The Predicate must
    @@ -383,2 +463,5 @@
             public RetryConfig build() {
    +            if (jitterEnabled && maxJitterDuration == null) {
    +                throw new IllegalArgumentException("maxJitterDuration must be provided when jitter is enabled");
    +            }
                 if (intervalFunction != null && intervalBiFunction != null) {
    @@ -391,2 +474,4 @@
                 config.writableStackTraceEnabled = writableStackTraceEnabled;
    +            config.jitterEnabled = jitterEnabled;
    +            config.maxJitterDuration = maxJitterDuration;
                 config.retryOnExceptionPredicate = retryOnExceptionPredicate;

## Activity

    file changes: Completed · 2 changes
    Update { move_path: None }: C:\Users\Adithya\OneDrive\Desktop\test\resilience4j\resilience4j-commons-configuration\src\main\java\io\github\resilience4j\commons\configuration\retry\configure\CommonsConfigurationRetryConfiguration.java
    @@ -51,2 +51,4 @@
         private static final String FAIL_AFTER_MAX_ATTEMPTS = "failAfterMaxAttempts";
    +    private static final String ENABLE_JITTER = "enableJitter";
    +    private static final String MAX_JITTER_DURATION = "maxJitterDuration";
         private CommonsConfigurationRetryConfiguration(){
    @@ -136,2 +138,8 @@
             }
    +        if (configuration.containsKey(ENABLE_JITTER)) {
    +            instanceProperties.setEnableJitter(configuration.getBoolean(ENABLE_JITTER));
    +        }
    +        if (configuration.containsKey(MAX_JITTER_DURATION)) {
    +            instanceProperties.setMaxJitterDuration(configuration.getDuration(MAX_JITTER_DURATION));
    +        }
             return instanceProperties;
    Update { move_path: None }: C:\Users\Adithya\OneDrive\Desktop\test\resilience4j\resilience4j-framework-common\src\main\java\io\github\resilience4j\common\retry\configuration\CommonRetryConfigurationProperties.java
    @@ -211,2 +211,8 @@
                 }
    +            if (properties.getEnableJitter() != null) {
    +                builder.enableJitter(properties.getEnableJitter());
    +            }
    +            if (properties.getMaxJitterDuration() != null) {
    +                builder.maxJitterDuration(properties.getMaxJitterDuration());
    +            }
             }
    @@ -338,2 +344,8 @@

    +        @Nullable
    +        private Boolean enableJitter;
    +
    +        @Nullable
    +        private Duration maxJitterDuration;
    +
             /**
    @@ -520,2 +532,24 @@
             @Nullable
    +        public Boolean getEnableJitter() {
    +            return enableJitter;
    +        }
    +
    +        public InstanceProperties setEnableJitter(Boolean enableJitter) {
    +            this.enableJitter = enableJitter;
    +            return this;
    +        }
    +
    +        @Nullable
    +        public Duration getMaxJitterDuration() {
    +            return maxJitterDuration;
    +        }
    +
    +        public InstanceProperties setMaxJitterDuration(Duration maxJitterDuration) {
    +            // Reuse core validation, including millisecond precision and overflow checks.
    +            RetryConfig.custom().maxJitterDuration(maxJitterDuration);
    +            this.maxJitterDuration = maxJitterDuration;
    +            return this;
    +        }
    +
    +        @Nullable
             public Boolean getFailAfterMaxAttempts() { return failAfterMaxAttempts; }

## Activity

    $ Get-Content resilience4j-retry/src/test/java/io/github/resilience4j/retry/internal/CompletionStageRetryTest.java | Select-Object -First 210; Get-Content resilience4j-retry/src/test/java/io/github/resilience4j/retry/internal/RetryThreadModeTest.java | Select-Object -First 180; Get-Content resilience4j-retry/src/test/java/io/github/resilience4j/retry/RetryConfigBuilderTest.java | Select-Object -First 55
    /*
     *
     *  Copyright 2026 Robert Winkler
     *
     *  Licensed under the Apache License, Version 2.0 (the "License");
     *  you may not use this file except in compliance with the License.
     *  You may obtain a copy of the License at
     *
     *         http://www.apache.org/licenses/LICENSE-2.0
     *
     *  Unless required by applicable law or agreed to in writing, software
     *  distributed under the License is distributed on an "AS IS" BASIS,
     *  WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
     *  See the License for the specific language governing permissions and
     *  limitations under the License.
     *
     *
     */
    package io.github.resilience4j.retry.internal;

    import io.github.resilience4j.retry.MaxRetriesExceededException;
    import io.github.resilience4j.retry.Retry;
    import io.github.resilience4j.retry.RetryConfig;
    import io.github.resilience4j.test.AsyncHelloWorldService;
    import io.github.resilience4j.test.HelloWorldException;
    import io.vavr.control.Try;
    import org.junit.jupiter.api.BeforeEach;
    import org.junit.jupiter.api.Test;

    import java.util.concurrent.*;
    import java.util.concurrent.atomic.AtomicBoolean;
    import java.util.concurrent.atomic.AtomicInteger;
    import java.util.function.Supplier;

    import static io.github.resilience4j.retry.utils.AsyncUtils.awaitResult;
    import static java.util.concurrent.CompletableFuture.completedFuture;
    import static org.assertj.core.api.Assertions.assertThat;
    import static org.assertj.core.api.Assertions.assertThatThrownBy;
    import static org.mockito.BDDMockito.given;
    import static org.mockito.BDDMockito.then;
    import static org.mockito.Mockito.mock;
    import static org.mockito.Mockito.times;

    class CompletionStageRetryTest {

        private AsyncHelloWorldService helloWorldService;
        private ScheduledExecutorService scheduler = Executors.newSingleThreadScheduledExecutor();

        @BeforeEach
        void setUp() {
            helloWorldService = mock(AsyncHelloWorldService.class);
        }

        @Test
        void shouldNotRetry() {
            given(helloWorldService.returnHelloWorld())
                .willReturn(completedFuture("Hello world"));
            Retry retryContext = Retry.ofDefaults("id");
            Supplier<CompletionStage<String>> supplier = Retry.decorateCompletionStage(
                retryContext,
                scheduler,
                () -> helloWorldService.returnHelloWorld());

            String result = awaitResult(supplier);

            then(helloWorldService).should().returnHelloWorld();
            assertThat(result).isEqualTo("Hello world");
        }

        @Test
        void shouldNotRetryWhenReturnVoid() {
            given(helloWorldService.sayHelloWorld())
                .willReturn(completedFuture(null));
            Retry retryContext = Retry.ofDefaults("id");

            Supplier<CompletionStage<Void>> supplier = Retry.decorateCompletionStage(
                retryContext,
                scheduler,
                () -> helloWorldService.sayHelloWorld());
            awaitResult(supplier);

            then(helloWorldService).should().sayHelloWorld();
        }

        @Test
        void shouldNotRetryWithThatResult() {
            given(helloWorldService.returnHelloWorld())
                .willReturn(completedFuture("Hello world"));
            final RetryConfig retryConfig = RetryConfig.<String>custom()
                .retryOnResult(s -> s.contains("NoRetry"))
                .maxAttempts(1)
                .build();
            Retry retryContext = Retry.of("id", retryConfig);

            Supplier<CompletionStage<String>> supplier = Retry.decorateCompletionStage(
                retryContext,
                scheduler,
                () -> helloWorldService.returnHelloWorld());
            String result = awaitResult(supplier);

            then(helloWorldService).should().returnHelloWorld();
            assertThat(result).isEqualTo("Hello world");
        }

        @Test
        void shouldRetryInCaseOResultRetryMatchAtSyncStage() {
            shouldCompleteFutureAfterAttemptsInCaseOfRetyOnResultAtAsyncStage(1, "Hello world");
        }

        @Test
        void shouldRetryTowAttemptsInCaseOResultRetryMatchAtSyncStage() {
            shouldCompleteFutureAfterAttemptsInCaseOfRetyOnResultAtAsyncStage(2, "Hello world");
        }

        @Test
        void shouldRethrowExceptionInCaseOfExceptionAtSyncStage() {
            given(helloWorldService.returnHelloWorld())
                .willThrow(new IllegalArgumentException("BAM!"));
            Retry retry = Retry.ofDefaults("id");

            assertThatThrownBy(() -> retry.executeCompletionStage(
                scheduler,
                () -> helloWorldService.returnHelloWorld()))
                .isInstanceOf(IllegalArgumentException.class);
        }

        @Test
        void shouldRetryInCaseOfAnExceptionAtAsyncStage() {
            CompletableFuture<String> failedFuture = new CompletableFuture<>();
            failedFuture.completeExceptionally(new HelloWorldException());
            given(helloWorldService.returnHelloWorld())
                .willReturn(failedFuture)
                .willReturn(completedFuture("Hello world"));
            Retry retryContext = Retry.ofDefaults("id");

            Supplier<CompletionStage<String>> supplier = Retry.decorateCompletionStage(
                retryContext,
                scheduler,
                () -> helloWorldService.returnHelloWorld());
            String result = awaitResult(supplier.get());

            then(helloWorldService).should(times(2)).returnHelloWorld();
            assertThat(result).isEqualTo("Hello world");
        }

        @Test
        void shouldThrowOnceMaxAttemptsReachedIfConfigured() {
            given(helloWorldService.returnHelloWorld())
                .willReturn(CompletableFuture.completedFuture("invalid response"));
            RetryConfig retryConfig = RetryConfig.<String>custom()
                .retryOnResult(s -> s.equals("invalid response"))
                .maxAttempts(3)
                .failAfterMaxAttempts(true)
                .build();

            Retry retry = Retry.of("retry", retryConfig);
            Supplier<CompletionStage<String>> supplier = Retry.decorateCompletionStage(
                retry,
                scheduler,
                helloWorldService::returnHelloWorld
            );

            assertThat(supplier.get())
                .failsWithin(5, TimeUnit.SECONDS)
                .withThrowableOfType(ExecutionException.class)
                .havingCause()
                .isInstanceOf(MaxRetriesExceededException.class)
                .withMessage("Retry 'retry' has exhausted all attempts (3)");
            then(helloWorldService).should(times(3)).returnHelloWorld();
        }

        @Test
        void shouldStopRetryingAndEmitProperEventsIfIntervalFunctionReturnsLessThanZero() {
            given(helloWorldService.returnHelloWorld())
                    .willReturn(CompletableFuture.failedFuture(new HelloWorldException("Exceptional!")));

            AtomicInteger numberOfTimesIntervalFunctionCalled = new AtomicInteger(0);
            RetryConfig retryConfig = RetryConfig.<String>custom()
                    .intervalFunction((ignored) -> {
                        int numTimesCalled = numberOfTimesIntervalFunctionCalled.incrementAndGet();
                        return numTimesCalled > 1 ? -1L : 0L;
                    })
                    .maxAttempts(3)
                    .build();

            AtomicInteger numberOfRetryEvents = new AtomicInteger();
            AtomicBoolean onErrorEventOccurred = new AtomicBoolean(false);

            Retry retry = Retry.of("retry", retryConfig);
            retry.getEventPublisher().onRetry((ignored) -> numberOfRetryEvents.getAndIncrement());
            retry.getEventPublisher().onError((ignored) -> onErrorEventOccurred.set(true));

            Supplier<CompletionStage<String>> supplier = Retry.decorateCompletionStage(
                    retry,
                    scheduler,
                    helloWorldService::returnHelloWorld
            );

            assertThat(supplier.get())
                    .failsWithin(5, TimeUnit.SECONDS)
                    .withThrowableOfType(ExecutionException.class)
                    .havingCause()
                    .isInstanceOf(HelloWorldException.class)
                    .withMessage("Exceptional!");
            assertThat(numberOfRetryEvents).hasValue(1);
            assertThat(onErrorEventOccurred).isTrue();
            then(helloWorldService).should(times(2)).returnHelloWorld();
        }

        @Test
    /*
     *
     * Copyright 2026
     *
     * Licensed under the Apache License, Version 2.0 (the "License"); you may not use this file except
     * in compliance with the License. You may obtain a copy of the License at
     *
     * http://www.apache.org/licenses/LICENSE-2.0
     *
     * Unless required by applicable law or agreed to in writing, software distributed under the License
     * is distributed on an "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express
     * or implied. See the License for the specific language governing permissions and limitations under
     * the License.
     *
     *
     */
    package io.github.resilience4j.retry.internal;

    import io.github.resilience4j.core.ExecutorServiceFactory;
    import io.github.resilience4j.core.ThreadModeExtension;
    import io.github.resilience4j.core.ThreadType;
    import io.github.resilience4j.retry.Retry;
    import io.github.resilience4j.retry.RetryConfig;
    import org.junit.jupiter.api.AfterEach;
    import org.junit.jupiter.api.TestTemplate;
    import org.junit.jupiter.api.extension.ExtendWith;

    import java.time.Duration;
    import java.util.concurrent.CompletableFuture;
    import java.util.concurrent.CompletionStage;
    import java.util.concurrent.CountDownLatch;
    import java.util.concurrent.ExecutorService;
    import java.util.concurrent.Executors;
    import java.util.concurrent.ScheduledExecutorService;
    import java.util.concurrent.TimeUnit;
    import java.util.concurrent.atomic.AtomicBoolean;
    import java.util.concurrent.atomic.AtomicInteger;
    import java.util.function.Supplier;

    import static org.assertj.core.api.Assertions.assertThat;

    /**
     * Tests that verify Retry correctly uses both platform and virtual threads
     * based on the system property {@code resilience4j.thread.type} configuration.
     *
     * @author kanghyun.yang
     * @since 3.0.0
     */
    @ExtendWith(ThreadModeExtension.class)
    class RetryThreadModeTest {

        private static final Duration WAIT_DURATION = Duration.ofMillis(50);
        private ScheduledExecutorService scheduler;

        @AfterEach
        void tearDown() {
            // Clean up scheduler
            if (scheduler != null) {
                scheduler.shutdownNow();
            }
        }

        @TestTemplate
        void shouldUseCorrectThreadTypeForAsyncRetry(ThreadType threadType) throws Exception {
            boolean isVirtual = threadType == ThreadType.VIRTUAL;

            // Create scheduler via ExecutorServiceFactory which should use the configured thread type
            scheduler = ExecutorServiceFactory.newSingleThreadScheduledExecutor("retry-" + threadType + "-test");

            // Create Retry with configuration to retry 3 times
            RetryConfig config = RetryConfig.<String>custom()
                .maxAttempts(3)
                .waitDuration(WAIT_DURATION)
                .build();
            Retry retry = Retry.of(threadType + "Test", config);

            // Track retry attempts and thread types
            AtomicInteger attempts = new AtomicInteger(0);
            AtomicBoolean allCorrectThreadType = new AtomicBoolean(true);

            // Create a supplier that will fail twice then succeed, tracking thread types
            // Use appropriate executor based on thread mode
            ExecutorService taskExecutor = isVirtual ?
                Executors.newVirtualThreadPerTaskExecutor() :
                Executors.newSingleThreadExecutor();

            try {
                Supplier<CompletionStage<String>> supplier = () -> {
                    // Submit the actual work to appropriate thread type
                    return CompletableFuture.supplyAsync(() -> {
                        int currentAttempt = attempts.incrementAndGet();

                        // Track if we're running on the expected thread type
                        boolean expectedThreadType = isVirtual ?
                            Thread.currentThread().isVirtual() :
                            !Thread.currentThread().isVirtual();
                        if (!expectedThreadType) {
                            allCorrectThreadType.set(false);
                        }

                        // Return success or throw exception based on attempt count
                        if (currentAttempt < 3) {
                            // First two attempts fail
                            throw new RuntimeException("Retry attempt: " + currentAttempt);
                        } else {
                            // Third attempt succeeds
                            return "Success on attempt: " + currentAttempt;
                        }
                    }, taskExecutor);
                };

                // Decorate the supplier with Retry
                Supplier<CompletionStage<String>> decoratedSupplier = Retry.decorateCompletionStage(
                    retry, scheduler, supplier);

                // Execute and get result
                CompletionStage<String> stage = decoratedSupplier.get();
                String result = stage.toCompletableFuture().get(5, TimeUnit.SECONDS);

                // Verify we retried the correct number of times
                assertThat(attempts.get()).isEqualTo(3);

                // Verify the result is correct
                assertThat(result).isEqualTo("Success on attempt: 3");

                // Verify all executions used the expected thread type
                assertThat(allCorrectThreadType.get())
                    .as("All retry attempts should run on " + threadType + " threads")
                    .isTrue();

                // Verify the scheduler is using the expected thread type
                CompletableFuture<Boolean> threadTypeFuture = new CompletableFuture<>();
                scheduler.execute(() -> {
                    boolean isExpectedType = isVirtual ?
                        Thread.currentThread().isVirtual() :
                        !Thread.currentThread().isVirtual();
                    threadTypeFuture.complete(isExpectedType);
                });

                Boolean usedExpectedThreadType = threadTypeFuture.get(1, TimeUnit.SECONDS);
                assertThat(usedExpectedThreadType)
                    .as("Retry's scheduler should use " + threadType + " threads")
                    .isTrue();
            } finally {
                taskExecutor.shutdownNow();
            }
        }

        @TestTemplate
        void shouldHandleHighConcurrencyInBothThreadModes(ThreadType threadType) throws Exception {
            boolean isVirtual = threadType == ThreadType.VIRTUAL;

            // Create scheduler via ExecutorServiceFactory which should use the configured thread type
            scheduler = ExecutorServiceFactory.newSingleThreadScheduledExecutor("retry-" + threadType + "-concurrency-test");

            // Create Retry with configuration for high concurrency testing
            RetryConfig config = RetryConfig.<String>custom()
                .maxAttempts(3)
                .waitDuration(WAIT_DURATION)
                .build();
            Retry retry = Retry.of(threadType + "ConcurrencyTest", config);

            // Number of concurrent operations to test
            final int CONCURRENT_TASKS = 100;

            // Track completion of all tasks
            CountDownLatch completionLatch = new CountDownLatch(CONCURRENT_TASKS);
            AtomicInteger successCounter = new AtomicInteger(0);
            AtomicInteger failureCounter = new AtomicInteger(0);

            // Create and execute concurrent tasks using appropriate executor
            try (ExecutorService executor = isVirtual ?
                Executors.newVirtualThreadPerTaskExecutor() :
                Executors.newFixedThreadPool(10)) {
                for (int i = 0; i < CONCURRENT_TASKS; i++) {
                    final int taskId = i;

                    executor.submit(() -> {
                        try {
                            // Each task retries up to 3 times with different outcomes based on taskId
    /*
     *
     *  Copyright 2026 Robert Winkler
     *
     *  Licensed under the Apache License, Version 2.0 (the "License");
     *  you may not use this file except in compliance with the License.
     *  You may obtain a copy of the License at
     *
     *         http://www.apache.org/licenses/LICENSE-2.0
     *
     *  Unless required by applicable law or agreed to in writing, software
     *  distributed under the License is distributed on an "AS IS" BASIS,
     *  WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
     *  See the License for the specific language governing permissions and
     *  limitations under the License.
     *
     *
     */
    package io.github.resilience4j.retry;

    import io.github.resilience4j.core.IntervalBiFunction;
    import io.github.resilience4j.core.IntervalFunction;
    import org.junit.jupiter.api.Test;

    import java.time.Duration;
    import java.util.function.BiConsumer;
    import java.util.function.Predicate;

    import static org.assertj.core.api.Assertions.assertThat;
    import static org.assertj.core.api.Assertions.assertThatThrownBy;
    import static org.assertj.core.api.BDDAssertions.then;

    class RetryConfigBuilderTest {

        private static final Predicate<Throwable> TEST_PREDICATE = e -> "test".equals(e.getMessage());

        @Test
        void zeroMaxAttemptsShouldFail() {
            assertThatThrownBy(() -> RetryConfig.custom().maxAttempts(0).build())
                .isInstanceOf(IllegalArgumentException.class);
        }

        @Test
        void zeroWaitInterval() {
            final RetryConfig config = RetryConfig.custom().waitDuration(Duration.ofMillis(0)).build();
            assertThat(config.getIntervalBiFunction().apply(1, null)).isZero();
        }

        @Test
        void waitIntervalUnderTenMillisShouldSucceed() {
            RetryConfig config = RetryConfig.custom().waitDuration(Duration.ofMillis(5)).build();
            assertThat(config.getIntervalBiFunction().apply(1, null)).isEqualTo(5L);
        }

        @Test
    ✓ • 891ms

## Activity

    $ Get-Content README.adoc | Select-Object -Skip 415 -First 65; Get-Content resilience4j-spring-boot3/src/test/java/io/github/resilience4j/springboot3/retry/RetryAutoConfigurationTest.java | Select-Object -First 115; Get-Content resilience4j-commons-configuration/src/test/java/io/github/resilience4j/commons/configuration/retry/configure/CommonsConfigurationRetryConfigurationTest.java | Select-Object -First 52; Get-ChildItem Env:JAVA_HOME -ErrorAction SilentlyContinue; Get-Command java -ErrorAction SilentlyContinue; Get-ChildItem C:/Users/Adithya/.gradle -ErrorAction SilentlyContinue | Select-Object Name

    If the property (or system property) is omitted the library falls back to regular *platform* threads.

    == Usage examples

    [[circuitbreaker-retry-fallback]]
    === CircuitBreaker, Retry and Fallback

    The following example shows how to decorate a lambda expression (Supplier) with a CircuitBreaker and how to retry the call at most 3 times when an exception occurs.
    You can configure the wait interval between retries and also configure a custom backoff algorithm.

    The example uses Vavr's Try Monad to recover from an exception and invoke another lambda expression as a fallback, when even all retries have failed.

    [source,java]
    ----
    // Simulates a Backend Service
    public interface BackendService {
        String doSomething();
    }

    // Create a CircuitBreaker (use default configuration)
    CircuitBreaker circuitBreaker = CircuitBreaker.ofDefaults("backendName");
    // Create a Retry with at most 3 attempts (1 initial call + 2 retries) and a fixed wait interval of 500ms before each retry
    Retry retry = Retry.ofDefaults("backendName");

    // Decorate your call to BackendService.doSomething() with a CircuitBreaker
    Supplier<String> decoratedSupplier = CircuitBreaker
        .decorateSupplier(circuitBreaker, backendService::doSomething);

    // Decorate your call with automatic retry
    decoratedSupplier = Retry
        .decorateSupplier(retry, decoratedSupplier);

    // Use of Vavr's Try to
    // execute the decorated supplier and recover from any exception
    String result = Try.ofSupplier(decoratedSupplier)
        .recover(throwable -> "Hello from Recovery").get();

    // When you don't want to decorate your lambda expression,
    // but just execute it and protect the call by a CircuitBreaker.
    String result = circuitBreaker.executeSupplier(backendService::doSomething);
    ----

    ==== CircuitBreaker and RxJava2

    The following example shows how to decorate an Observable by using the custom RxJava operator.

    [source,java]
    ----
    CircuitBreaker circuitBreaker = CircuitBreaker.ofDefaults("testName");
    Observable.fromCallable(backendService::doSomething)
        .compose(CircuitBreakerOperator.of(circuitBreaker))
    ----

    NOTE: Resilience4j also provides RxJava operators for `+RateLimiter+`, `+Bulkhead+`, `+TimeLimiter+` and `+Retry+`.
    Find out more in our *https://resilience4j.readme.io/docs/getting-started-2[User Guide]*.

    ==== CircuitBreaker and Spring Reactor

    The following example shows how to decorate a Mono by using the custom Reactor operator.

    [source,java]
    ----
    CircuitBreaker circuitBreaker = CircuitBreaker.ofDefaults("testName");
    Mono.fromCallable(backendService::doSomething)
    /*
     * Copyright 2026 Mahmoud Romeh
     *
     * Licensed under the Apache License, Version 2.0 (the "License");
     * you may not use this file except in compliance with the License.
     * You may obtain a copy of the License at
     *
     *        http://www.apache.org/licenses/LICENSE-2.0
     *
     * Unless required by applicable law or agreed to in writing, software
     * distributed under the License is distributed on an "AS IS" BASIS,
     * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
     * See the License for the specific language governing permissions and
     * limitations under the License.
     */
    package io.github.resilience4j.springboot3.retry;

    import com.github.tomakehurst.wiremock.client.WireMock;
    import com.github.tomakehurst.wiremock.junit5.WireMockExtension;
    import io.github.resilience4j.common.retry.monitoring.endpoint.RetryEndpointResponse;
    import io.github.resilience4j.common.retry.monitoring.endpoint.RetryEventsEndpointResponse;
    import io.github.resilience4j.retry.Retry;
    import io.github.resilience4j.retry.RetryRegistry;
    import io.github.resilience4j.spring6.retry.configure.RetryAspect;
    import io.github.resilience4j.springboot3.circuitbreaker.IgnoredException;
    import io.github.resilience4j.springboot3.retry.autoconfigure.RetryProperties;
    import io.github.resilience4j.springboot3.service.test.TestApplication;
    import io.github.resilience4j.springboot3.service.test.retry.ReactiveRetryDummyService;
    import io.github.resilience4j.springboot3.service.test.retry.RetryDummyFeignClient;
    import io.github.resilience4j.springboot3.service.test.retry.RetryDummyService;
    import org.junit.jupiter.api.Test;
    import org.junit.jupiter.api.extension.RegisterExtension;
    import org.springframework.beans.factory.annotation.Autowired;
    import org.springframework.boot.test.context.SpringBootTest;
    import org.springframework.boot.test.web.client.TestRestTemplate;
    import org.springframework.http.ResponseEntity;

    import java.io.IOException;
    import java.util.HashSet;

    import static com.github.tomakehurst.wiremock.core.WireMockConfiguration.wireMockConfig;
    import static org.assertj.core.api.Assertions.assertThat;

    @SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT,
        classes = TestApplication.class)
    class RetryAutoConfigurationTest {

        @RegisterExtension
        static WireMockExtension wireMockServer = WireMockExtension.newInstance()
                .options(wireMockConfig().port(8090))
                .build();
        @Autowired
        RetryRegistry retryRegistry;
        @Autowired
        RetryProperties retryProperties;
        @Autowired
        RetryAspect retryAspect;
        @Autowired
        RetryDummyService retryDummyService;
        @Autowired
        private TestRestTemplate restTemplate;
        @Autowired
        private RetryDummyFeignClient retryDummyFeignClient;

        /**
         * This test verifies that the combination of @FeignClient and @Retry annotation works as same
         * as @Retry alone works with any normal service class
         */
        @Test
        void testFeignClient() {

            wireMockServer.stubFor(WireMock
                .get(WireMock.urlEqualTo("/retry/"))
                .willReturn(WireMock.aResponse().withStatus(200).withBody("This is successful call"))
            );
            wireMockServer.stubFor(WireMock.get(WireMock.urlMatching("^.*\\/retry\\/error.*$"))
                .willReturn(WireMock.aResponse().withStatus(400).withBody("This is error")));

            assertThat(retryRegistry).isNotNull();
            assertThat(retryProperties).isNotNull();

            RetryEventsEndpointResponse retryEventListBefore = retryEvents("/actuator/retryevents");
            RetryEventsEndpointResponse retryEventsEndpointFeignListBefore = retryEvents(
                "/actuator/retryevents/" + RetryDummyFeignClient.RETRY_DUMMY_FEIGN_CLIENT_NAME);

            try {
                retryDummyFeignClient.doSomething("error");
            } catch (Exception ex) {
                // Do nothing. The IOException is recorded by the retry as it is one of failure exceptions
            }
            // The invocation is recorded by the CircuitBreaker as a success.
            retryDummyFeignClient.doSomething("");

            Retry retry = retryRegistry.retry(RetryDummyFeignClient.RETRY_DUMMY_FEIGN_CLIENT_NAME);
            assertThat(retry).isNotNull();

            // expect retry is configured as defined in application.yml
            assertThat(retry.getRetryConfig().getMaxAttempts()).isEqualTo(4);
            assertThat(retry.getName()).isEqualTo(RetryDummyFeignClient.RETRY_DUMMY_FEIGN_CLIENT_NAME);
            assertThat(retry.getRetryConfig().getExceptionPredicate().test(new IOException())).isTrue();

            assertThat(retry.getMetrics().getNumberOfFailedCallsWithoutRetryAttempt()).isZero();
            assertThat(retry.getMetrics().getNumberOfFailedCallsWithRetryAttempt()).isEqualTo(1);
            assertThat(retry.getMetrics().getNumberOfSuccessfulCallsWithoutRetryAttempt()).isEqualTo(1);
            assertThat(retry.getMetrics().getNumberOfSuccessfulCallsWithRetryAttempt()).isZero();

            // expect retry actuator endpoint contains both retries
            ResponseEntity<RetryEndpointResponse> retriesList = restTemplate
                .getForEntity("/actuator/retries", RetryEndpointResponse.class);
            assertThat(new HashSet<>(retriesList.getBody().getRetries()))
                .contains(RetryDummyService.RETRY_BACKEND_A, RetryDummyService.RETRY_BACKEND_B,
                    ReactiveRetryDummyService.BACKEND_C, RetryDummyFeignClient.RETRY_DUMMY_FEIGN_CLIENT_NAME);

            // expect retry-event actuator endpoint recorded both events
            RetryEventsEndpointResponse retryEventList = retryEvents("/actuator/retryevents");
    /*
     *   Copyright 2026: Deepak Kumar
     *
     *   Licensed under the Apache License, Version 2.0 (the "License");
     *   you may not use this file except in compliance with the License.
     *   You may obtain a copy of the License at
     *
     *          http://www.apache.org/licenses/LICENSE-2.0
     *
     *   Unless required by applicable law or agreed to in writing, software
     *   distributed under the License is distributed on an "AS IS" BASIS,
     *   WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
     *   See the License for the specific language governing permissions and
     *   limitations under the License.
     */

    package io.github.resilience4j.commons.configuration.retry.configure;

    import io.github.resilience4j.common.retry.configuration.CommonRetryConfigurationProperties;
    import io.github.resilience4j.commons.configuration.dummy.DummyIgnoredException;
    import io.github.resilience4j.commons.configuration.dummy.DummyPredicateObject;
    import io.github.resilience4j.commons.configuration.dummy.DummyPredicateThrowable;
    import io.github.resilience4j.commons.configuration.util.CommonsConfigurationUtil;
    import io.github.resilience4j.commons.configuration.util.TestConstants;
    import org.apache.commons.configuration2.Configuration;
    import org.apache.commons.configuration2.PropertiesConfiguration;
    import org.apache.commons.configuration2.YAMLConfiguration;
    import org.junit.jupiter.api.Test;

    import java.io.IOException;
    import java.time.Duration;
    import java.util.Map;
    import java.util.concurrent.TimeoutException;

    import static org.assertj.core.api.Assertions.assertThat;

    class CommonsConfigurationRetryConfigurationTest {

        @Test
        void fromPropertiesFile() throws Exception {
            Configuration config = CommonsConfigurationUtil.getConfiguration(PropertiesConfiguration.class, TestConstants.RESILIENCE_CONFIG_PROPERTIES_FILE_NAME);

            CommonsConfigurationRetryConfiguration retryConfiguration = CommonsConfigurationRetryConfiguration.of(config);

            assertConfigs(retryConfiguration.getConfigs());
            assertInstances(retryConfiguration.getInstances());
        }

        @Test
        void fromYamlFile() throws Exception {
            Configuration config = CommonsConfigurationUtil.getConfiguration(YAMLConfiguration.class, TestConstants.RESILIENCE_CONFIG_YAML_FILE_NAME);


    Name
    ----
    .tmp
    caches
    daemon
    kotlin-profile
    native
    notifications
    workers
    wrapper

    ✓ • 2.68s

## Activity

    $ rg --files -g '*java*' -g '*jdk*' -g AGENTS.md -g '!**/src/**'; Get-ChildItem 'C:/Users/Adithya/.jdks','C:/Users/Adithya/.gradle/jdks','C:/Program Files/Java','C:/Program Files/Eclipse Adoptium','C:/Program Files/Microsoft' -ErrorAction SilentlyContinue | Select-Object FullName; Get-Content resilience4j-retry/build.gradle; Get-ChildItem 'C:/Users/Adithya/.gradle/caches/modules-2/files-2.1' -ErrorAction SilentlyContinue | Select-Object -First 6 Name; Get-Content resilience4j-core/src/main/java/io/github/resilience4j/core/ExecutorServiceFactory.java | Select-Object -First 60

    FullName
    --------
    C:\Users\Adithya\.jdks\jdk-21.0.13.1+2
    C:\Program Files\Microsoft\OneDrive
    dependencies {
        api(project(":resilience4j-core"))

        testImplementation(libs.vavr)
        testImplementation(project(":resilience4j-test"))
        testImplementation(libs.rxjava2)
        testImplementation(testFixtures(project(":resilience4j-core")))
    }
    ext.moduleName = "io.github.resilience4j.retry"






    /*
     * Copyright 2025
     *
     * Licensed under the Apache License, Version 2.0 (the "License");
     * you may not use this file except in compliance with the License.
     * You may obtain a copy of the License at
     *
     *        http://www.apache.org/licenses/LICENSE-2.0
     *
     * Unless required by applicable law or agreed to in writing, software
     * distributed under the License is distributed on an "AS IS" BASIS,
     * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
     * See the License for the specific language governing permissions and
     * limitations under the License.
     */
    package io.github.resilience4j.core;

    import java.time.Duration;
    import java.util.concurrent.Executors;
    import java.util.concurrent.ScheduledExecutorService;
    import java.util.concurrent.ThreadFactory;
    import java.util.concurrent.atomic.AtomicInteger;

    /**
     * Central factory responsible for creating {@link ScheduledExecutorService} and other
     * {@link java.util.concurrent.ExecutorService} instances used internally by Resilience4j.
     * <p>
     * The factory supports choosing between a classic platform thread based executor and
     * a JDK <strong>Virtual Thread</strong> based executor (Project Loom, JDK 21+).
     * <p>
     * Selection rule:
     * <ol>
     *     <li>If the JVM system property {@code resilience4j.thread.type} is set to
     *     {@code \"virtual\"} or {@code \"platform\"} that value wins.</li>
     *     <li>Otherwise, the factory falls back to the value of the environment variable
     *     {@code RESILIENCE4J_THREAD_TYPE}.</li>
     *     <li>If still not specified, the default is {@code platform}.</li>
     * </ol>
     * <p>
     * Spring Boot 3 integration modules can configure the thread type via the
     * {@code resilience4j.thread.type} property in {@code application.yml}.
     *
     * @author kanghyun.yang
     * @since 3.0.0
     */
    public final class ExecutorServiceFactory {

        private static final String SYS_PROP_KEY     = "resilience4j.thread.type";
        private static final String ENV_VAR_KEY      = "RESILIENCE4J_THREAD_TYPE";

        private static final AtomicInteger POOL_ID   = new AtomicInteger();

        private ExecutorServiceFactory() { }

        /**
         * Returns the configured thread type.
         *
         * @return the thread type based on system property, environment variable, or default
         */
        public static ThreadType getThreadType() {

    ✓ • 968ms

## Activity

    $ Get-Content resilience4j-retry/src/main/java/io/github/resilience4j/retry/event/RetryOnRetryEvent.java; Get-Content resilience4j-retry/src/test/java/io/github/resilience4j/retry/internal/SupplierRetryTest.java | Select-Object -First 85; Get-Content resilience4j-spring-boot3/src/test/java/io/github/resilience4j/springboot3/retry/autoconfigure/RetryAutoConfigurationCustomizerTest.java | Select-Object -First 100; Get-Content resilience4j-spring-boot3/src/test/java/io/github/resilience4j/springboot3/retry/RetryAutoConfigurationTest.java | Select-Object -Skip 40 -First 35
    package io.github.resilience4j.retry.event;

    import io.github.resilience4j.core.lang.Nullable;

    import java.time.Duration;

    /**
     * A RetryEvent which informs that a call failed, and is to be retried.
     */
    public class RetryOnRetryEvent extends AbstractRetryEvent {

        private final Duration waitInterval;

        public RetryOnRetryEvent(String name, int numberOfAttempts, @Nullable Throwable lastThrowable,
            long waitInterval) {
            super(name, numberOfAttempts, lastThrowable);
            this.waitInterval = Duration.ofMillis(waitInterval);
        }

        @Override
        public Type getEventType() {
            return Type.RETRY;
        }

        /**
         * Returns the interval used to wait before next retry.
         *
         * @return the wait interval
         */
        public Duration getWaitInterval() {
            return waitInterval;
        }

        @Override
        public String toString() {
            return String.format(
                "%s: Retry '%s', waiting %s until attempt '%d'. Last attempt failed with exception '%s'.",
                getCreationTime(),
                getName(),
                getWaitInterval(),
                getNumberOfRetryAttempts(),
                getLastThrowable());
        }
    }
    /*
     *
     *  Copyright 2026 Robert Winkler
     *
     *  Licensed under the Apache License, Version 2.0 (the "License");
     *  you may not use this file except in compliance with the License.
     *  You may obtain a copy of the License at
     *
     *         http://www.apache.org/licenses/LICENSE-2.0
     *
     *  Unless required by applicable law or agreed to in writing, software
     *  distributed under the License is distributed on an "AS IS" BASIS,
     *  WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
     *  See the License for the specific language governing permissions and
     *  limitations under the License.
     *
     *
     */
    package io.github.resilience4j.retry.internal;

    import io.github.resilience4j.core.IntervalBiFunction;
    import io.github.resilience4j.core.IntervalFunction;
    import io.github.resilience4j.core.functions.CheckedConsumer;
    import io.github.resilience4j.core.functions.CheckedSupplier;
    import io.github.resilience4j.retry.MaxRetriesExceededException;
    import io.github.resilience4j.retry.Retry;
    import io.github.resilience4j.retry.RetryConfig;
    import io.github.resilience4j.test.AsyncHelloWorldService;
    import io.github.resilience4j.test.HelloWorldException;
    import io.github.resilience4j.test.HelloWorldService;
    import io.vavr.API;
    import io.vavr.Predicates;
    import io.vavr.control.Try;
    import org.junit.jupiter.api.BeforeEach;
    import org.junit.jupiter.api.Test;

    import java.util.concurrent.Callable;
    import java.util.concurrent.CompletionStage;
    import java.util.concurrent.Executors;
    import java.util.concurrent.ScheduledExecutorService;
    import java.util.concurrent.CancellationException;
    import java.util.concurrent.atomic.AtomicInteger;
    import java.util.function.BiConsumer;
    import java.util.function.Function;
    import java.util.function.Predicate;
    import java.util.function.Supplier;

    import static io.github.resilience4j.retry.utils.AsyncUtils.awaitResult;
    import static io.vavr.API.$;
    import static java.util.concurrent.CompletableFuture.completedFuture;
    import static org.assertj.core.api.Assertions.assertThat;
    import static org.assertj.core.api.Assertions.assertThatThrownBy;
    import static org.mockito.BDDMockito.given;
    import static org.mockito.BDDMockito.then;
    import static org.mockito.Mockito.mock;
    import static org.mockito.Mockito.times;

    class SupplierRetryTest {

        private ScheduledExecutorService scheduler = Executors.newSingleThreadScheduledExecutor();
        private HelloWorldService helloWorldService;
        private AsyncHelloWorldService helloWorldServiceAsync;
        private long sleptTime = 0L;

        @BeforeEach
        void setUp() {
            helloWorldService = mock(HelloWorldService.class);
            helloWorldServiceAsync = mock(AsyncHelloWorldService.class);
            RetryImpl.sleepFunction = sleep -> sleptTime += sleep;
        }

        @Test
        void shouldNotRetry() {
            given(helloWorldService.returnHelloWorld()).willReturn("Hello world");
            Retry retry = Retry.ofDefaults("id");
            Supplier<String> supplier = Retry
                .decorateSupplier(retry, helloWorldService::returnHelloWorld);

            String result = supplier.get();

            then(helloWorldService).should().returnHelloWorld();
            assertThat(result).isEqualTo("Hello world");
            assertThat(sleptTime).isZero();
        }

    package io.github.resilience4j.springboot3.retry.autoconfigure;

    import io.github.resilience4j.common.retry.configuration.RetryConfigCustomizer;
    import io.github.resilience4j.retry.RetryConfig;
    import io.github.resilience4j.retry.RetryRegistry;
    import org.junit.jupiter.api.Test;
    import org.springframework.boot.autoconfigure.AutoConfigurations;
    import org.springframework.boot.test.context.runner.ApplicationContextRunner;
    import org.springframework.context.annotation.Bean;
    import org.springframework.context.annotation.Configuration;

    import java.time.Duration;

    import static org.assertj.core.api.Assertions.assertThat;

    /**
     * Tests combinations of config properties ({@code resilience4j.retry.configs.<name>.*}),
     * instance properties ({@code resilience4j.retry.instances.<name>.*}) and {@link RetryConfigCustomizer}.
     * <p>
     * To make this test easier to follow it always uses different magnitude of values for different ways to configure a retry:
     * <ul>
     *     <li>config properties - N * 10</li>
     *     <li>instance properties - N * 100</li>
     *     <li>customizer - N * 1000</li>
     * </ul>
     * where N is index of the config. This way when asserting value {@code 200} it is guaranteed to be coming from instance properties.
     */
    class RetryAutoConfigurationCustomizerTest {
        private final ApplicationContextRunner contextRunner = new ApplicationContextRunner()
            .withConfiguration(AutoConfigurations.of(RetryAutoConfiguration.class))
            .withPropertyValues(
                "resilience4j.retry.configs.default.maxAttempts: 10",
                "resilience4j.retry.configs.default.writableStackTraceEnabled: true",
                "resilience4j.retry.configs.default.waitDuration: 10ms",
                "resilience4j.retry.configs.sharedConfig.maxAttempts: 20",
                "resilience4j.retry.configs.sharedConfig.writableStackTraceEnabled: false",
                "resilience4j.retry.configs.sharedConfig.waitDuration: 20ms"
            );

        @Test
        void testUserConfigShouldBeAbleToProvideCustomizers() {
            // Given
            contextRunner.withUserConfiguration(CustomizerConfiguration.class)
                .withPropertyValues(
                    "resilience4j.retry.instances.backendWithoutSharedConfig.maxAttempts: 100",
                    "resilience4j.retry.instances.backendWithSharedConfig.baseConfig: sharedConfig",
                    "resilience4j.retry.instances.backendWithSharedConfig.maxAttempts: 200"
                )
                .run(context -> {
                    // Then
                    assertThat(context).hasSingleBean(RetryRegistry.class);
                    RetryRegistry registry = context.getBean(RetryRegistry.class);

                    RetryConfig backendWithoutSharedConfig = registry.retry("backendWithoutSharedConfig").getRetryConfig();
                    // from default config
                    assertThat(backendWithoutSharedConfig.getIntervalBiFunction().apply(0, null)).isEqualTo(10);
                    // from instance config
                    assertThat(backendWithoutSharedConfig.getMaxAttempts()).isEqualTo(100);
                    // from customizer
                    assertThat(backendWithoutSharedConfig.isWritableStackTraceEnabled()).isEqualTo(true);

                    RetryConfig backendWithSharedConfig = registry.retry("backendWithSharedConfig").getRetryConfig();
                    // from default config
                    assertThat(backendWithSharedConfig.getIntervalBiFunction().apply(0, null)).isEqualTo(20);
                    // from instance config
                    assertThat(backendWithSharedConfig.getMaxAttempts()).isEqualTo(200);
                    // from customizer
                    assertThat(backendWithSharedConfig.isWritableStackTraceEnabled()).isEqualTo(false);

                    RetryConfig backendWithoutInstanceConfig = registry.retry("backendWithoutInstanceConfig").getRetryConfig();
                    // from default config
                    assertThat(backendWithoutInstanceConfig.getIntervalBiFunction().apply(0, null)).isEqualTo(10);
                    // from default config
                    assertThat(backendWithoutInstanceConfig.getMaxAttempts()).isEqualTo(10);
                    // from customizer
                    assertThat(backendWithoutInstanceConfig.isWritableStackTraceEnabled()).isEqualTo(true);
                });
        }

        @Test
        void testCustomizersShouldOverrideProperties() {
            // Given
            contextRunner.withUserConfiguration(CustomizerConfiguration.class)
                .withPropertyValues(
                    "resilience4j.retry.instances.backendWithoutSharedConfig.writableStackTraceEnabled: false"
                )
                .run(context -> {
                    // Then
                    assertThat(context).hasSingleBean(RetryRegistry.class);
                    RetryRegistry registry = context.getBean(RetryRegistry.class);

                    RetryConfig backendWithoutSharedConfig = registry.retry("backendWithoutSharedConfig").getRetryConfig();
                    // from default config
                    assertThat(backendWithoutSharedConfig.getIntervalBiFunction().apply(0, null)).isEqualTo(10);
                    // from default config
                    assertThat(backendWithoutSharedConfig.getMaxAttempts()).isEqualTo(10);
                    // from customizer
                    assertThat(backendWithoutSharedConfig.isWritableStackTraceEnabled()).isEqualTo(true);
                });
        }
    import static com.github.tomakehurst.wiremock.core.WireMockConfiguration.wireMockConfig;
    import static org.assertj.core.api.Assertions.assertThat;

    @SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT,
        classes = TestApplication.class)
    class RetryAutoConfigurationTest {

        @RegisterExtension
        static WireMockExtension wireMockServer = WireMockExtension.newInstance()
                .options(wireMockConfig().port(8090))
                .build();
        @Autowired
        RetryRegistry retryRegistry;
        @Autowired
        RetryProperties retryProperties;
        @Autowired
        RetryAspect retryAspect;
        @Autowired
        RetryDummyService retryDummyService;
        @Autowired
        private TestRestTemplate restTemplate;
        @Autowired
        private RetryDummyFeignClient retryDummyFeignClient;

        /**
         * This test verifies that the combination of @FeignClient and @Retry annotation works as same
         * as @Retry alone works with any normal service class
         */
        @Test
        void testFeignClient() {

            wireMockServer.stubFor(WireMock
                .get(WireMock.urlEqualTo("/retry/"))
                .willReturn(WireMock.aResponse().withStatus(200).withBody("This is successful call"))
            );
    ✓ • 839ms

## Activity

    $ Get-Content resilience4j-spring-boot3/src/test/java/io/github/resilience4j/springboot3/retry/autoconfigure/RetryAutoConfigurationCustomizerTest.java | Select-Object -First 27; Get-Content resilience4j-framework-common/src/test/java/io/github/resilience4j/common/retry/configuration/CommonRetryConfigurationPropertiesTest.java | Select-Object -First 40; Get-Content resilience4j-commons-configuration/src/main/java/io/github/resilience4j/commons/configuration/exception/ConfigParseException.java; Get-Content resilience4j-retry/src/main/java/io/github/resilience4j/retry/Retry.java | Select-Object -Skip 100 -First 28; Get-Content resilience4j-core/src/main/java/io/github/resilience4j/core/lang/Nullable.java | Select-Object -Last 12
    package io.github.resilience4j.springboot3.retry.autoconfigure;

    import io.github.resilience4j.common.retry.configuration.RetryConfigCustomizer;
    import io.github.resilience4j.retry.RetryConfig;
    import io.github.resilience4j.retry.RetryRegistry;
    import org.junit.jupiter.api.Test;
    import org.springframework.boot.autoconfigure.AutoConfigurations;
    import org.springframework.boot.test.context.runner.ApplicationContextRunner;
    import org.springframework.context.annotation.Bean;
    import org.springframework.context.annotation.Configuration;

    import java.time.Duration;

    import static org.assertj.core.api.Assertions.assertThat;

    /**
     * Tests combinations of config properties ({@code resilience4j.retry.configs.<name>.*}),
     * instance properties ({@code resilience4j.retry.instances.<name>.*}) and {@link RetryConfigCustomizer}.
     * <p>
     * To make this test easier to follow it always uses different magnitude of values for different ways to configure a retry:
     * <ul>
     *     <li>config properties - N * 10</li>
     *     <li>instance properties - N * 100</li>
     *     <li>customizer - N * 1000</li>
     * </ul>
     * where N is index of the config. This way when asserting value {@code 200} it is guaranteed to be coming from instance properties.
     */
    /*
     *
     * Copyright 2026
     *
     * Licensed under the Apache License, Version 2.0 (the "License"); you may not use this file except
     * in compliance with the License. You may obtain a copy of the License at
     *
     * http://www.apache.org/licenses/LICENSE-2.0
     *
     * Unless required by applicable law or agreed to in writing, software distributed under the License
     * is distributed on an "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express
     * or implied. See the License for the specific language governing permissions and limitations under
     * the License.
     *
     *
     */
    package io.github.resilience4j.common.retry.configuration;

    import io.github.resilience4j.common.CompositeCustomizer;
    import io.github.resilience4j.common.retry.configuration.CommonRetryConfigurationProperties.InstanceProperties;
    import io.github.resilience4j.core.ConfigurationNotFoundException;
    import io.github.resilience4j.core.IntervalBiFunction;
    import io.github.resilience4j.core.functions.Either;
    import io.github.resilience4j.retry.RetryConfig;
    import org.junit.jupiter.api.Test;

    import static org.assertj.core.api.Assertions.assertThat;
    import static org.assertj.core.api.Assertions.assertThatThrownBy;

    import java.time.Duration;
    import java.util.Arrays;
    import java.util.List;
    import java.util.function.Consumer;

    class CommonRetryConfigurationPropertiesTest {

        @Test
        void shouldRejectNonFiniteNumericProperties() {
            InstanceProperties properties = new InstanceProperties();
            for (double value : new double[] { Double.NaN, Double.NEGATIVE_INFINITY, Double.POSITIVE_INFINITY }) {
    /*
     *   Copyright 2023: Deepak Kumar
     *
     *   Licensed under the Apache License, Version 2.0 (the "License");
     *   you may not use this file except in compliance with the License.
     *   You may obtain a copy of the License at
     *
     *          http://www.apache.org/licenses/LICENSE-2.0
     *
     *   Unless required by applicable law or agreed to in writing, software
     *   distributed under the License is distributed on an "AS IS" BASIS,
     *   WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
     *   See the License for the specific language governing permissions and
     *   limitations under the License.
     */

    package io.github.resilience4j.commons.configuration.exception;

    public class ConfigParseException extends RuntimeException{
        public ConfigParseException(String message) {
            super(message);
        }

        public ConfigParseException(String message, Throwable cause) {
            super(message, cause);
        }
    }
         * @param retry     the retry context
         * @param scheduler execution service to use to schedule retries
         * @param supplier  completion stage supplier
         * @param <T>       type of completion stage result
         * @return decorated supplier
         */
        static <T> Supplier<CompletionStage<T>> decorateCompletionStage(
            Retry retry,
            ScheduledExecutorService scheduler,
            Supplier<CompletionStage<T>> supplier
        ) {
            return () -> {

                final CompletableFuture<T> promise = new CompletableFuture<>();
                final Runnable block = new AsyncRetryBlock<>(scheduler, retry.asyncContext(), supplier,
                    promise);
                block.run();

                return promise;
            };
        }

        /**
         * Decorates CompletionStageSupplier using current instance as context.
         *
         * @param scheduler execution service to use to schedule retries
         * @param supplier  completion stage supplier
         * @param <T>       type of completion stage result
     * @since 5.0
     * @see NonNullApi
     * @see NonNullFields
     * @see NonNull
     */
    @Target({ElementType.METHOD, ElementType.PARAMETER, ElementType.FIELD})
    @Retention(RetentionPolicy.CLASS)
    @Documented
    @Nonnull(when = When.MAYBE)
    @TypeQualifierNickname
    public @interface Nullable {
    }
    ✓ • 1.02s

## Activity

    file changes: Completed · 1 changes
    Update { move_path: None }: C:\Users\Adithya\OneDrive\Desktop\test\resilience4j\resilience4j-retry\src\test\java\io\github\resilience4j\retry\RetryConfigBuilderTest.java
    @@ -27,2 +27,3 @@
     import java.util.function.Predicate;
    +import java.util.stream.IntStream;

    @@ -37,2 +38,107 @@
         @Test
    +    void jitterShouldBeDisabledByDefaultAndMaximumAloneShouldNotEnableIt() {
    +        RetryConfig defaults = RetryConfig.ofDefaults();
    +        assertThat(defaults.isJitterEnabled()).isFalse();
    +        assertThat(defaults.getMaxJitterDuration()).isNull();
    +        RetryConfig config = RetryConfig.custom().waitDuration(Duration.ofMillis(100))
    +            .maxJitterDuration(Duration.ofMillis(20)).build();
    +        assertThat(config.isJitterEnabled()).isFalse();
    +        assertThat(config.getIntervalBiFunction().apply(1, null)).isEqualTo(100L);
    +    }
    +
    +    @Test
    +    void enablingJitterShouldRequireMaximumAtBuildTime() {
    +        assertThatThrownBy(() -> RetryConfig.custom().enableJitter(true).build())
    +            .isInstanceOf(IllegalArgumentException.class).hasMessageContaining("maxJitterDuration");
    +        assertThat(RetryConfig.custom().enableJitter(true).maxJitterDuration(Duration.ofMillis(20))
    +            .build().isJitterEnabled()).isTrue();
    +        assertThat(RetryConfig.custom().maxJitterDuration(Duration.ofMillis(20)).enableJitter(true)
    +            .build().isJitterEnabled()).isTrue();
    +        assertThat(RetryConfig.custom().enableJitter(true).enableJitter(false).build().isJitterEnabled()).isFalse();
    +    }
    +
    +    @Test
    +    void jitterMaximumShouldBeValidatedEvenWhenDisabled() {
    +        for (Duration maximum : new Duration[] { Duration.ZERO, Duration.ofMillis(-1),
    +            Duration.ofNanos(-1), Duration.ofNanos(999999), Duration.ofSeconds(Long.MAX_VALUE) }) {
    +            assertThatThrownBy(() -> RetryConfig.custom().maxJitterDuration(maximum))
    +                .isInstanceOf(IllegalArgumentException.class).hasMessageContaining("maxJitterDuration");
    +        }
    +        assertThatThrownBy(() -> RetryConfig.custom().maxJitterDuration(null))
    +            .isInstanceOf(NullPointerException.class).hasMessage("maxJitterDuration");
    +    }
    +
    +    @Test
    +    void jitterShouldAddToFixedAndCustomIntervalsWithoutReducingThem() {
    +        for (RetryConfig config : new RetryConfig[] {
    +            RetryConfig.custom().waitDuration(Duration.ofMillis(100)).enableJitter(true)
    +                .maxJitterDuration(Duration.ofMillis(20)).build(),
    +            RetryConfig.custom().intervalFunction(attempt -> 100L).enableJitter(true)
    +                .maxJitterDuration(Duration.ofMillis(20)).build(),
    +            RetryConfig.custom().intervalBiFunction((attempt, result) -> 100L).enableJitter(true)
    +                .maxJitterDuration(Duration.ofMillis(20)).build() }) {
    +            for (int i = 0; i < 100; i++) {
    +                assertThat(config.getIntervalBiFunction().apply(1, null)).isBetween(100L, 120L);
    +                if (config.getIntervalFunction() != null) {
    +                    assertThat(config.getIntervalFunction().apply(1)).isBetween(100L, 120L);
    +                }
    +            }
    +        }
    +    }
    +
    +    @Test
    +    void jitterShouldApplyAfterTheBackoffCap() {
    +        RetryConfig config = RetryConfig.custom()
    +            .intervalFunction(IntervalFunction.ofExponentialBackoff(100, 2, 200))
    +            .enableJitter(true).maxJitterDuration(Duration.ofMillis(20)).build();
    +        for (int i = 0; i < 100; i++) {
    +            assertThat(config.getIntervalBiFunction().apply(1, null)).isBetween(100L, 120L);
    +            assertThat(config.getIntervalBiFunction().apply(5, null)).isBetween(200L, 220L);
    +        }
    +    }
    +
    +    @Test
    +    void jitterCopiesShouldRetainRawIntervalsAndAllowDisablingOrReplacingMaximum() {
    +        for (RetryConfig original : new RetryConfig[] {
    +            RetryConfig.custom().intervalFunction(attempt -> 100L).enableJitter(true)
    +                .maxJitterDuration(Duration.ofMillis(20)).build(),
    +            RetryConfig.custom().intervalBiFunction((attempt, result) -> 100L).enableJitter(true)
    +                .maxJitterDuration(Duration.ofMillis(20)).build() }) {
    +            RetryConfig copy = RetryConfig.from(RetryConfig.from(original).build()).build();
    +            assertThat(copy.isJitterEnabled()).isTrue();
    +            assertThat(copy.getMaxJitterDuration()).isEqualTo(Duration.ofMillis(20));
    +            assertThat(RetryConfig.from(copy).enableJitter(false).build()
    +                .getIntervalBiFunction().apply(1, null)).isEqualTo(100L);
    +            RetryConfig replaced = RetryConfig.from(copy).maxJitterDuration(Duration.ofMillis(1)).build();
    +            for (int i = 0; i < 100; i++) {
    +                assertThat(replaced.getIntervalBiFunction().apply(1, null)).isBetween(100L, 101L);
    +            }
    +        }
    +    }
    +
    +    @Test
    +    void jitterShouldPreserveStopValuesAndAvoidOverflow() {
    +        RetryConfig stopped = RetryConfig.custom().intervalFunction(attempt -> -1L)
    +            .enableJitter(true).maxJitterDuration(Duration.ofMillis(20)).build();
    +        assertThat(stopped.getIntervalBiFunction().apply(1, null)).isEqualTo(-1L);
    +        assertThat(stopped.getIntervalFunction().apply(1)).isEqualTo(-1L);
    +        RetryConfig large = RetryConfig.custom().intervalFunction(attempt -> Long.MAX_VALUE)
    +            .enableJitter(true).maxJitterDuration(Duration.ofMillis(Long.MAX_VALUE)).build();
    +        assertThat(large.getIntervalBiFunction().apply(1, null)).isEqualTo(Long.MAX_VALUE);
    +        assertThat(large.getIntervalFunction().apply(1)).isEqualTo(Long.MAX_VALUE);
    +        RetryConfig zero = RetryConfig.from(large).waitDuration(Duration.ZERO).build();
    +        assertThat(zero.getIntervalBiFunction().apply(1, null)).isNotNegative();
    +    }
    +
    +    @Test
    +    void callersShouldBeAbleToShareAJitteredConfigurationConcurrently() {
    +        RetryConfig config = RetryConfig.custom().waitDuration(Duration.ofMillis(100))
    +            .enableJitter(true).maxJitterDuration(Duration.ofMillis(20)).build();
    +        IntervalBiFunction<Object> interval = config.getIntervalBiFunction();
    +        long[] delays = IntStream.range(0, 1000).parallel().mapToLong(i -> interval.apply(1, null)).toArray();
    +        assertThat(delays).allSatisfy(delay -> assertThat(delay).isBetween(100L, 120L));
    +        assertThat(config.toString()).contains("jitterEnabled=true", "maxJitterDuration=PT0.02S");
    +    }
    +
    +    @Test
         void zeroMaxAttemptsShouldFail() {

## Assistant

The jitter option is wired into the core builder and shared configuration. It adds delay after the existing policy, preserves stop signals, and keeps raw intervals when copying configurations so jitter won’t be applied twice. I also found a JDK 21 installation, so I’ll use it to run the affected tests.

## Activity

    file changes: Completed · 2 changes
    Update { move_path: None }: C:\Users\Adithya\OneDrive\Desktop\test\resilience4j\resilience4j-commons-configuration\src\test\java\io\github\resilience4j\commons\configuration\retry\configure\CommonsConfigurationRetryConfigurationTest.java
    @@ -19,2 +19,4 @@
     import io.github.resilience4j.common.retry.configuration.CommonRetryConfigurationProperties;
    +import io.github.resilience4j.common.CompositeCustomizer;
    +import io.github.resilience4j.retry.RetryConfig;
     import io.github.resilience4j.commons.configuration.dummy.DummyIgnoredException;
    @@ -32,2 +34,3 @@
     import java.util.Map;
    +import java.util.List;
     import java.util.concurrent.TimeoutException;
    @@ -35,2 +38,3 @@
     import static org.assertj.core.api.Assertions.assertThat;
    +import static org.assertj.core.api.Assertions.assertThatThrownBy;

    @@ -39,2 +43,17 @@
         @Test
    +    void shouldParseAdditiveJitterAndRequireMaximumWhenEnabled() {
    +        PropertiesConfiguration source = new PropertiesConfiguration();
    +        source.setProperty("resilience4j.retry.instances.service.enableJitter", true);
    +        CommonsConfigurationRetryConfiguration properties = CommonsConfigurationRetryConfiguration.of(source);
    +        assertThatThrownBy(() -> properties.createRetryConfig("service", new CompositeCustomizer<>(List.of())))
    +            .isInstanceOf(IllegalArgumentException.class).hasMessageContaining("maxJitterDuration");
    +        source.setProperty("resilience4j.retry.instances.service.maxJitterDuration", "PT0.2S");
    +        RetryConfig config = CommonsConfigurationRetryConfiguration.of(source)
    +            .createRetryConfig("service", new CompositeCustomizer<>(List.of()));
    +        assertThat(config.isJitterEnabled()).isTrue();
    +        assertThat(config.getMaxJitterDuration()).isEqualTo(Duration.ofMillis(200));
    +        assertThat(config.getIntervalBiFunction().apply(1, null)).isBetween(500L, 700L);
    +    }
    +
    +    @Test
         void fromPropertiesFile() throws Exception {
    @@ -107,2 +126,2 @@

    -}
    \ No newline at end of file
    +}
    Update { move_path: None }: C:\Users\Adithya\OneDrive\Desktop\test\resilience4j\resilience4j-framework-common\src\test\java\io\github\resilience4j\common\retry\configuration\CommonRetryConfigurationPropertiesTest.java
    @@ -37,2 +37,46 @@
         @Test
    +    void jitterShouldInheritMaximumAndAllowExplicitDisabling() {
    +        CommonRetryConfigurationProperties properties = new CommonRetryConfigurationProperties();
    +        properties.getConfigs().put("default", new InstanceProperties().setWaitDuration(Duration.ofMillis(100))
    +            .setMaxJitterDuration(Duration.ofMillis(20)));
    +        InstanceProperties instance = new InstanceProperties().setEnableJitter(true);
    +        RetryConfig enabled = createConfig(properties, instance);
    +        assertThat(enabled.isJitterEnabled()).isTrue();
    +        assertThat(enabled.getMaxJitterDuration()).isEqualTo(Duration.ofMillis(20));
    +        assertThat(enabled.getIntervalBiFunction().apply(1, null)).isBetween(100L, 120L);
    +        properties.getConfigs().put("base", new InstanceProperties().setEnableJitter(true));
    +        instance.setBaseConfig("base").setMaxJitterDuration(Duration.ofMillis(5));
    +        assertThat(createConfig(properties, instance).getMaxJitterDuration()).isEqualTo(Duration.ofMillis(5));
    +        instance.setEnableJitter(false);
    +        assertThat(createConfig(properties, instance).getIntervalBiFunction().apply(1, null)).isEqualTo(100L);
    +    }
    +
    +    @Test
    +    void jitterShouldRequireMaximumAndValidateSuppliedDurations() {
    +        CommonRetryConfigurationProperties properties = new CommonRetryConfigurationProperties();
    +        assertThatThrownBy(() -> createConfig(properties, new InstanceProperties().setEnableJitter(true)))
    +            .isInstanceOf(IllegalArgumentException.class).hasMessageContaining("maxJitterDuration");
    +        for (Duration maximum : new Duration[] { Duration.ZERO, Duration.ofNanos(-1),
    +            Duration.ofNanos(999999), Duration.ofSeconds(Long.MAX_VALUE) }) {
    +            assertThatThrownBy(() -> new InstanceProperties().setMaxJitterDuration(maximum))
    +                .isInstanceOf(IllegalArgumentException.class).hasMessageContaining("maxJitterDuration");
    +        }
    +        assertThatThrownBy(() -> new InstanceProperties().setMaxJitterDuration(null))
    +            .isInstanceOf(NullPointerException.class).hasMessage("maxJitterDuration");
    +    }
    +
    +    @Test
    +    void jitterShouldPreserveCustomPoliciesAndAllowCustomizerOverrides() {
    +        CommonRetryConfigurationProperties properties = new CommonRetryConfigurationProperties();
    +        properties.getConfigs().put("base", new InstanceProperties().setIntervalBiFunction(FixedInterval.class));
    +        InstanceProperties instance = new InstanceProperties().setBaseConfig("base").setEnableJitter(true)
    +            .setMaxJitterDuration(Duration.ofMillis(20));
    +        assertThat(createConfig(properties, instance).getIntervalBiFunction().apply(1, null)).isBetween(42L, 62L);
    +        RetryConfig disabled = properties.createRetryConfig("service", new CompositeCustomizer<>(List.of(
    +            RetryConfigCustomizer.of("service", builder -> builder.enableJitter(false)))));
    +        assertThat(disabled.isJitterEnabled()).isFalse();
    +        assertThat(disabled.getIntervalBiFunction().apply(1, null)).isEqualTo(42L);
    +    }
    +
    +    @Test
         void shouldRejectNonFiniteNumericProperties() {

## Activity

    $ rg -n 'put\("base".*setIntervalBiFunction' resilience4j-framework-common/src/test/java/io/github/resilience4j/common/retry/configuration/CommonRetryConfigurationPropertiesTest.java; Get-Content resilience4j-spring-boot3/src/test/java/io/github/resilience4j/springboot3/retry/autoconfigure/RetryAutoConfigurationCustomizerTest.java | Select-Object -Skip 27 -First 17; Get-ChildItem C:/Users/Adithya/.gradle/caches | Select-Object Name; & 'C:/Users/Adithya/.jdks/jdk-21.0.13.1+2/bin/java.exe' -version
    71:        properties.getConfigs().put("base", new InstanceProperties().setIntervalBiFunction(FixedInterval.class));
    class RetryAutoConfigurationCustomizerTest {
        private final ApplicationContextRunner contextRunner = new ApplicationContextRunner()
            .withConfiguration(AutoConfigurations.of(RetryAutoConfiguration.class))
            .withPropertyValues(
                "resilience4j.retry.configs.default.maxAttempts: 10",
                "resilience4j.retry.configs.default.writableStackTraceEnabled: true",
                "resilience4j.retry.configs.default.waitDuration: 10ms",
                "resilience4j.retry.configs.sharedConfig.maxAttempts: 20",
                "resilience4j.retry.configs.sharedConfig.writableStackTraceEnabled: false",
                "resilience4j.retry.configs.sharedConfig.waitDuration: 20ms"
            );

        @Test
        void testUserConfigShouldBeAbleToProvideCustomizers() {
            // Given
            contextRunner.withUserConfiguration(CustomizerConfiguration.class)
                .withPropertyValues(

    openjdk version "21.0.13.1" 2026-11-17 LTS
    OpenJDK Runtime Environment Temurin-21.0.13.1+2 (build 21.0.13.1+2-LTS)
    OpenJDK 64-Bit Server VM Temurin-21.0.13.1+2 (build 21.0.13.1+2-LTS, mixed mode, sharing)
    Name
    ----
    9.4.1
    build-cache-1
    jars-9
    journal-1
    modules-2
    CACHEDIR.TAG

    ✓ • 1.01s

## Activity

    file changes: Completed · 2 changes
    Update { move_path: None }: C:\Users\Adithya\OneDrive\Desktop\test\resilience4j\resilience4j-framework-common\src\test\java\io\github\resilience4j\common\retry\configuration\CommonRetryConfigurationPropertiesTest.java
    @@ -70,3 +70,5 @@
             CommonRetryConfigurationProperties properties = new CommonRetryConfigurationProperties();
    -        properties.getConfigs().put("base", new InstanceProperties().setIntervalBiFunction(FixedInterval.class));
    +        InstanceProperties base = new InstanceProperties();
    +        base.setIntervalBiFunction(FixedInterval.class);
    +        properties.getConfigs().put("base", base);
             InstanceProperties instance = new InstanceProperties().setBaseConfig("base").setEnableJitter(true)
    Update { move_path: None }: C:\Users\Adithya\OneDrive\Desktop\test\resilience4j\resilience4j-spring-boot3\src\test\java\io\github\resilience4j\springboot3\retry\autoconfigure\RetryAutoConfigurationCustomizerTest.java
    @@ -40,2 +40,25 @@
         @Test
    +    void shouldBindAdditiveJitterAndItsInheritedMaximum() {
    +        contextRunner.withPropertyValues(
    +            "resilience4j.retry.configs.sharedConfig.maxJitterDuration: 200ms",
    +            "resilience4j.retry.instances.jittered.baseConfig: sharedConfig",
    +            "resilience4j.retry.instances.jittered.enableJitter: true"
    +        ).run(context -> {
    +            assertThat(context).hasNotFailed();
    +            RetryConfig config = context.getBean(RetryRegistry.class).retry("jittered").getRetryConfig();
    +            assertThat(config.isJitterEnabled()).isTrue();
    +            assertThat(config.getMaxJitterDuration()).isEqualTo(Duration.ofMillis(200));
    +            assertThat(config.getIntervalBiFunction().apply(1, null)).isBetween(20L, 220L);
    +        });
    +    }
    +
    +    @Test
    +    void shouldFailStartupWhenJitterIsEnabledWithoutMaximum() {
    +        contextRunner.withPropertyValues("resilience4j.retry.instances.jittered.enableJitter: true")
    +            .run(context -> assertThat(context).hasFailed().getFailure()
    +                .hasRootCauseInstanceOf(IllegalArgumentException.class)
    +                .hasStackTraceContaining("maxJitterDuration"));
    +    }
    +
    +    @Test
         void testUserConfigShouldBeAbleToProvideCustomizers() {

## Activity

    file changes: Completed · 1 changes
    Update { move_path: None }: C:\Users\Adithya\OneDrive\Desktop\test\resilience4j\resilience4j-retry\src\test\java\io\github\resilience4j\retry\internal\CompletionStageRetryTest.java
    @@ -30,2 +30,7 @@
     import java.util.concurrent.*;
    +import java.time.Duration;
    +import java.util.ArrayDeque;
    +import java.util.ArrayList;
    +import java.util.List;
    +import java.util.Queue;
     import java.util.concurrent.atomic.AtomicBoolean;
    @@ -42,2 +47,6 @@
     import static org.mockito.Mockito.times;
    +import static org.mockito.Mockito.doAnswer;
    +import static org.mockito.ArgumentMatchers.any;
    +import static org.mockito.ArgumentMatchers.anyLong;
    +import static org.mockito.ArgumentMatchers.eq;

    @@ -45,2 +54,51 @@

    +    @Test
    +    void shouldScheduleJitteredExceptionAndResultRetriesWithoutDelayingInitialCall() {
    +        for (boolean resultRetry : new boolean[] { false, true }) {
    +            ScheduledExecutorService recordingScheduler = mock(ScheduledExecutorService.class);
    +            List<Long> delays = new ArrayList<>();
    +            List<Long> eventDelays = new ArrayList<>();
    +            Queue<Runnable> pending = new ArrayDeque<>();
    +            doAnswer(invocation -> {
    +                pending.add(invocation.getArgument(0));
    +                delays.add(invocation.getArgument(1));
    +                return mock(ScheduledFuture.class);
    +            }).when(recordingScheduler).schedule(any(Runnable.class), anyLong(), eq(TimeUnit.MILLISECONDS));
    +            Retry retry = Retry.of("jitter", RetryConfig.<String>custom().maxAttempts(3)
    +                .waitDuration(Duration.ofMillis(100)).enableJitter(true)
    +                .maxJitterDuration(Duration.ofMillis(20)).retryOnResult("retry"::equals).build());
    +            retry.getEventPublisher().onRetry(event -> eventDelays.add(event.getWaitInterval().toMillis()));
    +            AtomicInteger attempts = new AtomicInteger();
    +            CompletionStage<String> stage = retry.executeCompletionStage(recordingScheduler, () -> {
    +                if (attempts.incrementAndGet() == 3) {
    +                    return completedFuture("done");
    +                }
    +                return resultRetry ? completedFuture("retry")
    +                    : CompletableFuture.failedFuture(new IllegalStateException("retry"));
    +            });
    +            assertThat(attempts).hasValue(1);
    +            assertThat(pending).hasSize(1);
    +            assertThat(stage.toCompletableFuture()).isNotDone();
    +            pending.remove().run();
    +            assertThat(attempts).hasValue(2);
    +            pending.remove().run();
    +            assertThat(stage.toCompletableFuture().join()).isEqualTo("done");
    +            assertThat(delays).hasSize(2).allSatisfy(delay -> assertThat(delay).isBetween(100L, 120L));
    +            assertThat(eventDelays).containsExactlyElementsOf(delays);
    +            assertThat(pending).isEmpty();
    +        }
    +    }
    +
    +    @Test
    +    void jitterShouldNotScheduleAnAttemptAfterRetriesAreExhausted() {
    +        ScheduledExecutorService unusedScheduler = mock(ScheduledExecutorService.class);
    +        Retry retry = Retry.of("exhausted", RetryConfig.custom().maxAttempts(1)
    +            .intervalFunction(attempt -> { throw new AssertionError("No retry interval should be calculated"); })
    +            .enableJitter(true).maxJitterDuration(Duration.ofMillis(20)).build());
    +        CompletionStage<String> stage = retry.executeCompletionStage(unusedScheduler,
    +            () -> CompletableFuture.failedFuture(new IllegalStateException("failed")));
    +        assertThat(stage.toCompletableFuture()).isCompletedExceptionally();
    +        org.mockito.Mockito.verifyNoInteractions(unusedScheduler);
    +    }
    +
         private AsyncHelloWorldService helloWorldService;

## Activity

    file changes: Completed · 2 changes
    Update { move_path: None }: C:\Users\Adithya\OneDrive\Desktop\test\resilience4j\README.adoc
    @@ -458,2 +458,58 @@

    +==== Retry jitter for concurrent traffic
    +
    +When many concurrent requests fail together, a fixed retry delay can make them retry together.
    +Additive jitter spreads those retries by adding a fresh random delay to each scheduled retry:
    +`actual delay = existing retry delay + random(0, maxJitterDuration)`.
    +Both endpoints of the extra delay are inclusive, in whole milliseconds.
    +
    +[source,java]
    +----
    +RetryConfig config = RetryConfig.custom()
    +    .maxAttempts(4)
    +    .intervalFunction(IntervalFunction.ofExponentialBackoff(
    +        Duration.ofMillis(500), 2.0, Duration.ofSeconds(2)))
    +    .enableJitter(true)
    +    .maxJitterDuration(Duration.ofMillis(200))
    +    .build();
    +Retry retry = Retry.of("paymentService", config);
    +----
    +
    +The first retry waits between 500 and 700 ms, the next between 1000 and 1200 ms,
    +and retries at the backoff cap wait between 2000 and 2200 ms.
    +The initial call runs immediately. Jitter applies after retryable exceptions and results selected by
    +`retryOnResult`; it does not change request execution timeouts or the maximum number of attempts.
    +
    +The equivalent Spring Boot configuration is:
    +
    +[source,yaml]
    +----
    +resilience4j:
    +  retry:
    +    instances:
    +      paymentService:
    +        maxAttempts: 4
    +        waitDuration: 500ms
    +        enableExponentialBackoff: true
    +        exponentialBackoffMultiplier: 2
    +        exponentialMaxWaitDuration: 2s
    +        enableJitter: true
    +        maxJitterDuration: 200ms
    +----
    +
    +Jitter is disabled by default. Enabling it requires an explicit or inherited `maxJitterDuration`
    +of at least one millisecond, representable as a millisecond `long`; invalid settings fail during
    +configuration. Supplying a maximum alone does not enable jitter. A child configuration can override
    +the maximum or disable inherited jitter with `enableJitter: false`.
    +
    +Unlike `enableRandomizedWait`, which varies the underlying interval around its backoff value,
    +additive jitter only adds time to that interval. Both options can be combined; additive jitter is
    +applied last, including after the backoff cap. Custom interval functions are supported too.
    +Delays saturate at `Long.MAX_VALUE` milliseconds if adding jitter would overflow.
    +
    +Concurrent callers can share a Retry instance: each retry samples independently without shared
    +mutable random state. Jitter spreads retry traffic; use a Bulkhead or RateLimiter when you also
    +need to bound concurrency or request rate. Synchronous retries still wait on the calling thread;
    +CompletionStage and reactive integrations use their existing scheduling mechanisms.
    +
     ==== CircuitBreaker and RxJava2
    Update { move_path: None }: C:\Users\Adithya\OneDrive\Desktop\test\resilience4j\resilience4j-retry\src\test\java\io\github\resilience4j\retry\internal\SupplierRetryTest.java
    @@ -37,2 +37,3 @@
     import java.util.concurrent.Callable;
    +import java.time.Duration;
     import java.util.concurrent.CompletionStage;
    @@ -59,2 +60,29 @@

    +    @Test
    +    void shouldAddJitterToSynchronousExceptionAndResultRetries() {
    +        for (boolean resultRetry : new boolean[] { false, true }) {
    +            sleptTime = 0;
    +            AtomicInteger attempts = new AtomicInteger();
    +            Retry retry = Retry.of("jitter", RetryConfig.<String>custom().maxAttempts(3)
    +                .waitDuration(Duration.ofMillis(100)).enableJitter(true)
    +                .maxJitterDuration(Duration.ofMillis(20)).retryOnResult("retry"::equals).build());
    +            String result = retry.executeSupplier(() -> {
    +                int attempt = attempts.incrementAndGet();
    +                if (attempt == 1) {
    +                    assertThat(sleptTime).isZero();
    +                }
    +                if (attempt == 3) {
    +                    return "done";
    +                }
    +                if (resultRetry) {
    +                    return "retry";
    +                }
    +                throw new IllegalStateException("retry");
    +            });
    +            assertThat(result).isEqualTo("done");
    +            assertThat(attempts).hasValue(3);
    +            assertThat(sleptTime).isBetween(200L, 240L);
    +        }
    +    }
    +
         private ScheduledExecutorService scheduler = Executors.newSingleThreadScheduledExecutor();

## Activity

    $ $env:JAVA_HOME = 'C:/Users/Adithya/.jdks/jdk-21.0.13.1+2'
        .\gradlew.bat :resilience4j-retry:test :resilience4j-framework-common:test :resilience4j-commons-configuration:test :resilience4j-spring-boot3:test --tests '*RetryConfigBuilderTest' --tests '*SupplierRetryTest' --tests '*CompletionStageRetryTest' --tests '*CommonRetryConfigurationPropertiesTest' --tests '*CommonsConfigurationRetryConfigurationTest' --tests '*RetryAutoConfigurationCustomizerTest' --continue --no-daemon
    Downloading https://services.gradle.org/distributions/gradle-9.4.1-bin.zip

    Exception in thread "main" java.net.SocketException: Permission denied: getsockopt
        at java.base/sun.nio.ch.Net.pollConnect(Native Method)
        at java.base/sun.nio.ch.Net.pollConnectNow(Net.java:694)
        at java.base/sun.nio.ch.NioSocketImpl.timedFinishConnect(NioSocketImpl.java:542)
        at java.base/sun.nio.ch.NioSocketImpl.connect(NioSocketImpl.java:592)
        at java.base/java.net.SocksSocketImpl.connect(SocksSocketImpl.java:351)
        at java.base/java.net.Socket.connect(Socket.java:751)
        at java.base/sun.security.ssl.SSLSocketImpl.connect(SSLSocketImpl.java:304)
        at java.base/sun.net.NetworkClient.doConnect(NetworkClient.java:178)
        at java.base/sun.net.www.http.HttpClient.openServer(HttpClient.java:539)
        at java.base/sun.net.www.http.HttpClient.openServer(HttpClient.java:644)
        at java.base/sun.net.www.protocol.https.HttpsClient.<init>(HttpsClient.java:265)
        at java.base/sun.net.www.protocol.https.HttpsClient.New(HttpsClient.java:378)
        at java.base/sun.net.www.protocol.https.AbstractDelegateHttpsURLConnection.getNewHttpClient(AbstractDelegateHttpsURLConnection.java:196)
        at java.base/sun.net.www.protocol.http.HttpURLConnection.plainConnect0(HttpURLConnection.java:1260)
        at java.base/sun.net.www.protocol.http.HttpURLConnection.plainConnect(HttpURLConnection.java:1146)
        at java.base/sun.net.www.protocol.http.HttpURLConnection.connect(HttpURLConnection.java:1075)
        at java.base/sun.net.www.protocol.https.AbstractDelegateHttpsURLConnection.connect(AbstractDelegateHttpsURLConnection.java:181)
        at java.base/sun.net.www.protocol.http.HttpURLConnection.getInputStream0(HttpURLConnection.java:1707)
        at java.base/sun.net.www.protocol.http.HttpURLConnection.getInputStream(HttpURLConnection.java:1632)
        at java.base/java.net.HttpURLConnection.getResponseCode(HttpURLConnection.java:531)
        at java.base/sun.net.www.protocol.https.HttpsURLConnectionImpl.getResponseCode(HttpsURLConnectionImpl.java:307)
        at org.gradle.wrapper.Install.forceFetch(SourceFile:2)
        at org.gradle.wrapper.Install$1.call(SourceFile:8)
        at org.gradle.wrapper.GradleWrapperMain.lambda$prepareWrapper$0(SourceFile:23)
        at org.gradle.wrapper.GradleWrapperMain.main(SourceFile:2)
    ✗ (1) • 10.83s

## Activity

    $ git diff --check; git diff --stat; Get-Content resilience4j-retry/src/main/java/io/github/resilience4j/retry/RetryConfig.java | Select-Object -Skip 110 -First 90; Get-Content resilience4j-framework-common/src/main/java/io/github/resilience4j/common/retry/configuration/CommonRetryConfigurationProperties.java | Select-Object -Skip 195 -First 40; Get-ChildItem -LiteralPath C:/Users/Adithya/.gradle/wrapper/dists/gradle-9.4.1-bin -ErrorAction SilentlyContinue | Select-Object Name
     README.adoc                                        |  56 +++++++++++
     .../CommonsConfigurationRetryConfiguration.java    |   8 ++
     ...CommonsConfigurationRetryConfigurationTest.java |  21 +++-
     .../CommonRetryConfigurationProperties.java        |  34 +++++++
     .../CommonRetryConfigurationPropertiesTest.java    |  50 +++++++++-
     .../io/github/resilience4j/retry/RetryConfig.java  |  89 ++++++++++++++++-
     .../resilience4j/retry/RetryConfigBuilderTest.java | 106 +++++++++++++++++++++
     .../retry/internal/CompletionStageRetryTest.java   |  58 +++++++++++
     .../retry/internal/SupplierRetryTest.java          |  28 ++++++
     .../RetryAutoConfigurationCustomizerTest.java      |  23 +++++
     10 files changed, 469 insertions(+), 4 deletions(-)
         * @return if exception should be thrown after max attempts are made with no satisfactory result
         */
        public boolean isFailAfterMaxAttempts() {
            return failAfterMaxAttempts;
        }

        /**
         * @return if any thrown {@link MaxRetriesExceededException} should contain a stacktrace
         */
        public boolean isWritableStackTraceEnabled() {
            return writableStackTraceEnabled;
        }

        /**
         * @return whether an independent extra random delay is added to each scheduled retry
         */
        public boolean isJitterEnabled() {
            return jitterEnabled;
        }

        /**
         * @return the inclusive maximum extra delay, or null if it has not been configured
         */
        @Nullable
        public Duration getMaxJitterDuration() {
            return maxJitterDuration;
        }

        /**
         * Use {@link RetryConfig#intervalBiFunction} instead, this method is kept for backwards compatibility
         */
        @Nullable
        @Deprecated
        public Function<Integer, Long> getIntervalFunction() {
            if (!jitterEnabled || intervalFunction == null) {
                return intervalFunction;
            }
            long maximum = maxJitterDuration.toMillis();
            return attempt -> addJitter(intervalFunction.apply(attempt), maximum);
        }

        /**
         * Return the IntervalBiFunction which calculates wait interval based on result or exception
         *
         * @param <T> The type of result.
         * @return the interval bi function
         */
        @SuppressWarnings("unchecked")
        public <T> IntervalBiFunction<T> getIntervalBiFunction() {
            if (!jitterEnabled) {
                return intervalBiFunction;
            }
            long maximum = maxJitterDuration.toMillis();
            return (attempt, either) -> addJitter((Long) intervalBiFunction.apply(attempt, either), maximum);
        }

        private static long addJitter(long interval, long maximum) {
            if (interval < 0) {
                return interval;
            }
            // Avoid overflowing the exclusive bound when the configured maximum is Long.MAX_VALUE.
            long extra = maximum == Long.MAX_VALUE ? ThreadLocalRandom.current().nextLong() >>> 1
                : ThreadLocalRandom.current().nextLong(maximum + 1);
            return interval > Long.MAX_VALUE - extra ? Long.MAX_VALUE : interval + extra;
        }

        public Predicate<Throwable> getExceptionPredicate() {
            return exceptionPredicate;
        }

        /**
         * Return the Predicate which evaluates if a result should be retried. The Predicate must
         * return true if the result should be retried, otherwise it must return false.
         *
         * @param <T> The type of result.
         * @return the result predicate
         */
        @SuppressWarnings("unchecked")
        @Nullable
        public <T> Predicate<T> getResultPredicate() {
            return retryOnResultPredicate;
        }

        /**
         * Return the BiConsumer which performs post actions if the result should be retried.
         *
         * @param <T> The type of result.
         * @return the onFailureBiConsumer
         */
        public <T> BiConsumer<Integer, T> getConsumeResultBeforeRetryAttempt(){
                    builder.retryOnResult(predicate);
                }

                if(properties.getConsumeResultBeforeRetryAttempt() != null){
                    BiConsumer<Integer, Object> biConsumer = ClassUtils.instantiateBiConsumer(properties.getConsumeResultBeforeRetryAttempt());
                    builder.consumeResultBeforeRetryAttempt(biConsumer);
                }

                if (properties.getIntervalBiFunction() != null) {
                    IntervalBiFunction<Object> intervalBiFunction = ClassUtils
                        .instantiateIntervalBiFunctionClass(properties.getIntervalBiFunction());
                    builder.intervalBiFunction(intervalBiFunction);
                }
                if(properties.getFailAfterMaxAttempts() != null) {
                    builder.failAfterMaxAttempts(properties.getFailAfterMaxAttempts());
                }
                if (properties.getEnableJitter() != null) {
                    builder.enableJitter(properties.getEnableJitter());
                }
                if (properties.getMaxJitterDuration() != null) {
                    builder.maxJitterDuration(properties.getMaxJitterDuration());
                }
            }

            compositeRetryCustomizer.getCustomizer(backend)
                .ifPresent(customizer -> customizer.customize(builder));

            return builder.build();
        }

        /**
         * decide which retry delay policy will be configured based into the configured properties
         *
         * @param properties the backend retry properties
         * @param builder    the retry config builder
         */
        private void configureRetryIntervalFunction(InstanceProperties properties, RetryConfig.Builder<Object> builder) {
            Duration waitDuration = properties.getWaitDuration() != null
                ? properties.getWaitDuration() : Duration.ofMillis(RetryConfig.DEFAULT_WAIT_DURATION);
            double multiplier = properties.getExponentialBackoffMultiplier() != null

    Name
    ----
    arn2x92ynaizyzdaamcbpbhtj

    ✓ • 1.14s

## Assistant

The feature and documentation are in place. The new tests cover bounded delays, inheritance, copying, concurrent use, and synchronous and asynchronous retries without real sleeps. Gradle’s first attempt was blocked by network permissions; the retry with network access is now running.

## Activity

    file changes: Completed · 1 changes
    Update { move_path: None }: C:\Users\Adithya\OneDrive\Desktop\test\resilience4j\resilience4j-retry\src\test\java\io\github\resilience4j\retry\RetryConfigBuilderTest.java
    @@ -138,3 +138,5 @@
             long[] delays = IntStream.range(0, 1000).parallel().mapToLong(i -> interval.apply(1, null)).toArray();
    -        assertThat(delays).allSatisfy(delay -> assertThat(delay).isBetween(100L, 120L));
    +        for (long delay : delays) {
    +            assertThat(delay).isBetween(100L, 120L);
    +        }
             assertThat(config.toString()).contains("jitterEnabled=true", "maxJitterDuration=PT0.02S");

## Activity

    $ Get-ChildItem resilience4j-framework-common/build/test-results/test/TEST-*RetryConfigurationPropertiesTest.xml,resilience4j-commons-configuration/build/test-results/test/TEST-*CommonsConfigurationRetryConfigurationTest.xml -ErrorAction SilentlyContinue | ForEach-Object { [xml]$retryReport = Get-Content -LiteralPath $_.FullName; [pscustomobject]@{Suite=$retryReport.testsuite.name; Tests=$retryReport.testsuite.tests; Failures=$retryReport.testsuite.failures; JitterTests=(@($retryReport.testsuite.testcase | Where-Object { $_.name -match 'jitter|Jitter' })).Count} }; git diff --check; Get-Content resilience4j-retry/src/main/java/io/github/resilience4j/retry/RetryConfig.java | Select-Object -Skip 270 -First 70; Get-Content resilience4j-spring-boot3/src/test/java/io/github/resilience4j/springboot3/retry/autoconfigure/RetryAutoConfigurationCustomizerTest.java | Select-Object -Skip 35 -First 32

    Suite                                                                                                   Tests Failures
    -----                                                                                                   ----- --------
    io.github.resilience4j.common.retry.configuration.CommonRetryConfigurationPropertiesTest                24    0
    io.github.resilience4j.common.retry.configuration.RetryConfigurationPropertiesTest                      17    0
    io.github.resilience4j.commons.configuration.retry.configure.CommonsConfigurationRetryConfigurationTest 3     0

            public Builder<T> maxAttempts(int maxAttempts) {
                if (maxAttempts < 1) {
                    throw new IllegalArgumentException(
                        "maxAttempts must be greater than or equal to 1");
                }
                this.maxAttempts = maxAttempts;
                return this;
            }

            public Builder<T> waitDuration(Duration waitDuration) {
                if (waitDuration.toMillis() >= 0) {
                    this.intervalBiFunction((attempt, either) -> waitDuration.toMillis());
                } else {
                    throw new IllegalArgumentException(
                        "waitDuration must be a positive value");
                }
                return this;
            }

            /**
             * Adds an independent random delay between zero and {@link #maxJitterDuration(Duration)}
             * to every scheduled retry, after the existing interval policy and its cap. Disabled by
             * default. This does not delay the initial call or change request execution timeouts.
             *
             * @param enabled whether additive jitter is enabled
             * @return the RetryConfig.Builder
             */
            public Builder<T> enableJitter(boolean enabled) {
                this.jitterEnabled = enabled;
                return this;
            }

            /**
             * Sets the inclusive maximum extra jitter. Required when jitter is enabled. Supplying a
             * maximum alone does not enable jitter. Durations are converted to whole milliseconds.
             *
             * @param maximum maximum extra delay, at least one millisecond and representable in milliseconds
             * @return the RetryConfig.Builder
             */
            public Builder<T> maxJitterDuration(Duration maximum) {
                Objects.requireNonNull(maximum, "maxJitterDuration");
                long millis;
                try {
                    millis = maximum.toMillis();
                } catch (ArithmeticException exception) {
                    throw new IllegalArgumentException("maxJitterDuration must be representable in milliseconds", exception);
                }
                if (millis < 1) {
                    throw new IllegalArgumentException("maxJitterDuration must be at least 1 millisecond");
                }
                this.maxJitterDuration = maximum;
                return this;
            }

            /**
             * Configures a Predicate which evaluates if an result should be retried. The Predicate must
             * return true if the result should be retried, otherwise it must return false.
             *
             * @param predicate the Predicate which evaluates if an result should be retried or not.
             * @return the RetryConfig.Builder
             */
            public Builder<T> retryOnResult(Predicate<T> predicate) {
                this.retryOnResultPredicate = predicate;
                return this;
            }

            /**
             * Configure a BiConsumer which performs post actions if a result should be retried.
             *
                "resilience4j.retry.configs.sharedConfig.writableStackTraceEnabled: false",
                "resilience4j.retry.configs.sharedConfig.waitDuration: 20ms"
            );

        @Test
        void shouldBindAdditiveJitterAndItsInheritedMaximum() {
            contextRunner.withPropertyValues(
                "resilience4j.retry.configs.sharedConfig.maxJitterDuration: 200ms",
                "resilience4j.retry.instances.jittered.baseConfig: sharedConfig",
                "resilience4j.retry.instances.jittered.enableJitter: true"
            ).run(context -> {
                assertThat(context).hasNotFailed();
                RetryConfig config = context.getBean(RetryRegistry.class).retry("jittered").getRetryConfig();
                assertThat(config.isJitterEnabled()).isTrue();
                assertThat(config.getMaxJitterDuration()).isEqualTo(Duration.ofMillis(200));
                assertThat(config.getIntervalBiFunction().apply(1, null)).isBetween(20L, 220L);
            });
        }

        @Test
        void shouldFailStartupWhenJitterIsEnabledWithoutMaximum() {
            contextRunner.withPropertyValues("resilience4j.retry.instances.jittered.enableJitter: true")
                .run(context -> assertThat(context).hasFailed().getFailure()
                    .hasRootCauseInstanceOf(IllegalArgumentException.class)
                    .hasStackTraceContaining("maxJitterDuration"));
        }

        @Test
        void testUserConfigShouldBeAbleToProvideCustomizers() {
            // Given
            contextRunner.withUserConfiguration(CustomizerConfiguration.class)
                .withPropertyValues(

    ✓ • 1.41s

## Activity

    $ $env:JAVA_HOME = 'C:/Users/Adithya/.jdks/jdk-21.0.13.1+2'
        .\gradlew.bat :resilience4j-retry:test :resilience4j-framework-common:test :resilience4j-commons-configuration:test :resilience4j-spring-boot3:test --tests '*RetryConfigBuilderTest' --tests '*SupplierRetryTest' --tests '*CompletionStageRetryTest' --tests '*CommonRetryConfigurationPropertiesTest' --tests '*CommonsConfigurationRetryConfigurationTest' --tests '*RetryAutoConfigurationCustomizerTest' --continue --no-daemon
    To honour the JVM settings for this build a single-use Daemon process will be forked. For more on this, please refer to https://docs.gradle.org/9.4.1/userguide/gradle_daemon.html#sec:disabling_the_daemon in the Gradle documentation.
    Daemon will be stopped at the end of the build
    > Task :resilience4j-core:compileJava UP-TO-DATE
    > Task :resilience4j-core:processResources NO-SOURCE
    > Task :resilience4j-core:classes UP-TO-DATE
    > Task :resilience4j-core:jar
    > Task :resilience4j-retry:compileJava UP-TO-DATE
    > Task :resilience4j-retry:processResources NO-SOURCE
    > Task :resilience4j-retry:classes UP-TO-DATE
    > Task :resilience4j-retry:jar
    > Task :resilience4j-core:compileTestFixturesJava UP-TO-DATE
    > Task :resilience4j-core:processTestFixturesResources NO-SOURCE
    > Task :resilience4j-core:testFixturesClasses UP-TO-DATE
    > Task :resilience4j-core:testFixturesJar UP-TO-DATE
    > Task :resilience4j-test:compileJava UP-TO-DATE

    > Task :resilience4j-retry:compileTestJava
    C:\Users\Adithya\OneDrive\Desktop\test\resilience4j\resilience4j-retry\src\test\java\io\github\resilience4j\retry\RetryConfigBuilderTest.java:82: warning: [deprecation] getIntervalFunction() in RetryConfig has been deprecated
                    if (config.getIntervalFunction() != null) {
                              ^
    C:\Users\Adithya\OneDrive\Desktop\test\resilience4j\resilience4j-retry\src\test\java\io\github\resilience4j\retry\RetryConfigBuilderTest.java:83: warning: [deprecation] getIntervalFunction() in RetryConfig has been deprecated
                        assertThat(config.getIntervalFunction().apply(1)).isBetween(100L, 120L);
                                         ^
    C:\Users\Adithya\OneDrive\Desktop\test\resilience4j\resilience4j-retry\src\test\java\io\github\resilience4j\retry\RetryConfigBuilderTest.java:124: warning: [deprecation] getIntervalFunction() in RetryConfig has been deprecated
            assertThat(stopped.getIntervalFunction().apply(1)).isEqualTo(-1L);
                              ^
    C:\Users\Adithya\OneDrive\Desktop\test\resilience4j\resilience4j-retry\src\test\java\io\github\resilience4j\retry\RetryConfigBuilderTest.java:128: warning: [deprecation] getIntervalFunction() in RetryConfig has been deprecated
            assertThat(large.getIntervalFunction().apply(1)).isEqualTo(Long.MAX_VALUE);
                            ^
    C:\Users\Adithya\OneDrive\Desktop\test\resilience4j\resilience4j-retry\src\test\java\io\github\resilience4j\retry\RetryConfigBuilderTest.java:139: error: cannot find symbol
            assertThat(delays).allSatisfy(delay -> assertThat(delay).isBetween(100L, 120L));
                              ^
      symbol:   method allSatisfy((delay)->a[...]120L))
      location: class AbstractLongArrayAssert<CAP#1>
      where CAP#1 is a fresh type-variable:
        CAP#1 extends AbstractLongArrayAssert<CAP#1> from capture of ?
    C:\Users\Adithya\OneDrive\Desktop\test\resilience4j\resilience4j-retry\src\test\java\io\github\resilience4j\retry\RetryConfigBuilderTest.java:215: warning: [deprecation] getIntervalFunction() in RetryConfig has been deprecated
            assertThat(retryConfig.getIntervalFunction().apply(1)).isEqualTo(100L);
                                  ^
    C:\Users\Adithya\OneDrive\Desktop\test\resilience4j\resilience4j-retry\src\test\java\io\github\resilience4j\retry\RetryConfigBuilderTest.java:336: warning: [deprecation] getIntervalFunction() in RetryConfig has been deprecated
            assertThat(config.getIntervalFunction()).isEqualTo(function);
                             ^
    C:\Users\Adithya\OneDrive\Desktop\test\resilience4j\resilience4j-retry\src\test\java\io\github\resilience4j\retry\RetryConfigBuilderTest.java:348: warning: [deprecation] getIntervalFunction() in RetryConfig has been deprecated
            assertThat(config.getIntervalFunction()).isNull();
                             ^
    C:\Users\Adithya\OneDrive\Desktop\test\resilience4j\resilience4j-retry\src\test\java\io\github\resilience4j\retry\RetryConfigBuilderTest.java:349: warning: [deprecation] getIntervalFunction() in RetryConfig has been deprecated
            assertThat(config.getIntervalFunction()).isNotEqualTo(function);
                             ^
    C:\Users\Adithya\OneDrive\Desktop\test\resilience4j\resilience4j-retry\src\test\java\io\github\resilience4j\retry\RetryConfigBuilderTest.java:357: warning: [deprecation] getIntervalFunction() in RetryConfig has been deprecated
            assertThat(retryConfig.getIntervalFunction()).isNotNull();
                                  ^
    C:\Users\Adithya\OneDrive\Desktop\test\resilience4j\resilience4j-retry\src\test\java\io\github\resilience4j\retry\RetryConfigBuilderTest.java:368: warning: [deprecation] getIntervalFunction() in RetryConfig has been deprecated
            assertThat(retryConfig.getIntervalFunction()).isNotNull();
                                  ^
    C:\Users\Adithya\OneDrive\Desktop\test\resilience4j\resilience4j-retry\src\test\java\io\github\resilience4j\retry\RetryConfigBuilderTest.java:379: warning: [deprecation] getIntervalFunction() in RetryConfig has been deprecated
            assertThat(retryConfig.getIntervalFunction()).isNull();
                                  ^
    1 error
    11 warnings

    > Task :resilience4j-retry:compileTestJava FAILED
    > Task :resilience4j-retry:processTestResources NO-SOURCE
    > Task :resilience4j-test:processResources NO-SOURCE
    > Task :resilience4j-test:classes UP-TO-DATE
    > Task :resilience4j-test:jar
    > Task :resilience4j-bulkhead:compileJava UP-TO-DATE
    > Task :resilience4j-bulkhead:processResources NO-SOURCE
    > Task :resilience4j-bulkhead:classes UP-TO-DATE
    > Task :resilience4j-bulkhead:jar
    > Task :resilience4j-circuitbreaker:compileJava UP-TO-DATE
    > Task :resilience4j-circuitbreaker:processResources NO-SOURCE
    > Task :resilience4j-circuitbreaker:classes UP-TO-DATE
    > Task :resilience4j-circuitbreaker:jar
    > Task :resilience4j-ratelimiter:compileJava UP-TO-DATE
    > Task :resilience4j-timelimiter:compileJava UP-TO-DATE
    > Task :resilience4j-micrometer:compileJava UP-TO-DATE
    > Task :resilience4j-framework-common:compileJava UP-TO-DATE
    > Task :resilience4j-framework-common:processResources NO-SOURCE
    > Task :resilience4j-framework-common:classes UP-TO-DATE
    > Task :resilience4j-micrometer:processResources NO-SOURCE
    > Task :resilience4j-micrometer:classes UP-TO-DATE
    > Task :resilience4j-ratelimiter:processResources NO-SOURCE
    > Task :resilience4j-ratelimiter:classes UP-TO-DATE
    > Task :resilience4j-ratelimiter:jar
    > Task :resilience4j-timelimiter:processResources NO-SOURCE
    > Task :resilience4j-timelimiter:classes UP-TO-DATE
    > Task :resilience4j-timelimiter:jar
    > Task :resilience4j-micrometer:jar
    > Task :resilience4j-framework-common:jar
    > Task :resilience4j-framework-common:compileTestJava UP-TO-DATE
    > Task :resilience4j-framework-common:processTestResources NO-SOURCE
    > Task :resilience4j-framework-common:testClasses UP-TO-DATE
    > Task :resilience4j-framework-common:test UP-TO-DATE
    > Task :resilience4j-commons-configuration:compileJava UP-TO-DATE
    > Task :resilience4j-commons-configuration:processResources NO-SOURCE
    > Task :resilience4j-commons-configuration:classes UP-TO-DATE
    > Task :resilience4j-commons-configuration:compileTestJava UP-TO-DATE
    > Task :resilience4j-commons-configuration:processTestResources UP-TO-DATE
    > Task :resilience4j-commons-configuration:testClasses UP-TO-DATE
    > Task :resilience4j-commons-configuration:test UP-TO-DATE
    > Task :resilience4j-annotations:compileJava UP-TO-DATE
    > Task :resilience4j-annotations:processResources NO-SOURCE
    > Task :resilience4j-annotations:classes UP-TO-DATE
    > Task :resilience4j-annotations:jar
    > Task :resilience4j-circularbuffer:compileJava UP-TO-DATE
    > Task :resilience4j-circularbuffer:processResources NO-SOURCE
    > Task :resilience4j-circularbuffer:classes UP-TO-DATE
    > Task :resilience4j-circularbuffer:jar
    > Task :resilience4j-consumer:compileJava UP-TO-DATE
    > Task :resilience4j-consumer:processResources NO-SOURCE
    > Task :resilience4j-consumer:classes UP-TO-DATE
    > Task :resilience4j-consumer:jar
    > Task :resilience4j-micrometer:compileTestFixturesJava UP-TO-DATE
    > Task :resilience4j-micrometer:processTestFixturesResources NO-SOURCE
    > Task :resilience4j-micrometer:testFixturesClasses UP-TO-DATE
    > Task :resilience4j-micrometer:testFixturesJar UP-TO-DATE
    > Task :resilience4j-reactor:compileJava UP-TO-DATE
    > Task :resilience4j-reactor:processResources NO-SOURCE
    > Task :resilience4j-reactor:classes UP-TO-DATE
    > Task :resilience4j-reactor:jar
    > Task :resilience4j-rxjava2:compileJava UP-TO-DATE
    > Task :resilience4j-rxjava2:processResources NO-SOURCE
    > Task :resilience4j-rxjava2:classes UP-TO-DATE
    > Task :resilience4j-rxjava2:jar
    > Task :resilience4j-rxjava3:compileJava UP-TO-DATE
    > Task :resilience4j-rxjava3:processResources NO-SOURCE
    > Task :resilience4j-rxjava3:classes UP-TO-DATE
    > Task :resilience4j-rxjava3:jar
    > Task :resilience4j-spring-boot3:processResources
    > Task :resilience4j-metrics:compileJava UP-TO-DATE

    > Task :resilience4j-spring6:compileJava
    C:\Users\Adithya\OneDrive\Desktop\test\resilience4j\resilience4j-spring6\src\main\java\io\github\resilience4j\spring6\fallback\FallbackMethod.java:205: warning: [deprecation] isAccessible() in AccessibleObject has been deprecated
            boolean accessible = fallback.isAccessible();
                                         ^
    1 warning

    > Task :resilience4j-spring-boot3:compileJava
    > Task :resilience4j-spring-boot3:classes

    C:\Users\Adithya\OneDrive\Desktop\test\resilience4j\resilience4j-spring-boot3\src\test\java\io\github\resilience4j\springboot3\TestThreadLocalContextPropagator.java:16: warning: [unchecked] unchecked cast> Task :resilience4j-spring-boot3:compileTestJava

            return () -> (Optional<T>) get();
                                          ^
      required: Optional<T>
      found:    Optional<Object>
      where T is a type-variable:
        T extends Object declared in class TestThreadLocalContextPropagator
    C:\Users\Adithya\OneDrive\Desktop\test\resilience4j\resilience4j-spring-boot3\src\test\java\io\github\resilience4j\springboot3\TestThreadLocalContextPropagator.java:43: warning: [unchecked] unchecked call to set(T) as a member of the raw type ThreadLocal
                threadLocal.set(context);
                               ^
      where T is a type-variable:
        T extends Object declared in class ThreadLocal
    C:\Users\Adithya\OneDrive\Desktop\test\resilience4j\resilience4j-spring-boot3\src\test\java\io\github\resilience4j\springboot3\TestThreadLocalContextPropagator.java:48: warning: [unchecked] unchecked call to set(T) as a member of the raw type ThreadLocal
                    threadLocal.set(null);
                                   ^
      where T is a type-variable:
        T extends Object declared in class ThreadLocal
    C:\Users\Adithya\OneDrive\Desktop\test\resilience4j\resilience4j-spring-boot3\src\test\java\io\github\resilience4j\springboot3\bulkhead\BulkheadAutoConfigurationTest.java:87: warning: [unchecked] unchecked cast
            Map<String, ThreadPoolBulkheadConfigCustomizer> customizerMap = (Map<String, ThreadPoolBulkheadConfigCustomizer>) getField(
                                                                                                                                      ^
      required: Map<String,ThreadPoolBulkheadConfigCustomizer>
      found:    Object
    C:\Users\Adithya\OneDrive\Desktop\test\resilience4j\resilience4j-spring-boot3\src\test\java\io\github\resilience4j\springboot3\bulkhead\BulkheadAutoConfigurationTest.java:116: warning: [unchecked] unchecked cast
            Map<String, BulkheadConfigCustomizer> customizerMap = (Map<String, BulkheadConfigCustomizer>) getField(
                                                                                                                  ^
      required: Map<String,BulkheadConfigCustomizer>
      found:    Object
    5 warnings

    > Task :resilience4j-spring-boot3:processTestResources
    > Task :resilience4j-spring-boot3:testClasses
    > Task :resilience4j-metrics:processResources NO-SOURCE
    > Task :resilience4j-metrics:classes UP-TO-DATE
    > Task :resilience4j-metrics:jar
    > Task :resilience4j-spring6:processResources NO-SOURCE
    > Task :resilience4j-spring6:classes
    > Task :resilience4j-spring6:jar
    > Task :resilience4j-spring-boot3:test


    FAILURE: Build failed with an exception.

    * What went wrong:
    Execution failed for task ':resilience4j-retry:compileTestJava'.
    > Compilation failed; see the compiler output below.
      C:\Users\Adithya\OneDrive\Desktop\test\resilience4j\resilience4j-retry\src\test\java\io\github\resilience4j\retry\RetryConfigBuilderTest.java:82: warning: [deprecation] getIntervalFunction() in RetryConfig has been deprecated
                      if (config.getIntervalFunction() != null) {
                                ^
      C:\Users\Adithya\OneDrive\Desktop\test\resilience4j\resilience4j-retry\src\test\java\io\github\resilience4j\retry\RetryConfigBuilderTest.java:83: warning: [deprecation] getIntervalFunction() in RetryConfig has been deprecated
                          assertThat(config.getIntervalFunction().apply(1)).isBetween(100L, 120L);
                                           ^
      C:\Users\Adithya\OneDrive\Desktop\test\resilience4j\resilience4j-retry\src\test\java\io\github\resilience4j\retry\RetryConfigBuilderTest.java:124: warning: [deprecation] getIntervalFunction() in RetryConfig has been deprecated
              assertThat(stopped.getIntervalFunction().apply(1)).isEqualTo(-1L);
                                ^
      C:\Users\Adithya\OneDrive\Desktop\test\resilience4j\resilience4j-retry\src\test\java\io\github\resilience4j\retry\RetryConfigBuilderTest.java:128: warning: [deprecation] getIntervalFunction() in RetryConfig has been deprecated
              assertThat(large.getIntervalFunction().apply(1)).isEqualTo(Long.MAX_VALUE);
                              ^
      C:\Users\Adithya\OneDrive\Desktop\test\resilience4j\resilience4j-retry\src\test\java\io\github\resilience4j\retry\RetryConfigBuilderTest.java:215: warning: [deprecation] getIntervalFunction() in RetryConfig has been deprecated
              assertThat(retryConfig.getIntervalFunction().apply(1)).isEqualTo(100L);
                                    ^
      C:\Users\Adithya\OneDrive\Desktop\test\resilience4j\resilience4j-retry\src\test\java\io\github\resilience4j\retry\RetryConfigBuilderTest.java:336: warning: [deprecation] getIntervalFunction() in RetryConfig has been deprecated
              assertThat(config.getIntervalFunction()).isEqualTo(function);
                               ^
      C:\Users\Adithya\OneDrive\Desktop\test\resilience4j\resilience4j-retry\src\test\java\io\github\resilience4j\retry\RetryConfigBuilderTest.java:348: warning: [deprecation] getIntervalFunction() in RetryConfig has been deprecated
              assertThat(config.getIntervalFunction()).isNull();
                               ^
      C:\Users\Adithya\OneDrive\Desktop\test\resilience4j\resilience4j-retry\src\test\java\io\github\resilience4j\retry\RetryConfigBuilderTest.java:349: warning: [deprecation] getIntervalFunction() in RetryConfig has been deprecated
              assertThat(config.getIntervalFunction()).isNotEqualTo(function);
                               ^
      C:\Users\Adithya\OneDrive\Desktop\test\resilience4j\resilience4j-retry\src\test\java\io\github\resilience4j\retry\RetryConfigBuilderTest.java:357: warning: [deprecation] getIntervalFunction() in RetryConfig has been deprecated
              assertThat(retryConfig.getIntervalFunction()).isNotNull();
                                    ^
      C:\Users\Adithya\OneDrive\Desktop\test\resilience4j\resilience4j-retry\src\test\java\io\github\resilience4j\retry\RetryConfigBuilderTest.java:368: warning: [deprecation] getIntervalFunction() in RetryConfig has been deprecated
              assertThat(retryConfig.getIntervalFunction()).isNotNull();
                                    ^
      C:\Users\Adithya\OneDrive\Desktop\test\resilience4j\resilience4j-retry\src\test\java\io\github\resilience4j\retry\RetryConfigBuilderTest.java:379: warning: [deprecation] getIntervalFunction() in RetryConfig has been deprecated
              assertThat(retryConfig.getIntervalFunction()).isNull();
                                    ^
      C:\Users\Adithya\OneDrive\Desktop\test\resilience4j\resilience4j-retry\src\test\java\io\github\resilience4j\retry\RetryConfigBuilderTest.java:139: error: cannot find symbol
              assertThat(delays).allSatisfy(delay -> assertThat(delay).isBetween(100L, 120L));
                                ^
        symbol:   method allSatisfy((delay)->a[...]120L))
        location: class AbstractLongArrayAssert<CAP#1>
        where CAP#1 is a fresh type-variable:
          CAP#1 extends AbstractLongArrayAssert<CAP#1> from capture of ?
      1 error
      11 warnings

    * Try:
    > Check your code and dependencies to fix the compilation error(s)
    > Run with --scan to get full insights from a Build Scan (powered by Develocity).

    BUILD FAILED in 1m 38s
    [Incubating] Problems report is available at: file:///C:/Users/Adithya/OneDrive/Desktop/test/resilience4j/build/reports/problems/problems-report.html

    Deprecated Gradle features were used in this build, making it incompatible with Gradle 10.

    You can use '--warning-mode all' to show the individual deprecation warnings and determine if they come from your own scripts or plugins.

    For more on this, please refer to https://docs.gradle.org/9.4.1/userguide/command_line_interface.html#sec:command_line_warnings in the Gradle documentation.
    50 actionable tasks: 24 executed, 26 up-to-date
    ✗ (1) • 1m 39s

## Activity

    $ $env:JAVA_HOME = 'C:/Users/Adithya/.jdks/jdk-21.0.13.1+2'
        .\gradlew.bat :resilience4j-retry:test :resilience4j-framework-common:test :resilience4j-commons-configuration:test :resilience4j-spring-boot3:test --tests '*RetryConfigBuilderTest' --tests '*SupplierRetryTest' --tests '*CompletionStageRetryTest' --tests '*CommonRetryConfigurationPropertiesTest' --tests '*CommonsConfigurationRetryConfigurationTest' --tests '*RetryAutoConfigurationCustomizerTest' --continue --no-daemon
    Downloading https://services.gradle.org/distributions/gradle-9.4.1-bin.zip

    Exception in thread "main" java.net.SocketException: Permission denied: getsockopt
        at java.base/sun.nio.ch.Net.pollConnect(Native Method)
        at java.base/sun.nio.ch.Net.pollConnectNow(Net.java:694)
        at java.base/sun.nio.ch.NioSocketImpl.timedFinishConnect(NioSocketImpl.java:542)
        at java.base/sun.nio.ch.NioSocketImpl.connect(NioSocketImpl.java:592)
        at java.base/java.net.SocksSocketImpl.connect(SocksSocketImpl.java:351)
        at java.base/java.net.Socket.connect(Socket.java:751)
        at java.base/sun.security.ssl.SSLSocketImpl.connect(SSLSocketImpl.java:304)
        at java.base/sun.net.NetworkClient.doConnect(NetworkClient.java:178)
        at java.base/sun.net.www.http.HttpClient.openServer(HttpClient.java:539)
        at java.base/sun.net.www.http.HttpClient.openServer(HttpClient.java:644)
        at java.base/sun.net.www.protocol.https.HttpsClient.<init>(HttpsClient.java:265)
        at java.base/sun.net.www.protocol.https.HttpsClient.New(HttpsClient.java:378)
        at java.base/sun.net.www.protocol.https.AbstractDelegateHttpsURLConnection.getNewHttpClient(AbstractDelegateHttpsURLConnection.java:196)
        at java.base/sun.net.www.protocol.http.HttpURLConnection.plainConnect0(HttpURLConnection.java:1260)
        at java.base/sun.net.www.protocol.http.HttpURLConnection.plainConnect(HttpURLConnection.java:1146)
        at java.base/sun.net.www.protocol.http.HttpURLConnection.connect(HttpURLConnection.java:1075)
        at java.base/sun.net.www.protocol.https.AbstractDelegateHttpsURLConnection.connect(AbstractDelegateHttpsURLConnection.java:181)
        at java.base/sun.net.www.protocol.http.HttpURLConnection.getInputStream0(HttpURLConnection.java:1707)
        at java.base/sun.net.www.protocol.http.HttpURLConnection.getInputStream(HttpURLConnection.java:1632)
        at java.base/java.net.HttpURLConnection.getResponseCode(HttpURLConnection.java:531)
        at java.base/sun.net.www.protocol.https.HttpsURLConnectionImpl.getResponseCode(HttpsURLConnectionImpl.java:307)
        at org.gradle.wrapper.Install.forceFetch(SourceFile:2)
        at org.gradle.wrapper.Install$1.call(SourceFile:8)
        at org.gradle.wrapper.GradleWrapperMain.lambda$prepareWrapper$0(SourceFile:23)
        at org.gradle.wrapper.GradleWrapperMain.main(SourceFile:2)
    ✗ (1) • 9.25s

## Assistant

The shared configuration, Commons parser, and Spring Boot tests passed. One new concurrency test used an assertion method unavailable in this repository’s AssertJ version; I replaced it with a simple bounds check. The affected tests are rerunning now.

## Activity

    $ $env:JAVA_HOME = 'C:/Users/Adithya/.jdks/jdk-21.0.13.1+2'
        .\gradlew.bat :resilience4j-retry:test :resilience4j-framework-common:test :resilience4j-commons-configuration:test :resilience4j-spring-boot3:test --tests '*RetryConfigBuilderTest' --tests '*SupplierRetryTest' --tests '*CompletionStageRetryTest' --tests '*CommonRetryConfigurationPropertiesTest' --tests '*CommonsConfigurationRetryConfigurationTest' --tests '*RetryAutoConfigurationCustomizerTest' --continue --no-daemon
    To honour the JVM settings for this build a single-use Daemon process will be forked. For more on this, please refer to https://docs.gradle.org/9.4.1/userguide/gradle_daemon.html#sec:disabling_the_daemon in the Gradle documentation.
    Daemon will be stopped at the end of the build
    > Task :resilience4j-core:compileJava UP-TO-DATE
    > Task :resilience4j-core:processResources NO-SOURCE
    > Task :resilience4j-core:classes UP-TO-DATE
    > Task :resilience4j-core:jar
    > Task :resilience4j-retry:compileJava UP-TO-DATE
    > Task :resilience4j-retry:processResources NO-SOURCE
    > Task :resilience4j-retry:classes UP-TO-DATE
    > Task :resilience4j-retry:jar
    > Task :resilience4j-core:compileTestFixturesJava UP-TO-DATE
    > Task :resilience4j-core:processTestFixturesResources NO-SOURCE
    > Task :resilience4j-core:testFixturesClasses UP-TO-DATE
    > Task :resilience4j-core:testFixturesJar UP-TO-DATE
    > Task :resilience4j-test:compileJava UP-TO-DATE

    > Task :resilience4j-retry:compileTestJavaC:\Users\Adithya\OneDrive\Desktop\test\resilience4j\resilience4j-retry\src\test\java\io\github\resilience4j\retry\RetryConfigBuilderTest.java:82: warning: [deprecation] getIntervalFunction() in RetryConfig has been deprecated

                    if (config.getIntervalFunction() != null) {
                              ^
    C:\Users\Adithya\OneDrive\Desktop\test\resilience4j\resilience4j-retry\src\test\java\io\github\resilience4j\retry\RetryConfigBuilderTest.java:83: warning: [deprecation] getIntervalFunction() in RetryConfig has been deprecated
                        assertThat(config.getIntervalFunction().apply(1)).isBetween(100L, 120L);
                                         ^
    C:\Users\Adithya\OneDrive\Desktop\test\resilience4j\resilience4j-retry\src\test\java\io\github\resilience4j\retry\RetryConfigBuilderTest.java:124: warning: [deprecation] getIntervalFunction() in RetryConfig has been deprecated
            assertThat(stopped.getIntervalFunction().apply(1)).isEqualTo(-1L);
                              ^
    C:\Users\Adithya\OneDrive\Desktop\test\resilience4j\resilience4j-retry\src\test\java\io\github\resilience4j\retry\RetryConfigBuilderTest.java:128: warning: [deprecation] getIntervalFunction() in RetryConfig has been deprecated
            assertThat(large.getIntervalFunction().apply(1)).isEqualTo(Long.MAX_VALUE);
                            ^
    C:\Users\Adithya\OneDrive\Desktop\test\resilience4j\resilience4j-retry\src\test\java\io\github\resilience4j\retry\RetryConfigBuilderTest.java:217: warning: [deprecation] getIntervalFunction() in RetryConfig has been deprecated
            assertThat(retryConfig.getIntervalFunction().apply(1)).isEqualTo(100L);
                                  ^
    C:\Users\Adithya\OneDrive\Desktop\test\resilience4j\resilience4j-retry\src\test\java\io\github\resilience4j\retry\RetryConfigBuilderTest.java:338: warning: [deprecation] getIntervalFunction() in RetryConfig has been deprecated
            assertThat(config.getIntervalFunction()).isEqualTo(function);
                             ^
    C:\Users\Adithya\OneDrive\Desktop\test\resilience4j\resilience4j-retry\src\test\java\io\github\resilience4j\retry\RetryConfigBuilderTest.java:350: warning: [deprecation] getIntervalFunction() in RetryConfig has been deprecated
            assertThat(config.getIntervalFunction()).isNull();
                             ^
    C:\Users\Adithya\OneDrive\Desktop\test\resilience4j\resilience4j-retry\src\test\java\io\github\resilience4j\retry\RetryConfigBuilderTest.java:351: warning: [deprecation] getIntervalFunction() in RetryConfig has been deprecated
            assertThat(config.getIntervalFunction()).isNotEqualTo(function);
                             ^
    C:\Users\Adithya\OneDrive\Desktop\test\resilience4j\resilience4j-retry\src\test\java\io\github\resilience4j\retry\RetryConfigBuilderTest.java:359: warning: [deprecation] getIntervalFunction() in RetryConfig has been deprecated
            assertThat(retryConfig.getIntervalFunction()).isNotNull();
                                  ^
    C:\Users\Adithya\OneDrive\Desktop\test\resilience4j\resilience4j-retry\src\test\java\io\github\resilience4j\retry\RetryConfigBuilderTest.java:370: warning: [deprecation] getIntervalFunction() in RetryConfig has been deprecated
            assertThat(retryConfig.getIntervalFunction()).isNotNull();
                                  ^
    C:\Users\Adithya\OneDrive\Desktop\test\resilience4j\resilience4j-retry\src\test\java\io\github\resilience4j\retry\RetryConfigBuilderTest.java:381: warning: [deprecation] getIntervalFunction() in RetryConfig has been deprecated
            assertThat(retryConfig.getIntervalFunction()).isNull();
                                  ^
    11 warnings

    > Task :resilience4j-retry:processTestResources NO-SOURCE
    > Task :resilience4j-retry:testClasses
    > Task :resilience4j-test:processResources NO-SOURCE
    > Task :resilience4j-test:classes UP-TO-DATE
    > Task :resilience4j-test:jar
    OpenJDK 64-Bit Server VM warning: Sharing is only supported for boot loader classes because bootstrap classpath has been appended
    > Task :resilience4j-retry:test
    > Task :resilience4j-bulkhead:compileJava UP-TO-DATE
    > Task :resilience4j-bulkhead:processResources NO-SOURCE
    > Task :resilience4j-bulkhead:classes UP-TO-DATE
    > Task :resilience4j-bulkhead:jar
    > Task :resilience4j-circuitbreaker:compileJava UP-TO-DATE
    > Task :resilience4j-circuitbreaker:processResources NO-SOURCE
    > Task :resilience4j-circuitbreaker:classes UP-TO-DATE
    > Task :resilience4j-circuitbreaker:jar
    > Task :resilience4j-ratelimiter:compileJava UP-TO-DATE
    > Task :resilience4j-timelimiter:compileJava UP-TO-DATE
    > Task :resilience4j-micrometer:compileJava UP-TO-DATE
    > Task :resilience4j-framework-common:compileJava UP-TO-DATE
    > Task :resilience4j-framework-common:processResources NO-SOURCE
    > Task :resilience4j-framework-common:classes UP-TO-DATE
    > Task :resilience4j-micrometer:processResources NO-SOURCE
    > Task :resilience4j-micrometer:classes UP-TO-DATE
    > Task :resilience4j-ratelimiter:processResources NO-SOURCE
    > Task :resilience4j-ratelimiter:classes UP-TO-DATE
    > Task :resilience4j-ratelimiter:jar
    > Task :resilience4j-timelimiter:processResources NO-SOURCE
    > Task :resilience4j-timelimiter:classes UP-TO-DATE
    > Task :resilience4j-timelimiter:jar
    > Task :resilience4j-micrometer:jar
    > Task :resilience4j-framework-common:jar
    > Task :resilience4j-framework-common:compileTestJava UP-TO-DATE
    > Task :resilience4j-framework-common:processTestResources NO-SOURCE
    > Task :resilience4j-framework-common:testClasses UP-TO-DATE
    > Task :resilience4j-framework-common:test UP-TO-DATE
    > Task :resilience4j-commons-configuration:compileJava UP-TO-DATE
    > Task :resilience4j-commons-configuration:processResources NO-SOURCE
    > Task :resilience4j-commons-configuration:classes UP-TO-DATE
    > Task :resilience4j-commons-configuration:compileTestJava UP-TO-DATE
    > Task :resilience4j-commons-configuration:processTestResources UP-TO-DATE
    > Task :resilience4j-commons-configuration:testClasses UP-TO-DATE
    > Task :resilience4j-commons-configuration:test UP-TO-DATE
    > Task :resilience4j-annotations:compileJava UP-TO-DATE
    > Task :resilience4j-annotations:processResources NO-SOURCE
    > Task :resilience4j-annotations:classes UP-TO-DATE
    > Task :resilience4j-annotations:jar
    > Task :resilience4j-circularbuffer:compileJava UP-TO-DATE
    > Task :resilience4j-circularbuffer:processResources NO-SOURCE
    > Task :resilience4j-circularbuffer:classes UP-TO-DATE
    > Task :resilience4j-circularbuffer:jar
    > Task :resilience4j-consumer:compileJava UP-TO-DATE
    > Task :resilience4j-consumer:processResources NO-SOURCE
    > Task :resilience4j-consumer:classes UP-TO-DATE
    > Task :resilience4j-consumer:jar
    > Task :resilience4j-micrometer:compileTestFixturesJava UP-TO-DATE
    > Task :resilience4j-micrometer:processTestFixturesResources NO-SOURCE
    > Task :resilience4j-micrometer:testFixturesClasses UP-TO-DATE
    > Task :resilience4j-micrometer:testFixturesJar UP-TO-DATE
    > Task :resilience4j-reactor:compileJava UP-TO-DATE
    > Task :resilience4j-reactor:processResources NO-SOURCE
    > Task :resilience4j-reactor:classes UP-TO-DATE
    > Task :resilience4j-reactor:jar
    > Task :resilience4j-rxjava2:compileJava UP-TO-DATE
    > Task :resilience4j-rxjava2:processResources NO-SOURCE
    > Task :resilience4j-rxjava2:classes UP-TO-DATE
    > Task :resilience4j-rxjava2:jar
    > Task :resilience4j-rxjava3:compileJava UP-TO-DATE
    > Task :resilience4j-rxjava3:processResources NO-SOURCE
    > Task :resilience4j-rxjava3:classes UP-TO-DATE
    > Task :resilience4j-rxjava3:jar
    > Task :resilience4j-spring-boot3:processResources UP-TO-DATE
    > Task :resilience4j-metrics:compileJava UP-TO-DATE
    > Task :resilience4j-spring6:compileJava UP-TO-DATE
    > Task :resilience4j-spring-boot3:compileJava UP-TO-DATE
    > Task :resilience4j-spring-boot3:classes UP-TO-DATE
    > Task :resilience4j-spring-boot3:compileTestJava UP-TO-DATE
    > Task :resilience4j-spring-boot3:processTestResources UP-TO-DATE
    > Task :resilience4j-spring-boot3:testClasses UP-TO-DATE
    > Task :resilience4j-metrics:processResources NO-SOURCE
    > Task :resilience4j-metrics:classes UP-TO-DATE
    > Task :resilience4j-metrics:jar
    > Task :resilience4j-spring6:processResources NO-SOURCE
    > Task :resilience4j-spring6:classes UP-TO-DATE
    > Task :resilience4j-spring6:jar
    > Task :resilience4j-spring-boot3:test UP-TO-DATE

    [Incubating] Problems report is available at: file:///C:/Users/Adithya/OneDrive/Desktop/test/resilience4j/build/reports/problems/problems-report.html

    Deprecated Gradle features were used in this build, making it incompatible with Gradle 10.

    You can use '--warning-mode all' to show the individual deprecation warnings and determine if they come from your own scripts or plugins.

    For more on this, please refer to https://docs.gradle.org/9.4.1/userguide/command_line_interface.html#sec:command_line_warnings in the Gradle documentation.

    BUILD SUCCESSFUL in 56s
    51 actionable tasks: 19 executed, 32 up-to-date
    Consider enabling configuration cache to speed up this build: https://docs.gradle.org/9.4.1/userguide/configuration_cache_enabling.html
    ✓ • 56.80s

## Assistant

The affected tests now pass with JDK 21, including Spring Boot binding and retries after both exceptions and unsuccessful results. I’ll finish by checking the diff and test reports for the final summary.

## Activity

    $ git diff --check
        $retryTestFiles = @('resilience4j-retry/build/test-results/test/TEST-*.xml', 'resilience4j-framework-common/build/test-results/test/TEST-*CommonRetryConfigurationPropertiesTest.xml', 'resilience4j-commons-configuration/build/test-results/test/TEST-*CommonsConfigurationRetryConfigurationTest.xml', 'resilience4j-spring-boot3/build/test-results/test/TEST-*RetryAutoConfigurationCustomizerTest.xml')
        $retryTestSummaries = foreach ($retryTestPattern in $retryTestFiles) { Get-ChildItem $retryTestPattern | ForEach-Object { [xml]$retryTestReport = Get-Content -LiteralPath $_.FullName; [pscustomobject]@{Suite=$retryTestReport.testsuite.name; Tests=[int]$retryTestReport.testsuite.tests; Failures=[int]$retryTestReport.testsuite.failures; Errors=[int]$retryTestReport.testsuite.errors} } }
        $retryTestSummaries | Format-Table -AutoSize
        $retryTestSummaries | Measure-Object Tests,Failures,Errors -Sum | Select-Object Property,Sum
        git status --short
        rg -n 'Retry jitter for concurrent|enableJitter\(boolean|public Duration getMaxJitterDuration|private static long addJitter' README.adoc resilience4j-retry/src/main/java/io/github/resilience4j/retry/RetryConfig.java

    Suite                                                                                                   Tests Failures
    -----                                                                                                   ----- --------
    io.github.resilience4j.retry.event.RetryEventTest                                                           8        0
    io.github.resilience4j.retry.internal.CallableTest                                                          3        0
    io.github.resilience4j.retry.internal.CompletionStageRetryTest                                             16        0
    io.github.resilience4j.retry.internal.ConsumerRetryTest                                                    12        0
    io.github.resilience4j.retry.internal.EventPublisherTest                                                    4        0
    io.github.resilience4j.retry.internal.InMemoryRetryRegistryTest                                             1        0
    io.github.resilience4j.retry.internal.RetryThreadModeTest                                                   4        0
    io.github.resilience4j.retry.internal.RunnableRetryTest                                                     8        0
    io.github.resilience4j.retry.internal.SupplierRetryTest                                                    27        0
    io.github.resilience4j.retry.MaxRetriesExceededTest                                                         1        0
    io.github.resilience4j.retry.RetryConfigBuilderTest                                                        29        0
    io.github.resilience4j.retry.RetryEventPublisherTest                                                        5        0
    io.github.resilience4j.retry.RetryRegistryTest                                                             30        0
    io.github.resilience4j.common.retry.configuration.CommonRetryConfigurationPropertiesTest                   24        0
    io.github.resilience4j.commons.configuration.retry.configure.CommonsConfigurationRetryConfigurationTest     3        0
    io.github.resilience4j.springboot3.retry.autoconfigure.RetryAutoConfigurationCustomizerTest                 5        0


     M README.adoc
     M resilience4j-commons-configuration/src/main/java/io/github/resilience4j/commons/configuration/retry/configure/CommonsConfigurationRetryConfiguration.java
     M resilience4j-commons-configuration/src/test/java/io/github/resilience4j/commons/configuration/retry/configure/CommonsConfigurationRetryConfigurationTest.java
     M resilience4j-framework-common/src/main/java/io/github/resilience4j/common/retry/configuration/CommonRetryConfigurationProperties.java
     M resilience4j-framework-common/src/test/java/io/github/resilience4j/common/retry/configuration/CommonRetryConfigurationPropertiesTest.java
     M resilience4j-retry/src/main/java/io/github/resilience4j/retry/RetryConfig.java
     M resilience4j-retry/src/test/java/io/github/resilience4j/retry/RetryConfigBuilderTest.java
     M resilience4j-retry/src/test/java/io/github/resilience4j/retry/internal/CompletionStageRetryTest.java
     M resilience4j-retry/src/test/java/io/github/resilience4j/retry/internal/SupplierRetryTest.java
     M resilience4j-spring-boot3/src/test/java/io/github/resilience4j/springboot3/retry/autoconfigure/RetryAutoConfigurationCustomizerTest.java
    README.adoc:459:==== Retry jitter for concurrent traffic
    resilience4j-retry/src/main/java/io/github/resilience4j/retry/RetryConfig.java:135:    public Duration getMaxJitterDuration() {
    resilience4j-retry/src/main/java/io/github/resilience4j/retry/RetryConfig.java:167:    private static long addJitter(long interval, long maximum) {
    resilience4j-retry/src/main/java/io/github/resilience4j/retry/RetryConfig.java:299:        public Builder<T> enableJitter(boolean enabled) {
    Property    Sum
    --------    ---
    Tests    180.00
    Failures   0.00
    Errors     0.00

    ✓ • 1.27s

## Assistant

Implemented optional additive jitter:

```java
.enableJitter(true)
.maxJitterDuration(Duration.ofMillis(200))
```

Each retry adds 0–200 ms to its existing delay. Enabling jitter without a valid maximum fails configuration.

Added framework configuration support, inheritance, concurrency tests, and [documentation](C:/Users/Adithya/OneDrive/Desktop/test/resilience4j/README.adoc:459).

Affected tests pass with JDK 21; `git diff --check` passes.

## User

add your investigation into the repo as a commit as a markdown file with all the prompts and outputs

## Assistant

I’ll add a Markdown record of the investigation, the conversation’s prompts and responses, and the implementation and test results. I’ll commit that document separately from the pending code changes.

## Activity

    $ git status --short; git log -3 --oneline; rg --files -g AGENTS.md -g '*.md' -g '*CONTRIBUT*' -g '!**/build/**' -g '!**/.gradle/**' | Select-Object -First 45; Get-ChildItem -Directory | Select-Object -First 12 Name; git diff --stat
    5124242c Retry with jitter addition for retry configuration
    eaefa193 Retry Ocnfiguration improvements
    aa9aacb8 Issue #2567: Fixed README grammar, terminology, and clarity (#2568)
    CONTRIBUTING.adoc

    Name
    ----
    .github
    .gradle
    .idea
    .kotlin
    .vscode
    build
    gradle
    resilience4j-all
    resilience4j-annotations
    resilience4j-bom
    resilience4j-bulkhead
    resilience4j-cache

    ✓ • 1.03s

## User

stop once

## Assistant

Stopped. No Markdown file or commit has been created.
