package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class NfcTapResult implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The amount property
     */
    private Double amount;
    /**
     * The authoritativeBalance property
     */
    private Double authoritativeBalance;
    /**
     * The authorized property
     */
    private Boolean authorized;
    /**
     * The balance property
     */
    private Double balance;
    /**
     * The expiresAt property
     */
    private OffsetDateTime expiresAt;
    /**
     * The projectedBalance property
     */
    private Double projectedBalance;
    /**
     * The rejectReason property
     */
    private NfcTapResultRejectReason rejectReason;
    /**
     * The requiresCardWrite property
     */
    private Boolean requiresCardWrite;
    /**
     * The status property
     */
    private NfcTapResultStatus status;
    /**
     * The tag property
     */
    private String tag;
    /**
     * The tapId property
     */
    private String tapId;
    /**
     * The transactionId property
     */
    private String transactionId;
    /**
     * Instantiates a new {@link NfcTapResult} and sets the default values.
     */
    public NfcTapResult() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link NfcTapResult}
     */
    @jakarta.annotation.Nonnull
    public static NfcTapResult createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new NfcTapResult();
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
     * Gets the authoritativeBalance property value. The authoritativeBalance property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getAuthoritativeBalance() {
        return this.authoritativeBalance;
    }
    /**
     * Gets the authorized property value. The authorized property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getAuthorized() {
        return this.authorized;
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
     * Gets the expiresAt property value. The expiresAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getExpiresAt() {
        return this.expiresAt;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(12);
        deserializerMap.put("amount", (n) -> { this.setAmount(n.getDoubleValue()); });
        deserializerMap.put("authoritativeBalance", (n) -> { this.setAuthoritativeBalance(n.getDoubleValue()); });
        deserializerMap.put("authorized", (n) -> { this.setAuthorized(n.getBooleanValue()); });
        deserializerMap.put("balance", (n) -> { this.setBalance(n.getDoubleValue()); });
        deserializerMap.put("expiresAt", (n) -> { this.setExpiresAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("projectedBalance", (n) -> { this.setProjectedBalance(n.getDoubleValue()); });
        deserializerMap.put("rejectReason", (n) -> { this.setRejectReason(n.getEnumValue(NfcTapResultRejectReason::forValue)); });
        deserializerMap.put("requiresCardWrite", (n) -> { this.setRequiresCardWrite(n.getBooleanValue()); });
        deserializerMap.put("status", (n) -> { this.setStatus(n.getEnumValue(NfcTapResultStatus::forValue)); });
        deserializerMap.put("tag", (n) -> { this.setTag(n.getStringValue()); });
        deserializerMap.put("tapId", (n) -> { this.setTapId(n.getStringValue()); });
        deserializerMap.put("transactionId", (n) -> { this.setTransactionId(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the projectedBalance property value. The projectedBalance property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getProjectedBalance() {
        return this.projectedBalance;
    }
    /**
     * Gets the rejectReason property value. The rejectReason property
     * @return a {@link NfcTapResultRejectReason}
     */
    @jakarta.annotation.Nullable
    public NfcTapResultRejectReason getRejectReason() {
        return this.rejectReason;
    }
    /**
     * Gets the requiresCardWrite property value. The requiresCardWrite property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getRequiresCardWrite() {
        return this.requiresCardWrite;
    }
    /**
     * Gets the status property value. The status property
     * @return a {@link NfcTapResultStatus}
     */
    @jakarta.annotation.Nullable
    public NfcTapResultStatus getStatus() {
        return this.status;
    }
    /**
     * Gets the tag property value. The tag property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getTag() {
        return this.tag;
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
        writer.writeDoubleValue("amount", this.getAmount());
        writer.writeDoubleValue("authoritativeBalance", this.getAuthoritativeBalance());
        writer.writeBooleanValue("authorized", this.getAuthorized());
        writer.writeDoubleValue("balance", this.getBalance());
        writer.writeOffsetDateTimeValue("expiresAt", this.getExpiresAt());
        writer.writeDoubleValue("projectedBalance", this.getProjectedBalance());
        writer.writeEnumValue("rejectReason", this.getRejectReason());
        writer.writeBooleanValue("requiresCardWrite", this.getRequiresCardWrite());
        writer.writeEnumValue("status", this.getStatus());
        writer.writeStringValue("tag", this.getTag());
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
     * Sets the amount property value. The amount property
     * @param value Value to set for the amount property.
     */
    public void setAmount(@jakarta.annotation.Nullable final Double value) {
        this.amount = value;
    }
    /**
     * Sets the authoritativeBalance property value. The authoritativeBalance property
     * @param value Value to set for the authoritativeBalance property.
     */
    public void setAuthoritativeBalance(@jakarta.annotation.Nullable final Double value) {
        this.authoritativeBalance = value;
    }
    /**
     * Sets the authorized property value. The authorized property
     * @param value Value to set for the authorized property.
     */
    public void setAuthorized(@jakarta.annotation.Nullable final Boolean value) {
        this.authorized = value;
    }
    /**
     * Sets the balance property value. The balance property
     * @param value Value to set for the balance property.
     */
    public void setBalance(@jakarta.annotation.Nullable final Double value) {
        this.balance = value;
    }
    /**
     * Sets the expiresAt property value. The expiresAt property
     * @param value Value to set for the expiresAt property.
     */
    public void setExpiresAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.expiresAt = value;
    }
    /**
     * Sets the projectedBalance property value. The projectedBalance property
     * @param value Value to set for the projectedBalance property.
     */
    public void setProjectedBalance(@jakarta.annotation.Nullable final Double value) {
        this.projectedBalance = value;
    }
    /**
     * Sets the rejectReason property value. The rejectReason property
     * @param value Value to set for the rejectReason property.
     */
    public void setRejectReason(@jakarta.annotation.Nullable final NfcTapResultRejectReason value) {
        this.rejectReason = value;
    }
    /**
     * Sets the requiresCardWrite property value. The requiresCardWrite property
     * @param value Value to set for the requiresCardWrite property.
     */
    public void setRequiresCardWrite(@jakarta.annotation.Nullable final Boolean value) {
        this.requiresCardWrite = value;
    }
    /**
     * Sets the status property value. The status property
     * @param value Value to set for the status property.
     */
    public void setStatus(@jakarta.annotation.Nullable final NfcTapResultStatus value) {
        this.status = value;
    }
    /**
     * Sets the tag property value. The tag property
     * @param value Value to set for the tag property.
     */
    public void setTag(@jakarta.annotation.Nullable final String value) {
        this.tag = value;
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
