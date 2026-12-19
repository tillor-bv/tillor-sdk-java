package eu.tillor.sdk.generated.orgs.item.accessmethods.item;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum AccessMethodsGetResponseType implements ValuedEnum {
    LPR("LPR"),
    NFC("NFC"),
    PIN_CODE("PIN_CODE"),
    QR_CODE("QR_CODE");
    public final String value;
    AccessMethodsGetResponseType(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static AccessMethodsGetResponseType forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "LPR": return LPR;
            case "NFC": return NFC;
            case "PIN_CODE": return PIN_CODE;
            case "QR_CODE": return QR_CODE;
            default: return null;
        }
    }
}
