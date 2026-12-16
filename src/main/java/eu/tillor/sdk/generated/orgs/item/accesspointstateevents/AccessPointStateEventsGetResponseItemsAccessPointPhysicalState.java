package eu.tillor.sdk.generated.orgs.item.accesspointstateevents;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum AccessPointStateEventsGetResponseItemsAccessPointPhysicalState implements ValuedEnum {
    CLOSED("CLOSED"),
    MOVING("MOVING"),
    OPEN("OPEN"),
    UNKNOWN("UNKNOWN");
    public final String value;
    AccessPointStateEventsGetResponseItemsAccessPointPhysicalState(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static AccessPointStateEventsGetResponseItemsAccessPointPhysicalState forValue(@jakarta.annotation.Nonnull final String searchValue) {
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
