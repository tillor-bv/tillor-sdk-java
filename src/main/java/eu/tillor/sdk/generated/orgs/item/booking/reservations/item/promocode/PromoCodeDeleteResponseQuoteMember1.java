package eu.tillor.sdk.generated.orgs.item.booking.reservations.item.promocode;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.ComposedTypeWrapper;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.ParseNodeHelper;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class PromoCodeDeleteResponseQuoteMember1 implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The checkIn property
     */
    private String checkIn;
    /**
     * The checkOut property
     */
    private String checkOut;
    /**
     * The deposit property
     */
    private Double deposit;
    /**
     * The discount property
     */
    private Double discount;
    /**
     * The issues property
     */
    private java.util.List<PromoCodeDeleteResponseQuoteMember1Issues> issues;
    /**
     * The lines property
     */
    private java.util.List<PromoCodeDeleteResponseQuoteMember1Lines> lines;
    /**
     * The nightPrices property
     */
    private java.util.List<PromoCodeDeleteResponseQuoteMember1NightPrices> nightPrices;
    /**
     * The nights property
     */
    private Integer nights;
    /**
     * The promo property
     */
    private PromoCodeDeleteResponseQuoteMember1Promo promo;
    /**
     * The subtotal property
     */
    private Double subtotal;
    /**
     * The taxTotal property
     */
    private Double taxTotal;
    /**
     * The total property
     */
    private Double total;
    /**
     * The valid property
     */
    private Boolean valid;
    /**
     * Instantiates a new {@link PromoCodeDeleteResponseQuoteMember1} and sets the default values.
     */
    public PromoCodeDeleteResponseQuoteMember1() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link PromoCodeDeleteResponseQuoteMember1}
     */
    @jakarta.annotation.Nonnull
    public static PromoCodeDeleteResponseQuoteMember1 createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new PromoCodeDeleteResponseQuoteMember1();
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
     * Gets the checkIn property value. The checkIn property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCheckIn() {
        return this.checkIn;
    }
    /**
     * Gets the checkOut property value. The checkOut property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCheckOut() {
        return this.checkOut;
    }
    /**
     * Gets the deposit property value. The deposit property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getDeposit() {
        return this.deposit;
    }
    /**
     * Gets the discount property value. The discount property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getDiscount() {
        return this.discount;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(13);
        deserializerMap.put("checkIn", (n) -> { this.setCheckIn(n.getStringValue()); });
        deserializerMap.put("checkOut", (n) -> { this.setCheckOut(n.getStringValue()); });
        deserializerMap.put("deposit", (n) -> { this.setDeposit(n.getDoubleValue()); });
        deserializerMap.put("discount", (n) -> { this.setDiscount(n.getDoubleValue()); });
        deserializerMap.put("issues", (n) -> { this.setIssues(n.getCollectionOfObjectValues(PromoCodeDeleteResponseQuoteMember1Issues::createFromDiscriminatorValue)); });
        deserializerMap.put("lines", (n) -> { this.setLines(n.getCollectionOfObjectValues(PromoCodeDeleteResponseQuoteMember1Lines::createFromDiscriminatorValue)); });
        deserializerMap.put("nightPrices", (n) -> { this.setNightPrices(n.getCollectionOfObjectValues(PromoCodeDeleteResponseQuoteMember1NightPrices::createFromDiscriminatorValue)); });
        deserializerMap.put("nights", (n) -> { this.setNights(n.getIntegerValue()); });
        deserializerMap.put("promo", (n) -> { this.setPromo(n.getObjectValue(PromoCodeDeleteResponseQuoteMember1Promo::createFromDiscriminatorValue)); });
        deserializerMap.put("subtotal", (n) -> { this.setSubtotal(n.getDoubleValue()); });
        deserializerMap.put("taxTotal", (n) -> { this.setTaxTotal(n.getDoubleValue()); });
        deserializerMap.put("total", (n) -> { this.setTotal(n.getDoubleValue()); });
        deserializerMap.put("valid", (n) -> { this.setValid(n.getBooleanValue()); });
        return deserializerMap;
    }
    /**
     * Gets the issues property value. The issues property
     * @return a {@link java.util.List<PromoCodeDeleteResponseQuoteMember1Issues>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<PromoCodeDeleteResponseQuoteMember1Issues> getIssues() {
        return this.issues;
    }
    /**
     * Gets the lines property value. The lines property
     * @return a {@link java.util.List<PromoCodeDeleteResponseQuoteMember1Lines>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<PromoCodeDeleteResponseQuoteMember1Lines> getLines() {
        return this.lines;
    }
    /**
     * Gets the nightPrices property value. The nightPrices property
     * @return a {@link java.util.List<PromoCodeDeleteResponseQuoteMember1NightPrices>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<PromoCodeDeleteResponseQuoteMember1NightPrices> getNightPrices() {
        return this.nightPrices;
    }
    /**
     * Gets the nights property value. The nights property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getNights() {
        return this.nights;
    }
    /**
     * Gets the promo property value. The promo property
     * @return a {@link PromoCodeDeleteResponseQuoteMember1Promo}
     */
    @jakarta.annotation.Nullable
    public PromoCodeDeleteResponseQuoteMember1Promo getPromo() {
        return this.promo;
    }
    /**
     * Gets the subtotal property value. The subtotal property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getSubtotal() {
        return this.subtotal;
    }
    /**
     * Gets the taxTotal property value. The taxTotal property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getTaxTotal() {
        return this.taxTotal;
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
     * Gets the valid property value. The valid property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getValid() {
        return this.valid;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("checkIn", this.getCheckIn());
        writer.writeStringValue("checkOut", this.getCheckOut());
        writer.writeDoubleValue("deposit", this.getDeposit());
        writer.writeDoubleValue("discount", this.getDiscount());
        writer.writeCollectionOfObjectValues("issues", this.getIssues());
        writer.writeCollectionOfObjectValues("lines", this.getLines());
        writer.writeCollectionOfObjectValues("nightPrices", this.getNightPrices());
        writer.writeIntegerValue("nights", this.getNights());
        writer.writeObjectValue("promo", this.getPromo());
        writer.writeDoubleValue("subtotal", this.getSubtotal());
        writer.writeDoubleValue("taxTotal", this.getTaxTotal());
        writer.writeDoubleValue("total", this.getTotal());
        writer.writeBooleanValue("valid", this.getValid());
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
     * Sets the checkIn property value. The checkIn property
     * @param value Value to set for the checkIn property.
     */
    public void setCheckIn(@jakarta.annotation.Nullable final String value) {
        this.checkIn = value;
    }
    /**
     * Sets the checkOut property value. The checkOut property
     * @param value Value to set for the checkOut property.
     */
    public void setCheckOut(@jakarta.annotation.Nullable final String value) {
        this.checkOut = value;
    }
    /**
     * Sets the deposit property value. The deposit property
     * @param value Value to set for the deposit property.
     */
    public void setDeposit(@jakarta.annotation.Nullable final Double value) {
        this.deposit = value;
    }
    /**
     * Sets the discount property value. The discount property
     * @param value Value to set for the discount property.
     */
    public void setDiscount(@jakarta.annotation.Nullable final Double value) {
        this.discount = value;
    }
    /**
     * Sets the issues property value. The issues property
     * @param value Value to set for the issues property.
     */
    public void setIssues(@jakarta.annotation.Nullable final java.util.List<PromoCodeDeleteResponseQuoteMember1Issues> value) {
        this.issues = value;
    }
    /**
     * Sets the lines property value. The lines property
     * @param value Value to set for the lines property.
     */
    public void setLines(@jakarta.annotation.Nullable final java.util.List<PromoCodeDeleteResponseQuoteMember1Lines> value) {
        this.lines = value;
    }
    /**
     * Sets the nightPrices property value. The nightPrices property
     * @param value Value to set for the nightPrices property.
     */
    public void setNightPrices(@jakarta.annotation.Nullable final java.util.List<PromoCodeDeleteResponseQuoteMember1NightPrices> value) {
        this.nightPrices = value;
    }
    /**
     * Sets the nights property value. The nights property
     * @param value Value to set for the nights property.
     */
    public void setNights(@jakarta.annotation.Nullable final Integer value) {
        this.nights = value;
    }
    /**
     * Sets the promo property value. The promo property
     * @param value Value to set for the promo property.
     */
    public void setPromo(@jakarta.annotation.Nullable final PromoCodeDeleteResponseQuoteMember1Promo value) {
        this.promo = value;
    }
    /**
     * Sets the subtotal property value. The subtotal property
     * @param value Value to set for the subtotal property.
     */
    public void setSubtotal(@jakarta.annotation.Nullable final Double value) {
        this.subtotal = value;
    }
    /**
     * Sets the taxTotal property value. The taxTotal property
     * @param value Value to set for the taxTotal property.
     */
    public void setTaxTotal(@jakarta.annotation.Nullable final Double value) {
        this.taxTotal = value;
    }
    /**
     * Sets the total property value. The total property
     * @param value Value to set for the total property.
     */
    public void setTotal(@jakarta.annotation.Nullable final Double value) {
        this.total = value;
    }
    /**
     * Sets the valid property value. The valid property
     * @param value Value to set for the valid property.
     */
    public void setValid(@jakarta.annotation.Nullable final Boolean value) {
        this.valid = value;
    }
    /**
     * Composed type wrapper for classes {@link PromoCodeDeleteResponseQuoteMember1PromoMember1}, {@link PromoCodeDeleteResponseQuoteMember1PromoMember2}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class PromoCodeDeleteResponseQuoteMember1Promo implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link PromoCodeDeleteResponseQuoteMember1PromoMember1}
         */
        private PromoCodeDeleteResponseQuoteMember1PromoMember1 promoCodeDeleteResponseQuoteMember1PromoMember1;
        /**
         * Composed type representation for type {@link PromoCodeDeleteResponseQuoteMember1PromoMember2}
         */
        private PromoCodeDeleteResponseQuoteMember1PromoMember2 promoCodeDeleteResponseQuoteMember1PromoMember2;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link PromoCodeDeleteResponseQuoteMember1Promo}
         */
        @jakarta.annotation.Nonnull
        public static PromoCodeDeleteResponseQuoteMember1Promo createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final PromoCodeDeleteResponseQuoteMember1Promo result = new PromoCodeDeleteResponseQuoteMember1Promo();
            result.setPromoCodeDeleteResponseQuoteMember1PromoMember1(new PromoCodeDeleteResponseQuoteMember1PromoMember1());
            result.setPromoCodeDeleteResponseQuoteMember1PromoMember2(new PromoCodeDeleteResponseQuoteMember1PromoMember2());
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getPromoCodeDeleteResponseQuoteMember1PromoMember1() != null || this.getPromoCodeDeleteResponseQuoteMember1PromoMember2() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getPromoCodeDeleteResponseQuoteMember1PromoMember1(), this.getPromoCodeDeleteResponseQuoteMember1PromoMember2());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the promoCodeDeleteResponse_quoteMember1_promoMember1 property value. Composed type representation for type {@link PromoCodeDeleteResponseQuoteMember1PromoMember1}
         * @return a {@link PromoCodeDeleteResponseQuoteMember1PromoMember1}
         */
        @jakarta.annotation.Nullable
        public PromoCodeDeleteResponseQuoteMember1PromoMember1 getPromoCodeDeleteResponseQuoteMember1PromoMember1() {
            return this.promoCodeDeleteResponseQuoteMember1PromoMember1;
        }
        /**
         * Gets the promoCodeDeleteResponse_quoteMember1_promoMember2 property value. Composed type representation for type {@link PromoCodeDeleteResponseQuoteMember1PromoMember2}
         * @return a {@link PromoCodeDeleteResponseQuoteMember1PromoMember2}
         */
        @jakarta.annotation.Nullable
        public PromoCodeDeleteResponseQuoteMember1PromoMember2 getPromoCodeDeleteResponseQuoteMember1PromoMember2() {
            return this.promoCodeDeleteResponseQuoteMember1PromoMember2;
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getPromoCodeDeleteResponseQuoteMember1PromoMember1(), this.getPromoCodeDeleteResponseQuoteMember1PromoMember2());
        }
        /**
         * Sets the promoCodeDeleteResponse_quoteMember1_promoMember1 property value. Composed type representation for type {@link PromoCodeDeleteResponseQuoteMember1PromoMember1}
         * @param value Value to set for the promoCodeDeleteResponse_quoteMember1_promoMember1 property.
         */
        public void setPromoCodeDeleteResponseQuoteMember1PromoMember1(@jakarta.annotation.Nullable final PromoCodeDeleteResponseQuoteMember1PromoMember1 value) {
            this.promoCodeDeleteResponseQuoteMember1PromoMember1 = value;
        }
        /**
         * Sets the promoCodeDeleteResponse_quoteMember1_promoMember2 property value. Composed type representation for type {@link PromoCodeDeleteResponseQuoteMember1PromoMember2}
         * @param value Value to set for the promoCodeDeleteResponse_quoteMember1_promoMember2 property.
         */
        public void setPromoCodeDeleteResponseQuoteMember1PromoMember2(@jakarta.annotation.Nullable final PromoCodeDeleteResponseQuoteMember1PromoMember2 value) {
            this.promoCodeDeleteResponseQuoteMember1PromoMember2 = value;
        }
    }
}
