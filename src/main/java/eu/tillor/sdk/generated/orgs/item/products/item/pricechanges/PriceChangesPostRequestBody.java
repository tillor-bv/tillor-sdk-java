package eu.tillor.sdk.generated.orgs.item.products.item.pricechanges;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class PriceChangesPostRequestBody implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The amountPerUnit property
     */
    private Double amountPerUnit;
    /**
     * The effectiveFrom property
     */
    private LocalDate effectiveFrom;
    /**
     * The taxPercentage property
     */
    private Double taxPercentage;
    /**
     * The taxRegime property
     */
    private PriceChangesPostRequestBodyTaxRegime taxRegime;
    /**
     * Instantiates a new {@link PriceChangesPostRequestBody} and sets the default values.
     */
    public PriceChangesPostRequestBody() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link PriceChangesPostRequestBody}
     */
    @jakarta.annotation.Nonnull
    public static PriceChangesPostRequestBody createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new PriceChangesPostRequestBody();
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
     * Gets the effectiveFrom property value. The effectiveFrom property
     * @return a {@link LocalDate}
     */
    @jakarta.annotation.Nullable
    public LocalDate getEffectiveFrom() {
        return this.effectiveFrom;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(4);
        deserializerMap.put("amountPerUnit", (n) -> { this.setAmountPerUnit(n.getDoubleValue()); });
        deserializerMap.put("effectiveFrom", (n) -> { this.setEffectiveFrom(n.getLocalDateValue()); });
        deserializerMap.put("taxPercentage", (n) -> { this.setTaxPercentage(n.getDoubleValue()); });
        deserializerMap.put("taxRegime", (n) -> { this.setTaxRegime(n.getEnumValue(PriceChangesPostRequestBodyTaxRegime::forValue)); });
        return deserializerMap;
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
     * @return a {@link PriceChangesPostRequestBodyTaxRegime}
     */
    @jakarta.annotation.Nullable
    public PriceChangesPostRequestBodyTaxRegime getTaxRegime() {
        return this.taxRegime;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeDoubleValue("amountPerUnit", this.getAmountPerUnit());
        writer.writeLocalDateValue("effectiveFrom", this.getEffectiveFrom());
        writer.writeDoubleValue("taxPercentage", this.getTaxPercentage());
        writer.writeEnumValue("taxRegime", this.getTaxRegime());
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
     * Sets the amountPerUnit property value. The amountPerUnit property
     * @param value Value to set for the amountPerUnit property.
     */
    public void setAmountPerUnit(@jakarta.annotation.Nullable final Double value) {
        this.amountPerUnit = value;
    }
    /**
     * Sets the effectiveFrom property value. The effectiveFrom property
     * @param value Value to set for the effectiveFrom property.
     */
    public void setEffectiveFrom(@jakarta.annotation.Nullable final LocalDate value) {
        this.effectiveFrom = value;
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
    public void setTaxRegime(@jakarta.annotation.Nullable final PriceChangesPostRequestBodyTaxRegime value) {
        this.taxRegime = value;
    }
}
