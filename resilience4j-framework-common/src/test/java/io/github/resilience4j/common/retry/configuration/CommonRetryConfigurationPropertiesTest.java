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
    void jitterShouldInheritMaximumAndAllowExplicitDisabling() {
        CommonRetryConfigurationProperties properties = new CommonRetryConfigurationProperties();
        properties.getConfigs().put("default", new InstanceProperties().setWaitDuration(Duration.ofMillis(100))
            .setMaxJitterDuration(Duration.ofMillis(20)));
        InstanceProperties instance = new InstanceProperties().setEnableJitter(true);
        RetryConfig enabled = createConfig(properties, instance);
        assertThat(enabled.isJitterEnabled()).isTrue();
        assertThat(enabled.getMaxJitterDuration()).isEqualTo(Duration.ofMillis(20));
        assertThat(enabled.getIntervalBiFunction().apply(1, null)).isBetween(100L, 120L);
        properties.getConfigs().put("base", new InstanceProperties().setEnableJitter(true));
        instance.setBaseConfig("base").setMaxJitterDuration(Duration.ofMillis(5));
        assertThat(createConfig(properties, instance).getMaxJitterDuration()).isEqualTo(Duration.ofMillis(5));
        instance.setEnableJitter(false);
        assertThat(createConfig(properties, instance).getIntervalBiFunction().apply(1, null)).isEqualTo(100L);
    }

    @Test
    void jitterShouldRequireMaximumAndValidateSuppliedDurations() {
        CommonRetryConfigurationProperties properties = new CommonRetryConfigurationProperties();
        assertThatThrownBy(() -> createConfig(properties, new InstanceProperties().setEnableJitter(true)))
            .isInstanceOf(IllegalArgumentException.class).hasMessageContaining("maxJitterDuration");
        for (Duration maximum : new Duration[] { Duration.ZERO, Duration.ofNanos(-1),
            Duration.ofNanos(999999), Duration.ofSeconds(Long.MAX_VALUE) }) {
            assertThatThrownBy(() -> new InstanceProperties().setMaxJitterDuration(maximum))
                .isInstanceOf(IllegalArgumentException.class).hasMessageContaining("maxJitterDuration");
        }
        assertThatThrownBy(() -> new InstanceProperties().setMaxJitterDuration(null))
            .isInstanceOf(NullPointerException.class).hasMessage("maxJitterDuration");
    }

    @Test
    void jitterShouldPreserveCustomPoliciesAndAllowCustomizerOverrides() {
        CommonRetryConfigurationProperties properties = new CommonRetryConfigurationProperties();
        InstanceProperties base = new InstanceProperties();
        base.setIntervalBiFunction(FixedInterval.class);
        properties.getConfigs().put("base", base);
        InstanceProperties instance = new InstanceProperties().setBaseConfig("base").setEnableJitter(true)
            .setMaxJitterDuration(Duration.ofMillis(20));
        assertThat(createConfig(properties, instance).getIntervalBiFunction().apply(1, null)).isBetween(42L, 62L);
        RetryConfig disabled = properties.createRetryConfig("service", new CompositeCustomizer<>(List.of(
            RetryConfigCustomizer.of("service", builder -> builder.enableJitter(false)))));
        assertThat(disabled.isJitterEnabled()).isFalse();
        assertThat(disabled.getIntervalBiFunction().apply(1, null)).isEqualTo(42L);
    }

    @Test
    void shouldRejectNonFiniteNumericProperties() {
        InstanceProperties properties = new InstanceProperties();
        for (double value : new double[] { Double.NaN, Double.NEGATIVE_INFINITY, Double.POSITIVE_INFINITY }) {
            assertThatThrownBy(() -> properties.setExponentialBackoffMultiplier(value))
                .isInstanceOf(IllegalArgumentException.class).hasMessageContaining("exponentialBackoffMultiplier");
            assertThatThrownBy(() -> properties.setRandomizedWaitFactor(value))
                .isInstanceOf(IllegalArgumentException.class).hasMessageContaining("randomizedWaitFactor");
        }
        assertThatThrownBy(() -> properties.setExponentialBackoffMultiplier(null))
            .isInstanceOf(NullPointerException.class).hasMessage("exponentialBackoffMultiplier");
        assertThatThrownBy(() -> properties.setRandomizedWaitFactor(null))
            .isInstanceOf(NullPointerException.class).hasMessage("randomizedWaitFactor");
        assertThat(properties.setExponentialBackoffMultiplier(0.5).getExponentialBackoffMultiplier()).isEqualTo(0.5);
    }

    @Test
    void shouldUseDefaultDurationWhenBackoffIsEnabled() {
        InstanceProperties instance = new InstanceProperties().setEnableExponentialBackoff(true);
        RetryConfig config = createConfig(new CommonRetryConfigurationProperties(), instance);
        assertThat(config.getIntervalBiFunction().apply(1, null)).isEqualTo(500L);
        assertThat(config.getIntervalBiFunction().apply(2, null)).isEqualTo(750L);
    }

    @Test
    void shouldHonorMaximumWithoutExplicitMultiplierOrFactor() {
        for (boolean randomized : new boolean[] { false, true }) {
            InstanceProperties instance = new InstanceProperties().setWaitDuration(Duration.ofMillis(100))
                .setEnableExponentialBackoff(true).setEnableRandomizedWait(randomized)
                .setExponentialMaxWaitDuration(Duration.ofMillis(50));
            assertThat(createConfig(new CommonRetryConfigurationProperties(), instance)
                .getIntervalBiFunction().apply(10, null)).isEqualTo(50L);
        }
    }

    @Test
    void shouldHonorRandomizationFactorWithoutExplicitMultiplier() {
        InstanceProperties instance = new InstanceProperties().setWaitDuration(Duration.ofMillis(100))
            .setEnableExponentialBackoff(true).setEnableRandomizedWait(true).setRandomizedWaitFactor(0.0);
        assertThat(createConfig(new CommonRetryConfigurationProperties(), instance)
            .getIntervalBiFunction().apply(2, null)).isEqualTo(150L);
    }

    @Test
    void shouldResolveInheritedDelayParametersWithoutMutatingProperties() {
        CommonRetryConfigurationProperties properties = new CommonRetryConfigurationProperties();
        InstanceProperties base = new InstanceProperties().setWaitDuration(Duration.ofMillis(100))
            .setEnableExponentialBackoff(true).setEnableRandomizedWait(true).setRandomizedWaitFactor(0.0);
        properties.getConfigs().put("base", base);
        InstanceProperties instance = new InstanceProperties().setBaseConfig("base")
            .setExponentialBackoffMultiplier(2.0);
        assertThat(createConfig(properties, instance).getIntervalBiFunction().apply(2, null)).isEqualTo(200L);
        instance.setWaitDuration(Duration.ofMillis(300));
        assertThat(createConfig(properties, instance).getIntervalBiFunction().apply(2, null)).isEqualTo(600L);
        assertThat(instance.getEnableRandomizedWait()).isNull();
        assertThat(instance.getRandomizedWaitFactor()).isNull();
        assertThat(base.getWaitDuration()).isEqualTo(Duration.ofMillis(100));
    }

    @Test
    void shouldResolveDefaultPolicyAndAllowDisablingInheritedBackoff() {
        CommonRetryConfigurationProperties properties = new CommonRetryConfigurationProperties();
        properties.getConfigs().put("default", new InstanceProperties().setWaitDuration(Duration.ofMillis(100))
            .setEnableExponentialBackoff(true).setExponentialBackoffMultiplier(2.0));
        InstanceProperties instance = new InstanceProperties().setExponentialMaxWaitDuration(Duration.ofMillis(150));
        assertThat(createConfig(properties, instance).getIntervalBiFunction().apply(2, null)).isEqualTo(150L);
        instance.setEnableExponentialBackoff(false);
        assertThat(createConfig(properties, instance).getIntervalBiFunction().apply(2, null)).isEqualTo(100L);
    }

    @Test
    void shouldRejectDirectIndirectAndDefaultFallbackCycles() {
        CommonRetryConfigurationProperties properties = new CommonRetryConfigurationProperties();
        properties.getConfigs().put("a", new InstanceProperties().setBaseConfig("a"));
        assertThatThrownBy(() -> createConfig(properties, new InstanceProperties().setBaseConfig("a")))
            .isInstanceOf(IllegalArgumentException.class).hasMessageContaining("a -> a");
        properties.getConfigs().put("a", new InstanceProperties().setBaseConfig("b"));
        properties.getConfigs().put("b", new InstanceProperties().setBaseConfig("a"));
        assertThatThrownBy(() -> createConfig(properties, new InstanceProperties().setBaseConfig("a")))
            .isInstanceOf(IllegalArgumentException.class).hasMessageContaining("a -> b -> a");
        properties.getConfigs().clear();
        properties.getConfigs().put("default", new InstanceProperties().setBaseConfig("a"));
        properties.getConfigs().put("a", new InstanceProperties());
        assertThatThrownBy(() -> createConfig(properties, new InstanceProperties()))
            .isInstanceOf(IllegalArgumentException.class).hasMessageContaining("default -> a -> default");
    }

    @Test
    void shouldAllowSharedBasesAndInstanceNamesMatchingConfigNames() {
        CommonRetryConfigurationProperties properties = new CommonRetryConfigurationProperties();
        properties.getConfigs().put("service", new InstanceProperties().setWaitDuration(Duration.ofMillis(100)));
        for (String name : List.of("service", "other")) {
            properties.getInstances().put(name, new InstanceProperties().setBaseConfig("service"));
            assertThat(properties.createRetryConfig(name, new CompositeCustomizer<>(List.of()))
                .getIntervalBiFunction().apply(1, null)).isEqualTo(100L);
        }
        assertThatThrownBy(() -> createConfig(properties, new InstanceProperties().setBaseConfig("missing")))
            .isInstanceOf(ConfigurationNotFoundException.class);
    }

    @Test
    void shouldPreserveCustomFunctionPrecedenceAndAllowChildDelayOverrides() {
        CommonRetryConfigurationProperties properties = new CommonRetryConfigurationProperties();
        InstanceProperties base = new InstanceProperties();
        base.setIntervalBiFunction(FixedInterval.class);
        properties.getConfigs().put("base", base);
        InstanceProperties instance = new InstanceProperties().setBaseConfig("base");
        assertThat(createConfig(properties, instance).getIntervalBiFunction().apply(1, null)).isEqualTo(42L);
        instance.setWaitDuration(Duration.ofMillis(100));
        assertThat(createConfig(properties, instance).getIntervalBiFunction().apply(1, null)).isEqualTo(100L);
        instance.setIntervalBiFunction(FixedInterval.class);
        assertThat(createConfig(properties, instance).getIntervalBiFunction().apply(1, null)).isEqualTo(42L);
    }

    @Test
    void shouldApplyCustomizerAfterResolvedPolicy() {
        CommonRetryConfigurationProperties properties = new CommonRetryConfigurationProperties();
        properties.getConfigs().put("base", new InstanceProperties().setEnableExponentialBackoff(true));
        properties.getInstances().put("service", new InstanceProperties().setBaseConfig("base"));
        CompositeCustomizer<RetryConfigCustomizer> customizers = new CompositeCustomizer<>(List.of(
            RetryConfigCustomizer.of("base", builder -> builder.waitDuration(Duration.ofMillis(75))),
            RetryConfigCustomizer.of("service", builder -> builder.waitDuration(Duration.ofMillis(25)))));
        assertThat(properties.createRetryConfig("service", customizers)
            .getIntervalBiFunction().apply(2, null)).isEqualTo(25L);
        assertThat(properties.createRetryConfig("base", customizers)
            .getIntervalBiFunction().apply(2, null)).isEqualTo(75L);
        properties.getInstances().put("other", new InstanceProperties().setBaseConfig("base"));
        assertThat(properties.createRetryConfig("other", customizers)
            .getIntervalBiFunction().apply(2, null)).isEqualTo(75L);
    }

    private RetryConfig createConfig(CommonRetryConfigurationProperties properties, InstanceProperties instance) {
        properties.getInstances().put("service", instance);
        return properties.createRetryConfig("service", new CompositeCustomizer<>(List.of()));
    }

    public static class FixedInterval implements IntervalBiFunction<Object> {
        @Override
        public Long apply(Integer attempt, Either<Throwable, Object> result) {
            return 42L;
        }
    }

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
