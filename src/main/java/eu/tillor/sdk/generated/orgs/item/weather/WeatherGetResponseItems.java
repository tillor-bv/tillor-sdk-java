package eu.tillor.sdk.generated.orgs.item.weather;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class WeatherGetResponseItems implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The date property
     */
    private String date;
    /**
     * The metadata property
     */
    private WeatherGetResponseItemsMetadata metadata;
    /**
     * The precipitationSum property
     */
    private Double precipitationSum;
    /**
     * The temperatureMax property
     */
    private Double temperatureMax;
    /**
     * The temperatureMean property
     */
    private Double temperatureMean;
    /**
     * The temperatureMin property
     */
    private Double temperatureMin;
    /**
     * The weatherCode property
     */
    private Integer weatherCode;
    /**
     * Instantiates a new {@link WeatherGetResponseItems} and sets the default values.
     */
    public WeatherGetResponseItems() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link WeatherGetResponseItems}
     */
    @jakarta.annotation.Nonnull
    public static WeatherGetResponseItems createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new WeatherGetResponseItems();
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
     * Gets the date property value. The date property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getDate() {
        return this.date;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(7);
        deserializerMap.put("date", (n) -> { this.setDate(n.getStringValue()); });
        deserializerMap.put("metadata", (n) -> { this.setMetadata(n.getObjectValue(WeatherGetResponseItemsMetadata::createFromDiscriminatorValue)); });
        deserializerMap.put("precipitationSum", (n) -> { this.setPrecipitationSum(n.getDoubleValue()); });
        deserializerMap.put("temperatureMax", (n) -> { this.setTemperatureMax(n.getDoubleValue()); });
        deserializerMap.put("temperatureMean", (n) -> { this.setTemperatureMean(n.getDoubleValue()); });
        deserializerMap.put("temperatureMin", (n) -> { this.setTemperatureMin(n.getDoubleValue()); });
        deserializerMap.put("weatherCode", (n) -> { this.setWeatherCode(n.getIntegerValue()); });
        return deserializerMap;
    }
    /**
     * Gets the metadata property value. The metadata property
     * @return a {@link WeatherGetResponseItemsMetadata}
     */
    @jakarta.annotation.Nullable
    public WeatherGetResponseItemsMetadata getMetadata() {
        return this.metadata;
    }
    /**
     * Gets the precipitationSum property value. The precipitationSum property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getPrecipitationSum() {
        return this.precipitationSum;
    }
    /**
     * Gets the temperatureMax property value. The temperatureMax property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getTemperatureMax() {
        return this.temperatureMax;
    }
    /**
     * Gets the temperatureMean property value. The temperatureMean property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getTemperatureMean() {
        return this.temperatureMean;
    }
    /**
     * Gets the temperatureMin property value. The temperatureMin property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getTemperatureMin() {
        return this.temperatureMin;
    }
    /**
     * Gets the weatherCode property value. The weatherCode property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getWeatherCode() {
        return this.weatherCode;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("date", this.getDate());
        writer.writeObjectValue("metadata", this.getMetadata());
        writer.writeDoubleValue("precipitationSum", this.getPrecipitationSum());
        writer.writeDoubleValue("temperatureMax", this.getTemperatureMax());
        writer.writeDoubleValue("temperatureMean", this.getTemperatureMean());
        writer.writeDoubleValue("temperatureMin", this.getTemperatureMin());
        writer.writeIntegerValue("weatherCode", this.getWeatherCode());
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
     * Sets the date property value. The date property
     * @param value Value to set for the date property.
     */
    public void setDate(@jakarta.annotation.Nullable final String value) {
        this.date = value;
    }
    /**
     * Sets the metadata property value. The metadata property
     * @param value Value to set for the metadata property.
     */
    public void setMetadata(@jakarta.annotation.Nullable final WeatherGetResponseItemsMetadata value) {
        this.metadata = value;
    }
    /**
     * Sets the precipitationSum property value. The precipitationSum property
     * @param value Value to set for the precipitationSum property.
     */
    public void setPrecipitationSum(@jakarta.annotation.Nullable final Double value) {
        this.precipitationSum = value;
    }
    /**
     * Sets the temperatureMax property value. The temperatureMax property
     * @param value Value to set for the temperatureMax property.
     */
    public void setTemperatureMax(@jakarta.annotation.Nullable final Double value) {
        this.temperatureMax = value;
    }
    /**
     * Sets the temperatureMean property value. The temperatureMean property
     * @param value Value to set for the temperatureMean property.
     */
    public void setTemperatureMean(@jakarta.annotation.Nullable final Double value) {
        this.temperatureMean = value;
    }
    /**
     * Sets the temperatureMin property value. The temperatureMin property
     * @param value Value to set for the temperatureMin property.
     */
    public void setTemperatureMin(@jakarta.annotation.Nullable final Double value) {
        this.temperatureMin = value;
    }
    /**
     * Sets the weatherCode property value. The weatherCode property
     * @param value Value to set for the weatherCode property.
     */
    public void setWeatherCode(@jakarta.annotation.Nullable final Integer value) {
        this.weatherCode = value;
    }
}
