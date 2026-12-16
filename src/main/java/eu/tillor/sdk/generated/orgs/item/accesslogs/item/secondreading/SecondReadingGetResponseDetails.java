package eu.tillor.sdk.generated.orgs.item.accesslogs.item.secondreading;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class SecondReadingGetResponseDetails implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The box property
     */
    private SecondReadingGetResponseDetailsBox box;
    /**
     * The cameraRead property
     */
    private String cameraRead;
    /**
     * The confidence property
     */
    private Double confidence;
    /**
     * The frameHeight property
     */
    private Double frameHeight;
    /**
     * The frameWidth property
     */
    private Double frameWidth;
    /**
     * The hasPlateCrop property
     */
    private Boolean hasPlateCrop;
    /**
     * The models property
     */
    private SecondReadingGetResponseDetailsModels models;
    /**
     * The offsetMs property
     */
    private Double offsetMs;
    /**
     * The otherPlates property
     */
    private java.util.List<SecondReadingGetResponseDetailsOtherPlates> otherPlates;
    /**
     * The plateStatus property
     */
    private SecondReadingGetResponseDetailsPlateStatus plateStatus;
    /**
     * The registeredPlate property
     */
    private String registeredPlate;
    /**
     * The sampledFrames property
     */
    private Double sampledFrames;
    /**
     * The source property
     */
    private SecondReadingGetResponseDetailsSource source;
    /**
     * The storedValue property
     */
    private String storedValue;
    /**
     * The tapEntryId property
     */
    private String tapEntryId;
    /**
     * The touchesEdge property
     */
    private Boolean touchesEdge;
    /**
     * The votes property
     */
    private Double votes;
    /**
     * Instantiates a new {@link SecondReadingGetResponseDetails} and sets the default values.
     */
    public SecondReadingGetResponseDetails() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link SecondReadingGetResponseDetails}
     */
    @jakarta.annotation.Nonnull
    public static SecondReadingGetResponseDetails createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new SecondReadingGetResponseDetails();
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
     * Gets the box property value. The box property
     * @return a {@link SecondReadingGetResponseDetailsBox}
     */
    @jakarta.annotation.Nullable
    public SecondReadingGetResponseDetailsBox getBox() {
        return this.box;
    }
    /**
     * Gets the cameraRead property value. The cameraRead property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCameraRead() {
        return this.cameraRead;
    }
    /**
     * Gets the confidence property value. The confidence property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getConfidence() {
        return this.confidence;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(17);
        deserializerMap.put("box", (n) -> { this.setBox(n.getObjectValue(SecondReadingGetResponseDetailsBox::createFromDiscriminatorValue)); });
        deserializerMap.put("cameraRead", (n) -> { this.setCameraRead(n.getStringValue()); });
        deserializerMap.put("confidence", (n) -> { this.setConfidence(n.getDoubleValue()); });
        deserializerMap.put("frameHeight", (n) -> { this.setFrameHeight(n.getDoubleValue()); });
        deserializerMap.put("frameWidth", (n) -> { this.setFrameWidth(n.getDoubleValue()); });
        deserializerMap.put("hasPlateCrop", (n) -> { this.setHasPlateCrop(n.getBooleanValue()); });
        deserializerMap.put("models", (n) -> { this.setModels(n.getObjectValue(SecondReadingGetResponseDetailsModels::createFromDiscriminatorValue)); });
        deserializerMap.put("offsetMs", (n) -> { this.setOffsetMs(n.getDoubleValue()); });
        deserializerMap.put("otherPlates", (n) -> { this.setOtherPlates(n.getCollectionOfObjectValues(SecondReadingGetResponseDetailsOtherPlates::createFromDiscriminatorValue)); });
        deserializerMap.put("plateStatus", (n) -> { this.setPlateStatus(n.getEnumValue(SecondReadingGetResponseDetailsPlateStatus::forValue)); });
        deserializerMap.put("registeredPlate", (n) -> { this.setRegisteredPlate(n.getStringValue()); });
        deserializerMap.put("sampledFrames", (n) -> { this.setSampledFrames(n.getDoubleValue()); });
        deserializerMap.put("source", (n) -> { this.setSource(n.getEnumValue(SecondReadingGetResponseDetailsSource::forValue)); });
        deserializerMap.put("storedValue", (n) -> { this.setStoredValue(n.getStringValue()); });
        deserializerMap.put("tapEntryId", (n) -> { this.setTapEntryId(n.getStringValue()); });
        deserializerMap.put("touchesEdge", (n) -> { this.setTouchesEdge(n.getBooleanValue()); });
        deserializerMap.put("votes", (n) -> { this.setVotes(n.getDoubleValue()); });
        return deserializerMap;
    }
    /**
     * Gets the frameHeight property value. The frameHeight property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getFrameHeight() {
        return this.frameHeight;
    }
    /**
     * Gets the frameWidth property value. The frameWidth property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getFrameWidth() {
        return this.frameWidth;
    }
    /**
     * Gets the hasPlateCrop property value. The hasPlateCrop property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getHasPlateCrop() {
        return this.hasPlateCrop;
    }
    /**
     * Gets the models property value. The models property
     * @return a {@link SecondReadingGetResponseDetailsModels}
     */
    @jakarta.annotation.Nullable
    public SecondReadingGetResponseDetailsModels getModels() {
        return this.models;
    }
    /**
     * Gets the offsetMs property value. The offsetMs property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getOffsetMs() {
        return this.offsetMs;
    }
    /**
     * Gets the otherPlates property value. The otherPlates property
     * @return a {@link java.util.List<SecondReadingGetResponseDetailsOtherPlates>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<SecondReadingGetResponseDetailsOtherPlates> getOtherPlates() {
        return this.otherPlates;
    }
    /**
     * Gets the plateStatus property value. The plateStatus property
     * @return a {@link SecondReadingGetResponseDetailsPlateStatus}
     */
    @jakarta.annotation.Nullable
    public SecondReadingGetResponseDetailsPlateStatus getPlateStatus() {
        return this.plateStatus;
    }
    /**
     * Gets the registeredPlate property value. The registeredPlate property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getRegisteredPlate() {
        return this.registeredPlate;
    }
    /**
     * Gets the sampledFrames property value. The sampledFrames property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getSampledFrames() {
        return this.sampledFrames;
    }
    /**
     * Gets the source property value. The source property
     * @return a {@link SecondReadingGetResponseDetailsSource}
     */
    @jakarta.annotation.Nullable
    public SecondReadingGetResponseDetailsSource getSource() {
        return this.source;
    }
    /**
     * Gets the storedValue property value. The storedValue property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getStoredValue() {
        return this.storedValue;
    }
    /**
     * Gets the tapEntryId property value. The tapEntryId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getTapEntryId() {
        return this.tapEntryId;
    }
    /**
     * Gets the touchesEdge property value. The touchesEdge property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getTouchesEdge() {
        return this.touchesEdge;
    }
    /**
     * Gets the votes property value. The votes property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getVotes() {
        return this.votes;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("box", this.getBox());
        writer.writeStringValue("cameraRead", this.getCameraRead());
        writer.writeDoubleValue("confidence", this.getConfidence());
        writer.writeDoubleValue("frameHeight", this.getFrameHeight());
        writer.writeDoubleValue("frameWidth", this.getFrameWidth());
        writer.writeBooleanValue("hasPlateCrop", this.getHasPlateCrop());
        writer.writeObjectValue("models", this.getModels());
        writer.writeDoubleValue("offsetMs", this.getOffsetMs());
        writer.writeCollectionOfObjectValues("otherPlates", this.getOtherPlates());
        writer.writeEnumValue("plateStatus", this.getPlateStatus());
        writer.writeStringValue("registeredPlate", this.getRegisteredPlate());
        writer.writeDoubleValue("sampledFrames", this.getSampledFrames());
        writer.writeEnumValue("source", this.getSource());
        writer.writeStringValue("storedValue", this.getStoredValue());
        writer.writeStringValue("tapEntryId", this.getTapEntryId());
        writer.writeBooleanValue("touchesEdge", this.getTouchesEdge());
        writer.writeDoubleValue("votes", this.getVotes());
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
     * Sets the box property value. The box property
     * @param value Value to set for the box property.
     */
    public void setBox(@jakarta.annotation.Nullable final SecondReadingGetResponseDetailsBox value) {
        this.box = value;
    }
    /**
     * Sets the cameraRead property value. The cameraRead property
     * @param value Value to set for the cameraRead property.
     */
    public void setCameraRead(@jakarta.annotation.Nullable final String value) {
        this.cameraRead = value;
    }
    /**
     * Sets the confidence property value. The confidence property
     * @param value Value to set for the confidence property.
     */
    public void setConfidence(@jakarta.annotation.Nullable final Double value) {
        this.confidence = value;
    }
    /**
     * Sets the frameHeight property value. The frameHeight property
     * @param value Value to set for the frameHeight property.
     */
    public void setFrameHeight(@jakarta.annotation.Nullable final Double value) {
        this.frameHeight = value;
    }
    /**
     * Sets the frameWidth property value. The frameWidth property
     * @param value Value to set for the frameWidth property.
     */
    public void setFrameWidth(@jakarta.annotation.Nullable final Double value) {
        this.frameWidth = value;
    }
    /**
     * Sets the hasPlateCrop property value. The hasPlateCrop property
     * @param value Value to set for the hasPlateCrop property.
     */
    public void setHasPlateCrop(@jakarta.annotation.Nullable final Boolean value) {
        this.hasPlateCrop = value;
    }
    /**
     * Sets the models property value. The models property
     * @param value Value to set for the models property.
     */
    public void setModels(@jakarta.annotation.Nullable final SecondReadingGetResponseDetailsModels value) {
        this.models = value;
    }
    /**
     * Sets the offsetMs property value. The offsetMs property
     * @param value Value to set for the offsetMs property.
     */
    public void setOffsetMs(@jakarta.annotation.Nullable final Double value) {
        this.offsetMs = value;
    }
    /**
     * Sets the otherPlates property value. The otherPlates property
     * @param value Value to set for the otherPlates property.
     */
    public void setOtherPlates(@jakarta.annotation.Nullable final java.util.List<SecondReadingGetResponseDetailsOtherPlates> value) {
        this.otherPlates = value;
    }
    /**
     * Sets the plateStatus property value. The plateStatus property
     * @param value Value to set for the plateStatus property.
     */
    public void setPlateStatus(@jakarta.annotation.Nullable final SecondReadingGetResponseDetailsPlateStatus value) {
        this.plateStatus = value;
    }
    /**
     * Sets the registeredPlate property value. The registeredPlate property
     * @param value Value to set for the registeredPlate property.
     */
    public void setRegisteredPlate(@jakarta.annotation.Nullable final String value) {
        this.registeredPlate = value;
    }
    /**
     * Sets the sampledFrames property value. The sampledFrames property
     * @param value Value to set for the sampledFrames property.
     */
    public void setSampledFrames(@jakarta.annotation.Nullable final Double value) {
        this.sampledFrames = value;
    }
    /**
     * Sets the source property value. The source property
     * @param value Value to set for the source property.
     */
    public void setSource(@jakarta.annotation.Nullable final SecondReadingGetResponseDetailsSource value) {
        this.source = value;
    }
    /**
     * Sets the storedValue property value. The storedValue property
     * @param value Value to set for the storedValue property.
     */
    public void setStoredValue(@jakarta.annotation.Nullable final String value) {
        this.storedValue = value;
    }
    /**
     * Sets the tapEntryId property value. The tapEntryId property
     * @param value Value to set for the tapEntryId property.
     */
    public void setTapEntryId(@jakarta.annotation.Nullable final String value) {
        this.tapEntryId = value;
    }
    /**
     * Sets the touchesEdge property value. The touchesEdge property
     * @param value Value to set for the touchesEdge property.
     */
    public void setTouchesEdge(@jakarta.annotation.Nullable final Boolean value) {
        this.touchesEdge = value;
    }
    /**
     * Sets the votes property value. The votes property
     * @param value Value to set for the votes property.
     */
    public void setVotes(@jakarta.annotation.Nullable final Double value) {
        this.votes = value;
    }
}
