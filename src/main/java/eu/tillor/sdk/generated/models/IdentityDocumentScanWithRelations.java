package eu.tillor.sdk.generated.models;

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
public class IdentityDocumentScanWithRelations implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * Only in the response when the request has `include=auditLogs`.
     */
    private java.util.List<AuditLog> auditLogs;
    /**
     * The backPageS3Key property
     */
    private String backPageS3Key;
    /**
     * The birthDate property
     */
    private String birthDate;
    /**
     * Only in the response when the request has `include=contact`.
     */
    private IdentityDocumentScanWithRelationsContact contact;
    /**
     * The contactId property
     */
    private String contactId;
    /**
     * The createdAt property
     */
    private OffsetDateTime createdAt;
    /**
     * Only in the response when the request has `include=customer`.
     */
    private IdentityDocumentScanWithRelationsCustomer customer;
    /**
     * The customerId property
     */
    private String customerId;
    /**
     * The documentKind property
     */
    private IdentityDocumentScanWithRelationsDocumentKind documentKind;
    /**
     * The documentNumber property
     */
    private String documentNumber;
    /**
     * Only in the response when the request has `include=eventLogs`.
     */
    private java.util.List<EventLog> eventLogs;
    /**
     * The expiryDate property
     */
    private String expiryDate;
    /**
     * The facePictureS3Key property
     */
    private String facePictureS3Key;
    /**
     * The fileCount property
     */
    private Double fileCount;
    /**
     * The frontPageS3Key property
     */
    private String frontPageS3Key;
    /**
     * The givenName property
     */
    private String givenName;
    /**
     * The id property
     */
    private String id;
    /**
     * The matchingByPersonalNumber property
     */
    private Boolean matchingByPersonalNumber;
    /**
     * Only in the response when the request has `include=matchingCustomer`.
     */
    private IdentityDocumentScanWithRelationsMatchingCustomer matchingCustomer;
    /**
     * The matchingCustomerId property
     */
    private String matchingCustomerId;
    /**
     * The metadata property
     */
    private Object metadata;
    /**
     * The mrzPersonalNumber property
     */
    private String mrzPersonalNumber;
    /**
     * The nationality property
     */
    private String nationality;
    /**
     * Only in the response when the request has `include=printQueueJobs`.
     */
    private java.util.List<PrintQueueJob> printQueueJobs;
    /**
     * The provider property
     */
    private String provider;
    /**
     * The s3ObjectKeys property
     */
    private java.util.List<String> s3ObjectKeys;
    /**
     * The sex property
     */
    private String sex;
    /**
     * The storageFolder property
     */
    private String storageFolder;
    /**
     * The surname property
     */
    private String surname;
    /**
     * Instantiates a new {@link IdentityDocumentScanWithRelations} and sets the default values.
     */
    public IdentityDocumentScanWithRelations() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link IdentityDocumentScanWithRelations}
     */
    @jakarta.annotation.Nonnull
    public static IdentityDocumentScanWithRelations createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new IdentityDocumentScanWithRelations();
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
     * Gets the auditLogs property value. Only in the response when the request has `include=auditLogs`.
     * @return a {@link java.util.List<AuditLog>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<AuditLog> getAuditLogs() {
        return this.auditLogs;
    }
    /**
     * Gets the backPageS3Key property value. The backPageS3Key property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getBackPageS3Key() {
        return this.backPageS3Key;
    }
    /**
     * Gets the birthDate property value. The birthDate property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getBirthDate() {
        return this.birthDate;
    }
    /**
     * Gets the contact property value. Only in the response when the request has `include=contact`.
     * @return a {@link IdentityDocumentScanWithRelationsContact}
     */
    @jakarta.annotation.Nullable
    public IdentityDocumentScanWithRelationsContact getContact() {
        return this.contact;
    }
    /**
     * Gets the contactId property value. The contactId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getContactId() {
        return this.contactId;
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
     * Gets the customer property value. Only in the response when the request has `include=customer`.
     * @return a {@link IdentityDocumentScanWithRelationsCustomer}
     */
    @jakarta.annotation.Nullable
    public IdentityDocumentScanWithRelationsCustomer getCustomer() {
        return this.customer;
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
     * Gets the documentKind property value. The documentKind property
     * @return a {@link IdentityDocumentScanWithRelationsDocumentKind}
     */
    @jakarta.annotation.Nullable
    public IdentityDocumentScanWithRelationsDocumentKind getDocumentKind() {
        return this.documentKind;
    }
    /**
     * Gets the documentNumber property value. The documentNumber property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getDocumentNumber() {
        return this.documentNumber;
    }
    /**
     * Gets the eventLogs property value. Only in the response when the request has `include=eventLogs`.
     * @return a {@link java.util.List<EventLog>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<EventLog> getEventLogs() {
        return this.eventLogs;
    }
    /**
     * Gets the expiryDate property value. The expiryDate property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getExpiryDate() {
        return this.expiryDate;
    }
    /**
     * Gets the facePictureS3Key property value. The facePictureS3Key property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getFacePictureS3Key() {
        return this.facePictureS3Key;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(29);
        deserializerMap.put("auditLogs", (n) -> { this.setAuditLogs(n.getCollectionOfObjectValues(AuditLog::createFromDiscriminatorValue)); });
        deserializerMap.put("backPageS3Key", (n) -> { this.setBackPageS3Key(n.getStringValue()); });
        deserializerMap.put("birthDate", (n) -> { this.setBirthDate(n.getStringValue()); });
        deserializerMap.put("contact", (n) -> { this.setContact(n.getObjectValue(IdentityDocumentScanWithRelationsContact::createFromDiscriminatorValue)); });
        deserializerMap.put("contactId", (n) -> { this.setContactId(n.getStringValue()); });
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("customer", (n) -> { this.setCustomer(n.getObjectValue(IdentityDocumentScanWithRelationsCustomer::createFromDiscriminatorValue)); });
        deserializerMap.put("customerId", (n) -> { this.setCustomerId(n.getStringValue()); });
        deserializerMap.put("documentKind", (n) -> { this.setDocumentKind(n.getEnumValue(IdentityDocumentScanWithRelationsDocumentKind::forValue)); });
        deserializerMap.put("documentNumber", (n) -> { this.setDocumentNumber(n.getStringValue()); });
        deserializerMap.put("eventLogs", (n) -> { this.setEventLogs(n.getCollectionOfObjectValues(EventLog::createFromDiscriminatorValue)); });
        deserializerMap.put("expiryDate", (n) -> { this.setExpiryDate(n.getStringValue()); });
        deserializerMap.put("facePictureS3Key", (n) -> { this.setFacePictureS3Key(n.getStringValue()); });
        deserializerMap.put("fileCount", (n) -> { this.setFileCount(n.getDoubleValue()); });
        deserializerMap.put("frontPageS3Key", (n) -> { this.setFrontPageS3Key(n.getStringValue()); });
        deserializerMap.put("givenName", (n) -> { this.setGivenName(n.getStringValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("matchingByPersonalNumber", (n) -> { this.setMatchingByPersonalNumber(n.getBooleanValue()); });
        deserializerMap.put("matchingCustomer", (n) -> { this.setMatchingCustomer(n.getObjectValue(IdentityDocumentScanWithRelationsMatchingCustomer::createFromDiscriminatorValue)); });
        deserializerMap.put("matchingCustomerId", (n) -> { this.setMatchingCustomerId(n.getStringValue()); });
        deserializerMap.put("metadata", (n) -> { this.setMetadata(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        deserializerMap.put("mrzPersonalNumber", (n) -> { this.setMrzPersonalNumber(n.getStringValue()); });
        deserializerMap.put("nationality", (n) -> { this.setNationality(n.getStringValue()); });
        deserializerMap.put("printQueueJobs", (n) -> { this.setPrintQueueJobs(n.getCollectionOfObjectValues(PrintQueueJob::createFromDiscriminatorValue)); });
        deserializerMap.put("provider", (n) -> { this.setProvider(n.getStringValue()); });
        deserializerMap.put("s3ObjectKeys", (n) -> { this.setS3ObjectKeys(n.getCollectionOfPrimitiveValues(String.class)); });
        deserializerMap.put("sex", (n) -> { this.setSex(n.getStringValue()); });
        deserializerMap.put("storageFolder", (n) -> { this.setStorageFolder(n.getStringValue()); });
        deserializerMap.put("surname", (n) -> { this.setSurname(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the fileCount property value. The fileCount property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getFileCount() {
        return this.fileCount;
    }
    /**
     * Gets the frontPageS3Key property value. The frontPageS3Key property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getFrontPageS3Key() {
        return this.frontPageS3Key;
    }
    /**
     * Gets the givenName property value. The givenName property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getGivenName() {
        return this.givenName;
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
     * Gets the matchingByPersonalNumber property value. The matchingByPersonalNumber property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getMatchingByPersonalNumber() {
        return this.matchingByPersonalNumber;
    }
    /**
     * Gets the matchingCustomer property value. Only in the response when the request has `include=matchingCustomer`.
     * @return a {@link IdentityDocumentScanWithRelationsMatchingCustomer}
     */
    @jakarta.annotation.Nullable
    public IdentityDocumentScanWithRelationsMatchingCustomer getMatchingCustomer() {
        return this.matchingCustomer;
    }
    /**
     * Gets the matchingCustomerId property value. The matchingCustomerId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getMatchingCustomerId() {
        return this.matchingCustomerId;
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
     * Gets the mrzPersonalNumber property value. The mrzPersonalNumber property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getMrzPersonalNumber() {
        return this.mrzPersonalNumber;
    }
    /**
     * Gets the nationality property value. The nationality property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getNationality() {
        return this.nationality;
    }
    /**
     * Gets the printQueueJobs property value. Only in the response when the request has `include=printQueueJobs`.
     * @return a {@link java.util.List<PrintQueueJob>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<PrintQueueJob> getPrintQueueJobs() {
        return this.printQueueJobs;
    }
    /**
     * Gets the provider property value. The provider property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getProvider() {
        return this.provider;
    }
    /**
     * Gets the s3ObjectKeys property value. The s3ObjectKeys property
     * @return a {@link java.util.List<String>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<String> getS3ObjectKeys() {
        return this.s3ObjectKeys;
    }
    /**
     * Gets the sex property value. The sex property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getSex() {
        return this.sex;
    }
    /**
     * Gets the storageFolder property value. The storageFolder property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getStorageFolder() {
        return this.storageFolder;
    }
    /**
     * Gets the surname property value. The surname property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getSurname() {
        return this.surname;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeCollectionOfObjectValues("auditLogs", this.getAuditLogs());
        writer.writeStringValue("backPageS3Key", this.getBackPageS3Key());
        writer.writeStringValue("birthDate", this.getBirthDate());
        writer.writeObjectValue("contact", this.getContact());
        writer.writeStringValue("contactId", this.getContactId());
        writer.writeOffsetDateTimeValue("createdAt", this.getCreatedAt());
        writer.writeObjectValue("customer", this.getCustomer());
        writer.writeStringValue("customerId", this.getCustomerId());
        writer.writeEnumValue("documentKind", this.getDocumentKind());
        writer.writeStringValue("documentNumber", this.getDocumentNumber());
        writer.writeCollectionOfObjectValues("eventLogs", this.getEventLogs());
        writer.writeStringValue("expiryDate", this.getExpiryDate());
        writer.writeStringValue("facePictureS3Key", this.getFacePictureS3Key());
        writer.writeDoubleValue("fileCount", this.getFileCount());
        writer.writeStringValue("frontPageS3Key", this.getFrontPageS3Key());
        writer.writeStringValue("givenName", this.getGivenName());
        writer.writeStringValue("id", this.getId());
        writer.writeBooleanValue("matchingByPersonalNumber", this.getMatchingByPersonalNumber());
        writer.writeObjectValue("matchingCustomer", this.getMatchingCustomer());
        writer.writeStringValue("matchingCustomerId", this.getMatchingCustomerId());
        writer.writeObjectValue("metadata", eu.tillor.sdk.internal.Json.toNode(this.getMetadata()));
        writer.writeStringValue("mrzPersonalNumber", this.getMrzPersonalNumber());
        writer.writeStringValue("nationality", this.getNationality());
        writer.writeCollectionOfObjectValues("printQueueJobs", this.getPrintQueueJobs());
        writer.writeStringValue("provider", this.getProvider());
        writer.writeCollectionOfPrimitiveValues("s3ObjectKeys", this.getS3ObjectKeys());
        writer.writeStringValue("sex", this.getSex());
        writer.writeStringValue("storageFolder", this.getStorageFolder());
        writer.writeStringValue("surname", this.getSurname());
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
     * Sets the auditLogs property value. Only in the response when the request has `include=auditLogs`.
     * @param value Value to set for the auditLogs property.
     */
    public void setAuditLogs(@jakarta.annotation.Nullable final java.util.List<AuditLog> value) {
        this.auditLogs = value;
    }
    /**
     * Sets the backPageS3Key property value. The backPageS3Key property
     * @param value Value to set for the backPageS3Key property.
     */
    public void setBackPageS3Key(@jakarta.annotation.Nullable final String value) {
        this.backPageS3Key = value;
    }
    /**
     * Sets the birthDate property value. The birthDate property
     * @param value Value to set for the birthDate property.
     */
    public void setBirthDate(@jakarta.annotation.Nullable final String value) {
        this.birthDate = value;
    }
    /**
     * Sets the contact property value. Only in the response when the request has `include=contact`.
     * @param value Value to set for the contact property.
     */
    public void setContact(@jakarta.annotation.Nullable final IdentityDocumentScanWithRelationsContact value) {
        this.contact = value;
    }
    /**
     * Sets the contactId property value. The contactId property
     * @param value Value to set for the contactId property.
     */
    public void setContactId(@jakarta.annotation.Nullable final String value) {
        this.contactId = value;
    }
    /**
     * Sets the createdAt property value. The createdAt property
     * @param value Value to set for the createdAt property.
     */
    public void setCreatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.createdAt = value;
    }
    /**
     * Sets the customer property value. Only in the response when the request has `include=customer`.
     * @param value Value to set for the customer property.
     */
    public void setCustomer(@jakarta.annotation.Nullable final IdentityDocumentScanWithRelationsCustomer value) {
        this.customer = value;
    }
    /**
     * Sets the customerId property value. The customerId property
     * @param value Value to set for the customerId property.
     */
    public void setCustomerId(@jakarta.annotation.Nullable final String value) {
        this.customerId = value;
    }
    /**
     * Sets the documentKind property value. The documentKind property
     * @param value Value to set for the documentKind property.
     */
    public void setDocumentKind(@jakarta.annotation.Nullable final IdentityDocumentScanWithRelationsDocumentKind value) {
        this.documentKind = value;
    }
    /**
     * Sets the documentNumber property value. The documentNumber property
     * @param value Value to set for the documentNumber property.
     */
    public void setDocumentNumber(@jakarta.annotation.Nullable final String value) {
        this.documentNumber = value;
    }
    /**
     * Sets the eventLogs property value. Only in the response when the request has `include=eventLogs`.
     * @param value Value to set for the eventLogs property.
     */
    public void setEventLogs(@jakarta.annotation.Nullable final java.util.List<EventLog> value) {
        this.eventLogs = value;
    }
    /**
     * Sets the expiryDate property value. The expiryDate property
     * @param value Value to set for the expiryDate property.
     */
    public void setExpiryDate(@jakarta.annotation.Nullable final String value) {
        this.expiryDate = value;
    }
    /**
     * Sets the facePictureS3Key property value. The facePictureS3Key property
     * @param value Value to set for the facePictureS3Key property.
     */
    public void setFacePictureS3Key(@jakarta.annotation.Nullable final String value) {
        this.facePictureS3Key = value;
    }
    /**
     * Sets the fileCount property value. The fileCount property
     * @param value Value to set for the fileCount property.
     */
    public void setFileCount(@jakarta.annotation.Nullable final Double value) {
        this.fileCount = value;
    }
    /**
     * Sets the frontPageS3Key property value. The frontPageS3Key property
     * @param value Value to set for the frontPageS3Key property.
     */
    public void setFrontPageS3Key(@jakarta.annotation.Nullable final String value) {
        this.frontPageS3Key = value;
    }
    /**
     * Sets the givenName property value. The givenName property
     * @param value Value to set for the givenName property.
     */
    public void setGivenName(@jakarta.annotation.Nullable final String value) {
        this.givenName = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the matchingByPersonalNumber property value. The matchingByPersonalNumber property
     * @param value Value to set for the matchingByPersonalNumber property.
     */
    public void setMatchingByPersonalNumber(@jakarta.annotation.Nullable final Boolean value) {
        this.matchingByPersonalNumber = value;
    }
    /**
     * Sets the matchingCustomer property value. Only in the response when the request has `include=matchingCustomer`.
     * @param value Value to set for the matchingCustomer property.
     */
    public void setMatchingCustomer(@jakarta.annotation.Nullable final IdentityDocumentScanWithRelationsMatchingCustomer value) {
        this.matchingCustomer = value;
    }
    /**
     * Sets the matchingCustomerId property value. The matchingCustomerId property
     * @param value Value to set for the matchingCustomerId property.
     */
    public void setMatchingCustomerId(@jakarta.annotation.Nullable final String value) {
        this.matchingCustomerId = value;
    }
    /**
     * Sets the metadata property value. The metadata property
     * @param value Value to set for the metadata property.
     */
    public void setMetadata(@jakarta.annotation.Nullable final Object value) {
        this.metadata = value;
    }
    /**
     * Sets the mrzPersonalNumber property value. The mrzPersonalNumber property
     * @param value Value to set for the mrzPersonalNumber property.
     */
    public void setMrzPersonalNumber(@jakarta.annotation.Nullable final String value) {
        this.mrzPersonalNumber = value;
    }
    /**
     * Sets the nationality property value. The nationality property
     * @param value Value to set for the nationality property.
     */
    public void setNationality(@jakarta.annotation.Nullable final String value) {
        this.nationality = value;
    }
    /**
     * Sets the printQueueJobs property value. Only in the response when the request has `include=printQueueJobs`.
     * @param value Value to set for the printQueueJobs property.
     */
    public void setPrintQueueJobs(@jakarta.annotation.Nullable final java.util.List<PrintQueueJob> value) {
        this.printQueueJobs = value;
    }
    /**
     * Sets the provider property value. The provider property
     * @param value Value to set for the provider property.
     */
    public void setProvider(@jakarta.annotation.Nullable final String value) {
        this.provider = value;
    }
    /**
     * Sets the s3ObjectKeys property value. The s3ObjectKeys property
     * @param value Value to set for the s3ObjectKeys property.
     */
    public void setS3ObjectKeys(@jakarta.annotation.Nullable final java.util.List<String> value) {
        this.s3ObjectKeys = value;
    }
    /**
     * Sets the sex property value. The sex property
     * @param value Value to set for the sex property.
     */
    public void setSex(@jakarta.annotation.Nullable final String value) {
        this.sex = value;
    }
    /**
     * Sets the storageFolder property value. The storageFolder property
     * @param value Value to set for the storageFolder property.
     */
    public void setStorageFolder(@jakarta.annotation.Nullable final String value) {
        this.storageFolder = value;
    }
    /**
     * Sets the surname property value. The surname property
     * @param value Value to set for the surname property.
     */
    public void setSurname(@jakarta.annotation.Nullable final String value) {
        this.surname = value;
    }
}
