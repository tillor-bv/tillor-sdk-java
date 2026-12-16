package eu.tillor.sdk.generated.orgs.item.thermostats.item.commands;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum CommandsPostRequestBodyCommandMember33AlarmType implements ValuedEnum {
    THRESHOLD("THRESHOLD"),
    CONTINUOUS_LOW("CONTINUOUS_LOW"),
    CONTINUOUS_HIGH("CONTINUOUS_HIGH");
    public final String value;
    CommandsPostRequestBodyCommandMember33AlarmType(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static CommandsPostRequestBodyCommandMember33AlarmType forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "THRESHOLD": return THRESHOLD;
            case "CONTINUOUS_LOW": return CONTINUOUS_LOW;
            case "CONTINUOUS_HIGH": return CONTINUOUS_HIGH;
            default: return null;
        }
    }
}
