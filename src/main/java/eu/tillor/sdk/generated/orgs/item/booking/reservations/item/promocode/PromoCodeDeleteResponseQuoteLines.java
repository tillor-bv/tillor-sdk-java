package eu.tillor.sdk.generated.orgs.item.booking.reservations.item.promocode;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class PromoCodeDeleteResponseQuoteLines implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The extraId property
     */
    private String extraId;
    /**
     * The key property
     */
    private String key;
    /**
     * The kind property
     */
    private PromoCodeDeleteResponseQuoteLinesKind kind;
    /**
     * The label property
     */
    private String label;
    /**
     * The periodEnd property
     */
    private String periodEnd;
    /**
     * The periodStart property
     */
    private String periodStart;
    /**
     * The quantity property
     */
    private Double quantity;
    /**
     * The taxPercentage property
     */
    private Double taxPercentage;
    /**
     * The total property
     */
    private Double total;
    /**
     * The unitPrice property
     */
    private Double unitPrice;
    /**
     * Instantiates a new {@link PromoCodeDeleteResponseQuoteLines} and sets the default values.
     */
    public PromoCodeDeleteResponseQuoteLines() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link PromoCodeDeleteResponseQuoteLines}
     */
    @jakarta.annotation.Nonnull
    public static PromoCodeDeleteResponseQuoteLines createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new PromoCodeDeleteResponseQuoteLines();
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
     * Gets the extraId property value. The extraId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getExtraId() {
        return this.extraId;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(10);
        deserializerMap.put("extraId", (n) -> { this.setExtraId(n.getStringValue()); });
        deserializerMap.put("key", (n) -> { this.setKey(n.getStringValue()); });
        deserializerMap.put("kind", (n) -> { this.setKind(n.getEnumValue(PromoCodeDeleteResponseQuoteLinesKind::forValue)); });
        deserializerMap.put("label", (n) -> { this.setLabel(n.getStringValue()); });
        deserializerMap.put("periodEnd", (n) -> { this.setPeriodEnd(n.getStringValue()); });
        deserializerMap.put("periodStart", (n) -> { this.setPeriodStart(n.getStringValue()); });
        deserializerMap.put("quantity", (n) -> { this.setQuantity(n.getDoubleValue()); });
        deserializerMap.put("taxPercentage", (n) -> { this.setTaxPercentage(n.getDoubleValue()); });
        deserializerMap.put("total", (n) -> { this.setTotal(n.getDoubleValue()); });
        deserializerMap.put("unitPrice", (n) -> { this.setUnitPrice(n.getDoubleValue()); });
        return deserializerMap;
    }
    /**
     * Gets the key property value. The key property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getKey() {
        return this.key;
    }
    /**
     * Gets the kind property value. The kind property
     * @return a {@link PromoCodeDeleteResponseQuoteLinesKind}
     */
    @jakarta.annotation.Nullable
    public PromoCodeDeleteResponseQuoteLinesKind getKind() {
        return this.kind;
    }
    /**
     * Gets the label property value. The label property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getLabel() {
        return this.label;
    }
    /**
     * Gets the periodEnd property value. The periodEnd property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getPeriodEnd() {
        return this.periodEnd;
    }
    /**
     * Gets the periodStart property value. The periodStart property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getPeriodStart() {
        return this.periodStart;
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
     * Gets the taxPercentage property value. The taxPercentage property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getTaxPercentage() {
        return this.taxPercentage;
    }
    /**
     * Gets the total property value. The total property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getTotal() {
        return this.total;
    }
    /**
     * Gets the unitPrice property value. The unitPrice property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getUnitPrice() {
        return this.unitPrice;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("extraId", this.getExtraId());
        writer.writeStringValue("key", this.getKey());
        writer.writeEnumValue("kind", this.getKind());
        writer.writeStringValue("label", this.getLabel());
        writer.writeStringValue("periodEnd", this.getPeriodEnd());
        writer.writeStringValue("periodStart", this.getPeriodStart());
        writer.writeDoubleValue("quantity", this.getQuantity());
        writer.writeDoubleValue("taxPercentage", this.getTaxPercentage());
        writer.writeDoubleValue("total", this.getTotal());
        writer.writeDoubleValue("unitPrice", this.getUnitPrice());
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
     * Sets the extraId property value. The extraId property
     * @param value Value to set for the extraId property.
     */
    public void setExtraId(@jakarta.annotation.Nullable final String value) {
        this.extraId = value;
    }
    /**
     * Sets the key property value. The key property
     * @param value Value to set for the key property.
     */
    public void setKey(@jakarta.annotation.Nullable final String value) {
        this.key = value;
    }
    /**
     * Sets the kind property value. The kind property
     * @param value Value to set for the kind property.
     */
    public void setKind(@jakarta.annotation.Nullable final PromoCodeDeleteResponseQuoteLinesKind value) {
        this.kind = value;
    }
    /**
     * Sets the label property value. The label property
     * @param value Value to set for the label property.
     */
    public void setLabel(@jakarta.annotation.Nullable final String value) {
        this.label = value;
    }
    /**
     * Sets the periodEnd property value. The periodEnd property
     * @param value Value to set for the periodEnd property.
     */
    public void setPeriodEnd(@jakarta.annotation.Nullable final String value) {
        this.periodEnd = value;
    }
    /**
     * Sets the periodStart property value. The periodStart property
     * @param value Value to set for the periodStart property.
     */
    public void setPeriodStart(@jakarta.annotation.Nullable final String value) {
        this.periodStart = value;
    }
    /**
     * Sets the quantity property value. The quantity property
     * @param value Value to set for the quantity property.
     */
    public void setQuantity(@jakarta.annotation.Nullable final Double value) {
        this.quantity = value;
    }
    /**
     * Sets the taxPercentage property value. The taxPercentage property
     * @param value Value to set for the taxPercentage property.
     */
    public void setTaxPercentage(@jakarta.annotation.Nullable final Double value) {
        this.taxPercentage = value;
    }
    /**
     * Sets the total property value. The total property
     * @param value Value to set for the total property.
     */
    public void setTotal(@jakarta.annotation.Nullable final Double value) {
        this.total = value;
    }
    /**
     * Sets the unitPrice property value. The unitPrice property
     * @param value Value to set for the unitPrice property.
     */
    public void setUnitPrice(@jakarta.annotation.Nullable final Double value) {
        this.unitPrice = value;
    }
}
