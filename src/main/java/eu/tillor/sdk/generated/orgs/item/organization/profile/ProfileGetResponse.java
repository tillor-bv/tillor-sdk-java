package eu.tillor.sdk.generated.orgs.item.organization.profile;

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
public class ProfileGetResponse implements AdditionalDataHolder, Parsable {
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
    private ProfileGetResponseAddress address;
    /**
     * The backgroundImage property
     */
    private ProfileGetResponseBackgroundImage backgroundImage;
    /**
     * The bic property
     */
    private ProfileGetResponseBic bic;
    /**
     * The city property
     */
    private ProfileGetResponseCity city;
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
    private ProfileGetResponseEmail email;
    /**
     * The iban property
     */
    private ProfileGetResponseIban iban;
    /**
     * The id property
     */
    private String id;
    /**
     * The legalForm property
     */
    private ProfileGetResponseLegalForm legalForm;
    /**
     * The legalName property
     */
    private ProfileGetResponseLegalName legalName;
    /**
     * The locale property
     */
    private String locale;
    /**
     * The logo property
     */
    private ProfileGetResponseLogo logo;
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
    private ProfileGetResponsePhone phone;
    /**
     * The supportEmail property
     */
    private ProfileGetResponseSupportEmail supportEmail;
    /**
     * The vatNumber property
     */
    private ProfileGetResponseVatNumber vatNumber;
    /**
     * The website property
     */
    private ProfileGetResponseWebsite website;
    /**
     * The zipCode property
     */
    private ProfileGetResponseZipCode zipCode;
    /**
     * Instantiates a new {@link ProfileGetResponse} and sets the default values.
     */
    public ProfileGetResponse() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link ProfileGetResponse}
     */
    @jakarta.annotation.Nonnull
    public static ProfileGetResponse createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new ProfileGetResponse();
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
     * @return a {@link ProfileGetResponseAddress}
     */
    @jakarta.annotation.Nullable
    public ProfileGetResponseAddress getAddress() {
        return this.address;
    }
    /**
     * Gets the backgroundImage property value. The backgroundImage property
     * @return a {@link ProfileGetResponseBackgroundImage}
     */
    @jakarta.annotation.Nullable
    public ProfileGetResponseBackgroundImage getBackgroundImage() {
        return this.backgroundImage;
    }
    /**
     * Gets the bic property value. The bic property
     * @return a {@link ProfileGetResponseBic}
     */
    @jakarta.annotation.Nullable
    public ProfileGetResponseBic getBic() {
        return this.bic;
    }
    /**
     * Gets the city property value. The city property
     * @return a {@link ProfileGetResponseCity}
     */
    @jakarta.annotation.Nullable
    public ProfileGetResponseCity getCity() {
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
     * @return a {@link ProfileGetResponseEmail}
     */
    @jakarta.annotation.Nullable
    public ProfileGetResponseEmail getEmail() {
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
        deserializerMap.put("address", (n) -> { this.setAddress(n.getObjectValue(ProfileGetResponseAddress::createFromDiscriminatorValue)); });
        deserializerMap.put("backgroundImage", (n) -> { this.setBackgroundImage(n.getObjectValue(ProfileGetResponseBackgroundImage::createFromDiscriminatorValue)); });
        deserializerMap.put("bic", (n) -> { this.setBic(n.getObjectValue(ProfileGetResponseBic::createFromDiscriminatorValue)); });
        deserializerMap.put("city", (n) -> { this.setCity(n.getObjectValue(ProfileGetResponseCity::createFromDiscriminatorValue)); });
        deserializerMap.put("country", (n) -> { this.setCountry(n.getStringValue()); });
        deserializerMap.put("currency", (n) -> { this.setCurrency(n.getStringValue()); });
        deserializerMap.put("email", (n) -> { this.setEmail(n.getObjectValue(ProfileGetResponseEmail::createFromDiscriminatorValue)); });
        deserializerMap.put("iban", (n) -> { this.setIban(n.getObjectValue(ProfileGetResponseIban::createFromDiscriminatorValue)); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("legalForm", (n) -> { this.setLegalForm(n.getObjectValue(ProfileGetResponseLegalForm::createFromDiscriminatorValue)); });
        deserializerMap.put("legalName", (n) -> { this.setLegalName(n.getObjectValue(ProfileGetResponseLegalName::createFromDiscriminatorValue)); });
        deserializerMap.put("locale", (n) -> { this.setLocale(n.getStringValue()); });
        deserializerMap.put("logo", (n) -> { this.setLogo(n.getObjectValue(ProfileGetResponseLogo::createFromDiscriminatorValue)); });
        deserializerMap.put("maintenanceMode", (n) -> { this.setMaintenanceMode(n.getBooleanValue()); });
        deserializerMap.put("name", (n) -> { this.setName(n.getStringValue()); });
        deserializerMap.put("phone", (n) -> { this.setPhone(n.getObjectValue(ProfileGetResponsePhone::createFromDiscriminatorValue)); });
        deserializerMap.put("supportEmail", (n) -> { this.setSupportEmail(n.getObjectValue(ProfileGetResponseSupportEmail::createFromDiscriminatorValue)); });
        deserializerMap.put("vatNumber", (n) -> { this.setVatNumber(n.getObjectValue(ProfileGetResponseVatNumber::createFromDiscriminatorValue)); });
        deserializerMap.put("website", (n) -> { this.setWebsite(n.getObjectValue(ProfileGetResponseWebsite::createFromDiscriminatorValue)); });
        deserializerMap.put("zipCode", (n) -> { this.setZipCode(n.getObjectValue(ProfileGetResponseZipCode::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the iban property value. The iban property
     * @return a {@link ProfileGetResponseIban}
     */
    @jakarta.annotation.Nullable
    public ProfileGetResponseIban getIban() {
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
     * @return a {@link ProfileGetResponseLegalForm}
     */
    @jakarta.annotation.Nullable
    public ProfileGetResponseLegalForm getLegalForm() {
        return this.legalForm;
    }
    /**
     * Gets the legalName property value. The legalName property
     * @return a {@link ProfileGetResponseLegalName}
     */
    @jakarta.annotation.Nullable
    public ProfileGetResponseLegalName getLegalName() {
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
     * @return a {@link ProfileGetResponseLogo}
     */
    @jakarta.annotation.Nullable
    public ProfileGetResponseLogo getLogo() {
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
     * @return a {@link ProfileGetResponsePhone}
     */
    @jakarta.annotation.Nullable
    public ProfileGetResponsePhone getPhone() {
        return this.phone;
    }
    /**
     * Gets the supportEmail property value. The supportEmail property
     * @return a {@link ProfileGetResponseSupportEmail}
     */
    @jakarta.annotation.Nullable
    public ProfileGetResponseSupportEmail getSupportEmail() {
        return this.supportEmail;
    }
    /**
     * Gets the vatNumber property value. The vatNumber property
     * @return a {@link ProfileGetResponseVatNumber}
     */
    @jakarta.annotation.Nullable
    public ProfileGetResponseVatNumber getVatNumber() {
        return this.vatNumber;
    }
    /**
     * Gets the website property value. The website property
     * @return a {@link ProfileGetResponseWebsite}
     */
    @jakarta.annotation.Nullable
    public ProfileGetResponseWebsite getWebsite() {
        return this.website;
    }
    /**
     * Gets the zipCode property value. The zipCode property
     * @return a {@link ProfileGetResponseZipCode}
     */
    @jakarta.annotation.Nullable
    public ProfileGetResponseZipCode getZipCode() {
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
    public void setAddress(@jakarta.annotation.Nullable final ProfileGetResponseAddress value) {
        this.address = value;
    }
    /**
     * Sets the backgroundImage property value. The backgroundImage property
     * @param value Value to set for the backgroundImage property.
     */
    public void setBackgroundImage(@jakarta.annotation.Nullable final ProfileGetResponseBackgroundImage value) {
        this.backgroundImage = value;
    }
    /**
     * Sets the bic property value. The bic property
     * @param value Value to set for the bic property.
     */
    public void setBic(@jakarta.annotation.Nullable final ProfileGetResponseBic value) {
        this.bic = value;
    }
    /**
     * Sets the city property value. The city property
     * @param value Value to set for the city property.
     */
    public void setCity(@jakarta.annotation.Nullable final ProfileGetResponseCity value) {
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
    public void setEmail(@jakarta.annotation.Nullable final ProfileGetResponseEmail value) {
        this.email = value;
    }
    /**
     * Sets the iban property value. The iban property
     * @param value Value to set for the iban property.
     */
    public void setIban(@jakarta.annotation.Nullable final ProfileGetResponseIban value) {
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
    public void setLegalForm(@jakarta.annotation.Nullable final ProfileGetResponseLegalForm value) {
        this.legalForm = value;
    }
    /**
     * Sets the legalName property value. The legalName property
     * @param value Value to set for the legalName property.
     */
    public void setLegalName(@jakarta.annotation.Nullable final ProfileGetResponseLegalName value) {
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
    public void setLogo(@jakarta.annotation.Nullable final ProfileGetResponseLogo value) {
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
    public void setPhone(@jakarta.annotation.Nullable final ProfileGetResponsePhone value) {
        this.phone = value;
    }
    /**
     * Sets the supportEmail property value. The supportEmail property
     * @param value Value to set for the supportEmail property.
     */
    public void setSupportEmail(@jakarta.annotation.Nullable final ProfileGetResponseSupportEmail value) {
        this.supportEmail = value;
    }
    /**
     * Sets the vatNumber property value. The vatNumber property
     * @param value Value to set for the vatNumber property.
     */
    public void setVatNumber(@jakarta.annotation.Nullable final ProfileGetResponseVatNumber value) {
        this.vatNumber = value;
    }
    /**
     * Sets the website property value. The website property
     * @param value Value to set for the website property.
     */
    public void setWebsite(@jakarta.annotation.Nullable final ProfileGetResponseWebsite value) {
        this.website = value;
    }
    /**
     * Sets the zipCode property value. The zipCode property
     * @param value Value to set for the zipCode property.
     */
    public void setZipCode(@jakarta.annotation.Nullable final ProfileGetResponseZipCode value) {
        this.zipCode = value;
    }
    /**
     * Composed type wrapper for classes {@link ProfileGetResponseAddressMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class ProfileGetResponseAddress implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link ProfileGetResponseAddressMember1}
         */
        private ProfileGetResponseAddressMember1 profileGetResponseAddressMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link ProfileGetResponseAddress}
         */
        @jakarta.annotation.Nonnull
        public static ProfileGetResponseAddress createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final ProfileGetResponseAddress result = new ProfileGetResponseAddress();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setProfileGetResponseAddressMember1(new ProfileGetResponseAddressMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getProfileGetResponseAddressMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getProfileGetResponseAddressMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the profileGetResponse_addressMember1 property value. Composed type representation for type {@link ProfileGetResponseAddressMember1}
         * @return a {@link ProfileGetResponseAddressMember1}
         */
        @jakarta.annotation.Nullable
        public ProfileGetResponseAddressMember1 getProfileGetResponseAddressMember1() {
            return this.profileGetResponseAddressMember1;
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
                writer.writeObjectValue(null, this.getProfileGetResponseAddressMember1());
            }
        }
        /**
         * Sets the profileGetResponse_addressMember1 property value. Composed type representation for type {@link ProfileGetResponseAddressMember1}
         * @param value Value to set for the profileGetResponse_addressMember1 property.
         */
        public void setProfileGetResponseAddressMember1(@jakarta.annotation.Nullable final ProfileGetResponseAddressMember1 value) {
            this.profileGetResponseAddressMember1 = value;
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
     * Composed type wrapper for classes {@link ProfileGetResponseBackgroundImageMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class ProfileGetResponseBackgroundImage implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link ProfileGetResponseBackgroundImageMember1}
         */
        private ProfileGetResponseBackgroundImageMember1 profileGetResponseBackgroundImageMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link ProfileGetResponseBackgroundImage}
         */
        @jakarta.annotation.Nonnull
        public static ProfileGetResponseBackgroundImage createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final ProfileGetResponseBackgroundImage result = new ProfileGetResponseBackgroundImage();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setProfileGetResponseBackgroundImageMember1(new ProfileGetResponseBackgroundImageMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getProfileGetResponseBackgroundImageMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getProfileGetResponseBackgroundImageMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the profileGetResponse_backgroundImageMember1 property value. Composed type representation for type {@link ProfileGetResponseBackgroundImageMember1}
         * @return a {@link ProfileGetResponseBackgroundImageMember1}
         */
        @jakarta.annotation.Nullable
        public ProfileGetResponseBackgroundImageMember1 getProfileGetResponseBackgroundImageMember1() {
            return this.profileGetResponseBackgroundImageMember1;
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
                writer.writeObjectValue(null, this.getProfileGetResponseBackgroundImageMember1());
            }
        }
        /**
         * Sets the profileGetResponse_backgroundImageMember1 property value. Composed type representation for type {@link ProfileGetResponseBackgroundImageMember1}
         * @param value Value to set for the profileGetResponse_backgroundImageMember1 property.
         */
        public void setProfileGetResponseBackgroundImageMember1(@jakarta.annotation.Nullable final ProfileGetResponseBackgroundImageMember1 value) {
            this.profileGetResponseBackgroundImageMember1 = value;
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
     * Composed type wrapper for classes {@link ProfileGetResponseBicMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class ProfileGetResponseBic implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link ProfileGetResponseBicMember1}
         */
        private ProfileGetResponseBicMember1 profileGetResponseBicMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link ProfileGetResponseBic}
         */
        @jakarta.annotation.Nonnull
        public static ProfileGetResponseBic createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final ProfileGetResponseBic result = new ProfileGetResponseBic();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setProfileGetResponseBicMember1(new ProfileGetResponseBicMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getProfileGetResponseBicMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getProfileGetResponseBicMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the profileGetResponse_bicMember1 property value. Composed type representation for type {@link ProfileGetResponseBicMember1}
         * @return a {@link ProfileGetResponseBicMember1}
         */
        @jakarta.annotation.Nullable
        public ProfileGetResponseBicMember1 getProfileGetResponseBicMember1() {
            return this.profileGetResponseBicMember1;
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
                writer.writeObjectValue(null, this.getProfileGetResponseBicMember1());
            }
        }
        /**
         * Sets the profileGetResponse_bicMember1 property value. Composed type representation for type {@link ProfileGetResponseBicMember1}
         * @param value Value to set for the profileGetResponse_bicMember1 property.
         */
        public void setProfileGetResponseBicMember1(@jakarta.annotation.Nullable final ProfileGetResponseBicMember1 value) {
            this.profileGetResponseBicMember1 = value;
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
     * Composed type wrapper for classes {@link ProfileGetResponseCityMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class ProfileGetResponseCity implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link ProfileGetResponseCityMember1}
         */
        private ProfileGetResponseCityMember1 profileGetResponseCityMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link ProfileGetResponseCity}
         */
        @jakarta.annotation.Nonnull
        public static ProfileGetResponseCity createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final ProfileGetResponseCity result = new ProfileGetResponseCity();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setProfileGetResponseCityMember1(new ProfileGetResponseCityMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getProfileGetResponseCityMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getProfileGetResponseCityMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the profileGetResponse_cityMember1 property value. Composed type representation for type {@link ProfileGetResponseCityMember1}
         * @return a {@link ProfileGetResponseCityMember1}
         */
        @jakarta.annotation.Nullable
        public ProfileGetResponseCityMember1 getProfileGetResponseCityMember1() {
            return this.profileGetResponseCityMember1;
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
                writer.writeObjectValue(null, this.getProfileGetResponseCityMember1());
            }
        }
        /**
         * Sets the profileGetResponse_cityMember1 property value. Composed type representation for type {@link ProfileGetResponseCityMember1}
         * @param value Value to set for the profileGetResponse_cityMember1 property.
         */
        public void setProfileGetResponseCityMember1(@jakarta.annotation.Nullable final ProfileGetResponseCityMember1 value) {
            this.profileGetResponseCityMember1 = value;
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
     * Composed type wrapper for classes {@link ProfileGetResponseEmailMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class ProfileGetResponseEmail implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link ProfileGetResponseEmailMember1}
         */
        private ProfileGetResponseEmailMember1 profileGetResponseEmailMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link ProfileGetResponseEmail}
         */
        @jakarta.annotation.Nonnull
        public static ProfileGetResponseEmail createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final ProfileGetResponseEmail result = new ProfileGetResponseEmail();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setProfileGetResponseEmailMember1(new ProfileGetResponseEmailMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getProfileGetResponseEmailMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getProfileGetResponseEmailMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the profileGetResponse_emailMember1 property value. Composed type representation for type {@link ProfileGetResponseEmailMember1}
         * @return a {@link ProfileGetResponseEmailMember1}
         */
        @jakarta.annotation.Nullable
        public ProfileGetResponseEmailMember1 getProfileGetResponseEmailMember1() {
            return this.profileGetResponseEmailMember1;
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
                writer.writeObjectValue(null, this.getProfileGetResponseEmailMember1());
            }
        }
        /**
         * Sets the profileGetResponse_emailMember1 property value. Composed type representation for type {@link ProfileGetResponseEmailMember1}
         * @param value Value to set for the profileGetResponse_emailMember1 property.
         */
        public void setProfileGetResponseEmailMember1(@jakarta.annotation.Nullable final ProfileGetResponseEmailMember1 value) {
            this.profileGetResponseEmailMember1 = value;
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
     * Composed type wrapper for classes {@link ProfileGetResponseIbanMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class ProfileGetResponseIban implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link ProfileGetResponseIbanMember1}
         */
        private ProfileGetResponseIbanMember1 profileGetResponseIbanMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link ProfileGetResponseIban}
         */
        @jakarta.annotation.Nonnull
        public static ProfileGetResponseIban createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final ProfileGetResponseIban result = new ProfileGetResponseIban();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setProfileGetResponseIbanMember1(new ProfileGetResponseIbanMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getProfileGetResponseIbanMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getProfileGetResponseIbanMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the profileGetResponse_ibanMember1 property value. Composed type representation for type {@link ProfileGetResponseIbanMember1}
         * @return a {@link ProfileGetResponseIbanMember1}
         */
        @jakarta.annotation.Nullable
        public ProfileGetResponseIbanMember1 getProfileGetResponseIbanMember1() {
            return this.profileGetResponseIbanMember1;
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
                writer.writeObjectValue(null, this.getProfileGetResponseIbanMember1());
            }
        }
        /**
         * Sets the profileGetResponse_ibanMember1 property value. Composed type representation for type {@link ProfileGetResponseIbanMember1}
         * @param value Value to set for the profileGetResponse_ibanMember1 property.
         */
        public void setProfileGetResponseIbanMember1(@jakarta.annotation.Nullable final ProfileGetResponseIbanMember1 value) {
            this.profileGetResponseIbanMember1 = value;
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
     * Composed type wrapper for classes {@link ProfileGetResponseLegalFormMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class ProfileGetResponseLegalForm implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link ProfileGetResponseLegalFormMember1}
         */
        private ProfileGetResponseLegalFormMember1 profileGetResponseLegalFormMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link ProfileGetResponseLegalForm}
         */
        @jakarta.annotation.Nonnull
        public static ProfileGetResponseLegalForm createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final ProfileGetResponseLegalForm result = new ProfileGetResponseLegalForm();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setProfileGetResponseLegalFormMember1(new ProfileGetResponseLegalFormMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getProfileGetResponseLegalFormMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getProfileGetResponseLegalFormMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the profileGetResponse_legalFormMember1 property value. Composed type representation for type {@link ProfileGetResponseLegalFormMember1}
         * @return a {@link ProfileGetResponseLegalFormMember1}
         */
        @jakarta.annotation.Nullable
        public ProfileGetResponseLegalFormMember1 getProfileGetResponseLegalFormMember1() {
            return this.profileGetResponseLegalFormMember1;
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
                writer.writeObjectValue(null, this.getProfileGetResponseLegalFormMember1());
            }
        }
        /**
         * Sets the profileGetResponse_legalFormMember1 property value. Composed type representation for type {@link ProfileGetResponseLegalFormMember1}
         * @param value Value to set for the profileGetResponse_legalFormMember1 property.
         */
        public void setProfileGetResponseLegalFormMember1(@jakarta.annotation.Nullable final ProfileGetResponseLegalFormMember1 value) {
            this.profileGetResponseLegalFormMember1 = value;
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
     * Composed type wrapper for classes {@link ProfileGetResponseLegalNameMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class ProfileGetResponseLegalName implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link ProfileGetResponseLegalNameMember1}
         */
        private ProfileGetResponseLegalNameMember1 profileGetResponseLegalNameMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link ProfileGetResponseLegalName}
         */
        @jakarta.annotation.Nonnull
        public static ProfileGetResponseLegalName createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final ProfileGetResponseLegalName result = new ProfileGetResponseLegalName();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setProfileGetResponseLegalNameMember1(new ProfileGetResponseLegalNameMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getProfileGetResponseLegalNameMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getProfileGetResponseLegalNameMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the profileGetResponse_legalNameMember1 property value. Composed type representation for type {@link ProfileGetResponseLegalNameMember1}
         * @return a {@link ProfileGetResponseLegalNameMember1}
         */
        @jakarta.annotation.Nullable
        public ProfileGetResponseLegalNameMember1 getProfileGetResponseLegalNameMember1() {
            return this.profileGetResponseLegalNameMember1;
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
                writer.writeObjectValue(null, this.getProfileGetResponseLegalNameMember1());
            }
        }
        /**
         * Sets the profileGetResponse_legalNameMember1 property value. Composed type representation for type {@link ProfileGetResponseLegalNameMember1}
         * @param value Value to set for the profileGetResponse_legalNameMember1 property.
         */
        public void setProfileGetResponseLegalNameMember1(@jakarta.annotation.Nullable final ProfileGetResponseLegalNameMember1 value) {
            this.profileGetResponseLegalNameMember1 = value;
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
     * Composed type wrapper for classes {@link ProfileGetResponseLogoMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class ProfileGetResponseLogo implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link ProfileGetResponseLogoMember1}
         */
        private ProfileGetResponseLogoMember1 profileGetResponseLogoMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link ProfileGetResponseLogo}
         */
        @jakarta.annotation.Nonnull
        public static ProfileGetResponseLogo createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final ProfileGetResponseLogo result = new ProfileGetResponseLogo();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setProfileGetResponseLogoMember1(new ProfileGetResponseLogoMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getProfileGetResponseLogoMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getProfileGetResponseLogoMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the profileGetResponse_logoMember1 property value. Composed type representation for type {@link ProfileGetResponseLogoMember1}
         * @return a {@link ProfileGetResponseLogoMember1}
         */
        @jakarta.annotation.Nullable
        public ProfileGetResponseLogoMember1 getProfileGetResponseLogoMember1() {
            return this.profileGetResponseLogoMember1;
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
                writer.writeObjectValue(null, this.getProfileGetResponseLogoMember1());
            }
        }
        /**
         * Sets the profileGetResponse_logoMember1 property value. Composed type representation for type {@link ProfileGetResponseLogoMember1}
         * @param value Value to set for the profileGetResponse_logoMember1 property.
         */
        public void setProfileGetResponseLogoMember1(@jakarta.annotation.Nullable final ProfileGetResponseLogoMember1 value) {
            this.profileGetResponseLogoMember1 = value;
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
     * Composed type wrapper for classes {@link ProfileGetResponsePhoneMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class ProfileGetResponsePhone implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link ProfileGetResponsePhoneMember1}
         */
        private ProfileGetResponsePhoneMember1 profileGetResponsePhoneMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link ProfileGetResponsePhone}
         */
        @jakarta.annotation.Nonnull
        public static ProfileGetResponsePhone createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final ProfileGetResponsePhone result = new ProfileGetResponsePhone();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setProfileGetResponsePhoneMember1(new ProfileGetResponsePhoneMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getProfileGetResponsePhoneMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getProfileGetResponsePhoneMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the profileGetResponse_phoneMember1 property value. Composed type representation for type {@link ProfileGetResponsePhoneMember1}
         * @return a {@link ProfileGetResponsePhoneMember1}
         */
        @jakarta.annotation.Nullable
        public ProfileGetResponsePhoneMember1 getProfileGetResponsePhoneMember1() {
            return this.profileGetResponsePhoneMember1;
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
                writer.writeObjectValue(null, this.getProfileGetResponsePhoneMember1());
            }
        }
        /**
         * Sets the profileGetResponse_phoneMember1 property value. Composed type representation for type {@link ProfileGetResponsePhoneMember1}
         * @param value Value to set for the profileGetResponse_phoneMember1 property.
         */
        public void setProfileGetResponsePhoneMember1(@jakarta.annotation.Nullable final ProfileGetResponsePhoneMember1 value) {
            this.profileGetResponsePhoneMember1 = value;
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
     * Composed type wrapper for classes {@link ProfileGetResponseSupportEmailMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class ProfileGetResponseSupportEmail implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link ProfileGetResponseSupportEmailMember1}
         */
        private ProfileGetResponseSupportEmailMember1 profileGetResponseSupportEmailMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link ProfileGetResponseSupportEmail}
         */
        @jakarta.annotation.Nonnull
        public static ProfileGetResponseSupportEmail createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final ProfileGetResponseSupportEmail result = new ProfileGetResponseSupportEmail();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setProfileGetResponseSupportEmailMember1(new ProfileGetResponseSupportEmailMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getProfileGetResponseSupportEmailMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getProfileGetResponseSupportEmailMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the profileGetResponse_supportEmailMember1 property value. Composed type representation for type {@link ProfileGetResponseSupportEmailMember1}
         * @return a {@link ProfileGetResponseSupportEmailMember1}
         */
        @jakarta.annotation.Nullable
        public ProfileGetResponseSupportEmailMember1 getProfileGetResponseSupportEmailMember1() {
            return this.profileGetResponseSupportEmailMember1;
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
                writer.writeObjectValue(null, this.getProfileGetResponseSupportEmailMember1());
            }
        }
        /**
         * Sets the profileGetResponse_supportEmailMember1 property value. Composed type representation for type {@link ProfileGetResponseSupportEmailMember1}
         * @param value Value to set for the profileGetResponse_supportEmailMember1 property.
         */
        public void setProfileGetResponseSupportEmailMember1(@jakarta.annotation.Nullable final ProfileGetResponseSupportEmailMember1 value) {
            this.profileGetResponseSupportEmailMember1 = value;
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
     * Composed type wrapper for classes {@link ProfileGetResponseVatNumberMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class ProfileGetResponseVatNumber implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link ProfileGetResponseVatNumberMember1}
         */
        private ProfileGetResponseVatNumberMember1 profileGetResponseVatNumberMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link ProfileGetResponseVatNumber}
         */
        @jakarta.annotation.Nonnull
        public static ProfileGetResponseVatNumber createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final ProfileGetResponseVatNumber result = new ProfileGetResponseVatNumber();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setProfileGetResponseVatNumberMember1(new ProfileGetResponseVatNumberMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getProfileGetResponseVatNumberMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getProfileGetResponseVatNumberMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the profileGetResponse_vatNumberMember1 property value. Composed type representation for type {@link ProfileGetResponseVatNumberMember1}
         * @return a {@link ProfileGetResponseVatNumberMember1}
         */
        @jakarta.annotation.Nullable
        public ProfileGetResponseVatNumberMember1 getProfileGetResponseVatNumberMember1() {
            return this.profileGetResponseVatNumberMember1;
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
                writer.writeObjectValue(null, this.getProfileGetResponseVatNumberMember1());
            }
        }
        /**
         * Sets the profileGetResponse_vatNumberMember1 property value. Composed type representation for type {@link ProfileGetResponseVatNumberMember1}
         * @param value Value to set for the profileGetResponse_vatNumberMember1 property.
         */
        public void setProfileGetResponseVatNumberMember1(@jakarta.annotation.Nullable final ProfileGetResponseVatNumberMember1 value) {
            this.profileGetResponseVatNumberMember1 = value;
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
     * Composed type wrapper for classes {@link ProfileGetResponseWebsiteMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class ProfileGetResponseWebsite implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link ProfileGetResponseWebsiteMember1}
         */
        private ProfileGetResponseWebsiteMember1 profileGetResponseWebsiteMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link ProfileGetResponseWebsite}
         */
        @jakarta.annotation.Nonnull
        public static ProfileGetResponseWebsite createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final ProfileGetResponseWebsite result = new ProfileGetResponseWebsite();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setProfileGetResponseWebsiteMember1(new ProfileGetResponseWebsiteMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getProfileGetResponseWebsiteMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getProfileGetResponseWebsiteMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the profileGetResponse_websiteMember1 property value. Composed type representation for type {@link ProfileGetResponseWebsiteMember1}
         * @return a {@link ProfileGetResponseWebsiteMember1}
         */
        @jakarta.annotation.Nullable
        public ProfileGetResponseWebsiteMember1 getProfileGetResponseWebsiteMember1() {
            return this.profileGetResponseWebsiteMember1;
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
                writer.writeObjectValue(null, this.getProfileGetResponseWebsiteMember1());
            }
        }
        /**
         * Sets the profileGetResponse_websiteMember1 property value. Composed type representation for type {@link ProfileGetResponseWebsiteMember1}
         * @param value Value to set for the profileGetResponse_websiteMember1 property.
         */
        public void setProfileGetResponseWebsiteMember1(@jakarta.annotation.Nullable final ProfileGetResponseWebsiteMember1 value) {
            this.profileGetResponseWebsiteMember1 = value;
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
     * Composed type wrapper for classes {@link ProfileGetResponseZipCodeMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class ProfileGetResponseZipCode implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link ProfileGetResponseZipCodeMember1}
         */
        private ProfileGetResponseZipCodeMember1 profileGetResponseZipCodeMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link ProfileGetResponseZipCode}
         */
        @jakarta.annotation.Nonnull
        public static ProfileGetResponseZipCode createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final ProfileGetResponseZipCode result = new ProfileGetResponseZipCode();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setProfileGetResponseZipCodeMember1(new ProfileGetResponseZipCodeMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getProfileGetResponseZipCodeMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getProfileGetResponseZipCodeMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the profileGetResponse_zipCodeMember1 property value. Composed type representation for type {@link ProfileGetResponseZipCodeMember1}
         * @return a {@link ProfileGetResponseZipCodeMember1}
         */
        @jakarta.annotation.Nullable
        public ProfileGetResponseZipCodeMember1 getProfileGetResponseZipCodeMember1() {
            return this.profileGetResponseZipCodeMember1;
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
                writer.writeObjectValue(null, this.getProfileGetResponseZipCodeMember1());
            }
        }
        /**
         * Sets the profileGetResponse_zipCodeMember1 property value. Composed type representation for type {@link ProfileGetResponseZipCodeMember1}
         * @param value Value to set for the profileGetResponse_zipCodeMember1 property.
         */
        public void setProfileGetResponseZipCodeMember1(@jakarta.annotation.Nullable final ProfileGetResponseZipCodeMember1 value) {
            this.profileGetResponseZipCodeMember1 = value;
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
