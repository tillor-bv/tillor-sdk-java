package eu.tillor.sdk.generated.orgs.item.thermostats.item.commands;

import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class CommandsPostRequestBodyCommandMember38 implements Parsable {
    /**
     * The offlineMode property
     */
    private CommandsPostRequestBodyCommandMember38OfflineMode offlineMode;
    /**
     * The type property
     */
    private String type;
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CommandsPostRequestBodyCommandMember38}
     */
    @jakarta.annotation.Nonnull
    public static CommandsPostRequestBodyCommandMember38 createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CommandsPostRequestBodyCommandMember38();
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(2);
        deserializerMap.put("offlineMode", (n) -> { this.setOfflineMode(n.getEnumValue(CommandsPostRequestBodyCommandMember38OfflineMode::forValue)); });
        deserializerMap.put("type", (n) -> { this.setType(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the offlineMode property value. The offlineMode property
     * @return a {@link CommandsPostRequestBodyCommandMember38OfflineMode}
     */
    @jakarta.annotation.Nullable
    public CommandsPostRequestBodyCommandMember38OfflineMode getOfflineMode() {
        return this.offlineMode;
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
        writer.writeEnumValue("offlineMode", this.getOfflineMode());
        writer.writeStringValue("type", this.getType());
    }
    /**
     * Sets the offlineMode property value. The offlineMode property
     * @param value Value to set for the offlineMode property.
     */
    public void setOfflineMode(@jakarta.annotation.Nullable final CommandsPostRequestBodyCommandMember38OfflineMode value) {
        this.offlineMode = value;
    }
    /**
     * Sets the type property value. The type property
     * @param value Value to set for the type property.
     */
    public void setType(@jakarta.annotation.Nullable final String value) {
        this.type = value;
    }
}
