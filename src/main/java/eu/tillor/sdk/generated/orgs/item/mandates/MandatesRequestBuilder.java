package eu.tillor.sdk.generated.orgs.item.mandates;

import com.microsoft.kiota.BaseRequestBuilder;
import com.microsoft.kiota.RequestAdapter;
import eu.tillor.sdk.generated.orgs.item.mandates.item.WithMandateItemRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.mandates.supportedmethods.SupportedMethodsRequestBuilder;
import java.util.HashMap;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /orgs/{organizationId}/mandates
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class MandatesRequestBuilder extends BaseRequestBuilder {
    /**
     * The supportedMethods property
     * @return a {@link SupportedMethodsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public SupportedMethodsRequestBuilder supportedMethods() {
        return new SupportedMethodsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Gets an item from the eu.tillor.sdk.generated.orgs.item.mandates.item collection
     * @param mandateId Unique identifier of the item
     * @return a {@link WithMandateItemRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public WithMandateItemRequestBuilder byMandateId(@jakarta.annotation.Nonnull final String mandateId) {
        Objects.requireNonNull(mandateId);
        final HashMap<String, Object> urlTplParams = new HashMap<String, Object>(this.pathParameters);
        urlTplParams.put("mandateId", mandateId);
        return new WithMandateItemRequestBuilder(urlTplParams, requestAdapter);
    }
    /**
     * Instantiates a new {@link MandatesRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public MandatesRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/mandates", pathParameters);
    }
    /**
     * Instantiates a new {@link MandatesRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public MandatesRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/mandates", rawUrl);
    }
}
