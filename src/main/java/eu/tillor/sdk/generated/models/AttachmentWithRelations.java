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
public class AttachmentWithRelations implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * Only in the response when the request has `include=comment`.
     */
    private AttachmentWithRelationsComment comment;
    /**
     * The commentId property
     */
    private String commentId;
    /**
     * The createdAt property
     */
    private OffsetDateTime createdAt;
    /**
     * Only in the response when the request has `include=createdBy`.
     */
    private AttachmentWithRelationsCreatedBy createdBy;
    /**
     * The createdById property
     */
    private String createdById;
    /**
     * The customFieldEntity property
     */
    private AttachmentWithRelationsCustomFieldEntity customFieldEntity;
    /**
     * The customFieldPath property
     */
    private String customFieldPath;
    /**
     * The directData property
     */
    private String directData;
    /**
     * Only in the response when the request has `include=eventLog`.
     */
    private AttachmentWithRelationsEventLog eventLog;
    /**
     * The eventLogId property
     */
    private String eventLogId;
    /**
     * The id property
     */
    private String id;
    /**
     * Only in the response when the request has `include=inboxMessage`.
     */
    private AttachmentWithRelationsInboxMessage inboxMessage;
    /**
     * The inboxMessageId property
     */
    private String inboxMessageId;
    /**
     * The linkUrl property
     */
    private String linkUrl;
    /**
     * Only in the response when the request has `include=meterReading`.
     */
    private AttachmentWithRelationsMeterReading meterReading;
    /**
     * The meterReadingId property
     */
    private String meterReadingId;
    /**
     * The mimeType property
     */
    private String mimeType;
    /**
     * The name property
     */
    private String name;
    /**
     * The previewS3Key property
     */
    private String previewS3Key;
    /**
     * The s3Folder property
     */
    private String s3Folder;
    /**
     * The s3Key property
     */
    private String s3Key;
    /**
     * The size property
     */
    private Double size;
    /**
     * The storageType property
     */
    private AttachmentWithRelationsStorageType storageType;
    /**
     * Only in the response when the request has `include=task`.
     */
    private AttachmentWithRelationsTask task;
    /**
     * The taskId property
     */
    private String taskId;
    /**
     * Only in the response when the request has `include=tillieKnowledgeSource`.
     */
    private AttachmentWithRelationsTillieKnowledgeSource tillieKnowledgeSource;
    /**
     * The tillieKnowledgeSourceId property
     */
    private String tillieKnowledgeSourceId;
    /**
     * The updatedAt property
     */
    private OffsetDateTime updatedAt;
    /**
     * Instantiates a new {@link AttachmentWithRelations} and sets the default values.
     */
    public AttachmentWithRelations() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link AttachmentWithRelations}
     */
    @jakarta.annotation.Nonnull
    public static AttachmentWithRelations createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new AttachmentWithRelations();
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
     * Gets the comment property value. Only in the response when the request has `include=comment`.
     * @return a {@link AttachmentWithRelationsComment}
     */
    @jakarta.annotation.Nullable
    public AttachmentWithRelationsComment getComment() {
        return this.comment;
    }
    /**
     * Gets the commentId property value. The commentId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCommentId() {
        return this.commentId;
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
     * Gets the createdBy property value. Only in the response when the request has `include=createdBy`.
     * @return a {@link AttachmentWithRelationsCreatedBy}
     */
    @jakarta.annotation.Nullable
    public AttachmentWithRelationsCreatedBy getCreatedBy() {
        return this.createdBy;
    }
    /**
     * Gets the createdById property value. The createdById property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCreatedById() {
        return this.createdById;
    }
    /**
     * Gets the customFieldEntity property value. The customFieldEntity property
     * @return a {@link AttachmentWithRelationsCustomFieldEntity}
     */
    @jakarta.annotation.Nullable
    public AttachmentWithRelationsCustomFieldEntity getCustomFieldEntity() {
        return this.customFieldEntity;
    }
    /**
     * Gets the customFieldPath property value. The customFieldPath property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCustomFieldPath() {
        return this.customFieldPath;
    }
    /**
     * Gets the directData property value. The directData property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getDirectData() {
        return this.directData;
    }
    /**
     * Gets the eventLog property value. Only in the response when the request has `include=eventLog`.
     * @return a {@link AttachmentWithRelationsEventLog}
     */
    @jakarta.annotation.Nullable
    public AttachmentWithRelationsEventLog getEventLog() {
        return this.eventLog;
    }
    /**
     * Gets the eventLogId property value. The eventLogId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getEventLogId() {
        return this.eventLogId;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(28);
        deserializerMap.put("comment", (n) -> { this.setComment(n.getObjectValue(AttachmentWithRelationsComment::createFromDiscriminatorValue)); });
        deserializerMap.put("commentId", (n) -> { this.setCommentId(n.getStringValue()); });
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("createdBy", (n) -> { this.setCreatedBy(n.getObjectValue(AttachmentWithRelationsCreatedBy::createFromDiscriminatorValue)); });
        deserializerMap.put("createdById", (n) -> { this.setCreatedById(n.getStringValue()); });
        deserializerMap.put("customFieldEntity", (n) -> { this.setCustomFieldEntity(n.getEnumValue(AttachmentWithRelationsCustomFieldEntity::forValue)); });
        deserializerMap.put("customFieldPath", (n) -> { this.setCustomFieldPath(n.getStringValue()); });
        deserializerMap.put("directData", (n) -> { this.setDirectData(n.getStringValue()); });
        deserializerMap.put("eventLog", (n) -> { this.setEventLog(n.getObjectValue(AttachmentWithRelationsEventLog::createFromDiscriminatorValue)); });
        deserializerMap.put("eventLogId", (n) -> { this.setEventLogId(n.getStringValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("inboxMessage", (n) -> { this.setInboxMessage(n.getObjectValue(AttachmentWithRelationsInboxMessage::createFromDiscriminatorValue)); });
        deserializerMap.put("inboxMessageId", (n) -> { this.setInboxMessageId(n.getStringValue()); });
        deserializerMap.put("linkUrl", (n) -> { this.setLinkUrl(n.getStringValue()); });
        deserializerMap.put("meterReading", (n) -> { this.setMeterReading(n.getObjectValue(AttachmentWithRelationsMeterReading::createFromDiscriminatorValue)); });
        deserializerMap.put("meterReadingId", (n) -> { this.setMeterReadingId(n.getStringValue()); });
        deserializerMap.put("mimeType", (n) -> { this.setMimeType(n.getStringValue()); });
        deserializerMap.put("name", (n) -> { this.setName(n.getStringValue()); });
        deserializerMap.put("previewS3Key", (n) -> { this.setPreviewS3Key(n.getStringValue()); });
        deserializerMap.put("s3Folder", (n) -> { this.setS3Folder(n.getStringValue()); });
        deserializerMap.put("s3Key", (n) -> { this.setS3Key(n.getStringValue()); });
        deserializerMap.put("size", (n) -> { this.setSize(n.getDoubleValue()); });
        deserializerMap.put("storageType", (n) -> { this.setStorageType(n.getEnumValue(AttachmentWithRelationsStorageType::forValue)); });
        deserializerMap.put("task", (n) -> { this.setTask(n.getObjectValue(AttachmentWithRelationsTask::createFromDiscriminatorValue)); });
        deserializerMap.put("taskId", (n) -> { this.setTaskId(n.getStringValue()); });
        deserializerMap.put("tillieKnowledgeSource", (n) -> { this.setTillieKnowledgeSource(n.getObjectValue(AttachmentWithRelationsTillieKnowledgeSource::createFromDiscriminatorValue)); });
        deserializerMap.put("tillieKnowledgeSourceId", (n) -> { this.setTillieKnowledgeSourceId(n.getStringValue()); });
        deserializerMap.put("updatedAt", (n) -> { this.setUpdatedAt(n.getOffsetDateTimeValue()); });
        return deserializerMap;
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
     * Gets the inboxMessage property value. Only in the response when the request has `include=inboxMessage`.
     * @return a {@link AttachmentWithRelationsInboxMessage}
     */
    @jakarta.annotation.Nullable
    public AttachmentWithRelationsInboxMessage getInboxMessage() {
        return this.inboxMessage;
    }
    /**
     * Gets the inboxMessageId property value. The inboxMessageId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getInboxMessageId() {
        return this.inboxMessageId;
    }
    /**
     * Gets the linkUrl property value. The linkUrl property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getLinkUrl() {
        return this.linkUrl;
    }
    /**
     * Gets the meterReading property value. Only in the response when the request has `include=meterReading`.
     * @return a {@link AttachmentWithRelationsMeterReading}
     */
    @jakarta.annotation.Nullable
    public AttachmentWithRelationsMeterReading getMeterReading() {
        return this.meterReading;
    }
    /**
     * Gets the meterReadingId property value. The meterReadingId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getMeterReadingId() {
        return this.meterReadingId;
    }
    /**
     * Gets the mimeType property value. The mimeType property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getMimeType() {
        return this.mimeType;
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
     * Gets the previewS3Key property value. The previewS3Key property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getPreviewS3Key() {
        return this.previewS3Key;
    }
    /**
     * Gets the s3Folder property value. The s3Folder property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getS3Folder() {
        return this.s3Folder;
    }
    /**
     * Gets the s3Key property value. The s3Key property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getS3Key() {
        return this.s3Key;
    }
    /**
     * Gets the size property value. The size property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getSize() {
        return this.size;
    }
    /**
     * Gets the storageType property value. The storageType property
     * @return a {@link AttachmentWithRelationsStorageType}
     */
    @jakarta.annotation.Nullable
    public AttachmentWithRelationsStorageType getStorageType() {
        return this.storageType;
    }
    /**
     * Gets the task property value. Only in the response when the request has `include=task`.
     * @return a {@link AttachmentWithRelationsTask}
     */
    @jakarta.annotation.Nullable
    public AttachmentWithRelationsTask getTask() {
        return this.task;
    }
    /**
     * Gets the taskId property value. The taskId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getTaskId() {
        return this.taskId;
    }
    /**
     * Gets the tillieKnowledgeSource property value. Only in the response when the request has `include=tillieKnowledgeSource`.
     * @return a {@link AttachmentWithRelationsTillieKnowledgeSource}
     */
    @jakarta.annotation.Nullable
    public AttachmentWithRelationsTillieKnowledgeSource getTillieKnowledgeSource() {
        return this.tillieKnowledgeSource;
    }
    /**
     * Gets the tillieKnowledgeSourceId property value. The tillieKnowledgeSourceId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getTillieKnowledgeSourceId() {
        return this.tillieKnowledgeSourceId;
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
        writer.writeObjectValue("comment", this.getComment());
        writer.writeStringValue("commentId", this.getCommentId());
        writer.writeOffsetDateTimeValue("createdAt", this.getCreatedAt());
        writer.writeObjectValue("createdBy", this.getCreatedBy());
        writer.writeStringValue("createdById", this.getCreatedById());
        writer.writeEnumValue("customFieldEntity", this.getCustomFieldEntity());
        writer.writeStringValue("customFieldPath", this.getCustomFieldPath());
        writer.writeStringValue("directData", this.getDirectData());
        writer.writeObjectValue("eventLog", this.getEventLog());
        writer.writeStringValue("eventLogId", this.getEventLogId());
        writer.writeStringValue("id", this.getId());
        writer.writeObjectValue("inboxMessage", this.getInboxMessage());
        writer.writeStringValue("inboxMessageId", this.getInboxMessageId());
        writer.writeStringValue("linkUrl", this.getLinkUrl());
        writer.writeObjectValue("meterReading", this.getMeterReading());
        writer.writeStringValue("meterReadingId", this.getMeterReadingId());
        writer.writeStringValue("mimeType", this.getMimeType());
        writer.writeStringValue("name", this.getName());
        writer.writeStringValue("previewS3Key", this.getPreviewS3Key());
        writer.writeStringValue("s3Folder", this.getS3Folder());
        writer.writeStringValue("s3Key", this.getS3Key());
        writer.writeDoubleValue("size", this.getSize());
        writer.writeEnumValue("storageType", this.getStorageType());
        writer.writeObjectValue("task", this.getTask());
        writer.writeStringValue("taskId", this.getTaskId());
        writer.writeObjectValue("tillieKnowledgeSource", this.getTillieKnowledgeSource());
        writer.writeStringValue("tillieKnowledgeSourceId", this.getTillieKnowledgeSourceId());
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
     * Sets the comment property value. Only in the response when the request has `include=comment`.
     * @param value Value to set for the comment property.
     */
    public void setComment(@jakarta.annotation.Nullable final AttachmentWithRelationsComment value) {
        this.comment = value;
    }
    /**
     * Sets the commentId property value. The commentId property
     * @param value Value to set for the commentId property.
     */
    public void setCommentId(@jakarta.annotation.Nullable final String value) {
        this.commentId = value;
    }
    /**
     * Sets the createdAt property value. The createdAt property
     * @param value Value to set for the createdAt property.
     */
    public void setCreatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.createdAt = value;
    }
    /**
     * Sets the createdBy property value. Only in the response when the request has `include=createdBy`.
     * @param value Value to set for the createdBy property.
     */
    public void setCreatedBy(@jakarta.annotation.Nullable final AttachmentWithRelationsCreatedBy value) {
        this.createdBy = value;
    }
    /**
     * Sets the createdById property value. The createdById property
     * @param value Value to set for the createdById property.
     */
    public void setCreatedById(@jakarta.annotation.Nullable final String value) {
        this.createdById = value;
    }
    /**
     * Sets the customFieldEntity property value. The customFieldEntity property
     * @param value Value to set for the customFieldEntity property.
     */
    public void setCustomFieldEntity(@jakarta.annotation.Nullable final AttachmentWithRelationsCustomFieldEntity value) {
        this.customFieldEntity = value;
    }
    /**
     * Sets the customFieldPath property value. The customFieldPath property
     * @param value Value to set for the customFieldPath property.
     */
    public void setCustomFieldPath(@jakarta.annotation.Nullable final String value) {
        this.customFieldPath = value;
    }
    /**
     * Sets the directData property value. The directData property
     * @param value Value to set for the directData property.
     */
    public void setDirectData(@jakarta.annotation.Nullable final String value) {
        this.directData = value;
    }
    /**
     * Sets the eventLog property value. Only in the response when the request has `include=eventLog`.
     * @param value Value to set for the eventLog property.
     */
    public void setEventLog(@jakarta.annotation.Nullable final AttachmentWithRelationsEventLog value) {
        this.eventLog = value;
    }
    /**
     * Sets the eventLogId property value. The eventLogId property
     * @param value Value to set for the eventLogId property.
     */
    public void setEventLogId(@jakarta.annotation.Nullable final String value) {
        this.eventLogId = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the inboxMessage property value. Only in the response when the request has `include=inboxMessage`.
     * @param value Value to set for the inboxMessage property.
     */
    public void setInboxMessage(@jakarta.annotation.Nullable final AttachmentWithRelationsInboxMessage value) {
        this.inboxMessage = value;
    }
    /**
     * Sets the inboxMessageId property value. The inboxMessageId property
     * @param value Value to set for the inboxMessageId property.
     */
    public void setInboxMessageId(@jakarta.annotation.Nullable final String value) {
        this.inboxMessageId = value;
    }
    /**
     * Sets the linkUrl property value. The linkUrl property
     * @param value Value to set for the linkUrl property.
     */
    public void setLinkUrl(@jakarta.annotation.Nullable final String value) {
        this.linkUrl = value;
    }
    /**
     * Sets the meterReading property value. Only in the response when the request has `include=meterReading`.
     * @param value Value to set for the meterReading property.
     */
    public void setMeterReading(@jakarta.annotation.Nullable final AttachmentWithRelationsMeterReading value) {
        this.meterReading = value;
    }
    /**
     * Sets the meterReadingId property value. The meterReadingId property
     * @param value Value to set for the meterReadingId property.
     */
    public void setMeterReadingId(@jakarta.annotation.Nullable final String value) {
        this.meterReadingId = value;
    }
    /**
     * Sets the mimeType property value. The mimeType property
     * @param value Value to set for the mimeType property.
     */
    public void setMimeType(@jakarta.annotation.Nullable final String value) {
        this.mimeType = value;
    }
    /**
     * Sets the name property value. The name property
     * @param value Value to set for the name property.
     */
    public void setName(@jakarta.annotation.Nullable final String value) {
        this.name = value;
    }
    /**
     * Sets the previewS3Key property value. The previewS3Key property
     * @param value Value to set for the previewS3Key property.
     */
    public void setPreviewS3Key(@jakarta.annotation.Nullable final String value) {
        this.previewS3Key = value;
    }
    /**
     * Sets the s3Folder property value. The s3Folder property
     * @param value Value to set for the s3Folder property.
     */
    public void setS3Folder(@jakarta.annotation.Nullable final String value) {
        this.s3Folder = value;
    }
    /**
     * Sets the s3Key property value. The s3Key property
     * @param value Value to set for the s3Key property.
     */
    public void setS3Key(@jakarta.annotation.Nullable final String value) {
        this.s3Key = value;
    }
    /**
     * Sets the size property value. The size property
     * @param value Value to set for the size property.
     */
    public void setSize(@jakarta.annotation.Nullable final Double value) {
        this.size = value;
    }
    /**
     * Sets the storageType property value. The storageType property
     * @param value Value to set for the storageType property.
     */
    public void setStorageType(@jakarta.annotation.Nullable final AttachmentWithRelationsStorageType value) {
        this.storageType = value;
    }
    /**
     * Sets the task property value. Only in the response when the request has `include=task`.
     * @param value Value to set for the task property.
     */
    public void setTask(@jakarta.annotation.Nullable final AttachmentWithRelationsTask value) {
        this.task = value;
    }
    /**
     * Sets the taskId property value. The taskId property
     * @param value Value to set for the taskId property.
     */
    public void setTaskId(@jakarta.annotation.Nullable final String value) {
        this.taskId = value;
    }
    /**
     * Sets the tillieKnowledgeSource property value. Only in the response when the request has `include=tillieKnowledgeSource`.
     * @param value Value to set for the tillieKnowledgeSource property.
     */
    public void setTillieKnowledgeSource(@jakarta.annotation.Nullable final AttachmentWithRelationsTillieKnowledgeSource value) {
        this.tillieKnowledgeSource = value;
    }
    /**
     * Sets the tillieKnowledgeSourceId property value. The tillieKnowledgeSourceId property
     * @param value Value to set for the tillieKnowledgeSourceId property.
     */
    public void setTillieKnowledgeSourceId(@jakarta.annotation.Nullable final String value) {
        this.tillieKnowledgeSourceId = value;
    }
    /**
     * Sets the updatedAt property value. The updatedAt property
     * @param value Value to set for the updatedAt property.
     */
    public void setUpdatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.updatedAt = value;
    }
}
