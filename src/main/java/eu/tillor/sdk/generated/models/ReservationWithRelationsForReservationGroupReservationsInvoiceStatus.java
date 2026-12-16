package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum ReservationWithRelationsForReservationGroupReservationsInvoiceStatus implements ValuedEnum {
    BOOKED("BOOKED"),
    DRAFT("DRAFT");
    public final String value;
    ReservationWithRelationsForReservationGroupReservationsInvoiceStatus(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static ReservationWithRelationsForReservationGroupReservationsInvoiceStatus forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "BOOKED": return BOOKED;
            case "DRAFT": return DRAFT;
            default: return null;
        }
    }
}
