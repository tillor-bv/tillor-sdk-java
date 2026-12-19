package eu.tillor.sdk.generated.orgs.item.nativedevices.item;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class NativeDevicesPatchRequestBody implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The alertsEnabled property
     */
    private Boolean alertsEnabled;
    /**
     * The config property
     */
    private NativeDevicesPatchRequestBodyConfig config;
    /**
     * The kind property
     */
    private NativeDevicesPatchRequestBodyKind kind;
    /**
     * The label property
     */
    private String label;
    /**
     * The settingsPinRotatedAt property
     */
    private OffsetDateTime settingsPinRotatedAt;
    /**
     * Instantiates a new {@link NativeDevicesPatchRequestBody} and sets the default values.
     */
    public NativeDevicesPatchRequestBody() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link NativeDevicesPatchRequestBody}
     */
    @jakarta.annotation.Nonnull
    public static NativeDevicesPatchRequestBody createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new NativeDevicesPatchRequestBody();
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
     * Gets the alertsEnabled property value. The alertsEnabled property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getAlertsEnabled() {
        return this.alertsEnabled;
    }
    /**
     * Gets the config property value. The config property
     * @return a {@link NativeDevicesPatchRequestBodyConfig}
     */
    @jakarta.annotation.Nullable
    public NativeDevicesPatchRequestBodyConfig getConfig() {
        return this.config;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(5);
        deserializerMap.put("alertsEnabled", (n) -> { this.setAlertsEnabled(n.getBooleanValue()); });
        deserializerMap.put("config", (n) -> { this.setConfig(n.getObjectValue(NativeDevicesPatchRequestBodyConfig::createFromDiscriminatorValue)); });
        deserializerMap.put("kind", (n) -> { this.setKind(n.getEnumValue(NativeDevicesPatchRequestBodyKind::forValue)); });
        deserializerMap.put("label", (n) -> { this.setLabel(n.getStringValue()); });
        deserializerMap.put("settingsPinRotatedAt", (n) -> { this.setSettingsPinRotatedAt(n.getOffsetDateTimeValue()); });
        return deserializerMap;
    }
    /**
     * Gets the kind property value. The kind property
     * @return a {@link NativeDevicesPatchRequestBodyKind}
     */
    @jakarta.annotation.Nullable
    public NativeDevicesPatchRequestBodyKind getKind() {
        return this.kind;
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
     * Gets the settingsPinRotatedAt property value. The settingsPinRotatedAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getSettingsPinRotatedAt() {
        return this.settingsPinRotatedAt;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeBooleanValue("alertsEnabled", this.getAlertsEnabled());
        writer.writeObjectValue("config", this.getConfig());
        writer.writeEnumValue("kind", this.getKind());
        writer.writeStringValue("label", this.getLabel());
        writer.writeOffsetDateTimeValue("settingsPinRotatedAt", this.getSettingsPinRotatedAt());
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
     * Sets the alertsEnabled property value. The alertsEnabled property
     * @param value Value to set for the alertsEnabled property.
     */
    public void setAlertsEnabled(@jakarta.annotation.Nullable final Boolean value) {
        this.alertsEnabled = value;
    }
    /**
     * Sets the config property value. The config property
     * @param value Value to set for the config property.
     */
    public void setConfig(@jakarta.annotation.Nullable final NativeDevicesPatchRequestBodyConfig value) {
        this.config = value;
    }
    /**
     * Sets the kind property value. The kind property
     * @param value Value to set for the kind property.
     */
    public void setKind(@jakarta.annotation.Nullable final NativeDevicesPatchRequestBodyKind value) {
        this.kind = value;
    }
    /**
     * Sets the label property value. The label property
     * @param value Value to set for the label property.
     */
    public void setLabel(@jakarta.annotation.Nullable final String value) {
        this.label = value;
    }
    /**
     * Sets the settingsPinRotatedAt property value. The settingsPinRotatedAt property
     * @param value Value to set for the settingsPinRotatedAt property.
     */
    public void setSettingsPinRotatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.settingsPinRotatedAt = value;
    }
}
