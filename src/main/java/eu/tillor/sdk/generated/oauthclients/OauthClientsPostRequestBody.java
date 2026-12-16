package eu.tillor.sdk.generated.oauthclients;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class OauthClientsPostRequestBody implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The clientName property
     */
    private String clientName;
    /**
     * The public property
     */
    private Boolean publicEscaped;
    /**
     * The redirectUris property
     */
    private java.util.List<String> redirectUris;
    /**
     * The restriction property
     */
    private OauthClientsPostRequestBodyRestriction restriction;
    /**
     * Instantiates a new {@link OauthClientsPostRequestBody} and sets the default values.
     */
    public OauthClientsPostRequestBody() {
        this.setAdditionalData(new HashMap<>());
        this.setPublic(false);
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link OauthClientsPostRequestBody}
     */
    @jakarta.annotation.Nonnull
    public static OauthClientsPostRequestBody createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new OauthClientsPostRequestBody();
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
     * Gets the clientName property value. The clientName property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getClientName() {
        return this.clientName;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(4);
        deserializerMap.put("clientName", (n) -> { this.setClientName(n.getStringValue()); });
        deserializerMap.put("public", (n) -> { this.setPublic(n.getBooleanValue()); });
        deserializerMap.put("redirectUris", (n) -> { this.setRedirectUris(n.getCollectionOfPrimitiveValues(String.class)); });
        deserializerMap.put("restriction", (n) -> { this.setRestriction(n.getObjectValue(OauthClientsPostRequestBodyRestriction::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the public property value. The public property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getPublic() {
        return this.publicEscaped;
    }
    /**
     * Gets the redirectUris property value. The redirectUris property
     * @return a {@link java.util.List<String>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<String> getRedirectUris() {
        return this.redirectUris;
    }
    /**
     * Gets the restriction property value. The restriction property
     * @return a {@link OauthClientsPostRequestBodyRestriction}
     */
    @jakarta.annotation.Nullable
    public OauthClientsPostRequestBodyRestriction getRestriction() {
        return this.restriction;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("clientName", this.getClientName());
        writer.writeBooleanValue("public", this.getPublic());
        writer.writeCollectionOfPrimitiveValues("redirectUris", this.getRedirectUris());
        writer.writeObjectValue("restriction", this.getRestriction());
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
     * Sets the clientName property value. The clientName property
     * @param value Value to set for the clientName property.
     */
    public void setClientName(@jakarta.annotation.Nullable final String value) {
        this.clientName = value;
    }
    /**
     * Sets the public property value. The public property
     * @param value Value to set for the public property.
     */
    public void setPublic(@jakarta.annotation.Nullable final Boolean value) {
        this.publicEscaped = value;
    }
    /**
     * Sets the redirectUris property value. The redirectUris property
     * @param value Value to set for the redirectUris property.
     */
    public void setRedirectUris(@jakarta.annotation.Nullable final java.util.List<String> value) {
        this.redirectUris = value;
    }
    /**
     * Sets the restriction property value. The restriction property
     * @param value Value to set for the restriction property.
     */
    public void setRestriction(@jakarta.annotation.Nullable final OauthClientsPostRequestBodyRestriction value) {
        this.restriction = value;
    }
}
