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

        @Nullable
        private Boolean enableJitter;

        @Nullable
        private Duration maxJitterDuration;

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
        public Boolean getEnableJitter() {
            return enableJitter;
        }

        public InstanceProperties setEnableJitter(Boolean enableJitter) {
            this.enableJitter = enableJitter;
            return this;
        }

        @Nullable
        public Duration getMaxJitterDuration() {
            return maxJitterDuration;
        }

        public InstanceProperties setMaxJitterDuration(Duration maxJitterDuration) {
            // Reuse core validation, including millisecond precision and overflow checks.
            RetryConfig.custom().maxJitterDuration(maxJitterDuration);
            this.maxJitterDuration = maxJitterDuration;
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
