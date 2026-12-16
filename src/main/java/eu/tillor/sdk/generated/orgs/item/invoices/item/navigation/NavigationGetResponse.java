package eu.tillor.sdk.generated.orgs.item.invoices.item.navigation;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class NavigationGetResponse implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The currentIndex property
     */
    private Double currentIndex;
    /**
     * The currentInvoice property
     */
    private NavigationGetResponseCurrentInvoice currentInvoice;
    /**
     * The nextInvoice property
     */
    private NavigationGetResponseNextInvoice nextInvoice;
    /**
     * The previousInvoice property
     */
    private NavigationGetResponsePreviousInvoice previousInvoice;
    /**
     * The totalInvoices property
     */
    private Double totalInvoices;
    /**
     * Instantiates a new {@link NavigationGetResponse} and sets the default values.
     */
    public NavigationGetResponse() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link NavigationGetResponse}
     */
    @jakarta.annotation.Nonnull
    public static NavigationGetResponse createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new NavigationGetResponse();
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
     * Gets the currentIndex property value. The currentIndex property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getCurrentIndex() {
        return this.currentIndex;
    }
    /**
     * Gets the currentInvoice property value. The currentInvoice property
     * @return a {@link NavigationGetResponseCurrentInvoice}
     */
    @jakarta.annotation.Nullable
    public NavigationGetResponseCurrentInvoice getCurrentInvoice() {
        return this.currentInvoice;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(5);
        deserializerMap.put("currentIndex", (n) -> { this.setCurrentIndex(n.getDoubleValue()); });
        deserializerMap.put("currentInvoice", (n) -> { this.setCurrentInvoice(n.getObjectValue(NavigationGetResponseCurrentInvoice::createFromDiscriminatorValue)); });
        deserializerMap.put("nextInvoice", (n) -> { this.setNextInvoice(n.getObjectValue(NavigationGetResponseNextInvoice::createFromDiscriminatorValue)); });
        deserializerMap.put("previousInvoice", (n) -> { this.setPreviousInvoice(n.getObjectValue(NavigationGetResponsePreviousInvoice::createFromDiscriminatorValue)); });
        deserializerMap.put("totalInvoices", (n) -> { this.setTotalInvoices(n.getDoubleValue()); });
        return deserializerMap;
    }
    /**
     * Gets the nextInvoice property value. The nextInvoice property
     * @return a {@link NavigationGetResponseNextInvoice}
     */
    @jakarta.annotation.Nullable
    public NavigationGetResponseNextInvoice getNextInvoice() {
        return this.nextInvoice;
    }
    /**
     * Gets the previousInvoice property value. The previousInvoice property
     * @return a {@link NavigationGetResponsePreviousInvoice}
     */
    @jakarta.annotation.Nullable
    public NavigationGetResponsePreviousInvoice getPreviousInvoice() {
        return this.previousInvoice;
    }
    /**
     * Gets the totalInvoices property value. The totalInvoices property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getTotalInvoices() {
        return this.totalInvoices;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeDoubleValue("currentIndex", this.getCurrentIndex());
        writer.writeObjectValue("currentInvoice", this.getCurrentInvoice());
        writer.writeObjectValue("nextInvoice", this.getNextInvoice());
        writer.writeObjectValue("previousInvoice", this.getPreviousInvoice());
        writer.writeDoubleValue("totalInvoices", this.getTotalInvoices());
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
     * Sets the currentIndex property value. The currentIndex property
     * @param value Value to set for the currentIndex property.
     */
    public void setCurrentIndex(@jakarta.annotation.Nullable final Double value) {
        this.currentIndex = value;
    }
    /**
     * Sets the currentInvoice property value. The currentInvoice property
     * @param value Value to set for the currentInvoice property.
     */
    public void setCurrentInvoice(@jakarta.annotation.Nullable final NavigationGetResponseCurrentInvoice value) {
        this.currentInvoice = value;
    }
    /**
     * Sets the nextInvoice property value. The nextInvoice property
     * @param value Value to set for the nextInvoice property.
     */
    public void setNextInvoice(@jakarta.annotation.Nullable final NavigationGetResponseNextInvoice value) {
        this.nextInvoice = value;
    }
    /**
     * Sets the previousInvoice property value. The previousInvoice property
     * @param value Value to set for the previousInvoice property.
     */
    public void setPreviousInvoice(@jakarta.annotation.Nullable final NavigationGetResponsePreviousInvoice value) {
        this.previousInvoice = value;
    }
    /**
     * Sets the totalInvoices property value. The totalInvoices property
     * @param value Value to set for the totalInvoices property.
     */
    public void setTotalInvoices(@jakarta.annotation.Nullable final Double value) {
        this.totalInvoices = value;
    }
}
