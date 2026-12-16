package eu.tillor.sdk.generated.orgs.item.meters.consumptiontrends;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class ConsumptionTrendsGetResponse implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The meterCount property
     */
    private Double meterCount;
    /**
     * The types property
     */
    private java.util.List<ConsumptionTrendsGetResponseTypes> types;
    /**
     * Instantiates a new {@link ConsumptionTrendsGetResponse} and sets the default values.
     */
    public ConsumptionTrendsGetResponse() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link ConsumptionTrendsGetResponse}
     */
    @jakarta.annotation.Nonnull
    public static ConsumptionTrendsGetResponse createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new ConsumptionTrendsGetResponse();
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(2);
        deserializerMap.put("meterCount", (n) -> { this.setMeterCount(n.getDoubleValue()); });
        deserializerMap.put("types", (n) -> { this.setTypes(n.getCollectionOfObjectValues(ConsumptionTrendsGetResponseTypes::createFromDiscriminatorValue)); });
        return deserializerMap;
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
     * Gets the types property value. The types property
     * @return a {@link java.util.List<ConsumptionTrendsGetResponseTypes>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<ConsumptionTrendsGetResponseTypes> getTypes() {
        return this.types;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeDoubleValue("meterCount", this.getMeterCount());
        writer.writeCollectionOfObjectValues("types", this.getTypes());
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
     * Sets the meterCount property value. The meterCount property
     * @param value Value to set for the meterCount property.
     */
    public void setMeterCount(@jakarta.annotation.Nullable final Double value) {
        this.meterCount = value;
    }
    /**
     * Sets the types property value. The types property
     * @param value Value to set for the types property.
     */
    public void setTypes(@jakarta.annotation.Nullable final java.util.List<ConsumptionTrendsGetResponseTypes> value) {
        this.types = value;
    }
}
