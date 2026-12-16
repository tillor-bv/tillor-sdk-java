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
/**
 * Only in the response when the request has `include=automation`.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class EventLogWithRelationsAutomation implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The createdAt property
     */
    private OffsetDateTime createdAt;
    /**
     * The createdById property
     */
    private String createdById;
    /**
     * The definition property
     */
    private EventLogWithRelationsAutomationDefinition definition;
    /**
     * The description property
     */
    private String description;
    /**
     * The enabled property
     */
    private Boolean enabled;
    /**
     * The id property
     */
    private String id;
    /**
     * The name property
     */
    private String name;
    /**
     * The triggerEventKey property
     */
    private String triggerEventKey;
    /**
     * The triggerEventKeys property
     */
    private java.util.List<String> triggerEventKeys;
    /**
     * The updatedAt property
     */
    private OffsetDateTime updatedAt;
    /**
     * Instantiates a new {@link EventLogWithRelationsAutomation} and sets the default values.
     */
    public EventLogWithRelationsAutomation() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link EventLogWithRelationsAutomation}
     */
    @jakarta.annotation.Nonnull
    public static EventLogWithRelationsAutomation createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new EventLogWithRelationsAutomation();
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
     * Gets the definition property value. The definition property
     * @return a {@link EventLogWithRelationsAutomationDefinition}
     */
    @jakarta.annotation.Nullable
    public EventLogWithRelationsAutomationDefinition getDefinition() {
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
     * Gets the enabled property value. The enabled property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getEnabled() {
        return this.enabled;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(10);
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("createdById", (n) -> { this.setCreatedById(n.getStringValue()); });
        deserializerMap.put("definition", (n) -> { this.setDefinition(n.getObjectValue(EventLogWithRelationsAutomationDefinition::createFromDiscriminatorValue)); });
        deserializerMap.put("description", (n) -> { this.setDescription(n.getStringValue()); });
        deserializerMap.put("enabled", (n) -> { this.setEnabled(n.getBooleanValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("name", (n) -> { this.setName(n.getStringValue()); });
        deserializerMap.put("triggerEventKey", (n) -> { this.setTriggerEventKey(n.getStringValue()); });
        deserializerMap.put("triggerEventKeys", (n) -> { this.setTriggerEventKeys(n.getCollectionOfPrimitiveValues(String.class)); });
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
     * Gets the name property value. The name property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getName() {
        return this.name;
    }
    /**
     * Gets the triggerEventKey property value. The triggerEventKey property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getTriggerEventKey() {
        return this.triggerEventKey;
    }
    /**
     * Gets the triggerEventKeys property value. The triggerEventKeys property
     * @return a {@link java.util.List<String>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<String> getTriggerEventKeys() {
        return this.triggerEventKeys;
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
        writer.writeOffsetDateTimeValue("createdAt", this.getCreatedAt());
        writer.writeStringValue("createdById", this.getCreatedById());
        writer.writeObjectValue("definition", this.getDefinition());
        writer.writeStringValue("description", this.getDescription());
        writer.writeBooleanValue("enabled", this.getEnabled());
        writer.writeStringValue("id", this.getId());
        writer.writeStringValue("name", this.getName());
        writer.writeStringValue("triggerEventKey", this.getTriggerEventKey());
        writer.writeCollectionOfPrimitiveValues("triggerEventKeys", this.getTriggerEventKeys());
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
     * Sets the definition property value. The definition property
     * @param value Value to set for the definition property.
     */
    public void setDefinition(@jakarta.annotation.Nullable final EventLogWithRelationsAutomationDefinition value) {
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
     * Sets the enabled property value. The enabled property
     * @param value Value to set for the enabled property.
     */
    public void setEnabled(@jakarta.annotation.Nullable final Boolean value) {
        this.enabled = value;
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
     * Sets the triggerEventKey property value. The triggerEventKey property
     * @param value Value to set for the triggerEventKey property.
     */
    public void setTriggerEventKey(@jakarta.annotation.Nullable final String value) {
        this.triggerEventKey = value;
    }
    /**
     * Sets the triggerEventKeys property value. The triggerEventKeys property
     * @param value Value to set for the triggerEventKeys property.
     */
    public void setTriggerEventKeys(@jakarta.annotation.Nullable final java.util.List<String> value) {
        this.triggerEventKeys = value;
    }
    /**
     * Sets the updatedAt property value. The updatedAt property
     * @param value Value to set for the updatedAt property.
     */
    public void setUpdatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.updatedAt = value;
    }
    /**
     * Composed type wrapper for classes {@link EventLogWithRelationsAutomationDefinitionMember1}, {@link EventLogWithRelationsAutomationDefinitionMember2}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class EventLogWithRelationsAutomationDefinition implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link EventLogWithRelationsAutomationDefinitionMember1}
         */
        private EventLogWithRelationsAutomationDefinitionMember1 eventLogWithRelationsAutomationDefinitionMember1;
        /**
         * Composed type representation for type {@link EventLogWithRelationsAutomationDefinitionMember2}
         */
        private EventLogWithRelationsAutomationDefinitionMember2 eventLogWithRelationsAutomationDefinitionMember2;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link EventLogWithRelationsAutomationDefinition}
         */
        @jakarta.annotation.Nonnull
        public static EventLogWithRelationsAutomationDefinition createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final EventLogWithRelationsAutomationDefinition result = new EventLogWithRelationsAutomationDefinition();
            result.setEventLogWithRelationsAutomationDefinitionMember1(new EventLogWithRelationsAutomationDefinitionMember1());
            result.setEventLogWithRelationsAutomationDefinitionMember2(new EventLogWithRelationsAutomationDefinitionMember2());
            return result;
        }
        /**
         * Gets the EventLogWithRelations_automation_definitionMember1 property value. Composed type representation for type {@link EventLogWithRelationsAutomationDefinitionMember1}
         * @return a {@link EventLogWithRelationsAutomationDefinitionMember1}
         */
        @jakarta.annotation.Nullable
        public EventLogWithRelationsAutomationDefinitionMember1 getEventLogWithRelationsAutomationDefinitionMember1() {
            return this.eventLogWithRelationsAutomationDefinitionMember1;
        }
        /**
         * Gets the EventLogWithRelations_automation_definitionMember2 property value. Composed type representation for type {@link EventLogWithRelationsAutomationDefinitionMember2}
         * @return a {@link EventLogWithRelationsAutomationDefinitionMember2}
         */
        @jakarta.annotation.Nullable
        public EventLogWithRelationsAutomationDefinitionMember2 getEventLogWithRelationsAutomationDefinitionMember2() {
            return this.eventLogWithRelationsAutomationDefinitionMember2;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getEventLogWithRelationsAutomationDefinitionMember1() != null || this.getEventLogWithRelationsAutomationDefinitionMember2() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getEventLogWithRelationsAutomationDefinitionMember1(), this.getEventLogWithRelationsAutomationDefinitionMember2());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getEventLogWithRelationsAutomationDefinitionMember1(), this.getEventLogWithRelationsAutomationDefinitionMember2());
        }
        /**
         * Sets the EventLogWithRelations_automation_definitionMember1 property value. Composed type representation for type {@link EventLogWithRelationsAutomationDefinitionMember1}
         * @param value Value to set for the EventLogWithRelations_automation_definitionMember1 property.
         */
        public void setEventLogWithRelationsAutomationDefinitionMember1(@jakarta.annotation.Nullable final EventLogWithRelationsAutomationDefinitionMember1 value) {
            this.eventLogWithRelationsAutomationDefinitionMember1 = value;
        }
        /**
         * Sets the EventLogWithRelations_automation_definitionMember2 property value. Composed type representation for type {@link EventLogWithRelationsAutomationDefinitionMember2}
         * @param value Value to set for the EventLogWithRelations_automation_definitionMember2 property.
         */
        public void setEventLogWithRelationsAutomationDefinitionMember2(@jakarta.annotation.Nullable final EventLogWithRelationsAutomationDefinitionMember2 value) {
            this.eventLogWithRelationsAutomationDefinitionMember2 = value;
        }
    }
}
