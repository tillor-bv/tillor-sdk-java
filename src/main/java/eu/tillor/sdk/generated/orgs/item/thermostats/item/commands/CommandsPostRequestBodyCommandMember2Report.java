package eu.tillor.sdk.generated.orgs.item.thermostats.item.commands;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum CommandsPostRequestBodyCommandMember2Report implements ValuedEnum {
    PLAN("PLAN"),
    PERIODIC("PERIODIC");
    public final String value;
    CommandsPostRequestBodyCommandMember2Report(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static CommandsPostRequestBodyCommandMember2Report forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "PLAN": return PLAN;
            case "PERIODIC": return PERIODIC;
            default: return null;
        }
    }
}
