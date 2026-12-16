package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum VehiclePresenceStatus implements ValuedEnum {
    GHOST("GHOST"),
    INSIDE("INSIDE"),
    LEFT("LEFT");
    public final String value;
    VehiclePresenceStatus(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static VehiclePresenceStatus forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "GHOST": return GHOST;
            case "INSIDE": return INSIDE;
            case "LEFT": return LEFT;
            default: return null;
        }
    }
}
