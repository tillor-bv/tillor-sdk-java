package eu.tillor.sdk.generated.orgs.item.automationruns;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import com.microsoft.kiota.serialization.UntypedNode;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class AutomationRunsGetResponseItems implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The automationId property
     */
    private String automationId;
    /**
     * The context property
     */
    private Object context;
    /**
     * The definition property
     */
    private Object definition;
    /**
     * The error property
     */
    private String error;
    /**
     * The eventKey property
     */
    private String eventKey;
    /**
     * The finishedAt property
     */
    private OffsetDateTime finishedAt;
    /**
     * The id property
     */
    private String id;
    /**
     * The idempotencyKey property
     */
    private String idempotencyKey;
    /**
     * The inheritedSteps property
     */
    private java.util.List<AutomationRunsGetResponseItemsInheritedSteps> inheritedSteps;
    /**
     * The loopIndex property
     */
    private Double loopIndex;
    /**
     * The nextNodeId property
     */
    private String nextNodeId;
    /**
     * The parallelBranches property
     */
    private java.util.List<AutomationRunsGetResponseItemsParallelBranches> parallelBranches;
    /**
     * The parentRunId property
     */
    private String parentRunId;
    /**
     * The resumeAt property
     */
    private OffsetDateTime resumeAt;
    /**
     * The startedAt property
     */
    private OffsetDateTime startedAt;
    /**
     * The status property
     */
    private AutomationRunsGetResponseItemsStatus status;
    /**
     * The steps property
     */
    private Object steps;
    /**
     * The subjectId property
     */
    private String subjectId;
    /**
     * The traceId property
     */
    private String traceId;
    /**
     * The triggerRunsBaseUrl property
     */
    private String triggerRunsBaseUrl;
    /**
     * The triggerRunUrl property
     */
    private String triggerRunUrl;
    /**
     * The updatedAt property
     */
    private OffsetDateTime updatedAt;
    /**
     * The waitEventKeys property
     */
    private java.util.List<String> waitEventKeys;
    /**
     * The waitSubjectId property
     */
    private String waitSubjectId;
    /**
     * The wakeUpRunId property
     */
    private String wakeUpRunId;
    /**
     * Instantiates a new {@link AutomationRunsGetResponseItems} and sets the default values.
     */
    public AutomationRunsGetResponseItems() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link AutomationRunsGetResponseItems}
     */
    @jakarta.annotation.Nonnull
    public static AutomationRunsGetResponseItems createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new AutomationRunsGetResponseItems();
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
     * Gets the automationId property value. The automationId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getAutomationId() {
        return this.automationId;
    }
    /**
     * Gets the context property value. The context property
     * @return a {@link Object}: a Map, List, String, Number, Boolean or null
     */
    @jakarta.annotation.Nullable
    public Object getContext() {
        return this.context;
    }
    /**
     * Gets the definition property value. The definition property
     * @return a {@link Object}: a Map, List, String, Number, Boolean or null
     */
    @jakarta.annotation.Nullable
    public Object getDefinition() {
        return this.definition;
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
     * Gets the eventKey property value. The eventKey property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getEventKey() {
        return this.eventKey;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(25);
        deserializerMap.put("automationId", (n) -> { this.setAutomationId(n.getStringValue()); });
        deserializerMap.put("context", (n) -> { this.setContext(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        deserializerMap.put("definition", (n) -> { this.setDefinition(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        deserializerMap.put("error", (n) -> { this.setError(n.getStringValue()); });
        deserializerMap.put("eventKey", (n) -> { this.setEventKey(n.getStringValue()); });
        deserializerMap.put("finishedAt", (n) -> { this.setFinishedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("idempotencyKey", (n) -> { this.setIdempotencyKey(n.getStringValue()); });
        deserializerMap.put("inheritedSteps", (n) -> { this.setInheritedSteps(n.getCollectionOfObjectValues(AutomationRunsGetResponseItemsInheritedSteps::createFromDiscriminatorValue)); });
        deserializerMap.put("loopIndex", (n) -> { this.setLoopIndex(n.getDoubleValue()); });
        deserializerMap.put("nextNodeId", (n) -> { this.setNextNodeId(n.getStringValue()); });
        deserializerMap.put("parallelBranches", (n) -> { this.setParallelBranches(n.getCollectionOfObjectValues(AutomationRunsGetResponseItemsParallelBranches::createFromDiscriminatorValue)); });
        deserializerMap.put("parentRunId", (n) -> { this.setParentRunId(n.getStringValue()); });
        deserializerMap.put("resumeAt", (n) -> { this.setResumeAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("startedAt", (n) -> { this.setStartedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("status", (n) -> { this.setStatus(n.getEnumValue(AutomationRunsGetResponseItemsStatus::forValue)); });
        deserializerMap.put("steps", (n) -> { this.setSteps(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        deserializerMap.put("subjectId", (n) -> { this.setSubjectId(n.getStringValue()); });
        deserializerMap.put("traceId", (n) -> { this.setTraceId(n.getStringValue()); });
        deserializerMap.put("triggerRunUrl", (n) -> { this.setTriggerRunUrl(n.getStringValue()); });
        deserializerMap.put("triggerRunsBaseUrl", (n) -> { this.setTriggerRunsBaseUrl(n.getStringValue()); });
        deserializerMap.put("updatedAt", (n) -> { this.setUpdatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("waitEventKeys", (n) -> { this.setWaitEventKeys(n.getCollectionOfPrimitiveValues(String.class)); });
        deserializerMap.put("waitSubjectId", (n) -> { this.setWaitSubjectId(n.getStringValue()); });
        deserializerMap.put("wakeUpRunId", (n) -> { this.setWakeUpRunId(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the finishedAt property value. The finishedAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getFinishedAt() {
        return this.finishedAt;
    }
    /**
     * Gets the id property value. The id property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getId() {
        return this.id;
    }
    /**
     * Gets the idempotencyKey property value. The idempotencyKey property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getIdempotencyKey() {
        return this.idempotencyKey;
    }
    /**
     * Gets the inheritedSteps property value. The inheritedSteps property
     * @return a {@link java.util.List<AutomationRunsGetResponseItemsInheritedSteps>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<AutomationRunsGetResponseItemsInheritedSteps> getInheritedSteps() {
        return this.inheritedSteps;
    }
    /**
     * Gets the loopIndex property value. The loopIndex property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getLoopIndex() {
        return this.loopIndex;
    }
    /**
     * Gets the nextNodeId property value. The nextNodeId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getNextNodeId() {
        return this.nextNodeId;
    }
    /**
     * Gets the parallelBranches property value. The parallelBranches property
     * @return a {@link java.util.List<AutomationRunsGetResponseItemsParallelBranches>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<AutomationRunsGetResponseItemsParallelBranches> getParallelBranches() {
        return this.parallelBranches;
    }
    /**
     * Gets the parentRunId property value. The parentRunId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getParentRunId() {
        return this.parentRunId;
    }
    /**
     * Gets the resumeAt property value. The resumeAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getResumeAt() {
        return this.resumeAt;
    }
    /**
     * Gets the startedAt property value. The startedAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getStartedAt() {
        return this.startedAt;
    }
    /**
     * Gets the status property value. The status property
     * @return a {@link AutomationRunsGetResponseItemsStatus}
     */
    @jakarta.annotation.Nullable
    public AutomationRunsGetResponseItemsStatus getStatus() {
        return this.status;
    }
    /**
     * Gets the steps property value. The steps property
     * @return a {@link Object}: a Map, List, String, Number, Boolean or null
     */
    @jakarta.annotation.Nullable
    public Object getSteps() {
        return this.steps;
    }
    /**
     * Gets the subjectId property value. The subjectId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getSubjectId() {
        return this.subjectId;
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
     * Gets the triggerRunsBaseUrl property value. The triggerRunsBaseUrl property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getTriggerRunsBaseUrl() {
        return this.triggerRunsBaseUrl;
    }
    /**
     * Gets the triggerRunUrl property value. The triggerRunUrl property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getTriggerRunUrl() {
        return this.triggerRunUrl;
    }
    /**
     * Gets the updatedAt property value. The updatedAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getUpdatedAt() {
        return this.updatedAt;
    }
    /**
     * Gets the waitEventKeys property value. The waitEventKeys property
     * @return a {@link java.util.List<String>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<String> getWaitEventKeys() {
        return this.waitEventKeys;
    }
    /**
     * Gets the waitSubjectId property value. The waitSubjectId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getWaitSubjectId() {
        return this.waitSubjectId;
    }
    /**
     * Gets the wakeUpRunId property value. The wakeUpRunId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getWakeUpRunId() {
        return this.wakeUpRunId;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("automationId", this.getAutomationId());
        writer.writeObjectValue("context", eu.tillor.sdk.internal.Json.toNode(this.getContext()));
        writer.writeObjectValue("definition", eu.tillor.sdk.internal.Json.toNode(this.getDefinition()));
        writer.writeStringValue("error", this.getError());
        writer.writeStringValue("eventKey", this.getEventKey());
        writer.writeOffsetDateTimeValue("finishedAt", this.getFinishedAt());
        writer.writeStringValue("id", this.getId());
        writer.writeStringValue("idempotencyKey", this.getIdempotencyKey());
        writer.writeCollectionOfObjectValues("inheritedSteps", this.getInheritedSteps());
        writer.writeDoubleValue("loopIndex", this.getLoopIndex());
        writer.writeStringValue("nextNodeId", this.getNextNodeId());
        writer.writeCollectionOfObjectValues("parallelBranches", this.getParallelBranches());
        writer.writeStringValue("parentRunId", this.getParentRunId());
        writer.writeOffsetDateTimeValue("resumeAt", this.getResumeAt());
        writer.writeOffsetDateTimeValue("startedAt", this.getStartedAt());
        writer.writeEnumValue("status", this.getStatus());
        writer.writeObjectValue("steps", eu.tillor.sdk.internal.Json.toNode(this.getSteps()));
        writer.writeStringValue("subjectId", this.getSubjectId());
        writer.writeStringValue("traceId", this.getTraceId());
        writer.writeStringValue("triggerRunsBaseUrl", this.getTriggerRunsBaseUrl());
        writer.writeStringValue("triggerRunUrl", this.getTriggerRunUrl());
        writer.writeOffsetDateTimeValue("updatedAt", this.getUpdatedAt());
        writer.writeCollectionOfPrimitiveValues("waitEventKeys", this.getWaitEventKeys());
        writer.writeStringValue("waitSubjectId", this.getWaitSubjectId());
        writer.writeStringValue("wakeUpRunId", this.getWakeUpRunId());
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
     * Sets the automationId property value. The automationId property
     * @param value Value to set for the automationId property.
     */
    public void setAutomationId(@jakarta.annotation.Nullable final String value) {
        this.automationId = value;
    }
    /**
     * Sets the context property value. The context property
     * @param value Value to set for the context property.
     */
    public void setContext(@jakarta.annotation.Nullable final Object value) {
        this.context = value;
    }
    /**
     * Sets the definition property value. The definition property
     * @param value Value to set for the definition property.
     */
    public void setDefinition(@jakarta.annotation.Nullable final Object value) {
        this.definition = value;
    }
    /**
     * Sets the error property value. The error property
     * @param value Value to set for the error property.
     */
    public void setError(@jakarta.annotation.Nullable final String value) {
        this.error = value;
    }
    /**
     * Sets the eventKey property value. The eventKey property
     * @param value Value to set for the eventKey property.
     */
    public void setEventKey(@jakarta.annotation.Nullable final String value) {
        this.eventKey = value;
    }
    /**
     * Sets the finishedAt property value. The finishedAt property
     * @param value Value to set for the finishedAt property.
     */
    public void setFinishedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.finishedAt = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the idempotencyKey property value. The idempotencyKey property
     * @param value Value to set for the idempotencyKey property.
     */
    public void setIdempotencyKey(@jakarta.annotation.Nullable final String value) {
        this.idempotencyKey = value;
    }
    /**
     * Sets the inheritedSteps property value. The inheritedSteps property
     * @param value Value to set for the inheritedSteps property.
     */
    public void setInheritedSteps(@jakarta.annotation.Nullable final java.util.List<AutomationRunsGetResponseItemsInheritedSteps> value) {
        this.inheritedSteps = value;
    }
    /**
     * Sets the loopIndex property value. The loopIndex property
     * @param value Value to set for the loopIndex property.
     */
    public void setLoopIndex(@jakarta.annotation.Nullable final Double value) {
        this.loopIndex = value;
    }
    /**
     * Sets the nextNodeId property value. The nextNodeId property
     * @param value Value to set for the nextNodeId property.
     */
    public void setNextNodeId(@jakarta.annotation.Nullable final String value) {
        this.nextNodeId = value;
    }
    /**
     * Sets the parallelBranches property value. The parallelBranches property
     * @param value Value to set for the parallelBranches property.
     */
    public void setParallelBranches(@jakarta.annotation.Nullable final java.util.List<AutomationRunsGetResponseItemsParallelBranches> value) {
        this.parallelBranches = value;
    }
    /**
     * Sets the parentRunId property value. The parentRunId property
     * @param value Value to set for the parentRunId property.
     */
    public void setParentRunId(@jakarta.annotation.Nullable final String value) {
        this.parentRunId = value;
    }
    /**
     * Sets the resumeAt property value. The resumeAt property
     * @param value Value to set for the resumeAt property.
     */
    public void setResumeAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.resumeAt = value;
    }
    /**
     * Sets the startedAt property value. The startedAt property
     * @param value Value to set for the startedAt property.
     */
    public void setStartedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.startedAt = value;
    }
    /**
     * Sets the status property value. The status property
     * @param value Value to set for the status property.
     */
    public void setStatus(@jakarta.annotation.Nullable final AutomationRunsGetResponseItemsStatus value) {
        this.status = value;
    }
    /**
     * Sets the steps property value. The steps property
     * @param value Value to set for the steps property.
     */
    public void setSteps(@jakarta.annotation.Nullable final Object value) {
        this.steps = value;
    }
    /**
     * Sets the subjectId property value. The subjectId property
     * @param value Value to set for the subjectId property.
     */
    public void setSubjectId(@jakarta.annotation.Nullable final String value) {
        this.subjectId = value;
    }
    /**
     * Sets the traceId property value. The traceId property
     * @param value Value to set for the traceId property.
     */
    public void setTraceId(@jakarta.annotation.Nullable final String value) {
        this.traceId = value;
    }
    /**
     * Sets the triggerRunsBaseUrl property value. The triggerRunsBaseUrl property
     * @param value Value to set for the triggerRunsBaseUrl property.
     */
    public void setTriggerRunsBaseUrl(@jakarta.annotation.Nullable final String value) {
        this.triggerRunsBaseUrl = value;
    }
    /**
     * Sets the triggerRunUrl property value. The triggerRunUrl property
     * @param value Value to set for the triggerRunUrl property.
     */
    public void setTriggerRunUrl(@jakarta.annotation.Nullable final String value) {
        this.triggerRunUrl = value;
    }
    /**
     * Sets the updatedAt property value. The updatedAt property
     * @param value Value to set for the updatedAt property.
     */
    public void setUpdatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.updatedAt = value;
    }
    /**
     * Sets the waitEventKeys property value. The waitEventKeys property
     * @param value Value to set for the waitEventKeys property.
     */
    public void setWaitEventKeys(@jakarta.annotation.Nullable final java.util.List<String> value) {
        this.waitEventKeys = value;
    }
    /**
     * Sets the waitSubjectId property value. The waitSubjectId property
     * @param value Value to set for the waitSubjectId property.
     */
    public void setWaitSubjectId(@jakarta.annotation.Nullable final String value) {
        this.waitSubjectId = value;
    }
    /**
     * Sets the wakeUpRunId property value. The wakeUpRunId property
     * @param value Value to set for the wakeUpRunId property.
     */
    public void setWakeUpRunId(@jakarta.annotation.Nullable final String value) {
        this.wakeUpRunId = value;
    }
}
