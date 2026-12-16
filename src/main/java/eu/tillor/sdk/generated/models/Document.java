package eu.tillor.sdk.generated.models;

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
public class Document implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The contentType property
     */
    private String contentType;
    /**
     * The createdAt property
     */
    private OffsetDateTime createdAt;
    /**
     * The customerId property
     */
    private String customerId;
    /**
     * The customFields property
     */
    private Object customFields;
    /**
     * The etag property
     */
    private String etag;
    /**
     * The extension property
     */
    private String extension;
    /**
     * The externalId property
     */
    private String externalId;
    /**
     * The filename property
     */
    private String filename;
    /**
     * The id property
     */
    private String id;
    /**
     * The key property
     */
    private String key;
    /**
     * The metadata property
     */
    private Object metadata;
    /**
     * The name property
     */
    private String name;
    /**
     * The previewKey property
     */
    private String previewKey;
    /**
     * The sha256 property
     */
    private String sha256;
    /**
     * The size property
     */
    private String size;
    /**
     * The source property
     */
    private String source;
    /**
     * The status property
     */
    private DocumentStatus status;
    /**
     * The storageClass property
     */
    private String storageClass;
    /**
     * The updatedAt property
     */
    private OffsetDateTime updatedAt;
    /**
     * The userMetadata property
     */
    private DocumentUserMetadata userMetadata;
    /**
     * The versionId property
     */
    private String versionId;
    /**
     * Instantiates a new {@link Document} and sets the default values.
     */
    public Document() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link Document}
     */
    @jakarta.annotation.Nonnull
    public static Document createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new Document();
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
     * Gets the contentType property value. The contentType property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getContentType() {
        return this.contentType;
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
     * Gets the customerId property value. The customerId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCustomerId() {
        return this.customerId;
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
     * Gets the etag property value. The etag property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getEtag() {
        return this.etag;
    }
    /**
     * Gets the extension property value. The extension property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getExtension() {
        return this.extension;
    }
    /**
     * Gets the externalId property value. The externalId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getExternalId() {
        return this.externalId;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(21);
        deserializerMap.put("contentType", (n) -> { this.setContentType(n.getStringValue()); });
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("customFields", (n) -> { this.setCustomFields(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        deserializerMap.put("customerId", (n) -> { this.setCustomerId(n.getStringValue()); });
        deserializerMap.put("etag", (n) -> { this.setEtag(n.getStringValue()); });
        deserializerMap.put("extension", (n) -> { this.setExtension(n.getStringValue()); });
        deserializerMap.put("externalId", (n) -> { this.setExternalId(n.getStringValue()); });
        deserializerMap.put("filename", (n) -> { this.setFilename(n.getStringValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("key", (n) -> { this.setKey(n.getStringValue()); });
        deserializerMap.put("metadata", (n) -> { this.setMetadata(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        deserializerMap.put("name", (n) -> { this.setName(n.getStringValue()); });
        deserializerMap.put("previewKey", (n) -> { this.setPreviewKey(n.getStringValue()); });
        deserializerMap.put("sha256", (n) -> { this.setSha256(n.getStringValue()); });
        deserializerMap.put("size", (n) -> { this.setSize(n.getStringValue()); });
        deserializerMap.put("source", (n) -> { this.setSource(n.getStringValue()); });
        deserializerMap.put("status", (n) -> { this.setStatus(n.getEnumValue(DocumentStatus::forValue)); });
        deserializerMap.put("storageClass", (n) -> { this.setStorageClass(n.getStringValue()); });
        deserializerMap.put("updatedAt", (n) -> { this.setUpdatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("userMetadata", (n) -> { this.setUserMetadata(n.getObjectValue(DocumentUserMetadata::createFromDiscriminatorValue)); });
        deserializerMap.put("versionId", (n) -> { this.setVersionId(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the filename property value. The filename property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getFilename() {
        return this.filename;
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
     * Gets the key property value. The key property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getKey() {
        return this.key;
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
     * Gets the name property value. The name property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getName() {
        return this.name;
    }
    /**
     * Gets the previewKey property value. The previewKey property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getPreviewKey() {
        return this.previewKey;
    }
    /**
     * Gets the sha256 property value. The sha256 property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getSha256() {
        return this.sha256;
    }
    /**
     * Gets the size property value. The size property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getSize() {
        return this.size;
    }
    /**
     * Gets the source property value. The source property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getSource() {
        return this.source;
    }
    /**
     * Gets the status property value. The status property
     * @return a {@link DocumentStatus}
     */
    @jakarta.annotation.Nullable
    public DocumentStatus getStatus() {
        return this.status;
    }
    /**
     * Gets the storageClass property value. The storageClass property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getStorageClass() {
        return this.storageClass;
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
     * Gets the userMetadata property value. The userMetadata property
     * @return a {@link DocumentUserMetadata}
     */
    @jakarta.annotation.Nullable
    public DocumentUserMetadata getUserMetadata() {
        return this.userMetadata;
    }
    /**
     * Gets the versionId property value. The versionId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getVersionId() {
        return this.versionId;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("contentType", this.getContentType());
        writer.writeOffsetDateTimeValue("createdAt", this.getCreatedAt());
        writer.writeStringValue("customerId", this.getCustomerId());
        writer.writeObjectValue("customFields", eu.tillor.sdk.internal.Json.toNode(this.getCustomFields()));
        writer.writeStringValue("etag", this.getEtag());
        writer.writeStringValue("extension", this.getExtension());
        writer.writeStringValue("externalId", this.getExternalId());
        writer.writeStringValue("filename", this.getFilename());
        writer.writeStringValue("id", this.getId());
        writer.writeStringValue("key", this.getKey());
        writer.writeObjectValue("metadata", eu.tillor.sdk.internal.Json.toNode(this.getMetadata()));
        writer.writeStringValue("name", this.getName());
        writer.writeStringValue("previewKey", this.getPreviewKey());
        writer.writeStringValue("sha256", this.getSha256());
        writer.writeStringValue("size", this.getSize());
        writer.writeStringValue("source", this.getSource());
        writer.writeEnumValue("status", this.getStatus());
        writer.writeStringValue("storageClass", this.getStorageClass());
        writer.writeOffsetDateTimeValue("updatedAt", this.getUpdatedAt());
        writer.writeObjectValue("userMetadata", this.getUserMetadata());
        writer.writeStringValue("versionId", this.getVersionId());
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
     * Sets the contentType property value. The contentType property
     * @param value Value to set for the contentType property.
     */
    public void setContentType(@jakarta.annotation.Nullable final String value) {
        this.contentType = value;
    }
    /**
     * Sets the createdAt property value. The createdAt property
     * @param value Value to set for the createdAt property.
     */
    public void setCreatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.createdAt = value;
    }
    /**
     * Sets the customerId property value. The customerId property
     * @param value Value to set for the customerId property.
     */
    public void setCustomerId(@jakarta.annotation.Nullable final String value) {
        this.customerId = value;
    }
    /**
     * Sets the customFields property value. The customFields property
     * @param value Value to set for the customFields property.
     */
    public void setCustomFields(@jakarta.annotation.Nullable final Object value) {
        this.customFields = value;
    }
    /**
     * Sets the etag property value. The etag property
     * @param value Value to set for the etag property.
     */
    public void setEtag(@jakarta.annotation.Nullable final String value) {
        this.etag = value;
    }
    /**
     * Sets the extension property value. The extension property
     * @param value Value to set for the extension property.
     */
    public void setExtension(@jakarta.annotation.Nullable final String value) {
        this.extension = value;
    }
    /**
     * Sets the externalId property value. The externalId property
     * @param value Value to set for the externalId property.
     */
    public void setExternalId(@jakarta.annotation.Nullable final String value) {
        this.externalId = value;
    }
    /**
     * Sets the filename property value. The filename property
     * @param value Value to set for the filename property.
     */
    public void setFilename(@jakarta.annotation.Nullable final String value) {
        this.filename = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the key property value. The key property
     * @param value Value to set for the key property.
     */
    public void setKey(@jakarta.annotation.Nullable final String value) {
        this.key = value;
    }
    /**
     * Sets the metadata property value. The metadata property
     * @param value Value to set for the metadata property.
     */
    public void setMetadata(@jakarta.annotation.Nullable final Object value) {
        this.metadata = value;
    }
    /**
     * Sets the name property value. The name property
     * @param value Value to set for the name property.
     */
    public void setName(@jakarta.annotation.Nullable final String value) {
        this.name = value;
    }
    /**
     * Sets the previewKey property value. The previewKey property
     * @param value Value to set for the previewKey property.
     */
    public void setPreviewKey(@jakarta.annotation.Nullable final String value) {
        this.previewKey = value;
    }
    /**
     * Sets the sha256 property value. The sha256 property
     * @param value Value to set for the sha256 property.
     */
    public void setSha256(@jakarta.annotation.Nullable final String value) {
        this.sha256 = value;
    }
    /**
     * Sets the size property value. The size property
     * @param value Value to set for the size property.
     */
    public void setSize(@jakarta.annotation.Nullable final String value) {
        this.size = value;
    }
    /**
     * Sets the source property value. The source property
     * @param value Value to set for the source property.
     */
    public void setSource(@jakarta.annotation.Nullable final String value) {
        this.source = value;
    }
    /**
     * Sets the status property value. The status property
     * @param value Value to set for the status property.
     */
    public void setStatus(@jakarta.annotation.Nullable final DocumentStatus value) {
        this.status = value;
    }
    /**
     * Sets the storageClass property value. The storageClass property
     * @param value Value to set for the storageClass property.
     */
    public void setStorageClass(@jakarta.annotation.Nullable final String value) {
        this.storageClass = value;
    }
    /**
     * Sets the updatedAt property value. The updatedAt property
     * @param value Value to set for the updatedAt property.
     */
    public void setUpdatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.updatedAt = value;
    }
    /**
     * Sets the userMetadata property value. The userMetadata property
     * @param value Value to set for the userMetadata property.
     */
    public void setUserMetadata(@jakarta.annotation.Nullable final DocumentUserMetadata value) {
        this.userMetadata = value;
    }
    /**
     * Sets the versionId property value. The versionId property
     * @param value Value to set for the versionId property.
     */
    public void setVersionId(@jakarta.annotation.Nullable final String value) {
        this.versionId = value;
    }
    /**
     * Composed type wrapper for classes {@link DocumentUserMetadataMember1}, {@link DocumentUserMetadataMember2}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class DocumentUserMetadata implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link DocumentUserMetadataMember1}
         */
        private DocumentUserMetadataMember1 documentUserMetadataMember1;
        /**
         * Composed type representation for type {@link DocumentUserMetadataMember2}
         */
        private DocumentUserMetadataMember2 documentUserMetadataMember2;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link DocumentUserMetadata}
         */
        @jakarta.annotation.Nonnull
        public static DocumentUserMetadata createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final DocumentUserMetadata result = new DocumentUserMetadata();
            result.setDocumentUserMetadataMember1(new DocumentUserMetadataMember1());
            result.setDocumentUserMetadataMember2(new DocumentUserMetadataMember2());
            return result;
        }
        /**
         * Gets the Document_userMetadataMember1 property value. Composed type representation for type {@link DocumentUserMetadataMember1}
         * @return a {@link DocumentUserMetadataMember1}
         */
        @jakarta.annotation.Nullable
        public DocumentUserMetadataMember1 getDocumentUserMetadataMember1() {
            return this.documentUserMetadataMember1;
        }
        /**
         * Gets the Document_userMetadataMember2 property value. Composed type representation for type {@link DocumentUserMetadataMember2}
         * @return a {@link DocumentUserMetadataMember2}
         */
        @jakarta.annotation.Nullable
        public DocumentUserMetadataMember2 getDocumentUserMetadataMember2() {
            return this.documentUserMetadataMember2;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getDocumentUserMetadataMember1() != null || this.getDocumentUserMetadataMember2() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getDocumentUserMetadataMember1(), this.getDocumentUserMetadataMember2());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getDocumentUserMetadataMember1(), this.getDocumentUserMetadataMember2());
        }
        /**
         * Sets the Document_userMetadataMember1 property value. Composed type representation for type {@link DocumentUserMetadataMember1}
         * @param value Value to set for the Document_userMetadataMember1 property.
         */
        public void setDocumentUserMetadataMember1(@jakarta.annotation.Nullable final DocumentUserMetadataMember1 value) {
            this.documentUserMetadataMember1 = value;
        }
        /**
         * Sets the Document_userMetadataMember2 property value. Composed type representation for type {@link DocumentUserMetadataMember2}
         * @param value Value to set for the Document_userMetadataMember2 property.
         */
        public void setDocumentUserMetadataMember2(@jakarta.annotation.Nullable final DocumentUserMetadataMember2 value) {
            this.documentUserMetadataMember2 = value;
        }
    }
}
