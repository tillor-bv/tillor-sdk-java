package eu.tillor.sdk.generated.orgs.item.thermostats.item.commands;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum CommandsPostRequestBodyCommandMember28ObMode implements ValuedEnum {
    ON_COOL("ON_COOL"),
    ON_HEAT("ON_HEAT");
    public final String value;
    CommandsPostRequestBodyCommandMember28ObMode(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static CommandsPostRequestBodyCommandMember28ObMode forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "ON_COOL": return ON_COOL;
            case "ON_HEAT": return ON_HEAT;
            default: return null;
        }
    }
}
