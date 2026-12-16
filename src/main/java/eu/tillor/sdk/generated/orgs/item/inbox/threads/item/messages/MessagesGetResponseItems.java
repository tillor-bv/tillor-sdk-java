package eu.tillor.sdk.generated.orgs.item.inbox.threads.item.messages;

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
public class MessagesGetResponseItems implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * Only in the response when the request has `include=attachments`.
     */
    private java.util.List<MessagesGetResponseItemsAttachments> attachments;
    /**
     * The body property
     */
    private String body;
    /**
     * The createdAt property
     */
    private OffsetDateTime createdAt;
    /**
     * The deletedAt property
     */
    private OffsetDateTime deletedAt;
    /**
     * The deliveredAt property
     */
    private OffsetDateTime deliveredAt;
    /**
     * The deliveryErrorMessage property
     */
    private String deliveryErrorMessage;
    /**
     * The direction property
     */
    private MessagesGetResponseItemsDirection direction;
    /**
     * The editedAt property
     */
    private OffsetDateTime editedAt;
    /**
     * The externalMessageId property
     */
    private String externalMessageId;
    /**
     * The failedAt property
     */
    private OffsetDateTime failedAt;
    /**
     * The hasAiSources property
     */
    private Boolean hasAiSources;
    /**
     * The id property
     */
    private String id;
    /**
     * The metadata property
     */
    private Object metadata;
    /**
     * The outboundSenderType property
     */
    private MessagesGetResponseItemsOutboundSenderType outboundSenderType;
    /**
     * The reactions property
     */
    private Object reactions;
    /**
     * The readAt property
     */
    private OffsetDateTime readAt;
    /**
     * Only in the response when the request has `include=replyToMessage`.
     */
    private MessagesGetResponseItemsReplyToMessage replyToMessage;
    /**
     * The replyToMessageId property
     */
    private String replyToMessageId;
    /**
     * The sentAt property
     */
    private OffsetDateTime sentAt;
    /**
     * Only in the response when the request has `include=sentByUser`.
     */
    private MessagesGetResponseItemsSentByUser sentByUser;
    /**
     * The sentByUserId property
     */
    private String sentByUserId;
    /**
     * The threadId property
     */
    private String threadId;
    /**
     * Instantiates a new {@link MessagesGetResponseItems} and sets the default values.
     */
    public MessagesGetResponseItems() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link MessagesGetResponseItems}
     */
    @jakarta.annotation.Nonnull
    public static MessagesGetResponseItems createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new MessagesGetResponseItems();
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
     * Gets the attachments property value. Only in the response when the request has `include=attachments`.
     * @return a {@link java.util.List<MessagesGetResponseItemsAttachments>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<MessagesGetResponseItemsAttachments> getAttachments() {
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
     * Gets the createdAt property value. The createdAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getCreatedAt() {
        return this.createdAt;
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
     * Gets the deliveredAt property value. The deliveredAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getDeliveredAt() {
        return this.deliveredAt;
    }
    /**
     * Gets the deliveryErrorMessage property value. The deliveryErrorMessage property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getDeliveryErrorMessage() {
        return this.deliveryErrorMessage;
    }
    /**
     * Gets the direction property value. The direction property
     * @return a {@link MessagesGetResponseItemsDirection}
     */
    @jakarta.annotation.Nullable
    public MessagesGetResponseItemsDirection getDirection() {
        return this.direction;
    }
    /**
     * Gets the editedAt property value. The editedAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getEditedAt() {
        return this.editedAt;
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
     * Gets the failedAt property value. The failedAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getFailedAt() {
        return this.failedAt;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(22);
        deserializerMap.put("attachments", (n) -> { this.setAttachments(n.getCollectionOfObjectValues(MessagesGetResponseItemsAttachments::createFromDiscriminatorValue)); });
        deserializerMap.put("body", (n) -> { this.setBody(n.getStringValue()); });
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("deletedAt", (n) -> { this.setDeletedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("deliveredAt", (n) -> { this.setDeliveredAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("deliveryErrorMessage", (n) -> { this.setDeliveryErrorMessage(n.getStringValue()); });
        deserializerMap.put("direction", (n) -> { this.setDirection(n.getEnumValue(MessagesGetResponseItemsDirection::forValue)); });
        deserializerMap.put("editedAt", (n) -> { this.setEditedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("externalMessageId", (n) -> { this.setExternalMessageId(n.getStringValue()); });
        deserializerMap.put("failedAt", (n) -> { this.setFailedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("hasAiSources", (n) -> { this.setHasAiSources(n.getBooleanValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("metadata", (n) -> { this.setMetadata(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        deserializerMap.put("outboundSenderType", (n) -> { this.setOutboundSenderType(n.getEnumValue(MessagesGetResponseItemsOutboundSenderType::forValue)); });
        deserializerMap.put("reactions", (n) -> { this.setReactions(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        deserializerMap.put("readAt", (n) -> { this.setReadAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("replyToMessage", (n) -> { this.setReplyToMessage(n.getObjectValue(MessagesGetResponseItemsReplyToMessage::createFromDiscriminatorValue)); });
        deserializerMap.put("replyToMessageId", (n) -> { this.setReplyToMessageId(n.getStringValue()); });
        deserializerMap.put("sentAt", (n) -> { this.setSentAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("sentByUser", (n) -> { this.setSentByUser(n.getObjectValue(MessagesGetResponseItemsSentByUser::createFromDiscriminatorValue)); });
        deserializerMap.put("sentByUserId", (n) -> { this.setSentByUserId(n.getStringValue()); });
        deserializerMap.put("threadId", (n) -> { this.setThreadId(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the hasAiSources property value. The hasAiSources property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getHasAiSources() {
        return this.hasAiSources;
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
     * Gets the metadata property value. The metadata property
     * @return a {@link Object}: a Map, List, String, Number, Boolean or null
     */
    @jakarta.annotation.Nullable
    public Object getMetadata() {
        return this.metadata;
    }
    /**
     * Gets the outboundSenderType property value. The outboundSenderType property
     * @return a {@link MessagesGetResponseItemsOutboundSenderType}
     */
    @jakarta.annotation.Nullable
    public MessagesGetResponseItemsOutboundSenderType getOutboundSenderType() {
        return this.outboundSenderType;
    }
    /**
     * Gets the reactions property value. The reactions property
     * @return a {@link Object}: a Map, List, String, Number, Boolean or null
     */
    @jakarta.annotation.Nullable
    public Object getReactions() {
        return this.reactions;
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
     * Gets the replyToMessage property value. Only in the response when the request has `include=replyToMessage`.
     * @return a {@link MessagesGetResponseItemsReplyToMessage}
     */
    @jakarta.annotation.Nullable
    public MessagesGetResponseItemsReplyToMessage getReplyToMessage() {
        return this.replyToMessage;
    }
    /**
     * Gets the replyToMessageId property value. The replyToMessageId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getReplyToMessageId() {
        return this.replyToMessageId;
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
     * Gets the sentByUser property value. Only in the response when the request has `include=sentByUser`.
     * @return a {@link MessagesGetResponseItemsSentByUser}
     */
    @jakarta.annotation.Nullable
    public MessagesGetResponseItemsSentByUser getSentByUser() {
        return this.sentByUser;
    }
    /**
     * Gets the sentByUserId property value. The sentByUserId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getSentByUserId() {
        return this.sentByUserId;
    }
    /**
     * Gets the threadId property value. The threadId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getThreadId() {
        return this.threadId;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeCollectionOfObjectValues("attachments", this.getAttachments());
        writer.writeStringValue("body", this.getBody());
        writer.writeOffsetDateTimeValue("createdAt", this.getCreatedAt());
        writer.writeOffsetDateTimeValue("deletedAt", this.getDeletedAt());
        writer.writeOffsetDateTimeValue("deliveredAt", this.getDeliveredAt());
        writer.writeStringValue("deliveryErrorMessage", this.getDeliveryErrorMessage());
        writer.writeEnumValue("direction", this.getDirection());
        writer.writeOffsetDateTimeValue("editedAt", this.getEditedAt());
        writer.writeStringValue("externalMessageId", this.getExternalMessageId());
        writer.writeOffsetDateTimeValue("failedAt", this.getFailedAt());
        writer.writeBooleanValue("hasAiSources", this.getHasAiSources());
        writer.writeStringValue("id", this.getId());
        writer.writeObjectValue("metadata", eu.tillor.sdk.internal.Json.toNode(this.getMetadata()));
        writer.writeEnumValue("outboundSenderType", this.getOutboundSenderType());
        writer.writeObjectValue("reactions", eu.tillor.sdk.internal.Json.toNode(this.getReactions()));
        writer.writeOffsetDateTimeValue("readAt", this.getReadAt());
        writer.writeObjectValue("replyToMessage", this.getReplyToMessage());
        writer.writeStringValue("replyToMessageId", this.getReplyToMessageId());
        writer.writeOffsetDateTimeValue("sentAt", this.getSentAt());
        writer.writeObjectValue("sentByUser", this.getSentByUser());
        writer.writeStringValue("sentByUserId", this.getSentByUserId());
        writer.writeStringValue("threadId", this.getThreadId());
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
     * Sets the attachments property value. Only in the response when the request has `include=attachments`.
     * @param value Value to set for the attachments property.
     */
    public void setAttachments(@jakarta.annotation.Nullable final java.util.List<MessagesGetResponseItemsAttachments> value) {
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
     * Sets the createdAt property value. The createdAt property
     * @param value Value to set for the createdAt property.
     */
    public void setCreatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.createdAt = value;
    }
    /**
     * Sets the deletedAt property value. The deletedAt property
     * @param value Value to set for the deletedAt property.
     */
    public void setDeletedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.deletedAt = value;
    }
    /**
     * Sets the deliveredAt property value. The deliveredAt property
     * @param value Value to set for the deliveredAt property.
     */
    public void setDeliveredAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.deliveredAt = value;
    }
    /**
     * Sets the deliveryErrorMessage property value. The deliveryErrorMessage property
     * @param value Value to set for the deliveryErrorMessage property.
     */
    public void setDeliveryErrorMessage(@jakarta.annotation.Nullable final String value) {
        this.deliveryErrorMessage = value;
    }
    /**
     * Sets the direction property value. The direction property
     * @param value Value to set for the direction property.
     */
    public void setDirection(@jakarta.annotation.Nullable final MessagesGetResponseItemsDirection value) {
        this.direction = value;
    }
    /**
     * Sets the editedAt property value. The editedAt property
     * @param value Value to set for the editedAt property.
     */
    public void setEditedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.editedAt = value;
    }
    /**
     * Sets the externalMessageId property value. The externalMessageId property
     * @param value Value to set for the externalMessageId property.
     */
    public void setExternalMessageId(@jakarta.annotation.Nullable final String value) {
        this.externalMessageId = value;
    }
    /**
     * Sets the failedAt property value. The failedAt property
     * @param value Value to set for the failedAt property.
     */
    public void setFailedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.failedAt = value;
    }
    /**
     * Sets the hasAiSources property value. The hasAiSources property
     * @param value Value to set for the hasAiSources property.
     */
    public void setHasAiSources(@jakarta.annotation.Nullable final Boolean value) {
        this.hasAiSources = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the metadata property value. The metadata property
     * @param value Value to set for the metadata property.
     */
    public void setMetadata(@jakarta.annotation.Nullable final Object value) {
        this.metadata = value;
    }
    /**
     * Sets the outboundSenderType property value. The outboundSenderType property
     * @param value Value to set for the outboundSenderType property.
     */
    public void setOutboundSenderType(@jakarta.annotation.Nullable final MessagesGetResponseItemsOutboundSenderType value) {
        this.outboundSenderType = value;
    }
    /**
     * Sets the reactions property value. The reactions property
     * @param value Value to set for the reactions property.
     */
    public void setReactions(@jakarta.annotation.Nullable final Object value) {
        this.reactions = value;
    }
    /**
     * Sets the readAt property value. The readAt property
     * @param value Value to set for the readAt property.
     */
    public void setReadAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.readAt = value;
    }
    /**
     * Sets the replyToMessage property value. Only in the response when the request has `include=replyToMessage`.
     * @param value Value to set for the replyToMessage property.
     */
    public void setReplyToMessage(@jakarta.annotation.Nullable final MessagesGetResponseItemsReplyToMessage value) {
        this.replyToMessage = value;
    }
    /**
     * Sets the replyToMessageId property value. The replyToMessageId property
     * @param value Value to set for the replyToMessageId property.
     */
    public void setReplyToMessageId(@jakarta.annotation.Nullable final String value) {
        this.replyToMessageId = value;
    }
    /**
     * Sets the sentAt property value. The sentAt property
     * @param value Value to set for the sentAt property.
     */
    public void setSentAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.sentAt = value;
    }
    /**
     * Sets the sentByUser property value. Only in the response when the request has `include=sentByUser`.
     * @param value Value to set for the sentByUser property.
     */
    public void setSentByUser(@jakarta.annotation.Nullable final MessagesGetResponseItemsSentByUser value) {
        this.sentByUser = value;
    }
    /**
     * Sets the sentByUserId property value. The sentByUserId property
     * @param value Value to set for the sentByUserId property.
     */
    public void setSentByUserId(@jakarta.annotation.Nullable final String value) {
        this.sentByUserId = value;
    }
    /**
     * Sets the threadId property value. The threadId property
     * @param value Value to set for the threadId property.
     */
    public void setThreadId(@jakarta.annotation.Nullable final String value) {
        this.threadId = value;
    }
}
