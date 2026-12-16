package eu.tillor.sdk.generated.orgs.item.thermostats.item.commands;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum CommandsGetResponseItemsThermostatControlStatus implements ValuedEnum {
    COOL_STAGE_1("COOL_STAGE_1"),
    COOL_STAGE_2("COOL_STAGE_2"),
    EM_HEAT("EM_HEAT"),
    HEAT_STAGE_1("HEAT_STAGE_1"),
    HEAT_STAGE_2("HEAT_STAGE_2"),
    HEAT_STAGE_3("HEAT_STAGE_3"),
    HEAT_STAGE_4("HEAT_STAGE_4"),
    STANDBY("STANDBY"),
    OpenapiJsonNullSentinelValue2BF936000FE44250987AE5DDB203E464("openapi-json-null-sentinel-value-2BF93600-0FE4-4250-987A-E5DDB203E464");
    public final String value;
    CommandsGetResponseItemsThermostatControlStatus(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static CommandsGetResponseItemsThermostatControlStatus forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "COOL_STAGE_1": return COOL_STAGE_1;
            case "COOL_STAGE_2": return COOL_STAGE_2;
            case "EM_HEAT": return EM_HEAT;
            case "HEAT_STAGE_1": return HEAT_STAGE_1;
            case "HEAT_STAGE_2": return HEAT_STAGE_2;
            case "HEAT_STAGE_3": return HEAT_STAGE_3;
            case "HEAT_STAGE_4": return HEAT_STAGE_4;
            case "STANDBY": return STANDBY;
            case "openapi-json-null-sentinel-value-2BF93600-0FE4-4250-987A-E5DDB203E464": return OpenapiJsonNullSentinelValue2BF936000FE44250987AE5DDB203E464;
            default: return null;
        }
    }
}
