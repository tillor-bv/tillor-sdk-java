package eu.tillor.sdk.generated.orgs.item.customfields.definitions;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum DefinitionsPostRequestBodyDefinitionMember9ConfigScope implements ValuedEnum {
    Customer("customer"),
    Terrain("terrain");
    public final String value;
    DefinitionsPostRequestBodyDefinitionMember9ConfigScope(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static DefinitionsPostRequestBodyDefinitionMember9ConfigScope forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "customer": return Customer;
            case "terrain": return Terrain;
            default: return null;
        }
    }
}
