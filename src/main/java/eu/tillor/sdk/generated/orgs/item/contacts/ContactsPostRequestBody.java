package eu.tillor.sdk.generated.orgs.item.contacts;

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
public class ContactsPostRequestBody implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The address property
     */
    private ContactsPostRequestBodyAddress address;
    /**
     * The birthday property
     */
    private OffsetDateTime birthday;
    /**
     * The birthplace property
     */
    private ContactsPostRequestBodyBirthplace birthplace;
    /**
     * The comments property
     */
    private ContactsPostRequestBodyComments comments;
    /**
     * The country property
     */
    private ContactsPostRequestBodyCountry country;
    /**
     * The customerId property
     */
    private String customerId;
    /**
     * The email property
     */
    private Object email;
    /**
     * The firstName property
     */
    private String firstName;
    /**
     * The identityDocumentScanId property
     */
    private String identityDocumentScanId;
    /**
     * The isEmergencyContact property
     */
    private Boolean isEmergencyContact;
    /**
     * The lastName property
     */
    private ContactsPostRequestBodyLastName lastName;
    /**
     * The locale property
     */
    private ContactsPostRequestBodyLocale locale;
    /**
     * The mentionOnInvoice property
     */
    private Boolean mentionOnInvoice;
    /**
     * The personalNumber property
     */
    private ContactsPostRequestBodyPersonalNumber personalNumber;
    /**
     * The phone property
     */
    private ContactsPostRequestBodyPhone phone;
    /**
     * The portalAccess property
     */
    private Boolean portalAccess;
    /**
     * The profession property
     */
    private ContactsPostRequestBodyProfession profession;
    /**
     * The relation property
     */
    private ContactsPostRequestBodyRelation relation;
    /**
     * The relationOther property
     */
    private ContactsPostRequestBodyRelationOther relationOther;
    /**
     * Instantiates a new {@link ContactsPostRequestBody} and sets the default values.
     */
    public ContactsPostRequestBody() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link ContactsPostRequestBody}
     */
    @jakarta.annotation.Nonnull
    public static ContactsPostRequestBody createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new ContactsPostRequestBody();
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
     * @return a {@link ContactsPostRequestBodyAddress}
     */
    @jakarta.annotation.Nullable
    public ContactsPostRequestBodyAddress getAddress() {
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
     * @return a {@link ContactsPostRequestBodyBirthplace}
     */
    @jakarta.annotation.Nullable
    public ContactsPostRequestBodyBirthplace getBirthplace() {
        return this.birthplace;
    }
    /**
     * Gets the comments property value. The comments property
     * @return a {@link ContactsPostRequestBodyComments}
     */
    @jakarta.annotation.Nullable
    public ContactsPostRequestBodyComments getComments() {
        return this.comments;
    }
    /**
     * Gets the country property value. The country property
     * @return a {@link ContactsPostRequestBodyCountry}
     */
    @jakarta.annotation.Nullable
    public ContactsPostRequestBodyCountry getCountry() {
        return this.country;
    }
    /**
     * Gets the customerId property value. The customerId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCustomerId() {
        return this.customerId;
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(19);
        deserializerMap.put("address", (n) -> { this.setAddress(n.getObjectValue(ContactsPostRequestBodyAddress::createFromDiscriminatorValue)); });
        deserializerMap.put("birthday", (n) -> { this.setBirthday(n.getOffsetDateTimeValue()); });
        deserializerMap.put("birthplace", (n) -> { this.setBirthplace(n.getObjectValue(ContactsPostRequestBodyBirthplace::createFromDiscriminatorValue)); });
        deserializerMap.put("comments", (n) -> { this.setComments(n.getObjectValue(ContactsPostRequestBodyComments::createFromDiscriminatorValue)); });
        deserializerMap.put("country", (n) -> { this.setCountry(n.getObjectValue(ContactsPostRequestBodyCountry::createFromDiscriminatorValue)); });
        deserializerMap.put("customerId", (n) -> { this.setCustomerId(n.getStringValue()); });
        deserializerMap.put("email", (n) -> { this.setEmail(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        deserializerMap.put("firstName", (n) -> { this.setFirstName(n.getStringValue()); });
        deserializerMap.put("identityDocumentScanId", (n) -> { this.setIdentityDocumentScanId(n.getStringValue()); });
        deserializerMap.put("isEmergencyContact", (n) -> { this.setIsEmergencyContact(n.getBooleanValue()); });
        deserializerMap.put("lastName", (n) -> { this.setLastName(n.getObjectValue(ContactsPostRequestBodyLastName::createFromDiscriminatorValue)); });
        deserializerMap.put("locale", (n) -> { this.setLocale(n.getObjectValue(ContactsPostRequestBodyLocale::createFromDiscriminatorValue)); });
        deserializerMap.put("mentionOnInvoice", (n) -> { this.setMentionOnInvoice(n.getBooleanValue()); });
        deserializerMap.put("personalNumber", (n) -> { this.setPersonalNumber(n.getObjectValue(ContactsPostRequestBodyPersonalNumber::createFromDiscriminatorValue)); });
        deserializerMap.put("phone", (n) -> { this.setPhone(n.getObjectValue(ContactsPostRequestBodyPhone::createFromDiscriminatorValue)); });
        deserializerMap.put("portalAccess", (n) -> { this.setPortalAccess(n.getBooleanValue()); });
        deserializerMap.put("profession", (n) -> { this.setProfession(n.getObjectValue(ContactsPostRequestBodyProfession::createFromDiscriminatorValue)); });
        deserializerMap.put("relation", (n) -> { this.setRelation(n.getEnumValue(ContactsPostRequestBodyRelation::forValue)); });
        deserializerMap.put("relationOther", (n) -> { this.setRelationOther(n.getObjectValue(ContactsPostRequestBodyRelationOther::createFromDiscriminatorValue)); });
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
     * Gets the isEmergencyContact property value. The isEmergencyContact property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getIsEmergencyContact() {
        return this.isEmergencyContact;
    }
    /**
     * Gets the lastName property value. The lastName property
     * @return a {@link ContactsPostRequestBodyLastName}
     */
    @jakarta.annotation.Nullable
    public ContactsPostRequestBodyLastName getLastName() {
        return this.lastName;
    }
    /**
     * Gets the locale property value. The locale property
     * @return a {@link ContactsPostRequestBodyLocale}
     */
    @jakarta.annotation.Nullable
    public ContactsPostRequestBodyLocale getLocale() {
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
     * @return a {@link ContactsPostRequestBodyPersonalNumber}
     */
    @jakarta.annotation.Nullable
    public ContactsPostRequestBodyPersonalNumber getPersonalNumber() {
        return this.personalNumber;
    }
    /**
     * Gets the phone property value. The phone property
     * @return a {@link ContactsPostRequestBodyPhone}
     */
    @jakarta.annotation.Nullable
    public ContactsPostRequestBodyPhone getPhone() {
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
     * @return a {@link ContactsPostRequestBodyProfession}
     */
    @jakarta.annotation.Nullable
    public ContactsPostRequestBodyProfession getProfession() {
        return this.profession;
    }
    /**
     * Gets the relation property value. The relation property
     * @return a {@link ContactsPostRequestBodyRelation}
     */
    @jakarta.annotation.Nullable
    public ContactsPostRequestBodyRelation getRelation() {
        return this.relation;
    }
    /**
     * Gets the relationOther property value. The relationOther property
     * @return a {@link ContactsPostRequestBodyRelationOther}
     */
    @jakarta.annotation.Nullable
    public ContactsPostRequestBodyRelationOther getRelationOther() {
        return this.relationOther;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("address", this.getAddress());
        writer.writeOffsetDateTimeValue("birthday", this.getBirthday());
        writer.writeObjectValue("birthplace", this.getBirthplace());
        writer.writeObjectValue("comments", this.getComments());
        writer.writeObjectValue("country", this.getCountry());
        writer.writeStringValue("customerId", this.getCustomerId());
        writer.writeObjectValue("email", eu.tillor.sdk.internal.Json.toNode(this.getEmail()));
        writer.writeStringValue("firstName", this.getFirstName());
        writer.writeStringValue("identityDocumentScanId", this.getIdentityDocumentScanId());
        writer.writeBooleanValue("isEmergencyContact", this.getIsEmergencyContact());
        writer.writeObjectValue("lastName", this.getLastName());
        writer.writeObjectValue("locale", this.getLocale());
        writer.writeBooleanValue("mentionOnInvoice", this.getMentionOnInvoice());
        writer.writeObjectValue("personalNumber", this.getPersonalNumber());
        writer.writeObjectValue("phone", this.getPhone());
        writer.writeBooleanValue("portalAccess", this.getPortalAccess());
        writer.writeObjectValue("profession", this.getProfession());
        writer.writeEnumValue("relation", this.getRelation());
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
    public void setAddress(@jakarta.annotation.Nullable final ContactsPostRequestBodyAddress value) {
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
    public void setBirthplace(@jakarta.annotation.Nullable final ContactsPostRequestBodyBirthplace value) {
        this.birthplace = value;
    }
    /**
     * Sets the comments property value. The comments property
     * @param value Value to set for the comments property.
     */
    public void setComments(@jakarta.annotation.Nullable final ContactsPostRequestBodyComments value) {
        this.comments = value;
    }
    /**
     * Sets the country property value. The country property
     * @param value Value to set for the country property.
     */
    public void setCountry(@jakarta.annotation.Nullable final ContactsPostRequestBodyCountry value) {
        this.country = value;
    }
    /**
     * Sets the customerId property value. The customerId property
     * @param value Value to set for the customerId property.
     */
    public void setCustomerId(@jakarta.annotation.Nullable final String value) {
        this.customerId = value;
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
     * Sets the identityDocumentScanId property value. The identityDocumentScanId property
     * @param value Value to set for the identityDocumentScanId property.
     */
    public void setIdentityDocumentScanId(@jakarta.annotation.Nullable final String value) {
        this.identityDocumentScanId = value;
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
    public void setLastName(@jakarta.annotation.Nullable final ContactsPostRequestBodyLastName value) {
        this.lastName = value;
    }
    /**
     * Sets the locale property value. The locale property
     * @param value Value to set for the locale property.
     */
    public void setLocale(@jakarta.annotation.Nullable final ContactsPostRequestBodyLocale value) {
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
    public void setPersonalNumber(@jakarta.annotation.Nullable final ContactsPostRequestBodyPersonalNumber value) {
        this.personalNumber = value;
    }
    /**
     * Sets the phone property value. The phone property
     * @param value Value to set for the phone property.
     */
    public void setPhone(@jakarta.annotation.Nullable final ContactsPostRequestBodyPhone value) {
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
    public void setProfession(@jakarta.annotation.Nullable final ContactsPostRequestBodyProfession value) {
        this.profession = value;
    }
    /**
     * Sets the relation property value. The relation property
     * @param value Value to set for the relation property.
     */
    public void setRelation(@jakarta.annotation.Nullable final ContactsPostRequestBodyRelation value) {
        this.relation = value;
    }
    /**
     * Sets the relationOther property value. The relationOther property
     * @param value Value to set for the relationOther property.
     */
    public void setRelationOther(@jakarta.annotation.Nullable final ContactsPostRequestBodyRelationOther value) {
        this.relationOther = value;
    }
    /**
     * Composed type wrapper for classes {@link ContactsPostRequestBodyAddressMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class ContactsPostRequestBodyAddress implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link ContactsPostRequestBodyAddressMember1}
         */
        private ContactsPostRequestBodyAddressMember1 contactsPostRequestBodyAddressMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link ContactsPostRequestBodyAddress}
         */
        @jakarta.annotation.Nonnull
        public static ContactsPostRequestBodyAddress createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final ContactsPostRequestBodyAddress result = new ContactsPostRequestBodyAddress();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setContactsPostRequestBodyAddressMember1(new ContactsPostRequestBodyAddressMember1());
            }
            return result;
        }
        /**
         * Gets the contactsPostRequestBody_addressMember1 property value. Composed type representation for type {@link ContactsPostRequestBodyAddressMember1}
         * @return a {@link ContactsPostRequestBodyAddressMember1}
         */
        @jakarta.annotation.Nullable
        public ContactsPostRequestBodyAddressMember1 getContactsPostRequestBodyAddressMember1() {
            return this.contactsPostRequestBodyAddressMember1;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getContactsPostRequestBodyAddressMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getContactsPostRequestBodyAddressMember1());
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
                writer.writeObjectValue(null, this.getContactsPostRequestBodyAddressMember1());
            }
        }
        /**
         * Sets the contactsPostRequestBody_addressMember1 property value. Composed type representation for type {@link ContactsPostRequestBodyAddressMember1}
         * @param value Value to set for the contactsPostRequestBody_addressMember1 property.
         */
        public void setContactsPostRequestBodyAddressMember1(@jakarta.annotation.Nullable final ContactsPostRequestBodyAddressMember1 value) {
            this.contactsPostRequestBodyAddressMember1 = value;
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
     * Composed type wrapper for classes {@link ContactsPostRequestBodyBirthplaceMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class ContactsPostRequestBodyBirthplace implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link ContactsPostRequestBodyBirthplaceMember1}
         */
        private ContactsPostRequestBodyBirthplaceMember1 contactsPostRequestBodyBirthplaceMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link ContactsPostRequestBodyBirthplace}
         */
        @jakarta.annotation.Nonnull
        public static ContactsPostRequestBodyBirthplace createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final ContactsPostRequestBodyBirthplace result = new ContactsPostRequestBodyBirthplace();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setContactsPostRequestBodyBirthplaceMember1(new ContactsPostRequestBodyBirthplaceMember1());
            }
            return result;
        }
        /**
         * Gets the contactsPostRequestBody_birthplaceMember1 property value. Composed type representation for type {@link ContactsPostRequestBodyBirthplaceMember1}
         * @return a {@link ContactsPostRequestBodyBirthplaceMember1}
         */
        @jakarta.annotation.Nullable
        public ContactsPostRequestBodyBirthplaceMember1 getContactsPostRequestBodyBirthplaceMember1() {
            return this.contactsPostRequestBodyBirthplaceMember1;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getContactsPostRequestBodyBirthplaceMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getContactsPostRequestBodyBirthplaceMember1());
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
                writer.writeObjectValue(null, this.getContactsPostRequestBodyBirthplaceMember1());
            }
        }
        /**
         * Sets the contactsPostRequestBody_birthplaceMember1 property value. Composed type representation for type {@link ContactsPostRequestBodyBirthplaceMember1}
         * @param value Value to set for the contactsPostRequestBody_birthplaceMember1 property.
         */
        public void setContactsPostRequestBodyBirthplaceMember1(@jakarta.annotation.Nullable final ContactsPostRequestBodyBirthplaceMember1 value) {
            this.contactsPostRequestBodyBirthplaceMember1 = value;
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
     * Composed type wrapper for classes {@link ContactsPostRequestBodyCommentsMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class ContactsPostRequestBodyComments implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link ContactsPostRequestBodyCommentsMember1}
         */
        private ContactsPostRequestBodyCommentsMember1 contactsPostRequestBodyCommentsMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link ContactsPostRequestBodyComments}
         */
        @jakarta.annotation.Nonnull
        public static ContactsPostRequestBodyComments createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final ContactsPostRequestBodyComments result = new ContactsPostRequestBodyComments();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setContactsPostRequestBodyCommentsMember1(new ContactsPostRequestBodyCommentsMember1());
            }
            return result;
        }
        /**
         * Gets the contactsPostRequestBody_commentsMember1 property value. Composed type representation for type {@link ContactsPostRequestBodyCommentsMember1}
         * @return a {@link ContactsPostRequestBodyCommentsMember1}
         */
        @jakarta.annotation.Nullable
        public ContactsPostRequestBodyCommentsMember1 getContactsPostRequestBodyCommentsMember1() {
            return this.contactsPostRequestBodyCommentsMember1;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getContactsPostRequestBodyCommentsMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getContactsPostRequestBodyCommentsMember1());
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
                writer.writeObjectValue(null, this.getContactsPostRequestBodyCommentsMember1());
            }
        }
        /**
         * Sets the contactsPostRequestBody_commentsMember1 property value. Composed type representation for type {@link ContactsPostRequestBodyCommentsMember1}
         * @param value Value to set for the contactsPostRequestBody_commentsMember1 property.
         */
        public void setContactsPostRequestBodyCommentsMember1(@jakarta.annotation.Nullable final ContactsPostRequestBodyCommentsMember1 value) {
            this.contactsPostRequestBodyCommentsMember1 = value;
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
     * Composed type wrapper for classes {@link ContactsPostRequestBodyCountryMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class ContactsPostRequestBodyCountry implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link ContactsPostRequestBodyCountryMember1}
         */
        private ContactsPostRequestBodyCountryMember1 contactsPostRequestBodyCountryMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link ContactsPostRequestBodyCountry}
         */
        @jakarta.annotation.Nonnull
        public static ContactsPostRequestBodyCountry createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final ContactsPostRequestBodyCountry result = new ContactsPostRequestBodyCountry();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setContactsPostRequestBodyCountryMember1(new ContactsPostRequestBodyCountryMember1());
            }
            return result;
        }
        /**
         * Gets the contactsPostRequestBody_countryMember1 property value. Composed type representation for type {@link ContactsPostRequestBodyCountryMember1}
         * @return a {@link ContactsPostRequestBodyCountryMember1}
         */
        @jakarta.annotation.Nullable
        public ContactsPostRequestBodyCountryMember1 getContactsPostRequestBodyCountryMember1() {
            return this.contactsPostRequestBodyCountryMember1;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getContactsPostRequestBodyCountryMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getContactsPostRequestBodyCountryMember1());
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
                writer.writeObjectValue(null, this.getContactsPostRequestBodyCountryMember1());
            }
        }
        /**
         * Sets the contactsPostRequestBody_countryMember1 property value. Composed type representation for type {@link ContactsPostRequestBodyCountryMember1}
         * @param value Value to set for the contactsPostRequestBody_countryMember1 property.
         */
        public void setContactsPostRequestBodyCountryMember1(@jakarta.annotation.Nullable final ContactsPostRequestBodyCountryMember1 value) {
            this.contactsPostRequestBodyCountryMember1 = value;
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
     * Composed type wrapper for classes {@link ContactsPostRequestBodyLastNameMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class ContactsPostRequestBodyLastName implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link ContactsPostRequestBodyLastNameMember1}
         */
        private ContactsPostRequestBodyLastNameMember1 contactsPostRequestBodyLastNameMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link ContactsPostRequestBodyLastName}
         */
        @jakarta.annotation.Nonnull
        public static ContactsPostRequestBodyLastName createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final ContactsPostRequestBodyLastName result = new ContactsPostRequestBodyLastName();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setContactsPostRequestBodyLastNameMember1(new ContactsPostRequestBodyLastNameMember1());
            }
            return result;
        }
        /**
         * Gets the contactsPostRequestBody_lastNameMember1 property value. Composed type representation for type {@link ContactsPostRequestBodyLastNameMember1}
         * @return a {@link ContactsPostRequestBodyLastNameMember1}
         */
        @jakarta.annotation.Nullable
        public ContactsPostRequestBodyLastNameMember1 getContactsPostRequestBodyLastNameMember1() {
            return this.contactsPostRequestBodyLastNameMember1;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getContactsPostRequestBodyLastNameMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getContactsPostRequestBodyLastNameMember1());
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
                writer.writeObjectValue(null, this.getContactsPostRequestBodyLastNameMember1());
            }
        }
        /**
         * Sets the contactsPostRequestBody_lastNameMember1 property value. Composed type representation for type {@link ContactsPostRequestBodyLastNameMember1}
         * @param value Value to set for the contactsPostRequestBody_lastNameMember1 property.
         */
        public void setContactsPostRequestBodyLastNameMember1(@jakarta.annotation.Nullable final ContactsPostRequestBodyLastNameMember1 value) {
            this.contactsPostRequestBodyLastNameMember1 = value;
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
     * Composed type wrapper for classes {@link ContactsPostRequestBodyLocaleMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class ContactsPostRequestBodyLocale implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link ContactsPostRequestBodyLocaleMember1}
         */
        private ContactsPostRequestBodyLocaleMember1 contactsPostRequestBodyLocaleMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link ContactsPostRequestBodyLocale}
         */
        @jakarta.annotation.Nonnull
        public static ContactsPostRequestBodyLocale createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final ContactsPostRequestBodyLocale result = new ContactsPostRequestBodyLocale();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setContactsPostRequestBodyLocaleMember1(new ContactsPostRequestBodyLocaleMember1());
            }
            return result;
        }
        /**
         * Gets the contactsPostRequestBody_localeMember1 property value. Composed type representation for type {@link ContactsPostRequestBodyLocaleMember1}
         * @return a {@link ContactsPostRequestBodyLocaleMember1}
         */
        @jakarta.annotation.Nullable
        public ContactsPostRequestBodyLocaleMember1 getContactsPostRequestBodyLocaleMember1() {
            return this.contactsPostRequestBodyLocaleMember1;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getContactsPostRequestBodyLocaleMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getContactsPostRequestBodyLocaleMember1());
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
                writer.writeObjectValue(null, this.getContactsPostRequestBodyLocaleMember1());
            }
        }
        /**
         * Sets the contactsPostRequestBody_localeMember1 property value. Composed type representation for type {@link ContactsPostRequestBodyLocaleMember1}
         * @param value Value to set for the contactsPostRequestBody_localeMember1 property.
         */
        public void setContactsPostRequestBodyLocaleMember1(@jakarta.annotation.Nullable final ContactsPostRequestBodyLocaleMember1 value) {
            this.contactsPostRequestBodyLocaleMember1 = value;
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
     * Composed type wrapper for classes {@link ContactsPostRequestBodyPersonalNumberMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class ContactsPostRequestBodyPersonalNumber implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link ContactsPostRequestBodyPersonalNumberMember1}
         */
        private ContactsPostRequestBodyPersonalNumberMember1 contactsPostRequestBodyPersonalNumberMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link ContactsPostRequestBodyPersonalNumber}
         */
        @jakarta.annotation.Nonnull
        public static ContactsPostRequestBodyPersonalNumber createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final ContactsPostRequestBodyPersonalNumber result = new ContactsPostRequestBodyPersonalNumber();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setContactsPostRequestBodyPersonalNumberMember1(new ContactsPostRequestBodyPersonalNumberMember1());
            }
            return result;
        }
        /**
         * Gets the contactsPostRequestBody_personalNumberMember1 property value. Composed type representation for type {@link ContactsPostRequestBodyPersonalNumberMember1}
         * @return a {@link ContactsPostRequestBodyPersonalNumberMember1}
         */
        @jakarta.annotation.Nullable
        public ContactsPostRequestBodyPersonalNumberMember1 getContactsPostRequestBodyPersonalNumberMember1() {
            return this.contactsPostRequestBodyPersonalNumberMember1;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getContactsPostRequestBodyPersonalNumberMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getContactsPostRequestBodyPersonalNumberMember1());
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
                writer.writeObjectValue(null, this.getContactsPostRequestBodyPersonalNumberMember1());
            }
        }
        /**
         * Sets the contactsPostRequestBody_personalNumberMember1 property value. Composed type representation for type {@link ContactsPostRequestBodyPersonalNumberMember1}
         * @param value Value to set for the contactsPostRequestBody_personalNumberMember1 property.
         */
        public void setContactsPostRequestBodyPersonalNumberMember1(@jakarta.annotation.Nullable final ContactsPostRequestBodyPersonalNumberMember1 value) {
            this.contactsPostRequestBodyPersonalNumberMember1 = value;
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
     * Composed type wrapper for classes {@link ContactsPostRequestBodyPhoneMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class ContactsPostRequestBodyPhone implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link ContactsPostRequestBodyPhoneMember1}
         */
        private ContactsPostRequestBodyPhoneMember1 contactsPostRequestBodyPhoneMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link ContactsPostRequestBodyPhone}
         */
        @jakarta.annotation.Nonnull
        public static ContactsPostRequestBodyPhone createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final ContactsPostRequestBodyPhone result = new ContactsPostRequestBodyPhone();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setContactsPostRequestBodyPhoneMember1(new ContactsPostRequestBodyPhoneMember1());
            }
            return result;
        }
        /**
         * Gets the contactsPostRequestBody_phoneMember1 property value. Composed type representation for type {@link ContactsPostRequestBodyPhoneMember1}
         * @return a {@link ContactsPostRequestBodyPhoneMember1}
         */
        @jakarta.annotation.Nullable
        public ContactsPostRequestBodyPhoneMember1 getContactsPostRequestBodyPhoneMember1() {
            return this.contactsPostRequestBodyPhoneMember1;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getContactsPostRequestBodyPhoneMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getContactsPostRequestBodyPhoneMember1());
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
                writer.writeObjectValue(null, this.getContactsPostRequestBodyPhoneMember1());
            }
        }
        /**
         * Sets the contactsPostRequestBody_phoneMember1 property value. Composed type representation for type {@link ContactsPostRequestBodyPhoneMember1}
         * @param value Value to set for the contactsPostRequestBody_phoneMember1 property.
         */
        public void setContactsPostRequestBodyPhoneMember1(@jakarta.annotation.Nullable final ContactsPostRequestBodyPhoneMember1 value) {
            this.contactsPostRequestBodyPhoneMember1 = value;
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
     * Composed type wrapper for classes {@link ContactsPostRequestBodyProfessionMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class ContactsPostRequestBodyProfession implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link ContactsPostRequestBodyProfessionMember1}
         */
        private ContactsPostRequestBodyProfessionMember1 contactsPostRequestBodyProfessionMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link ContactsPostRequestBodyProfession}
         */
        @jakarta.annotation.Nonnull
        public static ContactsPostRequestBodyProfession createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final ContactsPostRequestBodyProfession result = new ContactsPostRequestBodyProfession();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setContactsPostRequestBodyProfessionMember1(new ContactsPostRequestBodyProfessionMember1());
            }
            return result;
        }
        /**
         * Gets the contactsPostRequestBody_professionMember1 property value. Composed type representation for type {@link ContactsPostRequestBodyProfessionMember1}
         * @return a {@link ContactsPostRequestBodyProfessionMember1}
         */
        @jakarta.annotation.Nullable
        public ContactsPostRequestBodyProfessionMember1 getContactsPostRequestBodyProfessionMember1() {
            return this.contactsPostRequestBodyProfessionMember1;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getContactsPostRequestBodyProfessionMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getContactsPostRequestBodyProfessionMember1());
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
                writer.writeObjectValue(null, this.getContactsPostRequestBodyProfessionMember1());
            }
        }
        /**
         * Sets the contactsPostRequestBody_professionMember1 property value. Composed type representation for type {@link ContactsPostRequestBodyProfessionMember1}
         * @param value Value to set for the contactsPostRequestBody_professionMember1 property.
         */
        public void setContactsPostRequestBodyProfessionMember1(@jakarta.annotation.Nullable final ContactsPostRequestBodyProfessionMember1 value) {
            this.contactsPostRequestBodyProfessionMember1 = value;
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
     * Composed type wrapper for classes {@link ContactsPostRequestBodyRelationOtherMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class ContactsPostRequestBodyRelationOther implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link ContactsPostRequestBodyRelationOtherMember1}
         */
        private ContactsPostRequestBodyRelationOtherMember1 contactsPostRequestBodyRelationOtherMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link ContactsPostRequestBodyRelationOther}
         */
        @jakarta.annotation.Nonnull
        public static ContactsPostRequestBodyRelationOther createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final ContactsPostRequestBodyRelationOther result = new ContactsPostRequestBodyRelationOther();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setContactsPostRequestBodyRelationOtherMember1(new ContactsPostRequestBodyRelationOtherMember1());
            }
            return result;
        }
        /**
         * Gets the contactsPostRequestBody_relationOtherMember1 property value. Composed type representation for type {@link ContactsPostRequestBodyRelationOtherMember1}
         * @return a {@link ContactsPostRequestBodyRelationOtherMember1}
         */
        @jakarta.annotation.Nullable
        public ContactsPostRequestBodyRelationOtherMember1 getContactsPostRequestBodyRelationOtherMember1() {
            return this.contactsPostRequestBodyRelationOtherMember1;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getContactsPostRequestBodyRelationOtherMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getContactsPostRequestBodyRelationOtherMember1());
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
                writer.writeObjectValue(null, this.getContactsPostRequestBodyRelationOtherMember1());
            }
        }
        /**
         * Sets the contactsPostRequestBody_relationOtherMember1 property value. Composed type representation for type {@link ContactsPostRequestBodyRelationOtherMember1}
         * @param value Value to set for the contactsPostRequestBody_relationOtherMember1 property.
         */
        public void setContactsPostRequestBodyRelationOtherMember1(@jakarta.annotation.Nullable final ContactsPostRequestBodyRelationOtherMember1 value) {
            this.contactsPostRequestBodyRelationOtherMember1 = value;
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
