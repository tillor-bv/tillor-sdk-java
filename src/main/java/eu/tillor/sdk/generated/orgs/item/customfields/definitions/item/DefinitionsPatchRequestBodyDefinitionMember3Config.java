package eu.tillor.sdk.generated.orgs.item.customfields.definitions.item;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class DefinitionsPatchRequestBodyDefinitionMember3Config implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The display property
     */
    private DefinitionsPatchRequestBodyDefinitionMember3ConfigDisplay display;
    /**
     * The errorMessage property
     */
    private String errorMessage;
    /**
     * The integer property
     */
    private Boolean integer;
    /**
     * The max property
     */
    private Double max;
    /**
     * The maxDecimals property
     */
    private Integer maxDecimals;
    /**
     * The min property
     */
    private Double min;
    /**
     * The placeholder property
     */
    private String placeholder;
    /**
     * The step property
     */
    private Double step;
    /**
     * Instantiates a new {@link DefinitionsPatchRequestBodyDefinitionMember3Config} and sets the default values.
     */
    public DefinitionsPatchRequestBodyDefinitionMember3Config() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link DefinitionsPatchRequestBodyDefinitionMember3Config}
     */
    @jakarta.annotation.Nonnull
    public static DefinitionsPatchRequestBodyDefinitionMember3Config createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new DefinitionsPatchRequestBodyDefinitionMember3Config();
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
     * Gets the display property value. The display property
     * @return a {@link DefinitionsPatchRequestBodyDefinitionMember3ConfigDisplay}
     */
    @jakarta.annotation.Nullable
    public DefinitionsPatchRequestBodyDefinitionMember3ConfigDisplay getDisplay() {
        return this.display;
    }
    /**
     * Gets the errorMessage property value. The errorMessage property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getErrorMessage() {
        return this.errorMessage;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(8);
        deserializerMap.put("display", (n) -> { this.setDisplay(n.getEnumValue(DefinitionsPatchRequestBodyDefinitionMember3ConfigDisplay::forValue)); });
        deserializerMap.put("errorMessage", (n) -> { this.setErrorMessage(n.getStringValue()); });
        deserializerMap.put("integer", (n) -> { this.setInteger(n.getBooleanValue()); });
        deserializerMap.put("max", (n) -> { this.setMax(n.getDoubleValue()); });
        deserializerMap.put("maxDecimals", (n) -> { this.setMaxDecimals(n.getIntegerValue()); });
        deserializerMap.put("min", (n) -> { this.setMin(n.getDoubleValue()); });
        deserializerMap.put("placeholder", (n) -> { this.setPlaceholder(n.getStringValue()); });
        deserializerMap.put("step", (n) -> { this.setStep(n.getDoubleValue()); });
        return deserializerMap;
    }
    /**
     * Gets the integer property value. The integer property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getInteger() {
        return this.integer;
    }
    /**
     * Gets the max property value. The max property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getMax() {
        return this.max;
    }
    /**
     * Gets the maxDecimals property value. The maxDecimals property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getMaxDecimals() {
        return this.maxDecimals;
    }
    /**
     * Gets the min property value. The min property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getMin() {
        return this.min;
    }
    /**
     * Gets the placeholder property value. The placeholder property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getPlaceholder() {
        return this.placeholder;
    }
    /**
     * Gets the step property value. The step property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getStep() {
        return this.step;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeEnumValue("display", this.getDisplay());
        writer.writeStringValue("errorMessage", this.getErrorMessage());
        writer.writeBooleanValue("integer", this.getInteger());
        writer.writeDoubleValue("max", this.getMax());
        writer.writeIntegerValue("maxDecimals", this.getMaxDecimals());
        writer.writeDoubleValue("min", this.getMin());
        writer.writeStringValue("placeholder", this.getPlaceholder());
        writer.writeDoubleValue("step", this.getStep());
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
     * Sets the display property value. The display property
     * @param value Value to set for the display property.
     */
    public void setDisplay(@jakarta.annotation.Nullable final DefinitionsPatchRequestBodyDefinitionMember3ConfigDisplay value) {
        this.display = value;
    }
    /**
     * Sets the errorMessage property value. The errorMessage property
     * @param value Value to set for the errorMessage property.
     */
    public void setErrorMessage(@jakarta.annotation.Nullable final String value) {
        this.errorMessage = value;
    }
    /**
     * Sets the integer property value. The integer property
     * @param value Value to set for the integer property.
     */
    public void setInteger(@jakarta.annotation.Nullable final Boolean value) {
        this.integer = value;
    }
    /**
     * Sets the max property value. The max property
     * @param value Value to set for the max property.
     */
    public void setMax(@jakarta.annotation.Nullable final Double value) {
        this.max = value;
    }
    /**
     * Sets the maxDecimals property value. The maxDecimals property
     * @param value Value to set for the maxDecimals property.
     */
    public void setMaxDecimals(@jakarta.annotation.Nullable final Integer value) {
        this.maxDecimals = value;
    }
    /**
     * Sets the min property value. The min property
     * @param value Value to set for the min property.
     */
    public void setMin(@jakarta.annotation.Nullable final Double value) {
        this.min = value;
    }
    /**
     * Sets the placeholder property value. The placeholder property
     * @param value Value to set for the placeholder property.
     */
    public void setPlaceholder(@jakarta.annotation.Nullable final String value) {
        this.placeholder = value;
    }
    /**
     * Sets the step property value. The step property
     * @param value Value to set for the step property.
     */
    public void setStep(@jakarta.annotation.Nullable final Double value) {
        this.step = value;
    }
}
