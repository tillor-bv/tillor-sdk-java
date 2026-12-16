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
public class IntegrityGetResponseLastCheckpoint implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The sequence property
     */
    private Double sequence;
    /**
     * The timestampAuthority property
     */
    private String timestampAuthority;
    /**
     * The timestampedAt property
     */
    private OffsetDateTime timestampedAt;
    /**
     * Instantiates a new {@link IntegrityGetResponseLastCheckpoint} and sets the default values.
     */
    public IntegrityGetResponseLastCheckpoint() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link IntegrityGetResponseLastCheckpoint}
     */
    @jakarta.annotation.Nonnull
    public static IntegrityGetResponseLastCheckpoint createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new IntegrityGetResponseLastCheckpoint();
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
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(3);
        deserializerMap.put("sequence", (n) -> { this.setSequence(n.getDoubleValue()); });
        deserializerMap.put("timestampAuthority", (n) -> { this.setTimestampAuthority(n.getStringValue()); });
        deserializerMap.put("timestampedAt", (n) -> { this.setTimestampedAt(n.getOffsetDateTimeValue()); });
        return deserializerMap;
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
     * Gets the timestampAuthority property value. The timestampAuthority property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getTimestampAuthority() {
        return this.timestampAuthority;
    }
    /**
     * Gets the timestampedAt property value. The timestampedAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getTimestampedAt() {
        return this.timestampedAt;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeDoubleValue("sequence", this.getSequence());
        writer.writeStringValue("timestampAuthority", this.getTimestampAuthority());
        writer.writeOffsetDateTimeValue("timestampedAt", this.getTimestampedAt());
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
     * Sets the sequence property value. The sequence property
     * @param value Value to set for the sequence property.
     */
    public void setSequence(@jakarta.annotation.Nullable final Double value) {
        this.sequence = value;
    }
    /**
     * Sets the timestampAuthority property value. The timestampAuthority property
     * @param value Value to set for the timestampAuthority property.
     */
    public void setTimestampAuthority(@jakarta.annotation.Nullable final String value) {
        this.timestampAuthority = value;
    }
    /**
     * Sets the timestampedAt property value. The timestampedAt property
     * @param value Value to set for the timestampedAt property.
     */
    public void setTimestampedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.timestampedAt = value;
    }
}
