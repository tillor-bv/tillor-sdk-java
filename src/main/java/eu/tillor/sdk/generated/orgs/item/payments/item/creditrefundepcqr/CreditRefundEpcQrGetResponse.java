package eu.tillor.sdk.generated.orgs.item.payments.item.creditrefundepcqr;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class CreditRefundEpcQrGetResponse implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The amount property
     */
    private Double amount;
    /**
     * The beneficiaryName property
     */
    private String beneficiaryName;
    /**
     * The creditDisplayId property
     */
    private String creditDisplayId;
    /**
     * The currency property
     */
    private String currency;
    /**
     * The iban property
     */
    private String iban;
    /**
     * The qrCode property
     */
    private String qrCode;
    /**
     * The structuredCommunication property
     */
    private String structuredCommunication;
    /**
     * Instantiates a new {@link CreditRefundEpcQrGetResponse} and sets the default values.
     */
    public CreditRefundEpcQrGetResponse() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CreditRefundEpcQrGetResponse}
     */
    @jakarta.annotation.Nonnull
    public static CreditRefundEpcQrGetResponse createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CreditRefundEpcQrGetResponse();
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
     * Gets the beneficiaryName property value. The beneficiaryName property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getBeneficiaryName() {
        return this.beneficiaryName;
    }
    /**
     * Gets the creditDisplayId property value. The creditDisplayId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCreditDisplayId() {
        return this.creditDisplayId;
    }
    /**
     * Gets the currency property value. The currency property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCurrency() {
        return this.currency;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(7);
        deserializerMap.put("amount", (n) -> { this.setAmount(n.getDoubleValue()); });
        deserializerMap.put("beneficiaryName", (n) -> { this.setBeneficiaryName(n.getStringValue()); });
        deserializerMap.put("creditDisplayId", (n) -> { this.setCreditDisplayId(n.getStringValue()); });
        deserializerMap.put("currency", (n) -> { this.setCurrency(n.getStringValue()); });
        deserializerMap.put("iban", (n) -> { this.setIban(n.getStringValue()); });
        deserializerMap.put("qrCode", (n) -> { this.setQrCode(n.getStringValue()); });
        deserializerMap.put("structuredCommunication", (n) -> { this.setStructuredCommunication(n.getStringValue()); });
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
     * Gets the qrCode property value. The qrCode property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getQrCode() {
        return this.qrCode;
    }
    /**
     * Gets the structuredCommunication property value. The structuredCommunication property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getStructuredCommunication() {
        return this.structuredCommunication;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeDoubleValue("amount", this.getAmount());
        writer.writeStringValue("beneficiaryName", this.getBeneficiaryName());
        writer.writeStringValue("creditDisplayId", this.getCreditDisplayId());
        writer.writeStringValue("currency", this.getCurrency());
        writer.writeStringValue("iban", this.getIban());
        writer.writeStringValue("qrCode", this.getQrCode());
        writer.writeStringValue("structuredCommunication", this.getStructuredCommunication());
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
     * Sets the beneficiaryName property value. The beneficiaryName property
     * @param value Value to set for the beneficiaryName property.
     */
    public void setBeneficiaryName(@jakarta.annotation.Nullable final String value) {
        this.beneficiaryName = value;
    }
    /**
     * Sets the creditDisplayId property value. The creditDisplayId property
     * @param value Value to set for the creditDisplayId property.
     */
    public void setCreditDisplayId(@jakarta.annotation.Nullable final String value) {
        this.creditDisplayId = value;
    }
    /**
     * Sets the currency property value. The currency property
     * @param value Value to set for the currency property.
     */
    public void setCurrency(@jakarta.annotation.Nullable final String value) {
        this.currency = value;
    }
    /**
     * Sets the iban property value. The iban property
     * @param value Value to set for the iban property.
     */
    public void setIban(@jakarta.annotation.Nullable final String value) {
        this.iban = value;
    }
    /**
     * Sets the qrCode property value. The qrCode property
     * @param value Value to set for the qrCode property.
     */
    public void setQrCode(@jakarta.annotation.Nullable final String value) {
        this.qrCode = value;
    }
    /**
     * Sets the structuredCommunication property value. The structuredCommunication property
     * @param value Value to set for the structuredCommunication property.
     */
    public void setStructuredCommunication(@jakarta.annotation.Nullable final String value) {
        this.structuredCommunication = value;
    }
}
