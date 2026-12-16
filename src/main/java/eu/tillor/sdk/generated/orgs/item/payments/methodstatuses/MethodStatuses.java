package eu.tillor.sdk.generated.orgs.item.payments.methodstatuses;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class MethodStatuses implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The component property
     */
    private String component;
    /**
     * The detail property
     */
    private String detail;
    /**
     * The health property
     */
    private MethodStatusesHealth health;
    /**
     * The method property
     */
    private MethodStatusesMethod method;
    /**
     * Instantiates a new {@link MethodStatuses} and sets the default values.
     */
    public MethodStatuses() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link MethodStatuses}
     */
    @jakarta.annotation.Nonnull
    public static MethodStatuses createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new MethodStatuses();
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
     * Gets the component property value. The component property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getComponent() {
        return this.component;
    }
    /**
     * Gets the detail property value. The detail property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getDetail() {
        return this.detail;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(4);
        deserializerMap.put("component", (n) -> { this.setComponent(n.getStringValue()); });
        deserializerMap.put("detail", (n) -> { this.setDetail(n.getStringValue()); });
        deserializerMap.put("health", (n) -> { this.setHealth(n.getEnumValue(MethodStatusesHealth::forValue)); });
        deserializerMap.put("method", (n) -> { this.setMethod(n.getEnumValue(MethodStatusesMethod::forValue)); });
        return deserializerMap;
    }
    /**
     * Gets the health property value. The health property
     * @return a {@link MethodStatusesHealth}
     */
    @jakarta.annotation.Nullable
    public MethodStatusesHealth getHealth() {
        return this.health;
    }
    /**
     * Gets the method property value. The method property
     * @return a {@link MethodStatusesMethod}
     */
    @jakarta.annotation.Nullable
    public MethodStatusesMethod getMethod() {
        return this.method;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("component", this.getComponent());
        writer.writeStringValue("detail", this.getDetail());
        writer.writeEnumValue("health", this.getHealth());
        writer.writeEnumValue("method", this.getMethod());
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
     * Sets the component property value. The component property
     * @param value Value to set for the component property.
     */
    public void setComponent(@jakarta.annotation.Nullable final String value) {
        this.component = value;
    }
    /**
     * Sets the detail property value. The detail property
     * @param value Value to set for the detail property.
     */
    public void setDetail(@jakarta.annotation.Nullable final String value) {
        this.detail = value;
    }
    /**
     * Sets the health property value. The health property
     * @param value Value to set for the health property.
     */
    public void setHealth(@jakarta.annotation.Nullable final MethodStatusesHealth value) {
        this.health = value;
    }
    /**
     * Sets the method property value. The method property
     * @param value Value to set for the method property.
     */
    public void setMethod(@jakarta.annotation.Nullable final MethodStatusesMethod value) {
        this.method = value;
    }
}
