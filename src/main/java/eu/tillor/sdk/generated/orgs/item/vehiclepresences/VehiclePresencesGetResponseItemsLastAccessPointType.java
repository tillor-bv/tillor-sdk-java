package eu.tillor.sdk.generated.orgs.item.vehiclepresences;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum VehiclePresencesGetResponseItemsLastAccessPointType implements ValuedEnum {
    ENTRANCE("ENTRANCE"),
    EXIT("EXIT");
    public final String value;
    VehiclePresencesGetResponseItemsLastAccessPointType(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static VehiclePresencesGetResponseItemsLastAccessPointType forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "ENTRANCE": return ENTRANCE;
            case "EXIT": return EXIT;
            default: return null;
        }
    }
}
