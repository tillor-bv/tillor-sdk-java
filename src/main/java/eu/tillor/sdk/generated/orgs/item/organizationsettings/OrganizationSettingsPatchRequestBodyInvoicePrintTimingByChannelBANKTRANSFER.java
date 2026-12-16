package eu.tillor.sdk.generated.orgs.item.organizationsettings;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum OrganizationSettingsPatchRequestBodyInvoicePrintTimingByChannelBANKTRANSFER implements ValuedEnum {
    Immediate("immediate"),
    Cutoff("cutoff"),
    Off("off");
    public final String value;
    OrganizationSettingsPatchRequestBodyInvoicePrintTimingByChannelBANKTRANSFER(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static OrganizationSettingsPatchRequestBodyInvoicePrintTimingByChannelBANKTRANSFER forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "immediate": return Immediate;
            case "cutoff": return Cutoff;
            case "off": return Off;
            default: return null;
        }
    }
}
