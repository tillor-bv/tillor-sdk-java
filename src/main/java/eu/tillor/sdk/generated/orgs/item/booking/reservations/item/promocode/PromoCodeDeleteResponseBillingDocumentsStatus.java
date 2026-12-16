package eu.tillor.sdk.generated.orgs.item.booking.reservations.item.promocode;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum PromoCodeDeleteResponseBillingDocumentsStatus implements ValuedEnum {
    DRAFT("DRAFT"),
    BOOKED("BOOKED");
    public final String value;
    PromoCodeDeleteResponseBillingDocumentsStatus(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static PromoCodeDeleteResponseBillingDocumentsStatus forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "DRAFT": return DRAFT;
            case "BOOKED": return BOOKED;
            default: return null;
        }
    }
}
