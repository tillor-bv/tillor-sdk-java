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
public class WithKindDeleteResponse implements AdditionalDataHolder, Parsable {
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
    private WithKindDeleteResponseAddress address;
    /**
     * The backgroundImage property
     */
    private WithKindDeleteResponseBackgroundImage backgroundImage;
    /**
     * The bic property
     */
    private WithKindDeleteResponseBic bic;
    /**
     * The city property
     */
    private WithKindDeleteResponseCity city;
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
    private WithKindDeleteResponseEmail email;
    /**
     * The iban property
     */
    private WithKindDeleteResponseIban iban;
    /**
     * The id property
     */
    private String id;
    /**
     * The legalForm property
     */
    private WithKindDeleteResponseLegalForm legalForm;
    /**
     * The legalName property
     */
    private WithKindDeleteResponseLegalName legalName;
    /**
     * The locale property
     */
    private String locale;
    /**
     * The logo property
     */
    private WithKindDeleteResponseLogo logo;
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
    private WithKindDeleteResponsePhone phone;
    /**
     * The supportEmail property
     */
    private WithKindDeleteResponseSupportEmail supportEmail;
    /**
     * The vatNumber property
     */
    private WithKindDeleteResponseVatNumber vatNumber;
    /**
     * The website property
     */
    private WithKindDeleteResponseWebsite website;
    /**
     * The zipCode property
     */
    private WithKindDeleteResponseZipCode zipCode;
    /**
     * Instantiates a new {@link WithKindDeleteResponse} and sets the default values.
     */
    public WithKindDeleteResponse() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link WithKindDeleteResponse}
     */
    @jakarta.annotation.Nonnull
    public static WithKindDeleteResponse createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new WithKindDeleteResponse();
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
     * @return a {@link WithKindDeleteResponseAddress}
     */
    @jakarta.annotation.Nullable
    public WithKindDeleteResponseAddress getAddress() {
        return this.address;
    }
    /**
     * Gets the backgroundImage property value. The backgroundImage property
     * @return a {@link WithKindDeleteResponseBackgroundImage}
     */
    @jakarta.annotation.Nullable
    public WithKindDeleteResponseBackgroundImage getBackgroundImage() {
        return this.backgroundImage;
    }
    /**
     * Gets the bic property value. The bic property
     * @return a {@link WithKindDeleteResponseBic}
     */
    @jakarta.annotation.Nullable
    public WithKindDeleteResponseBic getBic() {
        return this.bic;
    }
    /**
     * Gets the city property value. The city property
     * @return a {@link WithKindDeleteResponseCity}
     */
    @jakarta.annotation.Nullable
    public WithKindDeleteResponseCity getCity() {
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
     * @return a {@link WithKindDeleteResponseEmail}
     */
    @jakarta.annotation.Nullable
    public WithKindDeleteResponseEmail getEmail() {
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
        deserializerMap.put("address", (n) -> { this.setAddress(n.getObjectValue(WithKindDeleteResponseAddress::createFromDiscriminatorValue)); });
        deserializerMap.put("backgroundImage", (n) -> { this.setBackgroundImage(n.getObjectValue(WithKindDeleteResponseBackgroundImage::createFromDiscriminatorValue)); });
        deserializerMap.put("bic", (n) -> { this.setBic(n.getObjectValue(WithKindDeleteResponseBic::createFromDiscriminatorValue)); });
        deserializerMap.put("city", (n) -> { this.setCity(n.getObjectValue(WithKindDeleteResponseCity::createFromDiscriminatorValue)); });
        deserializerMap.put("country", (n) -> { this.setCountry(n.getStringValue()); });
        deserializerMap.put("currency", (n) -> { this.setCurrency(n.getStringValue()); });
        deserializerMap.put("email", (n) -> { this.setEmail(n.getObjectValue(WithKindDeleteResponseEmail::createFromDiscriminatorValue)); });
        deserializerMap.put("iban", (n) -> { this.setIban(n.getObjectValue(WithKindDeleteResponseIban::createFromDiscriminatorValue)); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("legalForm", (n) -> { this.setLegalForm(n.getObjectValue(WithKindDeleteResponseLegalForm::createFromDiscriminatorValue)); });
        deserializerMap.put("legalName", (n) -> { this.setLegalName(n.getObjectValue(WithKindDeleteResponseLegalName::createFromDiscriminatorValue)); });
        deserializerMap.put("locale", (n) -> { this.setLocale(n.getStringValue()); });
        deserializerMap.put("logo", (n) -> { this.setLogo(n.getObjectValue(WithKindDeleteResponseLogo::createFromDiscriminatorValue)); });
        deserializerMap.put("maintenanceMode", (n) -> { this.setMaintenanceMode(n.getBooleanValue()); });
        deserializerMap.put("name", (n) -> { this.setName(n.getStringValue()); });
        deserializerMap.put("phone", (n) -> { this.setPhone(n.getObjectValue(WithKindDeleteResponsePhone::createFromDiscriminatorValue)); });
        deserializerMap.put("supportEmail", (n) -> { this.setSupportEmail(n.getObjectValue(WithKindDeleteResponseSupportEmail::createFromDiscriminatorValue)); });
        deserializerMap.put("vatNumber", (n) -> { this.setVatNumber(n.getObjectValue(WithKindDeleteResponseVatNumber::createFromDiscriminatorValue)); });
        deserializerMap.put("website", (n) -> { this.setWebsite(n.getObjectValue(WithKindDeleteResponseWebsite::createFromDiscriminatorValue)); });
        deserializerMap.put("zipCode", (n) -> { this.setZipCode(n.getObjectValue(WithKindDeleteResponseZipCode::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the iban property value. The iban property
     * @return a {@link WithKindDeleteResponseIban}
     */
    @jakarta.annotation.Nullable
    public WithKindDeleteResponseIban getIban() {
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
     * @return a {@link WithKindDeleteResponseLegalForm}
     */
    @jakarta.annotation.Nullable
    public WithKindDeleteResponseLegalForm getLegalForm() {
        return this.legalForm;
    }
    /**
     * Gets the legalName property value. The legalName property
     * @return a {@link WithKindDeleteResponseLegalName}
     */
    @jakarta.annotation.Nullable
    public WithKindDeleteResponseLegalName getLegalName() {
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
     * @return a {@link WithKindDeleteResponseLogo}
     */
    @jakarta.annotation.Nullable
    public WithKindDeleteResponseLogo getLogo() {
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
     * @return a {@link WithKindDeleteResponsePhone}
     */
    @jakarta.annotation.Nullable
    public WithKindDeleteResponsePhone getPhone() {
        return this.phone;
    }
    /**
     * Gets the supportEmail property value. The supportEmail property
     * @return a {@link WithKindDeleteResponseSupportEmail}
     */
    @jakarta.annotation.Nullable
    public WithKindDeleteResponseSupportEmail getSupportEmail() {
        return this.supportEmail;
    }
    /**
     * Gets the vatNumber property value. The vatNumber property
     * @return a {@link WithKindDeleteResponseVatNumber}
     */
    @jakarta.annotation.Nullable
    public WithKindDeleteResponseVatNumber getVatNumber() {
        return this.vatNumber;
    }
    /**
     * Gets the website property value. The website property
     * @return a {@link WithKindDeleteResponseWebsite}
     */
    @jakarta.annotation.Nullable
    public WithKindDeleteResponseWebsite getWebsite() {
        return this.website;
    }
    /**
     * Gets the zipCode property value. The zipCode property
     * @return a {@link WithKindDeleteResponseZipCode}
     */
    @jakarta.annotation.Nullable
    public WithKindDeleteResponseZipCode getZipCode() {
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
    public void setAddress(@jakarta.annotation.Nullable final WithKindDeleteResponseAddress value) {
        this.address = value;
    }
    /**
     * Sets the backgroundImage property value. The backgroundImage property
     * @param value Value to set for the backgroundImage property.
     */
    public void setBackgroundImage(@jakarta.annotation.Nullable final WithKindDeleteResponseBackgroundImage value) {
        this.backgroundImage = value;
    }
    /**
     * Sets the bic property value. The bic property
     * @param value Value to set for the bic property.
     */
    public void setBic(@jakarta.annotation.Nullable final WithKindDeleteResponseBic value) {
        this.bic = value;
    }
    /**
     * Sets the city property value. The city property
     * @param value Value to set for the city property.
     */
    public void setCity(@jakarta.annotation.Nullable final WithKindDeleteResponseCity value) {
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
    public void setEmail(@jakarta.annotation.Nullable final WithKindDeleteResponseEmail value) {
        this.email = value;
    }
    /**
     * Sets the iban property value. The iban property
     * @param value Value to set for the iban property.
     */
    public void setIban(@jakarta.annotation.Nullable final WithKindDeleteResponseIban value) {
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
    public void setLegalForm(@jakarta.annotation.Nullable final WithKindDeleteResponseLegalForm value) {
        this.legalForm = value;
    }
    /**
     * Sets the legalName property value. The legalName property
     * @param value Value to set for the legalName property.
     */
    public void setLegalName(@jakarta.annotation.Nullable final WithKindDeleteResponseLegalName value) {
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
    public void setLogo(@jakarta.annotation.Nullable final WithKindDeleteResponseLogo value) {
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
    public void setPhone(@jakarta.annotation.Nullable final WithKindDeleteResponsePhone value) {
        this.phone = value;
    }
    /**
     * Sets the supportEmail property value. The supportEmail property
     * @param value Value to set for the supportEmail property.
     */
    public void setSupportEmail(@jakarta.annotation.Nullable final WithKindDeleteResponseSupportEmail value) {
        this.supportEmail = value;
    }
    /**
     * Sets the vatNumber property value. The vatNumber property
     * @param value Value to set for the vatNumber property.
     */
    public void setVatNumber(@jakarta.annotation.Nullable final WithKindDeleteResponseVatNumber value) {
        this.vatNumber = value;
    }
    /**
     * Sets the website property value. The website property
     * @param value Value to set for the website property.
     */
    public void setWebsite(@jakarta.annotation.Nullable final WithKindDeleteResponseWebsite value) {
        this.website = value;
    }
    /**
     * Sets the zipCode property value. The zipCode property
     * @param value Value to set for the zipCode property.
     */
    public void setZipCode(@jakarta.annotation.Nullable final WithKindDeleteResponseZipCode value) {
        this.zipCode = value;
    }
    /**
     * Composed type wrapper for classes {@link String}, {@link WithKindDeleteResponseAddressMember1}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class WithKindDeleteResponseAddress implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Composed type representation for type {@link WithKindDeleteResponseAddressMember1}
         */
        private WithKindDeleteResponseAddressMember1 withKindDeleteResponseAddressMember1;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link WithKindDeleteResponseAddress}
         */
        @jakarta.annotation.Nonnull
        public static WithKindDeleteResponseAddress createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final WithKindDeleteResponseAddress result = new WithKindDeleteResponseAddress();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setWithKindDeleteResponseAddressMember1(new WithKindDeleteResponseAddressMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getWithKindDeleteResponseAddressMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getWithKindDeleteResponseAddressMember1());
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
         * Gets the WithKindDeleteResponse_addressMember1 property value. Composed type representation for type {@link WithKindDeleteResponseAddressMember1}
         * @return a {@link WithKindDeleteResponseAddressMember1}
         */
        @jakarta.annotation.Nullable
        public WithKindDeleteResponseAddressMember1 getWithKindDeleteResponseAddressMember1() {
            return this.withKindDeleteResponseAddressMember1;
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
                writer.writeObjectValue(null, this.getWithKindDeleteResponseAddressMember1());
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
         * Sets the WithKindDeleteResponse_addressMember1 property value. Composed type representation for type {@link WithKindDeleteResponseAddressMember1}
         * @param value Value to set for the WithKindDeleteResponse_addressMember1 property.
         */
        public void setWithKindDeleteResponseAddressMember1(@jakarta.annotation.Nullable final WithKindDeleteResponseAddressMember1 value) {
            this.withKindDeleteResponseAddressMember1 = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link String}, {@link WithKindDeleteResponseBackgroundImageMember1}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class WithKindDeleteResponseBackgroundImage implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Composed type representation for type {@link WithKindDeleteResponseBackgroundImageMember1}
         */
        private WithKindDeleteResponseBackgroundImageMember1 withKindDeleteResponseBackgroundImageMember1;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link WithKindDeleteResponseBackgroundImage}
         */
        @jakarta.annotation.Nonnull
        public static WithKindDeleteResponseBackgroundImage createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final WithKindDeleteResponseBackgroundImage result = new WithKindDeleteResponseBackgroundImage();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setWithKindDeleteResponseBackgroundImageMember1(new WithKindDeleteResponseBackgroundImageMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getWithKindDeleteResponseBackgroundImageMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getWithKindDeleteResponseBackgroundImageMember1());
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
         * Gets the WithKindDeleteResponse_backgroundImageMember1 property value. Composed type representation for type {@link WithKindDeleteResponseBackgroundImageMember1}
         * @return a {@link WithKindDeleteResponseBackgroundImageMember1}
         */
        @jakarta.annotation.Nullable
        public WithKindDeleteResponseBackgroundImageMember1 getWithKindDeleteResponseBackgroundImageMember1() {
            return this.withKindDeleteResponseBackgroundImageMember1;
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
                writer.writeObjectValue(null, this.getWithKindDeleteResponseBackgroundImageMember1());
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
         * Sets the WithKindDeleteResponse_backgroundImageMember1 property value. Composed type representation for type {@link WithKindDeleteResponseBackgroundImageMember1}
         * @param value Value to set for the WithKindDeleteResponse_backgroundImageMember1 property.
         */
        public void setWithKindDeleteResponseBackgroundImageMember1(@jakarta.annotation.Nullable final WithKindDeleteResponseBackgroundImageMember1 value) {
            this.withKindDeleteResponseBackgroundImageMember1 = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link String}, {@link WithKindDeleteResponseBicMember1}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class WithKindDeleteResponseBic implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Composed type representation for type {@link WithKindDeleteResponseBicMember1}
         */
        private WithKindDeleteResponseBicMember1 withKindDeleteResponseBicMember1;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link WithKindDeleteResponseBic}
         */
        @jakarta.annotation.Nonnull
        public static WithKindDeleteResponseBic createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final WithKindDeleteResponseBic result = new WithKindDeleteResponseBic();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setWithKindDeleteResponseBicMember1(new WithKindDeleteResponseBicMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getWithKindDeleteResponseBicMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getWithKindDeleteResponseBicMember1());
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
         * Gets the WithKindDeleteResponse_bicMember1 property value. Composed type representation for type {@link WithKindDeleteResponseBicMember1}
         * @return a {@link WithKindDeleteResponseBicMember1}
         */
        @jakarta.annotation.Nullable
        public WithKindDeleteResponseBicMember1 getWithKindDeleteResponseBicMember1() {
            return this.withKindDeleteResponseBicMember1;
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
                writer.writeObjectValue(null, this.getWithKindDeleteResponseBicMember1());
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
         * Sets the WithKindDeleteResponse_bicMember1 property value. Composed type representation for type {@link WithKindDeleteResponseBicMember1}
         * @param value Value to set for the WithKindDeleteResponse_bicMember1 property.
         */
        public void setWithKindDeleteResponseBicMember1(@jakarta.annotation.Nullable final WithKindDeleteResponseBicMember1 value) {
            this.withKindDeleteResponseBicMember1 = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link String}, {@link WithKindDeleteResponseCityMember1}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class WithKindDeleteResponseCity implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Composed type representation for type {@link WithKindDeleteResponseCityMember1}
         */
        private WithKindDeleteResponseCityMember1 withKindDeleteResponseCityMember1;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link WithKindDeleteResponseCity}
         */
        @jakarta.annotation.Nonnull
        public static WithKindDeleteResponseCity createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final WithKindDeleteResponseCity result = new WithKindDeleteResponseCity();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setWithKindDeleteResponseCityMember1(new WithKindDeleteResponseCityMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getWithKindDeleteResponseCityMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getWithKindDeleteResponseCityMember1());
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
         * Gets the WithKindDeleteResponse_cityMember1 property value. Composed type representation for type {@link WithKindDeleteResponseCityMember1}
         * @return a {@link WithKindDeleteResponseCityMember1}
         */
        @jakarta.annotation.Nullable
        public WithKindDeleteResponseCityMember1 getWithKindDeleteResponseCityMember1() {
            return this.withKindDeleteResponseCityMember1;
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
                writer.writeObjectValue(null, this.getWithKindDeleteResponseCityMember1());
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
         * Sets the WithKindDeleteResponse_cityMember1 property value. Composed type representation for type {@link WithKindDeleteResponseCityMember1}
         * @param value Value to set for the WithKindDeleteResponse_cityMember1 property.
         */
        public void setWithKindDeleteResponseCityMember1(@jakarta.annotation.Nullable final WithKindDeleteResponseCityMember1 value) {
            this.withKindDeleteResponseCityMember1 = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link String}, {@link WithKindDeleteResponseEmailMember1}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class WithKindDeleteResponseEmail implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Composed type representation for type {@link WithKindDeleteResponseEmailMember1}
         */
        private WithKindDeleteResponseEmailMember1 withKindDeleteResponseEmailMember1;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link WithKindDeleteResponseEmail}
         */
        @jakarta.annotation.Nonnull
        public static WithKindDeleteResponseEmail createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final WithKindDeleteResponseEmail result = new WithKindDeleteResponseEmail();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setWithKindDeleteResponseEmailMember1(new WithKindDeleteResponseEmailMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getWithKindDeleteResponseEmailMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getWithKindDeleteResponseEmailMember1());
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
         * Gets the WithKindDeleteResponse_emailMember1 property value. Composed type representation for type {@link WithKindDeleteResponseEmailMember1}
         * @return a {@link WithKindDeleteResponseEmailMember1}
         */
        @jakarta.annotation.Nullable
        public WithKindDeleteResponseEmailMember1 getWithKindDeleteResponseEmailMember1() {
            return this.withKindDeleteResponseEmailMember1;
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
                writer.writeObjectValue(null, this.getWithKindDeleteResponseEmailMember1());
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
         * Sets the WithKindDeleteResponse_emailMember1 property value. Composed type representation for type {@link WithKindDeleteResponseEmailMember1}
         * @param value Value to set for the WithKindDeleteResponse_emailMember1 property.
         */
        public void setWithKindDeleteResponseEmailMember1(@jakarta.annotation.Nullable final WithKindDeleteResponseEmailMember1 value) {
            this.withKindDeleteResponseEmailMember1 = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link String}, {@link WithKindDeleteResponseIbanMember1}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class WithKindDeleteResponseIban implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Composed type representation for type {@link WithKindDeleteResponseIbanMember1}
         */
        private WithKindDeleteResponseIbanMember1 withKindDeleteResponseIbanMember1;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link WithKindDeleteResponseIban}
         */
        @jakarta.annotation.Nonnull
        public static WithKindDeleteResponseIban createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final WithKindDeleteResponseIban result = new WithKindDeleteResponseIban();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setWithKindDeleteResponseIbanMember1(new WithKindDeleteResponseIbanMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getWithKindDeleteResponseIbanMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getWithKindDeleteResponseIbanMember1());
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
         * Gets the WithKindDeleteResponse_ibanMember1 property value. Composed type representation for type {@link WithKindDeleteResponseIbanMember1}
         * @return a {@link WithKindDeleteResponseIbanMember1}
         */
        @jakarta.annotation.Nullable
        public WithKindDeleteResponseIbanMember1 getWithKindDeleteResponseIbanMember1() {
            return this.withKindDeleteResponseIbanMember1;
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
                writer.writeObjectValue(null, this.getWithKindDeleteResponseIbanMember1());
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
         * Sets the WithKindDeleteResponse_ibanMember1 property value. Composed type representation for type {@link WithKindDeleteResponseIbanMember1}
         * @param value Value to set for the WithKindDeleteResponse_ibanMember1 property.
         */
        public void setWithKindDeleteResponseIbanMember1(@jakarta.annotation.Nullable final WithKindDeleteResponseIbanMember1 value) {
            this.withKindDeleteResponseIbanMember1 = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link String}, {@link WithKindDeleteResponseLegalFormMember1}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class WithKindDeleteResponseLegalForm implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Composed type representation for type {@link WithKindDeleteResponseLegalFormMember1}
         */
        private WithKindDeleteResponseLegalFormMember1 withKindDeleteResponseLegalFormMember1;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link WithKindDeleteResponseLegalForm}
         */
        @jakarta.annotation.Nonnull
        public static WithKindDeleteResponseLegalForm createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final WithKindDeleteResponseLegalForm result = new WithKindDeleteResponseLegalForm();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setWithKindDeleteResponseLegalFormMember1(new WithKindDeleteResponseLegalFormMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getWithKindDeleteResponseLegalFormMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getWithKindDeleteResponseLegalFormMember1());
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
         * Gets the WithKindDeleteResponse_legalFormMember1 property value. Composed type representation for type {@link WithKindDeleteResponseLegalFormMember1}
         * @return a {@link WithKindDeleteResponseLegalFormMember1}
         */
        @jakarta.annotation.Nullable
        public WithKindDeleteResponseLegalFormMember1 getWithKindDeleteResponseLegalFormMember1() {
            return this.withKindDeleteResponseLegalFormMember1;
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
                writer.writeObjectValue(null, this.getWithKindDeleteResponseLegalFormMember1());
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
         * Sets the WithKindDeleteResponse_legalFormMember1 property value. Composed type representation for type {@link WithKindDeleteResponseLegalFormMember1}
         * @param value Value to set for the WithKindDeleteResponse_legalFormMember1 property.
         */
        public void setWithKindDeleteResponseLegalFormMember1(@jakarta.annotation.Nullable final WithKindDeleteResponseLegalFormMember1 value) {
            this.withKindDeleteResponseLegalFormMember1 = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link String}, {@link WithKindDeleteResponseLegalNameMember1}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class WithKindDeleteResponseLegalName implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Composed type representation for type {@link WithKindDeleteResponseLegalNameMember1}
         */
        private WithKindDeleteResponseLegalNameMember1 withKindDeleteResponseLegalNameMember1;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link WithKindDeleteResponseLegalName}
         */
        @jakarta.annotation.Nonnull
        public static WithKindDeleteResponseLegalName createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final WithKindDeleteResponseLegalName result = new WithKindDeleteResponseLegalName();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setWithKindDeleteResponseLegalNameMember1(new WithKindDeleteResponseLegalNameMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getWithKindDeleteResponseLegalNameMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getWithKindDeleteResponseLegalNameMember1());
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
         * Gets the WithKindDeleteResponse_legalNameMember1 property value. Composed type representation for type {@link WithKindDeleteResponseLegalNameMember1}
         * @return a {@link WithKindDeleteResponseLegalNameMember1}
         */
        @jakarta.annotation.Nullable
        public WithKindDeleteResponseLegalNameMember1 getWithKindDeleteResponseLegalNameMember1() {
            return this.withKindDeleteResponseLegalNameMember1;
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
                writer.writeObjectValue(null, this.getWithKindDeleteResponseLegalNameMember1());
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
         * Sets the WithKindDeleteResponse_legalNameMember1 property value. Composed type representation for type {@link WithKindDeleteResponseLegalNameMember1}
         * @param value Value to set for the WithKindDeleteResponse_legalNameMember1 property.
         */
        public void setWithKindDeleteResponseLegalNameMember1(@jakarta.annotation.Nullable final WithKindDeleteResponseLegalNameMember1 value) {
            this.withKindDeleteResponseLegalNameMember1 = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link String}, {@link WithKindDeleteResponseLogoMember1}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class WithKindDeleteResponseLogo implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Composed type representation for type {@link WithKindDeleteResponseLogoMember1}
         */
        private WithKindDeleteResponseLogoMember1 withKindDeleteResponseLogoMember1;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link WithKindDeleteResponseLogo}
         */
        @jakarta.annotation.Nonnull
        public static WithKindDeleteResponseLogo createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final WithKindDeleteResponseLogo result = new WithKindDeleteResponseLogo();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setWithKindDeleteResponseLogoMember1(new WithKindDeleteResponseLogoMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getWithKindDeleteResponseLogoMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getWithKindDeleteResponseLogoMember1());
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
         * Gets the WithKindDeleteResponse_logoMember1 property value. Composed type representation for type {@link WithKindDeleteResponseLogoMember1}
         * @return a {@link WithKindDeleteResponseLogoMember1}
         */
        @jakarta.annotation.Nullable
        public WithKindDeleteResponseLogoMember1 getWithKindDeleteResponseLogoMember1() {
            return this.withKindDeleteResponseLogoMember1;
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
                writer.writeObjectValue(null, this.getWithKindDeleteResponseLogoMember1());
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
         * Sets the WithKindDeleteResponse_logoMember1 property value. Composed type representation for type {@link WithKindDeleteResponseLogoMember1}
         * @param value Value to set for the WithKindDeleteResponse_logoMember1 property.
         */
        public void setWithKindDeleteResponseLogoMember1(@jakarta.annotation.Nullable final WithKindDeleteResponseLogoMember1 value) {
            this.withKindDeleteResponseLogoMember1 = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link String}, {@link WithKindDeleteResponsePhoneMember1}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class WithKindDeleteResponsePhone implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Composed type representation for type {@link WithKindDeleteResponsePhoneMember1}
         */
        private WithKindDeleteResponsePhoneMember1 withKindDeleteResponsePhoneMember1;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link WithKindDeleteResponsePhone}
         */
        @jakarta.annotation.Nonnull
        public static WithKindDeleteResponsePhone createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final WithKindDeleteResponsePhone result = new WithKindDeleteResponsePhone();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setWithKindDeleteResponsePhoneMember1(new WithKindDeleteResponsePhoneMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getWithKindDeleteResponsePhoneMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getWithKindDeleteResponsePhoneMember1());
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
         * Gets the WithKindDeleteResponse_phoneMember1 property value. Composed type representation for type {@link WithKindDeleteResponsePhoneMember1}
         * @return a {@link WithKindDeleteResponsePhoneMember1}
         */
        @jakarta.annotation.Nullable
        public WithKindDeleteResponsePhoneMember1 getWithKindDeleteResponsePhoneMember1() {
            return this.withKindDeleteResponsePhoneMember1;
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
                writer.writeObjectValue(null, this.getWithKindDeleteResponsePhoneMember1());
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
         * Sets the WithKindDeleteResponse_phoneMember1 property value. Composed type representation for type {@link WithKindDeleteResponsePhoneMember1}
         * @param value Value to set for the WithKindDeleteResponse_phoneMember1 property.
         */
        public void setWithKindDeleteResponsePhoneMember1(@jakarta.annotation.Nullable final WithKindDeleteResponsePhoneMember1 value) {
            this.withKindDeleteResponsePhoneMember1 = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link String}, {@link WithKindDeleteResponseSupportEmailMember1}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class WithKindDeleteResponseSupportEmail implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Composed type representation for type {@link WithKindDeleteResponseSupportEmailMember1}
         */
        private WithKindDeleteResponseSupportEmailMember1 withKindDeleteResponseSupportEmailMember1;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link WithKindDeleteResponseSupportEmail}
         */
        @jakarta.annotation.Nonnull
        public static WithKindDeleteResponseSupportEmail createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final WithKindDeleteResponseSupportEmail result = new WithKindDeleteResponseSupportEmail();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setWithKindDeleteResponseSupportEmailMember1(new WithKindDeleteResponseSupportEmailMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getWithKindDeleteResponseSupportEmailMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getWithKindDeleteResponseSupportEmailMember1());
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
         * Gets the WithKindDeleteResponse_supportEmailMember1 property value. Composed type representation for type {@link WithKindDeleteResponseSupportEmailMember1}
         * @return a {@link WithKindDeleteResponseSupportEmailMember1}
         */
        @jakarta.annotation.Nullable
        public WithKindDeleteResponseSupportEmailMember1 getWithKindDeleteResponseSupportEmailMember1() {
            return this.withKindDeleteResponseSupportEmailMember1;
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
                writer.writeObjectValue(null, this.getWithKindDeleteResponseSupportEmailMember1());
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
         * Sets the WithKindDeleteResponse_supportEmailMember1 property value. Composed type representation for type {@link WithKindDeleteResponseSupportEmailMember1}
         * @param value Value to set for the WithKindDeleteResponse_supportEmailMember1 property.
         */
        public void setWithKindDeleteResponseSupportEmailMember1(@jakarta.annotation.Nullable final WithKindDeleteResponseSupportEmailMember1 value) {
            this.withKindDeleteResponseSupportEmailMember1 = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link String}, {@link WithKindDeleteResponseVatNumberMember1}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class WithKindDeleteResponseVatNumber implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Composed type representation for type {@link WithKindDeleteResponseVatNumberMember1}
         */
        private WithKindDeleteResponseVatNumberMember1 withKindDeleteResponseVatNumberMember1;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link WithKindDeleteResponseVatNumber}
         */
        @jakarta.annotation.Nonnull
        public static WithKindDeleteResponseVatNumber createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final WithKindDeleteResponseVatNumber result = new WithKindDeleteResponseVatNumber();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setWithKindDeleteResponseVatNumberMember1(new WithKindDeleteResponseVatNumberMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getWithKindDeleteResponseVatNumberMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getWithKindDeleteResponseVatNumberMember1());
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
         * Gets the WithKindDeleteResponse_vatNumberMember1 property value. Composed type representation for type {@link WithKindDeleteResponseVatNumberMember1}
         * @return a {@link WithKindDeleteResponseVatNumberMember1}
         */
        @jakarta.annotation.Nullable
        public WithKindDeleteResponseVatNumberMember1 getWithKindDeleteResponseVatNumberMember1() {
            return this.withKindDeleteResponseVatNumberMember1;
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
                writer.writeObjectValue(null, this.getWithKindDeleteResponseVatNumberMember1());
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
         * Sets the WithKindDeleteResponse_vatNumberMember1 property value. Composed type representation for type {@link WithKindDeleteResponseVatNumberMember1}
         * @param value Value to set for the WithKindDeleteResponse_vatNumberMember1 property.
         */
        public void setWithKindDeleteResponseVatNumberMember1(@jakarta.annotation.Nullable final WithKindDeleteResponseVatNumberMember1 value) {
            this.withKindDeleteResponseVatNumberMember1 = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link String}, {@link WithKindDeleteResponseWebsiteMember1}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class WithKindDeleteResponseWebsite implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Composed type representation for type {@link WithKindDeleteResponseWebsiteMember1}
         */
        private WithKindDeleteResponseWebsiteMember1 withKindDeleteResponseWebsiteMember1;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link WithKindDeleteResponseWebsite}
         */
        @jakarta.annotation.Nonnull
        public static WithKindDeleteResponseWebsite createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final WithKindDeleteResponseWebsite result = new WithKindDeleteResponseWebsite();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setWithKindDeleteResponseWebsiteMember1(new WithKindDeleteResponseWebsiteMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getWithKindDeleteResponseWebsiteMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getWithKindDeleteResponseWebsiteMember1());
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
         * Gets the WithKindDeleteResponse_websiteMember1 property value. Composed type representation for type {@link WithKindDeleteResponseWebsiteMember1}
         * @return a {@link WithKindDeleteResponseWebsiteMember1}
         */
        @jakarta.annotation.Nullable
        public WithKindDeleteResponseWebsiteMember1 getWithKindDeleteResponseWebsiteMember1() {
            return this.withKindDeleteResponseWebsiteMember1;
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
                writer.writeObjectValue(null, this.getWithKindDeleteResponseWebsiteMember1());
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
         * Sets the WithKindDeleteResponse_websiteMember1 property value. Composed type representation for type {@link WithKindDeleteResponseWebsiteMember1}
         * @param value Value to set for the WithKindDeleteResponse_websiteMember1 property.
         */
        public void setWithKindDeleteResponseWebsiteMember1(@jakarta.annotation.Nullable final WithKindDeleteResponseWebsiteMember1 value) {
            this.withKindDeleteResponseWebsiteMember1 = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link String}, {@link WithKindDeleteResponseZipCodeMember1}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class WithKindDeleteResponseZipCode implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Composed type representation for type {@link WithKindDeleteResponseZipCodeMember1}
         */
        private WithKindDeleteResponseZipCodeMember1 withKindDeleteResponseZipCodeMember1;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link WithKindDeleteResponseZipCode}
         */
        @jakarta.annotation.Nonnull
        public static WithKindDeleteResponseZipCode createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final WithKindDeleteResponseZipCode result = new WithKindDeleteResponseZipCode();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setWithKindDeleteResponseZipCodeMember1(new WithKindDeleteResponseZipCodeMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getWithKindDeleteResponseZipCodeMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getWithKindDeleteResponseZipCodeMember1());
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
         * Gets the WithKindDeleteResponse_zipCodeMember1 property value. Composed type representation for type {@link WithKindDeleteResponseZipCodeMember1}
         * @return a {@link WithKindDeleteResponseZipCodeMember1}
         */
        @jakarta.annotation.Nullable
        public WithKindDeleteResponseZipCodeMember1 getWithKindDeleteResponseZipCodeMember1() {
            return this.withKindDeleteResponseZipCodeMember1;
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
                writer.writeObjectValue(null, this.getWithKindDeleteResponseZipCodeMember1());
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
         * Sets the WithKindDeleteResponse_zipCodeMember1 property value. Composed type representation for type {@link WithKindDeleteResponseZipCodeMember1}
         * @param value Value to set for the WithKindDeleteResponse_zipCodeMember1 property.
         */
        public void setWithKindDeleteResponseZipCodeMember1(@jakarta.annotation.Nullable final WithKindDeleteResponseZipCodeMember1 value) {
            this.withKindDeleteResponseZipCodeMember1 = value;
        }
    }
}
