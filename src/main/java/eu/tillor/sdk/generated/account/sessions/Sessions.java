package eu.tillor.sdk.generated.account.sessions;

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
public class Sessions implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The createdAt property
     */
    private OffsetDateTime createdAt;
    /**
     * The expiresAt property
     */
    private OffsetDateTime expiresAt;
    /**
     * The id property
     */
    private String id;
    /**
     * The ipAddress property
     */
    private SessionsIpAddress ipAddress;
    /**
     * The metadata property
     */
    private SessionsMetadata metadata;
    /**
     * The userAgent property
     */
    private SessionsUserAgent userAgent;
    /**
     * Instantiates a new {@link Sessions} and sets the default values.
     */
    public Sessions() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link Sessions}
     */
    @jakarta.annotation.Nonnull
    public static Sessions createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new Sessions();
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
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("expiresAt", (n) -> { this.setExpiresAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("ipAddress", (n) -> { this.setIpAddress(n.getObjectValue(SessionsIpAddress::createFromDiscriminatorValue)); });
        deserializerMap.put("metadata", (n) -> { this.setMetadata(n.getObjectValue(SessionsMetadata::createFromDiscriminatorValue)); });
        deserializerMap.put("userAgent", (n) -> { this.setUserAgent(n.getObjectValue(SessionsUserAgent::createFromDiscriminatorValue)); });
        return deserializerMap;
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
     * Gets the ipAddress property value. The ipAddress property
     * @return a {@link SessionsIpAddress}
     */
    @jakarta.annotation.Nullable
    public SessionsIpAddress getIpAddress() {
        return this.ipAddress;
    }
    /**
     * Gets the metadata property value. The metadata property
     * @return a {@link SessionsMetadata}
     */
    @jakarta.annotation.Nullable
    public SessionsMetadata getMetadata() {
        return this.metadata;
    }
    /**
     * Gets the userAgent property value. The userAgent property
     * @return a {@link SessionsUserAgent}
     */
    @jakarta.annotation.Nullable
    public SessionsUserAgent getUserAgent() {
        return this.userAgent;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeOffsetDateTimeValue("createdAt", this.getCreatedAt());
        writer.writeOffsetDateTimeValue("expiresAt", this.getExpiresAt());
        writer.writeStringValue("id", this.getId());
        writer.writeObjectValue("ipAddress", this.getIpAddress());
        writer.writeObjectValue("metadata", this.getMetadata());
        writer.writeObjectValue("userAgent", this.getUserAgent());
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
     * Sets the expiresAt property value. The expiresAt property
     * @param value Value to set for the expiresAt property.
     */
    public void setExpiresAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.expiresAt = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the ipAddress property value. The ipAddress property
     * @param value Value to set for the ipAddress property.
     */
    public void setIpAddress(@jakarta.annotation.Nullable final SessionsIpAddress value) {
        this.ipAddress = value;
    }
    /**
     * Sets the metadata property value. The metadata property
     * @param value Value to set for the metadata property.
     */
    public void setMetadata(@jakarta.annotation.Nullable final SessionsMetadata value) {
        this.metadata = value;
    }
    /**
     * Sets the userAgent property value. The userAgent property
     * @param value Value to set for the userAgent property.
     */
    public void setUserAgent(@jakarta.annotation.Nullable final SessionsUserAgent value) {
        this.userAgent = value;
    }
    /**
     * Composed type wrapper for classes {@link SessionsIpAddressMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class SessionsIpAddress implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link SessionsIpAddressMember1}
         */
        private SessionsIpAddressMember1 sessionsIpAddressMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link SessionsIpAddress}
         */
        @jakarta.annotation.Nonnull
        public static SessionsIpAddress createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final SessionsIpAddress result = new SessionsIpAddress();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setSessionsIpAddressMember1(new SessionsIpAddressMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getSessionsIpAddressMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getSessionsIpAddressMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the sessions_ipAddressMember1 property value. Composed type representation for type {@link SessionsIpAddressMember1}
         * @return a {@link SessionsIpAddressMember1}
         */
        @jakarta.annotation.Nullable
        public SessionsIpAddressMember1 getSessionsIpAddressMember1() {
            return this.sessionsIpAddressMember1;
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
                writer.writeObjectValue(null, this.getSessionsIpAddressMember1());
            }
        }
        /**
         * Sets the sessions_ipAddressMember1 property value. Composed type representation for type {@link SessionsIpAddressMember1}
         * @param value Value to set for the sessions_ipAddressMember1 property.
         */
        public void setSessionsIpAddressMember1(@jakarta.annotation.Nullable final SessionsIpAddressMember1 value) {
            this.sessionsIpAddressMember1 = value;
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
     * Composed type wrapper for classes {@link SessionsMetadataMember1}, {@link SessionsMetadataMember2}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class SessionsMetadata implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link SessionsMetadataMember1}
         */
        private SessionsMetadataMember1 sessionsMetadataMember1;
        /**
         * Composed type representation for type {@link SessionsMetadataMember2}
         */
        private SessionsMetadataMember2 sessionsMetadataMember2;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link SessionsMetadata}
         */
        @jakarta.annotation.Nonnull
        public static SessionsMetadata createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final SessionsMetadata result = new SessionsMetadata();
            result.setSessionsMetadataMember1(new SessionsMetadataMember1());
            result.setSessionsMetadataMember2(new SessionsMetadataMember2());
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getSessionsMetadataMember1() != null || this.getSessionsMetadataMember2() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getSessionsMetadataMember1(), this.getSessionsMetadataMember2());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the sessions_metadataMember1 property value. Composed type representation for type {@link SessionsMetadataMember1}
         * @return a {@link SessionsMetadataMember1}
         */
        @jakarta.annotation.Nullable
        public SessionsMetadataMember1 getSessionsMetadataMember1() {
            return this.sessionsMetadataMember1;
        }
        /**
         * Gets the sessions_metadataMember2 property value. Composed type representation for type {@link SessionsMetadataMember2}
         * @return a {@link SessionsMetadataMember2}
         */
        @jakarta.annotation.Nullable
        public SessionsMetadataMember2 getSessionsMetadataMember2() {
            return this.sessionsMetadataMember2;
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getSessionsMetadataMember1(), this.getSessionsMetadataMember2());
        }
        /**
         * Sets the sessions_metadataMember1 property value. Composed type representation for type {@link SessionsMetadataMember1}
         * @param value Value to set for the sessions_metadataMember1 property.
         */
        public void setSessionsMetadataMember1(@jakarta.annotation.Nullable final SessionsMetadataMember1 value) {
            this.sessionsMetadataMember1 = value;
        }
        /**
         * Sets the sessions_metadataMember2 property value. Composed type representation for type {@link SessionsMetadataMember2}
         * @param value Value to set for the sessions_metadataMember2 property.
         */
        public void setSessionsMetadataMember2(@jakarta.annotation.Nullable final SessionsMetadataMember2 value) {
            this.sessionsMetadataMember2 = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link SessionsUserAgentMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class SessionsUserAgent implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link SessionsUserAgentMember1}
         */
        private SessionsUserAgentMember1 sessionsUserAgentMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link SessionsUserAgent}
         */
        @jakarta.annotation.Nonnull
        public static SessionsUserAgent createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final SessionsUserAgent result = new SessionsUserAgent();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setSessionsUserAgentMember1(new SessionsUserAgentMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getSessionsUserAgentMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getSessionsUserAgentMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the sessions_userAgentMember1 property value. Composed type representation for type {@link SessionsUserAgentMember1}
         * @return a {@link SessionsUserAgentMember1}
         */
        @jakarta.annotation.Nullable
        public SessionsUserAgentMember1 getSessionsUserAgentMember1() {
            return this.sessionsUserAgentMember1;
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
                writer.writeObjectValue(null, this.getSessionsUserAgentMember1());
            }
        }
        /**
         * Sets the sessions_userAgentMember1 property value. Composed type representation for type {@link SessionsUserAgentMember1}
         * @param value Value to set for the sessions_userAgentMember1 property.
         */
        public void setSessionsUserAgentMember1(@jakarta.annotation.Nullable final SessionsUserAgentMember1 value) {
            this.sessionsUserAgentMember1 = value;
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
