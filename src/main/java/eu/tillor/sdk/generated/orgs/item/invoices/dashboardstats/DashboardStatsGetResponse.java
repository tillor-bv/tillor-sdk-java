package eu.tillor.sdk.generated.orgs.item.invoices.dashboardstats;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class DashboardStatsGetResponse implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The openInvoices property
     */
    private Double openInvoices;
    /**
     * The overdueInvoices property
     */
    private Double overdueInvoices;
    /**
     * The totalInvoices property
     */
    private Double totalInvoices;
    /**
     * The totalOutstandingAmount property
     */
    private Double totalOutstandingAmount;
    /**
     * Instantiates a new {@link DashboardStatsGetResponse} and sets the default values.
     */
    public DashboardStatsGetResponse() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link DashboardStatsGetResponse}
     */
    @jakarta.annotation.Nonnull
    public static DashboardStatsGetResponse createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new DashboardStatsGetResponse();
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
        deserializerMap.put("openInvoices", (n) -> { this.setOpenInvoices(n.getDoubleValue()); });
        deserializerMap.put("overdueInvoices", (n) -> { this.setOverdueInvoices(n.getDoubleValue()); });
        deserializerMap.put("totalInvoices", (n) -> { this.setTotalInvoices(n.getDoubleValue()); });
        deserializerMap.put("totalOutstandingAmount", (n) -> { this.setTotalOutstandingAmount(n.getDoubleValue()); });
        return deserializerMap;
    }
    /**
     * Gets the openInvoices property value. The openInvoices property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getOpenInvoices() {
        return this.openInvoices;
    }
    /**
     * Gets the overdueInvoices property value. The overdueInvoices property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getOverdueInvoices() {
        return this.overdueInvoices;
    }
    /**
     * Gets the totalInvoices property value. The totalInvoices property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getTotalInvoices() {
        return this.totalInvoices;
    }
    /**
     * Gets the totalOutstandingAmount property value. The totalOutstandingAmount property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getTotalOutstandingAmount() {
        return this.totalOutstandingAmount;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeDoubleValue("openInvoices", this.getOpenInvoices());
        writer.writeDoubleValue("overdueInvoices", this.getOverdueInvoices());
        writer.writeDoubleValue("totalInvoices", this.getTotalInvoices());
        writer.writeDoubleValue("totalOutstandingAmount", this.getTotalOutstandingAmount());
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
     * Sets the openInvoices property value. The openInvoices property
     * @param value Value to set for the openInvoices property.
     */
    public void setOpenInvoices(@jakarta.annotation.Nullable final Double value) {
        this.openInvoices = value;
    }
    /**
     * Sets the overdueInvoices property value. The overdueInvoices property
     * @param value Value to set for the overdueInvoices property.
     */
    public void setOverdueInvoices(@jakarta.annotation.Nullable final Double value) {
        this.overdueInvoices = value;
    }
    /**
     * Sets the totalInvoices property value. The totalInvoices property
     * @param value Value to set for the totalInvoices property.
     */
    public void setTotalInvoices(@jakarta.annotation.Nullable final Double value) {
        this.totalInvoices = value;
    }
    /**
     * Sets the totalOutstandingAmount property value. The totalOutstandingAmount property
     * @param value Value to set for the totalOutstandingAmount property.
     */
    public void setTotalOutstandingAmount(@jakarta.annotation.Nullable final Double value) {
        this.totalOutstandingAmount = value;
    }
}
