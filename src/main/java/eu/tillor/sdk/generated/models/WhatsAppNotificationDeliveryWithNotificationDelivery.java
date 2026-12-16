package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class WhatsAppNotificationDeliveryWithNotificationDelivery implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The content property
     */
    private String content;
    /**
     * The createdAt property
     */
    private OffsetDateTime createdAt;
    /**
     * The errorMessage property
     */
    private String errorMessage;
    /**
     * The externalMessageId property
     */
    private String externalMessageId;
    /**
     * The id property
     */
    private String id;
    /**
     * Only in the response when the request has `include=notificationDelivery`.
     */
    private WhatsAppNotificationDeliveryWithNotificationDeliveryNotificationDelivery notificationDelivery;
    /**
     * The notificationDeliveryId property
     */
    private String notificationDeliveryId;
    /**
     * The readAt property
     */
    private OffsetDateTime readAt;
    /**
     * The readStatus property
     */
    private WhatsAppNotificationDeliveryWithNotificationDeliveryReadStatus readStatus;
    /**
     * The sentAt property
     */
    private OffsetDateTime sentAt;
    /**
     * The status property
     */
    private WhatsAppNotificationDeliveryWithNotificationDeliveryStatus status;
    /**
     * The to property
     */
    private String to;
    /**
     * The updatedAt property
     */
    private OffsetDateTime updatedAt;
    /**
     * Instantiates a new {@link WhatsAppNotificationDeliveryWithNotificationDelivery} and sets the default values.
     */
    public WhatsAppNotificationDeliveryWithNotificationDelivery() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link WhatsAppNotificationDeliveryWithNotificationDelivery}
     */
    @jakarta.annotation.Nonnull
    public static WhatsAppNotificationDeliveryWithNotificationDelivery createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new WhatsAppNotificationDeliveryWithNotificationDelivery();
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
     * Gets the content property value. The content property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getContent() {
        return this.content;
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
     * Gets the errorMessage property value. The errorMessage property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getErrorMessage() {
        return this.errorMessage;
    }
    /**
     * Gets the externalMessageId property value. The externalMessageId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getExternalMessageId() {
        return this.externalMessageId;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(13);
        deserializerMap.put("content", (n) -> { this.setContent(n.getStringValue()); });
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("errorMessage", (n) -> { this.setErrorMessage(n.getStringValue()); });
        deserializerMap.put("externalMessageId", (n) -> { this.setExternalMessageId(n.getStringValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("notificationDelivery", (n) -> { this.setNotificationDelivery(n.getObjectValue(WhatsAppNotificationDeliveryWithNotificationDeliveryNotificationDelivery::createFromDiscriminatorValue)); });
        deserializerMap.put("notificationDeliveryId", (n) -> { this.setNotificationDeliveryId(n.getStringValue()); });
        deserializerMap.put("readAt", (n) -> { this.setReadAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("readStatus", (n) -> { this.setReadStatus(n.getEnumValue(WhatsAppNotificationDeliveryWithNotificationDeliveryReadStatus::forValue)); });
        deserializerMap.put("sentAt", (n) -> { this.setSentAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("status", (n) -> { this.setStatus(n.getEnumValue(WhatsAppNotificationDeliveryWithNotificationDeliveryStatus::forValue)); });
        deserializerMap.put("to", (n) -> { this.setTo(n.getStringValue()); });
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
     * Gets the notificationDelivery property value. Only in the response when the request has `include=notificationDelivery`.
     * @return a {@link WhatsAppNotificationDeliveryWithNotificationDeliveryNotificationDelivery}
     */
    @jakarta.annotation.Nullable
    public WhatsAppNotificationDeliveryWithNotificationDeliveryNotificationDelivery getNotificationDelivery() {
        return this.notificationDelivery;
    }
    /**
     * Gets the notificationDeliveryId property value. The notificationDeliveryId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getNotificationDeliveryId() {
        return this.notificationDeliveryId;
    }
    /**
     * Gets the readAt property value. The readAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getReadAt() {
        return this.readAt;
    }
    /**
     * Gets the readStatus property value. The readStatus property
     * @return a {@link WhatsAppNotificationDeliveryWithNotificationDeliveryReadStatus}
     */
    @jakarta.annotation.Nullable
    public WhatsAppNotificationDeliveryWithNotificationDeliveryReadStatus getReadStatus() {
        return this.readStatus;
    }
    /**
     * Gets the sentAt property value. The sentAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getSentAt() {
        return this.sentAt;
    }
    /**
     * Gets the status property value. The status property
     * @return a {@link WhatsAppNotificationDeliveryWithNotificationDeliveryStatus}
     */
    @jakarta.annotation.Nullable
    public WhatsAppNotificationDeliveryWithNotificationDeliveryStatus getStatus() {
        return this.status;
    }
    /**
     * Gets the to property value. The to property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getTo() {
        return this.to;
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
        writer.writeStringValue("content", this.getContent());
        writer.writeOffsetDateTimeValue("createdAt", this.getCreatedAt());
        writer.writeStringValue("errorMessage", this.getErrorMessage());
        writer.writeStringValue("externalMessageId", this.getExternalMessageId());
        writer.writeStringValue("id", this.getId());
        writer.writeObjectValue("notificationDelivery", this.getNotificationDelivery());
        writer.writeStringValue("notificationDeliveryId", this.getNotificationDeliveryId());
        writer.writeOffsetDateTimeValue("readAt", this.getReadAt());
        writer.writeEnumValue("readStatus", this.getReadStatus());
        writer.writeOffsetDateTimeValue("sentAt", this.getSentAt());
        writer.writeEnumValue("status", this.getStatus());
        writer.writeStringValue("to", this.getTo());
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
     * Sets the content property value. The content property
     * @param value Value to set for the content property.
     */
    public void setContent(@jakarta.annotation.Nullable final String value) {
        this.content = value;
    }
    /**
     * Sets the createdAt property value. The createdAt property
     * @param value Value to set for the createdAt property.
     */
    public void setCreatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.createdAt = value;
    }
    /**
     * Sets the errorMessage property value. The errorMessage property
     * @param value Value to set for the errorMessage property.
     */
    public void setErrorMessage(@jakarta.annotation.Nullable final String value) {
        this.errorMessage = value;
    }
    /**
     * Sets the externalMessageId property value. The externalMessageId property
     * @param value Value to set for the externalMessageId property.
     */
    public void setExternalMessageId(@jakarta.annotation.Nullable final String value) {
        this.externalMessageId = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the notificationDelivery property value. Only in the response when the request has `include=notificationDelivery`.
     * @param value Value to set for the notificationDelivery property.
     */
    public void setNotificationDelivery(@jakarta.annotation.Nullable final WhatsAppNotificationDeliveryWithNotificationDeliveryNotificationDelivery value) {
        this.notificationDelivery = value;
    }
    /**
     * Sets the notificationDeliveryId property value. The notificationDeliveryId property
     * @param value Value to set for the notificationDeliveryId property.
     */
    public void setNotificationDeliveryId(@jakarta.annotation.Nullable final String value) {
        this.notificationDeliveryId = value;
    }
    /**
     * Sets the readAt property value. The readAt property
     * @param value Value to set for the readAt property.
     */
    public void setReadAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.readAt = value;
    }
    /**
     * Sets the readStatus property value. The readStatus property
     * @param value Value to set for the readStatus property.
     */
    public void setReadStatus(@jakarta.annotation.Nullable final WhatsAppNotificationDeliveryWithNotificationDeliveryReadStatus value) {
        this.readStatus = value;
    }
    /**
     * Sets the sentAt property value. The sentAt property
     * @param value Value to set for the sentAt property.
     */
    public void setSentAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.sentAt = value;
    }
    /**
     * Sets the status property value. The status property
     * @param value Value to set for the status property.
     */
    public void setStatus(@jakarta.annotation.Nullable final WhatsAppNotificationDeliveryWithNotificationDeliveryStatus value) {
        this.status = value;
    }
    /**
     * Sets the to property value. The to property
     * @param value Value to set for the to property.
     */
    public void setTo(@jakarta.annotation.Nullable final String value) {
        this.to = value;
    }
    /**
     * Sets the updatedAt property value. The updatedAt property
     * @param value Value to set for the updatedAt property.
     */
    public void setUpdatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.updatedAt = value;
    }
}
