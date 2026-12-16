package eu.tillor.sdk.generated.orgs.item.webhooks.deliverystats;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class DeliveryStatsGetResponse implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The byWebhook property
     */
    private java.util.List<DeliveryStatsGetResponseByWebhook> byWebhook;
    /**
     * The pendingRetry property
     */
    private Integer pendingRetry;
    /**
     * The permanentlyFailed property
     */
    private Integer permanentlyFailed;
    /**
     * Instantiates a new {@link DeliveryStatsGetResponse} and sets the default values.
     */
    public DeliveryStatsGetResponse() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link DeliveryStatsGetResponse}
     */
    @jakarta.annotation.Nonnull
    public static DeliveryStatsGetResponse createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new DeliveryStatsGetResponse();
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
     * Gets the byWebhook property value. The byWebhook property
     * @return a {@link java.util.List<DeliveryStatsGetResponseByWebhook>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<DeliveryStatsGetResponseByWebhook> getByWebhook() {
        return this.byWebhook;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(3);
        deserializerMap.put("byWebhook", (n) -> { this.setByWebhook(n.getCollectionOfObjectValues(DeliveryStatsGetResponseByWebhook::createFromDiscriminatorValue)); });
        deserializerMap.put("pendingRetry", (n) -> { this.setPendingRetry(n.getIntegerValue()); });
        deserializerMap.put("permanentlyFailed", (n) -> { this.setPermanentlyFailed(n.getIntegerValue()); });
        return deserializerMap;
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
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeCollectionOfObjectValues("byWebhook", this.getByWebhook());
        writer.writeIntegerValue("pendingRetry", this.getPendingRetry());
        writer.writeIntegerValue("permanentlyFailed", this.getPermanentlyFailed());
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
     * Sets the byWebhook property value. The byWebhook property
     * @param value Value to set for the byWebhook property.
     */
    public void setByWebhook(@jakarta.annotation.Nullable final java.util.List<DeliveryStatsGetResponseByWebhook> value) {
        this.byWebhook = value;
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
}
