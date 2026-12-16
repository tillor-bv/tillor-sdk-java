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
public class PaymentWithRelations implements AdditionalDataHolder, Parsable {
    /**
     * The accountingSoftwareMetadata property
     */
    private Object accountingSoftwareMetadata;
    /**
     * The accountingSoftwareProvider property
     */
    private PaymentWithRelationsAccountingSoftwareProvider accountingSoftwareProvider;
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The amount property
     */
    private Double amount;
    /**
     * The amountRefunded property
     */
    private Double amountRefunded;
    /**
     * The amountRemaining property
     */
    private Double amountRemaining;
    /**
     * Only in the response when the request has `include=auditLogs`.
     */
    private java.util.List<AuditLog> auditLogs;
    /**
     * Only in the response when the request has `include=bankAccountTransaction`.
     */
    private PaymentWithRelationsBankAccountTransaction bankAccountTransaction;
    /**
     * The channel property
     */
    private PaymentWithRelationsChannel channel;
    /**
     * The channelInfo property
     */
    private Object channelInfo;
    /**
     * Only in the response when the request has `include=comments`.
     */
    private java.util.List<Comment> comments;
    /**
     * The createdAt property
     */
    private OffsetDateTime createdAt;
    /**
     * Only in the response when the request has `include=createdBy`.
     */
    private PaymentWithRelationsCreatedBy createdBy;
    /**
     * The createdById property
     */
    private String createdById;
    /**
     * The currency property
     */
    private String currency;
    /**
     * Only in the response when the request has `include=customer`.
     */
    private PaymentWithRelationsCustomer customer;
    /**
     * The customerId property
     */
    private String customerId;
    /**
     * The delayUntil property
     */
    private OffsetDateTime delayUntil;
    /**
     * The description property
     */
    private String description;
    /**
     * The errorMessage property
     */
    private String errorMessage;
    /**
     * The errorMessageTranslationKey property
     */
    private String errorMessageTranslationKey;
    /**
     * Only in the response when the request has `include=eventLogs`.
     */
    private java.util.List<EventLog> eventLogs;
    /**
     * The expiresAt property
     */
    private OffsetDateTime expiresAt;
    /**
     * The id property
     */
    private String id;
    /**
     * Only in the response when the request has `include=invoice`.
     */
    private PaymentWithRelationsInvoice invoice;
    /**
     * The invoiceId property
     */
    private String invoiceId;
    /**
     * Only in the response when the request has `include=mandate`.
     */
    private PaymentWithRelationsMandate mandate;
    /**
     * The mandateId property
     */
    private String mandateId;
    /**
     * The method property
     */
    private PaymentWithRelationsMethod method;
    /**
     * Only in the response when the request has `include=notificationDeliveries`.
     */
    private java.util.List<NotificationDelivery> notificationDeliveries;
    /**
     * The paidAt property
     */
    private OffsetDateTime paidAt;
    /**
     * Only in the response when the request has `include=paymentGroup`.
     */
    private PaymentWithRelationsPaymentGroup paymentGroup;
    /**
     * The paymentGroupId property
     */
    private String paymentGroupId;
    /**
     * Only in the response when the request has `include=paymentReport`.
     */
    private PaymentWithRelationsPaymentReport paymentReport;
    /**
     * The paymentReportId property
     */
    private String paymentReportId;
    /**
     * The provider property
     */
    private PaymentWithRelationsProvider provider;
    /**
     * The reference property
     */
    private String reference;
    /**
     * Only in the response when the request has `include=setupMandate`.
     */
    private PaymentWithRelationsSetupMandate setupMandate;
    /**
     * The status property
     */
    private PaymentWithRelationsStatus status;
    /**
     * Only in the response when the request has `include=statusChanges`.
     */
    private java.util.List<PaymentStatusChange> statusChanges;
    /**
     * The updatedAt property
     */
    private OffsetDateTime updatedAt;
    /**
     * Instantiates a new {@link PaymentWithRelations} and sets the default values.
     */
    public PaymentWithRelations() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link PaymentWithRelations}
     */
    @jakarta.annotation.Nonnull
    public static PaymentWithRelations createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new PaymentWithRelations();
    }
    /**
     * Gets the accountingSoftwareMetadata property value. The accountingSoftwareMetadata property
     * @return a {@link Object}: a Map, List, String, Number, Boolean or null
     */
    @jakarta.annotation.Nullable
    public Object getAccountingSoftwareMetadata() {
        return this.accountingSoftwareMetadata;
    }
    /**
     * Gets the accountingSoftwareProvider property value. The accountingSoftwareProvider property
     * @return a {@link PaymentWithRelationsAccountingSoftwareProvider}
     */
    @jakarta.annotation.Nullable
    public PaymentWithRelationsAccountingSoftwareProvider getAccountingSoftwareProvider() {
        return this.accountingSoftwareProvider;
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
     * Gets the amount property value. The amount property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getAmount() {
        return this.amount;
    }
    /**
     * Gets the amountRefunded property value. The amountRefunded property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getAmountRefunded() {
        return this.amountRefunded;
    }
    /**
     * Gets the amountRemaining property value. The amountRemaining property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getAmountRemaining() {
        return this.amountRemaining;
    }
    /**
     * Gets the auditLogs property value. Only in the response when the request has `include=auditLogs`.
     * @return a {@link java.util.List<AuditLog>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<AuditLog> getAuditLogs() {
        return this.auditLogs;
    }
    /**
     * Gets the bankAccountTransaction property value. Only in the response when the request has `include=bankAccountTransaction`.
     * @return a {@link PaymentWithRelationsBankAccountTransaction}
     */
    @jakarta.annotation.Nullable
    public PaymentWithRelationsBankAccountTransaction getBankAccountTransaction() {
        return this.bankAccountTransaction;
    }
    /**
     * Gets the channel property value. The channel property
     * @return a {@link PaymentWithRelationsChannel}
     */
    @jakarta.annotation.Nullable
    public PaymentWithRelationsChannel getChannel() {
        return this.channel;
    }
    /**
     * Gets the channelInfo property value. The channelInfo property
     * @return a {@link Object}: a Map, List, String, Number, Boolean or null
     */
    @jakarta.annotation.Nullable
    public Object getChannelInfo() {
        return this.channelInfo;
    }
    /**
     * Gets the comments property value. Only in the response when the request has `include=comments`.
     * @return a {@link java.util.List<Comment>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<Comment> getComments() {
        return this.comments;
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
     * Gets the createdBy property value. Only in the response when the request has `include=createdBy`.
     * @return a {@link PaymentWithRelationsCreatedBy}
     */
    @jakarta.annotation.Nullable
    public PaymentWithRelationsCreatedBy getCreatedBy() {
        return this.createdBy;
    }
    /**
     * Gets the createdById property value. The createdById property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCreatedById() {
        return this.createdById;
    }
    /**
     * Gets the currency property value. The currency property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCurrency() {
        return this.currency;
    }
    /**
     * Gets the customer property value. Only in the response when the request has `include=customer`.
     * @return a {@link PaymentWithRelationsCustomer}
     */
    @jakarta.annotation.Nullable
    public PaymentWithRelationsCustomer getCustomer() {
        return this.customer;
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
     * Gets the delayUntil property value. The delayUntil property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getDelayUntil() {
        return this.delayUntil;
    }
    /**
     * Gets the description property value. The description property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getDescription() {
        return this.description;
    }
    /**
     * Gets the errorMessage property value. The errorMessage property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getErrorMessage() {
        return this.errorMessage;
    }
    /**
     * Gets the errorMessageTranslationKey property value. The errorMessageTranslationKey property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getErrorMessageTranslationKey() {
        return this.errorMessageTranslationKey;
    }
    /**
     * Gets the eventLogs property value. Only in the response when the request has `include=eventLogs`.
     * @return a {@link java.util.List<EventLog>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<EventLog> getEventLogs() {
        return this.eventLogs;
    }
    /**
     * Gets the expiresAt property value. The expiresAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getExpiresAt() {
        return this.expiresAt;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(40);
        deserializerMap.put("accountingSoftwareMetadata", (n) -> { this.setAccountingSoftwareMetadata(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        deserializerMap.put("accountingSoftwareProvider", (n) -> { this.setAccountingSoftwareProvider(n.getEnumValue(PaymentWithRelationsAccountingSoftwareProvider::forValue)); });
        deserializerMap.put("amount", (n) -> { this.setAmount(n.getDoubleValue()); });
        deserializerMap.put("amountRefunded", (n) -> { this.setAmountRefunded(n.getDoubleValue()); });
        deserializerMap.put("amountRemaining", (n) -> { this.setAmountRemaining(n.getDoubleValue()); });
        deserializerMap.put("auditLogs", (n) -> { this.setAuditLogs(n.getCollectionOfObjectValues(AuditLog::createFromDiscriminatorValue)); });
        deserializerMap.put("bankAccountTransaction", (n) -> { this.setBankAccountTransaction(n.getObjectValue(PaymentWithRelationsBankAccountTransaction::createFromDiscriminatorValue)); });
        deserializerMap.put("channel", (n) -> { this.setChannel(n.getEnumValue(PaymentWithRelationsChannel::forValue)); });
        deserializerMap.put("channelInfo", (n) -> { this.setChannelInfo(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        deserializerMap.put("comments", (n) -> { this.setComments(n.getCollectionOfObjectValues(Comment::createFromDiscriminatorValue)); });
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("createdBy", (n) -> { this.setCreatedBy(n.getObjectValue(PaymentWithRelationsCreatedBy::createFromDiscriminatorValue)); });
        deserializerMap.put("createdById", (n) -> { this.setCreatedById(n.getStringValue()); });
        deserializerMap.put("currency", (n) -> { this.setCurrency(n.getStringValue()); });
        deserializerMap.put("customer", (n) -> { this.setCustomer(n.getObjectValue(PaymentWithRelationsCustomer::createFromDiscriminatorValue)); });
        deserializerMap.put("customerId", (n) -> { this.setCustomerId(n.getStringValue()); });
        deserializerMap.put("delayUntil", (n) -> { this.setDelayUntil(n.getOffsetDateTimeValue()); });
        deserializerMap.put("description", (n) -> { this.setDescription(n.getStringValue()); });
        deserializerMap.put("errorMessage", (n) -> { this.setErrorMessage(n.getStringValue()); });
        deserializerMap.put("errorMessageTranslationKey", (n) -> { this.setErrorMessageTranslationKey(n.getStringValue()); });
        deserializerMap.put("eventLogs", (n) -> { this.setEventLogs(n.getCollectionOfObjectValues(EventLog::createFromDiscriminatorValue)); });
        deserializerMap.put("expiresAt", (n) -> { this.setExpiresAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("invoice", (n) -> { this.setInvoice(n.getObjectValue(PaymentWithRelationsInvoice::createFromDiscriminatorValue)); });
        deserializerMap.put("invoiceId", (n) -> { this.setInvoiceId(n.getStringValue()); });
        deserializerMap.put("mandate", (n) -> { this.setMandate(n.getObjectValue(PaymentWithRelationsMandate::createFromDiscriminatorValue)); });
        deserializerMap.put("mandateId", (n) -> { this.setMandateId(n.getStringValue()); });
        deserializerMap.put("method", (n) -> { this.setMethod(n.getEnumValue(PaymentWithRelationsMethod::forValue)); });
        deserializerMap.put("notificationDeliveries", (n) -> { this.setNotificationDeliveries(n.getCollectionOfObjectValues(NotificationDelivery::createFromDiscriminatorValue)); });
        deserializerMap.put("paidAt", (n) -> { this.setPaidAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("paymentGroup", (n) -> { this.setPaymentGroup(n.getObjectValue(PaymentWithRelationsPaymentGroup::createFromDiscriminatorValue)); });
        deserializerMap.put("paymentGroupId", (n) -> { this.setPaymentGroupId(n.getStringValue()); });
        deserializerMap.put("paymentReport", (n) -> { this.setPaymentReport(n.getObjectValue(PaymentWithRelationsPaymentReport::createFromDiscriminatorValue)); });
        deserializerMap.put("paymentReportId", (n) -> { this.setPaymentReportId(n.getStringValue()); });
        deserializerMap.put("provider", (n) -> { this.setProvider(n.getEnumValue(PaymentWithRelationsProvider::forValue)); });
        deserializerMap.put("reference", (n) -> { this.setReference(n.getStringValue()); });
        deserializerMap.put("setupMandate", (n) -> { this.setSetupMandate(n.getObjectValue(PaymentWithRelationsSetupMandate::createFromDiscriminatorValue)); });
        deserializerMap.put("status", (n) -> { this.setStatus(n.getEnumValue(PaymentWithRelationsStatus::forValue)); });
        deserializerMap.put("statusChanges", (n) -> { this.setStatusChanges(n.getCollectionOfObjectValues(PaymentStatusChange::createFromDiscriminatorValue)); });
        deserializerMap.put("updatedAt", (n) -> { this.setUpdatedAt(n.getOffsetDateTimeValue()); });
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
     * Gets the invoice property value. Only in the response when the request has `include=invoice`.
     * @return a {@link PaymentWithRelationsInvoice}
     */
    @jakarta.annotation.Nullable
    public PaymentWithRelationsInvoice getInvoice() {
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
     * Gets the mandate property value. Only in the response when the request has `include=mandate`.
     * @return a {@link PaymentWithRelationsMandate}
     */
    @jakarta.annotation.Nullable
    public PaymentWithRelationsMandate getMandate() {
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
     * Gets the method property value. The method property
     * @return a {@link PaymentWithRelationsMethod}
     */
    @jakarta.annotation.Nullable
    public PaymentWithRelationsMethod getMethod() {
        return this.method;
    }
    /**
     * Gets the notificationDeliveries property value. Only in the response when the request has `include=notificationDeliveries`.
     * @return a {@link java.util.List<NotificationDelivery>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<NotificationDelivery> getNotificationDeliveries() {
        return this.notificationDeliveries;
    }
    /**
     * Gets the paidAt property value. The paidAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getPaidAt() {
        return this.paidAt;
    }
    /**
     * Gets the paymentGroup property value. Only in the response when the request has `include=paymentGroup`.
     * @return a {@link PaymentWithRelationsPaymentGroup}
     */
    @jakarta.annotation.Nullable
    public PaymentWithRelationsPaymentGroup getPaymentGroup() {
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
     * Gets the paymentReport property value. Only in the response when the request has `include=paymentReport`.
     * @return a {@link PaymentWithRelationsPaymentReport}
     */
    @jakarta.annotation.Nullable
    public PaymentWithRelationsPaymentReport getPaymentReport() {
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
     * Gets the provider property value. The provider property
     * @return a {@link PaymentWithRelationsProvider}
     */
    @jakarta.annotation.Nullable
    public PaymentWithRelationsProvider getProvider() {
        return this.provider;
    }
    /**
     * Gets the reference property value. The reference property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getReference() {
        return this.reference;
    }
    /**
     * Gets the setupMandate property value. Only in the response when the request has `include=setupMandate`.
     * @return a {@link PaymentWithRelationsSetupMandate}
     */
    @jakarta.annotation.Nullable
    public PaymentWithRelationsSetupMandate getSetupMandate() {
        return this.setupMandate;
    }
    /**
     * Gets the status property value. The status property
     * @return a {@link PaymentWithRelationsStatus}
     */
    @jakarta.annotation.Nullable
    public PaymentWithRelationsStatus getStatus() {
        return this.status;
    }
    /**
     * Gets the statusChanges property value. Only in the response when the request has `include=statusChanges`.
     * @return a {@link java.util.List<PaymentStatusChange>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<PaymentStatusChange> getStatusChanges() {
        return this.statusChanges;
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
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("accountingSoftwareMetadata", eu.tillor.sdk.internal.Json.toNode(this.getAccountingSoftwareMetadata()));
        writer.writeEnumValue("accountingSoftwareProvider", this.getAccountingSoftwareProvider());
        writer.writeDoubleValue("amount", this.getAmount());
        writer.writeDoubleValue("amountRefunded", this.getAmountRefunded());
        writer.writeDoubleValue("amountRemaining", this.getAmountRemaining());
        writer.writeCollectionOfObjectValues("auditLogs", this.getAuditLogs());
        writer.writeObjectValue("bankAccountTransaction", this.getBankAccountTransaction());
        writer.writeEnumValue("channel", this.getChannel());
        writer.writeObjectValue("channelInfo", eu.tillor.sdk.internal.Json.toNode(this.getChannelInfo()));
        writer.writeCollectionOfObjectValues("comments", this.getComments());
        writer.writeOffsetDateTimeValue("createdAt", this.getCreatedAt());
        writer.writeObjectValue("createdBy", this.getCreatedBy());
        writer.writeStringValue("createdById", this.getCreatedById());
        writer.writeStringValue("currency", this.getCurrency());
        writer.writeObjectValue("customer", this.getCustomer());
        writer.writeStringValue("customerId", this.getCustomerId());
        writer.writeOffsetDateTimeValue("delayUntil", this.getDelayUntil());
        writer.writeStringValue("description", this.getDescription());
        writer.writeStringValue("errorMessage", this.getErrorMessage());
        writer.writeStringValue("errorMessageTranslationKey", this.getErrorMessageTranslationKey());
        writer.writeCollectionOfObjectValues("eventLogs", this.getEventLogs());
        writer.writeOffsetDateTimeValue("expiresAt", this.getExpiresAt());
        writer.writeStringValue("id", this.getId());
        writer.writeObjectValue("invoice", this.getInvoice());
        writer.writeStringValue("invoiceId", this.getInvoiceId());
        writer.writeObjectValue("mandate", this.getMandate());
        writer.writeStringValue("mandateId", this.getMandateId());
        writer.writeEnumValue("method", this.getMethod());
        writer.writeCollectionOfObjectValues("notificationDeliveries", this.getNotificationDeliveries());
        writer.writeOffsetDateTimeValue("paidAt", this.getPaidAt());
        writer.writeObjectValue("paymentGroup", this.getPaymentGroup());
        writer.writeStringValue("paymentGroupId", this.getPaymentGroupId());
        writer.writeObjectValue("paymentReport", this.getPaymentReport());
        writer.writeStringValue("paymentReportId", this.getPaymentReportId());
        writer.writeEnumValue("provider", this.getProvider());
        writer.writeStringValue("reference", this.getReference());
        writer.writeObjectValue("setupMandate", this.getSetupMandate());
        writer.writeEnumValue("status", this.getStatus());
        writer.writeCollectionOfObjectValues("statusChanges", this.getStatusChanges());
        writer.writeOffsetDateTimeValue("updatedAt", this.getUpdatedAt());
        writer.writeAdditionalData(eu.tillor.sdk.internal.Json.nodeValues(this.getAdditionalData()));
    }
    /**
     * Sets the accountingSoftwareMetadata property value. The accountingSoftwareMetadata property
     * @param value Value to set for the accountingSoftwareMetadata property.
     */
    public void setAccountingSoftwareMetadata(@jakarta.annotation.Nullable final Object value) {
        this.accountingSoftwareMetadata = value;
    }
    /**
     * Sets the accountingSoftwareProvider property value. The accountingSoftwareProvider property
     * @param value Value to set for the accountingSoftwareProvider property.
     */
    public void setAccountingSoftwareProvider(@jakarta.annotation.Nullable final PaymentWithRelationsAccountingSoftwareProvider value) {
        this.accountingSoftwareProvider = value;
    }
    /**
     * Sets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @param value Value to set for the AdditionalData property.
     */
    public void setAdditionalData(@jakarta.annotation.Nullable final Map<String, Object> value) {
        this.additionalData = value;
    }
    /**
     * Sets the amount property value. The amount property
     * @param value Value to set for the amount property.
     */
    public void setAmount(@jakarta.annotation.Nullable final Double value) {
        this.amount = value;
    }
    /**
     * Sets the amountRefunded property value. The amountRefunded property
     * @param value Value to set for the amountRefunded property.
     */
    public void setAmountRefunded(@jakarta.annotation.Nullable final Double value) {
        this.amountRefunded = value;
    }
    /**
     * Sets the amountRemaining property value. The amountRemaining property
     * @param value Value to set for the amountRemaining property.
     */
    public void setAmountRemaining(@jakarta.annotation.Nullable final Double value) {
        this.amountRemaining = value;
    }
    /**
     * Sets the auditLogs property value. Only in the response when the request has `include=auditLogs`.
     * @param value Value to set for the auditLogs property.
     */
    public void setAuditLogs(@jakarta.annotation.Nullable final java.util.List<AuditLog> value) {
        this.auditLogs = value;
    }
    /**
     * Sets the bankAccountTransaction property value. Only in the response when the request has `include=bankAccountTransaction`.
     * @param value Value to set for the bankAccountTransaction property.
     */
    public void setBankAccountTransaction(@jakarta.annotation.Nullable final PaymentWithRelationsBankAccountTransaction value) {
        this.bankAccountTransaction = value;
    }
    /**
     * Sets the channel property value. The channel property
     * @param value Value to set for the channel property.
     */
    public void setChannel(@jakarta.annotation.Nullable final PaymentWithRelationsChannel value) {
        this.channel = value;
    }
    /**
     * Sets the channelInfo property value. The channelInfo property
     * @param value Value to set for the channelInfo property.
     */
    public void setChannelInfo(@jakarta.annotation.Nullable final Object value) {
        this.channelInfo = value;
    }
    /**
     * Sets the comments property value. Only in the response when the request has `include=comments`.
     * @param value Value to set for the comments property.
     */
    public void setComments(@jakarta.annotation.Nullable final java.util.List<Comment> value) {
        this.comments = value;
    }
    /**
     * Sets the createdAt property value. The createdAt property
     * @param value Value to set for the createdAt property.
     */
    public void setCreatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.createdAt = value;
    }
    /**
     * Sets the createdBy property value. Only in the response when the request has `include=createdBy`.
     * @param value Value to set for the createdBy property.
     */
    public void setCreatedBy(@jakarta.annotation.Nullable final PaymentWithRelationsCreatedBy value) {
        this.createdBy = value;
    }
    /**
     * Sets the createdById property value. The createdById property
     * @param value Value to set for the createdById property.
     */
    public void setCreatedById(@jakarta.annotation.Nullable final String value) {
        this.createdById = value;
    }
    /**
     * Sets the currency property value. The currency property
     * @param value Value to set for the currency property.
     */
    public void setCurrency(@jakarta.annotation.Nullable final String value) {
        this.currency = value;
    }
    /**
     * Sets the customer property value. Only in the response when the request has `include=customer`.
     * @param value Value to set for the customer property.
     */
    public void setCustomer(@jakarta.annotation.Nullable final PaymentWithRelationsCustomer value) {
        this.customer = value;
    }
    /**
     * Sets the customerId property value. The customerId property
     * @param value Value to set for the customerId property.
     */
    public void setCustomerId(@jakarta.annotation.Nullable final String value) {
        this.customerId = value;
    }
    /**
     * Sets the delayUntil property value. The delayUntil property
     * @param value Value to set for the delayUntil property.
     */
    public void setDelayUntil(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.delayUntil = value;
    }
    /**
     * Sets the description property value. The description property
     * @param value Value to set for the description property.
     */
    public void setDescription(@jakarta.annotation.Nullable final String value) {
        this.description = value;
    }
    /**
     * Sets the errorMessage property value. The errorMessage property
     * @param value Value to set for the errorMessage property.
     */
    public void setErrorMessage(@jakarta.annotation.Nullable final String value) {
        this.errorMessage = value;
    }
    /**
     * Sets the errorMessageTranslationKey property value. The errorMessageTranslationKey property
     * @param value Value to set for the errorMessageTranslationKey property.
     */
    public void setErrorMessageTranslationKey(@jakarta.annotation.Nullable final String value) {
        this.errorMessageTranslationKey = value;
    }
    /**
     * Sets the eventLogs property value. Only in the response when the request has `include=eventLogs`.
     * @param value Value to set for the eventLogs property.
     */
    public void setEventLogs(@jakarta.annotation.Nullable final java.util.List<EventLog> value) {
        this.eventLogs = value;
    }
    /**
     * Sets the expiresAt property value. The expiresAt property
     * @param value Value to set for the expiresAt property.
     */
    public void setExpiresAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.expiresAt = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the invoice property value. Only in the response when the request has `include=invoice`.
     * @param value Value to set for the invoice property.
     */
    public void setInvoice(@jakarta.annotation.Nullable final PaymentWithRelationsInvoice value) {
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
     * Sets the mandate property value. Only in the response when the request has `include=mandate`.
     * @param value Value to set for the mandate property.
     */
    public void setMandate(@jakarta.annotation.Nullable final PaymentWithRelationsMandate value) {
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
     * Sets the method property value. The method property
     * @param value Value to set for the method property.
     */
    public void setMethod(@jakarta.annotation.Nullable final PaymentWithRelationsMethod value) {
        this.method = value;
    }
    /**
     * Sets the notificationDeliveries property value. Only in the response when the request has `include=notificationDeliveries`.
     * @param value Value to set for the notificationDeliveries property.
     */
    public void setNotificationDeliveries(@jakarta.annotation.Nullable final java.util.List<NotificationDelivery> value) {
        this.notificationDeliveries = value;
    }
    /**
     * Sets the paidAt property value. The paidAt property
     * @param value Value to set for the paidAt property.
     */
    public void setPaidAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.paidAt = value;
    }
    /**
     * Sets the paymentGroup property value. Only in the response when the request has `include=paymentGroup`.
     * @param value Value to set for the paymentGroup property.
     */
    public void setPaymentGroup(@jakarta.annotation.Nullable final PaymentWithRelationsPaymentGroup value) {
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
     * Sets the paymentReport property value. Only in the response when the request has `include=paymentReport`.
     * @param value Value to set for the paymentReport property.
     */
    public void setPaymentReport(@jakarta.annotation.Nullable final PaymentWithRelationsPaymentReport value) {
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
     * Sets the provider property value. The provider property
     * @param value Value to set for the provider property.
     */
    public void setProvider(@jakarta.annotation.Nullable final PaymentWithRelationsProvider value) {
        this.provider = value;
    }
    /**
     * Sets the reference property value. The reference property
     * @param value Value to set for the reference property.
     */
    public void setReference(@jakarta.annotation.Nullable final String value) {
        this.reference = value;
    }
    /**
     * Sets the setupMandate property value. Only in the response when the request has `include=setupMandate`.
     * @param value Value to set for the setupMandate property.
     */
    public void setSetupMandate(@jakarta.annotation.Nullable final PaymentWithRelationsSetupMandate value) {
        this.setupMandate = value;
    }
    /**
     * Sets the status property value. The status property
     * @param value Value to set for the status property.
     */
    public void setStatus(@jakarta.annotation.Nullable final PaymentWithRelationsStatus value) {
        this.status = value;
    }
    /**
     * Sets the statusChanges property value. Only in the response when the request has `include=statusChanges`.
     * @param value Value to set for the statusChanges property.
     */
    public void setStatusChanges(@jakarta.annotation.Nullable final java.util.List<PaymentStatusChange> value) {
        this.statusChanges = value;
    }
    /**
     * Sets the updatedAt property value. The updatedAt property
     * @param value Value to set for the updatedAt property.
     */
    public void setUpdatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.updatedAt = value;
    }
}
