package eu.tillor.sdk.generated.orgs.item.booking.reservations;

import com.microsoft.kiota.BaseRequestBuilder;
import com.microsoft.kiota.RequestAdapter;
import eu.tillor.sdk.generated.orgs.item.booking.reservations.item.WithReservationItemRequestBuilder;
import java.util.HashMap;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /orgs/{organizationId}/booking/reservations
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class ReservationsRequestBuilder extends BaseRequestBuilder {
    /**
     * Gets an item from the eu.tillor.sdk.generated.orgs.item.booking.reservations.item collection
     * @param reservationId Unique identifier of the item
     * @return a {@link WithReservationItemRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public WithReservationItemRequestBuilder byReservationId(@jakarta.annotation.Nonnull final String reservationId) {
        Objects.requireNonNull(reservationId);
        final HashMap<String, Object> urlTplParams = new HashMap<String, Object>(this.pathParameters);
        urlTplParams.put("reservationId", reservationId);
        return new WithReservationItemRequestBuilder(urlTplParams, requestAdapter);
    }
    /**
     * Instantiates a new {@link ReservationsRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public ReservationsRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/booking/reservations", pathParameters);
    }
    /**
     * Instantiates a new {@link ReservationsRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public ReservationsRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/booking/reservations", rawUrl);
    }
}
