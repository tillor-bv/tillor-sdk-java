package eu.tillor.sdk.generated.orgs.item.nfctags.registerprovision;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class RegisterProvisionPostResponse implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The personalUrl property
     */
    private String personalUrl;
    /**
     * The tag property
     */
    private RegisterProvisionPostResponseTag tag;
    /**
     * Instantiates a new {@link RegisterProvisionPostResponse} and sets the default values.
     */
    public RegisterProvisionPostResponse() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link RegisterProvisionPostResponse}
     */
    @jakarta.annotation.Nonnull
    public static RegisterProvisionPostResponse createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new RegisterProvisionPostResponse();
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(2);
        deserializerMap.put("personalUrl", (n) -> { this.setPersonalUrl(n.getStringValue()); });
        deserializerMap.put("tag", (n) -> { this.setTag(n.getObjectValue(RegisterProvisionPostResponseTag::createFromDiscriminatorValue)); });
        return deserializerMap;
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
     * Gets the tag property value. The tag property
     * @return a {@link RegisterProvisionPostResponseTag}
     */
    @jakarta.annotation.Nullable
    public RegisterProvisionPostResponseTag getTag() {
        return this.tag;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("personalUrl", this.getPersonalUrl());
        writer.writeObjectValue("tag", this.getTag());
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
     * Sets the personalUrl property value. The personalUrl property
     * @param value Value to set for the personalUrl property.
     */
    public void setPersonalUrl(@jakarta.annotation.Nullable final String value) {
        this.personalUrl = value;
    }
    /**
     * Sets the tag property value. The tag property
     * @param value Value to set for the tag property.
     */
    public void setTag(@jakarta.annotation.Nullable final RegisterProvisionPostResponseTag value) {
        this.tag = value;
    }
}
