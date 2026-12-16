package eu.tillor.sdk.generated.orgs.item.nativedevices.item;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9ItemsMember6Layout implements ValuedEnum {
    List("list"),
    Grid("grid");
    public final String value;
    NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9ItemsMember6Layout(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9ItemsMember6Layout forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "list": return List;
            case "grid": return Grid;
            default: return null;
        }
    }
}
