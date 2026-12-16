package eu.tillor.sdk.generated.orgs.item.identitydocumentreader.connection;

import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class ConnectionGetResponseLastHandshake implements Parsable {
    /**
     * The lastHandshakeAt property
     */
    private OffsetDateTime lastHandshakeAt;
    /**
     * The postQuantum property
     */
    private Boolean postQuantum;
    /**
     * The protocol property
     */
    private String protocol;
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link ConnectionGetResponseLastHandshake}
     */
    @jakarta.annotation.Nonnull
    public static ConnectionGetResponseLastHandshake createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new ConnectionGetResponseLastHandshake();
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(3);
        deserializerMap.put("lastHandshakeAt", (n) -> { this.setLastHandshakeAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("postQuantum", (n) -> { this.setPostQuantum(n.getBooleanValue()); });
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
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getPostQuantum() {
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
        writer.writeBooleanValue("postQuantum", this.getPostQuantum());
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
    public void setPostQuantum(@jakarta.annotation.Nullable final Boolean value) {
        this.postQuantum = value;
    }
    /**
     * Sets the protocol property value. The protocol property
     * @param value Value to set for the protocol property.
     */
    public void setProtocol(@jakarta.annotation.Nullable final String value) {
        this.protocol = value;
    }
}
