package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum EventLogWithRelationsBookingExtraUnit implements ValuedEnum {
    PER_NIGHT("PER_NIGHT"),
    PER_PERSON("PER_PERSON"),
    PER_PERSON_PER_NIGHT("PER_PERSON_PER_NIGHT"),
    PER_STAY("PER_STAY");
    public final String value;
    EventLogWithRelationsBookingExtraUnit(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static EventLogWithRelationsBookingExtraUnit forValue(@jakarta.annotation.Nonnull final String searchValue) {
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
