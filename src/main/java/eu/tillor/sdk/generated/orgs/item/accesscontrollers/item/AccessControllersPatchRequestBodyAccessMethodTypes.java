package eu.tillor.sdk.generated.orgs.item.accesscontrollers.item;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum AccessControllersPatchRequestBodyAccessMethodTypes implements ValuedEnum {
    NFC("NFC"),
    QR_CODE("QR_CODE"),
    LPR("LPR");
    public final String value;
    AccessControllersPatchRequestBodyAccessMethodTypes(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static AccessControllersPatchRequestBodyAccessMethodTypes forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "NFC": return NFC;
            case "QR_CODE": return QR_CODE;
            case "LPR": return LPR;
            default: return null;
        }
    }
}
