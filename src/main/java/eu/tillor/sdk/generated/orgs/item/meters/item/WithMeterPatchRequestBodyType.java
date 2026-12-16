package eu.tillor.sdk.generated.orgs.item.meters.item;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum WithMeterPatchRequestBodyType implements ValuedEnum {
    ELECTRICITY("ELECTRICITY"),
    WATER("WATER"),
    GAS("GAS");
    public final String value;
    WithMeterPatchRequestBodyType(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static WithMeterPatchRequestBodyType forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "ELECTRICITY": return ELECTRICITY;
            case "WATER": return WATER;
            case "GAS": return GAS;
            default: return null;
        }
    }
}
