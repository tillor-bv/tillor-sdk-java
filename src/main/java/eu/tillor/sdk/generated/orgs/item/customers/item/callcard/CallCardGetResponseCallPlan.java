package eu.tillor.sdk.generated.orgs.item.customers.item.callcard;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class CallCardGetResponseCallPlan implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The autoVoicemailConfigured property
     */
    private Boolean autoVoicemailConfigured;
    /**
     * The staticCallRoutingConfigured property
     */
    private Boolean staticCallRoutingConfigured;
    /**
     * Instantiates a new {@link CallCardGetResponseCallPlan} and sets the default values.
     */
    public CallCardGetResponseCallPlan() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CallCardGetResponseCallPlan}
     */
    @jakarta.annotation.Nonnull
    public static CallCardGetResponseCallPlan createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CallCardGetResponseCallPlan();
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
     * Gets the autoVoicemailConfigured property value. The autoVoicemailConfigured property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getAutoVoicemailConfigured() {
        return this.autoVoicemailConfigured;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(2);
        deserializerMap.put("autoVoicemailConfigured", (n) -> { this.setAutoVoicemailConfigured(n.getBooleanValue()); });
        deserializerMap.put("staticCallRoutingConfigured", (n) -> { this.setStaticCallRoutingConfigured(n.getBooleanValue()); });
        return deserializerMap;
    }
    /**
     * Gets the staticCallRoutingConfigured property value. The staticCallRoutingConfigured property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getStaticCallRoutingConfigured() {
        return this.staticCallRoutingConfigured;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeBooleanValue("autoVoicemailConfigured", this.getAutoVoicemailConfigured());
        writer.writeBooleanValue("staticCallRoutingConfigured", this.getStaticCallRoutingConfigured());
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
     * Sets the autoVoicemailConfigured property value. The autoVoicemailConfigured property
     * @param value Value to set for the autoVoicemailConfigured property.
     */
    public void setAutoVoicemailConfigured(@jakarta.annotation.Nullable final Boolean value) {
        this.autoVoicemailConfigured = value;
    }
    /**
     * Sets the staticCallRoutingConfigured property value. The staticCallRoutingConfigured property
     * @param value Value to set for the staticCallRoutingConfigured property.
     */
    public void setStaticCallRoutingConfigured(@jakarta.annotation.Nullable final Boolean value) {
        this.staticCallRoutingConfigured = value;
    }
}
