package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum NfcTagTransactionWithControllerAndNfcTagCancelReason implements ValuedEnum {
    CARD_WRITE_FAILED("CARD_WRITE_FAILED"),
    EXPIRED("EXPIRED"),
    INSUFFICIENT_BALANCE("INSUFFICIENT_BALANCE"),
    NOT_ALLOWED_HERE("NOT_ALLOWED_HERE"),
    NO_CUSTOMER("NO_CUSTOMER"),
    NO_TARIFF("NO_TARIFF"),
    TAG_BLOCKED("TAG_BLOCKED"),
    TAG_EXPIRED("TAG_EXPIRED"),
    TAG_NOT_PROVISIONED("TAG_NOT_PROVISIONED"),
    TAG_NOT_YET_ACTIVE("TAG_NOT_YET_ACTIVE"),
    UNAUTHORIZED("UNAUTHORIZED"),
    WRONG_CREDENTIAL("WRONG_CREDENTIAL"),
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
            case "NOT_ALLOWED_HERE": return NOT_ALLOWED_HERE;
            case "NO_CUSTOMER": return NO_CUSTOMER;
            case "NO_TARIFF": return NO_TARIFF;
            case "TAG_BLOCKED": return TAG_BLOCKED;
            case "TAG_EXPIRED": return TAG_EXPIRED;
            case "TAG_NOT_PROVISIONED": return TAG_NOT_PROVISIONED;
            case "TAG_NOT_YET_ACTIVE": return TAG_NOT_YET_ACTIVE;
            case "UNAUTHORIZED": return UNAUTHORIZED;
            case "WRONG_CREDENTIAL": return WRONG_CREDENTIAL;
            case "openapi-json-null-sentinel-value-2BF93600-0FE4-4250-987A-E5DDB203E464": return OpenapiJsonNullSentinelValue2BF936000FE44250987AE5DDB203E464;
            default: return null;
        }
    }
}
