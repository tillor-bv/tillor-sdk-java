package eu.tillor.sdk.generated.orgs.item.documents.item;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.ComposedTypeWrapper;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.ParseNodeHelper;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class DocumentPutRequestBody implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The customerId property
     */
    private DocumentPutRequestBodyCustomerId customerId;
    /**
     * The customFields property
     */
    private DocumentPutRequestBodyCustomFields customFields;
    /**
     * The name property
     */
    private DocumentPutRequestBodyName name;
    /**
     * The userMetadata property
     */
    private DocumentPutRequestBodyUserMetadata userMetadata;
    /**
     * Instantiates a new {@link DocumentPutRequestBody} and sets the default values.
     */
    public DocumentPutRequestBody() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link DocumentPutRequestBody}
     */
    @jakarta.annotation.Nonnull
    public static DocumentPutRequestBody createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new DocumentPutRequestBody();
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
     * Gets the customerId property value. The customerId property
     * @return a {@link DocumentPutRequestBodyCustomerId}
     */
    @jakarta.annotation.Nullable
    public DocumentPutRequestBodyCustomerId getCustomerId() {
        return this.customerId;
    }
    /**
     * Gets the customFields property value. The customFields property
     * @return a {@link DocumentPutRequestBodyCustomFields}
     */
    @jakarta.annotation.Nullable
    public DocumentPutRequestBodyCustomFields getCustomFields() {
        return this.customFields;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(4);
        deserializerMap.put("customFields", (n) -> { this.setCustomFields(n.getObjectValue(DocumentPutRequestBodyCustomFields::createFromDiscriminatorValue)); });
        deserializerMap.put("customerId", (n) -> { this.setCustomerId(n.getObjectValue(DocumentPutRequestBodyCustomerId::createFromDiscriminatorValue)); });
        deserializerMap.put("name", (n) -> { this.setName(n.getObjectValue(DocumentPutRequestBodyName::createFromDiscriminatorValue)); });
        deserializerMap.put("userMetadata", (n) -> { this.setUserMetadata(n.getObjectValue(DocumentPutRequestBodyUserMetadata::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the name property value. The name property
     * @return a {@link DocumentPutRequestBodyName}
     */
    @jakarta.annotation.Nullable
    public DocumentPutRequestBodyName getName() {
        return this.name;
    }
    /**
     * Gets the userMetadata property value. The userMetadata property
     * @return a {@link DocumentPutRequestBodyUserMetadata}
     */
    @jakarta.annotation.Nullable
    public DocumentPutRequestBodyUserMetadata getUserMetadata() {
        return this.userMetadata;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("customerId", this.getCustomerId());
        writer.writeObjectValue("customFields", this.getCustomFields());
        writer.writeObjectValue("name", this.getName());
        writer.writeObjectValue("userMetadata", this.getUserMetadata());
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
     * Sets the customerId property value. The customerId property
     * @param value Value to set for the customerId property.
     */
    public void setCustomerId(@jakarta.annotation.Nullable final DocumentPutRequestBodyCustomerId value) {
        this.customerId = value;
    }
    /**
     * Sets the customFields property value. The customFields property
     * @param value Value to set for the customFields property.
     */
    public void setCustomFields(@jakarta.annotation.Nullable final DocumentPutRequestBodyCustomFields value) {
        this.customFields = value;
    }
    /**
     * Sets the name property value. The name property
     * @param value Value to set for the name property.
     */
    public void setName(@jakarta.annotation.Nullable final DocumentPutRequestBodyName value) {
        this.name = value;
    }
    /**
     * Sets the userMetadata property value. The userMetadata property
     * @param value Value to set for the userMetadata property.
     */
    public void setUserMetadata(@jakarta.annotation.Nullable final DocumentPutRequestBodyUserMetadata value) {
        this.userMetadata = value;
    }
    /**
     * Composed type wrapper for classes {@link DocumentPutRequestBodyCustomerIdMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class DocumentPutRequestBodyCustomerId implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link DocumentPutRequestBodyCustomerIdMember1}
         */
        private DocumentPutRequestBodyCustomerIdMember1 documentPutRequestBodyCustomerIdMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link DocumentPutRequestBodyCustomerId}
         */
        @jakarta.annotation.Nonnull
        public static DocumentPutRequestBodyCustomerId createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final DocumentPutRequestBodyCustomerId result = new DocumentPutRequestBodyCustomerId();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setDocumentPutRequestBodyCustomerIdMember1(new DocumentPutRequestBodyCustomerIdMember1());
            }
            return result;
        }
        /**
         * Gets the DocumentPutRequestBody_customerIdMember1 property value. Composed type representation for type {@link DocumentPutRequestBodyCustomerIdMember1}
         * @return a {@link DocumentPutRequestBodyCustomerIdMember1}
         */
        @jakarta.annotation.Nullable
        public DocumentPutRequestBodyCustomerIdMember1 getDocumentPutRequestBodyCustomerIdMember1() {
            return this.documentPutRequestBodyCustomerIdMember1;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getDocumentPutRequestBodyCustomerIdMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getDocumentPutRequestBodyCustomerIdMember1());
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
                writer.writeObjectValue(null, this.getDocumentPutRequestBodyCustomerIdMember1());
            }
        }
        /**
         * Sets the DocumentPutRequestBody_customerIdMember1 property value. Composed type representation for type {@link DocumentPutRequestBodyCustomerIdMember1}
         * @param value Value to set for the DocumentPutRequestBody_customerIdMember1 property.
         */
        public void setDocumentPutRequestBodyCustomerIdMember1(@jakarta.annotation.Nullable final DocumentPutRequestBodyCustomerIdMember1 value) {
            this.documentPutRequestBodyCustomerIdMember1 = value;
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
     * Composed type wrapper for classes {@link DocumentPutRequestBodyNameMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class DocumentPutRequestBodyName implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link DocumentPutRequestBodyNameMember1}
         */
        private DocumentPutRequestBodyNameMember1 documentPutRequestBodyNameMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link DocumentPutRequestBodyName}
         */
        @jakarta.annotation.Nonnull
        public static DocumentPutRequestBodyName createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final DocumentPutRequestBodyName result = new DocumentPutRequestBodyName();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setDocumentPutRequestBodyNameMember1(new DocumentPutRequestBodyNameMember1());
            }
            return result;
        }
        /**
         * Gets the DocumentPutRequestBody_nameMember1 property value. Composed type representation for type {@link DocumentPutRequestBodyNameMember1}
         * @return a {@link DocumentPutRequestBodyNameMember1}
         */
        @jakarta.annotation.Nullable
        public DocumentPutRequestBodyNameMember1 getDocumentPutRequestBodyNameMember1() {
            return this.documentPutRequestBodyNameMember1;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getDocumentPutRequestBodyNameMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getDocumentPutRequestBodyNameMember1());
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
                writer.writeObjectValue(null, this.getDocumentPutRequestBodyNameMember1());
            }
        }
        /**
         * Sets the DocumentPutRequestBody_nameMember1 property value. Composed type representation for type {@link DocumentPutRequestBodyNameMember1}
         * @param value Value to set for the DocumentPutRequestBody_nameMember1 property.
         */
        public void setDocumentPutRequestBodyNameMember1(@jakarta.annotation.Nullable final DocumentPutRequestBodyNameMember1 value) {
            this.documentPutRequestBodyNameMember1 = value;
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
