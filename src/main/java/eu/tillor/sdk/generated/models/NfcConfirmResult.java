package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class NfcConfirmResult implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The authoritativeBalance property
     */
    private Double authoritativeBalance;
    /**
     * The balance property
     */
    private Double balance;
    /**
     * The committed property
     */
    private Boolean committed;
    /**
     * The expired property
     */
    private Boolean expired;
    /**
     * The status property
     */
    private NfcConfirmResultStatus status;
    /**
     * The tapId property
     */
    private String tapId;
    /**
     * The transactionId property
     */
    private String transactionId;
    /**
     * Instantiates a new {@link NfcConfirmResult} and sets the default values.
     */
    public NfcConfirmResult() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link NfcConfirmResult}
     */
    @jakarta.annotation.Nonnull
    public static NfcConfirmResult createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new NfcConfirmResult();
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
     * Gets the authoritativeBalance property value. The authoritativeBalance property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getAuthoritativeBalance() {
        return this.authoritativeBalance;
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
     * Gets the committed property value. The committed property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getCommitted() {
        return this.committed;
    }
    /**
     * Gets the expired property value. The expired property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getExpired() {
        return this.expired;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(7);
        deserializerMap.put("authoritativeBalance", (n) -> { this.setAuthoritativeBalance(n.getDoubleValue()); });
        deserializerMap.put("balance", (n) -> { this.setBalance(n.getDoubleValue()); });
        deserializerMap.put("committed", (n) -> { this.setCommitted(n.getBooleanValue()); });
        deserializerMap.put("expired", (n) -> { this.setExpired(n.getBooleanValue()); });
        deserializerMap.put("status", (n) -> { this.setStatus(n.getEnumValue(NfcConfirmResultStatus::forValue)); });
        deserializerMap.put("tapId", (n) -> { this.setTapId(n.getStringValue()); });
        deserializerMap.put("transactionId", (n) -> { this.setTransactionId(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the status property value. The status property
     * @return a {@link NfcConfirmResultStatus}
     */
    @jakarta.annotation.Nullable
    public NfcConfirmResultStatus getStatus() {
        return this.status;
    }
    /**
     * Gets the tapId property value. The tapId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getTapId() {
        return this.tapId;
    }
    /**
     * Gets the transactionId property value. The transactionId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getTransactionId() {
        return this.transactionId;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeDoubleValue("authoritativeBalance", this.getAuthoritativeBalance());
        writer.writeDoubleValue("balance", this.getBalance());
        writer.writeBooleanValue("committed", this.getCommitted());
        writer.writeBooleanValue("expired", this.getExpired());
        writer.writeEnumValue("status", this.getStatus());
        writer.writeStringValue("tapId", this.getTapId());
        writer.writeStringValue("transactionId", this.getTransactionId());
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
     * Sets the authoritativeBalance property value. The authoritativeBalance property
     * @param value Value to set for the authoritativeBalance property.
     */
    public void setAuthoritativeBalance(@jakarta.annotation.Nullable final Double value) {
        this.authoritativeBalance = value;
    }
    /**
     * Sets the balance property value. The balance property
     * @param value Value to set for the balance property.
     */
    public void setBalance(@jakarta.annotation.Nullable final Double value) {
        this.balance = value;
    }
    /**
     * Sets the committed property value. The committed property
     * @param value Value to set for the committed property.
     */
    public void setCommitted(@jakarta.annotation.Nullable final Boolean value) {
        this.committed = value;
    }
    /**
     * Sets the expired property value. The expired property
     * @param value Value to set for the expired property.
     */
    public void setExpired(@jakarta.annotation.Nullable final Boolean value) {
        this.expired = value;
    }
    /**
     * Sets the status property value. The status property
     * @param value Value to set for the status property.
     */
    public void setStatus(@jakarta.annotation.Nullable final NfcConfirmResultStatus value) {
        this.status = value;
    }
    /**
     * Sets the tapId property value. The tapId property
     * @param value Value to set for the tapId property.
     */
    public void setTapId(@jakarta.annotation.Nullable final String value) {
        this.tapId = value;
    }
    /**
     * Sets the transactionId property value. The transactionId property
     * @param value Value to set for the transactionId property.
     */
    public void setTransactionId(@jakarta.annotation.Nullable final String value) {
        this.transactionId = value;
    }
}
