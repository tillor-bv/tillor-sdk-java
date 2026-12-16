package eu.tillor.sdk.generated.orgs.item.inbox.tags;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class TagsPostRequestBody implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The aiCanApply property
     */
    private Boolean aiCanApply;
    /**
     * The color property
     */
    private TagsPostRequestBodyColor color;
    /**
     * The name property
     */
    private String name;
    /**
     * Instantiates a new {@link TagsPostRequestBody} and sets the default values.
     */
    public TagsPostRequestBody() {
        this.setAdditionalData(new HashMap<>());
        this.setAiCanApply(false);
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link TagsPostRequestBody}
     */
    @jakarta.annotation.Nonnull
    public static TagsPostRequestBody createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new TagsPostRequestBody();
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
     * Gets the aiCanApply property value. The aiCanApply property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getAiCanApply() {
        return this.aiCanApply;
    }
    /**
     * Gets the color property value. The color property
     * @return a {@link TagsPostRequestBodyColor}
     */
    @jakarta.annotation.Nullable
    public TagsPostRequestBodyColor getColor() {
        return this.color;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(3);
        deserializerMap.put("aiCanApply", (n) -> { this.setAiCanApply(n.getBooleanValue()); });
        deserializerMap.put("color", (n) -> { this.setColor(n.getEnumValue(TagsPostRequestBodyColor::forValue)); });
        deserializerMap.put("name", (n) -> { this.setName(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the name property value. The name property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getName() {
        return this.name;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeBooleanValue("aiCanApply", this.getAiCanApply());
        writer.writeEnumValue("color", this.getColor());
        writer.writeStringValue("name", this.getName());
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
     * Sets the aiCanApply property value. The aiCanApply property
     * @param value Value to set for the aiCanApply property.
     */
    public void setAiCanApply(@jakarta.annotation.Nullable final Boolean value) {
        this.aiCanApply = value;
    }
    /**
     * Sets the color property value. The color property
     * @param value Value to set for the color property.
     */
    public void setColor(@jakarta.annotation.Nullable final TagsPostRequestBodyColor value) {
        this.color = value;
    }
    /**
     * Sets the name property value. The name property
     * @param value Value to set for the name property.
     */
    public void setName(@jakarta.annotation.Nullable final String value) {
        this.name = value;
    }
}
