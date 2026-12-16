package eu.tillor.sdk.generated.orgs.item.meters.consumptiontrends;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class ConsumptionTrendsGetResponseTypes implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The baselineWeekly property
     */
    private Double baselineWeekly;
    /**
     * The daily property
     */
    private java.util.List<ConsumptionTrendsGetResponseTypesDaily> daily;
    /**
     * The hourly property
     */
    private java.util.List<ConsumptionTrendsGetResponseTypesHourly> hourly;
    /**
     * The lastWeek property
     */
    private Double lastWeek;
    /**
     * The meterCount property
     */
    private Double meterCount;
    /**
     * The meterType property
     */
    private ConsumptionTrendsGetResponseTypesMeterType meterType;
    /**
     * The spike property
     */
    private ConsumptionTrendsGetResponseTypesSpike spike;
    /**
     * The thisWeek property
     */
    private Double thisWeek;
    /**
     * The weekOverWeekDelta property
     */
    private Double weekOverWeekDelta;
    /**
     * Instantiates a new {@link ConsumptionTrendsGetResponseTypes} and sets the default values.
     */
    public ConsumptionTrendsGetResponseTypes() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link ConsumptionTrendsGetResponseTypes}
     */
    @jakarta.annotation.Nonnull
    public static ConsumptionTrendsGetResponseTypes createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new ConsumptionTrendsGetResponseTypes();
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
     * Gets the baselineWeekly property value. The baselineWeekly property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getBaselineWeekly() {
        return this.baselineWeekly;
    }
    /**
     * Gets the daily property value. The daily property
     * @return a {@link java.util.List<ConsumptionTrendsGetResponseTypesDaily>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<ConsumptionTrendsGetResponseTypesDaily> getDaily() {
        return this.daily;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(9);
        deserializerMap.put("baselineWeekly", (n) -> { this.setBaselineWeekly(n.getDoubleValue()); });
        deserializerMap.put("daily", (n) -> { this.setDaily(n.getCollectionOfObjectValues(ConsumptionTrendsGetResponseTypesDaily::createFromDiscriminatorValue)); });
        deserializerMap.put("hourly", (n) -> { this.setHourly(n.getCollectionOfObjectValues(ConsumptionTrendsGetResponseTypesHourly::createFromDiscriminatorValue)); });
        deserializerMap.put("lastWeek", (n) -> { this.setLastWeek(n.getDoubleValue()); });
        deserializerMap.put("meterCount", (n) -> { this.setMeterCount(n.getDoubleValue()); });
        deserializerMap.put("meterType", (n) -> { this.setMeterType(n.getEnumValue(ConsumptionTrendsGetResponseTypesMeterType::forValue)); });
        deserializerMap.put("spike", (n) -> { this.setSpike(n.getObjectValue(ConsumptionTrendsGetResponseTypesSpike::createFromDiscriminatorValue)); });
        deserializerMap.put("thisWeek", (n) -> { this.setThisWeek(n.getDoubleValue()); });
        deserializerMap.put("weekOverWeekDelta", (n) -> { this.setWeekOverWeekDelta(n.getDoubleValue()); });
        return deserializerMap;
    }
    /**
     * Gets the hourly property value. The hourly property
     * @return a {@link java.util.List<ConsumptionTrendsGetResponseTypesHourly>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<ConsumptionTrendsGetResponseTypesHourly> getHourly() {
        return this.hourly;
    }
    /**
     * Gets the lastWeek property value. The lastWeek property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getLastWeek() {
        return this.lastWeek;
    }
    /**
     * Gets the meterCount property value. The meterCount property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getMeterCount() {
        return this.meterCount;
    }
    /**
     * Gets the meterType property value. The meterType property
     * @return a {@link ConsumptionTrendsGetResponseTypesMeterType}
     */
    @jakarta.annotation.Nullable
    public ConsumptionTrendsGetResponseTypesMeterType getMeterType() {
        return this.meterType;
    }
    /**
     * Gets the spike property value. The spike property
     * @return a {@link ConsumptionTrendsGetResponseTypesSpike}
     */
    @jakarta.annotation.Nullable
    public ConsumptionTrendsGetResponseTypesSpike getSpike() {
        return this.spike;
    }
    /**
     * Gets the thisWeek property value. The thisWeek property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getThisWeek() {
        return this.thisWeek;
    }
    /**
     * Gets the weekOverWeekDelta property value. The weekOverWeekDelta property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getWeekOverWeekDelta() {
        return this.weekOverWeekDelta;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeDoubleValue("baselineWeekly", this.getBaselineWeekly());
        writer.writeCollectionOfObjectValues("daily", this.getDaily());
        writer.writeCollectionOfObjectValues("hourly", this.getHourly());
        writer.writeDoubleValue("lastWeek", this.getLastWeek());
        writer.writeDoubleValue("meterCount", this.getMeterCount());
        writer.writeEnumValue("meterType", this.getMeterType());
        writer.writeObjectValue("spike", this.getSpike());
        writer.writeDoubleValue("thisWeek", this.getThisWeek());
        writer.writeDoubleValue("weekOverWeekDelta", this.getWeekOverWeekDelta());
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
     * Sets the baselineWeekly property value. The baselineWeekly property
     * @param value Value to set for the baselineWeekly property.
     */
    public void setBaselineWeekly(@jakarta.annotation.Nullable final Double value) {
        this.baselineWeekly = value;
    }
    /**
     * Sets the daily property value. The daily property
     * @param value Value to set for the daily property.
     */
    public void setDaily(@jakarta.annotation.Nullable final java.util.List<ConsumptionTrendsGetResponseTypesDaily> value) {
        this.daily = value;
    }
    /**
     * Sets the hourly property value. The hourly property
     * @param value Value to set for the hourly property.
     */
    public void setHourly(@jakarta.annotation.Nullable final java.util.List<ConsumptionTrendsGetResponseTypesHourly> value) {
        this.hourly = value;
    }
    /**
     * Sets the lastWeek property value. The lastWeek property
     * @param value Value to set for the lastWeek property.
     */
    public void setLastWeek(@jakarta.annotation.Nullable final Double value) {
        this.lastWeek = value;
    }
    /**
     * Sets the meterCount property value. The meterCount property
     * @param value Value to set for the meterCount property.
     */
    public void setMeterCount(@jakarta.annotation.Nullable final Double value) {
        this.meterCount = value;
    }
    /**
     * Sets the meterType property value. The meterType property
     * @param value Value to set for the meterType property.
     */
    public void setMeterType(@jakarta.annotation.Nullable final ConsumptionTrendsGetResponseTypesMeterType value) {
        this.meterType = value;
    }
    /**
     * Sets the spike property value. The spike property
     * @param value Value to set for the spike property.
     */
    public void setSpike(@jakarta.annotation.Nullable final ConsumptionTrendsGetResponseTypesSpike value) {
        this.spike = value;
    }
    /**
     * Sets the thisWeek property value. The thisWeek property
     * @param value Value to set for the thisWeek property.
     */
    public void setThisWeek(@jakarta.annotation.Nullable final Double value) {
        this.thisWeek = value;
    }
    /**
     * Sets the weekOverWeekDelta property value. The weekOverWeekDelta property
     * @param value Value to set for the weekOverWeekDelta property.
     */
    public void setWeekOverWeekDelta(@jakarta.annotation.Nullable final Double value) {
        this.weekOverWeekDelta = value;
    }
}
