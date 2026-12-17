package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum NfcTapResultRejectReason implements ValuedEnum {
    Insufficient_balance("insufficient_balance"),
    No_customer("no_customer"),
    No_tariff("no_tariff"),
    Not_allowed_here("not_allowed_here"),
    Tag_blocked("tag_blocked"),
    Tag_expired("tag_expired"),
    Tag_not_provisioned("tag_not_provisioned"),
    Tag_not_yet_active("tag_not_yet_active"),
    Wrong_credential("wrong_credential");
    public final String value;
    NfcTapResultRejectReason(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static NfcTapResultRejectReason forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "insufficient_balance": return Insufficient_balance;
            case "no_customer": return No_customer;
            case "no_tariff": return No_tariff;
            case "not_allowed_here": return Not_allowed_here;
            case "tag_blocked": return Tag_blocked;
            case "tag_expired": return Tag_expired;
            case "tag_not_provisioned": return Tag_not_provisioned;
            case "tag_not_yet_active": return Tag_not_yet_active;
            case "wrong_credential": return Wrong_credential;
            default: return null;
        }
    }
}
