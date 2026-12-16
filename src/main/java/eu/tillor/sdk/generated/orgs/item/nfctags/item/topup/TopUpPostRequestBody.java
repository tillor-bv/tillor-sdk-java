package eu.tillor.sdk.generated.orgs.item.nfctags.item.topup;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class TopUpPostRequestBody implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The amount property
     */
    private Double amount;
    /**
     * The method property
     */
    private TopUpPostRequestBodyMethod method;
    /**
     * The topupId property
     */
    private String topupId;
    /**
     * The verificationCode property
     */
    private String verificationCode;
    /**
     * Instantiates a new {@link TopUpPostRequestBody} and sets the default values.
     */
    public TopUpPostRequestBody() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link TopUpPostRequestBody}
     */
    @jakarta.annotation.Nonnull
    public static TopUpPostRequestBody createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new TopUpPostRequestBody();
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
     * Gets the amount property value. The amount property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getAmount() {
        return this.amount;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(4);
        deserializerMap.put("amount", (n) -> { this.setAmount(n.getDoubleValue()); });
        deserializerMap.put("method", (n) -> { this.setMethod(n.getEnumValue(TopUpPostRequestBodyMethod::forValue)); });
        deserializerMap.put("topupId", (n) -> { this.setTopupId(n.getStringValue()); });
        deserializerMap.put("verificationCode", (n) -> { this.setVerificationCode(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the method property value. The method property
     * @return a {@link TopUpPostRequestBodyMethod}
     */
    @jakarta.annotation.Nullable
    public TopUpPostRequestBodyMethod getMethod() {
        return this.method;
    }
    /**
     * Gets the topupId property value. The topupId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getTopupId() {
        return this.topupId;
    }
    /**
     * Gets the verificationCode property value. The verificationCode property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getVerificationCode() {
        return this.verificationCode;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeDoubleValue("amount", this.getAmount());
        writer.writeEnumValue("method", this.getMethod());
        writer.writeStringValue("topupId", this.getTopupId());
        writer.writeStringValue("verificationCode", this.getVerificationCode());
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
     * Sets the amount property value. The amount property
     * @param value Value to set for the amount property.
     */
    public void setAmount(@jakarta.annotation.Nullable final Double value) {
        this.amount = value;
    }
    /**
     * Sets the method property value. The method property
     * @param value Value to set for the method property.
     */
    public void setMethod(@jakarta.annotation.Nullable final TopUpPostRequestBodyMethod value) {
        this.method = value;
    }
    /**
     * Sets the topupId property value. The topupId property
     * @param value Value to set for the topupId property.
     */
    public void setTopupId(@jakarta.annotation.Nullable final String value) {
        this.topupId = value;
    }
    /**
     * Sets the verificationCode property value. The verificationCode property
     * @param value Value to set for the verificationCode property.
     */
    public void setVerificationCode(@jakarta.annotation.Nullable final String value) {
        this.verificationCode = value;
    }
}
