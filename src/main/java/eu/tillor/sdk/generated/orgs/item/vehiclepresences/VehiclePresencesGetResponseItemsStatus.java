package eu.tillor.sdk.generated.orgs.item.vehiclepresences;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum VehiclePresencesGetResponseItemsStatus implements ValuedEnum {
    GHOST("GHOST"),
    INSIDE("INSIDE"),
    LEFT("LEFT");
    public final String value;
    VehiclePresencesGetResponseItemsStatus(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static VehiclePresencesGetResponseItemsStatus forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "GHOST": return GHOST;
            case "INSIDE": return INSIDE;
            case "LEFT": return LEFT;
            default: return null;
        }
    }
}
