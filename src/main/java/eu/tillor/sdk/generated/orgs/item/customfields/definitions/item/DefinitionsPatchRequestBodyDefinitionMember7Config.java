package eu.tillor.sdk.generated.orgs.item.customfields.definitions.item;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class DefinitionsPatchRequestBodyDefinitionMember7Config implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The enumId property
     */
    private String enumId;
    /**
     * The errorMessage property
     */
    private String errorMessage;
    /**
     * The maxSelected property
     */
    private Integer maxSelected;
    /**
     * The minSelected property
     */
    private Integer minSelected;
    /**
     * The options property
     */
    private java.util.List<DefinitionsPatchRequestBodyDefinitionMember7ConfigOptions> options;
    /**
     * Instantiates a new {@link DefinitionsPatchRequestBodyDefinitionMember7Config} and sets the default values.
     */
    public DefinitionsPatchRequestBodyDefinitionMember7Config() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link DefinitionsPatchRequestBodyDefinitionMember7Config}
     */
    @jakarta.annotation.Nonnull
    public static DefinitionsPatchRequestBodyDefinitionMember7Config createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new DefinitionsPatchRequestBodyDefinitionMember7Config();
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
     * Gets the enumId property value. The enumId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getEnumId() {
        return this.enumId;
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(5);
        deserializerMap.put("enumId", (n) -> { this.setEnumId(n.getStringValue()); });
        deserializerMap.put("errorMessage", (n) -> { this.setErrorMessage(n.getStringValue()); });
        deserializerMap.put("maxSelected", (n) -> { this.setMaxSelected(n.getIntegerValue()); });
        deserializerMap.put("minSelected", (n) -> { this.setMinSelected(n.getIntegerValue()); });
        deserializerMap.put("options", (n) -> { this.setOptions(n.getCollectionOfObjectValues(DefinitionsPatchRequestBodyDefinitionMember7ConfigOptions::createFromDiscriminatorValue)); });
        return deserializerMap;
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
     * Gets the options property value. The options property
     * @return a {@link java.util.List<DefinitionsPatchRequestBodyDefinitionMember7ConfigOptions>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<DefinitionsPatchRequestBodyDefinitionMember7ConfigOptions> getOptions() {
        return this.options;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("enumId", this.getEnumId());
        writer.writeStringValue("errorMessage", this.getErrorMessage());
        writer.writeIntegerValue("maxSelected", this.getMaxSelected());
        writer.writeIntegerValue("minSelected", this.getMinSelected());
        writer.writeCollectionOfObjectValues("options", this.getOptions());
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
     * Sets the enumId property value. The enumId property
     * @param value Value to set for the enumId property.
     */
    public void setEnumId(@jakarta.annotation.Nullable final String value) {
        this.enumId = value;
    }
    /**
     * Sets the errorMessage property value. The errorMessage property
     * @param value Value to set for the errorMessage property.
     */
    public void setErrorMessage(@jakarta.annotation.Nullable final String value) {
        this.errorMessage = value;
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
     * Sets the options property value. The options property
     * @param value Value to set for the options property.
     */
    public void setOptions(@jakarta.annotation.Nullable final java.util.List<DefinitionsPatchRequestBodyDefinitionMember7ConfigOptions> value) {
        this.options = value;
    }
}
