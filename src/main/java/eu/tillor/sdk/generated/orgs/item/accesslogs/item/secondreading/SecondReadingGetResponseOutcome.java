package eu.tillor.sdk.generated.orgs.item.accesslogs.item.secondreading;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum SecondReadingGetResponseOutcome implements ValuedEnum {
    CONFIRMED("CONFIRMED"),
    MISMATCH("MISMATCH"),
    NO_PLATE("NO_PLATE"),
    PARTIAL("PARTIAL"),
    REGISTRATION_SUSPECT("REGISTRATION_SUSPECT");
    public final String value;
    SecondReadingGetResponseOutcome(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static SecondReadingGetResponseOutcome forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "CONFIRMED": return CONFIRMED;
            case "MISMATCH": return MISMATCH;
            case "NO_PLATE": return NO_PLATE;
            case "PARTIAL": return PARTIAL;
            case "REGISTRATION_SUSPECT": return REGISTRATION_SUSPECT;
            default: return null;
        }
    }
}
