package eu.tillor.sdk.generated.orgs.item.terraintypes.item;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum TerrainTypesGetResponseBookingExtrasUnit implements ValuedEnum {
    PER_NIGHT("PER_NIGHT"),
    PER_PERSON("PER_PERSON"),
    PER_PERSON_PER_NIGHT("PER_PERSON_PER_NIGHT"),
    PER_STAY("PER_STAY");
    public final String value;
    TerrainTypesGetResponseBookingExtrasUnit(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static TerrainTypesGetResponseBookingExtrasUnit forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "PER_NIGHT": return PER_NIGHT;
            case "PER_PERSON": return PER_PERSON;
            case "PER_PERSON_PER_NIGHT": return PER_PERSON_PER_NIGHT;
            case "PER_STAY": return PER_STAY;
            default: return null;
        }
    }
}
