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
/**
 * Only in the response when the request has `include=mandate`.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class MandateAgreementWithCustomerAndMandateAndSignedDocumentMandate implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The createdAt property
     */
    private OffsetDateTime createdAt;
    /**
     * The currency property
     */
    private String currency;
    /**
     * The customerId property
     */
    private String customerId;
    /**
     * The expiresAt property
     */
    private OffsetDateTime expiresAt;
    /**
     * The id property
     */
    private String id;
    /**
     * The lastUsedAt property
     */
    private OffsetDateTime lastUsedAt;
    /**
     * The mandateId property
     */
    private String mandateId;
    /**
     * The maximumAmount property
     */
    private Double maximumAmount;
    /**
     * The paymentMethod property
     */
    private MandateAgreementWithCustomerAndMandateAndSignedDocumentMandatePaymentMethod paymentMethod;
    /**
     * The provider property
     */
    private MandateAgreementWithCustomerAndMandateAndSignedDocumentMandateProvider provider;
    /**
     * The providerInfo property
     */
    private Object providerInfo;
    /**
     * The setupPaymentId property
     */
    private String setupPaymentId;
    /**
     * The status property
     */
    private MandateAgreementWithCustomerAndMandateAndSignedDocumentMandateStatus status;
    /**
     * The updatedAt property
     */
    private OffsetDateTime updatedAt;
    /**
     * Instantiates a new {@link MandateAgreementWithCustomerAndMandateAndSignedDocumentMandate} and sets the default values.
     */
    public MandateAgreementWithCustomerAndMandateAndSignedDocumentMandate() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link MandateAgreementWithCustomerAndMandateAndSignedDocumentMandate}
     */
    @jakarta.annotation.Nonnull
    public static MandateAgreementWithCustomerAndMandateAndSignedDocumentMandate createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new MandateAgreementWithCustomerAndMandateAndSignedDocumentMandate();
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
     * Gets the createdAt property value. The createdAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getCreatedAt() {
        return this.createdAt;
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(14);
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("currency", (n) -> { this.setCurrency(n.getStringValue()); });
        deserializerMap.put("customerId", (n) -> { this.setCustomerId(n.getStringValue()); });
        deserializerMap.put("expiresAt", (n) -> { this.setExpiresAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("lastUsedAt", (n) -> { this.setLastUsedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("mandateId", (n) -> { this.setMandateId(n.getStringValue()); });
        deserializerMap.put("maximumAmount", (n) -> { this.setMaximumAmount(n.getDoubleValue()); });
        deserializerMap.put("paymentMethod", (n) -> { this.setPaymentMethod(n.getEnumValue(MandateAgreementWithCustomerAndMandateAndSignedDocumentMandatePaymentMethod::forValue)); });
        deserializerMap.put("provider", (n) -> { this.setProvider(n.getEnumValue(MandateAgreementWithCustomerAndMandateAndSignedDocumentMandateProvider::forValue)); });
        deserializerMap.put("providerInfo", (n) -> { this.setProviderInfo(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        deserializerMap.put("setupPaymentId", (n) -> { this.setSetupPaymentId(n.getStringValue()); });
        deserializerMap.put("status", (n) -> { this.setStatus(n.getEnumValue(MandateAgreementWithCustomerAndMandateAndSignedDocumentMandateStatus::forValue)); });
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
     * Gets the lastUsedAt property value. The lastUsedAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getLastUsedAt() {
        return this.lastUsedAt;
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
     * Gets the maximumAmount property value. The maximumAmount property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getMaximumAmount() {
        return this.maximumAmount;
    }
    /**
     * Gets the paymentMethod property value. The paymentMethod property
     * @return a {@link MandateAgreementWithCustomerAndMandateAndSignedDocumentMandatePaymentMethod}
     */
    @jakarta.annotation.Nullable
    public MandateAgreementWithCustomerAndMandateAndSignedDocumentMandatePaymentMethod getPaymentMethod() {
        return this.paymentMethod;
    }
    /**
     * Gets the provider property value. The provider property
     * @return a {@link MandateAgreementWithCustomerAndMandateAndSignedDocumentMandateProvider}
     */
    @jakarta.annotation.Nullable
    public MandateAgreementWithCustomerAndMandateAndSignedDocumentMandateProvider getProvider() {
        return this.provider;
    }
    /**
     * Gets the providerInfo property value. The providerInfo property
     * @return a {@link Object}: a Map, List, String, Number, Boolean or null
     */
    @jakarta.annotation.Nullable
    public Object getProviderInfo() {
        return this.providerInfo;
    }
    /**
     * Gets the setupPaymentId property value. The setupPaymentId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getSetupPaymentId() {
        return this.setupPaymentId;
    }
    /**
     * Gets the status property value. The status property
     * @return a {@link MandateAgreementWithCustomerAndMandateAndSignedDocumentMandateStatus}
     */
    @jakarta.annotation.Nullable
    public MandateAgreementWithCustomerAndMandateAndSignedDocumentMandateStatus getStatus() {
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
        writer.writeOffsetDateTimeValue("createdAt", this.getCreatedAt());
        writer.writeStringValue("currency", this.getCurrency());
        writer.writeStringValue("customerId", this.getCustomerId());
        writer.writeOffsetDateTimeValue("expiresAt", this.getExpiresAt());
        writer.writeStringValue("id", this.getId());
        writer.writeOffsetDateTimeValue("lastUsedAt", this.getLastUsedAt());
        writer.writeStringValue("mandateId", this.getMandateId());
        writer.writeDoubleValue("maximumAmount", this.getMaximumAmount());
        writer.writeEnumValue("paymentMethod", this.getPaymentMethod());
        writer.writeEnumValue("provider", this.getProvider());
        writer.writeObjectValue("providerInfo", eu.tillor.sdk.internal.Json.toNode(this.getProviderInfo()));
        writer.writeStringValue("setupPaymentId", this.getSetupPaymentId());
        writer.writeEnumValue("status", this.getStatus());
        writer.writeOffsetDateTimeValue("updatedAt", this.getUpdatedAt());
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
     * Sets the createdAt property value. The createdAt property
     * @param value Value to set for the createdAt property.
     */
    public void setCreatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.createdAt = value;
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
     * Sets the lastUsedAt property value. The lastUsedAt property
     * @param value Value to set for the lastUsedAt property.
     */
    public void setLastUsedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.lastUsedAt = value;
    }
    /**
     * Sets the mandateId property value. The mandateId property
     * @param value Value to set for the mandateId property.
     */
    public void setMandateId(@jakarta.annotation.Nullable final String value) {
        this.mandateId = value;
    }
    /**
     * Sets the maximumAmount property value. The maximumAmount property
     * @param value Value to set for the maximumAmount property.
     */
    public void setMaximumAmount(@jakarta.annotation.Nullable final Double value) {
        this.maximumAmount = value;
    }
    /**
     * Sets the paymentMethod property value. The paymentMethod property
     * @param value Value to set for the paymentMethod property.
     */
    public void setPaymentMethod(@jakarta.annotation.Nullable final MandateAgreementWithCustomerAndMandateAndSignedDocumentMandatePaymentMethod value) {
        this.paymentMethod = value;
    }
    /**
     * Sets the provider property value. The provider property
     * @param value Value to set for the provider property.
     */
    public void setProvider(@jakarta.annotation.Nullable final MandateAgreementWithCustomerAndMandateAndSignedDocumentMandateProvider value) {
        this.provider = value;
    }
    /**
     * Sets the providerInfo property value. The providerInfo property
     * @param value Value to set for the providerInfo property.
     */
    public void setProviderInfo(@jakarta.annotation.Nullable final Object value) {
        this.providerInfo = value;
    }
    /**
     * Sets the setupPaymentId property value. The setupPaymentId property
     * @param value Value to set for the setupPaymentId property.
     */
    public void setSetupPaymentId(@jakarta.annotation.Nullable final String value) {
        this.setupPaymentId = value;
    }
    /**
     * Sets the status property value. The status property
     * @param value Value to set for the status property.
     */
    public void setStatus(@jakarta.annotation.Nullable final MandateAgreementWithCustomerAndMandateAndSignedDocumentMandateStatus value) {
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
