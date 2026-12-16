package eu.tillor.sdk.generated.orgs.item.search;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class SearchGetResponse implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The customer property
     */
    private SearchGetResponseCustomer customer;
    /**
     * The invoice property
     */
    private SearchGetResponseInvoice invoice;
    /**
     * The meter property
     */
    private SearchGetResponseMeter meter;
    /**
     * The nfcTag property
     */
    private SearchGetResponseNfcTag nfcTag;
    /**
     * The occupation property
     */
    private SearchGetResponseOccupation occupation;
    /**
     * The paymentReport property
     */
    private SearchGetResponsePaymentReport paymentReport;
    /**
     * The reservation property
     */
    private SearchGetResponseReservation reservation;
    /**
     * The task property
     */
    private SearchGetResponseTask task;
    /**
     * The terrain property
     */
    private SearchGetResponseTerrain terrain;
    /**
     * The voipcall property
     */
    private SearchGetResponseVoipcall voipcall;
    /**
     * Instantiates a new {@link SearchGetResponse} and sets the default values.
     */
    public SearchGetResponse() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link SearchGetResponse}
     */
    @jakarta.annotation.Nonnull
    public static SearchGetResponse createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new SearchGetResponse();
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
     * Gets the customer property value. The customer property
     * @return a {@link SearchGetResponseCustomer}
     */
    @jakarta.annotation.Nullable
    public SearchGetResponseCustomer getCustomer() {
        return this.customer;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(10);
        deserializerMap.put("customer", (n) -> { this.setCustomer(n.getObjectValue(SearchGetResponseCustomer::createFromDiscriminatorValue)); });
        deserializerMap.put("invoice", (n) -> { this.setInvoice(n.getObjectValue(SearchGetResponseInvoice::createFromDiscriminatorValue)); });
        deserializerMap.put("meter", (n) -> { this.setMeter(n.getObjectValue(SearchGetResponseMeter::createFromDiscriminatorValue)); });
        deserializerMap.put("nfcTag", (n) -> { this.setNfcTag(n.getObjectValue(SearchGetResponseNfcTag::createFromDiscriminatorValue)); });
        deserializerMap.put("occupation", (n) -> { this.setOccupation(n.getObjectValue(SearchGetResponseOccupation::createFromDiscriminatorValue)); });
        deserializerMap.put("paymentReport", (n) -> { this.setPaymentReport(n.getObjectValue(SearchGetResponsePaymentReport::createFromDiscriminatorValue)); });
        deserializerMap.put("reservation", (n) -> { this.setReservation(n.getObjectValue(SearchGetResponseReservation::createFromDiscriminatorValue)); });
        deserializerMap.put("task", (n) -> { this.setTask(n.getObjectValue(SearchGetResponseTask::createFromDiscriminatorValue)); });
        deserializerMap.put("terrain", (n) -> { this.setTerrain(n.getObjectValue(SearchGetResponseTerrain::createFromDiscriminatorValue)); });
        deserializerMap.put("voipcall", (n) -> { this.setVoipcall(n.getObjectValue(SearchGetResponseVoipcall::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the invoice property value. The invoice property
     * @return a {@link SearchGetResponseInvoice}
     */
    @jakarta.annotation.Nullable
    public SearchGetResponseInvoice getInvoice() {
        return this.invoice;
    }
    /**
     * Gets the meter property value. The meter property
     * @return a {@link SearchGetResponseMeter}
     */
    @jakarta.annotation.Nullable
    public SearchGetResponseMeter getMeter() {
        return this.meter;
    }
    /**
     * Gets the nfcTag property value. The nfcTag property
     * @return a {@link SearchGetResponseNfcTag}
     */
    @jakarta.annotation.Nullable
    public SearchGetResponseNfcTag getNfcTag() {
        return this.nfcTag;
    }
    /**
     * Gets the occupation property value. The occupation property
     * @return a {@link SearchGetResponseOccupation}
     */
    @jakarta.annotation.Nullable
    public SearchGetResponseOccupation getOccupation() {
        return this.occupation;
    }
    /**
     * Gets the paymentReport property value. The paymentReport property
     * @return a {@link SearchGetResponsePaymentReport}
     */
    @jakarta.annotation.Nullable
    public SearchGetResponsePaymentReport getPaymentReport() {
        return this.paymentReport;
    }
    /**
     * Gets the reservation property value. The reservation property
     * @return a {@link SearchGetResponseReservation}
     */
    @jakarta.annotation.Nullable
    public SearchGetResponseReservation getReservation() {
        return this.reservation;
    }
    /**
     * Gets the task property value. The task property
     * @return a {@link SearchGetResponseTask}
     */
    @jakarta.annotation.Nullable
    public SearchGetResponseTask getTask() {
        return this.task;
    }
    /**
     * Gets the terrain property value. The terrain property
     * @return a {@link SearchGetResponseTerrain}
     */
    @jakarta.annotation.Nullable
    public SearchGetResponseTerrain getTerrain() {
        return this.terrain;
    }
    /**
     * Gets the voipcall property value. The voipcall property
     * @return a {@link SearchGetResponseVoipcall}
     */
    @jakarta.annotation.Nullable
    public SearchGetResponseVoipcall getVoipcall() {
        return this.voipcall;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("customer", this.getCustomer());
        writer.writeObjectValue("invoice", this.getInvoice());
        writer.writeObjectValue("meter", this.getMeter());
        writer.writeObjectValue("nfcTag", this.getNfcTag());
        writer.writeObjectValue("occupation", this.getOccupation());
        writer.writeObjectValue("paymentReport", this.getPaymentReport());
        writer.writeObjectValue("reservation", this.getReservation());
        writer.writeObjectValue("task", this.getTask());
        writer.writeObjectValue("terrain", this.getTerrain());
        writer.writeObjectValue("voipcall", this.getVoipcall());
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
     * Sets the customer property value. The customer property
     * @param value Value to set for the customer property.
     */
    public void setCustomer(@jakarta.annotation.Nullable final SearchGetResponseCustomer value) {
        this.customer = value;
    }
    /**
     * Sets the invoice property value. The invoice property
     * @param value Value to set for the invoice property.
     */
    public void setInvoice(@jakarta.annotation.Nullable final SearchGetResponseInvoice value) {
        this.invoice = value;
    }
    /**
     * Sets the meter property value. The meter property
     * @param value Value to set for the meter property.
     */
    public void setMeter(@jakarta.annotation.Nullable final SearchGetResponseMeter value) {
        this.meter = value;
    }
    /**
     * Sets the nfcTag property value. The nfcTag property
     * @param value Value to set for the nfcTag property.
     */
    public void setNfcTag(@jakarta.annotation.Nullable final SearchGetResponseNfcTag value) {
        this.nfcTag = value;
    }
    /**
     * Sets the occupation property value. The occupation property
     * @param value Value to set for the occupation property.
     */
    public void setOccupation(@jakarta.annotation.Nullable final SearchGetResponseOccupation value) {
        this.occupation = value;
    }
    /**
     * Sets the paymentReport property value. The paymentReport property
     * @param value Value to set for the paymentReport property.
     */
    public void setPaymentReport(@jakarta.annotation.Nullable final SearchGetResponsePaymentReport value) {
        this.paymentReport = value;
    }
    /**
     * Sets the reservation property value. The reservation property
     * @param value Value to set for the reservation property.
     */
    public void setReservation(@jakarta.annotation.Nullable final SearchGetResponseReservation value) {
        this.reservation = value;
    }
    /**
     * Sets the task property value. The task property
     * @param value Value to set for the task property.
     */
    public void setTask(@jakarta.annotation.Nullable final SearchGetResponseTask value) {
        this.task = value;
    }
    /**
     * Sets the terrain property value. The terrain property
     * @param value Value to set for the terrain property.
     */
    public void setTerrain(@jakarta.annotation.Nullable final SearchGetResponseTerrain value) {
        this.terrain = value;
    }
    /**
     * Sets the voipcall property value. The voipcall property
     * @param value Value to set for the voipcall property.
     */
    public void setVoipcall(@jakarta.annotation.Nullable final SearchGetResponseVoipcall value) {
        this.voipcall = value;
    }
}
