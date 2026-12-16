package eu.tillor.sdk.generated.orgs.item.thermostats.item.commands;

import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class CommandsPostRequestBodyCommandMember36Relays implements Parsable {
    /**
     * The e property
     */
    private Boolean e;
    /**
     * The g property
     */
    private Boolean g;
    /**
     * The ob property
     */
    private Boolean ob;
    /**
     * The w1 property
     */
    private Boolean w1;
    /**
     * The w2Aux property
     */
    private Boolean w2Aux;
    /**
     * The y1 property
     */
    private Boolean y1;
    /**
     * The y2Gl property
     */
    private Boolean y2Gl;
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CommandsPostRequestBodyCommandMember36Relays}
     */
    @jakarta.annotation.Nonnull
    public static CommandsPostRequestBodyCommandMember36Relays createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CommandsPostRequestBodyCommandMember36Relays();
    }
    /**
     * Gets the e property value. The e property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getE() {
        return this.e;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(7);
        deserializerMap.put("e", (n) -> { this.setE(n.getBooleanValue()); });
        deserializerMap.put("g", (n) -> { this.setG(n.getBooleanValue()); });
        deserializerMap.put("ob", (n) -> { this.setOb(n.getBooleanValue()); });
        deserializerMap.put("w1", (n) -> { this.setW1(n.getBooleanValue()); });
        deserializerMap.put("w2Aux", (n) -> { this.setW2Aux(n.getBooleanValue()); });
        deserializerMap.put("y1", (n) -> { this.setY1(n.getBooleanValue()); });
        deserializerMap.put("y2Gl", (n) -> { this.setY2Gl(n.getBooleanValue()); });
        return deserializerMap;
    }
    /**
     * Gets the g property value. The g property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getG() {
        return this.g;
    }
    /**
     * Gets the ob property value. The ob property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getOb() {
        return this.ob;
    }
    /**
     * Gets the w1 property value. The w1 property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getW1() {
        return this.w1;
    }
    /**
     * Gets the w2Aux property value. The w2Aux property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getW2Aux() {
        return this.w2Aux;
    }
    /**
     * Gets the y1 property value. The y1 property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getY1() {
        return this.y1;
    }
    /**
     * Gets the y2Gl property value. The y2Gl property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getY2Gl() {
        return this.y2Gl;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeBooleanValue("e", this.getE());
        writer.writeBooleanValue("g", this.getG());
        writer.writeBooleanValue("ob", this.getOb());
        writer.writeBooleanValue("w1", this.getW1());
        writer.writeBooleanValue("w2Aux", this.getW2Aux());
        writer.writeBooleanValue("y1", this.getY1());
        writer.writeBooleanValue("y2Gl", this.getY2Gl());
    }
    /**
     * Sets the e property value. The e property
     * @param value Value to set for the e property.
     */
    public void setE(@jakarta.annotation.Nullable final Boolean value) {
        this.e = value;
    }
    /**
     * Sets the g property value. The g property
     * @param value Value to set for the g property.
     */
    public void setG(@jakarta.annotation.Nullable final Boolean value) {
        this.g = value;
    }
    /**
     * Sets the ob property value. The ob property
     * @param value Value to set for the ob property.
     */
    public void setOb(@jakarta.annotation.Nullable final Boolean value) {
        this.ob = value;
    }
    /**
     * Sets the w1 property value. The w1 property
     * @param value Value to set for the w1 property.
     */
    public void setW1(@jakarta.annotation.Nullable final Boolean value) {
        this.w1 = value;
    }
    /**
     * Sets the w2Aux property value. The w2Aux property
     * @param value Value to set for the w2Aux property.
     */
    public void setW2Aux(@jakarta.annotation.Nullable final Boolean value) {
        this.w2Aux = value;
    }
    /**
     * Sets the y1 property value. The y1 property
     * @param value Value to set for the y1 property.
     */
    public void setY1(@jakarta.annotation.Nullable final Boolean value) {
        this.y1 = value;
    }
    /**
     * Sets the y2Gl property value. The y2Gl property
     * @param value Value to set for the y2Gl property.
     */
    public void setY2Gl(@jakarta.annotation.Nullable final Boolean value) {
        this.y2Gl = value;
    }
}
