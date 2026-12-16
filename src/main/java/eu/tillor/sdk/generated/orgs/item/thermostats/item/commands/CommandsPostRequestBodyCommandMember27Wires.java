package eu.tillor.sdk.generated.orgs.item.thermostats.item.commands;

import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class CommandsPostRequestBodyCommandMember27Wires implements Parsable {
    /**
     * The aux property
     */
    private Boolean aux;
    /**
     * The di property
     */
    private Boolean di;
    /**
     * The e property
     */
    private Boolean e;
    /**
     * The gh property
     */
    private Boolean gh;
    /**
     * The gl property
     */
    private Boolean gl;
    /**
     * The ob property
     */
    private Boolean ob;
    /**
     * The pek property
     */
    private Boolean pek;
    /**
     * The w1 property
     */
    private Boolean w1;
    /**
     * The w2 property
     */
    private Boolean w2;
    /**
     * The y1 property
     */
    private Boolean y1;
    /**
     * The y2 property
     */
    private Boolean y2;
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CommandsPostRequestBodyCommandMember27Wires}
     */
    @jakarta.annotation.Nonnull
    public static CommandsPostRequestBodyCommandMember27Wires createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CommandsPostRequestBodyCommandMember27Wires();
    }
    /**
     * Gets the aux property value. The aux property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getAux() {
        return this.aux;
    }
    /**
     * Gets the di property value. The di property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getDi() {
        return this.di;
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(11);
        deserializerMap.put("aux", (n) -> { this.setAux(n.getBooleanValue()); });
        deserializerMap.put("di", (n) -> { this.setDi(n.getBooleanValue()); });
        deserializerMap.put("e", (n) -> { this.setE(n.getBooleanValue()); });
        deserializerMap.put("gh", (n) -> { this.setGh(n.getBooleanValue()); });
        deserializerMap.put("gl", (n) -> { this.setGl(n.getBooleanValue()); });
        deserializerMap.put("ob", (n) -> { this.setOb(n.getBooleanValue()); });
        deserializerMap.put("pek", (n) -> { this.setPek(n.getBooleanValue()); });
        deserializerMap.put("w1", (n) -> { this.setW1(n.getBooleanValue()); });
        deserializerMap.put("w2", (n) -> { this.setW2(n.getBooleanValue()); });
        deserializerMap.put("y1", (n) -> { this.setY1(n.getBooleanValue()); });
        deserializerMap.put("y2", (n) -> { this.setY2(n.getBooleanValue()); });
        return deserializerMap;
    }
    /**
     * Gets the gh property value. The gh property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getGh() {
        return this.gh;
    }
    /**
     * Gets the gl property value. The gl property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getGl() {
        return this.gl;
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
     * Gets the pek property value. The pek property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getPek() {
        return this.pek;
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
     * Gets the w2 property value. The w2 property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getW2() {
        return this.w2;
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
     * Gets the y2 property value. The y2 property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getY2() {
        return this.y2;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeBooleanValue("aux", this.getAux());
        writer.writeBooleanValue("di", this.getDi());
        writer.writeBooleanValue("e", this.getE());
        writer.writeBooleanValue("gh", this.getGh());
        writer.writeBooleanValue("gl", this.getGl());
        writer.writeBooleanValue("ob", this.getOb());
        writer.writeBooleanValue("pek", this.getPek());
        writer.writeBooleanValue("w1", this.getW1());
        writer.writeBooleanValue("w2", this.getW2());
        writer.writeBooleanValue("y1", this.getY1());
        writer.writeBooleanValue("y2", this.getY2());
    }
    /**
     * Sets the aux property value. The aux property
     * @param value Value to set for the aux property.
     */
    public void setAux(@jakarta.annotation.Nullable final Boolean value) {
        this.aux = value;
    }
    /**
     * Sets the di property value. The di property
     * @param value Value to set for the di property.
     */
    public void setDi(@jakarta.annotation.Nullable final Boolean value) {
        this.di = value;
    }
    /**
     * Sets the e property value. The e property
     * @param value Value to set for the e property.
     */
    public void setE(@jakarta.annotation.Nullable final Boolean value) {
        this.e = value;
    }
    /**
     * Sets the gh property value. The gh property
     * @param value Value to set for the gh property.
     */
    public void setGh(@jakarta.annotation.Nullable final Boolean value) {
        this.gh = value;
    }
    /**
     * Sets the gl property value. The gl property
     * @param value Value to set for the gl property.
     */
    public void setGl(@jakarta.annotation.Nullable final Boolean value) {
        this.gl = value;
    }
    /**
     * Sets the ob property value. The ob property
     * @param value Value to set for the ob property.
     */
    public void setOb(@jakarta.annotation.Nullable final Boolean value) {
        this.ob = value;
    }
    /**
     * Sets the pek property value. The pek property
     * @param value Value to set for the pek property.
     */
    public void setPek(@jakarta.annotation.Nullable final Boolean value) {
        this.pek = value;
    }
    /**
     * Sets the w1 property value. The w1 property
     * @param value Value to set for the w1 property.
     */
    public void setW1(@jakarta.annotation.Nullable final Boolean value) {
        this.w1 = value;
    }
    /**
     * Sets the w2 property value. The w2 property
     * @param value Value to set for the w2 property.
     */
    public void setW2(@jakarta.annotation.Nullable final Boolean value) {
        this.w2 = value;
    }
    /**
     * Sets the y1 property value. The y1 property
     * @param value Value to set for the y1 property.
     */
    public void setY1(@jakarta.annotation.Nullable final Boolean value) {
        this.y1 = value;
    }
    /**
     * Sets the y2 property value. The y2 property
     * @param value Value to set for the y2 property.
     */
    public void setY2(@jakarta.annotation.Nullable final Boolean value) {
        this.y2 = value;
    }
}
