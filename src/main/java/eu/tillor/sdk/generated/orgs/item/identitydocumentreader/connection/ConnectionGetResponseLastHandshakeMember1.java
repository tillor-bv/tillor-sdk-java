package eu.tillor.sdk.generated.orgs.item.identitydocumentreader.connection;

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
public class ConnectionGetResponseLastHandshakeMember1 implements Parsable {
    /**
     * The lastHandshakeAt property
     */
    private OffsetDateTime lastHandshakeAt;
    /**
     * The postQuantum property
     */
    private ConnectionGetResponseLastHandshakeMember1PostQuantum postQuantum;
    /**
     * The protocol property
     */
    private String protocol;
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link ConnectionGetResponseLastHandshakeMember1}
     */
    @jakarta.annotation.Nonnull
    public static ConnectionGetResponseLastHandshakeMember1 createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new ConnectionGetResponseLastHandshakeMember1();
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(3);
        deserializerMap.put("lastHandshakeAt", (n) -> { this.setLastHandshakeAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("postQuantum", (n) -> { this.setPostQuantum(n.getObjectValue(ConnectionGetResponseLastHandshakeMember1PostQuantum::createFromDiscriminatorValue)); });
        deserializerMap.put("protocol", (n) -> { this.setProtocol(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the lastHandshakeAt property value. The lastHandshakeAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getLastHandshakeAt() {
        return this.lastHandshakeAt;
    }
    /**
     * Gets the postQuantum property value. The postQuantum property
     * @return a {@link ConnectionGetResponseLastHandshakeMember1PostQuantum}
     */
    @jakarta.annotation.Nullable
    public ConnectionGetResponseLastHandshakeMember1PostQuantum getPostQuantum() {
        return this.postQuantum;
    }
    /**
     * Gets the protocol property value. The protocol property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getProtocol() {
        return this.protocol;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeOffsetDateTimeValue("lastHandshakeAt", this.getLastHandshakeAt());
        writer.writeObjectValue("postQuantum", this.getPostQuantum());
        writer.writeStringValue("protocol", this.getProtocol());
    }
    /**
     * Sets the lastHandshakeAt property value. The lastHandshakeAt property
     * @param value Value to set for the lastHandshakeAt property.
     */
    public void setLastHandshakeAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.lastHandshakeAt = value;
    }
    /**
     * Sets the postQuantum property value. The postQuantum property
     * @param value Value to set for the postQuantum property.
     */
    public void setPostQuantum(@jakarta.annotation.Nullable final ConnectionGetResponseLastHandshakeMember1PostQuantum value) {
        this.postQuantum = value;
    }
    /**
     * Sets the protocol property value. The protocol property
     * @param value Value to set for the protocol property.
     */
    public void setProtocol(@jakarta.annotation.Nullable final String value) {
        this.protocol = value;
    }
    /**
     * Composed type wrapper for classes {@link Boolean}, {@link ConnectionGetResponseLastHandshakeMember1PostQuantumMember1}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class ConnectionGetResponseLastHandshakeMember1PostQuantum implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link Boolean}
         */
        private Boolean booleanEscaped;
        /**
         * Composed type representation for type {@link ConnectionGetResponseLastHandshakeMember1PostQuantumMember1}
         */
        private ConnectionGetResponseLastHandshakeMember1PostQuantumMember1 connectionGetResponseLastHandshakeMember1PostQuantumMember1;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link ConnectionGetResponseLastHandshakeMember1PostQuantum}
         */
        @jakarta.annotation.Nonnull
        public static ConnectionGetResponseLastHandshakeMember1PostQuantum createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final ConnectionGetResponseLastHandshakeMember1PostQuantum result = new ConnectionGetResponseLastHandshakeMember1PostQuantum();
            if (parseNode.getBooleanValue() != null) {
                result.setBoolean(parseNode.getBooleanValue());
            } else {
                result.setConnectionGetResponseLastHandshakeMember1PostQuantumMember1(new ConnectionGetResponseLastHandshakeMember1PostQuantumMember1());
            }
            return result;
        }
        /**
         * Gets the boolean property value. Composed type representation for type {@link Boolean}
         * @return a {@link Boolean}
         */
        @jakarta.annotation.Nullable
        public Boolean getBoolean() {
            return this.booleanEscaped;
        }
        /**
         * Gets the connectionGetResponse_lastHandshakeMember1_postQuantumMember1 property value. Composed type representation for type {@link ConnectionGetResponseLastHandshakeMember1PostQuantumMember1}
         * @return a {@link ConnectionGetResponseLastHandshakeMember1PostQuantumMember1}
         */
        @jakarta.annotation.Nullable
        public ConnectionGetResponseLastHandshakeMember1PostQuantumMember1 getConnectionGetResponseLastHandshakeMember1PostQuantumMember1() {
            return this.connectionGetResponseLastHandshakeMember1PostQuantumMember1;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getConnectionGetResponseLastHandshakeMember1PostQuantumMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getConnectionGetResponseLastHandshakeMember1PostQuantumMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            if (this.getBoolean() != null) {
                writer.writeBooleanValue(null, this.getBoolean());
            } else {
                writer.writeObjectValue(null, this.getConnectionGetResponseLastHandshakeMember1PostQuantumMember1());
            }
        }
        /**
         * Sets the boolean property value. Composed type representation for type {@link Boolean}
         * @param value Value to set for the boolean property.
         */
        public void setBoolean(@jakarta.annotation.Nullable final Boolean value) {
            this.booleanEscaped = value;
        }
        /**
         * Sets the connectionGetResponse_lastHandshakeMember1_postQuantumMember1 property value. Composed type representation for type {@link ConnectionGetResponseLastHandshakeMember1PostQuantumMember1}
         * @param value Value to set for the connectionGetResponse_lastHandshakeMember1_postQuantumMember1 property.
         */
        public void setConnectionGetResponseLastHandshakeMember1PostQuantumMember1(@jakarta.annotation.Nullable final ConnectionGetResponseLastHandshakeMember1PostQuantumMember1 value) {
            this.connectionGetResponseLastHandshakeMember1PostQuantumMember1 = value;
        }
    }
}
