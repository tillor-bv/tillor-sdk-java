package eu.tillor.sdk.generated.orgs.item.thermostats.item.commands;

import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class CommandsPostRequestBodyCommandMember25ActionMember2 implements Parsable {
    /**
     * The insertedPlan property
     */
    private CommandsPostRequestBodyCommandMember25ActionMember2InsertedPlan insertedPlan;
    /**
     * The kind property
     */
    private String kind;
    /**
     * The removedPlan property
     */
    private CommandsPostRequestBodyCommandMember25ActionMember2RemovedPlan removedPlan;
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CommandsPostRequestBodyCommandMember25ActionMember2}
     */
    @jakarta.annotation.Nonnull
    public static CommandsPostRequestBodyCommandMember25ActionMember2 createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CommandsPostRequestBodyCommandMember25ActionMember2();
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(3);
        deserializerMap.put("insertedPlan", (n) -> { this.setInsertedPlan(n.getEnumValue(CommandsPostRequestBodyCommandMember25ActionMember2InsertedPlan::forValue)); });
        deserializerMap.put("kind", (n) -> { this.setKind(n.getStringValue()); });
        deserializerMap.put("removedPlan", (n) -> { this.setRemovedPlan(n.getEnumValue(CommandsPostRequestBodyCommandMember25ActionMember2RemovedPlan::forValue)); });
        return deserializerMap;
    }
    /**
     * Gets the insertedPlan property value. The insertedPlan property
     * @return a {@link CommandsPostRequestBodyCommandMember25ActionMember2InsertedPlan}
     */
    @jakarta.annotation.Nullable
    public CommandsPostRequestBodyCommandMember25ActionMember2InsertedPlan getInsertedPlan() {
        return this.insertedPlan;
    }
    /**
     * Gets the kind property value. The kind property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getKind() {
        return this.kind;
    }
    /**
     * Gets the removedPlan property value. The removedPlan property
     * @return a {@link CommandsPostRequestBodyCommandMember25ActionMember2RemovedPlan}
     */
    @jakarta.annotation.Nullable
    public CommandsPostRequestBodyCommandMember25ActionMember2RemovedPlan getRemovedPlan() {
        return this.removedPlan;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeEnumValue("insertedPlan", this.getInsertedPlan());
        writer.writeStringValue("kind", this.getKind());
        writer.writeEnumValue("removedPlan", this.getRemovedPlan());
    }
    /**
     * Sets the insertedPlan property value. The insertedPlan property
     * @param value Value to set for the insertedPlan property.
     */
    public void setInsertedPlan(@jakarta.annotation.Nullable final CommandsPostRequestBodyCommandMember25ActionMember2InsertedPlan value) {
        this.insertedPlan = value;
    }
    /**
     * Sets the kind property value. The kind property
     * @param value Value to set for the kind property.
     */
    public void setKind(@jakarta.annotation.Nullable final String value) {
        this.kind = value;
    }
    /**
     * Sets the removedPlan property value. The removedPlan property
     * @param value Value to set for the removedPlan property.
     */
    public void setRemovedPlan(@jakarta.annotation.Nullable final CommandsPostRequestBodyCommandMember25ActionMember2RemovedPlan value) {
        this.removedPlan = value;
    }
}
