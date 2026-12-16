package eu.tillor.sdk.generated.orgs.item.reservations.item.extras;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum ExtrasPostRequestBodyUnit implements ValuedEnum {
    PER_STAY("PER_STAY"),
    PER_NIGHT("PER_NIGHT"),
    PER_PERSON("PER_PERSON"),
    PER_PERSON_PER_NIGHT("PER_PERSON_PER_NIGHT");
    public final String value;
    ExtrasPostRequestBodyUnit(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static ExtrasPostRequestBodyUnit forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "PER_STAY": return PER_STAY;
            case "PER_NIGHT": return PER_NIGHT;
            case "PER_PERSON": return PER_PERSON;
            case "PER_PERSON_PER_NIGHT": return PER_PERSON_PER_NIGHT;
            default: return null;
        }
    }
}
