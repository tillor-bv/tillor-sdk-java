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
public class NotificationDeliveryWithRelationsForCreateExternalNotification implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The createdAt property
     */
    private OffsetDateTime createdAt;
    /**
     * The createdByApiKeyId property
     */
    private String createdByApiKeyId;
    /**
     * The createdByApiKeyName property
     */
    private String createdByApiKeyName;
    /**
     * The customer property
     */
    private NotificationDeliveryWithRelationsForCreateExternalNotificationCustomer customer;
    /**
     * The customerId property
     */
    private String customerId;
    /**
     * The emailDeliveries property
     */
    private java.util.List<EmailNotificationDelivery> emailDeliveries;
    /**
     * The externalReference property
     */
    private String externalReference;
    /**
     * The externalSource property
     */
    private String externalSource;
    /**
     * The id property
     */
    private String id;
    /**
     * The invoice property
     */
    private NotificationDeliveryWithRelationsForCreateExternalNotificationInvoice invoice;
    /**
     * The invoiceId property
     */
    private String invoiceId;
    /**
     * The metadata property
     */
    private Object metadata;
    /**
     * The notificationName property
     */
    private String notificationName;
    /**
     * The notificationType property
     */
    private NotificationDeliveryWithRelationsForCreateExternalNotificationNotificationType notificationType;
    /**
     * The payment property
     */
    private NotificationDeliveryWithRelationsForCreateExternalNotificationPayment payment;
    /**
     * The paymentId property
     */
    private String paymentId;
    /**
     * The pushDeliveries property
     */
    private java.util.List<PushNotificationDelivery> pushDeliveries;
    /**
     * The recipientReadAt property
     */
    private OffsetDateTime recipientReadAt;
    /**
     * The recipientUserId property
     */
    private String recipientUserId;
    /**
     * The smsDeliveries property
     */
    private java.util.List<SmsNotificationDelivery> smsDeliveries;
    /**
     * The source property
     */
    private NotificationDeliveryWithRelationsForCreateExternalNotificationSource source;
    /**
     * The triggeredByUser property
     */
    private NotificationDeliveryWithRelationsForCreateExternalNotificationTriggeredByUser triggeredByUser;
    /**
     * The triggeredByUserId property
     */
    private String triggeredByUserId;
    /**
     * The updatedAt property
     */
    private OffsetDateTime updatedAt;
    /**
     * The voiceDeliveries property
     */
    private java.util.List<VoiceNotificationDelivery> voiceDeliveries;
    /**
     * The whatsappDeliveries property
     */
    private java.util.List<WhatsAppNotificationDelivery> whatsappDeliveries;
    /**
     * Instantiates a new {@link NotificationDeliveryWithRelationsForCreateExternalNotification} and sets the default values.
     */
    public NotificationDeliveryWithRelationsForCreateExternalNotification() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link NotificationDeliveryWithRelationsForCreateExternalNotification}
     */
    @jakarta.annotation.Nonnull
    public static NotificationDeliveryWithRelationsForCreateExternalNotification createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new NotificationDeliveryWithRelationsForCreateExternalNotification();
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
     * Gets the createdAt property value. The createdAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getCreatedAt() {
        return this.createdAt;
    }
    /**
     * Gets the createdByApiKeyId property value. The createdByApiKeyId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCreatedByApiKeyId() {
        return this.createdByApiKeyId;
    }
    /**
     * Gets the createdByApiKeyName property value. The createdByApiKeyName property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCreatedByApiKeyName() {
        return this.createdByApiKeyName;
    }
    /**
     * Gets the customer property value. The customer property
     * @return a {@link NotificationDeliveryWithRelationsForCreateExternalNotificationCustomer}
     */
    @jakarta.annotation.Nullable
    public NotificationDeliveryWithRelationsForCreateExternalNotificationCustomer getCustomer() {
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
     * Gets the emailDeliveries property value. The emailDeliveries property
     * @return a {@link java.util.List<EmailNotificationDelivery>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<EmailNotificationDelivery> getEmailDeliveries() {
        return this.emailDeliveries;
    }
    /**
     * Gets the externalReference property value. The externalReference property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getExternalReference() {
        return this.externalReference;
    }
    /**
     * Gets the externalSource property value. The externalSource property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getExternalSource() {
        return this.externalSource;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(26);
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("createdByApiKeyId", (n) -> { this.setCreatedByApiKeyId(n.getStringValue()); });
        deserializerMap.put("createdByApiKeyName", (n) -> { this.setCreatedByApiKeyName(n.getStringValue()); });
        deserializerMap.put("customer", (n) -> { this.setCustomer(n.getObjectValue(NotificationDeliveryWithRelationsForCreateExternalNotificationCustomer::createFromDiscriminatorValue)); });
        deserializerMap.put("customerId", (n) -> { this.setCustomerId(n.getStringValue()); });
        deserializerMap.put("emailDeliveries", (n) -> { this.setEmailDeliveries(n.getCollectionOfObjectValues(EmailNotificationDelivery::createFromDiscriminatorValue)); });
        deserializerMap.put("externalReference", (n) -> { this.setExternalReference(n.getStringValue()); });
        deserializerMap.put("externalSource", (n) -> { this.setExternalSource(n.getStringValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("invoice", (n) -> { this.setInvoice(n.getObjectValue(NotificationDeliveryWithRelationsForCreateExternalNotificationInvoice::createFromDiscriminatorValue)); });
        deserializerMap.put("invoiceId", (n) -> { this.setInvoiceId(n.getStringValue()); });
        deserializerMap.put("metadata", (n) -> { this.setMetadata(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        deserializerMap.put("notificationName", (n) -> { this.setNotificationName(n.getStringValue()); });
        deserializerMap.put("notificationType", (n) -> { this.setNotificationType(n.getEnumValue(NotificationDeliveryWithRelationsForCreateExternalNotificationNotificationType::forValue)); });
        deserializerMap.put("payment", (n) -> { this.setPayment(n.getObjectValue(NotificationDeliveryWithRelationsForCreateExternalNotificationPayment::createFromDiscriminatorValue)); });
        deserializerMap.put("paymentId", (n) -> { this.setPaymentId(n.getStringValue()); });
        deserializerMap.put("pushDeliveries", (n) -> { this.setPushDeliveries(n.getCollectionOfObjectValues(PushNotificationDelivery::createFromDiscriminatorValue)); });
        deserializerMap.put("recipientReadAt", (n) -> { this.setRecipientReadAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("recipientUserId", (n) -> { this.setRecipientUserId(n.getStringValue()); });
        deserializerMap.put("smsDeliveries", (n) -> { this.setSmsDeliveries(n.getCollectionOfObjectValues(SmsNotificationDelivery::createFromDiscriminatorValue)); });
        deserializerMap.put("source", (n) -> { this.setSource(n.getEnumValue(NotificationDeliveryWithRelationsForCreateExternalNotificationSource::forValue)); });
        deserializerMap.put("triggeredByUser", (n) -> { this.setTriggeredByUser(n.getObjectValue(NotificationDeliveryWithRelationsForCreateExternalNotificationTriggeredByUser::createFromDiscriminatorValue)); });
        deserializerMap.put("triggeredByUserId", (n) -> { this.setTriggeredByUserId(n.getStringValue()); });
        deserializerMap.put("updatedAt", (n) -> { this.setUpdatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("voiceDeliveries", (n) -> { this.setVoiceDeliveries(n.getCollectionOfObjectValues(VoiceNotificationDelivery::createFromDiscriminatorValue)); });
        deserializerMap.put("whatsappDeliveries", (n) -> { this.setWhatsappDeliveries(n.getCollectionOfObjectValues(WhatsAppNotificationDelivery::createFromDiscriminatorValue)); });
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
     * Gets the invoice property value. The invoice property
     * @return a {@link NotificationDeliveryWithRelationsForCreateExternalNotificationInvoice}
     */
    @jakarta.annotation.Nullable
    public NotificationDeliveryWithRelationsForCreateExternalNotificationInvoice getInvoice() {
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
     * Gets the metadata property value. The metadata property
     * @return a {@link Object}: a Map, List, String, Number, Boolean or null
     */
    @jakarta.annotation.Nullable
    public Object getMetadata() {
        return this.metadata;
    }
    /**
     * Gets the notificationName property value. The notificationName property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getNotificationName() {
        return this.notificationName;
    }
    /**
     * Gets the notificationType property value. The notificationType property
     * @return a {@link NotificationDeliveryWithRelationsForCreateExternalNotificationNotificationType}
     */
    @jakarta.annotation.Nullable
    public NotificationDeliveryWithRelationsForCreateExternalNotificationNotificationType getNotificationType() {
        return this.notificationType;
    }
    /**
     * Gets the payment property value. The payment property
     * @return a {@link NotificationDeliveryWithRelationsForCreateExternalNotificationPayment}
     */
    @jakarta.annotation.Nullable
    public NotificationDeliveryWithRelationsForCreateExternalNotificationPayment getPayment() {
        return this.payment;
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
     * Gets the pushDeliveries property value. The pushDeliveries property
     * @return a {@link java.util.List<PushNotificationDelivery>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<PushNotificationDelivery> getPushDeliveries() {
        return this.pushDeliveries;
    }
    /**
     * Gets the recipientReadAt property value. The recipientReadAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getRecipientReadAt() {
        return this.recipientReadAt;
    }
    /**
     * Gets the recipientUserId property value. The recipientUserId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getRecipientUserId() {
        return this.recipientUserId;
    }
    /**
     * Gets the smsDeliveries property value. The smsDeliveries property
     * @return a {@link java.util.List<SmsNotificationDelivery>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<SmsNotificationDelivery> getSmsDeliveries() {
        return this.smsDeliveries;
    }
    /**
     * Gets the source property value. The source property
     * @return a {@link NotificationDeliveryWithRelationsForCreateExternalNotificationSource}
     */
    @jakarta.annotation.Nullable
    public NotificationDeliveryWithRelationsForCreateExternalNotificationSource getSource() {
        return this.source;
    }
    /**
     * Gets the triggeredByUser property value. The triggeredByUser property
     * @return a {@link NotificationDeliveryWithRelationsForCreateExternalNotificationTriggeredByUser}
     */
    @jakarta.annotation.Nullable
    public NotificationDeliveryWithRelationsForCreateExternalNotificationTriggeredByUser getTriggeredByUser() {
        return this.triggeredByUser;
    }
    /**
     * Gets the triggeredByUserId property value. The triggeredByUserId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getTriggeredByUserId() {
        return this.triggeredByUserId;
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
     * Gets the voiceDeliveries property value. The voiceDeliveries property
     * @return a {@link java.util.List<VoiceNotificationDelivery>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<VoiceNotificationDelivery> getVoiceDeliveries() {
        return this.voiceDeliveries;
    }
    /**
     * Gets the whatsappDeliveries property value. The whatsappDeliveries property
     * @return a {@link java.util.List<WhatsAppNotificationDelivery>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<WhatsAppNotificationDelivery> getWhatsappDeliveries() {
        return this.whatsappDeliveries;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeOffsetDateTimeValue("createdAt", this.getCreatedAt());
        writer.writeStringValue("createdByApiKeyId", this.getCreatedByApiKeyId());
        writer.writeStringValue("createdByApiKeyName", this.getCreatedByApiKeyName());
        writer.writeObjectValue("customer", this.getCustomer());
        writer.writeStringValue("customerId", this.getCustomerId());
        writer.writeCollectionOfObjectValues("emailDeliveries", this.getEmailDeliveries());
        writer.writeStringValue("externalReference", this.getExternalReference());
        writer.writeStringValue("externalSource", this.getExternalSource());
        writer.writeStringValue("id", this.getId());
        writer.writeObjectValue("invoice", this.getInvoice());
        writer.writeStringValue("invoiceId", this.getInvoiceId());
        writer.writeObjectValue("metadata", eu.tillor.sdk.internal.Json.toNode(this.getMetadata()));
        writer.writeStringValue("notificationName", this.getNotificationName());
        writer.writeEnumValue("notificationType", this.getNotificationType());
        writer.writeObjectValue("payment", this.getPayment());
        writer.writeStringValue("paymentId", this.getPaymentId());
        writer.writeCollectionOfObjectValues("pushDeliveries", this.getPushDeliveries());
        writer.writeOffsetDateTimeValue("recipientReadAt", this.getRecipientReadAt());
        writer.writeStringValue("recipientUserId", this.getRecipientUserId());
        writer.writeCollectionOfObjectValues("smsDeliveries", this.getSmsDeliveries());
        writer.writeEnumValue("source", this.getSource());
        writer.writeObjectValue("triggeredByUser", this.getTriggeredByUser());
        writer.writeStringValue("triggeredByUserId", this.getTriggeredByUserId());
        writer.writeOffsetDateTimeValue("updatedAt", this.getUpdatedAt());
        writer.writeCollectionOfObjectValues("voiceDeliveries", this.getVoiceDeliveries());
        writer.writeCollectionOfObjectValues("whatsappDeliveries", this.getWhatsappDeliveries());
        writer.writeAdditionalData(eu.tillor.sdk.internal.Json.nodeValues(this.getAdditionalData()));
    }
    /**
     * Sets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @param value Value to set for the AdditionalData property.
     */
    public void setAdditionalData(@jakarta.annotation.Nullable final Map<String, Object> value) {
        this.additionalData = value;
    }
    /**
     * Sets the createdAt property value. The createdAt property
     * @param value Value to set for the createdAt property.
     */
    public void setCreatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.createdAt = value;
    }
    /**
     * Sets the createdByApiKeyId property value. The createdByApiKeyId property
     * @param value Value to set for the createdByApiKeyId property.
     */
    public void setCreatedByApiKeyId(@jakarta.annotation.Nullable final String value) {
        this.createdByApiKeyId = value;
    }
    /**
     * Sets the createdByApiKeyName property value. The createdByApiKeyName property
     * @param value Value to set for the createdByApiKeyName property.
     */
    public void setCreatedByApiKeyName(@jakarta.annotation.Nullable final String value) {
        this.createdByApiKeyName = value;
    }
    /**
     * Sets the customer property value. The customer property
     * @param value Value to set for the customer property.
     */
    public void setCustomer(@jakarta.annotation.Nullable final NotificationDeliveryWithRelationsForCreateExternalNotificationCustomer value) {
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
     * Sets the emailDeliveries property value. The emailDeliveries property
     * @param value Value to set for the emailDeliveries property.
     */
    public void setEmailDeliveries(@jakarta.annotation.Nullable final java.util.List<EmailNotificationDelivery> value) {
        this.emailDeliveries = value;
    }
    /**
     * Sets the externalReference property value. The externalReference property
     * @param value Value to set for the externalReference property.
     */
    public void setExternalReference(@jakarta.annotation.Nullable final String value) {
        this.externalReference = value;
    }
    /**
     * Sets the externalSource property value. The externalSource property
     * @param value Value to set for the externalSource property.
     */
    public void setExternalSource(@jakarta.annotation.Nullable final String value) {
        this.externalSource = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the invoice property value. The invoice property
     * @param value Value to set for the invoice property.
     */
    public void setInvoice(@jakarta.annotation.Nullable final NotificationDeliveryWithRelationsForCreateExternalNotificationInvoice value) {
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
     * Sets the metadata property value. The metadata property
     * @param value Value to set for the metadata property.
     */
    public void setMetadata(@jakarta.annotation.Nullable final Object value) {
        this.metadata = value;
    }
    /**
     * Sets the notificationName property value. The notificationName property
     * @param value Value to set for the notificationName property.
     */
    public void setNotificationName(@jakarta.annotation.Nullable final String value) {
        this.notificationName = value;
    }
    /**
     * Sets the notificationType property value. The notificationType property
     * @param value Value to set for the notificationType property.
     */
    public void setNotificationType(@jakarta.annotation.Nullable final NotificationDeliveryWithRelationsForCreateExternalNotificationNotificationType value) {
        this.notificationType = value;
    }
    /**
     * Sets the payment property value. The payment property
     * @param value Value to set for the payment property.
     */
    public void setPayment(@jakarta.annotation.Nullable final NotificationDeliveryWithRelationsForCreateExternalNotificationPayment value) {
        this.payment = value;
    }
    /**
     * Sets the paymentId property value. The paymentId property
     * @param value Value to set for the paymentId property.
     */
    public void setPaymentId(@jakarta.annotation.Nullable final String value) {
        this.paymentId = value;
    }
    /**
     * Sets the pushDeliveries property value. The pushDeliveries property
     * @param value Value to set for the pushDeliveries property.
     */
    public void setPushDeliveries(@jakarta.annotation.Nullable final java.util.List<PushNotificationDelivery> value) {
        this.pushDeliveries = value;
    }
    /**
     * Sets the recipientReadAt property value. The recipientReadAt property
     * @param value Value to set for the recipientReadAt property.
     */
    public void setRecipientReadAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.recipientReadAt = value;
    }
    /**
     * Sets the recipientUserId property value. The recipientUserId property
     * @param value Value to set for the recipientUserId property.
     */
    public void setRecipientUserId(@jakarta.annotation.Nullable final String value) {
        this.recipientUserId = value;
    }
    /**
     * Sets the smsDeliveries property value. The smsDeliveries property
     * @param value Value to set for the smsDeliveries property.
     */
    public void setSmsDeliveries(@jakarta.annotation.Nullable final java.util.List<SmsNotificationDelivery> value) {
        this.smsDeliveries = value;
    }
    /**
     * Sets the source property value. The source property
     * @param value Value to set for the source property.
     */
    public void setSource(@jakarta.annotation.Nullable final NotificationDeliveryWithRelationsForCreateExternalNotificationSource value) {
        this.source = value;
    }
    /**
     * Sets the triggeredByUser property value. The triggeredByUser property
     * @param value Value to set for the triggeredByUser property.
     */
    public void setTriggeredByUser(@jakarta.annotation.Nullable final NotificationDeliveryWithRelationsForCreateExternalNotificationTriggeredByUser value) {
        this.triggeredByUser = value;
    }
    /**
     * Sets the triggeredByUserId property value. The triggeredByUserId property
     * @param value Value to set for the triggeredByUserId property.
     */
    public void setTriggeredByUserId(@jakarta.annotation.Nullable final String value) {
        this.triggeredByUserId = value;
    }
    /**
     * Sets the updatedAt property value. The updatedAt property
     * @param value Value to set for the updatedAt property.
     */
    public void setUpdatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.updatedAt = value;
    }
    /**
     * Sets the voiceDeliveries property value. The voiceDeliveries property
     * @param value Value to set for the voiceDeliveries property.
     */
    public void setVoiceDeliveries(@jakarta.annotation.Nullable final java.util.List<VoiceNotificationDelivery> value) {
        this.voiceDeliveries = value;
    }
    /**
     * Sets the whatsappDeliveries property value. The whatsappDeliveries property
     * @param value Value to set for the whatsappDeliveries property.
     */
    public void setWhatsappDeliveries(@jakarta.annotation.Nullable final java.util.List<WhatsAppNotificationDelivery> value) {
        this.whatsappDeliveries = value;
    }
}
