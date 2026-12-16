package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum PostNotificationDeliveryTrackingStatus implements ValuedEnum {
    HANDED_TO_POST("HANDED_TO_POST"),
    IN_PRINTCENTER("IN_PRINTCENTER"),
    PROCESSING("PROCESSING"),
    RECEIVED("RECEIVED"),
    VALIDATED("VALIDATED"),
    OpenapiJsonNullSentinelValue2BF936000FE44250987AE5DDB203E464("openapi-json-null-sentinel-value-2BF93600-0FE4-4250-987A-E5DDB203E464");
    public final String value;
    PostNotificationDeliveryTrackingStatus(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static PostNotificationDeliveryTrackingStatus forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "HANDED_TO_POST": return HANDED_TO_POST;
            case "IN_PRINTCENTER": return IN_PRINTCENTER;
            case "PROCESSING": return PROCESSING;
            case "RECEIVED": return RECEIVED;
            case "VALIDATED": return VALIDATED;
            case "openapi-json-null-sentinel-value-2BF93600-0FE4-4250-987A-E5DDB203E464": return OpenapiJsonNullSentinelValue2BF936000FE44250987AE5DDB203E464;
            default: return null;
        }
    }
}
