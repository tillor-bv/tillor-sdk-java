package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum CustomFieldGroupConfigForCustomFieldDefinitionConfigOverflow implements ValuedEnum {
    Down("down"),
    Right("right");
    public final String value;
    CustomFieldGroupConfigForCustomFieldDefinitionConfigOverflow(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static CustomFieldGroupConfigForCustomFieldDefinitionConfigOverflow forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "down": return Down;
            case "right": return Right;
            default: return null;
        }
    }
}
