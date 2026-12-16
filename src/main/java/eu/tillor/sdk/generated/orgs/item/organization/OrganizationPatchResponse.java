package eu.tillor.sdk.generated.orgs.item.organization;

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
public class OrganizationPatchResponse implements AdditionalDataHolder, Parsable {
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
    private OrganizationPatchResponseAddress address;
    /**
     * The backgroundImage property
     */
    private OrganizationPatchResponseBackgroundImage backgroundImage;
    /**
     * The bic property
     */
    private OrganizationPatchResponseBic bic;
    /**
     * The city property
     */
    private OrganizationPatchResponseCity city;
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
    private OrganizationPatchResponseEmail email;
    /**
     * The iban property
     */
    private OrganizationPatchResponseIban iban;
    /**
     * The id property
     */
    private String id;
    /**
     * The legalForm property
     */
    private OrganizationPatchResponseLegalForm legalForm;
    /**
     * The legalName property
     */
    private OrganizationPatchResponseLegalName legalName;
    /**
     * The locale property
     */
    private String locale;
    /**
     * The logo property
     */
    private OrganizationPatchResponseLogo logo;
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
    private OrganizationPatchResponsePhone phone;
    /**
     * The supportEmail property
     */
    private OrganizationPatchResponseSupportEmail supportEmail;
    /**
     * The vatNumber property
     */
    private OrganizationPatchResponseVatNumber vatNumber;
    /**
     * The website property
     */
    private OrganizationPatchResponseWebsite website;
    /**
     * The zipCode property
     */
    private OrganizationPatchResponseZipCode zipCode;
    /**
     * Instantiates a new {@link OrganizationPatchResponse} and sets the default values.
     */
    public OrganizationPatchResponse() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link OrganizationPatchResponse}
     */
    @jakarta.annotation.Nonnull
    public static OrganizationPatchResponse createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new OrganizationPatchResponse();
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
     * @return a {@link OrganizationPatchResponseAddress}
     */
    @jakarta.annotation.Nullable
    public OrganizationPatchResponseAddress getAddress() {
        return this.address;
    }
    /**
     * Gets the backgroundImage property value. The backgroundImage property
     * @return a {@link OrganizationPatchResponseBackgroundImage}
     */
    @jakarta.annotation.Nullable
    public OrganizationPatchResponseBackgroundImage getBackgroundImage() {
        return this.backgroundImage;
    }
    /**
     * Gets the bic property value. The bic property
     * @return a {@link OrganizationPatchResponseBic}
     */
    @jakarta.annotation.Nullable
    public OrganizationPatchResponseBic getBic() {
        return this.bic;
    }
    /**
     * Gets the city property value. The city property
     * @return a {@link OrganizationPatchResponseCity}
     */
    @jakarta.annotation.Nullable
    public OrganizationPatchResponseCity getCity() {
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
     * @return a {@link OrganizationPatchResponseEmail}
     */
    @jakarta.annotation.Nullable
    public OrganizationPatchResponseEmail getEmail() {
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
        deserializerMap.put("address", (n) -> { this.setAddress(n.getObjectValue(OrganizationPatchResponseAddress::createFromDiscriminatorValue)); });
        deserializerMap.put("backgroundImage", (n) -> { this.setBackgroundImage(n.getObjectValue(OrganizationPatchResponseBackgroundImage::createFromDiscriminatorValue)); });
        deserializerMap.put("bic", (n) -> { this.setBic(n.getObjectValue(OrganizationPatchResponseBic::createFromDiscriminatorValue)); });
        deserializerMap.put("city", (n) -> { this.setCity(n.getObjectValue(OrganizationPatchResponseCity::createFromDiscriminatorValue)); });
        deserializerMap.put("country", (n) -> { this.setCountry(n.getStringValue()); });
        deserializerMap.put("currency", (n) -> { this.setCurrency(n.getStringValue()); });
        deserializerMap.put("email", (n) -> { this.setEmail(n.getObjectValue(OrganizationPatchResponseEmail::createFromDiscriminatorValue)); });
        deserializerMap.put("iban", (n) -> { this.setIban(n.getObjectValue(OrganizationPatchResponseIban::createFromDiscriminatorValue)); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("legalForm", (n) -> { this.setLegalForm(n.getObjectValue(OrganizationPatchResponseLegalForm::createFromDiscriminatorValue)); });
        deserializerMap.put("legalName", (n) -> { this.setLegalName(n.getObjectValue(OrganizationPatchResponseLegalName::createFromDiscriminatorValue)); });
        deserializerMap.put("locale", (n) -> { this.setLocale(n.getStringValue()); });
        deserializerMap.put("logo", (n) -> { this.setLogo(n.getObjectValue(OrganizationPatchResponseLogo::createFromDiscriminatorValue)); });
        deserializerMap.put("maintenanceMode", (n) -> { this.setMaintenanceMode(n.getBooleanValue()); });
        deserializerMap.put("name", (n) -> { this.setName(n.getStringValue()); });
        deserializerMap.put("phone", (n) -> { this.setPhone(n.getObjectValue(OrganizationPatchResponsePhone::createFromDiscriminatorValue)); });
        deserializerMap.put("supportEmail", (n) -> { this.setSupportEmail(n.getObjectValue(OrganizationPatchResponseSupportEmail::createFromDiscriminatorValue)); });
        deserializerMap.put("vatNumber", (n) -> { this.setVatNumber(n.getObjectValue(OrganizationPatchResponseVatNumber::createFromDiscriminatorValue)); });
        deserializerMap.put("website", (n) -> { this.setWebsite(n.getObjectValue(OrganizationPatchResponseWebsite::createFromDiscriminatorValue)); });
        deserializerMap.put("zipCode", (n) -> { this.setZipCode(n.getObjectValue(OrganizationPatchResponseZipCode::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the iban property value. The iban property
     * @return a {@link OrganizationPatchResponseIban}
     */
    @jakarta.annotation.Nullable
    public OrganizationPatchResponseIban getIban() {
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
     * @return a {@link OrganizationPatchResponseLegalForm}
     */
    @jakarta.annotation.Nullable
    public OrganizationPatchResponseLegalForm getLegalForm() {
        return this.legalForm;
    }
    /**
     * Gets the legalName property value. The legalName property
     * @return a {@link OrganizationPatchResponseLegalName}
     */
    @jakarta.annotation.Nullable
    public OrganizationPatchResponseLegalName getLegalName() {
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
     * @return a {@link OrganizationPatchResponseLogo}
     */
    @jakarta.annotation.Nullable
    public OrganizationPatchResponseLogo getLogo() {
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
     * @return a {@link OrganizationPatchResponsePhone}
     */
    @jakarta.annotation.Nullable
    public OrganizationPatchResponsePhone getPhone() {
        return this.phone;
    }
    /**
     * Gets the supportEmail property value. The supportEmail property
     * @return a {@link OrganizationPatchResponseSupportEmail}
     */
    @jakarta.annotation.Nullable
    public OrganizationPatchResponseSupportEmail getSupportEmail() {
        return this.supportEmail;
    }
    /**
     * Gets the vatNumber property value. The vatNumber property
     * @return a {@link OrganizationPatchResponseVatNumber}
     */
    @jakarta.annotation.Nullable
    public OrganizationPatchResponseVatNumber getVatNumber() {
        return this.vatNumber;
    }
    /**
     * Gets the website property value. The website property
     * @return a {@link OrganizationPatchResponseWebsite}
     */
    @jakarta.annotation.Nullable
    public OrganizationPatchResponseWebsite getWebsite() {
        return this.website;
    }
    /**
     * Gets the zipCode property value. The zipCode property
     * @return a {@link OrganizationPatchResponseZipCode}
     */
    @jakarta.annotation.Nullable
    public OrganizationPatchResponseZipCode getZipCode() {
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
    public void setAddress(@jakarta.annotation.Nullable final OrganizationPatchResponseAddress value) {
        this.address = value;
    }
    /**
     * Sets the backgroundImage property value. The backgroundImage property
     * @param value Value to set for the backgroundImage property.
     */
    public void setBackgroundImage(@jakarta.annotation.Nullable final OrganizationPatchResponseBackgroundImage value) {
        this.backgroundImage = value;
    }
    /**
     * Sets the bic property value. The bic property
     * @param value Value to set for the bic property.
     */
    public void setBic(@jakarta.annotation.Nullable final OrganizationPatchResponseBic value) {
        this.bic = value;
    }
    /**
     * Sets the city property value. The city property
     * @param value Value to set for the city property.
     */
    public void setCity(@jakarta.annotation.Nullable final OrganizationPatchResponseCity value) {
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
    public void setEmail(@jakarta.annotation.Nullable final OrganizationPatchResponseEmail value) {
        this.email = value;
    }
    /**
     * Sets the iban property value. The iban property
     * @param value Value to set for the iban property.
     */
    public void setIban(@jakarta.annotation.Nullable final OrganizationPatchResponseIban value) {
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
    public void setLegalForm(@jakarta.annotation.Nullable final OrganizationPatchResponseLegalForm value) {
        this.legalForm = value;
    }
    /**
     * Sets the legalName property value. The legalName property
     * @param value Value to set for the legalName property.
     */
    public void setLegalName(@jakarta.annotation.Nullable final OrganizationPatchResponseLegalName value) {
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
    public void setLogo(@jakarta.annotation.Nullable final OrganizationPatchResponseLogo value) {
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
    public void setPhone(@jakarta.annotation.Nullable final OrganizationPatchResponsePhone value) {
        this.phone = value;
    }
    /**
     * Sets the supportEmail property value. The supportEmail property
     * @param value Value to set for the supportEmail property.
     */
    public void setSupportEmail(@jakarta.annotation.Nullable final OrganizationPatchResponseSupportEmail value) {
        this.supportEmail = value;
    }
    /**
     * Sets the vatNumber property value. The vatNumber property
     * @param value Value to set for the vatNumber property.
     */
    public void setVatNumber(@jakarta.annotation.Nullable final OrganizationPatchResponseVatNumber value) {
        this.vatNumber = value;
    }
    /**
     * Sets the website property value. The website property
     * @param value Value to set for the website property.
     */
    public void setWebsite(@jakarta.annotation.Nullable final OrganizationPatchResponseWebsite value) {
        this.website = value;
    }
    /**
     * Sets the zipCode property value. The zipCode property
     * @param value Value to set for the zipCode property.
     */
    public void setZipCode(@jakarta.annotation.Nullable final OrganizationPatchResponseZipCode value) {
        this.zipCode = value;
    }
    /**
     * Composed type wrapper for classes {@link OrganizationPatchResponseAddressMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class OrganizationPatchResponseAddress implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link OrganizationPatchResponseAddressMember1}
         */
        private OrganizationPatchResponseAddressMember1 organizationPatchResponseAddressMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link OrganizationPatchResponseAddress}
         */
        @jakarta.annotation.Nonnull
        public static OrganizationPatchResponseAddress createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final OrganizationPatchResponseAddress result = new OrganizationPatchResponseAddress();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setOrganizationPatchResponseAddressMember1(new OrganizationPatchResponseAddressMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getOrganizationPatchResponseAddressMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getOrganizationPatchResponseAddressMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the organizationPatchResponse_addressMember1 property value. Composed type representation for type {@link OrganizationPatchResponseAddressMember1}
         * @return a {@link OrganizationPatchResponseAddressMember1}
         */
        @jakarta.annotation.Nullable
        public OrganizationPatchResponseAddressMember1 getOrganizationPatchResponseAddressMember1() {
            return this.organizationPatchResponseAddressMember1;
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
                writer.writeObjectValue(null, this.getOrganizationPatchResponseAddressMember1());
            }
        }
        /**
         * Sets the organizationPatchResponse_addressMember1 property value. Composed type representation for type {@link OrganizationPatchResponseAddressMember1}
         * @param value Value to set for the organizationPatchResponse_addressMember1 property.
         */
        public void setOrganizationPatchResponseAddressMember1(@jakarta.annotation.Nullable final OrganizationPatchResponseAddressMember1 value) {
            this.organizationPatchResponseAddressMember1 = value;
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
     * Composed type wrapper for classes {@link OrganizationPatchResponseBackgroundImageMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class OrganizationPatchResponseBackgroundImage implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link OrganizationPatchResponseBackgroundImageMember1}
         */
        private OrganizationPatchResponseBackgroundImageMember1 organizationPatchResponseBackgroundImageMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link OrganizationPatchResponseBackgroundImage}
         */
        @jakarta.annotation.Nonnull
        public static OrganizationPatchResponseBackgroundImage createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final OrganizationPatchResponseBackgroundImage result = new OrganizationPatchResponseBackgroundImage();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setOrganizationPatchResponseBackgroundImageMember1(new OrganizationPatchResponseBackgroundImageMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getOrganizationPatchResponseBackgroundImageMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getOrganizationPatchResponseBackgroundImageMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the organizationPatchResponse_backgroundImageMember1 property value. Composed type representation for type {@link OrganizationPatchResponseBackgroundImageMember1}
         * @return a {@link OrganizationPatchResponseBackgroundImageMember1}
         */
        @jakarta.annotation.Nullable
        public OrganizationPatchResponseBackgroundImageMember1 getOrganizationPatchResponseBackgroundImageMember1() {
            return this.organizationPatchResponseBackgroundImageMember1;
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
                writer.writeObjectValue(null, this.getOrganizationPatchResponseBackgroundImageMember1());
            }
        }
        /**
         * Sets the organizationPatchResponse_backgroundImageMember1 property value. Composed type representation for type {@link OrganizationPatchResponseBackgroundImageMember1}
         * @param value Value to set for the organizationPatchResponse_backgroundImageMember1 property.
         */
        public void setOrganizationPatchResponseBackgroundImageMember1(@jakarta.annotation.Nullable final OrganizationPatchResponseBackgroundImageMember1 value) {
            this.organizationPatchResponseBackgroundImageMember1 = value;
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
     * Composed type wrapper for classes {@link OrganizationPatchResponseBicMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class OrganizationPatchResponseBic implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link OrganizationPatchResponseBicMember1}
         */
        private OrganizationPatchResponseBicMember1 organizationPatchResponseBicMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link OrganizationPatchResponseBic}
         */
        @jakarta.annotation.Nonnull
        public static OrganizationPatchResponseBic createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final OrganizationPatchResponseBic result = new OrganizationPatchResponseBic();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setOrganizationPatchResponseBicMember1(new OrganizationPatchResponseBicMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getOrganizationPatchResponseBicMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getOrganizationPatchResponseBicMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the organizationPatchResponse_bicMember1 property value. Composed type representation for type {@link OrganizationPatchResponseBicMember1}
         * @return a {@link OrganizationPatchResponseBicMember1}
         */
        @jakarta.annotation.Nullable
        public OrganizationPatchResponseBicMember1 getOrganizationPatchResponseBicMember1() {
            return this.organizationPatchResponseBicMember1;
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
                writer.writeObjectValue(null, this.getOrganizationPatchResponseBicMember1());
            }
        }
        /**
         * Sets the organizationPatchResponse_bicMember1 property value. Composed type representation for type {@link OrganizationPatchResponseBicMember1}
         * @param value Value to set for the organizationPatchResponse_bicMember1 property.
         */
        public void setOrganizationPatchResponseBicMember1(@jakarta.annotation.Nullable final OrganizationPatchResponseBicMember1 value) {
            this.organizationPatchResponseBicMember1 = value;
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
     * Composed type wrapper for classes {@link OrganizationPatchResponseCityMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class OrganizationPatchResponseCity implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link OrganizationPatchResponseCityMember1}
         */
        private OrganizationPatchResponseCityMember1 organizationPatchResponseCityMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link OrganizationPatchResponseCity}
         */
        @jakarta.annotation.Nonnull
        public static OrganizationPatchResponseCity createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final OrganizationPatchResponseCity result = new OrganizationPatchResponseCity();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setOrganizationPatchResponseCityMember1(new OrganizationPatchResponseCityMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getOrganizationPatchResponseCityMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getOrganizationPatchResponseCityMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the organizationPatchResponse_cityMember1 property value. Composed type representation for type {@link OrganizationPatchResponseCityMember1}
         * @return a {@link OrganizationPatchResponseCityMember1}
         */
        @jakarta.annotation.Nullable
        public OrganizationPatchResponseCityMember1 getOrganizationPatchResponseCityMember1() {
            return this.organizationPatchResponseCityMember1;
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
                writer.writeObjectValue(null, this.getOrganizationPatchResponseCityMember1());
            }
        }
        /**
         * Sets the organizationPatchResponse_cityMember1 property value. Composed type representation for type {@link OrganizationPatchResponseCityMember1}
         * @param value Value to set for the organizationPatchResponse_cityMember1 property.
         */
        public void setOrganizationPatchResponseCityMember1(@jakarta.annotation.Nullable final OrganizationPatchResponseCityMember1 value) {
            this.organizationPatchResponseCityMember1 = value;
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
     * Composed type wrapper for classes {@link OrganizationPatchResponseEmailMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class OrganizationPatchResponseEmail implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link OrganizationPatchResponseEmailMember1}
         */
        private OrganizationPatchResponseEmailMember1 organizationPatchResponseEmailMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link OrganizationPatchResponseEmail}
         */
        @jakarta.annotation.Nonnull
        public static OrganizationPatchResponseEmail createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final OrganizationPatchResponseEmail result = new OrganizationPatchResponseEmail();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setOrganizationPatchResponseEmailMember1(new OrganizationPatchResponseEmailMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getOrganizationPatchResponseEmailMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getOrganizationPatchResponseEmailMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the organizationPatchResponse_emailMember1 property value. Composed type representation for type {@link OrganizationPatchResponseEmailMember1}
         * @return a {@link OrganizationPatchResponseEmailMember1}
         */
        @jakarta.annotation.Nullable
        public OrganizationPatchResponseEmailMember1 getOrganizationPatchResponseEmailMember1() {
            return this.organizationPatchResponseEmailMember1;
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
                writer.writeObjectValue(null, this.getOrganizationPatchResponseEmailMember1());
            }
        }
        /**
         * Sets the organizationPatchResponse_emailMember1 property value. Composed type representation for type {@link OrganizationPatchResponseEmailMember1}
         * @param value Value to set for the organizationPatchResponse_emailMember1 property.
         */
        public void setOrganizationPatchResponseEmailMember1(@jakarta.annotation.Nullable final OrganizationPatchResponseEmailMember1 value) {
            this.organizationPatchResponseEmailMember1 = value;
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
     * Composed type wrapper for classes {@link OrganizationPatchResponseIbanMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class OrganizationPatchResponseIban implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link OrganizationPatchResponseIbanMember1}
         */
        private OrganizationPatchResponseIbanMember1 organizationPatchResponseIbanMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link OrganizationPatchResponseIban}
         */
        @jakarta.annotation.Nonnull
        public static OrganizationPatchResponseIban createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final OrganizationPatchResponseIban result = new OrganizationPatchResponseIban();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setOrganizationPatchResponseIbanMember1(new OrganizationPatchResponseIbanMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getOrganizationPatchResponseIbanMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getOrganizationPatchResponseIbanMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the organizationPatchResponse_ibanMember1 property value. Composed type representation for type {@link OrganizationPatchResponseIbanMember1}
         * @return a {@link OrganizationPatchResponseIbanMember1}
         */
        @jakarta.annotation.Nullable
        public OrganizationPatchResponseIbanMember1 getOrganizationPatchResponseIbanMember1() {
            return this.organizationPatchResponseIbanMember1;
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
                writer.writeObjectValue(null, this.getOrganizationPatchResponseIbanMember1());
            }
        }
        /**
         * Sets the organizationPatchResponse_ibanMember1 property value. Composed type representation for type {@link OrganizationPatchResponseIbanMember1}
         * @param value Value to set for the organizationPatchResponse_ibanMember1 property.
         */
        public void setOrganizationPatchResponseIbanMember1(@jakarta.annotation.Nullable final OrganizationPatchResponseIbanMember1 value) {
            this.organizationPatchResponseIbanMember1 = value;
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
     * Composed type wrapper for classes {@link OrganizationPatchResponseLegalFormMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class OrganizationPatchResponseLegalForm implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link OrganizationPatchResponseLegalFormMember1}
         */
        private OrganizationPatchResponseLegalFormMember1 organizationPatchResponseLegalFormMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link OrganizationPatchResponseLegalForm}
         */
        @jakarta.annotation.Nonnull
        public static OrganizationPatchResponseLegalForm createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final OrganizationPatchResponseLegalForm result = new OrganizationPatchResponseLegalForm();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setOrganizationPatchResponseLegalFormMember1(new OrganizationPatchResponseLegalFormMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getOrganizationPatchResponseLegalFormMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getOrganizationPatchResponseLegalFormMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the organizationPatchResponse_legalFormMember1 property value. Composed type representation for type {@link OrganizationPatchResponseLegalFormMember1}
         * @return a {@link OrganizationPatchResponseLegalFormMember1}
         */
        @jakarta.annotation.Nullable
        public OrganizationPatchResponseLegalFormMember1 getOrganizationPatchResponseLegalFormMember1() {
            return this.organizationPatchResponseLegalFormMember1;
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
                writer.writeObjectValue(null, this.getOrganizationPatchResponseLegalFormMember1());
            }
        }
        /**
         * Sets the organizationPatchResponse_legalFormMember1 property value. Composed type representation for type {@link OrganizationPatchResponseLegalFormMember1}
         * @param value Value to set for the organizationPatchResponse_legalFormMember1 property.
         */
        public void setOrganizationPatchResponseLegalFormMember1(@jakarta.annotation.Nullable final OrganizationPatchResponseLegalFormMember1 value) {
            this.organizationPatchResponseLegalFormMember1 = value;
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
     * Composed type wrapper for classes {@link OrganizationPatchResponseLegalNameMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class OrganizationPatchResponseLegalName implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link OrganizationPatchResponseLegalNameMember1}
         */
        private OrganizationPatchResponseLegalNameMember1 organizationPatchResponseLegalNameMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link OrganizationPatchResponseLegalName}
         */
        @jakarta.annotation.Nonnull
        public static OrganizationPatchResponseLegalName createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final OrganizationPatchResponseLegalName result = new OrganizationPatchResponseLegalName();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setOrganizationPatchResponseLegalNameMember1(new OrganizationPatchResponseLegalNameMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getOrganizationPatchResponseLegalNameMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getOrganizationPatchResponseLegalNameMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the organizationPatchResponse_legalNameMember1 property value. Composed type representation for type {@link OrganizationPatchResponseLegalNameMember1}
         * @return a {@link OrganizationPatchResponseLegalNameMember1}
         */
        @jakarta.annotation.Nullable
        public OrganizationPatchResponseLegalNameMember1 getOrganizationPatchResponseLegalNameMember1() {
            return this.organizationPatchResponseLegalNameMember1;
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
                writer.writeObjectValue(null, this.getOrganizationPatchResponseLegalNameMember1());
            }
        }
        /**
         * Sets the organizationPatchResponse_legalNameMember1 property value. Composed type representation for type {@link OrganizationPatchResponseLegalNameMember1}
         * @param value Value to set for the organizationPatchResponse_legalNameMember1 property.
         */
        public void setOrganizationPatchResponseLegalNameMember1(@jakarta.annotation.Nullable final OrganizationPatchResponseLegalNameMember1 value) {
            this.organizationPatchResponseLegalNameMember1 = value;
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
     * Composed type wrapper for classes {@link OrganizationPatchResponseLogoMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class OrganizationPatchResponseLogo implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link OrganizationPatchResponseLogoMember1}
         */
        private OrganizationPatchResponseLogoMember1 organizationPatchResponseLogoMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link OrganizationPatchResponseLogo}
         */
        @jakarta.annotation.Nonnull
        public static OrganizationPatchResponseLogo createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final OrganizationPatchResponseLogo result = new OrganizationPatchResponseLogo();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setOrganizationPatchResponseLogoMember1(new OrganizationPatchResponseLogoMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getOrganizationPatchResponseLogoMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getOrganizationPatchResponseLogoMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the organizationPatchResponse_logoMember1 property value. Composed type representation for type {@link OrganizationPatchResponseLogoMember1}
         * @return a {@link OrganizationPatchResponseLogoMember1}
         */
        @jakarta.annotation.Nullable
        public OrganizationPatchResponseLogoMember1 getOrganizationPatchResponseLogoMember1() {
            return this.organizationPatchResponseLogoMember1;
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
                writer.writeObjectValue(null, this.getOrganizationPatchResponseLogoMember1());
            }
        }
        /**
         * Sets the organizationPatchResponse_logoMember1 property value. Composed type representation for type {@link OrganizationPatchResponseLogoMember1}
         * @param value Value to set for the organizationPatchResponse_logoMember1 property.
         */
        public void setOrganizationPatchResponseLogoMember1(@jakarta.annotation.Nullable final OrganizationPatchResponseLogoMember1 value) {
            this.organizationPatchResponseLogoMember1 = value;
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
     * Composed type wrapper for classes {@link OrganizationPatchResponsePhoneMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class OrganizationPatchResponsePhone implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link OrganizationPatchResponsePhoneMember1}
         */
        private OrganizationPatchResponsePhoneMember1 organizationPatchResponsePhoneMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link OrganizationPatchResponsePhone}
         */
        @jakarta.annotation.Nonnull
        public static OrganizationPatchResponsePhone createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final OrganizationPatchResponsePhone result = new OrganizationPatchResponsePhone();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setOrganizationPatchResponsePhoneMember1(new OrganizationPatchResponsePhoneMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getOrganizationPatchResponsePhoneMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getOrganizationPatchResponsePhoneMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the organizationPatchResponse_phoneMember1 property value. Composed type representation for type {@link OrganizationPatchResponsePhoneMember1}
         * @return a {@link OrganizationPatchResponsePhoneMember1}
         */
        @jakarta.annotation.Nullable
        public OrganizationPatchResponsePhoneMember1 getOrganizationPatchResponsePhoneMember1() {
            return this.organizationPatchResponsePhoneMember1;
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
                writer.writeObjectValue(null, this.getOrganizationPatchResponsePhoneMember1());
            }
        }
        /**
         * Sets the organizationPatchResponse_phoneMember1 property value. Composed type representation for type {@link OrganizationPatchResponsePhoneMember1}
         * @param value Value to set for the organizationPatchResponse_phoneMember1 property.
         */
        public void setOrganizationPatchResponsePhoneMember1(@jakarta.annotation.Nullable final OrganizationPatchResponsePhoneMember1 value) {
            this.organizationPatchResponsePhoneMember1 = value;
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
     * Composed type wrapper for classes {@link OrganizationPatchResponseSupportEmailMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class OrganizationPatchResponseSupportEmail implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link OrganizationPatchResponseSupportEmailMember1}
         */
        private OrganizationPatchResponseSupportEmailMember1 organizationPatchResponseSupportEmailMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link OrganizationPatchResponseSupportEmail}
         */
        @jakarta.annotation.Nonnull
        public static OrganizationPatchResponseSupportEmail createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final OrganizationPatchResponseSupportEmail result = new OrganizationPatchResponseSupportEmail();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setOrganizationPatchResponseSupportEmailMember1(new OrganizationPatchResponseSupportEmailMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getOrganizationPatchResponseSupportEmailMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getOrganizationPatchResponseSupportEmailMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the organizationPatchResponse_supportEmailMember1 property value. Composed type representation for type {@link OrganizationPatchResponseSupportEmailMember1}
         * @return a {@link OrganizationPatchResponseSupportEmailMember1}
         */
        @jakarta.annotation.Nullable
        public OrganizationPatchResponseSupportEmailMember1 getOrganizationPatchResponseSupportEmailMember1() {
            return this.organizationPatchResponseSupportEmailMember1;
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
                writer.writeObjectValue(null, this.getOrganizationPatchResponseSupportEmailMember1());
            }
        }
        /**
         * Sets the organizationPatchResponse_supportEmailMember1 property value. Composed type representation for type {@link OrganizationPatchResponseSupportEmailMember1}
         * @param value Value to set for the organizationPatchResponse_supportEmailMember1 property.
         */
        public void setOrganizationPatchResponseSupportEmailMember1(@jakarta.annotation.Nullable final OrganizationPatchResponseSupportEmailMember1 value) {
            this.organizationPatchResponseSupportEmailMember1 = value;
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
     * Composed type wrapper for classes {@link OrganizationPatchResponseVatNumberMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class OrganizationPatchResponseVatNumber implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link OrganizationPatchResponseVatNumberMember1}
         */
        private OrganizationPatchResponseVatNumberMember1 organizationPatchResponseVatNumberMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link OrganizationPatchResponseVatNumber}
         */
        @jakarta.annotation.Nonnull
        public static OrganizationPatchResponseVatNumber createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final OrganizationPatchResponseVatNumber result = new OrganizationPatchResponseVatNumber();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setOrganizationPatchResponseVatNumberMember1(new OrganizationPatchResponseVatNumberMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getOrganizationPatchResponseVatNumberMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getOrganizationPatchResponseVatNumberMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the organizationPatchResponse_vatNumberMember1 property value. Composed type representation for type {@link OrganizationPatchResponseVatNumberMember1}
         * @return a {@link OrganizationPatchResponseVatNumberMember1}
         */
        @jakarta.annotation.Nullable
        public OrganizationPatchResponseVatNumberMember1 getOrganizationPatchResponseVatNumberMember1() {
            return this.organizationPatchResponseVatNumberMember1;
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
                writer.writeObjectValue(null, this.getOrganizationPatchResponseVatNumberMember1());
            }
        }
        /**
         * Sets the organizationPatchResponse_vatNumberMember1 property value. Composed type representation for type {@link OrganizationPatchResponseVatNumberMember1}
         * @param value Value to set for the organizationPatchResponse_vatNumberMember1 property.
         */
        public void setOrganizationPatchResponseVatNumberMember1(@jakarta.annotation.Nullable final OrganizationPatchResponseVatNumberMember1 value) {
            this.organizationPatchResponseVatNumberMember1 = value;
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
     * Composed type wrapper for classes {@link OrganizationPatchResponseWebsiteMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class OrganizationPatchResponseWebsite implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link OrganizationPatchResponseWebsiteMember1}
         */
        private OrganizationPatchResponseWebsiteMember1 organizationPatchResponseWebsiteMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link OrganizationPatchResponseWebsite}
         */
        @jakarta.annotation.Nonnull
        public static OrganizationPatchResponseWebsite createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final OrganizationPatchResponseWebsite result = new OrganizationPatchResponseWebsite();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setOrganizationPatchResponseWebsiteMember1(new OrganizationPatchResponseWebsiteMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getOrganizationPatchResponseWebsiteMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getOrganizationPatchResponseWebsiteMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the organizationPatchResponse_websiteMember1 property value. Composed type representation for type {@link OrganizationPatchResponseWebsiteMember1}
         * @return a {@link OrganizationPatchResponseWebsiteMember1}
         */
        @jakarta.annotation.Nullable
        public OrganizationPatchResponseWebsiteMember1 getOrganizationPatchResponseWebsiteMember1() {
            return this.organizationPatchResponseWebsiteMember1;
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
                writer.writeObjectValue(null, this.getOrganizationPatchResponseWebsiteMember1());
            }
        }
        /**
         * Sets the organizationPatchResponse_websiteMember1 property value. Composed type representation for type {@link OrganizationPatchResponseWebsiteMember1}
         * @param value Value to set for the organizationPatchResponse_websiteMember1 property.
         */
        public void setOrganizationPatchResponseWebsiteMember1(@jakarta.annotation.Nullable final OrganizationPatchResponseWebsiteMember1 value) {
            this.organizationPatchResponseWebsiteMember1 = value;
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
     * Composed type wrapper for classes {@link OrganizationPatchResponseZipCodeMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class OrganizationPatchResponseZipCode implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link OrganizationPatchResponseZipCodeMember1}
         */
        private OrganizationPatchResponseZipCodeMember1 organizationPatchResponseZipCodeMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link OrganizationPatchResponseZipCode}
         */
        @jakarta.annotation.Nonnull
        public static OrganizationPatchResponseZipCode createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final OrganizationPatchResponseZipCode result = new OrganizationPatchResponseZipCode();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setOrganizationPatchResponseZipCodeMember1(new OrganizationPatchResponseZipCodeMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getOrganizationPatchResponseZipCodeMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getOrganizationPatchResponseZipCodeMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the organizationPatchResponse_zipCodeMember1 property value. Composed type representation for type {@link OrganizationPatchResponseZipCodeMember1}
         * @return a {@link OrganizationPatchResponseZipCodeMember1}
         */
        @jakarta.annotation.Nullable
        public OrganizationPatchResponseZipCodeMember1 getOrganizationPatchResponseZipCodeMember1() {
            return this.organizationPatchResponseZipCodeMember1;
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
                writer.writeObjectValue(null, this.getOrganizationPatchResponseZipCodeMember1());
            }
        }
        /**
         * Sets the organizationPatchResponse_zipCodeMember1 property value. Composed type representation for type {@link OrganizationPatchResponseZipCodeMember1}
         * @param value Value to set for the organizationPatchResponse_zipCodeMember1 property.
         */
        public void setOrganizationPatchResponseZipCodeMember1(@jakarta.annotation.Nullable final OrganizationPatchResponseZipCodeMember1 value) {
            this.organizationPatchResponseZipCodeMember1 = value;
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
