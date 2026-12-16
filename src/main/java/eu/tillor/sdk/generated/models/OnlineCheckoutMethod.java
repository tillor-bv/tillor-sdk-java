package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class OnlineCheckoutMethod implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The method property
     */
    private OnlineCheckoutMethodMethod method;
    /**
     * The providerMethodId property
     */
    private String providerMethodId;
    /**
     * Instantiates a new {@link OnlineCheckoutMethod} and sets the default values.
     */
    public OnlineCheckoutMethod() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link OnlineCheckoutMethod}
     */
    @jakarta.annotation.Nonnull
    public static OnlineCheckoutMethod createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new OnlineCheckoutMethod();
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
        deserializerMap.put("method", (n) -> { this.setMethod(n.getEnumValue(OnlineCheckoutMethodMethod::forValue)); });
        deserializerMap.put("providerMethodId", (n) -> { this.setProviderMethodId(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the method property value. The method property
     * @return a {@link OnlineCheckoutMethodMethod}
     */
    @jakarta.annotation.Nullable
    public OnlineCheckoutMethodMethod getMethod() {
        return this.method;
    }
    /**
     * Gets the providerMethodId property value. The providerMethodId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getProviderMethodId() {
        return this.providerMethodId;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeEnumValue("method", this.getMethod());
        writer.writeStringValue("providerMethodId", this.getProviderMethodId());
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
     * Sets the method property value. The method property
     * @param value Value to set for the method property.
     */
    public void setMethod(@jakarta.annotation.Nullable final OnlineCheckoutMethodMethod value) {
        this.method = value;
    }
    /**
     * Sets the providerMethodId property value. The providerMethodId property
     * @param value Value to set for the providerMethodId property.
     */
    public void setProviderMethodId(@jakarta.annotation.Nullable final String value) {
        this.providerMethodId = value;
    }
}
