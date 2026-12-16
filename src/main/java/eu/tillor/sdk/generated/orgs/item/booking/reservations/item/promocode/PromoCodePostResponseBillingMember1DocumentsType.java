package eu.tillor.sdk.generated.orgs.item.booking.reservations.item.promocode;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum PromoCodePostResponseBillingMember1DocumentsType implements ValuedEnum {
    INVOICE("INVOICE"),
    CREDIT_NOTE("CREDIT_NOTE");
    public final String value;
    PromoCodePostResponseBillingMember1DocumentsType(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static PromoCodePostResponseBillingMember1DocumentsType forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "INVOICE": return INVOICE;
            case "CREDIT_NOTE": return CREDIT_NOTE;
            default: return null;
        }
    }
}
