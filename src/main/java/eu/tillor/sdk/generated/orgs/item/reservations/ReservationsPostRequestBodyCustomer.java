package eu.tillor.sdk.generated.orgs.item.reservations;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class ReservationsPostRequestBodyCustomer implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The consentToCommunications property
     */
    private Boolean consentToCommunications;
    /**
     * The consentToMarketing property
     */
    private Boolean consentToMarketing;
    /**
     * Instantiates a new {@link ReservationsPostRequestBodyCustomer} and sets the default values.
     */
    public ReservationsPostRequestBodyCustomer() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link ReservationsPostRequestBodyCustomer}
     */
    @jakarta.annotation.Nonnull
    public static ReservationsPostRequestBodyCustomer createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new ReservationsPostRequestBodyCustomer();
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
     * Gets the consentToCommunications property value. The consentToCommunications property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getConsentToCommunications() {
        return this.consentToCommunications;
    }
    /**
     * Gets the consentToMarketing property value. The consentToMarketing property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getConsentToMarketing() {
        return this.consentToMarketing;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(2);
        deserializerMap.put("consentToCommunications", (n) -> { this.setConsentToCommunications(n.getBooleanValue()); });
        deserializerMap.put("consentToMarketing", (n) -> { this.setConsentToMarketing(n.getBooleanValue()); });
        return deserializerMap;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeBooleanValue("consentToCommunications", this.getConsentToCommunications());
        writer.writeBooleanValue("consentToMarketing", this.getConsentToMarketing());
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
     * Sets the consentToCommunications property value. The consentToCommunications property
     * @param value Value to set for the consentToCommunications property.
     */
    public void setConsentToCommunications(@jakarta.annotation.Nullable final Boolean value) {
        this.consentToCommunications = value;
    }
    /**
     * Sets the consentToMarketing property value. The consentToMarketing property
     * @param value Value to set for the consentToMarketing property.
     */
    public void setConsentToMarketing(@jakarta.annotation.Nullable final Boolean value) {
        this.consentToMarketing = value;
    }
}
