package eu.tillor.sdk.generated.orgs.item.connector;

import com.microsoft.kiota.BaseRequestBuilder;
import com.microsoft.kiota.RequestAdapter;
import eu.tillor.sdk.generated.orgs.item.connector.credentials.CredentialsRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.connector.pendingpush.PendingPushRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.connector.resetcache.ResetCacheRequestBuilder;
import java.util.HashMap;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /orgs/{organizationId}/connector
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class ConnectorRequestBuilder extends BaseRequestBuilder {
    /**
     * The credentials property
     * @return a {@link CredentialsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public CredentialsRequestBuilder credentials() {
        return new CredentialsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The pendingPush property
     * @return a {@link PendingPushRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public PendingPushRequestBuilder pendingPush() {
        return new PendingPushRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The resetCache property
     * @return a {@link ResetCacheRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ResetCacheRequestBuilder resetCache() {
        return new ResetCacheRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Instantiates a new {@link ConnectorRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public ConnectorRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/connector", pathParameters);
    }
    /**
     * Instantiates a new {@link ConnectorRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public ConnectorRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/connector", rawUrl);
    }
}
