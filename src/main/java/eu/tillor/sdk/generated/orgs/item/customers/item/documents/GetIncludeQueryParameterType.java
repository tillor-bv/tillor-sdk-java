package eu.tillor.sdk.generated.orgs.item.customers.item.documents;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum GetIncludeQueryParameterType implements ValuedEnum {
    Customer("customer"),
    MandateAgreement("mandateAgreement"),
    SignatureRequestSources("signatureRequestSources"),
    SignatureRequestSigned("signatureRequestSigned"),
    EventLogs("eventLogs"),
    AuditLogs("auditLogs"),
    PrintQueueJobs("printQueueJobs");
    public final String value;
    GetIncludeQueryParameterType(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static GetIncludeQueryParameterType forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "customer": return Customer;
            case "mandateAgreement": return MandateAgreement;
            case "signatureRequestSources": return SignatureRequestSources;
            case "signatureRequestSigned": return SignatureRequestSigned;
            case "eventLogs": return EventLogs;
            case "auditLogs": return AuditLogs;
            case "printQueueJobs": return PrintQueueJobs;
            default: return null;
        }
    }
}
