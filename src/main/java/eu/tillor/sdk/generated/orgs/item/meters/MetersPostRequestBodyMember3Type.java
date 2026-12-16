package eu.tillor.sdk.generated.orgs.item.meters;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum MetersPostRequestBodyMember3Type implements ValuedEnum {
    ELECTRICITY("ELECTRICITY"),
    WATER("WATER"),
    GAS("GAS");
    public final String value;
    MetersPostRequestBodyMember3Type(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static MetersPostRequestBodyMember3Type forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "ELECTRICITY": return ELECTRICITY;
            case "WATER": return WATER;
            case "GAS": return GAS;
            default: return null;
        }
    }
}
