package eu.tillor.sdk.internal;

import java.time.Duration;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;

/** Parses a Retry-After header: seconds or an HTTP date. */
public final class RetryAfter {
    private RetryAfter() {}

    public static Duration parse(String value) {
        if (value == null || value.isBlank()) return null;
        try {
            double seconds = Double.parseDouble(value.trim());
            return Duration.ofMillis((long) Math.max(0, seconds * 1000));
        } catch (NumberFormatException ignored) {
            // Not a number: try a date.
        }
        try {
            Duration wait = Duration.between(ZonedDateTime.now(), ZonedDateTime.parse(value.trim(), DateTimeFormatter.RFC_1123_DATE_TIME));
            return wait.isNegative() ? Duration.ZERO : wait;
        } catch (RuntimeException e) {
            return null;
        }
    }
}
