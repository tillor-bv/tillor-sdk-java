package eu.tillor.sdk.generated.orgs.item.tasks;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class TasksPostRequestBodyActions implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The automationId property
     */
    private String automationId;
    /**
     * The color property
     */
    private TasksPostRequestBodyActionsColor color;
    /**
     * The confirmDescription property
     */
    private String confirmDescription;
    /**
     * The confirmLevel property
     */
    private TasksPostRequestBodyActionsConfirmLevel confirmLevel;
    /**
     * The confirmTitle property
     */
    private String confirmTitle;
    /**
     * The icon property
     */
    private TasksPostRequestBodyActionsIcon icon;
    /**
     * The id property
     */
    private String id;
    /**
     * The key property
     */
    private String key;
    /**
     * The label property
     */
    private String label;
    /**
     * The requiresConfirmation property
     */
    private Boolean requiresConfirmation;
    /**
     * The requiresNote property
     */
    private Boolean requiresNote;
    /**
     * The tone property
     */
    private TasksPostRequestBodyActionsTone tone;
    /**
     * Instantiates a new {@link TasksPostRequestBodyActions} and sets the default values.
     */
    public TasksPostRequestBodyActions() {
        this.setAdditionalData(new HashMap<>());
        this.setRequiresConfirmation(false);
        this.setRequiresNote(false);
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link TasksPostRequestBodyActions}
     */
    @jakarta.annotation.Nonnull
    public static TasksPostRequestBodyActions createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new TasksPostRequestBodyActions();
    }
    /**
     * Gets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @return a {@link Map<String, Object>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, Object> getAdditionalData() {
        return eu.tillor.sdk.internal.Json.nativeValues(this.additionalData);
    }
    /**
     * Gets the automationId property value. The automationId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getAutomationId() {
        return this.automationId;
    }
    /**
     * Gets the color property value. The color property
     * @return a {@link TasksPostRequestBodyActionsColor}
     */
    @jakarta.annotation.Nullable
    public TasksPostRequestBodyActionsColor getColor() {
        return this.color;
    }
    /**
     * Gets the confirmDescription property value. The confirmDescription property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getConfirmDescription() {
        return this.confirmDescription;
    }
    /**
     * Gets the confirmLevel property value. The confirmLevel property
     * @return a {@link TasksPostRequestBodyActionsConfirmLevel}
     */
    @jakarta.annotation.Nullable
    public TasksPostRequestBodyActionsConfirmLevel getConfirmLevel() {
        return this.confirmLevel;
    }
    /**
     * Gets the confirmTitle property value. The confirmTitle property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getConfirmTitle() {
        return this.confirmTitle;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(12);
        deserializerMap.put("automationId", (n) -> { this.setAutomationId(n.getStringValue()); });
        deserializerMap.put("color", (n) -> { this.setColor(n.getEnumValue(TasksPostRequestBodyActionsColor::forValue)); });
        deserializerMap.put("confirmDescription", (n) -> { this.setConfirmDescription(n.getStringValue()); });
        deserializerMap.put("confirmLevel", (n) -> { this.setConfirmLevel(n.getEnumValue(TasksPostRequestBodyActionsConfirmLevel::forValue)); });
        deserializerMap.put("confirmTitle", (n) -> { this.setConfirmTitle(n.getStringValue()); });
        deserializerMap.put("icon", (n) -> { this.setIcon(n.getEnumValue(TasksPostRequestBodyActionsIcon::forValue)); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("key", (n) -> { this.setKey(n.getStringValue()); });
        deserializerMap.put("label", (n) -> { this.setLabel(n.getStringValue()); });
        deserializerMap.put("requiresConfirmation", (n) -> { this.setRequiresConfirmation(n.getBooleanValue()); });
        deserializerMap.put("requiresNote", (n) -> { this.setRequiresNote(n.getBooleanValue()); });
        deserializerMap.put("tone", (n) -> { this.setTone(n.getEnumValue(TasksPostRequestBodyActionsTone::forValue)); });
        return deserializerMap;
    }
    /**
     * Gets the icon property value. The icon property
     * @return a {@link TasksPostRequestBodyActionsIcon}
     */
    @jakarta.annotation.Nullable
    public TasksPostRequestBodyActionsIcon getIcon() {
        return this.icon;
    }
    /**
     * Gets the id property value. The id property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getId() {
        return this.id;
    }
    /**
     * Gets the key property value. The key property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getKey() {
        return this.key;
    }
    /**
     * Gets the label property value. The label property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getLabel() {
        return this.label;
    }
    /**
     * Gets the requiresConfirmation property value. The requiresConfirmation property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getRequiresConfirmation() {
        return this.requiresConfirmation;
    }
    /**
     * Gets the requiresNote property value. The requiresNote property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getRequiresNote() {
        return this.requiresNote;
    }
    /**
     * Gets the tone property value. The tone property
     * @return a {@link TasksPostRequestBodyActionsTone}
     */
    @jakarta.annotation.Nullable
    public TasksPostRequestBodyActionsTone getTone() {
        return this.tone;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("automationId", this.getAutomationId());
        writer.writeEnumValue("color", this.getColor());
        writer.writeStringValue("confirmDescription", this.getConfirmDescription());
        writer.writeEnumValue("confirmLevel", this.getConfirmLevel());
        writer.writeStringValue("confirmTitle", this.getConfirmTitle());
        writer.writeEnumValue("icon", this.getIcon());
        writer.writeStringValue("id", this.getId());
        writer.writeStringValue("key", this.getKey());
        writer.writeStringValue("label", this.getLabel());
        writer.writeBooleanValue("requiresConfirmation", this.getRequiresConfirmation());
        writer.writeBooleanValue("requiresNote", this.getRequiresNote());
        writer.writeEnumValue("tone", this.getTone());
        writer.writeAdditionalData(eu.tillor.sdk.internal.Json.nodeValues(this.getAdditionalData()));
    }
    /**
     * Sets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @param value Value to set for the AdditionalData property.
     */
    public void setAdditionalData(@jakarta.annotation.Nullable final Map<String, Object> value) {
        this.additionalData = value;
    }
    /**
     * Sets the automationId property value. The automationId property
     * @param value Value to set for the automationId property.
     */
    public void setAutomationId(@jakarta.annotation.Nullable final String value) {
        this.automationId = value;
    }
    /**
     * Sets the color property value. The color property
     * @param value Value to set for the color property.
     */
    public void setColor(@jakarta.annotation.Nullable final TasksPostRequestBodyActionsColor value) {
        this.color = value;
    }
    /**
     * Sets the confirmDescription property value. The confirmDescription property
     * @param value Value to set for the confirmDescription property.
     */
    public void setConfirmDescription(@jakarta.annotation.Nullable final String value) {
        this.confirmDescription = value;
    }
    /**
     * Sets the confirmLevel property value. The confirmLevel property
     * @param value Value to set for the confirmLevel property.
     */
    public void setConfirmLevel(@jakarta.annotation.Nullable final TasksPostRequestBodyActionsConfirmLevel value) {
        this.confirmLevel = value;
    }
    /**
     * Sets the confirmTitle property value. The confirmTitle property
     * @param value Value to set for the confirmTitle property.
     */
    public void setConfirmTitle(@jakarta.annotation.Nullable final String value) {
        this.confirmTitle = value;
    }
    /**
     * Sets the icon property value. The icon property
     * @param value Value to set for the icon property.
     */
    public void setIcon(@jakarta.annotation.Nullable final TasksPostRequestBodyActionsIcon value) {
        this.icon = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the key property value. The key property
     * @param value Value to set for the key property.
     */
    public void setKey(@jakarta.annotation.Nullable final String value) {
        this.key = value;
    }
    /**
     * Sets the label property value. The label property
     * @param value Value to set for the label property.
     */
    public void setLabel(@jakarta.annotation.Nullable final String value) {
        this.label = value;
    }
    /**
     * Sets the requiresConfirmation property value. The requiresConfirmation property
     * @param value Value to set for the requiresConfirmation property.
     */
    public void setRequiresConfirmation(@jakarta.annotation.Nullable final Boolean value) {
        this.requiresConfirmation = value;
    }
    /**
     * Sets the requiresNote property value. The requiresNote property
     * @param value Value to set for the requiresNote property.
     */
    public void setRequiresNote(@jakarta.annotation.Nullable final Boolean value) {
        this.requiresNote = value;
    }
    /**
     * Sets the tone property value. The tone property
     * @param value Value to set for the tone property.
     */
    public void setTone(@jakarta.annotation.Nullable final TasksPostRequestBodyActionsTone value) {
        this.tone = value;
    }
}
