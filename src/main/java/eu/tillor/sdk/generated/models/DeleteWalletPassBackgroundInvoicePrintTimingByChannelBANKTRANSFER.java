package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum DeleteWalletPassBackgroundInvoicePrintTimingByChannelBANKTRANSFER implements ValuedEnum {
    Cutoff("cutoff"),
    Immediate("immediate"),
    Off("off");
    public final String value;
    DeleteWalletPassBackgroundInvoicePrintTimingByChannelBANKTRANSFER(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static DeleteWalletPassBackgroundInvoicePrintTimingByChannelBANKTRANSFER forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "cutoff": return Cutoff;
            case "immediate": return Immediate;
            case "off": return Off;
            default: return null;
        }
    }
}
