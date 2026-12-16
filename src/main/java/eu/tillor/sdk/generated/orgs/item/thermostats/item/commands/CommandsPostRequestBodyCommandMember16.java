package eu.tillor.sdk.generated.orgs.item.thermostats.item.commands;

import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class CommandsPostRequestBodyCommandMember16 implements Parsable {
    /**
     * The minutes property
     */
    private Integer minutes;
    /**
     * The stage property
     */
    private CommandsPostRequestBodyCommandMember16Stage stage;
    /**
     * The tolerance property
     */
    private Double tolerance;
    /**
     * The type property
     */
    private String type;
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CommandsPostRequestBodyCommandMember16}
     */
    @jakarta.annotation.Nonnull
    public static CommandsPostRequestBodyCommandMember16 createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CommandsPostRequestBodyCommandMember16();
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(4);
        deserializerMap.put("minutes", (n) -> { this.setMinutes(n.getIntegerValue()); });
        deserializerMap.put("stage", (n) -> { this.setStage(n.getEnumValue(CommandsPostRequestBodyCommandMember16Stage::forValue)); });
        deserializerMap.put("tolerance", (n) -> { this.setTolerance(n.getDoubleValue()); });
        deserializerMap.put("type", (n) -> { this.setType(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the minutes property value. The minutes property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getMinutes() {
        return this.minutes;
    }
    /**
     * Gets the stage property value. The stage property
     * @return a {@link CommandsPostRequestBodyCommandMember16Stage}
     */
    @jakarta.annotation.Nullable
    public CommandsPostRequestBodyCommandMember16Stage getStage() {
        return this.stage;
    }
    /**
     * Gets the tolerance property value. The tolerance property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getTolerance() {
        return this.tolerance;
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
        writer.writeIntegerValue("minutes", this.getMinutes());
        writer.writeEnumValue("stage", this.getStage());
        writer.writeDoubleValue("tolerance", this.getTolerance());
        writer.writeStringValue("type", this.getType());
    }
    /**
     * Sets the minutes property value. The minutes property
     * @param value Value to set for the minutes property.
     */
    public void setMinutes(@jakarta.annotation.Nullable final Integer value) {
        this.minutes = value;
    }
    /**
     * Sets the stage property value. The stage property
     * @param value Value to set for the stage property.
     */
    public void setStage(@jakarta.annotation.Nullable final CommandsPostRequestBodyCommandMember16Stage value) {
        this.stage = value;
    }
    /**
     * Sets the tolerance property value. The tolerance property
     * @param value Value to set for the tolerance property.
     */
    public void setTolerance(@jakarta.annotation.Nullable final Double value) {
        this.tolerance = value;
    }
    /**
     * Sets the type property value. The type property
     * @param value Value to set for the type property.
     */
    public void setType(@jakarta.annotation.Nullable final String value) {
        this.type = value;
    }
}
