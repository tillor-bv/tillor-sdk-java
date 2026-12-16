package eu.tillor.sdk.generated.orgs.item.paymentreports.item.navigation;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class NavigationGetResponsePreviousPaymentReport implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The displayId property
     */
    private String displayId;
    /**
     * The id property
     */
    private String id;
    /**
     * The paymentCount property
     */
    private Double paymentCount;
    /**
     * The reportDate property
     */
    private OffsetDateTime reportDate;
    /**
     * Instantiates a new {@link NavigationGetResponsePreviousPaymentReport} and sets the default values.
     */
    public NavigationGetResponsePreviousPaymentReport() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link NavigationGetResponsePreviousPaymentReport}
     */
    @jakarta.annotation.Nonnull
    public static NavigationGetResponsePreviousPaymentReport createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new NavigationGetResponsePreviousPaymentReport();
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(4);
        deserializerMap.put("displayId", (n) -> { this.setDisplayId(n.getStringValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("paymentCount", (n) -> { this.setPaymentCount(n.getDoubleValue()); });
        deserializerMap.put("reportDate", (n) -> { this.setReportDate(n.getOffsetDateTimeValue()); });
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
     * Gets the paymentCount property value. The paymentCount property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getPaymentCount() {
        return this.paymentCount;
    }
    /**
     * Gets the reportDate property value. The reportDate property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getReportDate() {
        return this.reportDate;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("displayId", this.getDisplayId());
        writer.writeStringValue("id", this.getId());
        writer.writeDoubleValue("paymentCount", this.getPaymentCount());
        writer.writeOffsetDateTimeValue("reportDate", this.getReportDate());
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
     * Sets the paymentCount property value. The paymentCount property
     * @param value Value to set for the paymentCount property.
     */
    public void setPaymentCount(@jakarta.annotation.Nullable final Double value) {
        this.paymentCount = value;
    }
    /**
     * Sets the reportDate property value. The reportDate property
     * @param value Value to set for the reportDate property.
     */
    public void setReportDate(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.reportDate = value;
    }
}
