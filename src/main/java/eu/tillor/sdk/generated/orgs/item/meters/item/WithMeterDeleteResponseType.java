package eu.tillor.sdk.generated.orgs.item.meters.item;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum WithMeterDeleteResponseType implements ValuedEnum {
    ELECTRICITY("ELECTRICITY"),
    GAS("GAS"),
    WATER("WATER");
    public final String value;
    WithMeterDeleteResponseType(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static WithMeterDeleteResponseType forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "ELECTRICITY": return ELECTRICITY;
            case "GAS": return GAS;
            case "WATER": return WATER;
            default: return null;
        }
    }
}
