package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum NativeDeviceConfigHomeLayoutItemsMember1Visibility implements ValuedEnum {
    Always("always"),
    OnTap("onTap");
    public final String value;
    NativeDeviceConfigHomeLayoutItemsMember1Visibility(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static NativeDeviceConfigHomeLayoutItemsMember1Visibility forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "always": return Always;
            case "onTap": return OnTap;
            default: return null;
        }
    }
}
