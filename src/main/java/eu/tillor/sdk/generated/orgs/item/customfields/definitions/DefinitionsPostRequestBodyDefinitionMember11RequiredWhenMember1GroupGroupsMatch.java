package eu.tillor.sdk.generated.orgs.item.customfields.definitions;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum DefinitionsPostRequestBodyDefinitionMember11RequiredWhenMember1GroupGroupsMatch implements ValuedEnum {
    All("all"),
    Any("any");
    public final String value;
    DefinitionsPostRequestBodyDefinitionMember11RequiredWhenMember1GroupGroupsMatch(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static DefinitionsPostRequestBodyDefinitionMember11RequiredWhenMember1GroupGroupsMatch forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "all": return All;
            case "any": return Any;
            default: return null;
        }
    }
}
