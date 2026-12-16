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
public class AccessPointWithRelations implements AdditionalDataHolder, Parsable {
    /**
     * Only in the response when the request has `include=accessControllerLinks`.
     */
    private java.util.List<AccessPointWithRelationsAccessControllerLinks> accessControllerLinks;
    /**
     * Only in the response when the request has `include=accessLogEntries`.
     */
    private java.util.List<AccessLogEntry> accessLogEntries;
    /**
     * The actuatorType property
     */
    private AccessPointWithRelationsActuatorType actuatorType;
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * Only in the response when the request has `include=auditLogs`.
     */
    private java.util.List<AuditLog> auditLogs;
    /**
     * The closeConfig property
     */
    private Object closeConfig;
    /**
     * The createdAt property
     */
    private OffsetDateTime createdAt;
    /**
     * The description property
     */
    private String description;
    /**
     * The dialPinCodes property
     */
    private Object dialPinCodes;
    /**
     * Only in the response when the request has `include=eventLogs`.
     */
    private java.util.List<EventLog> eventLogs;
    /**
     * The id property
     */
    private String id;
    /**
     * The isActive property
     */
    private Boolean isActive;
    /**
     * The lastLprHeartbeatAt property
     */
    private OffsetDateTime lastLprHeartbeatAt;
    /**
     * The name property
     */
    private String name;
    /**
     * The openConfig property
     */
    private Object openConfig;
    /**
     * The physicalState property
     */
    private AccessPointWithRelationsPhysicalState physicalState;
    /**
     * The physicalStateChangedAt property
     */
    private OffsetDateTime physicalStateChangedAt;
    /**
     * Only in the response when the request has `include=stateEvents`.
     */
    private java.util.List<AccessPointWithRelationsStateEvents> stateEvents;
    /**
     * The type property
     */
    private AccessPointWithRelationsType type;
    /**
     * The updatedAt property
     */
    private OffsetDateTime updatedAt;
    /**
     * Only in the response when the request has `include=vehiclePresences`.
     */
    private java.util.List<VehiclePresence> vehiclePresences;
    /**
     * Instantiates a new {@link AccessPointWithRelations} and sets the default values.
     */
    public AccessPointWithRelations() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link AccessPointWithRelations}
     */
    @jakarta.annotation.Nonnull
    public static AccessPointWithRelations createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new AccessPointWithRelations();
    }
    /**
     * Gets the accessControllerLinks property value. Only in the response when the request has `include=accessControllerLinks`.
     * @return a {@link java.util.List<AccessPointWithRelationsAccessControllerLinks>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<AccessPointWithRelationsAccessControllerLinks> getAccessControllerLinks() {
        return this.accessControllerLinks;
    }
    /**
     * Gets the accessLogEntries property value. Only in the response when the request has `include=accessLogEntries`.
     * @return a {@link java.util.List<AccessLogEntry>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<AccessLogEntry> getAccessLogEntries() {
        return this.accessLogEntries;
    }
    /**
     * Gets the actuatorType property value. The actuatorType property
     * @return a {@link AccessPointWithRelationsActuatorType}
     */
    @jakarta.annotation.Nullable
    public AccessPointWithRelationsActuatorType getActuatorType() {
        return this.actuatorType;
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
     * Gets the closeConfig property value. The closeConfig property
     * @return a {@link Object}: a Map, List, String, Number, Boolean or null
     */
    @jakarta.annotation.Nullable
    public Object getCloseConfig() {
        return this.closeConfig;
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
     * Gets the description property value. The description property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getDescription() {
        return this.description;
    }
    /**
     * Gets the dialPinCodes property value. The dialPinCodes property
     * @return a {@link Object}: a Map, List, String, Number, Boolean or null
     */
    @jakarta.annotation.Nullable
    public Object getDialPinCodes() {
        return this.dialPinCodes;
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(20);
        deserializerMap.put("accessControllerLinks", (n) -> { this.setAccessControllerLinks(n.getCollectionOfObjectValues(AccessPointWithRelationsAccessControllerLinks::createFromDiscriminatorValue)); });
        deserializerMap.put("accessLogEntries", (n) -> { this.setAccessLogEntries(n.getCollectionOfObjectValues(AccessLogEntry::createFromDiscriminatorValue)); });
        deserializerMap.put("actuatorType", (n) -> { this.setActuatorType(n.getEnumValue(AccessPointWithRelationsActuatorType::forValue)); });
        deserializerMap.put("auditLogs", (n) -> { this.setAuditLogs(n.getCollectionOfObjectValues(AuditLog::createFromDiscriminatorValue)); });
        deserializerMap.put("closeConfig", (n) -> { this.setCloseConfig(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("description", (n) -> { this.setDescription(n.getStringValue()); });
        deserializerMap.put("dialPinCodes", (n) -> { this.setDialPinCodes(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        deserializerMap.put("eventLogs", (n) -> { this.setEventLogs(n.getCollectionOfObjectValues(EventLog::createFromDiscriminatorValue)); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("isActive", (n) -> { this.setIsActive(n.getBooleanValue()); });
        deserializerMap.put("lastLprHeartbeatAt", (n) -> { this.setLastLprHeartbeatAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("name", (n) -> { this.setName(n.getStringValue()); });
        deserializerMap.put("openConfig", (n) -> { this.setOpenConfig(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        deserializerMap.put("physicalState", (n) -> { this.setPhysicalState(n.getEnumValue(AccessPointWithRelationsPhysicalState::forValue)); });
        deserializerMap.put("physicalStateChangedAt", (n) -> { this.setPhysicalStateChangedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("stateEvents", (n) -> { this.setStateEvents(n.getCollectionOfObjectValues(AccessPointWithRelationsStateEvents::createFromDiscriminatorValue)); });
        deserializerMap.put("type", (n) -> { this.setType(n.getEnumValue(AccessPointWithRelationsType::forValue)); });
        deserializerMap.put("updatedAt", (n) -> { this.setUpdatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("vehiclePresences", (n) -> { this.setVehiclePresences(n.getCollectionOfObjectValues(VehiclePresence::createFromDiscriminatorValue)); });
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
     * Gets the isActive property value. The isActive property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getIsActive() {
        return this.isActive;
    }
    /**
     * Gets the lastLprHeartbeatAt property value. The lastLprHeartbeatAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getLastLprHeartbeatAt() {
        return this.lastLprHeartbeatAt;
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
     * Gets the openConfig property value. The openConfig property
     * @return a {@link Object}: a Map, List, String, Number, Boolean or null
     */
    @jakarta.annotation.Nullable
    public Object getOpenConfig() {
        return this.openConfig;
    }
    /**
     * Gets the physicalState property value. The physicalState property
     * @return a {@link AccessPointWithRelationsPhysicalState}
     */
    @jakarta.annotation.Nullable
    public AccessPointWithRelationsPhysicalState getPhysicalState() {
        return this.physicalState;
    }
    /**
     * Gets the physicalStateChangedAt property value. The physicalStateChangedAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getPhysicalStateChangedAt() {
        return this.physicalStateChangedAt;
    }
    /**
     * Gets the stateEvents property value. Only in the response when the request has `include=stateEvents`.
     * @return a {@link java.util.List<AccessPointWithRelationsStateEvents>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<AccessPointWithRelationsStateEvents> getStateEvents() {
        return this.stateEvents;
    }
    /**
     * Gets the type property value. The type property
     * @return a {@link AccessPointWithRelationsType}
     */
    @jakarta.annotation.Nullable
    public AccessPointWithRelationsType getType() {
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
     * Gets the vehiclePresences property value. Only in the response when the request has `include=vehiclePresences`.
     * @return a {@link java.util.List<VehiclePresence>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<VehiclePresence> getVehiclePresences() {
        return this.vehiclePresences;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeCollectionOfObjectValues("accessControllerLinks", this.getAccessControllerLinks());
        writer.writeCollectionOfObjectValues("accessLogEntries", this.getAccessLogEntries());
        writer.writeEnumValue("actuatorType", this.getActuatorType());
        writer.writeCollectionOfObjectValues("auditLogs", this.getAuditLogs());
        writer.writeObjectValue("closeConfig", eu.tillor.sdk.internal.Json.toNode(this.getCloseConfig()));
        writer.writeOffsetDateTimeValue("createdAt", this.getCreatedAt());
        writer.writeStringValue("description", this.getDescription());
        writer.writeObjectValue("dialPinCodes", eu.tillor.sdk.internal.Json.toNode(this.getDialPinCodes()));
        writer.writeCollectionOfObjectValues("eventLogs", this.getEventLogs());
        writer.writeStringValue("id", this.getId());
        writer.writeBooleanValue("isActive", this.getIsActive());
        writer.writeOffsetDateTimeValue("lastLprHeartbeatAt", this.getLastLprHeartbeatAt());
        writer.writeStringValue("name", this.getName());
        writer.writeObjectValue("openConfig", eu.tillor.sdk.internal.Json.toNode(this.getOpenConfig()));
        writer.writeEnumValue("physicalState", this.getPhysicalState());
        writer.writeOffsetDateTimeValue("physicalStateChangedAt", this.getPhysicalStateChangedAt());
        writer.writeCollectionOfObjectValues("stateEvents", this.getStateEvents());
        writer.writeEnumValue("type", this.getType());
        writer.writeOffsetDateTimeValue("updatedAt", this.getUpdatedAt());
        writer.writeCollectionOfObjectValues("vehiclePresences", this.getVehiclePresences());
        writer.writeAdditionalData(eu.tillor.sdk.internal.Json.nodeValues(this.getAdditionalData()));
    }
    /**
     * Sets the accessControllerLinks property value. Only in the response when the request has `include=accessControllerLinks`.
     * @param value Value to set for the accessControllerLinks property.
     */
    public void setAccessControllerLinks(@jakarta.annotation.Nullable final java.util.List<AccessPointWithRelationsAccessControllerLinks> value) {
        this.accessControllerLinks = value;
    }
    /**
     * Sets the accessLogEntries property value. Only in the response when the request has `include=accessLogEntries`.
     * @param value Value to set for the accessLogEntries property.
     */
    public void setAccessLogEntries(@jakarta.annotation.Nullable final java.util.List<AccessLogEntry> value) {
        this.accessLogEntries = value;
    }
    /**
     * Sets the actuatorType property value. The actuatorType property
     * @param value Value to set for the actuatorType property.
     */
    public void setActuatorType(@jakarta.annotation.Nullable final AccessPointWithRelationsActuatorType value) {
        this.actuatorType = value;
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
     * Sets the closeConfig property value. The closeConfig property
     * @param value Value to set for the closeConfig property.
     */
    public void setCloseConfig(@jakarta.annotation.Nullable final Object value) {
        this.closeConfig = value;
    }
    /**
     * Sets the createdAt property value. The createdAt property
     * @param value Value to set for the createdAt property.
     */
    public void setCreatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.createdAt = value;
    }
    /**
     * Sets the description property value. The description property
     * @param value Value to set for the description property.
     */
    public void setDescription(@jakarta.annotation.Nullable final String value) {
        this.description = value;
    }
    /**
     * Sets the dialPinCodes property value. The dialPinCodes property
     * @param value Value to set for the dialPinCodes property.
     */
    public void setDialPinCodes(@jakarta.annotation.Nullable final Object value) {
        this.dialPinCodes = value;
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
     * Sets the isActive property value. The isActive property
     * @param value Value to set for the isActive property.
     */
    public void setIsActive(@jakarta.annotation.Nullable final Boolean value) {
        this.isActive = value;
    }
    /**
     * Sets the lastLprHeartbeatAt property value. The lastLprHeartbeatAt property
     * @param value Value to set for the lastLprHeartbeatAt property.
     */
    public void setLastLprHeartbeatAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.lastLprHeartbeatAt = value;
    }
    /**
     * Sets the name property value. The name property
     * @param value Value to set for the name property.
     */
    public void setName(@jakarta.annotation.Nullable final String value) {
        this.name = value;
    }
    /**
     * Sets the openConfig property value. The openConfig property
     * @param value Value to set for the openConfig property.
     */
    public void setOpenConfig(@jakarta.annotation.Nullable final Object value) {
        this.openConfig = value;
    }
    /**
     * Sets the physicalState property value. The physicalState property
     * @param value Value to set for the physicalState property.
     */
    public void setPhysicalState(@jakarta.annotation.Nullable final AccessPointWithRelationsPhysicalState value) {
        this.physicalState = value;
    }
    /**
     * Sets the physicalStateChangedAt property value. The physicalStateChangedAt property
     * @param value Value to set for the physicalStateChangedAt property.
     */
    public void setPhysicalStateChangedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.physicalStateChangedAt = value;
    }
    /**
     * Sets the stateEvents property value. Only in the response when the request has `include=stateEvents`.
     * @param value Value to set for the stateEvents property.
     */
    public void setStateEvents(@jakarta.annotation.Nullable final java.util.List<AccessPointWithRelationsStateEvents> value) {
        this.stateEvents = value;
    }
    /**
     * Sets the type property value. The type property
     * @param value Value to set for the type property.
     */
    public void setType(@jakarta.annotation.Nullable final AccessPointWithRelationsType value) {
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
     * Sets the vehiclePresences property value. Only in the response when the request has `include=vehiclePresences`.
     * @param value Value to set for the vehiclePresences property.
     */
    public void setVehiclePresences(@jakarta.annotation.Nullable final java.util.List<VehiclePresence> value) {
        this.vehiclePresences = value;
    }
}
