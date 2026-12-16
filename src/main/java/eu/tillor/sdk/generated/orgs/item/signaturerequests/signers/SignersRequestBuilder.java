package eu.tillor.sdk.generated.orgs.item.signaturerequests.signers;

import com.microsoft.kiota.BaseRequestBuilder;
import com.microsoft.kiota.RequestAdapter;
import eu.tillor.sdk.generated.orgs.item.signaturerequests.signers.item.WithSignerItemRequestBuilder;
import java.util.HashMap;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /orgs/{organizationId}/signature-requests/signers
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class SignersRequestBuilder extends BaseRequestBuilder {
    /**
     * Gets an item from the eu.tillor.sdk.generated.orgs.item.signatureRequests.signers.item collection
     * @param signerId Unique identifier of the item
     * @return a {@link WithSignerItemRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public WithSignerItemRequestBuilder bySignerId(@jakarta.annotation.Nonnull final String signerId) {
        Objects.requireNonNull(signerId);
        final HashMap<String, Object> urlTplParams = new HashMap<String, Object>(this.pathParameters);
        urlTplParams.put("signerId", signerId);
        return new WithSignerItemRequestBuilder(urlTplParams, requestAdapter);
    }
    /**
     * Instantiates a new {@link SignersRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public SignersRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/signature-requests/signers", pathParameters);
    }
    /**
     * Instantiates a new {@link SignersRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public SignersRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/signature-requests/signers", rawUrl);
    }
}
