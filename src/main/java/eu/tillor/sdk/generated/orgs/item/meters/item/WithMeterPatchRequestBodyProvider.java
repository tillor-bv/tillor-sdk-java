package eu.tillor.sdk.generated.orgs.item.meters.item;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum WithMeterPatchRequestBodyProvider implements ValuedEnum {
    MANUAL("MANUAL"),
    ICY("ICY"),
    TILLOR_HYDRODIGIT("TILLOR_HYDRODIGIT"),
    TILLOR_EM300("TILLOR_EM300");
    public final String value;
    WithMeterPatchRequestBodyProvider(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static WithMeterPatchRequestBodyProvider forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "MANUAL": return MANUAL;
            case "ICY": return ICY;
            case "TILLOR_HYDRODIGIT": return TILLOR_HYDRODIGIT;
            case "TILLOR_EM300": return TILLOR_EM300;
            default: return null;
        }
    }
}
