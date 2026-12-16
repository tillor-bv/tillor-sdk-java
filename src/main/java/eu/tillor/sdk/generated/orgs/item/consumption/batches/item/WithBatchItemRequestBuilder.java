package eu.tillor.sdk.generated.orgs.item.consumption.batches.item;

import com.microsoft.kiota.BaseRequestBuilder;
import com.microsoft.kiota.RequestAdapter;
import eu.tillor.sdk.generated.orgs.item.consumption.batches.item.markinvoiced.MarkInvoicedRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.consumption.batches.item.marknotinvoiced.MarkNotInvoicedRequestBuilder;
import java.util.HashMap;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /orgs/{organizationId}/consumption/batches/{batchId}
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class WithBatchItemRequestBuilder extends BaseRequestBuilder {
    /**
     * The markInvoiced property
     * @return a {@link MarkInvoicedRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public MarkInvoicedRequestBuilder markInvoiced() {
        return new MarkInvoicedRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The markNotInvoiced property
     * @return a {@link MarkNotInvoicedRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public MarkNotInvoicedRequestBuilder markNotInvoiced() {
        return new MarkNotInvoicedRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Instantiates a new {@link WithBatchItemRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public WithBatchItemRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/consumption/batches/{batchId}", pathParameters);
    }
    /**
     * Instantiates a new {@link WithBatchItemRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public WithBatchItemRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/consumption/batches/{batchId}", rawUrl);
    }
}
