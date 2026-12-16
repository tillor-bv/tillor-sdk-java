package eu.tillor.sdk.generated.orgs.item.thermostats.item.commands;

import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class CommandsPostRequestBodyCommandMember26Buttons implements Parsable {
    /**
     * The down property
     */
    private Boolean down;
    /**
     * The fan property
     */
    private Boolean fan;
    /**
     * The mode property
     */
    private Boolean mode;
    /**
     * The power property
     */
    private Boolean power;
    /**
     * The reset property
     */
    private Boolean reset;
    /**
     * The up property
     */
    private Boolean up;
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CommandsPostRequestBodyCommandMember26Buttons}
     */
    @jakarta.annotation.Nonnull
    public static CommandsPostRequestBodyCommandMember26Buttons createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CommandsPostRequestBodyCommandMember26Buttons();
    }
    /**
     * Gets the down property value. The down property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getDown() {
        return this.down;
    }
    /**
     * Gets the fan property value. The fan property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getFan() {
        return this.fan;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(6);
        deserializerMap.put("down", (n) -> { this.setDown(n.getBooleanValue()); });
        deserializerMap.put("fan", (n) -> { this.setFan(n.getBooleanValue()); });
        deserializerMap.put("mode", (n) -> { this.setMode(n.getBooleanValue()); });
        deserializerMap.put("power", (n) -> { this.setPower(n.getBooleanValue()); });
        deserializerMap.put("reset", (n) -> { this.setReset(n.getBooleanValue()); });
        deserializerMap.put("up", (n) -> { this.setUp(n.getBooleanValue()); });
        return deserializerMap;
    }
    /**
     * Gets the mode property value. The mode property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getMode() {
        return this.mode;
    }
    /**
     * Gets the power property value. The power property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getPower() {
        return this.power;
    }
    /**
     * Gets the reset property value. The reset property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getReset() {
        return this.reset;
    }
    /**
     * Gets the up property value. The up property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getUp() {
        return this.up;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeBooleanValue("down", this.getDown());
        writer.writeBooleanValue("fan", this.getFan());
        writer.writeBooleanValue("mode", this.getMode());
        writer.writeBooleanValue("power", this.getPower());
        writer.writeBooleanValue("reset", this.getReset());
        writer.writeBooleanValue("up", this.getUp());
    }
    /**
     * Sets the down property value. The down property
     * @param value Value to set for the down property.
     */
    public void setDown(@jakarta.annotation.Nullable final Boolean value) {
        this.down = value;
    }
    /**
     * Sets the fan property value. The fan property
     * @param value Value to set for the fan property.
     */
    public void setFan(@jakarta.annotation.Nullable final Boolean value) {
        this.fan = value;
    }
    /**
     * Sets the mode property value. The mode property
     * @param value Value to set for the mode property.
     */
    public void setMode(@jakarta.annotation.Nullable final Boolean value) {
        this.mode = value;
    }
    /**
     * Sets the power property value. The power property
     * @param value Value to set for the power property.
     */
    public void setPower(@jakarta.annotation.Nullable final Boolean value) {
        this.power = value;
    }
    /**
     * Sets the reset property value. The reset property
     * @param value Value to set for the reset property.
     */
    public void setReset(@jakarta.annotation.Nullable final Boolean value) {
        this.reset = value;
    }
    /**
     * Sets the up property value. The up property
     * @param value Value to set for the up property.
     */
    public void setUp(@jakarta.annotation.Nullable final Boolean value) {
        this.up = value;
    }
}
