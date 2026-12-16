package eu.tillor.sdk.generated.orgs.item.contacts;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.ComposedTypeWrapper;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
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
     * The comments property
     */
    private String comments;
    /**
     * The country property
     */
    private String country;
    /**
     * The customerId property
     */
    private String customerId;
    /**
     * The email property
     */
    private ContactsPostRequestBodyEmail email;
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
    private String lastName;
    /**
     * The locale property
     */
    private String locale;
    /**
     * The mentionOnInvoice property
     */
    private Boolean mentionOnInvoice;
    /**
     * The personalNumber property
     */
    private String personalNumber;
    /**
     * The phone property
     */
    private String phone;
    /**
     * The portalAccess property
     */
    private Boolean portalAccess;
    /**
     * The profession property
     */
    private String profession;
    /**
     * The relation property
     */
    private ContactsPostRequestBodyRelation relation;
    /**
     * The relationOther property
     */
    private String relationOther;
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
     * Gets the comments property value. The comments property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getComments() {
        return this.comments;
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
     * Gets the customerId property value. The customerId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCustomerId() {
        return this.customerId;
    }
    /**
     * Gets the email property value. The email property
     * @return a {@link ContactsPostRequestBodyEmail}
     */
    @jakarta.annotation.Nullable
    public ContactsPostRequestBodyEmail getEmail() {
        return this.email;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(19);
        deserializerMap.put("address", (n) -> { this.setAddress(n.getStringValue()); });
        deserializerMap.put("birthday", (n) -> { this.setBirthday(n.getOffsetDateTimeValue()); });
        deserializerMap.put("birthplace", (n) -> { this.setBirthplace(n.getStringValue()); });
        deserializerMap.put("comments", (n) -> { this.setComments(n.getStringValue()); });
        deserializerMap.put("country", (n) -> { this.setCountry(n.getStringValue()); });
        deserializerMap.put("customerId", (n) -> { this.setCustomerId(n.getStringValue()); });
        deserializerMap.put("email", (n) -> { this.setEmail(n.getObjectValue(ContactsPostRequestBodyEmail::createFromDiscriminatorValue)); });
        deserializerMap.put("firstName", (n) -> { this.setFirstName(n.getStringValue()); });
        deserializerMap.put("identityDocumentScanId", (n) -> { this.setIdentityDocumentScanId(n.getStringValue()); });
        deserializerMap.put("isEmergencyContact", (n) -> { this.setIsEmergencyContact(n.getBooleanValue()); });
        deserializerMap.put("lastName", (n) -> { this.setLastName(n.getStringValue()); });
        deserializerMap.put("locale", (n) -> { this.setLocale(n.getStringValue()); });
        deserializerMap.put("mentionOnInvoice", (n) -> { this.setMentionOnInvoice(n.getBooleanValue()); });
        deserializerMap.put("personalNumber", (n) -> { this.setPersonalNumber(n.getStringValue()); });
        deserializerMap.put("phone", (n) -> { this.setPhone(n.getStringValue()); });
        deserializerMap.put("portalAccess", (n) -> { this.setPortalAccess(n.getBooleanValue()); });
        deserializerMap.put("profession", (n) -> { this.setProfession(n.getStringValue()); });
        deserializerMap.put("relation", (n) -> { this.setRelation(n.getEnumValue(ContactsPostRequestBodyRelation::forValue)); });
        deserializerMap.put("relationOther", (n) -> { this.setRelationOther(n.getStringValue()); });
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
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getLastName() {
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
     * Gets the mentionOnInvoice property value. The mentionOnInvoice property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getMentionOnInvoice() {
        return this.mentionOnInvoice;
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
     * Gets the portalAccess property value. The portalAccess property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getPortalAccess() {
        return this.portalAccess;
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
     * Gets the relation property value. The relation property
     * @return a {@link ContactsPostRequestBodyRelation}
     */
    @jakarta.annotation.Nullable
    public ContactsPostRequestBodyRelation getRelation() {
        return this.relation;
    }
    /**
     * Gets the relationOther property value. The relationOther property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getRelationOther() {
        return this.relationOther;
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
        writer.writeStringValue("comments", this.getComments());
        writer.writeStringValue("country", this.getCountry());
        writer.writeStringValue("customerId", this.getCustomerId());
        writer.writeObjectValue("email", this.getEmail());
        writer.writeStringValue("firstName", this.getFirstName());
        writer.writeStringValue("identityDocumentScanId", this.getIdentityDocumentScanId());
        writer.writeBooleanValue("isEmergencyContact", this.getIsEmergencyContact());
        writer.writeStringValue("lastName", this.getLastName());
        writer.writeStringValue("locale", this.getLocale());
        writer.writeBooleanValue("mentionOnInvoice", this.getMentionOnInvoice());
        writer.writeStringValue("personalNumber", this.getPersonalNumber());
        writer.writeStringValue("phone", this.getPhone());
        writer.writeBooleanValue("portalAccess", this.getPortalAccess());
        writer.writeStringValue("profession", this.getProfession());
        writer.writeEnumValue("relation", this.getRelation());
        writer.writeStringValue("relationOther", this.getRelationOther());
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
     * Sets the comments property value. The comments property
     * @param value Value to set for the comments property.
     */
    public void setComments(@jakarta.annotation.Nullable final String value) {
        this.comments = value;
    }
    /**
     * Sets the country property value. The country property
     * @param value Value to set for the country property.
     */
    public void setCountry(@jakarta.annotation.Nullable final String value) {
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
    public void setEmail(@jakarta.annotation.Nullable final ContactsPostRequestBodyEmail value) {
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
    public void setLastName(@jakarta.annotation.Nullable final String value) {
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
    public void setProfession(@jakarta.annotation.Nullable final String value) {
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
    public void setRelationOther(@jakarta.annotation.Nullable final String value) {
        this.relationOther = value;
    }
    /**
     * Composed type wrapper for classes {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class ContactsPostRequestBodyEmail implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link ContactsPostRequestBodyEmail}
         */
        @jakarta.annotation.Nonnull
        public static ContactsPostRequestBodyEmail createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final ContactsPostRequestBodyEmail result = new ContactsPostRequestBodyEmail();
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
