package eu.tillor.sdk.generated.orgs.item.realtime;

import com.microsoft.kiota.BaseRequestBuilder;
import com.microsoft.kiota.RequestAdapter;
import eu.tillor.sdk.generated.orgs.item.realtime.subscribe.SubscribeRequestBuilder;
import java.util.HashMap;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /orgs/{organizationId}/realtime
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class RealtimeRequestBuilder extends BaseRequestBuilder {
    /**
     * The subscribe property
     * @return a {@link SubscribeRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public SubscribeRequestBuilder subscribe() {
        return new SubscribeRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Instantiates a new {@link RealtimeRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public RealtimeRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/realtime", pathParameters);
    }
    /**
     * Instantiates a new {@link RealtimeRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public RealtimeRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/realtime", rawUrl);
    }
}
