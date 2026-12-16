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
public class ControllerWithRelations implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * Only in the response when the request has `include=auditLogs`.
     */
    private java.util.List<AuditLog> auditLogs;
    /**
     * The commandManifest property
     */
    private Object commandManifest;
    /**
     * Only in the response when the request has `include=controllerGroup`.
     */
    private ControllerWithRelationsControllerGroup controllerGroup;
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
     * Only in the response when the request has `include=eventLogs`.
     */
    private java.util.List<EventLog> eventLogs;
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
     * Only in the response when the request has `include=nfcTagTransactions`.
     */
    private java.util.List<NfcTagTransaction> nfcTagTransactions;
    /**
     * Only in the response when the request has `include=paymentPoint`.
     */
    private ControllerWithRelationsPaymentPoint paymentPoint;
    /**
     * The paymentPointId property
     */
    private String paymentPointId;
    /**
     * The publicKeyPem property
     */
    private String publicKeyPem;
    /**
     * Only in the response when the request has `include=settings`.
     */
    private ControllerWithRelationsSettings settings;
    /**
     * The shortCode property
     */
    private String shortCode;
    /**
     * Only in the response when the request has `include=tariffPlan`.
     */
    private ControllerWithRelationsTariffPlan tariffPlan;
    /**
     * The tariffPlanId property
     */
    private String tariffPlanId;
    /**
     * The type property
     */
    private ControllerWithRelationsType type;
    /**
     * The updatedAt property
     */
    private OffsetDateTime updatedAt;
    /**
     * The version property
     */
    private String version;
    /**
     * Instantiates a new {@link ControllerWithRelations} and sets the default values.
     */
    public ControllerWithRelations() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link ControllerWithRelations}
     */
    @jakarta.annotation.Nonnull
    public static ControllerWithRelations createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new ControllerWithRelations();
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
     * Gets the auditLogs property value. Only in the response when the request has `include=auditLogs`.
     * @return a {@link java.util.List<AuditLog>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<AuditLog> getAuditLogs() {
        return this.auditLogs;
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
     * Gets the controllerGroup property value. Only in the response when the request has `include=controllerGroup`.
     * @return a {@link ControllerWithRelationsControllerGroup}
     */
    @jakarta.annotation.Nullable
    public ControllerWithRelationsControllerGroup getControllerGroup() {
        return this.controllerGroup;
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
     * Gets the eventLogs property value. Only in the response when the request has `include=eventLogs`.
     * @return a {@link java.util.List<EventLog>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<EventLog> getEventLogs() {
        return this.eventLogs;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(25);
        deserializerMap.put("auditLogs", (n) -> { this.setAuditLogs(n.getCollectionOfObjectValues(AuditLog::createFromDiscriminatorValue)); });
        deserializerMap.put("commandManifest", (n) -> { this.setCommandManifest(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        deserializerMap.put("controllerGroup", (n) -> { this.setControllerGroup(n.getObjectValue(ControllerWithRelationsControllerGroup::createFromDiscriminatorValue)); });
        deserializerMap.put("controllerGroupId", (n) -> { this.setControllerGroupId(n.getStringValue()); });
        deserializerMap.put("controllerSettingsId", (n) -> { this.setControllerSettingsId(n.getStringValue()); });
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("efuseId", (n) -> { this.setEfuseId(n.getStringValue()); });
        deserializerMap.put("eventLogs", (n) -> { this.setEventLogs(n.getCollectionOfObjectValues(EventLog::createFromDiscriminatorValue)); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("lastSeenAt", (n) -> { this.setLastSeenAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("lastSyncAt", (n) -> { this.setLastSyncAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("metadata", (n) -> { this.setMetadata(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        deserializerMap.put("model", (n) -> { this.setModel(n.getStringValue()); });
        deserializerMap.put("name", (n) -> { this.setName(n.getStringValue()); });
        deserializerMap.put("nfcTagTransactions", (n) -> { this.setNfcTagTransactions(n.getCollectionOfObjectValues(NfcTagTransaction::createFromDiscriminatorValue)); });
        deserializerMap.put("paymentPoint", (n) -> { this.setPaymentPoint(n.getObjectValue(ControllerWithRelationsPaymentPoint::createFromDiscriminatorValue)); });
        deserializerMap.put("paymentPointId", (n) -> { this.setPaymentPointId(n.getStringValue()); });
        deserializerMap.put("publicKeyPem", (n) -> { this.setPublicKeyPem(n.getStringValue()); });
        deserializerMap.put("settings", (n) -> { this.setSettings(n.getObjectValue(ControllerWithRelationsSettings::createFromDiscriminatorValue)); });
        deserializerMap.put("shortCode", (n) -> { this.setShortCode(n.getStringValue()); });
        deserializerMap.put("tariffPlan", (n) -> { this.setTariffPlan(n.getObjectValue(ControllerWithRelationsTariffPlan::createFromDiscriminatorValue)); });
        deserializerMap.put("tariffPlanId", (n) -> { this.setTariffPlanId(n.getStringValue()); });
        deserializerMap.put("type", (n) -> { this.setType(n.getEnumValue(ControllerWithRelationsType::forValue)); });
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
     * Gets the nfcTagTransactions property value. Only in the response when the request has `include=nfcTagTransactions`.
     * @return a {@link java.util.List<NfcTagTransaction>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<NfcTagTransaction> getNfcTagTransactions() {
        return this.nfcTagTransactions;
    }
    /**
     * Gets the paymentPoint property value. Only in the response when the request has `include=paymentPoint`.
     * @return a {@link ControllerWithRelationsPaymentPoint}
     */
    @jakarta.annotation.Nullable
    public ControllerWithRelationsPaymentPoint getPaymentPoint() {
        return this.paymentPoint;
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
     * Gets the settings property value. Only in the response when the request has `include=settings`.
     * @return a {@link ControllerWithRelationsSettings}
     */
    @jakarta.annotation.Nullable
    public ControllerWithRelationsSettings getSettings() {
        return this.settings;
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
     * Gets the tariffPlan property value. Only in the response when the request has `include=tariffPlan`.
     * @return a {@link ControllerWithRelationsTariffPlan}
     */
    @jakarta.annotation.Nullable
    public ControllerWithRelationsTariffPlan getTariffPlan() {
        return this.tariffPlan;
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
     * @return a {@link ControllerWithRelationsType}
     */
    @jakarta.annotation.Nullable
    public ControllerWithRelationsType getType() {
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
        writer.writeCollectionOfObjectValues("auditLogs", this.getAuditLogs());
        writer.writeObjectValue("commandManifest", eu.tillor.sdk.internal.Json.toNode(this.getCommandManifest()));
        writer.writeObjectValue("controllerGroup", this.getControllerGroup());
        writer.writeStringValue("controllerGroupId", this.getControllerGroupId());
        writer.writeStringValue("controllerSettingsId", this.getControllerSettingsId());
        writer.writeOffsetDateTimeValue("createdAt", this.getCreatedAt());
        writer.writeStringValue("efuseId", this.getEfuseId());
        writer.writeCollectionOfObjectValues("eventLogs", this.getEventLogs());
        writer.writeStringValue("id", this.getId());
        writer.writeOffsetDateTimeValue("lastSeenAt", this.getLastSeenAt());
        writer.writeOffsetDateTimeValue("lastSyncAt", this.getLastSyncAt());
        writer.writeObjectValue("metadata", eu.tillor.sdk.internal.Json.toNode(this.getMetadata()));
        writer.writeStringValue("model", this.getModel());
        writer.writeStringValue("name", this.getName());
        writer.writeCollectionOfObjectValues("nfcTagTransactions", this.getNfcTagTransactions());
        writer.writeObjectValue("paymentPoint", this.getPaymentPoint());
        writer.writeStringValue("paymentPointId", this.getPaymentPointId());
        writer.writeStringValue("publicKeyPem", this.getPublicKeyPem());
        writer.writeObjectValue("settings", this.getSettings());
        writer.writeStringValue("shortCode", this.getShortCode());
        writer.writeObjectValue("tariffPlan", this.getTariffPlan());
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
     * Sets the auditLogs property value. Only in the response when the request has `include=auditLogs`.
     * @param value Value to set for the auditLogs property.
     */
    public void setAuditLogs(@jakarta.annotation.Nullable final java.util.List<AuditLog> value) {
        this.auditLogs = value;
    }
    /**
     * Sets the commandManifest property value. The commandManifest property
     * @param value Value to set for the commandManifest property.
     */
    public void setCommandManifest(@jakarta.annotation.Nullable final Object value) {
        this.commandManifest = value;
    }
    /**
     * Sets the controllerGroup property value. Only in the response when the request has `include=controllerGroup`.
     * @param value Value to set for the controllerGroup property.
     */
    public void setControllerGroup(@jakarta.annotation.Nullable final ControllerWithRelationsControllerGroup value) {
        this.controllerGroup = value;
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
     * Sets the eventLogs property value. Only in the response when the request has `include=eventLogs`.
     * @param value Value to set for the eventLogs property.
     */
    public void setEventLogs(@jakarta.annotation.Nullable final java.util.List<EventLog> value) {
        this.eventLogs = value;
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
     * Sets the nfcTagTransactions property value. Only in the response when the request has `include=nfcTagTransactions`.
     * @param value Value to set for the nfcTagTransactions property.
     */
    public void setNfcTagTransactions(@jakarta.annotation.Nullable final java.util.List<NfcTagTransaction> value) {
        this.nfcTagTransactions = value;
    }
    /**
     * Sets the paymentPoint property value. Only in the response when the request has `include=paymentPoint`.
     * @param value Value to set for the paymentPoint property.
     */
    public void setPaymentPoint(@jakarta.annotation.Nullable final ControllerWithRelationsPaymentPoint value) {
        this.paymentPoint = value;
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
     * Sets the settings property value. Only in the response when the request has `include=settings`.
     * @param value Value to set for the settings property.
     */
    public void setSettings(@jakarta.annotation.Nullable final ControllerWithRelationsSettings value) {
        this.settings = value;
    }
    /**
     * Sets the shortCode property value. The shortCode property
     * @param value Value to set for the shortCode property.
     */
    public void setShortCode(@jakarta.annotation.Nullable final String value) {
        this.shortCode = value;
    }
    /**
     * Sets the tariffPlan property value. Only in the response when the request has `include=tariffPlan`.
     * @param value Value to set for the tariffPlan property.
     */
    public void setTariffPlan(@jakarta.annotation.Nullable final ControllerWithRelationsTariffPlan value) {
        this.tariffPlan = value;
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
    public void setType(@jakarta.annotation.Nullable final ControllerWithRelationsType value) {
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
