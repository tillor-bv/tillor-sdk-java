package eu.tillor.sdk.generated.orgs.item.webhooks.deliverystats;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class DeliveryStatsGetResponseByWebhook implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The enabled property
     */
    private Boolean enabled;
    /**
     * The lastError property
     */
    private String lastError;
    /**
     * The lastPayload property
     */
    private String lastPayload;
    /**
     * The pendingRetry property
     */
    private Integer pendingRetry;
    /**
     * The permanentlyFailed property
     */
    private Integer permanentlyFailed;
    /**
     * The url property
     */
    private String url;
    /**
     * The webhookId property
     */
    private String webhookId;
    /**
     * Instantiates a new {@link DeliveryStatsGetResponseByWebhook} and sets the default values.
     */
    public DeliveryStatsGetResponseByWebhook() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link DeliveryStatsGetResponseByWebhook}
     */
    @jakarta.annotation.Nonnull
    public static DeliveryStatsGetResponseByWebhook createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new DeliveryStatsGetResponseByWebhook();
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
     * Gets the enabled property value. The enabled property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getEnabled() {
        return this.enabled;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(7);
        deserializerMap.put("enabled", (n) -> { this.setEnabled(n.getBooleanValue()); });
        deserializerMap.put("lastError", (n) -> { this.setLastError(n.getStringValue()); });
        deserializerMap.put("lastPayload", (n) -> { this.setLastPayload(n.getStringValue()); });
        deserializerMap.put("pendingRetry", (n) -> { this.setPendingRetry(n.getIntegerValue()); });
        deserializerMap.put("permanentlyFailed", (n) -> { this.setPermanentlyFailed(n.getIntegerValue()); });
        deserializerMap.put("url", (n) -> { this.setUrl(n.getStringValue()); });
        deserializerMap.put("webhookId", (n) -> { this.setWebhookId(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the lastError property value. The lastError property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getLastError() {
        return this.lastError;
    }
    /**
     * Gets the lastPayload property value. The lastPayload property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getLastPayload() {
        return this.lastPayload;
    }
    /**
     * Gets the pendingRetry property value. The pendingRetry property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getPendingRetry() {
        return this.pendingRetry;
    }
    /**
     * Gets the permanentlyFailed property value. The permanentlyFailed property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getPermanentlyFailed() {
        return this.permanentlyFailed;
    }
    /**
     * Gets the url property value. The url property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getUrl() {
        return this.url;
    }
    /**
     * Gets the webhookId property value. The webhookId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getWebhookId() {
        return this.webhookId;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeBooleanValue("enabled", this.getEnabled());
        writer.writeStringValue("lastError", this.getLastError());
        writer.writeStringValue("lastPayload", this.getLastPayload());
        writer.writeIntegerValue("pendingRetry", this.getPendingRetry());
        writer.writeIntegerValue("permanentlyFailed", this.getPermanentlyFailed());
        writer.writeStringValue("url", this.getUrl());
        writer.writeStringValue("webhookId", this.getWebhookId());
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
     * Sets the enabled property value. The enabled property
     * @param value Value to set for the enabled property.
     */
    public void setEnabled(@jakarta.annotation.Nullable final Boolean value) {
        this.enabled = value;
    }
    /**
     * Sets the lastError property value. The lastError property
     * @param value Value to set for the lastError property.
     */
    public void setLastError(@jakarta.annotation.Nullable final String value) {
        this.lastError = value;
    }
    /**
     * Sets the lastPayload property value. The lastPayload property
     * @param value Value to set for the lastPayload property.
     */
    public void setLastPayload(@jakarta.annotation.Nullable final String value) {
        this.lastPayload = value;
    }
    /**
     * Sets the pendingRetry property value. The pendingRetry property
     * @param value Value to set for the pendingRetry property.
     */
    public void setPendingRetry(@jakarta.annotation.Nullable final Integer value) {
        this.pendingRetry = value;
    }
    /**
     * Sets the permanentlyFailed property value. The permanentlyFailed property
     * @param value Value to set for the permanentlyFailed property.
     */
    public void setPermanentlyFailed(@jakarta.annotation.Nullable final Integer value) {
        this.permanentlyFailed = value;
    }
    /**
     * Sets the url property value. The url property
     * @param value Value to set for the url property.
     */
    public void setUrl(@jakarta.annotation.Nullable final String value) {
        this.url = value;
    }
    /**
     * Sets the webhookId property value. The webhookId property
     * @param value Value to set for the webhookId property.
     */
    public void setWebhookId(@jakarta.annotation.Nullable final String value) {
        this.webhookId = value;
    }
}
