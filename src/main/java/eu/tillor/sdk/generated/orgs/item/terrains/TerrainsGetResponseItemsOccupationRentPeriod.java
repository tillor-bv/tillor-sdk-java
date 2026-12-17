package eu.tillor.sdk.generated.orgs.item.terrains;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class TerrainsGetResponseItemsOccupationRentPeriod implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * Day of the month each rental month starts on, used when roundToNextPeriod is false; a month without that day starts on the 1st of the next. On update, omit it to keep the stored day and send null to clear it
     */
    private Integer anchorDay;
    /**
     * The label property
     */
    private String label;
    /**
     * The monthCount property
     */
    private Integer monthCount;
    /**
     * The roundToNextPeriod property
     */
    private Boolean roundToNextPeriod;
    /**
     * The startMonth property
     */
    private Integer startMonth;
    /**
     * Instantiates a new {@link TerrainsGetResponseItemsOccupationRentPeriod} and sets the default values.
     */
    public TerrainsGetResponseItemsOccupationRentPeriod() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link TerrainsGetResponseItemsOccupationRentPeriod}
     */
    @jakarta.annotation.Nonnull
    public static TerrainsGetResponseItemsOccupationRentPeriod createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new TerrainsGetResponseItemsOccupationRentPeriod();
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
     * Gets the anchorDay property value. Day of the month each rental month starts on, used when roundToNextPeriod is false; a month without that day starts on the 1st of the next. On update, omit it to keep the stored day and send null to clear it
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getAnchorDay() {
        return this.anchorDay;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(5);
        deserializerMap.put("anchorDay", (n) -> { this.setAnchorDay(n.getIntegerValue()); });
        deserializerMap.put("label", (n) -> { this.setLabel(n.getStringValue()); });
        deserializerMap.put("monthCount", (n) -> { this.setMonthCount(n.getIntegerValue()); });
        deserializerMap.put("roundToNextPeriod", (n) -> { this.setRoundToNextPeriod(n.getBooleanValue()); });
        deserializerMap.put("startMonth", (n) -> { this.setStartMonth(n.getIntegerValue()); });
        return deserializerMap;
    }
    /**
     * Gets the label property value. The label property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getLabel() {
        return this.label;
    }
    /**
     * Gets the monthCount property value. The monthCount property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getMonthCount() {
        return this.monthCount;
    }
    /**
     * Gets the roundToNextPeriod property value. The roundToNextPeriod property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getRoundToNextPeriod() {
        return this.roundToNextPeriod;
    }
    /**
     * Gets the startMonth property value. The startMonth property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getStartMonth() {
        return this.startMonth;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeIntegerValue("anchorDay", this.getAnchorDay());
        writer.writeStringValue("label", this.getLabel());
        writer.writeIntegerValue("monthCount", this.getMonthCount());
        writer.writeBooleanValue("roundToNextPeriod", this.getRoundToNextPeriod());
        writer.writeIntegerValue("startMonth", this.getStartMonth());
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
     * Sets the anchorDay property value. Day of the month each rental month starts on, used when roundToNextPeriod is false; a month without that day starts on the 1st of the next. On update, omit it to keep the stored day and send null to clear it
     * @param value Value to set for the anchorDay property.
     */
    public void setAnchorDay(@jakarta.annotation.Nullable final Integer value) {
        this.anchorDay = value;
    }
    /**
     * Sets the label property value. The label property
     * @param value Value to set for the label property.
     */
    public void setLabel(@jakarta.annotation.Nullable final String value) {
        this.label = value;
    }
    /**
     * Sets the monthCount property value. The monthCount property
     * @param value Value to set for the monthCount property.
     */
    public void setMonthCount(@jakarta.annotation.Nullable final Integer value) {
        this.monthCount = value;
    }
    /**
     * Sets the roundToNextPeriod property value. The roundToNextPeriod property
     * @param value Value to set for the roundToNextPeriod property.
     */
    public void setRoundToNextPeriod(@jakarta.annotation.Nullable final Boolean value) {
        this.roundToNextPeriod = value;
    }
    /**
     * Sets the startMonth property value. The startMonth property
     * @param value Value to set for the startMonth property.
     */
    public void setStartMonth(@jakarta.annotation.Nullable final Integer value) {
        this.startMonth = value;
    }
}
