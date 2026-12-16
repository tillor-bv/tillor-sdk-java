package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import com.microsoft.kiota.serialization.UntypedNode;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class CustomFieldGroupConfig implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The columns property
     */
    private Double columns;
    /**
     * The display property
     */
    private CustomFieldGroupConfigDisplay display;
    /**
     * The fields property
     */
    private Object fields;
    /**
     * The overflow property
     */
    private CustomFieldGroupConfigOverflow overflow;
    /**
     * The separator property
     */
    private Boolean separator;
    /**
     * The showTitle property
     */
    private Boolean showTitle;
    /**
     * Instantiates a new {@link CustomFieldGroupConfig} and sets the default values.
     */
    public CustomFieldGroupConfig() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CustomFieldGroupConfig}
     */
    @jakarta.annotation.Nonnull
    public static CustomFieldGroupConfig createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CustomFieldGroupConfig();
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
     * Gets the columns property value. The columns property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getColumns() {
        return this.columns;
    }
    /**
     * Gets the display property value. The display property
     * @return a {@link CustomFieldGroupConfigDisplay}
     */
    @jakarta.annotation.Nullable
    public CustomFieldGroupConfigDisplay getDisplay() {
        return this.display;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(6);
        deserializerMap.put("columns", (n) -> { this.setColumns(n.getDoubleValue()); });
        deserializerMap.put("display", (n) -> { this.setDisplay(n.getEnumValue(CustomFieldGroupConfigDisplay::forValue)); });
        deserializerMap.put("fields", (n) -> { this.setFields(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        deserializerMap.put("overflow", (n) -> { this.setOverflow(n.getEnumValue(CustomFieldGroupConfigOverflow::forValue)); });
        deserializerMap.put("separator", (n) -> { this.setSeparator(n.getBooleanValue()); });
        deserializerMap.put("showTitle", (n) -> { this.setShowTitle(n.getBooleanValue()); });
        return deserializerMap;
    }
    /**
     * Gets the fields property value. The fields property
     * @return a {@link Object}: a Map, List, String, Number, Boolean or null
     */
    @jakarta.annotation.Nullable
    public Object getFields() {
        return this.fields;
    }
    /**
     * Gets the overflow property value. The overflow property
     * @return a {@link CustomFieldGroupConfigOverflow}
     */
    @jakarta.annotation.Nullable
    public CustomFieldGroupConfigOverflow getOverflow() {
        return this.overflow;
    }
    /**
     * Gets the separator property value. The separator property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getSeparator() {
        return this.separator;
    }
    /**
     * Gets the showTitle property value. The showTitle property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getShowTitle() {
        return this.showTitle;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeDoubleValue("columns", this.getColumns());
        writer.writeEnumValue("display", this.getDisplay());
        writer.writeObjectValue("fields", eu.tillor.sdk.internal.Json.toNode(this.getFields()));
        writer.writeEnumValue("overflow", this.getOverflow());
        writer.writeBooleanValue("separator", this.getSeparator());
        writer.writeBooleanValue("showTitle", this.getShowTitle());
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
     * Sets the columns property value. The columns property
     * @param value Value to set for the columns property.
     */
    public void setColumns(@jakarta.annotation.Nullable final Double value) {
        this.columns = value;
    }
    /**
     * Sets the display property value. The display property
     * @param value Value to set for the display property.
     */
    public void setDisplay(@jakarta.annotation.Nullable final CustomFieldGroupConfigDisplay value) {
        this.display = value;
    }
    /**
     * Sets the fields property value. The fields property
     * @param value Value to set for the fields property.
     */
    public void setFields(@jakarta.annotation.Nullable final Object value) {
        this.fields = value;
    }
    /**
     * Sets the overflow property value. The overflow property
     * @param value Value to set for the overflow property.
     */
    public void setOverflow(@jakarta.annotation.Nullable final CustomFieldGroupConfigOverflow value) {
        this.overflow = value;
    }
    /**
     * Sets the separator property value. The separator property
     * @param value Value to set for the separator property.
     */
    public void setSeparator(@jakarta.annotation.Nullable final Boolean value) {
        this.separator = value;
    }
    /**
     * Sets the showTitle property value. The showTitle property
     * @param value Value to set for the showTitle property.
     */
    public void setShowTitle(@jakarta.annotation.Nullable final Boolean value) {
        this.showTitle = value;
    }
}
