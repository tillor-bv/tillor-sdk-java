package eu.tillor.sdk.generated.orgs.item.occupations;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class OccupationsGetResponseItemsExtendProductMetadataMember1InvoiceBundleStepsMember2 implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The billOncePerInvoice property
     */
    private Boolean billOncePerInvoice;
    /**
     * The description property
     */
    private String description;
    /**
     * The extendAccessMethod property
     */
    private OccupationsGetResponseItemsExtendProductMetadataMember1InvoiceBundleStepsMember2ExtendAccessMethod extendAccessMethod;
    /**
     * The formula property
     */
    private String formula;
    /**
     * The productId property
     */
    private String productId;
    /**
     * The quantity property
     */
    private Double quantity;
    /**
     * The quantityScale property
     */
    private String quantityScale;
    /**
     * The style property
     */
    private OccupationsGetResponseItemsExtendProductMetadataMember1InvoiceBundleStepsMember2Style style;
    /**
     * Instantiates a new {@link OccupationsGetResponseItemsExtendProductMetadataMember1InvoiceBundleStepsMember2} and sets the default values.
     */
    public OccupationsGetResponseItemsExtendProductMetadataMember1InvoiceBundleStepsMember2() {
        this.setAdditionalData(new HashMap<>());
        this.setQuantity(1d);
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link OccupationsGetResponseItemsExtendProductMetadataMember1InvoiceBundleStepsMember2}
     */
    @jakarta.annotation.Nonnull
    public static OccupationsGetResponseItemsExtendProductMetadataMember1InvoiceBundleStepsMember2 createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new OccupationsGetResponseItemsExtendProductMetadataMember1InvoiceBundleStepsMember2();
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
     * Gets the billOncePerInvoice property value. The billOncePerInvoice property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getBillOncePerInvoice() {
        return this.billOncePerInvoice;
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
     * Gets the extendAccessMethod property value. The extendAccessMethod property
     * @return a {@link OccupationsGetResponseItemsExtendProductMetadataMember1InvoiceBundleStepsMember2ExtendAccessMethod}
     */
    @jakarta.annotation.Nullable
    public OccupationsGetResponseItemsExtendProductMetadataMember1InvoiceBundleStepsMember2ExtendAccessMethod getExtendAccessMethod() {
        return this.extendAccessMethod;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(8);
        deserializerMap.put("billOncePerInvoice", (n) -> { this.setBillOncePerInvoice(n.getBooleanValue()); });
        deserializerMap.put("description", (n) -> { this.setDescription(n.getStringValue()); });
        deserializerMap.put("extendAccessMethod", (n) -> { this.setExtendAccessMethod(n.getObjectValue(OccupationsGetResponseItemsExtendProductMetadataMember1InvoiceBundleStepsMember2ExtendAccessMethod::createFromDiscriminatorValue)); });
        deserializerMap.put("formula", (n) -> { this.setFormula(n.getStringValue()); });
        deserializerMap.put("productId", (n) -> { this.setProductId(n.getStringValue()); });
        deserializerMap.put("quantity", (n) -> { this.setQuantity(n.getDoubleValue()); });
        deserializerMap.put("quantityScale", (n) -> { this.setQuantityScale(n.getStringValue()); });
        deserializerMap.put("style", (n) -> { this.setStyle(n.getEnumValue(OccupationsGetResponseItemsExtendProductMetadataMember1InvoiceBundleStepsMember2Style::forValue)); });
        return deserializerMap;
    }
    /**
     * Gets the formula property value. The formula property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getFormula() {
        return this.formula;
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
     * Gets the quantityScale property value. The quantityScale property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getQuantityScale() {
        return this.quantityScale;
    }
    /**
     * Gets the style property value. The style property
     * @return a {@link OccupationsGetResponseItemsExtendProductMetadataMember1InvoiceBundleStepsMember2Style}
     */
    @jakarta.annotation.Nullable
    public OccupationsGetResponseItemsExtendProductMetadataMember1InvoiceBundleStepsMember2Style getStyle() {
        return this.style;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeBooleanValue("billOncePerInvoice", this.getBillOncePerInvoice());
        writer.writeStringValue("description", this.getDescription());
        writer.writeObjectValue("extendAccessMethod", this.getExtendAccessMethod());
        writer.writeStringValue("formula", this.getFormula());
        writer.writeStringValue("productId", this.getProductId());
        writer.writeDoubleValue("quantity", this.getQuantity());
        writer.writeStringValue("quantityScale", this.getQuantityScale());
        writer.writeEnumValue("style", this.getStyle());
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
     * Sets the billOncePerInvoice property value. The billOncePerInvoice property
     * @param value Value to set for the billOncePerInvoice property.
     */
    public void setBillOncePerInvoice(@jakarta.annotation.Nullable final Boolean value) {
        this.billOncePerInvoice = value;
    }
    /**
     * Sets the description property value. The description property
     * @param value Value to set for the description property.
     */
    public void setDescription(@jakarta.annotation.Nullable final String value) {
        this.description = value;
    }
    /**
     * Sets the extendAccessMethod property value. The extendAccessMethod property
     * @param value Value to set for the extendAccessMethod property.
     */
    public void setExtendAccessMethod(@jakarta.annotation.Nullable final OccupationsGetResponseItemsExtendProductMetadataMember1InvoiceBundleStepsMember2ExtendAccessMethod value) {
        this.extendAccessMethod = value;
    }
    /**
     * Sets the formula property value. The formula property
     * @param value Value to set for the formula property.
     */
    public void setFormula(@jakarta.annotation.Nullable final String value) {
        this.formula = value;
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
     * Sets the quantityScale property value. The quantityScale property
     * @param value Value to set for the quantityScale property.
     */
    public void setQuantityScale(@jakarta.annotation.Nullable final String value) {
        this.quantityScale = value;
    }
    /**
     * Sets the style property value. The style property
     * @param value Value to set for the style property.
     */
    public void setStyle(@jakarta.annotation.Nullable final OccupationsGetResponseItemsExtendProductMetadataMember1InvoiceBundleStepsMember2Style value) {
        this.style = value;
    }
}
