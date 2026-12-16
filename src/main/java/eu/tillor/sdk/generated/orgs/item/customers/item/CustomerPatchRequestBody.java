package eu.tillor.sdk.generated.orgs.item.customers.item;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.ComposedTypeWrapper;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.ParseNodeHelper;
import com.microsoft.kiota.serialization.SerializationWriter;
import com.microsoft.kiota.serialization.UntypedNode;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class CustomerPatchRequestBody implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The address property
     */
    private CustomerPatchRequestBodyAddress address;
    /**
     * The birthday property
     */
    private CustomerPatchRequestBodyBirthday birthday;
    /**
     * The birthplace property
     */
    private CustomerPatchRequestBodyBirthplace birthplace;
    /**
     * The city property
     */
    private CustomerPatchRequestBodyCity city;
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
    private CustomerPatchRequestBodyCountry country;
    /**
     * The customerType property
     */
    private CustomerPatchRequestBodyCustomerType customerType;
    /**
     * The customFields property
     */
    private CustomerPatchRequestBodyCustomFields customFields;
    /**
     * The email property
     */
    private Object email;
    /**
     * The firstName property
     */
    private String firstName;
    /**
     * The lastName property
     */
    private CustomerPatchRequestBodyLastName lastName;
    /**
     * The locale property
     */
    private CustomerPatchRequestBodyLocale locale;
    /**
     * The notes property
     */
    private CustomerPatchRequestBodyNotes notes;
    /**
     * The personalNumber property
     */
    private CustomerPatchRequestBodyPersonalNumber personalNumber;
    /**
     * The phone property
     */
    private CustomerPatchRequestBodyPhone phone;
    /**
     * The profession property
     */
    private CustomerPatchRequestBodyProfession profession;
    /**
     * The state property
     */
    private CustomerPatchRequestBodyState state;
    /**
     * The status property
     */
    private CustomerPatchRequestBodyStatus status;
    /**
     * The vatNumber property
     */
    private CustomerPatchRequestBodyVatNumber vatNumber;
    /**
     * The zipCode property
     */
    private CustomerPatchRequestBodyZipCode zipCode;
    /**
     * Instantiates a new {@link CustomerPatchRequestBody} and sets the default values.
     */
    public CustomerPatchRequestBody() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CustomerPatchRequestBody}
     */
    @jakarta.annotation.Nonnull
    public static CustomerPatchRequestBody createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CustomerPatchRequestBody();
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
     * @return a {@link CustomerPatchRequestBodyAddress}
     */
    @jakarta.annotation.Nullable
    public CustomerPatchRequestBodyAddress getAddress() {
        return this.address;
    }
    /**
     * Gets the birthday property value. The birthday property
     * @return a {@link CustomerPatchRequestBodyBirthday}
     */
    @jakarta.annotation.Nullable
    public CustomerPatchRequestBodyBirthday getBirthday() {
        return this.birthday;
    }
    /**
     * Gets the birthplace property value. The birthplace property
     * @return a {@link CustomerPatchRequestBodyBirthplace}
     */
    @jakarta.annotation.Nullable
    public CustomerPatchRequestBodyBirthplace getBirthplace() {
        return this.birthplace;
    }
    /**
     * Gets the city property value. The city property
     * @return a {@link CustomerPatchRequestBodyCity}
     */
    @jakarta.annotation.Nullable
    public CustomerPatchRequestBodyCity getCity() {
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
     * @return a {@link CustomerPatchRequestBodyCountry}
     */
    @jakarta.annotation.Nullable
    public CustomerPatchRequestBodyCountry getCountry() {
        return this.country;
    }
    /**
     * Gets the customerType property value. The customerType property
     * @return a {@link CustomerPatchRequestBodyCustomerType}
     */
    @jakarta.annotation.Nullable
    public CustomerPatchRequestBodyCustomerType getCustomerType() {
        return this.customerType;
    }
    /**
     * Gets the customFields property value. The customFields property
     * @return a {@link CustomerPatchRequestBodyCustomFields}
     */
    @jakarta.annotation.Nullable
    public CustomerPatchRequestBodyCustomFields getCustomFields() {
        return this.customFields;
    }
    /**
     * Gets the email property value. The email property
     * @return a {@link Object}: a Map, List, String, Number, Boolean or null
     */
    @jakarta.annotation.Nullable
    public Object getEmail() {
        return this.email;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(21);
        deserializerMap.put("address", (n) -> { this.setAddress(n.getObjectValue(CustomerPatchRequestBodyAddress::createFromDiscriminatorValue)); });
        deserializerMap.put("birthday", (n) -> { this.setBirthday(n.getObjectValue(CustomerPatchRequestBodyBirthday::createFromDiscriminatorValue)); });
        deserializerMap.put("birthplace", (n) -> { this.setBirthplace(n.getObjectValue(CustomerPatchRequestBodyBirthplace::createFromDiscriminatorValue)); });
        deserializerMap.put("city", (n) -> { this.setCity(n.getObjectValue(CustomerPatchRequestBodyCity::createFromDiscriminatorValue)); });
        deserializerMap.put("consentToCommunications", (n) -> { this.setConsentToCommunications(n.getBooleanValue()); });
        deserializerMap.put("consentToMarketing", (n) -> { this.setConsentToMarketing(n.getBooleanValue()); });
        deserializerMap.put("country", (n) -> { this.setCountry(n.getObjectValue(CustomerPatchRequestBodyCountry::createFromDiscriminatorValue)); });
        deserializerMap.put("customFields", (n) -> { this.setCustomFields(n.getObjectValue(CustomerPatchRequestBodyCustomFields::createFromDiscriminatorValue)); });
        deserializerMap.put("customerType", (n) -> { this.setCustomerType(n.getEnumValue(CustomerPatchRequestBodyCustomerType::forValue)); });
        deserializerMap.put("email", (n) -> { this.setEmail(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        deserializerMap.put("firstName", (n) -> { this.setFirstName(n.getStringValue()); });
        deserializerMap.put("lastName", (n) -> { this.setLastName(n.getObjectValue(CustomerPatchRequestBodyLastName::createFromDiscriminatorValue)); });
        deserializerMap.put("locale", (n) -> { this.setLocale(n.getObjectValue(CustomerPatchRequestBodyLocale::createFromDiscriminatorValue)); });
        deserializerMap.put("notes", (n) -> { this.setNotes(n.getObjectValue(CustomerPatchRequestBodyNotes::createFromDiscriminatorValue)); });
        deserializerMap.put("personalNumber", (n) -> { this.setPersonalNumber(n.getObjectValue(CustomerPatchRequestBodyPersonalNumber::createFromDiscriminatorValue)); });
        deserializerMap.put("phone", (n) -> { this.setPhone(n.getObjectValue(CustomerPatchRequestBodyPhone::createFromDiscriminatorValue)); });
        deserializerMap.put("profession", (n) -> { this.setProfession(n.getObjectValue(CustomerPatchRequestBodyProfession::createFromDiscriminatorValue)); });
        deserializerMap.put("state", (n) -> { this.setState(n.getObjectValue(CustomerPatchRequestBodyState::createFromDiscriminatorValue)); });
        deserializerMap.put("status", (n) -> { this.setStatus(n.getEnumValue(CustomerPatchRequestBodyStatus::forValue)); });
        deserializerMap.put("vatNumber", (n) -> { this.setVatNumber(n.getObjectValue(CustomerPatchRequestBodyVatNumber::createFromDiscriminatorValue)); });
        deserializerMap.put("zipCode", (n) -> { this.setZipCode(n.getObjectValue(CustomerPatchRequestBodyZipCode::createFromDiscriminatorValue)); });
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
     * Gets the lastName property value. The lastName property
     * @return a {@link CustomerPatchRequestBodyLastName}
     */
    @jakarta.annotation.Nullable
    public CustomerPatchRequestBodyLastName getLastName() {
        return this.lastName;
    }
    /**
     * Gets the locale property value. The locale property
     * @return a {@link CustomerPatchRequestBodyLocale}
     */
    @jakarta.annotation.Nullable
    public CustomerPatchRequestBodyLocale getLocale() {
        return this.locale;
    }
    /**
     * Gets the notes property value. The notes property
     * @return a {@link CustomerPatchRequestBodyNotes}
     */
    @jakarta.annotation.Nullable
    public CustomerPatchRequestBodyNotes getNotes() {
        return this.notes;
    }
    /**
     * Gets the personalNumber property value. The personalNumber property
     * @return a {@link CustomerPatchRequestBodyPersonalNumber}
     */
    @jakarta.annotation.Nullable
    public CustomerPatchRequestBodyPersonalNumber getPersonalNumber() {
        return this.personalNumber;
    }
    /**
     * Gets the phone property value. The phone property
     * @return a {@link CustomerPatchRequestBodyPhone}
     */
    @jakarta.annotation.Nullable
    public CustomerPatchRequestBodyPhone getPhone() {
        return this.phone;
    }
    /**
     * Gets the profession property value. The profession property
     * @return a {@link CustomerPatchRequestBodyProfession}
     */
    @jakarta.annotation.Nullable
    public CustomerPatchRequestBodyProfession getProfession() {
        return this.profession;
    }
    /**
     * Gets the state property value. The state property
     * @return a {@link CustomerPatchRequestBodyState}
     */
    @jakarta.annotation.Nullable
    public CustomerPatchRequestBodyState getState() {
        return this.state;
    }
    /**
     * Gets the status property value. The status property
     * @return a {@link CustomerPatchRequestBodyStatus}
     */
    @jakarta.annotation.Nullable
    public CustomerPatchRequestBodyStatus getStatus() {
        return this.status;
    }
    /**
     * Gets the vatNumber property value. The vatNumber property
     * @return a {@link CustomerPatchRequestBodyVatNumber}
     */
    @jakarta.annotation.Nullable
    public CustomerPatchRequestBodyVatNumber getVatNumber() {
        return this.vatNumber;
    }
    /**
     * Gets the zipCode property value. The zipCode property
     * @return a {@link CustomerPatchRequestBodyZipCode}
     */
    @jakarta.annotation.Nullable
    public CustomerPatchRequestBodyZipCode getZipCode() {
        return this.zipCode;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("address", this.getAddress());
        writer.writeObjectValue("birthday", this.getBirthday());
        writer.writeObjectValue("birthplace", this.getBirthplace());
        writer.writeObjectValue("city", this.getCity());
        writer.writeBooleanValue("consentToCommunications", this.getConsentToCommunications());
        writer.writeBooleanValue("consentToMarketing", this.getConsentToMarketing());
        writer.writeObjectValue("country", this.getCountry());
        writer.writeEnumValue("customerType", this.getCustomerType());
        writer.writeObjectValue("customFields", this.getCustomFields());
        writer.writeObjectValue("email", eu.tillor.sdk.internal.Json.toNode(this.getEmail()));
        writer.writeStringValue("firstName", this.getFirstName());
        writer.writeObjectValue("lastName", this.getLastName());
        writer.writeObjectValue("locale", this.getLocale());
        writer.writeObjectValue("notes", this.getNotes());
        writer.writeObjectValue("personalNumber", this.getPersonalNumber());
        writer.writeObjectValue("phone", this.getPhone());
        writer.writeObjectValue("profession", this.getProfession());
        writer.writeObjectValue("state", this.getState());
        writer.writeEnumValue("status", this.getStatus());
        writer.writeObjectValue("vatNumber", this.getVatNumber());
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
    public void setAddress(@jakarta.annotation.Nullable final CustomerPatchRequestBodyAddress value) {
        this.address = value;
    }
    /**
     * Sets the birthday property value. The birthday property
     * @param value Value to set for the birthday property.
     */
    public void setBirthday(@jakarta.annotation.Nullable final CustomerPatchRequestBodyBirthday value) {
        this.birthday = value;
    }
    /**
     * Sets the birthplace property value. The birthplace property
     * @param value Value to set for the birthplace property.
     */
    public void setBirthplace(@jakarta.annotation.Nullable final CustomerPatchRequestBodyBirthplace value) {
        this.birthplace = value;
    }
    /**
     * Sets the city property value. The city property
     * @param value Value to set for the city property.
     */
    public void setCity(@jakarta.annotation.Nullable final CustomerPatchRequestBodyCity value) {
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
    public void setCountry(@jakarta.annotation.Nullable final CustomerPatchRequestBodyCountry value) {
        this.country = value;
    }
    /**
     * Sets the customerType property value. The customerType property
     * @param value Value to set for the customerType property.
     */
    public void setCustomerType(@jakarta.annotation.Nullable final CustomerPatchRequestBodyCustomerType value) {
        this.customerType = value;
    }
    /**
     * Sets the customFields property value. The customFields property
     * @param value Value to set for the customFields property.
     */
    public void setCustomFields(@jakarta.annotation.Nullable final CustomerPatchRequestBodyCustomFields value) {
        this.customFields = value;
    }
    /**
     * Sets the email property value. The email property
     * @param value Value to set for the email property.
     */
    public void setEmail(@jakarta.annotation.Nullable final Object value) {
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
     * Sets the lastName property value. The lastName property
     * @param value Value to set for the lastName property.
     */
    public void setLastName(@jakarta.annotation.Nullable final CustomerPatchRequestBodyLastName value) {
        this.lastName = value;
    }
    /**
     * Sets the locale property value. The locale property
     * @param value Value to set for the locale property.
     */
    public void setLocale(@jakarta.annotation.Nullable final CustomerPatchRequestBodyLocale value) {
        this.locale = value;
    }
    /**
     * Sets the notes property value. The notes property
     * @param value Value to set for the notes property.
     */
    public void setNotes(@jakarta.annotation.Nullable final CustomerPatchRequestBodyNotes value) {
        this.notes = value;
    }
    /**
     * Sets the personalNumber property value. The personalNumber property
     * @param value Value to set for the personalNumber property.
     */
    public void setPersonalNumber(@jakarta.annotation.Nullable final CustomerPatchRequestBodyPersonalNumber value) {
        this.personalNumber = value;
    }
    /**
     * Sets the phone property value. The phone property
     * @param value Value to set for the phone property.
     */
    public void setPhone(@jakarta.annotation.Nullable final CustomerPatchRequestBodyPhone value) {
        this.phone = value;
    }
    /**
     * Sets the profession property value. The profession property
     * @param value Value to set for the profession property.
     */
    public void setProfession(@jakarta.annotation.Nullable final CustomerPatchRequestBodyProfession value) {
        this.profession = value;
    }
    /**
     * Sets the state property value. The state property
     * @param value Value to set for the state property.
     */
    public void setState(@jakarta.annotation.Nullable final CustomerPatchRequestBodyState value) {
        this.state = value;
    }
    /**
     * Sets the status property value. The status property
     * @param value Value to set for the status property.
     */
    public void setStatus(@jakarta.annotation.Nullable final CustomerPatchRequestBodyStatus value) {
        this.status = value;
    }
    /**
     * Sets the vatNumber property value. The vatNumber property
     * @param value Value to set for the vatNumber property.
     */
    public void setVatNumber(@jakarta.annotation.Nullable final CustomerPatchRequestBodyVatNumber value) {
        this.vatNumber = value;
    }
    /**
     * Sets the zipCode property value. The zipCode property
     * @param value Value to set for the zipCode property.
     */
    public void setZipCode(@jakarta.annotation.Nullable final CustomerPatchRequestBodyZipCode value) {
        this.zipCode = value;
    }
    /**
     * Composed type wrapper for classes {@link CustomerPatchRequestBodyAddressMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class CustomerPatchRequestBodyAddress implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link CustomerPatchRequestBodyAddressMember1}
         */
        private CustomerPatchRequestBodyAddressMember1 customerPatchRequestBodyAddressMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link CustomerPatchRequestBodyAddress}
         */
        @jakarta.annotation.Nonnull
        public static CustomerPatchRequestBodyAddress createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final CustomerPatchRequestBodyAddress result = new CustomerPatchRequestBodyAddress();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setCustomerPatchRequestBodyAddressMember1(new CustomerPatchRequestBodyAddressMember1());
            }
            return result;
        }
        /**
         * Gets the CustomerPatchRequestBody_addressMember1 property value. Composed type representation for type {@link CustomerPatchRequestBodyAddressMember1}
         * @return a {@link CustomerPatchRequestBodyAddressMember1}
         */
        @jakarta.annotation.Nullable
        public CustomerPatchRequestBodyAddressMember1 getCustomerPatchRequestBodyAddressMember1() {
            return this.customerPatchRequestBodyAddressMember1;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getCustomerPatchRequestBodyAddressMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getCustomerPatchRequestBodyAddressMember1());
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
                writer.writeObjectValue(null, this.getCustomerPatchRequestBodyAddressMember1());
            }
        }
        /**
         * Sets the CustomerPatchRequestBody_addressMember1 property value. Composed type representation for type {@link CustomerPatchRequestBodyAddressMember1}
         * @param value Value to set for the CustomerPatchRequestBody_addressMember1 property.
         */
        public void setCustomerPatchRequestBodyAddressMember1(@jakarta.annotation.Nullable final CustomerPatchRequestBodyAddressMember1 value) {
            this.customerPatchRequestBodyAddressMember1 = value;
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
     * Composed type wrapper for classes {@link CustomerPatchRequestBodyBirthdayMember1}, {@link OffsetDateTime}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class CustomerPatchRequestBodyBirthday implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link CustomerPatchRequestBodyBirthdayMember1}
         */
        private CustomerPatchRequestBodyBirthdayMember1 customerPatchRequestBodyBirthdayMember1;
        /**
         * Composed type representation for type {@link OffsetDateTime}
         */
        private OffsetDateTime dateTimeOffset;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link CustomerPatchRequestBodyBirthday}
         */
        @jakarta.annotation.Nonnull
        public static CustomerPatchRequestBodyBirthday createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final CustomerPatchRequestBodyBirthday result = new CustomerPatchRequestBodyBirthday();
            if (parseNode.getOffsetDateTimeValue() != null) {
                result.setDateTimeOffset(parseNode.getOffsetDateTimeValue());
            } else {
                result.setCustomerPatchRequestBodyBirthdayMember1(new CustomerPatchRequestBodyBirthdayMember1());
            }
            return result;
        }
        /**
         * Gets the CustomerPatchRequestBody_birthdayMember1 property value. Composed type representation for type {@link CustomerPatchRequestBodyBirthdayMember1}
         * @return a {@link CustomerPatchRequestBodyBirthdayMember1}
         */
        @jakarta.annotation.Nullable
        public CustomerPatchRequestBodyBirthdayMember1 getCustomerPatchRequestBodyBirthdayMember1() {
            return this.customerPatchRequestBodyBirthdayMember1;
        }
        /**
         * Gets the DateTimeOffset property value. Composed type representation for type {@link OffsetDateTime}
         * @return a {@link OffsetDateTime}
         */
        @jakarta.annotation.Nullable
        public OffsetDateTime getDateTimeOffset() {
            return this.dateTimeOffset;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getCustomerPatchRequestBodyBirthdayMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getCustomerPatchRequestBodyBirthdayMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            if (this.getDateTimeOffset() != null) {
                writer.writeOffsetDateTimeValue(null, this.getDateTimeOffset());
            } else {
                writer.writeObjectValue(null, this.getCustomerPatchRequestBodyBirthdayMember1());
            }
        }
        /**
         * Sets the CustomerPatchRequestBody_birthdayMember1 property value. Composed type representation for type {@link CustomerPatchRequestBodyBirthdayMember1}
         * @param value Value to set for the CustomerPatchRequestBody_birthdayMember1 property.
         */
        public void setCustomerPatchRequestBodyBirthdayMember1(@jakarta.annotation.Nullable final CustomerPatchRequestBodyBirthdayMember1 value) {
            this.customerPatchRequestBodyBirthdayMember1 = value;
        }
        /**
         * Sets the DateTimeOffset property value. Composed type representation for type {@link OffsetDateTime}
         * @param value Value to set for the DateTimeOffset property.
         */
        public void setDateTimeOffset(@jakarta.annotation.Nullable final OffsetDateTime value) {
            this.dateTimeOffset = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link CustomerPatchRequestBodyBirthplaceMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class CustomerPatchRequestBodyBirthplace implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link CustomerPatchRequestBodyBirthplaceMember1}
         */
        private CustomerPatchRequestBodyBirthplaceMember1 customerPatchRequestBodyBirthplaceMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link CustomerPatchRequestBodyBirthplace}
         */
        @jakarta.annotation.Nonnull
        public static CustomerPatchRequestBodyBirthplace createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final CustomerPatchRequestBodyBirthplace result = new CustomerPatchRequestBodyBirthplace();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setCustomerPatchRequestBodyBirthplaceMember1(new CustomerPatchRequestBodyBirthplaceMember1());
            }
            return result;
        }
        /**
         * Gets the CustomerPatchRequestBody_birthplaceMember1 property value. Composed type representation for type {@link CustomerPatchRequestBodyBirthplaceMember1}
         * @return a {@link CustomerPatchRequestBodyBirthplaceMember1}
         */
        @jakarta.annotation.Nullable
        public CustomerPatchRequestBodyBirthplaceMember1 getCustomerPatchRequestBodyBirthplaceMember1() {
            return this.customerPatchRequestBodyBirthplaceMember1;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getCustomerPatchRequestBodyBirthplaceMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getCustomerPatchRequestBodyBirthplaceMember1());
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
                writer.writeObjectValue(null, this.getCustomerPatchRequestBodyBirthplaceMember1());
            }
        }
        /**
         * Sets the CustomerPatchRequestBody_birthplaceMember1 property value. Composed type representation for type {@link CustomerPatchRequestBodyBirthplaceMember1}
         * @param value Value to set for the CustomerPatchRequestBody_birthplaceMember1 property.
         */
        public void setCustomerPatchRequestBodyBirthplaceMember1(@jakarta.annotation.Nullable final CustomerPatchRequestBodyBirthplaceMember1 value) {
            this.customerPatchRequestBodyBirthplaceMember1 = value;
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
     * Composed type wrapper for classes {@link CustomerPatchRequestBodyCityMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class CustomerPatchRequestBodyCity implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link CustomerPatchRequestBodyCityMember1}
         */
        private CustomerPatchRequestBodyCityMember1 customerPatchRequestBodyCityMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link CustomerPatchRequestBodyCity}
         */
        @jakarta.annotation.Nonnull
        public static CustomerPatchRequestBodyCity createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final CustomerPatchRequestBodyCity result = new CustomerPatchRequestBodyCity();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setCustomerPatchRequestBodyCityMember1(new CustomerPatchRequestBodyCityMember1());
            }
            return result;
        }
        /**
         * Gets the CustomerPatchRequestBody_cityMember1 property value. Composed type representation for type {@link CustomerPatchRequestBodyCityMember1}
         * @return a {@link CustomerPatchRequestBodyCityMember1}
         */
        @jakarta.annotation.Nullable
        public CustomerPatchRequestBodyCityMember1 getCustomerPatchRequestBodyCityMember1() {
            return this.customerPatchRequestBodyCityMember1;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getCustomerPatchRequestBodyCityMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getCustomerPatchRequestBodyCityMember1());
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
                writer.writeObjectValue(null, this.getCustomerPatchRequestBodyCityMember1());
            }
        }
        /**
         * Sets the CustomerPatchRequestBody_cityMember1 property value. Composed type representation for type {@link CustomerPatchRequestBodyCityMember1}
         * @param value Value to set for the CustomerPatchRequestBody_cityMember1 property.
         */
        public void setCustomerPatchRequestBodyCityMember1(@jakarta.annotation.Nullable final CustomerPatchRequestBodyCityMember1 value) {
            this.customerPatchRequestBodyCityMember1 = value;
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
     * Composed type wrapper for classes {@link CustomerPatchRequestBodyCountryMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class CustomerPatchRequestBodyCountry implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link CustomerPatchRequestBodyCountryMember1}
         */
        private CustomerPatchRequestBodyCountryMember1 customerPatchRequestBodyCountryMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link CustomerPatchRequestBodyCountry}
         */
        @jakarta.annotation.Nonnull
        public static CustomerPatchRequestBodyCountry createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final CustomerPatchRequestBodyCountry result = new CustomerPatchRequestBodyCountry();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setCustomerPatchRequestBodyCountryMember1(new CustomerPatchRequestBodyCountryMember1());
            }
            return result;
        }
        /**
         * Gets the CustomerPatchRequestBody_countryMember1 property value. Composed type representation for type {@link CustomerPatchRequestBodyCountryMember1}
         * @return a {@link CustomerPatchRequestBodyCountryMember1}
         */
        @jakarta.annotation.Nullable
        public CustomerPatchRequestBodyCountryMember1 getCustomerPatchRequestBodyCountryMember1() {
            return this.customerPatchRequestBodyCountryMember1;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getCustomerPatchRequestBodyCountryMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getCustomerPatchRequestBodyCountryMember1());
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
                writer.writeObjectValue(null, this.getCustomerPatchRequestBodyCountryMember1());
            }
        }
        /**
         * Sets the CustomerPatchRequestBody_countryMember1 property value. Composed type representation for type {@link CustomerPatchRequestBodyCountryMember1}
         * @param value Value to set for the CustomerPatchRequestBody_countryMember1 property.
         */
        public void setCustomerPatchRequestBodyCountryMember1(@jakarta.annotation.Nullable final CustomerPatchRequestBodyCountryMember1 value) {
            this.customerPatchRequestBodyCountryMember1 = value;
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
     * Composed type wrapper for classes {@link CustomerPatchRequestBodyLastNameMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class CustomerPatchRequestBodyLastName implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link CustomerPatchRequestBodyLastNameMember1}
         */
        private CustomerPatchRequestBodyLastNameMember1 customerPatchRequestBodyLastNameMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link CustomerPatchRequestBodyLastName}
         */
        @jakarta.annotation.Nonnull
        public static CustomerPatchRequestBodyLastName createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final CustomerPatchRequestBodyLastName result = new CustomerPatchRequestBodyLastName();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setCustomerPatchRequestBodyLastNameMember1(new CustomerPatchRequestBodyLastNameMember1());
            }
            return result;
        }
        /**
         * Gets the CustomerPatchRequestBody_lastNameMember1 property value. Composed type representation for type {@link CustomerPatchRequestBodyLastNameMember1}
         * @return a {@link CustomerPatchRequestBodyLastNameMember1}
         */
        @jakarta.annotation.Nullable
        public CustomerPatchRequestBodyLastNameMember1 getCustomerPatchRequestBodyLastNameMember1() {
            return this.customerPatchRequestBodyLastNameMember1;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getCustomerPatchRequestBodyLastNameMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getCustomerPatchRequestBodyLastNameMember1());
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
                writer.writeObjectValue(null, this.getCustomerPatchRequestBodyLastNameMember1());
            }
        }
        /**
         * Sets the CustomerPatchRequestBody_lastNameMember1 property value. Composed type representation for type {@link CustomerPatchRequestBodyLastNameMember1}
         * @param value Value to set for the CustomerPatchRequestBody_lastNameMember1 property.
         */
        public void setCustomerPatchRequestBodyLastNameMember1(@jakarta.annotation.Nullable final CustomerPatchRequestBodyLastNameMember1 value) {
            this.customerPatchRequestBodyLastNameMember1 = value;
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
     * Composed type wrapper for classes {@link CustomerPatchRequestBodyLocaleMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class CustomerPatchRequestBodyLocale implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link CustomerPatchRequestBodyLocaleMember1}
         */
        private CustomerPatchRequestBodyLocaleMember1 customerPatchRequestBodyLocaleMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link CustomerPatchRequestBodyLocale}
         */
        @jakarta.annotation.Nonnull
        public static CustomerPatchRequestBodyLocale createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final CustomerPatchRequestBodyLocale result = new CustomerPatchRequestBodyLocale();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setCustomerPatchRequestBodyLocaleMember1(new CustomerPatchRequestBodyLocaleMember1());
            }
            return result;
        }
        /**
         * Gets the CustomerPatchRequestBody_localeMember1 property value. Composed type representation for type {@link CustomerPatchRequestBodyLocaleMember1}
         * @return a {@link CustomerPatchRequestBodyLocaleMember1}
         */
        @jakarta.annotation.Nullable
        public CustomerPatchRequestBodyLocaleMember1 getCustomerPatchRequestBodyLocaleMember1() {
            return this.customerPatchRequestBodyLocaleMember1;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getCustomerPatchRequestBodyLocaleMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getCustomerPatchRequestBodyLocaleMember1());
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
                writer.writeObjectValue(null, this.getCustomerPatchRequestBodyLocaleMember1());
            }
        }
        /**
         * Sets the CustomerPatchRequestBody_localeMember1 property value. Composed type representation for type {@link CustomerPatchRequestBodyLocaleMember1}
         * @param value Value to set for the CustomerPatchRequestBody_localeMember1 property.
         */
        public void setCustomerPatchRequestBodyLocaleMember1(@jakarta.annotation.Nullable final CustomerPatchRequestBodyLocaleMember1 value) {
            this.customerPatchRequestBodyLocaleMember1 = value;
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
     * Composed type wrapper for classes {@link CustomerPatchRequestBodyNotesMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class CustomerPatchRequestBodyNotes implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link CustomerPatchRequestBodyNotesMember1}
         */
        private CustomerPatchRequestBodyNotesMember1 customerPatchRequestBodyNotesMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link CustomerPatchRequestBodyNotes}
         */
        @jakarta.annotation.Nonnull
        public static CustomerPatchRequestBodyNotes createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final CustomerPatchRequestBodyNotes result = new CustomerPatchRequestBodyNotes();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setCustomerPatchRequestBodyNotesMember1(new CustomerPatchRequestBodyNotesMember1());
            }
            return result;
        }
        /**
         * Gets the CustomerPatchRequestBody_notesMember1 property value. Composed type representation for type {@link CustomerPatchRequestBodyNotesMember1}
         * @return a {@link CustomerPatchRequestBodyNotesMember1}
         */
        @jakarta.annotation.Nullable
        public CustomerPatchRequestBodyNotesMember1 getCustomerPatchRequestBodyNotesMember1() {
            return this.customerPatchRequestBodyNotesMember1;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getCustomerPatchRequestBodyNotesMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getCustomerPatchRequestBodyNotesMember1());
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
                writer.writeObjectValue(null, this.getCustomerPatchRequestBodyNotesMember1());
            }
        }
        /**
         * Sets the CustomerPatchRequestBody_notesMember1 property value. Composed type representation for type {@link CustomerPatchRequestBodyNotesMember1}
         * @param value Value to set for the CustomerPatchRequestBody_notesMember1 property.
         */
        public void setCustomerPatchRequestBodyNotesMember1(@jakarta.annotation.Nullable final CustomerPatchRequestBodyNotesMember1 value) {
            this.customerPatchRequestBodyNotesMember1 = value;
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
     * Composed type wrapper for classes {@link CustomerPatchRequestBodyPersonalNumberMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class CustomerPatchRequestBodyPersonalNumber implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link CustomerPatchRequestBodyPersonalNumberMember1}
         */
        private CustomerPatchRequestBodyPersonalNumberMember1 customerPatchRequestBodyPersonalNumberMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link CustomerPatchRequestBodyPersonalNumber}
         */
        @jakarta.annotation.Nonnull
        public static CustomerPatchRequestBodyPersonalNumber createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final CustomerPatchRequestBodyPersonalNumber result = new CustomerPatchRequestBodyPersonalNumber();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setCustomerPatchRequestBodyPersonalNumberMember1(new CustomerPatchRequestBodyPersonalNumberMember1());
            }
            return result;
        }
        /**
         * Gets the CustomerPatchRequestBody_personalNumberMember1 property value. Composed type representation for type {@link CustomerPatchRequestBodyPersonalNumberMember1}
         * @return a {@link CustomerPatchRequestBodyPersonalNumberMember1}
         */
        @jakarta.annotation.Nullable
        public CustomerPatchRequestBodyPersonalNumberMember1 getCustomerPatchRequestBodyPersonalNumberMember1() {
            return this.customerPatchRequestBodyPersonalNumberMember1;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getCustomerPatchRequestBodyPersonalNumberMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getCustomerPatchRequestBodyPersonalNumberMember1());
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
                writer.writeObjectValue(null, this.getCustomerPatchRequestBodyPersonalNumberMember1());
            }
        }
        /**
         * Sets the CustomerPatchRequestBody_personalNumberMember1 property value. Composed type representation for type {@link CustomerPatchRequestBodyPersonalNumberMember1}
         * @param value Value to set for the CustomerPatchRequestBody_personalNumberMember1 property.
         */
        public void setCustomerPatchRequestBodyPersonalNumberMember1(@jakarta.annotation.Nullable final CustomerPatchRequestBodyPersonalNumberMember1 value) {
            this.customerPatchRequestBodyPersonalNumberMember1 = value;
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
     * Composed type wrapper for classes {@link CustomerPatchRequestBodyPhoneMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class CustomerPatchRequestBodyPhone implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link CustomerPatchRequestBodyPhoneMember1}
         */
        private CustomerPatchRequestBodyPhoneMember1 customerPatchRequestBodyPhoneMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link CustomerPatchRequestBodyPhone}
         */
        @jakarta.annotation.Nonnull
        public static CustomerPatchRequestBodyPhone createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final CustomerPatchRequestBodyPhone result = new CustomerPatchRequestBodyPhone();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setCustomerPatchRequestBodyPhoneMember1(new CustomerPatchRequestBodyPhoneMember1());
            }
            return result;
        }
        /**
         * Gets the CustomerPatchRequestBody_phoneMember1 property value. Composed type representation for type {@link CustomerPatchRequestBodyPhoneMember1}
         * @return a {@link CustomerPatchRequestBodyPhoneMember1}
         */
        @jakarta.annotation.Nullable
        public CustomerPatchRequestBodyPhoneMember1 getCustomerPatchRequestBodyPhoneMember1() {
            return this.customerPatchRequestBodyPhoneMember1;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getCustomerPatchRequestBodyPhoneMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getCustomerPatchRequestBodyPhoneMember1());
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
                writer.writeObjectValue(null, this.getCustomerPatchRequestBodyPhoneMember1());
            }
        }
        /**
         * Sets the CustomerPatchRequestBody_phoneMember1 property value. Composed type representation for type {@link CustomerPatchRequestBodyPhoneMember1}
         * @param value Value to set for the CustomerPatchRequestBody_phoneMember1 property.
         */
        public void setCustomerPatchRequestBodyPhoneMember1(@jakarta.annotation.Nullable final CustomerPatchRequestBodyPhoneMember1 value) {
            this.customerPatchRequestBodyPhoneMember1 = value;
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
     * Composed type wrapper for classes {@link CustomerPatchRequestBodyProfessionMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class CustomerPatchRequestBodyProfession implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link CustomerPatchRequestBodyProfessionMember1}
         */
        private CustomerPatchRequestBodyProfessionMember1 customerPatchRequestBodyProfessionMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link CustomerPatchRequestBodyProfession}
         */
        @jakarta.annotation.Nonnull
        public static CustomerPatchRequestBodyProfession createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final CustomerPatchRequestBodyProfession result = new CustomerPatchRequestBodyProfession();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setCustomerPatchRequestBodyProfessionMember1(new CustomerPatchRequestBodyProfessionMember1());
            }
            return result;
        }
        /**
         * Gets the CustomerPatchRequestBody_professionMember1 property value. Composed type representation for type {@link CustomerPatchRequestBodyProfessionMember1}
         * @return a {@link CustomerPatchRequestBodyProfessionMember1}
         */
        @jakarta.annotation.Nullable
        public CustomerPatchRequestBodyProfessionMember1 getCustomerPatchRequestBodyProfessionMember1() {
            return this.customerPatchRequestBodyProfessionMember1;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getCustomerPatchRequestBodyProfessionMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getCustomerPatchRequestBodyProfessionMember1());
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
                writer.writeObjectValue(null, this.getCustomerPatchRequestBodyProfessionMember1());
            }
        }
        /**
         * Sets the CustomerPatchRequestBody_professionMember1 property value. Composed type representation for type {@link CustomerPatchRequestBodyProfessionMember1}
         * @param value Value to set for the CustomerPatchRequestBody_professionMember1 property.
         */
        public void setCustomerPatchRequestBodyProfessionMember1(@jakarta.annotation.Nullable final CustomerPatchRequestBodyProfessionMember1 value) {
            this.customerPatchRequestBodyProfessionMember1 = value;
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
     * Composed type wrapper for classes {@link CustomerPatchRequestBodyStateMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class CustomerPatchRequestBodyState implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link CustomerPatchRequestBodyStateMember1}
         */
        private CustomerPatchRequestBodyStateMember1 customerPatchRequestBodyStateMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link CustomerPatchRequestBodyState}
         */
        @jakarta.annotation.Nonnull
        public static CustomerPatchRequestBodyState createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final CustomerPatchRequestBodyState result = new CustomerPatchRequestBodyState();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setCustomerPatchRequestBodyStateMember1(new CustomerPatchRequestBodyStateMember1());
            }
            return result;
        }
        /**
         * Gets the CustomerPatchRequestBody_stateMember1 property value. Composed type representation for type {@link CustomerPatchRequestBodyStateMember1}
         * @return a {@link CustomerPatchRequestBodyStateMember1}
         */
        @jakarta.annotation.Nullable
        public CustomerPatchRequestBodyStateMember1 getCustomerPatchRequestBodyStateMember1() {
            return this.customerPatchRequestBodyStateMember1;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getCustomerPatchRequestBodyStateMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getCustomerPatchRequestBodyStateMember1());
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
                writer.writeObjectValue(null, this.getCustomerPatchRequestBodyStateMember1());
            }
        }
        /**
         * Sets the CustomerPatchRequestBody_stateMember1 property value. Composed type representation for type {@link CustomerPatchRequestBodyStateMember1}
         * @param value Value to set for the CustomerPatchRequestBody_stateMember1 property.
         */
        public void setCustomerPatchRequestBodyStateMember1(@jakarta.annotation.Nullable final CustomerPatchRequestBodyStateMember1 value) {
            this.customerPatchRequestBodyStateMember1 = value;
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
     * Composed type wrapper for classes {@link CustomerPatchRequestBodyVatNumberMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class CustomerPatchRequestBodyVatNumber implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link CustomerPatchRequestBodyVatNumberMember1}
         */
        private CustomerPatchRequestBodyVatNumberMember1 customerPatchRequestBodyVatNumberMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link CustomerPatchRequestBodyVatNumber}
         */
        @jakarta.annotation.Nonnull
        public static CustomerPatchRequestBodyVatNumber createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final CustomerPatchRequestBodyVatNumber result = new CustomerPatchRequestBodyVatNumber();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setCustomerPatchRequestBodyVatNumberMember1(new CustomerPatchRequestBodyVatNumberMember1());
            }
            return result;
        }
        /**
         * Gets the CustomerPatchRequestBody_vatNumberMember1 property value. Composed type representation for type {@link CustomerPatchRequestBodyVatNumberMember1}
         * @return a {@link CustomerPatchRequestBodyVatNumberMember1}
         */
        @jakarta.annotation.Nullable
        public CustomerPatchRequestBodyVatNumberMember1 getCustomerPatchRequestBodyVatNumberMember1() {
            return this.customerPatchRequestBodyVatNumberMember1;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getCustomerPatchRequestBodyVatNumberMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getCustomerPatchRequestBodyVatNumberMember1());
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
                writer.writeObjectValue(null, this.getCustomerPatchRequestBodyVatNumberMember1());
            }
        }
        /**
         * Sets the CustomerPatchRequestBody_vatNumberMember1 property value. Composed type representation for type {@link CustomerPatchRequestBodyVatNumberMember1}
         * @param value Value to set for the CustomerPatchRequestBody_vatNumberMember1 property.
         */
        public void setCustomerPatchRequestBodyVatNumberMember1(@jakarta.annotation.Nullable final CustomerPatchRequestBodyVatNumberMember1 value) {
            this.customerPatchRequestBodyVatNumberMember1 = value;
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
     * Composed type wrapper for classes {@link CustomerPatchRequestBodyZipCodeMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class CustomerPatchRequestBodyZipCode implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link CustomerPatchRequestBodyZipCodeMember1}
         */
        private CustomerPatchRequestBodyZipCodeMember1 customerPatchRequestBodyZipCodeMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link CustomerPatchRequestBodyZipCode}
         */
        @jakarta.annotation.Nonnull
        public static CustomerPatchRequestBodyZipCode createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final CustomerPatchRequestBodyZipCode result = new CustomerPatchRequestBodyZipCode();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setCustomerPatchRequestBodyZipCodeMember1(new CustomerPatchRequestBodyZipCodeMember1());
            }
            return result;
        }
        /**
         * Gets the CustomerPatchRequestBody_zipCodeMember1 property value. Composed type representation for type {@link CustomerPatchRequestBodyZipCodeMember1}
         * @return a {@link CustomerPatchRequestBodyZipCodeMember1}
         */
        @jakarta.annotation.Nullable
        public CustomerPatchRequestBodyZipCodeMember1 getCustomerPatchRequestBodyZipCodeMember1() {
            return this.customerPatchRequestBodyZipCodeMember1;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getCustomerPatchRequestBodyZipCodeMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getCustomerPatchRequestBodyZipCodeMember1());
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
                writer.writeObjectValue(null, this.getCustomerPatchRequestBodyZipCodeMember1());
            }
        }
        /**
         * Sets the CustomerPatchRequestBody_zipCodeMember1 property value. Composed type representation for type {@link CustomerPatchRequestBodyZipCodeMember1}
         * @param value Value to set for the CustomerPatchRequestBody_zipCodeMember1 property.
         */
        public void setCustomerPatchRequestBodyZipCodeMember1(@jakarta.annotation.Nullable final CustomerPatchRequestBodyZipCodeMember1 value) {
            this.customerPatchRequestBodyZipCodeMember1 = value;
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
