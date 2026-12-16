package eu.tillor.sdk.generated.orgs.item.thermostats.item.commands;

import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class CommandsPostRequestBodyCommandMember28 implements Parsable {
    /**
     * The obMode property
     */
    private CommandsPostRequestBodyCommandMember28ObMode obMode;
    /**
     * The type property
     */
    private String type;
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CommandsPostRequestBodyCommandMember28}
     */
    @jakarta.annotation.Nonnull
    public static CommandsPostRequestBodyCommandMember28 createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CommandsPostRequestBodyCommandMember28();
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(2);
        deserializerMap.put("obMode", (n) -> { this.setObMode(n.getEnumValue(CommandsPostRequestBodyCommandMember28ObMode::forValue)); });
        deserializerMap.put("type", (n) -> { this.setType(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the obMode property value. The obMode property
     * @return a {@link CommandsPostRequestBodyCommandMember28ObMode}
     */
    @jakarta.annotation.Nullable
    public CommandsPostRequestBodyCommandMember28ObMode getObMode() {
        return this.obMode;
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
        writer.writeEnumValue("obMode", this.getObMode());
        writer.writeStringValue("type", this.getType());
    }
    /**
     * Sets the obMode property value. The obMode property
     * @param value Value to set for the obMode property.
     */
    public void setObMode(@jakarta.annotation.Nullable final CommandsPostRequestBodyCommandMember28ObMode value) {
        this.obMode = value;
    }
    /**
     * Sets the type property value. The type property
     * @param value Value to set for the type property.
     */
    public void setType(@jakarta.annotation.Nullable final String value) {
        this.type = value;
    }
}
