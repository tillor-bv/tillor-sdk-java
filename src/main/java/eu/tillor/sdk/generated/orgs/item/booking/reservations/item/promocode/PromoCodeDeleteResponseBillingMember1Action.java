package eu.tillor.sdk.generated.orgs.item.booking.reservations.item.promocode;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum PromoCodeDeleteResponseBillingMember1Action implements ValuedEnum {
    None("none"),
    Debit("debit"),
    Credit("credit"),
    UpdateDraft("updateDraft");
    public final String value;
    PromoCodeDeleteResponseBillingMember1Action(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static PromoCodeDeleteResponseBillingMember1Action forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "none": return None;
            case "debit": return Debit;
            case "credit": return Credit;
            case "updateDraft": return UpdateDraft;
            default: return null;
        }
    }
}
