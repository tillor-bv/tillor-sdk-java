package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum MeterAnomalyKind implements ValuedEnum {
    FLAT_WHILE_PRESENT("FLAT_WHILE_PRESENT"),
    UNDER_REGISTERING("UNDER_REGISTERING");
    public final String value;
    MeterAnomalyKind(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static MeterAnomalyKind forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "FLAT_WHILE_PRESENT": return FLAT_WHILE_PRESENT;
            case "UNDER_REGISTERING": return UNDER_REGISTERING;
            default: return null;
        }
    }
}
