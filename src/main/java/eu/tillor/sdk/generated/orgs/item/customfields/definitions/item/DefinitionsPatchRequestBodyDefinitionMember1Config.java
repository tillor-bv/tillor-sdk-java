package eu.tillor.sdk.generated.orgs.item.customfields.definitions.item;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class DefinitionsPatchRequestBodyDefinitionMember1Config implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The errorMessage property
     */
    private String errorMessage;
    /**
     * The format property
     */
    private DefinitionsPatchRequestBodyDefinitionMember1ConfigFormat format;
    /**
     * The maxLength property
     */
    private Integer maxLength;
    /**
     * The minLength property
     */
    private Integer minLength;
    /**
     * The pattern property
     */
    private String pattern;
    /**
     * The placeholder property
     */
    private String placeholder;
    /**
     * Instantiates a new {@link DefinitionsPatchRequestBodyDefinitionMember1Config} and sets the default values.
     */
    public DefinitionsPatchRequestBodyDefinitionMember1Config() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link DefinitionsPatchRequestBodyDefinitionMember1Config}
     */
    @jakarta.annotation.Nonnull
    public static DefinitionsPatchRequestBodyDefinitionMember1Config createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new DefinitionsPatchRequestBodyDefinitionMember1Config();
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(6);
        deserializerMap.put("errorMessage", (n) -> { this.setErrorMessage(n.getStringValue()); });
        deserializerMap.put("format", (n) -> { this.setFormat(n.getEnumValue(DefinitionsPatchRequestBodyDefinitionMember1ConfigFormat::forValue)); });
        deserializerMap.put("maxLength", (n) -> { this.setMaxLength(n.getIntegerValue()); });
        deserializerMap.put("minLength", (n) -> { this.setMinLength(n.getIntegerValue()); });
        deserializerMap.put("pattern", (n) -> { this.setPattern(n.getStringValue()); });
        deserializerMap.put("placeholder", (n) -> { this.setPlaceholder(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the format property value. The format property
     * @return a {@link DefinitionsPatchRequestBodyDefinitionMember1ConfigFormat}
     */
    @jakarta.annotation.Nullable
    public DefinitionsPatchRequestBodyDefinitionMember1ConfigFormat getFormat() {
        return this.format;
    }
    /**
     * Gets the maxLength property value. The maxLength property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getMaxLength() {
        return this.maxLength;
    }
    /**
     * Gets the minLength property value. The minLength property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getMinLength() {
        return this.minLength;
    }
    /**
     * Gets the pattern property value. The pattern property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getPattern() {
        return this.pattern;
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
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("errorMessage", this.getErrorMessage());
        writer.writeEnumValue("format", this.getFormat());
        writer.writeIntegerValue("maxLength", this.getMaxLength());
        writer.writeIntegerValue("minLength", this.getMinLength());
        writer.writeStringValue("pattern", this.getPattern());
        writer.writeStringValue("placeholder", this.getPlaceholder());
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
     * Sets the errorMessage property value. The errorMessage property
     * @param value Value to set for the errorMessage property.
     */
    public void setErrorMessage(@jakarta.annotation.Nullable final String value) {
        this.errorMessage = value;
    }
    /**
     * Sets the format property value. The format property
     * @param value Value to set for the format property.
     */
    public void setFormat(@jakarta.annotation.Nullable final DefinitionsPatchRequestBodyDefinitionMember1ConfigFormat value) {
        this.format = value;
    }
    /**
     * Sets the maxLength property value. The maxLength property
     * @param value Value to set for the maxLength property.
     */
    public void setMaxLength(@jakarta.annotation.Nullable final Integer value) {
        this.maxLength = value;
    }
    /**
     * Sets the minLength property value. The minLength property
     * @param value Value to set for the minLength property.
     */
    public void setMinLength(@jakarta.annotation.Nullable final Integer value) {
        this.minLength = value;
    }
    /**
     * Sets the pattern property value. The pattern property
     * @param value Value to set for the pattern property.
     */
    public void setPattern(@jakarta.annotation.Nullable final String value) {
        this.pattern = value;
    }
    /**
     * Sets the placeholder property value. The placeholder property
     * @param value Value to set for the placeholder property.
     */
    public void setPlaceholder(@jakarta.annotation.Nullable final String value) {
        this.placeholder = value;
    }
}
