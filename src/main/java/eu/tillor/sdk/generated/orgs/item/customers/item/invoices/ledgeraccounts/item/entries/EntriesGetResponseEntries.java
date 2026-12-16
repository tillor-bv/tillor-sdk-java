package eu.tillor.sdk.generated.orgs.item.customers.item.invoices.ledgeraccounts.item.entries;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class EntriesGetResponseEntries implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The amount property
     */
    private Double amount;
    /**
     * The currency property
     */
    private String currency;
    /**
     * The displayId property
     */
    private String displayId;
    /**
     * The invoiceDate property
     */
    private OffsetDateTime invoiceDate;
    /**
     * The invoiceId property
     */
    private String invoiceId;
    /**
     * The runningBalance property
     */
    private Double runningBalance;
    /**
     * Instantiates a new {@link EntriesGetResponseEntries} and sets the default values.
     */
    public EntriesGetResponseEntries() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link EntriesGetResponseEntries}
     */
    @jakarta.annotation.Nonnull
    public static EntriesGetResponseEntries createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new EntriesGetResponseEntries();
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
     * Gets the currency property value. The currency property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCurrency() {
        return this.currency;
    }
    /**
     * Gets the displayId property value. The displayId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getDisplayId() {
        return this.displayId;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(6);
        deserializerMap.put("amount", (n) -> { this.setAmount(n.getDoubleValue()); });
        deserializerMap.put("currency", (n) -> { this.setCurrency(n.getStringValue()); });
        deserializerMap.put("displayId", (n) -> { this.setDisplayId(n.getStringValue()); });
        deserializerMap.put("invoiceDate", (n) -> { this.setInvoiceDate(n.getOffsetDateTimeValue()); });
        deserializerMap.put("invoiceId", (n) -> { this.setInvoiceId(n.getStringValue()); });
        deserializerMap.put("runningBalance", (n) -> { this.setRunningBalance(n.getDoubleValue()); });
        return deserializerMap;
    }
    /**
     * Gets the invoiceDate property value. The invoiceDate property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getInvoiceDate() {
        return this.invoiceDate;
    }
    /**
     * Gets the invoiceId property value. The invoiceId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getInvoiceId() {
        return this.invoiceId;
    }
    /**
     * Gets the runningBalance property value. The runningBalance property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getRunningBalance() {
        return this.runningBalance;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeDoubleValue("amount", this.getAmount());
        writer.writeStringValue("currency", this.getCurrency());
        writer.writeStringValue("displayId", this.getDisplayId());
        writer.writeOffsetDateTimeValue("invoiceDate", this.getInvoiceDate());
        writer.writeStringValue("invoiceId", this.getInvoiceId());
        writer.writeDoubleValue("runningBalance", this.getRunningBalance());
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
     * Sets the currency property value. The currency property
     * @param value Value to set for the currency property.
     */
    public void setCurrency(@jakarta.annotation.Nullable final String value) {
        this.currency = value;
    }
    /**
     * Sets the displayId property value. The displayId property
     * @param value Value to set for the displayId property.
     */
    public void setDisplayId(@jakarta.annotation.Nullable final String value) {
        this.displayId = value;
    }
    /**
     * Sets the invoiceDate property value. The invoiceDate property
     * @param value Value to set for the invoiceDate property.
     */
    public void setInvoiceDate(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.invoiceDate = value;
    }
    /**
     * Sets the invoiceId property value. The invoiceId property
     * @param value Value to set for the invoiceId property.
     */
    public void setInvoiceId(@jakarta.annotation.Nullable final String value) {
        this.invoiceId = value;
    }
    /**
     * Sets the runningBalance property value. The runningBalance property
     * @param value Value to set for the runningBalance property.
     */
    public void setRunningBalance(@jakarta.annotation.Nullable final Double value) {
        this.runningBalance = value;
    }
}
