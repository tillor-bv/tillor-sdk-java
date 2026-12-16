package eu.tillor.sdk;

/**
 * Returns the access token for an organization. Called per request; the SDK caches the result until
 * {@link AccessToken#expiresAt()}, and calls it again with {@code forceRefresh} when the API answers 401.
 * Called from the request thread; it may block.
 */
@FunctionalInterface
public interface CredentialProvider {
    AccessToken get(String organizationId, boolean forceRefresh) throws Exception;
}
