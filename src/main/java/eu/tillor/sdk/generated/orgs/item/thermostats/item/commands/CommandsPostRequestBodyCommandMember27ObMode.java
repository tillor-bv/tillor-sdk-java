package eu.tillor.sdk.generated.orgs.item.thermostats.item.commands;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum CommandsPostRequestBodyCommandMember27ObMode implements ValuedEnum {
    ON_COOL("ON_COOL"),
    ON_HEAT("ON_HEAT"),
    HOLD("HOLD");
    public final String value;
    CommandsPostRequestBodyCommandMember27ObMode(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static CommandsPostRequestBodyCommandMember27ObMode forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "ON_COOL": return ON_COOL;
            case "ON_HEAT": return ON_HEAT;
            case "HOLD": return HOLD;
            default: return null;
        }
    }
}
