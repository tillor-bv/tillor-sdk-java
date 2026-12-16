package eu.tillor.sdk.generated.orgs.item.customers.outstandingconsumption;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import eu.tillor.sdk.generated.models.CustomerConsumptionSummary;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class OutstandingConsumptionGetResponseItems implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The autoBillDayOfMonth property
     */
    private Double autoBillDayOfMonth;
    /**
     * The autoBillEnabled property
     */
    private Boolean autoBillEnabled;
    /**
     * The customer property
     */
    private OutstandingConsumptionGetResponseItemsCustomer customer;
    /**
     * The lastUtilityInvoiceDate property
     */
    private OffsetDateTime lastUtilityInvoiceDate;
    /**
     * The summary property
     */
    private CustomerConsumptionSummary summary;
    /**
     * The utilityBillMandateId property
     */
    private String utilityBillMandateId;
    /**
     * Instantiates a new {@link OutstandingConsumptionGetResponseItems} and sets the default values.
     */
    public OutstandingConsumptionGetResponseItems() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link OutstandingConsumptionGetResponseItems}
     */
    @jakarta.annotation.Nonnull
    public static OutstandingConsumptionGetResponseItems createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new OutstandingConsumptionGetResponseItems();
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
     * Gets the autoBillDayOfMonth property value. The autoBillDayOfMonth property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getAutoBillDayOfMonth() {
        return this.autoBillDayOfMonth;
    }
    /**
     * Gets the autoBillEnabled property value. The autoBillEnabled property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getAutoBillEnabled() {
        return this.autoBillEnabled;
    }
    /**
     * Gets the customer property value. The customer property
     * @return a {@link OutstandingConsumptionGetResponseItemsCustomer}
     */
    @jakarta.annotation.Nullable
    public OutstandingConsumptionGetResponseItemsCustomer getCustomer() {
        return this.customer;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(6);
        deserializerMap.put("autoBillDayOfMonth", (n) -> { this.setAutoBillDayOfMonth(n.getDoubleValue()); });
        deserializerMap.put("autoBillEnabled", (n) -> { this.setAutoBillEnabled(n.getBooleanValue()); });
        deserializerMap.put("customer", (n) -> { this.setCustomer(n.getObjectValue(OutstandingConsumptionGetResponseItemsCustomer::createFromDiscriminatorValue)); });
        deserializerMap.put("lastUtilityInvoiceDate", (n) -> { this.setLastUtilityInvoiceDate(n.getOffsetDateTimeValue()); });
        deserializerMap.put("summary", (n) -> { this.setSummary(n.getObjectValue(CustomerConsumptionSummary::createFromDiscriminatorValue)); });
        deserializerMap.put("utilityBillMandateId", (n) -> { this.setUtilityBillMandateId(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the lastUtilityInvoiceDate property value. The lastUtilityInvoiceDate property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getLastUtilityInvoiceDate() {
        return this.lastUtilityInvoiceDate;
    }
    /**
     * Gets the summary property value. The summary property
     * @return a {@link CustomerConsumptionSummary}
     */
    @jakarta.annotation.Nullable
    public CustomerConsumptionSummary getSummary() {
        return this.summary;
    }
    /**
     * Gets the utilityBillMandateId property value. The utilityBillMandateId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getUtilityBillMandateId() {
        return this.utilityBillMandateId;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeDoubleValue("autoBillDayOfMonth", this.getAutoBillDayOfMonth());
        writer.writeBooleanValue("autoBillEnabled", this.getAutoBillEnabled());
        writer.writeObjectValue("customer", this.getCustomer());
        writer.writeOffsetDateTimeValue("lastUtilityInvoiceDate", this.getLastUtilityInvoiceDate());
        writer.writeObjectValue("summary", this.getSummary());
        writer.writeStringValue("utilityBillMandateId", this.getUtilityBillMandateId());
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
     * Sets the autoBillDayOfMonth property value. The autoBillDayOfMonth property
     * @param value Value to set for the autoBillDayOfMonth property.
     */
    public void setAutoBillDayOfMonth(@jakarta.annotation.Nullable final Double value) {
        this.autoBillDayOfMonth = value;
    }
    /**
     * Sets the autoBillEnabled property value. The autoBillEnabled property
     * @param value Value to set for the autoBillEnabled property.
     */
    public void setAutoBillEnabled(@jakarta.annotation.Nullable final Boolean value) {
        this.autoBillEnabled = value;
    }
    /**
     * Sets the customer property value. The customer property
     * @param value Value to set for the customer property.
     */
    public void setCustomer(@jakarta.annotation.Nullable final OutstandingConsumptionGetResponseItemsCustomer value) {
        this.customer = value;
    }
    /**
     * Sets the lastUtilityInvoiceDate property value. The lastUtilityInvoiceDate property
     * @param value Value to set for the lastUtilityInvoiceDate property.
     */
    public void setLastUtilityInvoiceDate(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.lastUtilityInvoiceDate = value;
    }
    /**
     * Sets the summary property value. The summary property
     * @param value Value to set for the summary property.
     */
    public void setSummary(@jakarta.annotation.Nullable final CustomerConsumptionSummary value) {
        this.summary = value;
    }
    /**
     * Sets the utilityBillMandateId property value. The utilityBillMandateId property
     * @param value Value to set for the utilityBillMandateId property.
     */
    public void setUtilityBillMandateId(@jakarta.annotation.Nullable final String value) {
        this.utilityBillMandateId = value;
    }
}
