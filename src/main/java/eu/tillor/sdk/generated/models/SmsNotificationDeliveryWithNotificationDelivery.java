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
public class SmsNotificationDeliveryWithNotificationDelivery implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The clickedAt property
     */
    private OffsetDateTime clickedAt;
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
     * The externalId property
     */
    private String externalId;
    /**
     * The id property
     */
    private String id;
    /**
     * Only in the response when the request has `include=notificationDelivery`.
     */
    private SmsNotificationDeliveryWithNotificationDeliveryNotificationDelivery notificationDelivery;
    /**
     * The notificationDeliveryId property
     */
    private String notificationDeliveryId;
    /**
     * The sentAt property
     */
    private OffsetDateTime sentAt;
    /**
     * The status property
     */
    private SmsNotificationDeliveryWithNotificationDeliveryStatus status;
    /**
     * The to property
     */
    private String to;
    /**
     * The updatedAt property
     */
    private OffsetDateTime updatedAt;
    /**
     * Instantiates a new {@link SmsNotificationDeliveryWithNotificationDelivery} and sets the default values.
     */
    public SmsNotificationDeliveryWithNotificationDelivery() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link SmsNotificationDeliveryWithNotificationDelivery}
     */
    @jakarta.annotation.Nonnull
    public static SmsNotificationDeliveryWithNotificationDelivery createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new SmsNotificationDeliveryWithNotificationDelivery();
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
     * Gets the clickedAt property value. The clickedAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getClickedAt() {
        return this.clickedAt;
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(12);
        deserializerMap.put("clickedAt", (n) -> { this.setClickedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("content", (n) -> { this.setContent(n.getStringValue()); });
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("errorMessage", (n) -> { this.setErrorMessage(n.getStringValue()); });
        deserializerMap.put("externalId", (n) -> { this.setExternalId(n.getStringValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("notificationDelivery", (n) -> { this.setNotificationDelivery(n.getObjectValue(SmsNotificationDeliveryWithNotificationDeliveryNotificationDelivery::createFromDiscriminatorValue)); });
        deserializerMap.put("notificationDeliveryId", (n) -> { this.setNotificationDeliveryId(n.getStringValue()); });
        deserializerMap.put("sentAt", (n) -> { this.setSentAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("status", (n) -> { this.setStatus(n.getEnumValue(SmsNotificationDeliveryWithNotificationDeliveryStatus::forValue)); });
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
     * @return a {@link SmsNotificationDeliveryWithNotificationDeliveryNotificationDelivery}
     */
    @jakarta.annotation.Nullable
    public SmsNotificationDeliveryWithNotificationDeliveryNotificationDelivery getNotificationDelivery() {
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
     * Gets the sentAt property value. The sentAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getSentAt() {
        return this.sentAt;
    }
    /**
     * Gets the status property value. The status property
     * @return a {@link SmsNotificationDeliveryWithNotificationDeliveryStatus}
     */
    @jakarta.annotation.Nullable
    public SmsNotificationDeliveryWithNotificationDeliveryStatus getStatus() {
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
        writer.writeOffsetDateTimeValue("clickedAt", this.getClickedAt());
        writer.writeStringValue("content", this.getContent());
        writer.writeOffsetDateTimeValue("createdAt", this.getCreatedAt());
        writer.writeStringValue("errorMessage", this.getErrorMessage());
        writer.writeStringValue("externalId", this.getExternalId());
        writer.writeStringValue("id", this.getId());
        writer.writeObjectValue("notificationDelivery", this.getNotificationDelivery());
        writer.writeStringValue("notificationDeliveryId", this.getNotificationDeliveryId());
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
     * Sets the clickedAt property value. The clickedAt property
     * @param value Value to set for the clickedAt property.
     */
    public void setClickedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.clickedAt = value;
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
     * Sets the externalId property value. The externalId property
     * @param value Value to set for the externalId property.
     */
    public void setExternalId(@jakarta.annotation.Nullable final String value) {
        this.externalId = value;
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
    public void setNotificationDelivery(@jakarta.annotation.Nullable final SmsNotificationDeliveryWithNotificationDeliveryNotificationDelivery value) {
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
    public void setStatus(@jakarta.annotation.Nullable final SmsNotificationDeliveryWithNotificationDeliveryStatus value) {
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
