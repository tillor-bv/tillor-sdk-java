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
public class AccessControllerWithRelations implements AdditionalDataHolder, Parsable {
    /**
     * The accessMethodTypes property
     */
    private java.util.List<AccessControllerWithRelationsAccessMethodTypes> accessMethodTypes;
    /**
     * Only in the response when the request has `include=accessPointLinks`.
     */
    private java.util.List<AccessControllerWithRelationsAccessPointLinks> accessPointLinks;
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * Only in the response when the request has `include=auditLogs`.
     */
    private java.util.List<AuditLog> auditLogs;
    /**
     * The commandConfig property
     */
    private Object commandConfig;
    /**
     * The controllerType property
     */
    private String controllerType;
    /**
     * The createdAt property
     */
    private OffsetDateTime createdAt;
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
     * The name property
     */
    private String name;
    /**
     * Only in the response when the request has `include=operations`.
     */
    private java.util.List<AccessMethodOperation> operations;
    /**
     * The updatedAt property
     */
    private OffsetDateTime updatedAt;
    /**
     * Instantiates a new {@link AccessControllerWithRelations} and sets the default values.
     */
    public AccessControllerWithRelations() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link AccessControllerWithRelations}
     */
    @jakarta.annotation.Nonnull
    public static AccessControllerWithRelations createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new AccessControllerWithRelations();
    }
    /**
     * Gets the accessMethodTypes property value. The accessMethodTypes property
     * @return a {@link java.util.List<AccessControllerWithRelationsAccessMethodTypes>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<AccessControllerWithRelationsAccessMethodTypes> getAccessMethodTypes() {
        return this.accessMethodTypes;
    }
    /**
     * Gets the accessPointLinks property value. Only in the response when the request has `include=accessPointLinks`.
     * @return a {@link java.util.List<AccessControllerWithRelationsAccessPointLinks>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<AccessControllerWithRelationsAccessPointLinks> getAccessPointLinks() {
        return this.accessPointLinks;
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
     * Gets the commandConfig property value. The commandConfig property
     * @return a {@link Object}: a Map, List, String, Number, Boolean or null
     */
    @jakarta.annotation.Nullable
    public Object getCommandConfig() {
        return this.commandConfig;
    }
    /**
     * Gets the controllerType property value. The controllerType property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getControllerType() {
        return this.controllerType;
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(12);
        deserializerMap.put("accessMethodTypes", (n) -> { this.setAccessMethodTypes(n.getCollectionOfEnumValues(AccessControllerWithRelationsAccessMethodTypes::forValue)); });
        deserializerMap.put("accessPointLinks", (n) -> { this.setAccessPointLinks(n.getCollectionOfObjectValues(AccessControllerWithRelationsAccessPointLinks::createFromDiscriminatorValue)); });
        deserializerMap.put("auditLogs", (n) -> { this.setAuditLogs(n.getCollectionOfObjectValues(AuditLog::createFromDiscriminatorValue)); });
        deserializerMap.put("commandConfig", (n) -> { this.setCommandConfig(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        deserializerMap.put("controllerType", (n) -> { this.setControllerType(n.getStringValue()); });
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("eventLogs", (n) -> { this.setEventLogs(n.getCollectionOfObjectValues(EventLog::createFromDiscriminatorValue)); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("isActive", (n) -> { this.setIsActive(n.getBooleanValue()); });
        deserializerMap.put("name", (n) -> { this.setName(n.getStringValue()); });
        deserializerMap.put("operations", (n) -> { this.setOperations(n.getCollectionOfObjectValues(AccessMethodOperation::createFromDiscriminatorValue)); });
        deserializerMap.put("updatedAt", (n) -> { this.setUpdatedAt(n.getOffsetDateTimeValue()); });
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
     * Gets the name property value. The name property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getName() {
        return this.name;
    }
    /**
     * Gets the operations property value. Only in the response when the request has `include=operations`.
     * @return a {@link java.util.List<AccessMethodOperation>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<AccessMethodOperation> getOperations() {
        return this.operations;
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
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeCollectionOfEnumValues("accessMethodTypes", this.getAccessMethodTypes());
        writer.writeCollectionOfObjectValues("accessPointLinks", this.getAccessPointLinks());
        writer.writeCollectionOfObjectValues("auditLogs", this.getAuditLogs());
        writer.writeObjectValue("commandConfig", eu.tillor.sdk.internal.Json.toNode(this.getCommandConfig()));
        writer.writeStringValue("controllerType", this.getControllerType());
        writer.writeOffsetDateTimeValue("createdAt", this.getCreatedAt());
        writer.writeCollectionOfObjectValues("eventLogs", this.getEventLogs());
        writer.writeStringValue("id", this.getId());
        writer.writeBooleanValue("isActive", this.getIsActive());
        writer.writeStringValue("name", this.getName());
        writer.writeCollectionOfObjectValues("operations", this.getOperations());
        writer.writeOffsetDateTimeValue("updatedAt", this.getUpdatedAt());
        writer.writeAdditionalData(eu.tillor.sdk.internal.Json.nodeValues(this.getAdditionalData()));
    }
    /**
     * Sets the accessMethodTypes property value. The accessMethodTypes property
     * @param value Value to set for the accessMethodTypes property.
     */
    public void setAccessMethodTypes(@jakarta.annotation.Nullable final java.util.List<AccessControllerWithRelationsAccessMethodTypes> value) {
        this.accessMethodTypes = value;
    }
    /**
     * Sets the accessPointLinks property value. Only in the response when the request has `include=accessPointLinks`.
     * @param value Value to set for the accessPointLinks property.
     */
    public void setAccessPointLinks(@jakarta.annotation.Nullable final java.util.List<AccessControllerWithRelationsAccessPointLinks> value) {
        this.accessPointLinks = value;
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
     * Sets the commandConfig property value. The commandConfig property
     * @param value Value to set for the commandConfig property.
     */
    public void setCommandConfig(@jakarta.annotation.Nullable final Object value) {
        this.commandConfig = value;
    }
    /**
     * Sets the controllerType property value. The controllerType property
     * @param value Value to set for the controllerType property.
     */
    public void setControllerType(@jakarta.annotation.Nullable final String value) {
        this.controllerType = value;
    }
    /**
     * Sets the createdAt property value. The createdAt property
     * @param value Value to set for the createdAt property.
     */
    public void setCreatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.createdAt = value;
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
     * Sets the name property value. The name property
     * @param value Value to set for the name property.
     */
    public void setName(@jakarta.annotation.Nullable final String value) {
        this.name = value;
    }
    /**
     * Sets the operations property value. Only in the response when the request has `include=operations`.
     * @param value Value to set for the operations property.
     */
    public void setOperations(@jakarta.annotation.Nullable final java.util.List<AccessMethodOperation> value) {
        this.operations = value;
    }
    /**
     * Sets the updatedAt property value. The updatedAt property
     * @param value Value to set for the updatedAt property.
     */
    public void setUpdatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.updatedAt = value;
    }
}
