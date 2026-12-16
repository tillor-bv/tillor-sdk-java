package eu.tillor.sdk.generated.orgs.item.controllers.item;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class ControllersPutRequestBody implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The controllerGroupId property
     */
    private String controllerGroupId;
    /**
     * The name property
     */
    private String name;
    /**
     * The paymentPointId property
     */
    private String paymentPointId;
    /**
     * The settings property
     */
    private ControllersPutRequestBodySettings settings;
    /**
     * The tariffPlanId property
     */
    private String tariffPlanId;
    /**
     * The type property
     */
    private ControllersPutRequestBodyType type;
    /**
     * Instantiates a new {@link ControllersPutRequestBody} and sets the default values.
     */
    public ControllersPutRequestBody() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link ControllersPutRequestBody}
     */
    @jakarta.annotation.Nonnull
    public static ControllersPutRequestBody createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new ControllersPutRequestBody();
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
     * Gets the controllerGroupId property value. The controllerGroupId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getControllerGroupId() {
        return this.controllerGroupId;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(6);
        deserializerMap.put("controllerGroupId", (n) -> { this.setControllerGroupId(n.getStringValue()); });
        deserializerMap.put("name", (n) -> { this.setName(n.getStringValue()); });
        deserializerMap.put("paymentPointId", (n) -> { this.setPaymentPointId(n.getStringValue()); });
        deserializerMap.put("settings", (n) -> { this.setSettings(n.getObjectValue(ControllersPutRequestBodySettings::createFromDiscriminatorValue)); });
        deserializerMap.put("tariffPlanId", (n) -> { this.setTariffPlanId(n.getStringValue()); });
        deserializerMap.put("type", (n) -> { this.setType(n.getEnumValue(ControllersPutRequestBodyType::forValue)); });
        return deserializerMap;
    }
    /**
     * Gets the name property value. The name property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getName() {
        return this.name;
    }
    /**
     * Gets the paymentPointId property value. The paymentPointId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getPaymentPointId() {
        return this.paymentPointId;
    }
    /**
     * Gets the settings property value. The settings property
     * @return a {@link ControllersPutRequestBodySettings}
     */
    @jakarta.annotation.Nullable
    public ControllersPutRequestBodySettings getSettings() {
        return this.settings;
    }
    /**
     * Gets the tariffPlanId property value. The tariffPlanId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getTariffPlanId() {
        return this.tariffPlanId;
    }
    /**
     * Gets the type property value. The type property
     * @return a {@link ControllersPutRequestBodyType}
     */
    @jakarta.annotation.Nullable
    public ControllersPutRequestBodyType getType() {
        return this.type;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("controllerGroupId", this.getControllerGroupId());
        writer.writeStringValue("name", this.getName());
        writer.writeStringValue("paymentPointId", this.getPaymentPointId());
        writer.writeObjectValue("settings", this.getSettings());
        writer.writeStringValue("tariffPlanId", this.getTariffPlanId());
        writer.writeEnumValue("type", this.getType());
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
     * Sets the controllerGroupId property value. The controllerGroupId property
     * @param value Value to set for the controllerGroupId property.
     */
    public void setControllerGroupId(@jakarta.annotation.Nullable final String value) {
        this.controllerGroupId = value;
    }
    /**
     * Sets the name property value. The name property
     * @param value Value to set for the name property.
     */
    public void setName(@jakarta.annotation.Nullable final String value) {
        this.name = value;
    }
    /**
     * Sets the paymentPointId property value. The paymentPointId property
     * @param value Value to set for the paymentPointId property.
     */
    public void setPaymentPointId(@jakarta.annotation.Nullable final String value) {
        this.paymentPointId = value;
    }
    /**
     * Sets the settings property value. The settings property
     * @param value Value to set for the settings property.
     */
    public void setSettings(@jakarta.annotation.Nullable final ControllersPutRequestBodySettings value) {
        this.settings = value;
    }
    /**
     * Sets the tariffPlanId property value. The tariffPlanId property
     * @param value Value to set for the tariffPlanId property.
     */
    public void setTariffPlanId(@jakarta.annotation.Nullable final String value) {
        this.tariffPlanId = value;
    }
    /**
     * Sets the type property value. The type property
     * @param value Value to set for the type property.
     */
    public void setType(@jakarta.annotation.Nullable final ControllersPutRequestBodyType value) {
        this.type = value;
    }
}
