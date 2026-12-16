package eu.tillor.sdk.generated.account.sessions;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class SessionsMetadataMember1 implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The appVersion property
     */
    private String appVersion;
    /**
     * The batteryLevel property
     */
    private Double batteryLevel;
    /**
     * The buildNumber property
     */
    private String buildNumber;
    /**
     * The bundleId property
     */
    private String bundleId;
    /**
     * The channel property
     */
    private String channel;
    /**
     * The connectionType property
     */
    private String connectionType;
    /**
     * The device property
     */
    private String device;
    /**
     * The deviceName property
     */
    private String deviceName;
    /**
     * The environment property
     */
    private String environment;
    /**
     * The expoVersion property
     */
    private String expoVersion;
    /**
     * The installationId property
     */
    private String installationId;
    /**
     * The isApp property
     */
    private Boolean isApp;
    /**
     * The isCharging property
     */
    private Boolean isCharging;
    /**
     * The isEmulator property
     */
    private Boolean isEmulator;
    /**
     * The lastConnectionTimestamp property
     */
    private String lastConnectionTimestamp;
    /**
     * The lastUpdateTimestamp property
     */
    private String lastUpdateTimestamp;
    /**
     * The locale property
     */
    private String locale;
    /**
     * The model property
     */
    private String model;
    /**
     * The osVersion property
     */
    private String osVersion;
    /**
     * The platform property
     */
    private String platform;
    /**
     * The timeZone property
     */
    private String timeZone;
    /**
     * Instantiates a new {@link SessionsMetadataMember1} and sets the default values.
     */
    public SessionsMetadataMember1() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link SessionsMetadataMember1}
     */
    @jakarta.annotation.Nonnull
    public static SessionsMetadataMember1 createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new SessionsMetadataMember1();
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
     * Gets the appVersion property value. The appVersion property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getAppVersion() {
        return this.appVersion;
    }
    /**
     * Gets the batteryLevel property value. The batteryLevel property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getBatteryLevel() {
        return this.batteryLevel;
    }
    /**
     * Gets the buildNumber property value. The buildNumber property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getBuildNumber() {
        return this.buildNumber;
    }
    /**
     * Gets the bundleId property value. The bundleId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getBundleId() {
        return this.bundleId;
    }
    /**
     * Gets the channel property value. The channel property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getChannel() {
        return this.channel;
    }
    /**
     * Gets the connectionType property value. The connectionType property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getConnectionType() {
        return this.connectionType;
    }
    /**
     * Gets the device property value. The device property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getDevice() {
        return this.device;
    }
    /**
     * Gets the deviceName property value. The deviceName property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getDeviceName() {
        return this.deviceName;
    }
    /**
     * Gets the environment property value. The environment property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getEnvironment() {
        return this.environment;
    }
    /**
     * Gets the expoVersion property value. The expoVersion property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getExpoVersion() {
        return this.expoVersion;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(21);
        deserializerMap.put("appVersion", (n) -> { this.setAppVersion(n.getStringValue()); });
        deserializerMap.put("batteryLevel", (n) -> { this.setBatteryLevel(n.getDoubleValue()); });
        deserializerMap.put("buildNumber", (n) -> { this.setBuildNumber(n.getStringValue()); });
        deserializerMap.put("bundleId", (n) -> { this.setBundleId(n.getStringValue()); });
        deserializerMap.put("channel", (n) -> { this.setChannel(n.getStringValue()); });
        deserializerMap.put("connectionType", (n) -> { this.setConnectionType(n.getStringValue()); });
        deserializerMap.put("device", (n) -> { this.setDevice(n.getStringValue()); });
        deserializerMap.put("deviceName", (n) -> { this.setDeviceName(n.getStringValue()); });
        deserializerMap.put("environment", (n) -> { this.setEnvironment(n.getStringValue()); });
        deserializerMap.put("expoVersion", (n) -> { this.setExpoVersion(n.getStringValue()); });
        deserializerMap.put("installationId", (n) -> { this.setInstallationId(n.getStringValue()); });
        deserializerMap.put("isApp", (n) -> { this.setIsApp(n.getBooleanValue()); });
        deserializerMap.put("isCharging", (n) -> { this.setIsCharging(n.getBooleanValue()); });
        deserializerMap.put("isEmulator", (n) -> { this.setIsEmulator(n.getBooleanValue()); });
        deserializerMap.put("lastConnectionTimestamp", (n) -> { this.setLastConnectionTimestamp(n.getStringValue()); });
        deserializerMap.put("lastUpdateTimestamp", (n) -> { this.setLastUpdateTimestamp(n.getStringValue()); });
        deserializerMap.put("locale", (n) -> { this.setLocale(n.getStringValue()); });
        deserializerMap.put("model", (n) -> { this.setModel(n.getStringValue()); });
        deserializerMap.put("osVersion", (n) -> { this.setOsVersion(n.getStringValue()); });
        deserializerMap.put("platform", (n) -> { this.setPlatform(n.getStringValue()); });
        deserializerMap.put("timeZone", (n) -> { this.setTimeZone(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the installationId property value. The installationId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getInstallationId() {
        return this.installationId;
    }
    /**
     * Gets the isApp property value. The isApp property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getIsApp() {
        return this.isApp;
    }
    /**
     * Gets the isCharging property value. The isCharging property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getIsCharging() {
        return this.isCharging;
    }
    /**
     * Gets the isEmulator property value. The isEmulator property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getIsEmulator() {
        return this.isEmulator;
    }
    /**
     * Gets the lastConnectionTimestamp property value. The lastConnectionTimestamp property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getLastConnectionTimestamp() {
        return this.lastConnectionTimestamp;
    }
    /**
     * Gets the lastUpdateTimestamp property value. The lastUpdateTimestamp property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getLastUpdateTimestamp() {
        return this.lastUpdateTimestamp;
    }
    /**
     * Gets the locale property value. The locale property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getLocale() {
        return this.locale;
    }
    /**
     * Gets the model property value. The model property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getModel() {
        return this.model;
    }
    /**
     * Gets the osVersion property value. The osVersion property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getOsVersion() {
        return this.osVersion;
    }
    /**
     * Gets the platform property value. The platform property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getPlatform() {
        return this.platform;
    }
    /**
     * Gets the timeZone property value. The timeZone property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getTimeZone() {
        return this.timeZone;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("appVersion", this.getAppVersion());
        writer.writeDoubleValue("batteryLevel", this.getBatteryLevel());
        writer.writeStringValue("buildNumber", this.getBuildNumber());
        writer.writeStringValue("bundleId", this.getBundleId());
        writer.writeStringValue("channel", this.getChannel());
        writer.writeStringValue("connectionType", this.getConnectionType());
        writer.writeStringValue("device", this.getDevice());
        writer.writeStringValue("deviceName", this.getDeviceName());
        writer.writeStringValue("environment", this.getEnvironment());
        writer.writeStringValue("expoVersion", this.getExpoVersion());
        writer.writeStringValue("installationId", this.getInstallationId());
        writer.writeBooleanValue("isApp", this.getIsApp());
        writer.writeBooleanValue("isCharging", this.getIsCharging());
        writer.writeBooleanValue("isEmulator", this.getIsEmulator());
        writer.writeStringValue("lastConnectionTimestamp", this.getLastConnectionTimestamp());
        writer.writeStringValue("lastUpdateTimestamp", this.getLastUpdateTimestamp());
        writer.writeStringValue("locale", this.getLocale());
        writer.writeStringValue("model", this.getModel());
        writer.writeStringValue("osVersion", this.getOsVersion());
        writer.writeStringValue("platform", this.getPlatform());
        writer.writeStringValue("timeZone", this.getTimeZone());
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
     * Sets the appVersion property value. The appVersion property
     * @param value Value to set for the appVersion property.
     */
    public void setAppVersion(@jakarta.annotation.Nullable final String value) {
        this.appVersion = value;
    }
    /**
     * Sets the batteryLevel property value. The batteryLevel property
     * @param value Value to set for the batteryLevel property.
     */
    public void setBatteryLevel(@jakarta.annotation.Nullable final Double value) {
        this.batteryLevel = value;
    }
    /**
     * Sets the buildNumber property value. The buildNumber property
     * @param value Value to set for the buildNumber property.
     */
    public void setBuildNumber(@jakarta.annotation.Nullable final String value) {
        this.buildNumber = value;
    }
    /**
     * Sets the bundleId property value. The bundleId property
     * @param value Value to set for the bundleId property.
     */
    public void setBundleId(@jakarta.annotation.Nullable final String value) {
        this.bundleId = value;
    }
    /**
     * Sets the channel property value. The channel property
     * @param value Value to set for the channel property.
     */
    public void setChannel(@jakarta.annotation.Nullable final String value) {
        this.channel = value;
    }
    /**
     * Sets the connectionType property value. The connectionType property
     * @param value Value to set for the connectionType property.
     */
    public void setConnectionType(@jakarta.annotation.Nullable final String value) {
        this.connectionType = value;
    }
    /**
     * Sets the device property value. The device property
     * @param value Value to set for the device property.
     */
    public void setDevice(@jakarta.annotation.Nullable final String value) {
        this.device = value;
    }
    /**
     * Sets the deviceName property value. The deviceName property
     * @param value Value to set for the deviceName property.
     */
    public void setDeviceName(@jakarta.annotation.Nullable final String value) {
        this.deviceName = value;
    }
    /**
     * Sets the environment property value. The environment property
     * @param value Value to set for the environment property.
     */
    public void setEnvironment(@jakarta.annotation.Nullable final String value) {
        this.environment = value;
    }
    /**
     * Sets the expoVersion property value. The expoVersion property
     * @param value Value to set for the expoVersion property.
     */
    public void setExpoVersion(@jakarta.annotation.Nullable final String value) {
        this.expoVersion = value;
    }
    /**
     * Sets the installationId property value. The installationId property
     * @param value Value to set for the installationId property.
     */
    public void setInstallationId(@jakarta.annotation.Nullable final String value) {
        this.installationId = value;
    }
    /**
     * Sets the isApp property value. The isApp property
     * @param value Value to set for the isApp property.
     */
    public void setIsApp(@jakarta.annotation.Nullable final Boolean value) {
        this.isApp = value;
    }
    /**
     * Sets the isCharging property value. The isCharging property
     * @param value Value to set for the isCharging property.
     */
    public void setIsCharging(@jakarta.annotation.Nullable final Boolean value) {
        this.isCharging = value;
    }
    /**
     * Sets the isEmulator property value. The isEmulator property
     * @param value Value to set for the isEmulator property.
     */
    public void setIsEmulator(@jakarta.annotation.Nullable final Boolean value) {
        this.isEmulator = value;
    }
    /**
     * Sets the lastConnectionTimestamp property value. The lastConnectionTimestamp property
     * @param value Value to set for the lastConnectionTimestamp property.
     */
    public void setLastConnectionTimestamp(@jakarta.annotation.Nullable final String value) {
        this.lastConnectionTimestamp = value;
    }
    /**
     * Sets the lastUpdateTimestamp property value. The lastUpdateTimestamp property
     * @param value Value to set for the lastUpdateTimestamp property.
     */
    public void setLastUpdateTimestamp(@jakarta.annotation.Nullable final String value) {
        this.lastUpdateTimestamp = value;
    }
    /**
     * Sets the locale property value. The locale property
     * @param value Value to set for the locale property.
     */
    public void setLocale(@jakarta.annotation.Nullable final String value) {
        this.locale = value;
    }
    /**
     * Sets the model property value. The model property
     * @param value Value to set for the model property.
     */
    public void setModel(@jakarta.annotation.Nullable final String value) {
        this.model = value;
    }
    /**
     * Sets the osVersion property value. The osVersion property
     * @param value Value to set for the osVersion property.
     */
    public void setOsVersion(@jakarta.annotation.Nullable final String value) {
        this.osVersion = value;
    }
    /**
     * Sets the platform property value. The platform property
     * @param value Value to set for the platform property.
     */
    public void setPlatform(@jakarta.annotation.Nullable final String value) {
        this.platform = value;
    }
    /**
     * Sets the timeZone property value. The timeZone property
     * @param value Value to set for the timeZone property.
     */
    public void setTimeZone(@jakarta.annotation.Nullable final String value) {
        this.timeZone = value;
    }
}
