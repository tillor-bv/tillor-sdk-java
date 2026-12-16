package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class MeterBatchSummary implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The batches property
     */
    private java.util.List<OpenConsumptionBatch> batches;
    /**
     * The isLinkedToActiveOccupation property
     */
    private Boolean isLinkedToActiveOccupation;
    /**
     * The lastReading property
     */
    private MeterBatchSummaryLastReading lastReading;
    /**
     * The meterId property
     */
    private String meterId;
    /**
     * The meterName property
     */
    private String meterName;
    /**
     * The meterProvider property
     */
    private MeterBatchSummaryMeterProvider meterProvider;
    /**
     * The meterType property
     */
    private MeterBatchSummaryMeterType meterType;
    /**
     * The totalConsumption property
     */
    private Double totalConsumption;
    /**
     * The totalOutstandingAmount property
     */
    private Double totalOutstandingAmount;
    /**
     * Instantiates a new {@link MeterBatchSummary} and sets the default values.
     */
    public MeterBatchSummary() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link MeterBatchSummary}
     */
    @jakarta.annotation.Nonnull
    public static MeterBatchSummary createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new MeterBatchSummary();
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
     * Gets the batches property value. The batches property
     * @return a {@link java.util.List<OpenConsumptionBatch>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<OpenConsumptionBatch> getBatches() {
        return this.batches;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(9);
        deserializerMap.put("batches", (n) -> { this.setBatches(n.getCollectionOfObjectValues(OpenConsumptionBatch::createFromDiscriminatorValue)); });
        deserializerMap.put("isLinkedToActiveOccupation", (n) -> { this.setIsLinkedToActiveOccupation(n.getBooleanValue()); });
        deserializerMap.put("lastReading", (n) -> { this.setLastReading(n.getObjectValue(MeterBatchSummaryLastReading::createFromDiscriminatorValue)); });
        deserializerMap.put("meterId", (n) -> { this.setMeterId(n.getStringValue()); });
        deserializerMap.put("meterName", (n) -> { this.setMeterName(n.getStringValue()); });
        deserializerMap.put("meterProvider", (n) -> { this.setMeterProvider(n.getEnumValue(MeterBatchSummaryMeterProvider::forValue)); });
        deserializerMap.put("meterType", (n) -> { this.setMeterType(n.getEnumValue(MeterBatchSummaryMeterType::forValue)); });
        deserializerMap.put("totalConsumption", (n) -> { this.setTotalConsumption(n.getDoubleValue()); });
        deserializerMap.put("totalOutstandingAmount", (n) -> { this.setTotalOutstandingAmount(n.getDoubleValue()); });
        return deserializerMap;
    }
    /**
     * Gets the isLinkedToActiveOccupation property value. The isLinkedToActiveOccupation property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getIsLinkedToActiveOccupation() {
        return this.isLinkedToActiveOccupation;
    }
    /**
     * Gets the lastReading property value. The lastReading property
     * @return a {@link MeterBatchSummaryLastReading}
     */
    @jakarta.annotation.Nullable
    public MeterBatchSummaryLastReading getLastReading() {
        return this.lastReading;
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
     * Gets the meterName property value. The meterName property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getMeterName() {
        return this.meterName;
    }
    /**
     * Gets the meterProvider property value. The meterProvider property
     * @return a {@link MeterBatchSummaryMeterProvider}
     */
    @jakarta.annotation.Nullable
    public MeterBatchSummaryMeterProvider getMeterProvider() {
        return this.meterProvider;
    }
    /**
     * Gets the meterType property value. The meterType property
     * @return a {@link MeterBatchSummaryMeterType}
     */
    @jakarta.annotation.Nullable
    public MeterBatchSummaryMeterType getMeterType() {
        return this.meterType;
    }
    /**
     * Gets the totalConsumption property value. The totalConsumption property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getTotalConsumption() {
        return this.totalConsumption;
    }
    /**
     * Gets the totalOutstandingAmount property value. The totalOutstandingAmount property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getTotalOutstandingAmount() {
        return this.totalOutstandingAmount;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeCollectionOfObjectValues("batches", this.getBatches());
        writer.writeBooleanValue("isLinkedToActiveOccupation", this.getIsLinkedToActiveOccupation());
        writer.writeObjectValue("lastReading", this.getLastReading());
        writer.writeStringValue("meterId", this.getMeterId());
        writer.writeStringValue("meterName", this.getMeterName());
        writer.writeEnumValue("meterProvider", this.getMeterProvider());
        writer.writeEnumValue("meterType", this.getMeterType());
        writer.writeDoubleValue("totalConsumption", this.getTotalConsumption());
        writer.writeDoubleValue("totalOutstandingAmount", this.getTotalOutstandingAmount());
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
     * Sets the batches property value. The batches property
     * @param value Value to set for the batches property.
     */
    public void setBatches(@jakarta.annotation.Nullable final java.util.List<OpenConsumptionBatch> value) {
        this.batches = value;
    }
    /**
     * Sets the isLinkedToActiveOccupation property value. The isLinkedToActiveOccupation property
     * @param value Value to set for the isLinkedToActiveOccupation property.
     */
    public void setIsLinkedToActiveOccupation(@jakarta.annotation.Nullable final Boolean value) {
        this.isLinkedToActiveOccupation = value;
    }
    /**
     * Sets the lastReading property value. The lastReading property
     * @param value Value to set for the lastReading property.
     */
    public void setLastReading(@jakarta.annotation.Nullable final MeterBatchSummaryLastReading value) {
        this.lastReading = value;
    }
    /**
     * Sets the meterId property value. The meterId property
     * @param value Value to set for the meterId property.
     */
    public void setMeterId(@jakarta.annotation.Nullable final String value) {
        this.meterId = value;
    }
    /**
     * Sets the meterName property value. The meterName property
     * @param value Value to set for the meterName property.
     */
    public void setMeterName(@jakarta.annotation.Nullable final String value) {
        this.meterName = value;
    }
    /**
     * Sets the meterProvider property value. The meterProvider property
     * @param value Value to set for the meterProvider property.
     */
    public void setMeterProvider(@jakarta.annotation.Nullable final MeterBatchSummaryMeterProvider value) {
        this.meterProvider = value;
    }
    /**
     * Sets the meterType property value. The meterType property
     * @param value Value to set for the meterType property.
     */
    public void setMeterType(@jakarta.annotation.Nullable final MeterBatchSummaryMeterType value) {
        this.meterType = value;
    }
    /**
     * Sets the totalConsumption property value. The totalConsumption property
     * @param value Value to set for the totalConsumption property.
     */
    public void setTotalConsumption(@jakarta.annotation.Nullable final Double value) {
        this.totalConsumption = value;
    }
    /**
     * Sets the totalOutstandingAmount property value. The totalOutstandingAmount property
     * @param value Value to set for the totalOutstandingAmount property.
     */
    public void setTotalOutstandingAmount(@jakarta.annotation.Nullable final Double value) {
        this.totalOutstandingAmount = value;
    }
}
