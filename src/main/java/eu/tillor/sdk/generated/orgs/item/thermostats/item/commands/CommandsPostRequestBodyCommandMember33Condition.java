package eu.tillor.sdk.generated.orgs.item.thermostats.item.commands;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum CommandsPostRequestBodyCommandMember33Condition implements ValuedEnum {
    DISABLED("DISABLED"),
    BELOW("BELOW"),
    ABOVE("ABOVE"),
    BETWEEN("BETWEEN"),
    OUTSIDE("OUTSIDE");
    public final String value;
    CommandsPostRequestBodyCommandMember33Condition(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static CommandsPostRequestBodyCommandMember33Condition forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "DISABLED": return DISABLED;
            case "BELOW": return BELOW;
            case "ABOVE": return ABOVE;
            case "BETWEEN": return BETWEEN;
            case "OUTSIDE": return OUTSIDE;
            default: return null;
        }
    }
}
