package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum NfcTapResultRejectReason implements ValuedEnum {
    Insufficient_balance("insufficient_balance"),
    No_customer("no_customer");
    public final String value;
    NfcTapResultRejectReason(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static NfcTapResultRejectReason forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "insufficient_balance": return Insufficient_balance;
            case "no_customer": return No_customer;
            default: return null;
        }
    }
}
