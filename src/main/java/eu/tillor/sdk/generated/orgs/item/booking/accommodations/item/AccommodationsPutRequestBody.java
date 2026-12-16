package eu.tillor.sdk.generated.orgs.item.booking.accommodations.item;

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
public class AccommodationsPutRequestBody implements AdditionalDataHolder, Parsable {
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
    private AccommodationsPutRequestBodyBasePricePerNight basePricePerNight;
    /**
     * The bookableOnline property
     */
    private Boolean bookableOnline;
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
    private AccommodationsPutRequestBodyMaxNights maxNights;
    /**
     * The maxPersons property
     */
    private AccommodationsPutRequestBodyMaxPersons maxPersons;
    /**
     * The minNights property
     */
    private Integer minNights;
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
    private AccommodationsPutRequestBodyPublicDescription publicDescription;
    /**
     * The sortOrder property
     */
    private Integer sortOrder;
    /**
     * The taxPercentage property
     */
    private Double taxPercentage;
    /**
     * Instantiates a new {@link AccommodationsPutRequestBody} and sets the default values.
     */
    public AccommodationsPutRequestBody() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link AccommodationsPutRequestBody}
     */
    @jakarta.annotation.Nonnull
    public static AccommodationsPutRequestBody createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new AccommodationsPutRequestBody();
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
     * @return a {@link AccommodationsPutRequestBodyBasePricePerNight}
     */
    @jakarta.annotation.Nullable
    public AccommodationsPutRequestBodyBasePricePerNight getBasePricePerNight() {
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
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(14);
        deserializerMap.put("amenities", (n) -> { this.setAmenities(n.getCollectionOfPrimitiveValues(String.class)); });
        deserializerMap.put("basePricePerNight", (n) -> { this.setBasePricePerNight(n.getObjectValue(AccommodationsPutRequestBodyBasePricePerNight::createFromDiscriminatorValue)); });
        deserializerMap.put("bookableOnline", (n) -> { this.setBookableOnline(n.getBooleanValue()); });
        deserializerMap.put("imageUrls", (n) -> { this.setImageUrls(n.getCollectionOfPrimitiveValues(String.class)); });
        deserializerMap.put("includedPersons", (n) -> { this.setIncludedPersons(n.getIntegerValue()); });
        deserializerMap.put("maxNights", (n) -> { this.setMaxNights(n.getObjectValue(AccommodationsPutRequestBodyMaxNights::createFromDiscriminatorValue)); });
        deserializerMap.put("maxPersons", (n) -> { this.setMaxPersons(n.getObjectValue(AccommodationsPutRequestBodyMaxPersons::createFromDiscriminatorValue)); });
        deserializerMap.put("minNights", (n) -> { this.setMinNights(n.getIntegerValue()); });
        deserializerMap.put("pricePerAdultPerNight", (n) -> { this.setPricePerAdultPerNight(n.getDoubleValue()); });
        deserializerMap.put("pricePerAnimalPerNight", (n) -> { this.setPricePerAnimalPerNight(n.getDoubleValue()); });
        deserializerMap.put("pricePerChildPerNight", (n) -> { this.setPricePerChildPerNight(n.getDoubleValue()); });
        deserializerMap.put("publicDescription", (n) -> { this.setPublicDescription(n.getObjectValue(AccommodationsPutRequestBodyPublicDescription::createFromDiscriminatorValue)); });
        deserializerMap.put("sortOrder", (n) -> { this.setSortOrder(n.getIntegerValue()); });
        deserializerMap.put("taxPercentage", (n) -> { this.setTaxPercentage(n.getDoubleValue()); });
        return deserializerMap;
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
     * @return a {@link AccommodationsPutRequestBodyMaxNights}
     */
    @jakarta.annotation.Nullable
    public AccommodationsPutRequestBodyMaxNights getMaxNights() {
        return this.maxNights;
    }
    /**
     * Gets the maxPersons property value. The maxPersons property
     * @return a {@link AccommodationsPutRequestBodyMaxPersons}
     */
    @jakarta.annotation.Nullable
    public AccommodationsPutRequestBodyMaxPersons getMaxPersons() {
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
     * @return a {@link AccommodationsPutRequestBodyPublicDescription}
     */
    @jakarta.annotation.Nullable
    public AccommodationsPutRequestBodyPublicDescription getPublicDescription() {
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
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeCollectionOfPrimitiveValues("amenities", this.getAmenities());
        writer.writeObjectValue("basePricePerNight", this.getBasePricePerNight());
        writer.writeBooleanValue("bookableOnline", this.getBookableOnline());
        writer.writeCollectionOfPrimitiveValues("imageUrls", this.getImageUrls());
        writer.writeIntegerValue("includedPersons", this.getIncludedPersons());
        writer.writeObjectValue("maxNights", this.getMaxNights());
        writer.writeObjectValue("maxPersons", this.getMaxPersons());
        writer.writeIntegerValue("minNights", this.getMinNights());
        writer.writeDoubleValue("pricePerAdultPerNight", this.getPricePerAdultPerNight());
        writer.writeDoubleValue("pricePerAnimalPerNight", this.getPricePerAnimalPerNight());
        writer.writeDoubleValue("pricePerChildPerNight", this.getPricePerChildPerNight());
        writer.writeObjectValue("publicDescription", this.getPublicDescription());
        writer.writeIntegerValue("sortOrder", this.getSortOrder());
        writer.writeDoubleValue("taxPercentage", this.getTaxPercentage());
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
    public void setBasePricePerNight(@jakarta.annotation.Nullable final AccommodationsPutRequestBodyBasePricePerNight value) {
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
    public void setMaxNights(@jakarta.annotation.Nullable final AccommodationsPutRequestBodyMaxNights value) {
        this.maxNights = value;
    }
    /**
     * Sets the maxPersons property value. The maxPersons property
     * @param value Value to set for the maxPersons property.
     */
    public void setMaxPersons(@jakarta.annotation.Nullable final AccommodationsPutRequestBodyMaxPersons value) {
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
    public void setPublicDescription(@jakarta.annotation.Nullable final AccommodationsPutRequestBodyPublicDescription value) {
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
     * Composed type wrapper for classes {@link AccommodationsPutRequestBodyBasePricePerNightMember1}, {@link Double}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class AccommodationsPutRequestBodyBasePricePerNight implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link AccommodationsPutRequestBodyBasePricePerNightMember1}
         */
        private AccommodationsPutRequestBodyBasePricePerNightMember1 accommodationsPutRequestBodyBasePricePerNightMember1;
        /**
         * Composed type representation for type {@link Double}
         */
        private Double doubleEscaped;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link AccommodationsPutRequestBodyBasePricePerNight}
         */
        @jakarta.annotation.Nonnull
        public static AccommodationsPutRequestBodyBasePricePerNight createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final AccommodationsPutRequestBodyBasePricePerNight result = new AccommodationsPutRequestBodyBasePricePerNight();
            if (parseNode.getDoubleValue() != null) {
                result.setDouble(parseNode.getDoubleValue());
            } else {
                result.setAccommodationsPutRequestBodyBasePricePerNightMember1(new AccommodationsPutRequestBodyBasePricePerNightMember1());
            }
            return result;
        }
        /**
         * Gets the AccommodationsPutRequestBody_basePricePerNightMember1 property value. Composed type representation for type {@link AccommodationsPutRequestBodyBasePricePerNightMember1}
         * @return a {@link AccommodationsPutRequestBodyBasePricePerNightMember1}
         */
        @jakarta.annotation.Nullable
        public AccommodationsPutRequestBodyBasePricePerNightMember1 getAccommodationsPutRequestBodyBasePricePerNightMember1() {
            return this.accommodationsPutRequestBodyBasePricePerNightMember1;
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
            if (this.getAccommodationsPutRequestBodyBasePricePerNightMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getAccommodationsPutRequestBodyBasePricePerNightMember1());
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
                writer.writeObjectValue(null, this.getAccommodationsPutRequestBodyBasePricePerNightMember1());
            }
        }
        /**
         * Sets the AccommodationsPutRequestBody_basePricePerNightMember1 property value. Composed type representation for type {@link AccommodationsPutRequestBodyBasePricePerNightMember1}
         * @param value Value to set for the AccommodationsPutRequestBody_basePricePerNightMember1 property.
         */
        public void setAccommodationsPutRequestBodyBasePricePerNightMember1(@jakarta.annotation.Nullable final AccommodationsPutRequestBodyBasePricePerNightMember1 value) {
            this.accommodationsPutRequestBodyBasePricePerNightMember1 = value;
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
     * Composed type wrapper for classes {@link AccommodationsPutRequestBodyMaxNightsMember1}, {@link Integer}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class AccommodationsPutRequestBodyMaxNights implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link AccommodationsPutRequestBodyMaxNightsMember1}
         */
        private AccommodationsPutRequestBodyMaxNightsMember1 accommodationsPutRequestBodyMaxNightsMember1;
        /**
         * Composed type representation for type {@link Integer}
         */
        private Integer integer;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link AccommodationsPutRequestBodyMaxNights}
         */
        @jakarta.annotation.Nonnull
        public static AccommodationsPutRequestBodyMaxNights createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final AccommodationsPutRequestBodyMaxNights result = new AccommodationsPutRequestBodyMaxNights();
            if (parseNode.getIntegerValue() != null) {
                result.setInteger(parseNode.getIntegerValue());
            } else {
                result.setAccommodationsPutRequestBodyMaxNightsMember1(new AccommodationsPutRequestBodyMaxNightsMember1());
            }
            return result;
        }
        /**
         * Gets the AccommodationsPutRequestBody_maxNightsMember1 property value. Composed type representation for type {@link AccommodationsPutRequestBodyMaxNightsMember1}
         * @return a {@link AccommodationsPutRequestBodyMaxNightsMember1}
         */
        @jakarta.annotation.Nullable
        public AccommodationsPutRequestBodyMaxNightsMember1 getAccommodationsPutRequestBodyMaxNightsMember1() {
            return this.accommodationsPutRequestBodyMaxNightsMember1;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getAccommodationsPutRequestBodyMaxNightsMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getAccommodationsPutRequestBodyMaxNightsMember1());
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
                writer.writeObjectValue(null, this.getAccommodationsPutRequestBodyMaxNightsMember1());
            }
        }
        /**
         * Sets the AccommodationsPutRequestBody_maxNightsMember1 property value. Composed type representation for type {@link AccommodationsPutRequestBodyMaxNightsMember1}
         * @param value Value to set for the AccommodationsPutRequestBody_maxNightsMember1 property.
         */
        public void setAccommodationsPutRequestBodyMaxNightsMember1(@jakarta.annotation.Nullable final AccommodationsPutRequestBodyMaxNightsMember1 value) {
            this.accommodationsPutRequestBodyMaxNightsMember1 = value;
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
     * Composed type wrapper for classes {@link AccommodationsPutRequestBodyMaxPersonsMember1}, {@link Integer}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class AccommodationsPutRequestBodyMaxPersons implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link AccommodationsPutRequestBodyMaxPersonsMember1}
         */
        private AccommodationsPutRequestBodyMaxPersonsMember1 accommodationsPutRequestBodyMaxPersonsMember1;
        /**
         * Composed type representation for type {@link Integer}
         */
        private Integer integer;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link AccommodationsPutRequestBodyMaxPersons}
         */
        @jakarta.annotation.Nonnull
        public static AccommodationsPutRequestBodyMaxPersons createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final AccommodationsPutRequestBodyMaxPersons result = new AccommodationsPutRequestBodyMaxPersons();
            if (parseNode.getIntegerValue() != null) {
                result.setInteger(parseNode.getIntegerValue());
            } else {
                result.setAccommodationsPutRequestBodyMaxPersonsMember1(new AccommodationsPutRequestBodyMaxPersonsMember1());
            }
            return result;
        }
        /**
         * Gets the AccommodationsPutRequestBody_maxPersonsMember1 property value. Composed type representation for type {@link AccommodationsPutRequestBodyMaxPersonsMember1}
         * @return a {@link AccommodationsPutRequestBodyMaxPersonsMember1}
         */
        @jakarta.annotation.Nullable
        public AccommodationsPutRequestBodyMaxPersonsMember1 getAccommodationsPutRequestBodyMaxPersonsMember1() {
            return this.accommodationsPutRequestBodyMaxPersonsMember1;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getAccommodationsPutRequestBodyMaxPersonsMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getAccommodationsPutRequestBodyMaxPersonsMember1());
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
                writer.writeObjectValue(null, this.getAccommodationsPutRequestBodyMaxPersonsMember1());
            }
        }
        /**
         * Sets the AccommodationsPutRequestBody_maxPersonsMember1 property value. Composed type representation for type {@link AccommodationsPutRequestBodyMaxPersonsMember1}
         * @param value Value to set for the AccommodationsPutRequestBody_maxPersonsMember1 property.
         */
        public void setAccommodationsPutRequestBodyMaxPersonsMember1(@jakarta.annotation.Nullable final AccommodationsPutRequestBodyMaxPersonsMember1 value) {
            this.accommodationsPutRequestBodyMaxPersonsMember1 = value;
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
     * Composed type wrapper for classes {@link AccommodationsPutRequestBodyPublicDescriptionMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class AccommodationsPutRequestBodyPublicDescription implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link AccommodationsPutRequestBodyPublicDescriptionMember1}
         */
        private AccommodationsPutRequestBodyPublicDescriptionMember1 accommodationsPutRequestBodyPublicDescriptionMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link AccommodationsPutRequestBodyPublicDescription}
         */
        @jakarta.annotation.Nonnull
        public static AccommodationsPutRequestBodyPublicDescription createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final AccommodationsPutRequestBodyPublicDescription result = new AccommodationsPutRequestBodyPublicDescription();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setAccommodationsPutRequestBodyPublicDescriptionMember1(new AccommodationsPutRequestBodyPublicDescriptionMember1());
            }
            return result;
        }
        /**
         * Gets the AccommodationsPutRequestBody_publicDescriptionMember1 property value. Composed type representation for type {@link AccommodationsPutRequestBodyPublicDescriptionMember1}
         * @return a {@link AccommodationsPutRequestBodyPublicDescriptionMember1}
         */
        @jakarta.annotation.Nullable
        public AccommodationsPutRequestBodyPublicDescriptionMember1 getAccommodationsPutRequestBodyPublicDescriptionMember1() {
            return this.accommodationsPutRequestBodyPublicDescriptionMember1;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getAccommodationsPutRequestBodyPublicDescriptionMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getAccommodationsPutRequestBodyPublicDescriptionMember1());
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
                writer.writeObjectValue(null, this.getAccommodationsPutRequestBodyPublicDescriptionMember1());
            }
        }
        /**
         * Sets the AccommodationsPutRequestBody_publicDescriptionMember1 property value. Composed type representation for type {@link AccommodationsPutRequestBodyPublicDescriptionMember1}
         * @param value Value to set for the AccommodationsPutRequestBody_publicDescriptionMember1 property.
         */
        public void setAccommodationsPutRequestBodyPublicDescriptionMember1(@jakarta.annotation.Nullable final AccommodationsPutRequestBodyPublicDescriptionMember1 value) {
            this.accommodationsPutRequestBodyPublicDescriptionMember1 = value;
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
