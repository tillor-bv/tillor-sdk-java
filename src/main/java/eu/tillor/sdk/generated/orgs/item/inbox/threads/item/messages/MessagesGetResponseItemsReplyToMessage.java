package eu.tillor.sdk.generated.orgs.item.inbox.threads.item.messages;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * Only in the response when the request has `include=replyToMessage`.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class MessagesGetResponseItemsReplyToMessage implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The attachments property
     */
    private java.util.List<MessagesGetResponseItemsReplyToMessageAttachments> attachments;
    /**
     * The body property
     */
    private String body;
    /**
     * The deletedAt property
     */
    private OffsetDateTime deletedAt;
    /**
     * The direction property
     */
    private MessagesGetResponseItemsReplyToMessageDirection direction;
    /**
     * The id property
     */
    private String id;
    /**
     * The outboundSenderType property
     */
    private MessagesGetResponseItemsReplyToMessageOutboundSenderType outboundSenderType;
    /**
     * The sentByUser property
     */
    private MessagesGetResponseItemsReplyToMessageSentByUser sentByUser;
    /**
     * Instantiates a new {@link MessagesGetResponseItemsReplyToMessage} and sets the default values.
     */
    public MessagesGetResponseItemsReplyToMessage() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link MessagesGetResponseItemsReplyToMessage}
     */
    @jakarta.annotation.Nonnull
    public static MessagesGetResponseItemsReplyToMessage createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new MessagesGetResponseItemsReplyToMessage();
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
     * @return a {@link java.util.List<MessagesGetResponseItemsReplyToMessageAttachments>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<MessagesGetResponseItemsReplyToMessageAttachments> getAttachments() {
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
     * Gets the deletedAt property value. The deletedAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getDeletedAt() {
        return this.deletedAt;
    }
    /**
     * Gets the direction property value. The direction property
     * @return a {@link MessagesGetResponseItemsReplyToMessageDirection}
     */
    @jakarta.annotation.Nullable
    public MessagesGetResponseItemsReplyToMessageDirection getDirection() {
        return this.direction;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(7);
        deserializerMap.put("attachments", (n) -> { this.setAttachments(n.getCollectionOfObjectValues(MessagesGetResponseItemsReplyToMessageAttachments::createFromDiscriminatorValue)); });
        deserializerMap.put("body", (n) -> { this.setBody(n.getStringValue()); });
        deserializerMap.put("deletedAt", (n) -> { this.setDeletedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("direction", (n) -> { this.setDirection(n.getEnumValue(MessagesGetResponseItemsReplyToMessageDirection::forValue)); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("outboundSenderType", (n) -> { this.setOutboundSenderType(n.getEnumValue(MessagesGetResponseItemsReplyToMessageOutboundSenderType::forValue)); });
        deserializerMap.put("sentByUser", (n) -> { this.setSentByUser(n.getObjectValue(MessagesGetResponseItemsReplyToMessageSentByUser::createFromDiscriminatorValue)); });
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
     * Gets the outboundSenderType property value. The outboundSenderType property
     * @return a {@link MessagesGetResponseItemsReplyToMessageOutboundSenderType}
     */
    @jakarta.annotation.Nullable
    public MessagesGetResponseItemsReplyToMessageOutboundSenderType getOutboundSenderType() {
        return this.outboundSenderType;
    }
    /**
     * Gets the sentByUser property value. The sentByUser property
     * @return a {@link MessagesGetResponseItemsReplyToMessageSentByUser}
     */
    @jakarta.annotation.Nullable
    public MessagesGetResponseItemsReplyToMessageSentByUser getSentByUser() {
        return this.sentByUser;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeCollectionOfObjectValues("attachments", this.getAttachments());
        writer.writeStringValue("body", this.getBody());
        writer.writeOffsetDateTimeValue("deletedAt", this.getDeletedAt());
        writer.writeEnumValue("direction", this.getDirection());
        writer.writeStringValue("id", this.getId());
        writer.writeEnumValue("outboundSenderType", this.getOutboundSenderType());
        writer.writeObjectValue("sentByUser", this.getSentByUser());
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
    public void setAttachments(@jakarta.annotation.Nullable final java.util.List<MessagesGetResponseItemsReplyToMessageAttachments> value) {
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
     * Sets the deletedAt property value. The deletedAt property
     * @param value Value to set for the deletedAt property.
     */
    public void setDeletedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.deletedAt = value;
    }
    /**
     * Sets the direction property value. The direction property
     * @param value Value to set for the direction property.
     */
    public void setDirection(@jakarta.annotation.Nullable final MessagesGetResponseItemsReplyToMessageDirection value) {
        this.direction = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the outboundSenderType property value. The outboundSenderType property
     * @param value Value to set for the outboundSenderType property.
     */
    public void setOutboundSenderType(@jakarta.annotation.Nullable final MessagesGetResponseItemsReplyToMessageOutboundSenderType value) {
        this.outboundSenderType = value;
    }
    /**
     * Sets the sentByUser property value. The sentByUser property
     * @param value Value to set for the sentByUser property.
     */
    public void setSentByUser(@jakarta.annotation.Nullable final MessagesGetResponseItemsReplyToMessageSentByUser value) {
        this.sentByUser = value;
    }
}
