package eu.tillor.sdk.generated.orgs.item.booking.promocodes.item;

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
public class PromoCodesPutRequestBody implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The amount property
     */
    private PromoCodesPutRequestBodyAmount amount;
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
    private PromoCodesPutRequestBodyDescription description;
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
    private PromoCodesPutRequestBodyMaxNights maxNights;
    /**
     * The maxUses property
     */
    private PromoCodesPutRequestBodyMaxUses maxUses;
    /**
     * The maxUsesPerCustomer property
     */
    private PromoCodesPutRequestBodyMaxUsesPerCustomer maxUsesPerCustomer;
    /**
     * The minNights property
     */
    private Integer minNights;
    /**
     * The percentage property
     */
    private PromoCodesPutRequestBodyPercentage percentage;
    /**
     * The stayFrom property
     */
    private PromoCodesPutRequestBodyStayFrom stayFrom;
    /**
     * The stayTo property
     */
    private PromoCodesPutRequestBodyStayTo stayTo;
    /**
     * The terrainTypeIds property
     */
    private java.util.List<String> terrainTypeIds;
    /**
     * The validFrom property
     */
    private PromoCodesPutRequestBodyValidFrom validFrom;
    /**
     * The validTo property
     */
    private PromoCodesPutRequestBodyValidTo validTo;
    /**
     * Instantiates a new {@link PromoCodesPutRequestBody} and sets the default values.
     */
    public PromoCodesPutRequestBody() {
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
     * @return a {@link PromoCodesPutRequestBody}
     */
    @jakarta.annotation.Nonnull
    public static PromoCodesPutRequestBody createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new PromoCodesPutRequestBody();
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
     * @return a {@link PromoCodesPutRequestBodyAmount}
     */
    @jakarta.annotation.Nullable
    public PromoCodesPutRequestBodyAmount getAmount() {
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
     * @return a {@link PromoCodesPutRequestBodyDescription}
     */
    @jakarta.annotation.Nullable
    public PromoCodesPutRequestBodyDescription getDescription() {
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
        deserializerMap.put("amount", (n) -> { this.setAmount(n.getObjectValue(PromoCodesPutRequestBodyAmount::createFromDiscriminatorValue)); });
        deserializerMap.put("appliesToExtras", (n) -> { this.setAppliesToExtras(n.getBooleanValue()); });
        deserializerMap.put("appliesToTouristTax", (n) -> { this.setAppliesToTouristTax(n.getBooleanValue()); });
        deserializerMap.put("checkInWeekdays", (n) -> { this.setCheckInWeekdays(n.getCollectionOfPrimitiveValues(Integer.class)); });
        deserializerMap.put("code", (n) -> { this.setCode(n.getStringValue()); });
        deserializerMap.put("description", (n) -> { this.setDescription(n.getObjectValue(PromoCodesPutRequestBodyDescription::createFromDiscriminatorValue)); });
        deserializerMap.put("enabled", (n) -> { this.setEnabled(n.getBooleanValue()); });
        deserializerMap.put("firstBookingOnly", (n) -> { this.setFirstBookingOnly(n.getBooleanValue()); });
        deserializerMap.put("maxNights", (n) -> { this.setMaxNights(n.getObjectValue(PromoCodesPutRequestBodyMaxNights::createFromDiscriminatorValue)); });
        deserializerMap.put("maxUses", (n) -> { this.setMaxUses(n.getObjectValue(PromoCodesPutRequestBodyMaxUses::createFromDiscriminatorValue)); });
        deserializerMap.put("maxUsesPerCustomer", (n) -> { this.setMaxUsesPerCustomer(n.getObjectValue(PromoCodesPutRequestBodyMaxUsesPerCustomer::createFromDiscriminatorValue)); });
        deserializerMap.put("minNights", (n) -> { this.setMinNights(n.getIntegerValue()); });
        deserializerMap.put("percentage", (n) -> { this.setPercentage(n.getObjectValue(PromoCodesPutRequestBodyPercentage::createFromDiscriminatorValue)); });
        deserializerMap.put("stayFrom", (n) -> { this.setStayFrom(n.getObjectValue(PromoCodesPutRequestBodyStayFrom::createFromDiscriminatorValue)); });
        deserializerMap.put("stayTo", (n) -> { this.setStayTo(n.getObjectValue(PromoCodesPutRequestBodyStayTo::createFromDiscriminatorValue)); });
        deserializerMap.put("terrainTypeIds", (n) -> { this.setTerrainTypeIds(n.getCollectionOfPrimitiveValues(String.class)); });
        deserializerMap.put("validFrom", (n) -> { this.setValidFrom(n.getObjectValue(PromoCodesPutRequestBodyValidFrom::createFromDiscriminatorValue)); });
        deserializerMap.put("validTo", (n) -> { this.setValidTo(n.getObjectValue(PromoCodesPutRequestBodyValidTo::createFromDiscriminatorValue)); });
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
     * @return a {@link PromoCodesPutRequestBodyMaxNights}
     */
    @jakarta.annotation.Nullable
    public PromoCodesPutRequestBodyMaxNights getMaxNights() {
        return this.maxNights;
    }
    /**
     * Gets the maxUses property value. The maxUses property
     * @return a {@link PromoCodesPutRequestBodyMaxUses}
     */
    @jakarta.annotation.Nullable
    public PromoCodesPutRequestBodyMaxUses getMaxUses() {
        return this.maxUses;
    }
    /**
     * Gets the maxUsesPerCustomer property value. The maxUsesPerCustomer property
     * @return a {@link PromoCodesPutRequestBodyMaxUsesPerCustomer}
     */
    @jakarta.annotation.Nullable
    public PromoCodesPutRequestBodyMaxUsesPerCustomer getMaxUsesPerCustomer() {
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
     * @return a {@link PromoCodesPutRequestBodyPercentage}
     */
    @jakarta.annotation.Nullable
    public PromoCodesPutRequestBodyPercentage getPercentage() {
        return this.percentage;
    }
    /**
     * Gets the stayFrom property value. The stayFrom property
     * @return a {@link PromoCodesPutRequestBodyStayFrom}
     */
    @jakarta.annotation.Nullable
    public PromoCodesPutRequestBodyStayFrom getStayFrom() {
        return this.stayFrom;
    }
    /**
     * Gets the stayTo property value. The stayTo property
     * @return a {@link PromoCodesPutRequestBodyStayTo}
     */
    @jakarta.annotation.Nullable
    public PromoCodesPutRequestBodyStayTo getStayTo() {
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
     * @return a {@link PromoCodesPutRequestBodyValidFrom}
     */
    @jakarta.annotation.Nullable
    public PromoCodesPutRequestBodyValidFrom getValidFrom() {
        return this.validFrom;
    }
    /**
     * Gets the validTo property value. The validTo property
     * @return a {@link PromoCodesPutRequestBodyValidTo}
     */
    @jakarta.annotation.Nullable
    public PromoCodesPutRequestBodyValidTo getValidTo() {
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
    public void setAmount(@jakarta.annotation.Nullable final PromoCodesPutRequestBodyAmount value) {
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
    public void setDescription(@jakarta.annotation.Nullable final PromoCodesPutRequestBodyDescription value) {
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
    public void setMaxNights(@jakarta.annotation.Nullable final PromoCodesPutRequestBodyMaxNights value) {
        this.maxNights = value;
    }
    /**
     * Sets the maxUses property value. The maxUses property
     * @param value Value to set for the maxUses property.
     */
    public void setMaxUses(@jakarta.annotation.Nullable final PromoCodesPutRequestBodyMaxUses value) {
        this.maxUses = value;
    }
    /**
     * Sets the maxUsesPerCustomer property value. The maxUsesPerCustomer property
     * @param value Value to set for the maxUsesPerCustomer property.
     */
    public void setMaxUsesPerCustomer(@jakarta.annotation.Nullable final PromoCodesPutRequestBodyMaxUsesPerCustomer value) {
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
    public void setPercentage(@jakarta.annotation.Nullable final PromoCodesPutRequestBodyPercentage value) {
        this.percentage = value;
    }
    /**
     * Sets the stayFrom property value. The stayFrom property
     * @param value Value to set for the stayFrom property.
     */
    public void setStayFrom(@jakarta.annotation.Nullable final PromoCodesPutRequestBodyStayFrom value) {
        this.stayFrom = value;
    }
    /**
     * Sets the stayTo property value. The stayTo property
     * @param value Value to set for the stayTo property.
     */
    public void setStayTo(@jakarta.annotation.Nullable final PromoCodesPutRequestBodyStayTo value) {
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
    public void setValidFrom(@jakarta.annotation.Nullable final PromoCodesPutRequestBodyValidFrom value) {
        this.validFrom = value;
    }
    /**
     * Sets the validTo property value. The validTo property
     * @param value Value to set for the validTo property.
     */
    public void setValidTo(@jakarta.annotation.Nullable final PromoCodesPutRequestBodyValidTo value) {
        this.validTo = value;
    }
    /**
     * Composed type wrapper for classes {@link Double}, {@link PromoCodesPutRequestBodyAmountMember1}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class PromoCodesPutRequestBodyAmount implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link Double}
         */
        private Double doubleEscaped;
        /**
         * Composed type representation for type {@link PromoCodesPutRequestBodyAmountMember1}
         */
        private PromoCodesPutRequestBodyAmountMember1 promoCodesPutRequestBodyAmountMember1;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link PromoCodesPutRequestBodyAmount}
         */
        @jakarta.annotation.Nonnull
        public static PromoCodesPutRequestBodyAmount createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final PromoCodesPutRequestBodyAmount result = new PromoCodesPutRequestBodyAmount();
            if (parseNode.getDoubleValue() != null) {
                result.setDouble(parseNode.getDoubleValue());
            } else {
                result.setPromoCodesPutRequestBodyAmountMember1(new PromoCodesPutRequestBodyAmountMember1());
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
            if (this.getPromoCodesPutRequestBodyAmountMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getPromoCodesPutRequestBodyAmountMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the PromoCodesPutRequestBody_amountMember1 property value. Composed type representation for type {@link PromoCodesPutRequestBodyAmountMember1}
         * @return a {@link PromoCodesPutRequestBodyAmountMember1}
         */
        @jakarta.annotation.Nullable
        public PromoCodesPutRequestBodyAmountMember1 getPromoCodesPutRequestBodyAmountMember1() {
            return this.promoCodesPutRequestBodyAmountMember1;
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
                writer.writeObjectValue(null, this.getPromoCodesPutRequestBodyAmountMember1());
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
         * Sets the PromoCodesPutRequestBody_amountMember1 property value. Composed type representation for type {@link PromoCodesPutRequestBodyAmountMember1}
         * @param value Value to set for the PromoCodesPutRequestBody_amountMember1 property.
         */
        public void setPromoCodesPutRequestBodyAmountMember1(@jakarta.annotation.Nullable final PromoCodesPutRequestBodyAmountMember1 value) {
            this.promoCodesPutRequestBodyAmountMember1 = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link PromoCodesPutRequestBodyDescriptionMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class PromoCodesPutRequestBodyDescription implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link PromoCodesPutRequestBodyDescriptionMember1}
         */
        private PromoCodesPutRequestBodyDescriptionMember1 promoCodesPutRequestBodyDescriptionMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link PromoCodesPutRequestBodyDescription}
         */
        @jakarta.annotation.Nonnull
        public static PromoCodesPutRequestBodyDescription createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final PromoCodesPutRequestBodyDescription result = new PromoCodesPutRequestBodyDescription();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setPromoCodesPutRequestBodyDescriptionMember1(new PromoCodesPutRequestBodyDescriptionMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getPromoCodesPutRequestBodyDescriptionMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getPromoCodesPutRequestBodyDescriptionMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the PromoCodesPutRequestBody_descriptionMember1 property value. Composed type representation for type {@link PromoCodesPutRequestBodyDescriptionMember1}
         * @return a {@link PromoCodesPutRequestBodyDescriptionMember1}
         */
        @jakarta.annotation.Nullable
        public PromoCodesPutRequestBodyDescriptionMember1 getPromoCodesPutRequestBodyDescriptionMember1() {
            return this.promoCodesPutRequestBodyDescriptionMember1;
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
                writer.writeObjectValue(null, this.getPromoCodesPutRequestBodyDescriptionMember1());
            }
        }
        /**
         * Sets the PromoCodesPutRequestBody_descriptionMember1 property value. Composed type representation for type {@link PromoCodesPutRequestBodyDescriptionMember1}
         * @param value Value to set for the PromoCodesPutRequestBody_descriptionMember1 property.
         */
        public void setPromoCodesPutRequestBodyDescriptionMember1(@jakarta.annotation.Nullable final PromoCodesPutRequestBodyDescriptionMember1 value) {
            this.promoCodesPutRequestBodyDescriptionMember1 = value;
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
     * Composed type wrapper for classes {@link Integer}, {@link PromoCodesPutRequestBodyMaxNightsMember1}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class PromoCodesPutRequestBodyMaxNights implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link Integer}
         */
        private Integer integer;
        /**
         * Composed type representation for type {@link PromoCodesPutRequestBodyMaxNightsMember1}
         */
        private PromoCodesPutRequestBodyMaxNightsMember1 promoCodesPutRequestBodyMaxNightsMember1;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link PromoCodesPutRequestBodyMaxNights}
         */
        @jakarta.annotation.Nonnull
        public static PromoCodesPutRequestBodyMaxNights createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final PromoCodesPutRequestBodyMaxNights result = new PromoCodesPutRequestBodyMaxNights();
            if (parseNode.getIntegerValue() != null) {
                result.setInteger(parseNode.getIntegerValue());
            } else {
                result.setPromoCodesPutRequestBodyMaxNightsMember1(new PromoCodesPutRequestBodyMaxNightsMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getPromoCodesPutRequestBodyMaxNightsMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getPromoCodesPutRequestBodyMaxNightsMember1());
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
         * Gets the PromoCodesPutRequestBody_maxNightsMember1 property value. Composed type representation for type {@link PromoCodesPutRequestBodyMaxNightsMember1}
         * @return a {@link PromoCodesPutRequestBodyMaxNightsMember1}
         */
        @jakarta.annotation.Nullable
        public PromoCodesPutRequestBodyMaxNightsMember1 getPromoCodesPutRequestBodyMaxNightsMember1() {
            return this.promoCodesPutRequestBodyMaxNightsMember1;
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
                writer.writeObjectValue(null, this.getPromoCodesPutRequestBodyMaxNightsMember1());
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
         * Sets the PromoCodesPutRequestBody_maxNightsMember1 property value. Composed type representation for type {@link PromoCodesPutRequestBodyMaxNightsMember1}
         * @param value Value to set for the PromoCodesPutRequestBody_maxNightsMember1 property.
         */
        public void setPromoCodesPutRequestBodyMaxNightsMember1(@jakarta.annotation.Nullable final PromoCodesPutRequestBodyMaxNightsMember1 value) {
            this.promoCodesPutRequestBodyMaxNightsMember1 = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link Integer}, {@link PromoCodesPutRequestBodyMaxUsesMember1}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class PromoCodesPutRequestBodyMaxUses implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link Integer}
         */
        private Integer integer;
        /**
         * Composed type representation for type {@link PromoCodesPutRequestBodyMaxUsesMember1}
         */
        private PromoCodesPutRequestBodyMaxUsesMember1 promoCodesPutRequestBodyMaxUsesMember1;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link PromoCodesPutRequestBodyMaxUses}
         */
        @jakarta.annotation.Nonnull
        public static PromoCodesPutRequestBodyMaxUses createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final PromoCodesPutRequestBodyMaxUses result = new PromoCodesPutRequestBodyMaxUses();
            if (parseNode.getIntegerValue() != null) {
                result.setInteger(parseNode.getIntegerValue());
            } else {
                result.setPromoCodesPutRequestBodyMaxUsesMember1(new PromoCodesPutRequestBodyMaxUsesMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getPromoCodesPutRequestBodyMaxUsesMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getPromoCodesPutRequestBodyMaxUsesMember1());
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
         * Gets the PromoCodesPutRequestBody_maxUsesMember1 property value. Composed type representation for type {@link PromoCodesPutRequestBodyMaxUsesMember1}
         * @return a {@link PromoCodesPutRequestBodyMaxUsesMember1}
         */
        @jakarta.annotation.Nullable
        public PromoCodesPutRequestBodyMaxUsesMember1 getPromoCodesPutRequestBodyMaxUsesMember1() {
            return this.promoCodesPutRequestBodyMaxUsesMember1;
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
                writer.writeObjectValue(null, this.getPromoCodesPutRequestBodyMaxUsesMember1());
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
         * Sets the PromoCodesPutRequestBody_maxUsesMember1 property value. Composed type representation for type {@link PromoCodesPutRequestBodyMaxUsesMember1}
         * @param value Value to set for the PromoCodesPutRequestBody_maxUsesMember1 property.
         */
        public void setPromoCodesPutRequestBodyMaxUsesMember1(@jakarta.annotation.Nullable final PromoCodesPutRequestBodyMaxUsesMember1 value) {
            this.promoCodesPutRequestBodyMaxUsesMember1 = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link Integer}, {@link PromoCodesPutRequestBodyMaxUsesPerCustomerMember1}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class PromoCodesPutRequestBodyMaxUsesPerCustomer implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link Integer}
         */
        private Integer integer;
        /**
         * Composed type representation for type {@link PromoCodesPutRequestBodyMaxUsesPerCustomerMember1}
         */
        private PromoCodesPutRequestBodyMaxUsesPerCustomerMember1 promoCodesPutRequestBodyMaxUsesPerCustomerMember1;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link PromoCodesPutRequestBodyMaxUsesPerCustomer}
         */
        @jakarta.annotation.Nonnull
        public static PromoCodesPutRequestBodyMaxUsesPerCustomer createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final PromoCodesPutRequestBodyMaxUsesPerCustomer result = new PromoCodesPutRequestBodyMaxUsesPerCustomer();
            if (parseNode.getIntegerValue() != null) {
                result.setInteger(parseNode.getIntegerValue());
            } else {
                result.setPromoCodesPutRequestBodyMaxUsesPerCustomerMember1(new PromoCodesPutRequestBodyMaxUsesPerCustomerMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getPromoCodesPutRequestBodyMaxUsesPerCustomerMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getPromoCodesPutRequestBodyMaxUsesPerCustomerMember1());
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
         * Gets the PromoCodesPutRequestBody_maxUsesPerCustomerMember1 property value. Composed type representation for type {@link PromoCodesPutRequestBodyMaxUsesPerCustomerMember1}
         * @return a {@link PromoCodesPutRequestBodyMaxUsesPerCustomerMember1}
         */
        @jakarta.annotation.Nullable
        public PromoCodesPutRequestBodyMaxUsesPerCustomerMember1 getPromoCodesPutRequestBodyMaxUsesPerCustomerMember1() {
            return this.promoCodesPutRequestBodyMaxUsesPerCustomerMember1;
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
                writer.writeObjectValue(null, this.getPromoCodesPutRequestBodyMaxUsesPerCustomerMember1());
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
         * Sets the PromoCodesPutRequestBody_maxUsesPerCustomerMember1 property value. Composed type representation for type {@link PromoCodesPutRequestBodyMaxUsesPerCustomerMember1}
         * @param value Value to set for the PromoCodesPutRequestBody_maxUsesPerCustomerMember1 property.
         */
        public void setPromoCodesPutRequestBodyMaxUsesPerCustomerMember1(@jakarta.annotation.Nullable final PromoCodesPutRequestBodyMaxUsesPerCustomerMember1 value) {
            this.promoCodesPutRequestBodyMaxUsesPerCustomerMember1 = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link Double}, {@link PromoCodesPutRequestBodyPercentageMember1}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class PromoCodesPutRequestBodyPercentage implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link Double}
         */
        private Double doubleEscaped;
        /**
         * Composed type representation for type {@link PromoCodesPutRequestBodyPercentageMember1}
         */
        private PromoCodesPutRequestBodyPercentageMember1 promoCodesPutRequestBodyPercentageMember1;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link PromoCodesPutRequestBodyPercentage}
         */
        @jakarta.annotation.Nonnull
        public static PromoCodesPutRequestBodyPercentage createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final PromoCodesPutRequestBodyPercentage result = new PromoCodesPutRequestBodyPercentage();
            if (parseNode.getDoubleValue() != null) {
                result.setDouble(parseNode.getDoubleValue());
            } else {
                result.setPromoCodesPutRequestBodyPercentageMember1(new PromoCodesPutRequestBodyPercentageMember1());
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
            if (this.getPromoCodesPutRequestBodyPercentageMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getPromoCodesPutRequestBodyPercentageMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the PromoCodesPutRequestBody_percentageMember1 property value. Composed type representation for type {@link PromoCodesPutRequestBodyPercentageMember1}
         * @return a {@link PromoCodesPutRequestBodyPercentageMember1}
         */
        @jakarta.annotation.Nullable
        public PromoCodesPutRequestBodyPercentageMember1 getPromoCodesPutRequestBodyPercentageMember1() {
            return this.promoCodesPutRequestBodyPercentageMember1;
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
                writer.writeObjectValue(null, this.getPromoCodesPutRequestBodyPercentageMember1());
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
         * Sets the PromoCodesPutRequestBody_percentageMember1 property value. Composed type representation for type {@link PromoCodesPutRequestBodyPercentageMember1}
         * @param value Value to set for the PromoCodesPutRequestBody_percentageMember1 property.
         */
        public void setPromoCodesPutRequestBodyPercentageMember1(@jakarta.annotation.Nullable final PromoCodesPutRequestBodyPercentageMember1 value) {
            this.promoCodesPutRequestBodyPercentageMember1 = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link PromoCodesPutRequestBodyStayFromMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class PromoCodesPutRequestBodyStayFrom implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link PromoCodesPutRequestBodyStayFromMember1}
         */
        private PromoCodesPutRequestBodyStayFromMember1 promoCodesPutRequestBodyStayFromMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link PromoCodesPutRequestBodyStayFrom}
         */
        @jakarta.annotation.Nonnull
        public static PromoCodesPutRequestBodyStayFrom createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final PromoCodesPutRequestBodyStayFrom result = new PromoCodesPutRequestBodyStayFrom();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setPromoCodesPutRequestBodyStayFromMember1(new PromoCodesPutRequestBodyStayFromMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getPromoCodesPutRequestBodyStayFromMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getPromoCodesPutRequestBodyStayFromMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the PromoCodesPutRequestBody_stayFromMember1 property value. Composed type representation for type {@link PromoCodesPutRequestBodyStayFromMember1}
         * @return a {@link PromoCodesPutRequestBodyStayFromMember1}
         */
        @jakarta.annotation.Nullable
        public PromoCodesPutRequestBodyStayFromMember1 getPromoCodesPutRequestBodyStayFromMember1() {
            return this.promoCodesPutRequestBodyStayFromMember1;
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
                writer.writeObjectValue(null, this.getPromoCodesPutRequestBodyStayFromMember1());
            }
        }
        /**
         * Sets the PromoCodesPutRequestBody_stayFromMember1 property value. Composed type representation for type {@link PromoCodesPutRequestBodyStayFromMember1}
         * @param value Value to set for the PromoCodesPutRequestBody_stayFromMember1 property.
         */
        public void setPromoCodesPutRequestBodyStayFromMember1(@jakarta.annotation.Nullable final PromoCodesPutRequestBodyStayFromMember1 value) {
            this.promoCodesPutRequestBodyStayFromMember1 = value;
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
     * Composed type wrapper for classes {@link PromoCodesPutRequestBodyStayToMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class PromoCodesPutRequestBodyStayTo implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link PromoCodesPutRequestBodyStayToMember1}
         */
        private PromoCodesPutRequestBodyStayToMember1 promoCodesPutRequestBodyStayToMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link PromoCodesPutRequestBodyStayTo}
         */
        @jakarta.annotation.Nonnull
        public static PromoCodesPutRequestBodyStayTo createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final PromoCodesPutRequestBodyStayTo result = new PromoCodesPutRequestBodyStayTo();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setPromoCodesPutRequestBodyStayToMember1(new PromoCodesPutRequestBodyStayToMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getPromoCodesPutRequestBodyStayToMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getPromoCodesPutRequestBodyStayToMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the PromoCodesPutRequestBody_stayToMember1 property value. Composed type representation for type {@link PromoCodesPutRequestBodyStayToMember1}
         * @return a {@link PromoCodesPutRequestBodyStayToMember1}
         */
        @jakarta.annotation.Nullable
        public PromoCodesPutRequestBodyStayToMember1 getPromoCodesPutRequestBodyStayToMember1() {
            return this.promoCodesPutRequestBodyStayToMember1;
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
                writer.writeObjectValue(null, this.getPromoCodesPutRequestBodyStayToMember1());
            }
        }
        /**
         * Sets the PromoCodesPutRequestBody_stayToMember1 property value. Composed type representation for type {@link PromoCodesPutRequestBodyStayToMember1}
         * @param value Value to set for the PromoCodesPutRequestBody_stayToMember1 property.
         */
        public void setPromoCodesPutRequestBodyStayToMember1(@jakarta.annotation.Nullable final PromoCodesPutRequestBodyStayToMember1 value) {
            this.promoCodesPutRequestBodyStayToMember1 = value;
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
     * Composed type wrapper for classes {@link PromoCodesPutRequestBodyValidFromMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class PromoCodesPutRequestBodyValidFrom implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link PromoCodesPutRequestBodyValidFromMember1}
         */
        private PromoCodesPutRequestBodyValidFromMember1 promoCodesPutRequestBodyValidFromMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link PromoCodesPutRequestBodyValidFrom}
         */
        @jakarta.annotation.Nonnull
        public static PromoCodesPutRequestBodyValidFrom createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final PromoCodesPutRequestBodyValidFrom result = new PromoCodesPutRequestBodyValidFrom();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setPromoCodesPutRequestBodyValidFromMember1(new PromoCodesPutRequestBodyValidFromMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getPromoCodesPutRequestBodyValidFromMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getPromoCodesPutRequestBodyValidFromMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the PromoCodesPutRequestBody_validFromMember1 property value. Composed type representation for type {@link PromoCodesPutRequestBodyValidFromMember1}
         * @return a {@link PromoCodesPutRequestBodyValidFromMember1}
         */
        @jakarta.annotation.Nullable
        public PromoCodesPutRequestBodyValidFromMember1 getPromoCodesPutRequestBodyValidFromMember1() {
            return this.promoCodesPutRequestBodyValidFromMember1;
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
                writer.writeObjectValue(null, this.getPromoCodesPutRequestBodyValidFromMember1());
            }
        }
        /**
         * Sets the PromoCodesPutRequestBody_validFromMember1 property value. Composed type representation for type {@link PromoCodesPutRequestBodyValidFromMember1}
         * @param value Value to set for the PromoCodesPutRequestBody_validFromMember1 property.
         */
        public void setPromoCodesPutRequestBodyValidFromMember1(@jakarta.annotation.Nullable final PromoCodesPutRequestBodyValidFromMember1 value) {
            this.promoCodesPutRequestBodyValidFromMember1 = value;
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
     * Composed type wrapper for classes {@link PromoCodesPutRequestBodyValidToMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class PromoCodesPutRequestBodyValidTo implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link PromoCodesPutRequestBodyValidToMember1}
         */
        private PromoCodesPutRequestBodyValidToMember1 promoCodesPutRequestBodyValidToMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link PromoCodesPutRequestBodyValidTo}
         */
        @jakarta.annotation.Nonnull
        public static PromoCodesPutRequestBodyValidTo createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final PromoCodesPutRequestBodyValidTo result = new PromoCodesPutRequestBodyValidTo();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setPromoCodesPutRequestBodyValidToMember1(new PromoCodesPutRequestBodyValidToMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getPromoCodesPutRequestBodyValidToMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getPromoCodesPutRequestBodyValidToMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the PromoCodesPutRequestBody_validToMember1 property value. Composed type representation for type {@link PromoCodesPutRequestBodyValidToMember1}
         * @return a {@link PromoCodesPutRequestBodyValidToMember1}
         */
        @jakarta.annotation.Nullable
        public PromoCodesPutRequestBodyValidToMember1 getPromoCodesPutRequestBodyValidToMember1() {
            return this.promoCodesPutRequestBodyValidToMember1;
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
                writer.writeObjectValue(null, this.getPromoCodesPutRequestBodyValidToMember1());
            }
        }
        /**
         * Sets the PromoCodesPutRequestBody_validToMember1 property value. Composed type representation for type {@link PromoCodesPutRequestBodyValidToMember1}
         * @param value Value to set for the PromoCodesPutRequestBody_validToMember1 property.
         */
        public void setPromoCodesPutRequestBodyValidToMember1(@jakarta.annotation.Nullable final PromoCodesPutRequestBodyValidToMember1 value) {
            this.promoCodesPutRequestBodyValidToMember1 = value;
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
