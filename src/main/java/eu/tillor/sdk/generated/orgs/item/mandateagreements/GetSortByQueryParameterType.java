package eu.tillor.sdk.generated.orgs.item.mandateagreements;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum GetSortByQueryParameterType implements ValuedEnum {
    Id("id"),
    Reference("reference"),
    Status("status"),
    Locale("locale"),
    TemplateVersion("templateVersion"),
    CustomerId("customerId"),
    DebtorName("debtorName"),
    DebtorEmail("debtorEmail"),
    CreditorSnapshot("creditorSnapshot"),
    ViewTokenHash("viewTokenHash"),
    ExpiresAt("expiresAt"),
    SignedAt("signedAt"),
    SignerIp("signerIp"),
    SignerUserAgent("signerUserAgent"),
    VerificationCodeHash("verificationCodeHash"),
    CodeSentAt("codeSentAt"),
    VerificationTarget("verificationTarget"),
    SignatureMethod("signatureMethod"),
    DocumentSha256("documentSha256"),
    SignedDocumentId("signedDocumentId"),
    MandateId("mandateId"),
    SelectedMethod("selectedMethod"),
    SetupPaymentId("setupPaymentId"),
    UseForUtilityBills("useForUtilityBills"),
    FailureReason("failureReason"),
    HalfwayReminderSentAt("halfwayReminderSentAt"),
    TwoDayReminderSentAt("twoDayReminderSentAt"),
    ExpiryDayReminderSentAt("expiryDayReminderSentAt"),
    CreatedById("createdById"),
    SignedOnDeviceById("signedOnDeviceById"),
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
            case "reference": return Reference;
            case "status": return Status;
            case "locale": return Locale;
            case "templateVersion": return TemplateVersion;
            case "customerId": return CustomerId;
            case "debtorName": return DebtorName;
            case "debtorEmail": return DebtorEmail;
            case "creditorSnapshot": return CreditorSnapshot;
            case "viewTokenHash": return ViewTokenHash;
            case "expiresAt": return ExpiresAt;
            case "signedAt": return SignedAt;
            case "signerIp": return SignerIp;
            case "signerUserAgent": return SignerUserAgent;
            case "verificationCodeHash": return VerificationCodeHash;
            case "codeSentAt": return CodeSentAt;
            case "verificationTarget": return VerificationTarget;
            case "signatureMethod": return SignatureMethod;
            case "documentSha256": return DocumentSha256;
            case "signedDocumentId": return SignedDocumentId;
            case "mandateId": return MandateId;
            case "selectedMethod": return SelectedMethod;
            case "setupPaymentId": return SetupPaymentId;
            case "useForUtilityBills": return UseForUtilityBills;
            case "failureReason": return FailureReason;
            case "halfwayReminderSentAt": return HalfwayReminderSentAt;
            case "twoDayReminderSentAt": return TwoDayReminderSentAt;
            case "expiryDayReminderSentAt": return ExpiryDayReminderSentAt;
            case "createdById": return CreatedById;
            case "signedOnDeviceById": return SignedOnDeviceById;
            case "createdAt": return CreatedAt;
            case "updatedAt": return UpdatedAt;
            default: return null;
        }
    }
}
