package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum MandateAgreementWithCustomerAndMandateAndSignedDocumentStatus implements ValuedEnum {
    ACTIVE("ACTIVE"),
    CANCELED("CANCELED"),
    EXPIRED("EXPIRED"),
    FAILED("FAILED"),
    REVOKED("REVOKED"),
    SENT("SENT"),
    SIGNED("SIGNED");
    public final String value;
    MandateAgreementWithCustomerAndMandateAndSignedDocumentStatus(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static MandateAgreementWithCustomerAndMandateAndSignedDocumentStatus forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "ACTIVE": return ACTIVE;
            case "CANCELED": return CANCELED;
            case "EXPIRED": return EXPIRED;
            case "FAILED": return FAILED;
            case "REVOKED": return REVOKED;
            case "SENT": return SENT;
            case "SIGNED": return SIGNED;
            default: return null;
        }
    }
}
