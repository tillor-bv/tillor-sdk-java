package eu.tillor.sdk.generated.orgs.item.customers.item;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import eu.tillor.sdk.generated.models.ClosedConsumptionBatch;
import eu.tillor.sdk.generated.models.MeterBatchSummary;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * Only in the response when the request has `include=consumption`.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class CustomerGetResponseConsumption implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The closedBatches property
     */
    private java.util.List<ClosedConsumptionBatch> closedBatches;
    /**
     * The meters property
     */
    private java.util.List<MeterBatchSummary> meters;
    /**
     * The totalOutstandingAmount property
     */
    private Double totalOutstandingAmount;
    /**
     * Instantiates a new {@link CustomerGetResponseConsumption} and sets the default values.
     */
    public CustomerGetResponseConsumption() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CustomerGetResponseConsumption}
     */
    @jakarta.annotation.Nonnull
    public static CustomerGetResponseConsumption createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CustomerGetResponseConsumption();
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
     * Gets the closedBatches property value. The closedBatches property
     * @return a {@link java.util.List<ClosedConsumptionBatch>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<ClosedConsumptionBatch> getClosedBatches() {
        return this.closedBatches;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(3);
        deserializerMap.put("closedBatches", (n) -> { this.setClosedBatches(n.getCollectionOfObjectValues(ClosedConsumptionBatch::createFromDiscriminatorValue)); });
        deserializerMap.put("meters", (n) -> { this.setMeters(n.getCollectionOfObjectValues(MeterBatchSummary::createFromDiscriminatorValue)); });
        deserializerMap.put("totalOutstandingAmount", (n) -> { this.setTotalOutstandingAmount(n.getDoubleValue()); });
        return deserializerMap;
    }
    /**
     * Gets the meters property value. The meters property
     * @return a {@link java.util.List<MeterBatchSummary>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<MeterBatchSummary> getMeters() {
        return this.meters;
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
        writer.writeCollectionOfObjectValues("closedBatches", this.getClosedBatches());
        writer.writeCollectionOfObjectValues("meters", this.getMeters());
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
     * Sets the closedBatches property value. The closedBatches property
     * @param value Value to set for the closedBatches property.
     */
    public void setClosedBatches(@jakarta.annotation.Nullable final java.util.List<ClosedConsumptionBatch> value) {
        this.closedBatches = value;
    }
    /**
     * Sets the meters property value. The meters property
     * @param value Value to set for the meters property.
     */
    public void setMeters(@jakarta.annotation.Nullable final java.util.List<MeterBatchSummary> value) {
        this.meters = value;
    }
    /**
     * Sets the totalOutstandingAmount property value. The totalOutstandingAmount property
     * @param value Value to set for the totalOutstandingAmount property.
     */
    public void setTotalOutstandingAmount(@jakarta.annotation.Nullable final Double value) {
        this.totalOutstandingAmount = value;
    }
}
