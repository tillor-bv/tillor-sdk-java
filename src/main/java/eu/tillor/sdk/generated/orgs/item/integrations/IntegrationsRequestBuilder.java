package eu.tillor.sdk.generated.orgs.item.integrations;

import com.microsoft.kiota.BaseRequestBuilder;
import com.microsoft.kiota.RequestAdapter;
import eu.tillor.sdk.generated.orgs.item.integrations.voys.VoysRequestBuilder;
import java.util.HashMap;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /orgs/{organizationId}/integrations
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class IntegrationsRequestBuilder extends BaseRequestBuilder {
    /**
     * The voys property
     * @return a {@link VoysRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public VoysRequestBuilder voys() {
        return new VoysRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Instantiates a new {@link IntegrationsRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public IntegrationsRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/integrations", pathParameters);
    }
    /**
     * Instantiates a new {@link IntegrationsRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public IntegrationsRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/integrations", rawUrl);
    }
}
