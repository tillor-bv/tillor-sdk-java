package eu.tillor.sdk.generated.orgs.item.mandateagreements.item.device.checkout.item;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum WithPaymentGetResponseState implements ValuedEnum {
    Open("open"),
    Pending("pending"),
    Settled("settled"),
    Failed("failed");
    public final String value;
    WithPaymentGetResponseState(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static WithPaymentGetResponseState forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "open": return Open;
            case "pending": return Pending;
            case "settled": return Settled;
            case "failed": return Failed;
            default: return null;
        }
    }
}
