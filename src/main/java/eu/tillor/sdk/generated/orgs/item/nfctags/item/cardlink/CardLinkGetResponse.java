package eu.tillor.sdk.generated.orgs.item.nfctags.item.cardlink;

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
public class CardLinkGetResponse implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The ndefUrl property
     */
    private CardLinkGetResponseNdefUrl ndefUrl;
    /**
     * The ndefUrlSeenAt property
     */
    private CardLinkGetResponseNdefUrlSeenAt ndefUrlSeenAt;
    /**
     * The personalUrl property
     */
    private CardLinkGetResponsePersonalUrl personalUrl;
    /**
     * Instantiates a new {@link CardLinkGetResponse} and sets the default values.
     */
    public CardLinkGetResponse() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CardLinkGetResponse}
     */
    @jakarta.annotation.Nonnull
    public static CardLinkGetResponse createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CardLinkGetResponse();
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
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(3);
        deserializerMap.put("ndefUrl", (n) -> { this.setNdefUrl(n.getObjectValue(CardLinkGetResponseNdefUrl::createFromDiscriminatorValue)); });
        deserializerMap.put("ndefUrlSeenAt", (n) -> { this.setNdefUrlSeenAt(n.getObjectValue(CardLinkGetResponseNdefUrlSeenAt::createFromDiscriminatorValue)); });
        deserializerMap.put("personalUrl", (n) -> { this.setPersonalUrl(n.getObjectValue(CardLinkGetResponsePersonalUrl::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the ndefUrl property value. The ndefUrl property
     * @return a {@link CardLinkGetResponseNdefUrl}
     */
    @jakarta.annotation.Nullable
    public CardLinkGetResponseNdefUrl getNdefUrl() {
        return this.ndefUrl;
    }
    /**
     * Gets the ndefUrlSeenAt property value. The ndefUrlSeenAt property
     * @return a {@link CardLinkGetResponseNdefUrlSeenAt}
     */
    @jakarta.annotation.Nullable
    public CardLinkGetResponseNdefUrlSeenAt getNdefUrlSeenAt() {
        return this.ndefUrlSeenAt;
    }
    /**
     * Gets the personalUrl property value. The personalUrl property
     * @return a {@link CardLinkGetResponsePersonalUrl}
     */
    @jakarta.annotation.Nullable
    public CardLinkGetResponsePersonalUrl getPersonalUrl() {
        return this.personalUrl;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("ndefUrl", this.getNdefUrl());
        writer.writeObjectValue("ndefUrlSeenAt", this.getNdefUrlSeenAt());
        writer.writeObjectValue("personalUrl", this.getPersonalUrl());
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
     * Sets the ndefUrl property value. The ndefUrl property
     * @param value Value to set for the ndefUrl property.
     */
    public void setNdefUrl(@jakarta.annotation.Nullable final CardLinkGetResponseNdefUrl value) {
        this.ndefUrl = value;
    }
    /**
     * Sets the ndefUrlSeenAt property value. The ndefUrlSeenAt property
     * @param value Value to set for the ndefUrlSeenAt property.
     */
    public void setNdefUrlSeenAt(@jakarta.annotation.Nullable final CardLinkGetResponseNdefUrlSeenAt value) {
        this.ndefUrlSeenAt = value;
    }
    /**
     * Sets the personalUrl property value. The personalUrl property
     * @param value Value to set for the personalUrl property.
     */
    public void setPersonalUrl(@jakarta.annotation.Nullable final CardLinkGetResponsePersonalUrl value) {
        this.personalUrl = value;
    }
    /**
     * Composed type wrapper for classes {@link CardLinkGetResponseNdefUrlMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class CardLinkGetResponseNdefUrl implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link CardLinkGetResponseNdefUrlMember1}
         */
        private CardLinkGetResponseNdefUrlMember1 cardLinkGetResponseNdefUrlMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link CardLinkGetResponseNdefUrl}
         */
        @jakarta.annotation.Nonnull
        public static CardLinkGetResponseNdefUrl createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final CardLinkGetResponseNdefUrl result = new CardLinkGetResponseNdefUrl();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setCardLinkGetResponseNdefUrlMember1(new CardLinkGetResponseNdefUrlMember1());
            }
            return result;
        }
        /**
         * Gets the cardLinkGetResponse_ndefUrlMember1 property value. Composed type representation for type {@link CardLinkGetResponseNdefUrlMember1}
         * @return a {@link CardLinkGetResponseNdefUrlMember1}
         */
        @jakarta.annotation.Nullable
        public CardLinkGetResponseNdefUrlMember1 getCardLinkGetResponseNdefUrlMember1() {
            return this.cardLinkGetResponseNdefUrlMember1;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getCardLinkGetResponseNdefUrlMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getCardLinkGetResponseNdefUrlMember1());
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
                writer.writeObjectValue(null, this.getCardLinkGetResponseNdefUrlMember1());
            }
        }
        /**
         * Sets the cardLinkGetResponse_ndefUrlMember1 property value. Composed type representation for type {@link CardLinkGetResponseNdefUrlMember1}
         * @param value Value to set for the cardLinkGetResponse_ndefUrlMember1 property.
         */
        public void setCardLinkGetResponseNdefUrlMember1(@jakarta.annotation.Nullable final CardLinkGetResponseNdefUrlMember1 value) {
            this.cardLinkGetResponseNdefUrlMember1 = value;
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
     * Composed type wrapper for classes {@link CardLinkGetResponseNdefUrlSeenAtMember1}, {@link OffsetDateTime}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class CardLinkGetResponseNdefUrlSeenAt implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link CardLinkGetResponseNdefUrlSeenAtMember1}
         */
        private CardLinkGetResponseNdefUrlSeenAtMember1 cardLinkGetResponseNdefUrlSeenAtMember1;
        /**
         * Composed type representation for type {@link OffsetDateTime}
         */
        private OffsetDateTime dateTimeOffset;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link CardLinkGetResponseNdefUrlSeenAt}
         */
        @jakarta.annotation.Nonnull
        public static CardLinkGetResponseNdefUrlSeenAt createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final CardLinkGetResponseNdefUrlSeenAt result = new CardLinkGetResponseNdefUrlSeenAt();
            if (parseNode.getOffsetDateTimeValue() != null) {
                result.setDateTimeOffset(parseNode.getOffsetDateTimeValue());
            } else {
                result.setCardLinkGetResponseNdefUrlSeenAtMember1(new CardLinkGetResponseNdefUrlSeenAtMember1());
            }
            return result;
        }
        /**
         * Gets the cardLinkGetResponse_ndefUrlSeenAtMember1 property value. Composed type representation for type {@link CardLinkGetResponseNdefUrlSeenAtMember1}
         * @return a {@link CardLinkGetResponseNdefUrlSeenAtMember1}
         */
        @jakarta.annotation.Nullable
        public CardLinkGetResponseNdefUrlSeenAtMember1 getCardLinkGetResponseNdefUrlSeenAtMember1() {
            return this.cardLinkGetResponseNdefUrlSeenAtMember1;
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
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getCardLinkGetResponseNdefUrlSeenAtMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getCardLinkGetResponseNdefUrlSeenAtMember1());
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
                writer.writeObjectValue(null, this.getCardLinkGetResponseNdefUrlSeenAtMember1());
            }
        }
        /**
         * Sets the cardLinkGetResponse_ndefUrlSeenAtMember1 property value. Composed type representation for type {@link CardLinkGetResponseNdefUrlSeenAtMember1}
         * @param value Value to set for the cardLinkGetResponse_ndefUrlSeenAtMember1 property.
         */
        public void setCardLinkGetResponseNdefUrlSeenAtMember1(@jakarta.annotation.Nullable final CardLinkGetResponseNdefUrlSeenAtMember1 value) {
            this.cardLinkGetResponseNdefUrlSeenAtMember1 = value;
        }
        /**
         * Sets the DateTimeOffset property value. Composed type representation for type {@link OffsetDateTime}
         * @param value Value to set for the DateTimeOffset property.
         */
        public void setDateTimeOffset(@jakarta.annotation.Nullable final OffsetDateTime value) {
            this.dateTimeOffset = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link CardLinkGetResponsePersonalUrlMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class CardLinkGetResponsePersonalUrl implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link CardLinkGetResponsePersonalUrlMember1}
         */
        private CardLinkGetResponsePersonalUrlMember1 cardLinkGetResponsePersonalUrlMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link CardLinkGetResponsePersonalUrl}
         */
        @jakarta.annotation.Nonnull
        public static CardLinkGetResponsePersonalUrl createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final CardLinkGetResponsePersonalUrl result = new CardLinkGetResponsePersonalUrl();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setCardLinkGetResponsePersonalUrlMember1(new CardLinkGetResponsePersonalUrlMember1());
            }
            return result;
        }
        /**
         * Gets the cardLinkGetResponse_personalUrlMember1 property value. Composed type representation for type {@link CardLinkGetResponsePersonalUrlMember1}
         * @return a {@link CardLinkGetResponsePersonalUrlMember1}
         */
        @jakarta.annotation.Nullable
        public CardLinkGetResponsePersonalUrlMember1 getCardLinkGetResponsePersonalUrlMember1() {
            return this.cardLinkGetResponsePersonalUrlMember1;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getCardLinkGetResponsePersonalUrlMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getCardLinkGetResponsePersonalUrlMember1());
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
                writer.writeObjectValue(null, this.getCardLinkGetResponsePersonalUrlMember1());
            }
        }
        /**
         * Sets the cardLinkGetResponse_personalUrlMember1 property value. Composed type representation for type {@link CardLinkGetResponsePersonalUrlMember1}
         * @param value Value to set for the cardLinkGetResponse_personalUrlMember1 property.
         */
        public void setCardLinkGetResponsePersonalUrlMember1(@jakarta.annotation.Nullable final CardLinkGetResponsePersonalUrlMember1 value) {
            this.cardLinkGetResponsePersonalUrlMember1 = value;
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
