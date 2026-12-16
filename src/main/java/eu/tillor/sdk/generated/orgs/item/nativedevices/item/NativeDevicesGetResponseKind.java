package eu.tillor.sdk.generated.orgs.item.nativedevices.item;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum NativeDevicesGetResponseKind implements ValuedEnum {
    KIOSK("KIOSK"),
    PHONE("PHONE"),
    TABLET("TABLET");
    public final String value;
    NativeDevicesGetResponseKind(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static NativeDevicesGetResponseKind forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "KIOSK": return KIOSK;
            case "PHONE": return PHONE;
            case "TABLET": return TABLET;
            default: return null;
        }
    }
}
