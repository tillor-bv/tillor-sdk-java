package eu.tillor.sdk.generated.orgs.item.signaturerequests.signers.item.tabletsession;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class TabletSessionPostResponse implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The requestTitle property
     */
    private String requestTitle;
    /**
     * The signerName property
     */
    private String signerName;
    /**
     * The signerRole property
     */
    private String signerRole;
    /**
     * The url property
     */
    private String url;
    /**
     * Instantiates a new {@link TabletSessionPostResponse} and sets the default values.
     */
    public TabletSessionPostResponse() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link TabletSessionPostResponse}
     */
    @jakarta.annotation.Nonnull
    public static TabletSessionPostResponse createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new TabletSessionPostResponse();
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(4);
        deserializerMap.put("requestTitle", (n) -> { this.setRequestTitle(n.getStringValue()); });
        deserializerMap.put("signerName", (n) -> { this.setSignerName(n.getStringValue()); });
        deserializerMap.put("signerRole", (n) -> { this.setSignerRole(n.getStringValue()); });
        deserializerMap.put("url", (n) -> { this.setUrl(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the requestTitle property value. The requestTitle property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getRequestTitle() {
        return this.requestTitle;
    }
    /**
     * Gets the signerName property value. The signerName property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getSignerName() {
        return this.signerName;
    }
    /**
     * Gets the signerRole property value. The signerRole property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getSignerRole() {
        return this.signerRole;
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
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("requestTitle", this.getRequestTitle());
        writer.writeStringValue("signerName", this.getSignerName());
        writer.writeStringValue("signerRole", this.getSignerRole());
        writer.writeStringValue("url", this.getUrl());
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
     * Sets the requestTitle property value. The requestTitle property
     * @param value Value to set for the requestTitle property.
     */
    public void setRequestTitle(@jakarta.annotation.Nullable final String value) {
        this.requestTitle = value;
    }
    /**
     * Sets the signerName property value. The signerName property
     * @param value Value to set for the signerName property.
     */
    public void setSignerName(@jakarta.annotation.Nullable final String value) {
        this.signerName = value;
    }
    /**
     * Sets the signerRole property value. The signerRole property
     * @param value Value to set for the signerRole property.
     */
    public void setSignerRole(@jakarta.annotation.Nullable final String value) {
        this.signerRole = value;
    }
    /**
     * Sets the url property value. The url property
     * @param value Value to set for the url property.
     */
    public void setUrl(@jakarta.annotation.Nullable final String value) {
        this.url = value;
    }
}
