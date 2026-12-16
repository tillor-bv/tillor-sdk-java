package eu.tillor.sdk.generated.orgs.item.thermostats.item.commands;

import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class CommandsPostRequestBodyCommandMember7RuleMember1 implements Parsable {
    /**
     * The end property
     */
    private CommandsPostRequestBodyCommandMember7RuleMember1End end;
    /**
     * The offsetMinutes property
     */
    private Integer offsetMinutes;
    /**
     * The start property
     */
    private CommandsPostRequestBodyCommandMember7RuleMember1Start start;
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CommandsPostRequestBodyCommandMember7RuleMember1}
     */
    @jakarta.annotation.Nonnull
    public static CommandsPostRequestBodyCommandMember7RuleMember1 createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CommandsPostRequestBodyCommandMember7RuleMember1();
    }
    /**
     * Gets the end property value. The end property
     * @return a {@link CommandsPostRequestBodyCommandMember7RuleMember1End}
     */
    @jakarta.annotation.Nullable
    public CommandsPostRequestBodyCommandMember7RuleMember1End getEnd() {
        return this.end;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(3);
        deserializerMap.put("end", (n) -> { this.setEnd(n.getObjectValue(CommandsPostRequestBodyCommandMember7RuleMember1End::createFromDiscriminatorValue)); });
        deserializerMap.put("offsetMinutes", (n) -> { this.setOffsetMinutes(n.getIntegerValue()); });
        deserializerMap.put("start", (n) -> { this.setStart(n.getObjectValue(CommandsPostRequestBodyCommandMember7RuleMember1Start::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the offsetMinutes property value. The offsetMinutes property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getOffsetMinutes() {
        return this.offsetMinutes;
    }
    /**
     * Gets the start property value. The start property
     * @return a {@link CommandsPostRequestBodyCommandMember7RuleMember1Start}
     */
    @jakarta.annotation.Nullable
    public CommandsPostRequestBodyCommandMember7RuleMember1Start getStart() {
        return this.start;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("end", this.getEnd());
        writer.writeIntegerValue("offsetMinutes", this.getOffsetMinutes());
        writer.writeObjectValue("start", this.getStart());
    }
    /**
     * Sets the end property value. The end property
     * @param value Value to set for the end property.
     */
    public void setEnd(@jakarta.annotation.Nullable final CommandsPostRequestBodyCommandMember7RuleMember1End value) {
        this.end = value;
    }
    /**
     * Sets the offsetMinutes property value. The offsetMinutes property
     * @param value Value to set for the offsetMinutes property.
     */
    public void setOffsetMinutes(@jakarta.annotation.Nullable final Integer value) {
        this.offsetMinutes = value;
    }
    /**
     * Sets the start property value. The start property
     * @param value Value to set for the start property.
     */
    public void setStart(@jakarta.annotation.Nullable final CommandsPostRequestBodyCommandMember7RuleMember1Start value) {
        this.start = value;
    }
}
