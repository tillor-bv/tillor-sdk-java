package eu.tillor.sdk.generated.orgs.item.reservations;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.ComposedTypeWrapper;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.ParseNodeHelper;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class ReservationsPostRequestBodyNewCustomer implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The address property
     */
    private String address;
    /**
     * The birthday property
     */
    private OffsetDateTime birthday;
    /**
     * The birthplace property
     */
    private String birthplace;
    /**
     * The city property
     */
    private String city;
    /**
     * The consentToCommunications property
     */
    private Boolean consentToCommunications;
    /**
     * The consentToMarketing property
     */
    private Boolean consentToMarketing;
    /**
     * The country property
     */
    private String country;
    /**
     * The customerType property
     */
    private ReservationsPostRequestBodyNewCustomerCustomerType customerType;
    /**
     * The customFields property
     */
    private ReservationsPostRequestBodyNewCustomerCustomFields customFields;
    /**
     * The displayId property
     */
    private Integer displayId;
    /**
     * The email property
     */
    private ReservationsPostRequestBodyNewCustomerEmail email;
    /**
     * The firstName property
     */
    private String firstName;
    /**
     * The identityDocumentScanId property
     */
    private String identityDocumentScanId;
    /**
     * The lastName property
     */
    private ReservationsPostRequestBodyNewCustomerLastName lastName;
    /**
     * The locale property
     */
    private String locale;
    /**
     * The notes property
     */
    private String notes;
    /**
     * The personalNumber property
     */
    private String personalNumber;
    /**
     * The phone property
     */
    private String phone;
    /**
     * The profession property
     */
    private String profession;
    /**
     * The state property
     */
    private String state;
    /**
     * The status property
     */
    private ReservationsPostRequestBodyNewCustomerStatus status;
    /**
     * The vatNumber property
     */
    private String vatNumber;
    /**
     * The zipCode property
     */
    private String zipCode;
    /**
     * Instantiates a new {@link ReservationsPostRequestBodyNewCustomer} and sets the default values.
     */
    public ReservationsPostRequestBodyNewCustomer() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link ReservationsPostRequestBodyNewCustomer}
     */
    @jakarta.annotation.Nonnull
    public static ReservationsPostRequestBodyNewCustomer createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new ReservationsPostRequestBodyNewCustomer();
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
     * Gets the birthday property value. The birthday property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getBirthday() {
        return this.birthday;
    }
    /**
     * Gets the birthplace property value. The birthplace property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getBirthplace() {
        return this.birthplace;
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
     * Gets the consentToCommunications property value. The consentToCommunications property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getConsentToCommunications() {
        return this.consentToCommunications;
    }
    /**
     * Gets the consentToMarketing property value. The consentToMarketing property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getConsentToMarketing() {
        return this.consentToMarketing;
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
     * Gets the customerType property value. The customerType property
     * @return a {@link ReservationsPostRequestBodyNewCustomerCustomerType}
     */
    @jakarta.annotation.Nullable
    public ReservationsPostRequestBodyNewCustomerCustomerType getCustomerType() {
        return this.customerType;
    }
    /**
     * Gets the customFields property value. The customFields property
     * @return a {@link ReservationsPostRequestBodyNewCustomerCustomFields}
     */
    @jakarta.annotation.Nullable
    public ReservationsPostRequestBodyNewCustomerCustomFields getCustomFields() {
        return this.customFields;
    }
    /**
     * Gets the displayId property value. The displayId property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getDisplayId() {
        return this.displayId;
    }
    /**
     * Gets the email property value. The email property
     * @return a {@link ReservationsPostRequestBodyNewCustomerEmail}
     */
    @jakarta.annotation.Nullable
    public ReservationsPostRequestBodyNewCustomerEmail getEmail() {
        return this.email;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(23);
        deserializerMap.put("address", (n) -> { this.setAddress(n.getStringValue()); });
        deserializerMap.put("birthday", (n) -> { this.setBirthday(n.getOffsetDateTimeValue()); });
        deserializerMap.put("birthplace", (n) -> { this.setBirthplace(n.getStringValue()); });
        deserializerMap.put("city", (n) -> { this.setCity(n.getStringValue()); });
        deserializerMap.put("consentToCommunications", (n) -> { this.setConsentToCommunications(n.getBooleanValue()); });
        deserializerMap.put("consentToMarketing", (n) -> { this.setConsentToMarketing(n.getBooleanValue()); });
        deserializerMap.put("country", (n) -> { this.setCountry(n.getStringValue()); });
        deserializerMap.put("customFields", (n) -> { this.setCustomFields(n.getObjectValue(ReservationsPostRequestBodyNewCustomerCustomFields::createFromDiscriminatorValue)); });
        deserializerMap.put("customerType", (n) -> { this.setCustomerType(n.getEnumValue(ReservationsPostRequestBodyNewCustomerCustomerType::forValue)); });
        deserializerMap.put("displayId", (n) -> { this.setDisplayId(n.getIntegerValue()); });
        deserializerMap.put("email", (n) -> { this.setEmail(n.getObjectValue(ReservationsPostRequestBodyNewCustomerEmail::createFromDiscriminatorValue)); });
        deserializerMap.put("firstName", (n) -> { this.setFirstName(n.getStringValue()); });
        deserializerMap.put("identityDocumentScanId", (n) -> { this.setIdentityDocumentScanId(n.getStringValue()); });
        deserializerMap.put("lastName", (n) -> { this.setLastName(n.getObjectValue(ReservationsPostRequestBodyNewCustomerLastName::createFromDiscriminatorValue)); });
        deserializerMap.put("locale", (n) -> { this.setLocale(n.getStringValue()); });
        deserializerMap.put("notes", (n) -> { this.setNotes(n.getStringValue()); });
        deserializerMap.put("personalNumber", (n) -> { this.setPersonalNumber(n.getStringValue()); });
        deserializerMap.put("phone", (n) -> { this.setPhone(n.getStringValue()); });
        deserializerMap.put("profession", (n) -> { this.setProfession(n.getStringValue()); });
        deserializerMap.put("state", (n) -> { this.setState(n.getStringValue()); });
        deserializerMap.put("status", (n) -> { this.setStatus(n.getEnumValue(ReservationsPostRequestBodyNewCustomerStatus::forValue)); });
        deserializerMap.put("vatNumber", (n) -> { this.setVatNumber(n.getStringValue()); });
        deserializerMap.put("zipCode", (n) -> { this.setZipCode(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the firstName property value. The firstName property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getFirstName() {
        return this.firstName;
    }
    /**
     * Gets the identityDocumentScanId property value. The identityDocumentScanId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getIdentityDocumentScanId() {
        return this.identityDocumentScanId;
    }
    /**
     * Gets the lastName property value. The lastName property
     * @return a {@link ReservationsPostRequestBodyNewCustomerLastName}
     */
    @jakarta.annotation.Nullable
    public ReservationsPostRequestBodyNewCustomerLastName getLastName() {
        return this.lastName;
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
     * Gets the notes property value. The notes property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getNotes() {
        return this.notes;
    }
    /**
     * Gets the personalNumber property value. The personalNumber property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getPersonalNumber() {
        return this.personalNumber;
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
     * Gets the profession property value. The profession property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getProfession() {
        return this.profession;
    }
    /**
     * Gets the state property value. The state property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getState() {
        return this.state;
    }
    /**
     * Gets the status property value. The status property
     * @return a {@link ReservationsPostRequestBodyNewCustomerStatus}
     */
    @jakarta.annotation.Nullable
    public ReservationsPostRequestBodyNewCustomerStatus getStatus() {
        return this.status;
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
        writer.writeStringValue("address", this.getAddress());
        writer.writeOffsetDateTimeValue("birthday", this.getBirthday());
        writer.writeStringValue("birthplace", this.getBirthplace());
        writer.writeStringValue("city", this.getCity());
        writer.writeBooleanValue("consentToCommunications", this.getConsentToCommunications());
        writer.writeBooleanValue("consentToMarketing", this.getConsentToMarketing());
        writer.writeStringValue("country", this.getCountry());
        writer.writeEnumValue("customerType", this.getCustomerType());
        writer.writeObjectValue("customFields", this.getCustomFields());
        writer.writeIntegerValue("displayId", this.getDisplayId());
        writer.writeObjectValue("email", this.getEmail());
        writer.writeStringValue("firstName", this.getFirstName());
        writer.writeStringValue("identityDocumentScanId", this.getIdentityDocumentScanId());
        writer.writeObjectValue("lastName", this.getLastName());
        writer.writeStringValue("locale", this.getLocale());
        writer.writeStringValue("notes", this.getNotes());
        writer.writeStringValue("personalNumber", this.getPersonalNumber());
        writer.writeStringValue("phone", this.getPhone());
        writer.writeStringValue("profession", this.getProfession());
        writer.writeStringValue("state", this.getState());
        writer.writeEnumValue("status", this.getStatus());
        writer.writeStringValue("vatNumber", this.getVatNumber());
        writer.writeStringValue("zipCode", this.getZipCode());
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
     * Sets the birthday property value. The birthday property
     * @param value Value to set for the birthday property.
     */
    public void setBirthday(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.birthday = value;
    }
    /**
     * Sets the birthplace property value. The birthplace property
     * @param value Value to set for the birthplace property.
     */
    public void setBirthplace(@jakarta.annotation.Nullable final String value) {
        this.birthplace = value;
    }
    /**
     * Sets the city property value. The city property
     * @param value Value to set for the city property.
     */
    public void setCity(@jakarta.annotation.Nullable final String value) {
        this.city = value;
    }
    /**
     * Sets the consentToCommunications property value. The consentToCommunications property
     * @param value Value to set for the consentToCommunications property.
     */
    public void setConsentToCommunications(@jakarta.annotation.Nullable final Boolean value) {
        this.consentToCommunications = value;
    }
    /**
     * Sets the consentToMarketing property value. The consentToMarketing property
     * @param value Value to set for the consentToMarketing property.
     */
    public void setConsentToMarketing(@jakarta.annotation.Nullable final Boolean value) {
        this.consentToMarketing = value;
    }
    /**
     * Sets the country property value. The country property
     * @param value Value to set for the country property.
     */
    public void setCountry(@jakarta.annotation.Nullable final String value) {
        this.country = value;
    }
    /**
     * Sets the customerType property value. The customerType property
     * @param value Value to set for the customerType property.
     */
    public void setCustomerType(@jakarta.annotation.Nullable final ReservationsPostRequestBodyNewCustomerCustomerType value) {
        this.customerType = value;
    }
    /**
     * Sets the customFields property value. The customFields property
     * @param value Value to set for the customFields property.
     */
    public void setCustomFields(@jakarta.annotation.Nullable final ReservationsPostRequestBodyNewCustomerCustomFields value) {
        this.customFields = value;
    }
    /**
     * Sets the displayId property value. The displayId property
     * @param value Value to set for the displayId property.
     */
    public void setDisplayId(@jakarta.annotation.Nullable final Integer value) {
        this.displayId = value;
    }
    /**
     * Sets the email property value. The email property
     * @param value Value to set for the email property.
     */
    public void setEmail(@jakarta.annotation.Nullable final ReservationsPostRequestBodyNewCustomerEmail value) {
        this.email = value;
    }
    /**
     * Sets the firstName property value. The firstName property
     * @param value Value to set for the firstName property.
     */
    public void setFirstName(@jakarta.annotation.Nullable final String value) {
        this.firstName = value;
    }
    /**
     * Sets the identityDocumentScanId property value. The identityDocumentScanId property
     * @param value Value to set for the identityDocumentScanId property.
     */
    public void setIdentityDocumentScanId(@jakarta.annotation.Nullable final String value) {
        this.identityDocumentScanId = value;
    }
    /**
     * Sets the lastName property value. The lastName property
     * @param value Value to set for the lastName property.
     */
    public void setLastName(@jakarta.annotation.Nullable final ReservationsPostRequestBodyNewCustomerLastName value) {
        this.lastName = value;
    }
    /**
     * Sets the locale property value. The locale property
     * @param value Value to set for the locale property.
     */
    public void setLocale(@jakarta.annotation.Nullable final String value) {
        this.locale = value;
    }
    /**
     * Sets the notes property value. The notes property
     * @param value Value to set for the notes property.
     */
    public void setNotes(@jakarta.annotation.Nullable final String value) {
        this.notes = value;
    }
    /**
     * Sets the personalNumber property value. The personalNumber property
     * @param value Value to set for the personalNumber property.
     */
    public void setPersonalNumber(@jakarta.annotation.Nullable final String value) {
        this.personalNumber = value;
    }
    /**
     * Sets the phone property value. The phone property
     * @param value Value to set for the phone property.
     */
    public void setPhone(@jakarta.annotation.Nullable final String value) {
        this.phone = value;
    }
    /**
     * Sets the profession property value. The profession property
     * @param value Value to set for the profession property.
     */
    public void setProfession(@jakarta.annotation.Nullable final String value) {
        this.profession = value;
    }
    /**
     * Sets the state property value. The state property
     * @param value Value to set for the state property.
     */
    public void setState(@jakarta.annotation.Nullable final String value) {
        this.state = value;
    }
    /**
     * Sets the status property value. The status property
     * @param value Value to set for the status property.
     */
    public void setStatus(@jakarta.annotation.Nullable final ReservationsPostRequestBodyNewCustomerStatus value) {
        this.status = value;
    }
    /**
     * Sets the vatNumber property value. The vatNumber property
     * @param value Value to set for the vatNumber property.
     */
    public void setVatNumber(@jakarta.annotation.Nullable final String value) {
        this.vatNumber = value;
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
    public static class ReservationsPostRequestBodyNewCustomerEmail implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link ReservationsPostRequestBodyNewCustomerEmail}
         */
        @jakarta.annotation.Nonnull
        public static ReservationsPostRequestBodyNewCustomerEmail createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final ReservationsPostRequestBodyNewCustomerEmail result = new ReservationsPostRequestBodyNewCustomerEmail();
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
     * Composed type wrapper for classes {@link ReservationsPostRequestBodyNewCustomerLastNameMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class ReservationsPostRequestBodyNewCustomerLastName implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link ReservationsPostRequestBodyNewCustomerLastNameMember1}
         */
        private ReservationsPostRequestBodyNewCustomerLastNameMember1 reservationsPostRequestBodyNewCustomerLastNameMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link ReservationsPostRequestBodyNewCustomerLastName}
         */
        @jakarta.annotation.Nonnull
        public static ReservationsPostRequestBodyNewCustomerLastName createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final ReservationsPostRequestBodyNewCustomerLastName result = new ReservationsPostRequestBodyNewCustomerLastName();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setReservationsPostRequestBodyNewCustomerLastNameMember1(new ReservationsPostRequestBodyNewCustomerLastNameMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getReservationsPostRequestBodyNewCustomerLastNameMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getReservationsPostRequestBodyNewCustomerLastNameMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the reservationsPostRequestBody_newCustomer_lastNameMember1 property value. Composed type representation for type {@link ReservationsPostRequestBodyNewCustomerLastNameMember1}
         * @return a {@link ReservationsPostRequestBodyNewCustomerLastNameMember1}
         */
        @jakarta.annotation.Nullable
        public ReservationsPostRequestBodyNewCustomerLastNameMember1 getReservationsPostRequestBodyNewCustomerLastNameMember1() {
            return this.reservationsPostRequestBodyNewCustomerLastNameMember1;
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
                writer.writeObjectValue(null, this.getReservationsPostRequestBodyNewCustomerLastNameMember1());
            }
        }
        /**
         * Sets the reservationsPostRequestBody_newCustomer_lastNameMember1 property value. Composed type representation for type {@link ReservationsPostRequestBodyNewCustomerLastNameMember1}
         * @param value Value to set for the reservationsPostRequestBody_newCustomer_lastNameMember1 property.
         */
        public void setReservationsPostRequestBodyNewCustomerLastNameMember1(@jakarta.annotation.Nullable final ReservationsPostRequestBodyNewCustomerLastNameMember1 value) {
            this.reservationsPostRequestBodyNewCustomerLastNameMember1 = value;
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
