package eu.tillor.sdk.generated.orgs.item.accesslogs.item.camerasnapshot;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class CameraSnapshotGetResponseMember2 implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The imageUrl property
     */
    private String imageUrl;
    /**
     * The offsetSeconds property
     */
    private Double offsetSeconds;
    /**
     * The status property
     */
    private String status;
    /**
     * The stored property
     */
    private Boolean stored;
    /**
     * The timestampMs property
     */
    private Double timestampMs;
    /**
     * Instantiates a new {@link CameraSnapshotGetResponseMember2} and sets the default values.
     */
    public CameraSnapshotGetResponseMember2() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CameraSnapshotGetResponseMember2}
     */
    @jakarta.annotation.Nonnull
    public static CameraSnapshotGetResponseMember2 createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CameraSnapshotGetResponseMember2();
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(5);
        deserializerMap.put("imageUrl", (n) -> { this.setImageUrl(n.getStringValue()); });
        deserializerMap.put("offsetSeconds", (n) -> { this.setOffsetSeconds(n.getDoubleValue()); });
        deserializerMap.put("status", (n) -> { this.setStatus(n.getStringValue()); });
        deserializerMap.put("stored", (n) -> { this.setStored(n.getBooleanValue()); });
        deserializerMap.put("timestampMs", (n) -> { this.setTimestampMs(n.getDoubleValue()); });
        return deserializerMap;
    }
    /**
     * Gets the imageUrl property value. The imageUrl property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getImageUrl() {
        return this.imageUrl;
    }
    /**
     * Gets the offsetSeconds property value. The offsetSeconds property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getOffsetSeconds() {
        return this.offsetSeconds;
    }
    /**
     * Gets the status property value. The status property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getStatus() {
        return this.status;
    }
    /**
     * Gets the stored property value. The stored property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getStored() {
        return this.stored;
    }
    /**
     * Gets the timestampMs property value. The timestampMs property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getTimestampMs() {
        return this.timestampMs;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("imageUrl", this.getImageUrl());
        writer.writeDoubleValue("offsetSeconds", this.getOffsetSeconds());
        writer.writeStringValue("status", this.getStatus());
        writer.writeBooleanValue("stored", this.getStored());
        writer.writeDoubleValue("timestampMs", this.getTimestampMs());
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
     * Sets the imageUrl property value. The imageUrl property
     * @param value Value to set for the imageUrl property.
     */
    public void setImageUrl(@jakarta.annotation.Nullable final String value) {
        this.imageUrl = value;
    }
    /**
     * Sets the offsetSeconds property value. The offsetSeconds property
     * @param value Value to set for the offsetSeconds property.
     */
    public void setOffsetSeconds(@jakarta.annotation.Nullable final Double value) {
        this.offsetSeconds = value;
    }
    /**
     * Sets the status property value. The status property
     * @param value Value to set for the status property.
     */
    public void setStatus(@jakarta.annotation.Nullable final String value) {
        this.status = value;
    }
    /**
     * Sets the stored property value. The stored property
     * @param value Value to set for the stored property.
     */
    public void setStored(@jakarta.annotation.Nullable final Boolean value) {
        this.stored = value;
    }
    /**
     * Sets the timestampMs property value. The timestampMs property
     * @param value Value to set for the timestampMs property.
     */
    public void setTimestampMs(@jakarta.annotation.Nullable final Double value) {
        this.timestampMs = value;
    }
}
