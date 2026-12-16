package eu.tillor.sdk.generated.orgs.item.thermostats.item.commands;

import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class CommandsPostRequestBodyCommandMember29Groups implements Parsable {
    /**
     * The group1 property
     */
    private Boolean group1;
    /**
     * The group2 property
     */
    private Boolean group2;
    /**
     * The group3 property
     */
    private Boolean group3;
    /**
     * The group4 property
     */
    private Boolean group4;
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CommandsPostRequestBodyCommandMember29Groups}
     */
    @jakarta.annotation.Nonnull
    public static CommandsPostRequestBodyCommandMember29Groups createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CommandsPostRequestBodyCommandMember29Groups();
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(4);
        deserializerMap.put("group1", (n) -> { this.setGroup1(n.getBooleanValue()); });
        deserializerMap.put("group2", (n) -> { this.setGroup2(n.getBooleanValue()); });
        deserializerMap.put("group3", (n) -> { this.setGroup3(n.getBooleanValue()); });
        deserializerMap.put("group4", (n) -> { this.setGroup4(n.getBooleanValue()); });
        return deserializerMap;
    }
    /**
     * Gets the group1 property value. The group1 property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getGroup1() {
        return this.group1;
    }
    /**
     * Gets the group2 property value. The group2 property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getGroup2() {
        return this.group2;
    }
    /**
     * Gets the group3 property value. The group3 property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getGroup3() {
        return this.group3;
    }
    /**
     * Gets the group4 property value. The group4 property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getGroup4() {
        return this.group4;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeBooleanValue("group1", this.getGroup1());
        writer.writeBooleanValue("group2", this.getGroup2());
        writer.writeBooleanValue("group3", this.getGroup3());
        writer.writeBooleanValue("group4", this.getGroup4());
    }
    /**
     * Sets the group1 property value. The group1 property
     * @param value Value to set for the group1 property.
     */
    public void setGroup1(@jakarta.annotation.Nullable final Boolean value) {
        this.group1 = value;
    }
    /**
     * Sets the group2 property value. The group2 property
     * @param value Value to set for the group2 property.
     */
    public void setGroup2(@jakarta.annotation.Nullable final Boolean value) {
        this.group2 = value;
    }
    /**
     * Sets the group3 property value. The group3 property
     * @param value Value to set for the group3 property.
     */
    public void setGroup3(@jakarta.annotation.Nullable final Boolean value) {
        this.group3 = value;
    }
    /**
     * Sets the group4 property value. The group4 property
     * @param value Value to set for the group4 property.
     */
    public void setGroup4(@jakarta.annotation.Nullable final Boolean value) {
        this.group4 = value;
    }
}
