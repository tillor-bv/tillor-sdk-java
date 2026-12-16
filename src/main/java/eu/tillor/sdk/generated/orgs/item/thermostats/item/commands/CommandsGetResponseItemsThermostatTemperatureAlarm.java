package eu.tillor.sdk.generated.orgs.item.thermostats.item.commands;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum CommandsGetResponseItemsThermostatTemperatureAlarm implements ValuedEnum {
    AUXILIARY_HEATING_TIMEOUT("AUXILIARY_HEATING_TIMEOUT"),
    EMERGENCY_HEATING_TIMEOUT("EMERGENCY_HEATING_TIMEOUT"),
    FREEZE_PROTECTION("FREEZE_PROTECTION"),
    PERSISTENT_HIGH_TEMPERATURE("PERSISTENT_HIGH_TEMPERATURE"),
    PERSISTENT_LOW_TEMPERATURE("PERSISTENT_LOW_TEMPERATURE"),
    THRESHOLD("THRESHOLD"),
    OpenapiJsonNullSentinelValue2BF936000FE44250987AE5DDB203E464("openapi-json-null-sentinel-value-2BF93600-0FE4-4250-987A-E5DDB203E464");
    public final String value;
    CommandsGetResponseItemsThermostatTemperatureAlarm(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static CommandsGetResponseItemsThermostatTemperatureAlarm forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "AUXILIARY_HEATING_TIMEOUT": return AUXILIARY_HEATING_TIMEOUT;
            case "EMERGENCY_HEATING_TIMEOUT": return EMERGENCY_HEATING_TIMEOUT;
            case "FREEZE_PROTECTION": return FREEZE_PROTECTION;
            case "PERSISTENT_HIGH_TEMPERATURE": return PERSISTENT_HIGH_TEMPERATURE;
            case "PERSISTENT_LOW_TEMPERATURE": return PERSISTENT_LOW_TEMPERATURE;
            case "THRESHOLD": return THRESHOLD;
            case "openapi-json-null-sentinel-value-2BF93600-0FE4-4250-987A-E5DDB203E464": return OpenapiJsonNullSentinelValue2BF936000FE44250987AE5DDB203E464;
            default: return null;
        }
    }
}
