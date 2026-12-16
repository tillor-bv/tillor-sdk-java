package eu.tillor.sdk.generated.orgs.item.booking;

import com.microsoft.kiota.BaseRequestBuilder;
import com.microsoft.kiota.RequestAdapter;
import eu.tillor.sdk.generated.orgs.item.booking.accommodations.AccommodationsRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.booking.catalog.CatalogRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.booking.closures.ClosuresRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.booking.embed.EmbedRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.booking.extras.ExtrasRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.booking.promocodes.PromoCodesRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.booking.rates.RatesRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.booking.requests.RequestsRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.booking.reservations.ReservationsRequestBuilder;
import java.util.HashMap;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /orgs/{organizationId}/booking
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class BookingRequestBuilder extends BaseRequestBuilder {
    /**
     * The accommodations property
     * @return a {@link AccommodationsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public AccommodationsRequestBuilder accommodations() {
        return new AccommodationsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The catalog property
     * @return a {@link CatalogRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public CatalogRequestBuilder catalog() {
        return new CatalogRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The closures property
     * @return a {@link ClosuresRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ClosuresRequestBuilder closures() {
        return new ClosuresRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The embed property
     * @return a {@link EmbedRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public EmbedRequestBuilder embed() {
        return new EmbedRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The extras property
     * @return a {@link ExtrasRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ExtrasRequestBuilder extras() {
        return new ExtrasRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The promoCodes property
     * @return a {@link PromoCodesRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public PromoCodesRequestBuilder promoCodes() {
        return new PromoCodesRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The rates property
     * @return a {@link RatesRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public RatesRequestBuilder rates() {
        return new RatesRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The requests property
     * @return a {@link RequestsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public RequestsRequestBuilder requests() {
        return new RequestsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The reservations property
     * @return a {@link ReservationsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ReservationsRequestBuilder reservations() {
        return new ReservationsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Instantiates a new {@link BookingRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public BookingRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/booking", pathParameters);
    }
    /**
     * Instantiates a new {@link BookingRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public BookingRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/booking", rawUrl);
    }
}
