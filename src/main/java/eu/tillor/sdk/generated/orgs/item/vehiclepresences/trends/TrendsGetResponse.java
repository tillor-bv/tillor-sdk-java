package eu.tillor.sdk.generated.orgs.item.vehiclepresences.trends;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class TrendsGetResponse implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The granularity property
     */
    private TrendsGetResponseGranularity granularity;
    /**
     * The hourlyProfile property
     */
    private java.util.List<TrendsGetResponseHourlyProfile> hourlyProfile;
    /**
     * The series property
     */
    private java.util.List<TrendsGetResponseSeries> series;
    /**
     * The stats property
     */
    private TrendsGetResponseStats stats;
    /**
     * Instantiates a new {@link TrendsGetResponse} and sets the default values.
     */
    public TrendsGetResponse() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link TrendsGetResponse}
     */
    @jakarta.annotation.Nonnull
    public static TrendsGetResponse createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new TrendsGetResponse();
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(4);
        deserializerMap.put("granularity", (n) -> { this.setGranularity(n.getEnumValue(TrendsGetResponseGranularity::forValue)); });
        deserializerMap.put("hourlyProfile", (n) -> { this.setHourlyProfile(n.getCollectionOfObjectValues(TrendsGetResponseHourlyProfile::createFromDiscriminatorValue)); });
        deserializerMap.put("series", (n) -> { this.setSeries(n.getCollectionOfObjectValues(TrendsGetResponseSeries::createFromDiscriminatorValue)); });
        deserializerMap.put("stats", (n) -> { this.setStats(n.getObjectValue(TrendsGetResponseStats::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the granularity property value. The granularity property
     * @return a {@link TrendsGetResponseGranularity}
     */
    @jakarta.annotation.Nullable
    public TrendsGetResponseGranularity getGranularity() {
        return this.granularity;
    }
    /**
     * Gets the hourlyProfile property value. The hourlyProfile property
     * @return a {@link java.util.List<TrendsGetResponseHourlyProfile>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<TrendsGetResponseHourlyProfile> getHourlyProfile() {
        return this.hourlyProfile;
    }
    /**
     * Gets the series property value. The series property
     * @return a {@link java.util.List<TrendsGetResponseSeries>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<TrendsGetResponseSeries> getSeries() {
        return this.series;
    }
    /**
     * Gets the stats property value. The stats property
     * @return a {@link TrendsGetResponseStats}
     */
    @jakarta.annotation.Nullable
    public TrendsGetResponseStats getStats() {
        return this.stats;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeEnumValue("granularity", this.getGranularity());
        writer.writeCollectionOfObjectValues("hourlyProfile", this.getHourlyProfile());
        writer.writeCollectionOfObjectValues("series", this.getSeries());
        writer.writeObjectValue("stats", this.getStats());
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
     * Sets the granularity property value. The granularity property
     * @param value Value to set for the granularity property.
     */
    public void setGranularity(@jakarta.annotation.Nullable final TrendsGetResponseGranularity value) {
        this.granularity = value;
    }
    /**
     * Sets the hourlyProfile property value. The hourlyProfile property
     * @param value Value to set for the hourlyProfile property.
     */
    public void setHourlyProfile(@jakarta.annotation.Nullable final java.util.List<TrendsGetResponseHourlyProfile> value) {
        this.hourlyProfile = value;
    }
    /**
     * Sets the series property value. The series property
     * @param value Value to set for the series property.
     */
    public void setSeries(@jakarta.annotation.Nullable final java.util.List<TrendsGetResponseSeries> value) {
        this.series = value;
    }
    /**
     * Sets the stats property value. The stats property
     * @param value Value to set for the stats property.
     */
    public void setStats(@jakarta.annotation.Nullable final TrendsGetResponseStats value) {
        this.stats = value;
    }
}
