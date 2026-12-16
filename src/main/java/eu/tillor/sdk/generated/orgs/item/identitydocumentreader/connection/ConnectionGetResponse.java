package eu.tillor.sdk.generated.orgs.item.identitydocumentreader.connection;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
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
}
