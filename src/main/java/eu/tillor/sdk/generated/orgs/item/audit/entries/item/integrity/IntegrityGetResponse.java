package eu.tillor.sdk.generated.orgs.item.audit.entries.item.integrity;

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
     * The chainHash property
     */
    private String chainHash;
    /**
     * The checkpoint property
     */
    private IntegrityGetResponseCheckpoint checkpoint;
    /**
     * The contentHash property
     */
    private String contentHash;
    /**
     * The createdAt property
     */
    private OffsetDateTime createdAt;
    /**
     * The sealDelayMs property
     */
    private Double sealDelayMs;
    /**
     * The sequence property
     */
    private Double sequence;
    /**
     * The state property
     */
    private IntegrityGetResponseState state;
    /**
     * The verified property
     */
    private Boolean verified;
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
     * Gets the chainHash property value. The chainHash property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getChainHash() {
        return this.chainHash;
    }
    /**
     * Gets the checkpoint property value. The checkpoint property
     * @return a {@link IntegrityGetResponseCheckpoint}
     */
    @jakarta.annotation.Nullable
    public IntegrityGetResponseCheckpoint getCheckpoint() {
        return this.checkpoint;
    }
    /**
     * Gets the contentHash property value. The contentHash property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getContentHash() {
        return this.contentHash;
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
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(8);
        deserializerMap.put("chainHash", (n) -> { this.setChainHash(n.getStringValue()); });
        deserializerMap.put("checkpoint", (n) -> { this.setCheckpoint(n.getObjectValue(IntegrityGetResponseCheckpoint::createFromDiscriminatorValue)); });
        deserializerMap.put("contentHash", (n) -> { this.setContentHash(n.getStringValue()); });
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("sealDelayMs", (n) -> { this.setSealDelayMs(n.getDoubleValue()); });
        deserializerMap.put("sequence", (n) -> { this.setSequence(n.getDoubleValue()); });
        deserializerMap.put("state", (n) -> { this.setState(n.getEnumValue(IntegrityGetResponseState::forValue)); });
        deserializerMap.put("verified", (n) -> { this.setVerified(n.getBooleanValue()); });
        return deserializerMap;
    }
    /**
     * Gets the sealDelayMs property value. The sealDelayMs property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getSealDelayMs() {
        return this.sealDelayMs;
    }
    /**
     * Gets the sequence property value. The sequence property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getSequence() {
        return this.sequence;
    }
    /**
     * Gets the state property value. The state property
     * @return a {@link IntegrityGetResponseState}
     */
    @jakarta.annotation.Nullable
    public IntegrityGetResponseState getState() {
        return this.state;
    }
    /**
     * Gets the verified property value. The verified property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getVerified() {
        return this.verified;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("chainHash", this.getChainHash());
        writer.writeObjectValue("checkpoint", this.getCheckpoint());
        writer.writeStringValue("contentHash", this.getContentHash());
        writer.writeOffsetDateTimeValue("createdAt", this.getCreatedAt());
        writer.writeDoubleValue("sealDelayMs", this.getSealDelayMs());
        writer.writeDoubleValue("sequence", this.getSequence());
        writer.writeEnumValue("state", this.getState());
        writer.writeBooleanValue("verified", this.getVerified());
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
     * Sets the chainHash property value. The chainHash property
     * @param value Value to set for the chainHash property.
     */
    public void setChainHash(@jakarta.annotation.Nullable final String value) {
        this.chainHash = value;
    }
    /**
     * Sets the checkpoint property value. The checkpoint property
     * @param value Value to set for the checkpoint property.
     */
    public void setCheckpoint(@jakarta.annotation.Nullable final IntegrityGetResponseCheckpoint value) {
        this.checkpoint = value;
    }
    /**
     * Sets the contentHash property value. The contentHash property
     * @param value Value to set for the contentHash property.
     */
    public void setContentHash(@jakarta.annotation.Nullable final String value) {
        this.contentHash = value;
    }
    /**
     * Sets the createdAt property value. The createdAt property
     * @param value Value to set for the createdAt property.
     */
    public void setCreatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.createdAt = value;
    }
    /**
     * Sets the sealDelayMs property value. The sealDelayMs property
     * @param value Value to set for the sealDelayMs property.
     */
    public void setSealDelayMs(@jakarta.annotation.Nullable final Double value) {
        this.sealDelayMs = value;
    }
    /**
     * Sets the sequence property value. The sequence property
     * @param value Value to set for the sequence property.
     */
    public void setSequence(@jakarta.annotation.Nullable final Double value) {
        this.sequence = value;
    }
    /**
     * Sets the state property value. The state property
     * @param value Value to set for the state property.
     */
    public void setState(@jakarta.annotation.Nullable final IntegrityGetResponseState value) {
        this.state = value;
    }
    /**
     * Sets the verified property value. The verified property
     * @param value Value to set for the verified property.
     */
    public void setVerified(@jakarta.annotation.Nullable final Boolean value) {
        this.verified = value;
    }
}
