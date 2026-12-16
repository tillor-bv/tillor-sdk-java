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
public class OpenConsumptionBatch implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The batchId property
     */
    private String batchId;
    /**
     * The consumption property
     */
    private Double consumption;
    /**
     * The endReadingId property
     */
    private String endReadingId;
    /**
     * The fromDate property
     */
    private OffsetDateTime fromDate;
    /**
     * The fromValue property
     */
    private Double fromValue;
    /**
     * The outstandingAmount property
     */
    private Double outstandingAmount;
    /**
     * The startReadingId property
     */
    private String startReadingId;
    /**
     * The toDate property
     */
    private OffsetDateTime toDate;
    /**
     * The toValue property
     */
    private Double toValue;
    /**
     * Instantiates a new {@link OpenConsumptionBatch} and sets the default values.
     */
    public OpenConsumptionBatch() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link OpenConsumptionBatch}
     */
    @jakarta.annotation.Nonnull
    public static OpenConsumptionBatch createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new OpenConsumptionBatch();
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
     * Gets the batchId property value. The batchId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getBatchId() {
        return this.batchId;
    }
    /**
     * Gets the consumption property value. The consumption property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getConsumption() {
        return this.consumption;
    }
    /**
     * Gets the endReadingId property value. The endReadingId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getEndReadingId() {
        return this.endReadingId;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(9);
        deserializerMap.put("batchId", (n) -> { this.setBatchId(n.getStringValue()); });
        deserializerMap.put("consumption", (n) -> { this.setConsumption(n.getDoubleValue()); });
        deserializerMap.put("endReadingId", (n) -> { this.setEndReadingId(n.getStringValue()); });
        deserializerMap.put("fromDate", (n) -> { this.setFromDate(n.getOffsetDateTimeValue()); });
        deserializerMap.put("fromValue", (n) -> { this.setFromValue(n.getDoubleValue()); });
        deserializerMap.put("outstandingAmount", (n) -> { this.setOutstandingAmount(n.getDoubleValue()); });
        deserializerMap.put("startReadingId", (n) -> { this.setStartReadingId(n.getStringValue()); });
        deserializerMap.put("toDate", (n) -> { this.setToDate(n.getOffsetDateTimeValue()); });
        deserializerMap.put("toValue", (n) -> { this.setToValue(n.getDoubleValue()); });
        return deserializerMap;
    }
    /**
     * Gets the fromDate property value. The fromDate property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getFromDate() {
        return this.fromDate;
    }
    /**
     * Gets the fromValue property value. The fromValue property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getFromValue() {
        return this.fromValue;
    }
    /**
     * Gets the outstandingAmount property value. The outstandingAmount property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getOutstandingAmount() {
        return this.outstandingAmount;
    }
    /**
     * Gets the startReadingId property value. The startReadingId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getStartReadingId() {
        return this.startReadingId;
    }
    /**
     * Gets the toDate property value. The toDate property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getToDate() {
        return this.toDate;
    }
    /**
     * Gets the toValue property value. The toValue property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getToValue() {
        return this.toValue;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("batchId", this.getBatchId());
        writer.writeDoubleValue("consumption", this.getConsumption());
        writer.writeStringValue("endReadingId", this.getEndReadingId());
        writer.writeOffsetDateTimeValue("fromDate", this.getFromDate());
        writer.writeDoubleValue("fromValue", this.getFromValue());
        writer.writeDoubleValue("outstandingAmount", this.getOutstandingAmount());
        writer.writeStringValue("startReadingId", this.getStartReadingId());
        writer.writeOffsetDateTimeValue("toDate", this.getToDate());
        writer.writeDoubleValue("toValue", this.getToValue());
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
     * Sets the batchId property value. The batchId property
     * @param value Value to set for the batchId property.
     */
    public void setBatchId(@jakarta.annotation.Nullable final String value) {
        this.batchId = value;
    }
    /**
     * Sets the consumption property value. The consumption property
     * @param value Value to set for the consumption property.
     */
    public void setConsumption(@jakarta.annotation.Nullable final Double value) {
        this.consumption = value;
    }
    /**
     * Sets the endReadingId property value. The endReadingId property
     * @param value Value to set for the endReadingId property.
     */
    public void setEndReadingId(@jakarta.annotation.Nullable final String value) {
        this.endReadingId = value;
    }
    /**
     * Sets the fromDate property value. The fromDate property
     * @param value Value to set for the fromDate property.
     */
    public void setFromDate(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.fromDate = value;
    }
    /**
     * Sets the fromValue property value. The fromValue property
     * @param value Value to set for the fromValue property.
     */
    public void setFromValue(@jakarta.annotation.Nullable final Double value) {
        this.fromValue = value;
    }
    /**
     * Sets the outstandingAmount property value. The outstandingAmount property
     * @param value Value to set for the outstandingAmount property.
     */
    public void setOutstandingAmount(@jakarta.annotation.Nullable final Double value) {
        this.outstandingAmount = value;
    }
    /**
     * Sets the startReadingId property value. The startReadingId property
     * @param value Value to set for the startReadingId property.
     */
    public void setStartReadingId(@jakarta.annotation.Nullable final String value) {
        this.startReadingId = value;
    }
    /**
     * Sets the toDate property value. The toDate property
     * @param value Value to set for the toDate property.
     */
    public void setToDate(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.toDate = value;
    }
    /**
     * Sets the toValue property value. The toValue property
     * @param value Value to set for the toValue property.
     */
    public void setToValue(@jakarta.annotation.Nullable final Double value) {
        this.toValue = value;
    }
}
