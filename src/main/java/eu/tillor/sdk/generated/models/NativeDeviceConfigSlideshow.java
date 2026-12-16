package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class NativeDeviceConfigSlideshow implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The fit property
     */
    private NativeDeviceConfigSlideshowFit fit;
    /**
     * The idleSeconds property
     */
    private Double idleSeconds;
    /**
     * The intervalSeconds property
     */
    private Double intervalSeconds;
    /**
     * The mode property
     */
    private NativeDeviceConfigSlideshowMode mode;
    /**
     * The slides property
     */
    private java.util.List<NativeDeviceConfigSlideshowSlides> slides;
    /**
     * Instantiates a new {@link NativeDeviceConfigSlideshow} and sets the default values.
     */
    public NativeDeviceConfigSlideshow() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link NativeDeviceConfigSlideshow}
     */
    @jakarta.annotation.Nonnull
    public static NativeDeviceConfigSlideshow createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new NativeDeviceConfigSlideshow();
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
        deserializerMap.put("fit", (n) -> { this.setFit(n.getEnumValue(NativeDeviceConfigSlideshowFit::forValue)); });
        deserializerMap.put("idleSeconds", (n) -> { this.setIdleSeconds(n.getDoubleValue()); });
        deserializerMap.put("intervalSeconds", (n) -> { this.setIntervalSeconds(n.getDoubleValue()); });
        deserializerMap.put("mode", (n) -> { this.setMode(n.getEnumValue(NativeDeviceConfigSlideshowMode::forValue)); });
        deserializerMap.put("slides", (n) -> { this.setSlides(n.getCollectionOfObjectValues(NativeDeviceConfigSlideshowSlides::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the fit property value. The fit property
     * @return a {@link NativeDeviceConfigSlideshowFit}
     */
    @jakarta.annotation.Nullable
    public NativeDeviceConfigSlideshowFit getFit() {
        return this.fit;
    }
    /**
     * Gets the idleSeconds property value. The idleSeconds property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getIdleSeconds() {
        return this.idleSeconds;
    }
    /**
     * Gets the intervalSeconds property value. The intervalSeconds property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getIntervalSeconds() {
        return this.intervalSeconds;
    }
    /**
     * Gets the mode property value. The mode property
     * @return a {@link NativeDeviceConfigSlideshowMode}
     */
    @jakarta.annotation.Nullable
    public NativeDeviceConfigSlideshowMode getMode() {
        return this.mode;
    }
    /**
     * Gets the slides property value. The slides property
     * @return a {@link java.util.List<NativeDeviceConfigSlideshowSlides>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<NativeDeviceConfigSlideshowSlides> getSlides() {
        return this.slides;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeEnumValue("fit", this.getFit());
        writer.writeDoubleValue("idleSeconds", this.getIdleSeconds());
        writer.writeDoubleValue("intervalSeconds", this.getIntervalSeconds());
        writer.writeEnumValue("mode", this.getMode());
        writer.writeCollectionOfObjectValues("slides", this.getSlides());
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
     * Sets the fit property value. The fit property
     * @param value Value to set for the fit property.
     */
    public void setFit(@jakarta.annotation.Nullable final NativeDeviceConfigSlideshowFit value) {
        this.fit = value;
    }
    /**
     * Sets the idleSeconds property value. The idleSeconds property
     * @param value Value to set for the idleSeconds property.
     */
    public void setIdleSeconds(@jakarta.annotation.Nullable final Double value) {
        this.idleSeconds = value;
    }
    /**
     * Sets the intervalSeconds property value. The intervalSeconds property
     * @param value Value to set for the intervalSeconds property.
     */
    public void setIntervalSeconds(@jakarta.annotation.Nullable final Double value) {
        this.intervalSeconds = value;
    }
    /**
     * Sets the mode property value. The mode property
     * @param value Value to set for the mode property.
     */
    public void setMode(@jakarta.annotation.Nullable final NativeDeviceConfigSlideshowMode value) {
        this.mode = value;
    }
    /**
     * Sets the slides property value. The slides property
     * @param value Value to set for the slides property.
     */
    public void setSlides(@jakarta.annotation.Nullable final java.util.List<NativeDeviceConfigSlideshowSlides> value) {
        this.slides = value;
    }
}
