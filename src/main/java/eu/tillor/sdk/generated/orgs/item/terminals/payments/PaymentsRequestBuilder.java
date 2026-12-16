package eu.tillor.sdk.generated.orgs.item.terminals.payments;

import com.microsoft.kiota.BaseRequestBuilder;
import com.microsoft.kiota.RequestAdapter;
import eu.tillor.sdk.generated.orgs.item.terminals.payments.item.WithPaymentItemRequestBuilder;
import java.util.HashMap;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /orgs/{organizationId}/terminals/payments
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class PaymentsRequestBuilder extends BaseRequestBuilder {
    /**
     * Gets an item from the eu.tillor.sdk.generated.orgs.item.terminals.payments.item collection
     * @param paymentId Unique identifier of the item
     * @return a {@link WithPaymentItemRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public WithPaymentItemRequestBuilder byPaymentId(@jakarta.annotation.Nonnull final String paymentId) {
        Objects.requireNonNull(paymentId);
        final HashMap<String, Object> urlTplParams = new HashMap<String, Object>(this.pathParameters);
        urlTplParams.put("paymentId", paymentId);
        return new WithPaymentItemRequestBuilder(urlTplParams, requestAdapter);
    }
    /**
     * Instantiates a new {@link PaymentsRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public PaymentsRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/terminals/payments", pathParameters);
    }
    /**
     * Instantiates a new {@link PaymentsRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public PaymentsRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/terminals/payments", rawUrl);
    }
}
