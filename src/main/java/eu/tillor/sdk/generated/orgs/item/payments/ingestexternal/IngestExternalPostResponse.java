package eu.tillor.sdk.generated.orgs.item.payments.ingestexternal;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class IngestExternalPostResponse implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The created property
     */
    private Boolean created;
    /**
     * The payment property
     */
    private IngestExternalPostResponsePayment payment;
    /**
     * Instantiates a new {@link IngestExternalPostResponse} and sets the default values.
     */
    public IngestExternalPostResponse() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link IngestExternalPostResponse}
     */
    @jakarta.annotation.Nonnull
    public static IngestExternalPostResponse createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new IngestExternalPostResponse();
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
     * Gets the created property value. The created property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getCreated() {
        return this.created;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(2);
        deserializerMap.put("created", (n) -> { this.setCreated(n.getBooleanValue()); });
        deserializerMap.put("payment", (n) -> { this.setPayment(n.getObjectValue(IngestExternalPostResponsePayment::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the payment property value. The payment property
     * @return a {@link IngestExternalPostResponsePayment}
     */
    @jakarta.annotation.Nullable
    public IngestExternalPostResponsePayment getPayment() {
        return this.payment;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeBooleanValue("created", this.getCreated());
        writer.writeObjectValue("payment", this.getPayment());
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
     * Sets the created property value. The created property
     * @param value Value to set for the created property.
     */
    public void setCreated(@jakarta.annotation.Nullable final Boolean value) {
        this.created = value;
    }
    /**
     * Sets the payment property value. The payment property
     * @param value Value to set for the payment property.
     */
    public void setPayment(@jakarta.annotation.Nullable final IngestExternalPostResponsePayment value) {
        this.payment = value;
    }
}
