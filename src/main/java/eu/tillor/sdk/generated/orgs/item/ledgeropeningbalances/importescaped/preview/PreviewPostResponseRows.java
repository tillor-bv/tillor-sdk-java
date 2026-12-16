package eu.tillor.sdk.generated.orgs.item.ledgeropeningbalances.importescaped.preview;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class PreviewPostResponseRows implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The customerId property
     */
    private String customerId;
    /**
     * The customerName property
     */
    private String customerName;
    /**
     * The index property
     */
    private Double index;
    /**
     * The previousAmount property
     */
    private Double previousAmount;
    /**
     * The status property
     */
    private PreviewPostResponseRowsStatus status;
    /**
     * Instantiates a new {@link PreviewPostResponseRows} and sets the default values.
     */
    public PreviewPostResponseRows() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link PreviewPostResponseRows}
     */
    @jakarta.annotation.Nonnull
    public static PreviewPostResponseRows createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new PreviewPostResponseRows();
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
     * Gets the customerId property value. The customerId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCustomerId() {
        return this.customerId;
    }
    /**
     * Gets the customerName property value. The customerName property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCustomerName() {
        return this.customerName;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(5);
        deserializerMap.put("customerId", (n) -> { this.setCustomerId(n.getStringValue()); });
        deserializerMap.put("customerName", (n) -> { this.setCustomerName(n.getStringValue()); });
        deserializerMap.put("index", (n) -> { this.setIndex(n.getDoubleValue()); });
        deserializerMap.put("previousAmount", (n) -> { this.setPreviousAmount(n.getDoubleValue()); });
        deserializerMap.put("status", (n) -> { this.setStatus(n.getEnumValue(PreviewPostResponseRowsStatus::forValue)); });
        return deserializerMap;
    }
    /**
     * Gets the index property value. The index property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getIndex() {
        return this.index;
    }
    /**
     * Gets the previousAmount property value. The previousAmount property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getPreviousAmount() {
        return this.previousAmount;
    }
    /**
     * Gets the status property value. The status property
     * @return a {@link PreviewPostResponseRowsStatus}
     */
    @jakarta.annotation.Nullable
    public PreviewPostResponseRowsStatus getStatus() {
        return this.status;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("customerId", this.getCustomerId());
        writer.writeStringValue("customerName", this.getCustomerName());
        writer.writeDoubleValue("index", this.getIndex());
        writer.writeDoubleValue("previousAmount", this.getPreviousAmount());
        writer.writeEnumValue("status", this.getStatus());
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
     * Sets the customerId property value. The customerId property
     * @param value Value to set for the customerId property.
     */
    public void setCustomerId(@jakarta.annotation.Nullable final String value) {
        this.customerId = value;
    }
    /**
     * Sets the customerName property value. The customerName property
     * @param value Value to set for the customerName property.
     */
    public void setCustomerName(@jakarta.annotation.Nullable final String value) {
        this.customerName = value;
    }
    /**
     * Sets the index property value. The index property
     * @param value Value to set for the index property.
     */
    public void setIndex(@jakarta.annotation.Nullable final Double value) {
        this.index = value;
    }
    /**
     * Sets the previousAmount property value. The previousAmount property
     * @param value Value to set for the previousAmount property.
     */
    public void setPreviousAmount(@jakarta.annotation.Nullable final Double value) {
        this.previousAmount = value;
    }
    /**
     * Sets the status property value. The status property
     * @param value Value to set for the status property.
     */
    public void setStatus(@jakarta.annotation.Nullable final PreviewPostResponseRowsStatus value) {
        this.status = value;
    }
}
