package eu.tillor.sdk.generated.orgs.item.audit.integrity;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class IntegrityGetResponse implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The broken property
     */
    private IntegrityGetResponseBroken broken;
    /**
     * The headSequence property
     */
    private Double headSequence;
    /**
     * The historyCount property
     */
    private Double historyCount;
    /**
     * The historySealedAt property
     */
    private OffsetDateTime historySealedAt;
    /**
     * The lastChainedAt property
     */
    private OffsetDateTime lastChainedAt;
    /**
     * The lastCheckpoint property
     */
    private IntegrityGetResponseLastCheckpoint lastCheckpoint;
    /**
     * The lastVerifiedAt property
     */
    private OffsetDateTime lastVerifiedAt;
    /**
     * The lastVerifiedSequence property
     */
    private Double lastVerifiedSequence;
    /**
     * The lateSealedCount property
     */
    private Double lateSealedCount;
    /**
     * The pending property
     */
    private Double pending;
    /**
     * Instantiates a new {@link IntegrityGetResponse} and sets the default values.
     */
    public IntegrityGetResponse() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link IntegrityGetResponse}
     */
    @jakarta.annotation.Nonnull
    public static IntegrityGetResponse createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new IntegrityGetResponse();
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
     * Gets the broken property value. The broken property
     * @return a {@link IntegrityGetResponseBroken}
     */
    @jakarta.annotation.Nullable
    public IntegrityGetResponseBroken getBroken() {
        return this.broken;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(10);
        deserializerMap.put("broken", (n) -> { this.setBroken(n.getObjectValue(IntegrityGetResponseBroken::createFromDiscriminatorValue)); });
        deserializerMap.put("headSequence", (n) -> { this.setHeadSequence(n.getDoubleValue()); });
        deserializerMap.put("historyCount", (n) -> { this.setHistoryCount(n.getDoubleValue()); });
        deserializerMap.put("historySealedAt", (n) -> { this.setHistorySealedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("lastChainedAt", (n) -> { this.setLastChainedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("lastCheckpoint", (n) -> { this.setLastCheckpoint(n.getObjectValue(IntegrityGetResponseLastCheckpoint::createFromDiscriminatorValue)); });
        deserializerMap.put("lastVerifiedAt", (n) -> { this.setLastVerifiedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("lastVerifiedSequence", (n) -> { this.setLastVerifiedSequence(n.getDoubleValue()); });
        deserializerMap.put("lateSealedCount", (n) -> { this.setLateSealedCount(n.getDoubleValue()); });
        deserializerMap.put("pending", (n) -> { this.setPending(n.getDoubleValue()); });
        return deserializerMap;
    }
    /**
     * Gets the headSequence property value. The headSequence property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getHeadSequence() {
        return this.headSequence;
    }
    /**
     * Gets the historyCount property value. The historyCount property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getHistoryCount() {
        return this.historyCount;
    }
    /**
     * Gets the historySealedAt property value. The historySealedAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getHistorySealedAt() {
        return this.historySealedAt;
    }
    /**
     * Gets the lastChainedAt property value. The lastChainedAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getLastChainedAt() {
        return this.lastChainedAt;
    }
    /**
     * Gets the lastCheckpoint property value. The lastCheckpoint property
     * @return a {@link IntegrityGetResponseLastCheckpoint}
     */
    @jakarta.annotation.Nullable
    public IntegrityGetResponseLastCheckpoint getLastCheckpoint() {
        return this.lastCheckpoint;
    }
    /**
     * Gets the lastVerifiedAt property value. The lastVerifiedAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getLastVerifiedAt() {
        return this.lastVerifiedAt;
    }
    /**
     * Gets the lastVerifiedSequence property value. The lastVerifiedSequence property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getLastVerifiedSequence() {
        return this.lastVerifiedSequence;
    }
    /**
     * Gets the lateSealedCount property value. The lateSealedCount property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getLateSealedCount() {
        return this.lateSealedCount;
    }
    /**
     * Gets the pending property value. The pending property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getPending() {
        return this.pending;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("broken", this.getBroken());
        writer.writeDoubleValue("headSequence", this.getHeadSequence());
        writer.writeDoubleValue("historyCount", this.getHistoryCount());
        writer.writeOffsetDateTimeValue("historySealedAt", this.getHistorySealedAt());
        writer.writeOffsetDateTimeValue("lastChainedAt", this.getLastChainedAt());
        writer.writeObjectValue("lastCheckpoint", this.getLastCheckpoint());
        writer.writeOffsetDateTimeValue("lastVerifiedAt", this.getLastVerifiedAt());
        writer.writeDoubleValue("lastVerifiedSequence", this.getLastVerifiedSequence());
        writer.writeDoubleValue("lateSealedCount", this.getLateSealedCount());
        writer.writeDoubleValue("pending", this.getPending());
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
     * Sets the broken property value. The broken property
     * @param value Value to set for the broken property.
     */
    public void setBroken(@jakarta.annotation.Nullable final IntegrityGetResponseBroken value) {
        this.broken = value;
    }
    /**
     * Sets the headSequence property value. The headSequence property
     * @param value Value to set for the headSequence property.
     */
    public void setHeadSequence(@jakarta.annotation.Nullable final Double value) {
        this.headSequence = value;
    }
    /**
     * Sets the historyCount property value. The historyCount property
     * @param value Value to set for the historyCount property.
     */
    public void setHistoryCount(@jakarta.annotation.Nullable final Double value) {
        this.historyCount = value;
    }
    /**
     * Sets the historySealedAt property value. The historySealedAt property
     * @param value Value to set for the historySealedAt property.
     */
    public void setHistorySealedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.historySealedAt = value;
    }
    /**
     * Sets the lastChainedAt property value. The lastChainedAt property
     * @param value Value to set for the lastChainedAt property.
     */
    public void setLastChainedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.lastChainedAt = value;
    }
    /**
     * Sets the lastCheckpoint property value. The lastCheckpoint property
     * @param value Value to set for the lastCheckpoint property.
     */
    public void setLastCheckpoint(@jakarta.annotation.Nullable final IntegrityGetResponseLastCheckpoint value) {
        this.lastCheckpoint = value;
    }
    /**
     * Sets the lastVerifiedAt property value. The lastVerifiedAt property
     * @param value Value to set for the lastVerifiedAt property.
     */
    public void setLastVerifiedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.lastVerifiedAt = value;
    }
    /**
     * Sets the lastVerifiedSequence property value. The lastVerifiedSequence property
     * @param value Value to set for the lastVerifiedSequence property.
     */
    public void setLastVerifiedSequence(@jakarta.annotation.Nullable final Double value) {
        this.lastVerifiedSequence = value;
    }
    /**
     * Sets the lateSealedCount property value. The lateSealedCount property
     * @param value Value to set for the lateSealedCount property.
     */
    public void setLateSealedCount(@jakarta.annotation.Nullable final Double value) {
        this.lateSealedCount = value;
    }
    /**
     * Sets the pending property value. The pending property
     * @param value Value to set for the pending property.
     */
    public void setPending(@jakarta.annotation.Nullable final Double value) {
        this.pending = value;
    }
}
