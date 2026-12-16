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
public class InvoiceItemWithRelations implements AdditionalDataHolder, Parsable {
    /**
     * Only in the response when the request has `include=actions`.
     */
    private java.util.List<InvoiceItemAction> actions;
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The amountPerUnit property
     */
    private Double amountPerUnit;
    /**
     * The amountPerUnitWithTax property
     */
    private Double amountPerUnitWithTax;
    /**
     * The amountSubtotal property
     */
    private Double amountSubtotal;
    /**
     * The amountTax property
     */
    private Double amountTax;
    /**
     * The amountTotal property
     */
    private Double amountTotal;
    /**
     * Only in the response when the request has `include=childLines`.
     */
    private java.util.List<InvoiceItem> childLines;
    /**
     * The createdAt property
     */
    private OffsetDateTime createdAt;
    /**
     * The description property
     */
    private String description;
    /**
     * The displaySequence property
     */
    private Double displaySequence;
    /**
     * The id property
     */
    private String id;
    /**
     * Only in the response when the request has `include=invoice`.
     */
    private InvoiceItemWithRelationsInvoice invoice;
    /**
     * The invoiceId property
     */
    private String invoiceId;
    /**
     * The ledger property
     */
    private Double ledger;
    /**
     * The parentItemId property
     */
    private String parentItemId;
    /**
     * Only in the response when the request has `include=parentLine`.
     */
    private InvoiceItemWithRelationsParentLine parentLine;
    /**
     * Only in the response when the request has `include=product`.
     */
    private InvoiceItemWithRelationsProduct product;
    /**
     * The productId property
     */
    private String productId;
    /**
     * The quantity property
     */
    private Double quantity;
    /**
     * The quoteLineKey property
     */
    private String quoteLineKey;
    /**
     * Only in the response when the request has `include=reservation`.
     */
    private InvoiceItemWithRelationsReservation reservation;
    /**
     * The reservationId property
     */
    private String reservationId;
    /**
     * The style property
     */
    private InvoiceItemWithRelationsStyle style;
    /**
     * The taxPercentage property
     */
    private Double taxPercentage;
    /**
     * The taxRegime property
     */
    private InvoiceItemWithRelationsTaxRegime taxRegime;
    /**
     * The updatedAt property
     */
    private OffsetDateTime updatedAt;
    /**
     * Instantiates a new {@link InvoiceItemWithRelations} and sets the default values.
     */
    public InvoiceItemWithRelations() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link InvoiceItemWithRelations}
     */
    @jakarta.annotation.Nonnull
    public static InvoiceItemWithRelations createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new InvoiceItemWithRelations();
    }
    /**
     * Gets the actions property value. Only in the response when the request has `include=actions`.
     * @return a {@link java.util.List<InvoiceItemAction>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<InvoiceItemAction> getActions() {
        return this.actions;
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
     * Gets the amountPerUnit property value. The amountPerUnit property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getAmountPerUnit() {
        return this.amountPerUnit;
    }
    /**
     * Gets the amountPerUnitWithTax property value. The amountPerUnitWithTax property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getAmountPerUnitWithTax() {
        return this.amountPerUnitWithTax;
    }
    /**
     * Gets the amountSubtotal property value. The amountSubtotal property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getAmountSubtotal() {
        return this.amountSubtotal;
    }
    /**
     * Gets the amountTax property value. The amountTax property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getAmountTax() {
        return this.amountTax;
    }
    /**
     * Gets the amountTotal property value. The amountTotal property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getAmountTotal() {
        return this.amountTotal;
    }
    /**
     * Gets the childLines property value. Only in the response when the request has `include=childLines`.
     * @return a {@link java.util.List<InvoiceItem>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<InvoiceItem> getChildLines() {
        return this.childLines;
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
     * Gets the displaySequence property value. The displaySequence property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getDisplaySequence() {
        return this.displaySequence;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(26);
        deserializerMap.put("actions", (n) -> { this.setActions(n.getCollectionOfObjectValues(InvoiceItemAction::createFromDiscriminatorValue)); });
        deserializerMap.put("amountPerUnit", (n) -> { this.setAmountPerUnit(n.getDoubleValue()); });
        deserializerMap.put("amountPerUnitWithTax", (n) -> { this.setAmountPerUnitWithTax(n.getDoubleValue()); });
        deserializerMap.put("amountSubtotal", (n) -> { this.setAmountSubtotal(n.getDoubleValue()); });
        deserializerMap.put("amountTax", (n) -> { this.setAmountTax(n.getDoubleValue()); });
        deserializerMap.put("amountTotal", (n) -> { this.setAmountTotal(n.getDoubleValue()); });
        deserializerMap.put("childLines", (n) -> { this.setChildLines(n.getCollectionOfObjectValues(InvoiceItem::createFromDiscriminatorValue)); });
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("description", (n) -> { this.setDescription(n.getStringValue()); });
        deserializerMap.put("displaySequence", (n) -> { this.setDisplaySequence(n.getDoubleValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("invoice", (n) -> { this.setInvoice(n.getObjectValue(InvoiceItemWithRelationsInvoice::createFromDiscriminatorValue)); });
        deserializerMap.put("invoiceId", (n) -> { this.setInvoiceId(n.getStringValue()); });
        deserializerMap.put("ledger", (n) -> { this.setLedger(n.getDoubleValue()); });
        deserializerMap.put("parentItemId", (n) -> { this.setParentItemId(n.getStringValue()); });
        deserializerMap.put("parentLine", (n) -> { this.setParentLine(n.getObjectValue(InvoiceItemWithRelationsParentLine::createFromDiscriminatorValue)); });
        deserializerMap.put("product", (n) -> { this.setProduct(n.getObjectValue(InvoiceItemWithRelationsProduct::createFromDiscriminatorValue)); });
        deserializerMap.put("productId", (n) -> { this.setProductId(n.getStringValue()); });
        deserializerMap.put("quantity", (n) -> { this.setQuantity(n.getDoubleValue()); });
        deserializerMap.put("quoteLineKey", (n) -> { this.setQuoteLineKey(n.getStringValue()); });
        deserializerMap.put("reservation", (n) -> { this.setReservation(n.getObjectValue(InvoiceItemWithRelationsReservation::createFromDiscriminatorValue)); });
        deserializerMap.put("reservationId", (n) -> { this.setReservationId(n.getStringValue()); });
        deserializerMap.put("style", (n) -> { this.setStyle(n.getEnumValue(InvoiceItemWithRelationsStyle::forValue)); });
        deserializerMap.put("taxPercentage", (n) -> { this.setTaxPercentage(n.getDoubleValue()); });
        deserializerMap.put("taxRegime", (n) -> { this.setTaxRegime(n.getEnumValue(InvoiceItemWithRelationsTaxRegime::forValue)); });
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
     * Gets the invoice property value. Only in the response when the request has `include=invoice`.
     * @return a {@link InvoiceItemWithRelationsInvoice}
     */
    @jakarta.annotation.Nullable
    public InvoiceItemWithRelationsInvoice getInvoice() {
        return this.invoice;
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
     * Gets the ledger property value. The ledger property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getLedger() {
        return this.ledger;
    }
    /**
     * Gets the parentItemId property value. The parentItemId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getParentItemId() {
        return this.parentItemId;
    }
    /**
     * Gets the parentLine property value. Only in the response when the request has `include=parentLine`.
     * @return a {@link InvoiceItemWithRelationsParentLine}
     */
    @jakarta.annotation.Nullable
    public InvoiceItemWithRelationsParentLine getParentLine() {
        return this.parentLine;
    }
    /**
     * Gets the product property value. Only in the response when the request has `include=product`.
     * @return a {@link InvoiceItemWithRelationsProduct}
     */
    @jakarta.annotation.Nullable
    public InvoiceItemWithRelationsProduct getProduct() {
        return this.product;
    }
    /**
     * Gets the productId property value. The productId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getProductId() {
        return this.productId;
    }
    /**
     * Gets the quantity property value. The quantity property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getQuantity() {
        return this.quantity;
    }
    /**
     * Gets the quoteLineKey property value. The quoteLineKey property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getQuoteLineKey() {
        return this.quoteLineKey;
    }
    /**
     * Gets the reservation property value. Only in the response when the request has `include=reservation`.
     * @return a {@link InvoiceItemWithRelationsReservation}
     */
    @jakarta.annotation.Nullable
    public InvoiceItemWithRelationsReservation getReservation() {
        return this.reservation;
    }
    /**
     * Gets the reservationId property value. The reservationId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getReservationId() {
        return this.reservationId;
    }
    /**
     * Gets the style property value. The style property
     * @return a {@link InvoiceItemWithRelationsStyle}
     */
    @jakarta.annotation.Nullable
    public InvoiceItemWithRelationsStyle getStyle() {
        return this.style;
    }
    /**
     * Gets the taxPercentage property value. The taxPercentage property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getTaxPercentage() {
        return this.taxPercentage;
    }
    /**
     * Gets the taxRegime property value. The taxRegime property
     * @return a {@link InvoiceItemWithRelationsTaxRegime}
     */
    @jakarta.annotation.Nullable
    public InvoiceItemWithRelationsTaxRegime getTaxRegime() {
        return this.taxRegime;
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
        writer.writeCollectionOfObjectValues("actions", this.getActions());
        writer.writeDoubleValue("amountPerUnit", this.getAmountPerUnit());
        writer.writeDoubleValue("amountPerUnitWithTax", this.getAmountPerUnitWithTax());
        writer.writeDoubleValue("amountSubtotal", this.getAmountSubtotal());
        writer.writeDoubleValue("amountTax", this.getAmountTax());
        writer.writeDoubleValue("amountTotal", this.getAmountTotal());
        writer.writeCollectionOfObjectValues("childLines", this.getChildLines());
        writer.writeOffsetDateTimeValue("createdAt", this.getCreatedAt());
        writer.writeStringValue("description", this.getDescription());
        writer.writeDoubleValue("displaySequence", this.getDisplaySequence());
        writer.writeStringValue("id", this.getId());
        writer.writeObjectValue("invoice", this.getInvoice());
        writer.writeStringValue("invoiceId", this.getInvoiceId());
        writer.writeDoubleValue("ledger", this.getLedger());
        writer.writeStringValue("parentItemId", this.getParentItemId());
        writer.writeObjectValue("parentLine", this.getParentLine());
        writer.writeObjectValue("product", this.getProduct());
        writer.writeStringValue("productId", this.getProductId());
        writer.writeDoubleValue("quantity", this.getQuantity());
        writer.writeStringValue("quoteLineKey", this.getQuoteLineKey());
        writer.writeObjectValue("reservation", this.getReservation());
        writer.writeStringValue("reservationId", this.getReservationId());
        writer.writeEnumValue("style", this.getStyle());
        writer.writeDoubleValue("taxPercentage", this.getTaxPercentage());
        writer.writeEnumValue("taxRegime", this.getTaxRegime());
        writer.writeOffsetDateTimeValue("updatedAt", this.getUpdatedAt());
        writer.writeAdditionalData(eu.tillor.sdk.internal.Json.nodeValues(this.getAdditionalData()));
    }
    /**
     * Sets the actions property value. Only in the response when the request has `include=actions`.
     * @param value Value to set for the actions property.
     */
    public void setActions(@jakarta.annotation.Nullable final java.util.List<InvoiceItemAction> value) {
        this.actions = value;
    }
    /**
     * Sets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @param value Value to set for the AdditionalData property.
     */
    public void setAdditionalData(@jakarta.annotation.Nullable final Map<String, Object> value) {
        this.additionalData = value;
    }
    /**
     * Sets the amountPerUnit property value. The amountPerUnit property
     * @param value Value to set for the amountPerUnit property.
     */
    public void setAmountPerUnit(@jakarta.annotation.Nullable final Double value) {
        this.amountPerUnit = value;
    }
    /**
     * Sets the amountPerUnitWithTax property value. The amountPerUnitWithTax property
     * @param value Value to set for the amountPerUnitWithTax property.
     */
    public void setAmountPerUnitWithTax(@jakarta.annotation.Nullable final Double value) {
        this.amountPerUnitWithTax = value;
    }
    /**
     * Sets the amountSubtotal property value. The amountSubtotal property
     * @param value Value to set for the amountSubtotal property.
     */
    public void setAmountSubtotal(@jakarta.annotation.Nullable final Double value) {
        this.amountSubtotal = value;
    }
    /**
     * Sets the amountTax property value. The amountTax property
     * @param value Value to set for the amountTax property.
     */
    public void setAmountTax(@jakarta.annotation.Nullable final Double value) {
        this.amountTax = value;
    }
    /**
     * Sets the amountTotal property value. The amountTotal property
     * @param value Value to set for the amountTotal property.
     */
    public void setAmountTotal(@jakarta.annotation.Nullable final Double value) {
        this.amountTotal = value;
    }
    /**
     * Sets the childLines property value. Only in the response when the request has `include=childLines`.
     * @param value Value to set for the childLines property.
     */
    public void setChildLines(@jakarta.annotation.Nullable final java.util.List<InvoiceItem> value) {
        this.childLines = value;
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
     * Sets the displaySequence property value. The displaySequence property
     * @param value Value to set for the displaySequence property.
     */
    public void setDisplaySequence(@jakarta.annotation.Nullable final Double value) {
        this.displaySequence = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the invoice property value. Only in the response when the request has `include=invoice`.
     * @param value Value to set for the invoice property.
     */
    public void setInvoice(@jakarta.annotation.Nullable final InvoiceItemWithRelationsInvoice value) {
        this.invoice = value;
    }
    /**
     * Sets the invoiceId property value. The invoiceId property
     * @param value Value to set for the invoiceId property.
     */
    public void setInvoiceId(@jakarta.annotation.Nullable final String value) {
        this.invoiceId = value;
    }
    /**
     * Sets the ledger property value. The ledger property
     * @param value Value to set for the ledger property.
     */
    public void setLedger(@jakarta.annotation.Nullable final Double value) {
        this.ledger = value;
    }
    /**
     * Sets the parentItemId property value. The parentItemId property
     * @param value Value to set for the parentItemId property.
     */
    public void setParentItemId(@jakarta.annotation.Nullable final String value) {
        this.parentItemId = value;
    }
    /**
     * Sets the parentLine property value. Only in the response when the request has `include=parentLine`.
     * @param value Value to set for the parentLine property.
     */
    public void setParentLine(@jakarta.annotation.Nullable final InvoiceItemWithRelationsParentLine value) {
        this.parentLine = value;
    }
    /**
     * Sets the product property value. Only in the response when the request has `include=product`.
     * @param value Value to set for the product property.
     */
    public void setProduct(@jakarta.annotation.Nullable final InvoiceItemWithRelationsProduct value) {
        this.product = value;
    }
    /**
     * Sets the productId property value. The productId property
     * @param value Value to set for the productId property.
     */
    public void setProductId(@jakarta.annotation.Nullable final String value) {
        this.productId = value;
    }
    /**
     * Sets the quantity property value. The quantity property
     * @param value Value to set for the quantity property.
     */
    public void setQuantity(@jakarta.annotation.Nullable final Double value) {
        this.quantity = value;
    }
    /**
     * Sets the quoteLineKey property value. The quoteLineKey property
     * @param value Value to set for the quoteLineKey property.
     */
    public void setQuoteLineKey(@jakarta.annotation.Nullable final String value) {
        this.quoteLineKey = value;
    }
    /**
     * Sets the reservation property value. Only in the response when the request has `include=reservation`.
     * @param value Value to set for the reservation property.
     */
    public void setReservation(@jakarta.annotation.Nullable final InvoiceItemWithRelationsReservation value) {
        this.reservation = value;
    }
    /**
     * Sets the reservationId property value. The reservationId property
     * @param value Value to set for the reservationId property.
     */
    public void setReservationId(@jakarta.annotation.Nullable final String value) {
        this.reservationId = value;
    }
    /**
     * Sets the style property value. The style property
     * @param value Value to set for the style property.
     */
    public void setStyle(@jakarta.annotation.Nullable final InvoiceItemWithRelationsStyle value) {
        this.style = value;
    }
    /**
     * Sets the taxPercentage property value. The taxPercentage property
     * @param value Value to set for the taxPercentage property.
     */
    public void setTaxPercentage(@jakarta.annotation.Nullable final Double value) {
        this.taxPercentage = value;
    }
    /**
     * Sets the taxRegime property value. The taxRegime property
     * @param value Value to set for the taxRegime property.
     */
    public void setTaxRegime(@jakarta.annotation.Nullable final InvoiceItemWithRelationsTaxRegime value) {
        this.taxRegime = value;
    }
    /**
     * Sets the updatedAt property value. The updatedAt property
     * @param value Value to set for the updatedAt property.
     */
    public void setUpdatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.updatedAt = value;
    }
}
