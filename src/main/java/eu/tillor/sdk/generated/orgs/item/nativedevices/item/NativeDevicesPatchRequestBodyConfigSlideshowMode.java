package eu.tillor.sdk.generated.orgs.item.nativedevices.item;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum NativeDevicesPatchRequestBodyConfigSlideshowMode implements ValuedEnum {
    Background("background"),
    Screensaver("screensaver");
    public final String value;
    NativeDevicesPatchRequestBodyConfigSlideshowMode(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static NativeDevicesPatchRequestBodyConfigSlideshowMode forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "background": return Background;
            case "screensaver": return Screensaver;
            default: return null;
        }
    }
}
