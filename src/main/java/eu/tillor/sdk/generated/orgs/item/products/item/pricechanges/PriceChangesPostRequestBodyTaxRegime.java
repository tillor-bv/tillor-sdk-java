package eu.tillor.sdk.generated.orgs.item.products.item.pricechanges;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum PriceChangesPostRequestBodyTaxRegime implements ValuedEnum {
    STANDARD("STANDARD"),
    EU_REVERSE_CHARGE("EU_REVERSE_CHARGE"),
    CO_CONTRACTOR("CO_CONTRACTOR"),
    INTRA_COMMUNITY_SUPPLY("INTRA_COMMUNITY_SUPPLY"),
    EXPORT("EXPORT"),
    EXEMPT("EXEMPT"),
    OpenapiJsonNullSentinelValue2BF936000FE44250987AE5DDB203E464("openapi-json-null-sentinel-value-2BF93600-0FE4-4250-987A-E5DDB203E464");
    public final String value;
    PriceChangesPostRequestBodyTaxRegime(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static PriceChangesPostRequestBodyTaxRegime forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "STANDARD": return STANDARD;
            case "EU_REVERSE_CHARGE": return EU_REVERSE_CHARGE;
            case "CO_CONTRACTOR": return CO_CONTRACTOR;
            case "INTRA_COMMUNITY_SUPPLY": return INTRA_COMMUNITY_SUPPLY;
            case "EXPORT": return EXPORT;
            case "EXEMPT": return EXEMPT;
            case "openapi-json-null-sentinel-value-2BF93600-0FE4-4250-987A-E5DDB203E464": return OpenapiJsonNullSentinelValue2BF936000FE44250987AE5DDB203E464;
            default: return null;
        }
    }
}
