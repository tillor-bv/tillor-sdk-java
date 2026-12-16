package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * Only in the response when the request has `include=bookingPromoCode`.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class EventLogWithRelationsBookingPromoCode implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The amount property
     */
    private Double amount;
    /**
     * The appliesToExtras property
     */
    private Boolean appliesToExtras;
    /**
     * The appliesToTouristTax property
     */
    private Boolean appliesToTouristTax;
    /**
     * The checkInWeekdays property
     */
    private java.util.List<Double> checkInWeekdays;
    /**
     * The code property
     */
    private String code;
    /**
     * The createdAt property
     */
    private OffsetDateTime createdAt;
    /**
     * The description property
     */
    private String description;
    /**
     * The enabled property
     */
    private Boolean enabled;
    /**
     * The firstBookingOnly property
     */
    private Boolean firstBookingOnly;
    /**
     * The id property
     */
    private String id;
    /**
     * The maxNights property
     */
    private Double maxNights;
    /**
     * The maxUses property
     */
    private Double maxUses;
    /**
     * The maxUsesPerCustomer property
     */
    private Double maxUsesPerCustomer;
    /**
     * The minNights property
     */
    private Double minNights;
    /**
     * The percentage property
     */
    private Double percentage;
    /**
     * The stayFrom property
     */
    private OffsetDateTime stayFrom;
    /**
     * The stayTo property
     */
    private OffsetDateTime stayTo;
    /**
     * The updatedAt property
     */
    private OffsetDateTime updatedAt;
    /**
     * The uses property
     */
    private Double uses;
    /**
     * The validFrom property
     */
    private OffsetDateTime validFrom;
    /**
     * The validTo property
     */
    private OffsetDateTime validTo;
    /**
     * Instantiates a new {@link EventLogWithRelationsBookingPromoCode} and sets the default values.
     */
    public EventLogWithRelationsBookingPromoCode() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link EventLogWithRelationsBookingPromoCode}
     */
    @jakarta.annotation.Nonnull
    public static EventLogWithRelationsBookingPromoCode createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new EventLogWithRelationsBookingPromoCode();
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
     * Gets the appliesToExtras property value. The appliesToExtras property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getAppliesToExtras() {
        return this.appliesToExtras;
    }
    /**
     * Gets the appliesToTouristTax property value. The appliesToTouristTax property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getAppliesToTouristTax() {
        return this.appliesToTouristTax;
    }
    /**
     * Gets the checkInWeekdays property value. The checkInWeekdays property
     * @return a {@link java.util.List<Double>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<Double> getCheckInWeekdays() {
        return this.checkInWeekdays;
    }
    /**
     * Gets the code property value. The code property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCode() {
        return this.code;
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
     * Gets the description property value. The description property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getDescription() {
        return this.description;
    }
    /**
     * Gets the enabled property value. The enabled property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getEnabled() {
        return this.enabled;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(21);
        deserializerMap.put("amount", (n) -> { this.setAmount(n.getDoubleValue()); });
        deserializerMap.put("appliesToExtras", (n) -> { this.setAppliesToExtras(n.getBooleanValue()); });
        deserializerMap.put("appliesToTouristTax", (n) -> { this.setAppliesToTouristTax(n.getBooleanValue()); });
        deserializerMap.put("checkInWeekdays", (n) -> { this.setCheckInWeekdays(n.getCollectionOfPrimitiveValues(Double.class)); });
        deserializerMap.put("code", (n) -> { this.setCode(n.getStringValue()); });
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("description", (n) -> { this.setDescription(n.getStringValue()); });
        deserializerMap.put("enabled", (n) -> { this.setEnabled(n.getBooleanValue()); });
        deserializerMap.put("firstBookingOnly", (n) -> { this.setFirstBookingOnly(n.getBooleanValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("maxNights", (n) -> { this.setMaxNights(n.getDoubleValue()); });
        deserializerMap.put("maxUses", (n) -> { this.setMaxUses(n.getDoubleValue()); });
        deserializerMap.put("maxUsesPerCustomer", (n) -> { this.setMaxUsesPerCustomer(n.getDoubleValue()); });
        deserializerMap.put("minNights", (n) -> { this.setMinNights(n.getDoubleValue()); });
        deserializerMap.put("percentage", (n) -> { this.setPercentage(n.getDoubleValue()); });
        deserializerMap.put("stayFrom", (n) -> { this.setStayFrom(n.getOffsetDateTimeValue()); });
        deserializerMap.put("stayTo", (n) -> { this.setStayTo(n.getOffsetDateTimeValue()); });
        deserializerMap.put("updatedAt", (n) -> { this.setUpdatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("uses", (n) -> { this.setUses(n.getDoubleValue()); });
        deserializerMap.put("validFrom", (n) -> { this.setValidFrom(n.getOffsetDateTimeValue()); });
        deserializerMap.put("validTo", (n) -> { this.setValidTo(n.getOffsetDateTimeValue()); });
        return deserializerMap;
    }
    /**
     * Gets the firstBookingOnly property value. The firstBookingOnly property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getFirstBookingOnly() {
        return this.firstBookingOnly;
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
     * Gets the maxNights property value. The maxNights property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getMaxNights() {
        return this.maxNights;
    }
    /**
     * Gets the maxUses property value. The maxUses property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getMaxUses() {
        return this.maxUses;
    }
    /**
     * Gets the maxUsesPerCustomer property value. The maxUsesPerCustomer property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getMaxUsesPerCustomer() {
        return this.maxUsesPerCustomer;
    }
    /**
     * Gets the minNights property value. The minNights property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getMinNights() {
        return this.minNights;
    }
    /**
     * Gets the percentage property value. The percentage property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getPercentage() {
        return this.percentage;
    }
    /**
     * Gets the stayFrom property value. The stayFrom property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getStayFrom() {
        return this.stayFrom;
    }
    /**
     * Gets the stayTo property value. The stayTo property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getStayTo() {
        return this.stayTo;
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
     * Gets the uses property value. The uses property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getUses() {
        return this.uses;
    }
    /**
     * Gets the validFrom property value. The validFrom property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getValidFrom() {
        return this.validFrom;
    }
    /**
     * Gets the validTo property value. The validTo property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getValidTo() {
        return this.validTo;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeDoubleValue("amount", this.getAmount());
        writer.writeBooleanValue("appliesToExtras", this.getAppliesToExtras());
        writer.writeBooleanValue("appliesToTouristTax", this.getAppliesToTouristTax());
        writer.writeCollectionOfPrimitiveValues("checkInWeekdays", this.getCheckInWeekdays());
        writer.writeStringValue("code", this.getCode());
        writer.writeOffsetDateTimeValue("createdAt", this.getCreatedAt());
        writer.writeStringValue("description", this.getDescription());
        writer.writeBooleanValue("enabled", this.getEnabled());
        writer.writeBooleanValue("firstBookingOnly", this.getFirstBookingOnly());
        writer.writeStringValue("id", this.getId());
        writer.writeDoubleValue("maxNights", this.getMaxNights());
        writer.writeDoubleValue("maxUses", this.getMaxUses());
        writer.writeDoubleValue("maxUsesPerCustomer", this.getMaxUsesPerCustomer());
        writer.writeDoubleValue("minNights", this.getMinNights());
        writer.writeDoubleValue("percentage", this.getPercentage());
        writer.writeOffsetDateTimeValue("stayFrom", this.getStayFrom());
        writer.writeOffsetDateTimeValue("stayTo", this.getStayTo());
        writer.writeOffsetDateTimeValue("updatedAt", this.getUpdatedAt());
        writer.writeDoubleValue("uses", this.getUses());
        writer.writeOffsetDateTimeValue("validFrom", this.getValidFrom());
        writer.writeOffsetDateTimeValue("validTo", this.getValidTo());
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
     * Sets the appliesToExtras property value. The appliesToExtras property
     * @param value Value to set for the appliesToExtras property.
     */
    public void setAppliesToExtras(@jakarta.annotation.Nullable final Boolean value) {
        this.appliesToExtras = value;
    }
    /**
     * Sets the appliesToTouristTax property value. The appliesToTouristTax property
     * @param value Value to set for the appliesToTouristTax property.
     */
    public void setAppliesToTouristTax(@jakarta.annotation.Nullable final Boolean value) {
        this.appliesToTouristTax = value;
    }
    /**
     * Sets the checkInWeekdays property value. The checkInWeekdays property
     * @param value Value to set for the checkInWeekdays property.
     */
    public void setCheckInWeekdays(@jakarta.annotation.Nullable final java.util.List<Double> value) {
        this.checkInWeekdays = value;
    }
    /**
     * Sets the code property value. The code property
     * @param value Value to set for the code property.
     */
    public void setCode(@jakarta.annotation.Nullable final String value) {
        this.code = value;
    }
    /**
     * Sets the createdAt property value. The createdAt property
     * @param value Value to set for the createdAt property.
     */
    public void setCreatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.createdAt = value;
    }
    /**
     * Sets the description property value. The description property
     * @param value Value to set for the description property.
     */
    public void setDescription(@jakarta.annotation.Nullable final String value) {
        this.description = value;
    }
    /**
     * Sets the enabled property value. The enabled property
     * @param value Value to set for the enabled property.
     */
    public void setEnabled(@jakarta.annotation.Nullable final Boolean value) {
        this.enabled = value;
    }
    /**
     * Sets the firstBookingOnly property value. The firstBookingOnly property
     * @param value Value to set for the firstBookingOnly property.
     */
    public void setFirstBookingOnly(@jakarta.annotation.Nullable final Boolean value) {
        this.firstBookingOnly = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the maxNights property value. The maxNights property
     * @param value Value to set for the maxNights property.
     */
    public void setMaxNights(@jakarta.annotation.Nullable final Double value) {
        this.maxNights = value;
    }
    /**
     * Sets the maxUses property value. The maxUses property
     * @param value Value to set for the maxUses property.
     */
    public void setMaxUses(@jakarta.annotation.Nullable final Double value) {
        this.maxUses = value;
    }
    /**
     * Sets the maxUsesPerCustomer property value. The maxUsesPerCustomer property
     * @param value Value to set for the maxUsesPerCustomer property.
     */
    public void setMaxUsesPerCustomer(@jakarta.annotation.Nullable final Double value) {
        this.maxUsesPerCustomer = value;
    }
    /**
     * Sets the minNights property value. The minNights property
     * @param value Value to set for the minNights property.
     */
    public void setMinNights(@jakarta.annotation.Nullable final Double value) {
        this.minNights = value;
    }
    /**
     * Sets the percentage property value. The percentage property
     * @param value Value to set for the percentage property.
     */
    public void setPercentage(@jakarta.annotation.Nullable final Double value) {
        this.percentage = value;
    }
    /**
     * Sets the stayFrom property value. The stayFrom property
     * @param value Value to set for the stayFrom property.
     */
    public void setStayFrom(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.stayFrom = value;
    }
    /**
     * Sets the stayTo property value. The stayTo property
     * @param value Value to set for the stayTo property.
     */
    public void setStayTo(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.stayTo = value;
    }
    /**
     * Sets the updatedAt property value. The updatedAt property
     * @param value Value to set for the updatedAt property.
     */
    public void setUpdatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.updatedAt = value;
    }
    /**
     * Sets the uses property value. The uses property
     * @param value Value to set for the uses property.
     */
    public void setUses(@jakarta.annotation.Nullable final Double value) {
        this.uses = value;
    }
    /**
     * Sets the validFrom property value. The validFrom property
     * @param value Value to set for the validFrom property.
     */
    public void setValidFrom(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.validFrom = value;
    }
    /**
     * Sets the validTo property value. The validTo property
     * @param value Value to set for the validTo property.
     */
    public void setValidTo(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.validTo = value;
    }
}
