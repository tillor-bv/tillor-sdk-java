package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum SignatureRequestWithCustomerAndFieldsAndSignersStatus implements ValuedEnum {
    CANCELED("CANCELED"),
    COMPLETED("COMPLETED"),
    DECLINED("DECLINED"),
    DRAFT("DRAFT"),
    EXPIRED("EXPIRED"),
    IN_PROGRESS("IN_PROGRESS");
    public final String value;
    SignatureRequestWithCustomerAndFieldsAndSignersStatus(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static SignatureRequestWithCustomerAndFieldsAndSignersStatus forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "CANCELED": return CANCELED;
            case "COMPLETED": return COMPLETED;
            case "DECLINED": return DECLINED;
            case "DRAFT": return DRAFT;
            case "EXPIRED": return EXPIRED;
            case "IN_PROGRESS": return IN_PROGRESS;
            default: return null;
        }
    }
}
