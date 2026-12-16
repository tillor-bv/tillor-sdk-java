package eu.tillor.sdk.generated.orgs.item.customers.item.invoices.extendoccupationcreditsources;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.ComposedTypeWrapper;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.ParseNodeHelper;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class ExtendOccupationCreditSources implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The amountPerUnitWithTax property
     */
    private Double amountPerUnitWithTax;
    /**
     * The amountTotal property
     */
    private Double amountTotal;
    /**
     * The billingPeriod property
     */
    private ExtendOccupationCreditSourcesBillingPeriod billingPeriod;
    /**
     * The creditedAmountTotal property
     */
    private Double creditedAmountTotal;
    /**
     * The creditedQuantity property
     */
    private Double creditedQuantity;
    /**
     * The description property
     */
    private ExtendOccupationCreditSourcesDescription description;
    /**
     * The endDate property
     */
    private String endDate;
    /**
     * The invoiceDate property
     */
    private OffsetDateTime invoiceDate;
    /**
     * The invoiceDisplayId property
     */
    private String invoiceDisplayId;
    /**
     * The invoiceId property
     */
    private String invoiceId;
    /**
     * The invoiceItemId property
     */
    private String invoiceItemId;
    /**
     * The quantity property
     */
    private Double quantity;
    /**
     * The remainingAmountTotal property
     */
    private Double remainingAmountTotal;
    /**
     * The remainingQuantity property
     */
    private Double remainingQuantity;
    /**
     * The startDate property
     */
    private String startDate;
    /**
     * The taxPercentage property
     */
    private Double taxPercentage;
    /**
     * The taxRegime property
     */
    private ExtendOccupationCreditSourcesTaxRegime taxRegime;
    /**
     * Instantiates a new {@link ExtendOccupationCreditSources} and sets the default values.
     */
    public ExtendOccupationCreditSources() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link ExtendOccupationCreditSources}
     */
    @jakarta.annotation.Nonnull
    public static ExtendOccupationCreditSources createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new ExtendOccupationCreditSources();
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
     * Gets the amountTotal property value. The amountTotal property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getAmountTotal() {
        return this.amountTotal;
    }
    /**
     * Gets the billingPeriod property value. The billingPeriod property
     * @return a {@link ExtendOccupationCreditSourcesBillingPeriod}
     */
    @jakarta.annotation.Nullable
    public ExtendOccupationCreditSourcesBillingPeriod getBillingPeriod() {
        return this.billingPeriod;
    }
    /**
     * Gets the creditedAmountTotal property value. The creditedAmountTotal property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getCreditedAmountTotal() {
        return this.creditedAmountTotal;
    }
    /**
     * Gets the creditedQuantity property value. The creditedQuantity property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getCreditedQuantity() {
        return this.creditedQuantity;
    }
    /**
     * Gets the description property value. The description property
     * @return a {@link ExtendOccupationCreditSourcesDescription}
     */
    @jakarta.annotation.Nullable
    public ExtendOccupationCreditSourcesDescription getDescription() {
        return this.description;
    }
    /**
     * Gets the endDate property value. The endDate property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getEndDate() {
        return this.endDate;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(17);
        deserializerMap.put("amountPerUnitWithTax", (n) -> { this.setAmountPerUnitWithTax(n.getDoubleValue()); });
        deserializerMap.put("amountTotal", (n) -> { this.setAmountTotal(n.getDoubleValue()); });
        deserializerMap.put("billingPeriod", (n) -> { this.setBillingPeriod(n.getObjectValue(ExtendOccupationCreditSourcesBillingPeriod::createFromDiscriminatorValue)); });
        deserializerMap.put("creditedAmountTotal", (n) -> { this.setCreditedAmountTotal(n.getDoubleValue()); });
        deserializerMap.put("creditedQuantity", (n) -> { this.setCreditedQuantity(n.getDoubleValue()); });
        deserializerMap.put("description", (n) -> { this.setDescription(n.getObjectValue(ExtendOccupationCreditSourcesDescription::createFromDiscriminatorValue)); });
        deserializerMap.put("endDate", (n) -> { this.setEndDate(n.getStringValue()); });
        deserializerMap.put("invoiceDate", (n) -> { this.setInvoiceDate(n.getOffsetDateTimeValue()); });
        deserializerMap.put("invoiceDisplayId", (n) -> { this.setInvoiceDisplayId(n.getStringValue()); });
        deserializerMap.put("invoiceId", (n) -> { this.setInvoiceId(n.getStringValue()); });
        deserializerMap.put("invoiceItemId", (n) -> { this.setInvoiceItemId(n.getStringValue()); });
        deserializerMap.put("quantity", (n) -> { this.setQuantity(n.getDoubleValue()); });
        deserializerMap.put("remainingAmountTotal", (n) -> { this.setRemainingAmountTotal(n.getDoubleValue()); });
        deserializerMap.put("remainingQuantity", (n) -> { this.setRemainingQuantity(n.getDoubleValue()); });
        deserializerMap.put("startDate", (n) -> { this.setStartDate(n.getStringValue()); });
        deserializerMap.put("taxPercentage", (n) -> { this.setTaxPercentage(n.getDoubleValue()); });
        deserializerMap.put("taxRegime", (n) -> { this.setTaxRegime(n.getEnumValue(ExtendOccupationCreditSourcesTaxRegime::forValue)); });
        return deserializerMap;
    }
    /**
     * Gets the invoiceDate property value. The invoiceDate property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getInvoiceDate() {
        return this.invoiceDate;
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
     * Gets the invoiceItemId property value. The invoiceItemId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getInvoiceItemId() {
        return this.invoiceItemId;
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
     * Gets the remainingAmountTotal property value. The remainingAmountTotal property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getRemainingAmountTotal() {
        return this.remainingAmountTotal;
    }
    /**
     * Gets the remainingQuantity property value. The remainingQuantity property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getRemainingQuantity() {
        return this.remainingQuantity;
    }
    /**
     * Gets the startDate property value. The startDate property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getStartDate() {
        return this.startDate;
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
     * @return a {@link ExtendOccupationCreditSourcesTaxRegime}
     */
    @jakarta.annotation.Nullable
    public ExtendOccupationCreditSourcesTaxRegime getTaxRegime() {
        return this.taxRegime;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeDoubleValue("amountPerUnitWithTax", this.getAmountPerUnitWithTax());
        writer.writeDoubleValue("amountTotal", this.getAmountTotal());
        writer.writeObjectValue("billingPeriod", this.getBillingPeriod());
        writer.writeDoubleValue("creditedAmountTotal", this.getCreditedAmountTotal());
        writer.writeDoubleValue("creditedQuantity", this.getCreditedQuantity());
        writer.writeObjectValue("description", this.getDescription());
        writer.writeStringValue("endDate", this.getEndDate());
        writer.writeOffsetDateTimeValue("invoiceDate", this.getInvoiceDate());
        writer.writeStringValue("invoiceDisplayId", this.getInvoiceDisplayId());
        writer.writeStringValue("invoiceId", this.getInvoiceId());
        writer.writeStringValue("invoiceItemId", this.getInvoiceItemId());
        writer.writeDoubleValue("quantity", this.getQuantity());
        writer.writeDoubleValue("remainingAmountTotal", this.getRemainingAmountTotal());
        writer.writeDoubleValue("remainingQuantity", this.getRemainingQuantity());
        writer.writeStringValue("startDate", this.getStartDate());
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
     * Sets the amountPerUnitWithTax property value. The amountPerUnitWithTax property
     * @param value Value to set for the amountPerUnitWithTax property.
     */
    public void setAmountPerUnitWithTax(@jakarta.annotation.Nullable final Double value) {
        this.amountPerUnitWithTax = value;
    }
    /**
     * Sets the amountTotal property value. The amountTotal property
     * @param value Value to set for the amountTotal property.
     */
    public void setAmountTotal(@jakarta.annotation.Nullable final Double value) {
        this.amountTotal = value;
    }
    /**
     * Sets the billingPeriod property value. The billingPeriod property
     * @param value Value to set for the billingPeriod property.
     */
    public void setBillingPeriod(@jakarta.annotation.Nullable final ExtendOccupationCreditSourcesBillingPeriod value) {
        this.billingPeriod = value;
    }
    /**
     * Sets the creditedAmountTotal property value. The creditedAmountTotal property
     * @param value Value to set for the creditedAmountTotal property.
     */
    public void setCreditedAmountTotal(@jakarta.annotation.Nullable final Double value) {
        this.creditedAmountTotal = value;
    }
    /**
     * Sets the creditedQuantity property value. The creditedQuantity property
     * @param value Value to set for the creditedQuantity property.
     */
    public void setCreditedQuantity(@jakarta.annotation.Nullable final Double value) {
        this.creditedQuantity = value;
    }
    /**
     * Sets the description property value. The description property
     * @param value Value to set for the description property.
     */
    public void setDescription(@jakarta.annotation.Nullable final ExtendOccupationCreditSourcesDescription value) {
        this.description = value;
    }
    /**
     * Sets the endDate property value. The endDate property
     * @param value Value to set for the endDate property.
     */
    public void setEndDate(@jakarta.annotation.Nullable final String value) {
        this.endDate = value;
    }
    /**
     * Sets the invoiceDate property value. The invoiceDate property
     * @param value Value to set for the invoiceDate property.
     */
    public void setInvoiceDate(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.invoiceDate = value;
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
     * Sets the invoiceItemId property value. The invoiceItemId property
     * @param value Value to set for the invoiceItemId property.
     */
    public void setInvoiceItemId(@jakarta.annotation.Nullable final String value) {
        this.invoiceItemId = value;
    }
    /**
     * Sets the quantity property value. The quantity property
     * @param value Value to set for the quantity property.
     */
    public void setQuantity(@jakarta.annotation.Nullable final Double value) {
        this.quantity = value;
    }
    /**
     * Sets the remainingAmountTotal property value. The remainingAmountTotal property
     * @param value Value to set for the remainingAmountTotal property.
     */
    public void setRemainingAmountTotal(@jakarta.annotation.Nullable final Double value) {
        this.remainingAmountTotal = value;
    }
    /**
     * Sets the remainingQuantity property value. The remainingQuantity property
     * @param value Value to set for the remainingQuantity property.
     */
    public void setRemainingQuantity(@jakarta.annotation.Nullable final Double value) {
        this.remainingQuantity = value;
    }
    /**
     * Sets the startDate property value. The startDate property
     * @param value Value to set for the startDate property.
     */
    public void setStartDate(@jakarta.annotation.Nullable final String value) {
        this.startDate = value;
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
    public void setTaxRegime(@jakarta.annotation.Nullable final ExtendOccupationCreditSourcesTaxRegime value) {
        this.taxRegime = value;
    }
    /**
     * Composed type wrapper for classes {@link ExtendOccupationCreditSourcesBillingPeriodMember1}, {@link ExtendOccupationCreditSourcesBillingPeriodMember2}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class ExtendOccupationCreditSourcesBillingPeriod implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link ExtendOccupationCreditSourcesBillingPeriodMember1}
         */
        private ExtendOccupationCreditSourcesBillingPeriodMember1 extendOccupationCreditSourcesBillingPeriodMember1;
        /**
         * Composed type representation for type {@link ExtendOccupationCreditSourcesBillingPeriodMember2}
         */
        private ExtendOccupationCreditSourcesBillingPeriodMember2 extendOccupationCreditSourcesBillingPeriodMember2;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link ExtendOccupationCreditSourcesBillingPeriod}
         */
        @jakarta.annotation.Nonnull
        public static ExtendOccupationCreditSourcesBillingPeriod createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final ExtendOccupationCreditSourcesBillingPeriod result = new ExtendOccupationCreditSourcesBillingPeriod();
            result.setExtendOccupationCreditSourcesBillingPeriodMember1(new ExtendOccupationCreditSourcesBillingPeriodMember1());
            result.setExtendOccupationCreditSourcesBillingPeriodMember2(new ExtendOccupationCreditSourcesBillingPeriodMember2());
            return result;
        }
        /**
         * Gets the extendOccupationCreditSources_billingPeriodMember1 property value. Composed type representation for type {@link ExtendOccupationCreditSourcesBillingPeriodMember1}
         * @return a {@link ExtendOccupationCreditSourcesBillingPeriodMember1}
         */
        @jakarta.annotation.Nullable
        public ExtendOccupationCreditSourcesBillingPeriodMember1 getExtendOccupationCreditSourcesBillingPeriodMember1() {
            return this.extendOccupationCreditSourcesBillingPeriodMember1;
        }
        /**
         * Gets the extendOccupationCreditSources_billingPeriodMember2 property value. Composed type representation for type {@link ExtendOccupationCreditSourcesBillingPeriodMember2}
         * @return a {@link ExtendOccupationCreditSourcesBillingPeriodMember2}
         */
        @jakarta.annotation.Nullable
        public ExtendOccupationCreditSourcesBillingPeriodMember2 getExtendOccupationCreditSourcesBillingPeriodMember2() {
            return this.extendOccupationCreditSourcesBillingPeriodMember2;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getExtendOccupationCreditSourcesBillingPeriodMember1() != null || this.getExtendOccupationCreditSourcesBillingPeriodMember2() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getExtendOccupationCreditSourcesBillingPeriodMember1(), this.getExtendOccupationCreditSourcesBillingPeriodMember2());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getExtendOccupationCreditSourcesBillingPeriodMember1(), this.getExtendOccupationCreditSourcesBillingPeriodMember2());
        }
        /**
         * Sets the extendOccupationCreditSources_billingPeriodMember1 property value. Composed type representation for type {@link ExtendOccupationCreditSourcesBillingPeriodMember1}
         * @param value Value to set for the extendOccupationCreditSources_billingPeriodMember1 property.
         */
        public void setExtendOccupationCreditSourcesBillingPeriodMember1(@jakarta.annotation.Nullable final ExtendOccupationCreditSourcesBillingPeriodMember1 value) {
            this.extendOccupationCreditSourcesBillingPeriodMember1 = value;
        }
        /**
         * Sets the extendOccupationCreditSources_billingPeriodMember2 property value. Composed type representation for type {@link ExtendOccupationCreditSourcesBillingPeriodMember2}
         * @param value Value to set for the extendOccupationCreditSources_billingPeriodMember2 property.
         */
        public void setExtendOccupationCreditSourcesBillingPeriodMember2(@jakarta.annotation.Nullable final ExtendOccupationCreditSourcesBillingPeriodMember2 value) {
            this.extendOccupationCreditSourcesBillingPeriodMember2 = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link ExtendOccupationCreditSourcesDescriptionMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class ExtendOccupationCreditSourcesDescription implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link ExtendOccupationCreditSourcesDescriptionMember1}
         */
        private ExtendOccupationCreditSourcesDescriptionMember1 extendOccupationCreditSourcesDescriptionMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link ExtendOccupationCreditSourcesDescription}
         */
        @jakarta.annotation.Nonnull
        public static ExtendOccupationCreditSourcesDescription createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final ExtendOccupationCreditSourcesDescription result = new ExtendOccupationCreditSourcesDescription();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setExtendOccupationCreditSourcesDescriptionMember1(new ExtendOccupationCreditSourcesDescriptionMember1());
            }
            return result;
        }
        /**
         * Gets the extendOccupationCreditSources_descriptionMember1 property value. Composed type representation for type {@link ExtendOccupationCreditSourcesDescriptionMember1}
         * @return a {@link ExtendOccupationCreditSourcesDescriptionMember1}
         */
        @jakarta.annotation.Nullable
        public ExtendOccupationCreditSourcesDescriptionMember1 getExtendOccupationCreditSourcesDescriptionMember1() {
            return this.extendOccupationCreditSourcesDescriptionMember1;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getExtendOccupationCreditSourcesDescriptionMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getExtendOccupationCreditSourcesDescriptionMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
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
                writer.writeObjectValue(null, this.getExtendOccupationCreditSourcesDescriptionMember1());
            }
        }
        /**
         * Sets the extendOccupationCreditSources_descriptionMember1 property value. Composed type representation for type {@link ExtendOccupationCreditSourcesDescriptionMember1}
         * @param value Value to set for the extendOccupationCreditSources_descriptionMember1 property.
         */
        public void setExtendOccupationCreditSourcesDescriptionMember1(@jakarta.annotation.Nullable final ExtendOccupationCreditSourcesDescriptionMember1 value) {
            this.extendOccupationCreditSourcesDescriptionMember1 = value;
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
