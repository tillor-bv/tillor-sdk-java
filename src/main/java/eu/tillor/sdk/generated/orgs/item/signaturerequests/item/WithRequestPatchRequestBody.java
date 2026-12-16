package eu.tillor.sdk.generated.orgs.item.signaturerequests.item;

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
public class WithRequestPatchRequestBody implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The expiresAt property
     */
    private OffsetDateTime expiresAt;
    /**
     * The fields property
     */
    private java.util.List<WithRequestPatchRequestBodyFields> fields;
    /**
     * The message property
     */
    private WithRequestPatchRequestBodyMessage message;
    /**
     * The reminderAfterDays property
     */
    private Integer reminderAfterDays;
    /**
     * The signers property
     */
    private java.util.List<WithRequestPatchRequestBodySigners> signers;
    /**
     * The title property
     */
    private String title;
    /**
     * Instantiates a new {@link WithRequestPatchRequestBody} and sets the default values.
     */
    public WithRequestPatchRequestBody() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link WithRequestPatchRequestBody}
     */
    @jakarta.annotation.Nonnull
    public static WithRequestPatchRequestBody createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new WithRequestPatchRequestBody();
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(6);
        deserializerMap.put("expiresAt", (n) -> { this.setExpiresAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("fields", (n) -> { this.setFields(n.getCollectionOfObjectValues(WithRequestPatchRequestBodyFields::createFromDiscriminatorValue)); });
        deserializerMap.put("message", (n) -> { this.setMessage(n.getObjectValue(WithRequestPatchRequestBodyMessage::createFromDiscriminatorValue)); });
        deserializerMap.put("reminderAfterDays", (n) -> { this.setReminderAfterDays(n.getIntegerValue()); });
        deserializerMap.put("signers", (n) -> { this.setSigners(n.getCollectionOfObjectValues(WithRequestPatchRequestBodySigners::createFromDiscriminatorValue)); });
        deserializerMap.put("title", (n) -> { this.setTitle(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the fields property value. The fields property
     * @return a {@link java.util.List<WithRequestPatchRequestBodyFields>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<WithRequestPatchRequestBodyFields> getFields() {
        return this.fields;
    }
    /**
     * Gets the message property value. The message property
     * @return a {@link WithRequestPatchRequestBodyMessage}
     */
    @jakarta.annotation.Nullable
    public WithRequestPatchRequestBodyMessage getMessage() {
        return this.message;
    }
    /**
     * Gets the reminderAfterDays property value. The reminderAfterDays property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getReminderAfterDays() {
        return this.reminderAfterDays;
    }
    /**
     * Gets the signers property value. The signers property
     * @return a {@link java.util.List<WithRequestPatchRequestBodySigners>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<WithRequestPatchRequestBodySigners> getSigners() {
        return this.signers;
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
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeOffsetDateTimeValue("expiresAt", this.getExpiresAt());
        writer.writeCollectionOfObjectValues("fields", this.getFields());
        writer.writeObjectValue("message", this.getMessage());
        writer.writeIntegerValue("reminderAfterDays", this.getReminderAfterDays());
        writer.writeCollectionOfObjectValues("signers", this.getSigners());
        writer.writeStringValue("title", this.getTitle());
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
     * Sets the expiresAt property value. The expiresAt property
     * @param value Value to set for the expiresAt property.
     */
    public void setExpiresAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.expiresAt = value;
    }
    /**
     * Sets the fields property value. The fields property
     * @param value Value to set for the fields property.
     */
    public void setFields(@jakarta.annotation.Nullable final java.util.List<WithRequestPatchRequestBodyFields> value) {
        this.fields = value;
    }
    /**
     * Sets the message property value. The message property
     * @param value Value to set for the message property.
     */
    public void setMessage(@jakarta.annotation.Nullable final WithRequestPatchRequestBodyMessage value) {
        this.message = value;
    }
    /**
     * Sets the reminderAfterDays property value. The reminderAfterDays property
     * @param value Value to set for the reminderAfterDays property.
     */
    public void setReminderAfterDays(@jakarta.annotation.Nullable final Integer value) {
        this.reminderAfterDays = value;
    }
    /**
     * Sets the signers property value. The signers property
     * @param value Value to set for the signers property.
     */
    public void setSigners(@jakarta.annotation.Nullable final java.util.List<WithRequestPatchRequestBodySigners> value) {
        this.signers = value;
    }
    /**
     * Sets the title property value. The title property
     * @param value Value to set for the title property.
     */
    public void setTitle(@jakarta.annotation.Nullable final String value) {
        this.title = value;
    }
    /**
     * Composed type wrapper for classes {@link String}, {@link WithRequestPatchRequestBodyMessageMember1}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class WithRequestPatchRequestBodyMessage implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Composed type representation for type {@link WithRequestPatchRequestBodyMessageMember1}
         */
        private WithRequestPatchRequestBodyMessageMember1 withRequestPatchRequestBodyMessageMember1;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link WithRequestPatchRequestBodyMessage}
         */
        @jakarta.annotation.Nonnull
        public static WithRequestPatchRequestBodyMessage createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final WithRequestPatchRequestBodyMessage result = new WithRequestPatchRequestBodyMessage();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setWithRequestPatchRequestBodyMessageMember1(new WithRequestPatchRequestBodyMessageMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getWithRequestPatchRequestBodyMessageMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getWithRequestPatchRequestBodyMessageMember1());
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
         * Gets the WithRequestPatchRequestBody_messageMember1 property value. Composed type representation for type {@link WithRequestPatchRequestBodyMessageMember1}
         * @return a {@link WithRequestPatchRequestBodyMessageMember1}
         */
        @jakarta.annotation.Nullable
        public WithRequestPatchRequestBodyMessageMember1 getWithRequestPatchRequestBodyMessageMember1() {
            return this.withRequestPatchRequestBodyMessageMember1;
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
                writer.writeObjectValue(null, this.getWithRequestPatchRequestBodyMessageMember1());
            }
        }
        /**
         * Sets the string property value. Composed type representation for type {@link String}
         * @param value Value to set for the string property.
         */
        public void setString(@jakarta.annotation.Nullable final String value) {
            this.string = value;
        }
        /**
         * Sets the WithRequestPatchRequestBody_messageMember1 property value. Composed type representation for type {@link WithRequestPatchRequestBodyMessageMember1}
         * @param value Value to set for the WithRequestPatchRequestBody_messageMember1 property.
         */
        public void setWithRequestPatchRequestBodyMessageMember1(@jakarta.annotation.Nullable final WithRequestPatchRequestBodyMessageMember1 value) {
            this.withRequestPatchRequestBodyMessageMember1 = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link WithRequestPatchRequestBodySignersMember1}, {@link WithRequestPatchRequestBodySignersMember2}, {@link WithRequestPatchRequestBodySignersMember3}, {@link WithRequestPatchRequestBodySignersMember4}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class WithRequestPatchRequestBodySigners implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link WithRequestPatchRequestBodySignersMember1}
         */
        private WithRequestPatchRequestBodySignersMember1 withRequestPatchRequestBodySignersMember1;
        /**
         * Composed type representation for type {@link WithRequestPatchRequestBodySignersMember2}
         */
        private WithRequestPatchRequestBodySignersMember2 withRequestPatchRequestBodySignersMember2;
        /**
         * Composed type representation for type {@link WithRequestPatchRequestBodySignersMember3}
         */
        private WithRequestPatchRequestBodySignersMember3 withRequestPatchRequestBodySignersMember3;
        /**
         * Composed type representation for type {@link WithRequestPatchRequestBodySignersMember4}
         */
        private WithRequestPatchRequestBodySignersMember4 withRequestPatchRequestBodySignersMember4;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link WithRequestPatchRequestBodySigners}
         */
        @jakarta.annotation.Nonnull
        public static WithRequestPatchRequestBodySigners createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final WithRequestPatchRequestBodySigners result = new WithRequestPatchRequestBodySigners();
            result.setWithRequestPatchRequestBodySignersMember1(new WithRequestPatchRequestBodySignersMember1());
            result.setWithRequestPatchRequestBodySignersMember2(new WithRequestPatchRequestBodySignersMember2());
            result.setWithRequestPatchRequestBodySignersMember3(new WithRequestPatchRequestBodySignersMember3());
            result.setWithRequestPatchRequestBodySignersMember4(new WithRequestPatchRequestBodySignersMember4());
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getWithRequestPatchRequestBodySignersMember1() != null || this.getWithRequestPatchRequestBodySignersMember2() != null || this.getWithRequestPatchRequestBodySignersMember3() != null || this.getWithRequestPatchRequestBodySignersMember4() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getWithRequestPatchRequestBodySignersMember1(), this.getWithRequestPatchRequestBodySignersMember2(), this.getWithRequestPatchRequestBodySignersMember3(), this.getWithRequestPatchRequestBodySignersMember4());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the WithRequestPatchRequestBody_signersMember1 property value. Composed type representation for type {@link WithRequestPatchRequestBodySignersMember1}
         * @return a {@link WithRequestPatchRequestBodySignersMember1}
         */
        @jakarta.annotation.Nullable
        public WithRequestPatchRequestBodySignersMember1 getWithRequestPatchRequestBodySignersMember1() {
            return this.withRequestPatchRequestBodySignersMember1;
        }
        /**
         * Gets the WithRequestPatchRequestBody_signersMember2 property value. Composed type representation for type {@link WithRequestPatchRequestBodySignersMember2}
         * @return a {@link WithRequestPatchRequestBodySignersMember2}
         */
        @jakarta.annotation.Nullable
        public WithRequestPatchRequestBodySignersMember2 getWithRequestPatchRequestBodySignersMember2() {
            return this.withRequestPatchRequestBodySignersMember2;
        }
        /**
         * Gets the WithRequestPatchRequestBody_signersMember3 property value. Composed type representation for type {@link WithRequestPatchRequestBodySignersMember3}
         * @return a {@link WithRequestPatchRequestBodySignersMember3}
         */
        @jakarta.annotation.Nullable
        public WithRequestPatchRequestBodySignersMember3 getWithRequestPatchRequestBodySignersMember3() {
            return this.withRequestPatchRequestBodySignersMember3;
        }
        /**
         * Gets the WithRequestPatchRequestBody_signersMember4 property value. Composed type representation for type {@link WithRequestPatchRequestBodySignersMember4}
         * @return a {@link WithRequestPatchRequestBodySignersMember4}
         */
        @jakarta.annotation.Nullable
        public WithRequestPatchRequestBodySignersMember4 getWithRequestPatchRequestBodySignersMember4() {
            return this.withRequestPatchRequestBodySignersMember4;
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getWithRequestPatchRequestBodySignersMember1(), this.getWithRequestPatchRequestBodySignersMember2(), this.getWithRequestPatchRequestBodySignersMember3(), this.getWithRequestPatchRequestBodySignersMember4());
        }
        /**
         * Sets the WithRequestPatchRequestBody_signersMember1 property value. Composed type representation for type {@link WithRequestPatchRequestBodySignersMember1}
         * @param value Value to set for the WithRequestPatchRequestBody_signersMember1 property.
         */
        public void setWithRequestPatchRequestBodySignersMember1(@jakarta.annotation.Nullable final WithRequestPatchRequestBodySignersMember1 value) {
            this.withRequestPatchRequestBodySignersMember1 = value;
        }
        /**
         * Sets the WithRequestPatchRequestBody_signersMember2 property value. Composed type representation for type {@link WithRequestPatchRequestBodySignersMember2}
         * @param value Value to set for the WithRequestPatchRequestBody_signersMember2 property.
         */
        public void setWithRequestPatchRequestBodySignersMember2(@jakarta.annotation.Nullable final WithRequestPatchRequestBodySignersMember2 value) {
            this.withRequestPatchRequestBodySignersMember2 = value;
        }
        /**
         * Sets the WithRequestPatchRequestBody_signersMember3 property value. Composed type representation for type {@link WithRequestPatchRequestBodySignersMember3}
         * @param value Value to set for the WithRequestPatchRequestBody_signersMember3 property.
         */
        public void setWithRequestPatchRequestBodySignersMember3(@jakarta.annotation.Nullable final WithRequestPatchRequestBodySignersMember3 value) {
            this.withRequestPatchRequestBodySignersMember3 = value;
        }
        /**
         * Sets the WithRequestPatchRequestBody_signersMember4 property value. Composed type representation for type {@link WithRequestPatchRequestBodySignersMember4}
         * @param value Value to set for the WithRequestPatchRequestBody_signersMember4 property.
         */
        public void setWithRequestPatchRequestBodySignersMember4(@jakarta.annotation.Nullable final WithRequestPatchRequestBodySignersMember4 value) {
            this.withRequestPatchRequestBodySignersMember4 = value;
        }
    }
}
