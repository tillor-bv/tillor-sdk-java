package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum NfcTagTransactionWithControllerAndNfcTagOrigin implements ValuedEnum {
    OFFLINE("OFFLINE"),
    ONLINE("ONLINE");
    public final String value;
    NfcTagTransactionWithControllerAndNfcTagOrigin(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static NfcTagTransactionWithControllerAndNfcTagOrigin forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "OFFLINE": return OFFLINE;
            case "ONLINE": return ONLINE;
            default: return null;
        }
    }
}
