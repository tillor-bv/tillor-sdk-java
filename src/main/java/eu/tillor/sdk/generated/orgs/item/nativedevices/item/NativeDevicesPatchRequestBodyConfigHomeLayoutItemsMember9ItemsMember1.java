package eu.tillor.sdk.generated.orgs.item.nativedevices.item;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9ItemsMember1 implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The closeButton property
     */
    private NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9ItemsMember1CloseButton closeButton;
    /**
     * The description property
     */
    private String description;
    /**
     * The icon property
     */
    private NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9ItemsMember1Icon icon;
    /**
     * The id property
     */
    private String id;
    /**
     * The label property
     */
    private String label;
    /**
     * The type property
     */
    private String type;
    /**
     * The url property
     */
    private String url;
    /**
     * Instantiates a new {@link NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9ItemsMember1} and sets the default values.
     */
    public NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9ItemsMember1() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9ItemsMember1}
     */
    @jakarta.annotation.Nonnull
    public static NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9ItemsMember1 createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9ItemsMember1();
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
     * @return a {@link NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9ItemsMember1CloseButton}
     */
    @jakarta.annotation.Nullable
    public NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9ItemsMember1CloseButton getCloseButton() {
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(7);
        deserializerMap.put("closeButton", (n) -> { this.setCloseButton(n.getEnumValue(NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9ItemsMember1CloseButton::forValue)); });
        deserializerMap.put("description", (n) -> { this.setDescription(n.getStringValue()); });
        deserializerMap.put("icon", (n) -> { this.setIcon(n.getEnumValue(NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9ItemsMember1Icon::forValue)); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("label", (n) -> { this.setLabel(n.getStringValue()); });
        deserializerMap.put("type", (n) -> { this.setType(n.getStringValue()); });
        deserializerMap.put("url", (n) -> { this.setUrl(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the icon property value. The icon property
     * @return a {@link NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9ItemsMember1Icon}
     */
    @jakarta.annotation.Nullable
    public NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9ItemsMember1Icon getIcon() {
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
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeEnumValue("closeButton", this.getCloseButton());
        writer.writeStringValue("description", this.getDescription());
        writer.writeEnumValue("icon", this.getIcon());
        writer.writeStringValue("id", this.getId());
        writer.writeStringValue("label", this.getLabel());
        writer.writeStringValue("type", this.getType());
        writer.writeStringValue("url", this.getUrl());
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
    public void setCloseButton(@jakarta.annotation.Nullable final NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9ItemsMember1CloseButton value) {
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
     * Sets the icon property value. The icon property
     * @param value Value to set for the icon property.
     */
    public void setIcon(@jakarta.annotation.Nullable final NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9ItemsMember1Icon value) {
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
}
