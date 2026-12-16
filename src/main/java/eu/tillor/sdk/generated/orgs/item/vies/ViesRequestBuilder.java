package eu.tillor.sdk.generated.orgs.item.vies;

import com.microsoft.kiota.BaseRequestBuilder;
import com.microsoft.kiota.RequestAdapter;
import eu.tillor.sdk.generated.orgs.item.vies.validate.ValidateRequestBuilder;
import java.util.HashMap;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /orgs/{organizationId}/vies
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class ViesRequestBuilder extends BaseRequestBuilder {
    /**
     * The validate property
     * @return a {@link ValidateRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ValidateRequestBuilder validate() {
        return new ValidateRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Instantiates a new {@link ViesRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public ViesRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/vies", pathParameters);
    }
    /**
     * Instantiates a new {@link ViesRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public ViesRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/vies", rawUrl);
    }
}
