package eu.tillor.sdk.generated.orgs.item.payments.ingestexternal;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum IngestExternalPostRequestBodyMember2Method implements ValuedEnum {
    BANK_TRANSFER("BANK_TRANSFER"),
    CASH("CASH"),
    OTHERS("OTHERS"),
    VOUCHER("VOUCHER");
    public final String value;
    IngestExternalPostRequestBodyMember2Method(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static IngestExternalPostRequestBodyMember2Method forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "BANK_TRANSFER": return BANK_TRANSFER;
            case "CASH": return CASH;
            case "OTHERS": return OTHERS;
            case "VOUCHER": return VOUCHER;
            default: return null;
        }
    }
}
