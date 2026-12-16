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
public class AccessLogEntryWithRelations implements AdditionalDataHolder, Parsable {
    /**
     * Only in the response when the request has `include=accessMethod`.
     */
    private AccessLogEntryWithRelationsAccessMethod accessMethod;
    /**
     * The accessMethodId property
     */
    private String accessMethodId;
    /**
     * The accessMethodStatus property
     */
    private AccessLogEntryWithRelationsAccessMethodStatus accessMethodStatus;
    /**
     * The accessMethodType property
     */
    private AccessLogEntryWithRelationsAccessMethodType accessMethodType;
    /**
     * Only in the response when the request has `include=accessPoint`.
     */
    private AccessLogEntryWithRelationsAccessPoint accessPoint;
    /**
     * The accessPointId property
     */
    private String accessPointId;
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
    private AccessLogEntryWithRelationsCustomer customer;
    /**
     * The customerId property
     */
    private String customerId;
    /**
     * The externalUuid property
     */
    private String externalUuid;
    /**
     * The id property
     */
    private String id;
    /**
     * Only in the response when the request has `include=lastForAccessMethod`.
     */
    private AccessLogEntryWithRelationsLastForAccessMethod lastForAccessMethod;
    /**
     * Only in the response when the request has `include=matchedByEntries`.
     */
    private java.util.List<AccessLogEntry> matchedByEntries;
    /**
     * Only in the response when the request has `include=matchedLprEntry`.
     */
    private AccessLogEntryWithRelationsMatchedLprEntry matchedLprEntry;
    /**
     * The matchedLprEntryId property
     */
    private String matchedLprEntryId;
    /**
     * The metadata property
     */
    private Object metadata;
    /**
     * The secondReading property
     */
    private Object secondReading;
    /**
     * The secondReadingAt property
     */
    private OffsetDateTime secondReadingAt;
    /**
     * The secondReadingOutcome property
     */
    private AccessLogEntryWithRelationsSecondReadingOutcome secondReadingOutcome;
    /**
     * The secondReadingPlate property
     */
    private String secondReadingPlate;
    /**
     * The status property
     */
    private AccessLogEntryWithRelationsStatus status;
    /**
     * The updatedAt property
     */
    private OffsetDateTime updatedAt;
    /**
     * The value property
     */
    private String value;
    /**
     * Instantiates a new {@link AccessLogEntryWithRelations} and sets the default values.
     */
    public AccessLogEntryWithRelations() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link AccessLogEntryWithRelations}
     */
    @jakarta.annotation.Nonnull
    public static AccessLogEntryWithRelations createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new AccessLogEntryWithRelations();
    }
    /**
     * Gets the accessMethod property value. Only in the response when the request has `include=accessMethod`.
     * @return a {@link AccessLogEntryWithRelationsAccessMethod}
     */
    @jakarta.annotation.Nullable
    public AccessLogEntryWithRelationsAccessMethod getAccessMethod() {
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
     * Gets the accessMethodStatus property value. The accessMethodStatus property
     * @return a {@link AccessLogEntryWithRelationsAccessMethodStatus}
     */
    @jakarta.annotation.Nullable
    public AccessLogEntryWithRelationsAccessMethodStatus getAccessMethodStatus() {
        return this.accessMethodStatus;
    }
    /**
     * Gets the accessMethodType property value. The accessMethodType property
     * @return a {@link AccessLogEntryWithRelationsAccessMethodType}
     */
    @jakarta.annotation.Nullable
    public AccessLogEntryWithRelationsAccessMethodType getAccessMethodType() {
        return this.accessMethodType;
    }
    /**
     * Gets the accessPoint property value. Only in the response when the request has `include=accessPoint`.
     * @return a {@link AccessLogEntryWithRelationsAccessPoint}
     */
    @jakarta.annotation.Nullable
    public AccessLogEntryWithRelationsAccessPoint getAccessPoint() {
        return this.accessPoint;
    }
    /**
     * Gets the accessPointId property value. The accessPointId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getAccessPointId() {
        return this.accessPointId;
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
     * @return a {@link AccessLogEntryWithRelationsCustomer}
     */
    @jakarta.annotation.Nullable
    public AccessLogEntryWithRelationsCustomer getCustomer() {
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
     * Gets the externalUuid property value. The externalUuid property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getExternalUuid() {
        return this.externalUuid;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(23);
        deserializerMap.put("accessMethod", (n) -> { this.setAccessMethod(n.getObjectValue(AccessLogEntryWithRelationsAccessMethod::createFromDiscriminatorValue)); });
        deserializerMap.put("accessMethodId", (n) -> { this.setAccessMethodId(n.getStringValue()); });
        deserializerMap.put("accessMethodStatus", (n) -> { this.setAccessMethodStatus(n.getEnumValue(AccessLogEntryWithRelationsAccessMethodStatus::forValue)); });
        deserializerMap.put("accessMethodType", (n) -> { this.setAccessMethodType(n.getEnumValue(AccessLogEntryWithRelationsAccessMethodType::forValue)); });
        deserializerMap.put("accessPoint", (n) -> { this.setAccessPoint(n.getObjectValue(AccessLogEntryWithRelationsAccessPoint::createFromDiscriminatorValue)); });
        deserializerMap.put("accessPointId", (n) -> { this.setAccessPointId(n.getStringValue()); });
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("customer", (n) -> { this.setCustomer(n.getObjectValue(AccessLogEntryWithRelationsCustomer::createFromDiscriminatorValue)); });
        deserializerMap.put("customerId", (n) -> { this.setCustomerId(n.getStringValue()); });
        deserializerMap.put("externalUuid", (n) -> { this.setExternalUuid(n.getStringValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("lastForAccessMethod", (n) -> { this.setLastForAccessMethod(n.getObjectValue(AccessLogEntryWithRelationsLastForAccessMethod::createFromDiscriminatorValue)); });
        deserializerMap.put("matchedByEntries", (n) -> { this.setMatchedByEntries(n.getCollectionOfObjectValues(AccessLogEntry::createFromDiscriminatorValue)); });
        deserializerMap.put("matchedLprEntry", (n) -> { this.setMatchedLprEntry(n.getObjectValue(AccessLogEntryWithRelationsMatchedLprEntry::createFromDiscriminatorValue)); });
        deserializerMap.put("matchedLprEntryId", (n) -> { this.setMatchedLprEntryId(n.getStringValue()); });
        deserializerMap.put("metadata", (n) -> { this.setMetadata(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        deserializerMap.put("secondReading", (n) -> { this.setSecondReading(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        deserializerMap.put("secondReadingAt", (n) -> { this.setSecondReadingAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("secondReadingOutcome", (n) -> { this.setSecondReadingOutcome(n.getEnumValue(AccessLogEntryWithRelationsSecondReadingOutcome::forValue)); });
        deserializerMap.put("secondReadingPlate", (n) -> { this.setSecondReadingPlate(n.getStringValue()); });
        deserializerMap.put("status", (n) -> { this.setStatus(n.getEnumValue(AccessLogEntryWithRelationsStatus::forValue)); });
        deserializerMap.put("updatedAt", (n) -> { this.setUpdatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("value", (n) -> { this.setValue(n.getStringValue()); });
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
     * Gets the lastForAccessMethod property value. Only in the response when the request has `include=lastForAccessMethod`.
     * @return a {@link AccessLogEntryWithRelationsLastForAccessMethod}
     */
    @jakarta.annotation.Nullable
    public AccessLogEntryWithRelationsLastForAccessMethod getLastForAccessMethod() {
        return this.lastForAccessMethod;
    }
    /**
     * Gets the matchedByEntries property value. Only in the response when the request has `include=matchedByEntries`.
     * @return a {@link java.util.List<AccessLogEntry>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<AccessLogEntry> getMatchedByEntries() {
        return this.matchedByEntries;
    }
    /**
     * Gets the matchedLprEntry property value. Only in the response when the request has `include=matchedLprEntry`.
     * @return a {@link AccessLogEntryWithRelationsMatchedLprEntry}
     */
    @jakarta.annotation.Nullable
    public AccessLogEntryWithRelationsMatchedLprEntry getMatchedLprEntry() {
        return this.matchedLprEntry;
    }
    /**
     * Gets the matchedLprEntryId property value. The matchedLprEntryId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getMatchedLprEntryId() {
        return this.matchedLprEntryId;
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
     * Gets the secondReading property value. The secondReading property
     * @return a {@link Object}: a Map, List, String, Number, Boolean or null
     */
    @jakarta.annotation.Nullable
    public Object getSecondReading() {
        return this.secondReading;
    }
    /**
     * Gets the secondReadingAt property value. The secondReadingAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getSecondReadingAt() {
        return this.secondReadingAt;
    }
    /**
     * Gets the secondReadingOutcome property value. The secondReadingOutcome property
     * @return a {@link AccessLogEntryWithRelationsSecondReadingOutcome}
     */
    @jakarta.annotation.Nullable
    public AccessLogEntryWithRelationsSecondReadingOutcome getSecondReadingOutcome() {
        return this.secondReadingOutcome;
    }
    /**
     * Gets the secondReadingPlate property value. The secondReadingPlate property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getSecondReadingPlate() {
        return this.secondReadingPlate;
    }
    /**
     * Gets the status property value. The status property
     * @return a {@link AccessLogEntryWithRelationsStatus}
     */
    @jakarta.annotation.Nullable
    public AccessLogEntryWithRelationsStatus getStatus() {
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
     * Gets the value property value. The value property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getValue() {
        return this.value;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("accessMethod", this.getAccessMethod());
        writer.writeStringValue("accessMethodId", this.getAccessMethodId());
        writer.writeEnumValue("accessMethodStatus", this.getAccessMethodStatus());
        writer.writeEnumValue("accessMethodType", this.getAccessMethodType());
        writer.writeObjectValue("accessPoint", this.getAccessPoint());
        writer.writeStringValue("accessPointId", this.getAccessPointId());
        writer.writeOffsetDateTimeValue("createdAt", this.getCreatedAt());
        writer.writeObjectValue("customer", this.getCustomer());
        writer.writeStringValue("customerId", this.getCustomerId());
        writer.writeStringValue("externalUuid", this.getExternalUuid());
        writer.writeStringValue("id", this.getId());
        writer.writeObjectValue("lastForAccessMethod", this.getLastForAccessMethod());
        writer.writeCollectionOfObjectValues("matchedByEntries", this.getMatchedByEntries());
        writer.writeObjectValue("matchedLprEntry", this.getMatchedLprEntry());
        writer.writeStringValue("matchedLprEntryId", this.getMatchedLprEntryId());
        writer.writeObjectValue("metadata", eu.tillor.sdk.internal.Json.toNode(this.getMetadata()));
        writer.writeObjectValue("secondReading", eu.tillor.sdk.internal.Json.toNode(this.getSecondReading()));
        writer.writeOffsetDateTimeValue("secondReadingAt", this.getSecondReadingAt());
        writer.writeEnumValue("secondReadingOutcome", this.getSecondReadingOutcome());
        writer.writeStringValue("secondReadingPlate", this.getSecondReadingPlate());
        writer.writeEnumValue("status", this.getStatus());
        writer.writeOffsetDateTimeValue("updatedAt", this.getUpdatedAt());
        writer.writeStringValue("value", this.getValue());
        writer.writeAdditionalData(eu.tillor.sdk.internal.Json.nodeValues(this.getAdditionalData()));
    }
    /**
     * Sets the accessMethod property value. Only in the response when the request has `include=accessMethod`.
     * @param value Value to set for the accessMethod property.
     */
    public void setAccessMethod(@jakarta.annotation.Nullable final AccessLogEntryWithRelationsAccessMethod value) {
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
     * Sets the accessMethodStatus property value. The accessMethodStatus property
     * @param value Value to set for the accessMethodStatus property.
     */
    public void setAccessMethodStatus(@jakarta.annotation.Nullable final AccessLogEntryWithRelationsAccessMethodStatus value) {
        this.accessMethodStatus = value;
    }
    /**
     * Sets the accessMethodType property value. The accessMethodType property
     * @param value Value to set for the accessMethodType property.
     */
    public void setAccessMethodType(@jakarta.annotation.Nullable final AccessLogEntryWithRelationsAccessMethodType value) {
        this.accessMethodType = value;
    }
    /**
     * Sets the accessPoint property value. Only in the response when the request has `include=accessPoint`.
     * @param value Value to set for the accessPoint property.
     */
    public void setAccessPoint(@jakarta.annotation.Nullable final AccessLogEntryWithRelationsAccessPoint value) {
        this.accessPoint = value;
    }
    /**
     * Sets the accessPointId property value. The accessPointId property
     * @param value Value to set for the accessPointId property.
     */
    public void setAccessPointId(@jakarta.annotation.Nullable final String value) {
        this.accessPointId = value;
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
    public void setCustomer(@jakarta.annotation.Nullable final AccessLogEntryWithRelationsCustomer value) {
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
     * Sets the externalUuid property value. The externalUuid property
     * @param value Value to set for the externalUuid property.
     */
    public void setExternalUuid(@jakarta.annotation.Nullable final String value) {
        this.externalUuid = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the lastForAccessMethod property value. Only in the response when the request has `include=lastForAccessMethod`.
     * @param value Value to set for the lastForAccessMethod property.
     */
    public void setLastForAccessMethod(@jakarta.annotation.Nullable final AccessLogEntryWithRelationsLastForAccessMethod value) {
        this.lastForAccessMethod = value;
    }
    /**
     * Sets the matchedByEntries property value. Only in the response when the request has `include=matchedByEntries`.
     * @param value Value to set for the matchedByEntries property.
     */
    public void setMatchedByEntries(@jakarta.annotation.Nullable final java.util.List<AccessLogEntry> value) {
        this.matchedByEntries = value;
    }
    /**
     * Sets the matchedLprEntry property value. Only in the response when the request has `include=matchedLprEntry`.
     * @param value Value to set for the matchedLprEntry property.
     */
    public void setMatchedLprEntry(@jakarta.annotation.Nullable final AccessLogEntryWithRelationsMatchedLprEntry value) {
        this.matchedLprEntry = value;
    }
    /**
     * Sets the matchedLprEntryId property value. The matchedLprEntryId property
     * @param value Value to set for the matchedLprEntryId property.
     */
    public void setMatchedLprEntryId(@jakarta.annotation.Nullable final String value) {
        this.matchedLprEntryId = value;
    }
    /**
     * Sets the metadata property value. The metadata property
     * @param value Value to set for the metadata property.
     */
    public void setMetadata(@jakarta.annotation.Nullable final Object value) {
        this.metadata = value;
    }
    /**
     * Sets the secondReading property value. The secondReading property
     * @param value Value to set for the secondReading property.
     */
    public void setSecondReading(@jakarta.annotation.Nullable final Object value) {
        this.secondReading = value;
    }
    /**
     * Sets the secondReadingAt property value. The secondReadingAt property
     * @param value Value to set for the secondReadingAt property.
     */
    public void setSecondReadingAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.secondReadingAt = value;
    }
    /**
     * Sets the secondReadingOutcome property value. The secondReadingOutcome property
     * @param value Value to set for the secondReadingOutcome property.
     */
    public void setSecondReadingOutcome(@jakarta.annotation.Nullable final AccessLogEntryWithRelationsSecondReadingOutcome value) {
        this.secondReadingOutcome = value;
    }
    /**
     * Sets the secondReadingPlate property value. The secondReadingPlate property
     * @param value Value to set for the secondReadingPlate property.
     */
    public void setSecondReadingPlate(@jakarta.annotation.Nullable final String value) {
        this.secondReadingPlate = value;
    }
    /**
     * Sets the status property value. The status property
     * @param value Value to set for the status property.
     */
    public void setStatus(@jakarta.annotation.Nullable final AccessLogEntryWithRelationsStatus value) {
        this.status = value;
    }
    /**
     * Sets the updatedAt property value. The updatedAt property
     * @param value Value to set for the updatedAt property.
     */
    public void setUpdatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.updatedAt = value;
    }
    /**
     * Sets the value property value. The value property
     * @param value Value to set for the value property.
     */
    public void setValue(@jakarta.annotation.Nullable final String value) {
        this.value = value;
    }
}
