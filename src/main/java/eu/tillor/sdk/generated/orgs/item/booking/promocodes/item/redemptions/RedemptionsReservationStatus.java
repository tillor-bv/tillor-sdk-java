package eu.tillor.sdk.generated.orgs.item.booking.promocodes.item.redemptions;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum RedemptionsReservationStatus implements ValuedEnum {
    REQUESTED("REQUESTED"),
    PENDING_PAYMENT("PENDING_PAYMENT"),
    BOOKED("BOOKED"),
    CHECKED_IN("CHECKED_IN"),
    CHECKED_OUT("CHECKED_OUT"),
    CANCELED("CANCELED");
    public final String value;
    RedemptionsReservationStatus(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static RedemptionsReservationStatus forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "REQUESTED": return REQUESTED;
            case "PENDING_PAYMENT": return PENDING_PAYMENT;
            case "BOOKED": return BOOKED;
            case "CHECKED_IN": return CHECKED_IN;
            case "CHECKED_OUT": return CHECKED_OUT;
            case "CANCELED": return CANCELED;
            default: return null;
        }
    }
}
