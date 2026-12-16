package eu.tillor.sdk.generated.orgs.item.automations.apioperations;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class ApiOperationsParameters implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The description property
     */
    private String description;
    /**
     * The enum property
     */
    private java.util.List<String> enumEscaped;
    /**
     * The in property
     */
    private ApiOperationsParametersIn in;
    /**
     * The name property
     */
    private String name;
    /**
     * The required property
     */
    private Boolean required;
    /**
     * The schemaType property
     */
    private String schemaType;
    /**
     * Instantiates a new {@link ApiOperationsParameters} and sets the default values.
     */
    public ApiOperationsParameters() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link ApiOperationsParameters}
     */
    @jakarta.annotation.Nonnull
    public static ApiOperationsParameters createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new ApiOperationsParameters();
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
     * Gets the description property value. The description property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getDescription() {
        return this.description;
    }
    /**
     * Gets the enum property value. The enum property
     * @return a {@link java.util.List<String>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<String> getEnum() {
        return this.enumEscaped;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(6);
        deserializerMap.put("description", (n) -> { this.setDescription(n.getStringValue()); });
        deserializerMap.put("enum", (n) -> { this.setEnum(n.getCollectionOfPrimitiveValues(String.class)); });
        deserializerMap.put("in", (n) -> { this.setIn(n.getEnumValue(ApiOperationsParametersIn::forValue)); });
        deserializerMap.put("name", (n) -> { this.setName(n.getStringValue()); });
        deserializerMap.put("required", (n) -> { this.setRequired(n.getBooleanValue()); });
        deserializerMap.put("schemaType", (n) -> { this.setSchemaType(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the in property value. The in property
     * @return a {@link ApiOperationsParametersIn}
     */
    @jakarta.annotation.Nullable
    public ApiOperationsParametersIn getIn() {
        return this.in;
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
     * Gets the required property value. The required property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getRequired() {
        return this.required;
    }
    /**
     * Gets the schemaType property value. The schemaType property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getSchemaType() {
        return this.schemaType;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("description", this.getDescription());
        writer.writeCollectionOfPrimitiveValues("enum", this.getEnum());
        writer.writeEnumValue("in", this.getIn());
        writer.writeStringValue("name", this.getName());
        writer.writeBooleanValue("required", this.getRequired());
        writer.writeStringValue("schemaType", this.getSchemaType());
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
     * Sets the description property value. The description property
     * @param value Value to set for the description property.
     */
    public void setDescription(@jakarta.annotation.Nullable final String value) {
        this.description = value;
    }
    /**
     * Sets the enum property value. The enum property
     * @param value Value to set for the enum property.
     */
    public void setEnum(@jakarta.annotation.Nullable final java.util.List<String> value) {
        this.enumEscaped = value;
    }
    /**
     * Sets the in property value. The in property
     * @param value Value to set for the in property.
     */
    public void setIn(@jakarta.annotation.Nullable final ApiOperationsParametersIn value) {
        this.in = value;
    }
    /**
     * Sets the name property value. The name property
     * @param value Value to set for the name property.
     */
    public void setName(@jakarta.annotation.Nullable final String value) {
        this.name = value;
    }
    /**
     * Sets the required property value. The required property
     * @param value Value to set for the required property.
     */
    public void setRequired(@jakarta.annotation.Nullable final Boolean value) {
        this.required = value;
    }
    /**
     * Sets the schemaType property value. The schemaType property
     * @param value Value to set for the schemaType property.
     */
    public void setSchemaType(@jakarta.annotation.Nullable final String value) {
        this.schemaType = value;
    }
}
