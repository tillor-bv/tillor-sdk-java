package eu.tillor.sdk.generated.orgs.item.accessmethods;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum AccessMethodsPostRequestBodyType implements ValuedEnum {
    NFC("NFC"),
    QR_CODE("QR_CODE"),
    LPR("LPR"),
    PIN_CODE("PIN_CODE");
    public final String value;
    AccessMethodsPostRequestBodyType(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static AccessMethodsPostRequestBodyType forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "NFC": return NFC;
            case "QR_CODE": return QR_CODE;
            case "LPR": return LPR;
            case "PIN_CODE": return PIN_CODE;
            default: return null;
        }
    }
}
