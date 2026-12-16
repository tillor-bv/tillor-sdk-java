package eu.tillor.sdk.generated.orgs.item.booking.reservations.item.promocode;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum PromoCodeDeleteResponseBillingMember1Mode implements ValuedEnum {
    Lines("lines"),
    Vat("vat");
    public final String value;
    PromoCodeDeleteResponseBillingMember1Mode(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static PromoCodeDeleteResponseBillingMember1Mode forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "lines": return Lines;
            case "vat": return Vat;
            default: return null;
        }
    }
}
