package eu.tillor.sdk.generated.orgs.item.automationruns;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class AutomationRunsGetResponseItemsInheritedStepsRules implements AdditionalDataHolder, Parsable {
    /**
     * The actual property
     */
    private String actual;
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The expected property
     */
    private String expected;
    /**
     * The field property
     */
    private String field;
    /**
     * The operator property
     */
    private AutomationRunsGetResponseItemsInheritedStepsRulesOperator operator;
    /**
     * The passed property
     */
    private Boolean passed;
    /**
     * Instantiates a new {@link AutomationRunsGetResponseItemsInheritedStepsRules} and sets the default values.
     */
    public AutomationRunsGetResponseItemsInheritedStepsRules() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link AutomationRunsGetResponseItemsInheritedStepsRules}
     */
    @jakarta.annotation.Nonnull
    public static AutomationRunsGetResponseItemsInheritedStepsRules createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new AutomationRunsGetResponseItemsInheritedStepsRules();
    }
    /**
     * Gets the actual property value. The actual property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getActual() {
        return this.actual;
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
     * Gets the expected property value. The expected property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getExpected() {
        return this.expected;
    }
    /**
     * Gets the field property value. The field property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getField() {
        return this.field;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(5);
        deserializerMap.put("actual", (n) -> { this.setActual(n.getStringValue()); });
        deserializerMap.put("expected", (n) -> { this.setExpected(n.getStringValue()); });
        deserializerMap.put("field", (n) -> { this.setField(n.getStringValue()); });
        deserializerMap.put("operator", (n) -> { this.setOperator(n.getEnumValue(AutomationRunsGetResponseItemsInheritedStepsRulesOperator::forValue)); });
        deserializerMap.put("passed", (n) -> { this.setPassed(n.getBooleanValue()); });
        return deserializerMap;
    }
    /**
     * Gets the operator property value. The operator property
     * @return a {@link AutomationRunsGetResponseItemsInheritedStepsRulesOperator}
     */
    @jakarta.annotation.Nullable
    public AutomationRunsGetResponseItemsInheritedStepsRulesOperator getOperator() {
        return this.operator;
    }
    /**
     * Gets the passed property value. The passed property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getPassed() {
        return this.passed;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("actual", this.getActual());
        writer.writeStringValue("expected", this.getExpected());
        writer.writeStringValue("field", this.getField());
        writer.writeEnumValue("operator", this.getOperator());
        writer.writeBooleanValue("passed", this.getPassed());
        writer.writeAdditionalData(eu.tillor.sdk.internal.Json.nodeValues(this.getAdditionalData()));
    }
    /**
     * Sets the actual property value. The actual property
     * @param value Value to set for the actual property.
     */
    public void setActual(@jakarta.annotation.Nullable final String value) {
        this.actual = value;
    }
    /**
     * Sets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @param value Value to set for the AdditionalData property.
     */
    public void setAdditionalData(@jakarta.annotation.Nullable final Map<String, Object> value) {
        this.additionalData = value;
    }
    /**
     * Sets the expected property value. The expected property
     * @param value Value to set for the expected property.
     */
    public void setExpected(@jakarta.annotation.Nullable final String value) {
        this.expected = value;
    }
    /**
     * Sets the field property value. The field property
     * @param value Value to set for the field property.
     */
    public void setField(@jakarta.annotation.Nullable final String value) {
        this.field = value;
    }
    /**
     * Sets the operator property value. The operator property
     * @param value Value to set for the operator property.
     */
    public void setOperator(@jakarta.annotation.Nullable final AutomationRunsGetResponseItemsInheritedStepsRulesOperator value) {
        this.operator = value;
    }
    /**
     * Sets the passed property value. The passed property
     * @param value Value to set for the passed property.
     */
    public void setPassed(@jakarta.annotation.Nullable final Boolean value) {
        this.passed = value;
    }
}
