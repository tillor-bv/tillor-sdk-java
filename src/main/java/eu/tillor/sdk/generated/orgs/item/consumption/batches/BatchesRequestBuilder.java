package eu.tillor.sdk.generated.orgs.item.consumption.batches;

import com.microsoft.kiota.BaseRequestBuilder;
import com.microsoft.kiota.RequestAdapter;
import eu.tillor.sdk.generated.orgs.item.consumption.batches.item.WithBatchItemRequestBuilder;
import java.util.HashMap;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /orgs/{organizationId}/consumption/batches
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class BatchesRequestBuilder extends BaseRequestBuilder {
    /**
     * Gets an item from the eu.tillor.sdk.generated.orgs.item.consumption.batches.item collection
     * @param batchId Unique identifier of the item
     * @return a {@link WithBatchItemRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public WithBatchItemRequestBuilder byBatchId(@jakarta.annotation.Nonnull final String batchId) {
        Objects.requireNonNull(batchId);
        final HashMap<String, Object> urlTplParams = new HashMap<String, Object>(this.pathParameters);
        urlTplParams.put("batchId", batchId);
        return new WithBatchItemRequestBuilder(urlTplParams, requestAdapter);
    }
    /**
     * Instantiates a new {@link BatchesRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public BatchesRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/consumption/batches", pathParameters);
    }
    /**
     * Instantiates a new {@link BatchesRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public BatchesRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/consumption/batches", rawUrl);
    }
}
