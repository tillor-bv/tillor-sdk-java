package eu.tillor.sdk.generated.orgs.item.search;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import com.microsoft.kiota.serialization.UntypedNode;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class SearchGetResponseCustomerHits implements AdditionalDataHolder, Parsable {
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
     * The createdAt property
     */
    private OffsetDateTime createdAt;
    /**
     * The customerType property
     */
    private SearchGetResponseCustomerHitsCustomerType customerType;
    /**
     * The customFields property
     */
    private Object customFields;
    /**
     * The description property
     */
    private String description;
    /**
     * The displayId property
     */
    private Double displayId;
    /**
     * The email property
     */
    private String email;
    /**
     * The firstName property
     */
    private String firstName;
    /**
     * The id property
     */
    private String id;
    /**
     * The lastName property
     */
    private String lastName;
    /**
     * The locale property
     */
    private String locale;
    /**
     * The metadata property
     */
    private Object metadata;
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
     * The score property
     */
    private Double score;
    /**
     * The state property
     */
    private String state;
    /**
     * The status property
     */
    private SearchGetResponseCustomerHitsStatus status;
    /**
     * The title property
     */
    private String title;
    /**
     * The updatedAt property
     */
    private OffsetDateTime updatedAt;
    /**
     * The url property
     */
    private String url;
    /**
     * The vatNumber property
     */
    private String vatNumber;
    /**
     * The zipCode property
     */
    private String zipCode;
    /**
     * Instantiates a new {@link SearchGetResponseCustomerHits} and sets the default values.
     */
    public SearchGetResponseCustomerHits() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link SearchGetResponseCustomerHits}
     */
    @jakarta.annotation.Nonnull
    public static SearchGetResponseCustomerHits createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new SearchGetResponseCustomerHits();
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
     * Gets the createdAt property value. The createdAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getCreatedAt() {
        return this.createdAt;
    }
    /**
     * Gets the customerType property value. The customerType property
     * @return a {@link SearchGetResponseCustomerHitsCustomerType}
     */
    @jakarta.annotation.Nullable
    public SearchGetResponseCustomerHitsCustomerType getCustomerType() {
        return this.customerType;
    }
    /**
     * Gets the customFields property value. The customFields property
     * @return a {@link Object}: a Map, List, String, Number, Boolean or null
     */
    @jakarta.annotation.Nullable
    public Object getCustomFields() {
        return this.customFields;
    }
    /**
     * Gets the description property value. The description property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getDescription() {
        return this.description;
    }
    /**
     * Gets the displayId property value. The displayId property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getDisplayId() {
        return this.displayId;
    }
    /**
     * Gets the email property value. The email property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getEmail() {
        return this.email;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(30);
        deserializerMap.put("address", (n) -> { this.setAddress(n.getStringValue()); });
        deserializerMap.put("birthday", (n) -> { this.setBirthday(n.getOffsetDateTimeValue()); });
        deserializerMap.put("birthplace", (n) -> { this.setBirthplace(n.getStringValue()); });
        deserializerMap.put("city", (n) -> { this.setCity(n.getStringValue()); });
        deserializerMap.put("consentToCommunications", (n) -> { this.setConsentToCommunications(n.getBooleanValue()); });
        deserializerMap.put("consentToMarketing", (n) -> { this.setConsentToMarketing(n.getBooleanValue()); });
        deserializerMap.put("country", (n) -> { this.setCountry(n.getStringValue()); });
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("customFields", (n) -> { this.setCustomFields(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        deserializerMap.put("customerType", (n) -> { this.setCustomerType(n.getEnumValue(SearchGetResponseCustomerHitsCustomerType::forValue)); });
        deserializerMap.put("description", (n) -> { this.setDescription(n.getStringValue()); });
        deserializerMap.put("displayId", (n) -> { this.setDisplayId(n.getDoubleValue()); });
        deserializerMap.put("email", (n) -> { this.setEmail(n.getStringValue()); });
        deserializerMap.put("firstName", (n) -> { this.setFirstName(n.getStringValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("lastName", (n) -> { this.setLastName(n.getStringValue()); });
        deserializerMap.put("locale", (n) -> { this.setLocale(n.getStringValue()); });
        deserializerMap.put("metadata", (n) -> { this.setMetadata(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        deserializerMap.put("notes", (n) -> { this.setNotes(n.getStringValue()); });
        deserializerMap.put("personalNumber", (n) -> { this.setPersonalNumber(n.getStringValue()); });
        deserializerMap.put("phone", (n) -> { this.setPhone(n.getStringValue()); });
        deserializerMap.put("profession", (n) -> { this.setProfession(n.getStringValue()); });
        deserializerMap.put("score", (n) -> { this.setScore(n.getDoubleValue()); });
        deserializerMap.put("state", (n) -> { this.setState(n.getStringValue()); });
        deserializerMap.put("status", (n) -> { this.setStatus(n.getEnumValue(SearchGetResponseCustomerHitsStatus::forValue)); });
        deserializerMap.put("title", (n) -> { this.setTitle(n.getStringValue()); });
        deserializerMap.put("updatedAt", (n) -> { this.setUpdatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("url", (n) -> { this.setUrl(n.getStringValue()); });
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
     * Gets the id property value. The id property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getId() {
        return this.id;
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
     * Gets the metadata property value. The metadata property
     * @return a {@link Object}: a Map, List, String, Number, Boolean or null
     */
    @jakarta.annotation.Nullable
    public Object getMetadata() {
        return this.metadata;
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
     * Gets the score property value. The score property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getScore() {
        return this.score;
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
     * @return a {@link SearchGetResponseCustomerHitsStatus}
     */
    @jakarta.annotation.Nullable
    public SearchGetResponseCustomerHitsStatus getStatus() {
        return this.status;
    }
    /**
     * Gets the title property value. The title property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getTitle() {
        return this.title;
    }
    /**
     * Gets the updatedAt property value. The updatedAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getUpdatedAt() {
        return this.updatedAt;
    }
    /**
     * Gets the url property value. The url property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getUrl() {
        return this.url;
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
        writer.writeOffsetDateTimeValue("createdAt", this.getCreatedAt());
        writer.writeEnumValue("customerType", this.getCustomerType());
        writer.writeObjectValue("customFields", eu.tillor.sdk.internal.Json.toNode(this.getCustomFields()));
        writer.writeStringValue("description", this.getDescription());
        writer.writeDoubleValue("displayId", this.getDisplayId());
        writer.writeStringValue("email", this.getEmail());
        writer.writeStringValue("firstName", this.getFirstName());
        writer.writeStringValue("id", this.getId());
        writer.writeStringValue("lastName", this.getLastName());
        writer.writeStringValue("locale", this.getLocale());
        writer.writeObjectValue("metadata", eu.tillor.sdk.internal.Json.toNode(this.getMetadata()));
        writer.writeStringValue("notes", this.getNotes());
        writer.writeStringValue("personalNumber", this.getPersonalNumber());
        writer.writeStringValue("phone", this.getPhone());
        writer.writeStringValue("profession", this.getProfession());
        writer.writeDoubleValue("score", this.getScore());
        writer.writeStringValue("state", this.getState());
        writer.writeEnumValue("status", this.getStatus());
        writer.writeStringValue("title", this.getTitle());
        writer.writeOffsetDateTimeValue("updatedAt", this.getUpdatedAt());
        writer.writeStringValue("url", this.getUrl());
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
     * Sets the createdAt property value. The createdAt property
     * @param value Value to set for the createdAt property.
     */
    public void setCreatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.createdAt = value;
    }
    /**
     * Sets the customerType property value. The customerType property
     * @param value Value to set for the customerType property.
     */
    public void setCustomerType(@jakarta.annotation.Nullable final SearchGetResponseCustomerHitsCustomerType value) {
        this.customerType = value;
    }
    /**
     * Sets the customFields property value. The customFields property
     * @param value Value to set for the customFields property.
     */
    public void setCustomFields(@jakarta.annotation.Nullable final Object value) {
        this.customFields = value;
    }
    /**
     * Sets the description property value. The description property
     * @param value Value to set for the description property.
     */
    public void setDescription(@jakarta.annotation.Nullable final String value) {
        this.description = value;
    }
    /**
     * Sets the displayId property value. The displayId property
     * @param value Value to set for the displayId property.
     */
    public void setDisplayId(@jakarta.annotation.Nullable final Double value) {
        this.displayId = value;
    }
    /**
     * Sets the email property value. The email property
     * @param value Value to set for the email property.
     */
    public void setEmail(@jakarta.annotation.Nullable final String value) {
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
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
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
     * Sets the metadata property value. The metadata property
     * @param value Value to set for the metadata property.
     */
    public void setMetadata(@jakarta.annotation.Nullable final Object value) {
        this.metadata = value;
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
     * Sets the score property value. The score property
     * @param value Value to set for the score property.
     */
    public void setScore(@jakarta.annotation.Nullable final Double value) {
        this.score = value;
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
    public void setStatus(@jakarta.annotation.Nullable final SearchGetResponseCustomerHitsStatus value) {
        this.status = value;
    }
    /**
     * Sets the title property value. The title property
     * @param value Value to set for the title property.
     */
    public void setTitle(@jakarta.annotation.Nullable final String value) {
        this.title = value;
    }
    /**
     * Sets the updatedAt property value. The updatedAt property
     * @param value Value to set for the updatedAt property.
     */
    public void setUpdatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.updatedAt = value;
    }
    /**
     * Sets the url property value. The url property
     * @param value Value to set for the url property.
     */
    public void setUrl(@jakarta.annotation.Nullable final String value) {
        this.url = value;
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
}
