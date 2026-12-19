package eu.tillor.sdk.generated.orgs.item.accessmethods;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum AccessMethodsGetResponseItemsLastAccessLogEntrySecondReadingOutcome implements ValuedEnum {
    CONFIRMED("CONFIRMED"),
    MISMATCH("MISMATCH"),
    NO_PLATE("NO_PLATE"),
    PARTIAL("PARTIAL"),
    REGISTRATION_SUSPECT("REGISTRATION_SUSPECT"),
    OpenapiJsonNullSentinelValue2BF936000FE44250987AE5DDB203E464("openapi-json-null-sentinel-value-2BF93600-0FE4-4250-987A-E5DDB203E464");
    public final String value;
    AccessMethodsGetResponseItemsLastAccessLogEntrySecondReadingOutcome(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static AccessMethodsGetResponseItemsLastAccessLogEntrySecondReadingOutcome forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "CONFIRMED": return CONFIRMED;
            case "MISMATCH": return MISMATCH;
            case "NO_PLATE": return NO_PLATE;
            case "PARTIAL": return PARTIAL;
            case "REGISTRATION_SUSPECT": return REGISTRATION_SUSPECT;
            case "openapi-json-null-sentinel-value-2BF93600-0FE4-4250-987A-E5DDB203E464": return OpenapiJsonNullSentinelValue2BF936000FE44250987AE5DDB203E464;
            default: return null;
        }
    }
}
