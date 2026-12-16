package eu.tillor.sdk.generated.orgs.item.customers.item.meters.item;

import com.microsoft.kiota.BaseRequestBuilder;
import com.microsoft.kiota.RequestAdapter;
import eu.tillor.sdk.generated.orgs.item.customers.item.meters.item.batch.BatchRequestBuilder;
import java.util.HashMap;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /orgs/{organizationId}/customers/{customer-id}/meters/{meterId}
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class WithMeterItemRequestBuilder extends BaseRequestBuilder {
    /**
     * The batch property
     * @return a {@link BatchRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public BatchRequestBuilder batch() {
        return new BatchRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Instantiates a new {@link WithMeterItemRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public WithMeterItemRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/customers/{customer%2Did}/meters/{meterId}", pathParameters);
    }
    /**
     * Instantiates a new {@link WithMeterItemRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public WithMeterItemRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/customers/{customer%2Did}/meters/{meterId}", rawUrl);
    }
}
