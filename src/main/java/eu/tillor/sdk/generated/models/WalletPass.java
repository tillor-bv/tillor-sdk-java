package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import com.microsoft.kiota.serialization.UntypedNode;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class WalletPass implements AdditionalDataHolder, Parsable {
    /**
     * The accessMethodId property
     */
    private String accessMethodId;
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The appleLastRegisteredAt property
     */
    private OffsetDateTime appleLastRegisteredAt;
    /**
     * The appleLastUnregisteredAt property
     */
    private OffsetDateTime appleLastUnregisteredAt;
    /**
     * The authenticationToken property
     */
    private String authenticationToken;
    /**
     * The contentFingerprint property
     */
    private String contentFingerprint;
    /**
     * The contentVersion property
     */
    private String contentVersion;
    /**
     * The createdAt property
     */
    private OffsetDateTime createdAt;
    /**
     * The deviceBrowser property
     */
    private String deviceBrowser;
    /**
     * The deviceModel property
     */
    private String deviceModel;
    /**
     * The deviceName property
     */
    private String deviceName;
    /**
     * The deviceOs property
     */
    private String deviceOs;
    /**
     * The devicePlatform property
     */
    private String devicePlatform;
    /**
     * The deviceRawData property
     */
    private Object deviceRawData;
    /**
     * The id property
     */
    private String id;
    /**
     * The issuedUserAgent property
     */
    private String issuedUserAgent;
    /**
     * The issuedVia property
     */
    private WalletPassIssuedVia issuedVia;
    /**
     * The kind property
     */
    private WalletPassKind kind;
    /**
     * The nfcTagId property
     */
    private String nfcTagId;
    /**
     * The passTypeIdentifier property
     */
    private String passTypeIdentifier;
    /**
     * The provider property
     */
    private WalletPassProvider provider;
    /**
     * The serialNumber property
     */
    private String serialNumber;
    /**
     * The updatedAt property
     */
    private OffsetDateTime updatedAt;
    /**
     * The websiteShortCode property
     */
    private String websiteShortCode;
    /**
     * Instantiates a new {@link WalletPass} and sets the default values.
     */
    public WalletPass() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link WalletPass}
     */
    @jakarta.annotation.Nonnull
    public static WalletPass createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new WalletPass();
    }
    /**
     * Gets the accessMethodId property value. The accessMethodId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getAccessMethodId() {
        return this.accessMethodId;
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
     * Gets the appleLastRegisteredAt property value. The appleLastRegisteredAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getAppleLastRegisteredAt() {
        return this.appleLastRegisteredAt;
    }
    /**
     * Gets the appleLastUnregisteredAt property value. The appleLastUnregisteredAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getAppleLastUnregisteredAt() {
        return this.appleLastUnregisteredAt;
    }
    /**
     * Gets the authenticationToken property value. The authenticationToken property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getAuthenticationToken() {
        return this.authenticationToken;
    }
    /**
     * Gets the contentFingerprint property value. The contentFingerprint property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getContentFingerprint() {
        return this.contentFingerprint;
    }
    /**
     * Gets the contentVersion property value. The contentVersion property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getContentVersion() {
        return this.contentVersion;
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
     * Gets the deviceBrowser property value. The deviceBrowser property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getDeviceBrowser() {
        return this.deviceBrowser;
    }
    /**
     * Gets the deviceModel property value. The deviceModel property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getDeviceModel() {
        return this.deviceModel;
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
     * Gets the deviceOs property value. The deviceOs property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getDeviceOs() {
        return this.deviceOs;
    }
    /**
     * Gets the devicePlatform property value. The devicePlatform property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getDevicePlatform() {
        return this.devicePlatform;
    }
    /**
     * Gets the deviceRawData property value. The deviceRawData property
     * @return a {@link Object}: a Map, List, String, Number, Boolean or null
     */
    @jakarta.annotation.Nullable
    public Object getDeviceRawData() {
        return this.deviceRawData;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(23);
        deserializerMap.put("accessMethodId", (n) -> { this.setAccessMethodId(n.getStringValue()); });
        deserializerMap.put("appleLastRegisteredAt", (n) -> { this.setAppleLastRegisteredAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("appleLastUnregisteredAt", (n) -> { this.setAppleLastUnregisteredAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("authenticationToken", (n) -> { this.setAuthenticationToken(n.getStringValue()); });
        deserializerMap.put("contentFingerprint", (n) -> { this.setContentFingerprint(n.getStringValue()); });
        deserializerMap.put("contentVersion", (n) -> { this.setContentVersion(n.getStringValue()); });
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("deviceBrowser", (n) -> { this.setDeviceBrowser(n.getStringValue()); });
        deserializerMap.put("deviceModel", (n) -> { this.setDeviceModel(n.getStringValue()); });
        deserializerMap.put("deviceName", (n) -> { this.setDeviceName(n.getStringValue()); });
        deserializerMap.put("deviceOs", (n) -> { this.setDeviceOs(n.getStringValue()); });
        deserializerMap.put("devicePlatform", (n) -> { this.setDevicePlatform(n.getStringValue()); });
        deserializerMap.put("deviceRawData", (n) -> { this.setDeviceRawData(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("issuedUserAgent", (n) -> { this.setIssuedUserAgent(n.getStringValue()); });
        deserializerMap.put("issuedVia", (n) -> { this.setIssuedVia(n.getEnumValue(WalletPassIssuedVia::forValue)); });
        deserializerMap.put("kind", (n) -> { this.setKind(n.getEnumValue(WalletPassKind::forValue)); });
        deserializerMap.put("nfcTagId", (n) -> { this.setNfcTagId(n.getStringValue()); });
        deserializerMap.put("passTypeIdentifier", (n) -> { this.setPassTypeIdentifier(n.getStringValue()); });
        deserializerMap.put("provider", (n) -> { this.setProvider(n.getEnumValue(WalletPassProvider::forValue)); });
        deserializerMap.put("serialNumber", (n) -> { this.setSerialNumber(n.getStringValue()); });
        deserializerMap.put("updatedAt", (n) -> { this.setUpdatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("websiteShortCode", (n) -> { this.setWebsiteShortCode(n.getStringValue()); });
        return deserializerMap;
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
     * Gets the issuedUserAgent property value. The issuedUserAgent property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getIssuedUserAgent() {
        return this.issuedUserAgent;
    }
    /**
     * Gets the issuedVia property value. The issuedVia property
     * @return a {@link WalletPassIssuedVia}
     */
    @jakarta.annotation.Nullable
    public WalletPassIssuedVia getIssuedVia() {
        return this.issuedVia;
    }
    /**
     * Gets the kind property value. The kind property
     * @return a {@link WalletPassKind}
     */
    @jakarta.annotation.Nullable
    public WalletPassKind getKind() {
        return this.kind;
    }
    /**
     * Gets the nfcTagId property value. The nfcTagId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getNfcTagId() {
        return this.nfcTagId;
    }
    /**
     * Gets the passTypeIdentifier property value. The passTypeIdentifier property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getPassTypeIdentifier() {
        return this.passTypeIdentifier;
    }
    /**
     * Gets the provider property value. The provider property
     * @return a {@link WalletPassProvider}
     */
    @jakarta.annotation.Nullable
    public WalletPassProvider getProvider() {
        return this.provider;
    }
    /**
     * Gets the serialNumber property value. The serialNumber property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getSerialNumber() {
        return this.serialNumber;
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
     * Gets the websiteShortCode property value. The websiteShortCode property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getWebsiteShortCode() {
        return this.websiteShortCode;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("accessMethodId", this.getAccessMethodId());
        writer.writeOffsetDateTimeValue("appleLastRegisteredAt", this.getAppleLastRegisteredAt());
        writer.writeOffsetDateTimeValue("appleLastUnregisteredAt", this.getAppleLastUnregisteredAt());
        writer.writeStringValue("authenticationToken", this.getAuthenticationToken());
        writer.writeStringValue("contentFingerprint", this.getContentFingerprint());
        writer.writeStringValue("contentVersion", this.getContentVersion());
        writer.writeOffsetDateTimeValue("createdAt", this.getCreatedAt());
        writer.writeStringValue("deviceBrowser", this.getDeviceBrowser());
        writer.writeStringValue("deviceModel", this.getDeviceModel());
        writer.writeStringValue("deviceName", this.getDeviceName());
        writer.writeStringValue("deviceOs", this.getDeviceOs());
        writer.writeStringValue("devicePlatform", this.getDevicePlatform());
        writer.writeObjectValue("deviceRawData", eu.tillor.sdk.internal.Json.toNode(this.getDeviceRawData()));
        writer.writeStringValue("id", this.getId());
        writer.writeStringValue("issuedUserAgent", this.getIssuedUserAgent());
        writer.writeEnumValue("issuedVia", this.getIssuedVia());
        writer.writeEnumValue("kind", this.getKind());
        writer.writeStringValue("nfcTagId", this.getNfcTagId());
        writer.writeStringValue("passTypeIdentifier", this.getPassTypeIdentifier());
        writer.writeEnumValue("provider", this.getProvider());
        writer.writeStringValue("serialNumber", this.getSerialNumber());
        writer.writeOffsetDateTimeValue("updatedAt", this.getUpdatedAt());
        writer.writeStringValue("websiteShortCode", this.getWebsiteShortCode());
        writer.writeAdditionalData(eu.tillor.sdk.internal.Json.nodeValues(this.getAdditionalData()));
    }
    /**
     * Sets the accessMethodId property value. The accessMethodId property
     * @param value Value to set for the accessMethodId property.
     */
    public void setAccessMethodId(@jakarta.annotation.Nullable final String value) {
        this.accessMethodId = value;
    }
    /**
     * Sets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @param value Value to set for the AdditionalData property.
     */
    public void setAdditionalData(@jakarta.annotation.Nullable final Map<String, Object> value) {
        this.additionalData = value;
    }
    /**
     * Sets the appleLastRegisteredAt property value. The appleLastRegisteredAt property
     * @param value Value to set for the appleLastRegisteredAt property.
     */
    public void setAppleLastRegisteredAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.appleLastRegisteredAt = value;
    }
    /**
     * Sets the appleLastUnregisteredAt property value. The appleLastUnregisteredAt property
     * @param value Value to set for the appleLastUnregisteredAt property.
     */
    public void setAppleLastUnregisteredAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.appleLastUnregisteredAt = value;
    }
    /**
     * Sets the authenticationToken property value. The authenticationToken property
     * @param value Value to set for the authenticationToken property.
     */
    public void setAuthenticationToken(@jakarta.annotation.Nullable final String value) {
        this.authenticationToken = value;
    }
    /**
     * Sets the contentFingerprint property value. The contentFingerprint property
     * @param value Value to set for the contentFingerprint property.
     */
    public void setContentFingerprint(@jakarta.annotation.Nullable final String value) {
        this.contentFingerprint = value;
    }
    /**
     * Sets the contentVersion property value. The contentVersion property
     * @param value Value to set for the contentVersion property.
     */
    public void setContentVersion(@jakarta.annotation.Nullable final String value) {
        this.contentVersion = value;
    }
    /**
     * Sets the createdAt property value. The createdAt property
     * @param value Value to set for the createdAt property.
     */
    public void setCreatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.createdAt = value;
    }
    /**
     * Sets the deviceBrowser property value. The deviceBrowser property
     * @param value Value to set for the deviceBrowser property.
     */
    public void setDeviceBrowser(@jakarta.annotation.Nullable final String value) {
        this.deviceBrowser = value;
    }
    /**
     * Sets the deviceModel property value. The deviceModel property
     * @param value Value to set for the deviceModel property.
     */
    public void setDeviceModel(@jakarta.annotation.Nullable final String value) {
        this.deviceModel = value;
    }
    /**
     * Sets the deviceName property value. The deviceName property
     * @param value Value to set for the deviceName property.
     */
    public void setDeviceName(@jakarta.annotation.Nullable final String value) {
        this.deviceName = value;
    }
    /**
     * Sets the deviceOs property value. The deviceOs property
     * @param value Value to set for the deviceOs property.
     */
    public void setDeviceOs(@jakarta.annotation.Nullable final String value) {
        this.deviceOs = value;
    }
    /**
     * Sets the devicePlatform property value. The devicePlatform property
     * @param value Value to set for the devicePlatform property.
     */
    public void setDevicePlatform(@jakarta.annotation.Nullable final String value) {
        this.devicePlatform = value;
    }
    /**
     * Sets the deviceRawData property value. The deviceRawData property
     * @param value Value to set for the deviceRawData property.
     */
    public void setDeviceRawData(@jakarta.annotation.Nullable final Object value) {
        this.deviceRawData = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the issuedUserAgent property value. The issuedUserAgent property
     * @param value Value to set for the issuedUserAgent property.
     */
    public void setIssuedUserAgent(@jakarta.annotation.Nullable final String value) {
        this.issuedUserAgent = value;
    }
    /**
     * Sets the issuedVia property value. The issuedVia property
     * @param value Value to set for the issuedVia property.
     */
    public void setIssuedVia(@jakarta.annotation.Nullable final WalletPassIssuedVia value) {
        this.issuedVia = value;
    }
    /**
     * Sets the kind property value. The kind property
     * @param value Value to set for the kind property.
     */
    public void setKind(@jakarta.annotation.Nullable final WalletPassKind value) {
        this.kind = value;
    }
    /**
     * Sets the nfcTagId property value. The nfcTagId property
     * @param value Value to set for the nfcTagId property.
     */
    public void setNfcTagId(@jakarta.annotation.Nullable final String value) {
        this.nfcTagId = value;
    }
    /**
     * Sets the passTypeIdentifier property value. The passTypeIdentifier property
     * @param value Value to set for the passTypeIdentifier property.
     */
    public void setPassTypeIdentifier(@jakarta.annotation.Nullable final String value) {
        this.passTypeIdentifier = value;
    }
    /**
     * Sets the provider property value. The provider property
     * @param value Value to set for the provider property.
     */
    public void setProvider(@jakarta.annotation.Nullable final WalletPassProvider value) {
        this.provider = value;
    }
    /**
     * Sets the serialNumber property value. The serialNumber property
     * @param value Value to set for the serialNumber property.
     */
    public void setSerialNumber(@jakarta.annotation.Nullable final String value) {
        this.serialNumber = value;
    }
    /**
     * Sets the updatedAt property value. The updatedAt property
     * @param value Value to set for the updatedAt property.
     */
    public void setUpdatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.updatedAt = value;
    }
    /**
     * Sets the websiteShortCode property value. The websiteShortCode property
     * @param value Value to set for the websiteShortCode property.
     */
    public void setWebsiteShortCode(@jakarta.annotation.Nullable final String value) {
        this.websiteShortCode = value;
    }
}
