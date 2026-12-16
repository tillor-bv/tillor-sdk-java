package eu.tillor.sdk;

import java.time.Duration;

/**
 * Retry policy for 429, 5xx and network errors on idempotent calls.
 *
 * @param maxRetries    retries after the first try; 0 turns retries off
 * @param baseDelay     first backoff delay; it doubles per retry, with full jitter
 * @param maxDelay      upper bound for one backoff delay
 * @param maxRetryAfter a Retry-After longer than this fails at once instead of waiting
 */
public record RetryOptions(int maxRetries, Duration baseDelay, Duration maxDelay, Duration maxRetryAfter) {
    public static final RetryOptions DEFAULT = new RetryOptions(3, Duration.ofMillis(500), Duration.ofSeconds(30), Duration.ofSeconds(60));
}
