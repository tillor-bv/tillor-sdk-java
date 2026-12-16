package eu.tillor.sdk.generated.orgs.item.accesscontrollers;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class AccessControllersPostRequestBody implements AdditionalDataHolder, Parsable {
    /**
     * The accessMethodTypes property
     */
    private java.util.List<AccessControllersPostRequestBodyAccessMethodTypes> accessMethodTypes;
    /**
     * The accessPointLinks property
     */
    private java.util.List<AccessControllersPostRequestBodyAccessPointLinks> accessPointLinks;
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The commandConfig property
     */
    private AccessControllersPostRequestBodyCommandConfig commandConfig;
    /**
     * The controllerType property
     */
    private AccessControllersPostRequestBodyControllerType controllerType;
    /**
     * The isActive property
     */
    private Boolean isActive;
    /**
     * The name property
     */
    private String name;
    /**
     * Instantiates a new {@link AccessControllersPostRequestBody} and sets the default values.
     */
    public AccessControllersPostRequestBody() {
        this.setAdditionalData(new HashMap<>());
        this.setControllerType(AccessControllersPostRequestBodyControllerType.forValue("KOOLE_KC80"));
        this.setIsActive(true);
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link AccessControllersPostRequestBody}
     */
    @jakarta.annotation.Nonnull
    public static AccessControllersPostRequestBody createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new AccessControllersPostRequestBody();
    }
    /**
     * Gets the accessMethodTypes property value. The accessMethodTypes property
     * @return a {@link java.util.List<AccessControllersPostRequestBodyAccessMethodTypes>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<AccessControllersPostRequestBodyAccessMethodTypes> getAccessMethodTypes() {
        return this.accessMethodTypes;
    }
    /**
     * Gets the accessPointLinks property value. The accessPointLinks property
     * @return a {@link java.util.List<AccessControllersPostRequestBodyAccessPointLinks>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<AccessControllersPostRequestBodyAccessPointLinks> getAccessPointLinks() {
        return this.accessPointLinks;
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
     * Gets the commandConfig property value. The commandConfig property
     * @return a {@link AccessControllersPostRequestBodyCommandConfig}
     */
    @jakarta.annotation.Nullable
    public AccessControllersPostRequestBodyCommandConfig getCommandConfig() {
        return this.commandConfig;
    }
    /**
     * Gets the controllerType property value. The controllerType property
     * @return a {@link AccessControllersPostRequestBodyControllerType}
     */
    @jakarta.annotation.Nullable
    public AccessControllersPostRequestBodyControllerType getControllerType() {
        return this.controllerType;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(6);
        deserializerMap.put("accessMethodTypes", (n) -> { this.setAccessMethodTypes(n.getCollectionOfEnumValues(AccessControllersPostRequestBodyAccessMethodTypes::forValue)); });
        deserializerMap.put("accessPointLinks", (n) -> { this.setAccessPointLinks(n.getCollectionOfObjectValues(AccessControllersPostRequestBodyAccessPointLinks::createFromDiscriminatorValue)); });
        deserializerMap.put("commandConfig", (n) -> { this.setCommandConfig(n.getObjectValue(AccessControllersPostRequestBodyCommandConfig::createFromDiscriminatorValue)); });
        deserializerMap.put("controllerType", (n) -> { this.setControllerType(n.getEnumValue(AccessControllersPostRequestBodyControllerType::forValue)); });
        deserializerMap.put("isActive", (n) -> { this.setIsActive(n.getBooleanValue()); });
        deserializerMap.put("name", (n) -> { this.setName(n.getStringValue()); });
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
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeCollectionOfEnumValues("accessMethodTypes", this.getAccessMethodTypes());
        writer.writeCollectionOfObjectValues("accessPointLinks", this.getAccessPointLinks());
        writer.writeObjectValue("commandConfig", this.getCommandConfig());
        writer.writeEnumValue("controllerType", this.getControllerType());
        writer.writeBooleanValue("isActive", this.getIsActive());
        writer.writeStringValue("name", this.getName());
        writer.writeAdditionalData(eu.tillor.sdk.internal.Json.nodeValues(this.getAdditionalData()));
    }
    /**
     * Sets the accessMethodTypes property value. The accessMethodTypes property
     * @param value Value to set for the accessMethodTypes property.
     */
    public void setAccessMethodTypes(@jakarta.annotation.Nullable final java.util.List<AccessControllersPostRequestBodyAccessMethodTypes> value) {
        this.accessMethodTypes = value;
    }
    /**
     * Sets the accessPointLinks property value. The accessPointLinks property
     * @param value Value to set for the accessPointLinks property.
     */
    public void setAccessPointLinks(@jakarta.annotation.Nullable final java.util.List<AccessControllersPostRequestBodyAccessPointLinks> value) {
        this.accessPointLinks = value;
    }
    /**
     * Sets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @param value Value to set for the AdditionalData property.
     */
    public void setAdditionalData(@jakarta.annotation.Nullable final Map<String, Object> value) {
        this.additionalData = value;
    }
    /**
     * Sets the commandConfig property value. The commandConfig property
     * @param value Value to set for the commandConfig property.
     */
    public void setCommandConfig(@jakarta.annotation.Nullable final AccessControllersPostRequestBodyCommandConfig value) {
        this.commandConfig = value;
    }
    /**
     * Sets the controllerType property value. The controllerType property
     * @param value Value to set for the controllerType property.
     */
    public void setControllerType(@jakarta.annotation.Nullable final AccessControllersPostRequestBodyControllerType value) {
        this.controllerType = value;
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
}
