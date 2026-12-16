package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class ConflictErrorDataViolations implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The balance property
     */
    private Double balance;
    /**
     * The delta property
     */
    private Double delta;
    /**
     * The ledger property
     */
    private Double ledger;
    /**
     * The ledgers property
     */
    private java.util.List<Double> ledgers;
    /**
     * The productNames property
     */
    private java.util.List<String> productNames;
    /**
     * The projected property
     */
    private Double projected;
    /**
     * Instantiates a new {@link ConflictErrorDataViolations} and sets the default values.
     */
    public ConflictErrorDataViolations() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link ConflictErrorDataViolations}
     */
    @jakarta.annotation.Nonnull
    public static ConflictErrorDataViolations createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new ConflictErrorDataViolations();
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
     * Gets the balance property value. The balance property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getBalance() {
        return this.balance;
    }
    /**
     * Gets the delta property value. The delta property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getDelta() {
        return this.delta;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(6);
        deserializerMap.put("balance", (n) -> { this.setBalance(n.getDoubleValue()); });
        deserializerMap.put("delta", (n) -> { this.setDelta(n.getDoubleValue()); });
        deserializerMap.put("ledger", (n) -> { this.setLedger(n.getDoubleValue()); });
        deserializerMap.put("ledgers", (n) -> { this.setLedgers(n.getCollectionOfPrimitiveValues(Double.class)); });
        deserializerMap.put("productNames", (n) -> { this.setProductNames(n.getCollectionOfPrimitiveValues(String.class)); });
        deserializerMap.put("projected", (n) -> { this.setProjected(n.getDoubleValue()); });
        return deserializerMap;
    }
    /**
     * Gets the ledger property value. The ledger property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getLedger() {
        return this.ledger;
    }
    /**
     * Gets the ledgers property value. The ledgers property
     * @return a {@link java.util.List<Double>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<Double> getLedgers() {
        return this.ledgers;
    }
    /**
     * Gets the productNames property value. The productNames property
     * @return a {@link java.util.List<String>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<String> getProductNames() {
        return this.productNames;
    }
    /**
     * Gets the projected property value. The projected property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getProjected() {
        return this.projected;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeDoubleValue("balance", this.getBalance());
        writer.writeDoubleValue("delta", this.getDelta());
        writer.writeDoubleValue("ledger", this.getLedger());
        writer.writeCollectionOfPrimitiveValues("ledgers", this.getLedgers());
        writer.writeCollectionOfPrimitiveValues("productNames", this.getProductNames());
        writer.writeDoubleValue("projected", this.getProjected());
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
     * Sets the balance property value. The balance property
     * @param value Value to set for the balance property.
     */
    public void setBalance(@jakarta.annotation.Nullable final Double value) {
        this.balance = value;
    }
    /**
     * Sets the delta property value. The delta property
     * @param value Value to set for the delta property.
     */
    public void setDelta(@jakarta.annotation.Nullable final Double value) {
        this.delta = value;
    }
    /**
     * Sets the ledger property value. The ledger property
     * @param value Value to set for the ledger property.
     */
    public void setLedger(@jakarta.annotation.Nullable final Double value) {
        this.ledger = value;
    }
    /**
     * Sets the ledgers property value. The ledgers property
     * @param value Value to set for the ledgers property.
     */
    public void setLedgers(@jakarta.annotation.Nullable final java.util.List<Double> value) {
        this.ledgers = value;
    }
    /**
     * Sets the productNames property value. The productNames property
     * @param value Value to set for the productNames property.
     */
    public void setProductNames(@jakarta.annotation.Nullable final java.util.List<String> value) {
        this.productNames = value;
    }
    /**
     * Sets the projected property value. The projected property
     * @param value Value to set for the projected property.
     */
    public void setProjected(@jakarta.annotation.Nullable final Double value) {
        this.projected = value;
    }
}
