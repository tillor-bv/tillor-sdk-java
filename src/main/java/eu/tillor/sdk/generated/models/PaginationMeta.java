package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class PaginationMeta implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The durationMs property
     */
    private Double durationMs;
    /**
     * The from property
     */
    private Double from;
    /**
     * The hasNextPage property
     */
    private Boolean hasNextPage;
    /**
     * The hasPreviousPage property
     */
    private Boolean hasPreviousPage;
    /**
     * The limit property
     */
    private Double limit;
    /**
     * The nextPage property
     */
    private Double nextPage;
    /**
     * The page property
     */
    private Double page;
    /**
     * The pageCount property
     */
    private Double pageCount;
    /**
     * The previousPage property
     */
    private Double previousPage;
    /**
     * The to property
     */
    private Double to;
    /**
     * The total property
     */
    private Double total;
    /**
     * Instantiates a new {@link PaginationMeta} and sets the default values.
     */
    public PaginationMeta() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link PaginationMeta}
     */
    @jakarta.annotation.Nonnull
    public static PaginationMeta createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new PaginationMeta();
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
     * Gets the durationMs property value. The durationMs property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getDurationMs() {
        return this.durationMs;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(11);
        deserializerMap.put("durationMs", (n) -> { this.setDurationMs(n.getDoubleValue()); });
        deserializerMap.put("from", (n) -> { this.setFrom(n.getDoubleValue()); });
        deserializerMap.put("hasNextPage", (n) -> { this.setHasNextPage(n.getBooleanValue()); });
        deserializerMap.put("hasPreviousPage", (n) -> { this.setHasPreviousPage(n.getBooleanValue()); });
        deserializerMap.put("limit", (n) -> { this.setLimit(n.getDoubleValue()); });
        deserializerMap.put("nextPage", (n) -> { this.setNextPage(n.getDoubleValue()); });
        deserializerMap.put("page", (n) -> { this.setPage(n.getDoubleValue()); });
        deserializerMap.put("pageCount", (n) -> { this.setPageCount(n.getDoubleValue()); });
        deserializerMap.put("previousPage", (n) -> { this.setPreviousPage(n.getDoubleValue()); });
        deserializerMap.put("to", (n) -> { this.setTo(n.getDoubleValue()); });
        deserializerMap.put("total", (n) -> { this.setTotal(n.getDoubleValue()); });
        return deserializerMap;
    }
    /**
     * Gets the from property value. The from property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getFrom() {
        return this.from;
    }
    /**
     * Gets the hasNextPage property value. The hasNextPage property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getHasNextPage() {
        return this.hasNextPage;
    }
    /**
     * Gets the hasPreviousPage property value. The hasPreviousPage property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getHasPreviousPage() {
        return this.hasPreviousPage;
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
     * Gets the nextPage property value. The nextPage property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getNextPage() {
        return this.nextPage;
    }
    /**
     * Gets the page property value. The page property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getPage() {
        return this.page;
    }
    /**
     * Gets the pageCount property value. The pageCount property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getPageCount() {
        return this.pageCount;
    }
    /**
     * Gets the previousPage property value. The previousPage property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getPreviousPage() {
        return this.previousPage;
    }
    /**
     * Gets the to property value. The to property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getTo() {
        return this.to;
    }
    /**
     * Gets the total property value. The total property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getTotal() {
        return this.total;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeDoubleValue("durationMs", this.getDurationMs());
        writer.writeDoubleValue("from", this.getFrom());
        writer.writeBooleanValue("hasNextPage", this.getHasNextPage());
        writer.writeBooleanValue("hasPreviousPage", this.getHasPreviousPage());
        writer.writeDoubleValue("limit", this.getLimit());
        writer.writeDoubleValue("nextPage", this.getNextPage());
        writer.writeDoubleValue("page", this.getPage());
        writer.writeDoubleValue("pageCount", this.getPageCount());
        writer.writeDoubleValue("previousPage", this.getPreviousPage());
        writer.writeDoubleValue("to", this.getTo());
        writer.writeDoubleValue("total", this.getTotal());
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
     * Sets the durationMs property value. The durationMs property
     * @param value Value to set for the durationMs property.
     */
    public void setDurationMs(@jakarta.annotation.Nullable final Double value) {
        this.durationMs = value;
    }
    /**
     * Sets the from property value. The from property
     * @param value Value to set for the from property.
     */
    public void setFrom(@jakarta.annotation.Nullable final Double value) {
        this.from = value;
    }
    /**
     * Sets the hasNextPage property value. The hasNextPage property
     * @param value Value to set for the hasNextPage property.
     */
    public void setHasNextPage(@jakarta.annotation.Nullable final Boolean value) {
        this.hasNextPage = value;
    }
    /**
     * Sets the hasPreviousPage property value. The hasPreviousPage property
     * @param value Value to set for the hasPreviousPage property.
     */
    public void setHasPreviousPage(@jakarta.annotation.Nullable final Boolean value) {
        this.hasPreviousPage = value;
    }
    /**
     * Sets the limit property value. The limit property
     * @param value Value to set for the limit property.
     */
    public void setLimit(@jakarta.annotation.Nullable final Double value) {
        this.limit = value;
    }
    /**
     * Sets the nextPage property value. The nextPage property
     * @param value Value to set for the nextPage property.
     */
    public void setNextPage(@jakarta.annotation.Nullable final Double value) {
        this.nextPage = value;
    }
    /**
     * Sets the page property value. The page property
     * @param value Value to set for the page property.
     */
    public void setPage(@jakarta.annotation.Nullable final Double value) {
        this.page = value;
    }
    /**
     * Sets the pageCount property value. The pageCount property
     * @param value Value to set for the pageCount property.
     */
    public void setPageCount(@jakarta.annotation.Nullable final Double value) {
        this.pageCount = value;
    }
    /**
     * Sets the previousPage property value. The previousPage property
     * @param value Value to set for the previousPage property.
     */
    public void setPreviousPage(@jakarta.annotation.Nullable final Double value) {
        this.previousPage = value;
    }
    /**
     * Sets the to property value. The to property
     * @param value Value to set for the to property.
     */
    public void setTo(@jakarta.annotation.Nullable final Double value) {
        this.to = value;
    }
    /**
     * Sets the total property value. The total property
     * @param value Value to set for the total property.
     */
    public void setTotal(@jakarta.annotation.Nullable final Double value) {
        this.total = value;
    }
}
