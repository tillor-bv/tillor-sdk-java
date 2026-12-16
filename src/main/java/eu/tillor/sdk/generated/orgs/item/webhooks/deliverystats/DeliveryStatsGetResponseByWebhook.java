package eu.tillor.sdk.generated.orgs.item.webhooks.deliverystats;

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
    private DeliveryStatsGetResponseByWebhookLastError lastError;
    /**
     * The lastPayload property
     */
    private DeliveryStatsGetResponseByWebhookLastPayload lastPayload;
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
        deserializerMap.put("lastError", (n) -> { this.setLastError(n.getObjectValue(DeliveryStatsGetResponseByWebhookLastError::createFromDiscriminatorValue)); });
        deserializerMap.put("lastPayload", (n) -> { this.setLastPayload(n.getObjectValue(DeliveryStatsGetResponseByWebhookLastPayload::createFromDiscriminatorValue)); });
        deserializerMap.put("pendingRetry", (n) -> { this.setPendingRetry(n.getIntegerValue()); });
        deserializerMap.put("permanentlyFailed", (n) -> { this.setPermanentlyFailed(n.getIntegerValue()); });
        deserializerMap.put("url", (n) -> { this.setUrl(n.getStringValue()); });
        deserializerMap.put("webhookId", (n) -> { this.setWebhookId(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the lastError property value. The lastError property
     * @return a {@link DeliveryStatsGetResponseByWebhookLastError}
     */
    @jakarta.annotation.Nullable
    public DeliveryStatsGetResponseByWebhookLastError getLastError() {
        return this.lastError;
    }
    /**
     * Gets the lastPayload property value. The lastPayload property
     * @return a {@link DeliveryStatsGetResponseByWebhookLastPayload}
     */
    @jakarta.annotation.Nullable
    public DeliveryStatsGetResponseByWebhookLastPayload getLastPayload() {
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
        writer.writeObjectValue("lastError", this.getLastError());
        writer.writeObjectValue("lastPayload", this.getLastPayload());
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
    public void setLastError(@jakarta.annotation.Nullable final DeliveryStatsGetResponseByWebhookLastError value) {
        this.lastError = value;
    }
    /**
     * Sets the lastPayload property value. The lastPayload property
     * @param value Value to set for the lastPayload property.
     */
    public void setLastPayload(@jakarta.annotation.Nullable final DeliveryStatsGetResponseByWebhookLastPayload value) {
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
    /**
     * Composed type wrapper for classes {@link DeliveryStatsGetResponseByWebhookLastErrorMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class DeliveryStatsGetResponseByWebhookLastError implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link DeliveryStatsGetResponseByWebhookLastErrorMember1}
         */
        private DeliveryStatsGetResponseByWebhookLastErrorMember1 deliveryStatsGetResponseByWebhookLastErrorMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link DeliveryStatsGetResponseByWebhookLastError}
         */
        @jakarta.annotation.Nonnull
        public static DeliveryStatsGetResponseByWebhookLastError createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final DeliveryStatsGetResponseByWebhookLastError result = new DeliveryStatsGetResponseByWebhookLastError();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setDeliveryStatsGetResponseByWebhookLastErrorMember1(new DeliveryStatsGetResponseByWebhookLastErrorMember1());
            }
            return result;
        }
        /**
         * Gets the deliveryStatsGetResponse_byWebhook_lastErrorMember1 property value. Composed type representation for type {@link DeliveryStatsGetResponseByWebhookLastErrorMember1}
         * @return a {@link DeliveryStatsGetResponseByWebhookLastErrorMember1}
         */
        @jakarta.annotation.Nullable
        public DeliveryStatsGetResponseByWebhookLastErrorMember1 getDeliveryStatsGetResponseByWebhookLastErrorMember1() {
            return this.deliveryStatsGetResponseByWebhookLastErrorMember1;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getDeliveryStatsGetResponseByWebhookLastErrorMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getDeliveryStatsGetResponseByWebhookLastErrorMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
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
                writer.writeObjectValue(null, this.getDeliveryStatsGetResponseByWebhookLastErrorMember1());
            }
        }
        /**
         * Sets the deliveryStatsGetResponse_byWebhook_lastErrorMember1 property value. Composed type representation for type {@link DeliveryStatsGetResponseByWebhookLastErrorMember1}
         * @param value Value to set for the deliveryStatsGetResponse_byWebhook_lastErrorMember1 property.
         */
        public void setDeliveryStatsGetResponseByWebhookLastErrorMember1(@jakarta.annotation.Nullable final DeliveryStatsGetResponseByWebhookLastErrorMember1 value) {
            this.deliveryStatsGetResponseByWebhookLastErrorMember1 = value;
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
     * Composed type wrapper for classes {@link DeliveryStatsGetResponseByWebhookLastPayloadMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class DeliveryStatsGetResponseByWebhookLastPayload implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link DeliveryStatsGetResponseByWebhookLastPayloadMember1}
         */
        private DeliveryStatsGetResponseByWebhookLastPayloadMember1 deliveryStatsGetResponseByWebhookLastPayloadMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link DeliveryStatsGetResponseByWebhookLastPayload}
         */
        @jakarta.annotation.Nonnull
        public static DeliveryStatsGetResponseByWebhookLastPayload createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final DeliveryStatsGetResponseByWebhookLastPayload result = new DeliveryStatsGetResponseByWebhookLastPayload();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setDeliveryStatsGetResponseByWebhookLastPayloadMember1(new DeliveryStatsGetResponseByWebhookLastPayloadMember1());
            }
            return result;
        }
        /**
         * Gets the deliveryStatsGetResponse_byWebhook_lastPayloadMember1 property value. Composed type representation for type {@link DeliveryStatsGetResponseByWebhookLastPayloadMember1}
         * @return a {@link DeliveryStatsGetResponseByWebhookLastPayloadMember1}
         */
        @jakarta.annotation.Nullable
        public DeliveryStatsGetResponseByWebhookLastPayloadMember1 getDeliveryStatsGetResponseByWebhookLastPayloadMember1() {
            return this.deliveryStatsGetResponseByWebhookLastPayloadMember1;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getDeliveryStatsGetResponseByWebhookLastPayloadMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getDeliveryStatsGetResponseByWebhookLastPayloadMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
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
                writer.writeObjectValue(null, this.getDeliveryStatsGetResponseByWebhookLastPayloadMember1());
            }
        }
        /**
         * Sets the deliveryStatsGetResponse_byWebhook_lastPayloadMember1 property value. Composed type representation for type {@link DeliveryStatsGetResponseByWebhookLastPayloadMember1}
         * @param value Value to set for the deliveryStatsGetResponse_byWebhook_lastPayloadMember1 property.
         */
        public void setDeliveryStatsGetResponseByWebhookLastPayloadMember1(@jakarta.annotation.Nullable final DeliveryStatsGetResponseByWebhookLastPayloadMember1 value) {
            this.deliveryStatsGetResponseByWebhookLastPayloadMember1 = value;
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
