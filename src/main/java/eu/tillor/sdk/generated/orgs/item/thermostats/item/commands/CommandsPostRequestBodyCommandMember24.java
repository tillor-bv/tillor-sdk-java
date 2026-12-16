package eu.tillor.sdk.generated.orgs.item.thermostats.item.commands;

import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class CommandsPostRequestBodyCommandMember24 implements Parsable {
    /**
     * The entries property
     */
    private java.util.List<CommandsPostRequestBodyCommandMember24Entries> entries;
    /**
     * The type property
     */
    private String type;
    /**
     * The unit property
     */
    private CommandsPostRequestBodyCommandMember24Unit unit;
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CommandsPostRequestBodyCommandMember24}
     */
    @jakarta.annotation.Nonnull
    public static CommandsPostRequestBodyCommandMember24 createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CommandsPostRequestBodyCommandMember24();
    }
    /**
     * Gets the entries property value. The entries property
     * @return a {@link java.util.List<CommandsPostRequestBodyCommandMember24Entries>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<CommandsPostRequestBodyCommandMember24Entries> getEntries() {
        return this.entries;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(3);
        deserializerMap.put("entries", (n) -> { this.setEntries(n.getCollectionOfObjectValues(CommandsPostRequestBodyCommandMember24Entries::createFromDiscriminatorValue)); });
        deserializerMap.put("type", (n) -> { this.setType(n.getStringValue()); });
        deserializerMap.put("unit", (n) -> { this.setUnit(n.getEnumValue(CommandsPostRequestBodyCommandMember24Unit::forValue)); });
        return deserializerMap;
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
     * Gets the unit property value. The unit property
     * @return a {@link CommandsPostRequestBodyCommandMember24Unit}
     */
    @jakarta.annotation.Nullable
    public CommandsPostRequestBodyCommandMember24Unit getUnit() {
        return this.unit;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeCollectionOfObjectValues("entries", this.getEntries());
        writer.writeStringValue("type", this.getType());
        writer.writeEnumValue("unit", this.getUnit());
    }
    /**
     * Sets the entries property value. The entries property
     * @param value Value to set for the entries property.
     */
    public void setEntries(@jakarta.annotation.Nullable final java.util.List<CommandsPostRequestBodyCommandMember24Entries> value) {
        this.entries = value;
    }
    /**
     * Sets the type property value. The type property
     * @param value Value to set for the type property.
     */
    public void setType(@jakarta.annotation.Nullable final String value) {
        this.type = value;
    }
    /**
     * Sets the unit property value. The unit property
     * @param value Value to set for the unit property.
     */
    public void setUnit(@jakarta.annotation.Nullable final CommandsPostRequestBodyCommandMember24Unit value) {
        this.unit = value;
    }
}
