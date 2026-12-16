package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class AccessPointWithRelationsAccessControllerLinks implements AdditionalDataHolder, Parsable {
    /**
     * The accessPointId property
     */
    private String accessPointId;
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The controllerId property
     */
    private String controllerId;
    /**
     * The direction property
     */
    private AccessPointWithRelationsAccessControllerLinksDirection direction;
    /**
     * The id property
     */
    private String id;
    /**
     * Instantiates a new {@link AccessPointWithRelationsAccessControllerLinks} and sets the default values.
     */
    public AccessPointWithRelationsAccessControllerLinks() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link AccessPointWithRelationsAccessControllerLinks}
     */
    @jakarta.annotation.Nonnull
    public static AccessPointWithRelationsAccessControllerLinks createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new AccessPointWithRelationsAccessControllerLinks();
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
     * Gets the controllerId property value. The controllerId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getControllerId() {
        return this.controllerId;
    }
    /**
     * Gets the direction property value. The direction property
     * @return a {@link AccessPointWithRelationsAccessControllerLinksDirection}
     */
    @jakarta.annotation.Nullable
    public AccessPointWithRelationsAccessControllerLinksDirection getDirection() {
        return this.direction;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(4);
        deserializerMap.put("accessPointId", (n) -> { this.setAccessPointId(n.getStringValue()); });
        deserializerMap.put("controllerId", (n) -> { this.setControllerId(n.getStringValue()); });
        deserializerMap.put("direction", (n) -> { this.setDirection(n.getEnumValue(AccessPointWithRelationsAccessControllerLinksDirection::forValue)); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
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
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("accessPointId", this.getAccessPointId());
        writer.writeStringValue("controllerId", this.getControllerId());
        writer.writeEnumValue("direction", this.getDirection());
        writer.writeStringValue("id", this.getId());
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
     * Sets the controllerId property value. The controllerId property
     * @param value Value to set for the controllerId property.
     */
    public void setControllerId(@jakarta.annotation.Nullable final String value) {
        this.controllerId = value;
    }
    /**
     * Sets the direction property value. The direction property
     * @param value Value to set for the direction property.
     */
    public void setDirection(@jakarta.annotation.Nullable final AccessPointWithRelationsAccessControllerLinksDirection value) {
        this.direction = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
}
