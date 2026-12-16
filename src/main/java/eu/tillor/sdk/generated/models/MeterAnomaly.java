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
public class MeterAnomaly implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The createdAt property
     */
    private OffsetDateTime createdAt;
    /**
     * The detectedAt property
     */
    private OffsetDateTime detectedAt;
    /**
     * The expectedConsumption property
     */
    private Double expectedConsumption;
    /**
     * The flatSince property
     */
    private OffsetDateTime flatSince;
    /**
     * The id property
     */
    private String id;
    /**
     * The kind property
     */
    private MeterAnomalyKind kind;
    /**
     * The lastReadingAt property
     */
    private OffsetDateTime lastReadingAt;
    /**
     * The lastReadingValue property
     */
    private Double lastReadingValue;
    /**
     * The meterId property
     */
    private String meterId;
    /**
     * The observedConsumption property
     */
    private Double observedConsumption;
    /**
     * The presenceDays property
     */
    private Double presenceDays;
    /**
     * The resolvedAt property
     */
    private OffsetDateTime resolvedAt;
    /**
     * The updatedAt property
     */
    private OffsetDateTime updatedAt;
    /**
     * Instantiates a new {@link MeterAnomaly} and sets the default values.
     */
    public MeterAnomaly() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link MeterAnomaly}
     */
    @jakarta.annotation.Nonnull
    public static MeterAnomaly createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new MeterAnomaly();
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
     * Gets the detectedAt property value. The detectedAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getDetectedAt() {
        return this.detectedAt;
    }
    /**
     * Gets the expectedConsumption property value. The expectedConsumption property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getExpectedConsumption() {
        return this.expectedConsumption;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(13);
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("detectedAt", (n) -> { this.setDetectedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("expectedConsumption", (n) -> { this.setExpectedConsumption(n.getDoubleValue()); });
        deserializerMap.put("flatSince", (n) -> { this.setFlatSince(n.getOffsetDateTimeValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("kind", (n) -> { this.setKind(n.getEnumValue(MeterAnomalyKind::forValue)); });
        deserializerMap.put("lastReadingAt", (n) -> { this.setLastReadingAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("lastReadingValue", (n) -> { this.setLastReadingValue(n.getDoubleValue()); });
        deserializerMap.put("meterId", (n) -> { this.setMeterId(n.getStringValue()); });
        deserializerMap.put("observedConsumption", (n) -> { this.setObservedConsumption(n.getDoubleValue()); });
        deserializerMap.put("presenceDays", (n) -> { this.setPresenceDays(n.getDoubleValue()); });
        deserializerMap.put("resolvedAt", (n) -> { this.setResolvedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("updatedAt", (n) -> { this.setUpdatedAt(n.getOffsetDateTimeValue()); });
        return deserializerMap;
    }
    /**
     * Gets the flatSince property value. The flatSince property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getFlatSince() {
        return this.flatSince;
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
     * Gets the kind property value. The kind property
     * @return a {@link MeterAnomalyKind}
     */
    @jakarta.annotation.Nullable
    public MeterAnomalyKind getKind() {
        return this.kind;
    }
    /**
     * Gets the lastReadingAt property value. The lastReadingAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getLastReadingAt() {
        return this.lastReadingAt;
    }
    /**
     * Gets the lastReadingValue property value. The lastReadingValue property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getLastReadingValue() {
        return this.lastReadingValue;
    }
    /**
     * Gets the meterId property value. The meterId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getMeterId() {
        return this.meterId;
    }
    /**
     * Gets the observedConsumption property value. The observedConsumption property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getObservedConsumption() {
        return this.observedConsumption;
    }
    /**
     * Gets the presenceDays property value. The presenceDays property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getPresenceDays() {
        return this.presenceDays;
    }
    /**
     * Gets the resolvedAt property value. The resolvedAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getResolvedAt() {
        return this.resolvedAt;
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
        writer.writeOffsetDateTimeValue("createdAt", this.getCreatedAt());
        writer.writeOffsetDateTimeValue("detectedAt", this.getDetectedAt());
        writer.writeDoubleValue("expectedConsumption", this.getExpectedConsumption());
        writer.writeOffsetDateTimeValue("flatSince", this.getFlatSince());
        writer.writeStringValue("id", this.getId());
        writer.writeEnumValue("kind", this.getKind());
        writer.writeOffsetDateTimeValue("lastReadingAt", this.getLastReadingAt());
        writer.writeDoubleValue("lastReadingValue", this.getLastReadingValue());
        writer.writeStringValue("meterId", this.getMeterId());
        writer.writeDoubleValue("observedConsumption", this.getObservedConsumption());
        writer.writeDoubleValue("presenceDays", this.getPresenceDays());
        writer.writeOffsetDateTimeValue("resolvedAt", this.getResolvedAt());
        writer.writeOffsetDateTimeValue("updatedAt", this.getUpdatedAt());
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
     * Sets the createdAt property value. The createdAt property
     * @param value Value to set for the createdAt property.
     */
    public void setCreatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.createdAt = value;
    }
    /**
     * Sets the detectedAt property value. The detectedAt property
     * @param value Value to set for the detectedAt property.
     */
    public void setDetectedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.detectedAt = value;
    }
    /**
     * Sets the expectedConsumption property value. The expectedConsumption property
     * @param value Value to set for the expectedConsumption property.
     */
    public void setExpectedConsumption(@jakarta.annotation.Nullable final Double value) {
        this.expectedConsumption = value;
    }
    /**
     * Sets the flatSince property value. The flatSince property
     * @param value Value to set for the flatSince property.
     */
    public void setFlatSince(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.flatSince = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the kind property value. The kind property
     * @param value Value to set for the kind property.
     */
    public void setKind(@jakarta.annotation.Nullable final MeterAnomalyKind value) {
        this.kind = value;
    }
    /**
     * Sets the lastReadingAt property value. The lastReadingAt property
     * @param value Value to set for the lastReadingAt property.
     */
    public void setLastReadingAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.lastReadingAt = value;
    }
    /**
     * Sets the lastReadingValue property value. The lastReadingValue property
     * @param value Value to set for the lastReadingValue property.
     */
    public void setLastReadingValue(@jakarta.annotation.Nullable final Double value) {
        this.lastReadingValue = value;
    }
    /**
     * Sets the meterId property value. The meterId property
     * @param value Value to set for the meterId property.
     */
    public void setMeterId(@jakarta.annotation.Nullable final String value) {
        this.meterId = value;
    }
    /**
     * Sets the observedConsumption property value. The observedConsumption property
     * @param value Value to set for the observedConsumption property.
     */
    public void setObservedConsumption(@jakarta.annotation.Nullable final Double value) {
        this.observedConsumption = value;
    }
    /**
     * Sets the presenceDays property value. The presenceDays property
     * @param value Value to set for the presenceDays property.
     */
    public void setPresenceDays(@jakarta.annotation.Nullable final Double value) {
        this.presenceDays = value;
    }
    /**
     * Sets the resolvedAt property value. The resolvedAt property
     * @param value Value to set for the resolvedAt property.
     */
    public void setResolvedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.resolvedAt = value;
    }
    /**
     * Sets the updatedAt property value. The updatedAt property
     * @param value Value to set for the updatedAt property.
     */
    public void setUpdatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.updatedAt = value;
    }
}
