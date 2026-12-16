package eu.tillor.sdk.generated.orgs.item.thermostats.item.commands;

import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class CommandsPostRequestBodyCommandMember24Entries implements Parsable {
    /**
     * The fanMode property
     */
    private CommandsPostRequestBodyCommandMember24EntriesFanMode fanMode;
    /**
     * The mode property
     */
    private CommandsPostRequestBodyCommandMember24EntriesMode mode;
    /**
     * The plan property
     */
    private CommandsPostRequestBodyCommandMember24EntriesPlan plan;
    /**
     * The targetTemperature property
     */
    private Integer targetTemperature;
    /**
     * The tolerance property
     */
    private Double tolerance;
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CommandsPostRequestBodyCommandMember24Entries}
     */
    @jakarta.annotation.Nonnull
    public static CommandsPostRequestBodyCommandMember24Entries createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CommandsPostRequestBodyCommandMember24Entries();
    }
    /**
     * Gets the fanMode property value. The fanMode property
     * @return a {@link CommandsPostRequestBodyCommandMember24EntriesFanMode}
     */
    @jakarta.annotation.Nullable
    public CommandsPostRequestBodyCommandMember24EntriesFanMode getFanMode() {
        return this.fanMode;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(5);
        deserializerMap.put("fanMode", (n) -> { this.setFanMode(n.getEnumValue(CommandsPostRequestBodyCommandMember24EntriesFanMode::forValue)); });
        deserializerMap.put("mode", (n) -> { this.setMode(n.getEnumValue(CommandsPostRequestBodyCommandMember24EntriesMode::forValue)); });
        deserializerMap.put("plan", (n) -> { this.setPlan(n.getEnumValue(CommandsPostRequestBodyCommandMember24EntriesPlan::forValue)); });
        deserializerMap.put("targetTemperature", (n) -> { this.setTargetTemperature(n.getIntegerValue()); });
        deserializerMap.put("tolerance", (n) -> { this.setTolerance(n.getDoubleValue()); });
        return deserializerMap;
    }
    /**
     * Gets the mode property value. The mode property
     * @return a {@link CommandsPostRequestBodyCommandMember24EntriesMode}
     */
    @jakarta.annotation.Nullable
    public CommandsPostRequestBodyCommandMember24EntriesMode getMode() {
        return this.mode;
    }
    /**
     * Gets the plan property value. The plan property
     * @return a {@link CommandsPostRequestBodyCommandMember24EntriesPlan}
     */
    @jakarta.annotation.Nullable
    public CommandsPostRequestBodyCommandMember24EntriesPlan getPlan() {
        return this.plan;
    }
    /**
     * Gets the targetTemperature property value. The targetTemperature property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getTargetTemperature() {
        return this.targetTemperature;
    }
    /**
     * Gets the tolerance property value. The tolerance property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getTolerance() {
        return this.tolerance;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeEnumValue("fanMode", this.getFanMode());
        writer.writeEnumValue("mode", this.getMode());
        writer.writeEnumValue("plan", this.getPlan());
        writer.writeIntegerValue("targetTemperature", this.getTargetTemperature());
        writer.writeDoubleValue("tolerance", this.getTolerance());
    }
    /**
     * Sets the fanMode property value. The fanMode property
     * @param value Value to set for the fanMode property.
     */
    public void setFanMode(@jakarta.annotation.Nullable final CommandsPostRequestBodyCommandMember24EntriesFanMode value) {
        this.fanMode = value;
    }
    /**
     * Sets the mode property value. The mode property
     * @param value Value to set for the mode property.
     */
    public void setMode(@jakarta.annotation.Nullable final CommandsPostRequestBodyCommandMember24EntriesMode value) {
        this.mode = value;
    }
    /**
     * Sets the plan property value. The plan property
     * @param value Value to set for the plan property.
     */
    public void setPlan(@jakarta.annotation.Nullable final CommandsPostRequestBodyCommandMember24EntriesPlan value) {
        this.plan = value;
    }
    /**
     * Sets the targetTemperature property value. The targetTemperature property
     * @param value Value to set for the targetTemperature property.
     */
    public void setTargetTemperature(@jakarta.annotation.Nullable final Integer value) {
        this.targetTemperature = value;
    }
    /**
     * Sets the tolerance property value. The tolerance property
     * @param value Value to set for the tolerance property.
     */
    public void setTolerance(@jakarta.annotation.Nullable final Double value) {
        this.tolerance = value;
    }
}
