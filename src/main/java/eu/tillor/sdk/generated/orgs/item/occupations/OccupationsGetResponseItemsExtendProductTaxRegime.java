package eu.tillor.sdk.generated.orgs.item.occupations;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum OccupationsGetResponseItemsExtendProductTaxRegime implements ValuedEnum {
    CO_CONTRACTOR("CO_CONTRACTOR"),
    EU_REVERSE_CHARGE("EU_REVERSE_CHARGE"),
    EXEMPT("EXEMPT"),
    EXPORT("EXPORT"),
    INTRA_COMMUNITY_SUPPLY("INTRA_COMMUNITY_SUPPLY"),
    STANDARD("STANDARD");
    public final String value;
    OccupationsGetResponseItemsExtendProductTaxRegime(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static OccupationsGetResponseItemsExtendProductTaxRegime forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "CO_CONTRACTOR": return CO_CONTRACTOR;
            case "EU_REVERSE_CHARGE": return EU_REVERSE_CHARGE;
            case "EXEMPT": return EXEMPT;
            case "EXPORT": return EXPORT;
            case "INTRA_COMMUNITY_SUPPLY": return INTRA_COMMUNITY_SUPPLY;
            case "STANDARD": return STANDARD;
            default: return null;
        }
    }
}
