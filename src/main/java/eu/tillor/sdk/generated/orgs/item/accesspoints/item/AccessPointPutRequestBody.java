package eu.tillor.sdk.generated.orgs.item.accesspoints.item;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import com.microsoft.kiota.serialization.UntypedNode;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class AccessPointPutRequestBody implements AdditionalDataHolder, Parsable {
    /**
     * The actuatorType property
     */
    private AccessPointPutRequestBodyActuatorType actuatorType;
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The closeConfig property
     */
    private Object closeConfig;
    /**
     * The description property
     */
    private String description;
    /**
     * The dialPinCodes property
     */
    private Object dialPinCodes;
    /**
     * The isActive property
     */
    private Boolean isActive;
    /**
     * The name property
     */
    private String name;
    /**
     * The openConfig property
     */
    private Object openConfig;
    /**
     * The type property
     */
    private AccessPointPutRequestBodyType type;
    /**
     * Instantiates a new {@link AccessPointPutRequestBody} and sets the default values.
     */
    public AccessPointPutRequestBody() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link AccessPointPutRequestBody}
     */
    @jakarta.annotation.Nonnull
    public static AccessPointPutRequestBody createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new AccessPointPutRequestBody();
    }
    /**
     * Gets the actuatorType property value. The actuatorType property
     * @return a {@link AccessPointPutRequestBodyActuatorType}
     */
    @jakarta.annotation.Nullable
    public AccessPointPutRequestBodyActuatorType getActuatorType() {
        return this.actuatorType;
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
     * Gets the closeConfig property value. The closeConfig property
     * @return a {@link Object}: a Map, List, String, Number, Boolean or null
     */
    @jakarta.annotation.Nullable
    public Object getCloseConfig() {
        return this.closeConfig;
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
     * Gets the dialPinCodes property value. The dialPinCodes property
     * @return a {@link Object}: a Map, List, String, Number, Boolean or null
     */
    @jakarta.annotation.Nullable
    public Object getDialPinCodes() {
        return this.dialPinCodes;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(8);
        deserializerMap.put("actuatorType", (n) -> { this.setActuatorType(n.getEnumValue(AccessPointPutRequestBodyActuatorType::forValue)); });
        deserializerMap.put("closeConfig", (n) -> { this.setCloseConfig(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        deserializerMap.put("description", (n) -> { this.setDescription(n.getStringValue()); });
        deserializerMap.put("dialPinCodes", (n) -> { this.setDialPinCodes(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        deserializerMap.put("isActive", (n) -> { this.setIsActive(n.getBooleanValue()); });
        deserializerMap.put("name", (n) -> { this.setName(n.getStringValue()); });
        deserializerMap.put("openConfig", (n) -> { this.setOpenConfig(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        deserializerMap.put("type", (n) -> { this.setType(n.getEnumValue(AccessPointPutRequestBodyType::forValue)); });
        return deserializerMap;
    }
    /**
     * Gets the isActive property value. The isActive property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getIsActive() {
        return this.isActive;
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
     * Gets the openConfig property value. The openConfig property
     * @return a {@link Object}: a Map, List, String, Number, Boolean or null
     */
    @jakarta.annotation.Nullable
    public Object getOpenConfig() {
        return this.openConfig;
    }
    /**
     * Gets the type property value. The type property
     * @return a {@link AccessPointPutRequestBodyType}
     */
    @jakarta.annotation.Nullable
    public AccessPointPutRequestBodyType getType() {
        return this.type;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeEnumValue("actuatorType", this.getActuatorType());
        writer.writeObjectValue("closeConfig", eu.tillor.sdk.internal.Json.toNode(this.getCloseConfig()));
        writer.writeStringValue("description", this.getDescription());
        writer.writeObjectValue("dialPinCodes", eu.tillor.sdk.internal.Json.toNode(this.getDialPinCodes()));
        writer.writeBooleanValue("isActive", this.getIsActive());
        writer.writeStringValue("name", this.getName());
        writer.writeObjectValue("openConfig", eu.tillor.sdk.internal.Json.toNode(this.getOpenConfig()));
        writer.writeEnumValue("type", this.getType());
        writer.writeAdditionalData(eu.tillor.sdk.internal.Json.nodeValues(this.getAdditionalData()));
    }
    /**
     * Sets the actuatorType property value. The actuatorType property
     * @param value Value to set for the actuatorType property.
     */
    public void setActuatorType(@jakarta.annotation.Nullable final AccessPointPutRequestBodyActuatorType value) {
        this.actuatorType = value;
    }
    /**
     * Sets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @param value Value to set for the AdditionalData property.
     */
    public void setAdditionalData(@jakarta.annotation.Nullable final Map<String, Object> value) {
        this.additionalData = value;
    }
    /**
     * Sets the closeConfig property value. The closeConfig property
     * @param value Value to set for the closeConfig property.
     */
    public void setCloseConfig(@jakarta.annotation.Nullable final Object value) {
        this.closeConfig = value;
    }
    /**
     * Sets the description property value. The description property
     * @param value Value to set for the description property.
     */
    public void setDescription(@jakarta.annotation.Nullable final String value) {
        this.description = value;
    }
    /**
     * Sets the dialPinCodes property value. The dialPinCodes property
     * @param value Value to set for the dialPinCodes property.
     */
    public void setDialPinCodes(@jakarta.annotation.Nullable final Object value) {
        this.dialPinCodes = value;
    }
    /**
     * Sets the isActive property value. The isActive property
     * @param value Value to set for the isActive property.
     */
    public void setIsActive(@jakarta.annotation.Nullable final Boolean value) {
        this.isActive = value;
    }
    /**
     * Sets the name property value. The name property
     * @param value Value to set for the name property.
     */
    public void setName(@jakarta.annotation.Nullable final String value) {
        this.name = value;
    }
    /**
     * Sets the openConfig property value. The openConfig property
     * @param value Value to set for the openConfig property.
     */
    public void setOpenConfig(@jakarta.annotation.Nullable final Object value) {
        this.openConfig = value;
    }
    /**
     * Sets the type property value. The type property
     * @param value Value to set for the type property.
     */
    public void setType(@jakarta.annotation.Nullable final AccessPointPutRequestBodyType value) {
        this.type = value;
    }
}
