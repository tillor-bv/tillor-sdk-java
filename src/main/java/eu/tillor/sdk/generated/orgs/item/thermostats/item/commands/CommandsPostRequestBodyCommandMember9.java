package eu.tillor.sdk.generated.orgs.item.thermostats.item.commands;

import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class CommandsPostRequestBodyCommandMember9 implements Parsable {
    /**
     * The mode property
     */
    private CommandsPostRequestBodyCommandMember9Mode mode;
    /**
     * The targetTemperature property
     */
    private Double targetTemperature;
    /**
     * The type property
     */
    private String type;
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CommandsPostRequestBodyCommandMember9}
     */
    @jakarta.annotation.Nonnull
    public static CommandsPostRequestBodyCommandMember9 createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CommandsPostRequestBodyCommandMember9();
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(3);
        deserializerMap.put("mode", (n) -> { this.setMode(n.getEnumValue(CommandsPostRequestBodyCommandMember9Mode::forValue)); });
        deserializerMap.put("targetTemperature", (n) -> { this.setTargetTemperature(n.getDoubleValue()); });
        deserializerMap.put("type", (n) -> { this.setType(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the mode property value. The mode property
     * @return a {@link CommandsPostRequestBodyCommandMember9Mode}
     */
    @jakarta.annotation.Nullable
    public CommandsPostRequestBodyCommandMember9Mode getMode() {
        return this.mode;
    }
    /**
     * Gets the targetTemperature property value. The targetTemperature property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getTargetTemperature() {
        return this.targetTemperature;
    }
    /**
     * Gets the type property value. The type property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getType() {
        return this.type;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeEnumValue("mode", this.getMode());
        writer.writeDoubleValue("targetTemperature", this.getTargetTemperature());
        writer.writeStringValue("type", this.getType());
    }
    /**
     * Sets the mode property value. The mode property
     * @param value Value to set for the mode property.
     */
    public void setMode(@jakarta.annotation.Nullable final CommandsPostRequestBodyCommandMember9Mode value) {
        this.mode = value;
    }
    /**
     * Sets the targetTemperature property value. The targetTemperature property
     * @param value Value to set for the targetTemperature property.
     */
    public void setTargetTemperature(@jakarta.annotation.Nullable final Double value) {
        this.targetTemperature = value;
    }
    /**
     * Sets the type property value. The type property
     * @param value Value to set for the type property.
     */
    public void setType(@jakarta.annotation.Nullable final String value) {
        this.type = value;
    }
}
