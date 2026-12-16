package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum WalletPassKind implements ValuedEnum {
    BOOKING("BOOKING"),
    NFC_TAG("NFC_TAG"),
    QR_ACCESS("QR_ACCESS");
    public final String value;
    WalletPassKind(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static WalletPassKind forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "BOOKING": return BOOKING;
            case "NFC_TAG": return NFC_TAG;
            case "QR_ACCESS": return QR_ACCESS;
            default: return null;
        }
    }
}
