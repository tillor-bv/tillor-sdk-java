package eu.tillor.sdk.generated.orgs.item.payments.ingestexternal;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class IngestExternalPostRequestBodyMember2 implements AdditionalDataHolder, Parsable {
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
     * The currency property
     */
    private String currency;
    /**
     * The description property
     */
    private String description;
    /**
     * The externalId property
     */
    private String externalId;
    /**
     * The method property
     */
    private IngestExternalPostRequestBodyMember2Method method;
    /**
     * The paidAt property
     */
    private OffsetDateTime paidAt;
    /**
     * The paymentGroupExternalId property
     */
    private String paymentGroupExternalId;
    /**
     * The paymentGroupName property
     */
    private String paymentGroupName;
    /**
     * The provider property
     */
    private String provider;
    /**
     * Instantiates a new {@link IngestExternalPostRequestBodyMember2} and sets the default values.
     */
    public IngestExternalPostRequestBodyMember2() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link IngestExternalPostRequestBodyMember2}
     */
    @jakarta.annotation.Nonnull
    public static IngestExternalPostRequestBodyMember2 createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new IngestExternalPostRequestBodyMember2();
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
     * Gets the currency property value. The currency property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCurrency() {
        return this.currency;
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
     * Gets the externalId property value. The externalId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getExternalId() {
        return this.externalId;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(10);
        deserializerMap.put("amount", (n) -> { this.setAmount(n.getDoubleValue()); });
        deserializerMap.put("comment", (n) -> { this.setComment(n.getStringValue()); });
        deserializerMap.put("currency", (n) -> { this.setCurrency(n.getStringValue()); });
        deserializerMap.put("description", (n) -> { this.setDescription(n.getStringValue()); });
        deserializerMap.put("externalId", (n) -> { this.setExternalId(n.getStringValue()); });
        deserializerMap.put("method", (n) -> { this.setMethod(n.getEnumValue(IngestExternalPostRequestBodyMember2Method::forValue)); });
        deserializerMap.put("paidAt", (n) -> { this.setPaidAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("paymentGroupExternalId", (n) -> { this.setPaymentGroupExternalId(n.getStringValue()); });
        deserializerMap.put("paymentGroupName", (n) -> { this.setPaymentGroupName(n.getStringValue()); });
        deserializerMap.put("provider", (n) -> { this.setProvider(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the method property value. The method property
     * @return a {@link IngestExternalPostRequestBodyMember2Method}
     */
    @jakarta.annotation.Nullable
    public IngestExternalPostRequestBodyMember2Method getMethod() {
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
     * Gets the paymentGroupExternalId property value. The paymentGroupExternalId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getPaymentGroupExternalId() {
        return this.paymentGroupExternalId;
    }
    /**
     * Gets the paymentGroupName property value. The paymentGroupName property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getPaymentGroupName() {
        return this.paymentGroupName;
    }
    /**
     * Gets the provider property value. The provider property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getProvider() {
        return this.provider;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeDoubleValue("amount", this.getAmount());
        writer.writeStringValue("comment", this.getComment());
        writer.writeStringValue("currency", this.getCurrency());
        writer.writeStringValue("description", this.getDescription());
        writer.writeStringValue("externalId", this.getExternalId());
        writer.writeEnumValue("method", this.getMethod());
        writer.writeOffsetDateTimeValue("paidAt", this.getPaidAt());
        writer.writeStringValue("paymentGroupExternalId", this.getPaymentGroupExternalId());
        writer.writeStringValue("paymentGroupName", this.getPaymentGroupName());
        writer.writeStringValue("provider", this.getProvider());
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
     * Sets the currency property value. The currency property
     * @param value Value to set for the currency property.
     */
    public void setCurrency(@jakarta.annotation.Nullable final String value) {
        this.currency = value;
    }
    /**
     * Sets the description property value. The description property
     * @param value Value to set for the description property.
     */
    public void setDescription(@jakarta.annotation.Nullable final String value) {
        this.description = value;
    }
    /**
     * Sets the externalId property value. The externalId property
     * @param value Value to set for the externalId property.
     */
    public void setExternalId(@jakarta.annotation.Nullable final String value) {
        this.externalId = value;
    }
    /**
     * Sets the method property value. The method property
     * @param value Value to set for the method property.
     */
    public void setMethod(@jakarta.annotation.Nullable final IngestExternalPostRequestBodyMember2Method value) {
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
     * Sets the paymentGroupExternalId property value. The paymentGroupExternalId property
     * @param value Value to set for the paymentGroupExternalId property.
     */
    public void setPaymentGroupExternalId(@jakarta.annotation.Nullable final String value) {
        this.paymentGroupExternalId = value;
    }
    /**
     * Sets the paymentGroupName property value. The paymentGroupName property
     * @param value Value to set for the paymentGroupName property.
     */
    public void setPaymentGroupName(@jakarta.annotation.Nullable final String value) {
        this.paymentGroupName = value;
    }
    /**
     * Sets the provider property value. The provider property
     * @param value Value to set for the provider property.
     */
    public void setProvider(@jakarta.annotation.Nullable final String value) {
        this.provider = value;
    }
}
