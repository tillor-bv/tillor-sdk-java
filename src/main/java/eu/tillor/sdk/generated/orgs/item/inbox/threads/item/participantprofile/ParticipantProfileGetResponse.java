package eu.tillor.sdk.generated.orgs.item.inbox.threads.item.participantprofile;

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
public class ParticipantProfileGetResponse implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The profileUrl property
     */
    private ParticipantProfileGetResponseProfileUrl profileUrl;
    /**
     * The username property
     */
    private ParticipantProfileGetResponseUsername username;
    /**
     * Instantiates a new {@link ParticipantProfileGetResponse} and sets the default values.
     */
    public ParticipantProfileGetResponse() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link ParticipantProfileGetResponse}
     */
    @jakarta.annotation.Nonnull
    public static ParticipantProfileGetResponse createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new ParticipantProfileGetResponse();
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(2);
        deserializerMap.put("profileUrl", (n) -> { this.setProfileUrl(n.getObjectValue(ParticipantProfileGetResponseProfileUrl::createFromDiscriminatorValue)); });
        deserializerMap.put("username", (n) -> { this.setUsername(n.getObjectValue(ParticipantProfileGetResponseUsername::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the profileUrl property value. The profileUrl property
     * @return a {@link ParticipantProfileGetResponseProfileUrl}
     */
    @jakarta.annotation.Nullable
    public ParticipantProfileGetResponseProfileUrl getProfileUrl() {
        return this.profileUrl;
    }
    /**
     * Gets the username property value. The username property
     * @return a {@link ParticipantProfileGetResponseUsername}
     */
    @jakarta.annotation.Nullable
    public ParticipantProfileGetResponseUsername getUsername() {
        return this.username;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("profileUrl", this.getProfileUrl());
        writer.writeObjectValue("username", this.getUsername());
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
     * Sets the profileUrl property value. The profileUrl property
     * @param value Value to set for the profileUrl property.
     */
    public void setProfileUrl(@jakarta.annotation.Nullable final ParticipantProfileGetResponseProfileUrl value) {
        this.profileUrl = value;
    }
    /**
     * Sets the username property value. The username property
     * @param value Value to set for the username property.
     */
    public void setUsername(@jakarta.annotation.Nullable final ParticipantProfileGetResponseUsername value) {
        this.username = value;
    }
    /**
     * Composed type wrapper for classes {@link ParticipantProfileGetResponseProfileUrlMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class ParticipantProfileGetResponseProfileUrl implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link ParticipantProfileGetResponseProfileUrlMember1}
         */
        private ParticipantProfileGetResponseProfileUrlMember1 participantProfileGetResponseProfileUrlMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link ParticipantProfileGetResponseProfileUrl}
         */
        @jakarta.annotation.Nonnull
        public static ParticipantProfileGetResponseProfileUrl createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final ParticipantProfileGetResponseProfileUrl result = new ParticipantProfileGetResponseProfileUrl();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setParticipantProfileGetResponseProfileUrlMember1(new ParticipantProfileGetResponseProfileUrlMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getParticipantProfileGetResponseProfileUrlMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getParticipantProfileGetResponseProfileUrlMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the participantProfileGetResponse_profileUrlMember1 property value. Composed type representation for type {@link ParticipantProfileGetResponseProfileUrlMember1}
         * @return a {@link ParticipantProfileGetResponseProfileUrlMember1}
         */
        @jakarta.annotation.Nullable
        public ParticipantProfileGetResponseProfileUrlMember1 getParticipantProfileGetResponseProfileUrlMember1() {
            return this.participantProfileGetResponseProfileUrlMember1;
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
                writer.writeObjectValue(null, this.getParticipantProfileGetResponseProfileUrlMember1());
            }
        }
        /**
         * Sets the participantProfileGetResponse_profileUrlMember1 property value. Composed type representation for type {@link ParticipantProfileGetResponseProfileUrlMember1}
         * @param value Value to set for the participantProfileGetResponse_profileUrlMember1 property.
         */
        public void setParticipantProfileGetResponseProfileUrlMember1(@jakarta.annotation.Nullable final ParticipantProfileGetResponseProfileUrlMember1 value) {
            this.participantProfileGetResponseProfileUrlMember1 = value;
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
     * Composed type wrapper for classes {@link ParticipantProfileGetResponseUsernameMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class ParticipantProfileGetResponseUsername implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link ParticipantProfileGetResponseUsernameMember1}
         */
        private ParticipantProfileGetResponseUsernameMember1 participantProfileGetResponseUsernameMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link ParticipantProfileGetResponseUsername}
         */
        @jakarta.annotation.Nonnull
        public static ParticipantProfileGetResponseUsername createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final ParticipantProfileGetResponseUsername result = new ParticipantProfileGetResponseUsername();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setParticipantProfileGetResponseUsernameMember1(new ParticipantProfileGetResponseUsernameMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getParticipantProfileGetResponseUsernameMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getParticipantProfileGetResponseUsernameMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the participantProfileGetResponse_usernameMember1 property value. Composed type representation for type {@link ParticipantProfileGetResponseUsernameMember1}
         * @return a {@link ParticipantProfileGetResponseUsernameMember1}
         */
        @jakarta.annotation.Nullable
        public ParticipantProfileGetResponseUsernameMember1 getParticipantProfileGetResponseUsernameMember1() {
            return this.participantProfileGetResponseUsernameMember1;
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
                writer.writeObjectValue(null, this.getParticipantProfileGetResponseUsernameMember1());
            }
        }
        /**
         * Sets the participantProfileGetResponse_usernameMember1 property value. Composed type representation for type {@link ParticipantProfileGetResponseUsernameMember1}
         * @param value Value to set for the participantProfileGetResponse_usernameMember1 property.
         */
        public void setParticipantProfileGetResponseUsernameMember1(@jakarta.annotation.Nullable final ParticipantProfileGetResponseUsernameMember1 value) {
            this.participantProfileGetResponseUsernameMember1 = value;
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
