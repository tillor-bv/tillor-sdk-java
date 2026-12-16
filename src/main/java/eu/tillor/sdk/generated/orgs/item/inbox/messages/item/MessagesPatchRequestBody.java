package eu.tillor.sdk.generated.orgs.item.inbox.messages.item;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class MessagesPatchRequestBody implements AdditionalDataHolder, Parsable {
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
     * The sourceLocale property
     */
    private String sourceLocale;
    /**
     * The targetLocale property
     */
    private String targetLocale;
    /**
     * The translatedBody property
     */
    private String translatedBody;
    /**
     * Instantiates a new {@link MessagesPatchRequestBody} and sets the default values.
     */
    public MessagesPatchRequestBody() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link MessagesPatchRequestBody}
     */
    @jakarta.annotation.Nonnull
    public static MessagesPatchRequestBody createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new MessagesPatchRequestBody();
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
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(5);
        deserializerMap.put("attachmentIds", (n) -> { this.setAttachmentIds(n.getCollectionOfPrimitiveValues(String.class)); });
        deserializerMap.put("body", (n) -> { this.setBody(n.getStringValue()); });
        deserializerMap.put("sourceLocale", (n) -> { this.setSourceLocale(n.getStringValue()); });
        deserializerMap.put("targetLocale", (n) -> { this.setTargetLocale(n.getStringValue()); });
        deserializerMap.put("translatedBody", (n) -> { this.setTranslatedBody(n.getStringValue()); });
        return deserializerMap;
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
        writer.writeStringValue("sourceLocale", this.getSourceLocale());
        writer.writeStringValue("targetLocale", this.getTargetLocale());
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
     * Sets the translatedBody property value. The translatedBody property
     * @param value Value to set for the translatedBody property.
     */
    public void setTranslatedBody(@jakarta.annotation.Nullable final String value) {
        this.translatedBody = value;
    }
}
