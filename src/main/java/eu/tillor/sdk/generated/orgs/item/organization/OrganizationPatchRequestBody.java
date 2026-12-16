package eu.tillor.sdk.generated.orgs.item.organization;

import com.microsoft.kiota.serialization.ComposedTypeWrapper;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.ParseNodeHelper;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class OrganizationPatchRequestBody implements Parsable {
    /**
     * The accountantEmails property
     */
    private java.util.List<String> accountantEmails;
    /**
     * The address property
     */
    private OrganizationPatchRequestBodyAddress address;
    /**
     * The bic property
     */
    private OrganizationPatchRequestBodyBic bic;
    /**
     * The city property
     */
    private OrganizationPatchRequestBodyCity city;
    /**
     * The country property
     */
    private String country;
    /**
     * The currency property
     */
    private OrganizationPatchRequestBodyCurrency currency;
    /**
     * The email property
     */
    private OrganizationPatchRequestBodyEmail email;
    /**
     * The iban property
     */
    private OrganizationPatchRequestBodyIban iban;
    /**
     * The legalForm property
     */
    private OrganizationPatchRequestBodyLegalForm legalForm;
    /**
     * The legalName property
     */
    private OrganizationPatchRequestBodyLegalName legalName;
    /**
     * The locale property
     */
    private OrganizationPatchRequestBodyLocale locale;
    /**
     * The name property
     */
    private String name;
    /**
     * The phone property
     */
    private OrganizationPatchRequestBodyPhone phone;
    /**
     * The supportEmail property
     */
    private OrganizationPatchRequestBodySupportEmail supportEmail;
    /**
     * The vatNumber property
     */
    private OrganizationPatchRequestBodyVatNumber vatNumber;
    /**
     * The website property
     */
    private OrganizationPatchRequestBodyWebsite website;
    /**
     * The zipCode property
     */
    private OrganizationPatchRequestBodyZipCode zipCode;
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link OrganizationPatchRequestBody}
     */
    @jakarta.annotation.Nonnull
    public static OrganizationPatchRequestBody createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new OrganizationPatchRequestBody();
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
     * Gets the address property value. The address property
     * @return a {@link OrganizationPatchRequestBodyAddress}
     */
    @jakarta.annotation.Nullable
    public OrganizationPatchRequestBodyAddress getAddress() {
        return this.address;
    }
    /**
     * Gets the bic property value. The bic property
     * @return a {@link OrganizationPatchRequestBodyBic}
     */
    @jakarta.annotation.Nullable
    public OrganizationPatchRequestBodyBic getBic() {
        return this.bic;
    }
    /**
     * Gets the city property value. The city property
     * @return a {@link OrganizationPatchRequestBodyCity}
     */
    @jakarta.annotation.Nullable
    public OrganizationPatchRequestBodyCity getCity() {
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
     * @return a {@link OrganizationPatchRequestBodyCurrency}
     */
    @jakarta.annotation.Nullable
    public OrganizationPatchRequestBodyCurrency getCurrency() {
        return this.currency;
    }
    /**
     * Gets the email property value. The email property
     * @return a {@link OrganizationPatchRequestBodyEmail}
     */
    @jakarta.annotation.Nullable
    public OrganizationPatchRequestBodyEmail getEmail() {
        return this.email;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(17);
        deserializerMap.put("accountantEmails", (n) -> { this.setAccountantEmails(n.getCollectionOfPrimitiveValues(String.class)); });
        deserializerMap.put("address", (n) -> { this.setAddress(n.getObjectValue(OrganizationPatchRequestBodyAddress::createFromDiscriminatorValue)); });
        deserializerMap.put("bic", (n) -> { this.setBic(n.getObjectValue(OrganizationPatchRequestBodyBic::createFromDiscriminatorValue)); });
        deserializerMap.put("city", (n) -> { this.setCity(n.getObjectValue(OrganizationPatchRequestBodyCity::createFromDiscriminatorValue)); });
        deserializerMap.put("country", (n) -> { this.setCountry(n.getStringValue()); });
        deserializerMap.put("currency", (n) -> { this.setCurrency(n.getEnumValue(OrganizationPatchRequestBodyCurrency::forValue)); });
        deserializerMap.put("email", (n) -> { this.setEmail(n.getObjectValue(OrganizationPatchRequestBodyEmail::createFromDiscriminatorValue)); });
        deserializerMap.put("iban", (n) -> { this.setIban(n.getObjectValue(OrganizationPatchRequestBodyIban::createFromDiscriminatorValue)); });
        deserializerMap.put("legalForm", (n) -> { this.setLegalForm(n.getObjectValue(OrganizationPatchRequestBodyLegalForm::createFromDiscriminatorValue)); });
        deserializerMap.put("legalName", (n) -> { this.setLegalName(n.getObjectValue(OrganizationPatchRequestBodyLegalName::createFromDiscriminatorValue)); });
        deserializerMap.put("locale", (n) -> { this.setLocale(n.getEnumValue(OrganizationPatchRequestBodyLocale::forValue)); });
        deserializerMap.put("name", (n) -> { this.setName(n.getStringValue()); });
        deserializerMap.put("phone", (n) -> { this.setPhone(n.getObjectValue(OrganizationPatchRequestBodyPhone::createFromDiscriminatorValue)); });
        deserializerMap.put("supportEmail", (n) -> { this.setSupportEmail(n.getObjectValue(OrganizationPatchRequestBodySupportEmail::createFromDiscriminatorValue)); });
        deserializerMap.put("vatNumber", (n) -> { this.setVatNumber(n.getObjectValue(OrganizationPatchRequestBodyVatNumber::createFromDiscriminatorValue)); });
        deserializerMap.put("website", (n) -> { this.setWebsite(n.getObjectValue(OrganizationPatchRequestBodyWebsite::createFromDiscriminatorValue)); });
        deserializerMap.put("zipCode", (n) -> { this.setZipCode(n.getObjectValue(OrganizationPatchRequestBodyZipCode::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the iban property value. The iban property
     * @return a {@link OrganizationPatchRequestBodyIban}
     */
    @jakarta.annotation.Nullable
    public OrganizationPatchRequestBodyIban getIban() {
        return this.iban;
    }
    /**
     * Gets the legalForm property value. The legalForm property
     * @return a {@link OrganizationPatchRequestBodyLegalForm}
     */
    @jakarta.annotation.Nullable
    public OrganizationPatchRequestBodyLegalForm getLegalForm() {
        return this.legalForm;
    }
    /**
     * Gets the legalName property value. The legalName property
     * @return a {@link OrganizationPatchRequestBodyLegalName}
     */
    @jakarta.annotation.Nullable
    public OrganizationPatchRequestBodyLegalName getLegalName() {
        return this.legalName;
    }
    /**
     * Gets the locale property value. The locale property
     * @return a {@link OrganizationPatchRequestBodyLocale}
     */
    @jakarta.annotation.Nullable
    public OrganizationPatchRequestBodyLocale getLocale() {
        return this.locale;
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
     * @return a {@link OrganizationPatchRequestBodyPhone}
     */
    @jakarta.annotation.Nullable
    public OrganizationPatchRequestBodyPhone getPhone() {
        return this.phone;
    }
    /**
     * Gets the supportEmail property value. The supportEmail property
     * @return a {@link OrganizationPatchRequestBodySupportEmail}
     */
    @jakarta.annotation.Nullable
    public OrganizationPatchRequestBodySupportEmail getSupportEmail() {
        return this.supportEmail;
    }
    /**
     * Gets the vatNumber property value. The vatNumber property
     * @return a {@link OrganizationPatchRequestBodyVatNumber}
     */
    @jakarta.annotation.Nullable
    public OrganizationPatchRequestBodyVatNumber getVatNumber() {
        return this.vatNumber;
    }
    /**
     * Gets the website property value. The website property
     * @return a {@link OrganizationPatchRequestBodyWebsite}
     */
    @jakarta.annotation.Nullable
    public OrganizationPatchRequestBodyWebsite getWebsite() {
        return this.website;
    }
    /**
     * Gets the zipCode property value. The zipCode property
     * @return a {@link OrganizationPatchRequestBodyZipCode}
     */
    @jakarta.annotation.Nullable
    public OrganizationPatchRequestBodyZipCode getZipCode() {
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
        writer.writeObjectValue("bic", this.getBic());
        writer.writeObjectValue("city", this.getCity());
        writer.writeStringValue("country", this.getCountry());
        writer.writeEnumValue("currency", this.getCurrency());
        writer.writeObjectValue("email", this.getEmail());
        writer.writeObjectValue("iban", this.getIban());
        writer.writeObjectValue("legalForm", this.getLegalForm());
        writer.writeObjectValue("legalName", this.getLegalName());
        writer.writeEnumValue("locale", this.getLocale());
        writer.writeStringValue("name", this.getName());
        writer.writeObjectValue("phone", this.getPhone());
        writer.writeObjectValue("supportEmail", this.getSupportEmail());
        writer.writeObjectValue("vatNumber", this.getVatNumber());
        writer.writeObjectValue("website", this.getWebsite());
        writer.writeObjectValue("zipCode", this.getZipCode());
    }
    /**
     * Sets the accountantEmails property value. The accountantEmails property
     * @param value Value to set for the accountantEmails property.
     */
    public void setAccountantEmails(@jakarta.annotation.Nullable final java.util.List<String> value) {
        this.accountantEmails = value;
    }
    /**
     * Sets the address property value. The address property
     * @param value Value to set for the address property.
     */
    public void setAddress(@jakarta.annotation.Nullable final OrganizationPatchRequestBodyAddress value) {
        this.address = value;
    }
    /**
     * Sets the bic property value. The bic property
     * @param value Value to set for the bic property.
     */
    public void setBic(@jakarta.annotation.Nullable final OrganizationPatchRequestBodyBic value) {
        this.bic = value;
    }
    /**
     * Sets the city property value. The city property
     * @param value Value to set for the city property.
     */
    public void setCity(@jakarta.annotation.Nullable final OrganizationPatchRequestBodyCity value) {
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
    public void setCurrency(@jakarta.annotation.Nullable final OrganizationPatchRequestBodyCurrency value) {
        this.currency = value;
    }
    /**
     * Sets the email property value. The email property
     * @param value Value to set for the email property.
     */
    public void setEmail(@jakarta.annotation.Nullable final OrganizationPatchRequestBodyEmail value) {
        this.email = value;
    }
    /**
     * Sets the iban property value. The iban property
     * @param value Value to set for the iban property.
     */
    public void setIban(@jakarta.annotation.Nullable final OrganizationPatchRequestBodyIban value) {
        this.iban = value;
    }
    /**
     * Sets the legalForm property value. The legalForm property
     * @param value Value to set for the legalForm property.
     */
    public void setLegalForm(@jakarta.annotation.Nullable final OrganizationPatchRequestBodyLegalForm value) {
        this.legalForm = value;
    }
    /**
     * Sets the legalName property value. The legalName property
     * @param value Value to set for the legalName property.
     */
    public void setLegalName(@jakarta.annotation.Nullable final OrganizationPatchRequestBodyLegalName value) {
        this.legalName = value;
    }
    /**
     * Sets the locale property value. The locale property
     * @param value Value to set for the locale property.
     */
    public void setLocale(@jakarta.annotation.Nullable final OrganizationPatchRequestBodyLocale value) {
        this.locale = value;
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
    public void setPhone(@jakarta.annotation.Nullable final OrganizationPatchRequestBodyPhone value) {
        this.phone = value;
    }
    /**
     * Sets the supportEmail property value. The supportEmail property
     * @param value Value to set for the supportEmail property.
     */
    public void setSupportEmail(@jakarta.annotation.Nullable final OrganizationPatchRequestBodySupportEmail value) {
        this.supportEmail = value;
    }
    /**
     * Sets the vatNumber property value. The vatNumber property
     * @param value Value to set for the vatNumber property.
     */
    public void setVatNumber(@jakarta.annotation.Nullable final OrganizationPatchRequestBodyVatNumber value) {
        this.vatNumber = value;
    }
    /**
     * Sets the website property value. The website property
     * @param value Value to set for the website property.
     */
    public void setWebsite(@jakarta.annotation.Nullable final OrganizationPatchRequestBodyWebsite value) {
        this.website = value;
    }
    /**
     * Sets the zipCode property value. The zipCode property
     * @param value Value to set for the zipCode property.
     */
    public void setZipCode(@jakarta.annotation.Nullable final OrganizationPatchRequestBodyZipCode value) {
        this.zipCode = value;
    }
    /**
     * Composed type wrapper for classes {@link OrganizationPatchRequestBodyAddressMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class OrganizationPatchRequestBodyAddress implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link OrganizationPatchRequestBodyAddressMember1}
         */
        private OrganizationPatchRequestBodyAddressMember1 organizationPatchRequestBodyAddressMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link OrganizationPatchRequestBodyAddress}
         */
        @jakarta.annotation.Nonnull
        public static OrganizationPatchRequestBodyAddress createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final OrganizationPatchRequestBodyAddress result = new OrganizationPatchRequestBodyAddress();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setOrganizationPatchRequestBodyAddressMember1(new OrganizationPatchRequestBodyAddressMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getOrganizationPatchRequestBodyAddressMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getOrganizationPatchRequestBodyAddressMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the organizationPatchRequestBody_addressMember1 property value. Composed type representation for type {@link OrganizationPatchRequestBodyAddressMember1}
         * @return a {@link OrganizationPatchRequestBodyAddressMember1}
         */
        @jakarta.annotation.Nullable
        public OrganizationPatchRequestBodyAddressMember1 getOrganizationPatchRequestBodyAddressMember1() {
            return this.organizationPatchRequestBodyAddressMember1;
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
                writer.writeObjectValue(null, this.getOrganizationPatchRequestBodyAddressMember1());
            }
        }
        /**
         * Sets the organizationPatchRequestBody_addressMember1 property value. Composed type representation for type {@link OrganizationPatchRequestBodyAddressMember1}
         * @param value Value to set for the organizationPatchRequestBody_addressMember1 property.
         */
        public void setOrganizationPatchRequestBodyAddressMember1(@jakarta.annotation.Nullable final OrganizationPatchRequestBodyAddressMember1 value) {
            this.organizationPatchRequestBodyAddressMember1 = value;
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
     * Composed type wrapper for classes {@link OrganizationPatchRequestBodyBicMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class OrganizationPatchRequestBodyBic implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link OrganizationPatchRequestBodyBicMember1}
         */
        private OrganizationPatchRequestBodyBicMember1 organizationPatchRequestBodyBicMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link OrganizationPatchRequestBodyBic}
         */
        @jakarta.annotation.Nonnull
        public static OrganizationPatchRequestBodyBic createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final OrganizationPatchRequestBodyBic result = new OrganizationPatchRequestBodyBic();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setOrganizationPatchRequestBodyBicMember1(new OrganizationPatchRequestBodyBicMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getOrganizationPatchRequestBodyBicMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getOrganizationPatchRequestBodyBicMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the organizationPatchRequestBody_bicMember1 property value. Composed type representation for type {@link OrganizationPatchRequestBodyBicMember1}
         * @return a {@link OrganizationPatchRequestBodyBicMember1}
         */
        @jakarta.annotation.Nullable
        public OrganizationPatchRequestBodyBicMember1 getOrganizationPatchRequestBodyBicMember1() {
            return this.organizationPatchRequestBodyBicMember1;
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
                writer.writeObjectValue(null, this.getOrganizationPatchRequestBodyBicMember1());
            }
        }
        /**
         * Sets the organizationPatchRequestBody_bicMember1 property value. Composed type representation for type {@link OrganizationPatchRequestBodyBicMember1}
         * @param value Value to set for the organizationPatchRequestBody_bicMember1 property.
         */
        public void setOrganizationPatchRequestBodyBicMember1(@jakarta.annotation.Nullable final OrganizationPatchRequestBodyBicMember1 value) {
            this.organizationPatchRequestBodyBicMember1 = value;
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
     * Composed type wrapper for classes {@link OrganizationPatchRequestBodyCityMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class OrganizationPatchRequestBodyCity implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link OrganizationPatchRequestBodyCityMember1}
         */
        private OrganizationPatchRequestBodyCityMember1 organizationPatchRequestBodyCityMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link OrganizationPatchRequestBodyCity}
         */
        @jakarta.annotation.Nonnull
        public static OrganizationPatchRequestBodyCity createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final OrganizationPatchRequestBodyCity result = new OrganizationPatchRequestBodyCity();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setOrganizationPatchRequestBodyCityMember1(new OrganizationPatchRequestBodyCityMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getOrganizationPatchRequestBodyCityMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getOrganizationPatchRequestBodyCityMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the organizationPatchRequestBody_cityMember1 property value. Composed type representation for type {@link OrganizationPatchRequestBodyCityMember1}
         * @return a {@link OrganizationPatchRequestBodyCityMember1}
         */
        @jakarta.annotation.Nullable
        public OrganizationPatchRequestBodyCityMember1 getOrganizationPatchRequestBodyCityMember1() {
            return this.organizationPatchRequestBodyCityMember1;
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
                writer.writeObjectValue(null, this.getOrganizationPatchRequestBodyCityMember1());
            }
        }
        /**
         * Sets the organizationPatchRequestBody_cityMember1 property value. Composed type representation for type {@link OrganizationPatchRequestBodyCityMember1}
         * @param value Value to set for the organizationPatchRequestBody_cityMember1 property.
         */
        public void setOrganizationPatchRequestBodyCityMember1(@jakarta.annotation.Nullable final OrganizationPatchRequestBodyCityMember1 value) {
            this.organizationPatchRequestBodyCityMember1 = value;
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
     * Composed type wrapper for classes {@link OrganizationPatchRequestBodyEmailMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class OrganizationPatchRequestBodyEmail implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link OrganizationPatchRequestBodyEmailMember1}
         */
        private OrganizationPatchRequestBodyEmailMember1 organizationPatchRequestBodyEmailMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link OrganizationPatchRequestBodyEmail}
         */
        @jakarta.annotation.Nonnull
        public static OrganizationPatchRequestBodyEmail createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final OrganizationPatchRequestBodyEmail result = new OrganizationPatchRequestBodyEmail();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setOrganizationPatchRequestBodyEmailMember1(new OrganizationPatchRequestBodyEmailMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getOrganizationPatchRequestBodyEmailMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getOrganizationPatchRequestBodyEmailMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the organizationPatchRequestBody_emailMember1 property value. Composed type representation for type {@link OrganizationPatchRequestBodyEmailMember1}
         * @return a {@link OrganizationPatchRequestBodyEmailMember1}
         */
        @jakarta.annotation.Nullable
        public OrganizationPatchRequestBodyEmailMember1 getOrganizationPatchRequestBodyEmailMember1() {
            return this.organizationPatchRequestBodyEmailMember1;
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
                writer.writeObjectValue(null, this.getOrganizationPatchRequestBodyEmailMember1());
            }
        }
        /**
         * Sets the organizationPatchRequestBody_emailMember1 property value. Composed type representation for type {@link OrganizationPatchRequestBodyEmailMember1}
         * @param value Value to set for the organizationPatchRequestBody_emailMember1 property.
         */
        public void setOrganizationPatchRequestBodyEmailMember1(@jakarta.annotation.Nullable final OrganizationPatchRequestBodyEmailMember1 value) {
            this.organizationPatchRequestBodyEmailMember1 = value;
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
     * Composed type wrapper for classes {@link OrganizationPatchRequestBodyIbanMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class OrganizationPatchRequestBodyIban implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link OrganizationPatchRequestBodyIbanMember1}
         */
        private OrganizationPatchRequestBodyIbanMember1 organizationPatchRequestBodyIbanMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link OrganizationPatchRequestBodyIban}
         */
        @jakarta.annotation.Nonnull
        public static OrganizationPatchRequestBodyIban createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final OrganizationPatchRequestBodyIban result = new OrganizationPatchRequestBodyIban();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setOrganizationPatchRequestBodyIbanMember1(new OrganizationPatchRequestBodyIbanMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getOrganizationPatchRequestBodyIbanMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getOrganizationPatchRequestBodyIbanMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the organizationPatchRequestBody_ibanMember1 property value. Composed type representation for type {@link OrganizationPatchRequestBodyIbanMember1}
         * @return a {@link OrganizationPatchRequestBodyIbanMember1}
         */
        @jakarta.annotation.Nullable
        public OrganizationPatchRequestBodyIbanMember1 getOrganizationPatchRequestBodyIbanMember1() {
            return this.organizationPatchRequestBodyIbanMember1;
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
                writer.writeObjectValue(null, this.getOrganizationPatchRequestBodyIbanMember1());
            }
        }
        /**
         * Sets the organizationPatchRequestBody_ibanMember1 property value. Composed type representation for type {@link OrganizationPatchRequestBodyIbanMember1}
         * @param value Value to set for the organizationPatchRequestBody_ibanMember1 property.
         */
        public void setOrganizationPatchRequestBodyIbanMember1(@jakarta.annotation.Nullable final OrganizationPatchRequestBodyIbanMember1 value) {
            this.organizationPatchRequestBodyIbanMember1 = value;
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
     * Composed type wrapper for classes {@link OrganizationPatchRequestBodyLegalFormMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class OrganizationPatchRequestBodyLegalForm implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link OrganizationPatchRequestBodyLegalFormMember1}
         */
        private OrganizationPatchRequestBodyLegalFormMember1 organizationPatchRequestBodyLegalFormMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link OrganizationPatchRequestBodyLegalForm}
         */
        @jakarta.annotation.Nonnull
        public static OrganizationPatchRequestBodyLegalForm createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final OrganizationPatchRequestBodyLegalForm result = new OrganizationPatchRequestBodyLegalForm();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setOrganizationPatchRequestBodyLegalFormMember1(new OrganizationPatchRequestBodyLegalFormMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getOrganizationPatchRequestBodyLegalFormMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getOrganizationPatchRequestBodyLegalFormMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the organizationPatchRequestBody_legalFormMember1 property value. Composed type representation for type {@link OrganizationPatchRequestBodyLegalFormMember1}
         * @return a {@link OrganizationPatchRequestBodyLegalFormMember1}
         */
        @jakarta.annotation.Nullable
        public OrganizationPatchRequestBodyLegalFormMember1 getOrganizationPatchRequestBodyLegalFormMember1() {
            return this.organizationPatchRequestBodyLegalFormMember1;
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
                writer.writeObjectValue(null, this.getOrganizationPatchRequestBodyLegalFormMember1());
            }
        }
        /**
         * Sets the organizationPatchRequestBody_legalFormMember1 property value. Composed type representation for type {@link OrganizationPatchRequestBodyLegalFormMember1}
         * @param value Value to set for the organizationPatchRequestBody_legalFormMember1 property.
         */
        public void setOrganizationPatchRequestBodyLegalFormMember1(@jakarta.annotation.Nullable final OrganizationPatchRequestBodyLegalFormMember1 value) {
            this.organizationPatchRequestBodyLegalFormMember1 = value;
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
     * Composed type wrapper for classes {@link OrganizationPatchRequestBodyLegalNameMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class OrganizationPatchRequestBodyLegalName implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link OrganizationPatchRequestBodyLegalNameMember1}
         */
        private OrganizationPatchRequestBodyLegalNameMember1 organizationPatchRequestBodyLegalNameMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link OrganizationPatchRequestBodyLegalName}
         */
        @jakarta.annotation.Nonnull
        public static OrganizationPatchRequestBodyLegalName createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final OrganizationPatchRequestBodyLegalName result = new OrganizationPatchRequestBodyLegalName();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setOrganizationPatchRequestBodyLegalNameMember1(new OrganizationPatchRequestBodyLegalNameMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getOrganizationPatchRequestBodyLegalNameMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getOrganizationPatchRequestBodyLegalNameMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the organizationPatchRequestBody_legalNameMember1 property value. Composed type representation for type {@link OrganizationPatchRequestBodyLegalNameMember1}
         * @return a {@link OrganizationPatchRequestBodyLegalNameMember1}
         */
        @jakarta.annotation.Nullable
        public OrganizationPatchRequestBodyLegalNameMember1 getOrganizationPatchRequestBodyLegalNameMember1() {
            return this.organizationPatchRequestBodyLegalNameMember1;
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
                writer.writeObjectValue(null, this.getOrganizationPatchRequestBodyLegalNameMember1());
            }
        }
        /**
         * Sets the organizationPatchRequestBody_legalNameMember1 property value. Composed type representation for type {@link OrganizationPatchRequestBodyLegalNameMember1}
         * @param value Value to set for the organizationPatchRequestBody_legalNameMember1 property.
         */
        public void setOrganizationPatchRequestBodyLegalNameMember1(@jakarta.annotation.Nullable final OrganizationPatchRequestBodyLegalNameMember1 value) {
            this.organizationPatchRequestBodyLegalNameMember1 = value;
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
     * Composed type wrapper for classes {@link OrganizationPatchRequestBodyPhoneMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class OrganizationPatchRequestBodyPhone implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link OrganizationPatchRequestBodyPhoneMember1}
         */
        private OrganizationPatchRequestBodyPhoneMember1 organizationPatchRequestBodyPhoneMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link OrganizationPatchRequestBodyPhone}
         */
        @jakarta.annotation.Nonnull
        public static OrganizationPatchRequestBodyPhone createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final OrganizationPatchRequestBodyPhone result = new OrganizationPatchRequestBodyPhone();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setOrganizationPatchRequestBodyPhoneMember1(new OrganizationPatchRequestBodyPhoneMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getOrganizationPatchRequestBodyPhoneMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getOrganizationPatchRequestBodyPhoneMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the organizationPatchRequestBody_phoneMember1 property value. Composed type representation for type {@link OrganizationPatchRequestBodyPhoneMember1}
         * @return a {@link OrganizationPatchRequestBodyPhoneMember1}
         */
        @jakarta.annotation.Nullable
        public OrganizationPatchRequestBodyPhoneMember1 getOrganizationPatchRequestBodyPhoneMember1() {
            return this.organizationPatchRequestBodyPhoneMember1;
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
                writer.writeObjectValue(null, this.getOrganizationPatchRequestBodyPhoneMember1());
            }
        }
        /**
         * Sets the organizationPatchRequestBody_phoneMember1 property value. Composed type representation for type {@link OrganizationPatchRequestBodyPhoneMember1}
         * @param value Value to set for the organizationPatchRequestBody_phoneMember1 property.
         */
        public void setOrganizationPatchRequestBodyPhoneMember1(@jakarta.annotation.Nullable final OrganizationPatchRequestBodyPhoneMember1 value) {
            this.organizationPatchRequestBodyPhoneMember1 = value;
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
     * Composed type wrapper for classes {@link OrganizationPatchRequestBodySupportEmailMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class OrganizationPatchRequestBodySupportEmail implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link OrganizationPatchRequestBodySupportEmailMember1}
         */
        private OrganizationPatchRequestBodySupportEmailMember1 organizationPatchRequestBodySupportEmailMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link OrganizationPatchRequestBodySupportEmail}
         */
        @jakarta.annotation.Nonnull
        public static OrganizationPatchRequestBodySupportEmail createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final OrganizationPatchRequestBodySupportEmail result = new OrganizationPatchRequestBodySupportEmail();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setOrganizationPatchRequestBodySupportEmailMember1(new OrganizationPatchRequestBodySupportEmailMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getOrganizationPatchRequestBodySupportEmailMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getOrganizationPatchRequestBodySupportEmailMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the organizationPatchRequestBody_supportEmailMember1 property value. Composed type representation for type {@link OrganizationPatchRequestBodySupportEmailMember1}
         * @return a {@link OrganizationPatchRequestBodySupportEmailMember1}
         */
        @jakarta.annotation.Nullable
        public OrganizationPatchRequestBodySupportEmailMember1 getOrganizationPatchRequestBodySupportEmailMember1() {
            return this.organizationPatchRequestBodySupportEmailMember1;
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
                writer.writeObjectValue(null, this.getOrganizationPatchRequestBodySupportEmailMember1());
            }
        }
        /**
         * Sets the organizationPatchRequestBody_supportEmailMember1 property value. Composed type representation for type {@link OrganizationPatchRequestBodySupportEmailMember1}
         * @param value Value to set for the organizationPatchRequestBody_supportEmailMember1 property.
         */
        public void setOrganizationPatchRequestBodySupportEmailMember1(@jakarta.annotation.Nullable final OrganizationPatchRequestBodySupportEmailMember1 value) {
            this.organizationPatchRequestBodySupportEmailMember1 = value;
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
     * Composed type wrapper for classes {@link OrganizationPatchRequestBodyVatNumberMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class OrganizationPatchRequestBodyVatNumber implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link OrganizationPatchRequestBodyVatNumberMember1}
         */
        private OrganizationPatchRequestBodyVatNumberMember1 organizationPatchRequestBodyVatNumberMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link OrganizationPatchRequestBodyVatNumber}
         */
        @jakarta.annotation.Nonnull
        public static OrganizationPatchRequestBodyVatNumber createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final OrganizationPatchRequestBodyVatNumber result = new OrganizationPatchRequestBodyVatNumber();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setOrganizationPatchRequestBodyVatNumberMember1(new OrganizationPatchRequestBodyVatNumberMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getOrganizationPatchRequestBodyVatNumberMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getOrganizationPatchRequestBodyVatNumberMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the organizationPatchRequestBody_vatNumberMember1 property value. Composed type representation for type {@link OrganizationPatchRequestBodyVatNumberMember1}
         * @return a {@link OrganizationPatchRequestBodyVatNumberMember1}
         */
        @jakarta.annotation.Nullable
        public OrganizationPatchRequestBodyVatNumberMember1 getOrganizationPatchRequestBodyVatNumberMember1() {
            return this.organizationPatchRequestBodyVatNumberMember1;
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
                writer.writeObjectValue(null, this.getOrganizationPatchRequestBodyVatNumberMember1());
            }
        }
        /**
         * Sets the organizationPatchRequestBody_vatNumberMember1 property value. Composed type representation for type {@link OrganizationPatchRequestBodyVatNumberMember1}
         * @param value Value to set for the organizationPatchRequestBody_vatNumberMember1 property.
         */
        public void setOrganizationPatchRequestBodyVatNumberMember1(@jakarta.annotation.Nullable final OrganizationPatchRequestBodyVatNumberMember1 value) {
            this.organizationPatchRequestBodyVatNumberMember1 = value;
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
     * Composed type wrapper for classes {@link OrganizationPatchRequestBodyWebsiteMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class OrganizationPatchRequestBodyWebsite implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link OrganizationPatchRequestBodyWebsiteMember1}
         */
        private OrganizationPatchRequestBodyWebsiteMember1 organizationPatchRequestBodyWebsiteMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link OrganizationPatchRequestBodyWebsite}
         */
        @jakarta.annotation.Nonnull
        public static OrganizationPatchRequestBodyWebsite createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final OrganizationPatchRequestBodyWebsite result = new OrganizationPatchRequestBodyWebsite();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setOrganizationPatchRequestBodyWebsiteMember1(new OrganizationPatchRequestBodyWebsiteMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getOrganizationPatchRequestBodyWebsiteMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getOrganizationPatchRequestBodyWebsiteMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the organizationPatchRequestBody_websiteMember1 property value. Composed type representation for type {@link OrganizationPatchRequestBodyWebsiteMember1}
         * @return a {@link OrganizationPatchRequestBodyWebsiteMember1}
         */
        @jakarta.annotation.Nullable
        public OrganizationPatchRequestBodyWebsiteMember1 getOrganizationPatchRequestBodyWebsiteMember1() {
            return this.organizationPatchRequestBodyWebsiteMember1;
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
                writer.writeObjectValue(null, this.getOrganizationPatchRequestBodyWebsiteMember1());
            }
        }
        /**
         * Sets the organizationPatchRequestBody_websiteMember1 property value. Composed type representation for type {@link OrganizationPatchRequestBodyWebsiteMember1}
         * @param value Value to set for the organizationPatchRequestBody_websiteMember1 property.
         */
        public void setOrganizationPatchRequestBodyWebsiteMember1(@jakarta.annotation.Nullable final OrganizationPatchRequestBodyWebsiteMember1 value) {
            this.organizationPatchRequestBodyWebsiteMember1 = value;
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
     * Composed type wrapper for classes {@link OrganizationPatchRequestBodyZipCodeMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class OrganizationPatchRequestBodyZipCode implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link OrganizationPatchRequestBodyZipCodeMember1}
         */
        private OrganizationPatchRequestBodyZipCodeMember1 organizationPatchRequestBodyZipCodeMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link OrganizationPatchRequestBodyZipCode}
         */
        @jakarta.annotation.Nonnull
        public static OrganizationPatchRequestBodyZipCode createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final OrganizationPatchRequestBodyZipCode result = new OrganizationPatchRequestBodyZipCode();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setOrganizationPatchRequestBodyZipCodeMember1(new OrganizationPatchRequestBodyZipCodeMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getOrganizationPatchRequestBodyZipCodeMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getOrganizationPatchRequestBodyZipCodeMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the organizationPatchRequestBody_zipCodeMember1 property value. Composed type representation for type {@link OrganizationPatchRequestBodyZipCodeMember1}
         * @return a {@link OrganizationPatchRequestBodyZipCodeMember1}
         */
        @jakarta.annotation.Nullable
        public OrganizationPatchRequestBodyZipCodeMember1 getOrganizationPatchRequestBodyZipCodeMember1() {
            return this.organizationPatchRequestBodyZipCodeMember1;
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
                writer.writeObjectValue(null, this.getOrganizationPatchRequestBodyZipCodeMember1());
            }
        }
        /**
         * Sets the organizationPatchRequestBody_zipCodeMember1 property value. Composed type representation for type {@link OrganizationPatchRequestBodyZipCodeMember1}
         * @param value Value to set for the organizationPatchRequestBody_zipCodeMember1 property.
         */
        public void setOrganizationPatchRequestBodyZipCodeMember1(@jakarta.annotation.Nullable final OrganizationPatchRequestBodyZipCodeMember1 value) {
            this.organizationPatchRequestBodyZipCodeMember1 = value;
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
