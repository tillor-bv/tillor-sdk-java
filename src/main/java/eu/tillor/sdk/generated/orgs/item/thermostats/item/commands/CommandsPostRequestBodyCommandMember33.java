package eu.tillor.sdk.generated.orgs.item.thermostats.item.commands;

import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class CommandsPostRequestBodyCommandMember33 implements Parsable {
    /**
     * The alarmType property
     */
    private CommandsPostRequestBodyCommandMember33AlarmType alarmType;
    /**
     * The condition property
     */
    private CommandsPostRequestBodyCommandMember33Condition condition;
    /**
     * The continueMinutes property
     */
    private Integer continueMinutes;
    /**
     * The lockMinutes property
     */
    private Integer lockMinutes;
    /**
     * The maxTemperature property
     */
    private Double maxTemperature;
    /**
     * The minTemperature property
     */
    private Double minTemperature;
    /**
     * The type property
     */
    private String type;
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CommandsPostRequestBodyCommandMember33}
     */
    @jakarta.annotation.Nonnull
    public static CommandsPostRequestBodyCommandMember33 createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CommandsPostRequestBodyCommandMember33();
    }
    /**
     * Gets the alarmType property value. The alarmType property
     * @return a {@link CommandsPostRequestBodyCommandMember33AlarmType}
     */
    @jakarta.annotation.Nullable
    public CommandsPostRequestBodyCommandMember33AlarmType getAlarmType() {
        return this.alarmType;
    }
    /**
     * Gets the condition property value. The condition property
     * @return a {@link CommandsPostRequestBodyCommandMember33Condition}
     */
    @jakarta.annotation.Nullable
    public CommandsPostRequestBodyCommandMember33Condition getCondition() {
        return this.condition;
    }
    /**
     * Gets the continueMinutes property value. The continueMinutes property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getContinueMinutes() {
        return this.continueMinutes;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(7);
        deserializerMap.put("alarmType", (n) -> { this.setAlarmType(n.getEnumValue(CommandsPostRequestBodyCommandMember33AlarmType::forValue)); });
        deserializerMap.put("condition", (n) -> { this.setCondition(n.getEnumValue(CommandsPostRequestBodyCommandMember33Condition::forValue)); });
        deserializerMap.put("continueMinutes", (n) -> { this.setContinueMinutes(n.getIntegerValue()); });
        deserializerMap.put("lockMinutes", (n) -> { this.setLockMinutes(n.getIntegerValue()); });
        deserializerMap.put("maxTemperature", (n) -> { this.setMaxTemperature(n.getDoubleValue()); });
        deserializerMap.put("minTemperature", (n) -> { this.setMinTemperature(n.getDoubleValue()); });
        deserializerMap.put("type", (n) -> { this.setType(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the lockMinutes property value. The lockMinutes property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getLockMinutes() {
        return this.lockMinutes;
    }
    /**
     * Gets the maxTemperature property value. The maxTemperature property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getMaxTemperature() {
        return this.maxTemperature;
    }
    /**
     * Gets the minTemperature property value. The minTemperature property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getMinTemperature() {
        return this.minTemperature;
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
        writer.writeEnumValue("alarmType", this.getAlarmType());
        writer.writeEnumValue("condition", this.getCondition());
        writer.writeIntegerValue("continueMinutes", this.getContinueMinutes());
        writer.writeIntegerValue("lockMinutes", this.getLockMinutes());
        writer.writeDoubleValue("maxTemperature", this.getMaxTemperature());
        writer.writeDoubleValue("minTemperature", this.getMinTemperature());
        writer.writeStringValue("type", this.getType());
    }
    /**
     * Sets the alarmType property value. The alarmType property
     * @param value Value to set for the alarmType property.
     */
    public void setAlarmType(@jakarta.annotation.Nullable final CommandsPostRequestBodyCommandMember33AlarmType value) {
        this.alarmType = value;
    }
    /**
     * Sets the condition property value. The condition property
     * @param value Value to set for the condition property.
     */
    public void setCondition(@jakarta.annotation.Nullable final CommandsPostRequestBodyCommandMember33Condition value) {
        this.condition = value;
    }
    /**
     * Sets the continueMinutes property value. The continueMinutes property
     * @param value Value to set for the continueMinutes property.
     */
    public void setContinueMinutes(@jakarta.annotation.Nullable final Integer value) {
        this.continueMinutes = value;
    }
    /**
     * Sets the lockMinutes property value. The lockMinutes property
     * @param value Value to set for the lockMinutes property.
     */
    public void setLockMinutes(@jakarta.annotation.Nullable final Integer value) {
        this.lockMinutes = value;
    }
    /**
     * Sets the maxTemperature property value. The maxTemperature property
     * @param value Value to set for the maxTemperature property.
     */
    public void setMaxTemperature(@jakarta.annotation.Nullable final Double value) {
        this.maxTemperature = value;
    }
    /**
     * Sets the minTemperature property value. The minTemperature property
     * @param value Value to set for the minTemperature property.
     */
    public void setMinTemperature(@jakarta.annotation.Nullable final Double value) {
        this.minTemperature = value;
    }
    /**
     * Sets the type property value. The type property
     * @param value Value to set for the type property.
     */
    public void setType(@jakarta.annotation.Nullable final String value) {
        this.type = value;
    }
}
