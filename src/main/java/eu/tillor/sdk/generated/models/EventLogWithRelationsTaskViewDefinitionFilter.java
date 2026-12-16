package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class EventLogWithRelationsTaskViewDefinitionFilter implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The conditions property
     */
    private java.util.List<EventLogWithRelationsTaskViewDefinitionFilterConditions> conditions;
    /**
     * The match property
     */
    private EventLogWithRelationsTaskViewDefinitionFilterMatch match;
    /**
     * Instantiates a new {@link EventLogWithRelationsTaskViewDefinitionFilter} and sets the default values.
     */
    public EventLogWithRelationsTaskViewDefinitionFilter() {
        this.setAdditionalData(new HashMap<>());
        this.setMatch(EventLogWithRelationsTaskViewDefinitionFilterMatch.forValue("all"));
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link EventLogWithRelationsTaskViewDefinitionFilter}
     */
    @jakarta.annotation.Nonnull
    public static EventLogWithRelationsTaskViewDefinitionFilter createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new EventLogWithRelationsTaskViewDefinitionFilter();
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
     * Gets the conditions property value. The conditions property
     * @return a {@link java.util.List<EventLogWithRelationsTaskViewDefinitionFilterConditions>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<EventLogWithRelationsTaskViewDefinitionFilterConditions> getConditions() {
        return this.conditions;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(2);
        deserializerMap.put("conditions", (n) -> { this.setConditions(n.getCollectionOfObjectValues(EventLogWithRelationsTaskViewDefinitionFilterConditions::createFromDiscriminatorValue)); });
        deserializerMap.put("match", (n) -> { this.setMatch(n.getEnumValue(EventLogWithRelationsTaskViewDefinitionFilterMatch::forValue)); });
        return deserializerMap;
    }
    /**
     * Gets the match property value. The match property
     * @return a {@link EventLogWithRelationsTaskViewDefinitionFilterMatch}
     */
    @jakarta.annotation.Nullable
    public EventLogWithRelationsTaskViewDefinitionFilterMatch getMatch() {
        return this.match;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeCollectionOfObjectValues("conditions", this.getConditions());
        writer.writeEnumValue("match", this.getMatch());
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
     * Sets the conditions property value. The conditions property
     * @param value Value to set for the conditions property.
     */
    public void setConditions(@jakarta.annotation.Nullable final java.util.List<EventLogWithRelationsTaskViewDefinitionFilterConditions> value) {
        this.conditions = value;
    }
    /**
     * Sets the match property value. The match property
     * @param value Value to set for the match property.
     */
    public void setMatch(@jakarta.annotation.Nullable final EventLogWithRelationsTaskViewDefinitionFilterMatch value) {
        this.match = value;
    }
}
