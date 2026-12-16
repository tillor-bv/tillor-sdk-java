package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum NativeDeviceConfigHomeLayoutItemsMember3Size implements ValuedEnum {
    Full("full"),
    Half("half"),
    Quarter("quarter"),
    ThreeQuarter("threeQuarter");
    public final String value;
    NativeDeviceConfigHomeLayoutItemsMember3Size(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static NativeDeviceConfigHomeLayoutItemsMember3Size forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "full": return Full;
            case "half": return Half;
            case "quarter": return Quarter;
            case "threeQuarter": return ThreeQuarter;
            default: return null;
        }
    }
}
