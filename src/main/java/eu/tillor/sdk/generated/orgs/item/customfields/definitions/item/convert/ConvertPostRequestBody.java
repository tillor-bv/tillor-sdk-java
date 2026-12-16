package eu.tillor.sdk.generated.orgs.item.customfields.definitions.item.convert;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class ConvertPostRequestBody implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The clearUnconvertible property
     */
    private Boolean clearUnconvertible;
    /**
     * The createEnumFromValues property
     */
    private Boolean createEnumFromValues;
    /**
     * The enumId property
     */
    private String enumId;
    /**
     * The memberPath property
     */
    private String memberPath;
    /**
     * The type property
     */
    private ConvertPostRequestBodyType type;
    /**
     * Instantiates a new {@link ConvertPostRequestBody} and sets the default values.
     */
    public ConvertPostRequestBody() {
        this.setAdditionalData(new HashMap<>());
        this.setClearUnconvertible(false);
        this.setCreateEnumFromValues(false);
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link ConvertPostRequestBody}
     */
    @jakarta.annotation.Nonnull
    public static ConvertPostRequestBody createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new ConvertPostRequestBody();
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
     * Gets the clearUnconvertible property value. The clearUnconvertible property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getClearUnconvertible() {
        return this.clearUnconvertible;
    }
    /**
     * Gets the createEnumFromValues property value. The createEnumFromValues property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getCreateEnumFromValues() {
        return this.createEnumFromValues;
    }
    /**
     * Gets the enumId property value. The enumId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getEnumId() {
        return this.enumId;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(5);
        deserializerMap.put("clearUnconvertible", (n) -> { this.setClearUnconvertible(n.getBooleanValue()); });
        deserializerMap.put("createEnumFromValues", (n) -> { this.setCreateEnumFromValues(n.getBooleanValue()); });
        deserializerMap.put("enumId", (n) -> { this.setEnumId(n.getStringValue()); });
        deserializerMap.put("memberPath", (n) -> { this.setMemberPath(n.getStringValue()); });
        deserializerMap.put("type", (n) -> { this.setType(n.getEnumValue(ConvertPostRequestBodyType::forValue)); });
        return deserializerMap;
    }
    /**
     * Gets the memberPath property value. The memberPath property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getMemberPath() {
        return this.memberPath;
    }
    /**
     * Gets the type property value. The type property
     * @return a {@link ConvertPostRequestBodyType}
     */
    @jakarta.annotation.Nullable
    public ConvertPostRequestBodyType getType() {
        return this.type;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeBooleanValue("clearUnconvertible", this.getClearUnconvertible());
        writer.writeBooleanValue("createEnumFromValues", this.getCreateEnumFromValues());
        writer.writeStringValue("enumId", this.getEnumId());
        writer.writeStringValue("memberPath", this.getMemberPath());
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
     * Sets the clearUnconvertible property value. The clearUnconvertible property
     * @param value Value to set for the clearUnconvertible property.
     */
    public void setClearUnconvertible(@jakarta.annotation.Nullable final Boolean value) {
        this.clearUnconvertible = value;
    }
    /**
     * Sets the createEnumFromValues property value. The createEnumFromValues property
     * @param value Value to set for the createEnumFromValues property.
     */
    public void setCreateEnumFromValues(@jakarta.annotation.Nullable final Boolean value) {
        this.createEnumFromValues = value;
    }
    /**
     * Sets the enumId property value. The enumId property
     * @param value Value to set for the enumId property.
     */
    public void setEnumId(@jakarta.annotation.Nullable final String value) {
        this.enumId = value;
    }
    /**
     * Sets the memberPath property value. The memberPath property
     * @param value Value to set for the memberPath property.
     */
    public void setMemberPath(@jakarta.annotation.Nullable final String value) {
        this.memberPath = value;
    }
    /**
     * Sets the type property value. The type property
     * @param value Value to set for the type property.
     */
    public void setType(@jakarta.annotation.Nullable final ConvertPostRequestBodyType value) {
        this.type = value;
    }
}
