package eu.tillor.sdk.generated.orgs.item.organization;

import com.microsoft.kiota.serialization.ComposedTypeWrapper;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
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
    private String address;
    /**
     * The bic property
     */
    private String bic;
    /**
     * The city property
     */
    private String city;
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
    private String legalForm;
    /**
     * The legalName property
     */
    private String legalName;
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
    private String phone;
    /**
     * The supportEmail property
     */
    private OrganizationPatchRequestBodySupportEmail supportEmail;
    /**
     * The vatNumber property
     */
    private String vatNumber;
    /**
     * The website property
     */
    private String website;
    /**
     * The zipCode property
     */
    private String zipCode;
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
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getAddress() {
        return this.address;
    }
    /**
     * Gets the bic property value. The bic property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getBic() {
        return this.bic;
    }
    /**
     * Gets the city property value. The city property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCity() {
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
        deserializerMap.put("address", (n) -> { this.setAddress(n.getStringValue()); });
        deserializerMap.put("bic", (n) -> { this.setBic(n.getStringValue()); });
        deserializerMap.put("city", (n) -> { this.setCity(n.getStringValue()); });
        deserializerMap.put("country", (n) -> { this.setCountry(n.getStringValue()); });
        deserializerMap.put("currency", (n) -> { this.setCurrency(n.getEnumValue(OrganizationPatchRequestBodyCurrency::forValue)); });
        deserializerMap.put("email", (n) -> { this.setEmail(n.getObjectValue(OrganizationPatchRequestBodyEmail::createFromDiscriminatorValue)); });
        deserializerMap.put("iban", (n) -> { this.setIban(n.getObjectValue(OrganizationPatchRequestBodyIban::createFromDiscriminatorValue)); });
        deserializerMap.put("legalForm", (n) -> { this.setLegalForm(n.getStringValue()); });
        deserializerMap.put("legalName", (n) -> { this.setLegalName(n.getStringValue()); });
        deserializerMap.put("locale", (n) -> { this.setLocale(n.getEnumValue(OrganizationPatchRequestBodyLocale::forValue)); });
        deserializerMap.put("name", (n) -> { this.setName(n.getStringValue()); });
        deserializerMap.put("phone", (n) -> { this.setPhone(n.getStringValue()); });
        deserializerMap.put("supportEmail", (n) -> { this.setSupportEmail(n.getObjectValue(OrganizationPatchRequestBodySupportEmail::createFromDiscriminatorValue)); });
        deserializerMap.put("vatNumber", (n) -> { this.setVatNumber(n.getStringValue()); });
        deserializerMap.put("website", (n) -> { this.setWebsite(n.getStringValue()); });
        deserializerMap.put("zipCode", (n) -> { this.setZipCode(n.getStringValue()); });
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
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getLegalForm() {
        return this.legalForm;
    }
    /**
     * Gets the legalName property value. The legalName property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getLegalName() {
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
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getPhone() {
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
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getVatNumber() {
        return this.vatNumber;
    }
    /**
     * Gets the website property value. The website property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getWebsite() {
        return this.website;
    }
    /**
     * Gets the zipCode property value. The zipCode property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getZipCode() {
        return this.zipCode;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeCollectionOfPrimitiveValues("accountantEmails", this.getAccountantEmails());
        writer.writeStringValue("address", this.getAddress());
        writer.writeStringValue("bic", this.getBic());
        writer.writeStringValue("city", this.getCity());
        writer.writeStringValue("country", this.getCountry());
        writer.writeEnumValue("currency", this.getCurrency());
        writer.writeObjectValue("email", this.getEmail());
        writer.writeObjectValue("iban", this.getIban());
        writer.writeStringValue("legalForm", this.getLegalForm());
        writer.writeStringValue("legalName", this.getLegalName());
        writer.writeEnumValue("locale", this.getLocale());
        writer.writeStringValue("name", this.getName());
        writer.writeStringValue("phone", this.getPhone());
        writer.writeObjectValue("supportEmail", this.getSupportEmail());
        writer.writeStringValue("vatNumber", this.getVatNumber());
        writer.writeStringValue("website", this.getWebsite());
        writer.writeStringValue("zipCode", this.getZipCode());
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
    public void setAddress(@jakarta.annotation.Nullable final String value) {
        this.address = value;
    }
    /**
     * Sets the bic property value. The bic property
     * @param value Value to set for the bic property.
     */
    public void setBic(@jakarta.annotation.Nullable final String value) {
        this.bic = value;
    }
    /**
     * Sets the city property value. The city property
     * @param value Value to set for the city property.
     */
    public void setCity(@jakarta.annotation.Nullable final String value) {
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
    public void setLegalForm(@jakarta.annotation.Nullable final String value) {
        this.legalForm = value;
    }
    /**
     * Sets the legalName property value. The legalName property
     * @param value Value to set for the legalName property.
     */
    public void setLegalName(@jakarta.annotation.Nullable final String value) {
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
    public void setPhone(@jakarta.annotation.Nullable final String value) {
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
    public void setVatNumber(@jakarta.annotation.Nullable final String value) {
        this.vatNumber = value;
    }
    /**
     * Sets the website property value. The website property
     * @param value Value to set for the website property.
     */
    public void setWebsite(@jakarta.annotation.Nullable final String value) {
        this.website = value;
    }
    /**
     * Sets the zipCode property value. The zipCode property
     * @param value Value to set for the zipCode property.
     */
    public void setZipCode(@jakarta.annotation.Nullable final String value) {
        this.zipCode = value;
    }
    /**
     * Composed type wrapper for classes {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class OrganizationPatchRequestBodyEmail implements ComposedTypeWrapper, Parsable {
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
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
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
            }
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
     * Composed type wrapper for classes {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class OrganizationPatchRequestBodyIban implements ComposedTypeWrapper, Parsable {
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
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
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
            }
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
     * Composed type wrapper for classes {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class OrganizationPatchRequestBodySupportEmail implements ComposedTypeWrapper, Parsable {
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
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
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
            }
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
