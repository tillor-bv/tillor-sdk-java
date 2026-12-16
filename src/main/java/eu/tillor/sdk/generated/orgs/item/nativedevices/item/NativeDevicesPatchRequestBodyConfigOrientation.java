package eu.tillor.sdk.generated.orgs.item.nativedevices.item;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum NativeDevicesPatchRequestBodyConfigOrientation implements ValuedEnum {
    Auto("auto"),
    Portrait("portrait"),
    Landscape("landscape");
    public final String value;
    NativeDevicesPatchRequestBodyConfigOrientation(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static NativeDevicesPatchRequestBodyConfigOrientation forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "auto": return Auto;
            case "portrait": return Portrait;
            case "landscape": return Landscape;
            default: return null;
        }
    }
}
