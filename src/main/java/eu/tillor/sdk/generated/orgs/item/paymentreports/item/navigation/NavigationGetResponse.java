package eu.tillor.sdk.generated.orgs.item.paymentreports.item.navigation;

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
     * The nextPaymentReport property
     */
    private NavigationGetResponseNextPaymentReport nextPaymentReport;
    /**
     * The previousPaymentReport property
     */
    private NavigationGetResponsePreviousPaymentReport previousPaymentReport;
    /**
     * The totalPaymentReports property
     */
    private Double totalPaymentReports;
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
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(4);
        deserializerMap.put("currentIndex", (n) -> { this.setCurrentIndex(n.getDoubleValue()); });
        deserializerMap.put("nextPaymentReport", (n) -> { this.setNextPaymentReport(n.getObjectValue(NavigationGetResponseNextPaymentReport::createFromDiscriminatorValue)); });
        deserializerMap.put("previousPaymentReport", (n) -> { this.setPreviousPaymentReport(n.getObjectValue(NavigationGetResponsePreviousPaymentReport::createFromDiscriminatorValue)); });
        deserializerMap.put("totalPaymentReports", (n) -> { this.setTotalPaymentReports(n.getDoubleValue()); });
        return deserializerMap;
    }
    /**
     * Gets the nextPaymentReport property value. The nextPaymentReport property
     * @return a {@link NavigationGetResponseNextPaymentReport}
     */
    @jakarta.annotation.Nullable
    public NavigationGetResponseNextPaymentReport getNextPaymentReport() {
        return this.nextPaymentReport;
    }
    /**
     * Gets the previousPaymentReport property value. The previousPaymentReport property
     * @return a {@link NavigationGetResponsePreviousPaymentReport}
     */
    @jakarta.annotation.Nullable
    public NavigationGetResponsePreviousPaymentReport getPreviousPaymentReport() {
        return this.previousPaymentReport;
    }
    /**
     * Gets the totalPaymentReports property value. The totalPaymentReports property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getTotalPaymentReports() {
        return this.totalPaymentReports;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeDoubleValue("currentIndex", this.getCurrentIndex());
        writer.writeObjectValue("nextPaymentReport", this.getNextPaymentReport());
        writer.writeObjectValue("previousPaymentReport", this.getPreviousPaymentReport());
        writer.writeDoubleValue("totalPaymentReports", this.getTotalPaymentReports());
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
     * Sets the nextPaymentReport property value. The nextPaymentReport property
     * @param value Value to set for the nextPaymentReport property.
     */
    public void setNextPaymentReport(@jakarta.annotation.Nullable final NavigationGetResponseNextPaymentReport value) {
        this.nextPaymentReport = value;
    }
    /**
     * Sets the previousPaymentReport property value. The previousPaymentReport property
     * @param value Value to set for the previousPaymentReport property.
     */
    public void setPreviousPaymentReport(@jakarta.annotation.Nullable final NavigationGetResponsePreviousPaymentReport value) {
        this.previousPaymentReport = value;
    }
    /**
     * Sets the totalPaymentReports property value. The totalPaymentReports property
     * @param value Value to set for the totalPaymentReports property.
     */
    public void setTotalPaymentReports(@jakarta.annotation.Nullable final Double value) {
        this.totalPaymentReports = value;
    }
}
