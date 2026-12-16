package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum NfcTagTransactionMedium implements ValuedEnum {
    DIGITAL("DIGITAL"),
    PHYSICAL("PHYSICAL");
    public final String value;
    NfcTagTransactionMedium(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static NfcTagTransactionMedium forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "DIGITAL": return DIGITAL;
            case "PHYSICAL": return PHYSICAL;
            default: return null;
        }
    }
}
