package eu.tillor.sdk.generated.orgs.item.vehiclepresences;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class VehiclePresencesGetResponseItems implements AdditionalDataHolder, Parsable {
    /**
     * Only in the response when the request has `include=accessMethod`.
     */
    private VehiclePresencesGetResponseItemsAccessMethod accessMethod;
    /**
     * The accessMethodId property
     */
    private String accessMethodId;
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The createdAt property
     */
    private OffsetDateTime createdAt;
    /**
     * Only in the response when the request has `include=customer`.
     */
    private VehiclePresencesGetResponseItemsCustomer customer;
    /**
     * The customerId property
     */
    private String customerId;
    /**
     * The enteredAt property
     */
    private OffsetDateTime enteredAt;
    /**
     * The ghostedAt property
     */
    private OffsetDateTime ghostedAt;
    /**
     * The id property
     */
    private String id;
    /**
     * Only in the response when the request has `include=lastAccessPoint`.
     */
    private VehiclePresencesGetResponseItemsLastAccessPoint lastAccessPoint;
    /**
     * The lastAccessPointId property
     */
    private String lastAccessPointId;
    /**
     * The lastSeenAt property
     */
    private OffsetDateTime lastSeenAt;
    /**
     * The leftAt property
     */
    private OffsetDateTime leftAt;
    /**
     * The plate property
     */
    private String plate;
    /**
     * The status property
     */
    private VehiclePresencesGetResponseItemsStatus status;
    /**
     * The updatedAt property
     */
    private OffsetDateTime updatedAt;
    /**
     * Instantiates a new {@link VehiclePresencesGetResponseItems} and sets the default values.
     */
    public VehiclePresencesGetResponseItems() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link VehiclePresencesGetResponseItems}
     */
    @jakarta.annotation.Nonnull
    public static VehiclePresencesGetResponseItems createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new VehiclePresencesGetResponseItems();
    }
    /**
     * Gets the accessMethod property value. Only in the response when the request has `include=accessMethod`.
     * @return a {@link VehiclePresencesGetResponseItemsAccessMethod}
     */
    @jakarta.annotation.Nullable
    public VehiclePresencesGetResponseItemsAccessMethod getAccessMethod() {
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
     * Gets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @return a {@link Map<String, Object>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, Object> getAdditionalData() {
        return eu.tillor.sdk.internal.Json.nativeValues(this.additionalData);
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
     * Gets the customer property value. Only in the response when the request has `include=customer`.
     * @return a {@link VehiclePresencesGetResponseItemsCustomer}
     */
    @jakarta.annotation.Nullable
    public VehiclePresencesGetResponseItemsCustomer getCustomer() {
        return this.customer;
    }
    /**
     * Gets the customerId property value. The customerId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCustomerId() {
        return this.customerId;
    }
    /**
     * Gets the enteredAt property value. The enteredAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getEnteredAt() {
        return this.enteredAt;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(15);
        deserializerMap.put("accessMethod", (n) -> { this.setAccessMethod(n.getObjectValue(VehiclePresencesGetResponseItemsAccessMethod::createFromDiscriminatorValue)); });
        deserializerMap.put("accessMethodId", (n) -> { this.setAccessMethodId(n.getStringValue()); });
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("customer", (n) -> { this.setCustomer(n.getObjectValue(VehiclePresencesGetResponseItemsCustomer::createFromDiscriminatorValue)); });
        deserializerMap.put("customerId", (n) -> { this.setCustomerId(n.getStringValue()); });
        deserializerMap.put("enteredAt", (n) -> { this.setEnteredAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("ghostedAt", (n) -> { this.setGhostedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("lastAccessPoint", (n) -> { this.setLastAccessPoint(n.getObjectValue(VehiclePresencesGetResponseItemsLastAccessPoint::createFromDiscriminatorValue)); });
        deserializerMap.put("lastAccessPointId", (n) -> { this.setLastAccessPointId(n.getStringValue()); });
        deserializerMap.put("lastSeenAt", (n) -> { this.setLastSeenAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("leftAt", (n) -> { this.setLeftAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("plate", (n) -> { this.setPlate(n.getStringValue()); });
        deserializerMap.put("status", (n) -> { this.setStatus(n.getEnumValue(VehiclePresencesGetResponseItemsStatus::forValue)); });
        deserializerMap.put("updatedAt", (n) -> { this.setUpdatedAt(n.getOffsetDateTimeValue()); });
        return deserializerMap;
    }
    /**
     * Gets the ghostedAt property value. The ghostedAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getGhostedAt() {
        return this.ghostedAt;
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
     * Gets the lastAccessPoint property value. Only in the response when the request has `include=lastAccessPoint`.
     * @return a {@link VehiclePresencesGetResponseItemsLastAccessPoint}
     */
    @jakarta.annotation.Nullable
    public VehiclePresencesGetResponseItemsLastAccessPoint getLastAccessPoint() {
        return this.lastAccessPoint;
    }
    /**
     * Gets the lastAccessPointId property value. The lastAccessPointId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getLastAccessPointId() {
        return this.lastAccessPointId;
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
     * Gets the leftAt property value. The leftAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getLeftAt() {
        return this.leftAt;
    }
    /**
     * Gets the plate property value. The plate property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getPlate() {
        return this.plate;
    }
    /**
     * Gets the status property value. The status property
     * @return a {@link VehiclePresencesGetResponseItemsStatus}
     */
    @jakarta.annotation.Nullable
    public VehiclePresencesGetResponseItemsStatus getStatus() {
        return this.status;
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
        writer.writeObjectValue("accessMethod", this.getAccessMethod());
        writer.writeStringValue("accessMethodId", this.getAccessMethodId());
        writer.writeOffsetDateTimeValue("createdAt", this.getCreatedAt());
        writer.writeObjectValue("customer", this.getCustomer());
        writer.writeStringValue("customerId", this.getCustomerId());
        writer.writeOffsetDateTimeValue("enteredAt", this.getEnteredAt());
        writer.writeOffsetDateTimeValue("ghostedAt", this.getGhostedAt());
        writer.writeStringValue("id", this.getId());
        writer.writeObjectValue("lastAccessPoint", this.getLastAccessPoint());
        writer.writeStringValue("lastAccessPointId", this.getLastAccessPointId());
        writer.writeOffsetDateTimeValue("lastSeenAt", this.getLastSeenAt());
        writer.writeOffsetDateTimeValue("leftAt", this.getLeftAt());
        writer.writeStringValue("plate", this.getPlate());
        writer.writeEnumValue("status", this.getStatus());
        writer.writeOffsetDateTimeValue("updatedAt", this.getUpdatedAt());
        writer.writeAdditionalData(eu.tillor.sdk.internal.Json.nodeValues(this.getAdditionalData()));
    }
    /**
     * Sets the accessMethod property value. Only in the response when the request has `include=accessMethod`.
     * @param value Value to set for the accessMethod property.
     */
    public void setAccessMethod(@jakarta.annotation.Nullable final VehiclePresencesGetResponseItemsAccessMethod value) {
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
     * Sets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @param value Value to set for the AdditionalData property.
     */
    public void setAdditionalData(@jakarta.annotation.Nullable final Map<String, Object> value) {
        this.additionalData = value;
    }
    /**
     * Sets the createdAt property value. The createdAt property
     * @param value Value to set for the createdAt property.
     */
    public void setCreatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.createdAt = value;
    }
    /**
     * Sets the customer property value. Only in the response when the request has `include=customer`.
     * @param value Value to set for the customer property.
     */
    public void setCustomer(@jakarta.annotation.Nullable final VehiclePresencesGetResponseItemsCustomer value) {
        this.customer = value;
    }
    /**
     * Sets the customerId property value. The customerId property
     * @param value Value to set for the customerId property.
     */
    public void setCustomerId(@jakarta.annotation.Nullable final String value) {
        this.customerId = value;
    }
    /**
     * Sets the enteredAt property value. The enteredAt property
     * @param value Value to set for the enteredAt property.
     */
    public void setEnteredAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.enteredAt = value;
    }
    /**
     * Sets the ghostedAt property value. The ghostedAt property
     * @param value Value to set for the ghostedAt property.
     */
    public void setGhostedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.ghostedAt = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the lastAccessPoint property value. Only in the response when the request has `include=lastAccessPoint`.
     * @param value Value to set for the lastAccessPoint property.
     */
    public void setLastAccessPoint(@jakarta.annotation.Nullable final VehiclePresencesGetResponseItemsLastAccessPoint value) {
        this.lastAccessPoint = value;
    }
    /**
     * Sets the lastAccessPointId property value. The lastAccessPointId property
     * @param value Value to set for the lastAccessPointId property.
     */
    public void setLastAccessPointId(@jakarta.annotation.Nullable final String value) {
        this.lastAccessPointId = value;
    }
    /**
     * Sets the lastSeenAt property value. The lastSeenAt property
     * @param value Value to set for the lastSeenAt property.
     */
    public void setLastSeenAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.lastSeenAt = value;
    }
    /**
     * Sets the leftAt property value. The leftAt property
     * @param value Value to set for the leftAt property.
     */
    public void setLeftAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.leftAt = value;
    }
    /**
     * Sets the plate property value. The plate property
     * @param value Value to set for the plate property.
     */
    public void setPlate(@jakarta.annotation.Nullable final String value) {
        this.plate = value;
    }
    /**
     * Sets the status property value. The status property
     * @param value Value to set for the status property.
     */
    public void setStatus(@jakarta.annotation.Nullable final VehiclePresencesGetResponseItemsStatus value) {
        this.status = value;
    }
    /**
     * Sets the updatedAt property value. The updatedAt property
     * @param value Value to set for the updatedAt property.
     */
    public void setUpdatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.updatedAt = value;
    }
}
