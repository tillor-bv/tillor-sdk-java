package eu.tillor.sdk.generated.orgs.item.nativedevices.item;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember3 implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The closeButton property
     */
    private NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember3CloseButton closeButton;
    /**
     * The description property
     */
    private String description;
    /**
     * The hideAfterSeconds property
     */
    private Integer hideAfterSeconds;
    /**
     * The icon property
     */
    private NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember3Icon icon;
    /**
     * The id property
     */
    private String id;
    /**
     * The label property
     */
    private String label;
    /**
     * The size property
     */
    private NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember3Size size;
    /**
     * The type property
     */
    private String type;
    /**
     * The url property
     */
    private String url;
    /**
     * The visibility property
     */
    private NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember3Visibility visibility;
    /**
     * Instantiates a new {@link NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember3} and sets the default values.
     */
    public NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember3() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember3}
     */
    @jakarta.annotation.Nonnull
    public static NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember3 createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember3();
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
     * Gets the closeButton property value. The closeButton property
     * @return a {@link NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember3CloseButton}
     */
    @jakarta.annotation.Nullable
    public NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember3CloseButton getCloseButton() {
        return this.closeButton;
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(10);
        deserializerMap.put("closeButton", (n) -> { this.setCloseButton(n.getEnumValue(NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember3CloseButton::forValue)); });
        deserializerMap.put("description", (n) -> { this.setDescription(n.getStringValue()); });
        deserializerMap.put("hideAfterSeconds", (n) -> { this.setHideAfterSeconds(n.getIntegerValue()); });
        deserializerMap.put("icon", (n) -> { this.setIcon(n.getEnumValue(NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember3Icon::forValue)); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("label", (n) -> { this.setLabel(n.getStringValue()); });
        deserializerMap.put("size", (n) -> { this.setSize(n.getEnumValue(NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember3Size::forValue)); });
        deserializerMap.put("type", (n) -> { this.setType(n.getStringValue()); });
        deserializerMap.put("url", (n) -> { this.setUrl(n.getStringValue()); });
        deserializerMap.put("visibility", (n) -> { this.setVisibility(n.getEnumValue(NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember3Visibility::forValue)); });
        return deserializerMap;
    }
    /**
     * Gets the hideAfterSeconds property value. The hideAfterSeconds property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getHideAfterSeconds() {
        return this.hideAfterSeconds;
    }
    /**
     * Gets the icon property value. The icon property
     * @return a {@link NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember3Icon}
     */
    @jakarta.annotation.Nullable
    public NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember3Icon getIcon() {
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
     * Gets the size property value. The size property
     * @return a {@link NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember3Size}
     */
    @jakarta.annotation.Nullable
    public NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember3Size getSize() {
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
     * Gets the url property value. The url property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getUrl() {
        return this.url;
    }
    /**
     * Gets the visibility property value. The visibility property
     * @return a {@link NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember3Visibility}
     */
    @jakarta.annotation.Nullable
    public NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember3Visibility getVisibility() {
        return this.visibility;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeEnumValue("closeButton", this.getCloseButton());
        writer.writeStringValue("description", this.getDescription());
        writer.writeIntegerValue("hideAfterSeconds", this.getHideAfterSeconds());
        writer.writeEnumValue("icon", this.getIcon());
        writer.writeStringValue("id", this.getId());
        writer.writeStringValue("label", this.getLabel());
        writer.writeEnumValue("size", this.getSize());
        writer.writeStringValue("type", this.getType());
        writer.writeStringValue("url", this.getUrl());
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
     * Sets the closeButton property value. The closeButton property
     * @param value Value to set for the closeButton property.
     */
    public void setCloseButton(@jakarta.annotation.Nullable final NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember3CloseButton value) {
        this.closeButton = value;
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
    public void setHideAfterSeconds(@jakarta.annotation.Nullable final Integer value) {
        this.hideAfterSeconds = value;
    }
    /**
     * Sets the icon property value. The icon property
     * @param value Value to set for the icon property.
     */
    public void setIcon(@jakarta.annotation.Nullable final NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember3Icon value) {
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
     * Sets the size property value. The size property
     * @param value Value to set for the size property.
     */
    public void setSize(@jakarta.annotation.Nullable final NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember3Size value) {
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
     * Sets the url property value. The url property
     * @param value Value to set for the url property.
     */
    public void setUrl(@jakarta.annotation.Nullable final String value) {
        this.url = value;
    }
    /**
     * Sets the visibility property value. The visibility property
     * @param value Value to set for the visibility property.
     */
    public void setVisibility(@jakarta.annotation.Nullable final NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember3Visibility value) {
        this.visibility = value;
    }
}
