package eu.tillor.sdk.generated.orgs.item.nativedevices.item;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9Visibility implements ValuedEnum {
    Always("always"),
    OnTap("onTap");
    public final String value;
    NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9Visibility(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9Visibility forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "always": return Always;
            case "onTap": return OnTap;
            default: return null;
        }
    }
}
