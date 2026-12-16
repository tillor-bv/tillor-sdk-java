package eu.tillor.sdk.generated.orgs.item.thermostats.item.commands;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum CommandsGetResponseItemsThermostatTemperatureSensorError implements ValuedEnum {
    OUT_OF_RANGE("OUT_OF_RANGE"),
    READ_FAILED("READ_FAILED"),
    OpenapiJsonNullSentinelValue2BF936000FE44250987AE5DDB203E464("openapi-json-null-sentinel-value-2BF93600-0FE4-4250-987A-E5DDB203E464");
    public final String value;
    CommandsGetResponseItemsThermostatTemperatureSensorError(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static CommandsGetResponseItemsThermostatTemperatureSensorError forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "OUT_OF_RANGE": return OUT_OF_RANGE;
            case "READ_FAILED": return READ_FAILED;
            case "openapi-json-null-sentinel-value-2BF93600-0FE4-4250-987A-E5DDB203E464": return OpenapiJsonNullSentinelValue2BF936000FE44250987AE5DDB203E464;
            default: return null;
        }
    }
}
