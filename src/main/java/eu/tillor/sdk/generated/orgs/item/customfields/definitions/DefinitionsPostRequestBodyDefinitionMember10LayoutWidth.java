package eu.tillor.sdk.generated.orgs.item.customfields.definitions;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum DefinitionsPostRequestBodyDefinitionMember10LayoutWidth implements ValuedEnum {
    Half("half"),
    Full("full");
    public final String value;
    DefinitionsPostRequestBodyDefinitionMember10LayoutWidth(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static DefinitionsPostRequestBodyDefinitionMember10LayoutWidth forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "half": return Half;
            case "full": return Full;
            default: return null;
        }
    }
}
