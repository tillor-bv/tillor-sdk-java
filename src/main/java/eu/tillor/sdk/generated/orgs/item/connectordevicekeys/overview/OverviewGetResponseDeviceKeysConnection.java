package eu.tillor.sdk.generated.orgs.item.connectordevicekeys.overview;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum OverviewGetResponseDeviceKeysConnection implements ValuedEnum {
    CONNECTED("CONNECTED"),
    OFFLINE("OFFLINE"),
    NEVER("NEVER"),
    OpenapiJsonNullSentinelValue2BF936000FE44250987AE5DDB203E464("openapi-json-null-sentinel-value-2BF93600-0FE4-4250-987A-E5DDB203E464");
    public final String value;
    OverviewGetResponseDeviceKeysConnection(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static OverviewGetResponseDeviceKeysConnection forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "CONNECTED": return CONNECTED;
            case "OFFLINE": return OFFLINE;
            case "NEVER": return NEVER;
            case "openapi-json-null-sentinel-value-2BF93600-0FE4-4250-987A-E5DDB203E464": return OpenapiJsonNullSentinelValue2BF936000FE44250987AE5DDB203E464;
            default: return null;
        }
    }
}
