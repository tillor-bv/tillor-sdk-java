package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum NfcTagTransactionWithControllerAndNfcTagStatus implements ValuedEnum {
    CANCELLED("CANCELLED"),
    COMMITTED("COMMITTED"),
    EXPIRED("EXPIRED"),
    PENDING("PENDING");
    public final String value;
    NfcTagTransactionWithControllerAndNfcTagStatus(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static NfcTagTransactionWithControllerAndNfcTagStatus forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "CANCELLED": return CANCELLED;
            case "COMMITTED": return COMMITTED;
            case "EXPIRED": return EXPIRED;
            case "PENDING": return PENDING;
            default: return null;
        }
    }
}
