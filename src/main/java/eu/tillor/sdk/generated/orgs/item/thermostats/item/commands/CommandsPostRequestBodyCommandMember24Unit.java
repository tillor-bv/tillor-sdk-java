package eu.tillor.sdk.generated.orgs.item.thermostats.item.commands;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum CommandsPostRequestBodyCommandMember24Unit implements ValuedEnum {
    CELSIUS("CELSIUS"),
    FAHRENHEIT("FAHRENHEIT");
    public final String value;
    CommandsPostRequestBodyCommandMember24Unit(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static CommandsPostRequestBodyCommandMember24Unit forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "CELSIUS": return CELSIUS;
            case "FAHRENHEIT": return FAHRENHEIT;
            default: return null;
        }
    }
}
