package eu.tillor.sdk.generated.orgs.item.invoices.item.paymentinfo;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import eu.tillor.sdk.generated.models.Payment;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class PaymentInfoGetResponse implements AdditionalDataHolder, Parsable {
    /**
     * The acceptsPayments property
     */
    private PaymentInfoGetResponseAcceptsPayments acceptsPayments;
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The amountOutstanding property
     */
    private Double amountOutstanding;
    /**
     * The amountPaid property
     */
    private Double amountPaid;
    /**
     * The payments property
     */
    private java.util.List<Payment> payments;
    /**
     * The paymentStatus property
     */
    private PaymentInfoGetResponsePaymentStatus paymentStatus;
    /**
     * Instantiates a new {@link PaymentInfoGetResponse} and sets the default values.
     */
    public PaymentInfoGetResponse() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link PaymentInfoGetResponse}
     */
    @jakarta.annotation.Nonnull
    public static PaymentInfoGetResponse createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new PaymentInfoGetResponse();
    }
    /**
     * Gets the acceptsPayments property value. The acceptsPayments property
     * @return a {@link PaymentInfoGetResponseAcceptsPayments}
     */
    @jakarta.annotation.Nullable
    public PaymentInfoGetResponseAcceptsPayments getAcceptsPayments() {
        return this.acceptsPayments;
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
     * Gets the amountOutstanding property value. The amountOutstanding property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getAmountOutstanding() {
        return this.amountOutstanding;
    }
    /**
     * Gets the amountPaid property value. The amountPaid property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getAmountPaid() {
        return this.amountPaid;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(5);
        deserializerMap.put("acceptsPayments", (n) -> { this.setAcceptsPayments(n.getObjectValue(PaymentInfoGetResponseAcceptsPayments::createFromDiscriminatorValue)); });
        deserializerMap.put("amountOutstanding", (n) -> { this.setAmountOutstanding(n.getDoubleValue()); });
        deserializerMap.put("amountPaid", (n) -> { this.setAmountPaid(n.getDoubleValue()); });
        deserializerMap.put("paymentStatus", (n) -> { this.setPaymentStatus(n.getEnumValue(PaymentInfoGetResponsePaymentStatus::forValue)); });
        deserializerMap.put("payments", (n) -> { this.setPayments(n.getCollectionOfObjectValues(Payment::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the payments property value. The payments property
     * @return a {@link java.util.List<Payment>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<Payment> getPayments() {
        return this.payments;
    }
    /**
     * Gets the paymentStatus property value. The paymentStatus property
     * @return a {@link PaymentInfoGetResponsePaymentStatus}
     */
    @jakarta.annotation.Nullable
    public PaymentInfoGetResponsePaymentStatus getPaymentStatus() {
        return this.paymentStatus;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("acceptsPayments", this.getAcceptsPayments());
        writer.writeDoubleValue("amountOutstanding", this.getAmountOutstanding());
        writer.writeDoubleValue("amountPaid", this.getAmountPaid());
        writer.writeCollectionOfObjectValues("payments", this.getPayments());
        writer.writeEnumValue("paymentStatus", this.getPaymentStatus());
        writer.writeAdditionalData(eu.tillor.sdk.internal.Json.nodeValues(this.getAdditionalData()));
    }
    /**
     * Sets the acceptsPayments property value. The acceptsPayments property
     * @param value Value to set for the acceptsPayments property.
     */
    public void setAcceptsPayments(@jakarta.annotation.Nullable final PaymentInfoGetResponseAcceptsPayments value) {
        this.acceptsPayments = value;
    }
    /**
     * Sets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @param value Value to set for the AdditionalData property.
     */
    public void setAdditionalData(@jakarta.annotation.Nullable final Map<String, Object> value) {
        this.additionalData = value;
    }
    /**
     * Sets the amountOutstanding property value. The amountOutstanding property
     * @param value Value to set for the amountOutstanding property.
     */
    public void setAmountOutstanding(@jakarta.annotation.Nullable final Double value) {
        this.amountOutstanding = value;
    }
    /**
     * Sets the amountPaid property value. The amountPaid property
     * @param value Value to set for the amountPaid property.
     */
    public void setAmountPaid(@jakarta.annotation.Nullable final Double value) {
        this.amountPaid = value;
    }
    /**
     * Sets the payments property value. The payments property
     * @param value Value to set for the payments property.
     */
    public void setPayments(@jakarta.annotation.Nullable final java.util.List<Payment> value) {
        this.payments = value;
    }
    /**
     * Sets the paymentStatus property value. The paymentStatus property
     * @param value Value to set for the paymentStatus property.
     */
    public void setPaymentStatus(@jakarta.annotation.Nullable final PaymentInfoGetResponsePaymentStatus value) {
        this.paymentStatus = value;
    }
}
