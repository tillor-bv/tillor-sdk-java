package eu.tillor.sdk.generated.orgs.item.thermostats.item.commands;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum CommandsPostRequestBodyCommandMember24EntriesMode implements ValuedEnum {
    HEAT("HEAT"),
    EM_HEAT("EM_HEAT"),
    COOL("COOL"),
    AUTO("AUTO");
    public final String value;
    CommandsPostRequestBodyCommandMember24EntriesMode(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static CommandsPostRequestBodyCommandMember24EntriesMode forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "HEAT": return HEAT;
            case "EM_HEAT": return EM_HEAT;
            case "COOL": return COOL;
            case "AUTO": return AUTO;
            default: return null;
        }
    }
}
