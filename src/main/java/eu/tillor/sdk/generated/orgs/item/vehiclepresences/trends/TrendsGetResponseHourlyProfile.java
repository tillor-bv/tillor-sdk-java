package eu.tillor.sdk.generated.orgs.item.vehiclepresences.trends;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class TrendsGetResponseHourlyProfile implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The arrivals property
     */
    private Double arrivals;
    /**
     * The averageOccupancy property
     */
    private Double averageOccupancy;
    /**
     * The hour property
     */
    private Double hour;
    /**
     * Instantiates a new {@link TrendsGetResponseHourlyProfile} and sets the default values.
     */
    public TrendsGetResponseHourlyProfile() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link TrendsGetResponseHourlyProfile}
     */
    @jakarta.annotation.Nonnull
    public static TrendsGetResponseHourlyProfile createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new TrendsGetResponseHourlyProfile();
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
     * Gets the arrivals property value. The arrivals property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getArrivals() {
        return this.arrivals;
    }
    /**
     * Gets the averageOccupancy property value. The averageOccupancy property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getAverageOccupancy() {
        return this.averageOccupancy;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(3);
        deserializerMap.put("arrivals", (n) -> { this.setArrivals(n.getDoubleValue()); });
        deserializerMap.put("averageOccupancy", (n) -> { this.setAverageOccupancy(n.getDoubleValue()); });
        deserializerMap.put("hour", (n) -> { this.setHour(n.getDoubleValue()); });
        return deserializerMap;
    }
    /**
     * Gets the hour property value. The hour property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getHour() {
        return this.hour;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeDoubleValue("arrivals", this.getArrivals());
        writer.writeDoubleValue("averageOccupancy", this.getAverageOccupancy());
        writer.writeDoubleValue("hour", this.getHour());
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
     * Sets the arrivals property value. The arrivals property
     * @param value Value to set for the arrivals property.
     */
    public void setArrivals(@jakarta.annotation.Nullable final Double value) {
        this.arrivals = value;
    }
    /**
     * Sets the averageOccupancy property value. The averageOccupancy property
     * @param value Value to set for the averageOccupancy property.
     */
    public void setAverageOccupancy(@jakarta.annotation.Nullable final Double value) {
        this.averageOccupancy = value;
    }
    /**
     * Sets the hour property value. The hour property
     * @param value Value to set for the hour property.
     */
    public void setHour(@jakarta.annotation.Nullable final Double value) {
        this.hour = value;
    }
}
