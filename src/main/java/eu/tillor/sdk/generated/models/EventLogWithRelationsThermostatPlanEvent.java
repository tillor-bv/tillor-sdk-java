package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum EventLogWithRelationsThermostatPlanEvent implements ValuedEnum {
    AWAY("AWAY"),
    HOME("HOME"),
    NOT_EXECUTED("NOT_EXECUTED"),
    SLEEP("SLEEP"),
    WAKE("WAKE"),
    OpenapiJsonNullSentinelValue2BF936000FE44250987AE5DDB203E464("openapi-json-null-sentinel-value-2BF93600-0FE4-4250-987A-E5DDB203E464");
    public final String value;
    EventLogWithRelationsThermostatPlanEvent(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static EventLogWithRelationsThermostatPlanEvent forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "AWAY": return AWAY;
            case "HOME": return HOME;
            case "NOT_EXECUTED": return NOT_EXECUTED;
            case "SLEEP": return SLEEP;
            case "WAKE": return WAKE;
            case "openapi-json-null-sentinel-value-2BF93600-0FE4-4250-987A-E5DDB203E464": return OpenapiJsonNullSentinelValue2BF936000FE44250987AE5DDB203E464;
            default: return null;
        }
    }
}
