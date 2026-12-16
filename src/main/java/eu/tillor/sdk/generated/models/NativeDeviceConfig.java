package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.ComposedTypeWrapper;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.ParseNodeHelper;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class NativeDeviceConfig implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The appIcon property
     */
    private NativeDeviceConfigAppIcon appIcon;
    /**
     * The autoTime property
     */
    private Boolean autoTime;
    /**
     * The autoUpdate property
     */
    private Boolean autoUpdate;
    /**
     * The backgroundDimPercent property
     */
    private Double backgroundDimPercent;
    /**
     * The batteryLowSound property
     */
    private Boolean batteryLowSound;
    /**
     * The controlBrightness property
     */
    private Boolean controlBrightness;
    /**
     * The dimAfterSeconds property
     */
    private Double dimAfterSeconds;
    /**
     * The dimBrightnessPercent property
     */
    private Double dimBrightnessPercent;
    /**
     * The displayHandling property
     */
    private Boolean displayHandling;
    /**
     * The displayTimeoutSeconds property
     */
    private Double displayTimeoutSeconds;
    /**
     * The hideSystemUi property
     */
    private Boolean hideSystemUi;
    /**
     * The homeLauncher property
     */
    private Boolean homeLauncher;
    /**
     * The homeLayout property
     */
    private NativeDeviceConfigHomeLayout homeLayout;
    /**
     * The keepScreenOn property
     */
    private Boolean keepScreenOn;
    /**
     * The kioskHardening property
     */
    private Boolean kioskHardening;
    /**
     * The kioskHideOtherLaunchers property
     */
    private Boolean kioskHideOtherLaunchers;
    /**
     * The kioskMode property
     */
    private Boolean kioskMode;
    /**
     * The locale property
     */
    private NativeDeviceConfigLocale locale;
    /**
     * The lockApp property
     */
    private Boolean lockApp;
    /**
     * The lockVolume property
     */
    private Boolean lockVolume;
    /**
     * The logoStyle property
     */
    private NativeDeviceConfigLogoStyle logoStyle;
    /**
     * The nativeAutoUpdate property
     */
    private Boolean nativeAutoUpdate;
    /**
     * The night property
     */
    private NativeDeviceConfigNight night;
    /**
     * The orientation property
     */
    private NativeDeviceConfigOrientation orientation;
    /**
     * The paymentTerminalId property
     */
    private String paymentTerminalId;
    /**
     * The removeScreenLock property
     */
    private Boolean removeScreenLock;
    /**
     * The screenBrightnessPercent property
     */
    private Double screenBrightnessPercent;
    /**
     * The screenTimeoutSeconds property
     */
    private Double screenTimeoutSeconds;
    /**
     * The settingsPin property
     */
    private String settingsPin;
    /**
     * The showBackground property
     */
    private Boolean showBackground;
    /**
     * The showCheckIns property
     */
    private Boolean showCheckIns;
    /**
     * The showCheckOuts property
     */
    private Boolean showCheckOuts;
    /**
     * The sleepStyle property
     */
    private NativeDeviceConfigSleepStyle sleepStyle;
    /**
     * The slideshow property
     */
    private NativeDeviceConfigSlideshow slideshow;
    /**
     * The soundDisplay property
     */
    private Boolean soundDisplay;
    /**
     * The soundPayment property
     */
    private Boolean soundPayment;
    /**
     * The sounds property
     */
    private NativeDeviceConfigSounds sounds;
    /**
     * The soundVolumePercent property
     */
    private Double soundVolumePercent;
    /**
     * The stayOnWhileCharging property
     */
    private Boolean stayOnWhileCharging;
    /**
     * The systemUpdatesDuringSleep property
     */
    private Boolean systemUpdatesDuringSleep;
    /**
     * The theme property
     */
    private NativeDeviceConfigTheme theme;
    /**
     * The welcomeSubtitle property
     */
    private String welcomeSubtitle;
    /**
     * The welcomeTitle property
     */
    private String welcomeTitle;
    /**
     * The wirelessDebugging property
     */
    private Boolean wirelessDebugging;
    /**
     * Instantiates a new {@link NativeDeviceConfig} and sets the default values.
     */
    public NativeDeviceConfig() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link NativeDeviceConfig}
     */
    @jakarta.annotation.Nonnull
    public static NativeDeviceConfig createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new NativeDeviceConfig();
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
     * Gets the appIcon property value. The appIcon property
     * @return a {@link NativeDeviceConfigAppIcon}
     */
    @jakarta.annotation.Nullable
    public NativeDeviceConfigAppIcon getAppIcon() {
        return this.appIcon;
    }
    /**
     * Gets the autoTime property value. The autoTime property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getAutoTime() {
        return this.autoTime;
    }
    /**
     * Gets the autoUpdate property value. The autoUpdate property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getAutoUpdate() {
        return this.autoUpdate;
    }
    /**
     * Gets the backgroundDimPercent property value. The backgroundDimPercent property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getBackgroundDimPercent() {
        return this.backgroundDimPercent;
    }
    /**
     * Gets the batteryLowSound property value. The batteryLowSound property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getBatteryLowSound() {
        return this.batteryLowSound;
    }
    /**
     * Gets the controlBrightness property value. The controlBrightness property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getControlBrightness() {
        return this.controlBrightness;
    }
    /**
     * Gets the dimAfterSeconds property value. The dimAfterSeconds property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getDimAfterSeconds() {
        return this.dimAfterSeconds;
    }
    /**
     * Gets the dimBrightnessPercent property value. The dimBrightnessPercent property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getDimBrightnessPercent() {
        return this.dimBrightnessPercent;
    }
    /**
     * Gets the displayHandling property value. The displayHandling property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getDisplayHandling() {
        return this.displayHandling;
    }
    /**
     * Gets the displayTimeoutSeconds property value. The displayTimeoutSeconds property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getDisplayTimeoutSeconds() {
        return this.displayTimeoutSeconds;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(44);
        deserializerMap.put("appIcon", (n) -> { this.setAppIcon(n.getEnumValue(NativeDeviceConfigAppIcon::forValue)); });
        deserializerMap.put("autoTime", (n) -> { this.setAutoTime(n.getBooleanValue()); });
        deserializerMap.put("autoUpdate", (n) -> { this.setAutoUpdate(n.getBooleanValue()); });
        deserializerMap.put("backgroundDimPercent", (n) -> { this.setBackgroundDimPercent(n.getDoubleValue()); });
        deserializerMap.put("batteryLowSound", (n) -> { this.setBatteryLowSound(n.getBooleanValue()); });
        deserializerMap.put("controlBrightness", (n) -> { this.setControlBrightness(n.getBooleanValue()); });
        deserializerMap.put("dimAfterSeconds", (n) -> { this.setDimAfterSeconds(n.getDoubleValue()); });
        deserializerMap.put("dimBrightnessPercent", (n) -> { this.setDimBrightnessPercent(n.getDoubleValue()); });
        deserializerMap.put("displayHandling", (n) -> { this.setDisplayHandling(n.getBooleanValue()); });
        deserializerMap.put("displayTimeoutSeconds", (n) -> { this.setDisplayTimeoutSeconds(n.getDoubleValue()); });
        deserializerMap.put("hideSystemUi", (n) -> { this.setHideSystemUi(n.getBooleanValue()); });
        deserializerMap.put("homeLauncher", (n) -> { this.setHomeLauncher(n.getBooleanValue()); });
        deserializerMap.put("homeLayout", (n) -> { this.setHomeLayout(n.getObjectValue(NativeDeviceConfigHomeLayout::createFromDiscriminatorValue)); });
        deserializerMap.put("keepScreenOn", (n) -> { this.setKeepScreenOn(n.getBooleanValue()); });
        deserializerMap.put("kioskHardening", (n) -> { this.setKioskHardening(n.getBooleanValue()); });
        deserializerMap.put("kioskHideOtherLaunchers", (n) -> { this.setKioskHideOtherLaunchers(n.getBooleanValue()); });
        deserializerMap.put("kioskMode", (n) -> { this.setKioskMode(n.getBooleanValue()); });
        deserializerMap.put("locale", (n) -> { this.setLocale(n.getEnumValue(NativeDeviceConfigLocale::forValue)); });
        deserializerMap.put("lockApp", (n) -> { this.setLockApp(n.getBooleanValue()); });
        deserializerMap.put("lockVolume", (n) -> { this.setLockVolume(n.getBooleanValue()); });
        deserializerMap.put("logoStyle", (n) -> { this.setLogoStyle(n.getEnumValue(NativeDeviceConfigLogoStyle::forValue)); });
        deserializerMap.put("nativeAutoUpdate", (n) -> { this.setNativeAutoUpdate(n.getBooleanValue()); });
        deserializerMap.put("night", (n) -> { this.setNight(n.getObjectValue(NativeDeviceConfigNight::createFromDiscriminatorValue)); });
        deserializerMap.put("orientation", (n) -> { this.setOrientation(n.getEnumValue(NativeDeviceConfigOrientation::forValue)); });
        deserializerMap.put("paymentTerminalId", (n) -> { this.setPaymentTerminalId(n.getStringValue()); });
        deserializerMap.put("removeScreenLock", (n) -> { this.setRemoveScreenLock(n.getBooleanValue()); });
        deserializerMap.put("screenBrightnessPercent", (n) -> { this.setScreenBrightnessPercent(n.getDoubleValue()); });
        deserializerMap.put("screenTimeoutSeconds", (n) -> { this.setScreenTimeoutSeconds(n.getDoubleValue()); });
        deserializerMap.put("settingsPin", (n) -> { this.setSettingsPin(n.getStringValue()); });
        deserializerMap.put("showBackground", (n) -> { this.setShowBackground(n.getBooleanValue()); });
        deserializerMap.put("showCheckIns", (n) -> { this.setShowCheckIns(n.getBooleanValue()); });
        deserializerMap.put("showCheckOuts", (n) -> { this.setShowCheckOuts(n.getBooleanValue()); });
        deserializerMap.put("sleepStyle", (n) -> { this.setSleepStyle(n.getEnumValue(NativeDeviceConfigSleepStyle::forValue)); });
        deserializerMap.put("slideshow", (n) -> { this.setSlideshow(n.getObjectValue(NativeDeviceConfigSlideshow::createFromDiscriminatorValue)); });
        deserializerMap.put("soundDisplay", (n) -> { this.setSoundDisplay(n.getBooleanValue()); });
        deserializerMap.put("soundPayment", (n) -> { this.setSoundPayment(n.getBooleanValue()); });
        deserializerMap.put("soundVolumePercent", (n) -> { this.setSoundVolumePercent(n.getDoubleValue()); });
        deserializerMap.put("sounds", (n) -> { this.setSounds(n.getObjectValue(NativeDeviceConfigSounds::createFromDiscriminatorValue)); });
        deserializerMap.put("stayOnWhileCharging", (n) -> { this.setStayOnWhileCharging(n.getBooleanValue()); });
        deserializerMap.put("systemUpdatesDuringSleep", (n) -> { this.setSystemUpdatesDuringSleep(n.getBooleanValue()); });
        deserializerMap.put("theme", (n) -> { this.setTheme(n.getEnumValue(NativeDeviceConfigTheme::forValue)); });
        deserializerMap.put("welcomeSubtitle", (n) -> { this.setWelcomeSubtitle(n.getStringValue()); });
        deserializerMap.put("welcomeTitle", (n) -> { this.setWelcomeTitle(n.getStringValue()); });
        deserializerMap.put("wirelessDebugging", (n) -> { this.setWirelessDebugging(n.getBooleanValue()); });
        return deserializerMap;
    }
    /**
     * Gets the hideSystemUi property value. The hideSystemUi property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getHideSystemUi() {
        return this.hideSystemUi;
    }
    /**
     * Gets the homeLauncher property value. The homeLauncher property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getHomeLauncher() {
        return this.homeLauncher;
    }
    /**
     * Gets the homeLayout property value. The homeLayout property
     * @return a {@link NativeDeviceConfigHomeLayout}
     */
    @jakarta.annotation.Nullable
    public NativeDeviceConfigHomeLayout getHomeLayout() {
        return this.homeLayout;
    }
    /**
     * Gets the keepScreenOn property value. The keepScreenOn property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getKeepScreenOn() {
        return this.keepScreenOn;
    }
    /**
     * Gets the kioskHardening property value. The kioskHardening property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getKioskHardening() {
        return this.kioskHardening;
    }
    /**
     * Gets the kioskHideOtherLaunchers property value. The kioskHideOtherLaunchers property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getKioskHideOtherLaunchers() {
        return this.kioskHideOtherLaunchers;
    }
    /**
     * Gets the kioskMode property value. The kioskMode property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getKioskMode() {
        return this.kioskMode;
    }
    /**
     * Gets the locale property value. The locale property
     * @return a {@link NativeDeviceConfigLocale}
     */
    @jakarta.annotation.Nullable
    public NativeDeviceConfigLocale getLocale() {
        return this.locale;
    }
    /**
     * Gets the lockApp property value. The lockApp property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getLockApp() {
        return this.lockApp;
    }
    /**
     * Gets the lockVolume property value. The lockVolume property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getLockVolume() {
        return this.lockVolume;
    }
    /**
     * Gets the logoStyle property value. The logoStyle property
     * @return a {@link NativeDeviceConfigLogoStyle}
     */
    @jakarta.annotation.Nullable
    public NativeDeviceConfigLogoStyle getLogoStyle() {
        return this.logoStyle;
    }
    /**
     * Gets the nativeAutoUpdate property value. The nativeAutoUpdate property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getNativeAutoUpdate() {
        return this.nativeAutoUpdate;
    }
    /**
     * Gets the night property value. The night property
     * @return a {@link NativeDeviceConfigNight}
     */
    @jakarta.annotation.Nullable
    public NativeDeviceConfigNight getNight() {
        return this.night;
    }
    /**
     * Gets the orientation property value. The orientation property
     * @return a {@link NativeDeviceConfigOrientation}
     */
    @jakarta.annotation.Nullable
    public NativeDeviceConfigOrientation getOrientation() {
        return this.orientation;
    }
    /**
     * Gets the paymentTerminalId property value. The paymentTerminalId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getPaymentTerminalId() {
        return this.paymentTerminalId;
    }
    /**
     * Gets the removeScreenLock property value. The removeScreenLock property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getRemoveScreenLock() {
        return this.removeScreenLock;
    }
    /**
     * Gets the screenBrightnessPercent property value. The screenBrightnessPercent property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getScreenBrightnessPercent() {
        return this.screenBrightnessPercent;
    }
    /**
     * Gets the screenTimeoutSeconds property value. The screenTimeoutSeconds property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getScreenTimeoutSeconds() {
        return this.screenTimeoutSeconds;
    }
    /**
     * Gets the settingsPin property value. The settingsPin property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getSettingsPin() {
        return this.settingsPin;
    }
    /**
     * Gets the showBackground property value. The showBackground property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getShowBackground() {
        return this.showBackground;
    }
    /**
     * Gets the showCheckIns property value. The showCheckIns property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getShowCheckIns() {
        return this.showCheckIns;
    }
    /**
     * Gets the showCheckOuts property value. The showCheckOuts property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getShowCheckOuts() {
        return this.showCheckOuts;
    }
    /**
     * Gets the sleepStyle property value. The sleepStyle property
     * @return a {@link NativeDeviceConfigSleepStyle}
     */
    @jakarta.annotation.Nullable
    public NativeDeviceConfigSleepStyle getSleepStyle() {
        return this.sleepStyle;
    }
    /**
     * Gets the slideshow property value. The slideshow property
     * @return a {@link NativeDeviceConfigSlideshow}
     */
    @jakarta.annotation.Nullable
    public NativeDeviceConfigSlideshow getSlideshow() {
        return this.slideshow;
    }
    /**
     * Gets the soundDisplay property value. The soundDisplay property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getSoundDisplay() {
        return this.soundDisplay;
    }
    /**
     * Gets the soundPayment property value. The soundPayment property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getSoundPayment() {
        return this.soundPayment;
    }
    /**
     * Gets the sounds property value. The sounds property
     * @return a {@link NativeDeviceConfigSounds}
     */
    @jakarta.annotation.Nullable
    public NativeDeviceConfigSounds getSounds() {
        return this.sounds;
    }
    /**
     * Gets the soundVolumePercent property value. The soundVolumePercent property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getSoundVolumePercent() {
        return this.soundVolumePercent;
    }
    /**
     * Gets the stayOnWhileCharging property value. The stayOnWhileCharging property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getStayOnWhileCharging() {
        return this.stayOnWhileCharging;
    }
    /**
     * Gets the systemUpdatesDuringSleep property value. The systemUpdatesDuringSleep property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getSystemUpdatesDuringSleep() {
        return this.systemUpdatesDuringSleep;
    }
    /**
     * Gets the theme property value. The theme property
     * @return a {@link NativeDeviceConfigTheme}
     */
    @jakarta.annotation.Nullable
    public NativeDeviceConfigTheme getTheme() {
        return this.theme;
    }
    /**
     * Gets the welcomeSubtitle property value. The welcomeSubtitle property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getWelcomeSubtitle() {
        return this.welcomeSubtitle;
    }
    /**
     * Gets the welcomeTitle property value. The welcomeTitle property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getWelcomeTitle() {
        return this.welcomeTitle;
    }
    /**
     * Gets the wirelessDebugging property value. The wirelessDebugging property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getWirelessDebugging() {
        return this.wirelessDebugging;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeEnumValue("appIcon", this.getAppIcon());
        writer.writeBooleanValue("autoTime", this.getAutoTime());
        writer.writeBooleanValue("autoUpdate", this.getAutoUpdate());
        writer.writeDoubleValue("backgroundDimPercent", this.getBackgroundDimPercent());
        writer.writeBooleanValue("batteryLowSound", this.getBatteryLowSound());
        writer.writeBooleanValue("controlBrightness", this.getControlBrightness());
        writer.writeDoubleValue("dimAfterSeconds", this.getDimAfterSeconds());
        writer.writeDoubleValue("dimBrightnessPercent", this.getDimBrightnessPercent());
        writer.writeBooleanValue("displayHandling", this.getDisplayHandling());
        writer.writeDoubleValue("displayTimeoutSeconds", this.getDisplayTimeoutSeconds());
        writer.writeBooleanValue("hideSystemUi", this.getHideSystemUi());
        writer.writeBooleanValue("homeLauncher", this.getHomeLauncher());
        writer.writeObjectValue("homeLayout", this.getHomeLayout());
        writer.writeBooleanValue("keepScreenOn", this.getKeepScreenOn());
        writer.writeBooleanValue("kioskHardening", this.getKioskHardening());
        writer.writeBooleanValue("kioskHideOtherLaunchers", this.getKioskHideOtherLaunchers());
        writer.writeBooleanValue("kioskMode", this.getKioskMode());
        writer.writeEnumValue("locale", this.getLocale());
        writer.writeBooleanValue("lockApp", this.getLockApp());
        writer.writeBooleanValue("lockVolume", this.getLockVolume());
        writer.writeEnumValue("logoStyle", this.getLogoStyle());
        writer.writeBooleanValue("nativeAutoUpdate", this.getNativeAutoUpdate());
        writer.writeObjectValue("night", this.getNight());
        writer.writeEnumValue("orientation", this.getOrientation());
        writer.writeStringValue("paymentTerminalId", this.getPaymentTerminalId());
        writer.writeBooleanValue("removeScreenLock", this.getRemoveScreenLock());
        writer.writeDoubleValue("screenBrightnessPercent", this.getScreenBrightnessPercent());
        writer.writeDoubleValue("screenTimeoutSeconds", this.getScreenTimeoutSeconds());
        writer.writeStringValue("settingsPin", this.getSettingsPin());
        writer.writeBooleanValue("showBackground", this.getShowBackground());
        writer.writeBooleanValue("showCheckIns", this.getShowCheckIns());
        writer.writeBooleanValue("showCheckOuts", this.getShowCheckOuts());
        writer.writeEnumValue("sleepStyle", this.getSleepStyle());
        writer.writeObjectValue("slideshow", this.getSlideshow());
        writer.writeBooleanValue("soundDisplay", this.getSoundDisplay());
        writer.writeBooleanValue("soundPayment", this.getSoundPayment());
        writer.writeObjectValue("sounds", this.getSounds());
        writer.writeDoubleValue("soundVolumePercent", this.getSoundVolumePercent());
        writer.writeBooleanValue("stayOnWhileCharging", this.getStayOnWhileCharging());
        writer.writeBooleanValue("systemUpdatesDuringSleep", this.getSystemUpdatesDuringSleep());
        writer.writeEnumValue("theme", this.getTheme());
        writer.writeStringValue("welcomeSubtitle", this.getWelcomeSubtitle());
        writer.writeStringValue("welcomeTitle", this.getWelcomeTitle());
        writer.writeBooleanValue("wirelessDebugging", this.getWirelessDebugging());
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
     * Sets the appIcon property value. The appIcon property
     * @param value Value to set for the appIcon property.
     */
    public void setAppIcon(@jakarta.annotation.Nullable final NativeDeviceConfigAppIcon value) {
        this.appIcon = value;
    }
    /**
     * Sets the autoTime property value. The autoTime property
     * @param value Value to set for the autoTime property.
     */
    public void setAutoTime(@jakarta.annotation.Nullable final Boolean value) {
        this.autoTime = value;
    }
    /**
     * Sets the autoUpdate property value. The autoUpdate property
     * @param value Value to set for the autoUpdate property.
     */
    public void setAutoUpdate(@jakarta.annotation.Nullable final Boolean value) {
        this.autoUpdate = value;
    }
    /**
     * Sets the backgroundDimPercent property value. The backgroundDimPercent property
     * @param value Value to set for the backgroundDimPercent property.
     */
    public void setBackgroundDimPercent(@jakarta.annotation.Nullable final Double value) {
        this.backgroundDimPercent = value;
    }
    /**
     * Sets the batteryLowSound property value. The batteryLowSound property
     * @param value Value to set for the batteryLowSound property.
     */
    public void setBatteryLowSound(@jakarta.annotation.Nullable final Boolean value) {
        this.batteryLowSound = value;
    }
    /**
     * Sets the controlBrightness property value. The controlBrightness property
     * @param value Value to set for the controlBrightness property.
     */
    public void setControlBrightness(@jakarta.annotation.Nullable final Boolean value) {
        this.controlBrightness = value;
    }
    /**
     * Sets the dimAfterSeconds property value. The dimAfterSeconds property
     * @param value Value to set for the dimAfterSeconds property.
     */
    public void setDimAfterSeconds(@jakarta.annotation.Nullable final Double value) {
        this.dimAfterSeconds = value;
    }
    /**
     * Sets the dimBrightnessPercent property value. The dimBrightnessPercent property
     * @param value Value to set for the dimBrightnessPercent property.
     */
    public void setDimBrightnessPercent(@jakarta.annotation.Nullable final Double value) {
        this.dimBrightnessPercent = value;
    }
    /**
     * Sets the displayHandling property value. The displayHandling property
     * @param value Value to set for the displayHandling property.
     */
    public void setDisplayHandling(@jakarta.annotation.Nullable final Boolean value) {
        this.displayHandling = value;
    }
    /**
     * Sets the displayTimeoutSeconds property value. The displayTimeoutSeconds property
     * @param value Value to set for the displayTimeoutSeconds property.
     */
    public void setDisplayTimeoutSeconds(@jakarta.annotation.Nullable final Double value) {
        this.displayTimeoutSeconds = value;
    }
    /**
     * Sets the hideSystemUi property value. The hideSystemUi property
     * @param value Value to set for the hideSystemUi property.
     */
    public void setHideSystemUi(@jakarta.annotation.Nullable final Boolean value) {
        this.hideSystemUi = value;
    }
    /**
     * Sets the homeLauncher property value. The homeLauncher property
     * @param value Value to set for the homeLauncher property.
     */
    public void setHomeLauncher(@jakarta.annotation.Nullable final Boolean value) {
        this.homeLauncher = value;
    }
    /**
     * Sets the homeLayout property value. The homeLayout property
     * @param value Value to set for the homeLayout property.
     */
    public void setHomeLayout(@jakarta.annotation.Nullable final NativeDeviceConfigHomeLayout value) {
        this.homeLayout = value;
    }
    /**
     * Sets the keepScreenOn property value. The keepScreenOn property
     * @param value Value to set for the keepScreenOn property.
     */
    public void setKeepScreenOn(@jakarta.annotation.Nullable final Boolean value) {
        this.keepScreenOn = value;
    }
    /**
     * Sets the kioskHardening property value. The kioskHardening property
     * @param value Value to set for the kioskHardening property.
     */
    public void setKioskHardening(@jakarta.annotation.Nullable final Boolean value) {
        this.kioskHardening = value;
    }
    /**
     * Sets the kioskHideOtherLaunchers property value. The kioskHideOtherLaunchers property
     * @param value Value to set for the kioskHideOtherLaunchers property.
     */
    public void setKioskHideOtherLaunchers(@jakarta.annotation.Nullable final Boolean value) {
        this.kioskHideOtherLaunchers = value;
    }
    /**
     * Sets the kioskMode property value. The kioskMode property
     * @param value Value to set for the kioskMode property.
     */
    public void setKioskMode(@jakarta.annotation.Nullable final Boolean value) {
        this.kioskMode = value;
    }
    /**
     * Sets the locale property value. The locale property
     * @param value Value to set for the locale property.
     */
    public void setLocale(@jakarta.annotation.Nullable final NativeDeviceConfigLocale value) {
        this.locale = value;
    }
    /**
     * Sets the lockApp property value. The lockApp property
     * @param value Value to set for the lockApp property.
     */
    public void setLockApp(@jakarta.annotation.Nullable final Boolean value) {
        this.lockApp = value;
    }
    /**
     * Sets the lockVolume property value. The lockVolume property
     * @param value Value to set for the lockVolume property.
     */
    public void setLockVolume(@jakarta.annotation.Nullable final Boolean value) {
        this.lockVolume = value;
    }
    /**
     * Sets the logoStyle property value. The logoStyle property
     * @param value Value to set for the logoStyle property.
     */
    public void setLogoStyle(@jakarta.annotation.Nullable final NativeDeviceConfigLogoStyle value) {
        this.logoStyle = value;
    }
    /**
     * Sets the nativeAutoUpdate property value. The nativeAutoUpdate property
     * @param value Value to set for the nativeAutoUpdate property.
     */
    public void setNativeAutoUpdate(@jakarta.annotation.Nullable final Boolean value) {
        this.nativeAutoUpdate = value;
    }
    /**
     * Sets the night property value. The night property
     * @param value Value to set for the night property.
     */
    public void setNight(@jakarta.annotation.Nullable final NativeDeviceConfigNight value) {
        this.night = value;
    }
    /**
     * Sets the orientation property value. The orientation property
     * @param value Value to set for the orientation property.
     */
    public void setOrientation(@jakarta.annotation.Nullable final NativeDeviceConfigOrientation value) {
        this.orientation = value;
    }
    /**
     * Sets the paymentTerminalId property value. The paymentTerminalId property
     * @param value Value to set for the paymentTerminalId property.
     */
    public void setPaymentTerminalId(@jakarta.annotation.Nullable final String value) {
        this.paymentTerminalId = value;
    }
    /**
     * Sets the removeScreenLock property value. The removeScreenLock property
     * @param value Value to set for the removeScreenLock property.
     */
    public void setRemoveScreenLock(@jakarta.annotation.Nullable final Boolean value) {
        this.removeScreenLock = value;
    }
    /**
     * Sets the screenBrightnessPercent property value. The screenBrightnessPercent property
     * @param value Value to set for the screenBrightnessPercent property.
     */
    public void setScreenBrightnessPercent(@jakarta.annotation.Nullable final Double value) {
        this.screenBrightnessPercent = value;
    }
    /**
     * Sets the screenTimeoutSeconds property value. The screenTimeoutSeconds property
     * @param value Value to set for the screenTimeoutSeconds property.
     */
    public void setScreenTimeoutSeconds(@jakarta.annotation.Nullable final Double value) {
        this.screenTimeoutSeconds = value;
    }
    /**
     * Sets the settingsPin property value. The settingsPin property
     * @param value Value to set for the settingsPin property.
     */
    public void setSettingsPin(@jakarta.annotation.Nullable final String value) {
        this.settingsPin = value;
    }
    /**
     * Sets the showBackground property value. The showBackground property
     * @param value Value to set for the showBackground property.
     */
    public void setShowBackground(@jakarta.annotation.Nullable final Boolean value) {
        this.showBackground = value;
    }
    /**
     * Sets the showCheckIns property value. The showCheckIns property
     * @param value Value to set for the showCheckIns property.
     */
    public void setShowCheckIns(@jakarta.annotation.Nullable final Boolean value) {
        this.showCheckIns = value;
    }
    /**
     * Sets the showCheckOuts property value. The showCheckOuts property
     * @param value Value to set for the showCheckOuts property.
     */
    public void setShowCheckOuts(@jakarta.annotation.Nullable final Boolean value) {
        this.showCheckOuts = value;
    }
    /**
     * Sets the sleepStyle property value. The sleepStyle property
     * @param value Value to set for the sleepStyle property.
     */
    public void setSleepStyle(@jakarta.annotation.Nullable final NativeDeviceConfigSleepStyle value) {
        this.sleepStyle = value;
    }
    /**
     * Sets the slideshow property value. The slideshow property
     * @param value Value to set for the slideshow property.
     */
    public void setSlideshow(@jakarta.annotation.Nullable final NativeDeviceConfigSlideshow value) {
        this.slideshow = value;
    }
    /**
     * Sets the soundDisplay property value. The soundDisplay property
     * @param value Value to set for the soundDisplay property.
     */
    public void setSoundDisplay(@jakarta.annotation.Nullable final Boolean value) {
        this.soundDisplay = value;
    }
    /**
     * Sets the soundPayment property value. The soundPayment property
     * @param value Value to set for the soundPayment property.
     */
    public void setSoundPayment(@jakarta.annotation.Nullable final Boolean value) {
        this.soundPayment = value;
    }
    /**
     * Sets the sounds property value. The sounds property
     * @param value Value to set for the sounds property.
     */
    public void setSounds(@jakarta.annotation.Nullable final NativeDeviceConfigSounds value) {
        this.sounds = value;
    }
    /**
     * Sets the soundVolumePercent property value. The soundVolumePercent property
     * @param value Value to set for the soundVolumePercent property.
     */
    public void setSoundVolumePercent(@jakarta.annotation.Nullable final Double value) {
        this.soundVolumePercent = value;
    }
    /**
     * Sets the stayOnWhileCharging property value. The stayOnWhileCharging property
     * @param value Value to set for the stayOnWhileCharging property.
     */
    public void setStayOnWhileCharging(@jakarta.annotation.Nullable final Boolean value) {
        this.stayOnWhileCharging = value;
    }
    /**
     * Sets the systemUpdatesDuringSleep property value. The systemUpdatesDuringSleep property
     * @param value Value to set for the systemUpdatesDuringSleep property.
     */
    public void setSystemUpdatesDuringSleep(@jakarta.annotation.Nullable final Boolean value) {
        this.systemUpdatesDuringSleep = value;
    }
    /**
     * Sets the theme property value. The theme property
     * @param value Value to set for the theme property.
     */
    public void setTheme(@jakarta.annotation.Nullable final NativeDeviceConfigTheme value) {
        this.theme = value;
    }
    /**
     * Sets the welcomeSubtitle property value. The welcomeSubtitle property
     * @param value Value to set for the welcomeSubtitle property.
     */
    public void setWelcomeSubtitle(@jakarta.annotation.Nullable final String value) {
        this.welcomeSubtitle = value;
    }
    /**
     * Sets the welcomeTitle property value. The welcomeTitle property
     * @param value Value to set for the welcomeTitle property.
     */
    public void setWelcomeTitle(@jakarta.annotation.Nullable final String value) {
        this.welcomeTitle = value;
    }
    /**
     * Sets the wirelessDebugging property value. The wirelessDebugging property
     * @param value Value to set for the wirelessDebugging property.
     */
    public void setWirelessDebugging(@jakarta.annotation.Nullable final Boolean value) {
        this.wirelessDebugging = value;
    }
    /**
     * Composed type wrapper for classes {@link NativeDeviceConfigNightMember1}, {@link NativeDeviceConfigNightMember2}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class NativeDeviceConfigNight implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link NativeDeviceConfigNightMember1}
         */
        private NativeDeviceConfigNightMember1 nativeDeviceConfigNightMember1;
        /**
         * Composed type representation for type {@link NativeDeviceConfigNightMember2}
         */
        private NativeDeviceConfigNightMember2 nativeDeviceConfigNightMember2;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link NativeDeviceConfigNight}
         */
        @jakarta.annotation.Nonnull
        public static NativeDeviceConfigNight createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final NativeDeviceConfigNight result = new NativeDeviceConfigNight();
            result.setNativeDeviceConfigNightMember1(new NativeDeviceConfigNightMember1());
            result.setNativeDeviceConfigNightMember2(new NativeDeviceConfigNightMember2());
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getNativeDeviceConfigNightMember1() != null || this.getNativeDeviceConfigNightMember2() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getNativeDeviceConfigNightMember1(), this.getNativeDeviceConfigNightMember2());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the NativeDeviceConfig_nightMember1 property value. Composed type representation for type {@link NativeDeviceConfigNightMember1}
         * @return a {@link NativeDeviceConfigNightMember1}
         */
        @jakarta.annotation.Nullable
        public NativeDeviceConfigNightMember1 getNativeDeviceConfigNightMember1() {
            return this.nativeDeviceConfigNightMember1;
        }
        /**
         * Gets the NativeDeviceConfig_nightMember2 property value. Composed type representation for type {@link NativeDeviceConfigNightMember2}
         * @return a {@link NativeDeviceConfigNightMember2}
         */
        @jakarta.annotation.Nullable
        public NativeDeviceConfigNightMember2 getNativeDeviceConfigNightMember2() {
            return this.nativeDeviceConfigNightMember2;
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getNativeDeviceConfigNightMember1(), this.getNativeDeviceConfigNightMember2());
        }
        /**
         * Sets the NativeDeviceConfig_nightMember1 property value. Composed type representation for type {@link NativeDeviceConfigNightMember1}
         * @param value Value to set for the NativeDeviceConfig_nightMember1 property.
         */
        public void setNativeDeviceConfigNightMember1(@jakarta.annotation.Nullable final NativeDeviceConfigNightMember1 value) {
            this.nativeDeviceConfigNightMember1 = value;
        }
        /**
         * Sets the NativeDeviceConfig_nightMember2 property value. Composed type representation for type {@link NativeDeviceConfigNightMember2}
         * @param value Value to set for the NativeDeviceConfig_nightMember2 property.
         */
        public void setNativeDeviceConfigNightMember2(@jakarta.annotation.Nullable final NativeDeviceConfigNightMember2 value) {
            this.nativeDeviceConfigNightMember2 = value;
        }
    }
}
