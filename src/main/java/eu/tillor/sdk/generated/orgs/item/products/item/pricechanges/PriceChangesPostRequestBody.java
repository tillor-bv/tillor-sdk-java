package eu.tillor.sdk.generated.orgs.item.products.item.pricechanges;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.ComposedTypeWrapper;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.ParseNodeHelper;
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
    private PriceChangesPostRequestBodyTaxPercentage taxPercentage;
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
        deserializerMap.put("taxPercentage", (n) -> { this.setTaxPercentage(n.getObjectValue(PriceChangesPostRequestBodyTaxPercentage::createFromDiscriminatorValue)); });
        deserializerMap.put("taxRegime", (n) -> { this.setTaxRegime(n.getObjectValue(PriceChangesPostRequestBodyTaxRegime::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the taxPercentage property value. The taxPercentage property
     * @return a {@link PriceChangesPostRequestBodyTaxPercentage}
     */
    @jakarta.annotation.Nullable
    public PriceChangesPostRequestBodyTaxPercentage getTaxPercentage() {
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
        writer.writeObjectValue("taxPercentage", this.getTaxPercentage());
        writer.writeObjectValue("taxRegime", this.getTaxRegime());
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
    public void setTaxPercentage(@jakarta.annotation.Nullable final PriceChangesPostRequestBodyTaxPercentage value) {
        this.taxPercentage = value;
    }
    /**
     * Sets the taxRegime property value. The taxRegime property
     * @param value Value to set for the taxRegime property.
     */
    public void setTaxRegime(@jakarta.annotation.Nullable final PriceChangesPostRequestBodyTaxRegime value) {
        this.taxRegime = value;
    }
    /**
     * Composed type wrapper for classes {@link Double}, {@link PriceChangesPostRequestBodyTaxPercentageMember1}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class PriceChangesPostRequestBodyTaxPercentage implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link Double}
         */
        private Double doubleEscaped;
        /**
         * Composed type representation for type {@link PriceChangesPostRequestBodyTaxPercentageMember1}
         */
        private PriceChangesPostRequestBodyTaxPercentageMember1 priceChangesPostRequestBodyTaxPercentageMember1;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link PriceChangesPostRequestBodyTaxPercentage}
         */
        @jakarta.annotation.Nonnull
        public static PriceChangesPostRequestBodyTaxPercentage createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final PriceChangesPostRequestBodyTaxPercentage result = new PriceChangesPostRequestBodyTaxPercentage();
            if (parseNode.getDoubleValue() != null) {
                result.setDouble(parseNode.getDoubleValue());
            } else {
                result.setPriceChangesPostRequestBodyTaxPercentageMember1(new PriceChangesPostRequestBodyTaxPercentageMember1());
            }
            return result;
        }
        /**
         * Gets the double property value. Composed type representation for type {@link Double}
         * @return a {@link Double}
         */
        @jakarta.annotation.Nullable
        public Double getDouble() {
            return this.doubleEscaped;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getPriceChangesPostRequestBodyTaxPercentageMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getPriceChangesPostRequestBodyTaxPercentageMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the priceChangesPostRequestBody_taxPercentageMember1 property value. Composed type representation for type {@link PriceChangesPostRequestBodyTaxPercentageMember1}
         * @return a {@link PriceChangesPostRequestBodyTaxPercentageMember1}
         */
        @jakarta.annotation.Nullable
        public PriceChangesPostRequestBodyTaxPercentageMember1 getPriceChangesPostRequestBodyTaxPercentageMember1() {
            return this.priceChangesPostRequestBodyTaxPercentageMember1;
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            if (this.getDouble() != null) {
                writer.writeDoubleValue(null, this.getDouble());
            } else {
                writer.writeObjectValue(null, this.getPriceChangesPostRequestBodyTaxPercentageMember1());
            }
        }
        /**
         * Sets the double property value. Composed type representation for type {@link Double}
         * @param value Value to set for the double property.
         */
        public void setDouble(@jakarta.annotation.Nullable final Double value) {
            this.doubleEscaped = value;
        }
        /**
         * Sets the priceChangesPostRequestBody_taxPercentageMember1 property value. Composed type representation for type {@link PriceChangesPostRequestBodyTaxPercentageMember1}
         * @param value Value to set for the priceChangesPostRequestBody_taxPercentageMember1 property.
         */
        public void setPriceChangesPostRequestBodyTaxPercentageMember1(@jakarta.annotation.Nullable final PriceChangesPostRequestBodyTaxPercentageMember1 value) {
            this.priceChangesPostRequestBodyTaxPercentageMember1 = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link PriceChangesPostRequestBodyTaxRegimeMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class PriceChangesPostRequestBodyTaxRegime implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link PriceChangesPostRequestBodyTaxRegimeMember1}
         */
        private PriceChangesPostRequestBodyTaxRegimeMember1 priceChangesPostRequestBodyTaxRegimeMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link PriceChangesPostRequestBodyTaxRegime}
         */
        @jakarta.annotation.Nonnull
        public static PriceChangesPostRequestBodyTaxRegime createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final PriceChangesPostRequestBodyTaxRegime result = new PriceChangesPostRequestBodyTaxRegime();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setPriceChangesPostRequestBodyTaxRegimeMember1(new PriceChangesPostRequestBodyTaxRegimeMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getPriceChangesPostRequestBodyTaxRegimeMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getPriceChangesPostRequestBodyTaxRegimeMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the priceChangesPostRequestBody_taxRegimeMember1 property value. Composed type representation for type {@link PriceChangesPostRequestBodyTaxRegimeMember1}
         * @return a {@link PriceChangesPostRequestBodyTaxRegimeMember1}
         */
        @jakarta.annotation.Nullable
        public PriceChangesPostRequestBodyTaxRegimeMember1 getPriceChangesPostRequestBodyTaxRegimeMember1() {
            return this.priceChangesPostRequestBodyTaxRegimeMember1;
        }
        /**
         * Gets the string property value. Composed type representation for type {@link String}
         * @return a {@link String}
         */
        @jakarta.annotation.Nullable
        public String getString() {
            return this.string;
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            if (this.getString() != null) {
                writer.writeStringValue(null, this.getString());
            } else {
                writer.writeObjectValue(null, this.getPriceChangesPostRequestBodyTaxRegimeMember1());
            }
        }
        /**
         * Sets the priceChangesPostRequestBody_taxRegimeMember1 property value. Composed type representation for type {@link PriceChangesPostRequestBodyTaxRegimeMember1}
         * @param value Value to set for the priceChangesPostRequestBody_taxRegimeMember1 property.
         */
        public void setPriceChangesPostRequestBodyTaxRegimeMember1(@jakarta.annotation.Nullable final PriceChangesPostRequestBodyTaxRegimeMember1 value) {
            this.priceChangesPostRequestBodyTaxRegimeMember1 = value;
        }
        /**
         * Sets the string property value. Composed type representation for type {@link String}
         * @param value Value to set for the string property.
         */
        public void setString(@jakarta.annotation.Nullable final String value) {
            this.string = value;
        }
    }
}
