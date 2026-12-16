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
/**
 * Only in the response when the request has `include=controller`.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class NfcTagTransactionWithControllerAndNfcTagController implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The commandManifest property
     */
    private Object commandManifest;
    /**
     * The controllerGroupId property
     */
    private String controllerGroupId;
    /**
     * The controllerSettingsId property
     */
    private String controllerSettingsId;
    /**
     * The createdAt property
     */
    private OffsetDateTime createdAt;
    /**
     * The efuseId property
     */
    private String efuseId;
    /**
     * The id property
     */
    private String id;
    /**
     * The lastSeenAt property
     */
    private OffsetDateTime lastSeenAt;
    /**
     * The lastSyncAt property
     */
    private OffsetDateTime lastSyncAt;
    /**
     * The metadata property
     */
    private Object metadata;
    /**
     * The model property
     */
    private String model;
    /**
     * The name property
     */
    private String name;
    /**
     * The paymentPointId property
     */
    private String paymentPointId;
    /**
     * The publicKeyPem property
     */
    private String publicKeyPem;
    /**
     * The shortCode property
     */
    private String shortCode;
    /**
     * The tariffPlanId property
     */
    private String tariffPlanId;
    /**
     * The type property
     */
    private NfcTagTransactionWithControllerAndNfcTagControllerType type;
    /**
     * The updatedAt property
     */
    private OffsetDateTime updatedAt;
    /**
     * The version property
     */
    private String version;
    /**
     * Instantiates a new {@link NfcTagTransactionWithControllerAndNfcTagController} and sets the default values.
     */
    public NfcTagTransactionWithControllerAndNfcTagController() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link NfcTagTransactionWithControllerAndNfcTagController}
     */
    @jakarta.annotation.Nonnull
    public static NfcTagTransactionWithControllerAndNfcTagController createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new NfcTagTransactionWithControllerAndNfcTagController();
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
     * Gets the commandManifest property value. The commandManifest property
     * @return a {@link Object}: a Map, List, String, Number, Boolean or null
     */
    @jakarta.annotation.Nullable
    public Object getCommandManifest() {
        return this.commandManifest;
    }
    /**
     * Gets the controllerGroupId property value. The controllerGroupId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getControllerGroupId() {
        return this.controllerGroupId;
    }
    /**
     * Gets the controllerSettingsId property value. The controllerSettingsId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getControllerSettingsId() {
        return this.controllerSettingsId;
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
     * Gets the efuseId property value. The efuseId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getEfuseId() {
        return this.efuseId;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(18);
        deserializerMap.put("commandManifest", (n) -> { this.setCommandManifest(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        deserializerMap.put("controllerGroupId", (n) -> { this.setControllerGroupId(n.getStringValue()); });
        deserializerMap.put("controllerSettingsId", (n) -> { this.setControllerSettingsId(n.getStringValue()); });
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("efuseId", (n) -> { this.setEfuseId(n.getStringValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("lastSeenAt", (n) -> { this.setLastSeenAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("lastSyncAt", (n) -> { this.setLastSyncAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("metadata", (n) -> { this.setMetadata(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        deserializerMap.put("model", (n) -> { this.setModel(n.getStringValue()); });
        deserializerMap.put("name", (n) -> { this.setName(n.getStringValue()); });
        deserializerMap.put("paymentPointId", (n) -> { this.setPaymentPointId(n.getStringValue()); });
        deserializerMap.put("publicKeyPem", (n) -> { this.setPublicKeyPem(n.getStringValue()); });
        deserializerMap.put("shortCode", (n) -> { this.setShortCode(n.getStringValue()); });
        deserializerMap.put("tariffPlanId", (n) -> { this.setTariffPlanId(n.getStringValue()); });
        deserializerMap.put("type", (n) -> { this.setType(n.getEnumValue(NfcTagTransactionWithControllerAndNfcTagControllerType::forValue)); });
        deserializerMap.put("updatedAt", (n) -> { this.setUpdatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("version", (n) -> { this.setVersion(n.getStringValue()); });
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
     * Gets the lastSeenAt property value. The lastSeenAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getLastSeenAt() {
        return this.lastSeenAt;
    }
    /**
     * Gets the lastSyncAt property value. The lastSyncAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getLastSyncAt() {
        return this.lastSyncAt;
    }
    /**
     * Gets the metadata property value. The metadata property
     * @return a {@link Object}: a Map, List, String, Number, Boolean or null
     */
    @jakarta.annotation.Nullable
    public Object getMetadata() {
        return this.metadata;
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
     * Gets the name property value. The name property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getName() {
        return this.name;
    }
    /**
     * Gets the paymentPointId property value. The paymentPointId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getPaymentPointId() {
        return this.paymentPointId;
    }
    /**
     * Gets the publicKeyPem property value. The publicKeyPem property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getPublicKeyPem() {
        return this.publicKeyPem;
    }
    /**
     * Gets the shortCode property value. The shortCode property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getShortCode() {
        return this.shortCode;
    }
    /**
     * Gets the tariffPlanId property value. The tariffPlanId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getTariffPlanId() {
        return this.tariffPlanId;
    }
    /**
     * Gets the type property value. The type property
     * @return a {@link NfcTagTransactionWithControllerAndNfcTagControllerType}
     */
    @jakarta.annotation.Nullable
    public NfcTagTransactionWithControllerAndNfcTagControllerType getType() {
        return this.type;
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
     * Gets the version property value. The version property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getVersion() {
        return this.version;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("commandManifest", eu.tillor.sdk.internal.Json.toNode(this.getCommandManifest()));
        writer.writeStringValue("controllerGroupId", this.getControllerGroupId());
        writer.writeStringValue("controllerSettingsId", this.getControllerSettingsId());
        writer.writeOffsetDateTimeValue("createdAt", this.getCreatedAt());
        writer.writeStringValue("efuseId", this.getEfuseId());
        writer.writeStringValue("id", this.getId());
        writer.writeOffsetDateTimeValue("lastSeenAt", this.getLastSeenAt());
        writer.writeOffsetDateTimeValue("lastSyncAt", this.getLastSyncAt());
        writer.writeObjectValue("metadata", eu.tillor.sdk.internal.Json.toNode(this.getMetadata()));
        writer.writeStringValue("model", this.getModel());
        writer.writeStringValue("name", this.getName());
        writer.writeStringValue("paymentPointId", this.getPaymentPointId());
        writer.writeStringValue("publicKeyPem", this.getPublicKeyPem());
        writer.writeStringValue("shortCode", this.getShortCode());
        writer.writeStringValue("tariffPlanId", this.getTariffPlanId());
        writer.writeEnumValue("type", this.getType());
        writer.writeOffsetDateTimeValue("updatedAt", this.getUpdatedAt());
        writer.writeStringValue("version", this.getVersion());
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
     * Sets the commandManifest property value. The commandManifest property
     * @param value Value to set for the commandManifest property.
     */
    public void setCommandManifest(@jakarta.annotation.Nullable final Object value) {
        this.commandManifest = value;
    }
    /**
     * Sets the controllerGroupId property value. The controllerGroupId property
     * @param value Value to set for the controllerGroupId property.
     */
    public void setControllerGroupId(@jakarta.annotation.Nullable final String value) {
        this.controllerGroupId = value;
    }
    /**
     * Sets the controllerSettingsId property value. The controllerSettingsId property
     * @param value Value to set for the controllerSettingsId property.
     */
    public void setControllerSettingsId(@jakarta.annotation.Nullable final String value) {
        this.controllerSettingsId = value;
    }
    /**
     * Sets the createdAt property value. The createdAt property
     * @param value Value to set for the createdAt property.
     */
    public void setCreatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.createdAt = value;
    }
    /**
     * Sets the efuseId property value. The efuseId property
     * @param value Value to set for the efuseId property.
     */
    public void setEfuseId(@jakarta.annotation.Nullable final String value) {
        this.efuseId = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the lastSeenAt property value. The lastSeenAt property
     * @param value Value to set for the lastSeenAt property.
     */
    public void setLastSeenAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.lastSeenAt = value;
    }
    /**
     * Sets the lastSyncAt property value. The lastSyncAt property
     * @param value Value to set for the lastSyncAt property.
     */
    public void setLastSyncAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.lastSyncAt = value;
    }
    /**
     * Sets the metadata property value. The metadata property
     * @param value Value to set for the metadata property.
     */
    public void setMetadata(@jakarta.annotation.Nullable final Object value) {
        this.metadata = value;
    }
    /**
     * Sets the model property value. The model property
     * @param value Value to set for the model property.
     */
    public void setModel(@jakarta.annotation.Nullable final String value) {
        this.model = value;
    }
    /**
     * Sets the name property value. The name property
     * @param value Value to set for the name property.
     */
    public void setName(@jakarta.annotation.Nullable final String value) {
        this.name = value;
    }
    /**
     * Sets the paymentPointId property value. The paymentPointId property
     * @param value Value to set for the paymentPointId property.
     */
    public void setPaymentPointId(@jakarta.annotation.Nullable final String value) {
        this.paymentPointId = value;
    }
    /**
     * Sets the publicKeyPem property value. The publicKeyPem property
     * @param value Value to set for the publicKeyPem property.
     */
    public void setPublicKeyPem(@jakarta.annotation.Nullable final String value) {
        this.publicKeyPem = value;
    }
    /**
     * Sets the shortCode property value. The shortCode property
     * @param value Value to set for the shortCode property.
     */
    public void setShortCode(@jakarta.annotation.Nullable final String value) {
        this.shortCode = value;
    }
    /**
     * Sets the tariffPlanId property value. The tariffPlanId property
     * @param value Value to set for the tariffPlanId property.
     */
    public void setTariffPlanId(@jakarta.annotation.Nullable final String value) {
        this.tariffPlanId = value;
    }
    /**
     * Sets the type property value. The type property
     * @param value Value to set for the type property.
     */
    public void setType(@jakarta.annotation.Nullable final NfcTagTransactionWithControllerAndNfcTagControllerType value) {
        this.type = value;
    }
    /**
     * Sets the updatedAt property value. The updatedAt property
     * @param value Value to set for the updatedAt property.
     */
    public void setUpdatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.updatedAt = value;
    }
    /**
     * Sets the version property value. The version property
     * @param value Value to set for the version property.
     */
    public void setVersion(@jakarta.annotation.Nullable final String value) {
        this.version = value;
    }
}
