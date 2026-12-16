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
public class CatalogGetResponseAccommodations implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The amenities property
     */
    private java.util.List<String> amenities;
    /**
     * The basePricePerNight property
     */
    private CatalogGetResponseAccommodationsBasePricePerNight basePricePerNight;
    /**
     * The bookableOnline property
     */
    private Boolean bookableOnline;
    /**
     * The color property
     */
    private String color;
    /**
     * The id property
     */
    private String id;
    /**
     * The imageUrls property
     */
    private java.util.List<String> imageUrls;
    /**
     * The includedPersons property
     */
    private Integer includedPersons;
    /**
     * The maxNights property
     */
    private CatalogGetResponseAccommodationsMaxNights maxNights;
    /**
     * The maxPersons property
     */
    private CatalogGetResponseAccommodationsMaxPersons maxPersons;
    /**
     * The minNights property
     */
    private Integer minNights;
    /**
     * The name property
     */
    private String name;
    /**
     * The pricePerAdultPerNight property
     */
    private Double pricePerAdultPerNight;
    /**
     * The pricePerAnimalPerNight property
     */
    private Double pricePerAnimalPerNight;
    /**
     * The pricePerChildPerNight property
     */
    private Double pricePerChildPerNight;
    /**
     * The publicDescription property
     */
    private CatalogGetResponseAccommodationsPublicDescription publicDescription;
    /**
     * The sortOrder property
     */
    private Integer sortOrder;
    /**
     * The taxPercentage property
     */
    private Double taxPercentage;
    /**
     * The unitCount property
     */
    private Integer unitCount;
    /**
     * Instantiates a new {@link CatalogGetResponseAccommodations} and sets the default values.
     */
    public CatalogGetResponseAccommodations() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CatalogGetResponseAccommodations}
     */
    @jakarta.annotation.Nonnull
    public static CatalogGetResponseAccommodations createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CatalogGetResponseAccommodations();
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
     * Gets the amenities property value. The amenities property
     * @return a {@link java.util.List<String>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<String> getAmenities() {
        return this.amenities;
    }
    /**
     * Gets the basePricePerNight property value. The basePricePerNight property
     * @return a {@link CatalogGetResponseAccommodationsBasePricePerNight}
     */
    @jakarta.annotation.Nullable
    public CatalogGetResponseAccommodationsBasePricePerNight getBasePricePerNight() {
        return this.basePricePerNight;
    }
    /**
     * Gets the bookableOnline property value. The bookableOnline property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getBookableOnline() {
        return this.bookableOnline;
    }
    /**
     * Gets the color property value. The color property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getColor() {
        return this.color;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(18);
        deserializerMap.put("amenities", (n) -> { this.setAmenities(n.getCollectionOfPrimitiveValues(String.class)); });
        deserializerMap.put("basePricePerNight", (n) -> { this.setBasePricePerNight(n.getObjectValue(CatalogGetResponseAccommodationsBasePricePerNight::createFromDiscriminatorValue)); });
        deserializerMap.put("bookableOnline", (n) -> { this.setBookableOnline(n.getBooleanValue()); });
        deserializerMap.put("color", (n) -> { this.setColor(n.getStringValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("imageUrls", (n) -> { this.setImageUrls(n.getCollectionOfPrimitiveValues(String.class)); });
        deserializerMap.put("includedPersons", (n) -> { this.setIncludedPersons(n.getIntegerValue()); });
        deserializerMap.put("maxNights", (n) -> { this.setMaxNights(n.getObjectValue(CatalogGetResponseAccommodationsMaxNights::createFromDiscriminatorValue)); });
        deserializerMap.put("maxPersons", (n) -> { this.setMaxPersons(n.getObjectValue(CatalogGetResponseAccommodationsMaxPersons::createFromDiscriminatorValue)); });
        deserializerMap.put("minNights", (n) -> { this.setMinNights(n.getIntegerValue()); });
        deserializerMap.put("name", (n) -> { this.setName(n.getStringValue()); });
        deserializerMap.put("pricePerAdultPerNight", (n) -> { this.setPricePerAdultPerNight(n.getDoubleValue()); });
        deserializerMap.put("pricePerAnimalPerNight", (n) -> { this.setPricePerAnimalPerNight(n.getDoubleValue()); });
        deserializerMap.put("pricePerChildPerNight", (n) -> { this.setPricePerChildPerNight(n.getDoubleValue()); });
        deserializerMap.put("publicDescription", (n) -> { this.setPublicDescription(n.getObjectValue(CatalogGetResponseAccommodationsPublicDescription::createFromDiscriminatorValue)); });
        deserializerMap.put("sortOrder", (n) -> { this.setSortOrder(n.getIntegerValue()); });
        deserializerMap.put("taxPercentage", (n) -> { this.setTaxPercentage(n.getDoubleValue()); });
        deserializerMap.put("unitCount", (n) -> { this.setUnitCount(n.getIntegerValue()); });
        return deserializerMap;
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
     * Gets the imageUrls property value. The imageUrls property
     * @return a {@link java.util.List<String>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<String> getImageUrls() {
        return this.imageUrls;
    }
    /**
     * Gets the includedPersons property value. The includedPersons property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getIncludedPersons() {
        return this.includedPersons;
    }
    /**
     * Gets the maxNights property value. The maxNights property
     * @return a {@link CatalogGetResponseAccommodationsMaxNights}
     */
    @jakarta.annotation.Nullable
    public CatalogGetResponseAccommodationsMaxNights getMaxNights() {
        return this.maxNights;
    }
    /**
     * Gets the maxPersons property value. The maxPersons property
     * @return a {@link CatalogGetResponseAccommodationsMaxPersons}
     */
    @jakarta.annotation.Nullable
    public CatalogGetResponseAccommodationsMaxPersons getMaxPersons() {
        return this.maxPersons;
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
     * Gets the name property value. The name property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getName() {
        return this.name;
    }
    /**
     * Gets the pricePerAdultPerNight property value. The pricePerAdultPerNight property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getPricePerAdultPerNight() {
        return this.pricePerAdultPerNight;
    }
    /**
     * Gets the pricePerAnimalPerNight property value. The pricePerAnimalPerNight property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getPricePerAnimalPerNight() {
        return this.pricePerAnimalPerNight;
    }
    /**
     * Gets the pricePerChildPerNight property value. The pricePerChildPerNight property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getPricePerChildPerNight() {
        return this.pricePerChildPerNight;
    }
    /**
     * Gets the publicDescription property value. The publicDescription property
     * @return a {@link CatalogGetResponseAccommodationsPublicDescription}
     */
    @jakarta.annotation.Nullable
    public CatalogGetResponseAccommodationsPublicDescription getPublicDescription() {
        return this.publicDescription;
    }
    /**
     * Gets the sortOrder property value. The sortOrder property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getSortOrder() {
        return this.sortOrder;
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
     * Gets the unitCount property value. The unitCount property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getUnitCount() {
        return this.unitCount;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeCollectionOfPrimitiveValues("amenities", this.getAmenities());
        writer.writeObjectValue("basePricePerNight", this.getBasePricePerNight());
        writer.writeBooleanValue("bookableOnline", this.getBookableOnline());
        writer.writeStringValue("color", this.getColor());
        writer.writeStringValue("id", this.getId());
        writer.writeCollectionOfPrimitiveValues("imageUrls", this.getImageUrls());
        writer.writeIntegerValue("includedPersons", this.getIncludedPersons());
        writer.writeObjectValue("maxNights", this.getMaxNights());
        writer.writeObjectValue("maxPersons", this.getMaxPersons());
        writer.writeIntegerValue("minNights", this.getMinNights());
        writer.writeStringValue("name", this.getName());
        writer.writeDoubleValue("pricePerAdultPerNight", this.getPricePerAdultPerNight());
        writer.writeDoubleValue("pricePerAnimalPerNight", this.getPricePerAnimalPerNight());
        writer.writeDoubleValue("pricePerChildPerNight", this.getPricePerChildPerNight());
        writer.writeObjectValue("publicDescription", this.getPublicDescription());
        writer.writeIntegerValue("sortOrder", this.getSortOrder());
        writer.writeDoubleValue("taxPercentage", this.getTaxPercentage());
        writer.writeIntegerValue("unitCount", this.getUnitCount());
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
     * Sets the amenities property value. The amenities property
     * @param value Value to set for the amenities property.
     */
    public void setAmenities(@jakarta.annotation.Nullable final java.util.List<String> value) {
        this.amenities = value;
    }
    /**
     * Sets the basePricePerNight property value. The basePricePerNight property
     * @param value Value to set for the basePricePerNight property.
     */
    public void setBasePricePerNight(@jakarta.annotation.Nullable final CatalogGetResponseAccommodationsBasePricePerNight value) {
        this.basePricePerNight = value;
    }
    /**
     * Sets the bookableOnline property value. The bookableOnline property
     * @param value Value to set for the bookableOnline property.
     */
    public void setBookableOnline(@jakarta.annotation.Nullable final Boolean value) {
        this.bookableOnline = value;
    }
    /**
     * Sets the color property value. The color property
     * @param value Value to set for the color property.
     */
    public void setColor(@jakarta.annotation.Nullable final String value) {
        this.color = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the imageUrls property value. The imageUrls property
     * @param value Value to set for the imageUrls property.
     */
    public void setImageUrls(@jakarta.annotation.Nullable final java.util.List<String> value) {
        this.imageUrls = value;
    }
    /**
     * Sets the includedPersons property value. The includedPersons property
     * @param value Value to set for the includedPersons property.
     */
    public void setIncludedPersons(@jakarta.annotation.Nullable final Integer value) {
        this.includedPersons = value;
    }
    /**
     * Sets the maxNights property value. The maxNights property
     * @param value Value to set for the maxNights property.
     */
    public void setMaxNights(@jakarta.annotation.Nullable final CatalogGetResponseAccommodationsMaxNights value) {
        this.maxNights = value;
    }
    /**
     * Sets the maxPersons property value. The maxPersons property
     * @param value Value to set for the maxPersons property.
     */
    public void setMaxPersons(@jakarta.annotation.Nullable final CatalogGetResponseAccommodationsMaxPersons value) {
        this.maxPersons = value;
    }
    /**
     * Sets the minNights property value. The minNights property
     * @param value Value to set for the minNights property.
     */
    public void setMinNights(@jakarta.annotation.Nullable final Integer value) {
        this.minNights = value;
    }
    /**
     * Sets the name property value. The name property
     * @param value Value to set for the name property.
     */
    public void setName(@jakarta.annotation.Nullable final String value) {
        this.name = value;
    }
    /**
     * Sets the pricePerAdultPerNight property value. The pricePerAdultPerNight property
     * @param value Value to set for the pricePerAdultPerNight property.
     */
    public void setPricePerAdultPerNight(@jakarta.annotation.Nullable final Double value) {
        this.pricePerAdultPerNight = value;
    }
    /**
     * Sets the pricePerAnimalPerNight property value. The pricePerAnimalPerNight property
     * @param value Value to set for the pricePerAnimalPerNight property.
     */
    public void setPricePerAnimalPerNight(@jakarta.annotation.Nullable final Double value) {
        this.pricePerAnimalPerNight = value;
    }
    /**
     * Sets the pricePerChildPerNight property value. The pricePerChildPerNight property
     * @param value Value to set for the pricePerChildPerNight property.
     */
    public void setPricePerChildPerNight(@jakarta.annotation.Nullable final Double value) {
        this.pricePerChildPerNight = value;
    }
    /**
     * Sets the publicDescription property value. The publicDescription property
     * @param value Value to set for the publicDescription property.
     */
    public void setPublicDescription(@jakarta.annotation.Nullable final CatalogGetResponseAccommodationsPublicDescription value) {
        this.publicDescription = value;
    }
    /**
     * Sets the sortOrder property value. The sortOrder property
     * @param value Value to set for the sortOrder property.
     */
    public void setSortOrder(@jakarta.annotation.Nullable final Integer value) {
        this.sortOrder = value;
    }
    /**
     * Sets the taxPercentage property value. The taxPercentage property
     * @param value Value to set for the taxPercentage property.
     */
    public void setTaxPercentage(@jakarta.annotation.Nullable final Double value) {
        this.taxPercentage = value;
    }
    /**
     * Sets the unitCount property value. The unitCount property
     * @param value Value to set for the unitCount property.
     */
    public void setUnitCount(@jakarta.annotation.Nullable final Integer value) {
        this.unitCount = value;
    }
    /**
     * Composed type wrapper for classes {@link CatalogGetResponseAccommodationsBasePricePerNightMember1}, {@link Double}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class CatalogGetResponseAccommodationsBasePricePerNight implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link CatalogGetResponseAccommodationsBasePricePerNightMember1}
         */
        private CatalogGetResponseAccommodationsBasePricePerNightMember1 catalogGetResponseAccommodationsBasePricePerNightMember1;
        /**
         * Composed type representation for type {@link Double}
         */
        private Double doubleEscaped;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link CatalogGetResponseAccommodationsBasePricePerNight}
         */
        @jakarta.annotation.Nonnull
        public static CatalogGetResponseAccommodationsBasePricePerNight createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final CatalogGetResponseAccommodationsBasePricePerNight result = new CatalogGetResponseAccommodationsBasePricePerNight();
            if (parseNode.getDoubleValue() != null) {
                result.setDouble(parseNode.getDoubleValue());
            } else {
                result.setCatalogGetResponseAccommodationsBasePricePerNightMember1(new CatalogGetResponseAccommodationsBasePricePerNightMember1());
            }
            return result;
        }
        /**
         * Gets the catalogGetResponse_accommodations_basePricePerNightMember1 property value. Composed type representation for type {@link CatalogGetResponseAccommodationsBasePricePerNightMember1}
         * @return a {@link CatalogGetResponseAccommodationsBasePricePerNightMember1}
         */
        @jakarta.annotation.Nullable
        public CatalogGetResponseAccommodationsBasePricePerNightMember1 getCatalogGetResponseAccommodationsBasePricePerNightMember1() {
            return this.catalogGetResponseAccommodationsBasePricePerNightMember1;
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
            if (this.getCatalogGetResponseAccommodationsBasePricePerNightMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getCatalogGetResponseAccommodationsBasePricePerNightMember1());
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
                writer.writeObjectValue(null, this.getCatalogGetResponseAccommodationsBasePricePerNightMember1());
            }
        }
        /**
         * Sets the catalogGetResponse_accommodations_basePricePerNightMember1 property value. Composed type representation for type {@link CatalogGetResponseAccommodationsBasePricePerNightMember1}
         * @param value Value to set for the catalogGetResponse_accommodations_basePricePerNightMember1 property.
         */
        public void setCatalogGetResponseAccommodationsBasePricePerNightMember1(@jakarta.annotation.Nullable final CatalogGetResponseAccommodationsBasePricePerNightMember1 value) {
            this.catalogGetResponseAccommodationsBasePricePerNightMember1 = value;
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
     * Composed type wrapper for classes {@link CatalogGetResponseAccommodationsMaxNightsMember1}, {@link Integer}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class CatalogGetResponseAccommodationsMaxNights implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link CatalogGetResponseAccommodationsMaxNightsMember1}
         */
        private CatalogGetResponseAccommodationsMaxNightsMember1 catalogGetResponseAccommodationsMaxNightsMember1;
        /**
         * Composed type representation for type {@link Integer}
         */
        private Integer integer;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link CatalogGetResponseAccommodationsMaxNights}
         */
        @jakarta.annotation.Nonnull
        public static CatalogGetResponseAccommodationsMaxNights createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final CatalogGetResponseAccommodationsMaxNights result = new CatalogGetResponseAccommodationsMaxNights();
            if (parseNode.getIntegerValue() != null) {
                result.setInteger(parseNode.getIntegerValue());
            } else {
                result.setCatalogGetResponseAccommodationsMaxNightsMember1(new CatalogGetResponseAccommodationsMaxNightsMember1());
            }
            return result;
        }
        /**
         * Gets the catalogGetResponse_accommodations_maxNightsMember1 property value. Composed type representation for type {@link CatalogGetResponseAccommodationsMaxNightsMember1}
         * @return a {@link CatalogGetResponseAccommodationsMaxNightsMember1}
         */
        @jakarta.annotation.Nullable
        public CatalogGetResponseAccommodationsMaxNightsMember1 getCatalogGetResponseAccommodationsMaxNightsMember1() {
            return this.catalogGetResponseAccommodationsMaxNightsMember1;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getCatalogGetResponseAccommodationsMaxNightsMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getCatalogGetResponseAccommodationsMaxNightsMember1());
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
                writer.writeObjectValue(null, this.getCatalogGetResponseAccommodationsMaxNightsMember1());
            }
        }
        /**
         * Sets the catalogGetResponse_accommodations_maxNightsMember1 property value. Composed type representation for type {@link CatalogGetResponseAccommodationsMaxNightsMember1}
         * @param value Value to set for the catalogGetResponse_accommodations_maxNightsMember1 property.
         */
        public void setCatalogGetResponseAccommodationsMaxNightsMember1(@jakarta.annotation.Nullable final CatalogGetResponseAccommodationsMaxNightsMember1 value) {
            this.catalogGetResponseAccommodationsMaxNightsMember1 = value;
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
     * Composed type wrapper for classes {@link CatalogGetResponseAccommodationsMaxPersonsMember1}, {@link Integer}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class CatalogGetResponseAccommodationsMaxPersons implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link CatalogGetResponseAccommodationsMaxPersonsMember1}
         */
        private CatalogGetResponseAccommodationsMaxPersonsMember1 catalogGetResponseAccommodationsMaxPersonsMember1;
        /**
         * Composed type representation for type {@link Integer}
         */
        private Integer integer;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link CatalogGetResponseAccommodationsMaxPersons}
         */
        @jakarta.annotation.Nonnull
        public static CatalogGetResponseAccommodationsMaxPersons createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final CatalogGetResponseAccommodationsMaxPersons result = new CatalogGetResponseAccommodationsMaxPersons();
            if (parseNode.getIntegerValue() != null) {
                result.setInteger(parseNode.getIntegerValue());
            } else {
                result.setCatalogGetResponseAccommodationsMaxPersonsMember1(new CatalogGetResponseAccommodationsMaxPersonsMember1());
            }
            return result;
        }
        /**
         * Gets the catalogGetResponse_accommodations_maxPersonsMember1 property value. Composed type representation for type {@link CatalogGetResponseAccommodationsMaxPersonsMember1}
         * @return a {@link CatalogGetResponseAccommodationsMaxPersonsMember1}
         */
        @jakarta.annotation.Nullable
        public CatalogGetResponseAccommodationsMaxPersonsMember1 getCatalogGetResponseAccommodationsMaxPersonsMember1() {
            return this.catalogGetResponseAccommodationsMaxPersonsMember1;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getCatalogGetResponseAccommodationsMaxPersonsMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getCatalogGetResponseAccommodationsMaxPersonsMember1());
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
                writer.writeObjectValue(null, this.getCatalogGetResponseAccommodationsMaxPersonsMember1());
            }
        }
        /**
         * Sets the catalogGetResponse_accommodations_maxPersonsMember1 property value. Composed type representation for type {@link CatalogGetResponseAccommodationsMaxPersonsMember1}
         * @param value Value to set for the catalogGetResponse_accommodations_maxPersonsMember1 property.
         */
        public void setCatalogGetResponseAccommodationsMaxPersonsMember1(@jakarta.annotation.Nullable final CatalogGetResponseAccommodationsMaxPersonsMember1 value) {
            this.catalogGetResponseAccommodationsMaxPersonsMember1 = value;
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
     * Composed type wrapper for classes {@link CatalogGetResponseAccommodationsPublicDescriptionMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class CatalogGetResponseAccommodationsPublicDescription implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link CatalogGetResponseAccommodationsPublicDescriptionMember1}
         */
        private CatalogGetResponseAccommodationsPublicDescriptionMember1 catalogGetResponseAccommodationsPublicDescriptionMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link CatalogGetResponseAccommodationsPublicDescription}
         */
        @jakarta.annotation.Nonnull
        public static CatalogGetResponseAccommodationsPublicDescription createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final CatalogGetResponseAccommodationsPublicDescription result = new CatalogGetResponseAccommodationsPublicDescription();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setCatalogGetResponseAccommodationsPublicDescriptionMember1(new CatalogGetResponseAccommodationsPublicDescriptionMember1());
            }
            return result;
        }
        /**
         * Gets the catalogGetResponse_accommodations_publicDescriptionMember1 property value. Composed type representation for type {@link CatalogGetResponseAccommodationsPublicDescriptionMember1}
         * @return a {@link CatalogGetResponseAccommodationsPublicDescriptionMember1}
         */
        @jakarta.annotation.Nullable
        public CatalogGetResponseAccommodationsPublicDescriptionMember1 getCatalogGetResponseAccommodationsPublicDescriptionMember1() {
            return this.catalogGetResponseAccommodationsPublicDescriptionMember1;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getCatalogGetResponseAccommodationsPublicDescriptionMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getCatalogGetResponseAccommodationsPublicDescriptionMember1());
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
                writer.writeObjectValue(null, this.getCatalogGetResponseAccommodationsPublicDescriptionMember1());
            }
        }
        /**
         * Sets the catalogGetResponse_accommodations_publicDescriptionMember1 property value. Composed type representation for type {@link CatalogGetResponseAccommodationsPublicDescriptionMember1}
         * @param value Value to set for the catalogGetResponse_accommodations_publicDescriptionMember1 property.
         */
        public void setCatalogGetResponseAccommodationsPublicDescriptionMember1(@jakarta.annotation.Nullable final CatalogGetResponseAccommodationsPublicDescriptionMember1 value) {
            this.catalogGetResponseAccommodationsPublicDescriptionMember1 = value;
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
