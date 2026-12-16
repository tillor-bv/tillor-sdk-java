package eu.tillor.sdk.generated.orgs.item.occupations.item;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class OccupationsDeleteRequestBodyEndReadings implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The meterId property
     */
    private String meterId;
    /**
     * The readingAt property
     */
    private OffsetDateTime readingAt;
    /**
     * The readingId property
     */
    private String readingId;
    /**
     * The value property
     */
    private Double value;
    /**
     * Instantiates a new {@link OccupationsDeleteRequestBodyEndReadings} and sets the default values.
     */
    public OccupationsDeleteRequestBodyEndReadings() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link OccupationsDeleteRequestBodyEndReadings}
     */
    @jakarta.annotation.Nonnull
    public static OccupationsDeleteRequestBodyEndReadings createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new OccupationsDeleteRequestBodyEndReadings();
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(4);
        deserializerMap.put("meterId", (n) -> { this.setMeterId(n.getStringValue()); });
        deserializerMap.put("readingAt", (n) -> { this.setReadingAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("readingId", (n) -> { this.setReadingId(n.getStringValue()); });
        deserializerMap.put("value", (n) -> { this.setValue(n.getDoubleValue()); });
        return deserializerMap;
    }
    /**
     * Gets the meterId property value. The meterId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getMeterId() {
        return this.meterId;
    }
    /**
     * Gets the readingAt property value. The readingAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getReadingAt() {
        return this.readingAt;
    }
    /**
     * Gets the readingId property value. The readingId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getReadingId() {
        return this.readingId;
    }
    /**
     * Gets the value property value. The value property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getValue() {
        return this.value;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("meterId", this.getMeterId());
        writer.writeOffsetDateTimeValue("readingAt", this.getReadingAt());
        writer.writeStringValue("readingId", this.getReadingId());
        writer.writeDoubleValue("value", this.getValue());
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
     * Sets the meterId property value. The meterId property
     * @param value Value to set for the meterId property.
     */
    public void setMeterId(@jakarta.annotation.Nullable final String value) {
        this.meterId = value;
    }
    /**
     * Sets the readingAt property value. The readingAt property
     * @param value Value to set for the readingAt property.
     */
    public void setReadingAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.readingAt = value;
    }
    /**
     * Sets the readingId property value. The readingId property
     * @param value Value to set for the readingId property.
     */
    public void setReadingId(@jakarta.annotation.Nullable final String value) {
        this.readingId = value;
    }
    /**
     * Sets the value property value. The value property
     * @param value Value to set for the value property.
     */
    public void setValue(@jakarta.annotation.Nullable final Double value) {
        this.value = value;
    }
}
