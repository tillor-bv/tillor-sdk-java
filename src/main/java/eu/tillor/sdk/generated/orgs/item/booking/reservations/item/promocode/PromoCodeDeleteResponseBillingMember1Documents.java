package eu.tillor.sdk.generated.orgs.item.booking.reservations.item.promocode;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class PromoCodeDeleteResponseBillingMember1Documents implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The amountOutstanding property
     */
    private Double amountOutstanding;
    /**
     * The amountPaid property
     */
    private Double amountPaid;
    /**
     * The amountTotal property
     */
    private Double amountTotal;
    /**
     * The displayId property
     */
    private String displayId;
    /**
     * The id property
     */
    private String id;
    /**
     * The paymentStatus property
     */
    private PromoCodeDeleteResponseBillingMember1DocumentsPaymentStatus paymentStatus;
    /**
     * The status property
     */
    private PromoCodeDeleteResponseBillingMember1DocumentsStatus status;
    /**
     * The type property
     */
    private PromoCodeDeleteResponseBillingMember1DocumentsType type;
    /**
     * Instantiates a new {@link PromoCodeDeleteResponseBillingMember1Documents} and sets the default values.
     */
    public PromoCodeDeleteResponseBillingMember1Documents() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link PromoCodeDeleteResponseBillingMember1Documents}
     */
    @jakarta.annotation.Nonnull
    public static PromoCodeDeleteResponseBillingMember1Documents createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new PromoCodeDeleteResponseBillingMember1Documents();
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
     * Gets the amountOutstanding property value. The amountOutstanding property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getAmountOutstanding() {
        return this.amountOutstanding;
    }
    /**
     * Gets the amountPaid property value. The amountPaid property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getAmountPaid() {
        return this.amountPaid;
    }
    /**
     * Gets the amountTotal property value. The amountTotal property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getAmountTotal() {
        return this.amountTotal;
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(8);
        deserializerMap.put("amountOutstanding", (n) -> { this.setAmountOutstanding(n.getDoubleValue()); });
        deserializerMap.put("amountPaid", (n) -> { this.setAmountPaid(n.getDoubleValue()); });
        deserializerMap.put("amountTotal", (n) -> { this.setAmountTotal(n.getDoubleValue()); });
        deserializerMap.put("displayId", (n) -> { this.setDisplayId(n.getStringValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("paymentStatus", (n) -> { this.setPaymentStatus(n.getEnumValue(PromoCodeDeleteResponseBillingMember1DocumentsPaymentStatus::forValue)); });
        deserializerMap.put("status", (n) -> { this.setStatus(n.getEnumValue(PromoCodeDeleteResponseBillingMember1DocumentsStatus::forValue)); });
        deserializerMap.put("type", (n) -> { this.setType(n.getEnumValue(PromoCodeDeleteResponseBillingMember1DocumentsType::forValue)); });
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
     * Gets the paymentStatus property value. The paymentStatus property
     * @return a {@link PromoCodeDeleteResponseBillingMember1DocumentsPaymentStatus}
     */
    @jakarta.annotation.Nullable
    public PromoCodeDeleteResponseBillingMember1DocumentsPaymentStatus getPaymentStatus() {
        return this.paymentStatus;
    }
    /**
     * Gets the status property value. The status property
     * @return a {@link PromoCodeDeleteResponseBillingMember1DocumentsStatus}
     */
    @jakarta.annotation.Nullable
    public PromoCodeDeleteResponseBillingMember1DocumentsStatus getStatus() {
        return this.status;
    }
    /**
     * Gets the type property value. The type property
     * @return a {@link PromoCodeDeleteResponseBillingMember1DocumentsType}
     */
    @jakarta.annotation.Nullable
    public PromoCodeDeleteResponseBillingMember1DocumentsType getType() {
        return this.type;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeDoubleValue("amountOutstanding", this.getAmountOutstanding());
        writer.writeDoubleValue("amountPaid", this.getAmountPaid());
        writer.writeDoubleValue("amountTotal", this.getAmountTotal());
        writer.writeStringValue("displayId", this.getDisplayId());
        writer.writeStringValue("id", this.getId());
        writer.writeEnumValue("paymentStatus", this.getPaymentStatus());
        writer.writeEnumValue("status", this.getStatus());
        writer.writeEnumValue("type", this.getType());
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
     * Sets the amountOutstanding property value. The amountOutstanding property
     * @param value Value to set for the amountOutstanding property.
     */
    public void setAmountOutstanding(@jakarta.annotation.Nullable final Double value) {
        this.amountOutstanding = value;
    }
    /**
     * Sets the amountPaid property value. The amountPaid property
     * @param value Value to set for the amountPaid property.
     */
    public void setAmountPaid(@jakarta.annotation.Nullable final Double value) {
        this.amountPaid = value;
    }
    /**
     * Sets the amountTotal property value. The amountTotal property
     * @param value Value to set for the amountTotal property.
     */
    public void setAmountTotal(@jakarta.annotation.Nullable final Double value) {
        this.amountTotal = value;
    }
    /**
     * Sets the displayId property value. The displayId property
     * @param value Value to set for the displayId property.
     */
    public void setDisplayId(@jakarta.annotation.Nullable final String value) {
        this.displayId = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the paymentStatus property value. The paymentStatus property
     * @param value Value to set for the paymentStatus property.
     */
    public void setPaymentStatus(@jakarta.annotation.Nullable final PromoCodeDeleteResponseBillingMember1DocumentsPaymentStatus value) {
        this.paymentStatus = value;
    }
    /**
     * Sets the status property value. The status property
     * @param value Value to set for the status property.
     */
    public void setStatus(@jakarta.annotation.Nullable final PromoCodeDeleteResponseBillingMember1DocumentsStatus value) {
        this.status = value;
    }
    /**
     * Sets the type property value. The type property
     * @param value Value to set for the type property.
     */
    public void setType(@jakarta.annotation.Nullable final PromoCodeDeleteResponseBillingMember1DocumentsType value) {
        this.type = value;
    }
}
