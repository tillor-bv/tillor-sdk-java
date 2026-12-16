package eu.tillor.sdk.generated.orgs.item.nativedevices.item;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class NativeDevicesGetResponseLatestNativeRelease implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The runtimeVersion property
     */
    private String runtimeVersion;
    /**
     * The versionCode property
     */
    private Double versionCode;
    /**
     * The versionName property
     */
    private String versionName;
    /**
     * Instantiates a new {@link NativeDevicesGetResponseLatestNativeRelease} and sets the default values.
     */
    public NativeDevicesGetResponseLatestNativeRelease() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link NativeDevicesGetResponseLatestNativeRelease}
     */
    @jakarta.annotation.Nonnull
    public static NativeDevicesGetResponseLatestNativeRelease createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new NativeDevicesGetResponseLatestNativeRelease();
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(3);
        deserializerMap.put("runtimeVersion", (n) -> { this.setRuntimeVersion(n.getStringValue()); });
        deserializerMap.put("versionCode", (n) -> { this.setVersionCode(n.getDoubleValue()); });
        deserializerMap.put("versionName", (n) -> { this.setVersionName(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the runtimeVersion property value. The runtimeVersion property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getRuntimeVersion() {
        return this.runtimeVersion;
    }
    /**
     * Gets the versionCode property value. The versionCode property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getVersionCode() {
        return this.versionCode;
    }
    /**
     * Gets the versionName property value. The versionName property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getVersionName() {
        return this.versionName;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("runtimeVersion", this.getRuntimeVersion());
        writer.writeDoubleValue("versionCode", this.getVersionCode());
        writer.writeStringValue("versionName", this.getVersionName());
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
     * Sets the runtimeVersion property value. The runtimeVersion property
     * @param value Value to set for the runtimeVersion property.
     */
    public void setRuntimeVersion(@jakarta.annotation.Nullable final String value) {
        this.runtimeVersion = value;
    }
    /**
     * Sets the versionCode property value. The versionCode property
     * @param value Value to set for the versionCode property.
     */
    public void setVersionCode(@jakarta.annotation.Nullable final Double value) {
        this.versionCode = value;
    }
    /**
     * Sets the versionName property value. The versionName property
     * @param value Value to set for the versionName property.
     */
    public void setVersionName(@jakarta.annotation.Nullable final String value) {
        this.versionName = value;
    }
}
