package eu.tillor.sdk.generated.orgs.item.controllerstarts;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum ControllerStartsGetResponseItemsFailureReason implements ValuedEnum {
    CONFIRM_TIMEOUT("CONFIRM_TIMEOUT"),
    CONTROLLER_OFFLINE("CONTROLLER_OFFLINE"),
    DEVICE_REPORTED_FAILURE("DEVICE_REPORTED_FAILURE"),
    PUBLISH_FAILED("PUBLISH_FAILED"),
    OpenapiJsonNullSentinelValue2BF936000FE44250987AE5DDB203E464("openapi-json-null-sentinel-value-2BF93600-0FE4-4250-987A-E5DDB203E464");
    public final String value;
    ControllerStartsGetResponseItemsFailureReason(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static ControllerStartsGetResponseItemsFailureReason forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "CONFIRM_TIMEOUT": return CONFIRM_TIMEOUT;
            case "CONTROLLER_OFFLINE": return CONTROLLER_OFFLINE;
            case "DEVICE_REPORTED_FAILURE": return DEVICE_REPORTED_FAILURE;
            case "PUBLISH_FAILED": return PUBLISH_FAILED;
            case "openapi-json-null-sentinel-value-2BF93600-0FE4-4250-987A-E5DDB203E464": return OpenapiJsonNullSentinelValue2BF936000FE44250987AE5DDB203E464;
            default: return null;
        }
    }
}
