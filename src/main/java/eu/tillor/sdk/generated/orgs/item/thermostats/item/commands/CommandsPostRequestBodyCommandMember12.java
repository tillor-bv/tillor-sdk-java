package eu.tillor.sdk.generated.orgs.item.thermostats.item.commands;

import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class CommandsPostRequestBodyCommandMember12 implements Parsable {
    /**
     * The max property
     */
    private Integer max;
    /**
     * The min property
     */
    private Integer min;
    /**
     * The type property
     */
    private String type;
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CommandsPostRequestBodyCommandMember12}
     */
    @jakarta.annotation.Nonnull
    public static CommandsPostRequestBodyCommandMember12 createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CommandsPostRequestBodyCommandMember12();
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(3);
        deserializerMap.put("max", (n) -> { this.setMax(n.getIntegerValue()); });
        deserializerMap.put("min", (n) -> { this.setMin(n.getIntegerValue()); });
        deserializerMap.put("type", (n) -> { this.setType(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the max property value. The max property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getMax() {
        return this.max;
    }
    /**
     * Gets the min property value. The min property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getMin() {
        return this.min;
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
        writer.writeIntegerValue("max", this.getMax());
        writer.writeIntegerValue("min", this.getMin());
        writer.writeStringValue("type", this.getType());
    }
    /**
     * Sets the max property value. The max property
     * @param value Value to set for the max property.
     */
    public void setMax(@jakarta.annotation.Nullable final Integer value) {
        this.max = value;
    }
    /**
     * Sets the min property value. The min property
     * @param value Value to set for the min property.
     */
    public void setMin(@jakarta.annotation.Nullable final Integer value) {
        this.min = value;
    }
    /**
     * Sets the type property value. The type property
     * @param value Value to set for the type property.
     */
    public void setType(@jakarta.annotation.Nullable final String value) {
        this.type = value;
    }
}
