package eu.tillor.sdk.generated.orgs.item.notificationinbox;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class NotificationInboxGetResponseItems implements AdditionalDataHolder, Parsable {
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
     * The hasEmail property
     */
    private Boolean hasEmail;
    /**
     * The id property
     */
    private String id;
    /**
     * The notificationType property
     */
    private NotificationInboxGetResponseItemsNotificationType notificationType;
    /**
     * The readAt property
     */
    private OffsetDateTime readAt;
    /**
     * The title property
     */
    private String title;
    /**
     * The urgent property
     */
    private Boolean urgent;
    /**
     * The url property
     */
    private String url;
    /**
     * Instantiates a new {@link NotificationInboxGetResponseItems} and sets the default values.
     */
    public NotificationInboxGetResponseItems() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link NotificationInboxGetResponseItems}
     */
    @jakarta.annotation.Nonnull
    public static NotificationInboxGetResponseItems createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new NotificationInboxGetResponseItems();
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
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(9);
        deserializerMap.put("body", (n) -> { this.setBody(n.getStringValue()); });
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("hasEmail", (n) -> { this.setHasEmail(n.getBooleanValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("notificationType", (n) -> { this.setNotificationType(n.getEnumValue(NotificationInboxGetResponseItemsNotificationType::forValue)); });
        deserializerMap.put("readAt", (n) -> { this.setReadAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("title", (n) -> { this.setTitle(n.getStringValue()); });
        deserializerMap.put("urgent", (n) -> { this.setUrgent(n.getBooleanValue()); });
        deserializerMap.put("url", (n) -> { this.setUrl(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the hasEmail property value. The hasEmail property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getHasEmail() {
        return this.hasEmail;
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
     * Gets the notificationType property value. The notificationType property
     * @return a {@link NotificationInboxGetResponseItemsNotificationType}
     */
    @jakarta.annotation.Nullable
    public NotificationInboxGetResponseItemsNotificationType getNotificationType() {
        return this.notificationType;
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
     * Gets the title property value. The title property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getTitle() {
        return this.title;
    }
    /**
     * Gets the urgent property value. The urgent property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getUrgent() {
        return this.urgent;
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
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("body", this.getBody());
        writer.writeOffsetDateTimeValue("createdAt", this.getCreatedAt());
        writer.writeBooleanValue("hasEmail", this.getHasEmail());
        writer.writeStringValue("id", this.getId());
        writer.writeEnumValue("notificationType", this.getNotificationType());
        writer.writeOffsetDateTimeValue("readAt", this.getReadAt());
        writer.writeStringValue("title", this.getTitle());
        writer.writeBooleanValue("urgent", this.getUrgent());
        writer.writeStringValue("url", this.getUrl());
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
     * Sets the hasEmail property value. The hasEmail property
     * @param value Value to set for the hasEmail property.
     */
    public void setHasEmail(@jakarta.annotation.Nullable final Boolean value) {
        this.hasEmail = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the notificationType property value. The notificationType property
     * @param value Value to set for the notificationType property.
     */
    public void setNotificationType(@jakarta.annotation.Nullable final NotificationInboxGetResponseItemsNotificationType value) {
        this.notificationType = value;
    }
    /**
     * Sets the readAt property value. The readAt property
     * @param value Value to set for the readAt property.
     */
    public void setReadAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.readAt = value;
    }
    /**
     * Sets the title property value. The title property
     * @param value Value to set for the title property.
     */
    public void setTitle(@jakarta.annotation.Nullable final String value) {
        this.title = value;
    }
    /**
     * Sets the urgent property value. The urgent property
     * @param value Value to set for the urgent property.
     */
    public void setUrgent(@jakarta.annotation.Nullable final Boolean value) {
        this.urgent = value;
    }
    /**
     * Sets the url property value. The url property
     * @param value Value to set for the url property.
     */
    public void setUrl(@jakarta.annotation.Nullable final String value) {
        this.url = value;
    }
}
