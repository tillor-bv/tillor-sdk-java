package eu.tillor.sdk.generated.orgs.item.meters.consumptiontrends;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class ConsumptionTrendsGetResponseTypesHourly implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The consumption property
     */
    private Double consumption;
    /**
     * The date property
     */
    private String date;
    /**
     * The hour property
     */
    private String hour;
    /**
     * The partial property
     */
    private Boolean partial;
    /**
     * Instantiates a new {@link ConsumptionTrendsGetResponseTypesHourly} and sets the default values.
     */
    public ConsumptionTrendsGetResponseTypesHourly() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link ConsumptionTrendsGetResponseTypesHourly}
     */
    @jakarta.annotation.Nonnull
    public static ConsumptionTrendsGetResponseTypesHourly createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new ConsumptionTrendsGetResponseTypesHourly();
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
     * Gets the consumption property value. The consumption property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getConsumption() {
        return this.consumption;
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(4);
        deserializerMap.put("consumption", (n) -> { this.setConsumption(n.getDoubleValue()); });
        deserializerMap.put("date", (n) -> { this.setDate(n.getStringValue()); });
        deserializerMap.put("hour", (n) -> { this.setHour(n.getStringValue()); });
        deserializerMap.put("partial", (n) -> { this.setPartial(n.getBooleanValue()); });
        return deserializerMap;
    }
    /**
     * Gets the hour property value. The hour property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getHour() {
        return this.hour;
    }
    /**
     * Gets the partial property value. The partial property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getPartial() {
        return this.partial;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeDoubleValue("consumption", this.getConsumption());
        writer.writeStringValue("date", this.getDate());
        writer.writeStringValue("hour", this.getHour());
        writer.writeBooleanValue("partial", this.getPartial());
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
     * Sets the consumption property value. The consumption property
     * @param value Value to set for the consumption property.
     */
    public void setConsumption(@jakarta.annotation.Nullable final Double value) {
        this.consumption = value;
    }
    /**
     * Sets the date property value. The date property
     * @param value Value to set for the date property.
     */
    public void setDate(@jakarta.annotation.Nullable final String value) {
        this.date = value;
    }
    /**
     * Sets the hour property value. The hour property
     * @param value Value to set for the hour property.
     */
    public void setHour(@jakarta.annotation.Nullable final String value) {
        this.hour = value;
    }
    /**
     * Sets the partial property value. The partial property
     * @param value Value to set for the partial property.
     */
    public void setPartial(@jakarta.annotation.Nullable final Boolean value) {
        this.partial = value;
    }
}
