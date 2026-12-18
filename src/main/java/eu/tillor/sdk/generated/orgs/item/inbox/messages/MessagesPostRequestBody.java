package eu.tillor.sdk.generated.orgs.item.inbox.messages;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class MessagesPostRequestBody implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The attachmentIds property
     */
    private java.util.List<String> attachmentIds;
    /**
     * The body property
     */
    private String body;
    /**
     * The clientMessageId property
     */
    private UUID clientMessageId;
    /**
     * The forceWhatsAppTemplate property
     */
    private Boolean forceWhatsAppTemplate;
    /**
     * The replyToMessageId property
     */
    private String replyToMessageId;
    /**
     * The sourceLocale property
     */
    private String sourceLocale;
    /**
     * The targetLocale property
     */
    private String targetLocale;
    /**
     * The threadId property
     */
    private String threadId;
    /**
     * The translatedBody property
     */
    private String translatedBody;
    /**
     * Instantiates a new {@link MessagesPostRequestBody} and sets the default values.
     */
    public MessagesPostRequestBody() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link MessagesPostRequestBody}
     */
    @jakarta.annotation.Nonnull
    public static MessagesPostRequestBody createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new MessagesPostRequestBody();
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
     * Gets the attachmentIds property value. The attachmentIds property
     * @return a {@link java.util.List<String>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<String> getAttachmentIds() {
        return this.attachmentIds;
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
     * Gets the clientMessageId property value. The clientMessageId property
     * @return a {@link UUID}
     */
    @jakarta.annotation.Nullable
    public UUID getClientMessageId() {
        return this.clientMessageId;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(9);
        deserializerMap.put("attachmentIds", (n) -> { this.setAttachmentIds(n.getCollectionOfPrimitiveValues(String.class)); });
        deserializerMap.put("body", (n) -> { this.setBody(n.getStringValue()); });
        deserializerMap.put("clientMessageId", (n) -> { this.setClientMessageId(n.getUUIDValue()); });
        deserializerMap.put("forceWhatsAppTemplate", (n) -> { this.setForceWhatsAppTemplate(n.getBooleanValue()); });
        deserializerMap.put("replyToMessageId", (n) -> { this.setReplyToMessageId(n.getStringValue()); });
        deserializerMap.put("sourceLocale", (n) -> { this.setSourceLocale(n.getStringValue()); });
        deserializerMap.put("targetLocale", (n) -> { this.setTargetLocale(n.getStringValue()); });
        deserializerMap.put("threadId", (n) -> { this.setThreadId(n.getStringValue()); });
        deserializerMap.put("translatedBody", (n) -> { this.setTranslatedBody(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the forceWhatsAppTemplate property value. The forceWhatsAppTemplate property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getForceWhatsAppTemplate() {
        return this.forceWhatsAppTemplate;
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
     * Gets the sourceLocale property value. The sourceLocale property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getSourceLocale() {
        return this.sourceLocale;
    }
    /**
     * Gets the targetLocale property value. The targetLocale property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getTargetLocale() {
        return this.targetLocale;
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
     * Gets the translatedBody property value. The translatedBody property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getTranslatedBody() {
        return this.translatedBody;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeCollectionOfPrimitiveValues("attachmentIds", this.getAttachmentIds());
        writer.writeStringValue("body", this.getBody());
        writer.writeUUIDValue("clientMessageId", this.getClientMessageId());
        writer.writeBooleanValue("forceWhatsAppTemplate", this.getForceWhatsAppTemplate());
        writer.writeStringValue("replyToMessageId", this.getReplyToMessageId());
        writer.writeStringValue("sourceLocale", this.getSourceLocale());
        writer.writeStringValue("targetLocale", this.getTargetLocale());
        writer.writeStringValue("threadId", this.getThreadId());
        writer.writeStringValue("translatedBody", this.getTranslatedBody());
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
     * Sets the attachmentIds property value. The attachmentIds property
     * @param value Value to set for the attachmentIds property.
     */
    public void setAttachmentIds(@jakarta.annotation.Nullable final java.util.List<String> value) {
        this.attachmentIds = value;
    }
    /**
     * Sets the body property value. The body property
     * @param value Value to set for the body property.
     */
    public void setBody(@jakarta.annotation.Nullable final String value) {
        this.body = value;
    }
    /**
     * Sets the clientMessageId property value. The clientMessageId property
     * @param value Value to set for the clientMessageId property.
     */
    public void setClientMessageId(@jakarta.annotation.Nullable final UUID value) {
        this.clientMessageId = value;
    }
    /**
     * Sets the forceWhatsAppTemplate property value. The forceWhatsAppTemplate property
     * @param value Value to set for the forceWhatsAppTemplate property.
     */
    public void setForceWhatsAppTemplate(@jakarta.annotation.Nullable final Boolean value) {
        this.forceWhatsAppTemplate = value;
    }
    /**
     * Sets the replyToMessageId property value. The replyToMessageId property
     * @param value Value to set for the replyToMessageId property.
     */
    public void setReplyToMessageId(@jakarta.annotation.Nullable final String value) {
        this.replyToMessageId = value;
    }
    /**
     * Sets the sourceLocale property value. The sourceLocale property
     * @param value Value to set for the sourceLocale property.
     */
    public void setSourceLocale(@jakarta.annotation.Nullable final String value) {
        this.sourceLocale = value;
    }
    /**
     * Sets the targetLocale property value. The targetLocale property
     * @param value Value to set for the targetLocale property.
     */
    public void setTargetLocale(@jakarta.annotation.Nullable final String value) {
        this.targetLocale = value;
    }
    /**
     * Sets the threadId property value. The threadId property
     * @param value Value to set for the threadId property.
     */
    public void setThreadId(@jakarta.annotation.Nullable final String value) {
        this.threadId = value;
    }
    /**
     * Sets the translatedBody property value. The translatedBody property
     * @param value Value to set for the translatedBody property.
     */
    public void setTranslatedBody(@jakarta.annotation.Nullable final String value) {
        this.translatedBody = value;
    }
}
