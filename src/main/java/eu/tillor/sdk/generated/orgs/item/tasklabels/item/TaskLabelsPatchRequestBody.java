package eu.tillor.sdk.generated.orgs.item.tasklabels.item;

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
public class TaskLabelsPatchRequestBody implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The color property
     */
    private TaskLabelsPatchRequestBodyColor color;
    /**
     * The description property
     */
    private TaskLabelsPatchRequestBodyDescription description;
    /**
     * The name property
     */
    private String name;
    /**
     * The targetDays property
     */
    private TaskLabelsPatchRequestBodyTargetDays targetDays;
    /**
     * Instantiates a new {@link TaskLabelsPatchRequestBody} and sets the default values.
     */
    public TaskLabelsPatchRequestBody() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link TaskLabelsPatchRequestBody}
     */
    @jakarta.annotation.Nonnull
    public static TaskLabelsPatchRequestBody createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new TaskLabelsPatchRequestBody();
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
     * @return a {@link TaskLabelsPatchRequestBodyColor}
     */
    @jakarta.annotation.Nullable
    public TaskLabelsPatchRequestBodyColor getColor() {
        return this.color;
    }
    /**
     * Gets the description property value. The description property
     * @return a {@link TaskLabelsPatchRequestBodyDescription}
     */
    @jakarta.annotation.Nullable
    public TaskLabelsPatchRequestBodyDescription getDescription() {
        return this.description;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(4);
        deserializerMap.put("color", (n) -> { this.setColor(n.getEnumValue(TaskLabelsPatchRequestBodyColor::forValue)); });
        deserializerMap.put("description", (n) -> { this.setDescription(n.getObjectValue(TaskLabelsPatchRequestBodyDescription::createFromDiscriminatorValue)); });
        deserializerMap.put("name", (n) -> { this.setName(n.getStringValue()); });
        deserializerMap.put("targetDays", (n) -> { this.setTargetDays(n.getObjectValue(TaskLabelsPatchRequestBodyTargetDays::createFromDiscriminatorValue)); });
        return deserializerMap;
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
     * Gets the targetDays property value. The targetDays property
     * @return a {@link TaskLabelsPatchRequestBodyTargetDays}
     */
    @jakarta.annotation.Nullable
    public TaskLabelsPatchRequestBodyTargetDays getTargetDays() {
        return this.targetDays;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeEnumValue("color", this.getColor());
        writer.writeObjectValue("description", this.getDescription());
        writer.writeStringValue("name", this.getName());
        writer.writeObjectValue("targetDays", this.getTargetDays());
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
    public void setColor(@jakarta.annotation.Nullable final TaskLabelsPatchRequestBodyColor value) {
        this.color = value;
    }
    /**
     * Sets the description property value. The description property
     * @param value Value to set for the description property.
     */
    public void setDescription(@jakarta.annotation.Nullable final TaskLabelsPatchRequestBodyDescription value) {
        this.description = value;
    }
    /**
     * Sets the name property value. The name property
     * @param value Value to set for the name property.
     */
    public void setName(@jakarta.annotation.Nullable final String value) {
        this.name = value;
    }
    /**
     * Sets the targetDays property value. The targetDays property
     * @param value Value to set for the targetDays property.
     */
    public void setTargetDays(@jakarta.annotation.Nullable final TaskLabelsPatchRequestBodyTargetDays value) {
        this.targetDays = value;
    }
    /**
     * Composed type wrapper for classes {@link String}, {@link TaskLabelsPatchRequestBodyDescriptionMember1}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class TaskLabelsPatchRequestBodyDescription implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Composed type representation for type {@link TaskLabelsPatchRequestBodyDescriptionMember1}
         */
        private TaskLabelsPatchRequestBodyDescriptionMember1 taskLabelsPatchRequestBodyDescriptionMember1;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link TaskLabelsPatchRequestBodyDescription}
         */
        @jakarta.annotation.Nonnull
        public static TaskLabelsPatchRequestBodyDescription createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final TaskLabelsPatchRequestBodyDescription result = new TaskLabelsPatchRequestBodyDescription();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setTaskLabelsPatchRequestBodyDescriptionMember1(new TaskLabelsPatchRequestBodyDescriptionMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getTaskLabelsPatchRequestBodyDescriptionMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getTaskLabelsPatchRequestBodyDescriptionMember1());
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
         * Gets the TaskLabelsPatchRequestBody_descriptionMember1 property value. Composed type representation for type {@link TaskLabelsPatchRequestBodyDescriptionMember1}
         * @return a {@link TaskLabelsPatchRequestBodyDescriptionMember1}
         */
        @jakarta.annotation.Nullable
        public TaskLabelsPatchRequestBodyDescriptionMember1 getTaskLabelsPatchRequestBodyDescriptionMember1() {
            return this.taskLabelsPatchRequestBodyDescriptionMember1;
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
                writer.writeObjectValue(null, this.getTaskLabelsPatchRequestBodyDescriptionMember1());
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
         * Sets the TaskLabelsPatchRequestBody_descriptionMember1 property value. Composed type representation for type {@link TaskLabelsPatchRequestBodyDescriptionMember1}
         * @param value Value to set for the TaskLabelsPatchRequestBody_descriptionMember1 property.
         */
        public void setTaskLabelsPatchRequestBodyDescriptionMember1(@jakarta.annotation.Nullable final TaskLabelsPatchRequestBodyDescriptionMember1 value) {
            this.taskLabelsPatchRequestBodyDescriptionMember1 = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link Integer}, {@link TaskLabelsPatchRequestBodyTargetDaysMember1}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class TaskLabelsPatchRequestBodyTargetDays implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link Integer}
         */
        private Integer integer;
        /**
         * Composed type representation for type {@link TaskLabelsPatchRequestBodyTargetDaysMember1}
         */
        private TaskLabelsPatchRequestBodyTargetDaysMember1 taskLabelsPatchRequestBodyTargetDaysMember1;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link TaskLabelsPatchRequestBodyTargetDays}
         */
        @jakarta.annotation.Nonnull
        public static TaskLabelsPatchRequestBodyTargetDays createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final TaskLabelsPatchRequestBodyTargetDays result = new TaskLabelsPatchRequestBodyTargetDays();
            if (parseNode.getIntegerValue() != null) {
                result.setInteger(parseNode.getIntegerValue());
            } else {
                result.setTaskLabelsPatchRequestBodyTargetDaysMember1(new TaskLabelsPatchRequestBodyTargetDaysMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getTaskLabelsPatchRequestBodyTargetDaysMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getTaskLabelsPatchRequestBodyTargetDaysMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the integer property value. Composed type representation for type {@link Integer}
         * @return a {@link Integer}
         */
        @jakarta.annotation.Nullable
        public Integer getInteger() {
            return this.integer;
        }
        /**
         * Gets the TaskLabelsPatchRequestBody_targetDaysMember1 property value. Composed type representation for type {@link TaskLabelsPatchRequestBodyTargetDaysMember1}
         * @return a {@link TaskLabelsPatchRequestBodyTargetDaysMember1}
         */
        @jakarta.annotation.Nullable
        public TaskLabelsPatchRequestBodyTargetDaysMember1 getTaskLabelsPatchRequestBodyTargetDaysMember1() {
            return this.taskLabelsPatchRequestBodyTargetDaysMember1;
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            if (this.getInteger() != null) {
                writer.writeIntegerValue(null, this.getInteger());
            } else {
                writer.writeObjectValue(null, this.getTaskLabelsPatchRequestBodyTargetDaysMember1());
            }
        }
        /**
         * Sets the integer property value. Composed type representation for type {@link Integer}
         * @param value Value to set for the integer property.
         */
        public void setInteger(@jakarta.annotation.Nullable final Integer value) {
            this.integer = value;
        }
        /**
         * Sets the TaskLabelsPatchRequestBody_targetDaysMember1 property value. Composed type representation for type {@link TaskLabelsPatchRequestBodyTargetDaysMember1}
         * @param value Value to set for the TaskLabelsPatchRequestBody_targetDaysMember1 property.
         */
        public void setTaskLabelsPatchRequestBodyTargetDaysMember1(@jakarta.annotation.Nullable final TaskLabelsPatchRequestBodyTargetDaysMember1 value) {
            this.taskLabelsPatchRequestBodyTargetDaysMember1 = value;
        }
    }
}
