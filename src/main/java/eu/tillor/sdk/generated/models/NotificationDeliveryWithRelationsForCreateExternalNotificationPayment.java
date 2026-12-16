package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import com.microsoft.kiota.serialization.UntypedNode;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class NotificationDeliveryWithRelationsForCreateExternalNotificationPayment implements AdditionalDataHolder, Parsable {
    /**
     * The accountingSoftwareMetadata property
     */
    private Object accountingSoftwareMetadata;
    /**
     * The accountingSoftwareProvider property
     */
    private NotificationDeliveryWithRelationsForCreateExternalNotificationPaymentAccountingSoftwareProvider accountingSoftwareProvider;
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The amount property
     */
    private Double amount;
    /**
     * The amountRefunded property
     */
    private Double amountRefunded;
    /**
     * The amountRemaining property
     */
    private Double amountRemaining;
    /**
     * The channel property
     */
    private NotificationDeliveryWithRelationsForCreateExternalNotificationPaymentChannel channel;
    /**
     * The channelInfo property
     */
    private Object channelInfo;
    /**
     * The createdAt property
     */
    private OffsetDateTime createdAt;
    /**
     * The createdById property
     */
    private String createdById;
    /**
     * The currency property
     */
    private String currency;
    /**
     * The customerId property
     */
    private String customerId;
    /**
     * The delayUntil property
     */
    private OffsetDateTime delayUntil;
    /**
     * The description property
     */
    private String description;
    /**
     * The errorMessage property
     */
    private String errorMessage;
    /**
     * The errorMessageTranslationKey property
     */
    private String errorMessageTranslationKey;
    /**
     * The expiresAt property
     */
    private OffsetDateTime expiresAt;
    /**
     * The id property
     */
    private String id;
    /**
     * The invoiceId property
     */
    private String invoiceId;
    /**
     * The mandateId property
     */
    private String mandateId;
    /**
     * The method property
     */
    private NotificationDeliveryWithRelationsForCreateExternalNotificationPaymentMethod method;
    /**
     * The paidAt property
     */
    private OffsetDateTime paidAt;
    /**
     * The paymentGroupId property
     */
    private String paymentGroupId;
    /**
     * The paymentReportId property
     */
    private String paymentReportId;
    /**
     * The provider property
     */
    private NotificationDeliveryWithRelationsForCreateExternalNotificationPaymentProvider provider;
    /**
     * The reference property
     */
    private String reference;
    /**
     * The status property
     */
    private NotificationDeliveryWithRelationsForCreateExternalNotificationPaymentStatus status;
    /**
     * The updatedAt property
     */
    private OffsetDateTime updatedAt;
    /**
     * Instantiates a new {@link NotificationDeliveryWithRelationsForCreateExternalNotificationPayment} and sets the default values.
     */
    public NotificationDeliveryWithRelationsForCreateExternalNotificationPayment() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link NotificationDeliveryWithRelationsForCreateExternalNotificationPayment}
     */
    @jakarta.annotation.Nonnull
    public static NotificationDeliveryWithRelationsForCreateExternalNotificationPayment createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new NotificationDeliveryWithRelationsForCreateExternalNotificationPayment();
    }
    /**
     * Gets the accountingSoftwareMetadata property value. The accountingSoftwareMetadata property
     * @return a {@link Object}: a Map, List, String, Number, Boolean or null
     */
    @jakarta.annotation.Nullable
    public Object getAccountingSoftwareMetadata() {
        return this.accountingSoftwareMetadata;
    }
    /**
     * Gets the accountingSoftwareProvider property value. The accountingSoftwareProvider property
     * @return a {@link NotificationDeliveryWithRelationsForCreateExternalNotificationPaymentAccountingSoftwareProvider}
     */
    @jakarta.annotation.Nullable
    public NotificationDeliveryWithRelationsForCreateExternalNotificationPaymentAccountingSoftwareProvider getAccountingSoftwareProvider() {
        return this.accountingSoftwareProvider;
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
     * Gets the amountRefunded property value. The amountRefunded property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getAmountRefunded() {
        return this.amountRefunded;
    }
    /**
     * Gets the amountRemaining property value. The amountRemaining property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getAmountRemaining() {
        return this.amountRemaining;
    }
    /**
     * Gets the channel property value. The channel property
     * @return a {@link NotificationDeliveryWithRelationsForCreateExternalNotificationPaymentChannel}
     */
    @jakarta.annotation.Nullable
    public NotificationDeliveryWithRelationsForCreateExternalNotificationPaymentChannel getChannel() {
        return this.channel;
    }
    /**
     * Gets the channelInfo property value. The channelInfo property
     * @return a {@link Object}: a Map, List, String, Number, Boolean or null
     */
    @jakarta.annotation.Nullable
    public Object getChannelInfo() {
        return this.channelInfo;
    }
    /**
     * Gets the createdAt property value. The createdAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getCreatedAt() {
        return this.createdAt;
    }
    /**
     * Gets the createdById property value. The createdById property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCreatedById() {
        return this.createdById;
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
     * Gets the customerId property value. The customerId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCustomerId() {
        return this.customerId;
    }
    /**
     * Gets the delayUntil property value. The delayUntil property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getDelayUntil() {
        return this.delayUntil;
    }
    /**
     * Gets the description property value. The description property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getDescription() {
        return this.description;
    }
    /**
     * Gets the errorMessage property value. The errorMessage property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getErrorMessage() {
        return this.errorMessage;
    }
    /**
     * Gets the errorMessageTranslationKey property value. The errorMessageTranslationKey property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getErrorMessageTranslationKey() {
        return this.errorMessageTranslationKey;
    }
    /**
     * Gets the expiresAt property value. The expiresAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getExpiresAt() {
        return this.expiresAt;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(27);
        deserializerMap.put("accountingSoftwareMetadata", (n) -> { this.setAccountingSoftwareMetadata(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        deserializerMap.put("accountingSoftwareProvider", (n) -> { this.setAccountingSoftwareProvider(n.getEnumValue(NotificationDeliveryWithRelationsForCreateExternalNotificationPaymentAccountingSoftwareProvider::forValue)); });
        deserializerMap.put("amount", (n) -> { this.setAmount(n.getDoubleValue()); });
        deserializerMap.put("amountRefunded", (n) -> { this.setAmountRefunded(n.getDoubleValue()); });
        deserializerMap.put("amountRemaining", (n) -> { this.setAmountRemaining(n.getDoubleValue()); });
        deserializerMap.put("channel", (n) -> { this.setChannel(n.getEnumValue(NotificationDeliveryWithRelationsForCreateExternalNotificationPaymentChannel::forValue)); });
        deserializerMap.put("channelInfo", (n) -> { this.setChannelInfo(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("createdById", (n) -> { this.setCreatedById(n.getStringValue()); });
        deserializerMap.put("currency", (n) -> { this.setCurrency(n.getStringValue()); });
        deserializerMap.put("customerId", (n) -> { this.setCustomerId(n.getStringValue()); });
        deserializerMap.put("delayUntil", (n) -> { this.setDelayUntil(n.getOffsetDateTimeValue()); });
        deserializerMap.put("description", (n) -> { this.setDescription(n.getStringValue()); });
        deserializerMap.put("errorMessage", (n) -> { this.setErrorMessage(n.getStringValue()); });
        deserializerMap.put("errorMessageTranslationKey", (n) -> { this.setErrorMessageTranslationKey(n.getStringValue()); });
        deserializerMap.put("expiresAt", (n) -> { this.setExpiresAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("invoiceId", (n) -> { this.setInvoiceId(n.getStringValue()); });
        deserializerMap.put("mandateId", (n) -> { this.setMandateId(n.getStringValue()); });
        deserializerMap.put("method", (n) -> { this.setMethod(n.getEnumValue(NotificationDeliveryWithRelationsForCreateExternalNotificationPaymentMethod::forValue)); });
        deserializerMap.put("paidAt", (n) -> { this.setPaidAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("paymentGroupId", (n) -> { this.setPaymentGroupId(n.getStringValue()); });
        deserializerMap.put("paymentReportId", (n) -> { this.setPaymentReportId(n.getStringValue()); });
        deserializerMap.put("provider", (n) -> { this.setProvider(n.getEnumValue(NotificationDeliveryWithRelationsForCreateExternalNotificationPaymentProvider::forValue)); });
        deserializerMap.put("reference", (n) -> { this.setReference(n.getStringValue()); });
        deserializerMap.put("status", (n) -> { this.setStatus(n.getEnumValue(NotificationDeliveryWithRelationsForCreateExternalNotificationPaymentStatus::forValue)); });
        deserializerMap.put("updatedAt", (n) -> { this.setUpdatedAt(n.getOffsetDateTimeValue()); });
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
     * Gets the invoiceId property value. The invoiceId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getInvoiceId() {
        return this.invoiceId;
    }
    /**
     * Gets the mandateId property value. The mandateId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getMandateId() {
        return this.mandateId;
    }
    /**
     * Gets the method property value. The method property
     * @return a {@link NotificationDeliveryWithRelationsForCreateExternalNotificationPaymentMethod}
     */
    @jakarta.annotation.Nullable
    public NotificationDeliveryWithRelationsForCreateExternalNotificationPaymentMethod getMethod() {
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
     * Gets the paymentGroupId property value. The paymentGroupId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getPaymentGroupId() {
        return this.paymentGroupId;
    }
    /**
     * Gets the paymentReportId property value. The paymentReportId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getPaymentReportId() {
        return this.paymentReportId;
    }
    /**
     * Gets the provider property value. The provider property
     * @return a {@link NotificationDeliveryWithRelationsForCreateExternalNotificationPaymentProvider}
     */
    @jakarta.annotation.Nullable
    public NotificationDeliveryWithRelationsForCreateExternalNotificationPaymentProvider getProvider() {
        return this.provider;
    }
    /**
     * Gets the reference property value. The reference property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getReference() {
        return this.reference;
    }
    /**
     * Gets the status property value. The status property
     * @return a {@link NotificationDeliveryWithRelationsForCreateExternalNotificationPaymentStatus}
     */
    @jakarta.annotation.Nullable
    public NotificationDeliveryWithRelationsForCreateExternalNotificationPaymentStatus getStatus() {
        return this.status;
    }
    /**
     * Gets the updatedAt property value. The updatedAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getUpdatedAt() {
        return this.updatedAt;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("accountingSoftwareMetadata", eu.tillor.sdk.internal.Json.toNode(this.getAccountingSoftwareMetadata()));
        writer.writeEnumValue("accountingSoftwareProvider", this.getAccountingSoftwareProvider());
        writer.writeDoubleValue("amount", this.getAmount());
        writer.writeDoubleValue("amountRefunded", this.getAmountRefunded());
        writer.writeDoubleValue("amountRemaining", this.getAmountRemaining());
        writer.writeEnumValue("channel", this.getChannel());
        writer.writeObjectValue("channelInfo", eu.tillor.sdk.internal.Json.toNode(this.getChannelInfo()));
        writer.writeOffsetDateTimeValue("createdAt", this.getCreatedAt());
        writer.writeStringValue("createdById", this.getCreatedById());
        writer.writeStringValue("currency", this.getCurrency());
        writer.writeStringValue("customerId", this.getCustomerId());
        writer.writeOffsetDateTimeValue("delayUntil", this.getDelayUntil());
        writer.writeStringValue("description", this.getDescription());
        writer.writeStringValue("errorMessage", this.getErrorMessage());
        writer.writeStringValue("errorMessageTranslationKey", this.getErrorMessageTranslationKey());
        writer.writeOffsetDateTimeValue("expiresAt", this.getExpiresAt());
        writer.writeStringValue("id", this.getId());
        writer.writeStringValue("invoiceId", this.getInvoiceId());
        writer.writeStringValue("mandateId", this.getMandateId());
        writer.writeEnumValue("method", this.getMethod());
        writer.writeOffsetDateTimeValue("paidAt", this.getPaidAt());
        writer.writeStringValue("paymentGroupId", this.getPaymentGroupId());
        writer.writeStringValue("paymentReportId", this.getPaymentReportId());
        writer.writeEnumValue("provider", this.getProvider());
        writer.writeStringValue("reference", this.getReference());
        writer.writeEnumValue("status", this.getStatus());
        writer.writeOffsetDateTimeValue("updatedAt", this.getUpdatedAt());
        writer.writeAdditionalData(eu.tillor.sdk.internal.Json.nodeValues(this.getAdditionalData()));
    }
    /**
     * Sets the accountingSoftwareMetadata property value. The accountingSoftwareMetadata property
     * @param value Value to set for the accountingSoftwareMetadata property.
     */
    public void setAccountingSoftwareMetadata(@jakarta.annotation.Nullable final Object value) {
        this.accountingSoftwareMetadata = value;
    }
    /**
     * Sets the accountingSoftwareProvider property value. The accountingSoftwareProvider property
     * @param value Value to set for the accountingSoftwareProvider property.
     */
    public void setAccountingSoftwareProvider(@jakarta.annotation.Nullable final NotificationDeliveryWithRelationsForCreateExternalNotificationPaymentAccountingSoftwareProvider value) {
        this.accountingSoftwareProvider = value;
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
     * Sets the amountRefunded property value. The amountRefunded property
     * @param value Value to set for the amountRefunded property.
     */
    public void setAmountRefunded(@jakarta.annotation.Nullable final Double value) {
        this.amountRefunded = value;
    }
    /**
     * Sets the amountRemaining property value. The amountRemaining property
     * @param value Value to set for the amountRemaining property.
     */
    public void setAmountRemaining(@jakarta.annotation.Nullable final Double value) {
        this.amountRemaining = value;
    }
    /**
     * Sets the channel property value. The channel property
     * @param value Value to set for the channel property.
     */
    public void setChannel(@jakarta.annotation.Nullable final NotificationDeliveryWithRelationsForCreateExternalNotificationPaymentChannel value) {
        this.channel = value;
    }
    /**
     * Sets the channelInfo property value. The channelInfo property
     * @param value Value to set for the channelInfo property.
     */
    public void setChannelInfo(@jakarta.annotation.Nullable final Object value) {
        this.channelInfo = value;
    }
    /**
     * Sets the createdAt property value. The createdAt property
     * @param value Value to set for the createdAt property.
     */
    public void setCreatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.createdAt = value;
    }
    /**
     * Sets the createdById property value. The createdById property
     * @param value Value to set for the createdById property.
     */
    public void setCreatedById(@jakarta.annotation.Nullable final String value) {
        this.createdById = value;
    }
    /**
     * Sets the currency property value. The currency property
     * @param value Value to set for the currency property.
     */
    public void setCurrency(@jakarta.annotation.Nullable final String value) {
        this.currency = value;
    }
    /**
     * Sets the customerId property value. The customerId property
     * @param value Value to set for the customerId property.
     */
    public void setCustomerId(@jakarta.annotation.Nullable final String value) {
        this.customerId = value;
    }
    /**
     * Sets the delayUntil property value. The delayUntil property
     * @param value Value to set for the delayUntil property.
     */
    public void setDelayUntil(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.delayUntil = value;
    }
    /**
     * Sets the description property value. The description property
     * @param value Value to set for the description property.
     */
    public void setDescription(@jakarta.annotation.Nullable final String value) {
        this.description = value;
    }
    /**
     * Sets the errorMessage property value. The errorMessage property
     * @param value Value to set for the errorMessage property.
     */
    public void setErrorMessage(@jakarta.annotation.Nullable final String value) {
        this.errorMessage = value;
    }
    /**
     * Sets the errorMessageTranslationKey property value. The errorMessageTranslationKey property
     * @param value Value to set for the errorMessageTranslationKey property.
     */
    public void setErrorMessageTranslationKey(@jakarta.annotation.Nullable final String value) {
        this.errorMessageTranslationKey = value;
    }
    /**
     * Sets the expiresAt property value. The expiresAt property
     * @param value Value to set for the expiresAt property.
     */
    public void setExpiresAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.expiresAt = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the invoiceId property value. The invoiceId property
     * @param value Value to set for the invoiceId property.
     */
    public void setInvoiceId(@jakarta.annotation.Nullable final String value) {
        this.invoiceId = value;
    }
    /**
     * Sets the mandateId property value. The mandateId property
     * @param value Value to set for the mandateId property.
     */
    public void setMandateId(@jakarta.annotation.Nullable final String value) {
        this.mandateId = value;
    }
    /**
     * Sets the method property value. The method property
     * @param value Value to set for the method property.
     */
    public void setMethod(@jakarta.annotation.Nullable final NotificationDeliveryWithRelationsForCreateExternalNotificationPaymentMethod value) {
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
     * Sets the paymentGroupId property value. The paymentGroupId property
     * @param value Value to set for the paymentGroupId property.
     */
    public void setPaymentGroupId(@jakarta.annotation.Nullable final String value) {
        this.paymentGroupId = value;
    }
    /**
     * Sets the paymentReportId property value. The paymentReportId property
     * @param value Value to set for the paymentReportId property.
     */
    public void setPaymentReportId(@jakarta.annotation.Nullable final String value) {
        this.paymentReportId = value;
    }
    /**
     * Sets the provider property value. The provider property
     * @param value Value to set for the provider property.
     */
    public void setProvider(@jakarta.annotation.Nullable final NotificationDeliveryWithRelationsForCreateExternalNotificationPaymentProvider value) {
        this.provider = value;
    }
    /**
     * Sets the reference property value. The reference property
     * @param value Value to set for the reference property.
     */
    public void setReference(@jakarta.annotation.Nullable final String value) {
        this.reference = value;
    }
    /**
     * Sets the status property value. The status property
     * @param value Value to set for the status property.
     */
    public void setStatus(@jakarta.annotation.Nullable final NotificationDeliveryWithRelationsForCreateExternalNotificationPaymentStatus value) {
        this.status = value;
    }
    /**
     * Sets the updatedAt property value. The updatedAt property
     * @param value Value to set for the updatedAt property.
     */
    public void setUpdatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.updatedAt = value;
    }
}
