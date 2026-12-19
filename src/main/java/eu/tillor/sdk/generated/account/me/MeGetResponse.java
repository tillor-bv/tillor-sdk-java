package eu.tillor.sdk.generated.account.me;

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
public class MeGetResponse implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The credential property
     */
    private MeGetResponseCredential credential;
    /**
     * The session property
     */
    private MeGetResponseSession session;
    /**
     * The user property
     */
    private MeGetResponseUser user;
    /**
     * Instantiates a new {@link MeGetResponse} and sets the default values.
     */
    public MeGetResponse() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link MeGetResponse}
     */
    @jakarta.annotation.Nonnull
    public static MeGetResponse createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new MeGetResponse();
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
     * Gets the credential property value. The credential property
     * @return a {@link MeGetResponseCredential}
     */
    @jakarta.annotation.Nullable
    public MeGetResponseCredential getCredential() {
        return this.credential;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(3);
        deserializerMap.put("credential", (n) -> { this.setCredential(n.getObjectValue(MeGetResponseCredential::createFromDiscriminatorValue)); });
        deserializerMap.put("session", (n) -> { this.setSession(n.getObjectValue(MeGetResponseSession::createFromDiscriminatorValue)); });
        deserializerMap.put("user", (n) -> { this.setUser(n.getObjectValue(MeGetResponseUser::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the session property value. The session property
     * @return a {@link MeGetResponseSession}
     */
    @jakarta.annotation.Nullable
    public MeGetResponseSession getSession() {
        return this.session;
    }
    /**
     * Gets the user property value. The user property
     * @return a {@link MeGetResponseUser}
     */
    @jakarta.annotation.Nullable
    public MeGetResponseUser getUser() {
        return this.user;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("credential", this.getCredential());
        writer.writeObjectValue("session", this.getSession());
        writer.writeObjectValue("user", this.getUser());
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
     * Sets the credential property value. The credential property
     * @param value Value to set for the credential property.
     */
    public void setCredential(@jakarta.annotation.Nullable final MeGetResponseCredential value) {
        this.credential = value;
    }
    /**
     * Sets the session property value. The session property
     * @param value Value to set for the session property.
     */
    public void setSession(@jakarta.annotation.Nullable final MeGetResponseSession value) {
        this.session = value;
    }
    /**
     * Sets the user property value. The user property
     * @param value Value to set for the user property.
     */
    public void setUser(@jakarta.annotation.Nullable final MeGetResponseUser value) {
        this.user = value;
    }
    /**
     * Composed type wrapper for classes {@link MeGetResponseCredentialMember1}, {@link MeGetResponseCredentialMember2}, {@link MeGetResponseCredentialMember3}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class MeGetResponseCredential implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link MeGetResponseCredentialMember1}
         */
        private MeGetResponseCredentialMember1 meGetResponseCredentialMember1;
        /**
         * Composed type representation for type {@link MeGetResponseCredentialMember2}
         */
        private MeGetResponseCredentialMember2 meGetResponseCredentialMember2;
        /**
         * Composed type representation for type {@link MeGetResponseCredentialMember3}
         */
        private MeGetResponseCredentialMember3 meGetResponseCredentialMember3;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link MeGetResponseCredential}
         */
        @jakarta.annotation.Nonnull
        public static MeGetResponseCredential createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final MeGetResponseCredential result = new MeGetResponseCredential();
            result.setMeGetResponseCredentialMember1(new MeGetResponseCredentialMember1());
            result.setMeGetResponseCredentialMember2(new MeGetResponseCredentialMember2());
            result.setMeGetResponseCredentialMember3(new MeGetResponseCredentialMember3());
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getMeGetResponseCredentialMember1() != null || this.getMeGetResponseCredentialMember2() != null || this.getMeGetResponseCredentialMember3() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getMeGetResponseCredentialMember1(), this.getMeGetResponseCredentialMember2(), this.getMeGetResponseCredentialMember3());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the meGetResponse_credentialMember1 property value. Composed type representation for type {@link MeGetResponseCredentialMember1}
         * @return a {@link MeGetResponseCredentialMember1}
         */
        @jakarta.annotation.Nullable
        public MeGetResponseCredentialMember1 getMeGetResponseCredentialMember1() {
            return this.meGetResponseCredentialMember1;
        }
        /**
         * Gets the meGetResponse_credentialMember2 property value. Composed type representation for type {@link MeGetResponseCredentialMember2}
         * @return a {@link MeGetResponseCredentialMember2}
         */
        @jakarta.annotation.Nullable
        public MeGetResponseCredentialMember2 getMeGetResponseCredentialMember2() {
            return this.meGetResponseCredentialMember2;
        }
        /**
         * Gets the meGetResponse_credentialMember3 property value. Composed type representation for type {@link MeGetResponseCredentialMember3}
         * @return a {@link MeGetResponseCredentialMember3}
         */
        @jakarta.annotation.Nullable
        public MeGetResponseCredentialMember3 getMeGetResponseCredentialMember3() {
            return this.meGetResponseCredentialMember3;
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getMeGetResponseCredentialMember1(), this.getMeGetResponseCredentialMember2(), this.getMeGetResponseCredentialMember3());
        }
        /**
         * Sets the meGetResponse_credentialMember1 property value. Composed type representation for type {@link MeGetResponseCredentialMember1}
         * @param value Value to set for the meGetResponse_credentialMember1 property.
         */
        public void setMeGetResponseCredentialMember1(@jakarta.annotation.Nullable final MeGetResponseCredentialMember1 value) {
            this.meGetResponseCredentialMember1 = value;
        }
        /**
         * Sets the meGetResponse_credentialMember2 property value. Composed type representation for type {@link MeGetResponseCredentialMember2}
         * @param value Value to set for the meGetResponse_credentialMember2 property.
         */
        public void setMeGetResponseCredentialMember2(@jakarta.annotation.Nullable final MeGetResponseCredentialMember2 value) {
            this.meGetResponseCredentialMember2 = value;
        }
        /**
         * Sets the meGetResponse_credentialMember3 property value. Composed type representation for type {@link MeGetResponseCredentialMember3}
         * @param value Value to set for the meGetResponse_credentialMember3 property.
         */
        public void setMeGetResponseCredentialMember3(@jakarta.annotation.Nullable final MeGetResponseCredentialMember3 value) {
            this.meGetResponseCredentialMember3 = value;
        }
    }
}
