package eu.tillor.sdk.generated.orgs.item.booking.embed;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class EmbedGetResponse implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The appUrl property
     */
    private String appUrl;
    /**
     * The hostedUrl property
     */
    private String hostedUrl;
    /**
     * The orgId property
     */
    private String orgId;
    /**
     * The snippet property
     */
    private String snippet;
    /**
     * The widgetPublicKey property
     */
    private String widgetPublicKey;
    /**
     * Instantiates a new {@link EmbedGetResponse} and sets the default values.
     */
    public EmbedGetResponse() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link EmbedGetResponse}
     */
    @jakarta.annotation.Nonnull
    public static EmbedGetResponse createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new EmbedGetResponse();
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
     * Gets the appUrl property value. The appUrl property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getAppUrl() {
        return this.appUrl;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(5);
        deserializerMap.put("appUrl", (n) -> { this.setAppUrl(n.getStringValue()); });
        deserializerMap.put("hostedUrl", (n) -> { this.setHostedUrl(n.getStringValue()); });
        deserializerMap.put("orgId", (n) -> { this.setOrgId(n.getStringValue()); });
        deserializerMap.put("snippet", (n) -> { this.setSnippet(n.getStringValue()); });
        deserializerMap.put("widgetPublicKey", (n) -> { this.setWidgetPublicKey(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the hostedUrl property value. The hostedUrl property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getHostedUrl() {
        return this.hostedUrl;
    }
    /**
     * Gets the orgId property value. The orgId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getOrgId() {
        return this.orgId;
    }
    /**
     * Gets the snippet property value. The snippet property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getSnippet() {
        return this.snippet;
    }
    /**
     * Gets the widgetPublicKey property value. The widgetPublicKey property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getWidgetPublicKey() {
        return this.widgetPublicKey;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("appUrl", this.getAppUrl());
        writer.writeStringValue("hostedUrl", this.getHostedUrl());
        writer.writeStringValue("orgId", this.getOrgId());
        writer.writeStringValue("snippet", this.getSnippet());
        writer.writeStringValue("widgetPublicKey", this.getWidgetPublicKey());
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
     * Sets the appUrl property value. The appUrl property
     * @param value Value to set for the appUrl property.
     */
    public void setAppUrl(@jakarta.annotation.Nullable final String value) {
        this.appUrl = value;
    }
    /**
     * Sets the hostedUrl property value. The hostedUrl property
     * @param value Value to set for the hostedUrl property.
     */
    public void setHostedUrl(@jakarta.annotation.Nullable final String value) {
        this.hostedUrl = value;
    }
    /**
     * Sets the orgId property value. The orgId property
     * @param value Value to set for the orgId property.
     */
    public void setOrgId(@jakarta.annotation.Nullable final String value) {
        this.orgId = value;
    }
    /**
     * Sets the snippet property value. The snippet property
     * @param value Value to set for the snippet property.
     */
    public void setSnippet(@jakarta.annotation.Nullable final String value) {
        this.snippet = value;
    }
    /**
     * Sets the widgetPublicKey property value. The widgetPublicKey property
     * @param value Value to set for the widgetPublicKey property.
     */
    public void setWidgetPublicKey(@jakarta.annotation.Nullable final String value) {
        this.widgetPublicKey = value;
    }
}
