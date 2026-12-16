package eu.tillor.sdk;

/** How to authenticate: an API key, a fixed access token or a credential provider. */
public record TillorCredentials(String apiKey, String accessToken, CredentialProvider provider) {
    public static TillorCredentials apiKey(String apiKey) {
        return new TillorCredentials(apiKey, null, null);
    }

    public static TillorCredentials accessToken(String accessToken) {
        return new TillorCredentials(null, accessToken, null);
    }

    public static TillorCredentials provider(CredentialProvider provider) {
        return new TillorCredentials(null, null, provider);
    }

    boolean isEmpty() {
        return apiKey == null && accessToken == null && provider == null;
    }
}
