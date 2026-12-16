package eu.tillor.sdk.generated.orgs.item.accesscontrollers.clearapblist;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum ClearApbListPostRequestBodyAccessMethodType implements ValuedEnum {
    NFC("NFC"),
    QR_CODE("QR_CODE");
    public final String value;
    ClearApbListPostRequestBodyAccessMethodType(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static ClearApbListPostRequestBodyAccessMethodType forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "NFC": return NFC;
            case "QR_CODE": return QR_CODE;
            default: return null;
        }
    }
}
