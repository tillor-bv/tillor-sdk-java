package eu.tillor.sdk.generated.orgs.item.thermostats.item.commands;

import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class CommandsPostRequestBodyCommandMember15 implements Parsable {
    /**
     * The auto property
     */
    private Double auto;
    /**
     * The target property
     */
    private Double target;
    /**
     * The type property
     */
    private String type;
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CommandsPostRequestBodyCommandMember15}
     */
    @jakarta.annotation.Nonnull
    public static CommandsPostRequestBodyCommandMember15 createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CommandsPostRequestBodyCommandMember15();
    }
    /**
     * Gets the auto property value. The auto property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getAuto() {
        return this.auto;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(3);
        deserializerMap.put("auto", (n) -> { this.setAuto(n.getDoubleValue()); });
        deserializerMap.put("target", (n) -> { this.setTarget(n.getDoubleValue()); });
        deserializerMap.put("type", (n) -> { this.setType(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the target property value. The target property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getTarget() {
        return this.target;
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
        writer.writeDoubleValue("auto", this.getAuto());
        writer.writeDoubleValue("target", this.getTarget());
        writer.writeStringValue("type", this.getType());
    }
    /**
     * Sets the auto property value. The auto property
     * @param value Value to set for the auto property.
     */
    public void setAuto(@jakarta.annotation.Nullable final Double value) {
        this.auto = value;
    }
    /**
     * Sets the target property value. The target property
     * @param value Value to set for the target property.
     */
    public void setTarget(@jakarta.annotation.Nullable final Double value) {
        this.target = value;
    }
    /**
     * Sets the type property value. The type property
     * @param value Value to set for the type property.
     */
    public void setType(@jakarta.annotation.Nullable final String value) {
        this.type = value;
    }
}
