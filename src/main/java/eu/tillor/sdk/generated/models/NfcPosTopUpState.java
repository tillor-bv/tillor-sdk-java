package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class NfcPosTopUpState implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The amount property
     */
    private Double amount;
    /**
     * The balance property
     */
    private Double balance;
    /**
     * The invoiceId property
     */
    private String invoiceId;
    /**
     * The method property
     */
    private NfcPosTopUpStateMethod method;
    /**
     * The nfcTagId property
     */
    private String nfcTagId;
    /**
     * The paymentId property
     */
    private String paymentId;
    /**
     * The settled property
     */
    private Boolean settled;
    /**
     * The status property
     */
    private NfcPosTopUpStateStatus status;
    /**
     * The topupId property
     */
    private String topupId;
    /**
     * Instantiates a new {@link NfcPosTopUpState} and sets the default values.
     */
    public NfcPosTopUpState() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link NfcPosTopUpState}
     */
    @jakarta.annotation.Nonnull
    public static NfcPosTopUpState createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new NfcPosTopUpState();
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
     * Gets the balance property value. The balance property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getBalance() {
        return this.balance;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(9);
        deserializerMap.put("amount", (n) -> { this.setAmount(n.getDoubleValue()); });
        deserializerMap.put("balance", (n) -> { this.setBalance(n.getDoubleValue()); });
        deserializerMap.put("invoiceId", (n) -> { this.setInvoiceId(n.getStringValue()); });
        deserializerMap.put("method", (n) -> { this.setMethod(n.getEnumValue(NfcPosTopUpStateMethod::forValue)); });
        deserializerMap.put("nfcTagId", (n) -> { this.setNfcTagId(n.getStringValue()); });
        deserializerMap.put("paymentId", (n) -> { this.setPaymentId(n.getStringValue()); });
        deserializerMap.put("settled", (n) -> { this.setSettled(n.getBooleanValue()); });
        deserializerMap.put("status", (n) -> { this.setStatus(n.getEnumValue(NfcPosTopUpStateStatus::forValue)); });
        deserializerMap.put("topupId", (n) -> { this.setTopupId(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the invoiceId property value. The invoiceId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getInvoiceId() {
        return this.invoiceId;
    }
    /**
     * Gets the method property value. The method property
     * @return a {@link NfcPosTopUpStateMethod}
     */
    @jakarta.annotation.Nullable
    public NfcPosTopUpStateMethod getMethod() {
        return this.method;
    }
    /**
     * Gets the nfcTagId property value. The nfcTagId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getNfcTagId() {
        return this.nfcTagId;
    }
    /**
     * Gets the paymentId property value. The paymentId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getPaymentId() {
        return this.paymentId;
    }
    /**
     * Gets the settled property value. The settled property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getSettled() {
        return this.settled;
    }
    /**
     * Gets the status property value. The status property
     * @return a {@link NfcPosTopUpStateStatus}
     */
    @jakarta.annotation.Nullable
    public NfcPosTopUpStateStatus getStatus() {
        return this.status;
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
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeDoubleValue("amount", this.getAmount());
        writer.writeDoubleValue("balance", this.getBalance());
        writer.writeStringValue("invoiceId", this.getInvoiceId());
        writer.writeEnumValue("method", this.getMethod());
        writer.writeStringValue("nfcTagId", this.getNfcTagId());
        writer.writeStringValue("paymentId", this.getPaymentId());
        writer.writeBooleanValue("settled", this.getSettled());
        writer.writeEnumValue("status", this.getStatus());
        writer.writeStringValue("topupId", this.getTopupId());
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
     * Sets the balance property value. The balance property
     * @param value Value to set for the balance property.
     */
    public void setBalance(@jakarta.annotation.Nullable final Double value) {
        this.balance = value;
    }
    /**
     * Sets the invoiceId property value. The invoiceId property
     * @param value Value to set for the invoiceId property.
     */
    public void setInvoiceId(@jakarta.annotation.Nullable final String value) {
        this.invoiceId = value;
    }
    /**
     * Sets the method property value. The method property
     * @param value Value to set for the method property.
     */
    public void setMethod(@jakarta.annotation.Nullable final NfcPosTopUpStateMethod value) {
        this.method = value;
    }
    /**
     * Sets the nfcTagId property value. The nfcTagId property
     * @param value Value to set for the nfcTagId property.
     */
    public void setNfcTagId(@jakarta.annotation.Nullable final String value) {
        this.nfcTagId = value;
    }
    /**
     * Sets the paymentId property value. The paymentId property
     * @param value Value to set for the paymentId property.
     */
    public void setPaymentId(@jakarta.annotation.Nullable final String value) {
        this.paymentId = value;
    }
    /**
     * Sets the settled property value. The settled property
     * @param value Value to set for the settled property.
     */
    public void setSettled(@jakarta.annotation.Nullable final Boolean value) {
        this.settled = value;
    }
    /**
     * Sets the status property value. The status property
     * @param value Value to set for the status property.
     */
    public void setStatus(@jakarta.annotation.Nullable final NfcPosTopUpStateStatus value) {
        this.status = value;
    }
    /**
     * Sets the topupId property value. The topupId property
     * @param value Value to set for the topupId property.
     */
    public void setTopupId(@jakarta.annotation.Nullable final String value) {
        this.topupId = value;
    }
}
