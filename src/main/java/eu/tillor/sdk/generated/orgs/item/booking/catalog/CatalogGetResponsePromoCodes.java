package eu.tillor.sdk.generated.orgs.item.booking.catalog;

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
public class CatalogGetResponsePromoCodes implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The amount property
     */
    private CatalogGetResponsePromoCodesAmount amount;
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
    private CatalogGetResponsePromoCodesDescription description;
    /**
     * The enabled property
     */
    private Boolean enabled;
    /**
     * The firstBookingOnly property
     */
    private Boolean firstBookingOnly;
    /**
     * The id property
     */
    private String id;
    /**
     * The maxNights property
     */
    private CatalogGetResponsePromoCodesMaxNights maxNights;
    /**
     * The maxUses property
     */
    private CatalogGetResponsePromoCodesMaxUses maxUses;
    /**
     * The maxUsesPerCustomer property
     */
    private CatalogGetResponsePromoCodesMaxUsesPerCustomer maxUsesPerCustomer;
    /**
     * The minNights property
     */
    private Integer minNights;
    /**
     * The percentage property
     */
    private CatalogGetResponsePromoCodesPercentage percentage;
    /**
     * The stayFrom property
     */
    private CatalogGetResponsePromoCodesStayFrom stayFrom;
    /**
     * The stayTo property
     */
    private CatalogGetResponsePromoCodesStayTo stayTo;
    /**
     * The terrainTypeIds property
     */
    private java.util.List<String> terrainTypeIds;
    /**
     * The uses property
     */
    private Integer uses;
    /**
     * The validFrom property
     */
    private CatalogGetResponsePromoCodesValidFrom validFrom;
    /**
     * The validTo property
     */
    private CatalogGetResponsePromoCodesValidTo validTo;
    /**
     * Instantiates a new {@link CatalogGetResponsePromoCodes} and sets the default values.
     */
    public CatalogGetResponsePromoCodes() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CatalogGetResponsePromoCodes}
     */
    @jakarta.annotation.Nonnull
    public static CatalogGetResponsePromoCodes createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CatalogGetResponsePromoCodes();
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
     * @return a {@link CatalogGetResponsePromoCodesAmount}
     */
    @jakarta.annotation.Nullable
    public CatalogGetResponsePromoCodesAmount getAmount() {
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
     * @return a {@link CatalogGetResponsePromoCodesDescription}
     */
    @jakarta.annotation.Nullable
    public CatalogGetResponsePromoCodesDescription getDescription() {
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(20);
        deserializerMap.put("amount", (n) -> { this.setAmount(n.getObjectValue(CatalogGetResponsePromoCodesAmount::createFromDiscriminatorValue)); });
        deserializerMap.put("appliesToExtras", (n) -> { this.setAppliesToExtras(n.getBooleanValue()); });
        deserializerMap.put("appliesToTouristTax", (n) -> { this.setAppliesToTouristTax(n.getBooleanValue()); });
        deserializerMap.put("checkInWeekdays", (n) -> { this.setCheckInWeekdays(n.getCollectionOfPrimitiveValues(Integer.class)); });
        deserializerMap.put("code", (n) -> { this.setCode(n.getStringValue()); });
        deserializerMap.put("description", (n) -> { this.setDescription(n.getObjectValue(CatalogGetResponsePromoCodesDescription::createFromDiscriminatorValue)); });
        deserializerMap.put("enabled", (n) -> { this.setEnabled(n.getBooleanValue()); });
        deserializerMap.put("firstBookingOnly", (n) -> { this.setFirstBookingOnly(n.getBooleanValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("maxNights", (n) -> { this.setMaxNights(n.getObjectValue(CatalogGetResponsePromoCodesMaxNights::createFromDiscriminatorValue)); });
        deserializerMap.put("maxUses", (n) -> { this.setMaxUses(n.getObjectValue(CatalogGetResponsePromoCodesMaxUses::createFromDiscriminatorValue)); });
        deserializerMap.put("maxUsesPerCustomer", (n) -> { this.setMaxUsesPerCustomer(n.getObjectValue(CatalogGetResponsePromoCodesMaxUsesPerCustomer::createFromDiscriminatorValue)); });
        deserializerMap.put("minNights", (n) -> { this.setMinNights(n.getIntegerValue()); });
        deserializerMap.put("percentage", (n) -> { this.setPercentage(n.getObjectValue(CatalogGetResponsePromoCodesPercentage::createFromDiscriminatorValue)); });
        deserializerMap.put("stayFrom", (n) -> { this.setStayFrom(n.getObjectValue(CatalogGetResponsePromoCodesStayFrom::createFromDiscriminatorValue)); });
        deserializerMap.put("stayTo", (n) -> { this.setStayTo(n.getObjectValue(CatalogGetResponsePromoCodesStayTo::createFromDiscriminatorValue)); });
        deserializerMap.put("terrainTypeIds", (n) -> { this.setTerrainTypeIds(n.getCollectionOfPrimitiveValues(String.class)); });
        deserializerMap.put("uses", (n) -> { this.setUses(n.getIntegerValue()); });
        deserializerMap.put("validFrom", (n) -> { this.setValidFrom(n.getObjectValue(CatalogGetResponsePromoCodesValidFrom::createFromDiscriminatorValue)); });
        deserializerMap.put("validTo", (n) -> { this.setValidTo(n.getObjectValue(CatalogGetResponsePromoCodesValidTo::createFromDiscriminatorValue)); });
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
     * Gets the id property value. The id property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getId() {
        return this.id;
    }
    /**
     * Gets the maxNights property value. The maxNights property
     * @return a {@link CatalogGetResponsePromoCodesMaxNights}
     */
    @jakarta.annotation.Nullable
    public CatalogGetResponsePromoCodesMaxNights getMaxNights() {
        return this.maxNights;
    }
    /**
     * Gets the maxUses property value. The maxUses property
     * @return a {@link CatalogGetResponsePromoCodesMaxUses}
     */
    @jakarta.annotation.Nullable
    public CatalogGetResponsePromoCodesMaxUses getMaxUses() {
        return this.maxUses;
    }
    /**
     * Gets the maxUsesPerCustomer property value. The maxUsesPerCustomer property
     * @return a {@link CatalogGetResponsePromoCodesMaxUsesPerCustomer}
     */
    @jakarta.annotation.Nullable
    public CatalogGetResponsePromoCodesMaxUsesPerCustomer getMaxUsesPerCustomer() {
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
     * @return a {@link CatalogGetResponsePromoCodesPercentage}
     */
    @jakarta.annotation.Nullable
    public CatalogGetResponsePromoCodesPercentage getPercentage() {
        return this.percentage;
    }
    /**
     * Gets the stayFrom property value. The stayFrom property
     * @return a {@link CatalogGetResponsePromoCodesStayFrom}
     */
    @jakarta.annotation.Nullable
    public CatalogGetResponsePromoCodesStayFrom getStayFrom() {
        return this.stayFrom;
    }
    /**
     * Gets the stayTo property value. The stayTo property
     * @return a {@link CatalogGetResponsePromoCodesStayTo}
     */
    @jakarta.annotation.Nullable
    public CatalogGetResponsePromoCodesStayTo getStayTo() {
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
     * Gets the uses property value. The uses property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getUses() {
        return this.uses;
    }
    /**
     * Gets the validFrom property value. The validFrom property
     * @return a {@link CatalogGetResponsePromoCodesValidFrom}
     */
    @jakarta.annotation.Nullable
    public CatalogGetResponsePromoCodesValidFrom getValidFrom() {
        return this.validFrom;
    }
    /**
     * Gets the validTo property value. The validTo property
     * @return a {@link CatalogGetResponsePromoCodesValidTo}
     */
    @jakarta.annotation.Nullable
    public CatalogGetResponsePromoCodesValidTo getValidTo() {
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
        writer.writeStringValue("id", this.getId());
        writer.writeObjectValue("maxNights", this.getMaxNights());
        writer.writeObjectValue("maxUses", this.getMaxUses());
        writer.writeObjectValue("maxUsesPerCustomer", this.getMaxUsesPerCustomer());
        writer.writeIntegerValue("minNights", this.getMinNights());
        writer.writeObjectValue("percentage", this.getPercentage());
        writer.writeObjectValue("stayFrom", this.getStayFrom());
        writer.writeObjectValue("stayTo", this.getStayTo());
        writer.writeCollectionOfPrimitiveValues("terrainTypeIds", this.getTerrainTypeIds());
        writer.writeIntegerValue("uses", this.getUses());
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
    public void setAmount(@jakarta.annotation.Nullable final CatalogGetResponsePromoCodesAmount value) {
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
    public void setDescription(@jakarta.annotation.Nullable final CatalogGetResponsePromoCodesDescription value) {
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
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the maxNights property value. The maxNights property
     * @param value Value to set for the maxNights property.
     */
    public void setMaxNights(@jakarta.annotation.Nullable final CatalogGetResponsePromoCodesMaxNights value) {
        this.maxNights = value;
    }
    /**
     * Sets the maxUses property value. The maxUses property
     * @param value Value to set for the maxUses property.
     */
    public void setMaxUses(@jakarta.annotation.Nullable final CatalogGetResponsePromoCodesMaxUses value) {
        this.maxUses = value;
    }
    /**
     * Sets the maxUsesPerCustomer property value. The maxUsesPerCustomer property
     * @param value Value to set for the maxUsesPerCustomer property.
     */
    public void setMaxUsesPerCustomer(@jakarta.annotation.Nullable final CatalogGetResponsePromoCodesMaxUsesPerCustomer value) {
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
    public void setPercentage(@jakarta.annotation.Nullable final CatalogGetResponsePromoCodesPercentage value) {
        this.percentage = value;
    }
    /**
     * Sets the stayFrom property value. The stayFrom property
     * @param value Value to set for the stayFrom property.
     */
    public void setStayFrom(@jakarta.annotation.Nullable final CatalogGetResponsePromoCodesStayFrom value) {
        this.stayFrom = value;
    }
    /**
     * Sets the stayTo property value. The stayTo property
     * @param value Value to set for the stayTo property.
     */
    public void setStayTo(@jakarta.annotation.Nullable final CatalogGetResponsePromoCodesStayTo value) {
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
     * Sets the uses property value. The uses property
     * @param value Value to set for the uses property.
     */
    public void setUses(@jakarta.annotation.Nullable final Integer value) {
        this.uses = value;
    }
    /**
     * Sets the validFrom property value. The validFrom property
     * @param value Value to set for the validFrom property.
     */
    public void setValidFrom(@jakarta.annotation.Nullable final CatalogGetResponsePromoCodesValidFrom value) {
        this.validFrom = value;
    }
    /**
     * Sets the validTo property value. The validTo property
     * @param value Value to set for the validTo property.
     */
    public void setValidTo(@jakarta.annotation.Nullable final CatalogGetResponsePromoCodesValidTo value) {
        this.validTo = value;
    }
    /**
     * Composed type wrapper for classes {@link CatalogGetResponsePromoCodesAmountMember1}, {@link Double}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class CatalogGetResponsePromoCodesAmount implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link CatalogGetResponsePromoCodesAmountMember1}
         */
        private CatalogGetResponsePromoCodesAmountMember1 catalogGetResponsePromoCodesAmountMember1;
        /**
         * Composed type representation for type {@link Double}
         */
        private Double doubleEscaped;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link CatalogGetResponsePromoCodesAmount}
         */
        @jakarta.annotation.Nonnull
        public static CatalogGetResponsePromoCodesAmount createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final CatalogGetResponsePromoCodesAmount result = new CatalogGetResponsePromoCodesAmount();
            if (parseNode.getDoubleValue() != null) {
                result.setDouble(parseNode.getDoubleValue());
            } else {
                result.setCatalogGetResponsePromoCodesAmountMember1(new CatalogGetResponsePromoCodesAmountMember1());
            }
            return result;
        }
        /**
         * Gets the catalogGetResponse_promoCodes_amountMember1 property value. Composed type representation for type {@link CatalogGetResponsePromoCodesAmountMember1}
         * @return a {@link CatalogGetResponsePromoCodesAmountMember1}
         */
        @jakarta.annotation.Nullable
        public CatalogGetResponsePromoCodesAmountMember1 getCatalogGetResponsePromoCodesAmountMember1() {
            return this.catalogGetResponsePromoCodesAmountMember1;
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
            if (this.getCatalogGetResponsePromoCodesAmountMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getCatalogGetResponsePromoCodesAmountMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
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
                writer.writeObjectValue(null, this.getCatalogGetResponsePromoCodesAmountMember1());
            }
        }
        /**
         * Sets the catalogGetResponse_promoCodes_amountMember1 property value. Composed type representation for type {@link CatalogGetResponsePromoCodesAmountMember1}
         * @param value Value to set for the catalogGetResponse_promoCodes_amountMember1 property.
         */
        public void setCatalogGetResponsePromoCodesAmountMember1(@jakarta.annotation.Nullable final CatalogGetResponsePromoCodesAmountMember1 value) {
            this.catalogGetResponsePromoCodesAmountMember1 = value;
        }
        /**
         * Sets the double property value. Composed type representation for type {@link Double}
         * @param value Value to set for the double property.
         */
        public void setDouble(@jakarta.annotation.Nullable final Double value) {
            this.doubleEscaped = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link CatalogGetResponsePromoCodesDescriptionMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class CatalogGetResponsePromoCodesDescription implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link CatalogGetResponsePromoCodesDescriptionMember1}
         */
        private CatalogGetResponsePromoCodesDescriptionMember1 catalogGetResponsePromoCodesDescriptionMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link CatalogGetResponsePromoCodesDescription}
         */
        @jakarta.annotation.Nonnull
        public static CatalogGetResponsePromoCodesDescription createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final CatalogGetResponsePromoCodesDescription result = new CatalogGetResponsePromoCodesDescription();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setCatalogGetResponsePromoCodesDescriptionMember1(new CatalogGetResponsePromoCodesDescriptionMember1());
            }
            return result;
        }
        /**
         * Gets the catalogGetResponse_promoCodes_descriptionMember1 property value. Composed type representation for type {@link CatalogGetResponsePromoCodesDescriptionMember1}
         * @return a {@link CatalogGetResponsePromoCodesDescriptionMember1}
         */
        @jakarta.annotation.Nullable
        public CatalogGetResponsePromoCodesDescriptionMember1 getCatalogGetResponsePromoCodesDescriptionMember1() {
            return this.catalogGetResponsePromoCodesDescriptionMember1;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getCatalogGetResponsePromoCodesDescriptionMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getCatalogGetResponsePromoCodesDescriptionMember1());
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
                writer.writeObjectValue(null, this.getCatalogGetResponsePromoCodesDescriptionMember1());
            }
        }
        /**
         * Sets the catalogGetResponse_promoCodes_descriptionMember1 property value. Composed type representation for type {@link CatalogGetResponsePromoCodesDescriptionMember1}
         * @param value Value to set for the catalogGetResponse_promoCodes_descriptionMember1 property.
         */
        public void setCatalogGetResponsePromoCodesDescriptionMember1(@jakarta.annotation.Nullable final CatalogGetResponsePromoCodesDescriptionMember1 value) {
            this.catalogGetResponsePromoCodesDescriptionMember1 = value;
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
     * Composed type wrapper for classes {@link CatalogGetResponsePromoCodesMaxNightsMember1}, {@link Integer}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class CatalogGetResponsePromoCodesMaxNights implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link CatalogGetResponsePromoCodesMaxNightsMember1}
         */
        private CatalogGetResponsePromoCodesMaxNightsMember1 catalogGetResponsePromoCodesMaxNightsMember1;
        /**
         * Composed type representation for type {@link Integer}
         */
        private Integer integer;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link CatalogGetResponsePromoCodesMaxNights}
         */
        @jakarta.annotation.Nonnull
        public static CatalogGetResponsePromoCodesMaxNights createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final CatalogGetResponsePromoCodesMaxNights result = new CatalogGetResponsePromoCodesMaxNights();
            if (parseNode.getIntegerValue() != null) {
                result.setInteger(parseNode.getIntegerValue());
            } else {
                result.setCatalogGetResponsePromoCodesMaxNightsMember1(new CatalogGetResponsePromoCodesMaxNightsMember1());
            }
            return result;
        }
        /**
         * Gets the catalogGetResponse_promoCodes_maxNightsMember1 property value. Composed type representation for type {@link CatalogGetResponsePromoCodesMaxNightsMember1}
         * @return a {@link CatalogGetResponsePromoCodesMaxNightsMember1}
         */
        @jakarta.annotation.Nullable
        public CatalogGetResponsePromoCodesMaxNightsMember1 getCatalogGetResponsePromoCodesMaxNightsMember1() {
            return this.catalogGetResponsePromoCodesMaxNightsMember1;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getCatalogGetResponsePromoCodesMaxNightsMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getCatalogGetResponsePromoCodesMaxNightsMember1());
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
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            if (this.getInteger() != null) {
                writer.writeIntegerValue(null, this.getInteger());
            } else {
                writer.writeObjectValue(null, this.getCatalogGetResponsePromoCodesMaxNightsMember1());
            }
        }
        /**
         * Sets the catalogGetResponse_promoCodes_maxNightsMember1 property value. Composed type representation for type {@link CatalogGetResponsePromoCodesMaxNightsMember1}
         * @param value Value to set for the catalogGetResponse_promoCodes_maxNightsMember1 property.
         */
        public void setCatalogGetResponsePromoCodesMaxNightsMember1(@jakarta.annotation.Nullable final CatalogGetResponsePromoCodesMaxNightsMember1 value) {
            this.catalogGetResponsePromoCodesMaxNightsMember1 = value;
        }
        /**
         * Sets the integer property value. Composed type representation for type {@link Integer}
         * @param value Value to set for the integer property.
         */
        public void setInteger(@jakarta.annotation.Nullable final Integer value) {
            this.integer = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link CatalogGetResponsePromoCodesMaxUsesMember1}, {@link Integer}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class CatalogGetResponsePromoCodesMaxUses implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link CatalogGetResponsePromoCodesMaxUsesMember1}
         */
        private CatalogGetResponsePromoCodesMaxUsesMember1 catalogGetResponsePromoCodesMaxUsesMember1;
        /**
         * Composed type representation for type {@link Integer}
         */
        private Integer integer;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link CatalogGetResponsePromoCodesMaxUses}
         */
        @jakarta.annotation.Nonnull
        public static CatalogGetResponsePromoCodesMaxUses createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final CatalogGetResponsePromoCodesMaxUses result = new CatalogGetResponsePromoCodesMaxUses();
            if (parseNode.getIntegerValue() != null) {
                result.setInteger(parseNode.getIntegerValue());
            } else {
                result.setCatalogGetResponsePromoCodesMaxUsesMember1(new CatalogGetResponsePromoCodesMaxUsesMember1());
            }
            return result;
        }
        /**
         * Gets the catalogGetResponse_promoCodes_maxUsesMember1 property value. Composed type representation for type {@link CatalogGetResponsePromoCodesMaxUsesMember1}
         * @return a {@link CatalogGetResponsePromoCodesMaxUsesMember1}
         */
        @jakarta.annotation.Nullable
        public CatalogGetResponsePromoCodesMaxUsesMember1 getCatalogGetResponsePromoCodesMaxUsesMember1() {
            return this.catalogGetResponsePromoCodesMaxUsesMember1;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getCatalogGetResponsePromoCodesMaxUsesMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getCatalogGetResponsePromoCodesMaxUsesMember1());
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
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            if (this.getInteger() != null) {
                writer.writeIntegerValue(null, this.getInteger());
            } else {
                writer.writeObjectValue(null, this.getCatalogGetResponsePromoCodesMaxUsesMember1());
            }
        }
        /**
         * Sets the catalogGetResponse_promoCodes_maxUsesMember1 property value. Composed type representation for type {@link CatalogGetResponsePromoCodesMaxUsesMember1}
         * @param value Value to set for the catalogGetResponse_promoCodes_maxUsesMember1 property.
         */
        public void setCatalogGetResponsePromoCodesMaxUsesMember1(@jakarta.annotation.Nullable final CatalogGetResponsePromoCodesMaxUsesMember1 value) {
            this.catalogGetResponsePromoCodesMaxUsesMember1 = value;
        }
        /**
         * Sets the integer property value. Composed type representation for type {@link Integer}
         * @param value Value to set for the integer property.
         */
        public void setInteger(@jakarta.annotation.Nullable final Integer value) {
            this.integer = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link CatalogGetResponsePromoCodesMaxUsesPerCustomerMember1}, {@link Integer}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class CatalogGetResponsePromoCodesMaxUsesPerCustomer implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link CatalogGetResponsePromoCodesMaxUsesPerCustomerMember1}
         */
        private CatalogGetResponsePromoCodesMaxUsesPerCustomerMember1 catalogGetResponsePromoCodesMaxUsesPerCustomerMember1;
        /**
         * Composed type representation for type {@link Integer}
         */
        private Integer integer;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link CatalogGetResponsePromoCodesMaxUsesPerCustomer}
         */
        @jakarta.annotation.Nonnull
        public static CatalogGetResponsePromoCodesMaxUsesPerCustomer createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final CatalogGetResponsePromoCodesMaxUsesPerCustomer result = new CatalogGetResponsePromoCodesMaxUsesPerCustomer();
            if (parseNode.getIntegerValue() != null) {
                result.setInteger(parseNode.getIntegerValue());
            } else {
                result.setCatalogGetResponsePromoCodesMaxUsesPerCustomerMember1(new CatalogGetResponsePromoCodesMaxUsesPerCustomerMember1());
            }
            return result;
        }
        /**
         * Gets the catalogGetResponse_promoCodes_maxUsesPerCustomerMember1 property value. Composed type representation for type {@link CatalogGetResponsePromoCodesMaxUsesPerCustomerMember1}
         * @return a {@link CatalogGetResponsePromoCodesMaxUsesPerCustomerMember1}
         */
        @jakarta.annotation.Nullable
        public CatalogGetResponsePromoCodesMaxUsesPerCustomerMember1 getCatalogGetResponsePromoCodesMaxUsesPerCustomerMember1() {
            return this.catalogGetResponsePromoCodesMaxUsesPerCustomerMember1;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getCatalogGetResponsePromoCodesMaxUsesPerCustomerMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getCatalogGetResponsePromoCodesMaxUsesPerCustomerMember1());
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
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            if (this.getInteger() != null) {
                writer.writeIntegerValue(null, this.getInteger());
            } else {
                writer.writeObjectValue(null, this.getCatalogGetResponsePromoCodesMaxUsesPerCustomerMember1());
            }
        }
        /**
         * Sets the catalogGetResponse_promoCodes_maxUsesPerCustomerMember1 property value. Composed type representation for type {@link CatalogGetResponsePromoCodesMaxUsesPerCustomerMember1}
         * @param value Value to set for the catalogGetResponse_promoCodes_maxUsesPerCustomerMember1 property.
         */
        public void setCatalogGetResponsePromoCodesMaxUsesPerCustomerMember1(@jakarta.annotation.Nullable final CatalogGetResponsePromoCodesMaxUsesPerCustomerMember1 value) {
            this.catalogGetResponsePromoCodesMaxUsesPerCustomerMember1 = value;
        }
        /**
         * Sets the integer property value. Composed type representation for type {@link Integer}
         * @param value Value to set for the integer property.
         */
        public void setInteger(@jakarta.annotation.Nullable final Integer value) {
            this.integer = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link CatalogGetResponsePromoCodesPercentageMember1}, {@link Double}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class CatalogGetResponsePromoCodesPercentage implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link CatalogGetResponsePromoCodesPercentageMember1}
         */
        private CatalogGetResponsePromoCodesPercentageMember1 catalogGetResponsePromoCodesPercentageMember1;
        /**
         * Composed type representation for type {@link Double}
         */
        private Double doubleEscaped;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link CatalogGetResponsePromoCodesPercentage}
         */
        @jakarta.annotation.Nonnull
        public static CatalogGetResponsePromoCodesPercentage createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final CatalogGetResponsePromoCodesPercentage result = new CatalogGetResponsePromoCodesPercentage();
            if (parseNode.getDoubleValue() != null) {
                result.setDouble(parseNode.getDoubleValue());
            } else {
                result.setCatalogGetResponsePromoCodesPercentageMember1(new CatalogGetResponsePromoCodesPercentageMember1());
            }
            return result;
        }
        /**
         * Gets the catalogGetResponse_promoCodes_percentageMember1 property value. Composed type representation for type {@link CatalogGetResponsePromoCodesPercentageMember1}
         * @return a {@link CatalogGetResponsePromoCodesPercentageMember1}
         */
        @jakarta.annotation.Nullable
        public CatalogGetResponsePromoCodesPercentageMember1 getCatalogGetResponsePromoCodesPercentageMember1() {
            return this.catalogGetResponsePromoCodesPercentageMember1;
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
            if (this.getCatalogGetResponsePromoCodesPercentageMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getCatalogGetResponsePromoCodesPercentageMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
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
                writer.writeObjectValue(null, this.getCatalogGetResponsePromoCodesPercentageMember1());
            }
        }
        /**
         * Sets the catalogGetResponse_promoCodes_percentageMember1 property value. Composed type representation for type {@link CatalogGetResponsePromoCodesPercentageMember1}
         * @param value Value to set for the catalogGetResponse_promoCodes_percentageMember1 property.
         */
        public void setCatalogGetResponsePromoCodesPercentageMember1(@jakarta.annotation.Nullable final CatalogGetResponsePromoCodesPercentageMember1 value) {
            this.catalogGetResponsePromoCodesPercentageMember1 = value;
        }
        /**
         * Sets the double property value. Composed type representation for type {@link Double}
         * @param value Value to set for the double property.
         */
        public void setDouble(@jakarta.annotation.Nullable final Double value) {
            this.doubleEscaped = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link CatalogGetResponsePromoCodesStayFromMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class CatalogGetResponsePromoCodesStayFrom implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link CatalogGetResponsePromoCodesStayFromMember1}
         */
        private CatalogGetResponsePromoCodesStayFromMember1 catalogGetResponsePromoCodesStayFromMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link CatalogGetResponsePromoCodesStayFrom}
         */
        @jakarta.annotation.Nonnull
        public static CatalogGetResponsePromoCodesStayFrom createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final CatalogGetResponsePromoCodesStayFrom result = new CatalogGetResponsePromoCodesStayFrom();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setCatalogGetResponsePromoCodesStayFromMember1(new CatalogGetResponsePromoCodesStayFromMember1());
            }
            return result;
        }
        /**
         * Gets the catalogGetResponse_promoCodes_stayFromMember1 property value. Composed type representation for type {@link CatalogGetResponsePromoCodesStayFromMember1}
         * @return a {@link CatalogGetResponsePromoCodesStayFromMember1}
         */
        @jakarta.annotation.Nullable
        public CatalogGetResponsePromoCodesStayFromMember1 getCatalogGetResponsePromoCodesStayFromMember1() {
            return this.catalogGetResponsePromoCodesStayFromMember1;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getCatalogGetResponsePromoCodesStayFromMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getCatalogGetResponsePromoCodesStayFromMember1());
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
                writer.writeObjectValue(null, this.getCatalogGetResponsePromoCodesStayFromMember1());
            }
        }
        /**
         * Sets the catalogGetResponse_promoCodes_stayFromMember1 property value. Composed type representation for type {@link CatalogGetResponsePromoCodesStayFromMember1}
         * @param value Value to set for the catalogGetResponse_promoCodes_stayFromMember1 property.
         */
        public void setCatalogGetResponsePromoCodesStayFromMember1(@jakarta.annotation.Nullable final CatalogGetResponsePromoCodesStayFromMember1 value) {
            this.catalogGetResponsePromoCodesStayFromMember1 = value;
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
     * Composed type wrapper for classes {@link CatalogGetResponsePromoCodesStayToMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class CatalogGetResponsePromoCodesStayTo implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link CatalogGetResponsePromoCodesStayToMember1}
         */
        private CatalogGetResponsePromoCodesStayToMember1 catalogGetResponsePromoCodesStayToMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link CatalogGetResponsePromoCodesStayTo}
         */
        @jakarta.annotation.Nonnull
        public static CatalogGetResponsePromoCodesStayTo createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final CatalogGetResponsePromoCodesStayTo result = new CatalogGetResponsePromoCodesStayTo();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setCatalogGetResponsePromoCodesStayToMember1(new CatalogGetResponsePromoCodesStayToMember1());
            }
            return result;
        }
        /**
         * Gets the catalogGetResponse_promoCodes_stayToMember1 property value. Composed type representation for type {@link CatalogGetResponsePromoCodesStayToMember1}
         * @return a {@link CatalogGetResponsePromoCodesStayToMember1}
         */
        @jakarta.annotation.Nullable
        public CatalogGetResponsePromoCodesStayToMember1 getCatalogGetResponsePromoCodesStayToMember1() {
            return this.catalogGetResponsePromoCodesStayToMember1;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getCatalogGetResponsePromoCodesStayToMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getCatalogGetResponsePromoCodesStayToMember1());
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
                writer.writeObjectValue(null, this.getCatalogGetResponsePromoCodesStayToMember1());
            }
        }
        /**
         * Sets the catalogGetResponse_promoCodes_stayToMember1 property value. Composed type representation for type {@link CatalogGetResponsePromoCodesStayToMember1}
         * @param value Value to set for the catalogGetResponse_promoCodes_stayToMember1 property.
         */
        public void setCatalogGetResponsePromoCodesStayToMember1(@jakarta.annotation.Nullable final CatalogGetResponsePromoCodesStayToMember1 value) {
            this.catalogGetResponsePromoCodesStayToMember1 = value;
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
     * Composed type wrapper for classes {@link CatalogGetResponsePromoCodesValidFromMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class CatalogGetResponsePromoCodesValidFrom implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link CatalogGetResponsePromoCodesValidFromMember1}
         */
        private CatalogGetResponsePromoCodesValidFromMember1 catalogGetResponsePromoCodesValidFromMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link CatalogGetResponsePromoCodesValidFrom}
         */
        @jakarta.annotation.Nonnull
        public static CatalogGetResponsePromoCodesValidFrom createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final CatalogGetResponsePromoCodesValidFrom result = new CatalogGetResponsePromoCodesValidFrom();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setCatalogGetResponsePromoCodesValidFromMember1(new CatalogGetResponsePromoCodesValidFromMember1());
            }
            return result;
        }
        /**
         * Gets the catalogGetResponse_promoCodes_validFromMember1 property value. Composed type representation for type {@link CatalogGetResponsePromoCodesValidFromMember1}
         * @return a {@link CatalogGetResponsePromoCodesValidFromMember1}
         */
        @jakarta.annotation.Nullable
        public CatalogGetResponsePromoCodesValidFromMember1 getCatalogGetResponsePromoCodesValidFromMember1() {
            return this.catalogGetResponsePromoCodesValidFromMember1;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getCatalogGetResponsePromoCodesValidFromMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getCatalogGetResponsePromoCodesValidFromMember1());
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
                writer.writeObjectValue(null, this.getCatalogGetResponsePromoCodesValidFromMember1());
            }
        }
        /**
         * Sets the catalogGetResponse_promoCodes_validFromMember1 property value. Composed type representation for type {@link CatalogGetResponsePromoCodesValidFromMember1}
         * @param value Value to set for the catalogGetResponse_promoCodes_validFromMember1 property.
         */
        public void setCatalogGetResponsePromoCodesValidFromMember1(@jakarta.annotation.Nullable final CatalogGetResponsePromoCodesValidFromMember1 value) {
            this.catalogGetResponsePromoCodesValidFromMember1 = value;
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
     * Composed type wrapper for classes {@link CatalogGetResponsePromoCodesValidToMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class CatalogGetResponsePromoCodesValidTo implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link CatalogGetResponsePromoCodesValidToMember1}
         */
        private CatalogGetResponsePromoCodesValidToMember1 catalogGetResponsePromoCodesValidToMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link CatalogGetResponsePromoCodesValidTo}
         */
        @jakarta.annotation.Nonnull
        public static CatalogGetResponsePromoCodesValidTo createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final CatalogGetResponsePromoCodesValidTo result = new CatalogGetResponsePromoCodesValidTo();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setCatalogGetResponsePromoCodesValidToMember1(new CatalogGetResponsePromoCodesValidToMember1());
            }
            return result;
        }
        /**
         * Gets the catalogGetResponse_promoCodes_validToMember1 property value. Composed type representation for type {@link CatalogGetResponsePromoCodesValidToMember1}
         * @return a {@link CatalogGetResponsePromoCodesValidToMember1}
         */
        @jakarta.annotation.Nullable
        public CatalogGetResponsePromoCodesValidToMember1 getCatalogGetResponsePromoCodesValidToMember1() {
            return this.catalogGetResponsePromoCodesValidToMember1;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getCatalogGetResponsePromoCodesValidToMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getCatalogGetResponsePromoCodesValidToMember1());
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
                writer.writeObjectValue(null, this.getCatalogGetResponsePromoCodesValidToMember1());
            }
        }
        /**
         * Sets the catalogGetResponse_promoCodes_validToMember1 property value. Composed type representation for type {@link CatalogGetResponsePromoCodesValidToMember1}
         * @param value Value to set for the catalogGetResponse_promoCodes_validToMember1 property.
         */
        public void setCatalogGetResponsePromoCodesValidToMember1(@jakarta.annotation.Nullable final CatalogGetResponsePromoCodesValidToMember1 value) {
            this.catalogGetResponsePromoCodesValidToMember1 = value;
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
