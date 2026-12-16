package eu.tillor.sdk.generated.orgs.item.search;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class SearchGetResponsePaymentReport implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The hits property
     */
    private java.util.List<SearchGetResponsePaymentReportHits> hits;
    /**
     * The limit property
     */
    private Double limit;
    /**
     * The offset property
     */
    private Double offset;
    /**
     * The processingTimeMs property
     */
    private Double processingTimeMs;
    /**
     * The query property
     */
    private String query;
    /**
     * Instantiates a new {@link SearchGetResponsePaymentReport} and sets the default values.
     */
    public SearchGetResponsePaymentReport() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link SearchGetResponsePaymentReport}
     */
    @jakarta.annotation.Nonnull
    public static SearchGetResponsePaymentReport createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new SearchGetResponsePaymentReport();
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
        deserializerMap.put("hits", (n) -> { this.setHits(n.getCollectionOfObjectValues(SearchGetResponsePaymentReportHits::createFromDiscriminatorValue)); });
        deserializerMap.put("limit", (n) -> { this.setLimit(n.getDoubleValue()); });
        deserializerMap.put("offset", (n) -> { this.setOffset(n.getDoubleValue()); });
        deserializerMap.put("processingTimeMs", (n) -> { this.setProcessingTimeMs(n.getDoubleValue()); });
        deserializerMap.put("query", (n) -> { this.setQuery(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the hits property value. The hits property
     * @return a {@link java.util.List<SearchGetResponsePaymentReportHits>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<SearchGetResponsePaymentReportHits> getHits() {
        return this.hits;
    }
    /**
     * Gets the limit property value. The limit property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getLimit() {
        return this.limit;
    }
    /**
     * Gets the offset property value. The offset property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getOffset() {
        return this.offset;
    }
    /**
     * Gets the processingTimeMs property value. The processingTimeMs property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getProcessingTimeMs() {
        return this.processingTimeMs;
    }
    /**
     * Gets the query property value. The query property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getQuery() {
        return this.query;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeCollectionOfObjectValues("hits", this.getHits());
        writer.writeDoubleValue("limit", this.getLimit());
        writer.writeDoubleValue("offset", this.getOffset());
        writer.writeDoubleValue("processingTimeMs", this.getProcessingTimeMs());
        writer.writeStringValue("query", this.getQuery());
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
     * Sets the hits property value. The hits property
     * @param value Value to set for the hits property.
     */
    public void setHits(@jakarta.annotation.Nullable final java.util.List<SearchGetResponsePaymentReportHits> value) {
        this.hits = value;
    }
    /**
     * Sets the limit property value. The limit property
     * @param value Value to set for the limit property.
     */
    public void setLimit(@jakarta.annotation.Nullable final Double value) {
        this.limit = value;
    }
    /**
     * Sets the offset property value. The offset property
     * @param value Value to set for the offset property.
     */
    public void setOffset(@jakarta.annotation.Nullable final Double value) {
        this.offset = value;
    }
    /**
     * Sets the processingTimeMs property value. The processingTimeMs property
     * @param value Value to set for the processingTimeMs property.
     */
    public void setProcessingTimeMs(@jakarta.annotation.Nullable final Double value) {
        this.processingTimeMs = value;
    }
    /**
     * Sets the query property value. The query property
     * @param value Value to set for the query property.
     */
    public void setQuery(@jakarta.annotation.Nullable final String value) {
        this.query = value;
    }
}
