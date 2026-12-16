package eu.tillor.sdk.generated.orgs.item.payments.manual;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class ManualPostRequestBody implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The amount property
     */
    private Double amount;
    /**
     * The comment property
     */
    private String comment;
    /**
     * The invoiceId property
     */
    private String invoiceId;
    /**
     * The method property
     */
    private ManualPostRequestBodyMethod method;
    /**
     * The paidAt property
     */
    private OffsetDateTime paidAt;
    /**
     * The sendReminder property
     */
    private Boolean sendReminder;
    /**
     * The targetInvoiceId property
     */
    private String targetInvoiceId;
    /**
     * Instantiates a new {@link ManualPostRequestBody} and sets the default values.
     */
    public ManualPostRequestBody() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link ManualPostRequestBody}
     */
    @jakarta.annotation.Nonnull
    public static ManualPostRequestBody createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new ManualPostRequestBody();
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
     * Gets the comment property value. The comment property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getComment() {
        return this.comment;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(7);
        deserializerMap.put("amount", (n) -> { this.setAmount(n.getDoubleValue()); });
        deserializerMap.put("comment", (n) -> { this.setComment(n.getStringValue()); });
        deserializerMap.put("invoiceId", (n) -> { this.setInvoiceId(n.getStringValue()); });
        deserializerMap.put("method", (n) -> { this.setMethod(n.getEnumValue(ManualPostRequestBodyMethod::forValue)); });
        deserializerMap.put("paidAt", (n) -> { this.setPaidAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("sendReminder", (n) -> { this.setSendReminder(n.getBooleanValue()); });
        deserializerMap.put("targetInvoiceId", (n) -> { this.setTargetInvoiceId(n.getStringValue()); });
        return deserializerMap;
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
     * Gets the method property value. The method property
     * @return a {@link ManualPostRequestBodyMethod}
     */
    @jakarta.annotation.Nullable
    public ManualPostRequestBodyMethod getMethod() {
        return this.method;
    }
    /**
     * Gets the paidAt property value. The paidAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getPaidAt() {
        return this.paidAt;
    }
    /**
     * Gets the sendReminder property value. The sendReminder property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getSendReminder() {
        return this.sendReminder;
    }
    /**
     * Gets the targetInvoiceId property value. The targetInvoiceId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getTargetInvoiceId() {
        return this.targetInvoiceId;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeDoubleValue("amount", this.getAmount());
        writer.writeStringValue("comment", this.getComment());
        writer.writeStringValue("invoiceId", this.getInvoiceId());
        writer.writeEnumValue("method", this.getMethod());
        writer.writeOffsetDateTimeValue("paidAt", this.getPaidAt());
        writer.writeBooleanValue("sendReminder", this.getSendReminder());
        writer.writeStringValue("targetInvoiceId", this.getTargetInvoiceId());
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
     * Sets the comment property value. The comment property
     * @param value Value to set for the comment property.
     */
    public void setComment(@jakarta.annotation.Nullable final String value) {
        this.comment = value;
    }
    /**
     * Sets the invoiceId property value. The invoiceId property
     * @param value Value to set for the invoiceId property.
     */
    public void setInvoiceId(@jakarta.annotation.Nullable final String value) {
        this.invoiceId = value;
    }
    /**
     * Sets the method property value. The method property
     * @param value Value to set for the method property.
     */
    public void setMethod(@jakarta.annotation.Nullable final ManualPostRequestBodyMethod value) {
        this.method = value;
    }
    /**
     * Sets the paidAt property value. The paidAt property
     * @param value Value to set for the paidAt property.
     */
    public void setPaidAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.paidAt = value;
    }
    /**
     * Sets the sendReminder property value. The sendReminder property
     * @param value Value to set for the sendReminder property.
     */
    public void setSendReminder(@jakarta.annotation.Nullable final Boolean value) {
        this.sendReminder = value;
    }
    /**
     * Sets the targetInvoiceId property value. The targetInvoiceId property
     * @param value Value to set for the targetInvoiceId property.
     */
    public void setTargetInvoiceId(@jakarta.annotation.Nullable final String value) {
        this.targetInvoiceId = value;
    }
}
