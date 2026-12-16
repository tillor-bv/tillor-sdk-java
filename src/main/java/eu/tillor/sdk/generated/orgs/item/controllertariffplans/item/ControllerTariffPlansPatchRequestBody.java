package eu.tillor.sdk.generated.orgs.item.controllertariffplans.item;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class ControllerTariffPlansPatchRequestBody implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The name property
     */
    private String name;
    /**
     * The pricePerSecond property
     */
    private Double pricePerSecond;
    /**
     * The startPrice property
     */
    private Double startPrice;
    /**
     * Instantiates a new {@link ControllerTariffPlansPatchRequestBody} and sets the default values.
     */
    public ControllerTariffPlansPatchRequestBody() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link ControllerTariffPlansPatchRequestBody}
     */
    @jakarta.annotation.Nonnull
    public static ControllerTariffPlansPatchRequestBody createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new ControllerTariffPlansPatchRequestBody();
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(3);
        deserializerMap.put("name", (n) -> { this.setName(n.getStringValue()); });
        deserializerMap.put("pricePerSecond", (n) -> { this.setPricePerSecond(n.getDoubleValue()); });
        deserializerMap.put("startPrice", (n) -> { this.setStartPrice(n.getDoubleValue()); });
        return deserializerMap;
    }
    /**
     * Gets the name property value. The name property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getName() {
        return this.name;
    }
    /**
     * Gets the pricePerSecond property value. The pricePerSecond property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getPricePerSecond() {
        return this.pricePerSecond;
    }
    /**
     * Gets the startPrice property value. The startPrice property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getStartPrice() {
        return this.startPrice;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("name", this.getName());
        writer.writeDoubleValue("pricePerSecond", this.getPricePerSecond());
        writer.writeDoubleValue("startPrice", this.getStartPrice());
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
     * Sets the name property value. The name property
     * @param value Value to set for the name property.
     */
    public void setName(@jakarta.annotation.Nullable final String value) {
        this.name = value;
    }
    /**
     * Sets the pricePerSecond property value. The pricePerSecond property
     * @param value Value to set for the pricePerSecond property.
     */
    public void setPricePerSecond(@jakarta.annotation.Nullable final Double value) {
        this.pricePerSecond = value;
    }
    /**
     * Sets the startPrice property value. The startPrice property
     * @param value Value to set for the startPrice property.
     */
    public void setStartPrice(@jakarta.annotation.Nullable final Double value) {
        this.startPrice = value;
    }
}
