package eu.tillor.sdk.generated.orgs.item.walletpass.nfctags.status;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class StatusGetResponse implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The apple property
     */
    private StatusGetResponseApple apple;
    /**
     * The google property
     */
    private StatusGetResponseGoogle google;
    /**
     * Instantiates a new {@link StatusGetResponse} and sets the default values.
     */
    public StatusGetResponse() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link StatusGetResponse}
     */
    @jakarta.annotation.Nonnull
    public static StatusGetResponse createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new StatusGetResponse();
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
     * Gets the apple property value. The apple property
     * @return a {@link StatusGetResponseApple}
     */
    @jakarta.annotation.Nullable
    public StatusGetResponseApple getApple() {
        return this.apple;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(2);
        deserializerMap.put("apple", (n) -> { this.setApple(n.getObjectValue(StatusGetResponseApple::createFromDiscriminatorValue)); });
        deserializerMap.put("google", (n) -> { this.setGoogle(n.getObjectValue(StatusGetResponseGoogle::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the google property value. The google property
     * @return a {@link StatusGetResponseGoogle}
     */
    @jakarta.annotation.Nullable
    public StatusGetResponseGoogle getGoogle() {
        return this.google;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("apple", this.getApple());
        writer.writeObjectValue("google", this.getGoogle());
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
     * Sets the apple property value. The apple property
     * @param value Value to set for the apple property.
     */
    public void setApple(@jakarta.annotation.Nullable final StatusGetResponseApple value) {
        this.apple = value;
    }
    /**
     * Sets the google property value. The google property
     * @param value Value to set for the google property.
     */
    public void setGoogle(@jakarta.annotation.Nullable final StatusGetResponseGoogle value) {
        this.google = value;
    }
}
