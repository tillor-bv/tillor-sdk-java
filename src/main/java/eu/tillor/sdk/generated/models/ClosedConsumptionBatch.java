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
public class ClosedConsumptionBatch implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The closedAt property
     */
    private OffsetDateTime closedAt;
    /**
     * The consumption property
     */
    private Double consumption;
    /**
     * The fromDate property
     */
    private OffsetDateTime fromDate;
    /**
     * The fromValue property
     */
    private Double fromValue;
    /**
     * The id property
     */
    private String id;
    /**
     * The invoiceDisplayId property
     */
    private String invoiceDisplayId;
    /**
     * The invoiceId property
     */
    private String invoiceId;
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
    private ClosedConsumptionBatchMeterProvider meterProvider;
    /**
     * The meterType property
     */
    private ClosedConsumptionBatchMeterType meterType;
    /**
     * The toDate property
     */
    private OffsetDateTime toDate;
    /**
     * The toValue property
     */
    private Double toValue;
    /**
     * Instantiates a new {@link ClosedConsumptionBatch} and sets the default values.
     */
    public ClosedConsumptionBatch() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link ClosedConsumptionBatch}
     */
    @jakarta.annotation.Nonnull
    public static ClosedConsumptionBatch createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new ClosedConsumptionBatch();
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
     * Gets the closedAt property value. The closedAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getClosedAt() {
        return this.closedAt;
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
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(13);
        deserializerMap.put("closedAt", (n) -> { this.setClosedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("consumption", (n) -> { this.setConsumption(n.getDoubleValue()); });
        deserializerMap.put("fromDate", (n) -> { this.setFromDate(n.getOffsetDateTimeValue()); });
        deserializerMap.put("fromValue", (n) -> { this.setFromValue(n.getDoubleValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("invoiceDisplayId", (n) -> { this.setInvoiceDisplayId(n.getStringValue()); });
        deserializerMap.put("invoiceId", (n) -> { this.setInvoiceId(n.getStringValue()); });
        deserializerMap.put("meterId", (n) -> { this.setMeterId(n.getStringValue()); });
        deserializerMap.put("meterName", (n) -> { this.setMeterName(n.getStringValue()); });
        deserializerMap.put("meterProvider", (n) -> { this.setMeterProvider(n.getEnumValue(ClosedConsumptionBatchMeterProvider::forValue)); });
        deserializerMap.put("meterType", (n) -> { this.setMeterType(n.getEnumValue(ClosedConsumptionBatchMeterType::forValue)); });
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
     * Gets the id property value. The id property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getId() {
        return this.id;
    }
    /**
     * Gets the invoiceDisplayId property value. The invoiceDisplayId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getInvoiceDisplayId() {
        return this.invoiceDisplayId;
    }
    /**
     * Gets the invoiceId property value. The invoiceId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getInvoiceId() {
        return this.invoiceId;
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
     * @return a {@link ClosedConsumptionBatchMeterProvider}
     */
    @jakarta.annotation.Nullable
    public ClosedConsumptionBatchMeterProvider getMeterProvider() {
        return this.meterProvider;
    }
    /**
     * Gets the meterType property value. The meterType property
     * @return a {@link ClosedConsumptionBatchMeterType}
     */
    @jakarta.annotation.Nullable
    public ClosedConsumptionBatchMeterType getMeterType() {
        return this.meterType;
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
        writer.writeOffsetDateTimeValue("closedAt", this.getClosedAt());
        writer.writeDoubleValue("consumption", this.getConsumption());
        writer.writeOffsetDateTimeValue("fromDate", this.getFromDate());
        writer.writeDoubleValue("fromValue", this.getFromValue());
        writer.writeStringValue("id", this.getId());
        writer.writeStringValue("invoiceDisplayId", this.getInvoiceDisplayId());
        writer.writeStringValue("invoiceId", this.getInvoiceId());
        writer.writeStringValue("meterId", this.getMeterId());
        writer.writeStringValue("meterName", this.getMeterName());
        writer.writeEnumValue("meterProvider", this.getMeterProvider());
        writer.writeEnumValue("meterType", this.getMeterType());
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
     * Sets the closedAt property value. The closedAt property
     * @param value Value to set for the closedAt property.
     */
    public void setClosedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.closedAt = value;
    }
    /**
     * Sets the consumption property value. The consumption property
     * @param value Value to set for the consumption property.
     */
    public void setConsumption(@jakarta.annotation.Nullable final Double value) {
        this.consumption = value;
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
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the invoiceDisplayId property value. The invoiceDisplayId property
     * @param value Value to set for the invoiceDisplayId property.
     */
    public void setInvoiceDisplayId(@jakarta.annotation.Nullable final String value) {
        this.invoiceDisplayId = value;
    }
    /**
     * Sets the invoiceId property value. The invoiceId property
     * @param value Value to set for the invoiceId property.
     */
    public void setInvoiceId(@jakarta.annotation.Nullable final String value) {
        this.invoiceId = value;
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
    public void setMeterProvider(@jakarta.annotation.Nullable final ClosedConsumptionBatchMeterProvider value) {
        this.meterProvider = value;
    }
    /**
     * Sets the meterType property value. The meterType property
     * @param value Value to set for the meterType property.
     */
    public void setMeterType(@jakarta.annotation.Nullable final ClosedConsumptionBatchMeterType value) {
        this.meterType = value;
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
