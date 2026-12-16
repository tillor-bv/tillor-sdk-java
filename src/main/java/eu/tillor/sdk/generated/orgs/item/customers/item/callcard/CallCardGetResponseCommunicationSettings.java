package eu.tillor.sdk.generated.orgs.item.customers.item.callcard;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class CallCardGetResponseCommunicationSettings implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The autoVoicemailCalls property
     */
    private Boolean autoVoicemailCalls;
    /**
     * The staticCallDestination property
     */
    private String staticCallDestination;
    /**
     * Instantiates a new {@link CallCardGetResponseCommunicationSettings} and sets the default values.
     */
    public CallCardGetResponseCommunicationSettings() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CallCardGetResponseCommunicationSettings}
     */
    @jakarta.annotation.Nonnull
    public static CallCardGetResponseCommunicationSettings createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CallCardGetResponseCommunicationSettings();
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
     * Gets the autoVoicemailCalls property value. The autoVoicemailCalls property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getAutoVoicemailCalls() {
        return this.autoVoicemailCalls;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(2);
        deserializerMap.put("autoVoicemailCalls", (n) -> { this.setAutoVoicemailCalls(n.getBooleanValue()); });
        deserializerMap.put("staticCallDestination", (n) -> { this.setStaticCallDestination(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the staticCallDestination property value. The staticCallDestination property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getStaticCallDestination() {
        return this.staticCallDestination;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeBooleanValue("autoVoicemailCalls", this.getAutoVoicemailCalls());
        writer.writeStringValue("staticCallDestination", this.getStaticCallDestination());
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
     * Sets the autoVoicemailCalls property value. The autoVoicemailCalls property
     * @param value Value to set for the autoVoicemailCalls property.
     */
    public void setAutoVoicemailCalls(@jakarta.annotation.Nullable final Boolean value) {
        this.autoVoicemailCalls = value;
    }
    /**
     * Sets the staticCallDestination property value. The staticCallDestination property
     * @param value Value to set for the staticCallDestination property.
     */
    public void setStaticCallDestination(@jakarta.annotation.Nullable final String value) {
        this.staticCallDestination = value;
    }
}
