package eu.tillor.sdk.generated.orgs.item.identitydocumentreader.connection;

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
public class ConnectionGetResponse implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The authority property
     */
    private ConnectionGetResponseAuthority authority;
    /**
     * The lastHandshake property
     */
    private ConnectionGetResponseLastHandshake lastHandshake;
    /**
     * Instantiates a new {@link ConnectionGetResponse} and sets the default values.
     */
    public ConnectionGetResponse() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link ConnectionGetResponse}
     */
    @jakarta.annotation.Nonnull
    public static ConnectionGetResponse createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new ConnectionGetResponse();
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
     * Gets the authority property value. The authority property
     * @return a {@link ConnectionGetResponseAuthority}
     */
    @jakarta.annotation.Nullable
    public ConnectionGetResponseAuthority getAuthority() {
        return this.authority;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(2);
        deserializerMap.put("authority", (n) -> { this.setAuthority(n.getObjectValue(ConnectionGetResponseAuthority::createFromDiscriminatorValue)); });
        deserializerMap.put("lastHandshake", (n) -> { this.setLastHandshake(n.getObjectValue(ConnectionGetResponseLastHandshake::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the lastHandshake property value. The lastHandshake property
     * @return a {@link ConnectionGetResponseLastHandshake}
     */
    @jakarta.annotation.Nullable
    public ConnectionGetResponseLastHandshake getLastHandshake() {
        return this.lastHandshake;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("authority", this.getAuthority());
        writer.writeObjectValue("lastHandshake", this.getLastHandshake());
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
     * Sets the authority property value. The authority property
     * @param value Value to set for the authority property.
     */
    public void setAuthority(@jakarta.annotation.Nullable final ConnectionGetResponseAuthority value) {
        this.authority = value;
    }
    /**
     * Sets the lastHandshake property value. The lastHandshake property
     * @param value Value to set for the lastHandshake property.
     */
    public void setLastHandshake(@jakarta.annotation.Nullable final ConnectionGetResponseLastHandshake value) {
        this.lastHandshake = value;
    }
    /**
     * Composed type wrapper for classes {@link ConnectionGetResponseAuthorityMember1}, {@link ConnectionGetResponseAuthorityMember2}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class ConnectionGetResponseAuthority implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link ConnectionGetResponseAuthorityMember1}
         */
        private ConnectionGetResponseAuthorityMember1 connectionGetResponseAuthorityMember1;
        /**
         * Composed type representation for type {@link ConnectionGetResponseAuthorityMember2}
         */
        private ConnectionGetResponseAuthorityMember2 connectionGetResponseAuthorityMember2;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link ConnectionGetResponseAuthority}
         */
        @jakarta.annotation.Nonnull
        public static ConnectionGetResponseAuthority createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final ConnectionGetResponseAuthority result = new ConnectionGetResponseAuthority();
            result.setConnectionGetResponseAuthorityMember1(new ConnectionGetResponseAuthorityMember1());
            result.setConnectionGetResponseAuthorityMember2(new ConnectionGetResponseAuthorityMember2());
            return result;
        }
        /**
         * Gets the connectionGetResponse_authorityMember1 property value. Composed type representation for type {@link ConnectionGetResponseAuthorityMember1}
         * @return a {@link ConnectionGetResponseAuthorityMember1}
         */
        @jakarta.annotation.Nullable
        public ConnectionGetResponseAuthorityMember1 getConnectionGetResponseAuthorityMember1() {
            return this.connectionGetResponseAuthorityMember1;
        }
        /**
         * Gets the connectionGetResponse_authorityMember2 property value. Composed type representation for type {@link ConnectionGetResponseAuthorityMember2}
         * @return a {@link ConnectionGetResponseAuthorityMember2}
         */
        @jakarta.annotation.Nullable
        public ConnectionGetResponseAuthorityMember2 getConnectionGetResponseAuthorityMember2() {
            return this.connectionGetResponseAuthorityMember2;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getConnectionGetResponseAuthorityMember1() != null || this.getConnectionGetResponseAuthorityMember2() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getConnectionGetResponseAuthorityMember1(), this.getConnectionGetResponseAuthorityMember2());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getConnectionGetResponseAuthorityMember1(), this.getConnectionGetResponseAuthorityMember2());
        }
        /**
         * Sets the connectionGetResponse_authorityMember1 property value. Composed type representation for type {@link ConnectionGetResponseAuthorityMember1}
         * @param value Value to set for the connectionGetResponse_authorityMember1 property.
         */
        public void setConnectionGetResponseAuthorityMember1(@jakarta.annotation.Nullable final ConnectionGetResponseAuthorityMember1 value) {
            this.connectionGetResponseAuthorityMember1 = value;
        }
        /**
         * Sets the connectionGetResponse_authorityMember2 property value. Composed type representation for type {@link ConnectionGetResponseAuthorityMember2}
         * @param value Value to set for the connectionGetResponse_authorityMember2 property.
         */
        public void setConnectionGetResponseAuthorityMember2(@jakarta.annotation.Nullable final ConnectionGetResponseAuthorityMember2 value) {
            this.connectionGetResponseAuthorityMember2 = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link ConnectionGetResponseLastHandshakeMember1}, {@link ConnectionGetResponseLastHandshakeMember2}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class ConnectionGetResponseLastHandshake implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link ConnectionGetResponseLastHandshakeMember1}
         */
        private ConnectionGetResponseLastHandshakeMember1 connectionGetResponseLastHandshakeMember1;
        /**
         * Composed type representation for type {@link ConnectionGetResponseLastHandshakeMember2}
         */
        private ConnectionGetResponseLastHandshakeMember2 connectionGetResponseLastHandshakeMember2;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link ConnectionGetResponseLastHandshake}
         */
        @jakarta.annotation.Nonnull
        public static ConnectionGetResponseLastHandshake createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final ConnectionGetResponseLastHandshake result = new ConnectionGetResponseLastHandshake();
            result.setConnectionGetResponseLastHandshakeMember1(new ConnectionGetResponseLastHandshakeMember1());
            result.setConnectionGetResponseLastHandshakeMember2(new ConnectionGetResponseLastHandshakeMember2());
            return result;
        }
        /**
         * Gets the connectionGetResponse_lastHandshakeMember1 property value. Composed type representation for type {@link ConnectionGetResponseLastHandshakeMember1}
         * @return a {@link ConnectionGetResponseLastHandshakeMember1}
         */
        @jakarta.annotation.Nullable
        public ConnectionGetResponseLastHandshakeMember1 getConnectionGetResponseLastHandshakeMember1() {
            return this.connectionGetResponseLastHandshakeMember1;
        }
        /**
         * Gets the connectionGetResponse_lastHandshakeMember2 property value. Composed type representation for type {@link ConnectionGetResponseLastHandshakeMember2}
         * @return a {@link ConnectionGetResponseLastHandshakeMember2}
         */
        @jakarta.annotation.Nullable
        public ConnectionGetResponseLastHandshakeMember2 getConnectionGetResponseLastHandshakeMember2() {
            return this.connectionGetResponseLastHandshakeMember2;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getConnectionGetResponseLastHandshakeMember1() != null || this.getConnectionGetResponseLastHandshakeMember2() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getConnectionGetResponseLastHandshakeMember1(), this.getConnectionGetResponseLastHandshakeMember2());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getConnectionGetResponseLastHandshakeMember1(), this.getConnectionGetResponseLastHandshakeMember2());
        }
        /**
         * Sets the connectionGetResponse_lastHandshakeMember1 property value. Composed type representation for type {@link ConnectionGetResponseLastHandshakeMember1}
         * @param value Value to set for the connectionGetResponse_lastHandshakeMember1 property.
         */
        public void setConnectionGetResponseLastHandshakeMember1(@jakarta.annotation.Nullable final ConnectionGetResponseLastHandshakeMember1 value) {
            this.connectionGetResponseLastHandshakeMember1 = value;
        }
        /**
         * Sets the connectionGetResponse_lastHandshakeMember2 property value. Composed type representation for type {@link ConnectionGetResponseLastHandshakeMember2}
         * @param value Value to set for the connectionGetResponse_lastHandshakeMember2 property.
         */
        public void setConnectionGetResponseLastHandshakeMember2(@jakarta.annotation.Nullable final ConnectionGetResponseLastHandshakeMember2 value) {
            this.connectionGetResponseLastHandshakeMember2 = value;
        }
    }
}
