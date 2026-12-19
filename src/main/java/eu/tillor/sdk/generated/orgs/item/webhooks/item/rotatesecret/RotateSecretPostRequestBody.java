package eu.tillor.sdk.generated.orgs.item.webhooks.item.rotatesecret;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class RotateSecretPostRequestBody implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * Relations to add to the response, as repeated keys (`include=a&amp;include=b`); one value or a comma-separated list works too.
     */
    private java.util.List<RotateSecretPostRequestBodyInclude> include;
    /**
     * Instantiates a new {@link RotateSecretPostRequestBody} and sets the default values.
     */
    public RotateSecretPostRequestBody() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link RotateSecretPostRequestBody}
     */
    @jakarta.annotation.Nonnull
    public static RotateSecretPostRequestBody createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new RotateSecretPostRequestBody();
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
        deserializerMap.put("include", (n) -> { this.setInclude(n.getCollectionOfEnumValues(RotateSecretPostRequestBodyInclude::forValue)); });
        return deserializerMap;
    }
    /**
     * Gets the include property value. Relations to add to the response, as repeated keys (`include=a&amp;include=b`); one value or a comma-separated list works too.
     * @return a {@link java.util.List<RotateSecretPostRequestBodyInclude>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<RotateSecretPostRequestBodyInclude> getInclude() {
        return this.include;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeCollectionOfEnumValues("include", this.getInclude());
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
     * Sets the include property value. Relations to add to the response, as repeated keys (`include=a&amp;include=b`); one value or a comma-separated list works too.
     * @param value Value to set for the include property.
     */
    public void setInclude(@jakarta.annotation.Nullable final java.util.List<RotateSecretPostRequestBodyInclude> value) {
        this.include = value;
    }
}
