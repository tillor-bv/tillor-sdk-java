package eu.tillor.sdk.generated.orgs.item.connector.credentials;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class CredentialsGetResponse implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The clientId property
     */
    private String clientId;
    /**
     * The expiresAt property
     */
    private Double expiresAt;
    /**
     * The hostname property
     */
    private String hostname;
    /**
     * The jwt property
     */
    private String jwt;
    /**
     * The port property
     */
    private Double port;
    /**
     * The topicPrefix property
     */
    private String topicPrefix;
    /**
     * The username property
     */
    private String username;
    /**
     * Instantiates a new {@link CredentialsGetResponse} and sets the default values.
     */
    public CredentialsGetResponse() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CredentialsGetResponse}
     */
    @jakarta.annotation.Nonnull
    public static CredentialsGetResponse createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CredentialsGetResponse();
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
     * Gets the clientId property value. The clientId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getClientId() {
        return this.clientId;
    }
    /**
     * Gets the expiresAt property value. The expiresAt property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getExpiresAt() {
        return this.expiresAt;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(7);
        deserializerMap.put("clientId", (n) -> { this.setClientId(n.getStringValue()); });
        deserializerMap.put("expiresAt", (n) -> { this.setExpiresAt(n.getDoubleValue()); });
        deserializerMap.put("hostname", (n) -> { this.setHostname(n.getStringValue()); });
        deserializerMap.put("jwt", (n) -> { this.setJwt(n.getStringValue()); });
        deserializerMap.put("port", (n) -> { this.setPort(n.getDoubleValue()); });
        deserializerMap.put("topicPrefix", (n) -> { this.setTopicPrefix(n.getStringValue()); });
        deserializerMap.put("username", (n) -> { this.setUsername(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the hostname property value. The hostname property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getHostname() {
        return this.hostname;
    }
    /**
     * Gets the jwt property value. The jwt property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getJwt() {
        return this.jwt;
    }
    /**
     * Gets the port property value. The port property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getPort() {
        return this.port;
    }
    /**
     * Gets the topicPrefix property value. The topicPrefix property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getTopicPrefix() {
        return this.topicPrefix;
    }
    /**
     * Gets the username property value. The username property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getUsername() {
        return this.username;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("clientId", this.getClientId());
        writer.writeDoubleValue("expiresAt", this.getExpiresAt());
        writer.writeStringValue("hostname", this.getHostname());
        writer.writeStringValue("jwt", this.getJwt());
        writer.writeDoubleValue("port", this.getPort());
        writer.writeStringValue("topicPrefix", this.getTopicPrefix());
        writer.writeStringValue("username", this.getUsername());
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
     * Sets the clientId property value. The clientId property
     * @param value Value to set for the clientId property.
     */
    public void setClientId(@jakarta.annotation.Nullable final String value) {
        this.clientId = value;
    }
    /**
     * Sets the expiresAt property value. The expiresAt property
     * @param value Value to set for the expiresAt property.
     */
    public void setExpiresAt(@jakarta.annotation.Nullable final Double value) {
        this.expiresAt = value;
    }
    /**
     * Sets the hostname property value. The hostname property
     * @param value Value to set for the hostname property.
     */
    public void setHostname(@jakarta.annotation.Nullable final String value) {
        this.hostname = value;
    }
    /**
     * Sets the jwt property value. The jwt property
     * @param value Value to set for the jwt property.
     */
    public void setJwt(@jakarta.annotation.Nullable final String value) {
        this.jwt = value;
    }
    /**
     * Sets the port property value. The port property
     * @param value Value to set for the port property.
     */
    public void setPort(@jakarta.annotation.Nullable final Double value) {
        this.port = value;
    }
    /**
     * Sets the topicPrefix property value. The topicPrefix property
     * @param value Value to set for the topicPrefix property.
     */
    public void setTopicPrefix(@jakarta.annotation.Nullable final String value) {
        this.topicPrefix = value;
    }
    /**
     * Sets the username property value. The username property
     * @param value Value to set for the username property.
     */
    public void setUsername(@jakarta.annotation.Nullable final String value) {
        this.username = value;
    }
}
