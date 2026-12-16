package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import com.microsoft.kiota.serialization.UntypedNode;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class EventLogWithRelations implements AdditionalDataHolder, Parsable {
    /**
     * Only in the response when the request has `include=accessController`.
     */
    private EventLogWithRelationsAccessController accessController;
    /**
     * The accessControllerId property
     */
    private String accessControllerId;
    /**
     * Only in the response when the request has `include=accessMethod`.
     */
    private EventLogWithRelationsAccessMethod accessMethod;
    /**
     * The accessMethodId property
     */
    private String accessMethodId;
    /**
     * Only in the response when the request has `include=accessPoint`.
     */
    private EventLogWithRelationsAccessPoint accessPoint;
    /**
     * The accessPointId property
     */
    private String accessPointId;
    /**
     * The actorApiKeyId property
     */
    private String actorApiKeyId;
    /**
     * The actorAutomationId property
     */
    private String actorAutomationId;
    /**
     * The actorAutomationName property
     */
    private String actorAutomationName;
    /**
     * The actorAutomationRunId property
     */
    private String actorAutomationRunId;
    /**
     * The actorImpersonatedById property
     */
    private String actorImpersonatedById;
    /**
     * The actorKind property
     */
    private EventLogWithRelationsActorKind actorKind;
    /**
     * The actorOauthClientId property
     */
    private String actorOauthClientId;
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The apiKeyId property
     */
    private String apiKeyId;
    /**
     * Only in the response when the request has `include=attachments`.
     */
    private java.util.List<Attachment> attachments;
    /**
     * Only in the response when the request has `include=auditLog`.
     */
    private EventLogWithRelationsAuditLog auditLog;
    /**
     * The auditLogId property
     */
    private String auditLogId;
    /**
     * Only in the response when the request has `include=automation`.
     */
    private EventLogWithRelationsAutomation automation;
    /**
     * The automationId property
     */
    private String automationId;
    /**
     * Only in the response when the request has `include=bookingClosure`.
     */
    private EventLogWithRelationsBookingClosure bookingClosure;
    /**
     * The bookingClosureId property
     */
    private String bookingClosureId;
    /**
     * Only in the response when the request has `include=bookingExtra`.
     */
    private EventLogWithRelationsBookingExtra bookingExtra;
    /**
     * The bookingExtraId property
     */
    private String bookingExtraId;
    /**
     * Only in the response when the request has `include=bookingPromoCode`.
     */
    private EventLogWithRelationsBookingPromoCode bookingPromoCode;
    /**
     * The bookingPromoCodeId property
     */
    private String bookingPromoCodeId;
    /**
     * Only in the response when the request has `include=bookingRate`.
     */
    private EventLogWithRelationsBookingRate bookingRate;
    /**
     * The bookingRateId property
     */
    private String bookingRateId;
    /**
     * Only in the response when the request has `include=comment`.
     */
    private EventLogWithRelationsComment comment;
    /**
     * The commentId property
     */
    private String commentId;
    /**
     * Only in the response when the request has `include=contact`.
     */
    private EventLogWithRelationsContact contact;
    /**
     * The contactId property
     */
    private String contactId;
    /**
     * Only in the response when the request has `include=controller`.
     */
    private EventLogWithRelationsController controller;
    /**
     * Only in the response when the request has `include=controllerGroup`.
     */
    private EventLogWithRelationsControllerGroup controllerGroup;
    /**
     * The controllerGroupId property
     */
    private String controllerGroupId;
    /**
     * The controllerId property
     */
    private String controllerId;
    /**
     * Only in the response when the request has `include=controllerPaymentPoint`.
     */
    private EventLogWithRelationsControllerPaymentPoint controllerPaymentPoint;
    /**
     * The controllerPaymentPointId property
     */
    private String controllerPaymentPointId;
    /**
     * Only in the response when the request has `include=controllerTariffPlan`.
     */
    private EventLogWithRelationsControllerTariffPlan controllerTariffPlan;
    /**
     * The controllerTariffPlanId property
     */
    private String controllerTariffPlanId;
    /**
     * The createdAt property
     */
    private OffsetDateTime createdAt;
    /**
     * Only in the response when the request has `include=customEnum`.
     */
    private EventLogWithRelationsCustomEnum customEnum;
    /**
     * The customEnumId property
     */
    private String customEnumId;
    /**
     * Only in the response when the request has `include=customer`.
     */
    private EventLogWithRelationsCustomer customer;
    /**
     * Only in the response when the request has `include=customerCommunicationSettings`.
     */
    private EventLogWithRelationsCustomerCommunicationSettings customerCommunicationSettings;
    /**
     * The customerCommunicationSettingsId property
     */
    private String customerCommunicationSettingsId;
    /**
     * The customerId property
     */
    private String customerId;
    /**
     * Only in the response when the request has `include=customerInvoicingSettings`.
     */
    private EventLogWithRelationsCustomerInvoicingSettings customerInvoicingSettings;
    /**
     * The customerInvoicingSettingsId property
     */
    private String customerInvoicingSettingsId;
    /**
     * Only in the response when the request has `include=customerLedgerOpeningBalance`.
     */
    private EventLogWithRelationsCustomerLedgerOpeningBalance customerLedgerOpeningBalance;
    /**
     * The customerLedgerOpeningBalanceId property
     */
    private String customerLedgerOpeningBalanceId;
    /**
     * Only in the response when the request has `include=customFieldDefinition`.
     */
    private EventLogWithRelationsCustomFieldDefinition customFieldDefinition;
    /**
     * The customFieldDefinitionId property
     */
    private String customFieldDefinitionId;
    /**
     * Only in the response when the request has `include=document`.
     */
    private EventLogWithRelationsDocument document;
    /**
     * The documentId property
     */
    private String documentId;
    /**
     * The id property
     */
    private String id;
    /**
     * Only in the response when the request has `include=identityDocumentScan`.
     */
    private EventLogWithRelationsIdentityDocumentScan identityDocumentScan;
    /**
     * The identityDocumentScanId property
     */
    private String identityDocumentScanId;
    /**
     * Only in the response when the request has `include=inboxTag`.
     */
    private EventLogWithRelationsInboxTag inboxTag;
    /**
     * The inboxTagId property
     */
    private String inboxTagId;
    /**
     * The integrationInstallationId property
     */
    private String integrationInstallationId;
    /**
     * Only in the response when the request has `include=invoice`.
     */
    private EventLogWithRelationsInvoice invoice;
    /**
     * The invoiceId property
     */
    private String invoiceId;
    /**
     * The ipAddress property
     */
    private String ipAddress;
    /**
     * Only in the response when the request has `include=mandate`.
     */
    private EventLogWithRelationsMandate mandate;
    /**
     * The mandateId property
     */
    private String mandateId;
    /**
     * The metadata property
     */
    private Object metadata;
    /**
     * Only in the response when the request has `include=meter`.
     */
    private EventLogWithRelationsMeter meter;
    /**
     * Only in the response when the request has `include=meterCabinet`.
     */
    private EventLogWithRelationsMeterCabinet meterCabinet;
    /**
     * The meterCabinetId property
     */
    private String meterCabinetId;
    /**
     * The meterId property
     */
    private String meterId;
    /**
     * Only in the response when the request has `include=meterReading`.
     */
    private EventLogWithRelationsMeterReading meterReading;
    /**
     * The meterReadingId property
     */
    private String meterReadingId;
    /**
     * The nativeDeviceId property
     */
    private String nativeDeviceId;
    /**
     * Only in the response when the request has `include=nfcTag`.
     */
    private EventLogWithRelationsNfcTag nfcTag;
    /**
     * Only in the response when the request has `include=nfcTagDisplayName`.
     */
    private EventLogWithRelationsNfcTagDisplayName nfcTagDisplayName;
    /**
     * The nfcTagDisplayNameId property
     */
    private String nfcTagDisplayNameId;
    /**
     * The nfcTagId property
     */
    private String nfcTagId;
    /**
     * The oauthClientId property
     */
    private String oauthClientId;
    /**
     * The oauthConsentId property
     */
    private String oauthConsentId;
    /**
     * Only in the response when the request has `include=occupation`.
     */
    private EventLogWithRelationsOccupation occupation;
    /**
     * The occupationId property
     */
    private String occupationId;
    /**
     * The organizationId property
     */
    private String organizationId;
    /**
     * The organizationInvitationId property
     */
    private String organizationInvitationId;
    /**
     * The organizationMembershipId property
     */
    private String organizationMembershipId;
    /**
     * The organizationSettingsId property
     */
    private String organizationSettingsId;
    /**
     * The originId property
     */
    private String originId;
    /**
     * The originKind property
     */
    private String originKind;
    /**
     * Only in the response when the request has `include=payment`.
     */
    private EventLogWithRelationsPayment payment;
    /**
     * Only in the response when the request has `include=paymentGroup`.
     */
    private EventLogWithRelationsPaymentGroup paymentGroup;
    /**
     * The paymentGroupId property
     */
    private String paymentGroupId;
    /**
     * The paymentId property
     */
    private String paymentId;
    /**
     * Only in the response when the request has `include=paymentReport`.
     */
    private EventLogWithRelationsPaymentReport paymentReport;
    /**
     * The paymentReportId property
     */
    private String paymentReportId;
    /**
     * Only in the response when the request has `include=product`.
     */
    private EventLogWithRelationsProduct product;
    /**
     * The productId property
     */
    private String productId;
    /**
     * Only in the response when the request has `include=reservation`.
     */
    private EventLogWithRelationsReservation reservation;
    /**
     * The reservationId property
     */
    private String reservationId;
    /**
     * Only in the response when the request has `include=signatureRequest`.
     */
    private EventLogWithRelationsSignatureRequest signatureRequest;
    /**
     * The signatureRequestId property
     */
    private String signatureRequestId;
    /**
     * Only in the response when the request has `include=staffGroup`.
     */
    private EventLogWithRelationsStaffGroup staffGroup;
    /**
     * The staffGroupId property
     */
    private String staffGroupId;
    /**
     * Only in the response when the request has `include=task`.
     */
    private EventLogWithRelationsTask task;
    /**
     * The taskId property
     */
    private String taskId;
    /**
     * Only in the response when the request has `include=taskLabel`.
     */
    private EventLogWithRelationsTaskLabel taskLabel;
    /**
     * The taskLabelId property
     */
    private String taskLabelId;
    /**
     * Only in the response when the request has `include=taskView`.
     */
    private EventLogWithRelationsTaskView taskView;
    /**
     * The taskViewId property
     */
    private String taskViewId;
    /**
     * Only in the response when the request has `include=terrain`.
     */
    private EventLogWithRelationsTerrain terrain;
    /**
     * The terrainId property
     */
    private String terrainId;
    /**
     * Only in the response when the request has `include=terrainType`.
     */
    private EventLogWithRelationsTerrainType terrainType;
    /**
     * The terrainTypeId property
     */
    private String terrainTypeId;
    /**
     * Only in the response when the request has `include=thermostat`.
     */
    private EventLogWithRelationsThermostat thermostat;
    /**
     * The thermostatId property
     */
    private String thermostatId;
    /**
     * Only in the response when the request has `include=tillieInstruction`.
     */
    private EventLogWithRelationsTillieInstruction tillieInstruction;
    /**
     * The tillieInstructionId property
     */
    private String tillieInstructionId;
    /**
     * Only in the response when the request has `include=tillieKnowledgeSource`.
     */
    private EventLogWithRelationsTillieKnowledgeSource tillieKnowledgeSource;
    /**
     * The tillieKnowledgeSourceId property
     */
    private String tillieKnowledgeSourceId;
    /**
     * Only in the response when the request has `include=tillieMcpServer`.
     */
    private EventLogWithRelationsTillieMcpServer tillieMcpServer;
    /**
     * The tillieMcpServerId property
     */
    private String tillieMcpServerId;
    /**
     * The translationData property
     */
    private Object translationData;
    /**
     * The translationKey property
     */
    private String translationKey;
    /**
     * Only in the response when the request has `include=triggeredBy`.
     */
    private EventLogWithRelationsTriggeredBy triggeredBy;
    /**
     * The triggeredById property
     */
    private String triggeredById;
    /**
     * The type property
     */
    private EventLogWithRelationsType type;
    /**
     * The updatedAt property
     */
    private OffsetDateTime updatedAt;
    /**
     * Only in the response when the request has `include=user`.
     */
    private EventLogWithRelationsUser user;
    /**
     * The userAgent property
     */
    private String userAgent;
    /**
     * The userId property
     */
    private String userId;
    /**
     * Only in the response when the request has `include=webhook`.
     */
    private EventLogWithRelationsWebhook webhook;
    /**
     * The webhookId property
     */
    private String webhookId;
    /**
     * Instantiates a new {@link EventLogWithRelations} and sets the default values.
     */
    public EventLogWithRelations() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link EventLogWithRelations}
     */
    @jakarta.annotation.Nonnull
    public static EventLogWithRelations createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new EventLogWithRelations();
    }
    /**
     * Gets the accessController property value. Only in the response when the request has `include=accessController`.
     * @return a {@link EventLogWithRelationsAccessController}
     */
    @jakarta.annotation.Nullable
    public EventLogWithRelationsAccessController getAccessController() {
        return this.accessController;
    }
    /**
     * Gets the accessControllerId property value. The accessControllerId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getAccessControllerId() {
        return this.accessControllerId;
    }
    /**
     * Gets the accessMethod property value. Only in the response when the request has `include=accessMethod`.
     * @return a {@link EventLogWithRelationsAccessMethod}
     */
    @jakarta.annotation.Nullable
    public EventLogWithRelationsAccessMethod getAccessMethod() {
        return this.accessMethod;
    }
    /**
     * Gets the accessMethodId property value. The accessMethodId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getAccessMethodId() {
        return this.accessMethodId;
    }
    /**
     * Gets the accessPoint property value. Only in the response when the request has `include=accessPoint`.
     * @return a {@link EventLogWithRelationsAccessPoint}
     */
    @jakarta.annotation.Nullable
    public EventLogWithRelationsAccessPoint getAccessPoint() {
        return this.accessPoint;
    }
    /**
     * Gets the accessPointId property value. The accessPointId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getAccessPointId() {
        return this.accessPointId;
    }
    /**
     * Gets the actorApiKeyId property value. The actorApiKeyId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getActorApiKeyId() {
        return this.actorApiKeyId;
    }
    /**
     * Gets the actorAutomationId property value. The actorAutomationId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getActorAutomationId() {
        return this.actorAutomationId;
    }
    /**
     * Gets the actorAutomationName property value. The actorAutomationName property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getActorAutomationName() {
        return this.actorAutomationName;
    }
    /**
     * Gets the actorAutomationRunId property value. The actorAutomationRunId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getActorAutomationRunId() {
        return this.actorAutomationRunId;
    }
    /**
     * Gets the actorImpersonatedById property value. The actorImpersonatedById property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getActorImpersonatedById() {
        return this.actorImpersonatedById;
    }
    /**
     * Gets the actorKind property value. The actorKind property
     * @return a {@link EventLogWithRelationsActorKind}
     */
    @jakarta.annotation.Nullable
    public EventLogWithRelationsActorKind getActorKind() {
        return this.actorKind;
    }
    /**
     * Gets the actorOauthClientId property value. The actorOauthClientId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getActorOauthClientId() {
        return this.actorOauthClientId;
    }
    /**
     * Gets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @return a {@link Map<String, Object>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, Object> getAdditionalData() {
        return eu.tillor.sdk.internal.Json.nativeValues(this.additionalData);
    }
    /**
     * Gets the apiKeyId property value. The apiKeyId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getApiKeyId() {
        return this.apiKeyId;
    }
    /**
     * Gets the attachments property value. Only in the response when the request has `include=attachments`.
     * @return a {@link java.util.List<Attachment>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<Attachment> getAttachments() {
        return this.attachments;
    }
    /**
     * Gets the auditLog property value. Only in the response when the request has `include=auditLog`.
     * @return a {@link EventLogWithRelationsAuditLog}
     */
    @jakarta.annotation.Nullable
    public EventLogWithRelationsAuditLog getAuditLog() {
        return this.auditLog;
    }
    /**
     * Gets the auditLogId property value. The auditLogId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getAuditLogId() {
        return this.auditLogId;
    }
    /**
     * Gets the automation property value. Only in the response when the request has `include=automation`.
     * @return a {@link EventLogWithRelationsAutomation}
     */
    @jakarta.annotation.Nullable
    public EventLogWithRelationsAutomation getAutomation() {
        return this.automation;
    }
    /**
     * Gets the automationId property value. The automationId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getAutomationId() {
        return this.automationId;
    }
    /**
     * Gets the bookingClosure property value. Only in the response when the request has `include=bookingClosure`.
     * @return a {@link EventLogWithRelationsBookingClosure}
     */
    @jakarta.annotation.Nullable
    public EventLogWithRelationsBookingClosure getBookingClosure() {
        return this.bookingClosure;
    }
    /**
     * Gets the bookingClosureId property value. The bookingClosureId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getBookingClosureId() {
        return this.bookingClosureId;
    }
    /**
     * Gets the bookingExtra property value. Only in the response when the request has `include=bookingExtra`.
     * @return a {@link EventLogWithRelationsBookingExtra}
     */
    @jakarta.annotation.Nullable
    public EventLogWithRelationsBookingExtra getBookingExtra() {
        return this.bookingExtra;
    }
    /**
     * Gets the bookingExtraId property value. The bookingExtraId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getBookingExtraId() {
        return this.bookingExtraId;
    }
    /**
     * Gets the bookingPromoCode property value. Only in the response when the request has `include=bookingPromoCode`.
     * @return a {@link EventLogWithRelationsBookingPromoCode}
     */
    @jakarta.annotation.Nullable
    public EventLogWithRelationsBookingPromoCode getBookingPromoCode() {
        return this.bookingPromoCode;
    }
    /**
     * Gets the bookingPromoCodeId property value. The bookingPromoCodeId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getBookingPromoCodeId() {
        return this.bookingPromoCodeId;
    }
    /**
     * Gets the bookingRate property value. Only in the response when the request has `include=bookingRate`.
     * @return a {@link EventLogWithRelationsBookingRate}
     */
    @jakarta.annotation.Nullable
    public EventLogWithRelationsBookingRate getBookingRate() {
        return this.bookingRate;
    }
    /**
     * Gets the bookingRateId property value. The bookingRateId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getBookingRateId() {
        return this.bookingRateId;
    }
    /**
     * Gets the comment property value. Only in the response when the request has `include=comment`.
     * @return a {@link EventLogWithRelationsComment}
     */
    @jakarta.annotation.Nullable
    public EventLogWithRelationsComment getComment() {
        return this.comment;
    }
    /**
     * Gets the commentId property value. The commentId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCommentId() {
        return this.commentId;
    }
    /**
     * Gets the contact property value. Only in the response when the request has `include=contact`.
     * @return a {@link EventLogWithRelationsContact}
     */
    @jakarta.annotation.Nullable
    public EventLogWithRelationsContact getContact() {
        return this.contact;
    }
    /**
     * Gets the contactId property value. The contactId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getContactId() {
        return this.contactId;
    }
    /**
     * Gets the controller property value. Only in the response when the request has `include=controller`.
     * @return a {@link EventLogWithRelationsController}
     */
    @jakarta.annotation.Nullable
    public EventLogWithRelationsController getController() {
        return this.controller;
    }
    /**
     * Gets the controllerGroup property value. Only in the response when the request has `include=controllerGroup`.
     * @return a {@link EventLogWithRelationsControllerGroup}
     */
    @jakarta.annotation.Nullable
    public EventLogWithRelationsControllerGroup getControllerGroup() {
        return this.controllerGroup;
    }
    /**
     * Gets the controllerGroupId property value. The controllerGroupId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getControllerGroupId() {
        return this.controllerGroupId;
    }
    /**
     * Gets the controllerId property value. The controllerId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getControllerId() {
        return this.controllerId;
    }
    /**
     * Gets the controllerPaymentPoint property value. Only in the response when the request has `include=controllerPaymentPoint`.
     * @return a {@link EventLogWithRelationsControllerPaymentPoint}
     */
    @jakarta.annotation.Nullable
    public EventLogWithRelationsControllerPaymentPoint getControllerPaymentPoint() {
        return this.controllerPaymentPoint;
    }
    /**
     * Gets the controllerPaymentPointId property value. The controllerPaymentPointId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getControllerPaymentPointId() {
        return this.controllerPaymentPointId;
    }
    /**
     * Gets the controllerTariffPlan property value. Only in the response when the request has `include=controllerTariffPlan`.
     * @return a {@link EventLogWithRelationsControllerTariffPlan}
     */
    @jakarta.annotation.Nullable
    public EventLogWithRelationsControllerTariffPlan getControllerTariffPlan() {
        return this.controllerTariffPlan;
    }
    /**
     * Gets the controllerTariffPlanId property value. The controllerTariffPlanId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getControllerTariffPlanId() {
        return this.controllerTariffPlanId;
    }
    /**
     * Gets the createdAt property value. The createdAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getCreatedAt() {
        return this.createdAt;
    }
    /**
     * Gets the customEnum property value. Only in the response when the request has `include=customEnum`.
     * @return a {@link EventLogWithRelationsCustomEnum}
     */
    @jakarta.annotation.Nullable
    public EventLogWithRelationsCustomEnum getCustomEnum() {
        return this.customEnum;
    }
    /**
     * Gets the customEnumId property value. The customEnumId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCustomEnumId() {
        return this.customEnumId;
    }
    /**
     * Gets the customer property value. Only in the response when the request has `include=customer`.
     * @return a {@link EventLogWithRelationsCustomer}
     */
    @jakarta.annotation.Nullable
    public EventLogWithRelationsCustomer getCustomer() {
        return this.customer;
    }
    /**
     * Gets the customerCommunicationSettings property value. Only in the response when the request has `include=customerCommunicationSettings`.
     * @return a {@link EventLogWithRelationsCustomerCommunicationSettings}
     */
    @jakarta.annotation.Nullable
    public EventLogWithRelationsCustomerCommunicationSettings getCustomerCommunicationSettings() {
        return this.customerCommunicationSettings;
    }
    /**
     * Gets the customerCommunicationSettingsId property value. The customerCommunicationSettingsId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCustomerCommunicationSettingsId() {
        return this.customerCommunicationSettingsId;
    }
    /**
     * Gets the customerId property value. The customerId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCustomerId() {
        return this.customerId;
    }
    /**
     * Gets the customerInvoicingSettings property value. Only in the response when the request has `include=customerInvoicingSettings`.
     * @return a {@link EventLogWithRelationsCustomerInvoicingSettings}
     */
    @jakarta.annotation.Nullable
    public EventLogWithRelationsCustomerInvoicingSettings getCustomerInvoicingSettings() {
        return this.customerInvoicingSettings;
    }
    /**
     * Gets the customerInvoicingSettingsId property value. The customerInvoicingSettingsId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCustomerInvoicingSettingsId() {
        return this.customerInvoicingSettingsId;
    }
    /**
     * Gets the customerLedgerOpeningBalance property value. Only in the response when the request has `include=customerLedgerOpeningBalance`.
     * @return a {@link EventLogWithRelationsCustomerLedgerOpeningBalance}
     */
    @jakarta.annotation.Nullable
    public EventLogWithRelationsCustomerLedgerOpeningBalance getCustomerLedgerOpeningBalance() {
        return this.customerLedgerOpeningBalance;
    }
    /**
     * Gets the customerLedgerOpeningBalanceId property value. The customerLedgerOpeningBalanceId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCustomerLedgerOpeningBalanceId() {
        return this.customerLedgerOpeningBalanceId;
    }
    /**
     * Gets the customFieldDefinition property value. Only in the response when the request has `include=customFieldDefinition`.
     * @return a {@link EventLogWithRelationsCustomFieldDefinition}
     */
    @jakarta.annotation.Nullable
    public EventLogWithRelationsCustomFieldDefinition getCustomFieldDefinition() {
        return this.customFieldDefinition;
    }
    /**
     * Gets the customFieldDefinitionId property value. The customFieldDefinitionId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCustomFieldDefinitionId() {
        return this.customFieldDefinitionId;
    }
    /**
     * Gets the document property value. Only in the response when the request has `include=document`.
     * @return a {@link EventLogWithRelationsDocument}
     */
    @jakarta.annotation.Nullable
    public EventLogWithRelationsDocument getDocument() {
        return this.document;
    }
    /**
     * Gets the documentId property value. The documentId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getDocumentId() {
        return this.documentId;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(130);
        deserializerMap.put("accessController", (n) -> { this.setAccessController(n.getObjectValue(EventLogWithRelationsAccessController::createFromDiscriminatorValue)); });
        deserializerMap.put("accessControllerId", (n) -> { this.setAccessControllerId(n.getStringValue()); });
        deserializerMap.put("accessMethod", (n) -> { this.setAccessMethod(n.getObjectValue(EventLogWithRelationsAccessMethod::createFromDiscriminatorValue)); });
        deserializerMap.put("accessMethodId", (n) -> { this.setAccessMethodId(n.getStringValue()); });
        deserializerMap.put("accessPoint", (n) -> { this.setAccessPoint(n.getObjectValue(EventLogWithRelationsAccessPoint::createFromDiscriminatorValue)); });
        deserializerMap.put("accessPointId", (n) -> { this.setAccessPointId(n.getStringValue()); });
        deserializerMap.put("actorApiKeyId", (n) -> { this.setActorApiKeyId(n.getStringValue()); });
        deserializerMap.put("actorAutomationId", (n) -> { this.setActorAutomationId(n.getStringValue()); });
        deserializerMap.put("actorAutomationName", (n) -> { this.setActorAutomationName(n.getStringValue()); });
        deserializerMap.put("actorAutomationRunId", (n) -> { this.setActorAutomationRunId(n.getStringValue()); });
        deserializerMap.put("actorImpersonatedById", (n) -> { this.setActorImpersonatedById(n.getStringValue()); });
        deserializerMap.put("actorKind", (n) -> { this.setActorKind(n.getEnumValue(EventLogWithRelationsActorKind::forValue)); });
        deserializerMap.put("actorOauthClientId", (n) -> { this.setActorOauthClientId(n.getStringValue()); });
        deserializerMap.put("apiKeyId", (n) -> { this.setApiKeyId(n.getStringValue()); });
        deserializerMap.put("attachments", (n) -> { this.setAttachments(n.getCollectionOfObjectValues(Attachment::createFromDiscriminatorValue)); });
        deserializerMap.put("auditLog", (n) -> { this.setAuditLog(n.getObjectValue(EventLogWithRelationsAuditLog::createFromDiscriminatorValue)); });
        deserializerMap.put("auditLogId", (n) -> { this.setAuditLogId(n.getStringValue()); });
        deserializerMap.put("automation", (n) -> { this.setAutomation(n.getObjectValue(EventLogWithRelationsAutomation::createFromDiscriminatorValue)); });
        deserializerMap.put("automationId", (n) -> { this.setAutomationId(n.getStringValue()); });
        deserializerMap.put("bookingClosure", (n) -> { this.setBookingClosure(n.getObjectValue(EventLogWithRelationsBookingClosure::createFromDiscriminatorValue)); });
        deserializerMap.put("bookingClosureId", (n) -> { this.setBookingClosureId(n.getStringValue()); });
        deserializerMap.put("bookingExtra", (n) -> { this.setBookingExtra(n.getObjectValue(EventLogWithRelationsBookingExtra::createFromDiscriminatorValue)); });
        deserializerMap.put("bookingExtraId", (n) -> { this.setBookingExtraId(n.getStringValue()); });
        deserializerMap.put("bookingPromoCode", (n) -> { this.setBookingPromoCode(n.getObjectValue(EventLogWithRelationsBookingPromoCode::createFromDiscriminatorValue)); });
        deserializerMap.put("bookingPromoCodeId", (n) -> { this.setBookingPromoCodeId(n.getStringValue()); });
        deserializerMap.put("bookingRate", (n) -> { this.setBookingRate(n.getObjectValue(EventLogWithRelationsBookingRate::createFromDiscriminatorValue)); });
        deserializerMap.put("bookingRateId", (n) -> { this.setBookingRateId(n.getStringValue()); });
        deserializerMap.put("comment", (n) -> { this.setComment(n.getObjectValue(EventLogWithRelationsComment::createFromDiscriminatorValue)); });
        deserializerMap.put("commentId", (n) -> { this.setCommentId(n.getStringValue()); });
        deserializerMap.put("contact", (n) -> { this.setContact(n.getObjectValue(EventLogWithRelationsContact::createFromDiscriminatorValue)); });
        deserializerMap.put("contactId", (n) -> { this.setContactId(n.getStringValue()); });
        deserializerMap.put("controller", (n) -> { this.setController(n.getObjectValue(EventLogWithRelationsController::createFromDiscriminatorValue)); });
        deserializerMap.put("controllerGroup", (n) -> { this.setControllerGroup(n.getObjectValue(EventLogWithRelationsControllerGroup::createFromDiscriminatorValue)); });
        deserializerMap.put("controllerGroupId", (n) -> { this.setControllerGroupId(n.getStringValue()); });
        deserializerMap.put("controllerId", (n) -> { this.setControllerId(n.getStringValue()); });
        deserializerMap.put("controllerPaymentPoint", (n) -> { this.setControllerPaymentPoint(n.getObjectValue(EventLogWithRelationsControllerPaymentPoint::createFromDiscriminatorValue)); });
        deserializerMap.put("controllerPaymentPointId", (n) -> { this.setControllerPaymentPointId(n.getStringValue()); });
        deserializerMap.put("controllerTariffPlan", (n) -> { this.setControllerTariffPlan(n.getObjectValue(EventLogWithRelationsControllerTariffPlan::createFromDiscriminatorValue)); });
        deserializerMap.put("controllerTariffPlanId", (n) -> { this.setControllerTariffPlanId(n.getStringValue()); });
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("customEnum", (n) -> { this.setCustomEnum(n.getObjectValue(EventLogWithRelationsCustomEnum::createFromDiscriminatorValue)); });
        deserializerMap.put("customEnumId", (n) -> { this.setCustomEnumId(n.getStringValue()); });
        deserializerMap.put("customFieldDefinition", (n) -> { this.setCustomFieldDefinition(n.getObjectValue(EventLogWithRelationsCustomFieldDefinition::createFromDiscriminatorValue)); });
        deserializerMap.put("customFieldDefinitionId", (n) -> { this.setCustomFieldDefinitionId(n.getStringValue()); });
        deserializerMap.put("customer", (n) -> { this.setCustomer(n.getObjectValue(EventLogWithRelationsCustomer::createFromDiscriminatorValue)); });
        deserializerMap.put("customerCommunicationSettings", (n) -> { this.setCustomerCommunicationSettings(n.getObjectValue(EventLogWithRelationsCustomerCommunicationSettings::createFromDiscriminatorValue)); });
        deserializerMap.put("customerCommunicationSettingsId", (n) -> { this.setCustomerCommunicationSettingsId(n.getStringValue()); });
        deserializerMap.put("customerId", (n) -> { this.setCustomerId(n.getStringValue()); });
        deserializerMap.put("customerInvoicingSettings", (n) -> { this.setCustomerInvoicingSettings(n.getObjectValue(EventLogWithRelationsCustomerInvoicingSettings::createFromDiscriminatorValue)); });
        deserializerMap.put("customerInvoicingSettingsId", (n) -> { this.setCustomerInvoicingSettingsId(n.getStringValue()); });
        deserializerMap.put("customerLedgerOpeningBalance", (n) -> { this.setCustomerLedgerOpeningBalance(n.getObjectValue(EventLogWithRelationsCustomerLedgerOpeningBalance::createFromDiscriminatorValue)); });
        deserializerMap.put("customerLedgerOpeningBalanceId", (n) -> { this.setCustomerLedgerOpeningBalanceId(n.getStringValue()); });
        deserializerMap.put("document", (n) -> { this.setDocument(n.getObjectValue(EventLogWithRelationsDocument::createFromDiscriminatorValue)); });
        deserializerMap.put("documentId", (n) -> { this.setDocumentId(n.getStringValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("identityDocumentScan", (n) -> { this.setIdentityDocumentScan(n.getObjectValue(EventLogWithRelationsIdentityDocumentScan::createFromDiscriminatorValue)); });
        deserializerMap.put("identityDocumentScanId", (n) -> { this.setIdentityDocumentScanId(n.getStringValue()); });
        deserializerMap.put("inboxTag", (n) -> { this.setInboxTag(n.getObjectValue(EventLogWithRelationsInboxTag::createFromDiscriminatorValue)); });
        deserializerMap.put("inboxTagId", (n) -> { this.setInboxTagId(n.getStringValue()); });
        deserializerMap.put("integrationInstallationId", (n) -> { this.setIntegrationInstallationId(n.getStringValue()); });
        deserializerMap.put("invoice", (n) -> { this.setInvoice(n.getObjectValue(EventLogWithRelationsInvoice::createFromDiscriminatorValue)); });
        deserializerMap.put("invoiceId", (n) -> { this.setInvoiceId(n.getStringValue()); });
        deserializerMap.put("ipAddress", (n) -> { this.setIpAddress(n.getStringValue()); });
        deserializerMap.put("mandate", (n) -> { this.setMandate(n.getObjectValue(EventLogWithRelationsMandate::createFromDiscriminatorValue)); });
        deserializerMap.put("mandateId", (n) -> { this.setMandateId(n.getStringValue()); });
        deserializerMap.put("metadata", (n) -> { this.setMetadata(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        deserializerMap.put("meter", (n) -> { this.setMeter(n.getObjectValue(EventLogWithRelationsMeter::createFromDiscriminatorValue)); });
        deserializerMap.put("meterCabinet", (n) -> { this.setMeterCabinet(n.getObjectValue(EventLogWithRelationsMeterCabinet::createFromDiscriminatorValue)); });
        deserializerMap.put("meterCabinetId", (n) -> { this.setMeterCabinetId(n.getStringValue()); });
        deserializerMap.put("meterId", (n) -> { this.setMeterId(n.getStringValue()); });
        deserializerMap.put("meterReading", (n) -> { this.setMeterReading(n.getObjectValue(EventLogWithRelationsMeterReading::createFromDiscriminatorValue)); });
        deserializerMap.put("meterReadingId", (n) -> { this.setMeterReadingId(n.getStringValue()); });
        deserializerMap.put("nativeDeviceId", (n) -> { this.setNativeDeviceId(n.getStringValue()); });
        deserializerMap.put("nfcTag", (n) -> { this.setNfcTag(n.getObjectValue(EventLogWithRelationsNfcTag::createFromDiscriminatorValue)); });
        deserializerMap.put("nfcTagDisplayName", (n) -> { this.setNfcTagDisplayName(n.getObjectValue(EventLogWithRelationsNfcTagDisplayName::createFromDiscriminatorValue)); });
        deserializerMap.put("nfcTagDisplayNameId", (n) -> { this.setNfcTagDisplayNameId(n.getStringValue()); });
        deserializerMap.put("nfcTagId", (n) -> { this.setNfcTagId(n.getStringValue()); });
        deserializerMap.put("oauthClientId", (n) -> { this.setOauthClientId(n.getStringValue()); });
        deserializerMap.put("oauthConsentId", (n) -> { this.setOauthConsentId(n.getStringValue()); });
        deserializerMap.put("occupation", (n) -> { this.setOccupation(n.getObjectValue(EventLogWithRelationsOccupation::createFromDiscriminatorValue)); });
        deserializerMap.put("occupationId", (n) -> { this.setOccupationId(n.getStringValue()); });
        deserializerMap.put("organizationId", (n) -> { this.setOrganizationId(n.getStringValue()); });
        deserializerMap.put("organizationInvitationId", (n) -> { this.setOrganizationInvitationId(n.getStringValue()); });
        deserializerMap.put("organizationMembershipId", (n) -> { this.setOrganizationMembershipId(n.getStringValue()); });
        deserializerMap.put("organizationSettingsId", (n) -> { this.setOrganizationSettingsId(n.getStringValue()); });
        deserializerMap.put("originId", (n) -> { this.setOriginId(n.getStringValue()); });
        deserializerMap.put("originKind", (n) -> { this.setOriginKind(n.getStringValue()); });
        deserializerMap.put("payment", (n) -> { this.setPayment(n.getObjectValue(EventLogWithRelationsPayment::createFromDiscriminatorValue)); });
        deserializerMap.put("paymentGroup", (n) -> { this.setPaymentGroup(n.getObjectValue(EventLogWithRelationsPaymentGroup::createFromDiscriminatorValue)); });
        deserializerMap.put("paymentGroupId", (n) -> { this.setPaymentGroupId(n.getStringValue()); });
        deserializerMap.put("paymentId", (n) -> { this.setPaymentId(n.getStringValue()); });
        deserializerMap.put("paymentReport", (n) -> { this.setPaymentReport(n.getObjectValue(EventLogWithRelationsPaymentReport::createFromDiscriminatorValue)); });
        deserializerMap.put("paymentReportId", (n) -> { this.setPaymentReportId(n.getStringValue()); });
        deserializerMap.put("product", (n) -> { this.setProduct(n.getObjectValue(EventLogWithRelationsProduct::createFromDiscriminatorValue)); });
        deserializerMap.put("productId", (n) -> { this.setProductId(n.getStringValue()); });
        deserializerMap.put("reservation", (n) -> { this.setReservation(n.getObjectValue(EventLogWithRelationsReservation::createFromDiscriminatorValue)); });
        deserializerMap.put("reservationId", (n) -> { this.setReservationId(n.getStringValue()); });
        deserializerMap.put("signatureRequest", (n) -> { this.setSignatureRequest(n.getObjectValue(EventLogWithRelationsSignatureRequest::createFromDiscriminatorValue)); });
        deserializerMap.put("signatureRequestId", (n) -> { this.setSignatureRequestId(n.getStringValue()); });
        deserializerMap.put("staffGroup", (n) -> { this.setStaffGroup(n.getObjectValue(EventLogWithRelationsStaffGroup::createFromDiscriminatorValue)); });
        deserializerMap.put("staffGroupId", (n) -> { this.setStaffGroupId(n.getStringValue()); });
        deserializerMap.put("task", (n) -> { this.setTask(n.getObjectValue(EventLogWithRelationsTask::createFromDiscriminatorValue)); });
        deserializerMap.put("taskId", (n) -> { this.setTaskId(n.getStringValue()); });
        deserializerMap.put("taskLabel", (n) -> { this.setTaskLabel(n.getObjectValue(EventLogWithRelationsTaskLabel::createFromDiscriminatorValue)); });
        deserializerMap.put("taskLabelId", (n) -> { this.setTaskLabelId(n.getStringValue()); });
        deserializerMap.put("taskView", (n) -> { this.setTaskView(n.getObjectValue(EventLogWithRelationsTaskView::createFromDiscriminatorValue)); });
        deserializerMap.put("taskViewId", (n) -> { this.setTaskViewId(n.getStringValue()); });
        deserializerMap.put("terrain", (n) -> { this.setTerrain(n.getObjectValue(EventLogWithRelationsTerrain::createFromDiscriminatorValue)); });
        deserializerMap.put("terrainId", (n) -> { this.setTerrainId(n.getStringValue()); });
        deserializerMap.put("terrainType", (n) -> { this.setTerrainType(n.getObjectValue(EventLogWithRelationsTerrainType::createFromDiscriminatorValue)); });
        deserializerMap.put("terrainTypeId", (n) -> { this.setTerrainTypeId(n.getStringValue()); });
        deserializerMap.put("thermostat", (n) -> { this.setThermostat(n.getObjectValue(EventLogWithRelationsThermostat::createFromDiscriminatorValue)); });
        deserializerMap.put("thermostatId", (n) -> { this.setThermostatId(n.getStringValue()); });
        deserializerMap.put("tillieInstruction", (n) -> { this.setTillieInstruction(n.getObjectValue(EventLogWithRelationsTillieInstruction::createFromDiscriminatorValue)); });
        deserializerMap.put("tillieInstructionId", (n) -> { this.setTillieInstructionId(n.getStringValue()); });
        deserializerMap.put("tillieKnowledgeSource", (n) -> { this.setTillieKnowledgeSource(n.getObjectValue(EventLogWithRelationsTillieKnowledgeSource::createFromDiscriminatorValue)); });
        deserializerMap.put("tillieKnowledgeSourceId", (n) -> { this.setTillieKnowledgeSourceId(n.getStringValue()); });
        deserializerMap.put("tillieMcpServer", (n) -> { this.setTillieMcpServer(n.getObjectValue(EventLogWithRelationsTillieMcpServer::createFromDiscriminatorValue)); });
        deserializerMap.put("tillieMcpServerId", (n) -> { this.setTillieMcpServerId(n.getStringValue()); });
        deserializerMap.put("translationData", (n) -> { this.setTranslationData(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        deserializerMap.put("translationKey", (n) -> { this.setTranslationKey(n.getStringValue()); });
        deserializerMap.put("triggeredBy", (n) -> { this.setTriggeredBy(n.getObjectValue(EventLogWithRelationsTriggeredBy::createFromDiscriminatorValue)); });
        deserializerMap.put("triggeredById", (n) -> { this.setTriggeredById(n.getStringValue()); });
        deserializerMap.put("type", (n) -> { this.setType(n.getEnumValue(EventLogWithRelationsType::forValue)); });
        deserializerMap.put("updatedAt", (n) -> { this.setUpdatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("user", (n) -> { this.setUser(n.getObjectValue(EventLogWithRelationsUser::createFromDiscriminatorValue)); });
        deserializerMap.put("userAgent", (n) -> { this.setUserAgent(n.getStringValue()); });
        deserializerMap.put("userId", (n) -> { this.setUserId(n.getStringValue()); });
        deserializerMap.put("webhook", (n) -> { this.setWebhook(n.getObjectValue(EventLogWithRelationsWebhook::createFromDiscriminatorValue)); });
        deserializerMap.put("webhookId", (n) -> { this.setWebhookId(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the id property value. The id property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getId() {
        return this.id;
    }
    /**
     * Gets the identityDocumentScan property value. Only in the response when the request has `include=identityDocumentScan`.
     * @return a {@link EventLogWithRelationsIdentityDocumentScan}
     */
    @jakarta.annotation.Nullable
    public EventLogWithRelationsIdentityDocumentScan getIdentityDocumentScan() {
        return this.identityDocumentScan;
    }
    /**
     * Gets the identityDocumentScanId property value. The identityDocumentScanId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getIdentityDocumentScanId() {
        return this.identityDocumentScanId;
    }
    /**
     * Gets the inboxTag property value. Only in the response when the request has `include=inboxTag`.
     * @return a {@link EventLogWithRelationsInboxTag}
     */
    @jakarta.annotation.Nullable
    public EventLogWithRelationsInboxTag getInboxTag() {
        return this.inboxTag;
    }
    /**
     * Gets the inboxTagId property value. The inboxTagId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getInboxTagId() {
        return this.inboxTagId;
    }
    /**
     * Gets the integrationInstallationId property value. The integrationInstallationId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getIntegrationInstallationId() {
        return this.integrationInstallationId;
    }
    /**
     * Gets the invoice property value. Only in the response when the request has `include=invoice`.
     * @return a {@link EventLogWithRelationsInvoice}
     */
    @jakarta.annotation.Nullable
    public EventLogWithRelationsInvoice getInvoice() {
        return this.invoice;
    }
    /**
     * Gets the invoiceId property value. The invoiceId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getInvoiceId() {
        return this.invoiceId;
    }
    /**
     * Gets the ipAddress property value. The ipAddress property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getIpAddress() {
        return this.ipAddress;
    }
    /**
     * Gets the mandate property value. Only in the response when the request has `include=mandate`.
     * @return a {@link EventLogWithRelationsMandate}
     */
    @jakarta.annotation.Nullable
    public EventLogWithRelationsMandate getMandate() {
        return this.mandate;
    }
    /**
     * Gets the mandateId property value. The mandateId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getMandateId() {
        return this.mandateId;
    }
    /**
     * Gets the metadata property value. The metadata property
     * @return a {@link Object}: a Map, List, String, Number, Boolean or null
     */
    @jakarta.annotation.Nullable
    public Object getMetadata() {
        return this.metadata;
    }
    /**
     * Gets the meter property value. Only in the response when the request has `include=meter`.
     * @return a {@link EventLogWithRelationsMeter}
     */
    @jakarta.annotation.Nullable
    public EventLogWithRelationsMeter getMeter() {
        return this.meter;
    }
    /**
     * Gets the meterCabinet property value. Only in the response when the request has `include=meterCabinet`.
     * @return a {@link EventLogWithRelationsMeterCabinet}
     */
    @jakarta.annotation.Nullable
    public EventLogWithRelationsMeterCabinet getMeterCabinet() {
        return this.meterCabinet;
    }
    /**
     * Gets the meterCabinetId property value. The meterCabinetId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getMeterCabinetId() {
        return this.meterCabinetId;
    }
    /**
     * Gets the meterId property value. The meterId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getMeterId() {
        return this.meterId;
    }
    /**
     * Gets the meterReading property value. Only in the response when the request has `include=meterReading`.
     * @return a {@link EventLogWithRelationsMeterReading}
     */
    @jakarta.annotation.Nullable
    public EventLogWithRelationsMeterReading getMeterReading() {
        return this.meterReading;
    }
    /**
     * Gets the meterReadingId property value. The meterReadingId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getMeterReadingId() {
        return this.meterReadingId;
    }
    /**
     * Gets the nativeDeviceId property value. The nativeDeviceId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getNativeDeviceId() {
        return this.nativeDeviceId;
    }
    /**
     * Gets the nfcTag property value. Only in the response when the request has `include=nfcTag`.
     * @return a {@link EventLogWithRelationsNfcTag}
     */
    @jakarta.annotation.Nullable
    public EventLogWithRelationsNfcTag getNfcTag() {
        return this.nfcTag;
    }
    /**
     * Gets the nfcTagDisplayName property value. Only in the response when the request has `include=nfcTagDisplayName`.
     * @return a {@link EventLogWithRelationsNfcTagDisplayName}
     */
    @jakarta.annotation.Nullable
    public EventLogWithRelationsNfcTagDisplayName getNfcTagDisplayName() {
        return this.nfcTagDisplayName;
    }
    /**
     * Gets the nfcTagDisplayNameId property value. The nfcTagDisplayNameId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getNfcTagDisplayNameId() {
        return this.nfcTagDisplayNameId;
    }
    /**
     * Gets the nfcTagId property value. The nfcTagId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getNfcTagId() {
        return this.nfcTagId;
    }
    /**
     * Gets the oauthClientId property value. The oauthClientId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getOauthClientId() {
        return this.oauthClientId;
    }
    /**
     * Gets the oauthConsentId property value. The oauthConsentId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getOauthConsentId() {
        return this.oauthConsentId;
    }
    /**
     * Gets the occupation property value. Only in the response when the request has `include=occupation`.
     * @return a {@link EventLogWithRelationsOccupation}
     */
    @jakarta.annotation.Nullable
    public EventLogWithRelationsOccupation getOccupation() {
        return this.occupation;
    }
    /**
     * Gets the occupationId property value. The occupationId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getOccupationId() {
        return this.occupationId;
    }
    /**
     * Gets the organizationId property value. The organizationId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getOrganizationId() {
        return this.organizationId;
    }
    /**
     * Gets the organizationInvitationId property value. The organizationInvitationId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getOrganizationInvitationId() {
        return this.organizationInvitationId;
    }
    /**
     * Gets the organizationMembershipId property value. The organizationMembershipId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getOrganizationMembershipId() {
        return this.organizationMembershipId;
    }
    /**
     * Gets the organizationSettingsId property value. The organizationSettingsId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getOrganizationSettingsId() {
        return this.organizationSettingsId;
    }
    /**
     * Gets the originId property value. The originId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getOriginId() {
        return this.originId;
    }
    /**
     * Gets the originKind property value. The originKind property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getOriginKind() {
        return this.originKind;
    }
    /**
     * Gets the payment property value. Only in the response when the request has `include=payment`.
     * @return a {@link EventLogWithRelationsPayment}
     */
    @jakarta.annotation.Nullable
    public EventLogWithRelationsPayment getPayment() {
        return this.payment;
    }
    /**
     * Gets the paymentGroup property value. Only in the response when the request has `include=paymentGroup`.
     * @return a {@link EventLogWithRelationsPaymentGroup}
     */
    @jakarta.annotation.Nullable
    public EventLogWithRelationsPaymentGroup getPaymentGroup() {
        return this.paymentGroup;
    }
    /**
     * Gets the paymentGroupId property value. The paymentGroupId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getPaymentGroupId() {
        return this.paymentGroupId;
    }
    /**
     * Gets the paymentId property value. The paymentId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getPaymentId() {
        return this.paymentId;
    }
    /**
     * Gets the paymentReport property value. Only in the response when the request has `include=paymentReport`.
     * @return a {@link EventLogWithRelationsPaymentReport}
     */
    @jakarta.annotation.Nullable
    public EventLogWithRelationsPaymentReport getPaymentReport() {
        return this.paymentReport;
    }
    /**
     * Gets the paymentReportId property value. The paymentReportId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getPaymentReportId() {
        return this.paymentReportId;
    }
    /**
     * Gets the product property value. Only in the response when the request has `include=product`.
     * @return a {@link EventLogWithRelationsProduct}
     */
    @jakarta.annotation.Nullable
    public EventLogWithRelationsProduct getProduct() {
        return this.product;
    }
    /**
     * Gets the productId property value. The productId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getProductId() {
        return this.productId;
    }
    /**
     * Gets the reservation property value. Only in the response when the request has `include=reservation`.
     * @return a {@link EventLogWithRelationsReservation}
     */
    @jakarta.annotation.Nullable
    public EventLogWithRelationsReservation getReservation() {
        return this.reservation;
    }
    /**
     * Gets the reservationId property value. The reservationId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getReservationId() {
        return this.reservationId;
    }
    /**
     * Gets the signatureRequest property value. Only in the response when the request has `include=signatureRequest`.
     * @return a {@link EventLogWithRelationsSignatureRequest}
     */
    @jakarta.annotation.Nullable
    public EventLogWithRelationsSignatureRequest getSignatureRequest() {
        return this.signatureRequest;
    }
    /**
     * Gets the signatureRequestId property value. The signatureRequestId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getSignatureRequestId() {
        return this.signatureRequestId;
    }
    /**
     * Gets the staffGroup property value. Only in the response when the request has `include=staffGroup`.
     * @return a {@link EventLogWithRelationsStaffGroup}
     */
    @jakarta.annotation.Nullable
    public EventLogWithRelationsStaffGroup getStaffGroup() {
        return this.staffGroup;
    }
    /**
     * Gets the staffGroupId property value. The staffGroupId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getStaffGroupId() {
        return this.staffGroupId;
    }
    /**
     * Gets the task property value. Only in the response when the request has `include=task`.
     * @return a {@link EventLogWithRelationsTask}
     */
    @jakarta.annotation.Nullable
    public EventLogWithRelationsTask getTask() {
        return this.task;
    }
    /**
     * Gets the taskId property value. The taskId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getTaskId() {
        return this.taskId;
    }
    /**
     * Gets the taskLabel property value. Only in the response when the request has `include=taskLabel`.
     * @return a {@link EventLogWithRelationsTaskLabel}
     */
    @jakarta.annotation.Nullable
    public EventLogWithRelationsTaskLabel getTaskLabel() {
        return this.taskLabel;
    }
    /**
     * Gets the taskLabelId property value. The taskLabelId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getTaskLabelId() {
        return this.taskLabelId;
    }
    /**
     * Gets the taskView property value. Only in the response when the request has `include=taskView`.
     * @return a {@link EventLogWithRelationsTaskView}
     */
    @jakarta.annotation.Nullable
    public EventLogWithRelationsTaskView getTaskView() {
        return this.taskView;
    }
    /**
     * Gets the taskViewId property value. The taskViewId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getTaskViewId() {
        return this.taskViewId;
    }
    /**
     * Gets the terrain property value. Only in the response when the request has `include=terrain`.
     * @return a {@link EventLogWithRelationsTerrain}
     */
    @jakarta.annotation.Nullable
    public EventLogWithRelationsTerrain getTerrain() {
        return this.terrain;
    }
    /**
     * Gets the terrainId property value. The terrainId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getTerrainId() {
        return this.terrainId;
    }
    /**
     * Gets the terrainType property value. Only in the response when the request has `include=terrainType`.
     * @return a {@link EventLogWithRelationsTerrainType}
     */
    @jakarta.annotation.Nullable
    public EventLogWithRelationsTerrainType getTerrainType() {
        return this.terrainType;
    }
    /**
     * Gets the terrainTypeId property value. The terrainTypeId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getTerrainTypeId() {
        return this.terrainTypeId;
    }
    /**
     * Gets the thermostat property value. Only in the response when the request has `include=thermostat`.
     * @return a {@link EventLogWithRelationsThermostat}
     */
    @jakarta.annotation.Nullable
    public EventLogWithRelationsThermostat getThermostat() {
        return this.thermostat;
    }
    /**
     * Gets the thermostatId property value. The thermostatId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getThermostatId() {
        return this.thermostatId;
    }
    /**
     * Gets the tillieInstruction property value. Only in the response when the request has `include=tillieInstruction`.
     * @return a {@link EventLogWithRelationsTillieInstruction}
     */
    @jakarta.annotation.Nullable
    public EventLogWithRelationsTillieInstruction getTillieInstruction() {
        return this.tillieInstruction;
    }
    /**
     * Gets the tillieInstructionId property value. The tillieInstructionId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getTillieInstructionId() {
        return this.tillieInstructionId;
    }
    /**
     * Gets the tillieKnowledgeSource property value. Only in the response when the request has `include=tillieKnowledgeSource`.
     * @return a {@link EventLogWithRelationsTillieKnowledgeSource}
     */
    @jakarta.annotation.Nullable
    public EventLogWithRelationsTillieKnowledgeSource getTillieKnowledgeSource() {
        return this.tillieKnowledgeSource;
    }
    /**
     * Gets the tillieKnowledgeSourceId property value. The tillieKnowledgeSourceId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getTillieKnowledgeSourceId() {
        return this.tillieKnowledgeSourceId;
    }
    /**
     * Gets the tillieMcpServer property value. Only in the response when the request has `include=tillieMcpServer`.
     * @return a {@link EventLogWithRelationsTillieMcpServer}
     */
    @jakarta.annotation.Nullable
    public EventLogWithRelationsTillieMcpServer getTillieMcpServer() {
        return this.tillieMcpServer;
    }
    /**
     * Gets the tillieMcpServerId property value. The tillieMcpServerId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getTillieMcpServerId() {
        return this.tillieMcpServerId;
    }
    /**
     * Gets the translationData property value. The translationData property
     * @return a {@link Object}: a Map, List, String, Number, Boolean or null
     */
    @jakarta.annotation.Nullable
    public Object getTranslationData() {
        return this.translationData;
    }
    /**
     * Gets the translationKey property value. The translationKey property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getTranslationKey() {
        return this.translationKey;
    }
    /**
     * Gets the triggeredBy property value. Only in the response when the request has `include=triggeredBy`.
     * @return a {@link EventLogWithRelationsTriggeredBy}
     */
    @jakarta.annotation.Nullable
    public EventLogWithRelationsTriggeredBy getTriggeredBy() {
        return this.triggeredBy;
    }
    /**
     * Gets the triggeredById property value. The triggeredById property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getTriggeredById() {
        return this.triggeredById;
    }
    /**
     * Gets the type property value. The type property
     * @return a {@link EventLogWithRelationsType}
     */
    @jakarta.annotation.Nullable
    public EventLogWithRelationsType getType() {
        return this.type;
    }
    /**
     * Gets the updatedAt property value. The updatedAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getUpdatedAt() {
        return this.updatedAt;
    }
    /**
     * Gets the user property value. Only in the response when the request has `include=user`.
     * @return a {@link EventLogWithRelationsUser}
     */
    @jakarta.annotation.Nullable
    public EventLogWithRelationsUser getUser() {
        return this.user;
    }
    /**
     * Gets the userAgent property value. The userAgent property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getUserAgent() {
        return this.userAgent;
    }
    /**
     * Gets the userId property value. The userId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getUserId() {
        return this.userId;
    }
    /**
     * Gets the webhook property value. Only in the response when the request has `include=webhook`.
     * @return a {@link EventLogWithRelationsWebhook}
     */
    @jakarta.annotation.Nullable
    public EventLogWithRelationsWebhook getWebhook() {
        return this.webhook;
    }
    /**
     * Gets the webhookId property value. The webhookId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getWebhookId() {
        return this.webhookId;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("accessController", this.getAccessController());
        writer.writeStringValue("accessControllerId", this.getAccessControllerId());
        writer.writeObjectValue("accessMethod", this.getAccessMethod());
        writer.writeStringValue("accessMethodId", this.getAccessMethodId());
        writer.writeObjectValue("accessPoint", this.getAccessPoint());
        writer.writeStringValue("accessPointId", this.getAccessPointId());
        writer.writeStringValue("actorApiKeyId", this.getActorApiKeyId());
        writer.writeStringValue("actorAutomationId", this.getActorAutomationId());
        writer.writeStringValue("actorAutomationName", this.getActorAutomationName());
        writer.writeStringValue("actorAutomationRunId", this.getActorAutomationRunId());
        writer.writeStringValue("actorImpersonatedById", this.getActorImpersonatedById());
        writer.writeEnumValue("actorKind", this.getActorKind());
        writer.writeStringValue("actorOauthClientId", this.getActorOauthClientId());
        writer.writeStringValue("apiKeyId", this.getApiKeyId());
        writer.writeCollectionOfObjectValues("attachments", this.getAttachments());
        writer.writeObjectValue("auditLog", this.getAuditLog());
        writer.writeStringValue("auditLogId", this.getAuditLogId());
        writer.writeObjectValue("automation", this.getAutomation());
        writer.writeStringValue("automationId", this.getAutomationId());
        writer.writeObjectValue("bookingClosure", this.getBookingClosure());
        writer.writeStringValue("bookingClosureId", this.getBookingClosureId());
        writer.writeObjectValue("bookingExtra", this.getBookingExtra());
        writer.writeStringValue("bookingExtraId", this.getBookingExtraId());
        writer.writeObjectValue("bookingPromoCode", this.getBookingPromoCode());
        writer.writeStringValue("bookingPromoCodeId", this.getBookingPromoCodeId());
        writer.writeObjectValue("bookingRate", this.getBookingRate());
        writer.writeStringValue("bookingRateId", this.getBookingRateId());
        writer.writeObjectValue("comment", this.getComment());
        writer.writeStringValue("commentId", this.getCommentId());
        writer.writeObjectValue("contact", this.getContact());
        writer.writeStringValue("contactId", this.getContactId());
        writer.writeObjectValue("controller", this.getController());
        writer.writeObjectValue("controllerGroup", this.getControllerGroup());
        writer.writeStringValue("controllerGroupId", this.getControllerGroupId());
        writer.writeStringValue("controllerId", this.getControllerId());
        writer.writeObjectValue("controllerPaymentPoint", this.getControllerPaymentPoint());
        writer.writeStringValue("controllerPaymentPointId", this.getControllerPaymentPointId());
        writer.writeObjectValue("controllerTariffPlan", this.getControllerTariffPlan());
        writer.writeStringValue("controllerTariffPlanId", this.getControllerTariffPlanId());
        writer.writeOffsetDateTimeValue("createdAt", this.getCreatedAt());
        writer.writeObjectValue("customEnum", this.getCustomEnum());
        writer.writeStringValue("customEnumId", this.getCustomEnumId());
        writer.writeObjectValue("customer", this.getCustomer());
        writer.writeObjectValue("customerCommunicationSettings", this.getCustomerCommunicationSettings());
        writer.writeStringValue("customerCommunicationSettingsId", this.getCustomerCommunicationSettingsId());
        writer.writeStringValue("customerId", this.getCustomerId());
        writer.writeObjectValue("customerInvoicingSettings", this.getCustomerInvoicingSettings());
        writer.writeStringValue("customerInvoicingSettingsId", this.getCustomerInvoicingSettingsId());
        writer.writeObjectValue("customerLedgerOpeningBalance", this.getCustomerLedgerOpeningBalance());
        writer.writeStringValue("customerLedgerOpeningBalanceId", this.getCustomerLedgerOpeningBalanceId());
        writer.writeObjectValue("customFieldDefinition", this.getCustomFieldDefinition());
        writer.writeStringValue("customFieldDefinitionId", this.getCustomFieldDefinitionId());
        writer.writeObjectValue("document", this.getDocument());
        writer.writeStringValue("documentId", this.getDocumentId());
        writer.writeStringValue("id", this.getId());
        writer.writeObjectValue("identityDocumentScan", this.getIdentityDocumentScan());
        writer.writeStringValue("identityDocumentScanId", this.getIdentityDocumentScanId());
        writer.writeObjectValue("inboxTag", this.getInboxTag());
        writer.writeStringValue("inboxTagId", this.getInboxTagId());
        writer.writeStringValue("integrationInstallationId", this.getIntegrationInstallationId());
        writer.writeObjectValue("invoice", this.getInvoice());
        writer.writeStringValue("invoiceId", this.getInvoiceId());
        writer.writeStringValue("ipAddress", this.getIpAddress());
        writer.writeObjectValue("mandate", this.getMandate());
        writer.writeStringValue("mandateId", this.getMandateId());
        writer.writeObjectValue("metadata", eu.tillor.sdk.internal.Json.toNode(this.getMetadata()));
        writer.writeObjectValue("meter", this.getMeter());
        writer.writeObjectValue("meterCabinet", this.getMeterCabinet());
        writer.writeStringValue("meterCabinetId", this.getMeterCabinetId());
        writer.writeStringValue("meterId", this.getMeterId());
        writer.writeObjectValue("meterReading", this.getMeterReading());
        writer.writeStringValue("meterReadingId", this.getMeterReadingId());
        writer.writeStringValue("nativeDeviceId", this.getNativeDeviceId());
        writer.writeObjectValue("nfcTag", this.getNfcTag());
        writer.writeObjectValue("nfcTagDisplayName", this.getNfcTagDisplayName());
        writer.writeStringValue("nfcTagDisplayNameId", this.getNfcTagDisplayNameId());
        writer.writeStringValue("nfcTagId", this.getNfcTagId());
        writer.writeStringValue("oauthClientId", this.getOauthClientId());
        writer.writeStringValue("oauthConsentId", this.getOauthConsentId());
        writer.writeObjectValue("occupation", this.getOccupation());
        writer.writeStringValue("occupationId", this.getOccupationId());
        writer.writeStringValue("organizationId", this.getOrganizationId());
        writer.writeStringValue("organizationInvitationId", this.getOrganizationInvitationId());
        writer.writeStringValue("organizationMembershipId", this.getOrganizationMembershipId());
        writer.writeStringValue("organizationSettingsId", this.getOrganizationSettingsId());
        writer.writeStringValue("originId", this.getOriginId());
        writer.writeStringValue("originKind", this.getOriginKind());
        writer.writeObjectValue("payment", this.getPayment());
        writer.writeObjectValue("paymentGroup", this.getPaymentGroup());
        writer.writeStringValue("paymentGroupId", this.getPaymentGroupId());
        writer.writeStringValue("paymentId", this.getPaymentId());
        writer.writeObjectValue("paymentReport", this.getPaymentReport());
        writer.writeStringValue("paymentReportId", this.getPaymentReportId());
        writer.writeObjectValue("product", this.getProduct());
        writer.writeStringValue("productId", this.getProductId());
        writer.writeObjectValue("reservation", this.getReservation());
        writer.writeStringValue("reservationId", this.getReservationId());
        writer.writeObjectValue("signatureRequest", this.getSignatureRequest());
        writer.writeStringValue("signatureRequestId", this.getSignatureRequestId());
        writer.writeObjectValue("staffGroup", this.getStaffGroup());
        writer.writeStringValue("staffGroupId", this.getStaffGroupId());
        writer.writeObjectValue("task", this.getTask());
        writer.writeStringValue("taskId", this.getTaskId());
        writer.writeObjectValue("taskLabel", this.getTaskLabel());
        writer.writeStringValue("taskLabelId", this.getTaskLabelId());
        writer.writeObjectValue("taskView", this.getTaskView());
        writer.writeStringValue("taskViewId", this.getTaskViewId());
        writer.writeObjectValue("terrain", this.getTerrain());
        writer.writeStringValue("terrainId", this.getTerrainId());
        writer.writeObjectValue("terrainType", this.getTerrainType());
        writer.writeStringValue("terrainTypeId", this.getTerrainTypeId());
        writer.writeObjectValue("thermostat", this.getThermostat());
        writer.writeStringValue("thermostatId", this.getThermostatId());
        writer.writeObjectValue("tillieInstruction", this.getTillieInstruction());
        writer.writeStringValue("tillieInstructionId", this.getTillieInstructionId());
        writer.writeObjectValue("tillieKnowledgeSource", this.getTillieKnowledgeSource());
        writer.writeStringValue("tillieKnowledgeSourceId", this.getTillieKnowledgeSourceId());
        writer.writeObjectValue("tillieMcpServer", this.getTillieMcpServer());
        writer.writeStringValue("tillieMcpServerId", this.getTillieMcpServerId());
        writer.writeObjectValue("translationData", eu.tillor.sdk.internal.Json.toNode(this.getTranslationData()));
        writer.writeStringValue("translationKey", this.getTranslationKey());
        writer.writeObjectValue("triggeredBy", this.getTriggeredBy());
        writer.writeStringValue("triggeredById", this.getTriggeredById());
        writer.writeEnumValue("type", this.getType());
        writer.writeOffsetDateTimeValue("updatedAt", this.getUpdatedAt());
        writer.writeObjectValue("user", this.getUser());
        writer.writeStringValue("userAgent", this.getUserAgent());
        writer.writeStringValue("userId", this.getUserId());
        writer.writeObjectValue("webhook", this.getWebhook());
        writer.writeStringValue("webhookId", this.getWebhookId());
        writer.writeAdditionalData(eu.tillor.sdk.internal.Json.nodeValues(this.getAdditionalData()));
    }
    /**
     * Sets the accessController property value. Only in the response when the request has `include=accessController`.
     * @param value Value to set for the accessController property.
     */
    public void setAccessController(@jakarta.annotation.Nullable final EventLogWithRelationsAccessController value) {
        this.accessController = value;
    }
    /**
     * Sets the accessControllerId property value. The accessControllerId property
     * @param value Value to set for the accessControllerId property.
     */
    public void setAccessControllerId(@jakarta.annotation.Nullable final String value) {
        this.accessControllerId = value;
    }
    /**
     * Sets the accessMethod property value. Only in the response when the request has `include=accessMethod`.
     * @param value Value to set for the accessMethod property.
     */
    public void setAccessMethod(@jakarta.annotation.Nullable final EventLogWithRelationsAccessMethod value) {
        this.accessMethod = value;
    }
    /**
     * Sets the accessMethodId property value. The accessMethodId property
     * @param value Value to set for the accessMethodId property.
     */
    public void setAccessMethodId(@jakarta.annotation.Nullable final String value) {
        this.accessMethodId = value;
    }
    /**
     * Sets the accessPoint property value. Only in the response when the request has `include=accessPoint`.
     * @param value Value to set for the accessPoint property.
     */
    public void setAccessPoint(@jakarta.annotation.Nullable final EventLogWithRelationsAccessPoint value) {
        this.accessPoint = value;
    }
    /**
     * Sets the accessPointId property value. The accessPointId property
     * @param value Value to set for the accessPointId property.
     */
    public void setAccessPointId(@jakarta.annotation.Nullable final String value) {
        this.accessPointId = value;
    }
    /**
     * Sets the actorApiKeyId property value. The actorApiKeyId property
     * @param value Value to set for the actorApiKeyId property.
     */
    public void setActorApiKeyId(@jakarta.annotation.Nullable final String value) {
        this.actorApiKeyId = value;
    }
    /**
     * Sets the actorAutomationId property value. The actorAutomationId property
     * @param value Value to set for the actorAutomationId property.
     */
    public void setActorAutomationId(@jakarta.annotation.Nullable final String value) {
        this.actorAutomationId = value;
    }
    /**
     * Sets the actorAutomationName property value. The actorAutomationName property
     * @param value Value to set for the actorAutomationName property.
     */
    public void setActorAutomationName(@jakarta.annotation.Nullable final String value) {
        this.actorAutomationName = value;
    }
    /**
     * Sets the actorAutomationRunId property value. The actorAutomationRunId property
     * @param value Value to set for the actorAutomationRunId property.
     */
    public void setActorAutomationRunId(@jakarta.annotation.Nullable final String value) {
        this.actorAutomationRunId = value;
    }
    /**
     * Sets the actorImpersonatedById property value. The actorImpersonatedById property
     * @param value Value to set for the actorImpersonatedById property.
     */
    public void setActorImpersonatedById(@jakarta.annotation.Nullable final String value) {
        this.actorImpersonatedById = value;
    }
    /**
     * Sets the actorKind property value. The actorKind property
     * @param value Value to set for the actorKind property.
     */
    public void setActorKind(@jakarta.annotation.Nullable final EventLogWithRelationsActorKind value) {
        this.actorKind = value;
    }
    /**
     * Sets the actorOauthClientId property value. The actorOauthClientId property
     * @param value Value to set for the actorOauthClientId property.
     */
    public void setActorOauthClientId(@jakarta.annotation.Nullable final String value) {
        this.actorOauthClientId = value;
    }
    /**
     * Sets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @param value Value to set for the AdditionalData property.
     */
    public void setAdditionalData(@jakarta.annotation.Nullable final Map<String, Object> value) {
        this.additionalData = value;
    }
    /**
     * Sets the apiKeyId property value. The apiKeyId property
     * @param value Value to set for the apiKeyId property.
     */
    public void setApiKeyId(@jakarta.annotation.Nullable final String value) {
        this.apiKeyId = value;
    }
    /**
     * Sets the attachments property value. Only in the response when the request has `include=attachments`.
     * @param value Value to set for the attachments property.
     */
    public void setAttachments(@jakarta.annotation.Nullable final java.util.List<Attachment> value) {
        this.attachments = value;
    }
    /**
     * Sets the auditLog property value. Only in the response when the request has `include=auditLog`.
     * @param value Value to set for the auditLog property.
     */
    public void setAuditLog(@jakarta.annotation.Nullable final EventLogWithRelationsAuditLog value) {
        this.auditLog = value;
    }
    /**
     * Sets the auditLogId property value. The auditLogId property
     * @param value Value to set for the auditLogId property.
     */
    public void setAuditLogId(@jakarta.annotation.Nullable final String value) {
        this.auditLogId = value;
    }
    /**
     * Sets the automation property value. Only in the response when the request has `include=automation`.
     * @param value Value to set for the automation property.
     */
    public void setAutomation(@jakarta.annotation.Nullable final EventLogWithRelationsAutomation value) {
        this.automation = value;
    }
    /**
     * Sets the automationId property value. The automationId property
     * @param value Value to set for the automationId property.
     */
    public void setAutomationId(@jakarta.annotation.Nullable final String value) {
        this.automationId = value;
    }
    /**
     * Sets the bookingClosure property value. Only in the response when the request has `include=bookingClosure`.
     * @param value Value to set for the bookingClosure property.
     */
    public void setBookingClosure(@jakarta.annotation.Nullable final EventLogWithRelationsBookingClosure value) {
        this.bookingClosure = value;
    }
    /**
     * Sets the bookingClosureId property value. The bookingClosureId property
     * @param value Value to set for the bookingClosureId property.
     */
    public void setBookingClosureId(@jakarta.annotation.Nullable final String value) {
        this.bookingClosureId = value;
    }
    /**
     * Sets the bookingExtra property value. Only in the response when the request has `include=bookingExtra`.
     * @param value Value to set for the bookingExtra property.
     */
    public void setBookingExtra(@jakarta.annotation.Nullable final EventLogWithRelationsBookingExtra value) {
        this.bookingExtra = value;
    }
    /**
     * Sets the bookingExtraId property value. The bookingExtraId property
     * @param value Value to set for the bookingExtraId property.
     */
    public void setBookingExtraId(@jakarta.annotation.Nullable final String value) {
        this.bookingExtraId = value;
    }
    /**
     * Sets the bookingPromoCode property value. Only in the response when the request has `include=bookingPromoCode`.
     * @param value Value to set for the bookingPromoCode property.
     */
    public void setBookingPromoCode(@jakarta.annotation.Nullable final EventLogWithRelationsBookingPromoCode value) {
        this.bookingPromoCode = value;
    }
    /**
     * Sets the bookingPromoCodeId property value. The bookingPromoCodeId property
     * @param value Value to set for the bookingPromoCodeId property.
     */
    public void setBookingPromoCodeId(@jakarta.annotation.Nullable final String value) {
        this.bookingPromoCodeId = value;
    }
    /**
     * Sets the bookingRate property value. Only in the response when the request has `include=bookingRate`.
     * @param value Value to set for the bookingRate property.
     */
    public void setBookingRate(@jakarta.annotation.Nullable final EventLogWithRelationsBookingRate value) {
        this.bookingRate = value;
    }
    /**
     * Sets the bookingRateId property value. The bookingRateId property
     * @param value Value to set for the bookingRateId property.
     */
    public void setBookingRateId(@jakarta.annotation.Nullable final String value) {
        this.bookingRateId = value;
    }
    /**
     * Sets the comment property value. Only in the response when the request has `include=comment`.
     * @param value Value to set for the comment property.
     */
    public void setComment(@jakarta.annotation.Nullable final EventLogWithRelationsComment value) {
        this.comment = value;
    }
    /**
     * Sets the commentId property value. The commentId property
     * @param value Value to set for the commentId property.
     */
    public void setCommentId(@jakarta.annotation.Nullable final String value) {
        this.commentId = value;
    }
    /**
     * Sets the contact property value. Only in the response when the request has `include=contact`.
     * @param value Value to set for the contact property.
     */
    public void setContact(@jakarta.annotation.Nullable final EventLogWithRelationsContact value) {
        this.contact = value;
    }
    /**
     * Sets the contactId property value. The contactId property
     * @param value Value to set for the contactId property.
     */
    public void setContactId(@jakarta.annotation.Nullable final String value) {
        this.contactId = value;
    }
    /**
     * Sets the controller property value. Only in the response when the request has `include=controller`.
     * @param value Value to set for the controller property.
     */
    public void setController(@jakarta.annotation.Nullable final EventLogWithRelationsController value) {
        this.controller = value;
    }
    /**
     * Sets the controllerGroup property value. Only in the response when the request has `include=controllerGroup`.
     * @param value Value to set for the controllerGroup property.
     */
    public void setControllerGroup(@jakarta.annotation.Nullable final EventLogWithRelationsControllerGroup value) {
        this.controllerGroup = value;
    }
    /**
     * Sets the controllerGroupId property value. The controllerGroupId property
     * @param value Value to set for the controllerGroupId property.
     */
    public void setControllerGroupId(@jakarta.annotation.Nullable final String value) {
        this.controllerGroupId = value;
    }
    /**
     * Sets the controllerId property value. The controllerId property
     * @param value Value to set for the controllerId property.
     */
    public void setControllerId(@jakarta.annotation.Nullable final String value) {
        this.controllerId = value;
    }
    /**
     * Sets the controllerPaymentPoint property value. Only in the response when the request has `include=controllerPaymentPoint`.
     * @param value Value to set for the controllerPaymentPoint property.
     */
    public void setControllerPaymentPoint(@jakarta.annotation.Nullable final EventLogWithRelationsControllerPaymentPoint value) {
        this.controllerPaymentPoint = value;
    }
    /**
     * Sets the controllerPaymentPointId property value. The controllerPaymentPointId property
     * @param value Value to set for the controllerPaymentPointId property.
     */
    public void setControllerPaymentPointId(@jakarta.annotation.Nullable final String value) {
        this.controllerPaymentPointId = value;
    }
    /**
     * Sets the controllerTariffPlan property value. Only in the response when the request has `include=controllerTariffPlan`.
     * @param value Value to set for the controllerTariffPlan property.
     */
    public void setControllerTariffPlan(@jakarta.annotation.Nullable final EventLogWithRelationsControllerTariffPlan value) {
        this.controllerTariffPlan = value;
    }
    /**
     * Sets the controllerTariffPlanId property value. The controllerTariffPlanId property
     * @param value Value to set for the controllerTariffPlanId property.
     */
    public void setControllerTariffPlanId(@jakarta.annotation.Nullable final String value) {
        this.controllerTariffPlanId = value;
    }
    /**
     * Sets the createdAt property value. The createdAt property
     * @param value Value to set for the createdAt property.
     */
    public void setCreatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.createdAt = value;
    }
    /**
     * Sets the customEnum property value. Only in the response when the request has `include=customEnum`.
     * @param value Value to set for the customEnum property.
     */
    public void setCustomEnum(@jakarta.annotation.Nullable final EventLogWithRelationsCustomEnum value) {
        this.customEnum = value;
    }
    /**
     * Sets the customEnumId property value. The customEnumId property
     * @param value Value to set for the customEnumId property.
     */
    public void setCustomEnumId(@jakarta.annotation.Nullable final String value) {
        this.customEnumId = value;
    }
    /**
     * Sets the customer property value. Only in the response when the request has `include=customer`.
     * @param value Value to set for the customer property.
     */
    public void setCustomer(@jakarta.annotation.Nullable final EventLogWithRelationsCustomer value) {
        this.customer = value;
    }
    /**
     * Sets the customerCommunicationSettings property value. Only in the response when the request has `include=customerCommunicationSettings`.
     * @param value Value to set for the customerCommunicationSettings property.
     */
    public void setCustomerCommunicationSettings(@jakarta.annotation.Nullable final EventLogWithRelationsCustomerCommunicationSettings value) {
        this.customerCommunicationSettings = value;
    }
    /**
     * Sets the customerCommunicationSettingsId property value. The customerCommunicationSettingsId property
     * @param value Value to set for the customerCommunicationSettingsId property.
     */
    public void setCustomerCommunicationSettingsId(@jakarta.annotation.Nullable final String value) {
        this.customerCommunicationSettingsId = value;
    }
    /**
     * Sets the customerId property value. The customerId property
     * @param value Value to set for the customerId property.
     */
    public void setCustomerId(@jakarta.annotation.Nullable final String value) {
        this.customerId = value;
    }
    /**
     * Sets the customerInvoicingSettings property value. Only in the response when the request has `include=customerInvoicingSettings`.
     * @param value Value to set for the customerInvoicingSettings property.
     */
    public void setCustomerInvoicingSettings(@jakarta.annotation.Nullable final EventLogWithRelationsCustomerInvoicingSettings value) {
        this.customerInvoicingSettings = value;
    }
    /**
     * Sets the customerInvoicingSettingsId property value. The customerInvoicingSettingsId property
     * @param value Value to set for the customerInvoicingSettingsId property.
     */
    public void setCustomerInvoicingSettingsId(@jakarta.annotation.Nullable final String value) {
        this.customerInvoicingSettingsId = value;
    }
    /**
     * Sets the customerLedgerOpeningBalance property value. Only in the response when the request has `include=customerLedgerOpeningBalance`.
     * @param value Value to set for the customerLedgerOpeningBalance property.
     */
    public void setCustomerLedgerOpeningBalance(@jakarta.annotation.Nullable final EventLogWithRelationsCustomerLedgerOpeningBalance value) {
        this.customerLedgerOpeningBalance = value;
    }
    /**
     * Sets the customerLedgerOpeningBalanceId property value. The customerLedgerOpeningBalanceId property
     * @param value Value to set for the customerLedgerOpeningBalanceId property.
     */
    public void setCustomerLedgerOpeningBalanceId(@jakarta.annotation.Nullable final String value) {
        this.customerLedgerOpeningBalanceId = value;
    }
    /**
     * Sets the customFieldDefinition property value. Only in the response when the request has `include=customFieldDefinition`.
     * @param value Value to set for the customFieldDefinition property.
     */
    public void setCustomFieldDefinition(@jakarta.annotation.Nullable final EventLogWithRelationsCustomFieldDefinition value) {
        this.customFieldDefinition = value;
    }
    /**
     * Sets the customFieldDefinitionId property value. The customFieldDefinitionId property
     * @param value Value to set for the customFieldDefinitionId property.
     */
    public void setCustomFieldDefinitionId(@jakarta.annotation.Nullable final String value) {
        this.customFieldDefinitionId = value;
    }
    /**
     * Sets the document property value. Only in the response when the request has `include=document`.
     * @param value Value to set for the document property.
     */
    public void setDocument(@jakarta.annotation.Nullable final EventLogWithRelationsDocument value) {
        this.document = value;
    }
    /**
     * Sets the documentId property value. The documentId property
     * @param value Value to set for the documentId property.
     */
    public void setDocumentId(@jakarta.annotation.Nullable final String value) {
        this.documentId = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the identityDocumentScan property value. Only in the response when the request has `include=identityDocumentScan`.
     * @param value Value to set for the identityDocumentScan property.
     */
    public void setIdentityDocumentScan(@jakarta.annotation.Nullable final EventLogWithRelationsIdentityDocumentScan value) {
        this.identityDocumentScan = value;
    }
    /**
     * Sets the identityDocumentScanId property value. The identityDocumentScanId property
     * @param value Value to set for the identityDocumentScanId property.
     */
    public void setIdentityDocumentScanId(@jakarta.annotation.Nullable final String value) {
        this.identityDocumentScanId = value;
    }
    /**
     * Sets the inboxTag property value. Only in the response when the request has `include=inboxTag`.
     * @param value Value to set for the inboxTag property.
     */
    public void setInboxTag(@jakarta.annotation.Nullable final EventLogWithRelationsInboxTag value) {
        this.inboxTag = value;
    }
    /**
     * Sets the inboxTagId property value. The inboxTagId property
     * @param value Value to set for the inboxTagId property.
     */
    public void setInboxTagId(@jakarta.annotation.Nullable final String value) {
        this.inboxTagId = value;
    }
    /**
     * Sets the integrationInstallationId property value. The integrationInstallationId property
     * @param value Value to set for the integrationInstallationId property.
     */
    public void setIntegrationInstallationId(@jakarta.annotation.Nullable final String value) {
        this.integrationInstallationId = value;
    }
    /**
     * Sets the invoice property value. Only in the response when the request has `include=invoice`.
     * @param value Value to set for the invoice property.
     */
    public void setInvoice(@jakarta.annotation.Nullable final EventLogWithRelationsInvoice value) {
        this.invoice = value;
    }
    /**
     * Sets the invoiceId property value. The invoiceId property
     * @param value Value to set for the invoiceId property.
     */
    public void setInvoiceId(@jakarta.annotation.Nullable final String value) {
        this.invoiceId = value;
    }
    /**
     * Sets the ipAddress property value. The ipAddress property
     * @param value Value to set for the ipAddress property.
     */
    public void setIpAddress(@jakarta.annotation.Nullable final String value) {
        this.ipAddress = value;
    }
    /**
     * Sets the mandate property value. Only in the response when the request has `include=mandate`.
     * @param value Value to set for the mandate property.
     */
    public void setMandate(@jakarta.annotation.Nullable final EventLogWithRelationsMandate value) {
        this.mandate = value;
    }
    /**
     * Sets the mandateId property value. The mandateId property
     * @param value Value to set for the mandateId property.
     */
    public void setMandateId(@jakarta.annotation.Nullable final String value) {
        this.mandateId = value;
    }
    /**
     * Sets the metadata property value. The metadata property
     * @param value Value to set for the metadata property.
     */
    public void setMetadata(@jakarta.annotation.Nullable final Object value) {
        this.metadata = value;
    }
    /**
     * Sets the meter property value. Only in the response when the request has `include=meter`.
     * @param value Value to set for the meter property.
     */
    public void setMeter(@jakarta.annotation.Nullable final EventLogWithRelationsMeter value) {
        this.meter = value;
    }
    /**
     * Sets the meterCabinet property value. Only in the response when the request has `include=meterCabinet`.
     * @param value Value to set for the meterCabinet property.
     */
    public void setMeterCabinet(@jakarta.annotation.Nullable final EventLogWithRelationsMeterCabinet value) {
        this.meterCabinet = value;
    }
    /**
     * Sets the meterCabinetId property value. The meterCabinetId property
     * @param value Value to set for the meterCabinetId property.
     */
    public void setMeterCabinetId(@jakarta.annotation.Nullable final String value) {
        this.meterCabinetId = value;
    }
    /**
     * Sets the meterId property value. The meterId property
     * @param value Value to set for the meterId property.
     */
    public void setMeterId(@jakarta.annotation.Nullable final String value) {
        this.meterId = value;
    }
    /**
     * Sets the meterReading property value. Only in the response when the request has `include=meterReading`.
     * @param value Value to set for the meterReading property.
     */
    public void setMeterReading(@jakarta.annotation.Nullable final EventLogWithRelationsMeterReading value) {
        this.meterReading = value;
    }
    /**
     * Sets the meterReadingId property value. The meterReadingId property
     * @param value Value to set for the meterReadingId property.
     */
    public void setMeterReadingId(@jakarta.annotation.Nullable final String value) {
        this.meterReadingId = value;
    }
    /**
     * Sets the nativeDeviceId property value. The nativeDeviceId property
     * @param value Value to set for the nativeDeviceId property.
     */
    public void setNativeDeviceId(@jakarta.annotation.Nullable final String value) {
        this.nativeDeviceId = value;
    }
    /**
     * Sets the nfcTag property value. Only in the response when the request has `include=nfcTag`.
     * @param value Value to set for the nfcTag property.
     */
    public void setNfcTag(@jakarta.annotation.Nullable final EventLogWithRelationsNfcTag value) {
        this.nfcTag = value;
    }
    /**
     * Sets the nfcTagDisplayName property value. Only in the response when the request has `include=nfcTagDisplayName`.
     * @param value Value to set for the nfcTagDisplayName property.
     */
    public void setNfcTagDisplayName(@jakarta.annotation.Nullable final EventLogWithRelationsNfcTagDisplayName value) {
        this.nfcTagDisplayName = value;
    }
    /**
     * Sets the nfcTagDisplayNameId property value. The nfcTagDisplayNameId property
     * @param value Value to set for the nfcTagDisplayNameId property.
     */
    public void setNfcTagDisplayNameId(@jakarta.annotation.Nullable final String value) {
        this.nfcTagDisplayNameId = value;
    }
    /**
     * Sets the nfcTagId property value. The nfcTagId property
     * @param value Value to set for the nfcTagId property.
     */
    public void setNfcTagId(@jakarta.annotation.Nullable final String value) {
        this.nfcTagId = value;
    }
    /**
     * Sets the oauthClientId property value. The oauthClientId property
     * @param value Value to set for the oauthClientId property.
     */
    public void setOauthClientId(@jakarta.annotation.Nullable final String value) {
        this.oauthClientId = value;
    }
    /**
     * Sets the oauthConsentId property value. The oauthConsentId property
     * @param value Value to set for the oauthConsentId property.
     */
    public void setOauthConsentId(@jakarta.annotation.Nullable final String value) {
        this.oauthConsentId = value;
    }
    /**
     * Sets the occupation property value. Only in the response when the request has `include=occupation`.
     * @param value Value to set for the occupation property.
     */
    public void setOccupation(@jakarta.annotation.Nullable final EventLogWithRelationsOccupation value) {
        this.occupation = value;
    }
    /**
     * Sets the occupationId property value. The occupationId property
     * @param value Value to set for the occupationId property.
     */
    public void setOccupationId(@jakarta.annotation.Nullable final String value) {
        this.occupationId = value;
    }
    /**
     * Sets the organizationId property value. The organizationId property
     * @param value Value to set for the organizationId property.
     */
    public void setOrganizationId(@jakarta.annotation.Nullable final String value) {
        this.organizationId = value;
    }
    /**
     * Sets the organizationInvitationId property value. The organizationInvitationId property
     * @param value Value to set for the organizationInvitationId property.
     */
    public void setOrganizationInvitationId(@jakarta.annotation.Nullable final String value) {
        this.organizationInvitationId = value;
    }
    /**
     * Sets the organizationMembershipId property value. The organizationMembershipId property
     * @param value Value to set for the organizationMembershipId property.
     */
    public void setOrganizationMembershipId(@jakarta.annotation.Nullable final String value) {
        this.organizationMembershipId = value;
    }
    /**
     * Sets the organizationSettingsId property value. The organizationSettingsId property
     * @param value Value to set for the organizationSettingsId property.
     */
    public void setOrganizationSettingsId(@jakarta.annotation.Nullable final String value) {
        this.organizationSettingsId = value;
    }
    /**
     * Sets the originId property value. The originId property
     * @param value Value to set for the originId property.
     */
    public void setOriginId(@jakarta.annotation.Nullable final String value) {
        this.originId = value;
    }
    /**
     * Sets the originKind property value. The originKind property
     * @param value Value to set for the originKind property.
     */
    public void setOriginKind(@jakarta.annotation.Nullable final String value) {
        this.originKind = value;
    }
    /**
     * Sets the payment property value. Only in the response when the request has `include=payment`.
     * @param value Value to set for the payment property.
     */
    public void setPayment(@jakarta.annotation.Nullable final EventLogWithRelationsPayment value) {
        this.payment = value;
    }
    /**
     * Sets the paymentGroup property value. Only in the response when the request has `include=paymentGroup`.
     * @param value Value to set for the paymentGroup property.
     */
    public void setPaymentGroup(@jakarta.annotation.Nullable final EventLogWithRelationsPaymentGroup value) {
        this.paymentGroup = value;
    }
    /**
     * Sets the paymentGroupId property value. The paymentGroupId property
     * @param value Value to set for the paymentGroupId property.
     */
    public void setPaymentGroupId(@jakarta.annotation.Nullable final String value) {
        this.paymentGroupId = value;
    }
    /**
     * Sets the paymentId property value. The paymentId property
     * @param value Value to set for the paymentId property.
     */
    public void setPaymentId(@jakarta.annotation.Nullable final String value) {
        this.paymentId = value;
    }
    /**
     * Sets the paymentReport property value. Only in the response when the request has `include=paymentReport`.
     * @param value Value to set for the paymentReport property.
     */
    public void setPaymentReport(@jakarta.annotation.Nullable final EventLogWithRelationsPaymentReport value) {
        this.paymentReport = value;
    }
    /**
     * Sets the paymentReportId property value. The paymentReportId property
     * @param value Value to set for the paymentReportId property.
     */
    public void setPaymentReportId(@jakarta.annotation.Nullable final String value) {
        this.paymentReportId = value;
    }
    /**
     * Sets the product property value. Only in the response when the request has `include=product`.
     * @param value Value to set for the product property.
     */
    public void setProduct(@jakarta.annotation.Nullable final EventLogWithRelationsProduct value) {
        this.product = value;
    }
    /**
     * Sets the productId property value. The productId property
     * @param value Value to set for the productId property.
     */
    public void setProductId(@jakarta.annotation.Nullable final String value) {
        this.productId = value;
    }
    /**
     * Sets the reservation property value. Only in the response when the request has `include=reservation`.
     * @param value Value to set for the reservation property.
     */
    public void setReservation(@jakarta.annotation.Nullable final EventLogWithRelationsReservation value) {
        this.reservation = value;
    }
    /**
     * Sets the reservationId property value. The reservationId property
     * @param value Value to set for the reservationId property.
     */
    public void setReservationId(@jakarta.annotation.Nullable final String value) {
        this.reservationId = value;
    }
    /**
     * Sets the signatureRequest property value. Only in the response when the request has `include=signatureRequest`.
     * @param value Value to set for the signatureRequest property.
     */
    public void setSignatureRequest(@jakarta.annotation.Nullable final EventLogWithRelationsSignatureRequest value) {
        this.signatureRequest = value;
    }
    /**
     * Sets the signatureRequestId property value. The signatureRequestId property
     * @param value Value to set for the signatureRequestId property.
     */
    public void setSignatureRequestId(@jakarta.annotation.Nullable final String value) {
        this.signatureRequestId = value;
    }
    /**
     * Sets the staffGroup property value. Only in the response when the request has `include=staffGroup`.
     * @param value Value to set for the staffGroup property.
     */
    public void setStaffGroup(@jakarta.annotation.Nullable final EventLogWithRelationsStaffGroup value) {
        this.staffGroup = value;
    }
    /**
     * Sets the staffGroupId property value. The staffGroupId property
     * @param value Value to set for the staffGroupId property.
     */
    public void setStaffGroupId(@jakarta.annotation.Nullable final String value) {
        this.staffGroupId = value;
    }
    /**
     * Sets the task property value. Only in the response when the request has `include=task`.
     * @param value Value to set for the task property.
     */
    public void setTask(@jakarta.annotation.Nullable final EventLogWithRelationsTask value) {
        this.task = value;
    }
    /**
     * Sets the taskId property value. The taskId property
     * @param value Value to set for the taskId property.
     */
    public void setTaskId(@jakarta.annotation.Nullable final String value) {
        this.taskId = value;
    }
    /**
     * Sets the taskLabel property value. Only in the response when the request has `include=taskLabel`.
     * @param value Value to set for the taskLabel property.
     */
    public void setTaskLabel(@jakarta.annotation.Nullable final EventLogWithRelationsTaskLabel value) {
        this.taskLabel = value;
    }
    /**
     * Sets the taskLabelId property value. The taskLabelId property
     * @param value Value to set for the taskLabelId property.
     */
    public void setTaskLabelId(@jakarta.annotation.Nullable final String value) {
        this.taskLabelId = value;
    }
    /**
     * Sets the taskView property value. Only in the response when the request has `include=taskView`.
     * @param value Value to set for the taskView property.
     */
    public void setTaskView(@jakarta.annotation.Nullable final EventLogWithRelationsTaskView value) {
        this.taskView = value;
    }
    /**
     * Sets the taskViewId property value. The taskViewId property
     * @param value Value to set for the taskViewId property.
     */
    public void setTaskViewId(@jakarta.annotation.Nullable final String value) {
        this.taskViewId = value;
    }
    /**
     * Sets the terrain property value. Only in the response when the request has `include=terrain`.
     * @param value Value to set for the terrain property.
     */
    public void setTerrain(@jakarta.annotation.Nullable final EventLogWithRelationsTerrain value) {
        this.terrain = value;
    }
    /**
     * Sets the terrainId property value. The terrainId property
     * @param value Value to set for the terrainId property.
     */
    public void setTerrainId(@jakarta.annotation.Nullable final String value) {
        this.terrainId = value;
    }
    /**
     * Sets the terrainType property value. Only in the response when the request has `include=terrainType`.
     * @param value Value to set for the terrainType property.
     */
    public void setTerrainType(@jakarta.annotation.Nullable final EventLogWithRelationsTerrainType value) {
        this.terrainType = value;
    }
    /**
     * Sets the terrainTypeId property value. The terrainTypeId property
     * @param value Value to set for the terrainTypeId property.
     */
    public void setTerrainTypeId(@jakarta.annotation.Nullable final String value) {
        this.terrainTypeId = value;
    }
    /**
     * Sets the thermostat property value. Only in the response when the request has `include=thermostat`.
     * @param value Value to set for the thermostat property.
     */
    public void setThermostat(@jakarta.annotation.Nullable final EventLogWithRelationsThermostat value) {
        this.thermostat = value;
    }
    /**
     * Sets the thermostatId property value. The thermostatId property
     * @param value Value to set for the thermostatId property.
     */
    public void setThermostatId(@jakarta.annotation.Nullable final String value) {
        this.thermostatId = value;
    }
    /**
     * Sets the tillieInstruction property value. Only in the response when the request has `include=tillieInstruction`.
     * @param value Value to set for the tillieInstruction property.
     */
    public void setTillieInstruction(@jakarta.annotation.Nullable final EventLogWithRelationsTillieInstruction value) {
        this.tillieInstruction = value;
    }
    /**
     * Sets the tillieInstructionId property value. The tillieInstructionId property
     * @param value Value to set for the tillieInstructionId property.
     */
    public void setTillieInstructionId(@jakarta.annotation.Nullable final String value) {
        this.tillieInstructionId = value;
    }
    /**
     * Sets the tillieKnowledgeSource property value. Only in the response when the request has `include=tillieKnowledgeSource`.
     * @param value Value to set for the tillieKnowledgeSource property.
     */
    public void setTillieKnowledgeSource(@jakarta.annotation.Nullable final EventLogWithRelationsTillieKnowledgeSource value) {
        this.tillieKnowledgeSource = value;
    }
    /**
     * Sets the tillieKnowledgeSourceId property value. The tillieKnowledgeSourceId property
     * @param value Value to set for the tillieKnowledgeSourceId property.
     */
    public void setTillieKnowledgeSourceId(@jakarta.annotation.Nullable final String value) {
        this.tillieKnowledgeSourceId = value;
    }
    /**
     * Sets the tillieMcpServer property value. Only in the response when the request has `include=tillieMcpServer`.
     * @param value Value to set for the tillieMcpServer property.
     */
    public void setTillieMcpServer(@jakarta.annotation.Nullable final EventLogWithRelationsTillieMcpServer value) {
        this.tillieMcpServer = value;
    }
    /**
     * Sets the tillieMcpServerId property value. The tillieMcpServerId property
     * @param value Value to set for the tillieMcpServerId property.
     */
    public void setTillieMcpServerId(@jakarta.annotation.Nullable final String value) {
        this.tillieMcpServerId = value;
    }
    /**
     * Sets the translationData property value. The translationData property
     * @param value Value to set for the translationData property.
     */
    public void setTranslationData(@jakarta.annotation.Nullable final Object value) {
        this.translationData = value;
    }
    /**
     * Sets the translationKey property value. The translationKey property
     * @param value Value to set for the translationKey property.
     */
    public void setTranslationKey(@jakarta.annotation.Nullable final String value) {
        this.translationKey = value;
    }
    /**
     * Sets the triggeredBy property value. Only in the response when the request has `include=triggeredBy`.
     * @param value Value to set for the triggeredBy property.
     */
    public void setTriggeredBy(@jakarta.annotation.Nullable final EventLogWithRelationsTriggeredBy value) {
        this.triggeredBy = value;
    }
    /**
     * Sets the triggeredById property value. The triggeredById property
     * @param value Value to set for the triggeredById property.
     */
    public void setTriggeredById(@jakarta.annotation.Nullable final String value) {
        this.triggeredById = value;
    }
    /**
     * Sets the type property value. The type property
     * @param value Value to set for the type property.
     */
    public void setType(@jakarta.annotation.Nullable final EventLogWithRelationsType value) {
        this.type = value;
    }
    /**
     * Sets the updatedAt property value. The updatedAt property
     * @param value Value to set for the updatedAt property.
     */
    public void setUpdatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.updatedAt = value;
    }
    /**
     * Sets the user property value. Only in the response when the request has `include=user`.
     * @param value Value to set for the user property.
     */
    public void setUser(@jakarta.annotation.Nullable final EventLogWithRelationsUser value) {
        this.user = value;
    }
    /**
     * Sets the userAgent property value. The userAgent property
     * @param value Value to set for the userAgent property.
     */
    public void setUserAgent(@jakarta.annotation.Nullable final String value) {
        this.userAgent = value;
    }
    /**
     * Sets the userId property value. The userId property
     * @param value Value to set for the userId property.
     */
    public void setUserId(@jakarta.annotation.Nullable final String value) {
        this.userId = value;
    }
    /**
     * Sets the webhook property value. Only in the response when the request has `include=webhook`.
     * @param value Value to set for the webhook property.
     */
    public void setWebhook(@jakarta.annotation.Nullable final EventLogWithRelationsWebhook value) {
        this.webhook = value;
    }
    /**
     * Sets the webhookId property value. The webhookId property
     * @param value Value to set for the webhookId property.
     */
    public void setWebhookId(@jakarta.annotation.Nullable final String value) {
        this.webhookId = value;
    }
}
