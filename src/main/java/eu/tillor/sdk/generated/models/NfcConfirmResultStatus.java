package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum NfcConfirmResultStatus implements ValuedEnum {
    Cancelled("cancelled"),
    Committed("committed"),
    Expired("expired"),
    Pending("pending");
    public final String value;
    NfcConfirmResultStatus(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static NfcConfirmResultStatus forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "cancelled": return Cancelled;
            case "committed": return Committed;
            case "expired": return Expired;
            case "pending": return Pending;
            default: return null;
        }
    }
}
