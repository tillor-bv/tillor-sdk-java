package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum NativeDeviceConfigHomeLayoutItemsMenuLayout implements ValuedEnum {
    Grid("grid"),
    List("list");
    public final String value;
    NativeDeviceConfigHomeLayoutItemsMenuLayout(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static NativeDeviceConfigHomeLayoutItemsMenuLayout forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "grid": return Grid;
            case "list": return List;
            default: return null;
        }
    }
}
