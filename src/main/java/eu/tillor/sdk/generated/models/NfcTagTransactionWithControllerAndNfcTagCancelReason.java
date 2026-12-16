package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum NfcTagTransactionWithControllerAndNfcTagCancelReason implements ValuedEnum {
    CARD_WRITE_FAILED("CARD_WRITE_FAILED"),
    EXPIRED("EXPIRED"),
    INSUFFICIENT_BALANCE("INSUFFICIENT_BALANCE"),
    UNAUTHORIZED("UNAUTHORIZED"),
    OpenapiJsonNullSentinelValue2BF936000FE44250987AE5DDB203E464("openapi-json-null-sentinel-value-2BF93600-0FE4-4250-987A-E5DDB203E464");
    public final String value;
    NfcTagTransactionWithControllerAndNfcTagCancelReason(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static NfcTagTransactionWithControllerAndNfcTagCancelReason forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "CARD_WRITE_FAILED": return CARD_WRITE_FAILED;
            case "EXPIRED": return EXPIRED;
            case "INSUFFICIENT_BALANCE": return INSUFFICIENT_BALANCE;
            case "UNAUTHORIZED": return UNAUTHORIZED;
            case "openapi-json-null-sentinel-value-2BF93600-0FE4-4250-987A-E5DDB203E464": return OpenapiJsonNullSentinelValue2BF936000FE44250987AE5DDB203E464;
            default: return null;
        }
    }
}
