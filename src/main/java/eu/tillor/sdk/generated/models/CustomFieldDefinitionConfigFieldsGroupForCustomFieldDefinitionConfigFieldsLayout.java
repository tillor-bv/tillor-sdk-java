package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class CustomFieldDefinitionConfigFieldsGroupForCustomFieldDefinitionConfigFieldsLayout implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The anchor property
     */
    private String anchor;
    /**
     * The position property
     */
    private CustomFieldDefinitionConfigFieldsGroupForCustomFieldDefinitionConfigFieldsLayoutPosition position;
    /**
     * The span property
     */
    private Double span;
    /**
     * The width property
     */
    private CustomFieldDefinitionConfigFieldsGroupForCustomFieldDefinitionConfigFieldsLayoutWidth width;
    /**
     * Instantiates a new {@link CustomFieldDefinitionConfigFieldsGroupForCustomFieldDefinitionConfigFieldsLayout} and sets the default values.
     */
    public CustomFieldDefinitionConfigFieldsGroupForCustomFieldDefinitionConfigFieldsLayout() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CustomFieldDefinitionConfigFieldsGroupForCustomFieldDefinitionConfigFieldsLayout}
     */
    @jakarta.annotation.Nonnull
    public static CustomFieldDefinitionConfigFieldsGroupForCustomFieldDefinitionConfigFieldsLayout createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CustomFieldDefinitionConfigFieldsGroupForCustomFieldDefinitionConfigFieldsLayout();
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
     * Gets the anchor property value. The anchor property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getAnchor() {
        return this.anchor;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(4);
        deserializerMap.put("anchor", (n) -> { this.setAnchor(n.getStringValue()); });
        deserializerMap.put("position", (n) -> { this.setPosition(n.getEnumValue(CustomFieldDefinitionConfigFieldsGroupForCustomFieldDefinitionConfigFieldsLayoutPosition::forValue)); });
        deserializerMap.put("span", (n) -> { this.setSpan(n.getDoubleValue()); });
        deserializerMap.put("width", (n) -> { this.setWidth(n.getEnumValue(CustomFieldDefinitionConfigFieldsGroupForCustomFieldDefinitionConfigFieldsLayoutWidth::forValue)); });
        return deserializerMap;
    }
    /**
     * Gets the position property value. The position property
     * @return a {@link CustomFieldDefinitionConfigFieldsGroupForCustomFieldDefinitionConfigFieldsLayoutPosition}
     */
    @jakarta.annotation.Nullable
    public CustomFieldDefinitionConfigFieldsGroupForCustomFieldDefinitionConfigFieldsLayoutPosition getPosition() {
        return this.position;
    }
    /**
     * Gets the span property value. The span property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getSpan() {
        return this.span;
    }
    /**
     * Gets the width property value. The width property
     * @return a {@link CustomFieldDefinitionConfigFieldsGroupForCustomFieldDefinitionConfigFieldsLayoutWidth}
     */
    @jakarta.annotation.Nullable
    public CustomFieldDefinitionConfigFieldsGroupForCustomFieldDefinitionConfigFieldsLayoutWidth getWidth() {
        return this.width;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("anchor", this.getAnchor());
        writer.writeEnumValue("position", this.getPosition());
        writer.writeDoubleValue("span", this.getSpan());
        writer.writeEnumValue("width", this.getWidth());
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
     * Sets the anchor property value. The anchor property
     * @param value Value to set for the anchor property.
     */
    public void setAnchor(@jakarta.annotation.Nullable final String value) {
        this.anchor = value;
    }
    /**
     * Sets the position property value. The position property
     * @param value Value to set for the position property.
     */
    public void setPosition(@jakarta.annotation.Nullable final CustomFieldDefinitionConfigFieldsGroupForCustomFieldDefinitionConfigFieldsLayoutPosition value) {
        this.position = value;
    }
    /**
     * Sets the span property value. The span property
     * @param value Value to set for the span property.
     */
    public void setSpan(@jakarta.annotation.Nullable final Double value) {
        this.span = value;
    }
    /**
     * Sets the width property value. The width property
     * @param value Value to set for the width property.
     */
    public void setWidth(@jakarta.annotation.Nullable final CustomFieldDefinitionConfigFieldsGroupForCustomFieldDefinitionConfigFieldsLayoutWidth value) {
        this.width = value;
    }
}
