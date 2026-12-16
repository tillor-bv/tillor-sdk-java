package eu.tillor.sdk.generated.orgs.item.tasks;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.ComposedTypeWrapper;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.ParseNodeHelper;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class TasksPostRequestBodyActions implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The automationId property
     */
    private TasksPostRequestBodyActionsAutomationId automationId;
    /**
     * The color property
     */
    private TasksPostRequestBodyActionsColor color;
    /**
     * The confirmDescription property
     */
    private TasksPostRequestBodyActionsConfirmDescription confirmDescription;
    /**
     * The confirmLevel property
     */
    private TasksPostRequestBodyActionsConfirmLevel confirmLevel;
    /**
     * The confirmTitle property
     */
    private TasksPostRequestBodyActionsConfirmTitle confirmTitle;
    /**
     * The icon property
     */
    private TasksPostRequestBodyActionsIcon icon;
    /**
     * The id property
     */
    private String id;
    /**
     * The key property
     */
    private TasksPostRequestBodyActionsKey key;
    /**
     * The label property
     */
    private String label;
    /**
     * The requiresConfirmation property
     */
    private Boolean requiresConfirmation;
    /**
     * The requiresNote property
     */
    private Boolean requiresNote;
    /**
     * The tone property
     */
    private TasksPostRequestBodyActionsTone tone;
    /**
     * Instantiates a new {@link TasksPostRequestBodyActions} and sets the default values.
     */
    public TasksPostRequestBodyActions() {
        this.setAdditionalData(new HashMap<>());
        this.setRequiresConfirmation(false);
        this.setRequiresNote(false);
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link TasksPostRequestBodyActions}
     */
    @jakarta.annotation.Nonnull
    public static TasksPostRequestBodyActions createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new TasksPostRequestBodyActions();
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
     * @return a {@link TasksPostRequestBodyActionsAutomationId}
     */
    @jakarta.annotation.Nullable
    public TasksPostRequestBodyActionsAutomationId getAutomationId() {
        return this.automationId;
    }
    /**
     * Gets the color property value. The color property
     * @return a {@link TasksPostRequestBodyActionsColor}
     */
    @jakarta.annotation.Nullable
    public TasksPostRequestBodyActionsColor getColor() {
        return this.color;
    }
    /**
     * Gets the confirmDescription property value. The confirmDescription property
     * @return a {@link TasksPostRequestBodyActionsConfirmDescription}
     */
    @jakarta.annotation.Nullable
    public TasksPostRequestBodyActionsConfirmDescription getConfirmDescription() {
        return this.confirmDescription;
    }
    /**
     * Gets the confirmLevel property value. The confirmLevel property
     * @return a {@link TasksPostRequestBodyActionsConfirmLevel}
     */
    @jakarta.annotation.Nullable
    public TasksPostRequestBodyActionsConfirmLevel getConfirmLevel() {
        return this.confirmLevel;
    }
    /**
     * Gets the confirmTitle property value. The confirmTitle property
     * @return a {@link TasksPostRequestBodyActionsConfirmTitle}
     */
    @jakarta.annotation.Nullable
    public TasksPostRequestBodyActionsConfirmTitle getConfirmTitle() {
        return this.confirmTitle;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(12);
        deserializerMap.put("automationId", (n) -> { this.setAutomationId(n.getObjectValue(TasksPostRequestBodyActionsAutomationId::createFromDiscriminatorValue)); });
        deserializerMap.put("color", (n) -> { this.setColor(n.getEnumValue(TasksPostRequestBodyActionsColor::forValue)); });
        deserializerMap.put("confirmDescription", (n) -> { this.setConfirmDescription(n.getObjectValue(TasksPostRequestBodyActionsConfirmDescription::createFromDiscriminatorValue)); });
        deserializerMap.put("confirmLevel", (n) -> { this.setConfirmLevel(n.getObjectValue(TasksPostRequestBodyActionsConfirmLevel::createFromDiscriminatorValue)); });
        deserializerMap.put("confirmTitle", (n) -> { this.setConfirmTitle(n.getObjectValue(TasksPostRequestBodyActionsConfirmTitle::createFromDiscriminatorValue)); });
        deserializerMap.put("icon", (n) -> { this.setIcon(n.getObjectValue(TasksPostRequestBodyActionsIcon::createFromDiscriminatorValue)); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("key", (n) -> { this.setKey(n.getObjectValue(TasksPostRequestBodyActionsKey::createFromDiscriminatorValue)); });
        deserializerMap.put("label", (n) -> { this.setLabel(n.getStringValue()); });
        deserializerMap.put("requiresConfirmation", (n) -> { this.setRequiresConfirmation(n.getBooleanValue()); });
        deserializerMap.put("requiresNote", (n) -> { this.setRequiresNote(n.getBooleanValue()); });
        deserializerMap.put("tone", (n) -> { this.setTone(n.getEnumValue(TasksPostRequestBodyActionsTone::forValue)); });
        return deserializerMap;
    }
    /**
     * Gets the icon property value. The icon property
     * @return a {@link TasksPostRequestBodyActionsIcon}
     */
    @jakarta.annotation.Nullable
    public TasksPostRequestBodyActionsIcon getIcon() {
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
     * Gets the key property value. The key property
     * @return a {@link TasksPostRequestBodyActionsKey}
     */
    @jakarta.annotation.Nullable
    public TasksPostRequestBodyActionsKey getKey() {
        return this.key;
    }
    /**
     * Gets the label property value. The label property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getLabel() {
        return this.label;
    }
    /**
     * Gets the requiresConfirmation property value. The requiresConfirmation property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getRequiresConfirmation() {
        return this.requiresConfirmation;
    }
    /**
     * Gets the requiresNote property value. The requiresNote property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getRequiresNote() {
        return this.requiresNote;
    }
    /**
     * Gets the tone property value. The tone property
     * @return a {@link TasksPostRequestBodyActionsTone}
     */
    @jakarta.annotation.Nullable
    public TasksPostRequestBodyActionsTone getTone() {
        return this.tone;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("automationId", this.getAutomationId());
        writer.writeEnumValue("color", this.getColor());
        writer.writeObjectValue("confirmDescription", this.getConfirmDescription());
        writer.writeObjectValue("confirmLevel", this.getConfirmLevel());
        writer.writeObjectValue("confirmTitle", this.getConfirmTitle());
        writer.writeObjectValue("icon", this.getIcon());
        writer.writeStringValue("id", this.getId());
        writer.writeObjectValue("key", this.getKey());
        writer.writeStringValue("label", this.getLabel());
        writer.writeBooleanValue("requiresConfirmation", this.getRequiresConfirmation());
        writer.writeBooleanValue("requiresNote", this.getRequiresNote());
        writer.writeEnumValue("tone", this.getTone());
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
    public void setAutomationId(@jakarta.annotation.Nullable final TasksPostRequestBodyActionsAutomationId value) {
        this.automationId = value;
    }
    /**
     * Sets the color property value. The color property
     * @param value Value to set for the color property.
     */
    public void setColor(@jakarta.annotation.Nullable final TasksPostRequestBodyActionsColor value) {
        this.color = value;
    }
    /**
     * Sets the confirmDescription property value. The confirmDescription property
     * @param value Value to set for the confirmDescription property.
     */
    public void setConfirmDescription(@jakarta.annotation.Nullable final TasksPostRequestBodyActionsConfirmDescription value) {
        this.confirmDescription = value;
    }
    /**
     * Sets the confirmLevel property value. The confirmLevel property
     * @param value Value to set for the confirmLevel property.
     */
    public void setConfirmLevel(@jakarta.annotation.Nullable final TasksPostRequestBodyActionsConfirmLevel value) {
        this.confirmLevel = value;
    }
    /**
     * Sets the confirmTitle property value. The confirmTitle property
     * @param value Value to set for the confirmTitle property.
     */
    public void setConfirmTitle(@jakarta.annotation.Nullable final TasksPostRequestBodyActionsConfirmTitle value) {
        this.confirmTitle = value;
    }
    /**
     * Sets the icon property value. The icon property
     * @param value Value to set for the icon property.
     */
    public void setIcon(@jakarta.annotation.Nullable final TasksPostRequestBodyActionsIcon value) {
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
     * Sets the key property value. The key property
     * @param value Value to set for the key property.
     */
    public void setKey(@jakarta.annotation.Nullable final TasksPostRequestBodyActionsKey value) {
        this.key = value;
    }
    /**
     * Sets the label property value. The label property
     * @param value Value to set for the label property.
     */
    public void setLabel(@jakarta.annotation.Nullable final String value) {
        this.label = value;
    }
    /**
     * Sets the requiresConfirmation property value. The requiresConfirmation property
     * @param value Value to set for the requiresConfirmation property.
     */
    public void setRequiresConfirmation(@jakarta.annotation.Nullable final Boolean value) {
        this.requiresConfirmation = value;
    }
    /**
     * Sets the requiresNote property value. The requiresNote property
     * @param value Value to set for the requiresNote property.
     */
    public void setRequiresNote(@jakarta.annotation.Nullable final Boolean value) {
        this.requiresNote = value;
    }
    /**
     * Sets the tone property value. The tone property
     * @param value Value to set for the tone property.
     */
    public void setTone(@jakarta.annotation.Nullable final TasksPostRequestBodyActionsTone value) {
        this.tone = value;
    }
    /**
     * Composed type wrapper for classes {@link String}, {@link TasksPostRequestBodyActionsAutomationIdMember1}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class TasksPostRequestBodyActionsAutomationId implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Composed type representation for type {@link TasksPostRequestBodyActionsAutomationIdMember1}
         */
        private TasksPostRequestBodyActionsAutomationIdMember1 tasksPostRequestBodyActionsAutomationIdMember1;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link TasksPostRequestBodyActionsAutomationId}
         */
        @jakarta.annotation.Nonnull
        public static TasksPostRequestBodyActionsAutomationId createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final TasksPostRequestBodyActionsAutomationId result = new TasksPostRequestBodyActionsAutomationId();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setTasksPostRequestBodyActionsAutomationIdMember1(new TasksPostRequestBodyActionsAutomationIdMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getTasksPostRequestBodyActionsAutomationIdMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getTasksPostRequestBodyActionsAutomationIdMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the string property value. Composed type representation for type {@link String}
         * @return a {@link String}
         */
        @jakarta.annotation.Nullable
        public String getString() {
            return this.string;
        }
        /**
         * Gets the tasksPostRequestBody_actions_automationIdMember1 property value. Composed type representation for type {@link TasksPostRequestBodyActionsAutomationIdMember1}
         * @return a {@link TasksPostRequestBodyActionsAutomationIdMember1}
         */
        @jakarta.annotation.Nullable
        public TasksPostRequestBodyActionsAutomationIdMember1 getTasksPostRequestBodyActionsAutomationIdMember1() {
            return this.tasksPostRequestBodyActionsAutomationIdMember1;
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            if (this.getString() != null) {
                writer.writeStringValue(null, this.getString());
            } else {
                writer.writeObjectValue(null, this.getTasksPostRequestBodyActionsAutomationIdMember1());
            }
        }
        /**
         * Sets the string property value. Composed type representation for type {@link String}
         * @param value Value to set for the string property.
         */
        public void setString(@jakarta.annotation.Nullable final String value) {
            this.string = value;
        }
        /**
         * Sets the tasksPostRequestBody_actions_automationIdMember1 property value. Composed type representation for type {@link TasksPostRequestBodyActionsAutomationIdMember1}
         * @param value Value to set for the tasksPostRequestBody_actions_automationIdMember1 property.
         */
        public void setTasksPostRequestBodyActionsAutomationIdMember1(@jakarta.annotation.Nullable final TasksPostRequestBodyActionsAutomationIdMember1 value) {
            this.tasksPostRequestBodyActionsAutomationIdMember1 = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link String}, {@link TasksPostRequestBodyActionsConfirmDescriptionMember1}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class TasksPostRequestBodyActionsConfirmDescription implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Composed type representation for type {@link TasksPostRequestBodyActionsConfirmDescriptionMember1}
         */
        private TasksPostRequestBodyActionsConfirmDescriptionMember1 tasksPostRequestBodyActionsConfirmDescriptionMember1;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link TasksPostRequestBodyActionsConfirmDescription}
         */
        @jakarta.annotation.Nonnull
        public static TasksPostRequestBodyActionsConfirmDescription createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final TasksPostRequestBodyActionsConfirmDescription result = new TasksPostRequestBodyActionsConfirmDescription();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setTasksPostRequestBodyActionsConfirmDescriptionMember1(new TasksPostRequestBodyActionsConfirmDescriptionMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getTasksPostRequestBodyActionsConfirmDescriptionMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getTasksPostRequestBodyActionsConfirmDescriptionMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the string property value. Composed type representation for type {@link String}
         * @return a {@link String}
         */
        @jakarta.annotation.Nullable
        public String getString() {
            return this.string;
        }
        /**
         * Gets the tasksPostRequestBody_actions_confirmDescriptionMember1 property value. Composed type representation for type {@link TasksPostRequestBodyActionsConfirmDescriptionMember1}
         * @return a {@link TasksPostRequestBodyActionsConfirmDescriptionMember1}
         */
        @jakarta.annotation.Nullable
        public TasksPostRequestBodyActionsConfirmDescriptionMember1 getTasksPostRequestBodyActionsConfirmDescriptionMember1() {
            return this.tasksPostRequestBodyActionsConfirmDescriptionMember1;
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            if (this.getString() != null) {
                writer.writeStringValue(null, this.getString());
            } else {
                writer.writeObjectValue(null, this.getTasksPostRequestBodyActionsConfirmDescriptionMember1());
            }
        }
        /**
         * Sets the string property value. Composed type representation for type {@link String}
         * @param value Value to set for the string property.
         */
        public void setString(@jakarta.annotation.Nullable final String value) {
            this.string = value;
        }
        /**
         * Sets the tasksPostRequestBody_actions_confirmDescriptionMember1 property value. Composed type representation for type {@link TasksPostRequestBodyActionsConfirmDescriptionMember1}
         * @param value Value to set for the tasksPostRequestBody_actions_confirmDescriptionMember1 property.
         */
        public void setTasksPostRequestBodyActionsConfirmDescriptionMember1(@jakarta.annotation.Nullable final TasksPostRequestBodyActionsConfirmDescriptionMember1 value) {
            this.tasksPostRequestBodyActionsConfirmDescriptionMember1 = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link String}, {@link TasksPostRequestBodyActionsConfirmLevelMember1}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class TasksPostRequestBodyActionsConfirmLevel implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Composed type representation for type {@link TasksPostRequestBodyActionsConfirmLevelMember1}
         */
        private TasksPostRequestBodyActionsConfirmLevelMember1 tasksPostRequestBodyActionsConfirmLevelMember1;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link TasksPostRequestBodyActionsConfirmLevel}
         */
        @jakarta.annotation.Nonnull
        public static TasksPostRequestBodyActionsConfirmLevel createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final TasksPostRequestBodyActionsConfirmLevel result = new TasksPostRequestBodyActionsConfirmLevel();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setTasksPostRequestBodyActionsConfirmLevelMember1(new TasksPostRequestBodyActionsConfirmLevelMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getTasksPostRequestBodyActionsConfirmLevelMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getTasksPostRequestBodyActionsConfirmLevelMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the string property value. Composed type representation for type {@link String}
         * @return a {@link String}
         */
        @jakarta.annotation.Nullable
        public String getString() {
            return this.string;
        }
        /**
         * Gets the tasksPostRequestBody_actions_confirmLevelMember1 property value. Composed type representation for type {@link TasksPostRequestBodyActionsConfirmLevelMember1}
         * @return a {@link TasksPostRequestBodyActionsConfirmLevelMember1}
         */
        @jakarta.annotation.Nullable
        public TasksPostRequestBodyActionsConfirmLevelMember1 getTasksPostRequestBodyActionsConfirmLevelMember1() {
            return this.tasksPostRequestBodyActionsConfirmLevelMember1;
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            if (this.getString() != null) {
                writer.writeStringValue(null, this.getString());
            } else {
                writer.writeObjectValue(null, this.getTasksPostRequestBodyActionsConfirmLevelMember1());
            }
        }
        /**
         * Sets the string property value. Composed type representation for type {@link String}
         * @param value Value to set for the string property.
         */
        public void setString(@jakarta.annotation.Nullable final String value) {
            this.string = value;
        }
        /**
         * Sets the tasksPostRequestBody_actions_confirmLevelMember1 property value. Composed type representation for type {@link TasksPostRequestBodyActionsConfirmLevelMember1}
         * @param value Value to set for the tasksPostRequestBody_actions_confirmLevelMember1 property.
         */
        public void setTasksPostRequestBodyActionsConfirmLevelMember1(@jakarta.annotation.Nullable final TasksPostRequestBodyActionsConfirmLevelMember1 value) {
            this.tasksPostRequestBodyActionsConfirmLevelMember1 = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link String}, {@link TasksPostRequestBodyActionsConfirmTitleMember1}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class TasksPostRequestBodyActionsConfirmTitle implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Composed type representation for type {@link TasksPostRequestBodyActionsConfirmTitleMember1}
         */
        private TasksPostRequestBodyActionsConfirmTitleMember1 tasksPostRequestBodyActionsConfirmTitleMember1;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link TasksPostRequestBodyActionsConfirmTitle}
         */
        @jakarta.annotation.Nonnull
        public static TasksPostRequestBodyActionsConfirmTitle createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final TasksPostRequestBodyActionsConfirmTitle result = new TasksPostRequestBodyActionsConfirmTitle();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setTasksPostRequestBodyActionsConfirmTitleMember1(new TasksPostRequestBodyActionsConfirmTitleMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getTasksPostRequestBodyActionsConfirmTitleMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getTasksPostRequestBodyActionsConfirmTitleMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the string property value. Composed type representation for type {@link String}
         * @return a {@link String}
         */
        @jakarta.annotation.Nullable
        public String getString() {
            return this.string;
        }
        /**
         * Gets the tasksPostRequestBody_actions_confirmTitleMember1 property value. Composed type representation for type {@link TasksPostRequestBodyActionsConfirmTitleMember1}
         * @return a {@link TasksPostRequestBodyActionsConfirmTitleMember1}
         */
        @jakarta.annotation.Nullable
        public TasksPostRequestBodyActionsConfirmTitleMember1 getTasksPostRequestBodyActionsConfirmTitleMember1() {
            return this.tasksPostRequestBodyActionsConfirmTitleMember1;
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            if (this.getString() != null) {
                writer.writeStringValue(null, this.getString());
            } else {
                writer.writeObjectValue(null, this.getTasksPostRequestBodyActionsConfirmTitleMember1());
            }
        }
        /**
         * Sets the string property value. Composed type representation for type {@link String}
         * @param value Value to set for the string property.
         */
        public void setString(@jakarta.annotation.Nullable final String value) {
            this.string = value;
        }
        /**
         * Sets the tasksPostRequestBody_actions_confirmTitleMember1 property value. Composed type representation for type {@link TasksPostRequestBodyActionsConfirmTitleMember1}
         * @param value Value to set for the tasksPostRequestBody_actions_confirmTitleMember1 property.
         */
        public void setTasksPostRequestBodyActionsConfirmTitleMember1(@jakarta.annotation.Nullable final TasksPostRequestBodyActionsConfirmTitleMember1 value) {
            this.tasksPostRequestBodyActionsConfirmTitleMember1 = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link String}, {@link TasksPostRequestBodyActionsIconMember1}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class TasksPostRequestBodyActionsIcon implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Composed type representation for type {@link TasksPostRequestBodyActionsIconMember1}
         */
        private TasksPostRequestBodyActionsIconMember1 tasksPostRequestBodyActionsIconMember1;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link TasksPostRequestBodyActionsIcon}
         */
        @jakarta.annotation.Nonnull
        public static TasksPostRequestBodyActionsIcon createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final TasksPostRequestBodyActionsIcon result = new TasksPostRequestBodyActionsIcon();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setTasksPostRequestBodyActionsIconMember1(new TasksPostRequestBodyActionsIconMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getTasksPostRequestBodyActionsIconMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getTasksPostRequestBodyActionsIconMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the string property value. Composed type representation for type {@link String}
         * @return a {@link String}
         */
        @jakarta.annotation.Nullable
        public String getString() {
            return this.string;
        }
        /**
         * Gets the tasksPostRequestBody_actions_iconMember1 property value. Composed type representation for type {@link TasksPostRequestBodyActionsIconMember1}
         * @return a {@link TasksPostRequestBodyActionsIconMember1}
         */
        @jakarta.annotation.Nullable
        public TasksPostRequestBodyActionsIconMember1 getTasksPostRequestBodyActionsIconMember1() {
            return this.tasksPostRequestBodyActionsIconMember1;
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            if (this.getString() != null) {
                writer.writeStringValue(null, this.getString());
            } else {
                writer.writeObjectValue(null, this.getTasksPostRequestBodyActionsIconMember1());
            }
        }
        /**
         * Sets the string property value. Composed type representation for type {@link String}
         * @param value Value to set for the string property.
         */
        public void setString(@jakarta.annotation.Nullable final String value) {
            this.string = value;
        }
        /**
         * Sets the tasksPostRequestBody_actions_iconMember1 property value. Composed type representation for type {@link TasksPostRequestBodyActionsIconMember1}
         * @param value Value to set for the tasksPostRequestBody_actions_iconMember1 property.
         */
        public void setTasksPostRequestBodyActionsIconMember1(@jakarta.annotation.Nullable final TasksPostRequestBodyActionsIconMember1 value) {
            this.tasksPostRequestBodyActionsIconMember1 = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link String}, {@link TasksPostRequestBodyActionsKeyMember1}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class TasksPostRequestBodyActionsKey implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Composed type representation for type {@link TasksPostRequestBodyActionsKeyMember1}
         */
        private TasksPostRequestBodyActionsKeyMember1 tasksPostRequestBodyActionsKeyMember1;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link TasksPostRequestBodyActionsKey}
         */
        @jakarta.annotation.Nonnull
        public static TasksPostRequestBodyActionsKey createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final TasksPostRequestBodyActionsKey result = new TasksPostRequestBodyActionsKey();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setTasksPostRequestBodyActionsKeyMember1(new TasksPostRequestBodyActionsKeyMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getTasksPostRequestBodyActionsKeyMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getTasksPostRequestBodyActionsKeyMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the string property value. Composed type representation for type {@link String}
         * @return a {@link String}
         */
        @jakarta.annotation.Nullable
        public String getString() {
            return this.string;
        }
        /**
         * Gets the tasksPostRequestBody_actions_keyMember1 property value. Composed type representation for type {@link TasksPostRequestBodyActionsKeyMember1}
         * @return a {@link TasksPostRequestBodyActionsKeyMember1}
         */
        @jakarta.annotation.Nullable
        public TasksPostRequestBodyActionsKeyMember1 getTasksPostRequestBodyActionsKeyMember1() {
            return this.tasksPostRequestBodyActionsKeyMember1;
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            if (this.getString() != null) {
                writer.writeStringValue(null, this.getString());
            } else {
                writer.writeObjectValue(null, this.getTasksPostRequestBodyActionsKeyMember1());
            }
        }
        /**
         * Sets the string property value. Composed type representation for type {@link String}
         * @param value Value to set for the string property.
         */
        public void setString(@jakarta.annotation.Nullable final String value) {
            this.string = value;
        }
        /**
         * Sets the tasksPostRequestBody_actions_keyMember1 property value. Composed type representation for type {@link TasksPostRequestBodyActionsKeyMember1}
         * @param value Value to set for the tasksPostRequestBody_actions_keyMember1 property.
         */
        public void setTasksPostRequestBodyActionsKeyMember1(@jakarta.annotation.Nullable final TasksPostRequestBodyActionsKeyMember1 value) {
            this.tasksPostRequestBodyActionsKeyMember1 = value;
        }
    }
}
