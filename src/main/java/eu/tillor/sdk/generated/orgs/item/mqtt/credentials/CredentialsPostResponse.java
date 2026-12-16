package eu.tillor.sdk.generated.orgs.item.mqtt.credentials;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class CredentialsPostResponse implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The brokerUrl property
     */
    private String brokerUrl;
    /**
     * The clientId property
     */
    private String clientId;
    /**
     * The expiresAt property
     */
    private Double expiresAt;
    /**
     * The token property
     */
    private String token;
    /**
     * The topicPrefix property
     */
    private String topicPrefix;
    /**
     * Instantiates a new {@link CredentialsPostResponse} and sets the default values.
     */
    public CredentialsPostResponse() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CredentialsPostResponse}
     */
    @jakarta.annotation.Nonnull
    public static CredentialsPostResponse createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CredentialsPostResponse();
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
     * Gets the brokerUrl property value. The brokerUrl property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getBrokerUrl() {
        return this.brokerUrl;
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(5);
        deserializerMap.put("brokerUrl", (n) -> { this.setBrokerUrl(n.getStringValue()); });
        deserializerMap.put("clientId", (n) -> { this.setClientId(n.getStringValue()); });
        deserializerMap.put("expiresAt", (n) -> { this.setExpiresAt(n.getDoubleValue()); });
        deserializerMap.put("token", (n) -> { this.setToken(n.getStringValue()); });
        deserializerMap.put("topicPrefix", (n) -> { this.setTopicPrefix(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the token property value. The token property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getToken() {
        return this.token;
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
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("brokerUrl", this.getBrokerUrl());
        writer.writeStringValue("clientId", this.getClientId());
        writer.writeDoubleValue("expiresAt", this.getExpiresAt());
        writer.writeStringValue("token", this.getToken());
        writer.writeStringValue("topicPrefix", this.getTopicPrefix());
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
     * Sets the brokerUrl property value. The brokerUrl property
     * @param value Value to set for the brokerUrl property.
     */
    public void setBrokerUrl(@jakarta.annotation.Nullable final String value) {
        this.brokerUrl = value;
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
     * Sets the token property value. The token property
     * @param value Value to set for the token property.
     */
    public void setToken(@jakarta.annotation.Nullable final String value) {
        this.token = value;
    }
    /**
     * Sets the topicPrefix property value. The topicPrefix property
     * @param value Value to set for the topicPrefix property.
     */
    public void setTopicPrefix(@jakarta.annotation.Nullable final String value) {
        this.topicPrefix = value;
    }
}
