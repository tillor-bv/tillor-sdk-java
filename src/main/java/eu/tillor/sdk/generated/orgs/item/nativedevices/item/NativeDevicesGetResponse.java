package eu.tillor.sdk.generated.orgs.item.nativedevices.item;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import eu.tillor.sdk.generated.models.NativeDeviceConfig;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class NativeDevicesGetResponse implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The alertsEnabled property
     */
    private Boolean alertsEnabled;
    /**
     * The appVersion property
     */
    private String appVersion;
    /**
     * The batteryLevel property
     */
    private Double batteryLevel;
    /**
     * The batteryLowAlertedAt property
     */
    private OffsetDateTime batteryLowAlertedAt;
    /**
     * The buildNumber property
     */
    private String buildNumber;
    /**
     * The channel property
     */
    private String channel;
    /**
     * The config property
     */
    private NativeDeviceConfig config;
    /**
     * The connectionType property
     */
    private String connectionType;
    /**
     * The createdAt property
     */
    private OffsetDateTime createdAt;
    /**
     * The deviceLocale property
     */
    private String deviceLocale;
    /**
     * The deviceName property
     */
    private String deviceName;
    /**
     * The freeStorageMb property
     */
    private Double freeStorageMb;
    /**
     * The hasSettingsPin property
     */
    private Boolean hasSettingsPin;
    /**
     * The id property
     */
    private String id;
    /**
     * The installationId property
     */
    private String installationId;
    /**
     * The isCharging property
     */
    private Boolean isCharging;
    /**
     * The kind property
     */
    private NativeDevicesGetResponseKind kind;
    /**
     * The kioskBootedAt property
     */
    private OffsetDateTime kioskBootedAt;
    /**
     * The kioskBootReceivedAt property
     */
    private OffsetDateTime kioskBootReceivedAt;
    /**
     * The kioskBootReceivedThisBoot property
     */
    private Boolean kioskBootReceivedThisBoot;
    /**
     * The kioskDefaultLauncher property
     */
    private Boolean kioskDefaultLauncher;
    /**
     * The kioskDeviceOwner property
     */
    private Boolean kioskDeviceOwner;
    /**
     * The kioskHiddenLaunchers property
     */
    private Double kioskHiddenLaunchers;
    /**
     * The kioskHomeGuardTripped property
     */
    private String kioskHomeGuardTripped;
    /**
     * The kioskHomePackage property
     */
    private String kioskHomePackage;
    /**
     * The kioskLauncherEnabled property
     */
    private Boolean kioskLauncherEnabled;
    /**
     * The kioskLocked property
     */
    private Boolean kioskLocked;
    /**
     * The kioskScreenLockSet property
     */
    private Boolean kioskScreenLockSet;
    /**
     * The label property
     */
    private String label;
    /**
     * The lastHeartbeatAt property
     */
    private OffsetDateTime lastHeartbeatAt;
    /**
     * The lastUpdateAt property
     */
    private OffsetDateTime lastUpdateAt;
    /**
     * The latestNativeRelease property
     */
    private NativeDevicesGetResponseLatestNativeRelease latestNativeRelease;
    /**
     * The model property
     */
    private String model;
    /**
     * The nativeUpdateAlertedAt property
     */
    private OffsetDateTime nativeUpdateAlertedAt;
    /**
     * The nativeUpdateAvailableVersionCode property
     */
    private Double nativeUpdateAvailableVersionCode;
    /**
     * The nativeUpdateNeeded property
     */
    private Boolean nativeUpdateNeeded;
    /**
     * The nativeUpdateRolloutSends property
     */
    private Double nativeUpdateRolloutSends;
    /**
     * The nativeUpdateRolloutSentAt property
     */
    private OffsetDateTime nativeUpdateRolloutSentAt;
    /**
     * The nativeUpdateRolloutVersionCode property
     */
    private Double nativeUpdateRolloutVersionCode;
    /**
     * The nativeUpdateStatus property
     */
    private String nativeUpdateStatus;
    /**
     * The nativeUpdateStrandedSince property
     */
    private OffsetDateTime nativeUpdateStrandedSince;
    /**
     * The offlineAlertedAt property
     */
    private OffsetDateTime offlineAlertedAt;
    /**
     * The organizationId property
     */
    private String organizationId;
    /**
     * The osVersion property
     */
    private String osVersion;
    /**
     * The platform property
     */
    private String platform;
    /**
     * The registeredByUserId property
     */
    private String registeredByUserId;
    /**
     * The reportingAccountBoundAt property
     */
    private OffsetDateTime reportingAccountBoundAt;
    /**
     * The reportingAccountStatus property
     */
    private NativeDevicesGetResponseReportingAccountStatus reportingAccountStatus;
    /**
     * The runtimeVersion property
     */
    private String runtimeVersion;
    /**
     * The screenAsleep property
     */
    private Boolean screenAsleep;
    /**
     * The screenshotAt property
     */
    private OffsetDateTime screenshotAt;
    /**
     * The settingsPinRotatedAt property
     */
    private OffsetDateTime settingsPinRotatedAt;
    /**
     * The sleepWindows property
     */
    private java.util.List<NativeDevicesGetResponseSleepWindows> sleepWindows;
    /**
     * The supportsScreenshot property
     */
    private Boolean supportsScreenshot;
    /**
     * The timeZone property
     */
    private String timeZone;
    /**
     * The updateCheckedAt property
     */
    private OffsetDateTime updateCheckedAt;
    /**
     * The updatedAt property
     */
    private OffsetDateTime updatedAt;
    /**
     * The updateError property
     */
    private String updateError;
    /**
     * Instantiates a new {@link NativeDevicesGetResponse} and sets the default values.
     */
    public NativeDevicesGetResponse() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link NativeDevicesGetResponse}
     */
    @jakarta.annotation.Nonnull
    public static NativeDevicesGetResponse createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new NativeDevicesGetResponse();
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
     * Gets the batteryLowAlertedAt property value. The batteryLowAlertedAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getBatteryLowAlertedAt() {
        return this.batteryLowAlertedAt;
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
     * Gets the channel property value. The channel property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getChannel() {
        return this.channel;
    }
    /**
     * Gets the config property value. The config property
     * @return a {@link NativeDeviceConfig}
     */
    @jakarta.annotation.Nullable
    public NativeDeviceConfig getConfig() {
        return this.config;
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
     * Gets the createdAt property value. The createdAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getCreatedAt() {
        return this.createdAt;
    }
    /**
     * Gets the deviceLocale property value. The deviceLocale property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getDeviceLocale() {
        return this.deviceLocale;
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
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(58);
        deserializerMap.put("alertsEnabled", (n) -> { this.setAlertsEnabled(n.getBooleanValue()); });
        deserializerMap.put("appVersion", (n) -> { this.setAppVersion(n.getStringValue()); });
        deserializerMap.put("batteryLevel", (n) -> { this.setBatteryLevel(n.getDoubleValue()); });
        deserializerMap.put("batteryLowAlertedAt", (n) -> { this.setBatteryLowAlertedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("buildNumber", (n) -> { this.setBuildNumber(n.getStringValue()); });
        deserializerMap.put("channel", (n) -> { this.setChannel(n.getStringValue()); });
        deserializerMap.put("config", (n) -> { this.setConfig(n.getObjectValue(NativeDeviceConfig::createFromDiscriminatorValue)); });
        deserializerMap.put("connectionType", (n) -> { this.setConnectionType(n.getStringValue()); });
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("deviceLocale", (n) -> { this.setDeviceLocale(n.getStringValue()); });
        deserializerMap.put("deviceName", (n) -> { this.setDeviceName(n.getStringValue()); });
        deserializerMap.put("freeStorageMb", (n) -> { this.setFreeStorageMb(n.getDoubleValue()); });
        deserializerMap.put("hasSettingsPin", (n) -> { this.setHasSettingsPin(n.getBooleanValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("installationId", (n) -> { this.setInstallationId(n.getStringValue()); });
        deserializerMap.put("isCharging", (n) -> { this.setIsCharging(n.getBooleanValue()); });
        deserializerMap.put("kind", (n) -> { this.setKind(n.getEnumValue(NativeDevicesGetResponseKind::forValue)); });
        deserializerMap.put("kioskBootReceivedAt", (n) -> { this.setKioskBootReceivedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("kioskBootReceivedThisBoot", (n) -> { this.setKioskBootReceivedThisBoot(n.getBooleanValue()); });
        deserializerMap.put("kioskBootedAt", (n) -> { this.setKioskBootedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("kioskDefaultLauncher", (n) -> { this.setKioskDefaultLauncher(n.getBooleanValue()); });
        deserializerMap.put("kioskDeviceOwner", (n) -> { this.setKioskDeviceOwner(n.getBooleanValue()); });
        deserializerMap.put("kioskHiddenLaunchers", (n) -> { this.setKioskHiddenLaunchers(n.getDoubleValue()); });
        deserializerMap.put("kioskHomeGuardTripped", (n) -> { this.setKioskHomeGuardTripped(n.getStringValue()); });
        deserializerMap.put("kioskHomePackage", (n) -> { this.setKioskHomePackage(n.getStringValue()); });
        deserializerMap.put("kioskLauncherEnabled", (n) -> { this.setKioskLauncherEnabled(n.getBooleanValue()); });
        deserializerMap.put("kioskLocked", (n) -> { this.setKioskLocked(n.getBooleanValue()); });
        deserializerMap.put("kioskScreenLockSet", (n) -> { this.setKioskScreenLockSet(n.getBooleanValue()); });
        deserializerMap.put("label", (n) -> { this.setLabel(n.getStringValue()); });
        deserializerMap.put("lastHeartbeatAt", (n) -> { this.setLastHeartbeatAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("lastUpdateAt", (n) -> { this.setLastUpdateAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("latestNativeRelease", (n) -> { this.setLatestNativeRelease(n.getObjectValue(NativeDevicesGetResponseLatestNativeRelease::createFromDiscriminatorValue)); });
        deserializerMap.put("model", (n) -> { this.setModel(n.getStringValue()); });
        deserializerMap.put("nativeUpdateAlertedAt", (n) -> { this.setNativeUpdateAlertedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("nativeUpdateAvailableVersionCode", (n) -> { this.setNativeUpdateAvailableVersionCode(n.getDoubleValue()); });
        deserializerMap.put("nativeUpdateNeeded", (n) -> { this.setNativeUpdateNeeded(n.getBooleanValue()); });
        deserializerMap.put("nativeUpdateRolloutSends", (n) -> { this.setNativeUpdateRolloutSends(n.getDoubleValue()); });
        deserializerMap.put("nativeUpdateRolloutSentAt", (n) -> { this.setNativeUpdateRolloutSentAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("nativeUpdateRolloutVersionCode", (n) -> { this.setNativeUpdateRolloutVersionCode(n.getDoubleValue()); });
        deserializerMap.put("nativeUpdateStatus", (n) -> { this.setNativeUpdateStatus(n.getStringValue()); });
        deserializerMap.put("nativeUpdateStrandedSince", (n) -> { this.setNativeUpdateStrandedSince(n.getOffsetDateTimeValue()); });
        deserializerMap.put("offlineAlertedAt", (n) -> { this.setOfflineAlertedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("organizationId", (n) -> { this.setOrganizationId(n.getStringValue()); });
        deserializerMap.put("osVersion", (n) -> { this.setOsVersion(n.getStringValue()); });
        deserializerMap.put("platform", (n) -> { this.setPlatform(n.getStringValue()); });
        deserializerMap.put("registeredByUserId", (n) -> { this.setRegisteredByUserId(n.getStringValue()); });
        deserializerMap.put("reportingAccountBoundAt", (n) -> { this.setReportingAccountBoundAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("reportingAccountStatus", (n) -> { this.setReportingAccountStatus(n.getEnumValue(NativeDevicesGetResponseReportingAccountStatus::forValue)); });
        deserializerMap.put("runtimeVersion", (n) -> { this.setRuntimeVersion(n.getStringValue()); });
        deserializerMap.put("screenAsleep", (n) -> { this.setScreenAsleep(n.getBooleanValue()); });
        deserializerMap.put("screenshotAt", (n) -> { this.setScreenshotAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("settingsPinRotatedAt", (n) -> { this.setSettingsPinRotatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("sleepWindows", (n) -> { this.setSleepWindows(n.getCollectionOfObjectValues(NativeDevicesGetResponseSleepWindows::createFromDiscriminatorValue)); });
        deserializerMap.put("supportsScreenshot", (n) -> { this.setSupportsScreenshot(n.getBooleanValue()); });
        deserializerMap.put("timeZone", (n) -> { this.setTimeZone(n.getStringValue()); });
        deserializerMap.put("updateCheckedAt", (n) -> { this.setUpdateCheckedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("updateError", (n) -> { this.setUpdateError(n.getStringValue()); });
        deserializerMap.put("updatedAt", (n) -> { this.setUpdatedAt(n.getOffsetDateTimeValue()); });
        return deserializerMap;
    }
    /**
     * Gets the freeStorageMb property value. The freeStorageMb property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getFreeStorageMb() {
        return this.freeStorageMb;
    }
    /**
     * Gets the hasSettingsPin property value. The hasSettingsPin property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getHasSettingsPin() {
        return this.hasSettingsPin;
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
     * Gets the installationId property value. The installationId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getInstallationId() {
        return this.installationId;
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
     * Gets the kind property value. The kind property
     * @return a {@link NativeDevicesGetResponseKind}
     */
    @jakarta.annotation.Nullable
    public NativeDevicesGetResponseKind getKind() {
        return this.kind;
    }
    /**
     * Gets the kioskBootedAt property value. The kioskBootedAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getKioskBootedAt() {
        return this.kioskBootedAt;
    }
    /**
     * Gets the kioskBootReceivedAt property value. The kioskBootReceivedAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getKioskBootReceivedAt() {
        return this.kioskBootReceivedAt;
    }
    /**
     * Gets the kioskBootReceivedThisBoot property value. The kioskBootReceivedThisBoot property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getKioskBootReceivedThisBoot() {
        return this.kioskBootReceivedThisBoot;
    }
    /**
     * Gets the kioskDefaultLauncher property value. The kioskDefaultLauncher property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getKioskDefaultLauncher() {
        return this.kioskDefaultLauncher;
    }
    /**
     * Gets the kioskDeviceOwner property value. The kioskDeviceOwner property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getKioskDeviceOwner() {
        return this.kioskDeviceOwner;
    }
    /**
     * Gets the kioskHiddenLaunchers property value. The kioskHiddenLaunchers property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getKioskHiddenLaunchers() {
        return this.kioskHiddenLaunchers;
    }
    /**
     * Gets the kioskHomeGuardTripped property value. The kioskHomeGuardTripped property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getKioskHomeGuardTripped() {
        return this.kioskHomeGuardTripped;
    }
    /**
     * Gets the kioskHomePackage property value. The kioskHomePackage property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getKioskHomePackage() {
        return this.kioskHomePackage;
    }
    /**
     * Gets the kioskLauncherEnabled property value. The kioskLauncherEnabled property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getKioskLauncherEnabled() {
        return this.kioskLauncherEnabled;
    }
    /**
     * Gets the kioskLocked property value. The kioskLocked property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getKioskLocked() {
        return this.kioskLocked;
    }
    /**
     * Gets the kioskScreenLockSet property value. The kioskScreenLockSet property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getKioskScreenLockSet() {
        return this.kioskScreenLockSet;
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
     * Gets the lastHeartbeatAt property value. The lastHeartbeatAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getLastHeartbeatAt() {
        return this.lastHeartbeatAt;
    }
    /**
     * Gets the lastUpdateAt property value. The lastUpdateAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getLastUpdateAt() {
        return this.lastUpdateAt;
    }
    /**
     * Gets the latestNativeRelease property value. The latestNativeRelease property
     * @return a {@link NativeDevicesGetResponseLatestNativeRelease}
     */
    @jakarta.annotation.Nullable
    public NativeDevicesGetResponseLatestNativeRelease getLatestNativeRelease() {
        return this.latestNativeRelease;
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
     * Gets the nativeUpdateAlertedAt property value. The nativeUpdateAlertedAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getNativeUpdateAlertedAt() {
        return this.nativeUpdateAlertedAt;
    }
    /**
     * Gets the nativeUpdateAvailableVersionCode property value. The nativeUpdateAvailableVersionCode property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getNativeUpdateAvailableVersionCode() {
        return this.nativeUpdateAvailableVersionCode;
    }
    /**
     * Gets the nativeUpdateNeeded property value. The nativeUpdateNeeded property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getNativeUpdateNeeded() {
        return this.nativeUpdateNeeded;
    }
    /**
     * Gets the nativeUpdateRolloutSends property value. The nativeUpdateRolloutSends property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getNativeUpdateRolloutSends() {
        return this.nativeUpdateRolloutSends;
    }
    /**
     * Gets the nativeUpdateRolloutSentAt property value. The nativeUpdateRolloutSentAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getNativeUpdateRolloutSentAt() {
        return this.nativeUpdateRolloutSentAt;
    }
    /**
     * Gets the nativeUpdateRolloutVersionCode property value. The nativeUpdateRolloutVersionCode property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getNativeUpdateRolloutVersionCode() {
        return this.nativeUpdateRolloutVersionCode;
    }
    /**
     * Gets the nativeUpdateStatus property value. The nativeUpdateStatus property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getNativeUpdateStatus() {
        return this.nativeUpdateStatus;
    }
    /**
     * Gets the nativeUpdateStrandedSince property value. The nativeUpdateStrandedSince property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getNativeUpdateStrandedSince() {
        return this.nativeUpdateStrandedSince;
    }
    /**
     * Gets the offlineAlertedAt property value. The offlineAlertedAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getOfflineAlertedAt() {
        return this.offlineAlertedAt;
    }
    /**
     * Gets the organizationId property value. The organizationId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getOrganizationId() {
        return this.organizationId;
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
     * Gets the registeredByUserId property value. The registeredByUserId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getRegisteredByUserId() {
        return this.registeredByUserId;
    }
    /**
     * Gets the reportingAccountBoundAt property value. The reportingAccountBoundAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getReportingAccountBoundAt() {
        return this.reportingAccountBoundAt;
    }
    /**
     * Gets the reportingAccountStatus property value. The reportingAccountStatus property
     * @return a {@link NativeDevicesGetResponseReportingAccountStatus}
     */
    @jakarta.annotation.Nullable
    public NativeDevicesGetResponseReportingAccountStatus getReportingAccountStatus() {
        return this.reportingAccountStatus;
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
     * Gets the screenAsleep property value. The screenAsleep property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getScreenAsleep() {
        return this.screenAsleep;
    }
    /**
     * Gets the screenshotAt property value. The screenshotAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getScreenshotAt() {
        return this.screenshotAt;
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
     * Gets the sleepWindows property value. The sleepWindows property
     * @return a {@link java.util.List<NativeDevicesGetResponseSleepWindows>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<NativeDevicesGetResponseSleepWindows> getSleepWindows() {
        return this.sleepWindows;
    }
    /**
     * Gets the supportsScreenshot property value. The supportsScreenshot property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getSupportsScreenshot() {
        return this.supportsScreenshot;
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
     * Gets the updateCheckedAt property value. The updateCheckedAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getUpdateCheckedAt() {
        return this.updateCheckedAt;
    }
    /**
     * Gets the updatedAt property value. The updatedAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getUpdatedAt() {
        return this.updatedAt;
    }
    /**
     * Gets the updateError property value. The updateError property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getUpdateError() {
        return this.updateError;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeBooleanValue("alertsEnabled", this.getAlertsEnabled());
        writer.writeStringValue("appVersion", this.getAppVersion());
        writer.writeDoubleValue("batteryLevel", this.getBatteryLevel());
        writer.writeOffsetDateTimeValue("batteryLowAlertedAt", this.getBatteryLowAlertedAt());
        writer.writeStringValue("buildNumber", this.getBuildNumber());
        writer.writeStringValue("channel", this.getChannel());
        writer.writeObjectValue("config", this.getConfig());
        writer.writeStringValue("connectionType", this.getConnectionType());
        writer.writeOffsetDateTimeValue("createdAt", this.getCreatedAt());
        writer.writeStringValue("deviceLocale", this.getDeviceLocale());
        writer.writeStringValue("deviceName", this.getDeviceName());
        writer.writeDoubleValue("freeStorageMb", this.getFreeStorageMb());
        writer.writeBooleanValue("hasSettingsPin", this.getHasSettingsPin());
        writer.writeStringValue("id", this.getId());
        writer.writeStringValue("installationId", this.getInstallationId());
        writer.writeBooleanValue("isCharging", this.getIsCharging());
        writer.writeEnumValue("kind", this.getKind());
        writer.writeOffsetDateTimeValue("kioskBootedAt", this.getKioskBootedAt());
        writer.writeOffsetDateTimeValue("kioskBootReceivedAt", this.getKioskBootReceivedAt());
        writer.writeBooleanValue("kioskBootReceivedThisBoot", this.getKioskBootReceivedThisBoot());
        writer.writeBooleanValue("kioskDefaultLauncher", this.getKioskDefaultLauncher());
        writer.writeBooleanValue("kioskDeviceOwner", this.getKioskDeviceOwner());
        writer.writeDoubleValue("kioskHiddenLaunchers", this.getKioskHiddenLaunchers());
        writer.writeStringValue("kioskHomeGuardTripped", this.getKioskHomeGuardTripped());
        writer.writeStringValue("kioskHomePackage", this.getKioskHomePackage());
        writer.writeBooleanValue("kioskLauncherEnabled", this.getKioskLauncherEnabled());
        writer.writeBooleanValue("kioskLocked", this.getKioskLocked());
        writer.writeBooleanValue("kioskScreenLockSet", this.getKioskScreenLockSet());
        writer.writeStringValue("label", this.getLabel());
        writer.writeOffsetDateTimeValue("lastHeartbeatAt", this.getLastHeartbeatAt());
        writer.writeOffsetDateTimeValue("lastUpdateAt", this.getLastUpdateAt());
        writer.writeObjectValue("latestNativeRelease", this.getLatestNativeRelease());
        writer.writeStringValue("model", this.getModel());
        writer.writeOffsetDateTimeValue("nativeUpdateAlertedAt", this.getNativeUpdateAlertedAt());
        writer.writeDoubleValue("nativeUpdateAvailableVersionCode", this.getNativeUpdateAvailableVersionCode());
        writer.writeBooleanValue("nativeUpdateNeeded", this.getNativeUpdateNeeded());
        writer.writeDoubleValue("nativeUpdateRolloutSends", this.getNativeUpdateRolloutSends());
        writer.writeOffsetDateTimeValue("nativeUpdateRolloutSentAt", this.getNativeUpdateRolloutSentAt());
        writer.writeDoubleValue("nativeUpdateRolloutVersionCode", this.getNativeUpdateRolloutVersionCode());
        writer.writeStringValue("nativeUpdateStatus", this.getNativeUpdateStatus());
        writer.writeOffsetDateTimeValue("nativeUpdateStrandedSince", this.getNativeUpdateStrandedSince());
        writer.writeOffsetDateTimeValue("offlineAlertedAt", this.getOfflineAlertedAt());
        writer.writeStringValue("organizationId", this.getOrganizationId());
        writer.writeStringValue("osVersion", this.getOsVersion());
        writer.writeStringValue("platform", this.getPlatform());
        writer.writeStringValue("registeredByUserId", this.getRegisteredByUserId());
        writer.writeOffsetDateTimeValue("reportingAccountBoundAt", this.getReportingAccountBoundAt());
        writer.writeEnumValue("reportingAccountStatus", this.getReportingAccountStatus());
        writer.writeStringValue("runtimeVersion", this.getRuntimeVersion());
        writer.writeBooleanValue("screenAsleep", this.getScreenAsleep());
        writer.writeOffsetDateTimeValue("screenshotAt", this.getScreenshotAt());
        writer.writeOffsetDateTimeValue("settingsPinRotatedAt", this.getSettingsPinRotatedAt());
        writer.writeCollectionOfObjectValues("sleepWindows", this.getSleepWindows());
        writer.writeBooleanValue("supportsScreenshot", this.getSupportsScreenshot());
        writer.writeStringValue("timeZone", this.getTimeZone());
        writer.writeOffsetDateTimeValue("updateCheckedAt", this.getUpdateCheckedAt());
        writer.writeOffsetDateTimeValue("updatedAt", this.getUpdatedAt());
        writer.writeStringValue("updateError", this.getUpdateError());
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
     * Sets the batteryLowAlertedAt property value. The batteryLowAlertedAt property
     * @param value Value to set for the batteryLowAlertedAt property.
     */
    public void setBatteryLowAlertedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.batteryLowAlertedAt = value;
    }
    /**
     * Sets the buildNumber property value. The buildNumber property
     * @param value Value to set for the buildNumber property.
     */
    public void setBuildNumber(@jakarta.annotation.Nullable final String value) {
        this.buildNumber = value;
    }
    /**
     * Sets the channel property value. The channel property
     * @param value Value to set for the channel property.
     */
    public void setChannel(@jakarta.annotation.Nullable final String value) {
        this.channel = value;
    }
    /**
     * Sets the config property value. The config property
     * @param value Value to set for the config property.
     */
    public void setConfig(@jakarta.annotation.Nullable final NativeDeviceConfig value) {
        this.config = value;
    }
    /**
     * Sets the connectionType property value. The connectionType property
     * @param value Value to set for the connectionType property.
     */
    public void setConnectionType(@jakarta.annotation.Nullable final String value) {
        this.connectionType = value;
    }
    /**
     * Sets the createdAt property value. The createdAt property
     * @param value Value to set for the createdAt property.
     */
    public void setCreatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.createdAt = value;
    }
    /**
     * Sets the deviceLocale property value. The deviceLocale property
     * @param value Value to set for the deviceLocale property.
     */
    public void setDeviceLocale(@jakarta.annotation.Nullable final String value) {
        this.deviceLocale = value;
    }
    /**
     * Sets the deviceName property value. The deviceName property
     * @param value Value to set for the deviceName property.
     */
    public void setDeviceName(@jakarta.annotation.Nullable final String value) {
        this.deviceName = value;
    }
    /**
     * Sets the freeStorageMb property value. The freeStorageMb property
     * @param value Value to set for the freeStorageMb property.
     */
    public void setFreeStorageMb(@jakarta.annotation.Nullable final Double value) {
        this.freeStorageMb = value;
    }
    /**
     * Sets the hasSettingsPin property value. The hasSettingsPin property
     * @param value Value to set for the hasSettingsPin property.
     */
    public void setHasSettingsPin(@jakarta.annotation.Nullable final Boolean value) {
        this.hasSettingsPin = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the installationId property value. The installationId property
     * @param value Value to set for the installationId property.
     */
    public void setInstallationId(@jakarta.annotation.Nullable final String value) {
        this.installationId = value;
    }
    /**
     * Sets the isCharging property value. The isCharging property
     * @param value Value to set for the isCharging property.
     */
    public void setIsCharging(@jakarta.annotation.Nullable final Boolean value) {
        this.isCharging = value;
    }
    /**
     * Sets the kind property value. The kind property
     * @param value Value to set for the kind property.
     */
    public void setKind(@jakarta.annotation.Nullable final NativeDevicesGetResponseKind value) {
        this.kind = value;
    }
    /**
     * Sets the kioskBootedAt property value. The kioskBootedAt property
     * @param value Value to set for the kioskBootedAt property.
     */
    public void setKioskBootedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.kioskBootedAt = value;
    }
    /**
     * Sets the kioskBootReceivedAt property value. The kioskBootReceivedAt property
     * @param value Value to set for the kioskBootReceivedAt property.
     */
    public void setKioskBootReceivedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.kioskBootReceivedAt = value;
    }
    /**
     * Sets the kioskBootReceivedThisBoot property value. The kioskBootReceivedThisBoot property
     * @param value Value to set for the kioskBootReceivedThisBoot property.
     */
    public void setKioskBootReceivedThisBoot(@jakarta.annotation.Nullable final Boolean value) {
        this.kioskBootReceivedThisBoot = value;
    }
    /**
     * Sets the kioskDefaultLauncher property value. The kioskDefaultLauncher property
     * @param value Value to set for the kioskDefaultLauncher property.
     */
    public void setKioskDefaultLauncher(@jakarta.annotation.Nullable final Boolean value) {
        this.kioskDefaultLauncher = value;
    }
    /**
     * Sets the kioskDeviceOwner property value. The kioskDeviceOwner property
     * @param value Value to set for the kioskDeviceOwner property.
     */
    public void setKioskDeviceOwner(@jakarta.annotation.Nullable final Boolean value) {
        this.kioskDeviceOwner = value;
    }
    /**
     * Sets the kioskHiddenLaunchers property value. The kioskHiddenLaunchers property
     * @param value Value to set for the kioskHiddenLaunchers property.
     */
    public void setKioskHiddenLaunchers(@jakarta.annotation.Nullable final Double value) {
        this.kioskHiddenLaunchers = value;
    }
    /**
     * Sets the kioskHomeGuardTripped property value. The kioskHomeGuardTripped property
     * @param value Value to set for the kioskHomeGuardTripped property.
     */
    public void setKioskHomeGuardTripped(@jakarta.annotation.Nullable final String value) {
        this.kioskHomeGuardTripped = value;
    }
    /**
     * Sets the kioskHomePackage property value. The kioskHomePackage property
     * @param value Value to set for the kioskHomePackage property.
     */
    public void setKioskHomePackage(@jakarta.annotation.Nullable final String value) {
        this.kioskHomePackage = value;
    }
    /**
     * Sets the kioskLauncherEnabled property value. The kioskLauncherEnabled property
     * @param value Value to set for the kioskLauncherEnabled property.
     */
    public void setKioskLauncherEnabled(@jakarta.annotation.Nullable final Boolean value) {
        this.kioskLauncherEnabled = value;
    }
    /**
     * Sets the kioskLocked property value. The kioskLocked property
     * @param value Value to set for the kioskLocked property.
     */
    public void setKioskLocked(@jakarta.annotation.Nullable final Boolean value) {
        this.kioskLocked = value;
    }
    /**
     * Sets the kioskScreenLockSet property value. The kioskScreenLockSet property
     * @param value Value to set for the kioskScreenLockSet property.
     */
    public void setKioskScreenLockSet(@jakarta.annotation.Nullable final Boolean value) {
        this.kioskScreenLockSet = value;
    }
    /**
     * Sets the label property value. The label property
     * @param value Value to set for the label property.
     */
    public void setLabel(@jakarta.annotation.Nullable final String value) {
        this.label = value;
    }
    /**
     * Sets the lastHeartbeatAt property value. The lastHeartbeatAt property
     * @param value Value to set for the lastHeartbeatAt property.
     */
    public void setLastHeartbeatAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.lastHeartbeatAt = value;
    }
    /**
     * Sets the lastUpdateAt property value. The lastUpdateAt property
     * @param value Value to set for the lastUpdateAt property.
     */
    public void setLastUpdateAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.lastUpdateAt = value;
    }
    /**
     * Sets the latestNativeRelease property value. The latestNativeRelease property
     * @param value Value to set for the latestNativeRelease property.
     */
    public void setLatestNativeRelease(@jakarta.annotation.Nullable final NativeDevicesGetResponseLatestNativeRelease value) {
        this.latestNativeRelease = value;
    }
    /**
     * Sets the model property value. The model property
     * @param value Value to set for the model property.
     */
    public void setModel(@jakarta.annotation.Nullable final String value) {
        this.model = value;
    }
    /**
     * Sets the nativeUpdateAlertedAt property value. The nativeUpdateAlertedAt property
     * @param value Value to set for the nativeUpdateAlertedAt property.
     */
    public void setNativeUpdateAlertedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.nativeUpdateAlertedAt = value;
    }
    /**
     * Sets the nativeUpdateAvailableVersionCode property value. The nativeUpdateAvailableVersionCode property
     * @param value Value to set for the nativeUpdateAvailableVersionCode property.
     */
    public void setNativeUpdateAvailableVersionCode(@jakarta.annotation.Nullable final Double value) {
        this.nativeUpdateAvailableVersionCode = value;
    }
    /**
     * Sets the nativeUpdateNeeded property value. The nativeUpdateNeeded property
     * @param value Value to set for the nativeUpdateNeeded property.
     */
    public void setNativeUpdateNeeded(@jakarta.annotation.Nullable final Boolean value) {
        this.nativeUpdateNeeded = value;
    }
    /**
     * Sets the nativeUpdateRolloutSends property value. The nativeUpdateRolloutSends property
     * @param value Value to set for the nativeUpdateRolloutSends property.
     */
    public void setNativeUpdateRolloutSends(@jakarta.annotation.Nullable final Double value) {
        this.nativeUpdateRolloutSends = value;
    }
    /**
     * Sets the nativeUpdateRolloutSentAt property value. The nativeUpdateRolloutSentAt property
     * @param value Value to set for the nativeUpdateRolloutSentAt property.
     */
    public void setNativeUpdateRolloutSentAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.nativeUpdateRolloutSentAt = value;
    }
    /**
     * Sets the nativeUpdateRolloutVersionCode property value. The nativeUpdateRolloutVersionCode property
     * @param value Value to set for the nativeUpdateRolloutVersionCode property.
     */
    public void setNativeUpdateRolloutVersionCode(@jakarta.annotation.Nullable final Double value) {
        this.nativeUpdateRolloutVersionCode = value;
    }
    /**
     * Sets the nativeUpdateStatus property value. The nativeUpdateStatus property
     * @param value Value to set for the nativeUpdateStatus property.
     */
    public void setNativeUpdateStatus(@jakarta.annotation.Nullable final String value) {
        this.nativeUpdateStatus = value;
    }
    /**
     * Sets the nativeUpdateStrandedSince property value. The nativeUpdateStrandedSince property
     * @param value Value to set for the nativeUpdateStrandedSince property.
     */
    public void setNativeUpdateStrandedSince(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.nativeUpdateStrandedSince = value;
    }
    /**
     * Sets the offlineAlertedAt property value. The offlineAlertedAt property
     * @param value Value to set for the offlineAlertedAt property.
     */
    public void setOfflineAlertedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.offlineAlertedAt = value;
    }
    /**
     * Sets the organizationId property value. The organizationId property
     * @param value Value to set for the organizationId property.
     */
    public void setOrganizationId(@jakarta.annotation.Nullable final String value) {
        this.organizationId = value;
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
     * Sets the registeredByUserId property value. The registeredByUserId property
     * @param value Value to set for the registeredByUserId property.
     */
    public void setRegisteredByUserId(@jakarta.annotation.Nullable final String value) {
        this.registeredByUserId = value;
    }
    /**
     * Sets the reportingAccountBoundAt property value. The reportingAccountBoundAt property
     * @param value Value to set for the reportingAccountBoundAt property.
     */
    public void setReportingAccountBoundAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.reportingAccountBoundAt = value;
    }
    /**
     * Sets the reportingAccountStatus property value. The reportingAccountStatus property
     * @param value Value to set for the reportingAccountStatus property.
     */
    public void setReportingAccountStatus(@jakarta.annotation.Nullable final NativeDevicesGetResponseReportingAccountStatus value) {
        this.reportingAccountStatus = value;
    }
    /**
     * Sets the runtimeVersion property value. The runtimeVersion property
     * @param value Value to set for the runtimeVersion property.
     */
    public void setRuntimeVersion(@jakarta.annotation.Nullable final String value) {
        this.runtimeVersion = value;
    }
    /**
     * Sets the screenAsleep property value. The screenAsleep property
     * @param value Value to set for the screenAsleep property.
     */
    public void setScreenAsleep(@jakarta.annotation.Nullable final Boolean value) {
        this.screenAsleep = value;
    }
    /**
     * Sets the screenshotAt property value. The screenshotAt property
     * @param value Value to set for the screenshotAt property.
     */
    public void setScreenshotAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.screenshotAt = value;
    }
    /**
     * Sets the settingsPinRotatedAt property value. The settingsPinRotatedAt property
     * @param value Value to set for the settingsPinRotatedAt property.
     */
    public void setSettingsPinRotatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.settingsPinRotatedAt = value;
    }
    /**
     * Sets the sleepWindows property value. The sleepWindows property
     * @param value Value to set for the sleepWindows property.
     */
    public void setSleepWindows(@jakarta.annotation.Nullable final java.util.List<NativeDevicesGetResponseSleepWindows> value) {
        this.sleepWindows = value;
    }
    /**
     * Sets the supportsScreenshot property value. The supportsScreenshot property
     * @param value Value to set for the supportsScreenshot property.
     */
    public void setSupportsScreenshot(@jakarta.annotation.Nullable final Boolean value) {
        this.supportsScreenshot = value;
    }
    /**
     * Sets the timeZone property value. The timeZone property
     * @param value Value to set for the timeZone property.
     */
    public void setTimeZone(@jakarta.annotation.Nullable final String value) {
        this.timeZone = value;
    }
    /**
     * Sets the updateCheckedAt property value. The updateCheckedAt property
     * @param value Value to set for the updateCheckedAt property.
     */
    public void setUpdateCheckedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.updateCheckedAt = value;
    }
    /**
     * Sets the updatedAt property value. The updatedAt property
     * @param value Value to set for the updatedAt property.
     */
    public void setUpdatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.updatedAt = value;
    }
    /**
     * Sets the updateError property value. The updateError property
     * @param value Value to set for the updateError property.
     */
    public void setUpdateError(@jakarta.annotation.Nullable final String value) {
        this.updateError = value;
    }
}
