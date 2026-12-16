package eu.tillor.sdk.generated.orgs.item.thermostats.item.commands;

import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class CommandsPostRequestBodyCommandMember45 implements Parsable {
    /**
     * The endTime property
     */
    private Integer endTime;
    /**
     * The startTime property
     */
    private Integer startTime;
    /**
     * The type property
     */
    private String type;
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CommandsPostRequestBodyCommandMember45}
     */
    @jakarta.annotation.Nonnull
    public static CommandsPostRequestBodyCommandMember45 createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CommandsPostRequestBodyCommandMember45();
    }
    /**
     * Gets the endTime property value. The endTime property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getEndTime() {
        return this.endTime;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(3);
        deserializerMap.put("endTime", (n) -> { this.setEndTime(n.getIntegerValue()); });
        deserializerMap.put("startTime", (n) -> { this.setStartTime(n.getIntegerValue()); });
        deserializerMap.put("type", (n) -> { this.setType(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the startTime property value. The startTime property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getStartTime() {
        return this.startTime;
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
        writer.writeIntegerValue("endTime", this.getEndTime());
        writer.writeIntegerValue("startTime", this.getStartTime());
        writer.writeStringValue("type", this.getType());
    }
    /**
     * Sets the endTime property value. The endTime property
     * @param value Value to set for the endTime property.
     */
    public void setEndTime(@jakarta.annotation.Nullable final Integer value) {
        this.endTime = value;
    }
    /**
     * Sets the startTime property value. The startTime property
     * @param value Value to set for the startTime property.
     */
    public void setStartTime(@jakarta.annotation.Nullable final Integer value) {
        this.startTime = value;
    }
    /**
     * Sets the type property value. The type property
     * @param value Value to set for the type property.
     */
    public void setType(@jakarta.annotation.Nullable final String value) {
        this.type = value;
    }
}
