package eu.tillor.sdk;

import java.time.Instant;

/** A bearer token and the moment it expires (null: until the API answers 401). */
public record AccessToken(String token, Instant expiresAt) {
    /** A token without a known expiry. */
    public static AccessToken of(String token) {
        return new AccessToken(token, null);
    }
}
