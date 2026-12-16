package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class EventLogWithRelationsAutomationDefinitionMember1Nodes implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The config property
     */
    private EventLogWithRelationsAutomationDefinitionMember1NodesConfig config;
    /**
     * The id property
     */
    private String id;
    /**
     * The label property
     */
    private String label;
    /**
     * The position property
     */
    private EventLogWithRelationsAutomationDefinitionMember1NodesPosition position;
    /**
     * The type property
     */
    private EventLogWithRelationsAutomationDefinitionMember1NodesType type;
    /**
     * Instantiates a new {@link EventLogWithRelationsAutomationDefinitionMember1Nodes} and sets the default values.
     */
    public EventLogWithRelationsAutomationDefinitionMember1Nodes() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link EventLogWithRelationsAutomationDefinitionMember1Nodes}
     */
    @jakarta.annotation.Nonnull
    public static EventLogWithRelationsAutomationDefinitionMember1Nodes createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new EventLogWithRelationsAutomationDefinitionMember1Nodes();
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
     * Gets the config property value. The config property
     * @return a {@link EventLogWithRelationsAutomationDefinitionMember1NodesConfig}
     */
    @jakarta.annotation.Nullable
    public EventLogWithRelationsAutomationDefinitionMember1NodesConfig getConfig() {
        return this.config;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(5);
        deserializerMap.put("config", (n) -> { this.setConfig(n.getObjectValue(EventLogWithRelationsAutomationDefinitionMember1NodesConfig::createFromDiscriminatorValue)); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("label", (n) -> { this.setLabel(n.getStringValue()); });
        deserializerMap.put("position", (n) -> { this.setPosition(n.getObjectValue(EventLogWithRelationsAutomationDefinitionMember1NodesPosition::createFromDiscriminatorValue)); });
        deserializerMap.put("type", (n) -> { this.setType(n.getEnumValue(EventLogWithRelationsAutomationDefinitionMember1NodesType::forValue)); });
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
     * Gets the label property value. The label property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getLabel() {
        return this.label;
    }
    /**
     * Gets the position property value. The position property
     * @return a {@link EventLogWithRelationsAutomationDefinitionMember1NodesPosition}
     */
    @jakarta.annotation.Nullable
    public EventLogWithRelationsAutomationDefinitionMember1NodesPosition getPosition() {
        return this.position;
    }
    /**
     * Gets the type property value. The type property
     * @return a {@link EventLogWithRelationsAutomationDefinitionMember1NodesType}
     */
    @jakarta.annotation.Nullable
    public EventLogWithRelationsAutomationDefinitionMember1NodesType getType() {
        return this.type;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("config", this.getConfig());
        writer.writeStringValue("id", this.getId());
        writer.writeStringValue("label", this.getLabel());
        writer.writeObjectValue("position", this.getPosition());
        writer.writeEnumValue("type", this.getType());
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
     * Sets the config property value. The config property
     * @param value Value to set for the config property.
     */
    public void setConfig(@jakarta.annotation.Nullable final EventLogWithRelationsAutomationDefinitionMember1NodesConfig value) {
        this.config = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the label property value. The label property
     * @param value Value to set for the label property.
     */
    public void setLabel(@jakarta.annotation.Nullable final String value) {
        this.label = value;
    }
    /**
     * Sets the position property value. The position property
     * @param value Value to set for the position property.
     */
    public void setPosition(@jakarta.annotation.Nullable final EventLogWithRelationsAutomationDefinitionMember1NodesPosition value) {
        this.position = value;
    }
    /**
     * Sets the type property value. The type property
     * @param value Value to set for the type property.
     */
    public void setType(@jakarta.annotation.Nullable final EventLogWithRelationsAutomationDefinitionMember1NodesType value) {
        this.type = value;
    }
}
