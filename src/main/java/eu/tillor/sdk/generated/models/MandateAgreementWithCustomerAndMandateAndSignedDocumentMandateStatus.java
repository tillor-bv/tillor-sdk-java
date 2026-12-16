package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum MandateAgreementWithCustomerAndMandateAndSignedDocumentMandateStatus implements ValuedEnum {
    ACTIVE("ACTIVE"),
    CANCELED("CANCELED"),
    INACTIVE("INACTIVE"),
    PENDING("PENDING");
    public final String value;
    MandateAgreementWithCustomerAndMandateAndSignedDocumentMandateStatus(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static MandateAgreementWithCustomerAndMandateAndSignedDocumentMandateStatus forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "ACTIVE": return ACTIVE;
            case "CANCELED": return CANCELED;
            case "INACTIVE": return INACTIVE;
            case "PENDING": return PENDING;
            default: return null;
        }
    }
}
