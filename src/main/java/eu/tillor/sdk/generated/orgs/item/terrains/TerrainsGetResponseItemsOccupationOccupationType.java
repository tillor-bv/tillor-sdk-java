package eu.tillor.sdk.generated.orgs.item.terrains;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum TerrainsGetResponseItemsOccupationOccupationType implements ValuedEnum {
    OWN_ACCOMMODATION("OWN_ACCOMMODATION"),
    RENTAL_CARAVAN("RENTAL_CARAVAN");
    public final String value;
    TerrainsGetResponseItemsOccupationOccupationType(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static TerrainsGetResponseItemsOccupationOccupationType forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "OWN_ACCOMMODATION": return OWN_ACCOMMODATION;
            case "RENTAL_CARAVAN": return RENTAL_CARAVAN;
            default: return null;
        }
    }
}
