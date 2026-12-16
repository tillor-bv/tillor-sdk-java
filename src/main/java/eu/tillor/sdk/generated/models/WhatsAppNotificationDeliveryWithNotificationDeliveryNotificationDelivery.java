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
 * Only in the response when the request has `include=notificationDelivery`.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class WhatsAppNotificationDeliveryWithNotificationDeliveryNotificationDelivery implements AdditionalDataHolder, Parsable {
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
     * The customerId property
     */
    private String customerId;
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
    private WhatsAppNotificationDeliveryWithNotificationDeliveryNotificationDeliveryNotificationType notificationType;
    /**
     * The paymentId property
     */
    private String paymentId;
    /**
     * The recipientReadAt property
     */
    private OffsetDateTime recipientReadAt;
    /**
     * The recipientUserId property
     */
    private String recipientUserId;
    /**
     * The source property
     */
    private WhatsAppNotificationDeliveryWithNotificationDeliveryNotificationDeliverySource source;
    /**
     * The triggeredByUserId property
     */
    private String triggeredByUserId;
    /**
     * The updatedAt property
     */
    private OffsetDateTime updatedAt;
    /**
     * Instantiates a new {@link WhatsAppNotificationDeliveryWithNotificationDeliveryNotificationDelivery} and sets the default values.
     */
    public WhatsAppNotificationDeliveryWithNotificationDeliveryNotificationDelivery() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link WhatsAppNotificationDeliveryWithNotificationDeliveryNotificationDelivery}
     */
    @jakarta.annotation.Nonnull
    public static WhatsAppNotificationDeliveryWithNotificationDeliveryNotificationDelivery createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new WhatsAppNotificationDeliveryWithNotificationDeliveryNotificationDelivery();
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
     * Gets the customerId property value. The customerId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCustomerId() {
        return this.customerId;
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(17);
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("createdByApiKeyId", (n) -> { this.setCreatedByApiKeyId(n.getStringValue()); });
        deserializerMap.put("createdByApiKeyName", (n) -> { this.setCreatedByApiKeyName(n.getStringValue()); });
        deserializerMap.put("customerId", (n) -> { this.setCustomerId(n.getStringValue()); });
        deserializerMap.put("externalReference", (n) -> { this.setExternalReference(n.getStringValue()); });
        deserializerMap.put("externalSource", (n) -> { this.setExternalSource(n.getStringValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("invoiceId", (n) -> { this.setInvoiceId(n.getStringValue()); });
        deserializerMap.put("metadata", (n) -> { this.setMetadata(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        deserializerMap.put("notificationName", (n) -> { this.setNotificationName(n.getStringValue()); });
        deserializerMap.put("notificationType", (n) -> { this.setNotificationType(n.getEnumValue(WhatsAppNotificationDeliveryWithNotificationDeliveryNotificationDeliveryNotificationType::forValue)); });
        deserializerMap.put("paymentId", (n) -> { this.setPaymentId(n.getStringValue()); });
        deserializerMap.put("recipientReadAt", (n) -> { this.setRecipientReadAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("recipientUserId", (n) -> { this.setRecipientUserId(n.getStringValue()); });
        deserializerMap.put("source", (n) -> { this.setSource(n.getEnumValue(WhatsAppNotificationDeliveryWithNotificationDeliveryNotificationDeliverySource::forValue)); });
        deserializerMap.put("triggeredByUserId", (n) -> { this.setTriggeredByUserId(n.getStringValue()); });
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
     * @return a {@link WhatsAppNotificationDeliveryWithNotificationDeliveryNotificationDeliveryNotificationType}
     */
    @jakarta.annotation.Nullable
    public WhatsAppNotificationDeliveryWithNotificationDeliveryNotificationDeliveryNotificationType getNotificationType() {
        return this.notificationType;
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
     * Gets the source property value. The source property
     * @return a {@link WhatsAppNotificationDeliveryWithNotificationDeliveryNotificationDeliverySource}
     */
    @jakarta.annotation.Nullable
    public WhatsAppNotificationDeliveryWithNotificationDeliveryNotificationDeliverySource getSource() {
        return this.source;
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
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeOffsetDateTimeValue("createdAt", this.getCreatedAt());
        writer.writeStringValue("createdByApiKeyId", this.getCreatedByApiKeyId());
        writer.writeStringValue("createdByApiKeyName", this.getCreatedByApiKeyName());
        writer.writeStringValue("customerId", this.getCustomerId());
        writer.writeStringValue("externalReference", this.getExternalReference());
        writer.writeStringValue("externalSource", this.getExternalSource());
        writer.writeStringValue("id", this.getId());
        writer.writeStringValue("invoiceId", this.getInvoiceId());
        writer.writeObjectValue("metadata", eu.tillor.sdk.internal.Json.toNode(this.getMetadata()));
        writer.writeStringValue("notificationName", this.getNotificationName());
        writer.writeEnumValue("notificationType", this.getNotificationType());
        writer.writeStringValue("paymentId", this.getPaymentId());
        writer.writeOffsetDateTimeValue("recipientReadAt", this.getRecipientReadAt());
        writer.writeStringValue("recipientUserId", this.getRecipientUserId());
        writer.writeEnumValue("source", this.getSource());
        writer.writeStringValue("triggeredByUserId", this.getTriggeredByUserId());
        writer.writeOffsetDateTimeValue("updatedAt", this.getUpdatedAt());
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
     * Sets the customerId property value. The customerId property
     * @param value Value to set for the customerId property.
     */
    public void setCustomerId(@jakarta.annotation.Nullable final String value) {
        this.customerId = value;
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
    public void setNotificationType(@jakarta.annotation.Nullable final WhatsAppNotificationDeliveryWithNotificationDeliveryNotificationDeliveryNotificationType value) {
        this.notificationType = value;
    }
    /**
     * Sets the paymentId property value. The paymentId property
     * @param value Value to set for the paymentId property.
     */
    public void setPaymentId(@jakarta.annotation.Nullable final String value) {
        this.paymentId = value;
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
     * Sets the source property value. The source property
     * @param value Value to set for the source property.
     */
    public void setSource(@jakarta.annotation.Nullable final WhatsAppNotificationDeliveryWithNotificationDeliveryNotificationDeliverySource value) {
        this.source = value;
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
}
