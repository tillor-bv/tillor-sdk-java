package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum ProductPriceChangeTaxRegime implements ValuedEnum {
    CO_CONTRACTOR("CO_CONTRACTOR"),
    EU_REVERSE_CHARGE("EU_REVERSE_CHARGE"),
    EXEMPT("EXEMPT"),
    EXPORT("EXPORT"),
    INTRA_COMMUNITY_SUPPLY("INTRA_COMMUNITY_SUPPLY"),
    STANDARD("STANDARD"),
    OpenapiJsonNullSentinelValue2BF936000FE44250987AE5DDB203E464("openapi-json-null-sentinel-value-2BF93600-0FE4-4250-987A-E5DDB203E464");
    public final String value;
    ProductPriceChangeTaxRegime(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static ProductPriceChangeTaxRegime forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "CO_CONTRACTOR": return CO_CONTRACTOR;
            case "EU_REVERSE_CHARGE": return EU_REVERSE_CHARGE;
            case "EXEMPT": return EXEMPT;
            case "EXPORT": return EXPORT;
            case "INTRA_COMMUNITY_SUPPLY": return INTRA_COMMUNITY_SUPPLY;
            case "STANDARD": return STANDARD;
            case "openapi-json-null-sentinel-value-2BF93600-0FE4-4250-987A-E5DDB203E464": return OpenapiJsonNullSentinelValue2BF936000FE44250987AE5DDB203E464;
            default: return null;
        }
    }
}
