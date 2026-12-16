package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * Only in the response when the request has `include=chosenAction`.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class TaskWithRelationsForGetTaskByIdChosenAction implements AdditionalDataHolder, Parsable {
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
    private String color;
    /**
     * The confirmDescription property
     */
    private String confirmDescription;
    /**
     * The confirmLevel property
     */
    private String confirmLevel;
    /**
     * The confirmTitle property
     */
    private String confirmTitle;
    /**
     * The icon property
     */
    private String icon;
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
     * The position property
     */
    private Double position;
    /**
     * The requiresConfirmation property
     */
    private Boolean requiresConfirmation;
    /**
     * The requiresNote property
     */
    private Boolean requiresNote;
    /**
     * The taskId property
     */
    private String taskId;
    /**
     * Instantiates a new {@link TaskWithRelationsForGetTaskByIdChosenAction} and sets the default values.
     */
    public TaskWithRelationsForGetTaskByIdChosenAction() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link TaskWithRelationsForGetTaskByIdChosenAction}
     */
    @jakarta.annotation.Nonnull
    public static TaskWithRelationsForGetTaskByIdChosenAction createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new TaskWithRelationsForGetTaskByIdChosenAction();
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
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getColor() {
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
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getConfirmLevel() {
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(13);
        deserializerMap.put("automationId", (n) -> { this.setAutomationId(n.getStringValue()); });
        deserializerMap.put("color", (n) -> { this.setColor(n.getStringValue()); });
        deserializerMap.put("confirmDescription", (n) -> { this.setConfirmDescription(n.getStringValue()); });
        deserializerMap.put("confirmLevel", (n) -> { this.setConfirmLevel(n.getStringValue()); });
        deserializerMap.put("confirmTitle", (n) -> { this.setConfirmTitle(n.getStringValue()); });
        deserializerMap.put("icon", (n) -> { this.setIcon(n.getStringValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("key", (n) -> { this.setKey(n.getStringValue()); });
        deserializerMap.put("label", (n) -> { this.setLabel(n.getStringValue()); });
        deserializerMap.put("position", (n) -> { this.setPosition(n.getDoubleValue()); });
        deserializerMap.put("requiresConfirmation", (n) -> { this.setRequiresConfirmation(n.getBooleanValue()); });
        deserializerMap.put("requiresNote", (n) -> { this.setRequiresNote(n.getBooleanValue()); });
        deserializerMap.put("taskId", (n) -> { this.setTaskId(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the icon property value. The icon property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getIcon() {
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
     * Gets the position property value. The position property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getPosition() {
        return this.position;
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
     * Gets the taskId property value. The taskId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getTaskId() {
        return this.taskId;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("automationId", this.getAutomationId());
        writer.writeStringValue("color", this.getColor());
        writer.writeStringValue("confirmDescription", this.getConfirmDescription());
        writer.writeStringValue("confirmLevel", this.getConfirmLevel());
        writer.writeStringValue("confirmTitle", this.getConfirmTitle());
        writer.writeStringValue("icon", this.getIcon());
        writer.writeStringValue("id", this.getId());
        writer.writeStringValue("key", this.getKey());
        writer.writeStringValue("label", this.getLabel());
        writer.writeDoubleValue("position", this.getPosition());
        writer.writeBooleanValue("requiresConfirmation", this.getRequiresConfirmation());
        writer.writeBooleanValue("requiresNote", this.getRequiresNote());
        writer.writeStringValue("taskId", this.getTaskId());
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
    public void setColor(@jakarta.annotation.Nullable final String value) {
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
    public void setConfirmLevel(@jakarta.annotation.Nullable final String value) {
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
    public void setIcon(@jakarta.annotation.Nullable final String value) {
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
     * Sets the position property value. The position property
     * @param value Value to set for the position property.
     */
    public void setPosition(@jakarta.annotation.Nullable final Double value) {
        this.position = value;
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
     * Sets the taskId property value. The taskId property
     * @param value Value to set for the taskId property.
     */
    public void setTaskId(@jakarta.annotation.Nullable final String value) {
        this.taskId = value;
    }
}
