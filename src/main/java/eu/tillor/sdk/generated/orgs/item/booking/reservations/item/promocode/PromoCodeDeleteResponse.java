package eu.tillor.sdk.generated.orgs.item.booking.reservations.item.promocode;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class PromoCodeDeleteResponse implements AdditionalDataHolder, Parsable {
    /**
     * The accommodationName property
     */
    private String accommodationName;
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The billing property
     */
    private PromoCodeDeleteResponseBilling billing;
    /**
     * The currency property
     */
    private String currency;
    /**
     * The invoiceDisplayId property
     */
    private String invoiceDisplayId;
    /**
     * The invoiceId property
     */
    private String invoiceId;
    /**
     * The promoCode property
     */
    private PromoCodeDeleteResponsePromoCode promoCode;
    /**
     * The quote property
     */
    private PromoCodeDeleteResponseQuote quote;
    /**
     * The reservationId property
     */
    private String reservationId;
    /**
     * The terrainTypeId property
     */
    private String terrainTypeId;
    /**
     * Instantiates a new {@link PromoCodeDeleteResponse} and sets the default values.
     */
    public PromoCodeDeleteResponse() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link PromoCodeDeleteResponse}
     */
    @jakarta.annotation.Nonnull
    public static PromoCodeDeleteResponse createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new PromoCodeDeleteResponse();
    }
    /**
     * Gets the accommodationName property value. The accommodationName property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getAccommodationName() {
        return this.accommodationName;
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
     * Gets the billing property value. The billing property
     * @return a {@link PromoCodeDeleteResponseBilling}
     */
    @jakarta.annotation.Nullable
    public PromoCodeDeleteResponseBilling getBilling() {
        return this.billing;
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
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(9);
        deserializerMap.put("accommodationName", (n) -> { this.setAccommodationName(n.getStringValue()); });
        deserializerMap.put("billing", (n) -> { this.setBilling(n.getObjectValue(PromoCodeDeleteResponseBilling::createFromDiscriminatorValue)); });
        deserializerMap.put("currency", (n) -> { this.setCurrency(n.getStringValue()); });
        deserializerMap.put("invoiceDisplayId", (n) -> { this.setInvoiceDisplayId(n.getStringValue()); });
        deserializerMap.put("invoiceId", (n) -> { this.setInvoiceId(n.getStringValue()); });
        deserializerMap.put("promoCode", (n) -> { this.setPromoCode(n.getObjectValue(PromoCodeDeleteResponsePromoCode::createFromDiscriminatorValue)); });
        deserializerMap.put("quote", (n) -> { this.setQuote(n.getObjectValue(PromoCodeDeleteResponseQuote::createFromDiscriminatorValue)); });
        deserializerMap.put("reservationId", (n) -> { this.setReservationId(n.getStringValue()); });
        deserializerMap.put("terrainTypeId", (n) -> { this.setTerrainTypeId(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the invoiceDisplayId property value. The invoiceDisplayId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getInvoiceDisplayId() {
        return this.invoiceDisplayId;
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
     * Gets the promoCode property value. The promoCode property
     * @return a {@link PromoCodeDeleteResponsePromoCode}
     */
    @jakarta.annotation.Nullable
    public PromoCodeDeleteResponsePromoCode getPromoCode() {
        return this.promoCode;
    }
    /**
     * Gets the quote property value. The quote property
     * @return a {@link PromoCodeDeleteResponseQuote}
     */
    @jakarta.annotation.Nullable
    public PromoCodeDeleteResponseQuote getQuote() {
        return this.quote;
    }
    /**
     * Gets the reservationId property value. The reservationId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getReservationId() {
        return this.reservationId;
    }
    /**
     * Gets the terrainTypeId property value. The terrainTypeId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getTerrainTypeId() {
        return this.terrainTypeId;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("accommodationName", this.getAccommodationName());
        writer.writeObjectValue("billing", this.getBilling());
        writer.writeStringValue("currency", this.getCurrency());
        writer.writeStringValue("invoiceDisplayId", this.getInvoiceDisplayId());
        writer.writeStringValue("invoiceId", this.getInvoiceId());
        writer.writeObjectValue("promoCode", this.getPromoCode());
        writer.writeObjectValue("quote", this.getQuote());
        writer.writeStringValue("reservationId", this.getReservationId());
        writer.writeStringValue("terrainTypeId", this.getTerrainTypeId());
        writer.writeAdditionalData(eu.tillor.sdk.internal.Json.nodeValues(this.getAdditionalData()));
    }
    /**
     * Sets the accommodationName property value. The accommodationName property
     * @param value Value to set for the accommodationName property.
     */
    public void setAccommodationName(@jakarta.annotation.Nullable final String value) {
        this.accommodationName = value;
    }
    /**
     * Sets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @param value Value to set for the AdditionalData property.
     */
    public void setAdditionalData(@jakarta.annotation.Nullable final Map<String, Object> value) {
        this.additionalData = value;
    }
    /**
     * Sets the billing property value. The billing property
     * @param value Value to set for the billing property.
     */
    public void setBilling(@jakarta.annotation.Nullable final PromoCodeDeleteResponseBilling value) {
        this.billing = value;
    }
    /**
     * Sets the currency property value. The currency property
     * @param value Value to set for the currency property.
     */
    public void setCurrency(@jakarta.annotation.Nullable final String value) {
        this.currency = value;
    }
    /**
     * Sets the invoiceDisplayId property value. The invoiceDisplayId property
     * @param value Value to set for the invoiceDisplayId property.
     */
    public void setInvoiceDisplayId(@jakarta.annotation.Nullable final String value) {
        this.invoiceDisplayId = value;
    }
    /**
     * Sets the invoiceId property value. The invoiceId property
     * @param value Value to set for the invoiceId property.
     */
    public void setInvoiceId(@jakarta.annotation.Nullable final String value) {
        this.invoiceId = value;
    }
    /**
     * Sets the promoCode property value. The promoCode property
     * @param value Value to set for the promoCode property.
     */
    public void setPromoCode(@jakarta.annotation.Nullable final PromoCodeDeleteResponsePromoCode value) {
        this.promoCode = value;
    }
    /**
     * Sets the quote property value. The quote property
     * @param value Value to set for the quote property.
     */
    public void setQuote(@jakarta.annotation.Nullable final PromoCodeDeleteResponseQuote value) {
        this.quote = value;
    }
    /**
     * Sets the reservationId property value. The reservationId property
     * @param value Value to set for the reservationId property.
     */
    public void setReservationId(@jakarta.annotation.Nullable final String value) {
        this.reservationId = value;
    }
    /**
     * Sets the terrainTypeId property value. The terrainTypeId property
     * @param value Value to set for the terrainTypeId property.
     */
    public void setTerrainTypeId(@jakarta.annotation.Nullable final String value) {
        this.terrainTypeId = value;
    }
}
