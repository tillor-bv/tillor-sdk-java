package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum CustomFieldReferenceConfigDisplay implements ValuedEnum {
    Dropdown("dropdown"),
    Picker("picker");
    public final String value;
    CustomFieldReferenceConfigDisplay(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static CustomFieldReferenceConfigDisplay forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "dropdown": return Dropdown;
            case "picker": return Picker;
            default: return null;
        }
    }
}
