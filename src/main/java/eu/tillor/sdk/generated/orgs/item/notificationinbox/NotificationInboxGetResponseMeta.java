package eu.tillor.sdk.generated.orgs.item.notificationinbox;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class NotificationInboxGetResponseMeta implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The durationMs property
     */
    private Double durationMs;
    /**
     * The limit property
     */
    private Double limit;
    /**
     * The page property
     */
    private Double page;
    /**
     * The pageCount property
     */
    private Double pageCount;
    /**
     * The total property
     */
    private Double total;
    /**
     * Instantiates a new {@link NotificationInboxGetResponseMeta} and sets the default values.
     */
    public NotificationInboxGetResponseMeta() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link NotificationInboxGetResponseMeta}
     */
    @jakarta.annotation.Nonnull
    public static NotificationInboxGetResponseMeta createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new NotificationInboxGetResponseMeta();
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(5);
        deserializerMap.put("durationMs", (n) -> { this.setDurationMs(n.getDoubleValue()); });
        deserializerMap.put("limit", (n) -> { this.setLimit(n.getDoubleValue()); });
        deserializerMap.put("page", (n) -> { this.setPage(n.getDoubleValue()); });
        deserializerMap.put("pageCount", (n) -> { this.setPageCount(n.getDoubleValue()); });
        deserializerMap.put("total", (n) -> { this.setTotal(n.getDoubleValue()); });
        return deserializerMap;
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
        writer.writeDoubleValue("limit", this.getLimit());
        writer.writeDoubleValue("page", this.getPage());
        writer.writeDoubleValue("pageCount", this.getPageCount());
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
     * Sets the limit property value. The limit property
     * @param value Value to set for the limit property.
     */
    public void setLimit(@jakarta.annotation.Nullable final Double value) {
        this.limit = value;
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
     * Sets the total property value. The total property
     * @param value Value to set for the total property.
     */
    public void setTotal(@jakarta.annotation.Nullable final Double value) {
        this.total = value;
    }
}
