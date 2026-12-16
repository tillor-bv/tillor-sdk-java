package eu.tillor.sdk.generated.orgs.item.thermostats.item.commands;

import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class CommandsPostRequestBodyCommandMember7RuleMember1Start implements Parsable {
    /**
     * The month property
     */
    private Integer month;
    /**
     * The time property
     */
    private Integer time;
    /**
     * The week property
     */
    private Integer week;
    /**
     * The weekday property
     */
    private CommandsPostRequestBodyCommandMember7RuleMember1StartWeekday weekday;
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CommandsPostRequestBodyCommandMember7RuleMember1Start}
     */
    @jakarta.annotation.Nonnull
    public static CommandsPostRequestBodyCommandMember7RuleMember1Start createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CommandsPostRequestBodyCommandMember7RuleMember1Start();
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(4);
        deserializerMap.put("month", (n) -> { this.setMonth(n.getIntegerValue()); });
        deserializerMap.put("time", (n) -> { this.setTime(n.getIntegerValue()); });
        deserializerMap.put("week", (n) -> { this.setWeek(n.getIntegerValue()); });
        deserializerMap.put("weekday", (n) -> { this.setWeekday(n.getEnumValue(CommandsPostRequestBodyCommandMember7RuleMember1StartWeekday::forValue)); });
        return deserializerMap;
    }
    /**
     * Gets the month property value. The month property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getMonth() {
        return this.month;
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
     * Gets the week property value. The week property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getWeek() {
        return this.week;
    }
    /**
     * Gets the weekday property value. The weekday property
     * @return a {@link CommandsPostRequestBodyCommandMember7RuleMember1StartWeekday}
     */
    @jakarta.annotation.Nullable
    public CommandsPostRequestBodyCommandMember7RuleMember1StartWeekday getWeekday() {
        return this.weekday;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeIntegerValue("month", this.getMonth());
        writer.writeIntegerValue("time", this.getTime());
        writer.writeIntegerValue("week", this.getWeek());
        writer.writeEnumValue("weekday", this.getWeekday());
    }
    /**
     * Sets the month property value. The month property
     * @param value Value to set for the month property.
     */
    public void setMonth(@jakarta.annotation.Nullable final Integer value) {
        this.month = value;
    }
    /**
     * Sets the time property value. The time property
     * @param value Value to set for the time property.
     */
    public void setTime(@jakarta.annotation.Nullable final Integer value) {
        this.time = value;
    }
    /**
     * Sets the week property value. The week property
     * @param value Value to set for the week property.
     */
    public void setWeek(@jakarta.annotation.Nullable final Integer value) {
        this.week = value;
    }
    /**
     * Sets the weekday property value. The weekday property
     * @param value Value to set for the weekday property.
     */
    public void setWeekday(@jakarta.annotation.Nullable final CommandsPostRequestBodyCommandMember7RuleMember1StartWeekday value) {
        this.weekday = value;
    }
}
