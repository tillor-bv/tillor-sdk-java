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
public class EmailNotificationDeliveryWithNotificationDelivery implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The attachments property
     */
    private Object attachments;
    /**
     * The body property
     */
    private String body;
    /**
     * The clickedAt property
     */
    private OffsetDateTime clickedAt;
    /**
     * The createdAt property
     */
    private OffsetDateTime createdAt;
    /**
     * The errorMessage property
     */
    private String errorMessage;
    /**
     * The externalId property
     */
    private String externalId;
    /**
     * The from property
     */
    private String from;
    /**
     * The htmlBody property
     */
    private String htmlBody;
    /**
     * The id property
     */
    private String id;
    /**
     * Only in the response when the request has `include=notificationDelivery`.
     */
    private EmailNotificationDeliveryWithNotificationDeliveryNotificationDelivery notificationDelivery;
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
    private EmailNotificationDeliveryWithNotificationDeliveryReadStatus readStatus;
    /**
     * The sentAt property
     */
    private OffsetDateTime sentAt;
    /**
     * The status property
     */
    private EmailNotificationDeliveryWithNotificationDeliveryStatus status;
    /**
     * The subject property
     */
    private String subject;
    /**
     * The to property
     */
    private String to;
    /**
     * The updatedAt property
     */
    private OffsetDateTime updatedAt;
    /**
     * Instantiates a new {@link EmailNotificationDeliveryWithNotificationDelivery} and sets the default values.
     */
    public EmailNotificationDeliveryWithNotificationDelivery() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link EmailNotificationDeliveryWithNotificationDelivery}
     */
    @jakarta.annotation.Nonnull
    public static EmailNotificationDeliveryWithNotificationDelivery createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new EmailNotificationDeliveryWithNotificationDelivery();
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
     * Gets the attachments property value. The attachments property
     * @return a {@link Object}: a Map, List, String, Number, Boolean or null
     */
    @jakarta.annotation.Nullable
    public Object getAttachments() {
        return this.attachments;
    }
    /**
     * Gets the body property value. The body property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getBody() {
        return this.body;
    }
    /**
     * Gets the clickedAt property value. The clickedAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getClickedAt() {
        return this.clickedAt;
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
     * Gets the externalId property value. The externalId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getExternalId() {
        return this.externalId;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(18);
        deserializerMap.put("attachments", (n) -> { this.setAttachments(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        deserializerMap.put("body", (n) -> { this.setBody(n.getStringValue()); });
        deserializerMap.put("clickedAt", (n) -> { this.setClickedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("errorMessage", (n) -> { this.setErrorMessage(n.getStringValue()); });
        deserializerMap.put("externalId", (n) -> { this.setExternalId(n.getStringValue()); });
        deserializerMap.put("from", (n) -> { this.setFrom(n.getStringValue()); });
        deserializerMap.put("htmlBody", (n) -> { this.setHtmlBody(n.getStringValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("notificationDelivery", (n) -> { this.setNotificationDelivery(n.getObjectValue(EmailNotificationDeliveryWithNotificationDeliveryNotificationDelivery::createFromDiscriminatorValue)); });
        deserializerMap.put("notificationDeliveryId", (n) -> { this.setNotificationDeliveryId(n.getStringValue()); });
        deserializerMap.put("readAt", (n) -> { this.setReadAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("readStatus", (n) -> { this.setReadStatus(n.getEnumValue(EmailNotificationDeliveryWithNotificationDeliveryReadStatus::forValue)); });
        deserializerMap.put("sentAt", (n) -> { this.setSentAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("status", (n) -> { this.setStatus(n.getEnumValue(EmailNotificationDeliveryWithNotificationDeliveryStatus::forValue)); });
        deserializerMap.put("subject", (n) -> { this.setSubject(n.getStringValue()); });
        deserializerMap.put("to", (n) -> { this.setTo(n.getStringValue()); });
        deserializerMap.put("updatedAt", (n) -> { this.setUpdatedAt(n.getOffsetDateTimeValue()); });
        return deserializerMap;
    }
    /**
     * Gets the from property value. The from property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getFrom() {
        return this.from;
    }
    /**
     * Gets the htmlBody property value. The htmlBody property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getHtmlBody() {
        return this.htmlBody;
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
     * @return a {@link EmailNotificationDeliveryWithNotificationDeliveryNotificationDelivery}
     */
    @jakarta.annotation.Nullable
    public EmailNotificationDeliveryWithNotificationDeliveryNotificationDelivery getNotificationDelivery() {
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
     * @return a {@link EmailNotificationDeliveryWithNotificationDeliveryReadStatus}
     */
    @jakarta.annotation.Nullable
    public EmailNotificationDeliveryWithNotificationDeliveryReadStatus getReadStatus() {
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
     * @return a {@link EmailNotificationDeliveryWithNotificationDeliveryStatus}
     */
    @jakarta.annotation.Nullable
    public EmailNotificationDeliveryWithNotificationDeliveryStatus getStatus() {
        return this.status;
    }
    /**
     * Gets the subject property value. The subject property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getSubject() {
        return this.subject;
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
        writer.writeObjectValue("attachments", eu.tillor.sdk.internal.Json.toNode(this.getAttachments()));
        writer.writeStringValue("body", this.getBody());
        writer.writeOffsetDateTimeValue("clickedAt", this.getClickedAt());
        writer.writeOffsetDateTimeValue("createdAt", this.getCreatedAt());
        writer.writeStringValue("errorMessage", this.getErrorMessage());
        writer.writeStringValue("externalId", this.getExternalId());
        writer.writeStringValue("from", this.getFrom());
        writer.writeStringValue("htmlBody", this.getHtmlBody());
        writer.writeStringValue("id", this.getId());
        writer.writeObjectValue("notificationDelivery", this.getNotificationDelivery());
        writer.writeStringValue("notificationDeliveryId", this.getNotificationDeliveryId());
        writer.writeOffsetDateTimeValue("readAt", this.getReadAt());
        writer.writeEnumValue("readStatus", this.getReadStatus());
        writer.writeOffsetDateTimeValue("sentAt", this.getSentAt());
        writer.writeEnumValue("status", this.getStatus());
        writer.writeStringValue("subject", this.getSubject());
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
     * Sets the attachments property value. The attachments property
     * @param value Value to set for the attachments property.
     */
    public void setAttachments(@jakarta.annotation.Nullable final Object value) {
        this.attachments = value;
    }
    /**
     * Sets the body property value. The body property
     * @param value Value to set for the body property.
     */
    public void setBody(@jakarta.annotation.Nullable final String value) {
        this.body = value;
    }
    /**
     * Sets the clickedAt property value. The clickedAt property
     * @param value Value to set for the clickedAt property.
     */
    public void setClickedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.clickedAt = value;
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
     * Sets the externalId property value. The externalId property
     * @param value Value to set for the externalId property.
     */
    public void setExternalId(@jakarta.annotation.Nullable final String value) {
        this.externalId = value;
    }
    /**
     * Sets the from property value. The from property
     * @param value Value to set for the from property.
     */
    public void setFrom(@jakarta.annotation.Nullable final String value) {
        this.from = value;
    }
    /**
     * Sets the htmlBody property value. The htmlBody property
     * @param value Value to set for the htmlBody property.
     */
    public void setHtmlBody(@jakarta.annotation.Nullable final String value) {
        this.htmlBody = value;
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
    public void setNotificationDelivery(@jakarta.annotation.Nullable final EmailNotificationDeliveryWithNotificationDeliveryNotificationDelivery value) {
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
    public void setReadStatus(@jakarta.annotation.Nullable final EmailNotificationDeliveryWithNotificationDeliveryReadStatus value) {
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
    public void setStatus(@jakarta.annotation.Nullable final EmailNotificationDeliveryWithNotificationDeliveryStatus value) {
        this.status = value;
    }
    /**
     * Sets the subject property value. The subject property
     * @param value Value to set for the subject property.
     */
    public void setSubject(@jakarta.annotation.Nullable final String value) {
        this.subject = value;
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
