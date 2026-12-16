package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum CustomFieldGroupConfigOverflow implements ValuedEnum {
    Down("down"),
    Right("right");
    public final String value;
    CustomFieldGroupConfigOverflow(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static CustomFieldGroupConfigOverflow forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "down": return Down;
            case "right": return Right;
            default: return null;
        }
    }
}
