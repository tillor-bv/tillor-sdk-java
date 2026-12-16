package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum NativeDeviceConfigSlideshowFit implements ValuedEnum {
    Contain("contain"),
    Cover("cover");
    public final String value;
    NativeDeviceConfigSlideshowFit(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static NativeDeviceConfigSlideshowFit forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "contain": return Contain;
            case "cover": return Cover;
            default: return null;
        }
    }
}
