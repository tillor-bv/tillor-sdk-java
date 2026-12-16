package eu.tillor.sdk.generated.orgs.item.controllerstarts;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class ControllerStartsGetResponseSummary implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The failed property
     */
    private Double failed;
    /**
     * The revenue property
     */
    private Double revenue;
    /**
     * The started property
     */
    private Double started;
    /**
     * Instantiates a new {@link ControllerStartsGetResponseSummary} and sets the default values.
     */
    public ControllerStartsGetResponseSummary() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link ControllerStartsGetResponseSummary}
     */
    @jakarta.annotation.Nonnull
    public static ControllerStartsGetResponseSummary createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new ControllerStartsGetResponseSummary();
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
     * Gets the failed property value. The failed property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getFailed() {
        return this.failed;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(3);
        deserializerMap.put("failed", (n) -> { this.setFailed(n.getDoubleValue()); });
        deserializerMap.put("revenue", (n) -> { this.setRevenue(n.getDoubleValue()); });
        deserializerMap.put("started", (n) -> { this.setStarted(n.getDoubleValue()); });
        return deserializerMap;
    }
    /**
     * Gets the revenue property value. The revenue property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getRevenue() {
        return this.revenue;
    }
    /**
     * Gets the started property value. The started property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getStarted() {
        return this.started;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeDoubleValue("failed", this.getFailed());
        writer.writeDoubleValue("revenue", this.getRevenue());
        writer.writeDoubleValue("started", this.getStarted());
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
     * Sets the failed property value. The failed property
     * @param value Value to set for the failed property.
     */
    public void setFailed(@jakarta.annotation.Nullable final Double value) {
        this.failed = value;
    }
    /**
     * Sets the revenue property value. The revenue property
     * @param value Value to set for the revenue property.
     */
    public void setRevenue(@jakarta.annotation.Nullable final Double value) {
        this.revenue = value;
    }
    /**
     * Sets the started property value. The started property
     * @param value Value to set for the started property.
     */
    public void setStarted(@jakarta.annotation.Nullable final Double value) {
        this.started = value;
    }
}
