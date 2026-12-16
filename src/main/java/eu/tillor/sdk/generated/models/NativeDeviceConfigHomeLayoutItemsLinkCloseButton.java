package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum NativeDeviceConfigHomeLayoutItemsLinkCloseButton implements ValuedEnum {
    BottomLeft("bottomLeft"),
    BottomRight("bottomRight"),
    TopLeft("topLeft"),
    TopRight("topRight");
    public final String value;
    NativeDeviceConfigHomeLayoutItemsLinkCloseButton(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static NativeDeviceConfigHomeLayoutItemsLinkCloseButton forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "bottomLeft": return BottomLeft;
            case "bottomRight": return BottomRight;
            case "topLeft": return TopLeft;
            case "topRight": return TopRight;
            default: return null;
        }
    }
}
