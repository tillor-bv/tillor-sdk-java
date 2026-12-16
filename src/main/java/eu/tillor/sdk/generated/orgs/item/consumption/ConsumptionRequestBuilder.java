package eu.tillor.sdk.generated.orgs.item.consumption;

import com.microsoft.kiota.BaseRequestBuilder;
import com.microsoft.kiota.RequestAdapter;
import eu.tillor.sdk.generated.orgs.item.consumption.batches.BatchesRequestBuilder;
import java.util.HashMap;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /orgs/{organizationId}/consumption
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class ConsumptionRequestBuilder extends BaseRequestBuilder {
    /**
     * The batches property
     * @return a {@link BatchesRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public BatchesRequestBuilder batches() {
        return new BatchesRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Instantiates a new {@link ConsumptionRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public ConsumptionRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/consumption", pathParameters);
    }
    /**
     * Instantiates a new {@link ConsumptionRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public ConsumptionRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/consumption", rawUrl);
    }
}
