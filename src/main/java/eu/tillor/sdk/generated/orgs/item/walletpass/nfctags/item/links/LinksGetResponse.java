package eu.tillor.sdk.generated.orgs.item.walletpass.nfctags.item.links;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class LinksGetResponse implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The appleUrl property
     */
    private String appleUrl;
    /**
     * The googleUrl property
     */
    private String googleUrl;
    /**
     * The personalUrl property
     */
    private String personalUrl;
    /**
     * Instantiates a new {@link LinksGetResponse} and sets the default values.
     */
    public LinksGetResponse() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link LinksGetResponse}
     */
    @jakarta.annotation.Nonnull
    public static LinksGetResponse createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new LinksGetResponse();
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
     * Gets the appleUrl property value. The appleUrl property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getAppleUrl() {
        return this.appleUrl;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(3);
        deserializerMap.put("appleUrl", (n) -> { this.setAppleUrl(n.getStringValue()); });
        deserializerMap.put("googleUrl", (n) -> { this.setGoogleUrl(n.getStringValue()); });
        deserializerMap.put("personalUrl", (n) -> { this.setPersonalUrl(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the googleUrl property value. The googleUrl property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getGoogleUrl() {
        return this.googleUrl;
    }
    /**
     * Gets the personalUrl property value. The personalUrl property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getPersonalUrl() {
        return this.personalUrl;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("appleUrl", this.getAppleUrl());
        writer.writeStringValue("googleUrl", this.getGoogleUrl());
        writer.writeStringValue("personalUrl", this.getPersonalUrl());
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
     * Sets the appleUrl property value. The appleUrl property
     * @param value Value to set for the appleUrl property.
     */
    public void setAppleUrl(@jakarta.annotation.Nullable final String value) {
        this.appleUrl = value;
    }
    /**
     * Sets the googleUrl property value. The googleUrl property
     * @param value Value to set for the googleUrl property.
     */
    public void setGoogleUrl(@jakarta.annotation.Nullable final String value) {
        this.googleUrl = value;
    }
    /**
     * Sets the personalUrl property value. The personalUrl property
     * @param value Value to set for the personalUrl property.
     */
    public void setPersonalUrl(@jakarta.annotation.Nullable final String value) {
        this.personalUrl = value;
    }
}
