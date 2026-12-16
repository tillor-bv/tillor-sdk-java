package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum ReservationWithRelationsForReservationGroupReservationsStatus implements ValuedEnum {
    BOOKED("BOOKED"),
    CANCELED("CANCELED"),
    CHECKED_IN("CHECKED_IN"),
    CHECKED_OUT("CHECKED_OUT"),
    PENDING_PAYMENT("PENDING_PAYMENT"),
    REQUESTED("REQUESTED");
    public final String value;
    ReservationWithRelationsForReservationGroupReservationsStatus(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static ReservationWithRelationsForReservationGroupReservationsStatus forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "BOOKED": return BOOKED;
            case "CANCELED": return CANCELED;
            case "CHECKED_IN": return CHECKED_IN;
            case "CHECKED_OUT": return CHECKED_OUT;
            case "PENDING_PAYMENT": return PENDING_PAYMENT;
            case "REQUESTED": return REQUESTED;
            default: return null;
        }
    }
}
