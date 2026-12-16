package eu.tillor.sdk.generated.orgs.item.customfields.definitions;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum DefinitionsPostRequestBodyDefinitionMember3ConfigDisplay implements ValuedEnum {
    Input("input"),
    Stepper("stepper");
    public final String value;
    DefinitionsPostRequestBodyDefinitionMember3ConfigDisplay(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static DefinitionsPostRequestBodyDefinitionMember3ConfigDisplay forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "input": return Input;
            case "stepper": return Stepper;
            default: return null;
        }
    }
}
