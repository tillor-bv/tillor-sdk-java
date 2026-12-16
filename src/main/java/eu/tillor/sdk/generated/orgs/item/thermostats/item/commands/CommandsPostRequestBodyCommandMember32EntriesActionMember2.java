package eu.tillor.sdk.generated.orgs.item.thermostats.item.commands;

import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class CommandsPostRequestBodyCommandMember32EntriesActionMember2 implements Parsable {
    /**
     * The kind property
     */
    private String kind;
    /**
     * The plan property
     */
    private CommandsPostRequestBodyCommandMember32EntriesActionMember2Plan plan;
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CommandsPostRequestBodyCommandMember32EntriesActionMember2}
     */
    @jakarta.annotation.Nonnull
    public static CommandsPostRequestBodyCommandMember32EntriesActionMember2 createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CommandsPostRequestBodyCommandMember32EntriesActionMember2();
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(2);
        deserializerMap.put("kind", (n) -> { this.setKind(n.getStringValue()); });
        deserializerMap.put("plan", (n) -> { this.setPlan(n.getEnumValue(CommandsPostRequestBodyCommandMember32EntriesActionMember2Plan::forValue)); });
        return deserializerMap;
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
     * Gets the plan property value. The plan property
     * @return a {@link CommandsPostRequestBodyCommandMember32EntriesActionMember2Plan}
     */
    @jakarta.annotation.Nullable
    public CommandsPostRequestBodyCommandMember32EntriesActionMember2Plan getPlan() {
        return this.plan;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("kind", this.getKind());
        writer.writeEnumValue("plan", this.getPlan());
    }
    /**
     * Sets the kind property value. The kind property
     * @param value Value to set for the kind property.
     */
    public void setKind(@jakarta.annotation.Nullable final String value) {
        this.kind = value;
    }
    /**
     * Sets the plan property value. The plan property
     * @param value Value to set for the plan property.
     */
    public void setPlan(@jakarta.annotation.Nullable final CommandsPostRequestBodyCommandMember32EntriesActionMember2Plan value) {
        this.plan = value;
    }
}
