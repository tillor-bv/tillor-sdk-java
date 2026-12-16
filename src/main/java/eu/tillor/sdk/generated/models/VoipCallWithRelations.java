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
public class VoipCallWithRelations implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * Only in the response when the request has `include=contact`.
     */
    private VoipCallWithRelationsContact contact;
    /**
     * The contactId property
     */
    private String contactId;
    /**
     * The createdAt property
     */
    private OffsetDateTime createdAt;
    /**
     * Only in the response when the request has `include=currentTranscription`.
     */
    private VoipCallWithRelationsCurrentTranscription currentTranscription;
    /**
     * The currentTranscriptionId property
     */
    private String currentTranscriptionId;
    /**
     * Only in the response when the request has `include=customer`.
     */
    private VoipCallWithRelationsCustomer customer;
    /**
     * The customerId property
     */
    private String customerId;
    /**
     * The direction property
     */
    private VoipCallWithRelationsDirection direction;
    /**
     * The duration property
     */
    private Double duration;
    /**
     * The externalId property
     */
    private String externalId;
    /**
     * The from property
     */
    private String from;
    /**
     * The id property
     */
    private String id;
    /**
     * Only in the response when the request has `include=logs`.
     */
    private java.util.List<VoipCallWithRelationsLogs> logs;
    /**
     * The maybeCallerName property
     */
    private String maybeCallerName;
    /**
     * The recordingS3Path property
     */
    private String recordingS3Path;
    /**
     * The recordingStatus property
     */
    private VoipCallWithRelationsRecordingStatus recordingStatus;
    /**
     * The state property
     */
    private VoipCallWithRelationsState state;
    /**
     * Only in the response when the request has `include=tasks`.
     */
    private java.util.List<Task> tasks;
    /**
     * The to property
     */
    private String to;
    /**
     * Only in the response when the request has `include=transcriptions`.
     */
    private java.util.List<VoipCallTranscription> transcriptions;
    /**
     * The updatedAt property
     */
    private OffsetDateTime updatedAt;
    /**
     * Instantiates a new {@link VoipCallWithRelations} and sets the default values.
     */
    public VoipCallWithRelations() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link VoipCallWithRelations}
     */
    @jakarta.annotation.Nonnull
    public static VoipCallWithRelations createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new VoipCallWithRelations();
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
     * Gets the contact property value. Only in the response when the request has `include=contact`.
     * @return a {@link VoipCallWithRelationsContact}
     */
    @jakarta.annotation.Nullable
    public VoipCallWithRelationsContact getContact() {
        return this.contact;
    }
    /**
     * Gets the contactId property value. The contactId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getContactId() {
        return this.contactId;
    }
    /**
     * Gets the createdAt property value. The createdAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getCreatedAt() {
        return this.createdAt;
    }
    /**
     * Gets the currentTranscription property value. Only in the response when the request has `include=currentTranscription`.
     * @return a {@link VoipCallWithRelationsCurrentTranscription}
     */
    @jakarta.annotation.Nullable
    public VoipCallWithRelationsCurrentTranscription getCurrentTranscription() {
        return this.currentTranscription;
    }
    /**
     * Gets the currentTranscriptionId property value. The currentTranscriptionId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCurrentTranscriptionId() {
        return this.currentTranscriptionId;
    }
    /**
     * Gets the customer property value. Only in the response when the request has `include=customer`.
     * @return a {@link VoipCallWithRelationsCustomer}
     */
    @jakarta.annotation.Nullable
    public VoipCallWithRelationsCustomer getCustomer() {
        return this.customer;
    }
    /**
     * Gets the customerId property value. The customerId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCustomerId() {
        return this.customerId;
    }
    /**
     * Gets the direction property value. The direction property
     * @return a {@link VoipCallWithRelationsDirection}
     */
    @jakarta.annotation.Nullable
    public VoipCallWithRelationsDirection getDirection() {
        return this.direction;
    }
    /**
     * Gets the duration property value. The duration property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getDuration() {
        return this.duration;
    }
    /**
     * Gets the externalId property value. The externalId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getExternalId() {
        return this.externalId;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(21);
        deserializerMap.put("contact", (n) -> { this.setContact(n.getObjectValue(VoipCallWithRelationsContact::createFromDiscriminatorValue)); });
        deserializerMap.put("contactId", (n) -> { this.setContactId(n.getStringValue()); });
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("currentTranscription", (n) -> { this.setCurrentTranscription(n.getObjectValue(VoipCallWithRelationsCurrentTranscription::createFromDiscriminatorValue)); });
        deserializerMap.put("currentTranscriptionId", (n) -> { this.setCurrentTranscriptionId(n.getStringValue()); });
        deserializerMap.put("customer", (n) -> { this.setCustomer(n.getObjectValue(VoipCallWithRelationsCustomer::createFromDiscriminatorValue)); });
        deserializerMap.put("customerId", (n) -> { this.setCustomerId(n.getStringValue()); });
        deserializerMap.put("direction", (n) -> { this.setDirection(n.getEnumValue(VoipCallWithRelationsDirection::forValue)); });
        deserializerMap.put("duration", (n) -> { this.setDuration(n.getDoubleValue()); });
        deserializerMap.put("externalId", (n) -> { this.setExternalId(n.getStringValue()); });
        deserializerMap.put("from", (n) -> { this.setFrom(n.getStringValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("logs", (n) -> { this.setLogs(n.getCollectionOfObjectValues(VoipCallWithRelationsLogs::createFromDiscriminatorValue)); });
        deserializerMap.put("maybeCallerName", (n) -> { this.setMaybeCallerName(n.getStringValue()); });
        deserializerMap.put("recordingS3Path", (n) -> { this.setRecordingS3Path(n.getStringValue()); });
        deserializerMap.put("recordingStatus", (n) -> { this.setRecordingStatus(n.getEnumValue(VoipCallWithRelationsRecordingStatus::forValue)); });
        deserializerMap.put("state", (n) -> { this.setState(n.getEnumValue(VoipCallWithRelationsState::forValue)); });
        deserializerMap.put("tasks", (n) -> { this.setTasks(n.getCollectionOfObjectValues(Task::createFromDiscriminatorValue)); });
        deserializerMap.put("to", (n) -> { this.setTo(n.getStringValue()); });
        deserializerMap.put("transcriptions", (n) -> { this.setTranscriptions(n.getCollectionOfObjectValues(VoipCallTranscription::createFromDiscriminatorValue)); });
        deserializerMap.put("updatedAt", (n) -> { this.setUpdatedAt(n.getOffsetDateTimeValue()); });
        return deserializerMap;
    }
    /**
     * Gets the from property value. The from property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getFrom() {
        return this.from;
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
     * Gets the logs property value. Only in the response when the request has `include=logs`.
     * @return a {@link java.util.List<VoipCallWithRelationsLogs>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<VoipCallWithRelationsLogs> getLogs() {
        return this.logs;
    }
    /**
     * Gets the maybeCallerName property value. The maybeCallerName property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getMaybeCallerName() {
        return this.maybeCallerName;
    }
    /**
     * Gets the recordingS3Path property value. The recordingS3Path property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getRecordingS3Path() {
        return this.recordingS3Path;
    }
    /**
     * Gets the recordingStatus property value. The recordingStatus property
     * @return a {@link VoipCallWithRelationsRecordingStatus}
     */
    @jakarta.annotation.Nullable
    public VoipCallWithRelationsRecordingStatus getRecordingStatus() {
        return this.recordingStatus;
    }
    /**
     * Gets the state property value. The state property
     * @return a {@link VoipCallWithRelationsState}
     */
    @jakarta.annotation.Nullable
    public VoipCallWithRelationsState getState() {
        return this.state;
    }
    /**
     * Gets the tasks property value. Only in the response when the request has `include=tasks`.
     * @return a {@link java.util.List<Task>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<Task> getTasks() {
        return this.tasks;
    }
    /**
     * Gets the to property value. The to property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getTo() {
        return this.to;
    }
    /**
     * Gets the transcriptions property value. Only in the response when the request has `include=transcriptions`.
     * @return a {@link java.util.List<VoipCallTranscription>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<VoipCallTranscription> getTranscriptions() {
        return this.transcriptions;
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
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("contact", this.getContact());
        writer.writeStringValue("contactId", this.getContactId());
        writer.writeOffsetDateTimeValue("createdAt", this.getCreatedAt());
        writer.writeObjectValue("currentTranscription", this.getCurrentTranscription());
        writer.writeStringValue("currentTranscriptionId", this.getCurrentTranscriptionId());
        writer.writeObjectValue("customer", this.getCustomer());
        writer.writeStringValue("customerId", this.getCustomerId());
        writer.writeEnumValue("direction", this.getDirection());
        writer.writeDoubleValue("duration", this.getDuration());
        writer.writeStringValue("externalId", this.getExternalId());
        writer.writeStringValue("from", this.getFrom());
        writer.writeStringValue("id", this.getId());
        writer.writeCollectionOfObjectValues("logs", this.getLogs());
        writer.writeStringValue("maybeCallerName", this.getMaybeCallerName());
        writer.writeStringValue("recordingS3Path", this.getRecordingS3Path());
        writer.writeEnumValue("recordingStatus", this.getRecordingStatus());
        writer.writeEnumValue("state", this.getState());
        writer.writeCollectionOfObjectValues("tasks", this.getTasks());
        writer.writeStringValue("to", this.getTo());
        writer.writeCollectionOfObjectValues("transcriptions", this.getTranscriptions());
        writer.writeOffsetDateTimeValue("updatedAt", this.getUpdatedAt());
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
     * Sets the contact property value. Only in the response when the request has `include=contact`.
     * @param value Value to set for the contact property.
     */
    public void setContact(@jakarta.annotation.Nullable final VoipCallWithRelationsContact value) {
        this.contact = value;
    }
    /**
     * Sets the contactId property value. The contactId property
     * @param value Value to set for the contactId property.
     */
    public void setContactId(@jakarta.annotation.Nullable final String value) {
        this.contactId = value;
    }
    /**
     * Sets the createdAt property value. The createdAt property
     * @param value Value to set for the createdAt property.
     */
    public void setCreatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.createdAt = value;
    }
    /**
     * Sets the currentTranscription property value. Only in the response when the request has `include=currentTranscription`.
     * @param value Value to set for the currentTranscription property.
     */
    public void setCurrentTranscription(@jakarta.annotation.Nullable final VoipCallWithRelationsCurrentTranscription value) {
        this.currentTranscription = value;
    }
    /**
     * Sets the currentTranscriptionId property value. The currentTranscriptionId property
     * @param value Value to set for the currentTranscriptionId property.
     */
    public void setCurrentTranscriptionId(@jakarta.annotation.Nullable final String value) {
        this.currentTranscriptionId = value;
    }
    /**
     * Sets the customer property value. Only in the response when the request has `include=customer`.
     * @param value Value to set for the customer property.
     */
    public void setCustomer(@jakarta.annotation.Nullable final VoipCallWithRelationsCustomer value) {
        this.customer = value;
    }
    /**
     * Sets the customerId property value. The customerId property
     * @param value Value to set for the customerId property.
     */
    public void setCustomerId(@jakarta.annotation.Nullable final String value) {
        this.customerId = value;
    }
    /**
     * Sets the direction property value. The direction property
     * @param value Value to set for the direction property.
     */
    public void setDirection(@jakarta.annotation.Nullable final VoipCallWithRelationsDirection value) {
        this.direction = value;
    }
    /**
     * Sets the duration property value. The duration property
     * @param value Value to set for the duration property.
     */
    public void setDuration(@jakarta.annotation.Nullable final Double value) {
        this.duration = value;
    }
    /**
     * Sets the externalId property value. The externalId property
     * @param value Value to set for the externalId property.
     */
    public void setExternalId(@jakarta.annotation.Nullable final String value) {
        this.externalId = value;
    }
    /**
     * Sets the from property value. The from property
     * @param value Value to set for the from property.
     */
    public void setFrom(@jakarta.annotation.Nullable final String value) {
        this.from = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the logs property value. Only in the response when the request has `include=logs`.
     * @param value Value to set for the logs property.
     */
    public void setLogs(@jakarta.annotation.Nullable final java.util.List<VoipCallWithRelationsLogs> value) {
        this.logs = value;
    }
    /**
     * Sets the maybeCallerName property value. The maybeCallerName property
     * @param value Value to set for the maybeCallerName property.
     */
    public void setMaybeCallerName(@jakarta.annotation.Nullable final String value) {
        this.maybeCallerName = value;
    }
    /**
     * Sets the recordingS3Path property value. The recordingS3Path property
     * @param value Value to set for the recordingS3Path property.
     */
    public void setRecordingS3Path(@jakarta.annotation.Nullable final String value) {
        this.recordingS3Path = value;
    }
    /**
     * Sets the recordingStatus property value. The recordingStatus property
     * @param value Value to set for the recordingStatus property.
     */
    public void setRecordingStatus(@jakarta.annotation.Nullable final VoipCallWithRelationsRecordingStatus value) {
        this.recordingStatus = value;
    }
    /**
     * Sets the state property value. The state property
     * @param value Value to set for the state property.
     */
    public void setState(@jakarta.annotation.Nullable final VoipCallWithRelationsState value) {
        this.state = value;
    }
    /**
     * Sets the tasks property value. Only in the response when the request has `include=tasks`.
     * @param value Value to set for the tasks property.
     */
    public void setTasks(@jakarta.annotation.Nullable final java.util.List<Task> value) {
        this.tasks = value;
    }
    /**
     * Sets the to property value. The to property
     * @param value Value to set for the to property.
     */
    public void setTo(@jakarta.annotation.Nullable final String value) {
        this.to = value;
    }
    /**
     * Sets the transcriptions property value. Only in the response when the request has `include=transcriptions`.
     * @param value Value to set for the transcriptions property.
     */
    public void setTranscriptions(@jakarta.annotation.Nullable final java.util.List<VoipCallTranscription> value) {
        this.transcriptions = value;
    }
    /**
     * Sets the updatedAt property value. The updatedAt property
     * @param value Value to set for the updatedAt property.
     */
    public void setUpdatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.updatedAt = value;
    }
}
