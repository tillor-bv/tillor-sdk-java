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
public class PromoCodeDeleteResponseQuoteMember1PromoMember1 implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The amount property
     */
    private PromoCodeDeleteResponseQuoteMember1PromoMember1Amount amount;
    /**
     * The appliesToExtras property
     */
    private Boolean appliesToExtras;
    /**
     * The appliesToTouristTax property
     */
    private Boolean appliesToTouristTax;
    /**
     * The checkInWeekdays property
     */
    private java.util.List<Integer> checkInWeekdays;
    /**
     * The code property
     */
    private String code;
    /**
     * The firstBookingOnly property
     */
    private Boolean firstBookingOnly;
    /**
     * The firstStayOnly property
     */
    private Boolean firstStayOnly;
    /**
     * The maxNights property
     */
    private PromoCodeDeleteResponseQuoteMember1PromoMember1MaxNights maxNights;
    /**
     * The minNights property
     */
    private Integer minNights;
    /**
     * The percentage property
     */
    private PromoCodeDeleteResponseQuoteMember1PromoMember1Percentage percentage;
    /**
     * The rejected property
     */
    private Boolean rejected;
    /**
     * The stayFrom property
     */
    private PromoCodeDeleteResponseQuoteMember1PromoMember1StayFrom stayFrom;
    /**
     * The stayTo property
     */
    private PromoCodeDeleteResponseQuoteMember1PromoMember1StayTo stayTo;
    /**
     * Instantiates a new {@link PromoCodeDeleteResponseQuoteMember1PromoMember1} and sets the default values.
     */
    public PromoCodeDeleteResponseQuoteMember1PromoMember1() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link PromoCodeDeleteResponseQuoteMember1PromoMember1}
     */
    @jakarta.annotation.Nonnull
    public static PromoCodeDeleteResponseQuoteMember1PromoMember1 createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new PromoCodeDeleteResponseQuoteMember1PromoMember1();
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
     * Gets the amount property value. The amount property
     * @return a {@link PromoCodeDeleteResponseQuoteMember1PromoMember1Amount}
     */
    @jakarta.annotation.Nullable
    public PromoCodeDeleteResponseQuoteMember1PromoMember1Amount getAmount() {
        return this.amount;
    }
    /**
     * Gets the appliesToExtras property value. The appliesToExtras property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getAppliesToExtras() {
        return this.appliesToExtras;
    }
    /**
     * Gets the appliesToTouristTax property value. The appliesToTouristTax property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getAppliesToTouristTax() {
        return this.appliesToTouristTax;
    }
    /**
     * Gets the checkInWeekdays property value. The checkInWeekdays property
     * @return a {@link java.util.List<Integer>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<Integer> getCheckInWeekdays() {
        return this.checkInWeekdays;
    }
    /**
     * Gets the code property value. The code property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCode() {
        return this.code;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(13);
        deserializerMap.put("amount", (n) -> { this.setAmount(n.getObjectValue(PromoCodeDeleteResponseQuoteMember1PromoMember1Amount::createFromDiscriminatorValue)); });
        deserializerMap.put("appliesToExtras", (n) -> { this.setAppliesToExtras(n.getBooleanValue()); });
        deserializerMap.put("appliesToTouristTax", (n) -> { this.setAppliesToTouristTax(n.getBooleanValue()); });
        deserializerMap.put("checkInWeekdays", (n) -> { this.setCheckInWeekdays(n.getCollectionOfPrimitiveValues(Integer.class)); });
        deserializerMap.put("code", (n) -> { this.setCode(n.getStringValue()); });
        deserializerMap.put("firstBookingOnly", (n) -> { this.setFirstBookingOnly(n.getBooleanValue()); });
        deserializerMap.put("firstStayOnly", (n) -> { this.setFirstStayOnly(n.getBooleanValue()); });
        deserializerMap.put("maxNights", (n) -> { this.setMaxNights(n.getObjectValue(PromoCodeDeleteResponseQuoteMember1PromoMember1MaxNights::createFromDiscriminatorValue)); });
        deserializerMap.put("minNights", (n) -> { this.setMinNights(n.getIntegerValue()); });
        deserializerMap.put("percentage", (n) -> { this.setPercentage(n.getObjectValue(PromoCodeDeleteResponseQuoteMember1PromoMember1Percentage::createFromDiscriminatorValue)); });
        deserializerMap.put("rejected", (n) -> { this.setRejected(n.getBooleanValue()); });
        deserializerMap.put("stayFrom", (n) -> { this.setStayFrom(n.getObjectValue(PromoCodeDeleteResponseQuoteMember1PromoMember1StayFrom::createFromDiscriminatorValue)); });
        deserializerMap.put("stayTo", (n) -> { this.setStayTo(n.getObjectValue(PromoCodeDeleteResponseQuoteMember1PromoMember1StayTo::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the firstBookingOnly property value. The firstBookingOnly property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getFirstBookingOnly() {
        return this.firstBookingOnly;
    }
    /**
     * Gets the firstStayOnly property value. The firstStayOnly property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getFirstStayOnly() {
        return this.firstStayOnly;
    }
    /**
     * Gets the maxNights property value. The maxNights property
     * @return a {@link PromoCodeDeleteResponseQuoteMember1PromoMember1MaxNights}
     */
    @jakarta.annotation.Nullable
    public PromoCodeDeleteResponseQuoteMember1PromoMember1MaxNights getMaxNights() {
        return this.maxNights;
    }
    /**
     * Gets the minNights property value. The minNights property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getMinNights() {
        return this.minNights;
    }
    /**
     * Gets the percentage property value. The percentage property
     * @return a {@link PromoCodeDeleteResponseQuoteMember1PromoMember1Percentage}
     */
    @jakarta.annotation.Nullable
    public PromoCodeDeleteResponseQuoteMember1PromoMember1Percentage getPercentage() {
        return this.percentage;
    }
    /**
     * Gets the rejected property value. The rejected property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getRejected() {
        return this.rejected;
    }
    /**
     * Gets the stayFrom property value. The stayFrom property
     * @return a {@link PromoCodeDeleteResponseQuoteMember1PromoMember1StayFrom}
     */
    @jakarta.annotation.Nullable
    public PromoCodeDeleteResponseQuoteMember1PromoMember1StayFrom getStayFrom() {
        return this.stayFrom;
    }
    /**
     * Gets the stayTo property value. The stayTo property
     * @return a {@link PromoCodeDeleteResponseQuoteMember1PromoMember1StayTo}
     */
    @jakarta.annotation.Nullable
    public PromoCodeDeleteResponseQuoteMember1PromoMember1StayTo getStayTo() {
        return this.stayTo;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("amount", this.getAmount());
        writer.writeBooleanValue("appliesToExtras", this.getAppliesToExtras());
        writer.writeBooleanValue("appliesToTouristTax", this.getAppliesToTouristTax());
        writer.writeCollectionOfPrimitiveValues("checkInWeekdays", this.getCheckInWeekdays());
        writer.writeStringValue("code", this.getCode());
        writer.writeBooleanValue("firstBookingOnly", this.getFirstBookingOnly());
        writer.writeBooleanValue("firstStayOnly", this.getFirstStayOnly());
        writer.writeObjectValue("maxNights", this.getMaxNights());
        writer.writeIntegerValue("minNights", this.getMinNights());
        writer.writeObjectValue("percentage", this.getPercentage());
        writer.writeBooleanValue("rejected", this.getRejected());
        writer.writeObjectValue("stayFrom", this.getStayFrom());
        writer.writeObjectValue("stayTo", this.getStayTo());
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
     * Sets the amount property value. The amount property
     * @param value Value to set for the amount property.
     */
    public void setAmount(@jakarta.annotation.Nullable final PromoCodeDeleteResponseQuoteMember1PromoMember1Amount value) {
        this.amount = value;
    }
    /**
     * Sets the appliesToExtras property value. The appliesToExtras property
     * @param value Value to set for the appliesToExtras property.
     */
    public void setAppliesToExtras(@jakarta.annotation.Nullable final Boolean value) {
        this.appliesToExtras = value;
    }
    /**
     * Sets the appliesToTouristTax property value. The appliesToTouristTax property
     * @param value Value to set for the appliesToTouristTax property.
     */
    public void setAppliesToTouristTax(@jakarta.annotation.Nullable final Boolean value) {
        this.appliesToTouristTax = value;
    }
    /**
     * Sets the checkInWeekdays property value. The checkInWeekdays property
     * @param value Value to set for the checkInWeekdays property.
     */
    public void setCheckInWeekdays(@jakarta.annotation.Nullable final java.util.List<Integer> value) {
        this.checkInWeekdays = value;
    }
    /**
     * Sets the code property value. The code property
     * @param value Value to set for the code property.
     */
    public void setCode(@jakarta.annotation.Nullable final String value) {
        this.code = value;
    }
    /**
     * Sets the firstBookingOnly property value. The firstBookingOnly property
     * @param value Value to set for the firstBookingOnly property.
     */
    public void setFirstBookingOnly(@jakarta.annotation.Nullable final Boolean value) {
        this.firstBookingOnly = value;
    }
    /**
     * Sets the firstStayOnly property value. The firstStayOnly property
     * @param value Value to set for the firstStayOnly property.
     */
    public void setFirstStayOnly(@jakarta.annotation.Nullable final Boolean value) {
        this.firstStayOnly = value;
    }
    /**
     * Sets the maxNights property value. The maxNights property
     * @param value Value to set for the maxNights property.
     */
    public void setMaxNights(@jakarta.annotation.Nullable final PromoCodeDeleteResponseQuoteMember1PromoMember1MaxNights value) {
        this.maxNights = value;
    }
    /**
     * Sets the minNights property value. The minNights property
     * @param value Value to set for the minNights property.
     */
    public void setMinNights(@jakarta.annotation.Nullable final Integer value) {
        this.minNights = value;
    }
    /**
     * Sets the percentage property value. The percentage property
     * @param value Value to set for the percentage property.
     */
    public void setPercentage(@jakarta.annotation.Nullable final PromoCodeDeleteResponseQuoteMember1PromoMember1Percentage value) {
        this.percentage = value;
    }
    /**
     * Sets the rejected property value. The rejected property
     * @param value Value to set for the rejected property.
     */
    public void setRejected(@jakarta.annotation.Nullable final Boolean value) {
        this.rejected = value;
    }
    /**
     * Sets the stayFrom property value. The stayFrom property
     * @param value Value to set for the stayFrom property.
     */
    public void setStayFrom(@jakarta.annotation.Nullable final PromoCodeDeleteResponseQuoteMember1PromoMember1StayFrom value) {
        this.stayFrom = value;
    }
    /**
     * Sets the stayTo property value. The stayTo property
     * @param value Value to set for the stayTo property.
     */
    public void setStayTo(@jakarta.annotation.Nullable final PromoCodeDeleteResponseQuoteMember1PromoMember1StayTo value) {
        this.stayTo = value;
    }
    /**
     * Composed type wrapper for classes {@link Double}, {@link PromoCodeDeleteResponseQuoteMember1PromoMember1AmountMember1}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class PromoCodeDeleteResponseQuoteMember1PromoMember1Amount implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link Double}
         */
        private Double doubleEscaped;
        /**
         * Composed type representation for type {@link PromoCodeDeleteResponseQuoteMember1PromoMember1AmountMember1}
         */
        private PromoCodeDeleteResponseQuoteMember1PromoMember1AmountMember1 promoCodeDeleteResponseQuoteMember1PromoMember1AmountMember1;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link PromoCodeDeleteResponseQuoteMember1PromoMember1Amount}
         */
        @jakarta.annotation.Nonnull
        public static PromoCodeDeleteResponseQuoteMember1PromoMember1Amount createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final PromoCodeDeleteResponseQuoteMember1PromoMember1Amount result = new PromoCodeDeleteResponseQuoteMember1PromoMember1Amount();
            if (parseNode.getDoubleValue() != null) {
                result.setDouble(parseNode.getDoubleValue());
            } else {
                result.setPromoCodeDeleteResponseQuoteMember1PromoMember1AmountMember1(new PromoCodeDeleteResponseQuoteMember1PromoMember1AmountMember1());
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
            if (this.getPromoCodeDeleteResponseQuoteMember1PromoMember1AmountMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getPromoCodeDeleteResponseQuoteMember1PromoMember1AmountMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the promoCodeDeleteResponse_quoteMember1_promoMember1_amountMember1 property value. Composed type representation for type {@link PromoCodeDeleteResponseQuoteMember1PromoMember1AmountMember1}
         * @return a {@link PromoCodeDeleteResponseQuoteMember1PromoMember1AmountMember1}
         */
        @jakarta.annotation.Nullable
        public PromoCodeDeleteResponseQuoteMember1PromoMember1AmountMember1 getPromoCodeDeleteResponseQuoteMember1PromoMember1AmountMember1() {
            return this.promoCodeDeleteResponseQuoteMember1PromoMember1AmountMember1;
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
                writer.writeObjectValue(null, this.getPromoCodeDeleteResponseQuoteMember1PromoMember1AmountMember1());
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
         * Sets the promoCodeDeleteResponse_quoteMember1_promoMember1_amountMember1 property value. Composed type representation for type {@link PromoCodeDeleteResponseQuoteMember1PromoMember1AmountMember1}
         * @param value Value to set for the promoCodeDeleteResponse_quoteMember1_promoMember1_amountMember1 property.
         */
        public void setPromoCodeDeleteResponseQuoteMember1PromoMember1AmountMember1(@jakarta.annotation.Nullable final PromoCodeDeleteResponseQuoteMember1PromoMember1AmountMember1 value) {
            this.promoCodeDeleteResponseQuoteMember1PromoMember1AmountMember1 = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link Integer}, {@link PromoCodeDeleteResponseQuoteMember1PromoMember1MaxNightsMember1}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class PromoCodeDeleteResponseQuoteMember1PromoMember1MaxNights implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link Integer}
         */
        private Integer integer;
        /**
         * Composed type representation for type {@link PromoCodeDeleteResponseQuoteMember1PromoMember1MaxNightsMember1}
         */
        private PromoCodeDeleteResponseQuoteMember1PromoMember1MaxNightsMember1 promoCodeDeleteResponseQuoteMember1PromoMember1MaxNightsMember1;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link PromoCodeDeleteResponseQuoteMember1PromoMember1MaxNights}
         */
        @jakarta.annotation.Nonnull
        public static PromoCodeDeleteResponseQuoteMember1PromoMember1MaxNights createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final PromoCodeDeleteResponseQuoteMember1PromoMember1MaxNights result = new PromoCodeDeleteResponseQuoteMember1PromoMember1MaxNights();
            if (parseNode.getIntegerValue() != null) {
                result.setInteger(parseNode.getIntegerValue());
            } else {
                result.setPromoCodeDeleteResponseQuoteMember1PromoMember1MaxNightsMember1(new PromoCodeDeleteResponseQuoteMember1PromoMember1MaxNightsMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getPromoCodeDeleteResponseQuoteMember1PromoMember1MaxNightsMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getPromoCodeDeleteResponseQuoteMember1PromoMember1MaxNightsMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the integer property value. Composed type representation for type {@link Integer}
         * @return a {@link Integer}
         */
        @jakarta.annotation.Nullable
        public Integer getInteger() {
            return this.integer;
        }
        /**
         * Gets the promoCodeDeleteResponse_quoteMember1_promoMember1_maxNightsMember1 property value. Composed type representation for type {@link PromoCodeDeleteResponseQuoteMember1PromoMember1MaxNightsMember1}
         * @return a {@link PromoCodeDeleteResponseQuoteMember1PromoMember1MaxNightsMember1}
         */
        @jakarta.annotation.Nullable
        public PromoCodeDeleteResponseQuoteMember1PromoMember1MaxNightsMember1 getPromoCodeDeleteResponseQuoteMember1PromoMember1MaxNightsMember1() {
            return this.promoCodeDeleteResponseQuoteMember1PromoMember1MaxNightsMember1;
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            if (this.getInteger() != null) {
                writer.writeIntegerValue(null, this.getInteger());
            } else {
                writer.writeObjectValue(null, this.getPromoCodeDeleteResponseQuoteMember1PromoMember1MaxNightsMember1());
            }
        }
        /**
         * Sets the integer property value. Composed type representation for type {@link Integer}
         * @param value Value to set for the integer property.
         */
        public void setInteger(@jakarta.annotation.Nullable final Integer value) {
            this.integer = value;
        }
        /**
         * Sets the promoCodeDeleteResponse_quoteMember1_promoMember1_maxNightsMember1 property value. Composed type representation for type {@link PromoCodeDeleteResponseQuoteMember1PromoMember1MaxNightsMember1}
         * @param value Value to set for the promoCodeDeleteResponse_quoteMember1_promoMember1_maxNightsMember1 property.
         */
        public void setPromoCodeDeleteResponseQuoteMember1PromoMember1MaxNightsMember1(@jakarta.annotation.Nullable final PromoCodeDeleteResponseQuoteMember1PromoMember1MaxNightsMember1 value) {
            this.promoCodeDeleteResponseQuoteMember1PromoMember1MaxNightsMember1 = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link Double}, {@link PromoCodeDeleteResponseQuoteMember1PromoMember1PercentageMember1}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class PromoCodeDeleteResponseQuoteMember1PromoMember1Percentage implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link Double}
         */
        private Double doubleEscaped;
        /**
         * Composed type representation for type {@link PromoCodeDeleteResponseQuoteMember1PromoMember1PercentageMember1}
         */
        private PromoCodeDeleteResponseQuoteMember1PromoMember1PercentageMember1 promoCodeDeleteResponseQuoteMember1PromoMember1PercentageMember1;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link PromoCodeDeleteResponseQuoteMember1PromoMember1Percentage}
         */
        @jakarta.annotation.Nonnull
        public static PromoCodeDeleteResponseQuoteMember1PromoMember1Percentage createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final PromoCodeDeleteResponseQuoteMember1PromoMember1Percentage result = new PromoCodeDeleteResponseQuoteMember1PromoMember1Percentage();
            if (parseNode.getDoubleValue() != null) {
                result.setDouble(parseNode.getDoubleValue());
            } else {
                result.setPromoCodeDeleteResponseQuoteMember1PromoMember1PercentageMember1(new PromoCodeDeleteResponseQuoteMember1PromoMember1PercentageMember1());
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
            if (this.getPromoCodeDeleteResponseQuoteMember1PromoMember1PercentageMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getPromoCodeDeleteResponseQuoteMember1PromoMember1PercentageMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the promoCodeDeleteResponse_quoteMember1_promoMember1_percentageMember1 property value. Composed type representation for type {@link PromoCodeDeleteResponseQuoteMember1PromoMember1PercentageMember1}
         * @return a {@link PromoCodeDeleteResponseQuoteMember1PromoMember1PercentageMember1}
         */
        @jakarta.annotation.Nullable
        public PromoCodeDeleteResponseQuoteMember1PromoMember1PercentageMember1 getPromoCodeDeleteResponseQuoteMember1PromoMember1PercentageMember1() {
            return this.promoCodeDeleteResponseQuoteMember1PromoMember1PercentageMember1;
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
                writer.writeObjectValue(null, this.getPromoCodeDeleteResponseQuoteMember1PromoMember1PercentageMember1());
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
         * Sets the promoCodeDeleteResponse_quoteMember1_promoMember1_percentageMember1 property value. Composed type representation for type {@link PromoCodeDeleteResponseQuoteMember1PromoMember1PercentageMember1}
         * @param value Value to set for the promoCodeDeleteResponse_quoteMember1_promoMember1_percentageMember1 property.
         */
        public void setPromoCodeDeleteResponseQuoteMember1PromoMember1PercentageMember1(@jakarta.annotation.Nullable final PromoCodeDeleteResponseQuoteMember1PromoMember1PercentageMember1 value) {
            this.promoCodeDeleteResponseQuoteMember1PromoMember1PercentageMember1 = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link PromoCodeDeleteResponseQuoteMember1PromoMember1StayFromMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class PromoCodeDeleteResponseQuoteMember1PromoMember1StayFrom implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link PromoCodeDeleteResponseQuoteMember1PromoMember1StayFromMember1}
         */
        private PromoCodeDeleteResponseQuoteMember1PromoMember1StayFromMember1 promoCodeDeleteResponseQuoteMember1PromoMember1StayFromMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link PromoCodeDeleteResponseQuoteMember1PromoMember1StayFrom}
         */
        @jakarta.annotation.Nonnull
        public static PromoCodeDeleteResponseQuoteMember1PromoMember1StayFrom createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final PromoCodeDeleteResponseQuoteMember1PromoMember1StayFrom result = new PromoCodeDeleteResponseQuoteMember1PromoMember1StayFrom();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setPromoCodeDeleteResponseQuoteMember1PromoMember1StayFromMember1(new PromoCodeDeleteResponseQuoteMember1PromoMember1StayFromMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getPromoCodeDeleteResponseQuoteMember1PromoMember1StayFromMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getPromoCodeDeleteResponseQuoteMember1PromoMember1StayFromMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the promoCodeDeleteResponse_quoteMember1_promoMember1_stayFromMember1 property value. Composed type representation for type {@link PromoCodeDeleteResponseQuoteMember1PromoMember1StayFromMember1}
         * @return a {@link PromoCodeDeleteResponseQuoteMember1PromoMember1StayFromMember1}
         */
        @jakarta.annotation.Nullable
        public PromoCodeDeleteResponseQuoteMember1PromoMember1StayFromMember1 getPromoCodeDeleteResponseQuoteMember1PromoMember1StayFromMember1() {
            return this.promoCodeDeleteResponseQuoteMember1PromoMember1StayFromMember1;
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
                writer.writeObjectValue(null, this.getPromoCodeDeleteResponseQuoteMember1PromoMember1StayFromMember1());
            }
        }
        /**
         * Sets the promoCodeDeleteResponse_quoteMember1_promoMember1_stayFromMember1 property value. Composed type representation for type {@link PromoCodeDeleteResponseQuoteMember1PromoMember1StayFromMember1}
         * @param value Value to set for the promoCodeDeleteResponse_quoteMember1_promoMember1_stayFromMember1 property.
         */
        public void setPromoCodeDeleteResponseQuoteMember1PromoMember1StayFromMember1(@jakarta.annotation.Nullable final PromoCodeDeleteResponseQuoteMember1PromoMember1StayFromMember1 value) {
            this.promoCodeDeleteResponseQuoteMember1PromoMember1StayFromMember1 = value;
        }
        /**
         * Sets the string property value. Composed type representation for type {@link String}
         * @param value Value to set for the string property.
         */
        public void setString(@jakarta.annotation.Nullable final String value) {
            this.string = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link PromoCodeDeleteResponseQuoteMember1PromoMember1StayToMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class PromoCodeDeleteResponseQuoteMember1PromoMember1StayTo implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link PromoCodeDeleteResponseQuoteMember1PromoMember1StayToMember1}
         */
        private PromoCodeDeleteResponseQuoteMember1PromoMember1StayToMember1 promoCodeDeleteResponseQuoteMember1PromoMember1StayToMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link PromoCodeDeleteResponseQuoteMember1PromoMember1StayTo}
         */
        @jakarta.annotation.Nonnull
        public static PromoCodeDeleteResponseQuoteMember1PromoMember1StayTo createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final PromoCodeDeleteResponseQuoteMember1PromoMember1StayTo result = new PromoCodeDeleteResponseQuoteMember1PromoMember1StayTo();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setPromoCodeDeleteResponseQuoteMember1PromoMember1StayToMember1(new PromoCodeDeleteResponseQuoteMember1PromoMember1StayToMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getPromoCodeDeleteResponseQuoteMember1PromoMember1StayToMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getPromoCodeDeleteResponseQuoteMember1PromoMember1StayToMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the promoCodeDeleteResponse_quoteMember1_promoMember1_stayToMember1 property value. Composed type representation for type {@link PromoCodeDeleteResponseQuoteMember1PromoMember1StayToMember1}
         * @return a {@link PromoCodeDeleteResponseQuoteMember1PromoMember1StayToMember1}
         */
        @jakarta.annotation.Nullable
        public PromoCodeDeleteResponseQuoteMember1PromoMember1StayToMember1 getPromoCodeDeleteResponseQuoteMember1PromoMember1StayToMember1() {
            return this.promoCodeDeleteResponseQuoteMember1PromoMember1StayToMember1;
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
                writer.writeObjectValue(null, this.getPromoCodeDeleteResponseQuoteMember1PromoMember1StayToMember1());
            }
        }
        /**
         * Sets the promoCodeDeleteResponse_quoteMember1_promoMember1_stayToMember1 property value. Composed type representation for type {@link PromoCodeDeleteResponseQuoteMember1PromoMember1StayToMember1}
         * @param value Value to set for the promoCodeDeleteResponse_quoteMember1_promoMember1_stayToMember1 property.
         */
        public void setPromoCodeDeleteResponseQuoteMember1PromoMember1StayToMember1(@jakarta.annotation.Nullable final PromoCodeDeleteResponseQuoteMember1PromoMember1StayToMember1 value) {
            this.promoCodeDeleteResponseQuoteMember1PromoMember1StayToMember1 = value;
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
