package eu.tillor.sdk.generated.orgs.item.nativedevices.item;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum NativeDevicesPatchRequestBodyKind implements ValuedEnum {
    TABLET("TABLET"),
    KIOSK("KIOSK"),
    PHONE("PHONE");
    public final String value;
    NativeDevicesPatchRequestBodyKind(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static NativeDevicesPatchRequestBodyKind forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "TABLET": return TABLET;
            case "KIOSK": return KIOSK;
            case "PHONE": return PHONE;
            default: return null;
        }
    }
}
