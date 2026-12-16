package eu.tillor.sdk.generated.orgs.item.customers.item.events;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum GetSortByQueryParameterType implements ValuedEnum {
    Id("id"),
    Type("type"),
    Metadata("metadata"),
    TranslationKey("translationKey"),
    TranslationData("translationData"),
    InvoiceId("invoiceId"),
    PaymentId("paymentId"),
    PaymentReportId("paymentReportId"),
    TriggeredById("triggeredById"),
    UserId("userId"),
    CustomerId("customerId"),
    OccupationId("occupationId"),
    TerrainId("terrainId"),
    MeterId("meterId"),
    MeterReadingId("meterReadingId"),
    ReservationId("reservationId"),
    ProductId("productId"),
    TaskId("taskId"),
    CommentId("commentId"),
    OrganizationSettingsId("organizationSettingsId"),
    OrganizationMembershipId("organizationMembershipId"),
    NativeDeviceId("nativeDeviceId"),
    OauthClientId("oauthClientId"),
    OauthConsentId("oauthConsentId"),
    AccessMethodId("accessMethodId"),
    ContactId("contactId"),
    CustomerInvoicingSettingsId("customerInvoicingSettingsId"),
    NfcTagId("nfcTagId"),
    IdentityDocumentScanId("identityDocumentScanId"),
    DocumentId("documentId"),
    MandateId("mandateId"),
    SignatureRequestId("signatureRequestId"),
    PaymentGroupId("paymentGroupId"),
    ControllerId("controllerId"),
    AccessPointId("accessPointId"),
    AccessControllerId("accessControllerId"),
    OrganizationId("organizationId"),
    OrganizationInvitationId("organizationInvitationId"),
    ApiKeyId("apiKeyId"),
    IntegrationInstallationId("integrationInstallationId"),
    WebhookId("webhookId"),
    AutomationId("automationId"),
    StaffGroupId("staffGroupId"),
    TerrainTypeId("terrainTypeId"),
    MeterCabinetId("meterCabinetId"),
    ThermostatId("thermostatId"),
    ControllerGroupId("controllerGroupId"),
    ControllerTariffPlanId("controllerTariffPlanId"),
    ControllerPaymentPointId("controllerPaymentPointId"),
    CustomFieldDefinitionId("customFieldDefinitionId"),
    CustomEnumId("customEnumId"),
    CustomerCommunicationSettingsId("customerCommunicationSettingsId"),
    TaskLabelId("taskLabelId"),
    InboxTagId("inboxTagId"),
    TaskViewId("taskViewId"),
    CustomerLedgerOpeningBalanceId("customerLedgerOpeningBalanceId"),
    BookingRateId("bookingRateId"),
    BookingExtraId("bookingExtraId"),
    BookingPromoCodeId("bookingPromoCodeId"),
    BookingClosureId("bookingClosureId"),
    TillieKnowledgeSourceId("tillieKnowledgeSourceId"),
    TillieInstructionId("tillieInstructionId"),
    TillieMcpServerId("tillieMcpServerId"),
    NfcTagDisplayNameId("nfcTagDisplayNameId"),
    AuditLogId("auditLogId"),
    ActorKind("actorKind"),
    ActorApiKeyId("actorApiKeyId"),
    ActorOauthClientId("actorOauthClientId"),
    ActorImpersonatedById("actorImpersonatedById"),
    ActorAutomationId("actorAutomationId"),
    ActorAutomationName("actorAutomationName"),
    ActorAutomationRunId("actorAutomationRunId"),
    OriginKind("originKind"),
    OriginId("originId"),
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
            case "metadata": return Metadata;
            case "translationKey": return TranslationKey;
            case "translationData": return TranslationData;
            case "invoiceId": return InvoiceId;
            case "paymentId": return PaymentId;
            case "paymentReportId": return PaymentReportId;
            case "triggeredById": return TriggeredById;
            case "userId": return UserId;
            case "customerId": return CustomerId;
            case "occupationId": return OccupationId;
            case "terrainId": return TerrainId;
            case "meterId": return MeterId;
            case "meterReadingId": return MeterReadingId;
            case "reservationId": return ReservationId;
            case "productId": return ProductId;
            case "taskId": return TaskId;
            case "commentId": return CommentId;
            case "organizationSettingsId": return OrganizationSettingsId;
            case "organizationMembershipId": return OrganizationMembershipId;
            case "nativeDeviceId": return NativeDeviceId;
            case "oauthClientId": return OauthClientId;
            case "oauthConsentId": return OauthConsentId;
            case "accessMethodId": return AccessMethodId;
            case "contactId": return ContactId;
            case "customerInvoicingSettingsId": return CustomerInvoicingSettingsId;
            case "nfcTagId": return NfcTagId;
            case "identityDocumentScanId": return IdentityDocumentScanId;
            case "documentId": return DocumentId;
            case "mandateId": return MandateId;
            case "signatureRequestId": return SignatureRequestId;
            case "paymentGroupId": return PaymentGroupId;
            case "controllerId": return ControllerId;
            case "accessPointId": return AccessPointId;
            case "accessControllerId": return AccessControllerId;
            case "organizationId": return OrganizationId;
            case "organizationInvitationId": return OrganizationInvitationId;
            case "apiKeyId": return ApiKeyId;
            case "integrationInstallationId": return IntegrationInstallationId;
            case "webhookId": return WebhookId;
            case "automationId": return AutomationId;
            case "staffGroupId": return StaffGroupId;
            case "terrainTypeId": return TerrainTypeId;
            case "meterCabinetId": return MeterCabinetId;
            case "thermostatId": return ThermostatId;
            case "controllerGroupId": return ControllerGroupId;
            case "controllerTariffPlanId": return ControllerTariffPlanId;
            case "controllerPaymentPointId": return ControllerPaymentPointId;
            case "customFieldDefinitionId": return CustomFieldDefinitionId;
            case "customEnumId": return CustomEnumId;
            case "customerCommunicationSettingsId": return CustomerCommunicationSettingsId;
            case "taskLabelId": return TaskLabelId;
            case "inboxTagId": return InboxTagId;
            case "taskViewId": return TaskViewId;
            case "customerLedgerOpeningBalanceId": return CustomerLedgerOpeningBalanceId;
            case "bookingRateId": return BookingRateId;
            case "bookingExtraId": return BookingExtraId;
            case "bookingPromoCodeId": return BookingPromoCodeId;
            case "bookingClosureId": return BookingClosureId;
            case "tillieKnowledgeSourceId": return TillieKnowledgeSourceId;
            case "tillieInstructionId": return TillieInstructionId;
            case "tillieMcpServerId": return TillieMcpServerId;
            case "nfcTagDisplayNameId": return NfcTagDisplayNameId;
            case "auditLogId": return AuditLogId;
            case "actorKind": return ActorKind;
            case "actorApiKeyId": return ActorApiKeyId;
            case "actorOauthClientId": return ActorOauthClientId;
            case "actorImpersonatedById": return ActorImpersonatedById;
            case "actorAutomationId": return ActorAutomationId;
            case "actorAutomationName": return ActorAutomationName;
            case "actorAutomationRunId": return ActorAutomationRunId;
            case "originKind": return OriginKind;
            case "originId": return OriginId;
            case "createdAt": return CreatedAt;
            case "updatedAt": return UpdatedAt;
            default: return null;
        }
    }
}
