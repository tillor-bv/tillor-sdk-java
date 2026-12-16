package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class CustomFieldDefinitionConfigFieldsGroupForCustomFieldDefinitionConfigFieldsRulesMember2Offset implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The amount property
     */
    private Double amount;
    /**
     * The unit property
     */
    private CustomFieldDefinitionConfigFieldsGroupForCustomFieldDefinitionConfigFieldsRulesMember2OffsetUnit unit;
    /**
     * Instantiates a new {@link CustomFieldDefinitionConfigFieldsGroupForCustomFieldDefinitionConfigFieldsRulesMember2Offset} and sets the default values.
     */
    public CustomFieldDefinitionConfigFieldsGroupForCustomFieldDefinitionConfigFieldsRulesMember2Offset() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CustomFieldDefinitionConfigFieldsGroupForCustomFieldDefinitionConfigFieldsRulesMember2Offset}
     */
    @jakarta.annotation.Nonnull
    public static CustomFieldDefinitionConfigFieldsGroupForCustomFieldDefinitionConfigFieldsRulesMember2Offset createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CustomFieldDefinitionConfigFieldsGroupForCustomFieldDefinitionConfigFieldsRulesMember2Offset();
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
     * Gets the amount property value. The amount property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getAmount() {
        return this.amount;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(2);
        deserializerMap.put("amount", (n) -> { this.setAmount(n.getDoubleValue()); });
        deserializerMap.put("unit", (n) -> { this.setUnit(n.getEnumValue(CustomFieldDefinitionConfigFieldsGroupForCustomFieldDefinitionConfigFieldsRulesMember2OffsetUnit::forValue)); });
        return deserializerMap;
    }
    /**
     * Gets the unit property value. The unit property
     * @return a {@link CustomFieldDefinitionConfigFieldsGroupForCustomFieldDefinitionConfigFieldsRulesMember2OffsetUnit}
     */
    @jakarta.annotation.Nullable
    public CustomFieldDefinitionConfigFieldsGroupForCustomFieldDefinitionConfigFieldsRulesMember2OffsetUnit getUnit() {
        return this.unit;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeDoubleValue("amount", this.getAmount());
        writer.writeEnumValue("unit", this.getUnit());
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
     * Sets the amount property value. The amount property
     * @param value Value to set for the amount property.
     */
    public void setAmount(@jakarta.annotation.Nullable final Double value) {
        this.amount = value;
    }
    /**
     * Sets the unit property value. The unit property
     * @param value Value to set for the unit property.
     */
    public void setUnit(@jakarta.annotation.Nullable final CustomFieldDefinitionConfigFieldsGroupForCustomFieldDefinitionConfigFieldsRulesMember2OffsetUnit value) {
        this.unit = value;
    }
}
