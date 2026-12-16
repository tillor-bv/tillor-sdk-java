package eu.tillor.sdk.generated.orgs.item.thermostats.item.commands;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum CommandsPostRequestBodyCommandMember24EntriesFanMode implements ValuedEnum {
    AUTO("AUTO"),
    ON("ON"),
    CIRCULATE("CIRCULATE");
    public final String value;
    CommandsPostRequestBodyCommandMember24EntriesFanMode(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static CommandsPostRequestBodyCommandMember24EntriesFanMode forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "AUTO": return AUTO;
            case "ON": return ON;
            case "CIRCULATE": return CIRCULATE;
            default: return null;
        }
    }
}
