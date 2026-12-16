package eu.tillor.sdk.generated.orgs.item.invoices.previewbundlelines;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class PreviewBundleLinesPostRequestBodyInvoiceItemsForBillOnceContext implements AdditionalDataHolder, Parsable {
    /**
     * The actions property
     */
    private java.util.List<PreviewBundleLinesPostRequestBodyInvoiceItemsForBillOnceContextActions> actions;
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The amountPerUnitWithTax property
     */
    private Double amountPerUnitWithTax;
    /**
     * The description property
     */
    private String description;
    /**
     * The fieldKey property
     */
    private String fieldKey;
    /**
     * The id property
     */
    private String id;
    /**
     * The parentItemId property
     */
    private String parentItemId;
    /**
     * The parentItemListIndex property
     */
    private Integer parentItemListIndex;
    /**
     * The productId property
     */
    private String productId;
    /**
     * The quantity property
     */
    private Double quantity;
    /**
     * The style property
     */
    private PreviewBundleLinesPostRequestBodyInvoiceItemsForBillOnceContextStyle style;
    /**
     * The taxPercentage property
     */
    private Double taxPercentage;
    /**
     * The taxRegime property
     */
    private PreviewBundleLinesPostRequestBodyInvoiceItemsForBillOnceContextTaxRegime taxRegime;
    /**
     * Instantiates a new {@link PreviewBundleLinesPostRequestBodyInvoiceItemsForBillOnceContext} and sets the default values.
     */
    public PreviewBundleLinesPostRequestBodyInvoiceItemsForBillOnceContext() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link PreviewBundleLinesPostRequestBodyInvoiceItemsForBillOnceContext}
     */
    @jakarta.annotation.Nonnull
    public static PreviewBundleLinesPostRequestBodyInvoiceItemsForBillOnceContext createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new PreviewBundleLinesPostRequestBodyInvoiceItemsForBillOnceContext();
    }
    /**
     * Gets the actions property value. The actions property
     * @return a {@link java.util.List<PreviewBundleLinesPostRequestBodyInvoiceItemsForBillOnceContextActions>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<PreviewBundleLinesPostRequestBodyInvoiceItemsForBillOnceContextActions> getActions() {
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
     * Gets the amountPerUnitWithTax property value. The amountPerUnitWithTax property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getAmountPerUnitWithTax() {
        return this.amountPerUnitWithTax;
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
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(12);
        deserializerMap.put("actions", (n) -> { this.setActions(n.getCollectionOfObjectValues(PreviewBundleLinesPostRequestBodyInvoiceItemsForBillOnceContextActions::createFromDiscriminatorValue)); });
        deserializerMap.put("amountPerUnitWithTax", (n) -> { this.setAmountPerUnitWithTax(n.getDoubleValue()); });
        deserializerMap.put("description", (n) -> { this.setDescription(n.getStringValue()); });
        deserializerMap.put("fieldKey", (n) -> { this.setFieldKey(n.getStringValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("parentItemId", (n) -> { this.setParentItemId(n.getStringValue()); });
        deserializerMap.put("parentItemListIndex", (n) -> { this.setParentItemListIndex(n.getIntegerValue()); });
        deserializerMap.put("productId", (n) -> { this.setProductId(n.getStringValue()); });
        deserializerMap.put("quantity", (n) -> { this.setQuantity(n.getDoubleValue()); });
        deserializerMap.put("style", (n) -> { this.setStyle(n.getEnumValue(PreviewBundleLinesPostRequestBodyInvoiceItemsForBillOnceContextStyle::forValue)); });
        deserializerMap.put("taxPercentage", (n) -> { this.setTaxPercentage(n.getDoubleValue()); });
        deserializerMap.put("taxRegime", (n) -> { this.setTaxRegime(n.getEnumValue(PreviewBundleLinesPostRequestBodyInvoiceItemsForBillOnceContextTaxRegime::forValue)); });
        return deserializerMap;
    }
    /**
     * Gets the fieldKey property value. The fieldKey property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getFieldKey() {
        return this.fieldKey;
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
     * Gets the parentItemId property value. The parentItemId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getParentItemId() {
        return this.parentItemId;
    }
    /**
     * Gets the parentItemListIndex property value. The parentItemListIndex property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getParentItemListIndex() {
        return this.parentItemListIndex;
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
     * Gets the style property value. The style property
     * @return a {@link PreviewBundleLinesPostRequestBodyInvoiceItemsForBillOnceContextStyle}
     */
    @jakarta.annotation.Nullable
    public PreviewBundleLinesPostRequestBodyInvoiceItemsForBillOnceContextStyle getStyle() {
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
     * @return a {@link PreviewBundleLinesPostRequestBodyInvoiceItemsForBillOnceContextTaxRegime}
     */
    @jakarta.annotation.Nullable
    public PreviewBundleLinesPostRequestBodyInvoiceItemsForBillOnceContextTaxRegime getTaxRegime() {
        return this.taxRegime;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeCollectionOfObjectValues("actions", this.getActions());
        writer.writeDoubleValue("amountPerUnitWithTax", this.getAmountPerUnitWithTax());
        writer.writeStringValue("description", this.getDescription());
        writer.writeStringValue("fieldKey", this.getFieldKey());
        writer.writeStringValue("id", this.getId());
        writer.writeStringValue("parentItemId", this.getParentItemId());
        writer.writeIntegerValue("parentItemListIndex", this.getParentItemListIndex());
        writer.writeStringValue("productId", this.getProductId());
        writer.writeDoubleValue("quantity", this.getQuantity());
        writer.writeEnumValue("style", this.getStyle());
        writer.writeDoubleValue("taxPercentage", this.getTaxPercentage());
        writer.writeEnumValue("taxRegime", this.getTaxRegime());
        writer.writeAdditionalData(eu.tillor.sdk.internal.Json.nodeValues(this.getAdditionalData()));
    }
    /**
     * Sets the actions property value. The actions property
     * @param value Value to set for the actions property.
     */
    public void setActions(@jakarta.annotation.Nullable final java.util.List<PreviewBundleLinesPostRequestBodyInvoiceItemsForBillOnceContextActions> value) {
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
     * Sets the amountPerUnitWithTax property value. The amountPerUnitWithTax property
     * @param value Value to set for the amountPerUnitWithTax property.
     */
    public void setAmountPerUnitWithTax(@jakarta.annotation.Nullable final Double value) {
        this.amountPerUnitWithTax = value;
    }
    /**
     * Sets the description property value. The description property
     * @param value Value to set for the description property.
     */
    public void setDescription(@jakarta.annotation.Nullable final String value) {
        this.description = value;
    }
    /**
     * Sets the fieldKey property value. The fieldKey property
     * @param value Value to set for the fieldKey property.
     */
    public void setFieldKey(@jakarta.annotation.Nullable final String value) {
        this.fieldKey = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the parentItemId property value. The parentItemId property
     * @param value Value to set for the parentItemId property.
     */
    public void setParentItemId(@jakarta.annotation.Nullable final String value) {
        this.parentItemId = value;
    }
    /**
     * Sets the parentItemListIndex property value. The parentItemListIndex property
     * @param value Value to set for the parentItemListIndex property.
     */
    public void setParentItemListIndex(@jakarta.annotation.Nullable final Integer value) {
        this.parentItemListIndex = value;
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
     * Sets the style property value. The style property
     * @param value Value to set for the style property.
     */
    public void setStyle(@jakarta.annotation.Nullable final PreviewBundleLinesPostRequestBodyInvoiceItemsForBillOnceContextStyle value) {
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
    public void setTaxRegime(@jakarta.annotation.Nullable final PreviewBundleLinesPostRequestBodyInvoiceItemsForBillOnceContextTaxRegime value) {
        this.taxRegime = value;
    }
}
