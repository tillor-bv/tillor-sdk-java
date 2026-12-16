package eu.tillor.sdk.generated.orgs.item.notifications.external;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class ExternalPostRequestBody implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The channel property
     */
    private String channel;
    /**
     * The clickedAt property
     */
    private OffsetDateTime clickedAt;
    /**
     * The customerId property
     */
    private String customerId;
    /**
     * The email property
     */
    private ExternalPostRequestBodyEmail email;
    /**
     * The errorMessage property
     */
    private String errorMessage;
    /**
     * Your own id for this notification. Unique per externalSource; repeating a create with the same pair returns the existing notification.
     */
    private String externalReference;
    /**
     * Namespace of the system that sent the notification, e.g. &apos;mailchimp&apos;.
     */
    private String externalSource;
    /**
     * The invoiceId property
     */
    private String invoiceId;
    /**
     * Short staff-facing label, e.g. &apos;Booking confirmation&apos;. Searchable; no personal data.
     */
    private String name;
    /**
     * The readAt property
     */
    private OffsetDateTime readAt;
    /**
     * The sentAt property
     */
    private OffsetDateTime sentAt;
    /**
     * The status property
     */
    private ExternalPostRequestBodyStatus status;
    /**
     * Instantiates a new {@link ExternalPostRequestBody} and sets the default values.
     */
    public ExternalPostRequestBody() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link ExternalPostRequestBody}
     */
    @jakarta.annotation.Nonnull
    public static ExternalPostRequestBody createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new ExternalPostRequestBody();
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
     * Gets the channel property value. The channel property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getChannel() {
        return this.channel;
    }
    /**
     * Gets the clickedAt property value. The clickedAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getClickedAt() {
        return this.clickedAt;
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
     * Gets the email property value. The email property
     * @return a {@link ExternalPostRequestBodyEmail}
     */
    @jakarta.annotation.Nullable
    public ExternalPostRequestBodyEmail getEmail() {
        return this.email;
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
     * Gets the externalReference property value. Your own id for this notification. Unique per externalSource; repeating a create with the same pair returns the existing notification.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getExternalReference() {
        return this.externalReference;
    }
    /**
     * Gets the externalSource property value. Namespace of the system that sent the notification, e.g. &apos;mailchimp&apos;.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getExternalSource() {
        return this.externalSource;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(12);
        deserializerMap.put("channel", (n) -> { this.setChannel(n.getStringValue()); });
        deserializerMap.put("clickedAt", (n) -> { this.setClickedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("customerId", (n) -> { this.setCustomerId(n.getStringValue()); });
        deserializerMap.put("email", (n) -> { this.setEmail(n.getObjectValue(ExternalPostRequestBodyEmail::createFromDiscriminatorValue)); });
        deserializerMap.put("errorMessage", (n) -> { this.setErrorMessage(n.getStringValue()); });
        deserializerMap.put("externalReference", (n) -> { this.setExternalReference(n.getStringValue()); });
        deserializerMap.put("externalSource", (n) -> { this.setExternalSource(n.getStringValue()); });
        deserializerMap.put("invoiceId", (n) -> { this.setInvoiceId(n.getStringValue()); });
        deserializerMap.put("name", (n) -> { this.setName(n.getStringValue()); });
        deserializerMap.put("readAt", (n) -> { this.setReadAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("sentAt", (n) -> { this.setSentAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("status", (n) -> { this.setStatus(n.getEnumValue(ExternalPostRequestBodyStatus::forValue)); });
        return deserializerMap;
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
     * Gets the name property value. Short staff-facing label, e.g. &apos;Booking confirmation&apos;. Searchable; no personal data.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getName() {
        return this.name;
    }
    /**
     * Gets the readAt property value. The readAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getReadAt() {
        return this.readAt;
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
     * @return a {@link ExternalPostRequestBodyStatus}
     */
    @jakarta.annotation.Nullable
    public ExternalPostRequestBodyStatus getStatus() {
        return this.status;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("channel", this.getChannel());
        writer.writeOffsetDateTimeValue("clickedAt", this.getClickedAt());
        writer.writeStringValue("customerId", this.getCustomerId());
        writer.writeObjectValue("email", this.getEmail());
        writer.writeStringValue("errorMessage", this.getErrorMessage());
        writer.writeStringValue("externalReference", this.getExternalReference());
        writer.writeStringValue("externalSource", this.getExternalSource());
        writer.writeStringValue("invoiceId", this.getInvoiceId());
        writer.writeStringValue("name", this.getName());
        writer.writeOffsetDateTimeValue("readAt", this.getReadAt());
        writer.writeOffsetDateTimeValue("sentAt", this.getSentAt());
        writer.writeEnumValue("status", this.getStatus());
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
     * Sets the channel property value. The channel property
     * @param value Value to set for the channel property.
     */
    public void setChannel(@jakarta.annotation.Nullable final String value) {
        this.channel = value;
    }
    /**
     * Sets the clickedAt property value. The clickedAt property
     * @param value Value to set for the clickedAt property.
     */
    public void setClickedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.clickedAt = value;
    }
    /**
     * Sets the customerId property value. The customerId property
     * @param value Value to set for the customerId property.
     */
    public void setCustomerId(@jakarta.annotation.Nullable final String value) {
        this.customerId = value;
    }
    /**
     * Sets the email property value. The email property
     * @param value Value to set for the email property.
     */
    public void setEmail(@jakarta.annotation.Nullable final ExternalPostRequestBodyEmail value) {
        this.email = value;
    }
    /**
     * Sets the errorMessage property value. The errorMessage property
     * @param value Value to set for the errorMessage property.
     */
    public void setErrorMessage(@jakarta.annotation.Nullable final String value) {
        this.errorMessage = value;
    }
    /**
     * Sets the externalReference property value. Your own id for this notification. Unique per externalSource; repeating a create with the same pair returns the existing notification.
     * @param value Value to set for the externalReference property.
     */
    public void setExternalReference(@jakarta.annotation.Nullable final String value) {
        this.externalReference = value;
    }
    /**
     * Sets the externalSource property value. Namespace of the system that sent the notification, e.g. &apos;mailchimp&apos;.
     * @param value Value to set for the externalSource property.
     */
    public void setExternalSource(@jakarta.annotation.Nullable final String value) {
        this.externalSource = value;
    }
    /**
     * Sets the invoiceId property value. The invoiceId property
     * @param value Value to set for the invoiceId property.
     */
    public void setInvoiceId(@jakarta.annotation.Nullable final String value) {
        this.invoiceId = value;
    }
    /**
     * Sets the name property value. Short staff-facing label, e.g. &apos;Booking confirmation&apos;. Searchable; no personal data.
     * @param value Value to set for the name property.
     */
    public void setName(@jakarta.annotation.Nullable final String value) {
        this.name = value;
    }
    /**
     * Sets the readAt property value. The readAt property
     * @param value Value to set for the readAt property.
     */
    public void setReadAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.readAt = value;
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
    public void setStatus(@jakarta.annotation.Nullable final ExternalPostRequestBodyStatus value) {
        this.status = value;
    }
}
