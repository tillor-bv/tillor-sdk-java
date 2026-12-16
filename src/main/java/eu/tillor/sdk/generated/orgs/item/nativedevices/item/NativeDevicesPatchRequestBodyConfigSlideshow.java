package eu.tillor.sdk.generated.orgs.item.nativedevices.item;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class NativeDevicesPatchRequestBodyConfigSlideshow implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The fit property
     */
    private NativeDevicesPatchRequestBodyConfigSlideshowFit fit;
    /**
     * The idleSeconds property
     */
    private Integer idleSeconds;
    /**
     * The intervalSeconds property
     */
    private Integer intervalSeconds;
    /**
     * The mode property
     */
    private NativeDevicesPatchRequestBodyConfigSlideshowMode mode;
    /**
     * The slides property
     */
    private java.util.List<NativeDevicesPatchRequestBodyConfigSlideshowSlides> slides;
    /**
     * Instantiates a new {@link NativeDevicesPatchRequestBodyConfigSlideshow} and sets the default values.
     */
    public NativeDevicesPatchRequestBodyConfigSlideshow() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link NativeDevicesPatchRequestBodyConfigSlideshow}
     */
    @jakarta.annotation.Nonnull
    public static NativeDevicesPatchRequestBodyConfigSlideshow createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new NativeDevicesPatchRequestBodyConfigSlideshow();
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
        deserializerMap.put("fit", (n) -> { this.setFit(n.getEnumValue(NativeDevicesPatchRequestBodyConfigSlideshowFit::forValue)); });
        deserializerMap.put("idleSeconds", (n) -> { this.setIdleSeconds(n.getIntegerValue()); });
        deserializerMap.put("intervalSeconds", (n) -> { this.setIntervalSeconds(n.getIntegerValue()); });
        deserializerMap.put("mode", (n) -> { this.setMode(n.getEnumValue(NativeDevicesPatchRequestBodyConfigSlideshowMode::forValue)); });
        deserializerMap.put("slides", (n) -> { this.setSlides(n.getCollectionOfObjectValues(NativeDevicesPatchRequestBodyConfigSlideshowSlides::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the fit property value. The fit property
     * @return a {@link NativeDevicesPatchRequestBodyConfigSlideshowFit}
     */
    @jakarta.annotation.Nullable
    public NativeDevicesPatchRequestBodyConfigSlideshowFit getFit() {
        return this.fit;
    }
    /**
     * Gets the idleSeconds property value. The idleSeconds property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getIdleSeconds() {
        return this.idleSeconds;
    }
    /**
     * Gets the intervalSeconds property value. The intervalSeconds property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getIntervalSeconds() {
        return this.intervalSeconds;
    }
    /**
     * Gets the mode property value. The mode property
     * @return a {@link NativeDevicesPatchRequestBodyConfigSlideshowMode}
     */
    @jakarta.annotation.Nullable
    public NativeDevicesPatchRequestBodyConfigSlideshowMode getMode() {
        return this.mode;
    }
    /**
     * Gets the slides property value. The slides property
     * @return a {@link java.util.List<NativeDevicesPatchRequestBodyConfigSlideshowSlides>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<NativeDevicesPatchRequestBodyConfigSlideshowSlides> getSlides() {
        return this.slides;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeEnumValue("fit", this.getFit());
        writer.writeIntegerValue("idleSeconds", this.getIdleSeconds());
        writer.writeIntegerValue("intervalSeconds", this.getIntervalSeconds());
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
    public void setFit(@jakarta.annotation.Nullable final NativeDevicesPatchRequestBodyConfigSlideshowFit value) {
        this.fit = value;
    }
    /**
     * Sets the idleSeconds property value. The idleSeconds property
     * @param value Value to set for the idleSeconds property.
     */
    public void setIdleSeconds(@jakarta.annotation.Nullable final Integer value) {
        this.idleSeconds = value;
    }
    /**
     * Sets the intervalSeconds property value. The intervalSeconds property
     * @param value Value to set for the intervalSeconds property.
     */
    public void setIntervalSeconds(@jakarta.annotation.Nullable final Integer value) {
        this.intervalSeconds = value;
    }
    /**
     * Sets the mode property value. The mode property
     * @param value Value to set for the mode property.
     */
    public void setMode(@jakarta.annotation.Nullable final NativeDevicesPatchRequestBodyConfigSlideshowMode value) {
        this.mode = value;
    }
    /**
     * Sets the slides property value. The slides property
     * @param value Value to set for the slides property.
     */
    public void setSlides(@jakarta.annotation.Nullable final java.util.List<NativeDevicesPatchRequestBodyConfigSlideshowSlides> value) {
        this.slides = value;
    }
}
