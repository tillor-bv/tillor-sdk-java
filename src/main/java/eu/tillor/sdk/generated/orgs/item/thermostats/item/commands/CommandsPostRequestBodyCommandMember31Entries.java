package eu.tillor.sdk.generated.orgs.item.thermostats.item.commands;

import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class CommandsPostRequestBodyCommandMember31Entries implements Parsable {
    /**
     * The code property
     */
    private String code;
    /**
     * The enabled property
     */
    private Boolean enabled;
    /**
     * The plan property
     */
    private CommandsPostRequestBodyCommandMember31EntriesPlan plan;
    /**
     * The timeEnabled property
     */
    private Boolean timeEnabled;
    /**
     * The timeMinutes property
     */
    private Integer timeMinutes;
    /**
     * The uplinkEnabled property
     */
    private Boolean uplinkEnabled;
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CommandsPostRequestBodyCommandMember31Entries}
     */
    @jakarta.annotation.Nonnull
    public static CommandsPostRequestBodyCommandMember31Entries createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CommandsPostRequestBodyCommandMember31Entries();
    }
    /**
     * Gets the code property value. The code property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCode() {
        return this.code;
    }
    /**
     * Gets the enabled property value. The enabled property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getEnabled() {
        return this.enabled;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(6);
        deserializerMap.put("code", (n) -> { this.setCode(n.getStringValue()); });
        deserializerMap.put("enabled", (n) -> { this.setEnabled(n.getBooleanValue()); });
        deserializerMap.put("plan", (n) -> { this.setPlan(n.getEnumValue(CommandsPostRequestBodyCommandMember31EntriesPlan::forValue)); });
        deserializerMap.put("timeEnabled", (n) -> { this.setTimeEnabled(n.getBooleanValue()); });
        deserializerMap.put("timeMinutes", (n) -> { this.setTimeMinutes(n.getIntegerValue()); });
        deserializerMap.put("uplinkEnabled", (n) -> { this.setUplinkEnabled(n.getBooleanValue()); });
        return deserializerMap;
    }
    /**
     * Gets the plan property value. The plan property
     * @return a {@link CommandsPostRequestBodyCommandMember31EntriesPlan}
     */
    @jakarta.annotation.Nullable
    public CommandsPostRequestBodyCommandMember31EntriesPlan getPlan() {
        return this.plan;
    }
    /**
     * Gets the timeEnabled property value. The timeEnabled property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getTimeEnabled() {
        return this.timeEnabled;
    }
    /**
     * Gets the timeMinutes property value. The timeMinutes property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getTimeMinutes() {
        return this.timeMinutes;
    }
    /**
     * Gets the uplinkEnabled property value. The uplinkEnabled property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getUplinkEnabled() {
        return this.uplinkEnabled;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("code", this.getCode());
        writer.writeBooleanValue("enabled", this.getEnabled());
        writer.writeEnumValue("plan", this.getPlan());
        writer.writeBooleanValue("timeEnabled", this.getTimeEnabled());
        writer.writeIntegerValue("timeMinutes", this.getTimeMinutes());
        writer.writeBooleanValue("uplinkEnabled", this.getUplinkEnabled());
    }
    /**
     * Sets the code property value. The code property
     * @param value Value to set for the code property.
     */
    public void setCode(@jakarta.annotation.Nullable final String value) {
        this.code = value;
    }
    /**
     * Sets the enabled property value. The enabled property
     * @param value Value to set for the enabled property.
     */
    public void setEnabled(@jakarta.annotation.Nullable final Boolean value) {
        this.enabled = value;
    }
    /**
     * Sets the plan property value. The plan property
     * @param value Value to set for the plan property.
     */
    public void setPlan(@jakarta.annotation.Nullable final CommandsPostRequestBodyCommandMember31EntriesPlan value) {
        this.plan = value;
    }
    /**
     * Sets the timeEnabled property value. The timeEnabled property
     * @param value Value to set for the timeEnabled property.
     */
    public void setTimeEnabled(@jakarta.annotation.Nullable final Boolean value) {
        this.timeEnabled = value;
    }
    /**
     * Sets the timeMinutes property value. The timeMinutes property
     * @param value Value to set for the timeMinutes property.
     */
    public void setTimeMinutes(@jakarta.annotation.Nullable final Integer value) {
        this.timeMinutes = value;
    }
    /**
     * Sets the uplinkEnabled property value. The uplinkEnabled property
     * @param value Value to set for the uplinkEnabled property.
     */
    public void setUplinkEnabled(@jakarta.annotation.Nullable final Boolean value) {
        this.uplinkEnabled = value;
    }
}
