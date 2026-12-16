package eu.tillor.sdk.generated.orgs.item.thermostats.item.commands;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum CommandsPostRequestBodyCommandMember37Permission implements ValuedEnum {
    THERMOSTAT("THERMOSTAT"),
    REMOTE_CONTROL("REMOTE_CONTROL");
    public final String value;
    CommandsPostRequestBodyCommandMember37Permission(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static CommandsPostRequestBodyCommandMember37Permission forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "THERMOSTAT": return THERMOSTAT;
            case "REMOTE_CONTROL": return REMOTE_CONTROL;
            default: return null;
        }
    }
}
