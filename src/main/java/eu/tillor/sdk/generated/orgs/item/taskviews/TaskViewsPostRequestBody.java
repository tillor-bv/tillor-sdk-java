package eu.tillor.sdk.generated.orgs.item.taskviews;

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
public class TaskViewsPostRequestBody implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The color property
     */
    private TaskViewsPostRequestBodyColor color;
    /**
     * The definition property
     */
    private TaskViewsPostRequestBodyDefinition definition;
    /**
     * The description property
     */
    private TaskViewsPostRequestBodyDescription description;
    /**
     * The icon property
     */
    private TaskViewsPostRequestBodyIcon icon;
    /**
     * The kind property
     */
    private TaskViewsPostRequestBodyKind kind;
    /**
     * The name property
     */
    private String name;
    /**
     * The scope property
     */
    private TaskViewsPostRequestBodyScope scope;
    /**
     * The sharedWithGroupIds property
     */
    private java.util.List<String> sharedWithGroupIds;
    /**
     * The sharedWithIds property
     */
    private java.util.List<String> sharedWithIds;
    /**
     * The taskIds property
     */
    private java.util.List<String> taskIds;
    /**
     * Instantiates a new {@link TaskViewsPostRequestBody} and sets the default values.
     */
    public TaskViewsPostRequestBody() {
        this.setAdditionalData(new HashMap<>());
        this.setKind(TaskViewsPostRequestBodyKind.forValue("SMART"));
        this.setScope(TaskViewsPostRequestBodyScope.forValue("PERSONAL"));
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link TaskViewsPostRequestBody}
     */
    @jakarta.annotation.Nonnull
    public static TaskViewsPostRequestBody createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new TaskViewsPostRequestBody();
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
     * Gets the color property value. The color property
     * @return a {@link TaskViewsPostRequestBodyColor}
     */
    @jakarta.annotation.Nullable
    public TaskViewsPostRequestBodyColor getColor() {
        return this.color;
    }
    /**
     * Gets the definition property value. The definition property
     * @return a {@link TaskViewsPostRequestBodyDefinition}
     */
    @jakarta.annotation.Nullable
    public TaskViewsPostRequestBodyDefinition getDefinition() {
        return this.definition;
    }
    /**
     * Gets the description property value. The description property
     * @return a {@link TaskViewsPostRequestBodyDescription}
     */
    @jakarta.annotation.Nullable
    public TaskViewsPostRequestBodyDescription getDescription() {
        return this.description;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(10);
        deserializerMap.put("color", (n) -> { this.setColor(n.getObjectValue(TaskViewsPostRequestBodyColor::createFromDiscriminatorValue)); });
        deserializerMap.put("definition", (n) -> { this.setDefinition(n.getObjectValue(TaskViewsPostRequestBodyDefinition::createFromDiscriminatorValue)); });
        deserializerMap.put("description", (n) -> { this.setDescription(n.getObjectValue(TaskViewsPostRequestBodyDescription::createFromDiscriminatorValue)); });
        deserializerMap.put("icon", (n) -> { this.setIcon(n.getObjectValue(TaskViewsPostRequestBodyIcon::createFromDiscriminatorValue)); });
        deserializerMap.put("kind", (n) -> { this.setKind(n.getEnumValue(TaskViewsPostRequestBodyKind::forValue)); });
        deserializerMap.put("name", (n) -> { this.setName(n.getStringValue()); });
        deserializerMap.put("scope", (n) -> { this.setScope(n.getEnumValue(TaskViewsPostRequestBodyScope::forValue)); });
        deserializerMap.put("sharedWithGroupIds", (n) -> { this.setSharedWithGroupIds(n.getCollectionOfPrimitiveValues(String.class)); });
        deserializerMap.put("sharedWithIds", (n) -> { this.setSharedWithIds(n.getCollectionOfPrimitiveValues(String.class)); });
        deserializerMap.put("taskIds", (n) -> { this.setTaskIds(n.getCollectionOfPrimitiveValues(String.class)); });
        return deserializerMap;
    }
    /**
     * Gets the icon property value. The icon property
     * @return a {@link TaskViewsPostRequestBodyIcon}
     */
    @jakarta.annotation.Nullable
    public TaskViewsPostRequestBodyIcon getIcon() {
        return this.icon;
    }
    /**
     * Gets the kind property value. The kind property
     * @return a {@link TaskViewsPostRequestBodyKind}
     */
    @jakarta.annotation.Nullable
    public TaskViewsPostRequestBodyKind getKind() {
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
     * Gets the scope property value. The scope property
     * @return a {@link TaskViewsPostRequestBodyScope}
     */
    @jakarta.annotation.Nullable
    public TaskViewsPostRequestBodyScope getScope() {
        return this.scope;
    }
    /**
     * Gets the sharedWithGroupIds property value. The sharedWithGroupIds property
     * @return a {@link java.util.List<String>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<String> getSharedWithGroupIds() {
        return this.sharedWithGroupIds;
    }
    /**
     * Gets the sharedWithIds property value. The sharedWithIds property
     * @return a {@link java.util.List<String>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<String> getSharedWithIds() {
        return this.sharedWithIds;
    }
    /**
     * Gets the taskIds property value. The taskIds property
     * @return a {@link java.util.List<String>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<String> getTaskIds() {
        return this.taskIds;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("color", this.getColor());
        writer.writeObjectValue("definition", this.getDefinition());
        writer.writeObjectValue("description", this.getDescription());
        writer.writeObjectValue("icon", this.getIcon());
        writer.writeEnumValue("kind", this.getKind());
        writer.writeStringValue("name", this.getName());
        writer.writeEnumValue("scope", this.getScope());
        writer.writeCollectionOfPrimitiveValues("sharedWithGroupIds", this.getSharedWithGroupIds());
        writer.writeCollectionOfPrimitiveValues("sharedWithIds", this.getSharedWithIds());
        writer.writeCollectionOfPrimitiveValues("taskIds", this.getTaskIds());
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
     * Sets the color property value. The color property
     * @param value Value to set for the color property.
     */
    public void setColor(@jakarta.annotation.Nullable final TaskViewsPostRequestBodyColor value) {
        this.color = value;
    }
    /**
     * Sets the definition property value. The definition property
     * @param value Value to set for the definition property.
     */
    public void setDefinition(@jakarta.annotation.Nullable final TaskViewsPostRequestBodyDefinition value) {
        this.definition = value;
    }
    /**
     * Sets the description property value. The description property
     * @param value Value to set for the description property.
     */
    public void setDescription(@jakarta.annotation.Nullable final TaskViewsPostRequestBodyDescription value) {
        this.description = value;
    }
    /**
     * Sets the icon property value. The icon property
     * @param value Value to set for the icon property.
     */
    public void setIcon(@jakarta.annotation.Nullable final TaskViewsPostRequestBodyIcon value) {
        this.icon = value;
    }
    /**
     * Sets the kind property value. The kind property
     * @param value Value to set for the kind property.
     */
    public void setKind(@jakarta.annotation.Nullable final TaskViewsPostRequestBodyKind value) {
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
     * Sets the scope property value. The scope property
     * @param value Value to set for the scope property.
     */
    public void setScope(@jakarta.annotation.Nullable final TaskViewsPostRequestBodyScope value) {
        this.scope = value;
    }
    /**
     * Sets the sharedWithGroupIds property value. The sharedWithGroupIds property
     * @param value Value to set for the sharedWithGroupIds property.
     */
    public void setSharedWithGroupIds(@jakarta.annotation.Nullable final java.util.List<String> value) {
        this.sharedWithGroupIds = value;
    }
    /**
     * Sets the sharedWithIds property value. The sharedWithIds property
     * @param value Value to set for the sharedWithIds property.
     */
    public void setSharedWithIds(@jakarta.annotation.Nullable final java.util.List<String> value) {
        this.sharedWithIds = value;
    }
    /**
     * Sets the taskIds property value. The taskIds property
     * @param value Value to set for the taskIds property.
     */
    public void setTaskIds(@jakarta.annotation.Nullable final java.util.List<String> value) {
        this.taskIds = value;
    }
    /**
     * Composed type wrapper for classes {@link String}, {@link TaskViewsPostRequestBodyColorMember1}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class TaskViewsPostRequestBodyColor implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Composed type representation for type {@link TaskViewsPostRequestBodyColorMember1}
         */
        private TaskViewsPostRequestBodyColorMember1 taskViewsPostRequestBodyColorMember1;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link TaskViewsPostRequestBodyColor}
         */
        @jakarta.annotation.Nonnull
        public static TaskViewsPostRequestBodyColor createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final TaskViewsPostRequestBodyColor result = new TaskViewsPostRequestBodyColor();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setTaskViewsPostRequestBodyColorMember1(new TaskViewsPostRequestBodyColorMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getTaskViewsPostRequestBodyColorMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getTaskViewsPostRequestBodyColorMember1());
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
         * Gets the taskViewsPostRequestBody_colorMember1 property value. Composed type representation for type {@link TaskViewsPostRequestBodyColorMember1}
         * @return a {@link TaskViewsPostRequestBodyColorMember1}
         */
        @jakarta.annotation.Nullable
        public TaskViewsPostRequestBodyColorMember1 getTaskViewsPostRequestBodyColorMember1() {
            return this.taskViewsPostRequestBodyColorMember1;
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
                writer.writeObjectValue(null, this.getTaskViewsPostRequestBodyColorMember1());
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
         * Sets the taskViewsPostRequestBody_colorMember1 property value. Composed type representation for type {@link TaskViewsPostRequestBodyColorMember1}
         * @param value Value to set for the taskViewsPostRequestBody_colorMember1 property.
         */
        public void setTaskViewsPostRequestBodyColorMember1(@jakarta.annotation.Nullable final TaskViewsPostRequestBodyColorMember1 value) {
            this.taskViewsPostRequestBodyColorMember1 = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link String}, {@link TaskViewsPostRequestBodyDescriptionMember1}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class TaskViewsPostRequestBodyDescription implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Composed type representation for type {@link TaskViewsPostRequestBodyDescriptionMember1}
         */
        private TaskViewsPostRequestBodyDescriptionMember1 taskViewsPostRequestBodyDescriptionMember1;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link TaskViewsPostRequestBodyDescription}
         */
        @jakarta.annotation.Nonnull
        public static TaskViewsPostRequestBodyDescription createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final TaskViewsPostRequestBodyDescription result = new TaskViewsPostRequestBodyDescription();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setTaskViewsPostRequestBodyDescriptionMember1(new TaskViewsPostRequestBodyDescriptionMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getTaskViewsPostRequestBodyDescriptionMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getTaskViewsPostRequestBodyDescriptionMember1());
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
         * Gets the taskViewsPostRequestBody_descriptionMember1 property value. Composed type representation for type {@link TaskViewsPostRequestBodyDescriptionMember1}
         * @return a {@link TaskViewsPostRequestBodyDescriptionMember1}
         */
        @jakarta.annotation.Nullable
        public TaskViewsPostRequestBodyDescriptionMember1 getTaskViewsPostRequestBodyDescriptionMember1() {
            return this.taskViewsPostRequestBodyDescriptionMember1;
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
                writer.writeObjectValue(null, this.getTaskViewsPostRequestBodyDescriptionMember1());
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
         * Sets the taskViewsPostRequestBody_descriptionMember1 property value. Composed type representation for type {@link TaskViewsPostRequestBodyDescriptionMember1}
         * @param value Value to set for the taskViewsPostRequestBody_descriptionMember1 property.
         */
        public void setTaskViewsPostRequestBodyDescriptionMember1(@jakarta.annotation.Nullable final TaskViewsPostRequestBodyDescriptionMember1 value) {
            this.taskViewsPostRequestBodyDescriptionMember1 = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link String}, {@link TaskViewsPostRequestBodyIconMember1}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class TaskViewsPostRequestBodyIcon implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Composed type representation for type {@link TaskViewsPostRequestBodyIconMember1}
         */
        private TaskViewsPostRequestBodyIconMember1 taskViewsPostRequestBodyIconMember1;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link TaskViewsPostRequestBodyIcon}
         */
        @jakarta.annotation.Nonnull
        public static TaskViewsPostRequestBodyIcon createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final TaskViewsPostRequestBodyIcon result = new TaskViewsPostRequestBodyIcon();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setTaskViewsPostRequestBodyIconMember1(new TaskViewsPostRequestBodyIconMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getTaskViewsPostRequestBodyIconMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getTaskViewsPostRequestBodyIconMember1());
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
         * Gets the taskViewsPostRequestBody_iconMember1 property value. Composed type representation for type {@link TaskViewsPostRequestBodyIconMember1}
         * @return a {@link TaskViewsPostRequestBodyIconMember1}
         */
        @jakarta.annotation.Nullable
        public TaskViewsPostRequestBodyIconMember1 getTaskViewsPostRequestBodyIconMember1() {
            return this.taskViewsPostRequestBodyIconMember1;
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
                writer.writeObjectValue(null, this.getTaskViewsPostRequestBodyIconMember1());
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
         * Sets the taskViewsPostRequestBody_iconMember1 property value. Composed type representation for type {@link TaskViewsPostRequestBodyIconMember1}
         * @param value Value to set for the taskViewsPostRequestBody_iconMember1 property.
         */
        public void setTaskViewsPostRequestBodyIconMember1(@jakarta.annotation.Nullable final TaskViewsPostRequestBodyIconMember1 value) {
            this.taskViewsPostRequestBodyIconMember1 = value;
        }
    }
}
