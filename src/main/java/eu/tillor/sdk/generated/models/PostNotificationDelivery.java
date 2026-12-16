package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class PostNotificationDelivery implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The createdAt property
     */
    private OffsetDateTime createdAt;
    /**
     * The documentFilename property
     */
    private String documentFilename;
    /**
     * The errorMessage property
     */
    private String errorMessage;
    /**
     * The externalId property
     */
    private String externalId;
    /**
     * The id property
     */
    private String id;
    /**
     * The lastTrackingEvent property
     */
    private String lastTrackingEvent;
    /**
     * The lastTrackingEventAt property
     */
    private OffsetDateTime lastTrackingEventAt;
    /**
     * The notificationDeliveryId property
     */
    private String notificationDeliveryId;
    /**
     * The pdfFolder property
     */
    private String pdfFolder;
    /**
     * The pdfKey property
     */
    private String pdfKey;
    /**
     * The postageCost property
     */
    private Double postageCost;
    /**
     * The postageCostCurrency property
     */
    private String postageCostCurrency;
    /**
     * The recipientName property
     */
    private String recipientName;
    /**
     * The registeredExtraCost property
     */
    private Double registeredExtraCost;
    /**
     * The registeredExtraCostCurrency property
     */
    private String registeredExtraCostCurrency;
    /**
     * The registeredWithReceipt property
     */
    private Boolean registeredWithReceipt;
    /**
     * The sentAt property
     */
    private OffsetDateTime sentAt;
    /**
     * The status property
     */
    private PostNotificationDeliveryStatus status;
    /**
     * The to property
     */
    private String to;
    /**
     * The trackingStatus property
     */
    private PostNotificationDeliveryTrackingStatus trackingStatus;
    /**
     * The updatedAt property
     */
    private OffsetDateTime updatedAt;
    /**
     * Instantiates a new {@link PostNotificationDelivery} and sets the default values.
     */
    public PostNotificationDelivery() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link PostNotificationDelivery}
     */
    @jakarta.annotation.Nonnull
    public static PostNotificationDelivery createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new PostNotificationDelivery();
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
     * Gets the createdAt property value. The createdAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getCreatedAt() {
        return this.createdAt;
    }
    /**
     * Gets the documentFilename property value. The documentFilename property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getDocumentFilename() {
        return this.documentFilename;
    }
    /**
     * Gets the errorMessage property value. The errorMessage property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getErrorMessage() {
        return this.errorMessage;
    }
    /**
     * Gets the externalId property value. The externalId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getExternalId() {
        return this.externalId;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(21);
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("documentFilename", (n) -> { this.setDocumentFilename(n.getStringValue()); });
        deserializerMap.put("errorMessage", (n) -> { this.setErrorMessage(n.getStringValue()); });
        deserializerMap.put("externalId", (n) -> { this.setExternalId(n.getStringValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("lastTrackingEvent", (n) -> { this.setLastTrackingEvent(n.getStringValue()); });
        deserializerMap.put("lastTrackingEventAt", (n) -> { this.setLastTrackingEventAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("notificationDeliveryId", (n) -> { this.setNotificationDeliveryId(n.getStringValue()); });
        deserializerMap.put("pdfFolder", (n) -> { this.setPdfFolder(n.getStringValue()); });
        deserializerMap.put("pdfKey", (n) -> { this.setPdfKey(n.getStringValue()); });
        deserializerMap.put("postageCost", (n) -> { this.setPostageCost(n.getDoubleValue()); });
        deserializerMap.put("postageCostCurrency", (n) -> { this.setPostageCostCurrency(n.getStringValue()); });
        deserializerMap.put("recipientName", (n) -> { this.setRecipientName(n.getStringValue()); });
        deserializerMap.put("registeredExtraCost", (n) -> { this.setRegisteredExtraCost(n.getDoubleValue()); });
        deserializerMap.put("registeredExtraCostCurrency", (n) -> { this.setRegisteredExtraCostCurrency(n.getStringValue()); });
        deserializerMap.put("registeredWithReceipt", (n) -> { this.setRegisteredWithReceipt(n.getBooleanValue()); });
        deserializerMap.put("sentAt", (n) -> { this.setSentAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("status", (n) -> { this.setStatus(n.getEnumValue(PostNotificationDeliveryStatus::forValue)); });
        deserializerMap.put("to", (n) -> { this.setTo(n.getStringValue()); });
        deserializerMap.put("trackingStatus", (n) -> { this.setTrackingStatus(n.getEnumValue(PostNotificationDeliveryTrackingStatus::forValue)); });
        deserializerMap.put("updatedAt", (n) -> { this.setUpdatedAt(n.getOffsetDateTimeValue()); });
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
     * Gets the lastTrackingEvent property value. The lastTrackingEvent property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getLastTrackingEvent() {
        return this.lastTrackingEvent;
    }
    /**
     * Gets the lastTrackingEventAt property value. The lastTrackingEventAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getLastTrackingEventAt() {
        return this.lastTrackingEventAt;
    }
    /**
     * Gets the notificationDeliveryId property value. The notificationDeliveryId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getNotificationDeliveryId() {
        return this.notificationDeliveryId;
    }
    /**
     * Gets the pdfFolder property value. The pdfFolder property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getPdfFolder() {
        return this.pdfFolder;
    }
    /**
     * Gets the pdfKey property value. The pdfKey property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getPdfKey() {
        return this.pdfKey;
    }
    /**
     * Gets the postageCost property value. The postageCost property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getPostageCost() {
        return this.postageCost;
    }
    /**
     * Gets the postageCostCurrency property value. The postageCostCurrency property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getPostageCostCurrency() {
        return this.postageCostCurrency;
    }
    /**
     * Gets the recipientName property value. The recipientName property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getRecipientName() {
        return this.recipientName;
    }
    /**
     * Gets the registeredExtraCost property value. The registeredExtraCost property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getRegisteredExtraCost() {
        return this.registeredExtraCost;
    }
    /**
     * Gets the registeredExtraCostCurrency property value. The registeredExtraCostCurrency property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getRegisteredExtraCostCurrency() {
        return this.registeredExtraCostCurrency;
    }
    /**
     * Gets the registeredWithReceipt property value. The registeredWithReceipt property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getRegisteredWithReceipt() {
        return this.registeredWithReceipt;
    }
    /**
     * Gets the sentAt property value. The sentAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getSentAt() {
        return this.sentAt;
    }
    /**
     * Gets the status property value. The status property
     * @return a {@link PostNotificationDeliveryStatus}
     */
    @jakarta.annotation.Nullable
    public PostNotificationDeliveryStatus getStatus() {
        return this.status;
    }
    /**
     * Gets the to property value. The to property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getTo() {
        return this.to;
    }
    /**
     * Gets the trackingStatus property value. The trackingStatus property
     * @return a {@link PostNotificationDeliveryTrackingStatus}
     */
    @jakarta.annotation.Nullable
    public PostNotificationDeliveryTrackingStatus getTrackingStatus() {
        return this.trackingStatus;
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
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeOffsetDateTimeValue("createdAt", this.getCreatedAt());
        writer.writeStringValue("documentFilename", this.getDocumentFilename());
        writer.writeStringValue("errorMessage", this.getErrorMessage());
        writer.writeStringValue("externalId", this.getExternalId());
        writer.writeStringValue("id", this.getId());
        writer.writeStringValue("lastTrackingEvent", this.getLastTrackingEvent());
        writer.writeOffsetDateTimeValue("lastTrackingEventAt", this.getLastTrackingEventAt());
        writer.writeStringValue("notificationDeliveryId", this.getNotificationDeliveryId());
        writer.writeStringValue("pdfFolder", this.getPdfFolder());
        writer.writeStringValue("pdfKey", this.getPdfKey());
        writer.writeDoubleValue("postageCost", this.getPostageCost());
        writer.writeStringValue("postageCostCurrency", this.getPostageCostCurrency());
        writer.writeStringValue("recipientName", this.getRecipientName());
        writer.writeDoubleValue("registeredExtraCost", this.getRegisteredExtraCost());
        writer.writeStringValue("registeredExtraCostCurrency", this.getRegisteredExtraCostCurrency());
        writer.writeBooleanValue("registeredWithReceipt", this.getRegisteredWithReceipt());
        writer.writeOffsetDateTimeValue("sentAt", this.getSentAt());
        writer.writeEnumValue("status", this.getStatus());
        writer.writeStringValue("to", this.getTo());
        writer.writeEnumValue("trackingStatus", this.getTrackingStatus());
        writer.writeOffsetDateTimeValue("updatedAt", this.getUpdatedAt());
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
     * Sets the createdAt property value. The createdAt property
     * @param value Value to set for the createdAt property.
     */
    public void setCreatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.createdAt = value;
    }
    /**
     * Sets the documentFilename property value. The documentFilename property
     * @param value Value to set for the documentFilename property.
     */
    public void setDocumentFilename(@jakarta.annotation.Nullable final String value) {
        this.documentFilename = value;
    }
    /**
     * Sets the errorMessage property value. The errorMessage property
     * @param value Value to set for the errorMessage property.
     */
    public void setErrorMessage(@jakarta.annotation.Nullable final String value) {
        this.errorMessage = value;
    }
    /**
     * Sets the externalId property value. The externalId property
     * @param value Value to set for the externalId property.
     */
    public void setExternalId(@jakarta.annotation.Nullable final String value) {
        this.externalId = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the lastTrackingEvent property value. The lastTrackingEvent property
     * @param value Value to set for the lastTrackingEvent property.
     */
    public void setLastTrackingEvent(@jakarta.annotation.Nullable final String value) {
        this.lastTrackingEvent = value;
    }
    /**
     * Sets the lastTrackingEventAt property value. The lastTrackingEventAt property
     * @param value Value to set for the lastTrackingEventAt property.
     */
    public void setLastTrackingEventAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.lastTrackingEventAt = value;
    }
    /**
     * Sets the notificationDeliveryId property value. The notificationDeliveryId property
     * @param value Value to set for the notificationDeliveryId property.
     */
    public void setNotificationDeliveryId(@jakarta.annotation.Nullable final String value) {
        this.notificationDeliveryId = value;
    }
    /**
     * Sets the pdfFolder property value. The pdfFolder property
     * @param value Value to set for the pdfFolder property.
     */
    public void setPdfFolder(@jakarta.annotation.Nullable final String value) {
        this.pdfFolder = value;
    }
    /**
     * Sets the pdfKey property value. The pdfKey property
     * @param value Value to set for the pdfKey property.
     */
    public void setPdfKey(@jakarta.annotation.Nullable final String value) {
        this.pdfKey = value;
    }
    /**
     * Sets the postageCost property value. The postageCost property
     * @param value Value to set for the postageCost property.
     */
    public void setPostageCost(@jakarta.annotation.Nullable final Double value) {
        this.postageCost = value;
    }
    /**
     * Sets the postageCostCurrency property value. The postageCostCurrency property
     * @param value Value to set for the postageCostCurrency property.
     */
    public void setPostageCostCurrency(@jakarta.annotation.Nullable final String value) {
        this.postageCostCurrency = value;
    }
    /**
     * Sets the recipientName property value. The recipientName property
     * @param value Value to set for the recipientName property.
     */
    public void setRecipientName(@jakarta.annotation.Nullable final String value) {
        this.recipientName = value;
    }
    /**
     * Sets the registeredExtraCost property value. The registeredExtraCost property
     * @param value Value to set for the registeredExtraCost property.
     */
    public void setRegisteredExtraCost(@jakarta.annotation.Nullable final Double value) {
        this.registeredExtraCost = value;
    }
    /**
     * Sets the registeredExtraCostCurrency property value. The registeredExtraCostCurrency property
     * @param value Value to set for the registeredExtraCostCurrency property.
     */
    public void setRegisteredExtraCostCurrency(@jakarta.annotation.Nullable final String value) {
        this.registeredExtraCostCurrency = value;
    }
    /**
     * Sets the registeredWithReceipt property value. The registeredWithReceipt property
     * @param value Value to set for the registeredWithReceipt property.
     */
    public void setRegisteredWithReceipt(@jakarta.annotation.Nullable final Boolean value) {
        this.registeredWithReceipt = value;
    }
    /**
     * Sets the sentAt property value. The sentAt property
     * @param value Value to set for the sentAt property.
     */
    public void setSentAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.sentAt = value;
    }
    /**
     * Sets the status property value. The status property
     * @param value Value to set for the status property.
     */
    public void setStatus(@jakarta.annotation.Nullable final PostNotificationDeliveryStatus value) {
        this.status = value;
    }
    /**
     * Sets the to property value. The to property
     * @param value Value to set for the to property.
     */
    public void setTo(@jakarta.annotation.Nullable final String value) {
        this.to = value;
    }
    /**
     * Sets the trackingStatus property value. The trackingStatus property
     * @param value Value to set for the trackingStatus property.
     */
    public void setTrackingStatus(@jakarta.annotation.Nullable final PostNotificationDeliveryTrackingStatus value) {
        this.trackingStatus = value;
    }
    /**
     * Sets the updatedAt property value. The updatedAt property
     * @param value Value to set for the updatedAt property.
     */
    public void setUpdatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.updatedAt = value;
    }
}
