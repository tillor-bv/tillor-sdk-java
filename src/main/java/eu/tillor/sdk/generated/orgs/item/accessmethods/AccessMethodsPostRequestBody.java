package eu.tillor.sdk.generated.orgs.item.accessmethods;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class AccessMethodsPostRequestBody implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The autoConvertToLpr property
     */
    private Boolean autoConvertToLpr;
    /**
     * The brand property
     */
    private String brand;
    /**
     * The color property
     */
    private String color;
    /**
     * The comments property
     */
    private String comments;
    /**
     * The customerId property
     */
    private String customerId;
    /**
     * The customFields property
     */
    private AccessMethodsPostRequestBodyCustomFields customFields;
    /**
     * The doNotAutoExtend property
     */
    private Boolean doNotAutoExtend;
    /**
     * The model property
     */
    private String model;
    /**
     * The periodFrom property
     */
    private OffsetDateTime periodFrom;
    /**
     * The periodTo property
     */
    private OffsetDateTime periodTo;
    /**
     * The printThermalOnCreate property
     */
    private Boolean printThermalOnCreate;
    /**
     * The quantity property
     */
    private Integer quantity;
    /**
     * The reservationId property
     */
    private String reservationId;
    /**
     * The status property
     */
    private AccessMethodsPostRequestBodyStatus status;
    /**
     * The type property
     */
    private AccessMethodsPostRequestBodyType type;
    /**
     * The value property
     */
    private String value;
    /**
     * Instantiates a new {@link AccessMethodsPostRequestBody} and sets the default values.
     */
    public AccessMethodsPostRequestBody() {
        this.setAdditionalData(new HashMap<>());
        this.setAutoConvertToLpr(false);
        this.setDoNotAutoExtend(false);
        this.setPrintThermalOnCreate(false);
        this.setQuantity(1);
        this.setStatus(AccessMethodsPostRequestBodyStatus.forValue("ACTIVE"));
        this.setType(AccessMethodsPostRequestBodyType.forValue("LPR"));
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link AccessMethodsPostRequestBody}
     */
    @jakarta.annotation.Nonnull
    public static AccessMethodsPostRequestBody createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new AccessMethodsPostRequestBody();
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
     * Gets the autoConvertToLpr property value. The autoConvertToLpr property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getAutoConvertToLpr() {
        return this.autoConvertToLpr;
    }
    /**
     * Gets the brand property value. The brand property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getBrand() {
        return this.brand;
    }
    /**
     * Gets the color property value. The color property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getColor() {
        return this.color;
    }
    /**
     * Gets the comments property value. The comments property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getComments() {
        return this.comments;
    }
    /**
     * Gets the customerId property value. The customerId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCustomerId() {
        return this.customerId;
    }
    /**
     * Gets the customFields property value. The customFields property
     * @return a {@link AccessMethodsPostRequestBodyCustomFields}
     */
    @jakarta.annotation.Nullable
    public AccessMethodsPostRequestBodyCustomFields getCustomFields() {
        return this.customFields;
    }
    /**
     * Gets the doNotAutoExtend property value. The doNotAutoExtend property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getDoNotAutoExtend() {
        return this.doNotAutoExtend;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(16);
        deserializerMap.put("autoConvertToLpr", (n) -> { this.setAutoConvertToLpr(n.getBooleanValue()); });
        deserializerMap.put("brand", (n) -> { this.setBrand(n.getStringValue()); });
        deserializerMap.put("color", (n) -> { this.setColor(n.getStringValue()); });
        deserializerMap.put("comments", (n) -> { this.setComments(n.getStringValue()); });
        deserializerMap.put("customFields", (n) -> { this.setCustomFields(n.getObjectValue(AccessMethodsPostRequestBodyCustomFields::createFromDiscriminatorValue)); });
        deserializerMap.put("customerId", (n) -> { this.setCustomerId(n.getStringValue()); });
        deserializerMap.put("doNotAutoExtend", (n) -> { this.setDoNotAutoExtend(n.getBooleanValue()); });
        deserializerMap.put("model", (n) -> { this.setModel(n.getStringValue()); });
        deserializerMap.put("periodFrom", (n) -> { this.setPeriodFrom(n.getOffsetDateTimeValue()); });
        deserializerMap.put("periodTo", (n) -> { this.setPeriodTo(n.getOffsetDateTimeValue()); });
        deserializerMap.put("printThermalOnCreate", (n) -> { this.setPrintThermalOnCreate(n.getBooleanValue()); });
        deserializerMap.put("quantity", (n) -> { this.setQuantity(n.getIntegerValue()); });
        deserializerMap.put("reservationId", (n) -> { this.setReservationId(n.getStringValue()); });
        deserializerMap.put("status", (n) -> { this.setStatus(n.getEnumValue(AccessMethodsPostRequestBodyStatus::forValue)); });
        deserializerMap.put("type", (n) -> { this.setType(n.getEnumValue(AccessMethodsPostRequestBodyType::forValue)); });
        deserializerMap.put("value", (n) -> { this.setValue(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the model property value. The model property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getModel() {
        return this.model;
    }
    /**
     * Gets the periodFrom property value. The periodFrom property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getPeriodFrom() {
        return this.periodFrom;
    }
    /**
     * Gets the periodTo property value. The periodTo property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getPeriodTo() {
        return this.periodTo;
    }
    /**
     * Gets the printThermalOnCreate property value. The printThermalOnCreate property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getPrintThermalOnCreate() {
        return this.printThermalOnCreate;
    }
    /**
     * Gets the quantity property value. The quantity property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getQuantity() {
        return this.quantity;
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
     * Gets the status property value. The status property
     * @return a {@link AccessMethodsPostRequestBodyStatus}
     */
    @jakarta.annotation.Nullable
    public AccessMethodsPostRequestBodyStatus getStatus() {
        return this.status;
    }
    /**
     * Gets the type property value. The type property
     * @return a {@link AccessMethodsPostRequestBodyType}
     */
    @jakarta.annotation.Nullable
    public AccessMethodsPostRequestBodyType getType() {
        return this.type;
    }
    /**
     * Gets the value property value. The value property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getValue() {
        return this.value;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeBooleanValue("autoConvertToLpr", this.getAutoConvertToLpr());
        writer.writeStringValue("brand", this.getBrand());
        writer.writeStringValue("color", this.getColor());
        writer.writeStringValue("comments", this.getComments());
        writer.writeStringValue("customerId", this.getCustomerId());
        writer.writeObjectValue("customFields", this.getCustomFields());
        writer.writeBooleanValue("doNotAutoExtend", this.getDoNotAutoExtend());
        writer.writeStringValue("model", this.getModel());
        writer.writeOffsetDateTimeValue("periodFrom", this.getPeriodFrom());
        writer.writeOffsetDateTimeValue("periodTo", this.getPeriodTo());
        writer.writeBooleanValue("printThermalOnCreate", this.getPrintThermalOnCreate());
        writer.writeIntegerValue("quantity", this.getQuantity());
        writer.writeStringValue("reservationId", this.getReservationId());
        writer.writeEnumValue("status", this.getStatus());
        writer.writeEnumValue("type", this.getType());
        writer.writeStringValue("value", this.getValue());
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
     * Sets the autoConvertToLpr property value. The autoConvertToLpr property
     * @param value Value to set for the autoConvertToLpr property.
     */
    public void setAutoConvertToLpr(@jakarta.annotation.Nullable final Boolean value) {
        this.autoConvertToLpr = value;
    }
    /**
     * Sets the brand property value. The brand property
     * @param value Value to set for the brand property.
     */
    public void setBrand(@jakarta.annotation.Nullable final String value) {
        this.brand = value;
    }
    /**
     * Sets the color property value. The color property
     * @param value Value to set for the color property.
     */
    public void setColor(@jakarta.annotation.Nullable final String value) {
        this.color = value;
    }
    /**
     * Sets the comments property value. The comments property
     * @param value Value to set for the comments property.
     */
    public void setComments(@jakarta.annotation.Nullable final String value) {
        this.comments = value;
    }
    /**
     * Sets the customerId property value. The customerId property
     * @param value Value to set for the customerId property.
     */
    public void setCustomerId(@jakarta.annotation.Nullable final String value) {
        this.customerId = value;
    }
    /**
     * Sets the customFields property value. The customFields property
     * @param value Value to set for the customFields property.
     */
    public void setCustomFields(@jakarta.annotation.Nullable final AccessMethodsPostRequestBodyCustomFields value) {
        this.customFields = value;
    }
    /**
     * Sets the doNotAutoExtend property value. The doNotAutoExtend property
     * @param value Value to set for the doNotAutoExtend property.
     */
    public void setDoNotAutoExtend(@jakarta.annotation.Nullable final Boolean value) {
        this.doNotAutoExtend = value;
    }
    /**
     * Sets the model property value. The model property
     * @param value Value to set for the model property.
     */
    public void setModel(@jakarta.annotation.Nullable final String value) {
        this.model = value;
    }
    /**
     * Sets the periodFrom property value. The periodFrom property
     * @param value Value to set for the periodFrom property.
     */
    public void setPeriodFrom(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.periodFrom = value;
    }
    /**
     * Sets the periodTo property value. The periodTo property
     * @param value Value to set for the periodTo property.
     */
    public void setPeriodTo(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.periodTo = value;
    }
    /**
     * Sets the printThermalOnCreate property value. The printThermalOnCreate property
     * @param value Value to set for the printThermalOnCreate property.
     */
    public void setPrintThermalOnCreate(@jakarta.annotation.Nullable final Boolean value) {
        this.printThermalOnCreate = value;
    }
    /**
     * Sets the quantity property value. The quantity property
     * @param value Value to set for the quantity property.
     */
    public void setQuantity(@jakarta.annotation.Nullable final Integer value) {
        this.quantity = value;
    }
    /**
     * Sets the reservationId property value. The reservationId property
     * @param value Value to set for the reservationId property.
     */
    public void setReservationId(@jakarta.annotation.Nullable final String value) {
        this.reservationId = value;
    }
    /**
     * Sets the status property value. The status property
     * @param value Value to set for the status property.
     */
    public void setStatus(@jakarta.annotation.Nullable final AccessMethodsPostRequestBodyStatus value) {
        this.status = value;
    }
    /**
     * Sets the type property value. The type property
     * @param value Value to set for the type property.
     */
    public void setType(@jakarta.annotation.Nullable final AccessMethodsPostRequestBodyType value) {
        this.type = value;
    }
    /**
     * Sets the value property value. The value property
     * @param value Value to set for the value property.
     */
    public void setValue(@jakarta.annotation.Nullable final String value) {
        this.value = value;
    }
}
