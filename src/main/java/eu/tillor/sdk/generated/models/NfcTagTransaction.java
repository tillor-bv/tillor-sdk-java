package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import com.microsoft.kiota.serialization.UntypedNode;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class NfcTagTransaction implements AdditionalDataHolder, Parsable {
    /**
     * The actorId property
     */
    private String actorId;
    /**
     * The actorType property
     */
    private NfcTagTransactionActorType actorType;
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The amount property
     */
    private Double amount;
    /**
     * The cancelReason property
     */
    private NfcTagTransactionCancelReason cancelReason;
    /**
     * The cardBalanceAfter property
     */
    private Double cardBalanceAfter;
    /**
     * The cardBalanceBefore property
     */
    private Double cardBalanceBefore;
    /**
     * The confirmedAt property
     */
    private OffsetDateTime confirmedAt;
    /**
     * The controllerId property
     */
    private String controllerId;
    /**
     * The controllerSequence property
     */
    private Double controllerSequence;
    /**
     * The createdAt property
     */
    private OffsetDateTime createdAt;
    /**
     * The description property
     */
    private String description;
    /**
     * The expiresAt property
     */
    private OffsetDateTime expiresAt;
    /**
     * The id property
     */
    private String id;
    /**
     * The medium property
     */
    private NfcTagTransactionMedium medium;
    /**
     * The nfcTagId property
     */
    private String nfcTagId;
    /**
     * The occurredAt property
     */
    private OffsetDateTime occurredAt;
    /**
     * The origin property
     */
    private NfcTagTransactionOrigin origin;
    /**
     * The projectedBalance property
     */
    private Double projectedBalance;
    /**
     * The reasonTranslationData property
     */
    private Object reasonTranslationData;
    /**
     * The reasonTranslationKey property
     */
    private String reasonTranslationKey;
    /**
     * The status property
     */
    private NfcTagTransactionStatus status;
    /**
     * The syncedAt property
     */
    private OffsetDateTime syncedAt;
    /**
     * The tapId property
     */
    private String tapId;
    /**
     * The transactionId property
     */
    private String transactionId;
    /**
     * The updatedAt property
     */
    private OffsetDateTime updatedAt;
    /**
     * Instantiates a new {@link NfcTagTransaction} and sets the default values.
     */
    public NfcTagTransaction() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link NfcTagTransaction}
     */
    @jakarta.annotation.Nonnull
    public static NfcTagTransaction createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new NfcTagTransaction();
    }
    /**
     * Gets the actorId property value. The actorId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getActorId() {
        return this.actorId;
    }
    /**
     * Gets the actorType property value. The actorType property
     * @return a {@link NfcTagTransactionActorType}
     */
    @jakarta.annotation.Nullable
    public NfcTagTransactionActorType getActorType() {
        return this.actorType;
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
     * Gets the cancelReason property value. The cancelReason property
     * @return a {@link NfcTagTransactionCancelReason}
     */
    @jakarta.annotation.Nullable
    public NfcTagTransactionCancelReason getCancelReason() {
        return this.cancelReason;
    }
    /**
     * Gets the cardBalanceAfter property value. The cardBalanceAfter property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getCardBalanceAfter() {
        return this.cardBalanceAfter;
    }
    /**
     * Gets the cardBalanceBefore property value. The cardBalanceBefore property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getCardBalanceBefore() {
        return this.cardBalanceBefore;
    }
    /**
     * Gets the confirmedAt property value. The confirmedAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getConfirmedAt() {
        return this.confirmedAt;
    }
    /**
     * Gets the controllerId property value. The controllerId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getControllerId() {
        return this.controllerId;
    }
    /**
     * Gets the controllerSequence property value. The controllerSequence property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getControllerSequence() {
        return this.controllerSequence;
    }
    /**
     * Gets the createdAt property value. The createdAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getCreatedAt() {
        return this.createdAt;
    }
    /**
     * Gets the description property value. The description property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getDescription() {
        return this.description;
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(25);
        deserializerMap.put("actorId", (n) -> { this.setActorId(n.getStringValue()); });
        deserializerMap.put("actorType", (n) -> { this.setActorType(n.getEnumValue(NfcTagTransactionActorType::forValue)); });
        deserializerMap.put("amount", (n) -> { this.setAmount(n.getDoubleValue()); });
        deserializerMap.put("cancelReason", (n) -> { this.setCancelReason(n.getEnumValue(NfcTagTransactionCancelReason::forValue)); });
        deserializerMap.put("cardBalanceAfter", (n) -> { this.setCardBalanceAfter(n.getDoubleValue()); });
        deserializerMap.put("cardBalanceBefore", (n) -> { this.setCardBalanceBefore(n.getDoubleValue()); });
        deserializerMap.put("confirmedAt", (n) -> { this.setConfirmedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("controllerId", (n) -> { this.setControllerId(n.getStringValue()); });
        deserializerMap.put("controllerSequence", (n) -> { this.setControllerSequence(n.getDoubleValue()); });
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("description", (n) -> { this.setDescription(n.getStringValue()); });
        deserializerMap.put("expiresAt", (n) -> { this.setExpiresAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("medium", (n) -> { this.setMedium(n.getEnumValue(NfcTagTransactionMedium::forValue)); });
        deserializerMap.put("nfcTagId", (n) -> { this.setNfcTagId(n.getStringValue()); });
        deserializerMap.put("occurredAt", (n) -> { this.setOccurredAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("origin", (n) -> { this.setOrigin(n.getEnumValue(NfcTagTransactionOrigin::forValue)); });
        deserializerMap.put("projectedBalance", (n) -> { this.setProjectedBalance(n.getDoubleValue()); });
        deserializerMap.put("reasonTranslationData", (n) -> { this.setReasonTranslationData(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        deserializerMap.put("reasonTranslationKey", (n) -> { this.setReasonTranslationKey(n.getStringValue()); });
        deserializerMap.put("status", (n) -> { this.setStatus(n.getEnumValue(NfcTagTransactionStatus::forValue)); });
        deserializerMap.put("syncedAt", (n) -> { this.setSyncedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("tapId", (n) -> { this.setTapId(n.getStringValue()); });
        deserializerMap.put("transactionId", (n) -> { this.setTransactionId(n.getStringValue()); });
        deserializerMap.put("updatedAt", (n) -> { this.setUpdatedAt(n.getOffsetDateTimeValue()); });
        return deserializerMap;
    }
    /**
     * Gets the id property value. The id property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getId() {
        return this.id;
    }
    /**
     * Gets the medium property value. The medium property
     * @return a {@link NfcTagTransactionMedium}
     */
    @jakarta.annotation.Nullable
    public NfcTagTransactionMedium getMedium() {
        return this.medium;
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
     * Gets the occurredAt property value. The occurredAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getOccurredAt() {
        return this.occurredAt;
    }
    /**
     * Gets the origin property value. The origin property
     * @return a {@link NfcTagTransactionOrigin}
     */
    @jakarta.annotation.Nullable
    public NfcTagTransactionOrigin getOrigin() {
        return this.origin;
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
     * Gets the reasonTranslationData property value. The reasonTranslationData property
     * @return a {@link Object}: a Map, List, String, Number, Boolean or null
     */
    @jakarta.annotation.Nullable
    public Object getReasonTranslationData() {
        return this.reasonTranslationData;
    }
    /**
     * Gets the reasonTranslationKey property value. The reasonTranslationKey property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getReasonTranslationKey() {
        return this.reasonTranslationKey;
    }
    /**
     * Gets the status property value. The status property
     * @return a {@link NfcTagTransactionStatus}
     */
    @jakarta.annotation.Nullable
    public NfcTagTransactionStatus getStatus() {
        return this.status;
    }
    /**
     * Gets the syncedAt property value. The syncedAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getSyncedAt() {
        return this.syncedAt;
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
     * Gets the updatedAt property value. The updatedAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getUpdatedAt() {
        return this.updatedAt;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("actorId", this.getActorId());
        writer.writeEnumValue("actorType", this.getActorType());
        writer.writeDoubleValue("amount", this.getAmount());
        writer.writeEnumValue("cancelReason", this.getCancelReason());
        writer.writeDoubleValue("cardBalanceAfter", this.getCardBalanceAfter());
        writer.writeDoubleValue("cardBalanceBefore", this.getCardBalanceBefore());
        writer.writeOffsetDateTimeValue("confirmedAt", this.getConfirmedAt());
        writer.writeStringValue("controllerId", this.getControllerId());
        writer.writeDoubleValue("controllerSequence", this.getControllerSequence());
        writer.writeOffsetDateTimeValue("createdAt", this.getCreatedAt());
        writer.writeStringValue("description", this.getDescription());
        writer.writeOffsetDateTimeValue("expiresAt", this.getExpiresAt());
        writer.writeStringValue("id", this.getId());
        writer.writeEnumValue("medium", this.getMedium());
        writer.writeStringValue("nfcTagId", this.getNfcTagId());
        writer.writeOffsetDateTimeValue("occurredAt", this.getOccurredAt());
        writer.writeEnumValue("origin", this.getOrigin());
        writer.writeDoubleValue("projectedBalance", this.getProjectedBalance());
        writer.writeObjectValue("reasonTranslationData", eu.tillor.sdk.internal.Json.toNode(this.getReasonTranslationData()));
        writer.writeStringValue("reasonTranslationKey", this.getReasonTranslationKey());
        writer.writeEnumValue("status", this.getStatus());
        writer.writeOffsetDateTimeValue("syncedAt", this.getSyncedAt());
        writer.writeStringValue("tapId", this.getTapId());
        writer.writeStringValue("transactionId", this.getTransactionId());
        writer.writeOffsetDateTimeValue("updatedAt", this.getUpdatedAt());
        writer.writeAdditionalData(eu.tillor.sdk.internal.Json.nodeValues(this.getAdditionalData()));
    }
    /**
     * Sets the actorId property value. The actorId property
     * @param value Value to set for the actorId property.
     */
    public void setActorId(@jakarta.annotation.Nullable final String value) {
        this.actorId = value;
    }
    /**
     * Sets the actorType property value. The actorType property
     * @param value Value to set for the actorType property.
     */
    public void setActorType(@jakarta.annotation.Nullable final NfcTagTransactionActorType value) {
        this.actorType = value;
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
     * Sets the cancelReason property value. The cancelReason property
     * @param value Value to set for the cancelReason property.
     */
    public void setCancelReason(@jakarta.annotation.Nullable final NfcTagTransactionCancelReason value) {
        this.cancelReason = value;
    }
    /**
     * Sets the cardBalanceAfter property value. The cardBalanceAfter property
     * @param value Value to set for the cardBalanceAfter property.
     */
    public void setCardBalanceAfter(@jakarta.annotation.Nullable final Double value) {
        this.cardBalanceAfter = value;
    }
    /**
     * Sets the cardBalanceBefore property value. The cardBalanceBefore property
     * @param value Value to set for the cardBalanceBefore property.
     */
    public void setCardBalanceBefore(@jakarta.annotation.Nullable final Double value) {
        this.cardBalanceBefore = value;
    }
    /**
     * Sets the confirmedAt property value. The confirmedAt property
     * @param value Value to set for the confirmedAt property.
     */
    public void setConfirmedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.confirmedAt = value;
    }
    /**
     * Sets the controllerId property value. The controllerId property
     * @param value Value to set for the controllerId property.
     */
    public void setControllerId(@jakarta.annotation.Nullable final String value) {
        this.controllerId = value;
    }
    /**
     * Sets the controllerSequence property value. The controllerSequence property
     * @param value Value to set for the controllerSequence property.
     */
    public void setControllerSequence(@jakarta.annotation.Nullable final Double value) {
        this.controllerSequence = value;
    }
    /**
     * Sets the createdAt property value. The createdAt property
     * @param value Value to set for the createdAt property.
     */
    public void setCreatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.createdAt = value;
    }
    /**
     * Sets the description property value. The description property
     * @param value Value to set for the description property.
     */
    public void setDescription(@jakarta.annotation.Nullable final String value) {
        this.description = value;
    }
    /**
     * Sets the expiresAt property value. The expiresAt property
     * @param value Value to set for the expiresAt property.
     */
    public void setExpiresAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.expiresAt = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the medium property value. The medium property
     * @param value Value to set for the medium property.
     */
    public void setMedium(@jakarta.annotation.Nullable final NfcTagTransactionMedium value) {
        this.medium = value;
    }
    /**
     * Sets the nfcTagId property value. The nfcTagId property
     * @param value Value to set for the nfcTagId property.
     */
    public void setNfcTagId(@jakarta.annotation.Nullable final String value) {
        this.nfcTagId = value;
    }
    /**
     * Sets the occurredAt property value. The occurredAt property
     * @param value Value to set for the occurredAt property.
     */
    public void setOccurredAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.occurredAt = value;
    }
    /**
     * Sets the origin property value. The origin property
     * @param value Value to set for the origin property.
     */
    public void setOrigin(@jakarta.annotation.Nullable final NfcTagTransactionOrigin value) {
        this.origin = value;
    }
    /**
     * Sets the projectedBalance property value. The projectedBalance property
     * @param value Value to set for the projectedBalance property.
     */
    public void setProjectedBalance(@jakarta.annotation.Nullable final Double value) {
        this.projectedBalance = value;
    }
    /**
     * Sets the reasonTranslationData property value. The reasonTranslationData property
     * @param value Value to set for the reasonTranslationData property.
     */
    public void setReasonTranslationData(@jakarta.annotation.Nullable final Object value) {
        this.reasonTranslationData = value;
    }
    /**
     * Sets the reasonTranslationKey property value. The reasonTranslationKey property
     * @param value Value to set for the reasonTranslationKey property.
     */
    public void setReasonTranslationKey(@jakarta.annotation.Nullable final String value) {
        this.reasonTranslationKey = value;
    }
    /**
     * Sets the status property value. The status property
     * @param value Value to set for the status property.
     */
    public void setStatus(@jakarta.annotation.Nullable final NfcTagTransactionStatus value) {
        this.status = value;
    }
    /**
     * Sets the syncedAt property value. The syncedAt property
     * @param value Value to set for the syncedAt property.
     */
    public void setSyncedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.syncedAt = value;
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
    /**
     * Sets the updatedAt property value. The updatedAt property
     * @param value Value to set for the updatedAt property.
     */
    public void setUpdatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.updatedAt = value;
    }
}
