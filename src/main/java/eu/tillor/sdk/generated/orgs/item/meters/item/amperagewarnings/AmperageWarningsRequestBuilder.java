package eu.tillor.sdk.generated.orgs.item.meters.item.amperagewarnings;

import com.microsoft.kiota.BaseRequestBuilder;
import com.microsoft.kiota.RequestAdapter;
import eu.tillor.sdk.generated.orgs.item.meters.item.amperagewarnings.reset.ResetRequestBuilder;
import java.util.HashMap;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /orgs/{organizationId}/meters/{meterId}/amperage-warnings
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class AmperageWarningsRequestBuilder extends BaseRequestBuilder {
    /**
     * The reset property
     * @return a {@link ResetRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ResetRequestBuilder reset() {
        return new ResetRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Instantiates a new {@link AmperageWarningsRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public AmperageWarningsRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/meters/{meterId}/amperage-warnings", pathParameters);
    }
    /**
     * Instantiates a new {@link AmperageWarningsRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public AmperageWarningsRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/meters/{meterId}/amperage-warnings", rawUrl);
    }
}
