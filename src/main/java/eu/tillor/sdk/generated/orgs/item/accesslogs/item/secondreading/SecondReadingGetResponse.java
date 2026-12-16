package eu.tillor.sdk.generated.orgs.item.accesslogs.item.secondreading;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class SecondReadingGetResponse implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The details property
     */
    private SecondReadingGetResponseDetails details;
    /**
     * The outcome property
     */
    private SecondReadingGetResponseOutcome outcome;
    /**
     * The plate property
     */
    private String plate;
    /**
     * The plateImageDataUrl property
     */
    private String plateImageDataUrl;
    /**
     * The readAt property
     */
    private OffsetDateTime readAt;
    /**
     * Instantiates a new {@link SecondReadingGetResponse} and sets the default values.
     */
    public SecondReadingGetResponse() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link SecondReadingGetResponse}
     */
    @jakarta.annotation.Nonnull
    public static SecondReadingGetResponse createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new SecondReadingGetResponse();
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
     * Gets the details property value. The details property
     * @return a {@link SecondReadingGetResponseDetails}
     */
    @jakarta.annotation.Nullable
    public SecondReadingGetResponseDetails getDetails() {
        return this.details;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(5);
        deserializerMap.put("details", (n) -> { this.setDetails(n.getObjectValue(SecondReadingGetResponseDetails::createFromDiscriminatorValue)); });
        deserializerMap.put("outcome", (n) -> { this.setOutcome(n.getEnumValue(SecondReadingGetResponseOutcome::forValue)); });
        deserializerMap.put("plate", (n) -> { this.setPlate(n.getStringValue()); });
        deserializerMap.put("plateImageDataUrl", (n) -> { this.setPlateImageDataUrl(n.getStringValue()); });
        deserializerMap.put("readAt", (n) -> { this.setReadAt(n.getOffsetDateTimeValue()); });
        return deserializerMap;
    }
    /**
     * Gets the outcome property value. The outcome property
     * @return a {@link SecondReadingGetResponseOutcome}
     */
    @jakarta.annotation.Nullable
    public SecondReadingGetResponseOutcome getOutcome() {
        return this.outcome;
    }
    /**
     * Gets the plate property value. The plate property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getPlate() {
        return this.plate;
    }
    /**
     * Gets the plateImageDataUrl property value. The plateImageDataUrl property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getPlateImageDataUrl() {
        return this.plateImageDataUrl;
    }
    /**
     * Gets the readAt property value. The readAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getReadAt() {
        return this.readAt;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("details", this.getDetails());
        writer.writeEnumValue("outcome", this.getOutcome());
        writer.writeStringValue("plate", this.getPlate());
        writer.writeStringValue("plateImageDataUrl", this.getPlateImageDataUrl());
        writer.writeOffsetDateTimeValue("readAt", this.getReadAt());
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
     * Sets the details property value. The details property
     * @param value Value to set for the details property.
     */
    public void setDetails(@jakarta.annotation.Nullable final SecondReadingGetResponseDetails value) {
        this.details = value;
    }
    /**
     * Sets the outcome property value. The outcome property
     * @param value Value to set for the outcome property.
     */
    public void setOutcome(@jakarta.annotation.Nullable final SecondReadingGetResponseOutcome value) {
        this.outcome = value;
    }
    /**
     * Sets the plate property value. The plate property
     * @param value Value to set for the plate property.
     */
    public void setPlate(@jakarta.annotation.Nullable final String value) {
        this.plate = value;
    }
    /**
     * Sets the plateImageDataUrl property value. The plateImageDataUrl property
     * @param value Value to set for the plateImageDataUrl property.
     */
    public void setPlateImageDataUrl(@jakarta.annotation.Nullable final String value) {
        this.plateImageDataUrl = value;
    }
    /**
     * Sets the readAt property value. The readAt property
     * @param value Value to set for the readAt property.
     */
    public void setReadAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.readAt = value;
    }
}
