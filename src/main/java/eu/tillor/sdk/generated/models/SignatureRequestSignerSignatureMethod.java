package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum SignatureRequestSignerSignatureMethod implements ValuedEnum {
    IN_APP_DRAWN("IN_APP_DRAWN"),
    ONLINE_DRAWN("ONLINE_DRAWN"),
    ON_SITE_DRAWN("ON_SITE_DRAWN"),
    OpenapiJsonNullSentinelValue2BF936000FE44250987AE5DDB203E464("openapi-json-null-sentinel-value-2BF93600-0FE4-4250-987A-E5DDB203E464");
    public final String value;
    SignatureRequestSignerSignatureMethod(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static SignatureRequestSignerSignatureMethod forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "IN_APP_DRAWN": return IN_APP_DRAWN;
            case "ONLINE_DRAWN": return ONLINE_DRAWN;
            case "ON_SITE_DRAWN": return ON_SITE_DRAWN;
            case "openapi-json-null-sentinel-value-2BF93600-0FE4-4250-987A-E5DDB203E464": return OpenapiJsonNullSentinelValue2BF936000FE44250987AE5DDB203E464;
            default: return null;
        }
    }
}
