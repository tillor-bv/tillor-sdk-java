package eu.tillor.sdk.generated.orgs.item.connectordevicekeys;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class ConnectorDeviceKeysPostResponse implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The adoptedById property
     */
    private String adoptedById;
    /**
     * The createdAt property
     */
    private OffsetDateTime createdAt;
    /**
     * The deviceId property
     */
    private String deviceId;
    /**
     * The fingerprint property
     */
    private String fingerprint;
    /**
     * The id property
     */
    private String id;
    /**
     * The lastHeartbeatAt property
     */
    private OffsetDateTime lastHeartbeatAt;
    /**
     * The lastProofAt property
     */
    private OffsetDateTime lastProofAt;
    /**
     * The name property
     */
    private String name;
    /**
     * The publicKey property
     */
    private String publicKey;
    /**
     * The revokedAt property
     */
    private OffsetDateTime revokedAt;
    /**
     * The userId property
     */
    private String userId;
    /**
     * Instantiates a new {@link ConnectorDeviceKeysPostResponse} and sets the default values.
     */
    public ConnectorDeviceKeysPostResponse() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link ConnectorDeviceKeysPostResponse}
     */
    @jakarta.annotation.Nonnull
    public static ConnectorDeviceKeysPostResponse createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new ConnectorDeviceKeysPostResponse();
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
     * Gets the adoptedById property value. The adoptedById property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getAdoptedById() {
        return this.adoptedById;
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
     * Gets the deviceId property value. The deviceId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getDeviceId() {
        return this.deviceId;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(11);
        deserializerMap.put("adoptedById", (n) -> { this.setAdoptedById(n.getStringValue()); });
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("deviceId", (n) -> { this.setDeviceId(n.getStringValue()); });
        deserializerMap.put("fingerprint", (n) -> { this.setFingerprint(n.getStringValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("lastHeartbeatAt", (n) -> { this.setLastHeartbeatAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("lastProofAt", (n) -> { this.setLastProofAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("name", (n) -> { this.setName(n.getStringValue()); });
        deserializerMap.put("publicKey", (n) -> { this.setPublicKey(n.getStringValue()); });
        deserializerMap.put("revokedAt", (n) -> { this.setRevokedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("userId", (n) -> { this.setUserId(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the fingerprint property value. The fingerprint property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getFingerprint() {
        return this.fingerprint;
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
     * Gets the lastHeartbeatAt property value. The lastHeartbeatAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getLastHeartbeatAt() {
        return this.lastHeartbeatAt;
    }
    /**
     * Gets the lastProofAt property value. The lastProofAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getLastProofAt() {
        return this.lastProofAt;
    }
    /**
     * Gets the name property value. The name property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getName() {
        return this.name;
    }
    /**
     * Gets the publicKey property value. The publicKey property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getPublicKey() {
        return this.publicKey;
    }
    /**
     * Gets the revokedAt property value. The revokedAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getRevokedAt() {
        return this.revokedAt;
    }
    /**
     * Gets the userId property value. The userId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getUserId() {
        return this.userId;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("adoptedById", this.getAdoptedById());
        writer.writeOffsetDateTimeValue("createdAt", this.getCreatedAt());
        writer.writeStringValue("deviceId", this.getDeviceId());
        writer.writeStringValue("fingerprint", this.getFingerprint());
        writer.writeStringValue("id", this.getId());
        writer.writeOffsetDateTimeValue("lastHeartbeatAt", this.getLastHeartbeatAt());
        writer.writeOffsetDateTimeValue("lastProofAt", this.getLastProofAt());
        writer.writeStringValue("name", this.getName());
        writer.writeStringValue("publicKey", this.getPublicKey());
        writer.writeOffsetDateTimeValue("revokedAt", this.getRevokedAt());
        writer.writeStringValue("userId", this.getUserId());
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
     * Sets the adoptedById property value. The adoptedById property
     * @param value Value to set for the adoptedById property.
     */
    public void setAdoptedById(@jakarta.annotation.Nullable final String value) {
        this.adoptedById = value;
    }
    /**
     * Sets the createdAt property value. The createdAt property
     * @param value Value to set for the createdAt property.
     */
    public void setCreatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.createdAt = value;
    }
    /**
     * Sets the deviceId property value. The deviceId property
     * @param value Value to set for the deviceId property.
     */
    public void setDeviceId(@jakarta.annotation.Nullable final String value) {
        this.deviceId = value;
    }
    /**
     * Sets the fingerprint property value. The fingerprint property
     * @param value Value to set for the fingerprint property.
     */
    public void setFingerprint(@jakarta.annotation.Nullable final String value) {
        this.fingerprint = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the lastHeartbeatAt property value. The lastHeartbeatAt property
     * @param value Value to set for the lastHeartbeatAt property.
     */
    public void setLastHeartbeatAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.lastHeartbeatAt = value;
    }
    /**
     * Sets the lastProofAt property value. The lastProofAt property
     * @param value Value to set for the lastProofAt property.
     */
    public void setLastProofAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.lastProofAt = value;
    }
    /**
     * Sets the name property value. The name property
     * @param value Value to set for the name property.
     */
    public void setName(@jakarta.annotation.Nullable final String value) {
        this.name = value;
    }
    /**
     * Sets the publicKey property value. The publicKey property
     * @param value Value to set for the publicKey property.
     */
    public void setPublicKey(@jakarta.annotation.Nullable final String value) {
        this.publicKey = value;
    }
    /**
     * Sets the revokedAt property value. The revokedAt property
     * @param value Value to set for the revokedAt property.
     */
    public void setRevokedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.revokedAt = value;
    }
    /**
     * Sets the userId property value. The userId property
     * @param value Value to set for the userId property.
     */
    public void setUserId(@jakarta.annotation.Nullable final String value) {
        this.userId = value;
    }
}
