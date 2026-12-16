package eu.tillor.sdk.generated.orgs.item.mandateagreements;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class MandateAgreementsPostRequestBody implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The customerId property
     */
    private String customerId;
    /**
     * The delivery property
     */
    private MandateAgreementsPostRequestBodyDelivery delivery;
    /**
     * The iban property
     */
    private String iban;
    /**
     * Instantiates a new {@link MandateAgreementsPostRequestBody} and sets the default values.
     */
    public MandateAgreementsPostRequestBody() {
        this.setAdditionalData(new HashMap<>());
        this.setDelivery(MandateAgreementsPostRequestBodyDelivery.forValue("email"));
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link MandateAgreementsPostRequestBody}
     */
    @jakarta.annotation.Nonnull
    public static MandateAgreementsPostRequestBody createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new MandateAgreementsPostRequestBody();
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
     * Gets the customerId property value. The customerId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCustomerId() {
        return this.customerId;
    }
    /**
     * Gets the delivery property value. The delivery property
     * @return a {@link MandateAgreementsPostRequestBodyDelivery}
     */
    @jakarta.annotation.Nullable
    public MandateAgreementsPostRequestBodyDelivery getDelivery() {
        return this.delivery;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(3);
        deserializerMap.put("customerId", (n) -> { this.setCustomerId(n.getStringValue()); });
        deserializerMap.put("delivery", (n) -> { this.setDelivery(n.getEnumValue(MandateAgreementsPostRequestBodyDelivery::forValue)); });
        deserializerMap.put("iban", (n) -> { this.setIban(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the iban property value. The iban property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getIban() {
        return this.iban;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("customerId", this.getCustomerId());
        writer.writeEnumValue("delivery", this.getDelivery());
        writer.writeStringValue("iban", this.getIban());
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
     * Sets the customerId property value. The customerId property
     * @param value Value to set for the customerId property.
     */
    public void setCustomerId(@jakarta.annotation.Nullable final String value) {
        this.customerId = value;
    }
    /**
     * Sets the delivery property value. The delivery property
     * @param value Value to set for the delivery property.
     */
    public void setDelivery(@jakarta.annotation.Nullable final MandateAgreementsPostRequestBodyDelivery value) {
        this.delivery = value;
    }
    /**
     * Sets the iban property value. The iban property
     * @param value Value to set for the iban property.
     */
    public void setIban(@jakarta.annotation.Nullable final String value) {
        this.iban = value;
    }
}
