package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class CustomFieldDefinitionConfigFieldsGroupForCustomFieldDefinitionConfigFieldsRulesMember2 implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The kind property
     */
    private String kind;
    /**
     * The message property
     */
    private String message;
    /**
     * The offset property
     */
    private CustomFieldDefinitionConfigFieldsGroupForCustomFieldDefinitionConfigFieldsRulesMember2Offset offset;
    /**
     * The operator property
     */
    private CustomFieldDefinitionConfigFieldsGroupForCustomFieldDefinitionConfigFieldsRulesMember2Operator operator;
    /**
     * The path property
     */
    private String path;
    /**
     * Instantiates a new {@link CustomFieldDefinitionConfigFieldsGroupForCustomFieldDefinitionConfigFieldsRulesMember2} and sets the default values.
     */
    public CustomFieldDefinitionConfigFieldsGroupForCustomFieldDefinitionConfigFieldsRulesMember2() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CustomFieldDefinitionConfigFieldsGroupForCustomFieldDefinitionConfigFieldsRulesMember2}
     */
    @jakarta.annotation.Nonnull
    public static CustomFieldDefinitionConfigFieldsGroupForCustomFieldDefinitionConfigFieldsRulesMember2 createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CustomFieldDefinitionConfigFieldsGroupForCustomFieldDefinitionConfigFieldsRulesMember2();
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
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(5);
        deserializerMap.put("kind", (n) -> { this.setKind(n.getStringValue()); });
        deserializerMap.put("message", (n) -> { this.setMessage(n.getStringValue()); });
        deserializerMap.put("offset", (n) -> { this.setOffset(n.getObjectValue(CustomFieldDefinitionConfigFieldsGroupForCustomFieldDefinitionConfigFieldsRulesMember2Offset::createFromDiscriminatorValue)); });
        deserializerMap.put("operator", (n) -> { this.setOperator(n.getEnumValue(CustomFieldDefinitionConfigFieldsGroupForCustomFieldDefinitionConfigFieldsRulesMember2Operator::forValue)); });
        deserializerMap.put("path", (n) -> { this.setPath(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the kind property value. The kind property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getKind() {
        return this.kind;
    }
    /**
     * Gets the message property value. The message property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getMessage() {
        return this.message;
    }
    /**
     * Gets the offset property value. The offset property
     * @return a {@link CustomFieldDefinitionConfigFieldsGroupForCustomFieldDefinitionConfigFieldsRulesMember2Offset}
     */
    @jakarta.annotation.Nullable
    public CustomFieldDefinitionConfigFieldsGroupForCustomFieldDefinitionConfigFieldsRulesMember2Offset getOffset() {
        return this.offset;
    }
    /**
     * Gets the operator property value. The operator property
     * @return a {@link CustomFieldDefinitionConfigFieldsGroupForCustomFieldDefinitionConfigFieldsRulesMember2Operator}
     */
    @jakarta.annotation.Nullable
    public CustomFieldDefinitionConfigFieldsGroupForCustomFieldDefinitionConfigFieldsRulesMember2Operator getOperator() {
        return this.operator;
    }
    /**
     * Gets the path property value. The path property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getPath() {
        return this.path;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("kind", this.getKind());
        writer.writeStringValue("message", this.getMessage());
        writer.writeObjectValue("offset", this.getOffset());
        writer.writeEnumValue("operator", this.getOperator());
        writer.writeStringValue("path", this.getPath());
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
     * Sets the kind property value. The kind property
     * @param value Value to set for the kind property.
     */
    public void setKind(@jakarta.annotation.Nullable final String value) {
        this.kind = value;
    }
    /**
     * Sets the message property value. The message property
     * @param value Value to set for the message property.
     */
    public void setMessage(@jakarta.annotation.Nullable final String value) {
        this.message = value;
    }
    /**
     * Sets the offset property value. The offset property
     * @param value Value to set for the offset property.
     */
    public void setOffset(@jakarta.annotation.Nullable final CustomFieldDefinitionConfigFieldsGroupForCustomFieldDefinitionConfigFieldsRulesMember2Offset value) {
        this.offset = value;
    }
    /**
     * Sets the operator property value. The operator property
     * @param value Value to set for the operator property.
     */
    public void setOperator(@jakarta.annotation.Nullable final CustomFieldDefinitionConfigFieldsGroupForCustomFieldDefinitionConfigFieldsRulesMember2Operator value) {
        this.operator = value;
    }
    /**
     * Sets the path property value. The path property
     * @param value Value to set for the path property.
     */
    public void setPath(@jakarta.annotation.Nullable final String value) {
        this.path = value;
    }
}
