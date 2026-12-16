package eu.tillor.sdk.generated.orgs.item.organization.assets.item;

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
public class WithKindPostResponse implements AdditionalDataHolder, Parsable {
    /**
     * The accountantEmails property
     */
    private java.util.List<String> accountantEmails;
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The address property
     */
    private WithKindPostResponseAddress address;
    /**
     * The backgroundImage property
     */
    private WithKindPostResponseBackgroundImage backgroundImage;
    /**
     * The bic property
     */
    private WithKindPostResponseBic bic;
    /**
     * The city property
     */
    private WithKindPostResponseCity city;
    /**
     * The country property
     */
    private String country;
    /**
     * The currency property
     */
    private String currency;
    /**
     * The email property
     */
    private WithKindPostResponseEmail email;
    /**
     * The iban property
     */
    private WithKindPostResponseIban iban;
    /**
     * The id property
     */
    private String id;
    /**
     * The legalForm property
     */
    private WithKindPostResponseLegalForm legalForm;
    /**
     * The legalName property
     */
    private WithKindPostResponseLegalName legalName;
    /**
     * The locale property
     */
    private String locale;
    /**
     * The logo property
     */
    private WithKindPostResponseLogo logo;
    /**
     * The maintenanceMode property
     */
    private Boolean maintenanceMode;
    /**
     * The name property
     */
    private String name;
    /**
     * The phone property
     */
    private WithKindPostResponsePhone phone;
    /**
     * The supportEmail property
     */
    private WithKindPostResponseSupportEmail supportEmail;
    /**
     * The vatNumber property
     */
    private WithKindPostResponseVatNumber vatNumber;
    /**
     * The website property
     */
    private WithKindPostResponseWebsite website;
    /**
     * The zipCode property
     */
    private WithKindPostResponseZipCode zipCode;
    /**
     * Instantiates a new {@link WithKindPostResponse} and sets the default values.
     */
    public WithKindPostResponse() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link WithKindPostResponse}
     */
    @jakarta.annotation.Nonnull
    public static WithKindPostResponse createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new WithKindPostResponse();
    }
    /**
     * Gets the accountantEmails property value. The accountantEmails property
     * @return a {@link java.util.List<String>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<String> getAccountantEmails() {
        return this.accountantEmails;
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
     * @return a {@link WithKindPostResponseAddress}
     */
    @jakarta.annotation.Nullable
    public WithKindPostResponseAddress getAddress() {
        return this.address;
    }
    /**
     * Gets the backgroundImage property value. The backgroundImage property
     * @return a {@link WithKindPostResponseBackgroundImage}
     */
    @jakarta.annotation.Nullable
    public WithKindPostResponseBackgroundImage getBackgroundImage() {
        return this.backgroundImage;
    }
    /**
     * Gets the bic property value. The bic property
     * @return a {@link WithKindPostResponseBic}
     */
    @jakarta.annotation.Nullable
    public WithKindPostResponseBic getBic() {
        return this.bic;
    }
    /**
     * Gets the city property value. The city property
     * @return a {@link WithKindPostResponseCity}
     */
    @jakarta.annotation.Nullable
    public WithKindPostResponseCity getCity() {
        return this.city;
    }
    /**
     * Gets the country property value. The country property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCountry() {
        return this.country;
    }
    /**
     * Gets the currency property value. The currency property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCurrency() {
        return this.currency;
    }
    /**
     * Gets the email property value. The email property
     * @return a {@link WithKindPostResponseEmail}
     */
    @jakarta.annotation.Nullable
    public WithKindPostResponseEmail getEmail() {
        return this.email;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(21);
        deserializerMap.put("accountantEmails", (n) -> { this.setAccountantEmails(n.getCollectionOfPrimitiveValues(String.class)); });
        deserializerMap.put("address", (n) -> { this.setAddress(n.getObjectValue(WithKindPostResponseAddress::createFromDiscriminatorValue)); });
        deserializerMap.put("backgroundImage", (n) -> { this.setBackgroundImage(n.getObjectValue(WithKindPostResponseBackgroundImage::createFromDiscriminatorValue)); });
        deserializerMap.put("bic", (n) -> { this.setBic(n.getObjectValue(WithKindPostResponseBic::createFromDiscriminatorValue)); });
        deserializerMap.put("city", (n) -> { this.setCity(n.getObjectValue(WithKindPostResponseCity::createFromDiscriminatorValue)); });
        deserializerMap.put("country", (n) -> { this.setCountry(n.getStringValue()); });
        deserializerMap.put("currency", (n) -> { this.setCurrency(n.getStringValue()); });
        deserializerMap.put("email", (n) -> { this.setEmail(n.getObjectValue(WithKindPostResponseEmail::createFromDiscriminatorValue)); });
        deserializerMap.put("iban", (n) -> { this.setIban(n.getObjectValue(WithKindPostResponseIban::createFromDiscriminatorValue)); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("legalForm", (n) -> { this.setLegalForm(n.getObjectValue(WithKindPostResponseLegalForm::createFromDiscriminatorValue)); });
        deserializerMap.put("legalName", (n) -> { this.setLegalName(n.getObjectValue(WithKindPostResponseLegalName::createFromDiscriminatorValue)); });
        deserializerMap.put("locale", (n) -> { this.setLocale(n.getStringValue()); });
        deserializerMap.put("logo", (n) -> { this.setLogo(n.getObjectValue(WithKindPostResponseLogo::createFromDiscriminatorValue)); });
        deserializerMap.put("maintenanceMode", (n) -> { this.setMaintenanceMode(n.getBooleanValue()); });
        deserializerMap.put("name", (n) -> { this.setName(n.getStringValue()); });
        deserializerMap.put("phone", (n) -> { this.setPhone(n.getObjectValue(WithKindPostResponsePhone::createFromDiscriminatorValue)); });
        deserializerMap.put("supportEmail", (n) -> { this.setSupportEmail(n.getObjectValue(WithKindPostResponseSupportEmail::createFromDiscriminatorValue)); });
        deserializerMap.put("vatNumber", (n) -> { this.setVatNumber(n.getObjectValue(WithKindPostResponseVatNumber::createFromDiscriminatorValue)); });
        deserializerMap.put("website", (n) -> { this.setWebsite(n.getObjectValue(WithKindPostResponseWebsite::createFromDiscriminatorValue)); });
        deserializerMap.put("zipCode", (n) -> { this.setZipCode(n.getObjectValue(WithKindPostResponseZipCode::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the iban property value. The iban property
     * @return a {@link WithKindPostResponseIban}
     */
    @jakarta.annotation.Nullable
    public WithKindPostResponseIban getIban() {
        return this.iban;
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
     * Gets the legalForm property value. The legalForm property
     * @return a {@link WithKindPostResponseLegalForm}
     */
    @jakarta.annotation.Nullable
    public WithKindPostResponseLegalForm getLegalForm() {
        return this.legalForm;
    }
    /**
     * Gets the legalName property value. The legalName property
     * @return a {@link WithKindPostResponseLegalName}
     */
    @jakarta.annotation.Nullable
    public WithKindPostResponseLegalName getLegalName() {
        return this.legalName;
    }
    /**
     * Gets the locale property value. The locale property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getLocale() {
        return this.locale;
    }
    /**
     * Gets the logo property value. The logo property
     * @return a {@link WithKindPostResponseLogo}
     */
    @jakarta.annotation.Nullable
    public WithKindPostResponseLogo getLogo() {
        return this.logo;
    }
    /**
     * Gets the maintenanceMode property value. The maintenanceMode property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getMaintenanceMode() {
        return this.maintenanceMode;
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
     * Gets the phone property value. The phone property
     * @return a {@link WithKindPostResponsePhone}
     */
    @jakarta.annotation.Nullable
    public WithKindPostResponsePhone getPhone() {
        return this.phone;
    }
    /**
     * Gets the supportEmail property value. The supportEmail property
     * @return a {@link WithKindPostResponseSupportEmail}
     */
    @jakarta.annotation.Nullable
    public WithKindPostResponseSupportEmail getSupportEmail() {
        return this.supportEmail;
    }
    /**
     * Gets the vatNumber property value. The vatNumber property
     * @return a {@link WithKindPostResponseVatNumber}
     */
    @jakarta.annotation.Nullable
    public WithKindPostResponseVatNumber getVatNumber() {
        return this.vatNumber;
    }
    /**
     * Gets the website property value. The website property
     * @return a {@link WithKindPostResponseWebsite}
     */
    @jakarta.annotation.Nullable
    public WithKindPostResponseWebsite getWebsite() {
        return this.website;
    }
    /**
     * Gets the zipCode property value. The zipCode property
     * @return a {@link WithKindPostResponseZipCode}
     */
    @jakarta.annotation.Nullable
    public WithKindPostResponseZipCode getZipCode() {
        return this.zipCode;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeCollectionOfPrimitiveValues("accountantEmails", this.getAccountantEmails());
        writer.writeObjectValue("address", this.getAddress());
        writer.writeObjectValue("backgroundImage", this.getBackgroundImage());
        writer.writeObjectValue("bic", this.getBic());
        writer.writeObjectValue("city", this.getCity());
        writer.writeStringValue("country", this.getCountry());
        writer.writeStringValue("currency", this.getCurrency());
        writer.writeObjectValue("email", this.getEmail());
        writer.writeObjectValue("iban", this.getIban());
        writer.writeStringValue("id", this.getId());
        writer.writeObjectValue("legalForm", this.getLegalForm());
        writer.writeObjectValue("legalName", this.getLegalName());
        writer.writeStringValue("locale", this.getLocale());
        writer.writeObjectValue("logo", this.getLogo());
        writer.writeBooleanValue("maintenanceMode", this.getMaintenanceMode());
        writer.writeStringValue("name", this.getName());
        writer.writeObjectValue("phone", this.getPhone());
        writer.writeObjectValue("supportEmail", this.getSupportEmail());
        writer.writeObjectValue("vatNumber", this.getVatNumber());
        writer.writeObjectValue("website", this.getWebsite());
        writer.writeObjectValue("zipCode", this.getZipCode());
        writer.writeAdditionalData(eu.tillor.sdk.internal.Json.nodeValues(this.getAdditionalData()));
    }
    /**
     * Sets the accountantEmails property value. The accountantEmails property
     * @param value Value to set for the accountantEmails property.
     */
    public void setAccountantEmails(@jakarta.annotation.Nullable final java.util.List<String> value) {
        this.accountantEmails = value;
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
    public void setAddress(@jakarta.annotation.Nullable final WithKindPostResponseAddress value) {
        this.address = value;
    }
    /**
     * Sets the backgroundImage property value. The backgroundImage property
     * @param value Value to set for the backgroundImage property.
     */
    public void setBackgroundImage(@jakarta.annotation.Nullable final WithKindPostResponseBackgroundImage value) {
        this.backgroundImage = value;
    }
    /**
     * Sets the bic property value. The bic property
     * @param value Value to set for the bic property.
     */
    public void setBic(@jakarta.annotation.Nullable final WithKindPostResponseBic value) {
        this.bic = value;
    }
    /**
     * Sets the city property value. The city property
     * @param value Value to set for the city property.
     */
    public void setCity(@jakarta.annotation.Nullable final WithKindPostResponseCity value) {
        this.city = value;
    }
    /**
     * Sets the country property value. The country property
     * @param value Value to set for the country property.
     */
    public void setCountry(@jakarta.annotation.Nullable final String value) {
        this.country = value;
    }
    /**
     * Sets the currency property value. The currency property
     * @param value Value to set for the currency property.
     */
    public void setCurrency(@jakarta.annotation.Nullable final String value) {
        this.currency = value;
    }
    /**
     * Sets the email property value. The email property
     * @param value Value to set for the email property.
     */
    public void setEmail(@jakarta.annotation.Nullable final WithKindPostResponseEmail value) {
        this.email = value;
    }
    /**
     * Sets the iban property value. The iban property
     * @param value Value to set for the iban property.
     */
    public void setIban(@jakarta.annotation.Nullable final WithKindPostResponseIban value) {
        this.iban = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the legalForm property value. The legalForm property
     * @param value Value to set for the legalForm property.
     */
    public void setLegalForm(@jakarta.annotation.Nullable final WithKindPostResponseLegalForm value) {
        this.legalForm = value;
    }
    /**
     * Sets the legalName property value. The legalName property
     * @param value Value to set for the legalName property.
     */
    public void setLegalName(@jakarta.annotation.Nullable final WithKindPostResponseLegalName value) {
        this.legalName = value;
    }
    /**
     * Sets the locale property value. The locale property
     * @param value Value to set for the locale property.
     */
    public void setLocale(@jakarta.annotation.Nullable final String value) {
        this.locale = value;
    }
    /**
     * Sets the logo property value. The logo property
     * @param value Value to set for the logo property.
     */
    public void setLogo(@jakarta.annotation.Nullable final WithKindPostResponseLogo value) {
        this.logo = value;
    }
    /**
     * Sets the maintenanceMode property value. The maintenanceMode property
     * @param value Value to set for the maintenanceMode property.
     */
    public void setMaintenanceMode(@jakarta.annotation.Nullable final Boolean value) {
        this.maintenanceMode = value;
    }
    /**
     * Sets the name property value. The name property
     * @param value Value to set for the name property.
     */
    public void setName(@jakarta.annotation.Nullable final String value) {
        this.name = value;
    }
    /**
     * Sets the phone property value. The phone property
     * @param value Value to set for the phone property.
     */
    public void setPhone(@jakarta.annotation.Nullable final WithKindPostResponsePhone value) {
        this.phone = value;
    }
    /**
     * Sets the supportEmail property value. The supportEmail property
     * @param value Value to set for the supportEmail property.
     */
    public void setSupportEmail(@jakarta.annotation.Nullable final WithKindPostResponseSupportEmail value) {
        this.supportEmail = value;
    }
    /**
     * Sets the vatNumber property value. The vatNumber property
     * @param value Value to set for the vatNumber property.
     */
    public void setVatNumber(@jakarta.annotation.Nullable final WithKindPostResponseVatNumber value) {
        this.vatNumber = value;
    }
    /**
     * Sets the website property value. The website property
     * @param value Value to set for the website property.
     */
    public void setWebsite(@jakarta.annotation.Nullable final WithKindPostResponseWebsite value) {
        this.website = value;
    }
    /**
     * Sets the zipCode property value. The zipCode property
     * @param value Value to set for the zipCode property.
     */
    public void setZipCode(@jakarta.annotation.Nullable final WithKindPostResponseZipCode value) {
        this.zipCode = value;
    }
    /**
     * Composed type wrapper for classes {@link String}, {@link WithKindPostResponseAddressMember1}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class WithKindPostResponseAddress implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Composed type representation for type {@link WithKindPostResponseAddressMember1}
         */
        private WithKindPostResponseAddressMember1 withKindPostResponseAddressMember1;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link WithKindPostResponseAddress}
         */
        @jakarta.annotation.Nonnull
        public static WithKindPostResponseAddress createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final WithKindPostResponseAddress result = new WithKindPostResponseAddress();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setWithKindPostResponseAddressMember1(new WithKindPostResponseAddressMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getWithKindPostResponseAddressMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getWithKindPostResponseAddressMember1());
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
         * Gets the WithKindPostResponse_addressMember1 property value. Composed type representation for type {@link WithKindPostResponseAddressMember1}
         * @return a {@link WithKindPostResponseAddressMember1}
         */
        @jakarta.annotation.Nullable
        public WithKindPostResponseAddressMember1 getWithKindPostResponseAddressMember1() {
            return this.withKindPostResponseAddressMember1;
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
                writer.writeObjectValue(null, this.getWithKindPostResponseAddressMember1());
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
         * Sets the WithKindPostResponse_addressMember1 property value. Composed type representation for type {@link WithKindPostResponseAddressMember1}
         * @param value Value to set for the WithKindPostResponse_addressMember1 property.
         */
        public void setWithKindPostResponseAddressMember1(@jakarta.annotation.Nullable final WithKindPostResponseAddressMember1 value) {
            this.withKindPostResponseAddressMember1 = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link String}, {@link WithKindPostResponseBackgroundImageMember1}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class WithKindPostResponseBackgroundImage implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Composed type representation for type {@link WithKindPostResponseBackgroundImageMember1}
         */
        private WithKindPostResponseBackgroundImageMember1 withKindPostResponseBackgroundImageMember1;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link WithKindPostResponseBackgroundImage}
         */
        @jakarta.annotation.Nonnull
        public static WithKindPostResponseBackgroundImage createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final WithKindPostResponseBackgroundImage result = new WithKindPostResponseBackgroundImage();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setWithKindPostResponseBackgroundImageMember1(new WithKindPostResponseBackgroundImageMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getWithKindPostResponseBackgroundImageMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getWithKindPostResponseBackgroundImageMember1());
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
         * Gets the WithKindPostResponse_backgroundImageMember1 property value. Composed type representation for type {@link WithKindPostResponseBackgroundImageMember1}
         * @return a {@link WithKindPostResponseBackgroundImageMember1}
         */
        @jakarta.annotation.Nullable
        public WithKindPostResponseBackgroundImageMember1 getWithKindPostResponseBackgroundImageMember1() {
            return this.withKindPostResponseBackgroundImageMember1;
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
                writer.writeObjectValue(null, this.getWithKindPostResponseBackgroundImageMember1());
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
         * Sets the WithKindPostResponse_backgroundImageMember1 property value. Composed type representation for type {@link WithKindPostResponseBackgroundImageMember1}
         * @param value Value to set for the WithKindPostResponse_backgroundImageMember1 property.
         */
        public void setWithKindPostResponseBackgroundImageMember1(@jakarta.annotation.Nullable final WithKindPostResponseBackgroundImageMember1 value) {
            this.withKindPostResponseBackgroundImageMember1 = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link String}, {@link WithKindPostResponseBicMember1}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class WithKindPostResponseBic implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Composed type representation for type {@link WithKindPostResponseBicMember1}
         */
        private WithKindPostResponseBicMember1 withKindPostResponseBicMember1;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link WithKindPostResponseBic}
         */
        @jakarta.annotation.Nonnull
        public static WithKindPostResponseBic createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final WithKindPostResponseBic result = new WithKindPostResponseBic();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setWithKindPostResponseBicMember1(new WithKindPostResponseBicMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getWithKindPostResponseBicMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getWithKindPostResponseBicMember1());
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
         * Gets the WithKindPostResponse_bicMember1 property value. Composed type representation for type {@link WithKindPostResponseBicMember1}
         * @return a {@link WithKindPostResponseBicMember1}
         */
        @jakarta.annotation.Nullable
        public WithKindPostResponseBicMember1 getWithKindPostResponseBicMember1() {
            return this.withKindPostResponseBicMember1;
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
                writer.writeObjectValue(null, this.getWithKindPostResponseBicMember1());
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
         * Sets the WithKindPostResponse_bicMember1 property value. Composed type representation for type {@link WithKindPostResponseBicMember1}
         * @param value Value to set for the WithKindPostResponse_bicMember1 property.
         */
        public void setWithKindPostResponseBicMember1(@jakarta.annotation.Nullable final WithKindPostResponseBicMember1 value) {
            this.withKindPostResponseBicMember1 = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link String}, {@link WithKindPostResponseCityMember1}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class WithKindPostResponseCity implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Composed type representation for type {@link WithKindPostResponseCityMember1}
         */
        private WithKindPostResponseCityMember1 withKindPostResponseCityMember1;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link WithKindPostResponseCity}
         */
        @jakarta.annotation.Nonnull
        public static WithKindPostResponseCity createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final WithKindPostResponseCity result = new WithKindPostResponseCity();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setWithKindPostResponseCityMember1(new WithKindPostResponseCityMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getWithKindPostResponseCityMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getWithKindPostResponseCityMember1());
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
         * Gets the WithKindPostResponse_cityMember1 property value. Composed type representation for type {@link WithKindPostResponseCityMember1}
         * @return a {@link WithKindPostResponseCityMember1}
         */
        @jakarta.annotation.Nullable
        public WithKindPostResponseCityMember1 getWithKindPostResponseCityMember1() {
            return this.withKindPostResponseCityMember1;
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
                writer.writeObjectValue(null, this.getWithKindPostResponseCityMember1());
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
         * Sets the WithKindPostResponse_cityMember1 property value. Composed type representation for type {@link WithKindPostResponseCityMember1}
         * @param value Value to set for the WithKindPostResponse_cityMember1 property.
         */
        public void setWithKindPostResponseCityMember1(@jakarta.annotation.Nullable final WithKindPostResponseCityMember1 value) {
            this.withKindPostResponseCityMember1 = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link String}, {@link WithKindPostResponseEmailMember1}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class WithKindPostResponseEmail implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Composed type representation for type {@link WithKindPostResponseEmailMember1}
         */
        private WithKindPostResponseEmailMember1 withKindPostResponseEmailMember1;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link WithKindPostResponseEmail}
         */
        @jakarta.annotation.Nonnull
        public static WithKindPostResponseEmail createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final WithKindPostResponseEmail result = new WithKindPostResponseEmail();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setWithKindPostResponseEmailMember1(new WithKindPostResponseEmailMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getWithKindPostResponseEmailMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getWithKindPostResponseEmailMember1());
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
         * Gets the WithKindPostResponse_emailMember1 property value. Composed type representation for type {@link WithKindPostResponseEmailMember1}
         * @return a {@link WithKindPostResponseEmailMember1}
         */
        @jakarta.annotation.Nullable
        public WithKindPostResponseEmailMember1 getWithKindPostResponseEmailMember1() {
            return this.withKindPostResponseEmailMember1;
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
                writer.writeObjectValue(null, this.getWithKindPostResponseEmailMember1());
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
         * Sets the WithKindPostResponse_emailMember1 property value. Composed type representation for type {@link WithKindPostResponseEmailMember1}
         * @param value Value to set for the WithKindPostResponse_emailMember1 property.
         */
        public void setWithKindPostResponseEmailMember1(@jakarta.annotation.Nullable final WithKindPostResponseEmailMember1 value) {
            this.withKindPostResponseEmailMember1 = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link String}, {@link WithKindPostResponseIbanMember1}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class WithKindPostResponseIban implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Composed type representation for type {@link WithKindPostResponseIbanMember1}
         */
        private WithKindPostResponseIbanMember1 withKindPostResponseIbanMember1;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link WithKindPostResponseIban}
         */
        @jakarta.annotation.Nonnull
        public static WithKindPostResponseIban createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final WithKindPostResponseIban result = new WithKindPostResponseIban();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setWithKindPostResponseIbanMember1(new WithKindPostResponseIbanMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getWithKindPostResponseIbanMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getWithKindPostResponseIbanMember1());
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
         * Gets the WithKindPostResponse_ibanMember1 property value. Composed type representation for type {@link WithKindPostResponseIbanMember1}
         * @return a {@link WithKindPostResponseIbanMember1}
         */
        @jakarta.annotation.Nullable
        public WithKindPostResponseIbanMember1 getWithKindPostResponseIbanMember1() {
            return this.withKindPostResponseIbanMember1;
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
                writer.writeObjectValue(null, this.getWithKindPostResponseIbanMember1());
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
         * Sets the WithKindPostResponse_ibanMember1 property value. Composed type representation for type {@link WithKindPostResponseIbanMember1}
         * @param value Value to set for the WithKindPostResponse_ibanMember1 property.
         */
        public void setWithKindPostResponseIbanMember1(@jakarta.annotation.Nullable final WithKindPostResponseIbanMember1 value) {
            this.withKindPostResponseIbanMember1 = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link String}, {@link WithKindPostResponseLegalFormMember1}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class WithKindPostResponseLegalForm implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Composed type representation for type {@link WithKindPostResponseLegalFormMember1}
         */
        private WithKindPostResponseLegalFormMember1 withKindPostResponseLegalFormMember1;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link WithKindPostResponseLegalForm}
         */
        @jakarta.annotation.Nonnull
        public static WithKindPostResponseLegalForm createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final WithKindPostResponseLegalForm result = new WithKindPostResponseLegalForm();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setWithKindPostResponseLegalFormMember1(new WithKindPostResponseLegalFormMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getWithKindPostResponseLegalFormMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getWithKindPostResponseLegalFormMember1());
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
         * Gets the WithKindPostResponse_legalFormMember1 property value. Composed type representation for type {@link WithKindPostResponseLegalFormMember1}
         * @return a {@link WithKindPostResponseLegalFormMember1}
         */
        @jakarta.annotation.Nullable
        public WithKindPostResponseLegalFormMember1 getWithKindPostResponseLegalFormMember1() {
            return this.withKindPostResponseLegalFormMember1;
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
                writer.writeObjectValue(null, this.getWithKindPostResponseLegalFormMember1());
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
         * Sets the WithKindPostResponse_legalFormMember1 property value. Composed type representation for type {@link WithKindPostResponseLegalFormMember1}
         * @param value Value to set for the WithKindPostResponse_legalFormMember1 property.
         */
        public void setWithKindPostResponseLegalFormMember1(@jakarta.annotation.Nullable final WithKindPostResponseLegalFormMember1 value) {
            this.withKindPostResponseLegalFormMember1 = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link String}, {@link WithKindPostResponseLegalNameMember1}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class WithKindPostResponseLegalName implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Composed type representation for type {@link WithKindPostResponseLegalNameMember1}
         */
        private WithKindPostResponseLegalNameMember1 withKindPostResponseLegalNameMember1;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link WithKindPostResponseLegalName}
         */
        @jakarta.annotation.Nonnull
        public static WithKindPostResponseLegalName createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final WithKindPostResponseLegalName result = new WithKindPostResponseLegalName();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setWithKindPostResponseLegalNameMember1(new WithKindPostResponseLegalNameMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getWithKindPostResponseLegalNameMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getWithKindPostResponseLegalNameMember1());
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
         * Gets the WithKindPostResponse_legalNameMember1 property value. Composed type representation for type {@link WithKindPostResponseLegalNameMember1}
         * @return a {@link WithKindPostResponseLegalNameMember1}
         */
        @jakarta.annotation.Nullable
        public WithKindPostResponseLegalNameMember1 getWithKindPostResponseLegalNameMember1() {
            return this.withKindPostResponseLegalNameMember1;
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
                writer.writeObjectValue(null, this.getWithKindPostResponseLegalNameMember1());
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
         * Sets the WithKindPostResponse_legalNameMember1 property value. Composed type representation for type {@link WithKindPostResponseLegalNameMember1}
         * @param value Value to set for the WithKindPostResponse_legalNameMember1 property.
         */
        public void setWithKindPostResponseLegalNameMember1(@jakarta.annotation.Nullable final WithKindPostResponseLegalNameMember1 value) {
            this.withKindPostResponseLegalNameMember1 = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link String}, {@link WithKindPostResponseLogoMember1}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class WithKindPostResponseLogo implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Composed type representation for type {@link WithKindPostResponseLogoMember1}
         */
        private WithKindPostResponseLogoMember1 withKindPostResponseLogoMember1;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link WithKindPostResponseLogo}
         */
        @jakarta.annotation.Nonnull
        public static WithKindPostResponseLogo createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final WithKindPostResponseLogo result = new WithKindPostResponseLogo();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setWithKindPostResponseLogoMember1(new WithKindPostResponseLogoMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getWithKindPostResponseLogoMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getWithKindPostResponseLogoMember1());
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
         * Gets the WithKindPostResponse_logoMember1 property value. Composed type representation for type {@link WithKindPostResponseLogoMember1}
         * @return a {@link WithKindPostResponseLogoMember1}
         */
        @jakarta.annotation.Nullable
        public WithKindPostResponseLogoMember1 getWithKindPostResponseLogoMember1() {
            return this.withKindPostResponseLogoMember1;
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
                writer.writeObjectValue(null, this.getWithKindPostResponseLogoMember1());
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
         * Sets the WithKindPostResponse_logoMember1 property value. Composed type representation for type {@link WithKindPostResponseLogoMember1}
         * @param value Value to set for the WithKindPostResponse_logoMember1 property.
         */
        public void setWithKindPostResponseLogoMember1(@jakarta.annotation.Nullable final WithKindPostResponseLogoMember1 value) {
            this.withKindPostResponseLogoMember1 = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link String}, {@link WithKindPostResponsePhoneMember1}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class WithKindPostResponsePhone implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Composed type representation for type {@link WithKindPostResponsePhoneMember1}
         */
        private WithKindPostResponsePhoneMember1 withKindPostResponsePhoneMember1;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link WithKindPostResponsePhone}
         */
        @jakarta.annotation.Nonnull
        public static WithKindPostResponsePhone createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final WithKindPostResponsePhone result = new WithKindPostResponsePhone();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setWithKindPostResponsePhoneMember1(new WithKindPostResponsePhoneMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getWithKindPostResponsePhoneMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getWithKindPostResponsePhoneMember1());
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
         * Gets the WithKindPostResponse_phoneMember1 property value. Composed type representation for type {@link WithKindPostResponsePhoneMember1}
         * @return a {@link WithKindPostResponsePhoneMember1}
         */
        @jakarta.annotation.Nullable
        public WithKindPostResponsePhoneMember1 getWithKindPostResponsePhoneMember1() {
            return this.withKindPostResponsePhoneMember1;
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
                writer.writeObjectValue(null, this.getWithKindPostResponsePhoneMember1());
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
         * Sets the WithKindPostResponse_phoneMember1 property value. Composed type representation for type {@link WithKindPostResponsePhoneMember1}
         * @param value Value to set for the WithKindPostResponse_phoneMember1 property.
         */
        public void setWithKindPostResponsePhoneMember1(@jakarta.annotation.Nullable final WithKindPostResponsePhoneMember1 value) {
            this.withKindPostResponsePhoneMember1 = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link String}, {@link WithKindPostResponseSupportEmailMember1}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class WithKindPostResponseSupportEmail implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Composed type representation for type {@link WithKindPostResponseSupportEmailMember1}
         */
        private WithKindPostResponseSupportEmailMember1 withKindPostResponseSupportEmailMember1;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link WithKindPostResponseSupportEmail}
         */
        @jakarta.annotation.Nonnull
        public static WithKindPostResponseSupportEmail createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final WithKindPostResponseSupportEmail result = new WithKindPostResponseSupportEmail();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setWithKindPostResponseSupportEmailMember1(new WithKindPostResponseSupportEmailMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getWithKindPostResponseSupportEmailMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getWithKindPostResponseSupportEmailMember1());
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
         * Gets the WithKindPostResponse_supportEmailMember1 property value. Composed type representation for type {@link WithKindPostResponseSupportEmailMember1}
         * @return a {@link WithKindPostResponseSupportEmailMember1}
         */
        @jakarta.annotation.Nullable
        public WithKindPostResponseSupportEmailMember1 getWithKindPostResponseSupportEmailMember1() {
            return this.withKindPostResponseSupportEmailMember1;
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
                writer.writeObjectValue(null, this.getWithKindPostResponseSupportEmailMember1());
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
         * Sets the WithKindPostResponse_supportEmailMember1 property value. Composed type representation for type {@link WithKindPostResponseSupportEmailMember1}
         * @param value Value to set for the WithKindPostResponse_supportEmailMember1 property.
         */
        public void setWithKindPostResponseSupportEmailMember1(@jakarta.annotation.Nullable final WithKindPostResponseSupportEmailMember1 value) {
            this.withKindPostResponseSupportEmailMember1 = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link String}, {@link WithKindPostResponseVatNumberMember1}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class WithKindPostResponseVatNumber implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Composed type representation for type {@link WithKindPostResponseVatNumberMember1}
         */
        private WithKindPostResponseVatNumberMember1 withKindPostResponseVatNumberMember1;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link WithKindPostResponseVatNumber}
         */
        @jakarta.annotation.Nonnull
        public static WithKindPostResponseVatNumber createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final WithKindPostResponseVatNumber result = new WithKindPostResponseVatNumber();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setWithKindPostResponseVatNumberMember1(new WithKindPostResponseVatNumberMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getWithKindPostResponseVatNumberMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getWithKindPostResponseVatNumberMember1());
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
         * Gets the WithKindPostResponse_vatNumberMember1 property value. Composed type representation for type {@link WithKindPostResponseVatNumberMember1}
         * @return a {@link WithKindPostResponseVatNumberMember1}
         */
        @jakarta.annotation.Nullable
        public WithKindPostResponseVatNumberMember1 getWithKindPostResponseVatNumberMember1() {
            return this.withKindPostResponseVatNumberMember1;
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
                writer.writeObjectValue(null, this.getWithKindPostResponseVatNumberMember1());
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
         * Sets the WithKindPostResponse_vatNumberMember1 property value. Composed type representation for type {@link WithKindPostResponseVatNumberMember1}
         * @param value Value to set for the WithKindPostResponse_vatNumberMember1 property.
         */
        public void setWithKindPostResponseVatNumberMember1(@jakarta.annotation.Nullable final WithKindPostResponseVatNumberMember1 value) {
            this.withKindPostResponseVatNumberMember1 = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link String}, {@link WithKindPostResponseWebsiteMember1}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class WithKindPostResponseWebsite implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Composed type representation for type {@link WithKindPostResponseWebsiteMember1}
         */
        private WithKindPostResponseWebsiteMember1 withKindPostResponseWebsiteMember1;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link WithKindPostResponseWebsite}
         */
        @jakarta.annotation.Nonnull
        public static WithKindPostResponseWebsite createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final WithKindPostResponseWebsite result = new WithKindPostResponseWebsite();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setWithKindPostResponseWebsiteMember1(new WithKindPostResponseWebsiteMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getWithKindPostResponseWebsiteMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getWithKindPostResponseWebsiteMember1());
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
         * Gets the WithKindPostResponse_websiteMember1 property value. Composed type representation for type {@link WithKindPostResponseWebsiteMember1}
         * @return a {@link WithKindPostResponseWebsiteMember1}
         */
        @jakarta.annotation.Nullable
        public WithKindPostResponseWebsiteMember1 getWithKindPostResponseWebsiteMember1() {
            return this.withKindPostResponseWebsiteMember1;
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
                writer.writeObjectValue(null, this.getWithKindPostResponseWebsiteMember1());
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
         * Sets the WithKindPostResponse_websiteMember1 property value. Composed type representation for type {@link WithKindPostResponseWebsiteMember1}
         * @param value Value to set for the WithKindPostResponse_websiteMember1 property.
         */
        public void setWithKindPostResponseWebsiteMember1(@jakarta.annotation.Nullable final WithKindPostResponseWebsiteMember1 value) {
            this.withKindPostResponseWebsiteMember1 = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link String}, {@link WithKindPostResponseZipCodeMember1}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class WithKindPostResponseZipCode implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Composed type representation for type {@link WithKindPostResponseZipCodeMember1}
         */
        private WithKindPostResponseZipCodeMember1 withKindPostResponseZipCodeMember1;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link WithKindPostResponseZipCode}
         */
        @jakarta.annotation.Nonnull
        public static WithKindPostResponseZipCode createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final WithKindPostResponseZipCode result = new WithKindPostResponseZipCode();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setWithKindPostResponseZipCodeMember1(new WithKindPostResponseZipCodeMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getWithKindPostResponseZipCodeMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getWithKindPostResponseZipCodeMember1());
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
         * Gets the WithKindPostResponse_zipCodeMember1 property value. Composed type representation for type {@link WithKindPostResponseZipCodeMember1}
         * @return a {@link WithKindPostResponseZipCodeMember1}
         */
        @jakarta.annotation.Nullable
        public WithKindPostResponseZipCodeMember1 getWithKindPostResponseZipCodeMember1() {
            return this.withKindPostResponseZipCodeMember1;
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
                writer.writeObjectValue(null, this.getWithKindPostResponseZipCodeMember1());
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
         * Sets the WithKindPostResponse_zipCodeMember1 property value. Composed type representation for type {@link WithKindPostResponseZipCodeMember1}
         * @param value Value to set for the WithKindPostResponse_zipCodeMember1 property.
         */
        public void setWithKindPostResponseZipCodeMember1(@jakarta.annotation.Nullable final WithKindPostResponseZipCodeMember1 value) {
            this.withKindPostResponseZipCodeMember1 = value;
        }
    }
}
