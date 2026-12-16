package eu.tillor.sdk;

import java.time.Duration;

/** Observe every request; a hook that throws does not break the request. Every event carries the organization. */
public interface TillorHooks {
    record RequestEvent(String method, String url, String organizationId, int attempt) {}

    record ResponseEvent(String method, String url, String organizationId, int attempt, int status, Duration duration) {}

    record RetryEvent(String method, String url, String organizationId, int attempt, Duration delay, String reason) {}

    default void onRequest(RequestEvent event) {}

    default void onResponse(ResponseEvent event) {}

    default void onRetry(RetryEvent event) {}

    TillorHooks NONE = new TillorHooks() {};
}
