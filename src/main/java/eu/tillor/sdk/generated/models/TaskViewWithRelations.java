package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.ComposedTypeWrapper;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.ParseNodeHelper;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class TaskViewWithRelations implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * Only in the response when the request has `include=auditLogs`.
     */
    private java.util.List<AuditLog> auditLogs;
    /**
     * The color property
     */
    private String color;
    /**
     * The createdAt property
     */
    private OffsetDateTime createdAt;
    /**
     * The definition property
     */
    private TaskViewWithRelationsDefinition definition;
    /**
     * The description property
     */
    private String description;
    /**
     * Only in the response when the request has `include=eventLogs`.
     */
    private java.util.List<EventLog> eventLogs;
    /**
     * Only in the response when the request has `include=follows`.
     */
    private java.util.List<TaskViewWithRelationsFollows> follows;
    /**
     * The icon property
     */
    private String icon;
    /**
     * The id property
     */
    private String id;
    /**
     * The kind property
     */
    private TaskViewWithRelationsKind kind;
    /**
     * The name property
     */
    private String name;
    /**
     * Only in the response when the request has `include=owner`.
     */
    private TaskViewWithRelationsOwner owner;
    /**
     * The ownerId property
     */
    private String ownerId;
    /**
     * The scope property
     */
    private TaskViewWithRelationsScope scope;
    /**
     * Only in the response when the request has `include=sharedWith`.
     */
    private java.util.List<User> sharedWith;
    /**
     * Only in the response when the request has `include=sharedWithGroups`.
     */
    private java.util.List<TaskViewWithRelationsSharedWithGroups> sharedWithGroups;
    /**
     * Only in the response when the request has `include=shares`.
     */
    private java.util.List<TaskShare> shares;
    /**
     * The sortOrder property
     */
    private Double sortOrder;
    /**
     * Only in the response when the request has `include=tasks`.
     */
    private java.util.List<TaskViewWithRelationsTasks> tasks;
    /**
     * The updatedAt property
     */
    private OffsetDateTime updatedAt;
    /**
     * Only in the response when the request has `include=userStates`.
     */
    private java.util.List<TaskViewWithRelationsUserStates> userStates;
    /**
     * Instantiates a new {@link TaskViewWithRelations} and sets the default values.
     */
    public TaskViewWithRelations() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link TaskViewWithRelations}
     */
    @jakarta.annotation.Nonnull
    public static TaskViewWithRelations createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new TaskViewWithRelations();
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
     * Gets the auditLogs property value. Only in the response when the request has `include=auditLogs`.
     * @return a {@link java.util.List<AuditLog>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<AuditLog> getAuditLogs() {
        return this.auditLogs;
    }
    /**
     * Gets the color property value. The color property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getColor() {
        return this.color;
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
     * Gets the definition property value. The definition property
     * @return a {@link TaskViewWithRelationsDefinition}
     */
    @jakarta.annotation.Nullable
    public TaskViewWithRelationsDefinition getDefinition() {
        return this.definition;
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
     * Gets the eventLogs property value. Only in the response when the request has `include=eventLogs`.
     * @return a {@link java.util.List<EventLog>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<EventLog> getEventLogs() {
        return this.eventLogs;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(21);
        deserializerMap.put("auditLogs", (n) -> { this.setAuditLogs(n.getCollectionOfObjectValues(AuditLog::createFromDiscriminatorValue)); });
        deserializerMap.put("color", (n) -> { this.setColor(n.getStringValue()); });
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("definition", (n) -> { this.setDefinition(n.getObjectValue(TaskViewWithRelationsDefinition::createFromDiscriminatorValue)); });
        deserializerMap.put("description", (n) -> { this.setDescription(n.getStringValue()); });
        deserializerMap.put("eventLogs", (n) -> { this.setEventLogs(n.getCollectionOfObjectValues(EventLog::createFromDiscriminatorValue)); });
        deserializerMap.put("follows", (n) -> { this.setFollows(n.getCollectionOfObjectValues(TaskViewWithRelationsFollows::createFromDiscriminatorValue)); });
        deserializerMap.put("icon", (n) -> { this.setIcon(n.getStringValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("kind", (n) -> { this.setKind(n.getEnumValue(TaskViewWithRelationsKind::forValue)); });
        deserializerMap.put("name", (n) -> { this.setName(n.getStringValue()); });
        deserializerMap.put("owner", (n) -> { this.setOwner(n.getObjectValue(TaskViewWithRelationsOwner::createFromDiscriminatorValue)); });
        deserializerMap.put("ownerId", (n) -> { this.setOwnerId(n.getStringValue()); });
        deserializerMap.put("scope", (n) -> { this.setScope(n.getEnumValue(TaskViewWithRelationsScope::forValue)); });
        deserializerMap.put("sharedWith", (n) -> { this.setSharedWith(n.getCollectionOfObjectValues(User::createFromDiscriminatorValue)); });
        deserializerMap.put("sharedWithGroups", (n) -> { this.setSharedWithGroups(n.getCollectionOfObjectValues(TaskViewWithRelationsSharedWithGroups::createFromDiscriminatorValue)); });
        deserializerMap.put("shares", (n) -> { this.setShares(n.getCollectionOfObjectValues(TaskShare::createFromDiscriminatorValue)); });
        deserializerMap.put("sortOrder", (n) -> { this.setSortOrder(n.getDoubleValue()); });
        deserializerMap.put("tasks", (n) -> { this.setTasks(n.getCollectionOfObjectValues(TaskViewWithRelationsTasks::createFromDiscriminatorValue)); });
        deserializerMap.put("updatedAt", (n) -> { this.setUpdatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("userStates", (n) -> { this.setUserStates(n.getCollectionOfObjectValues(TaskViewWithRelationsUserStates::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the follows property value. Only in the response when the request has `include=follows`.
     * @return a {@link java.util.List<TaskViewWithRelationsFollows>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<TaskViewWithRelationsFollows> getFollows() {
        return this.follows;
    }
    /**
     * Gets the icon property value. The icon property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getIcon() {
        return this.icon;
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
     * Gets the kind property value. The kind property
     * @return a {@link TaskViewWithRelationsKind}
     */
    @jakarta.annotation.Nullable
    public TaskViewWithRelationsKind getKind() {
        return this.kind;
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
     * Gets the owner property value. Only in the response when the request has `include=owner`.
     * @return a {@link TaskViewWithRelationsOwner}
     */
    @jakarta.annotation.Nullable
    public TaskViewWithRelationsOwner getOwner() {
        return this.owner;
    }
    /**
     * Gets the ownerId property value. The ownerId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getOwnerId() {
        return this.ownerId;
    }
    /**
     * Gets the scope property value. The scope property
     * @return a {@link TaskViewWithRelationsScope}
     */
    @jakarta.annotation.Nullable
    public TaskViewWithRelationsScope getScope() {
        return this.scope;
    }
    /**
     * Gets the sharedWith property value. Only in the response when the request has `include=sharedWith`.
     * @return a {@link java.util.List<User>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<User> getSharedWith() {
        return this.sharedWith;
    }
    /**
     * Gets the sharedWithGroups property value. Only in the response when the request has `include=sharedWithGroups`.
     * @return a {@link java.util.List<TaskViewWithRelationsSharedWithGroups>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<TaskViewWithRelationsSharedWithGroups> getSharedWithGroups() {
        return this.sharedWithGroups;
    }
    /**
     * Gets the shares property value. Only in the response when the request has `include=shares`.
     * @return a {@link java.util.List<TaskShare>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<TaskShare> getShares() {
        return this.shares;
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
     * Gets the tasks property value. Only in the response when the request has `include=tasks`.
     * @return a {@link java.util.List<TaskViewWithRelationsTasks>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<TaskViewWithRelationsTasks> getTasks() {
        return this.tasks;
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
     * Gets the userStates property value. Only in the response when the request has `include=userStates`.
     * @return a {@link java.util.List<TaskViewWithRelationsUserStates>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<TaskViewWithRelationsUserStates> getUserStates() {
        return this.userStates;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeCollectionOfObjectValues("auditLogs", this.getAuditLogs());
        writer.writeStringValue("color", this.getColor());
        writer.writeOffsetDateTimeValue("createdAt", this.getCreatedAt());
        writer.writeObjectValue("definition", this.getDefinition());
        writer.writeStringValue("description", this.getDescription());
        writer.writeCollectionOfObjectValues("eventLogs", this.getEventLogs());
        writer.writeCollectionOfObjectValues("follows", this.getFollows());
        writer.writeStringValue("icon", this.getIcon());
        writer.writeStringValue("id", this.getId());
        writer.writeEnumValue("kind", this.getKind());
        writer.writeStringValue("name", this.getName());
        writer.writeObjectValue("owner", this.getOwner());
        writer.writeStringValue("ownerId", this.getOwnerId());
        writer.writeEnumValue("scope", this.getScope());
        writer.writeCollectionOfObjectValues("sharedWith", this.getSharedWith());
        writer.writeCollectionOfObjectValues("sharedWithGroups", this.getSharedWithGroups());
        writer.writeCollectionOfObjectValues("shares", this.getShares());
        writer.writeDoubleValue("sortOrder", this.getSortOrder());
        writer.writeCollectionOfObjectValues("tasks", this.getTasks());
        writer.writeOffsetDateTimeValue("updatedAt", this.getUpdatedAt());
        writer.writeCollectionOfObjectValues("userStates", this.getUserStates());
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
     * Sets the auditLogs property value. Only in the response when the request has `include=auditLogs`.
     * @param value Value to set for the auditLogs property.
     */
    public void setAuditLogs(@jakarta.annotation.Nullable final java.util.List<AuditLog> value) {
        this.auditLogs = value;
    }
    /**
     * Sets the color property value. The color property
     * @param value Value to set for the color property.
     */
    public void setColor(@jakarta.annotation.Nullable final String value) {
        this.color = value;
    }
    /**
     * Sets the createdAt property value. The createdAt property
     * @param value Value to set for the createdAt property.
     */
    public void setCreatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.createdAt = value;
    }
    /**
     * Sets the definition property value. The definition property
     * @param value Value to set for the definition property.
     */
    public void setDefinition(@jakarta.annotation.Nullable final TaskViewWithRelationsDefinition value) {
        this.definition = value;
    }
    /**
     * Sets the description property value. The description property
     * @param value Value to set for the description property.
     */
    public void setDescription(@jakarta.annotation.Nullable final String value) {
        this.description = value;
    }
    /**
     * Sets the eventLogs property value. Only in the response when the request has `include=eventLogs`.
     * @param value Value to set for the eventLogs property.
     */
    public void setEventLogs(@jakarta.annotation.Nullable final java.util.List<EventLog> value) {
        this.eventLogs = value;
    }
    /**
     * Sets the follows property value. Only in the response when the request has `include=follows`.
     * @param value Value to set for the follows property.
     */
    public void setFollows(@jakarta.annotation.Nullable final java.util.List<TaskViewWithRelationsFollows> value) {
        this.follows = value;
    }
    /**
     * Sets the icon property value. The icon property
     * @param value Value to set for the icon property.
     */
    public void setIcon(@jakarta.annotation.Nullable final String value) {
        this.icon = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the kind property value. The kind property
     * @param value Value to set for the kind property.
     */
    public void setKind(@jakarta.annotation.Nullable final TaskViewWithRelationsKind value) {
        this.kind = value;
    }
    /**
     * Sets the name property value. The name property
     * @param value Value to set for the name property.
     */
    public void setName(@jakarta.annotation.Nullable final String value) {
        this.name = value;
    }
    /**
     * Sets the owner property value. Only in the response when the request has `include=owner`.
     * @param value Value to set for the owner property.
     */
    public void setOwner(@jakarta.annotation.Nullable final TaskViewWithRelationsOwner value) {
        this.owner = value;
    }
    /**
     * Sets the ownerId property value. The ownerId property
     * @param value Value to set for the ownerId property.
     */
    public void setOwnerId(@jakarta.annotation.Nullable final String value) {
        this.ownerId = value;
    }
    /**
     * Sets the scope property value. The scope property
     * @param value Value to set for the scope property.
     */
    public void setScope(@jakarta.annotation.Nullable final TaskViewWithRelationsScope value) {
        this.scope = value;
    }
    /**
     * Sets the sharedWith property value. Only in the response when the request has `include=sharedWith`.
     * @param value Value to set for the sharedWith property.
     */
    public void setSharedWith(@jakarta.annotation.Nullable final java.util.List<User> value) {
        this.sharedWith = value;
    }
    /**
     * Sets the sharedWithGroups property value. Only in the response when the request has `include=sharedWithGroups`.
     * @param value Value to set for the sharedWithGroups property.
     */
    public void setSharedWithGroups(@jakarta.annotation.Nullable final java.util.List<TaskViewWithRelationsSharedWithGroups> value) {
        this.sharedWithGroups = value;
    }
    /**
     * Sets the shares property value. Only in the response when the request has `include=shares`.
     * @param value Value to set for the shares property.
     */
    public void setShares(@jakarta.annotation.Nullable final java.util.List<TaskShare> value) {
        this.shares = value;
    }
    /**
     * Sets the sortOrder property value. The sortOrder property
     * @param value Value to set for the sortOrder property.
     */
    public void setSortOrder(@jakarta.annotation.Nullable final Double value) {
        this.sortOrder = value;
    }
    /**
     * Sets the tasks property value. Only in the response when the request has `include=tasks`.
     * @param value Value to set for the tasks property.
     */
    public void setTasks(@jakarta.annotation.Nullable final java.util.List<TaskViewWithRelationsTasks> value) {
        this.tasks = value;
    }
    /**
     * Sets the updatedAt property value. The updatedAt property
     * @param value Value to set for the updatedAt property.
     */
    public void setUpdatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.updatedAt = value;
    }
    /**
     * Sets the userStates property value. Only in the response when the request has `include=userStates`.
     * @param value Value to set for the userStates property.
     */
    public void setUserStates(@jakarta.annotation.Nullable final java.util.List<TaskViewWithRelationsUserStates> value) {
        this.userStates = value;
    }
    /**
     * Composed type wrapper for classes {@link TaskViewWithRelationsDefinitionMember1}, {@link TaskViewWithRelationsDefinitionMember2}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class TaskViewWithRelationsDefinition implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link TaskViewWithRelationsDefinitionMember1}
         */
        private TaskViewWithRelationsDefinitionMember1 taskViewWithRelationsDefinitionMember1;
        /**
         * Composed type representation for type {@link TaskViewWithRelationsDefinitionMember2}
         */
        private TaskViewWithRelationsDefinitionMember2 taskViewWithRelationsDefinitionMember2;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link TaskViewWithRelationsDefinition}
         */
        @jakarta.annotation.Nonnull
        public static TaskViewWithRelationsDefinition createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final TaskViewWithRelationsDefinition result = new TaskViewWithRelationsDefinition();
            result.setTaskViewWithRelationsDefinitionMember1(new TaskViewWithRelationsDefinitionMember1());
            result.setTaskViewWithRelationsDefinitionMember2(new TaskViewWithRelationsDefinitionMember2());
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getTaskViewWithRelationsDefinitionMember1() != null || this.getTaskViewWithRelationsDefinitionMember2() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getTaskViewWithRelationsDefinitionMember1(), this.getTaskViewWithRelationsDefinitionMember2());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the TaskViewWithRelations_definitionMember1 property value. Composed type representation for type {@link TaskViewWithRelationsDefinitionMember1}
         * @return a {@link TaskViewWithRelationsDefinitionMember1}
         */
        @jakarta.annotation.Nullable
        public TaskViewWithRelationsDefinitionMember1 getTaskViewWithRelationsDefinitionMember1() {
            return this.taskViewWithRelationsDefinitionMember1;
        }
        /**
         * Gets the TaskViewWithRelations_definitionMember2 property value. Composed type representation for type {@link TaskViewWithRelationsDefinitionMember2}
         * @return a {@link TaskViewWithRelationsDefinitionMember2}
         */
        @jakarta.annotation.Nullable
        public TaskViewWithRelationsDefinitionMember2 getTaskViewWithRelationsDefinitionMember2() {
            return this.taskViewWithRelationsDefinitionMember2;
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getTaskViewWithRelationsDefinitionMember1(), this.getTaskViewWithRelationsDefinitionMember2());
        }
        /**
         * Sets the TaskViewWithRelations_definitionMember1 property value. Composed type representation for type {@link TaskViewWithRelationsDefinitionMember1}
         * @param value Value to set for the TaskViewWithRelations_definitionMember1 property.
         */
        public void setTaskViewWithRelationsDefinitionMember1(@jakarta.annotation.Nullable final TaskViewWithRelationsDefinitionMember1 value) {
            this.taskViewWithRelationsDefinitionMember1 = value;
        }
        /**
         * Sets the TaskViewWithRelations_definitionMember2 property value. Composed type representation for type {@link TaskViewWithRelationsDefinitionMember2}
         * @param value Value to set for the TaskViewWithRelations_definitionMember2 property.
         */
        public void setTaskViewWithRelationsDefinitionMember2(@jakarta.annotation.Nullable final TaskViewWithRelationsDefinitionMember2 value) {
            this.taskViewWithRelationsDefinitionMember2 = value;
        }
    }
}
