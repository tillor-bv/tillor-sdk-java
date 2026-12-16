package eu.tillor.sdk.generated.orgs.item.mandateagreements.item.device;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class DeviceGetResponseAgreement implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The debtorName property
     */
    private String debtorName;
    /**
     * The expiresAt property
     */
    private OffsetDateTime expiresAt;
    /**
     * The id property
     */
    private String id;
    /**
     * The locale property
     */
    private String locale;
    /**
     * The mandateId property
     */
    private String mandateId;
    /**
     * The reference property
     */
    private String reference;
    /**
     * The selectedMethod property
     */
    private DeviceGetResponseAgreementSelectedMethod selectedMethod;
    /**
     * The signedAt property
     */
    private OffsetDateTime signedAt;
    /**
     * The status property
     */
    private DeviceGetResponseAgreementStatus status;
    /**
     * Instantiates a new {@link DeviceGetResponseAgreement} and sets the default values.
     */
    public DeviceGetResponseAgreement() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link DeviceGetResponseAgreement}
     */
    @jakarta.annotation.Nonnull
    public static DeviceGetResponseAgreement createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new DeviceGetResponseAgreement();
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
     * Gets the debtorName property value. The debtorName property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getDebtorName() {
        return this.debtorName;
    }
    /**
     * Gets the expiresAt property value. The expiresAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getExpiresAt() {
        return this.expiresAt;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(9);
        deserializerMap.put("debtorName", (n) -> { this.setDebtorName(n.getStringValue()); });
        deserializerMap.put("expiresAt", (n) -> { this.setExpiresAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("locale", (n) -> { this.setLocale(n.getStringValue()); });
        deserializerMap.put("mandateId", (n) -> { this.setMandateId(n.getStringValue()); });
        deserializerMap.put("reference", (n) -> { this.setReference(n.getStringValue()); });
        deserializerMap.put("selectedMethod", (n) -> { this.setSelectedMethod(n.getEnumValue(DeviceGetResponseAgreementSelectedMethod::forValue)); });
        deserializerMap.put("signedAt", (n) -> { this.setSignedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("status", (n) -> { this.setStatus(n.getEnumValue(DeviceGetResponseAgreementStatus::forValue)); });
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
     * Gets the locale property value. The locale property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getLocale() {
        return this.locale;
    }
    /**
     * Gets the mandateId property value. The mandateId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getMandateId() {
        return this.mandateId;
    }
    /**
     * Gets the reference property value. The reference property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getReference() {
        return this.reference;
    }
    /**
     * Gets the selectedMethod property value. The selectedMethod property
     * @return a {@link DeviceGetResponseAgreementSelectedMethod}
     */
    @jakarta.annotation.Nullable
    public DeviceGetResponseAgreementSelectedMethod getSelectedMethod() {
        return this.selectedMethod;
    }
    /**
     * Gets the signedAt property value. The signedAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getSignedAt() {
        return this.signedAt;
    }
    /**
     * Gets the status property value. The status property
     * @return a {@link DeviceGetResponseAgreementStatus}
     */
    @jakarta.annotation.Nullable
    public DeviceGetResponseAgreementStatus getStatus() {
        return this.status;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("debtorName", this.getDebtorName());
        writer.writeOffsetDateTimeValue("expiresAt", this.getExpiresAt());
        writer.writeStringValue("id", this.getId());
        writer.writeStringValue("locale", this.getLocale());
        writer.writeStringValue("mandateId", this.getMandateId());
        writer.writeStringValue("reference", this.getReference());
        writer.writeEnumValue("selectedMethod", this.getSelectedMethod());
        writer.writeOffsetDateTimeValue("signedAt", this.getSignedAt());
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
     * Sets the debtorName property value. The debtorName property
     * @param value Value to set for the debtorName property.
     */
    public void setDebtorName(@jakarta.annotation.Nullable final String value) {
        this.debtorName = value;
    }
    /**
     * Sets the expiresAt property value. The expiresAt property
     * @param value Value to set for the expiresAt property.
     */
    public void setExpiresAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.expiresAt = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the locale property value. The locale property
     * @param value Value to set for the locale property.
     */
    public void setLocale(@jakarta.annotation.Nullable final String value) {
        this.locale = value;
    }
    /**
     * Sets the mandateId property value. The mandateId property
     * @param value Value to set for the mandateId property.
     */
    public void setMandateId(@jakarta.annotation.Nullable final String value) {
        this.mandateId = value;
    }
    /**
     * Sets the reference property value. The reference property
     * @param value Value to set for the reference property.
     */
    public void setReference(@jakarta.annotation.Nullable final String value) {
        this.reference = value;
    }
    /**
     * Sets the selectedMethod property value. The selectedMethod property
     * @param value Value to set for the selectedMethod property.
     */
    public void setSelectedMethod(@jakarta.annotation.Nullable final DeviceGetResponseAgreementSelectedMethod value) {
        this.selectedMethod = value;
    }
    /**
     * Sets the signedAt property value. The signedAt property
     * @param value Value to set for the signedAt property.
     */
    public void setSignedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.signedAt = value;
    }
    /**
     * Sets the status property value. The status property
     * @param value Value to set for the status property.
     */
    public void setStatus(@jakarta.annotation.Nullable final DeviceGetResponseAgreementStatus value) {
        this.status = value;
    }
}
