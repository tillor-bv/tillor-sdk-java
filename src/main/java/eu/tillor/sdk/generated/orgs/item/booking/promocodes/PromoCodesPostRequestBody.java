package eu.tillor.sdk.generated.orgs.item.booking.promocodes;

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
public class PromoCodesPostRequestBody implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The amount property
     */
    private PromoCodesPostRequestBodyAmount amount;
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
     * The description property
     */
    private PromoCodesPostRequestBodyDescription description;
    /**
     * The enabled property
     */
    private Boolean enabled;
    /**
     * The firstBookingOnly property
     */
    private Boolean firstBookingOnly;
    /**
     * The maxNights property
     */
    private PromoCodesPostRequestBodyMaxNights maxNights;
    /**
     * The maxUses property
     */
    private PromoCodesPostRequestBodyMaxUses maxUses;
    /**
     * The maxUsesPerCustomer property
     */
    private PromoCodesPostRequestBodyMaxUsesPerCustomer maxUsesPerCustomer;
    /**
     * The minNights property
     */
    private Integer minNights;
    /**
     * The percentage property
     */
    private PromoCodesPostRequestBodyPercentage percentage;
    /**
     * The stayFrom property
     */
    private PromoCodesPostRequestBodyStayFrom stayFrom;
    /**
     * The stayTo property
     */
    private PromoCodesPostRequestBodyStayTo stayTo;
    /**
     * The terrainTypeIds property
     */
    private java.util.List<String> terrainTypeIds;
    /**
     * The validFrom property
     */
    private PromoCodesPostRequestBodyValidFrom validFrom;
    /**
     * The validTo property
     */
    private PromoCodesPostRequestBodyValidTo validTo;
    /**
     * Instantiates a new {@link PromoCodesPostRequestBody} and sets the default values.
     */
    public PromoCodesPostRequestBody() {
        this.setAdditionalData(new HashMap<>());
        this.setAppliesToExtras(false);
        this.setAppliesToTouristTax(false);
        this.setEnabled(true);
        this.setFirstBookingOnly(false);
        this.setMinNights(1);
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link PromoCodesPostRequestBody}
     */
    @jakarta.annotation.Nonnull
    public static PromoCodesPostRequestBody createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new PromoCodesPostRequestBody();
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
     * @return a {@link PromoCodesPostRequestBodyAmount}
     */
    @jakarta.annotation.Nullable
    public PromoCodesPostRequestBodyAmount getAmount() {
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
     * Gets the description property value. The description property
     * @return a {@link PromoCodesPostRequestBodyDescription}
     */
    @jakarta.annotation.Nullable
    public PromoCodesPostRequestBodyDescription getDescription() {
        return this.description;
    }
    /**
     * Gets the enabled property value. The enabled property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getEnabled() {
        return this.enabled;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(18);
        deserializerMap.put("amount", (n) -> { this.setAmount(n.getObjectValue(PromoCodesPostRequestBodyAmount::createFromDiscriminatorValue)); });
        deserializerMap.put("appliesToExtras", (n) -> { this.setAppliesToExtras(n.getBooleanValue()); });
        deserializerMap.put("appliesToTouristTax", (n) -> { this.setAppliesToTouristTax(n.getBooleanValue()); });
        deserializerMap.put("checkInWeekdays", (n) -> { this.setCheckInWeekdays(n.getCollectionOfPrimitiveValues(Integer.class)); });
        deserializerMap.put("code", (n) -> { this.setCode(n.getStringValue()); });
        deserializerMap.put("description", (n) -> { this.setDescription(n.getObjectValue(PromoCodesPostRequestBodyDescription::createFromDiscriminatorValue)); });
        deserializerMap.put("enabled", (n) -> { this.setEnabled(n.getBooleanValue()); });
        deserializerMap.put("firstBookingOnly", (n) -> { this.setFirstBookingOnly(n.getBooleanValue()); });
        deserializerMap.put("maxNights", (n) -> { this.setMaxNights(n.getObjectValue(PromoCodesPostRequestBodyMaxNights::createFromDiscriminatorValue)); });
        deserializerMap.put("maxUses", (n) -> { this.setMaxUses(n.getObjectValue(PromoCodesPostRequestBodyMaxUses::createFromDiscriminatorValue)); });
        deserializerMap.put("maxUsesPerCustomer", (n) -> { this.setMaxUsesPerCustomer(n.getObjectValue(PromoCodesPostRequestBodyMaxUsesPerCustomer::createFromDiscriminatorValue)); });
        deserializerMap.put("minNights", (n) -> { this.setMinNights(n.getIntegerValue()); });
        deserializerMap.put("percentage", (n) -> { this.setPercentage(n.getObjectValue(PromoCodesPostRequestBodyPercentage::createFromDiscriminatorValue)); });
        deserializerMap.put("stayFrom", (n) -> { this.setStayFrom(n.getObjectValue(PromoCodesPostRequestBodyStayFrom::createFromDiscriminatorValue)); });
        deserializerMap.put("stayTo", (n) -> { this.setStayTo(n.getObjectValue(PromoCodesPostRequestBodyStayTo::createFromDiscriminatorValue)); });
        deserializerMap.put("terrainTypeIds", (n) -> { this.setTerrainTypeIds(n.getCollectionOfPrimitiveValues(String.class)); });
        deserializerMap.put("validFrom", (n) -> { this.setValidFrom(n.getObjectValue(PromoCodesPostRequestBodyValidFrom::createFromDiscriminatorValue)); });
        deserializerMap.put("validTo", (n) -> { this.setValidTo(n.getObjectValue(PromoCodesPostRequestBodyValidTo::createFromDiscriminatorValue)); });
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
     * Gets the maxNights property value. The maxNights property
     * @return a {@link PromoCodesPostRequestBodyMaxNights}
     */
    @jakarta.annotation.Nullable
    public PromoCodesPostRequestBodyMaxNights getMaxNights() {
        return this.maxNights;
    }
    /**
     * Gets the maxUses property value. The maxUses property
     * @return a {@link PromoCodesPostRequestBodyMaxUses}
     */
    @jakarta.annotation.Nullable
    public PromoCodesPostRequestBodyMaxUses getMaxUses() {
        return this.maxUses;
    }
    /**
     * Gets the maxUsesPerCustomer property value. The maxUsesPerCustomer property
     * @return a {@link PromoCodesPostRequestBodyMaxUsesPerCustomer}
     */
    @jakarta.annotation.Nullable
    public PromoCodesPostRequestBodyMaxUsesPerCustomer getMaxUsesPerCustomer() {
        return this.maxUsesPerCustomer;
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
     * @return a {@link PromoCodesPostRequestBodyPercentage}
     */
    @jakarta.annotation.Nullable
    public PromoCodesPostRequestBodyPercentage getPercentage() {
        return this.percentage;
    }
    /**
     * Gets the stayFrom property value. The stayFrom property
     * @return a {@link PromoCodesPostRequestBodyStayFrom}
     */
    @jakarta.annotation.Nullable
    public PromoCodesPostRequestBodyStayFrom getStayFrom() {
        return this.stayFrom;
    }
    /**
     * Gets the stayTo property value. The stayTo property
     * @return a {@link PromoCodesPostRequestBodyStayTo}
     */
    @jakarta.annotation.Nullable
    public PromoCodesPostRequestBodyStayTo getStayTo() {
        return this.stayTo;
    }
    /**
     * Gets the terrainTypeIds property value. The terrainTypeIds property
     * @return a {@link java.util.List<String>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<String> getTerrainTypeIds() {
        return this.terrainTypeIds;
    }
    /**
     * Gets the validFrom property value. The validFrom property
     * @return a {@link PromoCodesPostRequestBodyValidFrom}
     */
    @jakarta.annotation.Nullable
    public PromoCodesPostRequestBodyValidFrom getValidFrom() {
        return this.validFrom;
    }
    /**
     * Gets the validTo property value. The validTo property
     * @return a {@link PromoCodesPostRequestBodyValidTo}
     */
    @jakarta.annotation.Nullable
    public PromoCodesPostRequestBodyValidTo getValidTo() {
        return this.validTo;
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
        writer.writeObjectValue("description", this.getDescription());
        writer.writeBooleanValue("enabled", this.getEnabled());
        writer.writeBooleanValue("firstBookingOnly", this.getFirstBookingOnly());
        writer.writeObjectValue("maxNights", this.getMaxNights());
        writer.writeObjectValue("maxUses", this.getMaxUses());
        writer.writeObjectValue("maxUsesPerCustomer", this.getMaxUsesPerCustomer());
        writer.writeIntegerValue("minNights", this.getMinNights());
        writer.writeObjectValue("percentage", this.getPercentage());
        writer.writeObjectValue("stayFrom", this.getStayFrom());
        writer.writeObjectValue("stayTo", this.getStayTo());
        writer.writeCollectionOfPrimitiveValues("terrainTypeIds", this.getTerrainTypeIds());
        writer.writeObjectValue("validFrom", this.getValidFrom());
        writer.writeObjectValue("validTo", this.getValidTo());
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
    public void setAmount(@jakarta.annotation.Nullable final PromoCodesPostRequestBodyAmount value) {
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
     * Sets the description property value. The description property
     * @param value Value to set for the description property.
     */
    public void setDescription(@jakarta.annotation.Nullable final PromoCodesPostRequestBodyDescription value) {
        this.description = value;
    }
    /**
     * Sets the enabled property value. The enabled property
     * @param value Value to set for the enabled property.
     */
    public void setEnabled(@jakarta.annotation.Nullable final Boolean value) {
        this.enabled = value;
    }
    /**
     * Sets the firstBookingOnly property value. The firstBookingOnly property
     * @param value Value to set for the firstBookingOnly property.
     */
    public void setFirstBookingOnly(@jakarta.annotation.Nullable final Boolean value) {
        this.firstBookingOnly = value;
    }
    /**
     * Sets the maxNights property value. The maxNights property
     * @param value Value to set for the maxNights property.
     */
    public void setMaxNights(@jakarta.annotation.Nullable final PromoCodesPostRequestBodyMaxNights value) {
        this.maxNights = value;
    }
    /**
     * Sets the maxUses property value. The maxUses property
     * @param value Value to set for the maxUses property.
     */
    public void setMaxUses(@jakarta.annotation.Nullable final PromoCodesPostRequestBodyMaxUses value) {
        this.maxUses = value;
    }
    /**
     * Sets the maxUsesPerCustomer property value. The maxUsesPerCustomer property
     * @param value Value to set for the maxUsesPerCustomer property.
     */
    public void setMaxUsesPerCustomer(@jakarta.annotation.Nullable final PromoCodesPostRequestBodyMaxUsesPerCustomer value) {
        this.maxUsesPerCustomer = value;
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
    public void setPercentage(@jakarta.annotation.Nullable final PromoCodesPostRequestBodyPercentage value) {
        this.percentage = value;
    }
    /**
     * Sets the stayFrom property value. The stayFrom property
     * @param value Value to set for the stayFrom property.
     */
    public void setStayFrom(@jakarta.annotation.Nullable final PromoCodesPostRequestBodyStayFrom value) {
        this.stayFrom = value;
    }
    /**
     * Sets the stayTo property value. The stayTo property
     * @param value Value to set for the stayTo property.
     */
    public void setStayTo(@jakarta.annotation.Nullable final PromoCodesPostRequestBodyStayTo value) {
        this.stayTo = value;
    }
    /**
     * Sets the terrainTypeIds property value. The terrainTypeIds property
     * @param value Value to set for the terrainTypeIds property.
     */
    public void setTerrainTypeIds(@jakarta.annotation.Nullable final java.util.List<String> value) {
        this.terrainTypeIds = value;
    }
    /**
     * Sets the validFrom property value. The validFrom property
     * @param value Value to set for the validFrom property.
     */
    public void setValidFrom(@jakarta.annotation.Nullable final PromoCodesPostRequestBodyValidFrom value) {
        this.validFrom = value;
    }
    /**
     * Sets the validTo property value. The validTo property
     * @param value Value to set for the validTo property.
     */
    public void setValidTo(@jakarta.annotation.Nullable final PromoCodesPostRequestBodyValidTo value) {
        this.validTo = value;
    }
    /**
     * Composed type wrapper for classes {@link Double}, {@link PromoCodesPostRequestBodyAmountMember1}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class PromoCodesPostRequestBodyAmount implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link Double}
         */
        private Double doubleEscaped;
        /**
         * Composed type representation for type {@link PromoCodesPostRequestBodyAmountMember1}
         */
        private PromoCodesPostRequestBodyAmountMember1 promoCodesPostRequestBodyAmountMember1;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link PromoCodesPostRequestBodyAmount}
         */
        @jakarta.annotation.Nonnull
        public static PromoCodesPostRequestBodyAmount createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final PromoCodesPostRequestBodyAmount result = new PromoCodesPostRequestBodyAmount();
            if (parseNode.getDoubleValue() != null) {
                result.setDouble(parseNode.getDoubleValue());
            } else {
                result.setPromoCodesPostRequestBodyAmountMember1(new PromoCodesPostRequestBodyAmountMember1());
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
            if (this.getPromoCodesPostRequestBodyAmountMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getPromoCodesPostRequestBodyAmountMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the promoCodesPostRequestBody_amountMember1 property value. Composed type representation for type {@link PromoCodesPostRequestBodyAmountMember1}
         * @return a {@link PromoCodesPostRequestBodyAmountMember1}
         */
        @jakarta.annotation.Nullable
        public PromoCodesPostRequestBodyAmountMember1 getPromoCodesPostRequestBodyAmountMember1() {
            return this.promoCodesPostRequestBodyAmountMember1;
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
                writer.writeObjectValue(null, this.getPromoCodesPostRequestBodyAmountMember1());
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
         * Sets the promoCodesPostRequestBody_amountMember1 property value. Composed type representation for type {@link PromoCodesPostRequestBodyAmountMember1}
         * @param value Value to set for the promoCodesPostRequestBody_amountMember1 property.
         */
        public void setPromoCodesPostRequestBodyAmountMember1(@jakarta.annotation.Nullable final PromoCodesPostRequestBodyAmountMember1 value) {
            this.promoCodesPostRequestBodyAmountMember1 = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link PromoCodesPostRequestBodyDescriptionMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class PromoCodesPostRequestBodyDescription implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link PromoCodesPostRequestBodyDescriptionMember1}
         */
        private PromoCodesPostRequestBodyDescriptionMember1 promoCodesPostRequestBodyDescriptionMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link PromoCodesPostRequestBodyDescription}
         */
        @jakarta.annotation.Nonnull
        public static PromoCodesPostRequestBodyDescription createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final PromoCodesPostRequestBodyDescription result = new PromoCodesPostRequestBodyDescription();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setPromoCodesPostRequestBodyDescriptionMember1(new PromoCodesPostRequestBodyDescriptionMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getPromoCodesPostRequestBodyDescriptionMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getPromoCodesPostRequestBodyDescriptionMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the promoCodesPostRequestBody_descriptionMember1 property value. Composed type representation for type {@link PromoCodesPostRequestBodyDescriptionMember1}
         * @return a {@link PromoCodesPostRequestBodyDescriptionMember1}
         */
        @jakarta.annotation.Nullable
        public PromoCodesPostRequestBodyDescriptionMember1 getPromoCodesPostRequestBodyDescriptionMember1() {
            return this.promoCodesPostRequestBodyDescriptionMember1;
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
                writer.writeObjectValue(null, this.getPromoCodesPostRequestBodyDescriptionMember1());
            }
        }
        /**
         * Sets the promoCodesPostRequestBody_descriptionMember1 property value. Composed type representation for type {@link PromoCodesPostRequestBodyDescriptionMember1}
         * @param value Value to set for the promoCodesPostRequestBody_descriptionMember1 property.
         */
        public void setPromoCodesPostRequestBodyDescriptionMember1(@jakarta.annotation.Nullable final PromoCodesPostRequestBodyDescriptionMember1 value) {
            this.promoCodesPostRequestBodyDescriptionMember1 = value;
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
     * Composed type wrapper for classes {@link Integer}, {@link PromoCodesPostRequestBodyMaxNightsMember1}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class PromoCodesPostRequestBodyMaxNights implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link Integer}
         */
        private Integer integer;
        /**
         * Composed type representation for type {@link PromoCodesPostRequestBodyMaxNightsMember1}
         */
        private PromoCodesPostRequestBodyMaxNightsMember1 promoCodesPostRequestBodyMaxNightsMember1;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link PromoCodesPostRequestBodyMaxNights}
         */
        @jakarta.annotation.Nonnull
        public static PromoCodesPostRequestBodyMaxNights createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final PromoCodesPostRequestBodyMaxNights result = new PromoCodesPostRequestBodyMaxNights();
            if (parseNode.getIntegerValue() != null) {
                result.setInteger(parseNode.getIntegerValue());
            } else {
                result.setPromoCodesPostRequestBodyMaxNightsMember1(new PromoCodesPostRequestBodyMaxNightsMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getPromoCodesPostRequestBodyMaxNightsMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getPromoCodesPostRequestBodyMaxNightsMember1());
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
         * Gets the promoCodesPostRequestBody_maxNightsMember1 property value. Composed type representation for type {@link PromoCodesPostRequestBodyMaxNightsMember1}
         * @return a {@link PromoCodesPostRequestBodyMaxNightsMember1}
         */
        @jakarta.annotation.Nullable
        public PromoCodesPostRequestBodyMaxNightsMember1 getPromoCodesPostRequestBodyMaxNightsMember1() {
            return this.promoCodesPostRequestBodyMaxNightsMember1;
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
                writer.writeObjectValue(null, this.getPromoCodesPostRequestBodyMaxNightsMember1());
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
         * Sets the promoCodesPostRequestBody_maxNightsMember1 property value. Composed type representation for type {@link PromoCodesPostRequestBodyMaxNightsMember1}
         * @param value Value to set for the promoCodesPostRequestBody_maxNightsMember1 property.
         */
        public void setPromoCodesPostRequestBodyMaxNightsMember1(@jakarta.annotation.Nullable final PromoCodesPostRequestBodyMaxNightsMember1 value) {
            this.promoCodesPostRequestBodyMaxNightsMember1 = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link Integer}, {@link PromoCodesPostRequestBodyMaxUsesMember1}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class PromoCodesPostRequestBodyMaxUses implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link Integer}
         */
        private Integer integer;
        /**
         * Composed type representation for type {@link PromoCodesPostRequestBodyMaxUsesMember1}
         */
        private PromoCodesPostRequestBodyMaxUsesMember1 promoCodesPostRequestBodyMaxUsesMember1;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link PromoCodesPostRequestBodyMaxUses}
         */
        @jakarta.annotation.Nonnull
        public static PromoCodesPostRequestBodyMaxUses createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final PromoCodesPostRequestBodyMaxUses result = new PromoCodesPostRequestBodyMaxUses();
            if (parseNode.getIntegerValue() != null) {
                result.setInteger(parseNode.getIntegerValue());
            } else {
                result.setPromoCodesPostRequestBodyMaxUsesMember1(new PromoCodesPostRequestBodyMaxUsesMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getPromoCodesPostRequestBodyMaxUsesMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getPromoCodesPostRequestBodyMaxUsesMember1());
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
         * Gets the promoCodesPostRequestBody_maxUsesMember1 property value. Composed type representation for type {@link PromoCodesPostRequestBodyMaxUsesMember1}
         * @return a {@link PromoCodesPostRequestBodyMaxUsesMember1}
         */
        @jakarta.annotation.Nullable
        public PromoCodesPostRequestBodyMaxUsesMember1 getPromoCodesPostRequestBodyMaxUsesMember1() {
            return this.promoCodesPostRequestBodyMaxUsesMember1;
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
                writer.writeObjectValue(null, this.getPromoCodesPostRequestBodyMaxUsesMember1());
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
         * Sets the promoCodesPostRequestBody_maxUsesMember1 property value. Composed type representation for type {@link PromoCodesPostRequestBodyMaxUsesMember1}
         * @param value Value to set for the promoCodesPostRequestBody_maxUsesMember1 property.
         */
        public void setPromoCodesPostRequestBodyMaxUsesMember1(@jakarta.annotation.Nullable final PromoCodesPostRequestBodyMaxUsesMember1 value) {
            this.promoCodesPostRequestBodyMaxUsesMember1 = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link Integer}, {@link PromoCodesPostRequestBodyMaxUsesPerCustomerMember1}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class PromoCodesPostRequestBodyMaxUsesPerCustomer implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link Integer}
         */
        private Integer integer;
        /**
         * Composed type representation for type {@link PromoCodesPostRequestBodyMaxUsesPerCustomerMember1}
         */
        private PromoCodesPostRequestBodyMaxUsesPerCustomerMember1 promoCodesPostRequestBodyMaxUsesPerCustomerMember1;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link PromoCodesPostRequestBodyMaxUsesPerCustomer}
         */
        @jakarta.annotation.Nonnull
        public static PromoCodesPostRequestBodyMaxUsesPerCustomer createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final PromoCodesPostRequestBodyMaxUsesPerCustomer result = new PromoCodesPostRequestBodyMaxUsesPerCustomer();
            if (parseNode.getIntegerValue() != null) {
                result.setInteger(parseNode.getIntegerValue());
            } else {
                result.setPromoCodesPostRequestBodyMaxUsesPerCustomerMember1(new PromoCodesPostRequestBodyMaxUsesPerCustomerMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getPromoCodesPostRequestBodyMaxUsesPerCustomerMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getPromoCodesPostRequestBodyMaxUsesPerCustomerMember1());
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
         * Gets the promoCodesPostRequestBody_maxUsesPerCustomerMember1 property value. Composed type representation for type {@link PromoCodesPostRequestBodyMaxUsesPerCustomerMember1}
         * @return a {@link PromoCodesPostRequestBodyMaxUsesPerCustomerMember1}
         */
        @jakarta.annotation.Nullable
        public PromoCodesPostRequestBodyMaxUsesPerCustomerMember1 getPromoCodesPostRequestBodyMaxUsesPerCustomerMember1() {
            return this.promoCodesPostRequestBodyMaxUsesPerCustomerMember1;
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
                writer.writeObjectValue(null, this.getPromoCodesPostRequestBodyMaxUsesPerCustomerMember1());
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
         * Sets the promoCodesPostRequestBody_maxUsesPerCustomerMember1 property value. Composed type representation for type {@link PromoCodesPostRequestBodyMaxUsesPerCustomerMember1}
         * @param value Value to set for the promoCodesPostRequestBody_maxUsesPerCustomerMember1 property.
         */
        public void setPromoCodesPostRequestBodyMaxUsesPerCustomerMember1(@jakarta.annotation.Nullable final PromoCodesPostRequestBodyMaxUsesPerCustomerMember1 value) {
            this.promoCodesPostRequestBodyMaxUsesPerCustomerMember1 = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link Double}, {@link PromoCodesPostRequestBodyPercentageMember1}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class PromoCodesPostRequestBodyPercentage implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link Double}
         */
        private Double doubleEscaped;
        /**
         * Composed type representation for type {@link PromoCodesPostRequestBodyPercentageMember1}
         */
        private PromoCodesPostRequestBodyPercentageMember1 promoCodesPostRequestBodyPercentageMember1;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link PromoCodesPostRequestBodyPercentage}
         */
        @jakarta.annotation.Nonnull
        public static PromoCodesPostRequestBodyPercentage createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final PromoCodesPostRequestBodyPercentage result = new PromoCodesPostRequestBodyPercentage();
            if (parseNode.getDoubleValue() != null) {
                result.setDouble(parseNode.getDoubleValue());
            } else {
                result.setPromoCodesPostRequestBodyPercentageMember1(new PromoCodesPostRequestBodyPercentageMember1());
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
            if (this.getPromoCodesPostRequestBodyPercentageMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getPromoCodesPostRequestBodyPercentageMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the promoCodesPostRequestBody_percentageMember1 property value. Composed type representation for type {@link PromoCodesPostRequestBodyPercentageMember1}
         * @return a {@link PromoCodesPostRequestBodyPercentageMember1}
         */
        @jakarta.annotation.Nullable
        public PromoCodesPostRequestBodyPercentageMember1 getPromoCodesPostRequestBodyPercentageMember1() {
            return this.promoCodesPostRequestBodyPercentageMember1;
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
                writer.writeObjectValue(null, this.getPromoCodesPostRequestBodyPercentageMember1());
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
         * Sets the promoCodesPostRequestBody_percentageMember1 property value. Composed type representation for type {@link PromoCodesPostRequestBodyPercentageMember1}
         * @param value Value to set for the promoCodesPostRequestBody_percentageMember1 property.
         */
        public void setPromoCodesPostRequestBodyPercentageMember1(@jakarta.annotation.Nullable final PromoCodesPostRequestBodyPercentageMember1 value) {
            this.promoCodesPostRequestBodyPercentageMember1 = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link PromoCodesPostRequestBodyStayFromMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class PromoCodesPostRequestBodyStayFrom implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link PromoCodesPostRequestBodyStayFromMember1}
         */
        private PromoCodesPostRequestBodyStayFromMember1 promoCodesPostRequestBodyStayFromMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link PromoCodesPostRequestBodyStayFrom}
         */
        @jakarta.annotation.Nonnull
        public static PromoCodesPostRequestBodyStayFrom createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final PromoCodesPostRequestBodyStayFrom result = new PromoCodesPostRequestBodyStayFrom();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setPromoCodesPostRequestBodyStayFromMember1(new PromoCodesPostRequestBodyStayFromMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getPromoCodesPostRequestBodyStayFromMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getPromoCodesPostRequestBodyStayFromMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the promoCodesPostRequestBody_stayFromMember1 property value. Composed type representation for type {@link PromoCodesPostRequestBodyStayFromMember1}
         * @return a {@link PromoCodesPostRequestBodyStayFromMember1}
         */
        @jakarta.annotation.Nullable
        public PromoCodesPostRequestBodyStayFromMember1 getPromoCodesPostRequestBodyStayFromMember1() {
            return this.promoCodesPostRequestBodyStayFromMember1;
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
                writer.writeObjectValue(null, this.getPromoCodesPostRequestBodyStayFromMember1());
            }
        }
        /**
         * Sets the promoCodesPostRequestBody_stayFromMember1 property value. Composed type representation for type {@link PromoCodesPostRequestBodyStayFromMember1}
         * @param value Value to set for the promoCodesPostRequestBody_stayFromMember1 property.
         */
        public void setPromoCodesPostRequestBodyStayFromMember1(@jakarta.annotation.Nullable final PromoCodesPostRequestBodyStayFromMember1 value) {
            this.promoCodesPostRequestBodyStayFromMember1 = value;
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
     * Composed type wrapper for classes {@link PromoCodesPostRequestBodyStayToMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class PromoCodesPostRequestBodyStayTo implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link PromoCodesPostRequestBodyStayToMember1}
         */
        private PromoCodesPostRequestBodyStayToMember1 promoCodesPostRequestBodyStayToMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link PromoCodesPostRequestBodyStayTo}
         */
        @jakarta.annotation.Nonnull
        public static PromoCodesPostRequestBodyStayTo createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final PromoCodesPostRequestBodyStayTo result = new PromoCodesPostRequestBodyStayTo();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setPromoCodesPostRequestBodyStayToMember1(new PromoCodesPostRequestBodyStayToMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getPromoCodesPostRequestBodyStayToMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getPromoCodesPostRequestBodyStayToMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the promoCodesPostRequestBody_stayToMember1 property value. Composed type representation for type {@link PromoCodesPostRequestBodyStayToMember1}
         * @return a {@link PromoCodesPostRequestBodyStayToMember1}
         */
        @jakarta.annotation.Nullable
        public PromoCodesPostRequestBodyStayToMember1 getPromoCodesPostRequestBodyStayToMember1() {
            return this.promoCodesPostRequestBodyStayToMember1;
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
                writer.writeObjectValue(null, this.getPromoCodesPostRequestBodyStayToMember1());
            }
        }
        /**
         * Sets the promoCodesPostRequestBody_stayToMember1 property value. Composed type representation for type {@link PromoCodesPostRequestBodyStayToMember1}
         * @param value Value to set for the promoCodesPostRequestBody_stayToMember1 property.
         */
        public void setPromoCodesPostRequestBodyStayToMember1(@jakarta.annotation.Nullable final PromoCodesPostRequestBodyStayToMember1 value) {
            this.promoCodesPostRequestBodyStayToMember1 = value;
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
     * Composed type wrapper for classes {@link PromoCodesPostRequestBodyValidFromMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class PromoCodesPostRequestBodyValidFrom implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link PromoCodesPostRequestBodyValidFromMember1}
         */
        private PromoCodesPostRequestBodyValidFromMember1 promoCodesPostRequestBodyValidFromMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link PromoCodesPostRequestBodyValidFrom}
         */
        @jakarta.annotation.Nonnull
        public static PromoCodesPostRequestBodyValidFrom createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final PromoCodesPostRequestBodyValidFrom result = new PromoCodesPostRequestBodyValidFrom();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setPromoCodesPostRequestBodyValidFromMember1(new PromoCodesPostRequestBodyValidFromMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getPromoCodesPostRequestBodyValidFromMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getPromoCodesPostRequestBodyValidFromMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the promoCodesPostRequestBody_validFromMember1 property value. Composed type representation for type {@link PromoCodesPostRequestBodyValidFromMember1}
         * @return a {@link PromoCodesPostRequestBodyValidFromMember1}
         */
        @jakarta.annotation.Nullable
        public PromoCodesPostRequestBodyValidFromMember1 getPromoCodesPostRequestBodyValidFromMember1() {
            return this.promoCodesPostRequestBodyValidFromMember1;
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
                writer.writeObjectValue(null, this.getPromoCodesPostRequestBodyValidFromMember1());
            }
        }
        /**
         * Sets the promoCodesPostRequestBody_validFromMember1 property value. Composed type representation for type {@link PromoCodesPostRequestBodyValidFromMember1}
         * @param value Value to set for the promoCodesPostRequestBody_validFromMember1 property.
         */
        public void setPromoCodesPostRequestBodyValidFromMember1(@jakarta.annotation.Nullable final PromoCodesPostRequestBodyValidFromMember1 value) {
            this.promoCodesPostRequestBodyValidFromMember1 = value;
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
     * Composed type wrapper for classes {@link PromoCodesPostRequestBodyValidToMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class PromoCodesPostRequestBodyValidTo implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link PromoCodesPostRequestBodyValidToMember1}
         */
        private PromoCodesPostRequestBodyValidToMember1 promoCodesPostRequestBodyValidToMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link PromoCodesPostRequestBodyValidTo}
         */
        @jakarta.annotation.Nonnull
        public static PromoCodesPostRequestBodyValidTo createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final PromoCodesPostRequestBodyValidTo result = new PromoCodesPostRequestBodyValidTo();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setPromoCodesPostRequestBodyValidToMember1(new PromoCodesPostRequestBodyValidToMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getPromoCodesPostRequestBodyValidToMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getPromoCodesPostRequestBodyValidToMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the promoCodesPostRequestBody_validToMember1 property value. Composed type representation for type {@link PromoCodesPostRequestBodyValidToMember1}
         * @return a {@link PromoCodesPostRequestBodyValidToMember1}
         */
        @jakarta.annotation.Nullable
        public PromoCodesPostRequestBodyValidToMember1 getPromoCodesPostRequestBodyValidToMember1() {
            return this.promoCodesPostRequestBodyValidToMember1;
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
                writer.writeObjectValue(null, this.getPromoCodesPostRequestBodyValidToMember1());
            }
        }
        /**
         * Sets the promoCodesPostRequestBody_validToMember1 property value. Composed type representation for type {@link PromoCodesPostRequestBodyValidToMember1}
         * @param value Value to set for the promoCodesPostRequestBody_validToMember1 property.
         */
        public void setPromoCodesPostRequestBodyValidToMember1(@jakarta.annotation.Nullable final PromoCodesPostRequestBodyValidToMember1 value) {
            this.promoCodesPostRequestBodyValidToMember1 = value;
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
