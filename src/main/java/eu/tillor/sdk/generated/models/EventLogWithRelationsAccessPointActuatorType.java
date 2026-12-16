package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum EventLogWithRelationsAccessPointActuatorType implements ValuedEnum {
    CONNECTOR("CONNECTOR"),
    SHELLY("SHELLY"),
    UNIFI("UNIFI");
    public final String value;
    EventLogWithRelationsAccessPointActuatorType(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static EventLogWithRelationsAccessPointActuatorType forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "CONNECTOR": return CONNECTOR;
            case "SHELLY": return SHELLY;
            case "UNIFI": return UNIFI;
            default: return null;
        }
    }
}
