package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class AccessMethodOperationWithRelations implements AdditionalDataHolder, Parsable {
    /**
     * Only in the response when the request has `include=accessController`.
     */
    private AccessMethodOperationWithRelationsAccessController accessController;
    /**
     * The accessControllerId property
     */
    private String accessControllerId;
    /**
     * Only in the response when the request has `include=accessMethod`.
     */
    private AccessMethodOperationWithRelationsAccessMethod accessMethod;
    /**
     * The accessMethodId property
     */
    private String accessMethodId;
    /**
     * The action property
     */
    private AccessMethodOperationWithRelationsAction action;
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The claimedAt property
     */
    private OffsetDateTime claimedAt;
    /**
     * The commands property
     */
    private java.util.List<String> commands;
    /**
     * The createdAt property
     */
    private OffsetDateTime createdAt;
    /**
     * The executedAt property
     */
    private OffsetDateTime executedAt;
    /**
     * The id property
     */
    private String id;
    /**
     * The responses property
     */
    private java.util.List<String> responses;
    /**
     * The status property
     */
    private AccessMethodOperationWithRelationsStatus status;
    /**
     * The targetAccessMethodType property
     */
    private AccessMethodOperationWithRelationsTargetAccessMethodType targetAccessMethodType;
    /**
     * The targetAccessMethodValue property
     */
    private String targetAccessMethodValue;
    /**
     * Only in the response when the request has `include=targetCustomer`.
     */
    private AccessMethodOperationWithRelationsTargetCustomer targetCustomer;
    /**
     * The targetCustomerId property
     */
    private String targetCustomerId;
    /**
     * The targetPeriodFrom property
     */
    private OffsetDateTime targetPeriodFrom;
    /**
     * The targetPeriodTo property
     */
    private OffsetDateTime targetPeriodTo;
    /**
     * Only in the response when the request has `include=triggeredBy`.
     */
    private AccessMethodOperationWithRelationsTriggeredBy triggeredBy;
    /**
     * The triggeredById property
     */
    private String triggeredById;
    /**
     * The updatedAt property
     */
    private OffsetDateTime updatedAt;
    /**
     * Instantiates a new {@link AccessMethodOperationWithRelations} and sets the default values.
     */
    public AccessMethodOperationWithRelations() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link AccessMethodOperationWithRelations}
     */
    @jakarta.annotation.Nonnull
    public static AccessMethodOperationWithRelations createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new AccessMethodOperationWithRelations();
    }
    /**
     * Gets the accessController property value. Only in the response when the request has `include=accessController`.
     * @return a {@link AccessMethodOperationWithRelationsAccessController}
     */
    @jakarta.annotation.Nullable
    public AccessMethodOperationWithRelationsAccessController getAccessController() {
        return this.accessController;
    }
    /**
     * Gets the accessControllerId property value. The accessControllerId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getAccessControllerId() {
        return this.accessControllerId;
    }
    /**
     * Gets the accessMethod property value. Only in the response when the request has `include=accessMethod`.
     * @return a {@link AccessMethodOperationWithRelationsAccessMethod}
     */
    @jakarta.annotation.Nullable
    public AccessMethodOperationWithRelationsAccessMethod getAccessMethod() {
        return this.accessMethod;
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
     * Gets the action property value. The action property
     * @return a {@link AccessMethodOperationWithRelationsAction}
     */
    @jakarta.annotation.Nullable
    public AccessMethodOperationWithRelationsAction getAction() {
        return this.action;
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
     * Gets the claimedAt property value. The claimedAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getClaimedAt() {
        return this.claimedAt;
    }
    /**
     * Gets the commands property value. The commands property
     * @return a {@link java.util.List<String>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<String> getCommands() {
        return this.commands;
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
     * Gets the executedAt property value. The executedAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getExecutedAt() {
        return this.executedAt;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(21);
        deserializerMap.put("accessController", (n) -> { this.setAccessController(n.getObjectValue(AccessMethodOperationWithRelationsAccessController::createFromDiscriminatorValue)); });
        deserializerMap.put("accessControllerId", (n) -> { this.setAccessControllerId(n.getStringValue()); });
        deserializerMap.put("accessMethod", (n) -> { this.setAccessMethod(n.getObjectValue(AccessMethodOperationWithRelationsAccessMethod::createFromDiscriminatorValue)); });
        deserializerMap.put("accessMethodId", (n) -> { this.setAccessMethodId(n.getStringValue()); });
        deserializerMap.put("action", (n) -> { this.setAction(n.getEnumValue(AccessMethodOperationWithRelationsAction::forValue)); });
        deserializerMap.put("claimedAt", (n) -> { this.setClaimedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("commands", (n) -> { this.setCommands(n.getCollectionOfPrimitiveValues(String.class)); });
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("executedAt", (n) -> { this.setExecutedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("responses", (n) -> { this.setResponses(n.getCollectionOfPrimitiveValues(String.class)); });
        deserializerMap.put("status", (n) -> { this.setStatus(n.getEnumValue(AccessMethodOperationWithRelationsStatus::forValue)); });
        deserializerMap.put("targetAccessMethodType", (n) -> { this.setTargetAccessMethodType(n.getEnumValue(AccessMethodOperationWithRelationsTargetAccessMethodType::forValue)); });
        deserializerMap.put("targetAccessMethodValue", (n) -> { this.setTargetAccessMethodValue(n.getStringValue()); });
        deserializerMap.put("targetCustomer", (n) -> { this.setTargetCustomer(n.getObjectValue(AccessMethodOperationWithRelationsTargetCustomer::createFromDiscriminatorValue)); });
        deserializerMap.put("targetCustomerId", (n) -> { this.setTargetCustomerId(n.getStringValue()); });
        deserializerMap.put("targetPeriodFrom", (n) -> { this.setTargetPeriodFrom(n.getOffsetDateTimeValue()); });
        deserializerMap.put("targetPeriodTo", (n) -> { this.setTargetPeriodTo(n.getOffsetDateTimeValue()); });
        deserializerMap.put("triggeredBy", (n) -> { this.setTriggeredBy(n.getObjectValue(AccessMethodOperationWithRelationsTriggeredBy::createFromDiscriminatorValue)); });
        deserializerMap.put("triggeredById", (n) -> { this.setTriggeredById(n.getStringValue()); });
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
     * Gets the responses property value. The responses property
     * @return a {@link java.util.List<String>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<String> getResponses() {
        return this.responses;
    }
    /**
     * Gets the status property value. The status property
     * @return a {@link AccessMethodOperationWithRelationsStatus}
     */
    @jakarta.annotation.Nullable
    public AccessMethodOperationWithRelationsStatus getStatus() {
        return this.status;
    }
    /**
     * Gets the targetAccessMethodType property value. The targetAccessMethodType property
     * @return a {@link AccessMethodOperationWithRelationsTargetAccessMethodType}
     */
    @jakarta.annotation.Nullable
    public AccessMethodOperationWithRelationsTargetAccessMethodType getTargetAccessMethodType() {
        return this.targetAccessMethodType;
    }
    /**
     * Gets the targetAccessMethodValue property value. The targetAccessMethodValue property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getTargetAccessMethodValue() {
        return this.targetAccessMethodValue;
    }
    /**
     * Gets the targetCustomer property value. Only in the response when the request has `include=targetCustomer`.
     * @return a {@link AccessMethodOperationWithRelationsTargetCustomer}
     */
    @jakarta.annotation.Nullable
    public AccessMethodOperationWithRelationsTargetCustomer getTargetCustomer() {
        return this.targetCustomer;
    }
    /**
     * Gets the targetCustomerId property value. The targetCustomerId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getTargetCustomerId() {
        return this.targetCustomerId;
    }
    /**
     * Gets the targetPeriodFrom property value. The targetPeriodFrom property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getTargetPeriodFrom() {
        return this.targetPeriodFrom;
    }
    /**
     * Gets the targetPeriodTo property value. The targetPeriodTo property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getTargetPeriodTo() {
        return this.targetPeriodTo;
    }
    /**
     * Gets the triggeredBy property value. Only in the response when the request has `include=triggeredBy`.
     * @return a {@link AccessMethodOperationWithRelationsTriggeredBy}
     */
    @jakarta.annotation.Nullable
    public AccessMethodOperationWithRelationsTriggeredBy getTriggeredBy() {
        return this.triggeredBy;
    }
    /**
     * Gets the triggeredById property value. The triggeredById property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getTriggeredById() {
        return this.triggeredById;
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
        writer.writeObjectValue("accessController", this.getAccessController());
        writer.writeStringValue("accessControllerId", this.getAccessControllerId());
        writer.writeObjectValue("accessMethod", this.getAccessMethod());
        writer.writeStringValue("accessMethodId", this.getAccessMethodId());
        writer.writeEnumValue("action", this.getAction());
        writer.writeOffsetDateTimeValue("claimedAt", this.getClaimedAt());
        writer.writeCollectionOfPrimitiveValues("commands", this.getCommands());
        writer.writeOffsetDateTimeValue("createdAt", this.getCreatedAt());
        writer.writeOffsetDateTimeValue("executedAt", this.getExecutedAt());
        writer.writeStringValue("id", this.getId());
        writer.writeCollectionOfPrimitiveValues("responses", this.getResponses());
        writer.writeEnumValue("status", this.getStatus());
        writer.writeEnumValue("targetAccessMethodType", this.getTargetAccessMethodType());
        writer.writeStringValue("targetAccessMethodValue", this.getTargetAccessMethodValue());
        writer.writeObjectValue("targetCustomer", this.getTargetCustomer());
        writer.writeStringValue("targetCustomerId", this.getTargetCustomerId());
        writer.writeOffsetDateTimeValue("targetPeriodFrom", this.getTargetPeriodFrom());
        writer.writeOffsetDateTimeValue("targetPeriodTo", this.getTargetPeriodTo());
        writer.writeObjectValue("triggeredBy", this.getTriggeredBy());
        writer.writeStringValue("triggeredById", this.getTriggeredById());
        writer.writeOffsetDateTimeValue("updatedAt", this.getUpdatedAt());
        writer.writeAdditionalData(eu.tillor.sdk.internal.Json.nodeValues(this.getAdditionalData()));
    }
    /**
     * Sets the accessController property value. Only in the response when the request has `include=accessController`.
     * @param value Value to set for the accessController property.
     */
    public void setAccessController(@jakarta.annotation.Nullable final AccessMethodOperationWithRelationsAccessController value) {
        this.accessController = value;
    }
    /**
     * Sets the accessControllerId property value. The accessControllerId property
     * @param value Value to set for the accessControllerId property.
     */
    public void setAccessControllerId(@jakarta.annotation.Nullable final String value) {
        this.accessControllerId = value;
    }
    /**
     * Sets the accessMethod property value. Only in the response when the request has `include=accessMethod`.
     * @param value Value to set for the accessMethod property.
     */
    public void setAccessMethod(@jakarta.annotation.Nullable final AccessMethodOperationWithRelationsAccessMethod value) {
        this.accessMethod = value;
    }
    /**
     * Sets the accessMethodId property value. The accessMethodId property
     * @param value Value to set for the accessMethodId property.
     */
    public void setAccessMethodId(@jakarta.annotation.Nullable final String value) {
        this.accessMethodId = value;
    }
    /**
     * Sets the action property value. The action property
     * @param value Value to set for the action property.
     */
    public void setAction(@jakarta.annotation.Nullable final AccessMethodOperationWithRelationsAction value) {
        this.action = value;
    }
    /**
     * Sets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @param value Value to set for the AdditionalData property.
     */
    public void setAdditionalData(@jakarta.annotation.Nullable final Map<String, Object> value) {
        this.additionalData = value;
    }
    /**
     * Sets the claimedAt property value. The claimedAt property
     * @param value Value to set for the claimedAt property.
     */
    public void setClaimedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.claimedAt = value;
    }
    /**
     * Sets the commands property value. The commands property
     * @param value Value to set for the commands property.
     */
    public void setCommands(@jakarta.annotation.Nullable final java.util.List<String> value) {
        this.commands = value;
    }
    /**
     * Sets the createdAt property value. The createdAt property
     * @param value Value to set for the createdAt property.
     */
    public void setCreatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.createdAt = value;
    }
    /**
     * Sets the executedAt property value. The executedAt property
     * @param value Value to set for the executedAt property.
     */
    public void setExecutedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.executedAt = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the responses property value. The responses property
     * @param value Value to set for the responses property.
     */
    public void setResponses(@jakarta.annotation.Nullable final java.util.List<String> value) {
        this.responses = value;
    }
    /**
     * Sets the status property value. The status property
     * @param value Value to set for the status property.
     */
    public void setStatus(@jakarta.annotation.Nullable final AccessMethodOperationWithRelationsStatus value) {
        this.status = value;
    }
    /**
     * Sets the targetAccessMethodType property value. The targetAccessMethodType property
     * @param value Value to set for the targetAccessMethodType property.
     */
    public void setTargetAccessMethodType(@jakarta.annotation.Nullable final AccessMethodOperationWithRelationsTargetAccessMethodType value) {
        this.targetAccessMethodType = value;
    }
    /**
     * Sets the targetAccessMethodValue property value. The targetAccessMethodValue property
     * @param value Value to set for the targetAccessMethodValue property.
     */
    public void setTargetAccessMethodValue(@jakarta.annotation.Nullable final String value) {
        this.targetAccessMethodValue = value;
    }
    /**
     * Sets the targetCustomer property value. Only in the response when the request has `include=targetCustomer`.
     * @param value Value to set for the targetCustomer property.
     */
    public void setTargetCustomer(@jakarta.annotation.Nullable final AccessMethodOperationWithRelationsTargetCustomer value) {
        this.targetCustomer = value;
    }
    /**
     * Sets the targetCustomerId property value. The targetCustomerId property
     * @param value Value to set for the targetCustomerId property.
     */
    public void setTargetCustomerId(@jakarta.annotation.Nullable final String value) {
        this.targetCustomerId = value;
    }
    /**
     * Sets the targetPeriodFrom property value. The targetPeriodFrom property
     * @param value Value to set for the targetPeriodFrom property.
     */
    public void setTargetPeriodFrom(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.targetPeriodFrom = value;
    }
    /**
     * Sets the targetPeriodTo property value. The targetPeriodTo property
     * @param value Value to set for the targetPeriodTo property.
     */
    public void setTargetPeriodTo(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.targetPeriodTo = value;
    }
    /**
     * Sets the triggeredBy property value. Only in the response when the request has `include=triggeredBy`.
     * @param value Value to set for the triggeredBy property.
     */
    public void setTriggeredBy(@jakarta.annotation.Nullable final AccessMethodOperationWithRelationsTriggeredBy value) {
        this.triggeredBy = value;
    }
    /**
     * Sets the triggeredById property value. The triggeredById property
     * @param value Value to set for the triggeredById property.
     */
    public void setTriggeredById(@jakarta.annotation.Nullable final String value) {
        this.triggeredById = value;
    }
    /**
     * Sets the updatedAt property value. The updatedAt property
     * @param value Value to set for the updatedAt property.
     */
    public void setUpdatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.updatedAt = value;
    }
}
