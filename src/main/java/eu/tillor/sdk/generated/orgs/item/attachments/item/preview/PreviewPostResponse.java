package eu.tillor.sdk.generated.orgs.item.attachments.item.preview;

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
public class PreviewPostResponse implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The createdAt property
     */
    private OffsetDateTime createdAt;
    /**
     * The createdByName property
     */
    private PreviewPostResponseCreatedByName createdByName;
    /**
     * The kind property
     */
    private PreviewPostResponseKind kind;
    /**
     * The status property
     */
    private PreviewPostResponseStatus status;
    /**
     * Signed URL of the browser-renderable rendition
     */
    private PreviewPostResponseUrl url;
    /**
     * Instantiates a new {@link PreviewPostResponse} and sets the default values.
     */
    public PreviewPostResponse() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link PreviewPostResponse}
     */
    @jakarta.annotation.Nonnull
    public static PreviewPostResponse createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new PreviewPostResponse();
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
     * Gets the createdAt property value. The createdAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getCreatedAt() {
        return this.createdAt;
    }
    /**
     * Gets the createdByName property value. The createdByName property
     * @return a {@link PreviewPostResponseCreatedByName}
     */
    @jakarta.annotation.Nullable
    public PreviewPostResponseCreatedByName getCreatedByName() {
        return this.createdByName;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(5);
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("createdByName", (n) -> { this.setCreatedByName(n.getObjectValue(PreviewPostResponseCreatedByName::createFromDiscriminatorValue)); });
        deserializerMap.put("kind", (n) -> { this.setKind(n.getObjectValue(PreviewPostResponseKind::createFromDiscriminatorValue)); });
        deserializerMap.put("status", (n) -> { this.setStatus(n.getEnumValue(PreviewPostResponseStatus::forValue)); });
        deserializerMap.put("url", (n) -> { this.setUrl(n.getObjectValue(PreviewPostResponseUrl::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the kind property value. The kind property
     * @return a {@link PreviewPostResponseKind}
     */
    @jakarta.annotation.Nullable
    public PreviewPostResponseKind getKind() {
        return this.kind;
    }
    /**
     * Gets the status property value. The status property
     * @return a {@link PreviewPostResponseStatus}
     */
    @jakarta.annotation.Nullable
    public PreviewPostResponseStatus getStatus() {
        return this.status;
    }
    /**
     * Gets the url property value. Signed URL of the browser-renderable rendition
     * @return a {@link PreviewPostResponseUrl}
     */
    @jakarta.annotation.Nullable
    public PreviewPostResponseUrl getUrl() {
        return this.url;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeOffsetDateTimeValue("createdAt", this.getCreatedAt());
        writer.writeObjectValue("createdByName", this.getCreatedByName());
        writer.writeObjectValue("kind", this.getKind());
        writer.writeEnumValue("status", this.getStatus());
        writer.writeObjectValue("url", this.getUrl());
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
     * Sets the createdAt property value. The createdAt property
     * @param value Value to set for the createdAt property.
     */
    public void setCreatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.createdAt = value;
    }
    /**
     * Sets the createdByName property value. The createdByName property
     * @param value Value to set for the createdByName property.
     */
    public void setCreatedByName(@jakarta.annotation.Nullable final PreviewPostResponseCreatedByName value) {
        this.createdByName = value;
    }
    /**
     * Sets the kind property value. The kind property
     * @param value Value to set for the kind property.
     */
    public void setKind(@jakarta.annotation.Nullable final PreviewPostResponseKind value) {
        this.kind = value;
    }
    /**
     * Sets the status property value. The status property
     * @param value Value to set for the status property.
     */
    public void setStatus(@jakarta.annotation.Nullable final PreviewPostResponseStatus value) {
        this.status = value;
    }
    /**
     * Sets the url property value. Signed URL of the browser-renderable rendition
     * @param value Value to set for the url property.
     */
    public void setUrl(@jakarta.annotation.Nullable final PreviewPostResponseUrl value) {
        this.url = value;
    }
    /**
     * Composed type wrapper for classes {@link PreviewPostResponseCreatedByNameMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class PreviewPostResponseCreatedByName implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link PreviewPostResponseCreatedByNameMember1}
         */
        private PreviewPostResponseCreatedByNameMember1 previewPostResponseCreatedByNameMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link PreviewPostResponseCreatedByName}
         */
        @jakarta.annotation.Nonnull
        public static PreviewPostResponseCreatedByName createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final PreviewPostResponseCreatedByName result = new PreviewPostResponseCreatedByName();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setPreviewPostResponseCreatedByNameMember1(new PreviewPostResponseCreatedByNameMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getPreviewPostResponseCreatedByNameMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getPreviewPostResponseCreatedByNameMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the previewPostResponse_createdByNameMember1 property value. Composed type representation for type {@link PreviewPostResponseCreatedByNameMember1}
         * @return a {@link PreviewPostResponseCreatedByNameMember1}
         */
        @jakarta.annotation.Nullable
        public PreviewPostResponseCreatedByNameMember1 getPreviewPostResponseCreatedByNameMember1() {
            return this.previewPostResponseCreatedByNameMember1;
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
                writer.writeObjectValue(null, this.getPreviewPostResponseCreatedByNameMember1());
            }
        }
        /**
         * Sets the previewPostResponse_createdByNameMember1 property value. Composed type representation for type {@link PreviewPostResponseCreatedByNameMember1}
         * @param value Value to set for the previewPostResponse_createdByNameMember1 property.
         */
        public void setPreviewPostResponseCreatedByNameMember1(@jakarta.annotation.Nullable final PreviewPostResponseCreatedByNameMember1 value) {
            this.previewPostResponseCreatedByNameMember1 = value;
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
     * Composed type wrapper for classes {@link PreviewPostResponseKindMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class PreviewPostResponseKind implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link PreviewPostResponseKindMember1}
         */
        private PreviewPostResponseKindMember1 previewPostResponseKindMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link PreviewPostResponseKind}
         */
        @jakarta.annotation.Nonnull
        public static PreviewPostResponseKind createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final PreviewPostResponseKind result = new PreviewPostResponseKind();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setPreviewPostResponseKindMember1(new PreviewPostResponseKindMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getPreviewPostResponseKindMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getPreviewPostResponseKindMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the previewPostResponse_kindMember1 property value. Composed type representation for type {@link PreviewPostResponseKindMember1}
         * @return a {@link PreviewPostResponseKindMember1}
         */
        @jakarta.annotation.Nullable
        public PreviewPostResponseKindMember1 getPreviewPostResponseKindMember1() {
            return this.previewPostResponseKindMember1;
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
                writer.writeObjectValue(null, this.getPreviewPostResponseKindMember1());
            }
        }
        /**
         * Sets the previewPostResponse_kindMember1 property value. Composed type representation for type {@link PreviewPostResponseKindMember1}
         * @param value Value to set for the previewPostResponse_kindMember1 property.
         */
        public void setPreviewPostResponseKindMember1(@jakarta.annotation.Nullable final PreviewPostResponseKindMember1 value) {
            this.previewPostResponseKindMember1 = value;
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
     * Composed type wrapper for classes {@link PreviewPostResponseUrlMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class PreviewPostResponseUrl implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link PreviewPostResponseUrlMember1}
         */
        private PreviewPostResponseUrlMember1 previewPostResponseUrlMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link PreviewPostResponseUrl}
         */
        @jakarta.annotation.Nonnull
        public static PreviewPostResponseUrl createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final PreviewPostResponseUrl result = new PreviewPostResponseUrl();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setPreviewPostResponseUrlMember1(new PreviewPostResponseUrlMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getPreviewPostResponseUrlMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getPreviewPostResponseUrlMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the previewPostResponse_urlMember1 property value. Composed type representation for type {@link PreviewPostResponseUrlMember1}
         * @return a {@link PreviewPostResponseUrlMember1}
         */
        @jakarta.annotation.Nullable
        public PreviewPostResponseUrlMember1 getPreviewPostResponseUrlMember1() {
            return this.previewPostResponseUrlMember1;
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
                writer.writeObjectValue(null, this.getPreviewPostResponseUrlMember1());
            }
        }
        /**
         * Sets the previewPostResponse_urlMember1 property value. Composed type representation for type {@link PreviewPostResponseUrlMember1}
         * @param value Value to set for the previewPostResponse_urlMember1 property.
         */
        public void setPreviewPostResponseUrlMember1(@jakarta.annotation.Nullable final PreviewPostResponseUrlMember1 value) {
            this.previewPostResponseUrlMember1 = value;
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
