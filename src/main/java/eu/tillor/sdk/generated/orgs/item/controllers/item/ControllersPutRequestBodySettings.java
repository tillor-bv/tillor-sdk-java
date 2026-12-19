package eu.tillor.sdk.generated.orgs.item.controllers.item;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class ControllersPutRequestBodySettings implements AdditionalDataHolder, Parsable {
    /**
     * The aclApiTimeout property
     */
    private Double aclApiTimeout;
    /**
     * The aclEnabled property
     */
    private Boolean aclEnabled;
    /**
     * The aclPriority property
     */
    private ControllersPutRequestBodySettingsAclPriority aclPriority;
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The internetConnectionPreference property
     */
    private ControllersPutRequestBodySettingsInternetConnectionPreference internetConnectionPreference;
    /**
     * The internetConnectionWifiPassword property
     */
    private String internetConnectionWifiPassword;
    /**
     * The internetConnectionWifiSsid property
     */
    private String internetConnectionWifiSsid;
    /**
     * The ioReadOnly property
     */
    private Boolean ioReadOnly;
    /**
     * The localStatusConsoleWrite property
     */
    private Boolean localStatusConsoleWrite;
    /**
     * The relayPort property
     */
    private Integer relayPort;
    /**
     * The relayType property
     */
    private ControllersPutRequestBodySettingsRelayType relayType;
    /**
     * The skipOtaUpdates property
     */
    private Boolean skipOtaUpdates;
    /**
     * The startRelayMs property
     */
    private Integer startRelayMs;
    /**
     * The targetVersion property
     */
    private String targetVersion;
    /**
     * The updateFrequency property
     */
    private ControllersPutRequestBodySettingsUpdateFrequency updateFrequency;
    /**
     * The updatePeriodFrom property
     */
    private OffsetDateTime updatePeriodFrom;
    /**
     * The updatePeriodTo property
     */
    private OffsetDateTime updatePeriodTo;
    /**
     * The wifiNetworks property
     */
    private java.util.List<ControllersPutRequestBodySettingsWifiNetworks> wifiNetworks;
    /**
     * Instantiates a new {@link ControllersPutRequestBodySettings} and sets the default values.
     */
    public ControllersPutRequestBodySettings() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link ControllersPutRequestBodySettings}
     */
    @jakarta.annotation.Nonnull
    public static ControllersPutRequestBodySettings createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new ControllersPutRequestBodySettings();
    }
    /**
     * Gets the aclApiTimeout property value. The aclApiTimeout property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getAclApiTimeout() {
        return this.aclApiTimeout;
    }
    /**
     * Gets the aclEnabled property value. The aclEnabled property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getAclEnabled() {
        return this.aclEnabled;
    }
    /**
     * Gets the aclPriority property value. The aclPriority property
     * @return a {@link ControllersPutRequestBodySettingsAclPriority}
     */
    @jakarta.annotation.Nullable
    public ControllersPutRequestBodySettingsAclPriority getAclPriority() {
        return this.aclPriority;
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(17);
        deserializerMap.put("aclApiTimeout", (n) -> { this.setAclApiTimeout(n.getDoubleValue()); });
        deserializerMap.put("aclEnabled", (n) -> { this.setAclEnabled(n.getBooleanValue()); });
        deserializerMap.put("aclPriority", (n) -> { this.setAclPriority(n.getEnumValue(ControllersPutRequestBodySettingsAclPriority::forValue)); });
        deserializerMap.put("internetConnectionPreference", (n) -> { this.setInternetConnectionPreference(n.getEnumValue(ControllersPutRequestBodySettingsInternetConnectionPreference::forValue)); });
        deserializerMap.put("internetConnectionWifiPassword", (n) -> { this.setInternetConnectionWifiPassword(n.getStringValue()); });
        deserializerMap.put("internetConnectionWifiSsid", (n) -> { this.setInternetConnectionWifiSsid(n.getStringValue()); });
        deserializerMap.put("ioReadOnly", (n) -> { this.setIoReadOnly(n.getBooleanValue()); });
        deserializerMap.put("localStatusConsoleWrite", (n) -> { this.setLocalStatusConsoleWrite(n.getBooleanValue()); });
        deserializerMap.put("relayPort", (n) -> { this.setRelayPort(n.getIntegerValue()); });
        deserializerMap.put("relayType", (n) -> { this.setRelayType(n.getEnumValue(ControllersPutRequestBodySettingsRelayType::forValue)); });
        deserializerMap.put("skipOtaUpdates", (n) -> { this.setSkipOtaUpdates(n.getBooleanValue()); });
        deserializerMap.put("startRelayMs", (n) -> { this.setStartRelayMs(n.getIntegerValue()); });
        deserializerMap.put("targetVersion", (n) -> { this.setTargetVersion(n.getStringValue()); });
        deserializerMap.put("updateFrequency", (n) -> { this.setUpdateFrequency(n.getEnumValue(ControllersPutRequestBodySettingsUpdateFrequency::forValue)); });
        deserializerMap.put("updatePeriodFrom", (n) -> { this.setUpdatePeriodFrom(n.getOffsetDateTimeValue()); });
        deserializerMap.put("updatePeriodTo", (n) -> { this.setUpdatePeriodTo(n.getOffsetDateTimeValue()); });
        deserializerMap.put("wifiNetworks", (n) -> { this.setWifiNetworks(n.getCollectionOfObjectValues(ControllersPutRequestBodySettingsWifiNetworks::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the internetConnectionPreference property value. The internetConnectionPreference property
     * @return a {@link ControllersPutRequestBodySettingsInternetConnectionPreference}
     */
    @jakarta.annotation.Nullable
    public ControllersPutRequestBodySettingsInternetConnectionPreference getInternetConnectionPreference() {
        return this.internetConnectionPreference;
    }
    /**
     * Gets the internetConnectionWifiPassword property value. The internetConnectionWifiPassword property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getInternetConnectionWifiPassword() {
        return this.internetConnectionWifiPassword;
    }
    /**
     * Gets the internetConnectionWifiSsid property value. The internetConnectionWifiSsid property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getInternetConnectionWifiSsid() {
        return this.internetConnectionWifiSsid;
    }
    /**
     * Gets the ioReadOnly property value. The ioReadOnly property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getIoReadOnly() {
        return this.ioReadOnly;
    }
    /**
     * Gets the localStatusConsoleWrite property value. The localStatusConsoleWrite property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getLocalStatusConsoleWrite() {
        return this.localStatusConsoleWrite;
    }
    /**
     * Gets the relayPort property value. The relayPort property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getRelayPort() {
        return this.relayPort;
    }
    /**
     * Gets the relayType property value. The relayType property
     * @return a {@link ControllersPutRequestBodySettingsRelayType}
     */
    @jakarta.annotation.Nullable
    public ControllersPutRequestBodySettingsRelayType getRelayType() {
        return this.relayType;
    }
    /**
     * Gets the skipOtaUpdates property value. The skipOtaUpdates property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getSkipOtaUpdates() {
        return this.skipOtaUpdates;
    }
    /**
     * Gets the startRelayMs property value. The startRelayMs property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getStartRelayMs() {
        return this.startRelayMs;
    }
    /**
     * Gets the targetVersion property value. The targetVersion property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getTargetVersion() {
        return this.targetVersion;
    }
    /**
     * Gets the updateFrequency property value. The updateFrequency property
     * @return a {@link ControllersPutRequestBodySettingsUpdateFrequency}
     */
    @jakarta.annotation.Nullable
    public ControllersPutRequestBodySettingsUpdateFrequency getUpdateFrequency() {
        return this.updateFrequency;
    }
    /**
     * Gets the updatePeriodFrom property value. The updatePeriodFrom property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getUpdatePeriodFrom() {
        return this.updatePeriodFrom;
    }
    /**
     * Gets the updatePeriodTo property value. The updatePeriodTo property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getUpdatePeriodTo() {
        return this.updatePeriodTo;
    }
    /**
     * Gets the wifiNetworks property value. The wifiNetworks property
     * @return a {@link java.util.List<ControllersPutRequestBodySettingsWifiNetworks>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<ControllersPutRequestBodySettingsWifiNetworks> getWifiNetworks() {
        return this.wifiNetworks;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeDoubleValue("aclApiTimeout", this.getAclApiTimeout());
        writer.writeBooleanValue("aclEnabled", this.getAclEnabled());
        writer.writeEnumValue("aclPriority", this.getAclPriority());
        writer.writeEnumValue("internetConnectionPreference", this.getInternetConnectionPreference());
        writer.writeStringValue("internetConnectionWifiPassword", this.getInternetConnectionWifiPassword());
        writer.writeStringValue("internetConnectionWifiSsid", this.getInternetConnectionWifiSsid());
        writer.writeBooleanValue("ioReadOnly", this.getIoReadOnly());
        writer.writeBooleanValue("localStatusConsoleWrite", this.getLocalStatusConsoleWrite());
        writer.writeIntegerValue("relayPort", this.getRelayPort());
        writer.writeEnumValue("relayType", this.getRelayType());
        writer.writeBooleanValue("skipOtaUpdates", this.getSkipOtaUpdates());
        writer.writeIntegerValue("startRelayMs", this.getStartRelayMs());
        writer.writeStringValue("targetVersion", this.getTargetVersion());
        writer.writeEnumValue("updateFrequency", this.getUpdateFrequency());
        writer.writeOffsetDateTimeValue("updatePeriodFrom", this.getUpdatePeriodFrom());
        writer.writeOffsetDateTimeValue("updatePeriodTo", this.getUpdatePeriodTo());
        writer.writeCollectionOfObjectValues("wifiNetworks", this.getWifiNetworks());
        writer.writeAdditionalData(eu.tillor.sdk.internal.Json.nodeValues(this.getAdditionalData()));
    }
    /**
     * Sets the aclApiTimeout property value. The aclApiTimeout property
     * @param value Value to set for the aclApiTimeout property.
     */
    public void setAclApiTimeout(@jakarta.annotation.Nullable final Double value) {
        this.aclApiTimeout = value;
    }
    /**
     * Sets the aclEnabled property value. The aclEnabled property
     * @param value Value to set for the aclEnabled property.
     */
    public void setAclEnabled(@jakarta.annotation.Nullable final Boolean value) {
        this.aclEnabled = value;
    }
    /**
     * Sets the aclPriority property value. The aclPriority property
     * @param value Value to set for the aclPriority property.
     */
    public void setAclPriority(@jakarta.annotation.Nullable final ControllersPutRequestBodySettingsAclPriority value) {
        this.aclPriority = value;
    }
    /**
     * Sets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @param value Value to set for the AdditionalData property.
     */
    public void setAdditionalData(@jakarta.annotation.Nullable final Map<String, Object> value) {
        this.additionalData = value;
    }
    /**
     * Sets the internetConnectionPreference property value. The internetConnectionPreference property
     * @param value Value to set for the internetConnectionPreference property.
     */
    public void setInternetConnectionPreference(@jakarta.annotation.Nullable final ControllersPutRequestBodySettingsInternetConnectionPreference value) {
        this.internetConnectionPreference = value;
    }
    /**
     * Sets the internetConnectionWifiPassword property value. The internetConnectionWifiPassword property
     * @param value Value to set for the internetConnectionWifiPassword property.
     */
    public void setInternetConnectionWifiPassword(@jakarta.annotation.Nullable final String value) {
        this.internetConnectionWifiPassword = value;
    }
    /**
     * Sets the internetConnectionWifiSsid property value. The internetConnectionWifiSsid property
     * @param value Value to set for the internetConnectionWifiSsid property.
     */
    public void setInternetConnectionWifiSsid(@jakarta.annotation.Nullable final String value) {
        this.internetConnectionWifiSsid = value;
    }
    /**
     * Sets the ioReadOnly property value. The ioReadOnly property
     * @param value Value to set for the ioReadOnly property.
     */
    public void setIoReadOnly(@jakarta.annotation.Nullable final Boolean value) {
        this.ioReadOnly = value;
    }
    /**
     * Sets the localStatusConsoleWrite property value. The localStatusConsoleWrite property
     * @param value Value to set for the localStatusConsoleWrite property.
     */
    public void setLocalStatusConsoleWrite(@jakarta.annotation.Nullable final Boolean value) {
        this.localStatusConsoleWrite = value;
    }
    /**
     * Sets the relayPort property value. The relayPort property
     * @param value Value to set for the relayPort property.
     */
    public void setRelayPort(@jakarta.annotation.Nullable final Integer value) {
        this.relayPort = value;
    }
    /**
     * Sets the relayType property value. The relayType property
     * @param value Value to set for the relayType property.
     */
    public void setRelayType(@jakarta.annotation.Nullable final ControllersPutRequestBodySettingsRelayType value) {
        this.relayType = value;
    }
    /**
     * Sets the skipOtaUpdates property value. The skipOtaUpdates property
     * @param value Value to set for the skipOtaUpdates property.
     */
    public void setSkipOtaUpdates(@jakarta.annotation.Nullable final Boolean value) {
        this.skipOtaUpdates = value;
    }
    /**
     * Sets the startRelayMs property value. The startRelayMs property
     * @param value Value to set for the startRelayMs property.
     */
    public void setStartRelayMs(@jakarta.annotation.Nullable final Integer value) {
        this.startRelayMs = value;
    }
    /**
     * Sets the targetVersion property value. The targetVersion property
     * @param value Value to set for the targetVersion property.
     */
    public void setTargetVersion(@jakarta.annotation.Nullable final String value) {
        this.targetVersion = value;
    }
    /**
     * Sets the updateFrequency property value. The updateFrequency property
     * @param value Value to set for the updateFrequency property.
     */
    public void setUpdateFrequency(@jakarta.annotation.Nullable final ControllersPutRequestBodySettingsUpdateFrequency value) {
        this.updateFrequency = value;
    }
    /**
     * Sets the updatePeriodFrom property value. The updatePeriodFrom property
     * @param value Value to set for the updatePeriodFrom property.
     */
    public void setUpdatePeriodFrom(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.updatePeriodFrom = value;
    }
    /**
     * Sets the updatePeriodTo property value. The updatePeriodTo property
     * @param value Value to set for the updatePeriodTo property.
     */
    public void setUpdatePeriodTo(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.updatePeriodTo = value;
    }
    /**
     * Sets the wifiNetworks property value. The wifiNetworks property
     * @param value Value to set for the wifiNetworks property.
     */
    public void setWifiNetworks(@jakarta.annotation.Nullable final java.util.List<ControllersPutRequestBodySettingsWifiNetworks> value) {
        this.wifiNetworks = value;
    }
}
