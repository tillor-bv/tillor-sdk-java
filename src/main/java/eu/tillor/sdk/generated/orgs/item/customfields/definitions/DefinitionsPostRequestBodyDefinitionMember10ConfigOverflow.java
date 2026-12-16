package eu.tillor.sdk.generated.orgs.item.customfields.definitions;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum DefinitionsPostRequestBodyDefinitionMember10ConfigOverflow implements ValuedEnum {
    Down("down"),
    Right("right");
    public final String value;
    DefinitionsPostRequestBodyDefinitionMember10ConfigOverflow(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static DefinitionsPostRequestBodyDefinitionMember10ConfigOverflow forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "down": return Down;
            case "right": return Right;
            default: return null;
        }
    }
}
