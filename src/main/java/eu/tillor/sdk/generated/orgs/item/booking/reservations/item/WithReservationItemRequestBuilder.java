package eu.tillor.sdk.generated.orgs.item.booking.reservations.item;

import com.microsoft.kiota.BaseRequestBuilder;
import com.microsoft.kiota.RequestAdapter;
import eu.tillor.sdk.generated.orgs.item.booking.reservations.item.invoice.InvoiceRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.booking.reservations.item.invoiceadjustment.InvoiceAdjustmentRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.booking.reservations.item.promocode.PromoCodeRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.booking.reservations.item.quote.QuoteRequestBuilder;
import java.util.HashMap;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /orgs/{organizationId}/booking/reservations/{reservationId}
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class WithReservationItemRequestBuilder extends BaseRequestBuilder {
    /**
     * The invoice property
     * @return a {@link InvoiceRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public InvoiceRequestBuilder invoice() {
        return new InvoiceRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The invoiceAdjustment property
     * @return a {@link InvoiceAdjustmentRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public InvoiceAdjustmentRequestBuilder invoiceAdjustment() {
        return new InvoiceAdjustmentRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The promoCode property
     * @return a {@link PromoCodeRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public PromoCodeRequestBuilder promoCode() {
        return new PromoCodeRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The quote property
     * @return a {@link QuoteRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public QuoteRequestBuilder quote() {
        return new QuoteRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Instantiates a new {@link WithReservationItemRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public WithReservationItemRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/booking/reservations/{reservationId}", pathParameters);
    }
    /**
     * Instantiates a new {@link WithReservationItemRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public WithReservationItemRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/booking/reservations/{reservationId}", rawUrl);
    }
}
