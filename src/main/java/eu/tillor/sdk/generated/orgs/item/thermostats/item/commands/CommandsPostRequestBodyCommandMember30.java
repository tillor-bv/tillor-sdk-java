package eu.tillor.sdk.generated.orgs.item.thermostats.item.commands;

import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class CommandsPostRequestBodyCommandMember30 implements Parsable {
    /**
     * The master property
     */
    private Boolean master;
    /**
     * The slave property
     */
    private Boolean slave;
    /**
     * The type property
     */
    private String type;
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CommandsPostRequestBodyCommandMember30}
     */
    @jakarta.annotation.Nonnull
    public static CommandsPostRequestBodyCommandMember30 createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CommandsPostRequestBodyCommandMember30();
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(3);
        deserializerMap.put("master", (n) -> { this.setMaster(n.getBooleanValue()); });
        deserializerMap.put("slave", (n) -> { this.setSlave(n.getBooleanValue()); });
        deserializerMap.put("type", (n) -> { this.setType(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the master property value. The master property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getMaster() {
        return this.master;
    }
    /**
     * Gets the slave property value. The slave property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getSlave() {
        return this.slave;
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
        writer.writeBooleanValue("master", this.getMaster());
        writer.writeBooleanValue("slave", this.getSlave());
        writer.writeStringValue("type", this.getType());
    }
    /**
     * Sets the master property value. The master property
     * @param value Value to set for the master property.
     */
    public void setMaster(@jakarta.annotation.Nullable final Boolean value) {
        this.master = value;
    }
    /**
     * Sets the slave property value. The slave property
     * @param value Value to set for the slave property.
     */
    public void setSlave(@jakarta.annotation.Nullable final Boolean value) {
        this.slave = value;
    }
    /**
     * Sets the type property value. The type property
     * @param value Value to set for the type property.
     */
    public void setType(@jakarta.annotation.Nullable final String value) {
        this.type = value;
    }
}
