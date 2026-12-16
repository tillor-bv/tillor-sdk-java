package eu.tillor.sdk.generated.orgs.item.customfields.definitions;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum DefinitionsPostRequestBodyDefinitionMember10ConfigDisplay implements ValuedEnum {
    Card("card"),
    Inline("inline");
    public final String value;
    DefinitionsPostRequestBodyDefinitionMember10ConfigDisplay(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static DefinitionsPostRequestBodyDefinitionMember10ConfigDisplay forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "card": return Card;
            case "inline": return Inline;
            default: return null;
        }
    }
}
