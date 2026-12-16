package eu.tillor.sdk.generated.orgs.item.customers.item.invoices.extendoccupationcreditsources;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum ExtendOccupationCreditSourcesTaxRegime implements ValuedEnum {
    STANDARD("STANDARD"),
    EU_REVERSE_CHARGE("EU_REVERSE_CHARGE"),
    CO_CONTRACTOR("CO_CONTRACTOR"),
    INTRA_COMMUNITY_SUPPLY("INTRA_COMMUNITY_SUPPLY"),
    EXPORT("EXPORT"),
    EXEMPT("EXEMPT");
    public final String value;
    ExtendOccupationCreditSourcesTaxRegime(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static ExtendOccupationCreditSourcesTaxRegime forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "STANDARD": return STANDARD;
            case "EU_REVERSE_CHARGE": return EU_REVERSE_CHARGE;
            case "CO_CONTRACTOR": return CO_CONTRACTOR;
            case "INTRA_COMMUNITY_SUPPLY": return INTRA_COMMUNITY_SUPPLY;
            case "EXPORT": return EXPORT;
            case "EXEMPT": return EXEMPT;
            default: return null;
        }
    }
}
