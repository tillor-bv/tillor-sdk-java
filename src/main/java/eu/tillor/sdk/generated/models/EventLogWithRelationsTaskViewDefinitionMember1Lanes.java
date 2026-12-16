package eu.tillor.sdk.generated.models;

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
public class EventLogWithRelationsTaskViewDefinitionMember1Lanes implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The color property
     */
    private EventLogWithRelationsTaskViewDefinitionMember1LanesColor color;
    /**
     * The id property
     */
    private String id;
    /**
     * The name property
     */
    private String name;
    /**
     * Instantiates a new {@link EventLogWithRelationsTaskViewDefinitionMember1Lanes} and sets the default values.
     */
    public EventLogWithRelationsTaskViewDefinitionMember1Lanes() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link EventLogWithRelationsTaskViewDefinitionMember1Lanes}
     */
    @jakarta.annotation.Nonnull
    public static EventLogWithRelationsTaskViewDefinitionMember1Lanes createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new EventLogWithRelationsTaskViewDefinitionMember1Lanes();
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
     * @return a {@link EventLogWithRelationsTaskViewDefinitionMember1LanesColor}
     */
    @jakarta.annotation.Nullable
    public EventLogWithRelationsTaskViewDefinitionMember1LanesColor getColor() {
        return this.color;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(3);
        deserializerMap.put("color", (n) -> { this.setColor(n.getObjectValue(EventLogWithRelationsTaskViewDefinitionMember1LanesColor::createFromDiscriminatorValue)); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("name", (n) -> { this.setName(n.getStringValue()); });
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
     * Gets the name property value. The name property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getName() {
        return this.name;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("color", this.getColor());
        writer.writeStringValue("id", this.getId());
        writer.writeStringValue("name", this.getName());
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
    public void setColor(@jakarta.annotation.Nullable final EventLogWithRelationsTaskViewDefinitionMember1LanesColor value) {
        this.color = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the name property value. The name property
     * @param value Value to set for the name property.
     */
    public void setName(@jakarta.annotation.Nullable final String value) {
        this.name = value;
    }
    /**
     * Composed type wrapper for classes {@link EventLogWithRelationsTaskViewDefinitionMember1LanesColorMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class EventLogWithRelationsTaskViewDefinitionMember1LanesColor implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link EventLogWithRelationsTaskViewDefinitionMember1LanesColorMember1}
         */
        private EventLogWithRelationsTaskViewDefinitionMember1LanesColorMember1 eventLogWithRelationsTaskViewDefinitionMember1LanesColorMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link EventLogWithRelationsTaskViewDefinitionMember1LanesColor}
         */
        @jakarta.annotation.Nonnull
        public static EventLogWithRelationsTaskViewDefinitionMember1LanesColor createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final EventLogWithRelationsTaskViewDefinitionMember1LanesColor result = new EventLogWithRelationsTaskViewDefinitionMember1LanesColor();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setEventLogWithRelationsTaskViewDefinitionMember1LanesColorMember1(new EventLogWithRelationsTaskViewDefinitionMember1LanesColorMember1());
            }
            return result;
        }
        /**
         * Gets the EventLogWithRelations_taskView_definitionMember1_lanes_colorMember1 property value. Composed type representation for type {@link EventLogWithRelationsTaskViewDefinitionMember1LanesColorMember1}
         * @return a {@link EventLogWithRelationsTaskViewDefinitionMember1LanesColorMember1}
         */
        @jakarta.annotation.Nullable
        public EventLogWithRelationsTaskViewDefinitionMember1LanesColorMember1 getEventLogWithRelationsTaskViewDefinitionMember1LanesColorMember1() {
            return this.eventLogWithRelationsTaskViewDefinitionMember1LanesColorMember1;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getEventLogWithRelationsTaskViewDefinitionMember1LanesColorMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getEventLogWithRelationsTaskViewDefinitionMember1LanesColorMember1());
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
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            if (this.getString() != null) {
                writer.writeStringValue(null, this.getString());
            } else {
                writer.writeObjectValue(null, this.getEventLogWithRelationsTaskViewDefinitionMember1LanesColorMember1());
            }
        }
        /**
         * Sets the EventLogWithRelations_taskView_definitionMember1_lanes_colorMember1 property value. Composed type representation for type {@link EventLogWithRelationsTaskViewDefinitionMember1LanesColorMember1}
         * @param value Value to set for the EventLogWithRelations_taskView_definitionMember1_lanes_colorMember1 property.
         */
        public void setEventLogWithRelationsTaskViewDefinitionMember1LanesColorMember1(@jakarta.annotation.Nullable final EventLogWithRelationsTaskViewDefinitionMember1LanesColorMember1 value) {
            this.eventLogWithRelationsTaskViewDefinitionMember1LanesColorMember1 = value;
        }
        /**
         * Sets the string property value. Composed type representation for type {@link String}
         * @param value Value to set for the string property.
         */
        public void setString(@jakarta.annotation.Nullable final String value) {
            this.string = value;
        }
    }
}
