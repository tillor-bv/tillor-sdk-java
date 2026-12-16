package eu.tillor.sdk.generated.orgs.item.accesspointstateevents;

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
 * Only in the response when the request has `include=accessPoint`.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class AccessPointStateEventsGetResponseItemsAccessPoint implements AdditionalDataHolder, Parsable {
    /**
     * The actuatorType property
     */
    private AccessPointStateEventsGetResponseItemsAccessPointActuatorType actuatorType;
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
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
    private AccessPointStateEventsGetResponseItemsAccessPointPhysicalState physicalState;
    /**
     * The physicalStateChangedAt property
     */
    private OffsetDateTime physicalStateChangedAt;
    /**
     * The type property
     */
    private AccessPointStateEventsGetResponseItemsAccessPointType type;
    /**
     * The updatedAt property
     */
    private OffsetDateTime updatedAt;
    /**
     * Instantiates a new {@link AccessPointStateEventsGetResponseItemsAccessPoint} and sets the default values.
     */
    public AccessPointStateEventsGetResponseItemsAccessPoint() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link AccessPointStateEventsGetResponseItemsAccessPoint}
     */
    @jakarta.annotation.Nonnull
    public static AccessPointStateEventsGetResponseItemsAccessPoint createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new AccessPointStateEventsGetResponseItemsAccessPoint();
    }
    /**
     * Gets the actuatorType property value. The actuatorType property
     * @return a {@link AccessPointStateEventsGetResponseItemsAccessPointActuatorType}
     */
    @jakarta.annotation.Nullable
    public AccessPointStateEventsGetResponseItemsAccessPointActuatorType getActuatorType() {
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
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(14);
        deserializerMap.put("actuatorType", (n) -> { this.setActuatorType(n.getEnumValue(AccessPointStateEventsGetResponseItemsAccessPointActuatorType::forValue)); });
        deserializerMap.put("closeConfig", (n) -> { this.setCloseConfig(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("description", (n) -> { this.setDescription(n.getStringValue()); });
        deserializerMap.put("dialPinCodes", (n) -> { this.setDialPinCodes(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("isActive", (n) -> { this.setIsActive(n.getBooleanValue()); });
        deserializerMap.put("lastLprHeartbeatAt", (n) -> { this.setLastLprHeartbeatAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("name", (n) -> { this.setName(n.getStringValue()); });
        deserializerMap.put("openConfig", (n) -> { this.setOpenConfig(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        deserializerMap.put("physicalState", (n) -> { this.setPhysicalState(n.getEnumValue(AccessPointStateEventsGetResponseItemsAccessPointPhysicalState::forValue)); });
        deserializerMap.put("physicalStateChangedAt", (n) -> { this.setPhysicalStateChangedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("type", (n) -> { this.setType(n.getEnumValue(AccessPointStateEventsGetResponseItemsAccessPointType::forValue)); });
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
     * @return a {@link AccessPointStateEventsGetResponseItemsAccessPointPhysicalState}
     */
    @jakarta.annotation.Nullable
    public AccessPointStateEventsGetResponseItemsAccessPointPhysicalState getPhysicalState() {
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
     * Gets the type property value. The type property
     * @return a {@link AccessPointStateEventsGetResponseItemsAccessPointType}
     */
    @jakarta.annotation.Nullable
    public AccessPointStateEventsGetResponseItemsAccessPointType getType() {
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
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeEnumValue("actuatorType", this.getActuatorType());
        writer.writeObjectValue("closeConfig", eu.tillor.sdk.internal.Json.toNode(this.getCloseConfig()));
        writer.writeOffsetDateTimeValue("createdAt", this.getCreatedAt());
        writer.writeStringValue("description", this.getDescription());
        writer.writeObjectValue("dialPinCodes", eu.tillor.sdk.internal.Json.toNode(this.getDialPinCodes()));
        writer.writeStringValue("id", this.getId());
        writer.writeBooleanValue("isActive", this.getIsActive());
        writer.writeOffsetDateTimeValue("lastLprHeartbeatAt", this.getLastLprHeartbeatAt());
        writer.writeStringValue("name", this.getName());
        writer.writeObjectValue("openConfig", eu.tillor.sdk.internal.Json.toNode(this.getOpenConfig()));
        writer.writeEnumValue("physicalState", this.getPhysicalState());
        writer.writeOffsetDateTimeValue("physicalStateChangedAt", this.getPhysicalStateChangedAt());
        writer.writeEnumValue("type", this.getType());
        writer.writeOffsetDateTimeValue("updatedAt", this.getUpdatedAt());
        writer.writeAdditionalData(eu.tillor.sdk.internal.Json.nodeValues(this.getAdditionalData()));
    }
    /**
     * Sets the actuatorType property value. The actuatorType property
     * @param value Value to set for the actuatorType property.
     */
    public void setActuatorType(@jakarta.annotation.Nullable final AccessPointStateEventsGetResponseItemsAccessPointActuatorType value) {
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
    public void setPhysicalState(@jakarta.annotation.Nullable final AccessPointStateEventsGetResponseItemsAccessPointPhysicalState value) {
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
     * Sets the type property value. The type property
     * @param value Value to set for the type property.
     */
    public void setType(@jakarta.annotation.Nullable final AccessPointStateEventsGetResponseItemsAccessPointType value) {
        this.type = value;
    }
    /**
     * Sets the updatedAt property value. The updatedAt property
     * @param value Value to set for the updatedAt property.
     */
    public void setUpdatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.updatedAt = value;
    }
}
