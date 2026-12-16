package eu.tillor.sdk.generated.orgs.item.contacts.item;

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
public class ContactsPatchRequestBody implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The address property
     */
    private ContactsPatchRequestBodyAddress address;
    /**
     * The birthday property
     */
    private ContactsPatchRequestBodyBirthday birthday;
    /**
     * The birthplace property
     */
    private ContactsPatchRequestBodyBirthplace birthplace;
    /**
     * The comments property
     */
    private ContactsPatchRequestBodyComments comments;
    /**
     * The country property
     */
    private ContactsPatchRequestBodyCountry country;
    /**
     * The email property
     */
    private Object email;
    /**
     * The firstName property
     */
    private String firstName;
    /**
     * The isEmergencyContact property
     */
    private Boolean isEmergencyContact;
    /**
     * The lastName property
     */
    private ContactsPatchRequestBodyLastName lastName;
    /**
     * The locale property
     */
    private ContactsPatchRequestBodyLocale locale;
    /**
     * The mentionOnInvoice property
     */
    private Boolean mentionOnInvoice;
    /**
     * The personalNumber property
     */
    private ContactsPatchRequestBodyPersonalNumber personalNumber;
    /**
     * The phone property
     */
    private ContactsPatchRequestBodyPhone phone;
    /**
     * The portalAccess property
     */
    private Boolean portalAccess;
    /**
     * The profession property
     */
    private ContactsPatchRequestBodyProfession profession;
    /**
     * The relation property
     */
    private ContactsPatchRequestBodyRelation relation;
    /**
     * The relationOther property
     */
    private ContactsPatchRequestBodyRelationOther relationOther;
    /**
     * Instantiates a new {@link ContactsPatchRequestBody} and sets the default values.
     */
    public ContactsPatchRequestBody() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link ContactsPatchRequestBody}
     */
    @jakarta.annotation.Nonnull
    public static ContactsPatchRequestBody createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new ContactsPatchRequestBody();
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
     * @return a {@link ContactsPatchRequestBodyAddress}
     */
    @jakarta.annotation.Nullable
    public ContactsPatchRequestBodyAddress getAddress() {
        return this.address;
    }
    /**
     * Gets the birthday property value. The birthday property
     * @return a {@link ContactsPatchRequestBodyBirthday}
     */
    @jakarta.annotation.Nullable
    public ContactsPatchRequestBodyBirthday getBirthday() {
        return this.birthday;
    }
    /**
     * Gets the birthplace property value. The birthplace property
     * @return a {@link ContactsPatchRequestBodyBirthplace}
     */
    @jakarta.annotation.Nullable
    public ContactsPatchRequestBodyBirthplace getBirthplace() {
        return this.birthplace;
    }
    /**
     * Gets the comments property value. The comments property
     * @return a {@link ContactsPatchRequestBodyComments}
     */
    @jakarta.annotation.Nullable
    public ContactsPatchRequestBodyComments getComments() {
        return this.comments;
    }
    /**
     * Gets the country property value. The country property
     * @return a {@link ContactsPatchRequestBodyCountry}
     */
    @jakarta.annotation.Nullable
    public ContactsPatchRequestBodyCountry getCountry() {
        return this.country;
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(17);
        deserializerMap.put("address", (n) -> { this.setAddress(n.getObjectValue(ContactsPatchRequestBodyAddress::createFromDiscriminatorValue)); });
        deserializerMap.put("birthday", (n) -> { this.setBirthday(n.getObjectValue(ContactsPatchRequestBodyBirthday::createFromDiscriminatorValue)); });
        deserializerMap.put("birthplace", (n) -> { this.setBirthplace(n.getObjectValue(ContactsPatchRequestBodyBirthplace::createFromDiscriminatorValue)); });
        deserializerMap.put("comments", (n) -> { this.setComments(n.getObjectValue(ContactsPatchRequestBodyComments::createFromDiscriminatorValue)); });
        deserializerMap.put("country", (n) -> { this.setCountry(n.getObjectValue(ContactsPatchRequestBodyCountry::createFromDiscriminatorValue)); });
        deserializerMap.put("email", (n) -> { this.setEmail(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        deserializerMap.put("firstName", (n) -> { this.setFirstName(n.getStringValue()); });
        deserializerMap.put("isEmergencyContact", (n) -> { this.setIsEmergencyContact(n.getBooleanValue()); });
        deserializerMap.put("lastName", (n) -> { this.setLastName(n.getObjectValue(ContactsPatchRequestBodyLastName::createFromDiscriminatorValue)); });
        deserializerMap.put("locale", (n) -> { this.setLocale(n.getObjectValue(ContactsPatchRequestBodyLocale::createFromDiscriminatorValue)); });
        deserializerMap.put("mentionOnInvoice", (n) -> { this.setMentionOnInvoice(n.getBooleanValue()); });
        deserializerMap.put("personalNumber", (n) -> { this.setPersonalNumber(n.getObjectValue(ContactsPatchRequestBodyPersonalNumber::createFromDiscriminatorValue)); });
        deserializerMap.put("phone", (n) -> { this.setPhone(n.getObjectValue(ContactsPatchRequestBodyPhone::createFromDiscriminatorValue)); });
        deserializerMap.put("portalAccess", (n) -> { this.setPortalAccess(n.getBooleanValue()); });
        deserializerMap.put("profession", (n) -> { this.setProfession(n.getObjectValue(ContactsPatchRequestBodyProfession::createFromDiscriminatorValue)); });
        deserializerMap.put("relation", (n) -> { this.setRelation(n.getObjectValue(ContactsPatchRequestBodyRelation::createFromDiscriminatorValue)); });
        deserializerMap.put("relationOther", (n) -> { this.setRelationOther(n.getObjectValue(ContactsPatchRequestBodyRelationOther::createFromDiscriminatorValue)); });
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
     * Gets the isEmergencyContact property value. The isEmergencyContact property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getIsEmergencyContact() {
        return this.isEmergencyContact;
    }
    /**
     * Gets the lastName property value. The lastName property
     * @return a {@link ContactsPatchRequestBodyLastName}
     */
    @jakarta.annotation.Nullable
    public ContactsPatchRequestBodyLastName getLastName() {
        return this.lastName;
    }
    /**
     * Gets the locale property value. The locale property
     * @return a {@link ContactsPatchRequestBodyLocale}
     */
    @jakarta.annotation.Nullable
    public ContactsPatchRequestBodyLocale getLocale() {
        return this.locale;
    }
    /**
     * Gets the mentionOnInvoice property value. The mentionOnInvoice property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getMentionOnInvoice() {
        return this.mentionOnInvoice;
    }
    /**
     * Gets the personalNumber property value. The personalNumber property
     * @return a {@link ContactsPatchRequestBodyPersonalNumber}
     */
    @jakarta.annotation.Nullable
    public ContactsPatchRequestBodyPersonalNumber getPersonalNumber() {
        return this.personalNumber;
    }
    /**
     * Gets the phone property value. The phone property
     * @return a {@link ContactsPatchRequestBodyPhone}
     */
    @jakarta.annotation.Nullable
    public ContactsPatchRequestBodyPhone getPhone() {
        return this.phone;
    }
    /**
     * Gets the portalAccess property value. The portalAccess property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getPortalAccess() {
        return this.portalAccess;
    }
    /**
     * Gets the profession property value. The profession property
     * @return a {@link ContactsPatchRequestBodyProfession}
     */
    @jakarta.annotation.Nullable
    public ContactsPatchRequestBodyProfession getProfession() {
        return this.profession;
    }
    /**
     * Gets the relation property value. The relation property
     * @return a {@link ContactsPatchRequestBodyRelation}
     */
    @jakarta.annotation.Nullable
    public ContactsPatchRequestBodyRelation getRelation() {
        return this.relation;
    }
    /**
     * Gets the relationOther property value. The relationOther property
     * @return a {@link ContactsPatchRequestBodyRelationOther}
     */
    @jakarta.annotation.Nullable
    public ContactsPatchRequestBodyRelationOther getRelationOther() {
        return this.relationOther;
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
        writer.writeObjectValue("comments", this.getComments());
        writer.writeObjectValue("country", this.getCountry());
        writer.writeObjectValue("email", eu.tillor.sdk.internal.Json.toNode(this.getEmail()));
        writer.writeStringValue("firstName", this.getFirstName());
        writer.writeBooleanValue("isEmergencyContact", this.getIsEmergencyContact());
        writer.writeObjectValue("lastName", this.getLastName());
        writer.writeObjectValue("locale", this.getLocale());
        writer.writeBooleanValue("mentionOnInvoice", this.getMentionOnInvoice());
        writer.writeObjectValue("personalNumber", this.getPersonalNumber());
        writer.writeObjectValue("phone", this.getPhone());
        writer.writeBooleanValue("portalAccess", this.getPortalAccess());
        writer.writeObjectValue("profession", this.getProfession());
        writer.writeObjectValue("relation", this.getRelation());
        writer.writeObjectValue("relationOther", this.getRelationOther());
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
    public void setAddress(@jakarta.annotation.Nullable final ContactsPatchRequestBodyAddress value) {
        this.address = value;
    }
    /**
     * Sets the birthday property value. The birthday property
     * @param value Value to set for the birthday property.
     */
    public void setBirthday(@jakarta.annotation.Nullable final ContactsPatchRequestBodyBirthday value) {
        this.birthday = value;
    }
    /**
     * Sets the birthplace property value. The birthplace property
     * @param value Value to set for the birthplace property.
     */
    public void setBirthplace(@jakarta.annotation.Nullable final ContactsPatchRequestBodyBirthplace value) {
        this.birthplace = value;
    }
    /**
     * Sets the comments property value. The comments property
     * @param value Value to set for the comments property.
     */
    public void setComments(@jakarta.annotation.Nullable final ContactsPatchRequestBodyComments value) {
        this.comments = value;
    }
    /**
     * Sets the country property value. The country property
     * @param value Value to set for the country property.
     */
    public void setCountry(@jakarta.annotation.Nullable final ContactsPatchRequestBodyCountry value) {
        this.country = value;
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
     * Sets the isEmergencyContact property value. The isEmergencyContact property
     * @param value Value to set for the isEmergencyContact property.
     */
    public void setIsEmergencyContact(@jakarta.annotation.Nullable final Boolean value) {
        this.isEmergencyContact = value;
    }
    /**
     * Sets the lastName property value. The lastName property
     * @param value Value to set for the lastName property.
     */
    public void setLastName(@jakarta.annotation.Nullable final ContactsPatchRequestBodyLastName value) {
        this.lastName = value;
    }
    /**
     * Sets the locale property value. The locale property
     * @param value Value to set for the locale property.
     */
    public void setLocale(@jakarta.annotation.Nullable final ContactsPatchRequestBodyLocale value) {
        this.locale = value;
    }
    /**
     * Sets the mentionOnInvoice property value. The mentionOnInvoice property
     * @param value Value to set for the mentionOnInvoice property.
     */
    public void setMentionOnInvoice(@jakarta.annotation.Nullable final Boolean value) {
        this.mentionOnInvoice = value;
    }
    /**
     * Sets the personalNumber property value. The personalNumber property
     * @param value Value to set for the personalNumber property.
     */
    public void setPersonalNumber(@jakarta.annotation.Nullable final ContactsPatchRequestBodyPersonalNumber value) {
        this.personalNumber = value;
    }
    /**
     * Sets the phone property value. The phone property
     * @param value Value to set for the phone property.
     */
    public void setPhone(@jakarta.annotation.Nullable final ContactsPatchRequestBodyPhone value) {
        this.phone = value;
    }
    /**
     * Sets the portalAccess property value. The portalAccess property
     * @param value Value to set for the portalAccess property.
     */
    public void setPortalAccess(@jakarta.annotation.Nullable final Boolean value) {
        this.portalAccess = value;
    }
    /**
     * Sets the profession property value. The profession property
     * @param value Value to set for the profession property.
     */
    public void setProfession(@jakarta.annotation.Nullable final ContactsPatchRequestBodyProfession value) {
        this.profession = value;
    }
    /**
     * Sets the relation property value. The relation property
     * @param value Value to set for the relation property.
     */
    public void setRelation(@jakarta.annotation.Nullable final ContactsPatchRequestBodyRelation value) {
        this.relation = value;
    }
    /**
     * Sets the relationOther property value. The relationOther property
     * @param value Value to set for the relationOther property.
     */
    public void setRelationOther(@jakarta.annotation.Nullable final ContactsPatchRequestBodyRelationOther value) {
        this.relationOther = value;
    }
    /**
     * Composed type wrapper for classes {@link ContactsPatchRequestBodyAddressMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class ContactsPatchRequestBodyAddress implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link ContactsPatchRequestBodyAddressMember1}
         */
        private ContactsPatchRequestBodyAddressMember1 contactsPatchRequestBodyAddressMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link ContactsPatchRequestBodyAddress}
         */
        @jakarta.annotation.Nonnull
        public static ContactsPatchRequestBodyAddress createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final ContactsPatchRequestBodyAddress result = new ContactsPatchRequestBodyAddress();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setContactsPatchRequestBodyAddressMember1(new ContactsPatchRequestBodyAddressMember1());
            }
            return result;
        }
        /**
         * Gets the ContactsPatchRequestBody_addressMember1 property value. Composed type representation for type {@link ContactsPatchRequestBodyAddressMember1}
         * @return a {@link ContactsPatchRequestBodyAddressMember1}
         */
        @jakarta.annotation.Nullable
        public ContactsPatchRequestBodyAddressMember1 getContactsPatchRequestBodyAddressMember1() {
            return this.contactsPatchRequestBodyAddressMember1;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getContactsPatchRequestBodyAddressMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getContactsPatchRequestBodyAddressMember1());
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
                writer.writeObjectValue(null, this.getContactsPatchRequestBodyAddressMember1());
            }
        }
        /**
         * Sets the ContactsPatchRequestBody_addressMember1 property value. Composed type representation for type {@link ContactsPatchRequestBodyAddressMember1}
         * @param value Value to set for the ContactsPatchRequestBody_addressMember1 property.
         */
        public void setContactsPatchRequestBodyAddressMember1(@jakarta.annotation.Nullable final ContactsPatchRequestBodyAddressMember1 value) {
            this.contactsPatchRequestBodyAddressMember1 = value;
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
     * Composed type wrapper for classes {@link ContactsPatchRequestBodyBirthdayMember1}, {@link OffsetDateTime}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class ContactsPatchRequestBodyBirthday implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link ContactsPatchRequestBodyBirthdayMember1}
         */
        private ContactsPatchRequestBodyBirthdayMember1 contactsPatchRequestBodyBirthdayMember1;
        /**
         * Composed type representation for type {@link OffsetDateTime}
         */
        private OffsetDateTime dateTimeOffset;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link ContactsPatchRequestBodyBirthday}
         */
        @jakarta.annotation.Nonnull
        public static ContactsPatchRequestBodyBirthday createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final ContactsPatchRequestBodyBirthday result = new ContactsPatchRequestBodyBirthday();
            if (parseNode.getOffsetDateTimeValue() != null) {
                result.setDateTimeOffset(parseNode.getOffsetDateTimeValue());
            } else {
                result.setContactsPatchRequestBodyBirthdayMember1(new ContactsPatchRequestBodyBirthdayMember1());
            }
            return result;
        }
        /**
         * Gets the ContactsPatchRequestBody_birthdayMember1 property value. Composed type representation for type {@link ContactsPatchRequestBodyBirthdayMember1}
         * @return a {@link ContactsPatchRequestBodyBirthdayMember1}
         */
        @jakarta.annotation.Nullable
        public ContactsPatchRequestBodyBirthdayMember1 getContactsPatchRequestBodyBirthdayMember1() {
            return this.contactsPatchRequestBodyBirthdayMember1;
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
            if (this.getContactsPatchRequestBodyBirthdayMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getContactsPatchRequestBodyBirthdayMember1());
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
                writer.writeObjectValue(null, this.getContactsPatchRequestBodyBirthdayMember1());
            }
        }
        /**
         * Sets the ContactsPatchRequestBody_birthdayMember1 property value. Composed type representation for type {@link ContactsPatchRequestBodyBirthdayMember1}
         * @param value Value to set for the ContactsPatchRequestBody_birthdayMember1 property.
         */
        public void setContactsPatchRequestBodyBirthdayMember1(@jakarta.annotation.Nullable final ContactsPatchRequestBodyBirthdayMember1 value) {
            this.contactsPatchRequestBodyBirthdayMember1 = value;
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
     * Composed type wrapper for classes {@link ContactsPatchRequestBodyBirthplaceMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class ContactsPatchRequestBodyBirthplace implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link ContactsPatchRequestBodyBirthplaceMember1}
         */
        private ContactsPatchRequestBodyBirthplaceMember1 contactsPatchRequestBodyBirthplaceMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link ContactsPatchRequestBodyBirthplace}
         */
        @jakarta.annotation.Nonnull
        public static ContactsPatchRequestBodyBirthplace createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final ContactsPatchRequestBodyBirthplace result = new ContactsPatchRequestBodyBirthplace();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setContactsPatchRequestBodyBirthplaceMember1(new ContactsPatchRequestBodyBirthplaceMember1());
            }
            return result;
        }
        /**
         * Gets the ContactsPatchRequestBody_birthplaceMember1 property value. Composed type representation for type {@link ContactsPatchRequestBodyBirthplaceMember1}
         * @return a {@link ContactsPatchRequestBodyBirthplaceMember1}
         */
        @jakarta.annotation.Nullable
        public ContactsPatchRequestBodyBirthplaceMember1 getContactsPatchRequestBodyBirthplaceMember1() {
            return this.contactsPatchRequestBodyBirthplaceMember1;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getContactsPatchRequestBodyBirthplaceMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getContactsPatchRequestBodyBirthplaceMember1());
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
                writer.writeObjectValue(null, this.getContactsPatchRequestBodyBirthplaceMember1());
            }
        }
        /**
         * Sets the ContactsPatchRequestBody_birthplaceMember1 property value. Composed type representation for type {@link ContactsPatchRequestBodyBirthplaceMember1}
         * @param value Value to set for the ContactsPatchRequestBody_birthplaceMember1 property.
         */
        public void setContactsPatchRequestBodyBirthplaceMember1(@jakarta.annotation.Nullable final ContactsPatchRequestBodyBirthplaceMember1 value) {
            this.contactsPatchRequestBodyBirthplaceMember1 = value;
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
     * Composed type wrapper for classes {@link ContactsPatchRequestBodyCommentsMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class ContactsPatchRequestBodyComments implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link ContactsPatchRequestBodyCommentsMember1}
         */
        private ContactsPatchRequestBodyCommentsMember1 contactsPatchRequestBodyCommentsMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link ContactsPatchRequestBodyComments}
         */
        @jakarta.annotation.Nonnull
        public static ContactsPatchRequestBodyComments createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final ContactsPatchRequestBodyComments result = new ContactsPatchRequestBodyComments();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setContactsPatchRequestBodyCommentsMember1(new ContactsPatchRequestBodyCommentsMember1());
            }
            return result;
        }
        /**
         * Gets the ContactsPatchRequestBody_commentsMember1 property value. Composed type representation for type {@link ContactsPatchRequestBodyCommentsMember1}
         * @return a {@link ContactsPatchRequestBodyCommentsMember1}
         */
        @jakarta.annotation.Nullable
        public ContactsPatchRequestBodyCommentsMember1 getContactsPatchRequestBodyCommentsMember1() {
            return this.contactsPatchRequestBodyCommentsMember1;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getContactsPatchRequestBodyCommentsMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getContactsPatchRequestBodyCommentsMember1());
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
                writer.writeObjectValue(null, this.getContactsPatchRequestBodyCommentsMember1());
            }
        }
        /**
         * Sets the ContactsPatchRequestBody_commentsMember1 property value. Composed type representation for type {@link ContactsPatchRequestBodyCommentsMember1}
         * @param value Value to set for the ContactsPatchRequestBody_commentsMember1 property.
         */
        public void setContactsPatchRequestBodyCommentsMember1(@jakarta.annotation.Nullable final ContactsPatchRequestBodyCommentsMember1 value) {
            this.contactsPatchRequestBodyCommentsMember1 = value;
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
     * Composed type wrapper for classes {@link ContactsPatchRequestBodyCountryMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class ContactsPatchRequestBodyCountry implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link ContactsPatchRequestBodyCountryMember1}
         */
        private ContactsPatchRequestBodyCountryMember1 contactsPatchRequestBodyCountryMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link ContactsPatchRequestBodyCountry}
         */
        @jakarta.annotation.Nonnull
        public static ContactsPatchRequestBodyCountry createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final ContactsPatchRequestBodyCountry result = new ContactsPatchRequestBodyCountry();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setContactsPatchRequestBodyCountryMember1(new ContactsPatchRequestBodyCountryMember1());
            }
            return result;
        }
        /**
         * Gets the ContactsPatchRequestBody_countryMember1 property value. Composed type representation for type {@link ContactsPatchRequestBodyCountryMember1}
         * @return a {@link ContactsPatchRequestBodyCountryMember1}
         */
        @jakarta.annotation.Nullable
        public ContactsPatchRequestBodyCountryMember1 getContactsPatchRequestBodyCountryMember1() {
            return this.contactsPatchRequestBodyCountryMember1;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getContactsPatchRequestBodyCountryMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getContactsPatchRequestBodyCountryMember1());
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
                writer.writeObjectValue(null, this.getContactsPatchRequestBodyCountryMember1());
            }
        }
        /**
         * Sets the ContactsPatchRequestBody_countryMember1 property value. Composed type representation for type {@link ContactsPatchRequestBodyCountryMember1}
         * @param value Value to set for the ContactsPatchRequestBody_countryMember1 property.
         */
        public void setContactsPatchRequestBodyCountryMember1(@jakarta.annotation.Nullable final ContactsPatchRequestBodyCountryMember1 value) {
            this.contactsPatchRequestBodyCountryMember1 = value;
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
     * Composed type wrapper for classes {@link ContactsPatchRequestBodyLastNameMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class ContactsPatchRequestBodyLastName implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link ContactsPatchRequestBodyLastNameMember1}
         */
        private ContactsPatchRequestBodyLastNameMember1 contactsPatchRequestBodyLastNameMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link ContactsPatchRequestBodyLastName}
         */
        @jakarta.annotation.Nonnull
        public static ContactsPatchRequestBodyLastName createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final ContactsPatchRequestBodyLastName result = new ContactsPatchRequestBodyLastName();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setContactsPatchRequestBodyLastNameMember1(new ContactsPatchRequestBodyLastNameMember1());
            }
            return result;
        }
        /**
         * Gets the ContactsPatchRequestBody_lastNameMember1 property value. Composed type representation for type {@link ContactsPatchRequestBodyLastNameMember1}
         * @return a {@link ContactsPatchRequestBodyLastNameMember1}
         */
        @jakarta.annotation.Nullable
        public ContactsPatchRequestBodyLastNameMember1 getContactsPatchRequestBodyLastNameMember1() {
            return this.contactsPatchRequestBodyLastNameMember1;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getContactsPatchRequestBodyLastNameMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getContactsPatchRequestBodyLastNameMember1());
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
                writer.writeObjectValue(null, this.getContactsPatchRequestBodyLastNameMember1());
            }
        }
        /**
         * Sets the ContactsPatchRequestBody_lastNameMember1 property value. Composed type representation for type {@link ContactsPatchRequestBodyLastNameMember1}
         * @param value Value to set for the ContactsPatchRequestBody_lastNameMember1 property.
         */
        public void setContactsPatchRequestBodyLastNameMember1(@jakarta.annotation.Nullable final ContactsPatchRequestBodyLastNameMember1 value) {
            this.contactsPatchRequestBodyLastNameMember1 = value;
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
     * Composed type wrapper for classes {@link ContactsPatchRequestBodyLocaleMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class ContactsPatchRequestBodyLocale implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link ContactsPatchRequestBodyLocaleMember1}
         */
        private ContactsPatchRequestBodyLocaleMember1 contactsPatchRequestBodyLocaleMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link ContactsPatchRequestBodyLocale}
         */
        @jakarta.annotation.Nonnull
        public static ContactsPatchRequestBodyLocale createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final ContactsPatchRequestBodyLocale result = new ContactsPatchRequestBodyLocale();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setContactsPatchRequestBodyLocaleMember1(new ContactsPatchRequestBodyLocaleMember1());
            }
            return result;
        }
        /**
         * Gets the ContactsPatchRequestBody_localeMember1 property value. Composed type representation for type {@link ContactsPatchRequestBodyLocaleMember1}
         * @return a {@link ContactsPatchRequestBodyLocaleMember1}
         */
        @jakarta.annotation.Nullable
        public ContactsPatchRequestBodyLocaleMember1 getContactsPatchRequestBodyLocaleMember1() {
            return this.contactsPatchRequestBodyLocaleMember1;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getContactsPatchRequestBodyLocaleMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getContactsPatchRequestBodyLocaleMember1());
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
                writer.writeObjectValue(null, this.getContactsPatchRequestBodyLocaleMember1());
            }
        }
        /**
         * Sets the ContactsPatchRequestBody_localeMember1 property value. Composed type representation for type {@link ContactsPatchRequestBodyLocaleMember1}
         * @param value Value to set for the ContactsPatchRequestBody_localeMember1 property.
         */
        public void setContactsPatchRequestBodyLocaleMember1(@jakarta.annotation.Nullable final ContactsPatchRequestBodyLocaleMember1 value) {
            this.contactsPatchRequestBodyLocaleMember1 = value;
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
     * Composed type wrapper for classes {@link ContactsPatchRequestBodyPersonalNumberMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class ContactsPatchRequestBodyPersonalNumber implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link ContactsPatchRequestBodyPersonalNumberMember1}
         */
        private ContactsPatchRequestBodyPersonalNumberMember1 contactsPatchRequestBodyPersonalNumberMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link ContactsPatchRequestBodyPersonalNumber}
         */
        @jakarta.annotation.Nonnull
        public static ContactsPatchRequestBodyPersonalNumber createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final ContactsPatchRequestBodyPersonalNumber result = new ContactsPatchRequestBodyPersonalNumber();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setContactsPatchRequestBodyPersonalNumberMember1(new ContactsPatchRequestBodyPersonalNumberMember1());
            }
            return result;
        }
        /**
         * Gets the ContactsPatchRequestBody_personalNumberMember1 property value. Composed type representation for type {@link ContactsPatchRequestBodyPersonalNumberMember1}
         * @return a {@link ContactsPatchRequestBodyPersonalNumberMember1}
         */
        @jakarta.annotation.Nullable
        public ContactsPatchRequestBodyPersonalNumberMember1 getContactsPatchRequestBodyPersonalNumberMember1() {
            return this.contactsPatchRequestBodyPersonalNumberMember1;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getContactsPatchRequestBodyPersonalNumberMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getContactsPatchRequestBodyPersonalNumberMember1());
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
                writer.writeObjectValue(null, this.getContactsPatchRequestBodyPersonalNumberMember1());
            }
        }
        /**
         * Sets the ContactsPatchRequestBody_personalNumberMember1 property value. Composed type representation for type {@link ContactsPatchRequestBodyPersonalNumberMember1}
         * @param value Value to set for the ContactsPatchRequestBody_personalNumberMember1 property.
         */
        public void setContactsPatchRequestBodyPersonalNumberMember1(@jakarta.annotation.Nullable final ContactsPatchRequestBodyPersonalNumberMember1 value) {
            this.contactsPatchRequestBodyPersonalNumberMember1 = value;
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
     * Composed type wrapper for classes {@link ContactsPatchRequestBodyPhoneMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class ContactsPatchRequestBodyPhone implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link ContactsPatchRequestBodyPhoneMember1}
         */
        private ContactsPatchRequestBodyPhoneMember1 contactsPatchRequestBodyPhoneMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link ContactsPatchRequestBodyPhone}
         */
        @jakarta.annotation.Nonnull
        public static ContactsPatchRequestBodyPhone createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final ContactsPatchRequestBodyPhone result = new ContactsPatchRequestBodyPhone();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setContactsPatchRequestBodyPhoneMember1(new ContactsPatchRequestBodyPhoneMember1());
            }
            return result;
        }
        /**
         * Gets the ContactsPatchRequestBody_phoneMember1 property value. Composed type representation for type {@link ContactsPatchRequestBodyPhoneMember1}
         * @return a {@link ContactsPatchRequestBodyPhoneMember1}
         */
        @jakarta.annotation.Nullable
        public ContactsPatchRequestBodyPhoneMember1 getContactsPatchRequestBodyPhoneMember1() {
            return this.contactsPatchRequestBodyPhoneMember1;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getContactsPatchRequestBodyPhoneMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getContactsPatchRequestBodyPhoneMember1());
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
                writer.writeObjectValue(null, this.getContactsPatchRequestBodyPhoneMember1());
            }
        }
        /**
         * Sets the ContactsPatchRequestBody_phoneMember1 property value. Composed type representation for type {@link ContactsPatchRequestBodyPhoneMember1}
         * @param value Value to set for the ContactsPatchRequestBody_phoneMember1 property.
         */
        public void setContactsPatchRequestBodyPhoneMember1(@jakarta.annotation.Nullable final ContactsPatchRequestBodyPhoneMember1 value) {
            this.contactsPatchRequestBodyPhoneMember1 = value;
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
     * Composed type wrapper for classes {@link ContactsPatchRequestBodyProfessionMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class ContactsPatchRequestBodyProfession implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link ContactsPatchRequestBodyProfessionMember1}
         */
        private ContactsPatchRequestBodyProfessionMember1 contactsPatchRequestBodyProfessionMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link ContactsPatchRequestBodyProfession}
         */
        @jakarta.annotation.Nonnull
        public static ContactsPatchRequestBodyProfession createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final ContactsPatchRequestBodyProfession result = new ContactsPatchRequestBodyProfession();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setContactsPatchRequestBodyProfessionMember1(new ContactsPatchRequestBodyProfessionMember1());
            }
            return result;
        }
        /**
         * Gets the ContactsPatchRequestBody_professionMember1 property value. Composed type representation for type {@link ContactsPatchRequestBodyProfessionMember1}
         * @return a {@link ContactsPatchRequestBodyProfessionMember1}
         */
        @jakarta.annotation.Nullable
        public ContactsPatchRequestBodyProfessionMember1 getContactsPatchRequestBodyProfessionMember1() {
            return this.contactsPatchRequestBodyProfessionMember1;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getContactsPatchRequestBodyProfessionMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getContactsPatchRequestBodyProfessionMember1());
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
                writer.writeObjectValue(null, this.getContactsPatchRequestBodyProfessionMember1());
            }
        }
        /**
         * Sets the ContactsPatchRequestBody_professionMember1 property value. Composed type representation for type {@link ContactsPatchRequestBodyProfessionMember1}
         * @param value Value to set for the ContactsPatchRequestBody_professionMember1 property.
         */
        public void setContactsPatchRequestBodyProfessionMember1(@jakarta.annotation.Nullable final ContactsPatchRequestBodyProfessionMember1 value) {
            this.contactsPatchRequestBodyProfessionMember1 = value;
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
     * Composed type wrapper for classes {@link ContactsPatchRequestBodyRelationMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class ContactsPatchRequestBodyRelation implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link ContactsPatchRequestBodyRelationMember1}
         */
        private ContactsPatchRequestBodyRelationMember1 contactsPatchRequestBodyRelationMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link ContactsPatchRequestBodyRelation}
         */
        @jakarta.annotation.Nonnull
        public static ContactsPatchRequestBodyRelation createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final ContactsPatchRequestBodyRelation result = new ContactsPatchRequestBodyRelation();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setContactsPatchRequestBodyRelationMember1(new ContactsPatchRequestBodyRelationMember1());
            }
            return result;
        }
        /**
         * Gets the ContactsPatchRequestBody_relationMember1 property value. Composed type representation for type {@link ContactsPatchRequestBodyRelationMember1}
         * @return a {@link ContactsPatchRequestBodyRelationMember1}
         */
        @jakarta.annotation.Nullable
        public ContactsPatchRequestBodyRelationMember1 getContactsPatchRequestBodyRelationMember1() {
            return this.contactsPatchRequestBodyRelationMember1;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getContactsPatchRequestBodyRelationMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getContactsPatchRequestBodyRelationMember1());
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
                writer.writeObjectValue(null, this.getContactsPatchRequestBodyRelationMember1());
            }
        }
        /**
         * Sets the ContactsPatchRequestBody_relationMember1 property value. Composed type representation for type {@link ContactsPatchRequestBodyRelationMember1}
         * @param value Value to set for the ContactsPatchRequestBody_relationMember1 property.
         */
        public void setContactsPatchRequestBodyRelationMember1(@jakarta.annotation.Nullable final ContactsPatchRequestBodyRelationMember1 value) {
            this.contactsPatchRequestBodyRelationMember1 = value;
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
     * Composed type wrapper for classes {@link ContactsPatchRequestBodyRelationOtherMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class ContactsPatchRequestBodyRelationOther implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link ContactsPatchRequestBodyRelationOtherMember1}
         */
        private ContactsPatchRequestBodyRelationOtherMember1 contactsPatchRequestBodyRelationOtherMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link ContactsPatchRequestBodyRelationOther}
         */
        @jakarta.annotation.Nonnull
        public static ContactsPatchRequestBodyRelationOther createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final ContactsPatchRequestBodyRelationOther result = new ContactsPatchRequestBodyRelationOther();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setContactsPatchRequestBodyRelationOtherMember1(new ContactsPatchRequestBodyRelationOtherMember1());
            }
            return result;
        }
        /**
         * Gets the ContactsPatchRequestBody_relationOtherMember1 property value. Composed type representation for type {@link ContactsPatchRequestBodyRelationOtherMember1}
         * @return a {@link ContactsPatchRequestBodyRelationOtherMember1}
         */
        @jakarta.annotation.Nullable
        public ContactsPatchRequestBodyRelationOtherMember1 getContactsPatchRequestBodyRelationOtherMember1() {
            return this.contactsPatchRequestBodyRelationOtherMember1;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getContactsPatchRequestBodyRelationOtherMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getContactsPatchRequestBodyRelationOtherMember1());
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
                writer.writeObjectValue(null, this.getContactsPatchRequestBodyRelationOtherMember1());
            }
        }
        /**
         * Sets the ContactsPatchRequestBody_relationOtherMember1 property value. Composed type representation for type {@link ContactsPatchRequestBodyRelationOtherMember1}
         * @param value Value to set for the ContactsPatchRequestBody_relationOtherMember1 property.
         */
        public void setContactsPatchRequestBodyRelationOtherMember1(@jakarta.annotation.Nullable final ContactsPatchRequestBodyRelationOtherMember1 value) {
            this.contactsPatchRequestBodyRelationOtherMember1 = value;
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
