package eu.tillor.sdk.generated.orgs.item.meters;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class MetersPostRequestBodyMember4 implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The customFields property
     */
    private MetersPostRequestBodyMember4CustomFields customFields;
    /**
     * The name property
     */
    private String name;
    /**
     * The provider property
     */
    private String provider;
    /**
     * The serial property
     */
    private String serial;
    /**
     * The tillorEm300Metadata property
     */
    private MetersPostRequestBodyMember4TillorEm300Metadata tillorEm300Metadata;
    /**
     * The type property
     */
    private MetersPostRequestBodyMember4Type type;
    /**
     * Instantiates a new {@link MetersPostRequestBodyMember4} and sets the default values.
     */
    public MetersPostRequestBodyMember4() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link MetersPostRequestBodyMember4}
     */
    @jakarta.annotation.Nonnull
    public static MetersPostRequestBodyMember4 createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new MetersPostRequestBodyMember4();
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
     * Gets the customFields property value. The customFields property
     * @return a {@link MetersPostRequestBodyMember4CustomFields}
     */
    @jakarta.annotation.Nullable
    public MetersPostRequestBodyMember4CustomFields getCustomFields() {
        return this.customFields;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(6);
        deserializerMap.put("customFields", (n) -> { this.setCustomFields(n.getObjectValue(MetersPostRequestBodyMember4CustomFields::createFromDiscriminatorValue)); });
        deserializerMap.put("name", (n) -> { this.setName(n.getStringValue()); });
        deserializerMap.put("provider", (n) -> { this.setProvider(n.getStringValue()); });
        deserializerMap.put("serial", (n) -> { this.setSerial(n.getStringValue()); });
        deserializerMap.put("tillorEm300Metadata", (n) -> { this.setTillorEm300Metadata(n.getObjectValue(MetersPostRequestBodyMember4TillorEm300Metadata::createFromDiscriminatorValue)); });
        deserializerMap.put("type", (n) -> { this.setType(n.getEnumValue(MetersPostRequestBodyMember4Type::forValue)); });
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
     * Gets the provider property value. The provider property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getProvider() {
        return this.provider;
    }
    /**
     * Gets the serial property value. The serial property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getSerial() {
        return this.serial;
    }
    /**
     * Gets the tillorEm300Metadata property value. The tillorEm300Metadata property
     * @return a {@link MetersPostRequestBodyMember4TillorEm300Metadata}
     */
    @jakarta.annotation.Nullable
    public MetersPostRequestBodyMember4TillorEm300Metadata getTillorEm300Metadata() {
        return this.tillorEm300Metadata;
    }
    /**
     * Gets the type property value. The type property
     * @return a {@link MetersPostRequestBodyMember4Type}
     */
    @jakarta.annotation.Nullable
    public MetersPostRequestBodyMember4Type getType() {
        return this.type;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("customFields", this.getCustomFields());
        writer.writeStringValue("name", this.getName());
        writer.writeStringValue("provider", this.getProvider());
        writer.writeStringValue("serial", this.getSerial());
        writer.writeObjectValue("tillorEm300Metadata", this.getTillorEm300Metadata());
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
     * Sets the customFields property value. The customFields property
     * @param value Value to set for the customFields property.
     */
    public void setCustomFields(@jakarta.annotation.Nullable final MetersPostRequestBodyMember4CustomFields value) {
        this.customFields = value;
    }
    /**
     * Sets the name property value. The name property
     * @param value Value to set for the name property.
     */
    public void setName(@jakarta.annotation.Nullable final String value) {
        this.name = value;
    }
    /**
     * Sets the provider property value. The provider property
     * @param value Value to set for the provider property.
     */
    public void setProvider(@jakarta.annotation.Nullable final String value) {
        this.provider = value;
    }
    /**
     * Sets the serial property value. The serial property
     * @param value Value to set for the serial property.
     */
    public void setSerial(@jakarta.annotation.Nullable final String value) {
        this.serial = value;
    }
    /**
     * Sets the tillorEm300Metadata property value. The tillorEm300Metadata property
     * @param value Value to set for the tillorEm300Metadata property.
     */
    public void setTillorEm300Metadata(@jakarta.annotation.Nullable final MetersPostRequestBodyMember4TillorEm300Metadata value) {
        this.tillorEm300Metadata = value;
    }
    /**
     * Sets the type property value. The type property
     * @param value Value to set for the type property.
     */
    public void setType(@jakarta.annotation.Nullable final MetersPostRequestBodyMember4Type value) {
        this.type = value;
    }
}
