package eu.tillor.sdk.generated.orgs.item.search;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.ComposedTypeWrapper;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.ParseNodeHelper;
import com.microsoft.kiota.serialization.SerializationWriter;
import com.microsoft.kiota.serialization.UntypedNode;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class SearchGetResponseTaskHits implements AdditionalDataHolder, Parsable {
    /**
     * The actionChosenAt property
     */
    private OffsetDateTime actionChosenAt;
    /**
     * The actionChosenById property
     */
    private String actionChosenById;
    /**
     * The actionNote property
     */
    private String actionNote;
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The chosenActionId property
     */
    private String chosenActionId;
    /**
     * The commentId property
     */
    private String commentId;
    /**
     * The completedAt property
     */
    private OffsetDateTime completedAt;
    /**
     * The completionLocked property
     */
    private Boolean completionLocked;
    /**
     * The createdAt property
     */
    private OffsetDateTime createdAt;
    /**
     * The createdById property
     */
    private String createdById;
    /**
     * The customFields property
     */
    private Object customFields;
    /**
     * The deadlineNotifiedAt property
     */
    private OffsetDateTime deadlineNotifiedAt;
    /**
     * The description property
     */
    private String description;
    /**
     * The dueDate property
     */
    private OffsetDateTime dueDate;
    /**
     * The id property
     */
    private String id;
    /**
     * The metadata property
     */
    private SearchGetResponseTaskHitsMetadata metadata;
    /**
     * The name property
     */
    private String name;
    /**
     * The parentId property
     */
    private String parentId;
    /**
     * The priority property
     */
    private SearchGetResponseTaskHitsPriority priority;
    /**
     * The remindAt property
     */
    private OffsetDateTime remindAt;
    /**
     * The remindByEmail property
     */
    private Boolean remindByEmail;
    /**
     * The remindByPush property
     */
    private Boolean remindByPush;
    /**
     * The reminderSentAt property
     */
    private OffsetDateTime reminderSentAt;
    /**
     * The remindRrule property
     */
    private String remindRrule;
    /**
     * The score property
     */
    private Double score;
    /**
     * The sortOrder property
     */
    private Double sortOrder;
    /**
     * The status property
     */
    private SearchGetResponseTaskHitsStatus status;
    /**
     * The title property
     */
    private String title;
    /**
     * The updatedAt property
     */
    private OffsetDateTime updatedAt;
    /**
     * The url property
     */
    private String url;
    /**
     * Instantiates a new {@link SearchGetResponseTaskHits} and sets the default values.
     */
    public SearchGetResponseTaskHits() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link SearchGetResponseTaskHits}
     */
    @jakarta.annotation.Nonnull
    public static SearchGetResponseTaskHits createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new SearchGetResponseTaskHits();
    }
    /**
     * Gets the actionChosenAt property value. The actionChosenAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getActionChosenAt() {
        return this.actionChosenAt;
    }
    /**
     * Gets the actionChosenById property value. The actionChosenById property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getActionChosenById() {
        return this.actionChosenById;
    }
    /**
     * Gets the actionNote property value. The actionNote property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getActionNote() {
        return this.actionNote;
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
     * Gets the chosenActionId property value. The chosenActionId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getChosenActionId() {
        return this.chosenActionId;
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
     * Gets the completedAt property value. The completedAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getCompletedAt() {
        return this.completedAt;
    }
    /**
     * Gets the completionLocked property value. The completionLocked property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getCompletionLocked() {
        return this.completionLocked;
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
     * Gets the createdById property value. The createdById property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCreatedById() {
        return this.createdById;
    }
    /**
     * Gets the customFields property value. The customFields property
     * @return a {@link Object}: a Map, List, String, Number, Boolean or null
     */
    @jakarta.annotation.Nullable
    public Object getCustomFields() {
        return this.customFields;
    }
    /**
     * Gets the deadlineNotifiedAt property value. The deadlineNotifiedAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getDeadlineNotifiedAt() {
        return this.deadlineNotifiedAt;
    }
    /**
     * Gets the description property value. The description property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getDescription() {
        return this.description;
    }
    /**
     * Gets the dueDate property value. The dueDate property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getDueDate() {
        return this.dueDate;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(29);
        deserializerMap.put("actionChosenAt", (n) -> { this.setActionChosenAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("actionChosenById", (n) -> { this.setActionChosenById(n.getStringValue()); });
        deserializerMap.put("actionNote", (n) -> { this.setActionNote(n.getStringValue()); });
        deserializerMap.put("chosenActionId", (n) -> { this.setChosenActionId(n.getStringValue()); });
        deserializerMap.put("commentId", (n) -> { this.setCommentId(n.getStringValue()); });
        deserializerMap.put("completedAt", (n) -> { this.setCompletedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("completionLocked", (n) -> { this.setCompletionLocked(n.getBooleanValue()); });
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("createdById", (n) -> { this.setCreatedById(n.getStringValue()); });
        deserializerMap.put("customFields", (n) -> { this.setCustomFields(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        deserializerMap.put("deadlineNotifiedAt", (n) -> { this.setDeadlineNotifiedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("description", (n) -> { this.setDescription(n.getStringValue()); });
        deserializerMap.put("dueDate", (n) -> { this.setDueDate(n.getOffsetDateTimeValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("metadata", (n) -> { this.setMetadata(n.getObjectValue(SearchGetResponseTaskHitsMetadata::createFromDiscriminatorValue)); });
        deserializerMap.put("name", (n) -> { this.setName(n.getStringValue()); });
        deserializerMap.put("parentId", (n) -> { this.setParentId(n.getStringValue()); });
        deserializerMap.put("priority", (n) -> { this.setPriority(n.getEnumValue(SearchGetResponseTaskHitsPriority::forValue)); });
        deserializerMap.put("remindAt", (n) -> { this.setRemindAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("remindByEmail", (n) -> { this.setRemindByEmail(n.getBooleanValue()); });
        deserializerMap.put("remindByPush", (n) -> { this.setRemindByPush(n.getBooleanValue()); });
        deserializerMap.put("remindRrule", (n) -> { this.setRemindRrule(n.getStringValue()); });
        deserializerMap.put("reminderSentAt", (n) -> { this.setReminderSentAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("score", (n) -> { this.setScore(n.getDoubleValue()); });
        deserializerMap.put("sortOrder", (n) -> { this.setSortOrder(n.getDoubleValue()); });
        deserializerMap.put("status", (n) -> { this.setStatus(n.getEnumValue(SearchGetResponseTaskHitsStatus::forValue)); });
        deserializerMap.put("title", (n) -> { this.setTitle(n.getStringValue()); });
        deserializerMap.put("updatedAt", (n) -> { this.setUpdatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("url", (n) -> { this.setUrl(n.getStringValue()); });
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
     * Gets the metadata property value. The metadata property
     * @return a {@link SearchGetResponseTaskHitsMetadata}
     */
    @jakarta.annotation.Nullable
    public SearchGetResponseTaskHitsMetadata getMetadata() {
        return this.metadata;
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
     * Gets the parentId property value. The parentId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getParentId() {
        return this.parentId;
    }
    /**
     * Gets the priority property value. The priority property
     * @return a {@link SearchGetResponseTaskHitsPriority}
     */
    @jakarta.annotation.Nullable
    public SearchGetResponseTaskHitsPriority getPriority() {
        return this.priority;
    }
    /**
     * Gets the remindAt property value. The remindAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getRemindAt() {
        return this.remindAt;
    }
    /**
     * Gets the remindByEmail property value. The remindByEmail property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getRemindByEmail() {
        return this.remindByEmail;
    }
    /**
     * Gets the remindByPush property value. The remindByPush property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getRemindByPush() {
        return this.remindByPush;
    }
    /**
     * Gets the reminderSentAt property value. The reminderSentAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getReminderSentAt() {
        return this.reminderSentAt;
    }
    /**
     * Gets the remindRrule property value. The remindRrule property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getRemindRrule() {
        return this.remindRrule;
    }
    /**
     * Gets the score property value. The score property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getScore() {
        return this.score;
    }
    /**
     * Gets the sortOrder property value. The sortOrder property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getSortOrder() {
        return this.sortOrder;
    }
    /**
     * Gets the status property value. The status property
     * @return a {@link SearchGetResponseTaskHitsStatus}
     */
    @jakarta.annotation.Nullable
    public SearchGetResponseTaskHitsStatus getStatus() {
        return this.status;
    }
    /**
     * Gets the title property value. The title property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getTitle() {
        return this.title;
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
     * Gets the url property value. The url property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getUrl() {
        return this.url;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeOffsetDateTimeValue("actionChosenAt", this.getActionChosenAt());
        writer.writeStringValue("actionChosenById", this.getActionChosenById());
        writer.writeStringValue("actionNote", this.getActionNote());
        writer.writeStringValue("chosenActionId", this.getChosenActionId());
        writer.writeStringValue("commentId", this.getCommentId());
        writer.writeOffsetDateTimeValue("completedAt", this.getCompletedAt());
        writer.writeBooleanValue("completionLocked", this.getCompletionLocked());
        writer.writeOffsetDateTimeValue("createdAt", this.getCreatedAt());
        writer.writeStringValue("createdById", this.getCreatedById());
        writer.writeObjectValue("customFields", eu.tillor.sdk.internal.Json.toNode(this.getCustomFields()));
        writer.writeOffsetDateTimeValue("deadlineNotifiedAt", this.getDeadlineNotifiedAt());
        writer.writeStringValue("description", this.getDescription());
        writer.writeOffsetDateTimeValue("dueDate", this.getDueDate());
        writer.writeStringValue("id", this.getId());
        writer.writeObjectValue("metadata", this.getMetadata());
        writer.writeStringValue("name", this.getName());
        writer.writeStringValue("parentId", this.getParentId());
        writer.writeEnumValue("priority", this.getPriority());
        writer.writeOffsetDateTimeValue("remindAt", this.getRemindAt());
        writer.writeBooleanValue("remindByEmail", this.getRemindByEmail());
        writer.writeBooleanValue("remindByPush", this.getRemindByPush());
        writer.writeOffsetDateTimeValue("reminderSentAt", this.getReminderSentAt());
        writer.writeStringValue("remindRrule", this.getRemindRrule());
        writer.writeDoubleValue("score", this.getScore());
        writer.writeDoubleValue("sortOrder", this.getSortOrder());
        writer.writeEnumValue("status", this.getStatus());
        writer.writeStringValue("title", this.getTitle());
        writer.writeOffsetDateTimeValue("updatedAt", this.getUpdatedAt());
        writer.writeStringValue("url", this.getUrl());
        writer.writeAdditionalData(eu.tillor.sdk.internal.Json.nodeValues(this.getAdditionalData()));
    }
    /**
     * Sets the actionChosenAt property value. The actionChosenAt property
     * @param value Value to set for the actionChosenAt property.
     */
    public void setActionChosenAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.actionChosenAt = value;
    }
    /**
     * Sets the actionChosenById property value. The actionChosenById property
     * @param value Value to set for the actionChosenById property.
     */
    public void setActionChosenById(@jakarta.annotation.Nullable final String value) {
        this.actionChosenById = value;
    }
    /**
     * Sets the actionNote property value. The actionNote property
     * @param value Value to set for the actionNote property.
     */
    public void setActionNote(@jakarta.annotation.Nullable final String value) {
        this.actionNote = value;
    }
    /**
     * Sets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @param value Value to set for the AdditionalData property.
     */
    public void setAdditionalData(@jakarta.annotation.Nullable final Map<String, Object> value) {
        this.additionalData = value;
    }
    /**
     * Sets the chosenActionId property value. The chosenActionId property
     * @param value Value to set for the chosenActionId property.
     */
    public void setChosenActionId(@jakarta.annotation.Nullable final String value) {
        this.chosenActionId = value;
    }
    /**
     * Sets the commentId property value. The commentId property
     * @param value Value to set for the commentId property.
     */
    public void setCommentId(@jakarta.annotation.Nullable final String value) {
        this.commentId = value;
    }
    /**
     * Sets the completedAt property value. The completedAt property
     * @param value Value to set for the completedAt property.
     */
    public void setCompletedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.completedAt = value;
    }
    /**
     * Sets the completionLocked property value. The completionLocked property
     * @param value Value to set for the completionLocked property.
     */
    public void setCompletionLocked(@jakarta.annotation.Nullable final Boolean value) {
        this.completionLocked = value;
    }
    /**
     * Sets the createdAt property value. The createdAt property
     * @param value Value to set for the createdAt property.
     */
    public void setCreatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.createdAt = value;
    }
    /**
     * Sets the createdById property value. The createdById property
     * @param value Value to set for the createdById property.
     */
    public void setCreatedById(@jakarta.annotation.Nullable final String value) {
        this.createdById = value;
    }
    /**
     * Sets the customFields property value. The customFields property
     * @param value Value to set for the customFields property.
     */
    public void setCustomFields(@jakarta.annotation.Nullable final Object value) {
        this.customFields = value;
    }
    /**
     * Sets the deadlineNotifiedAt property value. The deadlineNotifiedAt property
     * @param value Value to set for the deadlineNotifiedAt property.
     */
    public void setDeadlineNotifiedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.deadlineNotifiedAt = value;
    }
    /**
     * Sets the description property value. The description property
     * @param value Value to set for the description property.
     */
    public void setDescription(@jakarta.annotation.Nullable final String value) {
        this.description = value;
    }
    /**
     * Sets the dueDate property value. The dueDate property
     * @param value Value to set for the dueDate property.
     */
    public void setDueDate(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.dueDate = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the metadata property value. The metadata property
     * @param value Value to set for the metadata property.
     */
    public void setMetadata(@jakarta.annotation.Nullable final SearchGetResponseTaskHitsMetadata value) {
        this.metadata = value;
    }
    /**
     * Sets the name property value. The name property
     * @param value Value to set for the name property.
     */
    public void setName(@jakarta.annotation.Nullable final String value) {
        this.name = value;
    }
    /**
     * Sets the parentId property value. The parentId property
     * @param value Value to set for the parentId property.
     */
    public void setParentId(@jakarta.annotation.Nullable final String value) {
        this.parentId = value;
    }
    /**
     * Sets the priority property value. The priority property
     * @param value Value to set for the priority property.
     */
    public void setPriority(@jakarta.annotation.Nullable final SearchGetResponseTaskHitsPriority value) {
        this.priority = value;
    }
    /**
     * Sets the remindAt property value. The remindAt property
     * @param value Value to set for the remindAt property.
     */
    public void setRemindAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.remindAt = value;
    }
    /**
     * Sets the remindByEmail property value. The remindByEmail property
     * @param value Value to set for the remindByEmail property.
     */
    public void setRemindByEmail(@jakarta.annotation.Nullable final Boolean value) {
        this.remindByEmail = value;
    }
    /**
     * Sets the remindByPush property value. The remindByPush property
     * @param value Value to set for the remindByPush property.
     */
    public void setRemindByPush(@jakarta.annotation.Nullable final Boolean value) {
        this.remindByPush = value;
    }
    /**
     * Sets the reminderSentAt property value. The reminderSentAt property
     * @param value Value to set for the reminderSentAt property.
     */
    public void setReminderSentAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.reminderSentAt = value;
    }
    /**
     * Sets the remindRrule property value. The remindRrule property
     * @param value Value to set for the remindRrule property.
     */
    public void setRemindRrule(@jakarta.annotation.Nullable final String value) {
        this.remindRrule = value;
    }
    /**
     * Sets the score property value. The score property
     * @param value Value to set for the score property.
     */
    public void setScore(@jakarta.annotation.Nullable final Double value) {
        this.score = value;
    }
    /**
     * Sets the sortOrder property value. The sortOrder property
     * @param value Value to set for the sortOrder property.
     */
    public void setSortOrder(@jakarta.annotation.Nullable final Double value) {
        this.sortOrder = value;
    }
    /**
     * Sets the status property value. The status property
     * @param value Value to set for the status property.
     */
    public void setStatus(@jakarta.annotation.Nullable final SearchGetResponseTaskHitsStatus value) {
        this.status = value;
    }
    /**
     * Sets the title property value. The title property
     * @param value Value to set for the title property.
     */
    public void setTitle(@jakarta.annotation.Nullable final String value) {
        this.title = value;
    }
    /**
     * Sets the updatedAt property value. The updatedAt property
     * @param value Value to set for the updatedAt property.
     */
    public void setUpdatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.updatedAt = value;
    }
    /**
     * Sets the url property value. The url property
     * @param value Value to set for the url property.
     */
    public void setUrl(@jakarta.annotation.Nullable final String value) {
        this.url = value;
    }
    /**
     * Composed type wrapper for classes {@link SearchGetResponseTaskHitsMetadataMember1}, {@link SearchGetResponseTaskHitsMetadataMember2}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class SearchGetResponseTaskHitsMetadata implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link SearchGetResponseTaskHitsMetadataMember1}
         */
        private SearchGetResponseTaskHitsMetadataMember1 searchGetResponseTaskHitsMetadataMember1;
        /**
         * Composed type representation for type {@link SearchGetResponseTaskHitsMetadataMember2}
         */
        private SearchGetResponseTaskHitsMetadataMember2 searchGetResponseTaskHitsMetadataMember2;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link SearchGetResponseTaskHitsMetadata}
         */
        @jakarta.annotation.Nonnull
        public static SearchGetResponseTaskHitsMetadata createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final SearchGetResponseTaskHitsMetadata result = new SearchGetResponseTaskHitsMetadata();
            result.setSearchGetResponseTaskHitsMetadataMember1(new SearchGetResponseTaskHitsMetadataMember1());
            result.setSearchGetResponseTaskHitsMetadataMember2(new SearchGetResponseTaskHitsMetadataMember2());
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getSearchGetResponseTaskHitsMetadataMember1() != null || this.getSearchGetResponseTaskHitsMetadataMember2() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getSearchGetResponseTaskHitsMetadataMember1(), this.getSearchGetResponseTaskHitsMetadataMember2());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the searchGetResponse_task_hits_metadataMember1 property value. Composed type representation for type {@link SearchGetResponseTaskHitsMetadataMember1}
         * @return a {@link SearchGetResponseTaskHitsMetadataMember1}
         */
        @jakarta.annotation.Nullable
        public SearchGetResponseTaskHitsMetadataMember1 getSearchGetResponseTaskHitsMetadataMember1() {
            return this.searchGetResponseTaskHitsMetadataMember1;
        }
        /**
         * Gets the searchGetResponse_task_hits_metadataMember2 property value. Composed type representation for type {@link SearchGetResponseTaskHitsMetadataMember2}
         * @return a {@link SearchGetResponseTaskHitsMetadataMember2}
         */
        @jakarta.annotation.Nullable
        public SearchGetResponseTaskHitsMetadataMember2 getSearchGetResponseTaskHitsMetadataMember2() {
            return this.searchGetResponseTaskHitsMetadataMember2;
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getSearchGetResponseTaskHitsMetadataMember1(), this.getSearchGetResponseTaskHitsMetadataMember2());
        }
        /**
         * Sets the searchGetResponse_task_hits_metadataMember1 property value. Composed type representation for type {@link SearchGetResponseTaskHitsMetadataMember1}
         * @param value Value to set for the searchGetResponse_task_hits_metadataMember1 property.
         */
        public void setSearchGetResponseTaskHitsMetadataMember1(@jakarta.annotation.Nullable final SearchGetResponseTaskHitsMetadataMember1 value) {
            this.searchGetResponseTaskHitsMetadataMember1 = value;
        }
        /**
         * Sets the searchGetResponse_task_hits_metadataMember2 property value. Composed type representation for type {@link SearchGetResponseTaskHitsMetadataMember2}
         * @param value Value to set for the searchGetResponse_task_hits_metadataMember2 property.
         */
        public void setSearchGetResponseTaskHitsMetadataMember2(@jakarta.annotation.Nullable final SearchGetResponseTaskHitsMetadataMember2 value) {
            this.searchGetResponseTaskHitsMetadataMember2 = value;
        }
    }
}
