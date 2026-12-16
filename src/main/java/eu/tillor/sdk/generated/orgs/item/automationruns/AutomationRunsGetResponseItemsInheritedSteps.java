package eu.tillor.sdk.generated.orgs.item.automationruns;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class AutomationRunsGetResponseItemsInheritedSteps implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The at property
     */
    private String at;
    /**
     * The branch property
     */
    private String branch;
    /**
     * The error property
     */
    private String error;
    /**
     * The forked property
     */
    private Boolean forked;
    /**
     * The missingVariables property
     */
    private java.util.List<String> missingVariables;
    /**
     * The nodeId property
     */
    private String nodeId;
    /**
     * The payload property
     */
    private AutomationRunsGetResponseItemsInheritedStepsPayload payload;
    /**
     * The rules property
     */
    private java.util.List<AutomationRunsGetResponseItemsInheritedStepsRules> rules;
    /**
     * The status property
     */
    private AutomationRunsGetResponseItemsInheritedStepsStatus status;
    /**
     * The traceId property
     */
    private String traceId;
    /**
     * The triggerRunId property
     */
    private String triggerRunId;
    /**
     * The type property
     */
    private AutomationRunsGetResponseItemsInheritedStepsType type;
    /**
     * The values property
     */
    private AutomationRunsGetResponseItemsInheritedStepsValues values;
    /**
     * Instantiates a new {@link AutomationRunsGetResponseItemsInheritedSteps} and sets the default values.
     */
    public AutomationRunsGetResponseItemsInheritedSteps() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link AutomationRunsGetResponseItemsInheritedSteps}
     */
    @jakarta.annotation.Nonnull
    public static AutomationRunsGetResponseItemsInheritedSteps createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new AutomationRunsGetResponseItemsInheritedSteps();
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
     * Gets the at property value. The at property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getAt() {
        return this.at;
    }
    /**
     * Gets the branch property value. The branch property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getBranch() {
        return this.branch;
    }
    /**
     * Gets the error property value. The error property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getError() {
        return this.error;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(13);
        deserializerMap.put("at", (n) -> { this.setAt(n.getStringValue()); });
        deserializerMap.put("branch", (n) -> { this.setBranch(n.getStringValue()); });
        deserializerMap.put("error", (n) -> { this.setError(n.getStringValue()); });
        deserializerMap.put("forked", (n) -> { this.setForked(n.getBooleanValue()); });
        deserializerMap.put("missingVariables", (n) -> { this.setMissingVariables(n.getCollectionOfPrimitiveValues(String.class)); });
        deserializerMap.put("nodeId", (n) -> { this.setNodeId(n.getStringValue()); });
        deserializerMap.put("payload", (n) -> { this.setPayload(n.getObjectValue(AutomationRunsGetResponseItemsInheritedStepsPayload::createFromDiscriminatorValue)); });
        deserializerMap.put("rules", (n) -> { this.setRules(n.getCollectionOfObjectValues(AutomationRunsGetResponseItemsInheritedStepsRules::createFromDiscriminatorValue)); });
        deserializerMap.put("status", (n) -> { this.setStatus(n.getEnumValue(AutomationRunsGetResponseItemsInheritedStepsStatus::forValue)); });
        deserializerMap.put("traceId", (n) -> { this.setTraceId(n.getStringValue()); });
        deserializerMap.put("triggerRunId", (n) -> { this.setTriggerRunId(n.getStringValue()); });
        deserializerMap.put("type", (n) -> { this.setType(n.getEnumValue(AutomationRunsGetResponseItemsInheritedStepsType::forValue)); });
        deserializerMap.put("values", (n) -> { this.setValues(n.getObjectValue(AutomationRunsGetResponseItemsInheritedStepsValues::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the forked property value. The forked property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getForked() {
        return this.forked;
    }
    /**
     * Gets the missingVariables property value. The missingVariables property
     * @return a {@link java.util.List<String>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<String> getMissingVariables() {
        return this.missingVariables;
    }
    /**
     * Gets the nodeId property value. The nodeId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getNodeId() {
        return this.nodeId;
    }
    /**
     * Gets the payload property value. The payload property
     * @return a {@link AutomationRunsGetResponseItemsInheritedStepsPayload}
     */
    @jakarta.annotation.Nullable
    public AutomationRunsGetResponseItemsInheritedStepsPayload getPayload() {
        return this.payload;
    }
    /**
     * Gets the rules property value. The rules property
     * @return a {@link java.util.List<AutomationRunsGetResponseItemsInheritedStepsRules>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<AutomationRunsGetResponseItemsInheritedStepsRules> getRules() {
        return this.rules;
    }
    /**
     * Gets the status property value. The status property
     * @return a {@link AutomationRunsGetResponseItemsInheritedStepsStatus}
     */
    @jakarta.annotation.Nullable
    public AutomationRunsGetResponseItemsInheritedStepsStatus getStatus() {
        return this.status;
    }
    /**
     * Gets the traceId property value. The traceId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getTraceId() {
        return this.traceId;
    }
    /**
     * Gets the triggerRunId property value. The triggerRunId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getTriggerRunId() {
        return this.triggerRunId;
    }
    /**
     * Gets the type property value. The type property
     * @return a {@link AutomationRunsGetResponseItemsInheritedStepsType}
     */
    @jakarta.annotation.Nullable
    public AutomationRunsGetResponseItemsInheritedStepsType getType() {
        return this.type;
    }
    /**
     * Gets the values property value. The values property
     * @return a {@link AutomationRunsGetResponseItemsInheritedStepsValues}
     */
    @jakarta.annotation.Nullable
    public AutomationRunsGetResponseItemsInheritedStepsValues getValues() {
        return this.values;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("at", this.getAt());
        writer.writeStringValue("branch", this.getBranch());
        writer.writeStringValue("error", this.getError());
        writer.writeBooleanValue("forked", this.getForked());
        writer.writeCollectionOfPrimitiveValues("missingVariables", this.getMissingVariables());
        writer.writeStringValue("nodeId", this.getNodeId());
        writer.writeObjectValue("payload", this.getPayload());
        writer.writeCollectionOfObjectValues("rules", this.getRules());
        writer.writeEnumValue("status", this.getStatus());
        writer.writeStringValue("traceId", this.getTraceId());
        writer.writeStringValue("triggerRunId", this.getTriggerRunId());
        writer.writeEnumValue("type", this.getType());
        writer.writeObjectValue("values", this.getValues());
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
     * Sets the at property value. The at property
     * @param value Value to set for the at property.
     */
    public void setAt(@jakarta.annotation.Nullable final String value) {
        this.at = value;
    }
    /**
     * Sets the branch property value. The branch property
     * @param value Value to set for the branch property.
     */
    public void setBranch(@jakarta.annotation.Nullable final String value) {
        this.branch = value;
    }
    /**
     * Sets the error property value. The error property
     * @param value Value to set for the error property.
     */
    public void setError(@jakarta.annotation.Nullable final String value) {
        this.error = value;
    }
    /**
     * Sets the forked property value. The forked property
     * @param value Value to set for the forked property.
     */
    public void setForked(@jakarta.annotation.Nullable final Boolean value) {
        this.forked = value;
    }
    /**
     * Sets the missingVariables property value. The missingVariables property
     * @param value Value to set for the missingVariables property.
     */
    public void setMissingVariables(@jakarta.annotation.Nullable final java.util.List<String> value) {
        this.missingVariables = value;
    }
    /**
     * Sets the nodeId property value. The nodeId property
     * @param value Value to set for the nodeId property.
     */
    public void setNodeId(@jakarta.annotation.Nullable final String value) {
        this.nodeId = value;
    }
    /**
     * Sets the payload property value. The payload property
     * @param value Value to set for the payload property.
     */
    public void setPayload(@jakarta.annotation.Nullable final AutomationRunsGetResponseItemsInheritedStepsPayload value) {
        this.payload = value;
    }
    /**
     * Sets the rules property value. The rules property
     * @param value Value to set for the rules property.
     */
    public void setRules(@jakarta.annotation.Nullable final java.util.List<AutomationRunsGetResponseItemsInheritedStepsRules> value) {
        this.rules = value;
    }
    /**
     * Sets the status property value. The status property
     * @param value Value to set for the status property.
     */
    public void setStatus(@jakarta.annotation.Nullable final AutomationRunsGetResponseItemsInheritedStepsStatus value) {
        this.status = value;
    }
    /**
     * Sets the traceId property value. The traceId property
     * @param value Value to set for the traceId property.
     */
    public void setTraceId(@jakarta.annotation.Nullable final String value) {
        this.traceId = value;
    }
    /**
     * Sets the triggerRunId property value. The triggerRunId property
     * @param value Value to set for the triggerRunId property.
     */
    public void setTriggerRunId(@jakarta.annotation.Nullable final String value) {
        this.triggerRunId = value;
    }
    /**
     * Sets the type property value. The type property
     * @param value Value to set for the type property.
     */
    public void setType(@jakarta.annotation.Nullable final AutomationRunsGetResponseItemsInheritedStepsType value) {
        this.type = value;
    }
    /**
     * Sets the values property value. The values property
     * @param value Value to set for the values property.
     */
    public void setValues(@jakarta.annotation.Nullable final AutomationRunsGetResponseItemsInheritedStepsValues value) {
        this.values = value;
    }
}
