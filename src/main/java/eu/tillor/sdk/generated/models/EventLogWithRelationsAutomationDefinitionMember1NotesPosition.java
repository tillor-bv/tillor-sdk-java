package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class EventLogWithRelationsAutomationDefinitionMember1NotesPosition implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The x property
     */
    private Double x;
    /**
     * The y property
     */
    private Double y;
    /**
     * Instantiates a new {@link EventLogWithRelationsAutomationDefinitionMember1NotesPosition} and sets the default values.
     */
    public EventLogWithRelationsAutomationDefinitionMember1NotesPosition() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link EventLogWithRelationsAutomationDefinitionMember1NotesPosition}
     */
    @jakarta.annotation.Nonnull
    public static EventLogWithRelationsAutomationDefinitionMember1NotesPosition createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new EventLogWithRelationsAutomationDefinitionMember1NotesPosition();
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
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(2);
        deserializerMap.put("x", (n) -> { this.setX(n.getDoubleValue()); });
        deserializerMap.put("y", (n) -> { this.setY(n.getDoubleValue()); });
        return deserializerMap;
    }
    /**
     * Gets the x property value. The x property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getX() {
        return this.x;
    }
    /**
     * Gets the y property value. The y property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getY() {
        return this.y;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeDoubleValue("x", this.getX());
        writer.writeDoubleValue("y", this.getY());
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
     * Sets the x property value. The x property
     * @param value Value to set for the x property.
     */
    public void setX(@jakarta.annotation.Nullable final Double value) {
        this.x = value;
    }
    /**
     * Sets the y property value. The y property
     * @param value Value to set for the y property.
     */
    public void setY(@jakarta.annotation.Nullable final Double value) {
        this.y = value;
    }
}
