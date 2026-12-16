package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum NativeDeviceConfigSleepStyle implements ValuedEnum {
    Overlay("overlay"),
    ScreenOff("screenOff");
    public final String value;
    NativeDeviceConfigSleepStyle(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static NativeDeviceConfigSleepStyle forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "overlay": return Overlay;
            case "screenOff": return ScreenOff;
            default: return null;
        }
    }
}
