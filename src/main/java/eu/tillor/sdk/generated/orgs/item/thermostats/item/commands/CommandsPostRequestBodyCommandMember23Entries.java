package eu.tillor.sdk.generated.orgs.item.thermostats.item.commands;

import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class CommandsPostRequestBodyCommandMember23Entries implements Parsable {
    /**
     * The days property
     */
    private java.util.List<CommandsPostRequestBodyCommandMember23EntriesDays> days;
    /**
     * The enabled property
     */
    private Boolean enabled;
    /**
     * The plan property
     */
    private CommandsPostRequestBodyCommandMember23EntriesPlan plan;
    /**
     * The slot property
     */
    private Integer slot;
    /**
     * The time property
     */
    private Integer time;
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CommandsPostRequestBodyCommandMember23Entries}
     */
    @jakarta.annotation.Nonnull
    public static CommandsPostRequestBodyCommandMember23Entries createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CommandsPostRequestBodyCommandMember23Entries();
    }
    /**
     * Gets the days property value. The days property
     * @return a {@link java.util.List<CommandsPostRequestBodyCommandMember23EntriesDays>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<CommandsPostRequestBodyCommandMember23EntriesDays> getDays() {
        return this.days;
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(5);
        deserializerMap.put("days", (n) -> { this.setDays(n.getCollectionOfEnumValues(CommandsPostRequestBodyCommandMember23EntriesDays::forValue)); });
        deserializerMap.put("enabled", (n) -> { this.setEnabled(n.getBooleanValue()); });
        deserializerMap.put("plan", (n) -> { this.setPlan(n.getEnumValue(CommandsPostRequestBodyCommandMember23EntriesPlan::forValue)); });
        deserializerMap.put("slot", (n) -> { this.setSlot(n.getIntegerValue()); });
        deserializerMap.put("time", (n) -> { this.setTime(n.getIntegerValue()); });
        return deserializerMap;
    }
    /**
     * Gets the plan property value. The plan property
     * @return a {@link CommandsPostRequestBodyCommandMember23EntriesPlan}
     */
    @jakarta.annotation.Nullable
    public CommandsPostRequestBodyCommandMember23EntriesPlan getPlan() {
        return this.plan;
    }
    /**
     * Gets the slot property value. The slot property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getSlot() {
        return this.slot;
    }
    /**
     * Gets the time property value. The time property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getTime() {
        return this.time;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeCollectionOfEnumValues("days", this.getDays());
        writer.writeBooleanValue("enabled", this.getEnabled());
        writer.writeEnumValue("plan", this.getPlan());
        writer.writeIntegerValue("slot", this.getSlot());
        writer.writeIntegerValue("time", this.getTime());
    }
    /**
     * Sets the days property value. The days property
     * @param value Value to set for the days property.
     */
    public void setDays(@jakarta.annotation.Nullable final java.util.List<CommandsPostRequestBodyCommandMember23EntriesDays> value) {
        this.days = value;
    }
    /**
     * Sets the enabled property value. The enabled property
     * @param value Value to set for the enabled property.
     */
    public void setEnabled(@jakarta.annotation.Nullable final Boolean value) {
        this.enabled = value;
    }
    /**
     * Sets the plan property value. The plan property
     * @param value Value to set for the plan property.
     */
    public void setPlan(@jakarta.annotation.Nullable final CommandsPostRequestBodyCommandMember23EntriesPlan value) {
        this.plan = value;
    }
    /**
     * Sets the slot property value. The slot property
     * @param value Value to set for the slot property.
     */
    public void setSlot(@jakarta.annotation.Nullable final Integer value) {
        this.slot = value;
    }
    /**
     * Sets the time property value. The time property
     * @param value Value to set for the time property.
     */
    public void setTime(@jakarta.annotation.Nullable final Integer value) {
        this.time = value;
    }
}
