package eu.tillor.sdk.generated.orgs.item.automations.item.webhookurl;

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
public class WebhookUrlGetResponse implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The url property
     */
    private WebhookUrlGetResponseUrl url;
    /**
     * Instantiates a new {@link WebhookUrlGetResponse} and sets the default values.
     */
    public WebhookUrlGetResponse() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link WebhookUrlGetResponse}
     */
    @jakarta.annotation.Nonnull
    public static WebhookUrlGetResponse createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new WebhookUrlGetResponse();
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
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(1);
        deserializerMap.put("url", (n) -> { this.setUrl(n.getObjectValue(WebhookUrlGetResponseUrl::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the url property value. The url property
     * @return a {@link WebhookUrlGetResponseUrl}
     */
    @jakarta.annotation.Nullable
    public WebhookUrlGetResponseUrl getUrl() {
        return this.url;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("url", this.getUrl());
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
     * Sets the url property value. The url property
     * @param value Value to set for the url property.
     */
    public void setUrl(@jakarta.annotation.Nullable final WebhookUrlGetResponseUrl value) {
        this.url = value;
    }
    /**
     * Composed type wrapper for classes {@link String}, {@link WebhookUrlGetResponseUrlMember1}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class WebhookUrlGetResponseUrl implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Composed type representation for type {@link WebhookUrlGetResponseUrlMember1}
         */
        private WebhookUrlGetResponseUrlMember1 webhookUrlGetResponseUrlMember1;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link WebhookUrlGetResponseUrl}
         */
        @jakarta.annotation.Nonnull
        public static WebhookUrlGetResponseUrl createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final WebhookUrlGetResponseUrl result = new WebhookUrlGetResponseUrl();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setWebhookUrlGetResponseUrlMember1(new WebhookUrlGetResponseUrlMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getWebhookUrlGetResponseUrlMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getWebhookUrlGetResponseUrlMember1());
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
         * Gets the webhookUrlGetResponse_urlMember1 property value. Composed type representation for type {@link WebhookUrlGetResponseUrlMember1}
         * @return a {@link WebhookUrlGetResponseUrlMember1}
         */
        @jakarta.annotation.Nullable
        public WebhookUrlGetResponseUrlMember1 getWebhookUrlGetResponseUrlMember1() {
            return this.webhookUrlGetResponseUrlMember1;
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
                writer.writeObjectValue(null, this.getWebhookUrlGetResponseUrlMember1());
            }
        }
        /**
         * Sets the string property value. Composed type representation for type {@link String}
         * @param value Value to set for the string property.
         */
        public void setString(@jakarta.annotation.Nullable final String value) {
            this.string = value;
        }
        /**
         * Sets the webhookUrlGetResponse_urlMember1 property value. Composed type representation for type {@link WebhookUrlGetResponseUrlMember1}
         * @param value Value to set for the webhookUrlGetResponse_urlMember1 property.
         */
        public void setWebhookUrlGetResponseUrlMember1(@jakarta.annotation.Nullable final WebhookUrlGetResponseUrlMember1 value) {
            this.webhookUrlGetResponseUrlMember1 = value;
        }
    }
}
