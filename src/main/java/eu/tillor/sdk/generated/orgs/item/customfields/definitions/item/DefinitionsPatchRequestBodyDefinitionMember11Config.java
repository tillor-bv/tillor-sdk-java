package eu.tillor.sdk.generated.orgs.item.customfields.definitions.item;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import com.microsoft.kiota.serialization.UntypedNode;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class DefinitionsPatchRequestBodyDefinitionMember11Config implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The errorMessage property
     */
    private String errorMessage;
    /**
     * The fields property
     */
    private Object fields;
    /**
     * The maxItems property
     */
    private Integer maxItems;
    /**
     * The minItems property
     */
    private Integer minItems;
    /**
     * Instantiates a new {@link DefinitionsPatchRequestBodyDefinitionMember11Config} and sets the default values.
     */
    public DefinitionsPatchRequestBodyDefinitionMember11Config() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link DefinitionsPatchRequestBodyDefinitionMember11Config}
     */
    @jakarta.annotation.Nonnull
    public static DefinitionsPatchRequestBodyDefinitionMember11Config createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new DefinitionsPatchRequestBodyDefinitionMember11Config();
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(4);
        deserializerMap.put("errorMessage", (n) -> { this.setErrorMessage(n.getStringValue()); });
        deserializerMap.put("fields", (n) -> { this.setFields(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        deserializerMap.put("maxItems", (n) -> { this.setMaxItems(n.getIntegerValue()); });
        deserializerMap.put("minItems", (n) -> { this.setMinItems(n.getIntegerValue()); });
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
     * Gets the maxItems property value. The maxItems property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getMaxItems() {
        return this.maxItems;
    }
    /**
     * Gets the minItems property value. The minItems property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getMinItems() {
        return this.minItems;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("errorMessage", this.getErrorMessage());
        writer.writeObjectValue("fields", eu.tillor.sdk.internal.Json.toNode(this.getFields()));
        writer.writeIntegerValue("maxItems", this.getMaxItems());
        writer.writeIntegerValue("minItems", this.getMinItems());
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
     * Sets the fields property value. The fields property
     * @param value Value to set for the fields property.
     */
    public void setFields(@jakarta.annotation.Nullable final Object value) {
        this.fields = value;
    }
    /**
     * Sets the maxItems property value. The maxItems property
     * @param value Value to set for the maxItems property.
     */
    public void setMaxItems(@jakarta.annotation.Nullable final Integer value) {
        this.maxItems = value;
    }
    /**
     * Sets the minItems property value. The minItems property
     * @param value Value to set for the minItems property.
     */
    public void setMinItems(@jakarta.annotation.Nullable final Integer value) {
        this.minItems = value;
    }
}
