package eu.tillor.sdk.generated.orgs.item.meters.item.batches;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import eu.tillor.sdk.generated.models.MeterReading;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class Batches implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The closed property
     */
    private Boolean closed;
    /**
     * The consumption property
     */
    private Double consumption;
    /**
     * The createdAt property
     */
    private OffsetDateTime createdAt;
    /**
     * The customer property
     */
    private BatchesCustomer customer;
    /**
     * The customerId property
     */
    private String customerId;
    /**
     * The endReading property
     */
    private BatchesEndReading endReading;
    /**
     * The endReadingId property
     */
    private String endReadingId;
    /**
     * The id property
     */
    private String id;
    /**
     * The invoice property
     */
    private BatchesInvoice invoice;
    /**
     * The invoiced property
     */
    private Boolean invoiced;
    /**
     * The invoiceId property
     */
    private String invoiceId;
    /**
     * The meterId property
     */
    private String meterId;
    /**
     * The startReading property
     */
    private MeterReading startReading;
    /**
     * The startReadingId property
     */
    private String startReadingId;
    /**
     * The updatedAt property
     */
    private OffsetDateTime updatedAt;
    /**
     * Instantiates a new {@link Batches} and sets the default values.
     */
    public Batches() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link Batches}
     */
    @jakarta.annotation.Nonnull
    public static Batches createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new Batches();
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
     * Gets the closed property value. The closed property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getClosed() {
        return this.closed;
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
     * Gets the createdAt property value. The createdAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getCreatedAt() {
        return this.createdAt;
    }
    /**
     * Gets the customer property value. The customer property
     * @return a {@link BatchesCustomer}
     */
    @jakarta.annotation.Nullable
    public BatchesCustomer getCustomer() {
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
     * Gets the endReading property value. The endReading property
     * @return a {@link BatchesEndReading}
     */
    @jakarta.annotation.Nullable
    public BatchesEndReading getEndReading() {
        return this.endReading;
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(15);
        deserializerMap.put("closed", (n) -> { this.setClosed(n.getBooleanValue()); });
        deserializerMap.put("consumption", (n) -> { this.setConsumption(n.getDoubleValue()); });
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("customer", (n) -> { this.setCustomer(n.getObjectValue(BatchesCustomer::createFromDiscriminatorValue)); });
        deserializerMap.put("customerId", (n) -> { this.setCustomerId(n.getStringValue()); });
        deserializerMap.put("endReading", (n) -> { this.setEndReading(n.getObjectValue(BatchesEndReading::createFromDiscriminatorValue)); });
        deserializerMap.put("endReadingId", (n) -> { this.setEndReadingId(n.getStringValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("invoice", (n) -> { this.setInvoice(n.getObjectValue(BatchesInvoice::createFromDiscriminatorValue)); });
        deserializerMap.put("invoiceId", (n) -> { this.setInvoiceId(n.getStringValue()); });
        deserializerMap.put("invoiced", (n) -> { this.setInvoiced(n.getBooleanValue()); });
        deserializerMap.put("meterId", (n) -> { this.setMeterId(n.getStringValue()); });
        deserializerMap.put("startReading", (n) -> { this.setStartReading(n.getObjectValue(MeterReading::createFromDiscriminatorValue)); });
        deserializerMap.put("startReadingId", (n) -> { this.setStartReadingId(n.getStringValue()); });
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
     * Gets the invoice property value. The invoice property
     * @return a {@link BatchesInvoice}
     */
    @jakarta.annotation.Nullable
    public BatchesInvoice getInvoice() {
        return this.invoice;
    }
    /**
     * Gets the invoiced property value. The invoiced property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getInvoiced() {
        return this.invoiced;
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
     * Gets the startReading property value. The startReading property
     * @return a {@link MeterReading}
     */
    @jakarta.annotation.Nullable
    public MeterReading getStartReading() {
        return this.startReading;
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
        writer.writeBooleanValue("closed", this.getClosed());
        writer.writeDoubleValue("consumption", this.getConsumption());
        writer.writeOffsetDateTimeValue("createdAt", this.getCreatedAt());
        writer.writeObjectValue("customer", this.getCustomer());
        writer.writeStringValue("customerId", this.getCustomerId());
        writer.writeObjectValue("endReading", this.getEndReading());
        writer.writeStringValue("endReadingId", this.getEndReadingId());
        writer.writeStringValue("id", this.getId());
        writer.writeObjectValue("invoice", this.getInvoice());
        writer.writeBooleanValue("invoiced", this.getInvoiced());
        writer.writeStringValue("invoiceId", this.getInvoiceId());
        writer.writeStringValue("meterId", this.getMeterId());
        writer.writeObjectValue("startReading", this.getStartReading());
        writer.writeStringValue("startReadingId", this.getStartReadingId());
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
     * Sets the closed property value. The closed property
     * @param value Value to set for the closed property.
     */
    public void setClosed(@jakarta.annotation.Nullable final Boolean value) {
        this.closed = value;
    }
    /**
     * Sets the consumption property value. The consumption property
     * @param value Value to set for the consumption property.
     */
    public void setConsumption(@jakarta.annotation.Nullable final Double value) {
        this.consumption = value;
    }
    /**
     * Sets the createdAt property value. The createdAt property
     * @param value Value to set for the createdAt property.
     */
    public void setCreatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.createdAt = value;
    }
    /**
     * Sets the customer property value. The customer property
     * @param value Value to set for the customer property.
     */
    public void setCustomer(@jakarta.annotation.Nullable final BatchesCustomer value) {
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
     * Sets the endReading property value. The endReading property
     * @param value Value to set for the endReading property.
     */
    public void setEndReading(@jakarta.annotation.Nullable final BatchesEndReading value) {
        this.endReading = value;
    }
    /**
     * Sets the endReadingId property value. The endReadingId property
     * @param value Value to set for the endReadingId property.
     */
    public void setEndReadingId(@jakarta.annotation.Nullable final String value) {
        this.endReadingId = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the invoice property value. The invoice property
     * @param value Value to set for the invoice property.
     */
    public void setInvoice(@jakarta.annotation.Nullable final BatchesInvoice value) {
        this.invoice = value;
    }
    /**
     * Sets the invoiced property value. The invoiced property
     * @param value Value to set for the invoiced property.
     */
    public void setInvoiced(@jakarta.annotation.Nullable final Boolean value) {
        this.invoiced = value;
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
     * Sets the startReading property value. The startReading property
     * @param value Value to set for the startReading property.
     */
    public void setStartReading(@jakarta.annotation.Nullable final MeterReading value) {
        this.startReading = value;
    }
    /**
     * Sets the startReadingId property value. The startReadingId property
     * @param value Value to set for the startReadingId property.
     */
    public void setStartReadingId(@jakarta.annotation.Nullable final String value) {
        this.startReadingId = value;
    }
    /**
     * Sets the updatedAt property value. The updatedAt property
     * @param value Value to set for the updatedAt property.
     */
    public void setUpdatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.updatedAt = value;
    }
}
