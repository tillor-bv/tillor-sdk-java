package eu.tillor.sdk.generated.orgs.item.booking.reservations.item.promocode;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum PromoCodeDeleteResponseBillingMember1DocumentsPaymentStatus implements ValuedEnum {
    UNPAID("UNPAID"),
    PARTIALLY_PAID("PARTIALLY_PAID"),
    PENDING("PENDING"),
    PAID("PAID");
    public final String value;
    PromoCodeDeleteResponseBillingMember1DocumentsPaymentStatus(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static PromoCodeDeleteResponseBillingMember1DocumentsPaymentStatus forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "UNPAID": return UNPAID;
            case "PARTIALLY_PAID": return PARTIALLY_PAID;
            case "PENDING": return PENDING;
            case "PAID": return PAID;
            default: return null;
        }
    }
}
