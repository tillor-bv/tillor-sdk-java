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
/**
 * Only in the response when the request has `include=auditLog`.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class EventLogWithRelationsAuditLog implements AdditionalDataHolder, Parsable {
    /**
     * The accessControllerId property
     */
    private String accessControllerId;
    /**
     * The accessMethodId property
     */
    private String accessMethodId;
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
    private EventLogWithRelationsAuditLogActorKind actorKind;
    /**
     * The actorOauthClientId property
     */
    private String actorOauthClientId;
    /**
     * The actorUserId property
     */
    private String actorUserId;
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The after property
     */
    private Object after;
    /**
     * The apiKeyId property
     */
    private String apiKeyId;
    /**
     * The automationId property
     */
    private String automationId;
    /**
     * The before property
     */
    private Object before;
    /**
     * The bookingClosureId property
     */
    private String bookingClosureId;
    /**
     * The bookingExtraId property
     */
    private String bookingExtraId;
    /**
     * The bookingPromoCodeId property
     */
    private String bookingPromoCodeId;
    /**
     * The bookingRateId property
     */
    private String bookingRateId;
    /**
     * The chainHash property
     */
    private java.util.List<Double> chainHash;
    /**
     * The chainSequence property
     */
    private String chainSequence;
    /**
     * The changedKeys property
     */
    private java.util.List<String> changedKeys;
    /**
     * The commentId property
     */
    private String commentId;
    /**
     * The contactId property
     */
    private String contactId;
    /**
     * The contentHash property
     */
    private java.util.List<Double> contentHash;
    /**
     * The controllerGroupId property
     */
    private String controllerGroupId;
    /**
     * The controllerId property
     */
    private String controllerId;
    /**
     * The controllerPaymentPointId property
     */
    private String controllerPaymentPointId;
    /**
     * The controllerTariffPlanId property
     */
    private String controllerTariffPlanId;
    /**
     * The createdAt property
     */
    private OffsetDateTime createdAt;
    /**
     * The customEnumId property
     */
    private String customEnumId;
    /**
     * The customerCommunicationSettingsId property
     */
    private String customerCommunicationSettingsId;
    /**
     * The customerId property
     */
    private String customerId;
    /**
     * The customerInvoicingSettingsId property
     */
    private String customerInvoicingSettingsId;
    /**
     * The customerLedgerOpeningBalanceId property
     */
    private String customerLedgerOpeningBalanceId;
    /**
     * The customFieldDefinitionId property
     */
    private String customFieldDefinitionId;
    /**
     * The documentId property
     */
    private String documentId;
    /**
     * The entityId property
     */
    private String entityId;
    /**
     * The entityType property
     */
    private EventLogWithRelationsAuditLogEntityType entityType;
    /**
     * The id property
     */
    private String id;
    /**
     * The identityDocumentScanId property
     */
    private String identityDocumentScanId;
    /**
     * The inboxTagId property
     */
    private String inboxTagId;
    /**
     * The integrationInstallationId property
     */
    private String integrationInstallationId;
    /**
     * The invoiceId property
     */
    private String invoiceId;
    /**
     * The mandateId property
     */
    private String mandateId;
    /**
     * The metadata property
     */
    private Object metadata;
    /**
     * The meterCabinetId property
     */
    private String meterCabinetId;
    /**
     * The meterId property
     */
    private String meterId;
    /**
     * The meterReadingId property
     */
    private String meterReadingId;
    /**
     * The nativeDeviceId property
     */
    private String nativeDeviceId;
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
     * The paymentGroupId property
     */
    private String paymentGroupId;
    /**
     * The paymentId property
     */
    private String paymentId;
    /**
     * The productId property
     */
    private String productId;
    /**
     * The reservationId property
     */
    private String reservationId;
    /**
     * The signatureRequestId property
     */
    private String signatureRequestId;
    /**
     * The staffGroupId property
     */
    private String staffGroupId;
    /**
     * The taskId property
     */
    private String taskId;
    /**
     * The taskLabelId property
     */
    private String taskLabelId;
    /**
     * The taskViewId property
     */
    private String taskViewId;
    /**
     * The terrainId property
     */
    private String terrainId;
    /**
     * The terrainTypeId property
     */
    private String terrainTypeId;
    /**
     * The thermostatId property
     */
    private String thermostatId;
    /**
     * The tillieInstructionId property
     */
    private String tillieInstructionId;
    /**
     * The tillieKnowledgeSourceId property
     */
    private String tillieKnowledgeSourceId;
    /**
     * The tillieMcpServerId property
     */
    private String tillieMcpServerId;
    /**
     * The triggeredById property
     */
    private String triggeredById;
    /**
     * The updatedAt property
     */
    private OffsetDateTime updatedAt;
    /**
     * The webhookId property
     */
    private String webhookId;
    /**
     * Instantiates a new {@link EventLogWithRelationsAuditLog} and sets the default values.
     */
    public EventLogWithRelationsAuditLog() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link EventLogWithRelationsAuditLog}
     */
    @jakarta.annotation.Nonnull
    public static EventLogWithRelationsAuditLog createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new EventLogWithRelationsAuditLog();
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
     * Gets the accessMethodId property value. The accessMethodId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getAccessMethodId() {
        return this.accessMethodId;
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
     * @return a {@link EventLogWithRelationsAuditLogActorKind}
     */
    @jakarta.annotation.Nullable
    public EventLogWithRelationsAuditLogActorKind getActorKind() {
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
     * Gets the actorUserId property value. The actorUserId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getActorUserId() {
        return this.actorUserId;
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
     * Gets the after property value. The after property
     * @return a {@link Object}: a Map, List, String, Number, Boolean or null
     */
    @jakarta.annotation.Nullable
    public Object getAfter() {
        return this.after;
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
     * Gets the automationId property value. The automationId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getAutomationId() {
        return this.automationId;
    }
    /**
     * Gets the before property value. The before property
     * @return a {@link Object}: a Map, List, String, Number, Boolean or null
     */
    @jakarta.annotation.Nullable
    public Object getBefore() {
        return this.before;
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
     * Gets the bookingExtraId property value. The bookingExtraId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getBookingExtraId() {
        return this.bookingExtraId;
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
     * Gets the bookingRateId property value. The bookingRateId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getBookingRateId() {
        return this.bookingRateId;
    }
    /**
     * Gets the chainHash property value. The chainHash property
     * @return a {@link java.util.List<Double>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<Double> getChainHash() {
        return this.chainHash;
    }
    /**
     * Gets the chainSequence property value. The chainSequence property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getChainSequence() {
        return this.chainSequence;
    }
    /**
     * Gets the changedKeys property value. The changedKeys property
     * @return a {@link java.util.List<String>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<String> getChangedKeys() {
        return this.changedKeys;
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
     * Gets the contactId property value. The contactId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getContactId() {
        return this.contactId;
    }
    /**
     * Gets the contentHash property value. The contentHash property
     * @return a {@link java.util.List<Double>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<Double> getContentHash() {
        return this.contentHash;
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
     * Gets the controllerPaymentPointId property value. The controllerPaymentPointId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getControllerPaymentPointId() {
        return this.controllerPaymentPointId;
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
     * Gets the customEnumId property value. The customEnumId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCustomEnumId() {
        return this.customEnumId;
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
     * Gets the customerInvoicingSettingsId property value. The customerInvoicingSettingsId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCustomerInvoicingSettingsId() {
        return this.customerInvoicingSettingsId;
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
     * Gets the customFieldDefinitionId property value. The customFieldDefinitionId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCustomFieldDefinitionId() {
        return this.customFieldDefinitionId;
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
     * Gets the entityId property value. The entityId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getEntityId() {
        return this.entityId;
    }
    /**
     * Gets the entityType property value. The entityType property
     * @return a {@link EventLogWithRelationsAuditLogEntityType}
     */
    @jakarta.annotation.Nullable
    public EventLogWithRelationsAuditLogEntityType getEntityType() {
        return this.entityType;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(77);
        deserializerMap.put("accessControllerId", (n) -> { this.setAccessControllerId(n.getStringValue()); });
        deserializerMap.put("accessMethodId", (n) -> { this.setAccessMethodId(n.getStringValue()); });
        deserializerMap.put("accessPointId", (n) -> { this.setAccessPointId(n.getStringValue()); });
        deserializerMap.put("actorApiKeyId", (n) -> { this.setActorApiKeyId(n.getStringValue()); });
        deserializerMap.put("actorAutomationId", (n) -> { this.setActorAutomationId(n.getStringValue()); });
        deserializerMap.put("actorAutomationName", (n) -> { this.setActorAutomationName(n.getStringValue()); });
        deserializerMap.put("actorAutomationRunId", (n) -> { this.setActorAutomationRunId(n.getStringValue()); });
        deserializerMap.put("actorImpersonatedById", (n) -> { this.setActorImpersonatedById(n.getStringValue()); });
        deserializerMap.put("actorKind", (n) -> { this.setActorKind(n.getEnumValue(EventLogWithRelationsAuditLogActorKind::forValue)); });
        deserializerMap.put("actorOauthClientId", (n) -> { this.setActorOauthClientId(n.getStringValue()); });
        deserializerMap.put("actorUserId", (n) -> { this.setActorUserId(n.getStringValue()); });
        deserializerMap.put("after", (n) -> { this.setAfter(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        deserializerMap.put("apiKeyId", (n) -> { this.setApiKeyId(n.getStringValue()); });
        deserializerMap.put("automationId", (n) -> { this.setAutomationId(n.getStringValue()); });
        deserializerMap.put("before", (n) -> { this.setBefore(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        deserializerMap.put("bookingClosureId", (n) -> { this.setBookingClosureId(n.getStringValue()); });
        deserializerMap.put("bookingExtraId", (n) -> { this.setBookingExtraId(n.getStringValue()); });
        deserializerMap.put("bookingPromoCodeId", (n) -> { this.setBookingPromoCodeId(n.getStringValue()); });
        deserializerMap.put("bookingRateId", (n) -> { this.setBookingRateId(n.getStringValue()); });
        deserializerMap.put("chainHash", (n) -> { this.setChainHash(n.getCollectionOfPrimitiveValues(Double.class)); });
        deserializerMap.put("chainSequence", (n) -> { this.setChainSequence(n.getStringValue()); });
        deserializerMap.put("changedKeys", (n) -> { this.setChangedKeys(n.getCollectionOfPrimitiveValues(String.class)); });
        deserializerMap.put("commentId", (n) -> { this.setCommentId(n.getStringValue()); });
        deserializerMap.put("contactId", (n) -> { this.setContactId(n.getStringValue()); });
        deserializerMap.put("contentHash", (n) -> { this.setContentHash(n.getCollectionOfPrimitiveValues(Double.class)); });
        deserializerMap.put("controllerGroupId", (n) -> { this.setControllerGroupId(n.getStringValue()); });
        deserializerMap.put("controllerId", (n) -> { this.setControllerId(n.getStringValue()); });
        deserializerMap.put("controllerPaymentPointId", (n) -> { this.setControllerPaymentPointId(n.getStringValue()); });
        deserializerMap.put("controllerTariffPlanId", (n) -> { this.setControllerTariffPlanId(n.getStringValue()); });
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("customEnumId", (n) -> { this.setCustomEnumId(n.getStringValue()); });
        deserializerMap.put("customFieldDefinitionId", (n) -> { this.setCustomFieldDefinitionId(n.getStringValue()); });
        deserializerMap.put("customerCommunicationSettingsId", (n) -> { this.setCustomerCommunicationSettingsId(n.getStringValue()); });
        deserializerMap.put("customerId", (n) -> { this.setCustomerId(n.getStringValue()); });
        deserializerMap.put("customerInvoicingSettingsId", (n) -> { this.setCustomerInvoicingSettingsId(n.getStringValue()); });
        deserializerMap.put("customerLedgerOpeningBalanceId", (n) -> { this.setCustomerLedgerOpeningBalanceId(n.getStringValue()); });
        deserializerMap.put("documentId", (n) -> { this.setDocumentId(n.getStringValue()); });
        deserializerMap.put("entityId", (n) -> { this.setEntityId(n.getStringValue()); });
        deserializerMap.put("entityType", (n) -> { this.setEntityType(n.getEnumValue(EventLogWithRelationsAuditLogEntityType::forValue)); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("identityDocumentScanId", (n) -> { this.setIdentityDocumentScanId(n.getStringValue()); });
        deserializerMap.put("inboxTagId", (n) -> { this.setInboxTagId(n.getStringValue()); });
        deserializerMap.put("integrationInstallationId", (n) -> { this.setIntegrationInstallationId(n.getStringValue()); });
        deserializerMap.put("invoiceId", (n) -> { this.setInvoiceId(n.getStringValue()); });
        deserializerMap.put("mandateId", (n) -> { this.setMandateId(n.getStringValue()); });
        deserializerMap.put("metadata", (n) -> { this.setMetadata(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        deserializerMap.put("meterCabinetId", (n) -> { this.setMeterCabinetId(n.getStringValue()); });
        deserializerMap.put("meterId", (n) -> { this.setMeterId(n.getStringValue()); });
        deserializerMap.put("meterReadingId", (n) -> { this.setMeterReadingId(n.getStringValue()); });
        deserializerMap.put("nativeDeviceId", (n) -> { this.setNativeDeviceId(n.getStringValue()); });
        deserializerMap.put("nfcTagDisplayNameId", (n) -> { this.setNfcTagDisplayNameId(n.getStringValue()); });
        deserializerMap.put("nfcTagId", (n) -> { this.setNfcTagId(n.getStringValue()); });
        deserializerMap.put("oauthClientId", (n) -> { this.setOauthClientId(n.getStringValue()); });
        deserializerMap.put("oauthConsentId", (n) -> { this.setOauthConsentId(n.getStringValue()); });
        deserializerMap.put("occupationId", (n) -> { this.setOccupationId(n.getStringValue()); });
        deserializerMap.put("organizationId", (n) -> { this.setOrganizationId(n.getStringValue()); });
        deserializerMap.put("organizationInvitationId", (n) -> { this.setOrganizationInvitationId(n.getStringValue()); });
        deserializerMap.put("organizationMembershipId", (n) -> { this.setOrganizationMembershipId(n.getStringValue()); });
        deserializerMap.put("organizationSettingsId", (n) -> { this.setOrganizationSettingsId(n.getStringValue()); });
        deserializerMap.put("paymentGroupId", (n) -> { this.setPaymentGroupId(n.getStringValue()); });
        deserializerMap.put("paymentId", (n) -> { this.setPaymentId(n.getStringValue()); });
        deserializerMap.put("productId", (n) -> { this.setProductId(n.getStringValue()); });
        deserializerMap.put("reservationId", (n) -> { this.setReservationId(n.getStringValue()); });
        deserializerMap.put("signatureRequestId", (n) -> { this.setSignatureRequestId(n.getStringValue()); });
        deserializerMap.put("staffGroupId", (n) -> { this.setStaffGroupId(n.getStringValue()); });
        deserializerMap.put("taskId", (n) -> { this.setTaskId(n.getStringValue()); });
        deserializerMap.put("taskLabelId", (n) -> { this.setTaskLabelId(n.getStringValue()); });
        deserializerMap.put("taskViewId", (n) -> { this.setTaskViewId(n.getStringValue()); });
        deserializerMap.put("terrainId", (n) -> { this.setTerrainId(n.getStringValue()); });
        deserializerMap.put("terrainTypeId", (n) -> { this.setTerrainTypeId(n.getStringValue()); });
        deserializerMap.put("thermostatId", (n) -> { this.setThermostatId(n.getStringValue()); });
        deserializerMap.put("tillieInstructionId", (n) -> { this.setTillieInstructionId(n.getStringValue()); });
        deserializerMap.put("tillieKnowledgeSourceId", (n) -> { this.setTillieKnowledgeSourceId(n.getStringValue()); });
        deserializerMap.put("tillieMcpServerId", (n) -> { this.setTillieMcpServerId(n.getStringValue()); });
        deserializerMap.put("triggeredById", (n) -> { this.setTriggeredById(n.getStringValue()); });
        deserializerMap.put("updatedAt", (n) -> { this.setUpdatedAt(n.getOffsetDateTimeValue()); });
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
     * Gets the identityDocumentScanId property value. The identityDocumentScanId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getIdentityDocumentScanId() {
        return this.identityDocumentScanId;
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
     * Gets the invoiceId property value. The invoiceId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getInvoiceId() {
        return this.invoiceId;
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
     * Gets the productId property value. The productId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getProductId() {
        return this.productId;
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
     * Gets the signatureRequestId property value. The signatureRequestId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getSignatureRequestId() {
        return this.signatureRequestId;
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
     * Gets the taskId property value. The taskId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getTaskId() {
        return this.taskId;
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
     * Gets the taskViewId property value. The taskViewId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getTaskViewId() {
        return this.taskViewId;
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
     * Gets the terrainTypeId property value. The terrainTypeId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getTerrainTypeId() {
        return this.terrainTypeId;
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
     * Gets the tillieInstructionId property value. The tillieInstructionId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getTillieInstructionId() {
        return this.tillieInstructionId;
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
     * Gets the tillieMcpServerId property value. The tillieMcpServerId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getTillieMcpServerId() {
        return this.tillieMcpServerId;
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
     * Gets the updatedAt property value. The updatedAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getUpdatedAt() {
        return this.updatedAt;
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
        writer.writeStringValue("accessControllerId", this.getAccessControllerId());
        writer.writeStringValue("accessMethodId", this.getAccessMethodId());
        writer.writeStringValue("accessPointId", this.getAccessPointId());
        writer.writeStringValue("actorApiKeyId", this.getActorApiKeyId());
        writer.writeStringValue("actorAutomationId", this.getActorAutomationId());
        writer.writeStringValue("actorAutomationName", this.getActorAutomationName());
        writer.writeStringValue("actorAutomationRunId", this.getActorAutomationRunId());
        writer.writeStringValue("actorImpersonatedById", this.getActorImpersonatedById());
        writer.writeEnumValue("actorKind", this.getActorKind());
        writer.writeStringValue("actorOauthClientId", this.getActorOauthClientId());
        writer.writeStringValue("actorUserId", this.getActorUserId());
        writer.writeObjectValue("after", eu.tillor.sdk.internal.Json.toNode(this.getAfter()));
        writer.writeStringValue("apiKeyId", this.getApiKeyId());
        writer.writeStringValue("automationId", this.getAutomationId());
        writer.writeObjectValue("before", eu.tillor.sdk.internal.Json.toNode(this.getBefore()));
        writer.writeStringValue("bookingClosureId", this.getBookingClosureId());
        writer.writeStringValue("bookingExtraId", this.getBookingExtraId());
        writer.writeStringValue("bookingPromoCodeId", this.getBookingPromoCodeId());
        writer.writeStringValue("bookingRateId", this.getBookingRateId());
        writer.writeCollectionOfPrimitiveValues("chainHash", this.getChainHash());
        writer.writeStringValue("chainSequence", this.getChainSequence());
        writer.writeCollectionOfPrimitiveValues("changedKeys", this.getChangedKeys());
        writer.writeStringValue("commentId", this.getCommentId());
        writer.writeStringValue("contactId", this.getContactId());
        writer.writeCollectionOfPrimitiveValues("contentHash", this.getContentHash());
        writer.writeStringValue("controllerGroupId", this.getControllerGroupId());
        writer.writeStringValue("controllerId", this.getControllerId());
        writer.writeStringValue("controllerPaymentPointId", this.getControllerPaymentPointId());
        writer.writeStringValue("controllerTariffPlanId", this.getControllerTariffPlanId());
        writer.writeOffsetDateTimeValue("createdAt", this.getCreatedAt());
        writer.writeStringValue("customEnumId", this.getCustomEnumId());
        writer.writeStringValue("customerCommunicationSettingsId", this.getCustomerCommunicationSettingsId());
        writer.writeStringValue("customerId", this.getCustomerId());
        writer.writeStringValue("customerInvoicingSettingsId", this.getCustomerInvoicingSettingsId());
        writer.writeStringValue("customerLedgerOpeningBalanceId", this.getCustomerLedgerOpeningBalanceId());
        writer.writeStringValue("customFieldDefinitionId", this.getCustomFieldDefinitionId());
        writer.writeStringValue("documentId", this.getDocumentId());
        writer.writeStringValue("entityId", this.getEntityId());
        writer.writeEnumValue("entityType", this.getEntityType());
        writer.writeStringValue("id", this.getId());
        writer.writeStringValue("identityDocumentScanId", this.getIdentityDocumentScanId());
        writer.writeStringValue("inboxTagId", this.getInboxTagId());
        writer.writeStringValue("integrationInstallationId", this.getIntegrationInstallationId());
        writer.writeStringValue("invoiceId", this.getInvoiceId());
        writer.writeStringValue("mandateId", this.getMandateId());
        writer.writeObjectValue("metadata", eu.tillor.sdk.internal.Json.toNode(this.getMetadata()));
        writer.writeStringValue("meterCabinetId", this.getMeterCabinetId());
        writer.writeStringValue("meterId", this.getMeterId());
        writer.writeStringValue("meterReadingId", this.getMeterReadingId());
        writer.writeStringValue("nativeDeviceId", this.getNativeDeviceId());
        writer.writeStringValue("nfcTagDisplayNameId", this.getNfcTagDisplayNameId());
        writer.writeStringValue("nfcTagId", this.getNfcTagId());
        writer.writeStringValue("oauthClientId", this.getOauthClientId());
        writer.writeStringValue("oauthConsentId", this.getOauthConsentId());
        writer.writeStringValue("occupationId", this.getOccupationId());
        writer.writeStringValue("organizationId", this.getOrganizationId());
        writer.writeStringValue("organizationInvitationId", this.getOrganizationInvitationId());
        writer.writeStringValue("organizationMembershipId", this.getOrganizationMembershipId());
        writer.writeStringValue("organizationSettingsId", this.getOrganizationSettingsId());
        writer.writeStringValue("paymentGroupId", this.getPaymentGroupId());
        writer.writeStringValue("paymentId", this.getPaymentId());
        writer.writeStringValue("productId", this.getProductId());
        writer.writeStringValue("reservationId", this.getReservationId());
        writer.writeStringValue("signatureRequestId", this.getSignatureRequestId());
        writer.writeStringValue("staffGroupId", this.getStaffGroupId());
        writer.writeStringValue("taskId", this.getTaskId());
        writer.writeStringValue("taskLabelId", this.getTaskLabelId());
        writer.writeStringValue("taskViewId", this.getTaskViewId());
        writer.writeStringValue("terrainId", this.getTerrainId());
        writer.writeStringValue("terrainTypeId", this.getTerrainTypeId());
        writer.writeStringValue("thermostatId", this.getThermostatId());
        writer.writeStringValue("tillieInstructionId", this.getTillieInstructionId());
        writer.writeStringValue("tillieKnowledgeSourceId", this.getTillieKnowledgeSourceId());
        writer.writeStringValue("tillieMcpServerId", this.getTillieMcpServerId());
        writer.writeStringValue("triggeredById", this.getTriggeredById());
        writer.writeOffsetDateTimeValue("updatedAt", this.getUpdatedAt());
        writer.writeStringValue("webhookId", this.getWebhookId());
        writer.writeAdditionalData(eu.tillor.sdk.internal.Json.nodeValues(this.getAdditionalData()));
    }
    /**
     * Sets the accessControllerId property value. The accessControllerId property
     * @param value Value to set for the accessControllerId property.
     */
    public void setAccessControllerId(@jakarta.annotation.Nullable final String value) {
        this.accessControllerId = value;
    }
    /**
     * Sets the accessMethodId property value. The accessMethodId property
     * @param value Value to set for the accessMethodId property.
     */
    public void setAccessMethodId(@jakarta.annotation.Nullable final String value) {
        this.accessMethodId = value;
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
    public void setActorKind(@jakarta.annotation.Nullable final EventLogWithRelationsAuditLogActorKind value) {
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
     * Sets the actorUserId property value. The actorUserId property
     * @param value Value to set for the actorUserId property.
     */
    public void setActorUserId(@jakarta.annotation.Nullable final String value) {
        this.actorUserId = value;
    }
    /**
     * Sets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @param value Value to set for the AdditionalData property.
     */
    public void setAdditionalData(@jakarta.annotation.Nullable final Map<String, Object> value) {
        this.additionalData = value;
    }
    /**
     * Sets the after property value. The after property
     * @param value Value to set for the after property.
     */
    public void setAfter(@jakarta.annotation.Nullable final Object value) {
        this.after = value;
    }
    /**
     * Sets the apiKeyId property value. The apiKeyId property
     * @param value Value to set for the apiKeyId property.
     */
    public void setApiKeyId(@jakarta.annotation.Nullable final String value) {
        this.apiKeyId = value;
    }
    /**
     * Sets the automationId property value. The automationId property
     * @param value Value to set for the automationId property.
     */
    public void setAutomationId(@jakarta.annotation.Nullable final String value) {
        this.automationId = value;
    }
    /**
     * Sets the before property value. The before property
     * @param value Value to set for the before property.
     */
    public void setBefore(@jakarta.annotation.Nullable final Object value) {
        this.before = value;
    }
    /**
     * Sets the bookingClosureId property value. The bookingClosureId property
     * @param value Value to set for the bookingClosureId property.
     */
    public void setBookingClosureId(@jakarta.annotation.Nullable final String value) {
        this.bookingClosureId = value;
    }
    /**
     * Sets the bookingExtraId property value. The bookingExtraId property
     * @param value Value to set for the bookingExtraId property.
     */
    public void setBookingExtraId(@jakarta.annotation.Nullable final String value) {
        this.bookingExtraId = value;
    }
    /**
     * Sets the bookingPromoCodeId property value. The bookingPromoCodeId property
     * @param value Value to set for the bookingPromoCodeId property.
     */
    public void setBookingPromoCodeId(@jakarta.annotation.Nullable final String value) {
        this.bookingPromoCodeId = value;
    }
    /**
     * Sets the bookingRateId property value. The bookingRateId property
     * @param value Value to set for the bookingRateId property.
     */
    public void setBookingRateId(@jakarta.annotation.Nullable final String value) {
        this.bookingRateId = value;
    }
    /**
     * Sets the chainHash property value. The chainHash property
     * @param value Value to set for the chainHash property.
     */
    public void setChainHash(@jakarta.annotation.Nullable final java.util.List<Double> value) {
        this.chainHash = value;
    }
    /**
     * Sets the chainSequence property value. The chainSequence property
     * @param value Value to set for the chainSequence property.
     */
    public void setChainSequence(@jakarta.annotation.Nullable final String value) {
        this.chainSequence = value;
    }
    /**
     * Sets the changedKeys property value. The changedKeys property
     * @param value Value to set for the changedKeys property.
     */
    public void setChangedKeys(@jakarta.annotation.Nullable final java.util.List<String> value) {
        this.changedKeys = value;
    }
    /**
     * Sets the commentId property value. The commentId property
     * @param value Value to set for the commentId property.
     */
    public void setCommentId(@jakarta.annotation.Nullable final String value) {
        this.commentId = value;
    }
    /**
     * Sets the contactId property value. The contactId property
     * @param value Value to set for the contactId property.
     */
    public void setContactId(@jakarta.annotation.Nullable final String value) {
        this.contactId = value;
    }
    /**
     * Sets the contentHash property value. The contentHash property
     * @param value Value to set for the contentHash property.
     */
    public void setContentHash(@jakarta.annotation.Nullable final java.util.List<Double> value) {
        this.contentHash = value;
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
     * Sets the controllerPaymentPointId property value. The controllerPaymentPointId property
     * @param value Value to set for the controllerPaymentPointId property.
     */
    public void setControllerPaymentPointId(@jakarta.annotation.Nullable final String value) {
        this.controllerPaymentPointId = value;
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
     * Sets the customEnumId property value. The customEnumId property
     * @param value Value to set for the customEnumId property.
     */
    public void setCustomEnumId(@jakarta.annotation.Nullable final String value) {
        this.customEnumId = value;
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
     * Sets the customerInvoicingSettingsId property value. The customerInvoicingSettingsId property
     * @param value Value to set for the customerInvoicingSettingsId property.
     */
    public void setCustomerInvoicingSettingsId(@jakarta.annotation.Nullable final String value) {
        this.customerInvoicingSettingsId = value;
    }
    /**
     * Sets the customerLedgerOpeningBalanceId property value. The customerLedgerOpeningBalanceId property
     * @param value Value to set for the customerLedgerOpeningBalanceId property.
     */
    public void setCustomerLedgerOpeningBalanceId(@jakarta.annotation.Nullable final String value) {
        this.customerLedgerOpeningBalanceId = value;
    }
    /**
     * Sets the customFieldDefinitionId property value. The customFieldDefinitionId property
     * @param value Value to set for the customFieldDefinitionId property.
     */
    public void setCustomFieldDefinitionId(@jakarta.annotation.Nullable final String value) {
        this.customFieldDefinitionId = value;
    }
    /**
     * Sets the documentId property value. The documentId property
     * @param value Value to set for the documentId property.
     */
    public void setDocumentId(@jakarta.annotation.Nullable final String value) {
        this.documentId = value;
    }
    /**
     * Sets the entityId property value. The entityId property
     * @param value Value to set for the entityId property.
     */
    public void setEntityId(@jakarta.annotation.Nullable final String value) {
        this.entityId = value;
    }
    /**
     * Sets the entityType property value. The entityType property
     * @param value Value to set for the entityType property.
     */
    public void setEntityType(@jakarta.annotation.Nullable final EventLogWithRelationsAuditLogEntityType value) {
        this.entityType = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the identityDocumentScanId property value. The identityDocumentScanId property
     * @param value Value to set for the identityDocumentScanId property.
     */
    public void setIdentityDocumentScanId(@jakarta.annotation.Nullable final String value) {
        this.identityDocumentScanId = value;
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
     * Sets the invoiceId property value. The invoiceId property
     * @param value Value to set for the invoiceId property.
     */
    public void setInvoiceId(@jakarta.annotation.Nullable final String value) {
        this.invoiceId = value;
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
     * Sets the productId property value. The productId property
     * @param value Value to set for the productId property.
     */
    public void setProductId(@jakarta.annotation.Nullable final String value) {
        this.productId = value;
    }
    /**
     * Sets the reservationId property value. The reservationId property
     * @param value Value to set for the reservationId property.
     */
    public void setReservationId(@jakarta.annotation.Nullable final String value) {
        this.reservationId = value;
    }
    /**
     * Sets the signatureRequestId property value. The signatureRequestId property
     * @param value Value to set for the signatureRequestId property.
     */
    public void setSignatureRequestId(@jakarta.annotation.Nullable final String value) {
        this.signatureRequestId = value;
    }
    /**
     * Sets the staffGroupId property value. The staffGroupId property
     * @param value Value to set for the staffGroupId property.
     */
    public void setStaffGroupId(@jakarta.annotation.Nullable final String value) {
        this.staffGroupId = value;
    }
    /**
     * Sets the taskId property value. The taskId property
     * @param value Value to set for the taskId property.
     */
    public void setTaskId(@jakarta.annotation.Nullable final String value) {
        this.taskId = value;
    }
    /**
     * Sets the taskLabelId property value. The taskLabelId property
     * @param value Value to set for the taskLabelId property.
     */
    public void setTaskLabelId(@jakarta.annotation.Nullable final String value) {
        this.taskLabelId = value;
    }
    /**
     * Sets the taskViewId property value. The taskViewId property
     * @param value Value to set for the taskViewId property.
     */
    public void setTaskViewId(@jakarta.annotation.Nullable final String value) {
        this.taskViewId = value;
    }
    /**
     * Sets the terrainId property value. The terrainId property
     * @param value Value to set for the terrainId property.
     */
    public void setTerrainId(@jakarta.annotation.Nullable final String value) {
        this.terrainId = value;
    }
    /**
     * Sets the terrainTypeId property value. The terrainTypeId property
     * @param value Value to set for the terrainTypeId property.
     */
    public void setTerrainTypeId(@jakarta.annotation.Nullable final String value) {
        this.terrainTypeId = value;
    }
    /**
     * Sets the thermostatId property value. The thermostatId property
     * @param value Value to set for the thermostatId property.
     */
    public void setThermostatId(@jakarta.annotation.Nullable final String value) {
        this.thermostatId = value;
    }
    /**
     * Sets the tillieInstructionId property value. The tillieInstructionId property
     * @param value Value to set for the tillieInstructionId property.
     */
    public void setTillieInstructionId(@jakarta.annotation.Nullable final String value) {
        this.tillieInstructionId = value;
    }
    /**
     * Sets the tillieKnowledgeSourceId property value. The tillieKnowledgeSourceId property
     * @param value Value to set for the tillieKnowledgeSourceId property.
     */
    public void setTillieKnowledgeSourceId(@jakarta.annotation.Nullable final String value) {
        this.tillieKnowledgeSourceId = value;
    }
    /**
     * Sets the tillieMcpServerId property value. The tillieMcpServerId property
     * @param value Value to set for the tillieMcpServerId property.
     */
    public void setTillieMcpServerId(@jakarta.annotation.Nullable final String value) {
        this.tillieMcpServerId = value;
    }
    /**
     * Sets the triggeredById property value. The triggeredById property
     * @param value Value to set for the triggeredById property.
     */
    public void setTriggeredById(@jakarta.annotation.Nullable final String value) {
        this.triggeredById = value;
    }
    /**
     * Sets the updatedAt property value. The updatedAt property
     * @param value Value to set for the updatedAt property.
     */
    public void setUpdatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.updatedAt = value;
    }
    /**
     * Sets the webhookId property value. The webhookId property
     * @param value Value to set for the webhookId property.
     */
    public void setWebhookId(@jakarta.annotation.Nullable final String value) {
        this.webhookId = value;
    }
}
