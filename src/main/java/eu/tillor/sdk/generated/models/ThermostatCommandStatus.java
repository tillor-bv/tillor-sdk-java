package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum ThermostatCommandStatus implements ValuedEnum {
    APPLIED("APPLIED"),
    CANCELED("CANCELED"),
    FAILED("FAILED"),
    PENDING("PENDING"),
    REJECTED("REJECTED"),
    SENT("SENT"),
    SUPERSEDED("SUPERSEDED"),
    UNCONFIRMED("UNCONFIRMED");
    public final String value;
    ThermostatCommandStatus(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static ThermostatCommandStatus forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "APPLIED": return APPLIED;
            case "CANCELED": return CANCELED;
            case "FAILED": return FAILED;
            case "PENDING": return PENDING;
            case "REJECTED": return REJECTED;
            case "SENT": return SENT;
            case "SUPERSEDED": return SUPERSEDED;
            case "UNCONFIRMED": return UNCONFIRMED;
            default: return null;
        }
    }
}
