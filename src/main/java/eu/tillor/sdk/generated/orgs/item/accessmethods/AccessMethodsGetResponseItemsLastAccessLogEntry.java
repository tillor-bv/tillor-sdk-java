package eu.tillor.sdk.generated.orgs.item.accessmethods;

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
 * Only in the response when the request has `include=lastAccessLogEntry`.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class AccessMethodsGetResponseItemsLastAccessLogEntry implements AdditionalDataHolder, Parsable {
    /**
     * The accessMethodId property
     */
    private String accessMethodId;
    /**
     * The accessMethodStatus property
     */
    private AccessMethodsGetResponseItemsLastAccessLogEntryAccessMethodStatus accessMethodStatus;
    /**
     * The accessMethodType property
     */
    private AccessMethodsGetResponseItemsLastAccessLogEntryAccessMethodType accessMethodType;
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
    private AccessMethodsGetResponseItemsLastAccessLogEntrySecondReadingOutcome secondReadingOutcome;
    /**
     * The secondReadingPlate property
     */
    private String secondReadingPlate;
    /**
     * The status property
     */
    private AccessMethodsGetResponseItemsLastAccessLogEntryStatus status;
    /**
     * The updatedAt property
     */
    private OffsetDateTime updatedAt;
    /**
     * The value property
     */
    private String value;
    /**
     * Instantiates a new {@link AccessMethodsGetResponseItemsLastAccessLogEntry} and sets the default values.
     */
    public AccessMethodsGetResponseItemsLastAccessLogEntry() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link AccessMethodsGetResponseItemsLastAccessLogEntry}
     */
    @jakarta.annotation.Nonnull
    public static AccessMethodsGetResponseItemsLastAccessLogEntry createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new AccessMethodsGetResponseItemsLastAccessLogEntry();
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
     * @return a {@link AccessMethodsGetResponseItemsLastAccessLogEntryAccessMethodStatus}
     */
    @jakarta.annotation.Nullable
    public AccessMethodsGetResponseItemsLastAccessLogEntryAccessMethodStatus getAccessMethodStatus() {
        return this.accessMethodStatus;
    }
    /**
     * Gets the accessMethodType property value. The accessMethodType property
     * @return a {@link AccessMethodsGetResponseItemsLastAccessLogEntryAccessMethodType}
     */
    @jakarta.annotation.Nullable
    public AccessMethodsGetResponseItemsLastAccessLogEntryAccessMethodType getAccessMethodType() {
        return this.accessMethodType;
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(17);
        deserializerMap.put("accessMethodId", (n) -> { this.setAccessMethodId(n.getStringValue()); });
        deserializerMap.put("accessMethodStatus", (n) -> { this.setAccessMethodStatus(n.getEnumValue(AccessMethodsGetResponseItemsLastAccessLogEntryAccessMethodStatus::forValue)); });
        deserializerMap.put("accessMethodType", (n) -> { this.setAccessMethodType(n.getEnumValue(AccessMethodsGetResponseItemsLastAccessLogEntryAccessMethodType::forValue)); });
        deserializerMap.put("accessPointId", (n) -> { this.setAccessPointId(n.getStringValue()); });
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("customerId", (n) -> { this.setCustomerId(n.getStringValue()); });
        deserializerMap.put("externalUuid", (n) -> { this.setExternalUuid(n.getStringValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("matchedLprEntryId", (n) -> { this.setMatchedLprEntryId(n.getStringValue()); });
        deserializerMap.put("metadata", (n) -> { this.setMetadata(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        deserializerMap.put("secondReading", (n) -> { this.setSecondReading(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        deserializerMap.put("secondReadingAt", (n) -> { this.setSecondReadingAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("secondReadingOutcome", (n) -> { this.setSecondReadingOutcome(n.getEnumValue(AccessMethodsGetResponseItemsLastAccessLogEntrySecondReadingOutcome::forValue)); });
        deserializerMap.put("secondReadingPlate", (n) -> { this.setSecondReadingPlate(n.getStringValue()); });
        deserializerMap.put("status", (n) -> { this.setStatus(n.getEnumValue(AccessMethodsGetResponseItemsLastAccessLogEntryStatus::forValue)); });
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
     * @return a {@link AccessMethodsGetResponseItemsLastAccessLogEntrySecondReadingOutcome}
     */
    @jakarta.annotation.Nullable
    public AccessMethodsGetResponseItemsLastAccessLogEntrySecondReadingOutcome getSecondReadingOutcome() {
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
     * @return a {@link AccessMethodsGetResponseItemsLastAccessLogEntryStatus}
     */
    @jakarta.annotation.Nullable
    public AccessMethodsGetResponseItemsLastAccessLogEntryStatus getStatus() {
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
        writer.writeStringValue("accessMethodId", this.getAccessMethodId());
        writer.writeEnumValue("accessMethodStatus", this.getAccessMethodStatus());
        writer.writeEnumValue("accessMethodType", this.getAccessMethodType());
        writer.writeStringValue("accessPointId", this.getAccessPointId());
        writer.writeOffsetDateTimeValue("createdAt", this.getCreatedAt());
        writer.writeStringValue("customerId", this.getCustomerId());
        writer.writeStringValue("externalUuid", this.getExternalUuid());
        writer.writeStringValue("id", this.getId());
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
    public void setAccessMethodStatus(@jakarta.annotation.Nullable final AccessMethodsGetResponseItemsLastAccessLogEntryAccessMethodStatus value) {
        this.accessMethodStatus = value;
    }
    /**
     * Sets the accessMethodType property value. The accessMethodType property
     * @param value Value to set for the accessMethodType property.
     */
    public void setAccessMethodType(@jakarta.annotation.Nullable final AccessMethodsGetResponseItemsLastAccessLogEntryAccessMethodType value) {
        this.accessMethodType = value;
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
    public void setSecondReadingOutcome(@jakarta.annotation.Nullable final AccessMethodsGetResponseItemsLastAccessLogEntrySecondReadingOutcome value) {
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
    public void setStatus(@jakarta.annotation.Nullable final AccessMethodsGetResponseItemsLastAccessLogEntryStatus value) {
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
