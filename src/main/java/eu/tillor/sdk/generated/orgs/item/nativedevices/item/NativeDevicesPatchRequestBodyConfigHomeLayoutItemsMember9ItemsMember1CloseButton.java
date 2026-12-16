package eu.tillor.sdk.generated.orgs.item.nativedevices.item;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9ItemsMember1CloseButton implements ValuedEnum {
    TopLeft("topLeft"),
    TopRight("topRight"),
    BottomLeft("bottomLeft"),
    BottomRight("bottomRight");
    public final String value;
    NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9ItemsMember1CloseButton(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9ItemsMember1CloseButton forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "topLeft": return TopLeft;
            case "topRight": return TopRight;
            case "bottomLeft": return BottomLeft;
            case "bottomRight": return BottomRight;
            default: return null;
        }
    }
}
