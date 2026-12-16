package eu.tillor.sdk.generated.orgs.item.accesspointstateevents;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum AccessPointStateEventsGetResponseItemsAccessPointActuatorType implements ValuedEnum {
    CONNECTOR("CONNECTOR"),
    SHELLY("SHELLY"),
    UNIFI("UNIFI");
    public final String value;
    AccessPointStateEventsGetResponseItemsAccessPointActuatorType(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static AccessPointStateEventsGetResponseItemsAccessPointActuatorType forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "CONNECTOR": return CONNECTOR;
            case "SHELLY": return SHELLY;
            case "UNIFI": return UNIFI;
            default: return null;
        }
    }
}
