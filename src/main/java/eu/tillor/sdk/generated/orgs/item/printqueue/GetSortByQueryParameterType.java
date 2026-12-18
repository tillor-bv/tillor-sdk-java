package eu.tillor.sdk.generated.orgs.item.printqueue;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum GetSortByQueryParameterType implements ValuedEnum {
    Id("id"),
    Type("type"),
    ReferenceId("referenceId"),
    Status("status"),
    InvoiceId("invoiceId"),
    PaymentReportId("paymentReportId"),
    AccessMethodId("accessMethodId"),
    IdentityDocumentScanId("identityDocumentScanId"),
    TaskId("taskId"),
    DocumentId("documentId"),
    PdfUrl("pdfUrl"),
    ScheduledAt("scheduledAt"),
    AttemptCount("attemptCount"),
    LastError("lastError"),
    OutcomeUncertain("outcomeUncertain"),
    DispatchRevision("dispatchRevision"),
    ClaimedAt("claimedAt"),
    FinishedAt("finishedAt"),
    CreatedAt("createdAt"),
    UpdatedAt("updatedAt");
    public final String value;
    GetSortByQueryParameterType(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static GetSortByQueryParameterType forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "id": return Id;
            case "type": return Type;
            case "referenceId": return ReferenceId;
            case "status": return Status;
            case "invoiceId": return InvoiceId;
            case "paymentReportId": return PaymentReportId;
            case "accessMethodId": return AccessMethodId;
            case "identityDocumentScanId": return IdentityDocumentScanId;
            case "taskId": return TaskId;
            case "documentId": return DocumentId;
            case "pdfUrl": return PdfUrl;
            case "scheduledAt": return ScheduledAt;
            case "attemptCount": return AttemptCount;
            case "lastError": return LastError;
            case "outcomeUncertain": return OutcomeUncertain;
            case "dispatchRevision": return DispatchRevision;
            case "claimedAt": return ClaimedAt;
            case "finishedAt": return FinishedAt;
            case "createdAt": return CreatedAt;
            case "updatedAt": return UpdatedAt;
            default: return null;
        }
    }
}
