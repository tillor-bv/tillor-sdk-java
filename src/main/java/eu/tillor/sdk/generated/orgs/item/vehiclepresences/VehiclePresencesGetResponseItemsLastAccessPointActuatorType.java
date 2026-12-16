package eu.tillor.sdk.generated.orgs.item.vehiclepresences;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum VehiclePresencesGetResponseItemsLastAccessPointActuatorType implements ValuedEnum {
    CONNECTOR("CONNECTOR"),
    SHELLY("SHELLY"),
    UNIFI("UNIFI");
    public final String value;
    VehiclePresencesGetResponseItemsLastAccessPointActuatorType(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static VehiclePresencesGetResponseItemsLastAccessPointActuatorType forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "CONNECTOR": return CONNECTOR;
            case "SHELLY": return SHELLY;
            case "UNIFI": return UNIFI;
            default: return null;
        }
    }
}
