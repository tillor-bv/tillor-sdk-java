package eu.tillor.sdk.generated.orgs.item.thermostats.item.commands;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum CommandsPostRequestBodyCommandMember38OfflineMode implements ValuedEnum {
    KEEP("KEEP"),
    THERMOSTAT("THERMOSTAT"),
    OFF("OFF");
    public final String value;
    CommandsPostRequestBodyCommandMember38OfflineMode(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static CommandsPostRequestBodyCommandMember38OfflineMode forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "KEEP": return KEEP;
            case "THERMOSTAT": return THERMOSTAT;
            case "OFF": return OFF;
            default: return null;
        }
    }
}
