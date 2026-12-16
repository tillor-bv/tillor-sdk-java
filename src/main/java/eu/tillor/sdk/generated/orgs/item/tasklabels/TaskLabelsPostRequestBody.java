package eu.tillor.sdk.generated.orgs.item.tasklabels;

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
public class TaskLabelsPostRequestBody implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The color property
     */
    private TaskLabelsPostRequestBodyColor color;
    /**
     * The description property
     */
    private TaskLabelsPostRequestBodyDescription description;
    /**
     * The name property
     */
    private String name;
    /**
     * The targetDays property
     */
    private TaskLabelsPostRequestBodyTargetDays targetDays;
    /**
     * Instantiates a new {@link TaskLabelsPostRequestBody} and sets the default values.
     */
    public TaskLabelsPostRequestBody() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link TaskLabelsPostRequestBody}
     */
    @jakarta.annotation.Nonnull
    public static TaskLabelsPostRequestBody createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new TaskLabelsPostRequestBody();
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
     * @return a {@link TaskLabelsPostRequestBodyColor}
     */
    @jakarta.annotation.Nullable
    public TaskLabelsPostRequestBodyColor getColor() {
        return this.color;
    }
    /**
     * Gets the description property value. The description property
     * @return a {@link TaskLabelsPostRequestBodyDescription}
     */
    @jakarta.annotation.Nullable
    public TaskLabelsPostRequestBodyDescription getDescription() {
        return this.description;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(4);
        deserializerMap.put("color", (n) -> { this.setColor(n.getEnumValue(TaskLabelsPostRequestBodyColor::forValue)); });
        deserializerMap.put("description", (n) -> { this.setDescription(n.getObjectValue(TaskLabelsPostRequestBodyDescription::createFromDiscriminatorValue)); });
        deserializerMap.put("name", (n) -> { this.setName(n.getStringValue()); });
        deserializerMap.put("targetDays", (n) -> { this.setTargetDays(n.getObjectValue(TaskLabelsPostRequestBodyTargetDays::createFromDiscriminatorValue)); });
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
     * @return a {@link TaskLabelsPostRequestBodyTargetDays}
     */
    @jakarta.annotation.Nullable
    public TaskLabelsPostRequestBodyTargetDays getTargetDays() {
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
    public void setColor(@jakarta.annotation.Nullable final TaskLabelsPostRequestBodyColor value) {
        this.color = value;
    }
    /**
     * Sets the description property value. The description property
     * @param value Value to set for the description property.
     */
    public void setDescription(@jakarta.annotation.Nullable final TaskLabelsPostRequestBodyDescription value) {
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
    public void setTargetDays(@jakarta.annotation.Nullable final TaskLabelsPostRequestBodyTargetDays value) {
        this.targetDays = value;
    }
    /**
     * Composed type wrapper for classes {@link String}, {@link TaskLabelsPostRequestBodyDescriptionMember1}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class TaskLabelsPostRequestBodyDescription implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Composed type representation for type {@link TaskLabelsPostRequestBodyDescriptionMember1}
         */
        private TaskLabelsPostRequestBodyDescriptionMember1 taskLabelsPostRequestBodyDescriptionMember1;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link TaskLabelsPostRequestBodyDescription}
         */
        @jakarta.annotation.Nonnull
        public static TaskLabelsPostRequestBodyDescription createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final TaskLabelsPostRequestBodyDescription result = new TaskLabelsPostRequestBodyDescription();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setTaskLabelsPostRequestBodyDescriptionMember1(new TaskLabelsPostRequestBodyDescriptionMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getTaskLabelsPostRequestBodyDescriptionMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getTaskLabelsPostRequestBodyDescriptionMember1());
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
         * Gets the taskLabelsPostRequestBody_descriptionMember1 property value. Composed type representation for type {@link TaskLabelsPostRequestBodyDescriptionMember1}
         * @return a {@link TaskLabelsPostRequestBodyDescriptionMember1}
         */
        @jakarta.annotation.Nullable
        public TaskLabelsPostRequestBodyDescriptionMember1 getTaskLabelsPostRequestBodyDescriptionMember1() {
            return this.taskLabelsPostRequestBodyDescriptionMember1;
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
                writer.writeObjectValue(null, this.getTaskLabelsPostRequestBodyDescriptionMember1());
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
         * Sets the taskLabelsPostRequestBody_descriptionMember1 property value. Composed type representation for type {@link TaskLabelsPostRequestBodyDescriptionMember1}
         * @param value Value to set for the taskLabelsPostRequestBody_descriptionMember1 property.
         */
        public void setTaskLabelsPostRequestBodyDescriptionMember1(@jakarta.annotation.Nullable final TaskLabelsPostRequestBodyDescriptionMember1 value) {
            this.taskLabelsPostRequestBodyDescriptionMember1 = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link Integer}, {@link TaskLabelsPostRequestBodyTargetDaysMember1}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class TaskLabelsPostRequestBodyTargetDays implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link Integer}
         */
        private Integer integer;
        /**
         * Composed type representation for type {@link TaskLabelsPostRequestBodyTargetDaysMember1}
         */
        private TaskLabelsPostRequestBodyTargetDaysMember1 taskLabelsPostRequestBodyTargetDaysMember1;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link TaskLabelsPostRequestBodyTargetDays}
         */
        @jakarta.annotation.Nonnull
        public static TaskLabelsPostRequestBodyTargetDays createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final TaskLabelsPostRequestBodyTargetDays result = new TaskLabelsPostRequestBodyTargetDays();
            if (parseNode.getIntegerValue() != null) {
                result.setInteger(parseNode.getIntegerValue());
            } else {
                result.setTaskLabelsPostRequestBodyTargetDaysMember1(new TaskLabelsPostRequestBodyTargetDaysMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getTaskLabelsPostRequestBodyTargetDaysMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getTaskLabelsPostRequestBodyTargetDaysMember1());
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
         * Gets the taskLabelsPostRequestBody_targetDaysMember1 property value. Composed type representation for type {@link TaskLabelsPostRequestBodyTargetDaysMember1}
         * @return a {@link TaskLabelsPostRequestBodyTargetDaysMember1}
         */
        @jakarta.annotation.Nullable
        public TaskLabelsPostRequestBodyTargetDaysMember1 getTaskLabelsPostRequestBodyTargetDaysMember1() {
            return this.taskLabelsPostRequestBodyTargetDaysMember1;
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
                writer.writeObjectValue(null, this.getTaskLabelsPostRequestBodyTargetDaysMember1());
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
         * Sets the taskLabelsPostRequestBody_targetDaysMember1 property value. Composed type representation for type {@link TaskLabelsPostRequestBodyTargetDaysMember1}
         * @param value Value to set for the taskLabelsPostRequestBody_targetDaysMember1 property.
         */
        public void setTaskLabelsPostRequestBodyTargetDaysMember1(@jakarta.annotation.Nullable final TaskLabelsPostRequestBodyTargetDaysMember1 value) {
            this.taskLabelsPostRequestBodyTargetDaysMember1 = value;
        }
    }
}
