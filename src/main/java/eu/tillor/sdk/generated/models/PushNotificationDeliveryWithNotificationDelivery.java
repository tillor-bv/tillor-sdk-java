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
public class PushNotificationDeliveryWithNotificationDelivery implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The body property
     */
    private String body;
    /**
     * The createdAt property
     */
    private OffsetDateTime createdAt;
    /**
     * The data property
     */
    private Object data;
    /**
     * The errorMessage property
     */
    private String errorMessage;
    /**
     * The id property
     */
    private String id;
    /**
     * Only in the response when the request has `include=notificationDelivery`.
     */
    private PushNotificationDeliveryWithNotificationDeliveryNotificationDelivery notificationDelivery;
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
    private PushNotificationDeliveryWithNotificationDeliveryStatus status;
    /**
     * The title property
     */
    private String title;
    /**
     * The updatedAt property
     */
    private OffsetDateTime updatedAt;
    /**
     * The url property
     */
    private String url;
    /**
     * The userId property
     */
    private String userId;
    /**
     * Instantiates a new {@link PushNotificationDeliveryWithNotificationDelivery} and sets the default values.
     */
    public PushNotificationDeliveryWithNotificationDelivery() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link PushNotificationDeliveryWithNotificationDelivery}
     */
    @jakarta.annotation.Nonnull
    public static PushNotificationDeliveryWithNotificationDelivery createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new PushNotificationDeliveryWithNotificationDelivery();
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
     * Gets the body property value. The body property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getBody() {
        return this.body;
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
     * Gets the data property value. The data property
     * @return a {@link Object}: a Map, List, String, Number, Boolean or null
     */
    @jakarta.annotation.Nullable
    public Object getData() {
        return this.data;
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
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(13);
        deserializerMap.put("body", (n) -> { this.setBody(n.getStringValue()); });
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("data", (n) -> { this.setData(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        deserializerMap.put("errorMessage", (n) -> { this.setErrorMessage(n.getStringValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("notificationDelivery", (n) -> { this.setNotificationDelivery(n.getObjectValue(PushNotificationDeliveryWithNotificationDeliveryNotificationDelivery::createFromDiscriminatorValue)); });
        deserializerMap.put("notificationDeliveryId", (n) -> { this.setNotificationDeliveryId(n.getStringValue()); });
        deserializerMap.put("sentAt", (n) -> { this.setSentAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("status", (n) -> { this.setStatus(n.getEnumValue(PushNotificationDeliveryWithNotificationDeliveryStatus::forValue)); });
        deserializerMap.put("title", (n) -> { this.setTitle(n.getStringValue()); });
        deserializerMap.put("updatedAt", (n) -> { this.setUpdatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("url", (n) -> { this.setUrl(n.getStringValue()); });
        deserializerMap.put("userId", (n) -> { this.setUserId(n.getStringValue()); });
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
     * @return a {@link PushNotificationDeliveryWithNotificationDeliveryNotificationDelivery}
     */
    @jakarta.annotation.Nullable
    public PushNotificationDeliveryWithNotificationDeliveryNotificationDelivery getNotificationDelivery() {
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
     * @return a {@link PushNotificationDeliveryWithNotificationDeliveryStatus}
     */
    @jakarta.annotation.Nullable
    public PushNotificationDeliveryWithNotificationDeliveryStatus getStatus() {
        return this.status;
    }
    /**
     * Gets the title property value. The title property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getTitle() {
        return this.title;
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
     * Gets the url property value. The url property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getUrl() {
        return this.url;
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
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("body", this.getBody());
        writer.writeOffsetDateTimeValue("createdAt", this.getCreatedAt());
        writer.writeObjectValue("data", eu.tillor.sdk.internal.Json.toNode(this.getData()));
        writer.writeStringValue("errorMessage", this.getErrorMessage());
        writer.writeStringValue("id", this.getId());
        writer.writeObjectValue("notificationDelivery", this.getNotificationDelivery());
        writer.writeStringValue("notificationDeliveryId", this.getNotificationDeliveryId());
        writer.writeOffsetDateTimeValue("sentAt", this.getSentAt());
        writer.writeEnumValue("status", this.getStatus());
        writer.writeStringValue("title", this.getTitle());
        writer.writeOffsetDateTimeValue("updatedAt", this.getUpdatedAt());
        writer.writeStringValue("url", this.getUrl());
        writer.writeStringValue("userId", this.getUserId());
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
     * Sets the body property value. The body property
     * @param value Value to set for the body property.
     */
    public void setBody(@jakarta.annotation.Nullable final String value) {
        this.body = value;
    }
    /**
     * Sets the createdAt property value. The createdAt property
     * @param value Value to set for the createdAt property.
     */
    public void setCreatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.createdAt = value;
    }
    /**
     * Sets the data property value. The data property
     * @param value Value to set for the data property.
     */
    public void setData(@jakarta.annotation.Nullable final Object value) {
        this.data = value;
    }
    /**
     * Sets the errorMessage property value. The errorMessage property
     * @param value Value to set for the errorMessage property.
     */
    public void setErrorMessage(@jakarta.annotation.Nullable final String value) {
        this.errorMessage = value;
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
    public void setNotificationDelivery(@jakarta.annotation.Nullable final PushNotificationDeliveryWithNotificationDeliveryNotificationDelivery value) {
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
    public void setStatus(@jakarta.annotation.Nullable final PushNotificationDeliveryWithNotificationDeliveryStatus value) {
        this.status = value;
    }
    /**
     * Sets the title property value. The title property
     * @param value Value to set for the title property.
     */
    public void setTitle(@jakarta.annotation.Nullable final String value) {
        this.title = value;
    }
    /**
     * Sets the updatedAt property value. The updatedAt property
     * @param value Value to set for the updatedAt property.
     */
    public void setUpdatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.updatedAt = value;
    }
    /**
     * Sets the url property value. The url property
     * @param value Value to set for the url property.
     */
    public void setUrl(@jakarta.annotation.Nullable final String value) {
        this.url = value;
    }
    /**
     * Sets the userId property value. The userId property
     * @param value Value to set for the userId property.
     */
    public void setUserId(@jakarta.annotation.Nullable final String value) {
        this.userId = value;
    }
}
