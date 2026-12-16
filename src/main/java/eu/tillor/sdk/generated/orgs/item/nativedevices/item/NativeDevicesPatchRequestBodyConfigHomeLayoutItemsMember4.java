package eu.tillor.sdk.generated.orgs.item.nativedevices.item;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember4 implements AdditionalDataHolder, Parsable {
    /**
     * The accessPointIds property
     */
    private java.util.List<String> accessPointIds;
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The hideAfterSeconds property
     */
    private Integer hideAfterSeconds;
    /**
     * The id property
     */
    private String id;
    /**
     * The size property
     */
    private String size;
    /**
     * The type property
     */
    private String type;
    /**
     * The visibility property
     */
    private NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember4Visibility visibility;
    /**
     * Instantiates a new {@link NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember4} and sets the default values.
     */
    public NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember4() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember4}
     */
    @jakarta.annotation.Nonnull
    public static NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember4 createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember4();
    }
    /**
     * Gets the accessPointIds property value. The accessPointIds property
     * @return a {@link java.util.List<String>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<String> getAccessPointIds() {
        return this.accessPointIds;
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
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(6);
        deserializerMap.put("accessPointIds", (n) -> { this.setAccessPointIds(n.getCollectionOfPrimitiveValues(String.class)); });
        deserializerMap.put("hideAfterSeconds", (n) -> { this.setHideAfterSeconds(n.getIntegerValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("size", (n) -> { this.setSize(n.getStringValue()); });
        deserializerMap.put("type", (n) -> { this.setType(n.getStringValue()); });
        deserializerMap.put("visibility", (n) -> { this.setVisibility(n.getEnumValue(NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember4Visibility::forValue)); });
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
     * Gets the id property value. The id property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getId() {
        return this.id;
    }
    /**
     * Gets the size property value. The size property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getSize() {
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
     * @return a {@link NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember4Visibility}
     */
    @jakarta.annotation.Nullable
    public NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember4Visibility getVisibility() {
        return this.visibility;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeCollectionOfPrimitiveValues("accessPointIds", this.getAccessPointIds());
        writer.writeIntegerValue("hideAfterSeconds", this.getHideAfterSeconds());
        writer.writeStringValue("id", this.getId());
        writer.writeStringValue("size", this.getSize());
        writer.writeStringValue("type", this.getType());
        writer.writeEnumValue("visibility", this.getVisibility());
        writer.writeAdditionalData(eu.tillor.sdk.internal.Json.nodeValues(this.getAdditionalData()));
    }
    /**
     * Sets the accessPointIds property value. The accessPointIds property
     * @param value Value to set for the accessPointIds property.
     */
    public void setAccessPointIds(@jakarta.annotation.Nullable final java.util.List<String> value) {
        this.accessPointIds = value;
    }
    /**
     * Sets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @param value Value to set for the AdditionalData property.
     */
    public void setAdditionalData(@jakarta.annotation.Nullable final Map<String, Object> value) {
        this.additionalData = value;
    }
    /**
     * Sets the hideAfterSeconds property value. The hideAfterSeconds property
     * @param value Value to set for the hideAfterSeconds property.
     */
    public void setHideAfterSeconds(@jakarta.annotation.Nullable final Integer value) {
        this.hideAfterSeconds = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the size property value. The size property
     * @param value Value to set for the size property.
     */
    public void setSize(@jakarta.annotation.Nullable final String value) {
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
    public void setVisibility(@jakarta.annotation.Nullable final NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember4Visibility value) {
        this.visibility = value;
    }
}
