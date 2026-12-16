package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class NativeDeviceConfigHomeLayoutItemsAction implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The automationId property
     */
    private String automationId;
    /**
     * The confirm property
     */
    private Boolean confirm;
    /**
     * The description property
     */
    private String description;
    /**
     * The hideAfterSeconds property
     */
    private Double hideAfterSeconds;
    /**
     * The icon property
     */
    private NativeDeviceConfigHomeLayoutItemsActionIcon icon;
    /**
     * The id property
     */
    private String id;
    /**
     * The label property
     */
    private String label;
    /**
     * The requirePin property
     */
    private Boolean requirePin;
    /**
     * The size property
     */
    private NativeDeviceConfigHomeLayoutItemsActionSize size;
    /**
     * The type property
     */
    private String type;
    /**
     * The visibility property
     */
    private NativeDeviceConfigHomeLayoutItemsActionVisibility visibility;
    /**
     * Instantiates a new {@link NativeDeviceConfigHomeLayoutItemsAction} and sets the default values.
     */
    public NativeDeviceConfigHomeLayoutItemsAction() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link NativeDeviceConfigHomeLayoutItemsAction}
     */
    @jakarta.annotation.Nonnull
    public static NativeDeviceConfigHomeLayoutItemsAction createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new NativeDeviceConfigHomeLayoutItemsAction();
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
     * Gets the confirm property value. The confirm property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getConfirm() {
        return this.confirm;
    }
    /**
     * Gets the description property value. The description property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getDescription() {
        return this.description;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(11);
        deserializerMap.put("automationId", (n) -> { this.setAutomationId(n.getStringValue()); });
        deserializerMap.put("confirm", (n) -> { this.setConfirm(n.getBooleanValue()); });
        deserializerMap.put("description", (n) -> { this.setDescription(n.getStringValue()); });
        deserializerMap.put("hideAfterSeconds", (n) -> { this.setHideAfterSeconds(n.getDoubleValue()); });
        deserializerMap.put("icon", (n) -> { this.setIcon(n.getEnumValue(NativeDeviceConfigHomeLayoutItemsActionIcon::forValue)); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("label", (n) -> { this.setLabel(n.getStringValue()); });
        deserializerMap.put("requirePin", (n) -> { this.setRequirePin(n.getBooleanValue()); });
        deserializerMap.put("size", (n) -> { this.setSize(n.getEnumValue(NativeDeviceConfigHomeLayoutItemsActionSize::forValue)); });
        deserializerMap.put("type", (n) -> { this.setType(n.getStringValue()); });
        deserializerMap.put("visibility", (n) -> { this.setVisibility(n.getEnumValue(NativeDeviceConfigHomeLayoutItemsActionVisibility::forValue)); });
        return deserializerMap;
    }
    /**
     * Gets the hideAfterSeconds property value. The hideAfterSeconds property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getHideAfterSeconds() {
        return this.hideAfterSeconds;
    }
    /**
     * Gets the icon property value. The icon property
     * @return a {@link NativeDeviceConfigHomeLayoutItemsActionIcon}
     */
    @jakarta.annotation.Nullable
    public NativeDeviceConfigHomeLayoutItemsActionIcon getIcon() {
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
     * Gets the label property value. The label property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getLabel() {
        return this.label;
    }
    /**
     * Gets the requirePin property value. The requirePin property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getRequirePin() {
        return this.requirePin;
    }
    /**
     * Gets the size property value. The size property
     * @return a {@link NativeDeviceConfigHomeLayoutItemsActionSize}
     */
    @jakarta.annotation.Nullable
    public NativeDeviceConfigHomeLayoutItemsActionSize getSize() {
        return this.size;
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
     * Gets the visibility property value. The visibility property
     * @return a {@link NativeDeviceConfigHomeLayoutItemsActionVisibility}
     */
    @jakarta.annotation.Nullable
    public NativeDeviceConfigHomeLayoutItemsActionVisibility getVisibility() {
        return this.visibility;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("automationId", this.getAutomationId());
        writer.writeBooleanValue("confirm", this.getConfirm());
        writer.writeStringValue("description", this.getDescription());
        writer.writeDoubleValue("hideAfterSeconds", this.getHideAfterSeconds());
        writer.writeEnumValue("icon", this.getIcon());
        writer.writeStringValue("id", this.getId());
        writer.writeStringValue("label", this.getLabel());
        writer.writeBooleanValue("requirePin", this.getRequirePin());
        writer.writeEnumValue("size", this.getSize());
        writer.writeStringValue("type", this.getType());
        writer.writeEnumValue("visibility", this.getVisibility());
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
     * Sets the confirm property value. The confirm property
     * @param value Value to set for the confirm property.
     */
    public void setConfirm(@jakarta.annotation.Nullable final Boolean value) {
        this.confirm = value;
    }
    /**
     * Sets the description property value. The description property
     * @param value Value to set for the description property.
     */
    public void setDescription(@jakarta.annotation.Nullable final String value) {
        this.description = value;
    }
    /**
     * Sets the hideAfterSeconds property value. The hideAfterSeconds property
     * @param value Value to set for the hideAfterSeconds property.
     */
    public void setHideAfterSeconds(@jakarta.annotation.Nullable final Double value) {
        this.hideAfterSeconds = value;
    }
    /**
     * Sets the icon property value. The icon property
     * @param value Value to set for the icon property.
     */
    public void setIcon(@jakarta.annotation.Nullable final NativeDeviceConfigHomeLayoutItemsActionIcon value) {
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
     * Sets the label property value. The label property
     * @param value Value to set for the label property.
     */
    public void setLabel(@jakarta.annotation.Nullable final String value) {
        this.label = value;
    }
    /**
     * Sets the requirePin property value. The requirePin property
     * @param value Value to set for the requirePin property.
     */
    public void setRequirePin(@jakarta.annotation.Nullable final Boolean value) {
        this.requirePin = value;
    }
    /**
     * Sets the size property value. The size property
     * @param value Value to set for the size property.
     */
    public void setSize(@jakarta.annotation.Nullable final NativeDeviceConfigHomeLayoutItemsActionSize value) {
        this.size = value;
    }
    /**
     * Sets the type property value. The type property
     * @param value Value to set for the type property.
     */
    public void setType(@jakarta.annotation.Nullable final String value) {
        this.type = value;
    }
    /**
     * Sets the visibility property value. The visibility property
     * @param value Value to set for the visibility property.
     */
    public void setVisibility(@jakarta.annotation.Nullable final NativeDeviceConfigHomeLayoutItemsActionVisibility value) {
        this.visibility = value;
    }
}
