package eu.tillor.sdk;

/** The request never got an HTTP response: DNS, connection, TLS or timeout. */
public final class TillorConnectionException extends TillorException {
    private final String organizationId;
    private final boolean timedOut;

    public TillorConnectionException(String message, Throwable cause, String organizationId, boolean timedOut) {
        super(message, cause);
        this.organizationId = organizationId;
        this.timedOut = timedOut;
    }

    /** The organization the request was for, when it was scoped to one. */
    public String getOrganizationId() {
        return organizationId;
    }

    /** True when the request timed out (after all retries). */
    public boolean isTimedOut() {
        return timedOut;
    }
}
