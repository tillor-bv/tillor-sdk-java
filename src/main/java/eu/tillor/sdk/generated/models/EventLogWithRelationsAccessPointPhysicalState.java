package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum EventLogWithRelationsAccessPointPhysicalState implements ValuedEnum {
    CLOSED("CLOSED"),
    MOVING("MOVING"),
    OPEN("OPEN"),
    UNKNOWN("UNKNOWN");
    public final String value;
    EventLogWithRelationsAccessPointPhysicalState(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static EventLogWithRelationsAccessPointPhysicalState forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "CLOSED": return CLOSED;
            case "MOVING": return MOVING;
            case "OPEN": return OPEN;
            case "UNKNOWN": return UNKNOWN;
            default: return null;
        }
    }
}
