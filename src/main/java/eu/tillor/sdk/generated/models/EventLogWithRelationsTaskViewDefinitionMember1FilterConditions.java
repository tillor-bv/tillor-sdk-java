package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class EventLogWithRelationsTaskViewDefinitionMember1FilterConditions implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The field property
     */
    private EventLogWithRelationsTaskViewDefinitionMember1FilterConditionsField field;
    /**
     * The from property
     */
    private OffsetDateTime from;
    /**
     * The operator property
     */
    private EventLogWithRelationsTaskViewDefinitionMember1FilterConditionsOperator operator;
    /**
     * The preset property
     */
    private EventLogWithRelationsTaskViewDefinitionMember1FilterConditionsPreset preset;
    /**
     * The to property
     */
    private OffsetDateTime to;
    /**
     * The value property
     */
    private String value;
    /**
     * The values property
     */
    private java.util.List<String> values;
    /**
     * Instantiates a new {@link EventLogWithRelationsTaskViewDefinitionMember1FilterConditions} and sets the default values.
     */
    public EventLogWithRelationsTaskViewDefinitionMember1FilterConditions() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link EventLogWithRelationsTaskViewDefinitionMember1FilterConditions}
     */
    @jakarta.annotation.Nonnull
    public static EventLogWithRelationsTaskViewDefinitionMember1FilterConditions createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new EventLogWithRelationsTaskViewDefinitionMember1FilterConditions();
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
     * Gets the field property value. The field property
     * @return a {@link EventLogWithRelationsTaskViewDefinitionMember1FilterConditionsField}
     */
    @jakarta.annotation.Nullable
    public EventLogWithRelationsTaskViewDefinitionMember1FilterConditionsField getField() {
        return this.field;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(7);
        deserializerMap.put("field", (n) -> { this.setField(n.getEnumValue(EventLogWithRelationsTaskViewDefinitionMember1FilterConditionsField::forValue)); });
        deserializerMap.put("from", (n) -> { this.setFrom(n.getOffsetDateTimeValue()); });
        deserializerMap.put("operator", (n) -> { this.setOperator(n.getEnumValue(EventLogWithRelationsTaskViewDefinitionMember1FilterConditionsOperator::forValue)); });
        deserializerMap.put("preset", (n) -> { this.setPreset(n.getEnumValue(EventLogWithRelationsTaskViewDefinitionMember1FilterConditionsPreset::forValue)); });
        deserializerMap.put("to", (n) -> { this.setTo(n.getOffsetDateTimeValue()); });
        deserializerMap.put("value", (n) -> { this.setValue(n.getStringValue()); });
        deserializerMap.put("values", (n) -> { this.setValues(n.getCollectionOfPrimitiveValues(String.class)); });
        return deserializerMap;
    }
    /**
     * Gets the from property value. The from property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getFrom() {
        return this.from;
    }
    /**
     * Gets the operator property value. The operator property
     * @return a {@link EventLogWithRelationsTaskViewDefinitionMember1FilterConditionsOperator}
     */
    @jakarta.annotation.Nullable
    public EventLogWithRelationsTaskViewDefinitionMember1FilterConditionsOperator getOperator() {
        return this.operator;
    }
    /**
     * Gets the preset property value. The preset property
     * @return a {@link EventLogWithRelationsTaskViewDefinitionMember1FilterConditionsPreset}
     */
    @jakarta.annotation.Nullable
    public EventLogWithRelationsTaskViewDefinitionMember1FilterConditionsPreset getPreset() {
        return this.preset;
    }
    /**
     * Gets the to property value. The to property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getTo() {
        return this.to;
    }
    /**
     * Gets the value property value. The value property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getValue() {
        return this.value;
    }
    /**
     * Gets the values property value. The values property
     * @return a {@link java.util.List<String>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<String> getValues() {
        return this.values;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeEnumValue("field", this.getField());
        writer.writeOffsetDateTimeValue("from", this.getFrom());
        writer.writeEnumValue("operator", this.getOperator());
        writer.writeEnumValue("preset", this.getPreset());
        writer.writeOffsetDateTimeValue("to", this.getTo());
        writer.writeStringValue("value", this.getValue());
        writer.writeCollectionOfPrimitiveValues("values", this.getValues());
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
     * Sets the field property value. The field property
     * @param value Value to set for the field property.
     */
    public void setField(@jakarta.annotation.Nullable final EventLogWithRelationsTaskViewDefinitionMember1FilterConditionsField value) {
        this.field = value;
    }
    /**
     * Sets the from property value. The from property
     * @param value Value to set for the from property.
     */
    public void setFrom(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.from = value;
    }
    /**
     * Sets the operator property value. The operator property
     * @param value Value to set for the operator property.
     */
    public void setOperator(@jakarta.annotation.Nullable final EventLogWithRelationsTaskViewDefinitionMember1FilterConditionsOperator value) {
        this.operator = value;
    }
    /**
     * Sets the preset property value. The preset property
     * @param value Value to set for the preset property.
     */
    public void setPreset(@jakarta.annotation.Nullable final EventLogWithRelationsTaskViewDefinitionMember1FilterConditionsPreset value) {
        this.preset = value;
    }
    /**
     * Sets the to property value. The to property
     * @param value Value to set for the to property.
     */
    public void setTo(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.to = value;
    }
    /**
     * Sets the value property value. The value property
     * @param value Value to set for the value property.
     */
    public void setValue(@jakarta.annotation.Nullable final String value) {
        this.value = value;
    }
    /**
     * Sets the values property value. The values property
     * @param value Value to set for the values property.
     */
    public void setValues(@jakarta.annotation.Nullable final java.util.List<String> value) {
        this.values = value;
    }
}
