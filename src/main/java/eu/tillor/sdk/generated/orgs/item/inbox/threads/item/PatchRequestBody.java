package eu.tillor.sdk.generated.orgs.item.inbox.threads.item;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class PatchRequestBody implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The aiAssistantMode property
     */
    private PatchRequestBodyAiAssistantMode aiAssistantMode;
    /**
     * The hasUnread property
     */
    private Boolean hasUnread;
    /**
     * The tagIds property
     */
    private java.util.List<String> tagIds;
    /**
     * Instantiates a new {@link PatchRequestBody} and sets the default values.
     */
    public PatchRequestBody() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link PatchRequestBody}
     */
    @jakarta.annotation.Nonnull
    public static PatchRequestBody createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new PatchRequestBody();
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
     * Gets the aiAssistantMode property value. The aiAssistantMode property
     * @return a {@link PatchRequestBodyAiAssistantMode}
     */
    @jakarta.annotation.Nullable
    public PatchRequestBodyAiAssistantMode getAiAssistantMode() {
        return this.aiAssistantMode;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(3);
        deserializerMap.put("aiAssistantMode", (n) -> { this.setAiAssistantMode(n.getEnumValue(PatchRequestBodyAiAssistantMode::forValue)); });
        deserializerMap.put("hasUnread", (n) -> { this.setHasUnread(n.getBooleanValue()); });
        deserializerMap.put("tagIds", (n) -> { this.setTagIds(n.getCollectionOfPrimitiveValues(String.class)); });
        return deserializerMap;
    }
    /**
     * Gets the hasUnread property value. The hasUnread property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getHasUnread() {
        return this.hasUnread;
    }
    /**
     * Gets the tagIds property value. The tagIds property
     * @return a {@link java.util.List<String>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<String> getTagIds() {
        return this.tagIds;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeEnumValue("aiAssistantMode", this.getAiAssistantMode());
        writer.writeBooleanValue("hasUnread", this.getHasUnread());
        writer.writeCollectionOfPrimitiveValues("tagIds", this.getTagIds());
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
     * Sets the aiAssistantMode property value. The aiAssistantMode property
     * @param value Value to set for the aiAssistantMode property.
     */
    public void setAiAssistantMode(@jakarta.annotation.Nullable final PatchRequestBodyAiAssistantMode value) {
        this.aiAssistantMode = value;
    }
    /**
     * Sets the hasUnread property value. The hasUnread property
     * @param value Value to set for the hasUnread property.
     */
    public void setHasUnread(@jakarta.annotation.Nullable final Boolean value) {
        this.hasUnread = value;
    }
    /**
     * Sets the tagIds property value. The tagIds property
     * @param value Value to set for the tagIds property.
     */
    public void setTagIds(@jakarta.annotation.Nullable final java.util.List<String> value) {
        this.tagIds = value;
    }
}
