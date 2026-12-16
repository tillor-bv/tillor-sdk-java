package eu.tillor.sdk.generated.orgs.item.addresses.suggestions;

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
public class SuggestionsGetResponseItems implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The address property
     */
    private String address;
    /**
     * The box property
     */
    private SuggestionsGetResponseItemsBox box;
    /**
     * The city property
     */
    private SuggestionsGetResponseItemsCity city;
    /**
     * The countryCode property
     */
    private SuggestionsGetResponseItemsCountryCode countryCode;
    /**
     * The houseNumber property
     */
    private SuggestionsGetResponseItemsHouseNumber houseNumber;
    /**
     * The id property
     */
    private String id;
    /**
     * The street property
     */
    private String street;
    /**
     * The zipCode property
     */
    private SuggestionsGetResponseItemsZipCode zipCode;
    /**
     * Instantiates a new {@link SuggestionsGetResponseItems} and sets the default values.
     */
    public SuggestionsGetResponseItems() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link SuggestionsGetResponseItems}
     */
    @jakarta.annotation.Nonnull
    public static SuggestionsGetResponseItems createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new SuggestionsGetResponseItems();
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
     * Gets the address property value. The address property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getAddress() {
        return this.address;
    }
    /**
     * Gets the box property value. The box property
     * @return a {@link SuggestionsGetResponseItemsBox}
     */
    @jakarta.annotation.Nullable
    public SuggestionsGetResponseItemsBox getBox() {
        return this.box;
    }
    /**
     * Gets the city property value. The city property
     * @return a {@link SuggestionsGetResponseItemsCity}
     */
    @jakarta.annotation.Nullable
    public SuggestionsGetResponseItemsCity getCity() {
        return this.city;
    }
    /**
     * Gets the countryCode property value. The countryCode property
     * @return a {@link SuggestionsGetResponseItemsCountryCode}
     */
    @jakarta.annotation.Nullable
    public SuggestionsGetResponseItemsCountryCode getCountryCode() {
        return this.countryCode;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(8);
        deserializerMap.put("address", (n) -> { this.setAddress(n.getStringValue()); });
        deserializerMap.put("box", (n) -> { this.setBox(n.getObjectValue(SuggestionsGetResponseItemsBox::createFromDiscriminatorValue)); });
        deserializerMap.put("city", (n) -> { this.setCity(n.getObjectValue(SuggestionsGetResponseItemsCity::createFromDiscriminatorValue)); });
        deserializerMap.put("countryCode", (n) -> { this.setCountryCode(n.getObjectValue(SuggestionsGetResponseItemsCountryCode::createFromDiscriminatorValue)); });
        deserializerMap.put("houseNumber", (n) -> { this.setHouseNumber(n.getObjectValue(SuggestionsGetResponseItemsHouseNumber::createFromDiscriminatorValue)); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("street", (n) -> { this.setStreet(n.getStringValue()); });
        deserializerMap.put("zipCode", (n) -> { this.setZipCode(n.getObjectValue(SuggestionsGetResponseItemsZipCode::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the houseNumber property value. The houseNumber property
     * @return a {@link SuggestionsGetResponseItemsHouseNumber}
     */
    @jakarta.annotation.Nullable
    public SuggestionsGetResponseItemsHouseNumber getHouseNumber() {
        return this.houseNumber;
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
     * Gets the street property value. The street property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getStreet() {
        return this.street;
    }
    /**
     * Gets the zipCode property value. The zipCode property
     * @return a {@link SuggestionsGetResponseItemsZipCode}
     */
    @jakarta.annotation.Nullable
    public SuggestionsGetResponseItemsZipCode getZipCode() {
        return this.zipCode;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("address", this.getAddress());
        writer.writeObjectValue("box", this.getBox());
        writer.writeObjectValue("city", this.getCity());
        writer.writeObjectValue("countryCode", this.getCountryCode());
        writer.writeObjectValue("houseNumber", this.getHouseNumber());
        writer.writeStringValue("id", this.getId());
        writer.writeStringValue("street", this.getStreet());
        writer.writeObjectValue("zipCode", this.getZipCode());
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
     * Sets the address property value. The address property
     * @param value Value to set for the address property.
     */
    public void setAddress(@jakarta.annotation.Nullable final String value) {
        this.address = value;
    }
    /**
     * Sets the box property value. The box property
     * @param value Value to set for the box property.
     */
    public void setBox(@jakarta.annotation.Nullable final SuggestionsGetResponseItemsBox value) {
        this.box = value;
    }
    /**
     * Sets the city property value. The city property
     * @param value Value to set for the city property.
     */
    public void setCity(@jakarta.annotation.Nullable final SuggestionsGetResponseItemsCity value) {
        this.city = value;
    }
    /**
     * Sets the countryCode property value. The countryCode property
     * @param value Value to set for the countryCode property.
     */
    public void setCountryCode(@jakarta.annotation.Nullable final SuggestionsGetResponseItemsCountryCode value) {
        this.countryCode = value;
    }
    /**
     * Sets the houseNumber property value. The houseNumber property
     * @param value Value to set for the houseNumber property.
     */
    public void setHouseNumber(@jakarta.annotation.Nullable final SuggestionsGetResponseItemsHouseNumber value) {
        this.houseNumber = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the street property value. The street property
     * @param value Value to set for the street property.
     */
    public void setStreet(@jakarta.annotation.Nullable final String value) {
        this.street = value;
    }
    /**
     * Sets the zipCode property value. The zipCode property
     * @param value Value to set for the zipCode property.
     */
    public void setZipCode(@jakarta.annotation.Nullable final SuggestionsGetResponseItemsZipCode value) {
        this.zipCode = value;
    }
    /**
     * Composed type wrapper for classes {@link String}, {@link SuggestionsGetResponseItemsBoxMember1}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class SuggestionsGetResponseItemsBox implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Composed type representation for type {@link SuggestionsGetResponseItemsBoxMember1}
         */
        private SuggestionsGetResponseItemsBoxMember1 suggestionsGetResponseItemsBoxMember1;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link SuggestionsGetResponseItemsBox}
         */
        @jakarta.annotation.Nonnull
        public static SuggestionsGetResponseItemsBox createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final SuggestionsGetResponseItemsBox result = new SuggestionsGetResponseItemsBox();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setSuggestionsGetResponseItemsBoxMember1(new SuggestionsGetResponseItemsBoxMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getSuggestionsGetResponseItemsBoxMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getSuggestionsGetResponseItemsBoxMember1());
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
         * Gets the suggestionsGetResponse_items_boxMember1 property value. Composed type representation for type {@link SuggestionsGetResponseItemsBoxMember1}
         * @return a {@link SuggestionsGetResponseItemsBoxMember1}
         */
        @jakarta.annotation.Nullable
        public SuggestionsGetResponseItemsBoxMember1 getSuggestionsGetResponseItemsBoxMember1() {
            return this.suggestionsGetResponseItemsBoxMember1;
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
                writer.writeObjectValue(null, this.getSuggestionsGetResponseItemsBoxMember1());
            }
        }
        /**
         * Sets the string property value. Composed type representation for type {@link String}
         * @param value Value to set for the string property.
         */
        public void setString(@jakarta.annotation.Nullable final String value) {
            this.string = value;
        }
        /**
         * Sets the suggestionsGetResponse_items_boxMember1 property value. Composed type representation for type {@link SuggestionsGetResponseItemsBoxMember1}
         * @param value Value to set for the suggestionsGetResponse_items_boxMember1 property.
         */
        public void setSuggestionsGetResponseItemsBoxMember1(@jakarta.annotation.Nullable final SuggestionsGetResponseItemsBoxMember1 value) {
            this.suggestionsGetResponseItemsBoxMember1 = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link String}, {@link SuggestionsGetResponseItemsCityMember1}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class SuggestionsGetResponseItemsCity implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Composed type representation for type {@link SuggestionsGetResponseItemsCityMember1}
         */
        private SuggestionsGetResponseItemsCityMember1 suggestionsGetResponseItemsCityMember1;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link SuggestionsGetResponseItemsCity}
         */
        @jakarta.annotation.Nonnull
        public static SuggestionsGetResponseItemsCity createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final SuggestionsGetResponseItemsCity result = new SuggestionsGetResponseItemsCity();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setSuggestionsGetResponseItemsCityMember1(new SuggestionsGetResponseItemsCityMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getSuggestionsGetResponseItemsCityMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getSuggestionsGetResponseItemsCityMember1());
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
         * Gets the suggestionsGetResponse_items_cityMember1 property value. Composed type representation for type {@link SuggestionsGetResponseItemsCityMember1}
         * @return a {@link SuggestionsGetResponseItemsCityMember1}
         */
        @jakarta.annotation.Nullable
        public SuggestionsGetResponseItemsCityMember1 getSuggestionsGetResponseItemsCityMember1() {
            return this.suggestionsGetResponseItemsCityMember1;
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
                writer.writeObjectValue(null, this.getSuggestionsGetResponseItemsCityMember1());
            }
        }
        /**
         * Sets the string property value. Composed type representation for type {@link String}
         * @param value Value to set for the string property.
         */
        public void setString(@jakarta.annotation.Nullable final String value) {
            this.string = value;
        }
        /**
         * Sets the suggestionsGetResponse_items_cityMember1 property value. Composed type representation for type {@link SuggestionsGetResponseItemsCityMember1}
         * @param value Value to set for the suggestionsGetResponse_items_cityMember1 property.
         */
        public void setSuggestionsGetResponseItemsCityMember1(@jakarta.annotation.Nullable final SuggestionsGetResponseItemsCityMember1 value) {
            this.suggestionsGetResponseItemsCityMember1 = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link String}, {@link SuggestionsGetResponseItemsCountryCodeMember1}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class SuggestionsGetResponseItemsCountryCode implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Composed type representation for type {@link SuggestionsGetResponseItemsCountryCodeMember1}
         */
        private SuggestionsGetResponseItemsCountryCodeMember1 suggestionsGetResponseItemsCountryCodeMember1;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link SuggestionsGetResponseItemsCountryCode}
         */
        @jakarta.annotation.Nonnull
        public static SuggestionsGetResponseItemsCountryCode createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final SuggestionsGetResponseItemsCountryCode result = new SuggestionsGetResponseItemsCountryCode();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setSuggestionsGetResponseItemsCountryCodeMember1(new SuggestionsGetResponseItemsCountryCodeMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getSuggestionsGetResponseItemsCountryCodeMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getSuggestionsGetResponseItemsCountryCodeMember1());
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
         * Gets the suggestionsGetResponse_items_countryCodeMember1 property value. Composed type representation for type {@link SuggestionsGetResponseItemsCountryCodeMember1}
         * @return a {@link SuggestionsGetResponseItemsCountryCodeMember1}
         */
        @jakarta.annotation.Nullable
        public SuggestionsGetResponseItemsCountryCodeMember1 getSuggestionsGetResponseItemsCountryCodeMember1() {
            return this.suggestionsGetResponseItemsCountryCodeMember1;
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
                writer.writeObjectValue(null, this.getSuggestionsGetResponseItemsCountryCodeMember1());
            }
        }
        /**
         * Sets the string property value. Composed type representation for type {@link String}
         * @param value Value to set for the string property.
         */
        public void setString(@jakarta.annotation.Nullable final String value) {
            this.string = value;
        }
        /**
         * Sets the suggestionsGetResponse_items_countryCodeMember1 property value. Composed type representation for type {@link SuggestionsGetResponseItemsCountryCodeMember1}
         * @param value Value to set for the suggestionsGetResponse_items_countryCodeMember1 property.
         */
        public void setSuggestionsGetResponseItemsCountryCodeMember1(@jakarta.annotation.Nullable final SuggestionsGetResponseItemsCountryCodeMember1 value) {
            this.suggestionsGetResponseItemsCountryCodeMember1 = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link String}, {@link SuggestionsGetResponseItemsHouseNumberMember1}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class SuggestionsGetResponseItemsHouseNumber implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Composed type representation for type {@link SuggestionsGetResponseItemsHouseNumberMember1}
         */
        private SuggestionsGetResponseItemsHouseNumberMember1 suggestionsGetResponseItemsHouseNumberMember1;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link SuggestionsGetResponseItemsHouseNumber}
         */
        @jakarta.annotation.Nonnull
        public static SuggestionsGetResponseItemsHouseNumber createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final SuggestionsGetResponseItemsHouseNumber result = new SuggestionsGetResponseItemsHouseNumber();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setSuggestionsGetResponseItemsHouseNumberMember1(new SuggestionsGetResponseItemsHouseNumberMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getSuggestionsGetResponseItemsHouseNumberMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getSuggestionsGetResponseItemsHouseNumberMember1());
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
         * Gets the suggestionsGetResponse_items_houseNumberMember1 property value. Composed type representation for type {@link SuggestionsGetResponseItemsHouseNumberMember1}
         * @return a {@link SuggestionsGetResponseItemsHouseNumberMember1}
         */
        @jakarta.annotation.Nullable
        public SuggestionsGetResponseItemsHouseNumberMember1 getSuggestionsGetResponseItemsHouseNumberMember1() {
            return this.suggestionsGetResponseItemsHouseNumberMember1;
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
                writer.writeObjectValue(null, this.getSuggestionsGetResponseItemsHouseNumberMember1());
            }
        }
        /**
         * Sets the string property value. Composed type representation for type {@link String}
         * @param value Value to set for the string property.
         */
        public void setString(@jakarta.annotation.Nullable final String value) {
            this.string = value;
        }
        /**
         * Sets the suggestionsGetResponse_items_houseNumberMember1 property value. Composed type representation for type {@link SuggestionsGetResponseItemsHouseNumberMember1}
         * @param value Value to set for the suggestionsGetResponse_items_houseNumberMember1 property.
         */
        public void setSuggestionsGetResponseItemsHouseNumberMember1(@jakarta.annotation.Nullable final SuggestionsGetResponseItemsHouseNumberMember1 value) {
            this.suggestionsGetResponseItemsHouseNumberMember1 = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link String}, {@link SuggestionsGetResponseItemsZipCodeMember1}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class SuggestionsGetResponseItemsZipCode implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Composed type representation for type {@link SuggestionsGetResponseItemsZipCodeMember1}
         */
        private SuggestionsGetResponseItemsZipCodeMember1 suggestionsGetResponseItemsZipCodeMember1;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link SuggestionsGetResponseItemsZipCode}
         */
        @jakarta.annotation.Nonnull
        public static SuggestionsGetResponseItemsZipCode createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final SuggestionsGetResponseItemsZipCode result = new SuggestionsGetResponseItemsZipCode();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setSuggestionsGetResponseItemsZipCodeMember1(new SuggestionsGetResponseItemsZipCodeMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getSuggestionsGetResponseItemsZipCodeMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getSuggestionsGetResponseItemsZipCodeMember1());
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
         * Gets the suggestionsGetResponse_items_zipCodeMember1 property value. Composed type representation for type {@link SuggestionsGetResponseItemsZipCodeMember1}
         * @return a {@link SuggestionsGetResponseItemsZipCodeMember1}
         */
        @jakarta.annotation.Nullable
        public SuggestionsGetResponseItemsZipCodeMember1 getSuggestionsGetResponseItemsZipCodeMember1() {
            return this.suggestionsGetResponseItemsZipCodeMember1;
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
                writer.writeObjectValue(null, this.getSuggestionsGetResponseItemsZipCodeMember1());
            }
        }
        /**
         * Sets the string property value. Composed type representation for type {@link String}
         * @param value Value to set for the string property.
         */
        public void setString(@jakarta.annotation.Nullable final String value) {
            this.string = value;
        }
        /**
         * Sets the suggestionsGetResponse_items_zipCodeMember1 property value. Composed type representation for type {@link SuggestionsGetResponseItemsZipCodeMember1}
         * @param value Value to set for the suggestionsGetResponse_items_zipCodeMember1 property.
         */
        public void setSuggestionsGetResponseItemsZipCodeMember1(@jakarta.annotation.Nullable final SuggestionsGetResponseItemsZipCodeMember1 value) {
            this.suggestionsGetResponseItemsZipCodeMember1 = value;
        }
    }
}
