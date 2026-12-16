package eu.tillor.sdk.generated.orgs.item.booking.reservations.item.promocode;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class PromoCodeDeleteResponseBillingMember1 implements AdditionalDataHolder, Parsable {
    /**
     * The action property
     */
    private PromoCodeDeleteResponseBillingMember1Action action;
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The canceled property
     */
    private Boolean canceled;
    /**
     * The currentTotal property
     */
    private Double currentTotal;
    /**
     * The difference property
     */
    private Double difference;
    /**
     * The documents property
     */
    private java.util.List<PromoCodeDeleteResponseBillingMember1Documents> documents;
    /**
     * The invoicedTotal property
     */
    private Double invoicedTotal;
    /**
     * The lines property
     */
    private java.util.List<PromoCodeDeleteResponseBillingMember1Lines> lines;
    /**
     * The mode property
     */
    private PromoCodeDeleteResponseBillingMember1Mode mode;
    /**
     * The untrackedTotal property
     */
    private Double untrackedTotal;
    /**
     * Instantiates a new {@link PromoCodeDeleteResponseBillingMember1} and sets the default values.
     */
    public PromoCodeDeleteResponseBillingMember1() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link PromoCodeDeleteResponseBillingMember1}
     */
    @jakarta.annotation.Nonnull
    public static PromoCodeDeleteResponseBillingMember1 createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new PromoCodeDeleteResponseBillingMember1();
    }
    /**
     * Gets the action property value. The action property
     * @return a {@link PromoCodeDeleteResponseBillingMember1Action}
     */
    @jakarta.annotation.Nullable
    public PromoCodeDeleteResponseBillingMember1Action getAction() {
        return this.action;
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
     * Gets the canceled property value. The canceled property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getCanceled() {
        return this.canceled;
    }
    /**
     * Gets the currentTotal property value. The currentTotal property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getCurrentTotal() {
        return this.currentTotal;
    }
    /**
     * Gets the difference property value. The difference property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getDifference() {
        return this.difference;
    }
    /**
     * Gets the documents property value. The documents property
     * @return a {@link java.util.List<PromoCodeDeleteResponseBillingMember1Documents>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<PromoCodeDeleteResponseBillingMember1Documents> getDocuments() {
        return this.documents;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(9);
        deserializerMap.put("action", (n) -> { this.setAction(n.getEnumValue(PromoCodeDeleteResponseBillingMember1Action::forValue)); });
        deserializerMap.put("canceled", (n) -> { this.setCanceled(n.getBooleanValue()); });
        deserializerMap.put("currentTotal", (n) -> { this.setCurrentTotal(n.getDoubleValue()); });
        deserializerMap.put("difference", (n) -> { this.setDifference(n.getDoubleValue()); });
        deserializerMap.put("documents", (n) -> { this.setDocuments(n.getCollectionOfObjectValues(PromoCodeDeleteResponseBillingMember1Documents::createFromDiscriminatorValue)); });
        deserializerMap.put("invoicedTotal", (n) -> { this.setInvoicedTotal(n.getDoubleValue()); });
        deserializerMap.put("lines", (n) -> { this.setLines(n.getCollectionOfObjectValues(PromoCodeDeleteResponseBillingMember1Lines::createFromDiscriminatorValue)); });
        deserializerMap.put("mode", (n) -> { this.setMode(n.getEnumValue(PromoCodeDeleteResponseBillingMember1Mode::forValue)); });
        deserializerMap.put("untrackedTotal", (n) -> { this.setUntrackedTotal(n.getDoubleValue()); });
        return deserializerMap;
    }
    /**
     * Gets the invoicedTotal property value. The invoicedTotal property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getInvoicedTotal() {
        return this.invoicedTotal;
    }
    /**
     * Gets the lines property value. The lines property
     * @return a {@link java.util.List<PromoCodeDeleteResponseBillingMember1Lines>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<PromoCodeDeleteResponseBillingMember1Lines> getLines() {
        return this.lines;
    }
    /**
     * Gets the mode property value. The mode property
     * @return a {@link PromoCodeDeleteResponseBillingMember1Mode}
     */
    @jakarta.annotation.Nullable
    public PromoCodeDeleteResponseBillingMember1Mode getMode() {
        return this.mode;
    }
    /**
     * Gets the untrackedTotal property value. The untrackedTotal property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getUntrackedTotal() {
        return this.untrackedTotal;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeEnumValue("action", this.getAction());
        writer.writeBooleanValue("canceled", this.getCanceled());
        writer.writeDoubleValue("currentTotal", this.getCurrentTotal());
        writer.writeDoubleValue("difference", this.getDifference());
        writer.writeCollectionOfObjectValues("documents", this.getDocuments());
        writer.writeDoubleValue("invoicedTotal", this.getInvoicedTotal());
        writer.writeCollectionOfObjectValues("lines", this.getLines());
        writer.writeEnumValue("mode", this.getMode());
        writer.writeDoubleValue("untrackedTotal", this.getUntrackedTotal());
        writer.writeAdditionalData(eu.tillor.sdk.internal.Json.nodeValues(this.getAdditionalData()));
    }
    /**
     * Sets the action property value. The action property
     * @param value Value to set for the action property.
     */
    public void setAction(@jakarta.annotation.Nullable final PromoCodeDeleteResponseBillingMember1Action value) {
        this.action = value;
    }
    /**
     * Sets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @param value Value to set for the AdditionalData property.
     */
    public void setAdditionalData(@jakarta.annotation.Nullable final Map<String, Object> value) {
        this.additionalData = value;
    }
    /**
     * Sets the canceled property value. The canceled property
     * @param value Value to set for the canceled property.
     */
    public void setCanceled(@jakarta.annotation.Nullable final Boolean value) {
        this.canceled = value;
    }
    /**
     * Sets the currentTotal property value. The currentTotal property
     * @param value Value to set for the currentTotal property.
     */
    public void setCurrentTotal(@jakarta.annotation.Nullable final Double value) {
        this.currentTotal = value;
    }
    /**
     * Sets the difference property value. The difference property
     * @param value Value to set for the difference property.
     */
    public void setDifference(@jakarta.annotation.Nullable final Double value) {
        this.difference = value;
    }
    /**
     * Sets the documents property value. The documents property
     * @param value Value to set for the documents property.
     */
    public void setDocuments(@jakarta.annotation.Nullable final java.util.List<PromoCodeDeleteResponseBillingMember1Documents> value) {
        this.documents = value;
    }
    /**
     * Sets the invoicedTotal property value. The invoicedTotal property
     * @param value Value to set for the invoicedTotal property.
     */
    public void setInvoicedTotal(@jakarta.annotation.Nullable final Double value) {
        this.invoicedTotal = value;
    }
    /**
     * Sets the lines property value. The lines property
     * @param value Value to set for the lines property.
     */
    public void setLines(@jakarta.annotation.Nullable final java.util.List<PromoCodeDeleteResponseBillingMember1Lines> value) {
        this.lines = value;
    }
    /**
     * Sets the mode property value. The mode property
     * @param value Value to set for the mode property.
     */
    public void setMode(@jakarta.annotation.Nullable final PromoCodeDeleteResponseBillingMember1Mode value) {
        this.mode = value;
    }
    /**
     * Sets the untrackedTotal property value. The untrackedTotal property
     * @param value Value to set for the untrackedTotal property.
     */
    public void setUntrackedTotal(@jakarta.annotation.Nullable final Double value) {
        this.untrackedTotal = value;
    }
}
