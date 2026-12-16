package eu.tillor.sdk.generated.orgs.item.customers.item.callcard;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import eu.tillor.sdk.generated.models.Customer;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class CallCardGetResponse implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The callPlan property
     */
    private CallCardGetResponseCallPlan callPlan;
    /**
     * The communicationSettings property
     */
    private CallCardGetResponseCommunicationSettings communicationSettings;
    /**
     * The customer property
     */
    private Customer customer;
    /**
     * Instantiates a new {@link CallCardGetResponse} and sets the default values.
     */
    public CallCardGetResponse() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CallCardGetResponse}
     */
    @jakarta.annotation.Nonnull
    public static CallCardGetResponse createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CallCardGetResponse();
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
     * Gets the callPlan property value. The callPlan property
     * @return a {@link CallCardGetResponseCallPlan}
     */
    @jakarta.annotation.Nullable
    public CallCardGetResponseCallPlan getCallPlan() {
        return this.callPlan;
    }
    /**
     * Gets the communicationSettings property value. The communicationSettings property
     * @return a {@link CallCardGetResponseCommunicationSettings}
     */
    @jakarta.annotation.Nullable
    public CallCardGetResponseCommunicationSettings getCommunicationSettings() {
        return this.communicationSettings;
    }
    /**
     * Gets the customer property value. The customer property
     * @return a {@link Customer}
     */
    @jakarta.annotation.Nullable
    public Customer getCustomer() {
        return this.customer;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(3);
        deserializerMap.put("callPlan", (n) -> { this.setCallPlan(n.getObjectValue(CallCardGetResponseCallPlan::createFromDiscriminatorValue)); });
        deserializerMap.put("communicationSettings", (n) -> { this.setCommunicationSettings(n.getObjectValue(CallCardGetResponseCommunicationSettings::createFromDiscriminatorValue)); });
        deserializerMap.put("customer", (n) -> { this.setCustomer(n.getObjectValue(Customer::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("callPlan", this.getCallPlan());
        writer.writeObjectValue("communicationSettings", this.getCommunicationSettings());
        writer.writeObjectValue("customer", this.getCustomer());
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
     * Sets the callPlan property value. The callPlan property
     * @param value Value to set for the callPlan property.
     */
    public void setCallPlan(@jakarta.annotation.Nullable final CallCardGetResponseCallPlan value) {
        this.callPlan = value;
    }
    /**
     * Sets the communicationSettings property value. The communicationSettings property
     * @param value Value to set for the communicationSettings property.
     */
    public void setCommunicationSettings(@jakarta.annotation.Nullable final CallCardGetResponseCommunicationSettings value) {
        this.communicationSettings = value;
    }
    /**
     * Sets the customer property value. The customer property
     * @param value Value to set for the customer property.
     */
    public void setCustomer(@jakarta.annotation.Nullable final Customer value) {
        this.customer = value;
    }
}
