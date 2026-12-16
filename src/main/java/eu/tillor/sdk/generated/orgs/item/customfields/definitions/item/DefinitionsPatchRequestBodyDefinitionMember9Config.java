package eu.tillor.sdk.generated.orgs.item.customfields.definitions.item;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class DefinitionsPatchRequestBodyDefinitionMember9Config implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The display property
     */
    private DefinitionsPatchRequestBodyDefinitionMember9ConfigDisplay display;
    /**
     * The errorMessage property
     */
    private String errorMessage;
    /**
     * The filter property
     */
    private String filter;
    /**
     * The maxSelected property
     */
    private Integer maxSelected;
    /**
     * The minSelected property
     */
    private Integer minSelected;
    /**
     * The multiple property
     */
    private Boolean multiple;
    /**
     * The placeholder property
     */
    private String placeholder;
    /**
     * The scope property
     */
    private DefinitionsPatchRequestBodyDefinitionMember9ConfigScope scope;
    /**
     * The target property
     */
    private DefinitionsPatchRequestBodyDefinitionMember9ConfigTarget target;
    /**
     * Instantiates a new {@link DefinitionsPatchRequestBodyDefinitionMember9Config} and sets the default values.
     */
    public DefinitionsPatchRequestBodyDefinitionMember9Config() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link DefinitionsPatchRequestBodyDefinitionMember9Config}
     */
    @jakarta.annotation.Nonnull
    public static DefinitionsPatchRequestBodyDefinitionMember9Config createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new DefinitionsPatchRequestBodyDefinitionMember9Config();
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
     * @return a {@link DefinitionsPatchRequestBodyDefinitionMember9ConfigDisplay}
     */
    @jakarta.annotation.Nullable
    public DefinitionsPatchRequestBodyDefinitionMember9ConfigDisplay getDisplay() {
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(9);
        deserializerMap.put("display", (n) -> { this.setDisplay(n.getEnumValue(DefinitionsPatchRequestBodyDefinitionMember9ConfigDisplay::forValue)); });
        deserializerMap.put("errorMessage", (n) -> { this.setErrorMessage(n.getStringValue()); });
        deserializerMap.put("filter", (n) -> { this.setFilter(n.getStringValue()); });
        deserializerMap.put("maxSelected", (n) -> { this.setMaxSelected(n.getIntegerValue()); });
        deserializerMap.put("minSelected", (n) -> { this.setMinSelected(n.getIntegerValue()); });
        deserializerMap.put("multiple", (n) -> { this.setMultiple(n.getBooleanValue()); });
        deserializerMap.put("placeholder", (n) -> { this.setPlaceholder(n.getStringValue()); });
        deserializerMap.put("scope", (n) -> { this.setScope(n.getEnumValue(DefinitionsPatchRequestBodyDefinitionMember9ConfigScope::forValue)); });
        deserializerMap.put("target", (n) -> { this.setTarget(n.getEnumValue(DefinitionsPatchRequestBodyDefinitionMember9ConfigTarget::forValue)); });
        return deserializerMap;
    }
    /**
     * Gets the filter property value. The filter property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getFilter() {
        return this.filter;
    }
    /**
     * Gets the maxSelected property value. The maxSelected property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getMaxSelected() {
        return this.maxSelected;
    }
    /**
     * Gets the minSelected property value. The minSelected property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getMinSelected() {
        return this.minSelected;
    }
    /**
     * Gets the multiple property value. The multiple property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getMultiple() {
        return this.multiple;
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
     * Gets the scope property value. The scope property
     * @return a {@link DefinitionsPatchRequestBodyDefinitionMember9ConfigScope}
     */
    @jakarta.annotation.Nullable
    public DefinitionsPatchRequestBodyDefinitionMember9ConfigScope getScope() {
        return this.scope;
    }
    /**
     * Gets the target property value. The target property
     * @return a {@link DefinitionsPatchRequestBodyDefinitionMember9ConfigTarget}
     */
    @jakarta.annotation.Nullable
    public DefinitionsPatchRequestBodyDefinitionMember9ConfigTarget getTarget() {
        return this.target;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeEnumValue("display", this.getDisplay());
        writer.writeStringValue("errorMessage", this.getErrorMessage());
        writer.writeStringValue("filter", this.getFilter());
        writer.writeIntegerValue("maxSelected", this.getMaxSelected());
        writer.writeIntegerValue("minSelected", this.getMinSelected());
        writer.writeBooleanValue("multiple", this.getMultiple());
        writer.writeStringValue("placeholder", this.getPlaceholder());
        writer.writeEnumValue("scope", this.getScope());
        writer.writeEnumValue("target", this.getTarget());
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
    public void setDisplay(@jakarta.annotation.Nullable final DefinitionsPatchRequestBodyDefinitionMember9ConfigDisplay value) {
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
     * Sets the filter property value. The filter property
     * @param value Value to set for the filter property.
     */
    public void setFilter(@jakarta.annotation.Nullable final String value) {
        this.filter = value;
    }
    /**
     * Sets the maxSelected property value. The maxSelected property
     * @param value Value to set for the maxSelected property.
     */
    public void setMaxSelected(@jakarta.annotation.Nullable final Integer value) {
        this.maxSelected = value;
    }
    /**
     * Sets the minSelected property value. The minSelected property
     * @param value Value to set for the minSelected property.
     */
    public void setMinSelected(@jakarta.annotation.Nullable final Integer value) {
        this.minSelected = value;
    }
    /**
     * Sets the multiple property value. The multiple property
     * @param value Value to set for the multiple property.
     */
    public void setMultiple(@jakarta.annotation.Nullable final Boolean value) {
        this.multiple = value;
    }
    /**
     * Sets the placeholder property value. The placeholder property
     * @param value Value to set for the placeholder property.
     */
    public void setPlaceholder(@jakarta.annotation.Nullable final String value) {
        this.placeholder = value;
    }
    /**
     * Sets the scope property value. The scope property
     * @param value Value to set for the scope property.
     */
    public void setScope(@jakarta.annotation.Nullable final DefinitionsPatchRequestBodyDefinitionMember9ConfigScope value) {
        this.scope = value;
    }
    /**
     * Sets the target property value. The target property
     * @param value Value to set for the target property.
     */
    public void setTarget(@jakarta.annotation.Nullable final DefinitionsPatchRequestBodyDefinitionMember9ConfigTarget value) {
        this.target = value;
    }
}
