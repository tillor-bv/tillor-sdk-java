package eu.tillor.sdk.generated.orgs.item.meters.item.capabilities;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class CapabilitiesGetResponse implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The hasAlarmCapability property
     */
    private Boolean hasAlarmCapability;
    /**
     * The hasAmperageAdjustment property
     */
    private Boolean hasAmperageAdjustment;
    /**
     * The hasAmperageWarningConfig property
     */
    private Boolean hasAmperageWarningConfig;
    /**
     * The hasSwitchCapability property
     */
    private Boolean hasSwitchCapability;
    /**
     * The isSynchronizable property
     */
    private Boolean isSynchronizable;
    /**
     * Instantiates a new {@link CapabilitiesGetResponse} and sets the default values.
     */
    public CapabilitiesGetResponse() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CapabilitiesGetResponse}
     */
    @jakarta.annotation.Nonnull
    public static CapabilitiesGetResponse createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CapabilitiesGetResponse();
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
        deserializerMap.put("hasAlarmCapability", (n) -> { this.setHasAlarmCapability(n.getBooleanValue()); });
        deserializerMap.put("hasAmperageAdjustment", (n) -> { this.setHasAmperageAdjustment(n.getBooleanValue()); });
        deserializerMap.put("hasAmperageWarningConfig", (n) -> { this.setHasAmperageWarningConfig(n.getBooleanValue()); });
        deserializerMap.put("hasSwitchCapability", (n) -> { this.setHasSwitchCapability(n.getBooleanValue()); });
        deserializerMap.put("isSynchronizable", (n) -> { this.setIsSynchronizable(n.getBooleanValue()); });
        return deserializerMap;
    }
    /**
     * Gets the hasAlarmCapability property value. The hasAlarmCapability property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getHasAlarmCapability() {
        return this.hasAlarmCapability;
    }
    /**
     * Gets the hasAmperageAdjustment property value. The hasAmperageAdjustment property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getHasAmperageAdjustment() {
        return this.hasAmperageAdjustment;
    }
    /**
     * Gets the hasAmperageWarningConfig property value. The hasAmperageWarningConfig property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getHasAmperageWarningConfig() {
        return this.hasAmperageWarningConfig;
    }
    /**
     * Gets the hasSwitchCapability property value. The hasSwitchCapability property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getHasSwitchCapability() {
        return this.hasSwitchCapability;
    }
    /**
     * Gets the isSynchronizable property value. The isSynchronizable property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getIsSynchronizable() {
        return this.isSynchronizable;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeBooleanValue("hasAlarmCapability", this.getHasAlarmCapability());
        writer.writeBooleanValue("hasAmperageAdjustment", this.getHasAmperageAdjustment());
        writer.writeBooleanValue("hasAmperageWarningConfig", this.getHasAmperageWarningConfig());
        writer.writeBooleanValue("hasSwitchCapability", this.getHasSwitchCapability());
        writer.writeBooleanValue("isSynchronizable", this.getIsSynchronizable());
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
     * Sets the hasAlarmCapability property value. The hasAlarmCapability property
     * @param value Value to set for the hasAlarmCapability property.
     */
    public void setHasAlarmCapability(@jakarta.annotation.Nullable final Boolean value) {
        this.hasAlarmCapability = value;
    }
    /**
     * Sets the hasAmperageAdjustment property value. The hasAmperageAdjustment property
     * @param value Value to set for the hasAmperageAdjustment property.
     */
    public void setHasAmperageAdjustment(@jakarta.annotation.Nullable final Boolean value) {
        this.hasAmperageAdjustment = value;
    }
    /**
     * Sets the hasAmperageWarningConfig property value. The hasAmperageWarningConfig property
     * @param value Value to set for the hasAmperageWarningConfig property.
     */
    public void setHasAmperageWarningConfig(@jakarta.annotation.Nullable final Boolean value) {
        this.hasAmperageWarningConfig = value;
    }
    /**
     * Sets the hasSwitchCapability property value. The hasSwitchCapability property
     * @param value Value to set for the hasSwitchCapability property.
     */
    public void setHasSwitchCapability(@jakarta.annotation.Nullable final Boolean value) {
        this.hasSwitchCapability = value;
    }
    /**
     * Sets the isSynchronizable property value. The isSynchronizable property
     * @param value Value to set for the isSynchronizable property.
     */
    public void setIsSynchronizable(@jakarta.annotation.Nullable final Boolean value) {
        this.isSynchronizable = value;
    }
}
