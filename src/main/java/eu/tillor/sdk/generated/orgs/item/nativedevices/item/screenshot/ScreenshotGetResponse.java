package eu.tillor.sdk.generated.orgs.item.nativedevices.item.screenshot;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class ScreenshotGetResponse implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The dataUrl property
     */
    private String dataUrl;
    /**
     * The takenAt property
     */
    private OffsetDateTime takenAt;
    /**
     * Instantiates a new {@link ScreenshotGetResponse} and sets the default values.
     */
    public ScreenshotGetResponse() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link ScreenshotGetResponse}
     */
    @jakarta.annotation.Nonnull
    public static ScreenshotGetResponse createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new ScreenshotGetResponse();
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
     * Gets the dataUrl property value. The dataUrl property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getDataUrl() {
        return this.dataUrl;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(2);
        deserializerMap.put("dataUrl", (n) -> { this.setDataUrl(n.getStringValue()); });
        deserializerMap.put("takenAt", (n) -> { this.setTakenAt(n.getOffsetDateTimeValue()); });
        return deserializerMap;
    }
    /**
     * Gets the takenAt property value. The takenAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getTakenAt() {
        return this.takenAt;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("dataUrl", this.getDataUrl());
        writer.writeOffsetDateTimeValue("takenAt", this.getTakenAt());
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
     * Sets the dataUrl property value. The dataUrl property
     * @param value Value to set for the dataUrl property.
     */
    public void setDataUrl(@jakarta.annotation.Nullable final String value) {
        this.dataUrl = value;
    }
    /**
     * Sets the takenAt property value. The takenAt property
     * @param value Value to set for the takenAt property.
     */
    public void setTakenAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.takenAt = value;
    }
}
