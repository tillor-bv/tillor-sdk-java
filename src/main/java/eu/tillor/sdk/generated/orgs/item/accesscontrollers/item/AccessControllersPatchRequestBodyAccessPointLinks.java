package eu.tillor.sdk.generated.orgs.item.accesscontrollers.item;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class AccessControllersPatchRequestBodyAccessPointLinks implements AdditionalDataHolder, Parsable {
    /**
     * The accessPointId property
     */
    private String accessPointId;
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The direction property
     */
    private AccessControllersPatchRequestBodyAccessPointLinksDirection direction;
    /**
     * Instantiates a new {@link AccessControllersPatchRequestBodyAccessPointLinks} and sets the default values.
     */
    public AccessControllersPatchRequestBodyAccessPointLinks() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link AccessControllersPatchRequestBodyAccessPointLinks}
     */
    @jakarta.annotation.Nonnull
    public static AccessControllersPatchRequestBodyAccessPointLinks createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new AccessControllersPatchRequestBodyAccessPointLinks();
    }
    /**
     * Gets the accessPointId property value. The accessPointId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getAccessPointId() {
        return this.accessPointId;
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
     * Gets the direction property value. The direction property
     * @return a {@link AccessControllersPatchRequestBodyAccessPointLinksDirection}
     */
    @jakarta.annotation.Nullable
    public AccessControllersPatchRequestBodyAccessPointLinksDirection getDirection() {
        return this.direction;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(2);
        deserializerMap.put("accessPointId", (n) -> { this.setAccessPointId(n.getStringValue()); });
        deserializerMap.put("direction", (n) -> { this.setDirection(n.getEnumValue(AccessControllersPatchRequestBodyAccessPointLinksDirection::forValue)); });
        return deserializerMap;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("accessPointId", this.getAccessPointId());
        writer.writeEnumValue("direction", this.getDirection());
        writer.writeAdditionalData(eu.tillor.sdk.internal.Json.nodeValues(this.getAdditionalData()));
    }
    /**
     * Sets the accessPointId property value. The accessPointId property
     * @param value Value to set for the accessPointId property.
     */
    public void setAccessPointId(@jakarta.annotation.Nullable final String value) {
        this.accessPointId = value;
    }
    /**
     * Sets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @param value Value to set for the AdditionalData property.
     */
    public void setAdditionalData(@jakarta.annotation.Nullable final Map<String, Object> value) {
        this.additionalData = value;
    }
    /**
     * Sets the direction property value. The direction property
     * @param value Value to set for the direction property.
     */
    public void setDirection(@jakarta.annotation.Nullable final AccessControllersPatchRequestBodyAccessPointLinksDirection value) {
        this.direction = value;
    }
}
