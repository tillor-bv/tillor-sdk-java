package eu.tillor.sdk.generated.orgs.item.controllerstarts;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class ControllerStartsGetResponseItems implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The amount property
     */
    private Double amount;
    /**
     * The controller property
     */
    private ControllerStartsGetResponseItemsController controller;
    /**
     * The failureReason property
     */
    private ControllerStartsGetResponseItemsFailureReason failureReason;
    /**
     * The id property
     */
    private String id;
    /**
     * The moneyReturned property
     */
    private ControllerStartsGetResponseItemsMoneyReturned moneyReturned;
    /**
     * The nfcTag property
     */
    private ControllerStartsGetResponseItemsNfcTag nfcTag;
    /**
     * The occurredAt property
     */
    private OffsetDateTime occurredAt;
    /**
     * The paymentId property
     */
    private String paymentId;
    /**
     * The paymentMethod property
     */
    private ControllerStartsGetResponseItemsPaymentMethod paymentMethod;
    /**
     * The paymentPoint property
     */
    private ControllerStartsGetResponseItemsPaymentPoint paymentPoint;
    /**
     * The refusedReason property
     */
    private ControllerStartsGetResponseItemsRefusedReason refusedReason;
    /**
     * The source property
     */
    private ControllerStartsGetResponseItemsSource source;
    /**
     * The status property
     */
    private ControllerStartsGetResponseItemsStatus status;
    /**
     * Instantiates a new {@link ControllerStartsGetResponseItems} and sets the default values.
     */
    public ControllerStartsGetResponseItems() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link ControllerStartsGetResponseItems}
     */
    @jakarta.annotation.Nonnull
    public static ControllerStartsGetResponseItems createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new ControllerStartsGetResponseItems();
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
     * Gets the amount property value. The amount property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getAmount() {
        return this.amount;
    }
    /**
     * Gets the controller property value. The controller property
     * @return a {@link ControllerStartsGetResponseItemsController}
     */
    @jakarta.annotation.Nullable
    public ControllerStartsGetResponseItemsController getController() {
        return this.controller;
    }
    /**
     * Gets the failureReason property value. The failureReason property
     * @return a {@link ControllerStartsGetResponseItemsFailureReason}
     */
    @jakarta.annotation.Nullable
    public ControllerStartsGetResponseItemsFailureReason getFailureReason() {
        return this.failureReason;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(13);
        deserializerMap.put("amount", (n) -> { this.setAmount(n.getDoubleValue()); });
        deserializerMap.put("controller", (n) -> { this.setController(n.getObjectValue(ControllerStartsGetResponseItemsController::createFromDiscriminatorValue)); });
        deserializerMap.put("failureReason", (n) -> { this.setFailureReason(n.getEnumValue(ControllerStartsGetResponseItemsFailureReason::forValue)); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("moneyReturned", (n) -> { this.setMoneyReturned(n.getEnumValue(ControllerStartsGetResponseItemsMoneyReturned::forValue)); });
        deserializerMap.put("nfcTag", (n) -> { this.setNfcTag(n.getObjectValue(ControllerStartsGetResponseItemsNfcTag::createFromDiscriminatorValue)); });
        deserializerMap.put("occurredAt", (n) -> { this.setOccurredAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("paymentId", (n) -> { this.setPaymentId(n.getStringValue()); });
        deserializerMap.put("paymentMethod", (n) -> { this.setPaymentMethod(n.getEnumValue(ControllerStartsGetResponseItemsPaymentMethod::forValue)); });
        deserializerMap.put("paymentPoint", (n) -> { this.setPaymentPoint(n.getObjectValue(ControllerStartsGetResponseItemsPaymentPoint::createFromDiscriminatorValue)); });
        deserializerMap.put("refusedReason", (n) -> { this.setRefusedReason(n.getEnumValue(ControllerStartsGetResponseItemsRefusedReason::forValue)); });
        deserializerMap.put("source", (n) -> { this.setSource(n.getEnumValue(ControllerStartsGetResponseItemsSource::forValue)); });
        deserializerMap.put("status", (n) -> { this.setStatus(n.getEnumValue(ControllerStartsGetResponseItemsStatus::forValue)); });
        return deserializerMap;
    }
    /**
     * Gets the id property value. The id property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getId() {
        return this.id;
    }
    /**
     * Gets the moneyReturned property value. The moneyReturned property
     * @return a {@link ControllerStartsGetResponseItemsMoneyReturned}
     */
    @jakarta.annotation.Nullable
    public ControllerStartsGetResponseItemsMoneyReturned getMoneyReturned() {
        return this.moneyReturned;
    }
    /**
     * Gets the nfcTag property value. The nfcTag property
     * @return a {@link ControllerStartsGetResponseItemsNfcTag}
     */
    @jakarta.annotation.Nullable
    public ControllerStartsGetResponseItemsNfcTag getNfcTag() {
        return this.nfcTag;
    }
    /**
     * Gets the occurredAt property value. The occurredAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getOccurredAt() {
        return this.occurredAt;
    }
    /**
     * Gets the paymentId property value. The paymentId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getPaymentId() {
        return this.paymentId;
    }
    /**
     * Gets the paymentMethod property value. The paymentMethod property
     * @return a {@link ControllerStartsGetResponseItemsPaymentMethod}
     */
    @jakarta.annotation.Nullable
    public ControllerStartsGetResponseItemsPaymentMethod getPaymentMethod() {
        return this.paymentMethod;
    }
    /**
     * Gets the paymentPoint property value. The paymentPoint property
     * @return a {@link ControllerStartsGetResponseItemsPaymentPoint}
     */
    @jakarta.annotation.Nullable
    public ControllerStartsGetResponseItemsPaymentPoint getPaymentPoint() {
        return this.paymentPoint;
    }
    /**
     * Gets the refusedReason property value. The refusedReason property
     * @return a {@link ControllerStartsGetResponseItemsRefusedReason}
     */
    @jakarta.annotation.Nullable
    public ControllerStartsGetResponseItemsRefusedReason getRefusedReason() {
        return this.refusedReason;
    }
    /**
     * Gets the source property value. The source property
     * @return a {@link ControllerStartsGetResponseItemsSource}
     */
    @jakarta.annotation.Nullable
    public ControllerStartsGetResponseItemsSource getSource() {
        return this.source;
    }
    /**
     * Gets the status property value. The status property
     * @return a {@link ControllerStartsGetResponseItemsStatus}
     */
    @jakarta.annotation.Nullable
    public ControllerStartsGetResponseItemsStatus getStatus() {
        return this.status;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeDoubleValue("amount", this.getAmount());
        writer.writeObjectValue("controller", this.getController());
        writer.writeEnumValue("failureReason", this.getFailureReason());
        writer.writeStringValue("id", this.getId());
        writer.writeEnumValue("moneyReturned", this.getMoneyReturned());
        writer.writeObjectValue("nfcTag", this.getNfcTag());
        writer.writeOffsetDateTimeValue("occurredAt", this.getOccurredAt());
        writer.writeStringValue("paymentId", this.getPaymentId());
        writer.writeEnumValue("paymentMethod", this.getPaymentMethod());
        writer.writeObjectValue("paymentPoint", this.getPaymentPoint());
        writer.writeEnumValue("refusedReason", this.getRefusedReason());
        writer.writeEnumValue("source", this.getSource());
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
     * Sets the amount property value. The amount property
     * @param value Value to set for the amount property.
     */
    public void setAmount(@jakarta.annotation.Nullable final Double value) {
        this.amount = value;
    }
    /**
     * Sets the controller property value. The controller property
     * @param value Value to set for the controller property.
     */
    public void setController(@jakarta.annotation.Nullable final ControllerStartsGetResponseItemsController value) {
        this.controller = value;
    }
    /**
     * Sets the failureReason property value. The failureReason property
     * @param value Value to set for the failureReason property.
     */
    public void setFailureReason(@jakarta.annotation.Nullable final ControllerStartsGetResponseItemsFailureReason value) {
        this.failureReason = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the moneyReturned property value. The moneyReturned property
     * @param value Value to set for the moneyReturned property.
     */
    public void setMoneyReturned(@jakarta.annotation.Nullable final ControllerStartsGetResponseItemsMoneyReturned value) {
        this.moneyReturned = value;
    }
    /**
     * Sets the nfcTag property value. The nfcTag property
     * @param value Value to set for the nfcTag property.
     */
    public void setNfcTag(@jakarta.annotation.Nullable final ControllerStartsGetResponseItemsNfcTag value) {
        this.nfcTag = value;
    }
    /**
     * Sets the occurredAt property value. The occurredAt property
     * @param value Value to set for the occurredAt property.
     */
    public void setOccurredAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.occurredAt = value;
    }
    /**
     * Sets the paymentId property value. The paymentId property
     * @param value Value to set for the paymentId property.
     */
    public void setPaymentId(@jakarta.annotation.Nullable final String value) {
        this.paymentId = value;
    }
    /**
     * Sets the paymentMethod property value. The paymentMethod property
     * @param value Value to set for the paymentMethod property.
     */
    public void setPaymentMethod(@jakarta.annotation.Nullable final ControllerStartsGetResponseItemsPaymentMethod value) {
        this.paymentMethod = value;
    }
    /**
     * Sets the paymentPoint property value. The paymentPoint property
     * @param value Value to set for the paymentPoint property.
     */
    public void setPaymentPoint(@jakarta.annotation.Nullable final ControllerStartsGetResponseItemsPaymentPoint value) {
        this.paymentPoint = value;
    }
    /**
     * Sets the refusedReason property value. The refusedReason property
     * @param value Value to set for the refusedReason property.
     */
    public void setRefusedReason(@jakarta.annotation.Nullable final ControllerStartsGetResponseItemsRefusedReason value) {
        this.refusedReason = value;
    }
    /**
     * Sets the source property value. The source property
     * @param value Value to set for the source property.
     */
    public void setSource(@jakarta.annotation.Nullable final ControllerStartsGetResponseItemsSource value) {
        this.source = value;
    }
    /**
     * Sets the status property value. The status property
     * @param value Value to set for the status property.
     */
    public void setStatus(@jakarta.annotation.Nullable final ControllerStartsGetResponseItemsStatus value) {
        this.status = value;
    }
}
