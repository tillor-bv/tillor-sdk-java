package eu.tillor.sdk.generated.orgs.item.customers.item.invoices.extendoccupationcreditsources;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class ExtendOccupationCreditSourcesBillingPeriod implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The anchorDay property
     */
    private Integer anchorDay;
    /**
     * The monthCount property
     */
    private Integer monthCount;
    /**
     * The startMonth property
     */
    private Integer startMonth;
    /**
     * Instantiates a new {@link ExtendOccupationCreditSourcesBillingPeriod} and sets the default values.
     */
    public ExtendOccupationCreditSourcesBillingPeriod() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link ExtendOccupationCreditSourcesBillingPeriod}
     */
    @jakarta.annotation.Nonnull
    public static ExtendOccupationCreditSourcesBillingPeriod createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new ExtendOccupationCreditSourcesBillingPeriod();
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
     * Gets the anchorDay property value. The anchorDay property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getAnchorDay() {
        return this.anchorDay;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(3);
        deserializerMap.put("anchorDay", (n) -> { this.setAnchorDay(n.getIntegerValue()); });
        deserializerMap.put("monthCount", (n) -> { this.setMonthCount(n.getIntegerValue()); });
        deserializerMap.put("startMonth", (n) -> { this.setStartMonth(n.getIntegerValue()); });
        return deserializerMap;
    }
    /**
     * Gets the monthCount property value. The monthCount property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getMonthCount() {
        return this.monthCount;
    }
    /**
     * Gets the startMonth property value. The startMonth property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getStartMonth() {
        return this.startMonth;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeIntegerValue("anchorDay", this.getAnchorDay());
        writer.writeIntegerValue("monthCount", this.getMonthCount());
        writer.writeIntegerValue("startMonth", this.getStartMonth());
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
     * Sets the anchorDay property value. The anchorDay property
     * @param value Value to set for the anchorDay property.
     */
    public void setAnchorDay(@jakarta.annotation.Nullable final Integer value) {
        this.anchorDay = value;
    }
    /**
     * Sets the monthCount property value. The monthCount property
     * @param value Value to set for the monthCount property.
     */
    public void setMonthCount(@jakarta.annotation.Nullable final Integer value) {
        this.monthCount = value;
    }
    /**
     * Sets the startMonth property value. The startMonth property
     * @param value Value to set for the startMonth property.
     */
    public void setStartMonth(@jakarta.annotation.Nullable final Integer value) {
        this.startMonth = value;
    }
}
