package eu.tillor.sdk.generated.orgs.item.notifications.external.item;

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
public class ExternalPatchRequestBody implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The clickedAt property
     */
    private ExternalPatchRequestBodyClickedAt clickedAt;
    /**
     * The email property
     */
    private ExternalPatchRequestBodyEmail email;
    /**
     * The errorMessage property
     */
    private ExternalPatchRequestBodyErrorMessage errorMessage;
    /**
     * The name property
     */
    private String name;
    /**
     * The readAt property
     */
    private ExternalPatchRequestBodyReadAt readAt;
    /**
     * The sentAt property
     */
    private OffsetDateTime sentAt;
    /**
     * The status property
     */
    private ExternalPatchRequestBodyStatus status;
    /**
     * Instantiates a new {@link ExternalPatchRequestBody} and sets the default values.
     */
    public ExternalPatchRequestBody() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link ExternalPatchRequestBody}
     */
    @jakarta.annotation.Nonnull
    public static ExternalPatchRequestBody createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new ExternalPatchRequestBody();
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
     * Gets the clickedAt property value. The clickedAt property
     * @return a {@link ExternalPatchRequestBodyClickedAt}
     */
    @jakarta.annotation.Nullable
    public ExternalPatchRequestBodyClickedAt getClickedAt() {
        return this.clickedAt;
    }
    /**
     * Gets the email property value. The email property
     * @return a {@link ExternalPatchRequestBodyEmail}
     */
    @jakarta.annotation.Nullable
    public ExternalPatchRequestBodyEmail getEmail() {
        return this.email;
    }
    /**
     * Gets the errorMessage property value. The errorMessage property
     * @return a {@link ExternalPatchRequestBodyErrorMessage}
     */
    @jakarta.annotation.Nullable
    public ExternalPatchRequestBodyErrorMessage getErrorMessage() {
        return this.errorMessage;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(7);
        deserializerMap.put("clickedAt", (n) -> { this.setClickedAt(n.getObjectValue(ExternalPatchRequestBodyClickedAt::createFromDiscriminatorValue)); });
        deserializerMap.put("email", (n) -> { this.setEmail(n.getObjectValue(ExternalPatchRequestBodyEmail::createFromDiscriminatorValue)); });
        deserializerMap.put("errorMessage", (n) -> { this.setErrorMessage(n.getObjectValue(ExternalPatchRequestBodyErrorMessage::createFromDiscriminatorValue)); });
        deserializerMap.put("name", (n) -> { this.setName(n.getStringValue()); });
        deserializerMap.put("readAt", (n) -> { this.setReadAt(n.getObjectValue(ExternalPatchRequestBodyReadAt::createFromDiscriminatorValue)); });
        deserializerMap.put("sentAt", (n) -> { this.setSentAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("status", (n) -> { this.setStatus(n.getEnumValue(ExternalPatchRequestBodyStatus::forValue)); });
        return deserializerMap;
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
     * Gets the readAt property value. The readAt property
     * @return a {@link ExternalPatchRequestBodyReadAt}
     */
    @jakarta.annotation.Nullable
    public ExternalPatchRequestBodyReadAt getReadAt() {
        return this.readAt;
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
     * Gets the status property value. The status property
     * @return a {@link ExternalPatchRequestBodyStatus}
     */
    @jakarta.annotation.Nullable
    public ExternalPatchRequestBodyStatus getStatus() {
        return this.status;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("clickedAt", this.getClickedAt());
        writer.writeObjectValue("email", this.getEmail());
        writer.writeObjectValue("errorMessage", this.getErrorMessage());
        writer.writeStringValue("name", this.getName());
        writer.writeObjectValue("readAt", this.getReadAt());
        writer.writeOffsetDateTimeValue("sentAt", this.getSentAt());
        writer.writeEnumValue("status", this.getStatus());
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
     * Sets the clickedAt property value. The clickedAt property
     * @param value Value to set for the clickedAt property.
     */
    public void setClickedAt(@jakarta.annotation.Nullable final ExternalPatchRequestBodyClickedAt value) {
        this.clickedAt = value;
    }
    /**
     * Sets the email property value. The email property
     * @param value Value to set for the email property.
     */
    public void setEmail(@jakarta.annotation.Nullable final ExternalPatchRequestBodyEmail value) {
        this.email = value;
    }
    /**
     * Sets the errorMessage property value. The errorMessage property
     * @param value Value to set for the errorMessage property.
     */
    public void setErrorMessage(@jakarta.annotation.Nullable final ExternalPatchRequestBodyErrorMessage value) {
        this.errorMessage = value;
    }
    /**
     * Sets the name property value. The name property
     * @param value Value to set for the name property.
     */
    public void setName(@jakarta.annotation.Nullable final String value) {
        this.name = value;
    }
    /**
     * Sets the readAt property value. The readAt property
     * @param value Value to set for the readAt property.
     */
    public void setReadAt(@jakarta.annotation.Nullable final ExternalPatchRequestBodyReadAt value) {
        this.readAt = value;
    }
    /**
     * Sets the sentAt property value. The sentAt property
     * @param value Value to set for the sentAt property.
     */
    public void setSentAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.sentAt = value;
    }
    /**
     * Sets the status property value. The status property
     * @param value Value to set for the status property.
     */
    public void setStatus(@jakarta.annotation.Nullable final ExternalPatchRequestBodyStatus value) {
        this.status = value;
    }
    /**
     * Composed type wrapper for classes {@link ExternalPatchRequestBodyClickedAtMember1}, {@link OffsetDateTime}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class ExternalPatchRequestBodyClickedAt implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link OffsetDateTime}
         */
        private OffsetDateTime dateTimeOffset;
        /**
         * Composed type representation for type {@link ExternalPatchRequestBodyClickedAtMember1}
         */
        private ExternalPatchRequestBodyClickedAtMember1 externalPatchRequestBodyClickedAtMember1;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link ExternalPatchRequestBodyClickedAt}
         */
        @jakarta.annotation.Nonnull
        public static ExternalPatchRequestBodyClickedAt createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final ExternalPatchRequestBodyClickedAt result = new ExternalPatchRequestBodyClickedAt();
            if (parseNode.getOffsetDateTimeValue() != null) {
                result.setDateTimeOffset(parseNode.getOffsetDateTimeValue());
            } else {
                result.setExternalPatchRequestBodyClickedAtMember1(new ExternalPatchRequestBodyClickedAtMember1());
            }
            return result;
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
         * Gets the ExternalPatchRequestBody_clickedAtMember1 property value. Composed type representation for type {@link ExternalPatchRequestBodyClickedAtMember1}
         * @return a {@link ExternalPatchRequestBodyClickedAtMember1}
         */
        @jakarta.annotation.Nullable
        public ExternalPatchRequestBodyClickedAtMember1 getExternalPatchRequestBodyClickedAtMember1() {
            return this.externalPatchRequestBodyClickedAtMember1;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getExternalPatchRequestBodyClickedAtMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getExternalPatchRequestBodyClickedAtMember1());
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
                writer.writeObjectValue(null, this.getExternalPatchRequestBodyClickedAtMember1());
            }
        }
        /**
         * Sets the DateTimeOffset property value. Composed type representation for type {@link OffsetDateTime}
         * @param value Value to set for the DateTimeOffset property.
         */
        public void setDateTimeOffset(@jakarta.annotation.Nullable final OffsetDateTime value) {
            this.dateTimeOffset = value;
        }
        /**
         * Sets the ExternalPatchRequestBody_clickedAtMember1 property value. Composed type representation for type {@link ExternalPatchRequestBodyClickedAtMember1}
         * @param value Value to set for the ExternalPatchRequestBody_clickedAtMember1 property.
         */
        public void setExternalPatchRequestBodyClickedAtMember1(@jakarta.annotation.Nullable final ExternalPatchRequestBodyClickedAtMember1 value) {
            this.externalPatchRequestBodyClickedAtMember1 = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link ExternalPatchRequestBodyErrorMessageMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class ExternalPatchRequestBodyErrorMessage implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link ExternalPatchRequestBodyErrorMessageMember1}
         */
        private ExternalPatchRequestBodyErrorMessageMember1 externalPatchRequestBodyErrorMessageMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link ExternalPatchRequestBodyErrorMessage}
         */
        @jakarta.annotation.Nonnull
        public static ExternalPatchRequestBodyErrorMessage createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final ExternalPatchRequestBodyErrorMessage result = new ExternalPatchRequestBodyErrorMessage();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setExternalPatchRequestBodyErrorMessageMember1(new ExternalPatchRequestBodyErrorMessageMember1());
            }
            return result;
        }
        /**
         * Gets the ExternalPatchRequestBody_errorMessageMember1 property value. Composed type representation for type {@link ExternalPatchRequestBodyErrorMessageMember1}
         * @return a {@link ExternalPatchRequestBodyErrorMessageMember1}
         */
        @jakarta.annotation.Nullable
        public ExternalPatchRequestBodyErrorMessageMember1 getExternalPatchRequestBodyErrorMessageMember1() {
            return this.externalPatchRequestBodyErrorMessageMember1;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getExternalPatchRequestBodyErrorMessageMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getExternalPatchRequestBodyErrorMessageMember1());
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
                writer.writeObjectValue(null, this.getExternalPatchRequestBodyErrorMessageMember1());
            }
        }
        /**
         * Sets the ExternalPatchRequestBody_errorMessageMember1 property value. Composed type representation for type {@link ExternalPatchRequestBodyErrorMessageMember1}
         * @param value Value to set for the ExternalPatchRequestBody_errorMessageMember1 property.
         */
        public void setExternalPatchRequestBodyErrorMessageMember1(@jakarta.annotation.Nullable final ExternalPatchRequestBodyErrorMessageMember1 value) {
            this.externalPatchRequestBodyErrorMessageMember1 = value;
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
     * Composed type wrapper for classes {@link ExternalPatchRequestBodyReadAtMember1}, {@link OffsetDateTime}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class ExternalPatchRequestBodyReadAt implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link OffsetDateTime}
         */
        private OffsetDateTime dateTimeOffset;
        /**
         * Composed type representation for type {@link ExternalPatchRequestBodyReadAtMember1}
         */
        private ExternalPatchRequestBodyReadAtMember1 externalPatchRequestBodyReadAtMember1;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link ExternalPatchRequestBodyReadAt}
         */
        @jakarta.annotation.Nonnull
        public static ExternalPatchRequestBodyReadAt createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final ExternalPatchRequestBodyReadAt result = new ExternalPatchRequestBodyReadAt();
            if (parseNode.getOffsetDateTimeValue() != null) {
                result.setDateTimeOffset(parseNode.getOffsetDateTimeValue());
            } else {
                result.setExternalPatchRequestBodyReadAtMember1(new ExternalPatchRequestBodyReadAtMember1());
            }
            return result;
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
         * Gets the ExternalPatchRequestBody_readAtMember1 property value. Composed type representation for type {@link ExternalPatchRequestBodyReadAtMember1}
         * @return a {@link ExternalPatchRequestBodyReadAtMember1}
         */
        @jakarta.annotation.Nullable
        public ExternalPatchRequestBodyReadAtMember1 getExternalPatchRequestBodyReadAtMember1() {
            return this.externalPatchRequestBodyReadAtMember1;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getExternalPatchRequestBodyReadAtMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getExternalPatchRequestBodyReadAtMember1());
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
                writer.writeObjectValue(null, this.getExternalPatchRequestBodyReadAtMember1());
            }
        }
        /**
         * Sets the DateTimeOffset property value. Composed type representation for type {@link OffsetDateTime}
         * @param value Value to set for the DateTimeOffset property.
         */
        public void setDateTimeOffset(@jakarta.annotation.Nullable final OffsetDateTime value) {
            this.dateTimeOffset = value;
        }
        /**
         * Sets the ExternalPatchRequestBody_readAtMember1 property value. Composed type representation for type {@link ExternalPatchRequestBodyReadAtMember1}
         * @param value Value to set for the ExternalPatchRequestBody_readAtMember1 property.
         */
        public void setExternalPatchRequestBodyReadAtMember1(@jakarta.annotation.Nullable final ExternalPatchRequestBodyReadAtMember1 value) {
            this.externalPatchRequestBodyReadAtMember1 = value;
        }
    }
}
