package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class SignatureRequestWithRelations implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * Only in the response when the request has `include=auditLogs`.
     */
    private java.util.List<AuditLog> auditLogs;
    /**
     * The completedAt property
     */
    private OffsetDateTime completedAt;
    /**
     * The createdAt property
     */
    private OffsetDateTime createdAt;
    /**
     * The createdById property
     */
    private String createdById;
    /**
     * Only in the response when the request has `include=customer`.
     */
    private SignatureRequestWithRelationsCustomer customer;
    /**
     * The customerId property
     */
    private String customerId;
    /**
     * Only in the response when the request has `include=eventLogs`.
     */
    private java.util.List<EventLog> eventLogs;
    /**
     * The expiresAt property
     */
    private OffsetDateTime expiresAt;
    /**
     * Only in the response when the request has `include=fields`.
     */
    private java.util.List<SignatureField> fields;
    /**
     * The id property
     */
    private String id;
    /**
     * The message property
     */
    private String message;
    /**
     * The pageCount property
     */
    private Double pageCount;
    /**
     * The reminderAfterDays property
     */
    private Double reminderAfterDays;
    /**
     * The sealFingerprint property
     */
    private String sealFingerprint;
    /**
     * The sentAt property
     */
    private OffsetDateTime sentAt;
    /**
     * Only in the response when the request has `include=signedDocument`.
     */
    private SignatureRequestWithRelationsSignedDocument signedDocument;
    /**
     * The signedDocumentId property
     */
    private String signedDocumentId;
    /**
     * The signedSha256 property
     */
    private String signedSha256;
    /**
     * Only in the response when the request has `include=signers`.
     */
    private java.util.List<SignatureRequestSigner> signers;
    /**
     * Only in the response when the request has `include=sourceDocument`.
     */
    private SignatureRequestWithRelationsSourceDocument sourceDocument;
    /**
     * The sourceDocumentId property
     */
    private String sourceDocumentId;
    /**
     * The sourceKey property
     */
    private String sourceKey;
    /**
     * The sourceSha256 property
     */
    private String sourceSha256;
    /**
     * The stampedSha256 property
     */
    private String stampedSha256;
    /**
     * The status property
     */
    private SignatureRequestWithRelationsStatus status;
    /**
     * The timestampAuthority property
     */
    private String timestampAuthority;
    /**
     * The timestampedAt property
     */
    private OffsetDateTime timestampedAt;
    /**
     * The title property
     */
    private String title;
    /**
     * The updatedAt property
     */
    private OffsetDateTime updatedAt;
    /**
     * Instantiates a new {@link SignatureRequestWithRelations} and sets the default values.
     */
    public SignatureRequestWithRelations() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link SignatureRequestWithRelations}
     */
    @jakarta.annotation.Nonnull
    public static SignatureRequestWithRelations createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new SignatureRequestWithRelations();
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
     * Gets the completedAt property value. The completedAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getCompletedAt() {
        return this.completedAt;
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
     * Gets the createdById property value. The createdById property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCreatedById() {
        return this.createdById;
    }
    /**
     * Gets the customer property value. Only in the response when the request has `include=customer`.
     * @return a {@link SignatureRequestWithRelationsCustomer}
     */
    @jakarta.annotation.Nullable
    public SignatureRequestWithRelationsCustomer getCustomer() {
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
     * Gets the eventLogs property value. Only in the response when the request has `include=eventLogs`.
     * @return a {@link java.util.List<EventLog>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<EventLog> getEventLogs() {
        return this.eventLogs;
    }
    /**
     * Gets the expiresAt property value. The expiresAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getExpiresAt() {
        return this.expiresAt;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(29);
        deserializerMap.put("auditLogs", (n) -> { this.setAuditLogs(n.getCollectionOfObjectValues(AuditLog::createFromDiscriminatorValue)); });
        deserializerMap.put("completedAt", (n) -> { this.setCompletedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("createdById", (n) -> { this.setCreatedById(n.getStringValue()); });
        deserializerMap.put("customer", (n) -> { this.setCustomer(n.getObjectValue(SignatureRequestWithRelationsCustomer::createFromDiscriminatorValue)); });
        deserializerMap.put("customerId", (n) -> { this.setCustomerId(n.getStringValue()); });
        deserializerMap.put("eventLogs", (n) -> { this.setEventLogs(n.getCollectionOfObjectValues(EventLog::createFromDiscriminatorValue)); });
        deserializerMap.put("expiresAt", (n) -> { this.setExpiresAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("fields", (n) -> { this.setFields(n.getCollectionOfObjectValues(SignatureField::createFromDiscriminatorValue)); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("message", (n) -> { this.setMessage(n.getStringValue()); });
        deserializerMap.put("pageCount", (n) -> { this.setPageCount(n.getDoubleValue()); });
        deserializerMap.put("reminderAfterDays", (n) -> { this.setReminderAfterDays(n.getDoubleValue()); });
        deserializerMap.put("sealFingerprint", (n) -> { this.setSealFingerprint(n.getStringValue()); });
        deserializerMap.put("sentAt", (n) -> { this.setSentAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("signedDocument", (n) -> { this.setSignedDocument(n.getObjectValue(SignatureRequestWithRelationsSignedDocument::createFromDiscriminatorValue)); });
        deserializerMap.put("signedDocumentId", (n) -> { this.setSignedDocumentId(n.getStringValue()); });
        deserializerMap.put("signedSha256", (n) -> { this.setSignedSha256(n.getStringValue()); });
        deserializerMap.put("signers", (n) -> { this.setSigners(n.getCollectionOfObjectValues(SignatureRequestSigner::createFromDiscriminatorValue)); });
        deserializerMap.put("sourceDocument", (n) -> { this.setSourceDocument(n.getObjectValue(SignatureRequestWithRelationsSourceDocument::createFromDiscriminatorValue)); });
        deserializerMap.put("sourceDocumentId", (n) -> { this.setSourceDocumentId(n.getStringValue()); });
        deserializerMap.put("sourceKey", (n) -> { this.setSourceKey(n.getStringValue()); });
        deserializerMap.put("sourceSha256", (n) -> { this.setSourceSha256(n.getStringValue()); });
        deserializerMap.put("stampedSha256", (n) -> { this.setStampedSha256(n.getStringValue()); });
        deserializerMap.put("status", (n) -> { this.setStatus(n.getEnumValue(SignatureRequestWithRelationsStatus::forValue)); });
        deserializerMap.put("timestampAuthority", (n) -> { this.setTimestampAuthority(n.getStringValue()); });
        deserializerMap.put("timestampedAt", (n) -> { this.setTimestampedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("title", (n) -> { this.setTitle(n.getStringValue()); });
        deserializerMap.put("updatedAt", (n) -> { this.setUpdatedAt(n.getOffsetDateTimeValue()); });
        return deserializerMap;
    }
    /**
     * Gets the fields property value. Only in the response when the request has `include=fields`.
     * @return a {@link java.util.List<SignatureField>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<SignatureField> getFields() {
        return this.fields;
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
     * Gets the message property value. The message property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getMessage() {
        return this.message;
    }
    /**
     * Gets the pageCount property value. The pageCount property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getPageCount() {
        return this.pageCount;
    }
    /**
     * Gets the reminderAfterDays property value. The reminderAfterDays property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getReminderAfterDays() {
        return this.reminderAfterDays;
    }
    /**
     * Gets the sealFingerprint property value. The sealFingerprint property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getSealFingerprint() {
        return this.sealFingerprint;
    }
    /**
     * Gets the sentAt property value. The sentAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getSentAt() {
        return this.sentAt;
    }
    /**
     * Gets the signedDocument property value. Only in the response when the request has `include=signedDocument`.
     * @return a {@link SignatureRequestWithRelationsSignedDocument}
     */
    @jakarta.annotation.Nullable
    public SignatureRequestWithRelationsSignedDocument getSignedDocument() {
        return this.signedDocument;
    }
    /**
     * Gets the signedDocumentId property value. The signedDocumentId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getSignedDocumentId() {
        return this.signedDocumentId;
    }
    /**
     * Gets the signedSha256 property value. The signedSha256 property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getSignedSha256() {
        return this.signedSha256;
    }
    /**
     * Gets the signers property value. Only in the response when the request has `include=signers`.
     * @return a {@link java.util.List<SignatureRequestSigner>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<SignatureRequestSigner> getSigners() {
        return this.signers;
    }
    /**
     * Gets the sourceDocument property value. Only in the response when the request has `include=sourceDocument`.
     * @return a {@link SignatureRequestWithRelationsSourceDocument}
     */
    @jakarta.annotation.Nullable
    public SignatureRequestWithRelationsSourceDocument getSourceDocument() {
        return this.sourceDocument;
    }
    /**
     * Gets the sourceDocumentId property value. The sourceDocumentId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getSourceDocumentId() {
        return this.sourceDocumentId;
    }
    /**
     * Gets the sourceKey property value. The sourceKey property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getSourceKey() {
        return this.sourceKey;
    }
    /**
     * Gets the sourceSha256 property value. The sourceSha256 property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getSourceSha256() {
        return this.sourceSha256;
    }
    /**
     * Gets the stampedSha256 property value. The stampedSha256 property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getStampedSha256() {
        return this.stampedSha256;
    }
    /**
     * Gets the status property value. The status property
     * @return a {@link SignatureRequestWithRelationsStatus}
     */
    @jakarta.annotation.Nullable
    public SignatureRequestWithRelationsStatus getStatus() {
        return this.status;
    }
    /**
     * Gets the timestampAuthority property value. The timestampAuthority property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getTimestampAuthority() {
        return this.timestampAuthority;
    }
    /**
     * Gets the timestampedAt property value. The timestampedAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getTimestampedAt() {
        return this.timestampedAt;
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
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeCollectionOfObjectValues("auditLogs", this.getAuditLogs());
        writer.writeOffsetDateTimeValue("completedAt", this.getCompletedAt());
        writer.writeOffsetDateTimeValue("createdAt", this.getCreatedAt());
        writer.writeStringValue("createdById", this.getCreatedById());
        writer.writeObjectValue("customer", this.getCustomer());
        writer.writeStringValue("customerId", this.getCustomerId());
        writer.writeCollectionOfObjectValues("eventLogs", this.getEventLogs());
        writer.writeOffsetDateTimeValue("expiresAt", this.getExpiresAt());
        writer.writeCollectionOfObjectValues("fields", this.getFields());
        writer.writeStringValue("id", this.getId());
        writer.writeStringValue("message", this.getMessage());
        writer.writeDoubleValue("pageCount", this.getPageCount());
        writer.writeDoubleValue("reminderAfterDays", this.getReminderAfterDays());
        writer.writeStringValue("sealFingerprint", this.getSealFingerprint());
        writer.writeOffsetDateTimeValue("sentAt", this.getSentAt());
        writer.writeObjectValue("signedDocument", this.getSignedDocument());
        writer.writeStringValue("signedDocumentId", this.getSignedDocumentId());
        writer.writeStringValue("signedSha256", this.getSignedSha256());
        writer.writeCollectionOfObjectValues("signers", this.getSigners());
        writer.writeObjectValue("sourceDocument", this.getSourceDocument());
        writer.writeStringValue("sourceDocumentId", this.getSourceDocumentId());
        writer.writeStringValue("sourceKey", this.getSourceKey());
        writer.writeStringValue("sourceSha256", this.getSourceSha256());
        writer.writeStringValue("stampedSha256", this.getStampedSha256());
        writer.writeEnumValue("status", this.getStatus());
        writer.writeStringValue("timestampAuthority", this.getTimestampAuthority());
        writer.writeOffsetDateTimeValue("timestampedAt", this.getTimestampedAt());
        writer.writeStringValue("title", this.getTitle());
        writer.writeOffsetDateTimeValue("updatedAt", this.getUpdatedAt());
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
     * Sets the completedAt property value. The completedAt property
     * @param value Value to set for the completedAt property.
     */
    public void setCompletedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.completedAt = value;
    }
    /**
     * Sets the createdAt property value. The createdAt property
     * @param value Value to set for the createdAt property.
     */
    public void setCreatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.createdAt = value;
    }
    /**
     * Sets the createdById property value. The createdById property
     * @param value Value to set for the createdById property.
     */
    public void setCreatedById(@jakarta.annotation.Nullable final String value) {
        this.createdById = value;
    }
    /**
     * Sets the customer property value. Only in the response when the request has `include=customer`.
     * @param value Value to set for the customer property.
     */
    public void setCustomer(@jakarta.annotation.Nullable final SignatureRequestWithRelationsCustomer value) {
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
     * Sets the eventLogs property value. Only in the response when the request has `include=eventLogs`.
     * @param value Value to set for the eventLogs property.
     */
    public void setEventLogs(@jakarta.annotation.Nullable final java.util.List<EventLog> value) {
        this.eventLogs = value;
    }
    /**
     * Sets the expiresAt property value. The expiresAt property
     * @param value Value to set for the expiresAt property.
     */
    public void setExpiresAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.expiresAt = value;
    }
    /**
     * Sets the fields property value. Only in the response when the request has `include=fields`.
     * @param value Value to set for the fields property.
     */
    public void setFields(@jakarta.annotation.Nullable final java.util.List<SignatureField> value) {
        this.fields = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the message property value. The message property
     * @param value Value to set for the message property.
     */
    public void setMessage(@jakarta.annotation.Nullable final String value) {
        this.message = value;
    }
    /**
     * Sets the pageCount property value. The pageCount property
     * @param value Value to set for the pageCount property.
     */
    public void setPageCount(@jakarta.annotation.Nullable final Double value) {
        this.pageCount = value;
    }
    /**
     * Sets the reminderAfterDays property value. The reminderAfterDays property
     * @param value Value to set for the reminderAfterDays property.
     */
    public void setReminderAfterDays(@jakarta.annotation.Nullable final Double value) {
        this.reminderAfterDays = value;
    }
    /**
     * Sets the sealFingerprint property value. The sealFingerprint property
     * @param value Value to set for the sealFingerprint property.
     */
    public void setSealFingerprint(@jakarta.annotation.Nullable final String value) {
        this.sealFingerprint = value;
    }
    /**
     * Sets the sentAt property value. The sentAt property
     * @param value Value to set for the sentAt property.
     */
    public void setSentAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.sentAt = value;
    }
    /**
     * Sets the signedDocument property value. Only in the response when the request has `include=signedDocument`.
     * @param value Value to set for the signedDocument property.
     */
    public void setSignedDocument(@jakarta.annotation.Nullable final SignatureRequestWithRelationsSignedDocument value) {
        this.signedDocument = value;
    }
    /**
     * Sets the signedDocumentId property value. The signedDocumentId property
     * @param value Value to set for the signedDocumentId property.
     */
    public void setSignedDocumentId(@jakarta.annotation.Nullable final String value) {
        this.signedDocumentId = value;
    }
    /**
     * Sets the signedSha256 property value. The signedSha256 property
     * @param value Value to set for the signedSha256 property.
     */
    public void setSignedSha256(@jakarta.annotation.Nullable final String value) {
        this.signedSha256 = value;
    }
    /**
     * Sets the signers property value. Only in the response when the request has `include=signers`.
     * @param value Value to set for the signers property.
     */
    public void setSigners(@jakarta.annotation.Nullable final java.util.List<SignatureRequestSigner> value) {
        this.signers = value;
    }
    /**
     * Sets the sourceDocument property value. Only in the response when the request has `include=sourceDocument`.
     * @param value Value to set for the sourceDocument property.
     */
    public void setSourceDocument(@jakarta.annotation.Nullable final SignatureRequestWithRelationsSourceDocument value) {
        this.sourceDocument = value;
    }
    /**
     * Sets the sourceDocumentId property value. The sourceDocumentId property
     * @param value Value to set for the sourceDocumentId property.
     */
    public void setSourceDocumentId(@jakarta.annotation.Nullable final String value) {
        this.sourceDocumentId = value;
    }
    /**
     * Sets the sourceKey property value. The sourceKey property
     * @param value Value to set for the sourceKey property.
     */
    public void setSourceKey(@jakarta.annotation.Nullable final String value) {
        this.sourceKey = value;
    }
    /**
     * Sets the sourceSha256 property value. The sourceSha256 property
     * @param value Value to set for the sourceSha256 property.
     */
    public void setSourceSha256(@jakarta.annotation.Nullable final String value) {
        this.sourceSha256 = value;
    }
    /**
     * Sets the stampedSha256 property value. The stampedSha256 property
     * @param value Value to set for the stampedSha256 property.
     */
    public void setStampedSha256(@jakarta.annotation.Nullable final String value) {
        this.stampedSha256 = value;
    }
    /**
     * Sets the status property value. The status property
     * @param value Value to set for the status property.
     */
    public void setStatus(@jakarta.annotation.Nullable final SignatureRequestWithRelationsStatus value) {
        this.status = value;
    }
    /**
     * Sets the timestampAuthority property value. The timestampAuthority property
     * @param value Value to set for the timestampAuthority property.
     */
    public void setTimestampAuthority(@jakarta.annotation.Nullable final String value) {
        this.timestampAuthority = value;
    }
    /**
     * Sets the timestampedAt property value. The timestampedAt property
     * @param value Value to set for the timestampedAt property.
     */
    public void setTimestampedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.timestampedAt = value;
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
}
