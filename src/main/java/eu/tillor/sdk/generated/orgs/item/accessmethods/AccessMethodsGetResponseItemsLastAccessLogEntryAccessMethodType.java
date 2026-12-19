package eu.tillor.sdk.generated.orgs.item.accessmethods;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum AccessMethodsGetResponseItemsLastAccessLogEntryAccessMethodType implements ValuedEnum {
    LPR("LPR"),
    NFC("NFC"),
    PIN_CODE("PIN_CODE"),
    QR_CODE("QR_CODE"),
    OpenapiJsonNullSentinelValue2BF936000FE44250987AE5DDB203E464("openapi-json-null-sentinel-value-2BF93600-0FE4-4250-987A-E5DDB203E464");
    public final String value;
    AccessMethodsGetResponseItemsLastAccessLogEntryAccessMethodType(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static AccessMethodsGetResponseItemsLastAccessLogEntryAccessMethodType forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "LPR": return LPR;
            case "NFC": return NFC;
            case "PIN_CODE": return PIN_CODE;
            case "QR_CODE": return QR_CODE;
            case "openapi-json-null-sentinel-value-2BF93600-0FE4-4250-987A-E5DDB203E464": return OpenapiJsonNullSentinelValue2BF936000FE44250987AE5DDB203E464;
            default: return null;
        }
    }
}
