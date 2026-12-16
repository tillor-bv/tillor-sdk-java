package eu.tillor.sdk.generated.orgs.item.customfields.definitions.item;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class DefinitionsPatchRequestBodyDefinitionMember12Config implements AdditionalDataHolder, Parsable {
    /**
     * The accept property
     */
    private java.util.List<String> accept;
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The errorMessage property
     */
    private String errorMessage;
    /**
     * The maxFiles property
     */
    private Integer maxFiles;
    /**
     * The maxSizeMb property
     */
    private Double maxSizeMb;
    /**
     * The minFiles property
     */
    private Integer minFiles;
    /**
     * The multiple property
     */
    private Boolean multiple;
    /**
     * Instantiates a new {@link DefinitionsPatchRequestBodyDefinitionMember12Config} and sets the default values.
     */
    public DefinitionsPatchRequestBodyDefinitionMember12Config() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link DefinitionsPatchRequestBodyDefinitionMember12Config}
     */
    @jakarta.annotation.Nonnull
    public static DefinitionsPatchRequestBodyDefinitionMember12Config createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new DefinitionsPatchRequestBodyDefinitionMember12Config();
    }
    /**
     * Gets the accept property value. The accept property
     * @return a {@link java.util.List<String>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<String> getAccept() {
        return this.accept;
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
        deserializerMap.put("accept", (n) -> { this.setAccept(n.getCollectionOfPrimitiveValues(String.class)); });
        deserializerMap.put("errorMessage", (n) -> { this.setErrorMessage(n.getStringValue()); });
        deserializerMap.put("maxFiles", (n) -> { this.setMaxFiles(n.getIntegerValue()); });
        deserializerMap.put("maxSizeMb", (n) -> { this.setMaxSizeMb(n.getDoubleValue()); });
        deserializerMap.put("minFiles", (n) -> { this.setMinFiles(n.getIntegerValue()); });
        deserializerMap.put("multiple", (n) -> { this.setMultiple(n.getBooleanValue()); });
        return deserializerMap;
    }
    /**
     * Gets the maxFiles property value. The maxFiles property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getMaxFiles() {
        return this.maxFiles;
    }
    /**
     * Gets the maxSizeMb property value. The maxSizeMb property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getMaxSizeMb() {
        return this.maxSizeMb;
    }
    /**
     * Gets the minFiles property value. The minFiles property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getMinFiles() {
        return this.minFiles;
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
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeCollectionOfPrimitiveValues("accept", this.getAccept());
        writer.writeStringValue("errorMessage", this.getErrorMessage());
        writer.writeIntegerValue("maxFiles", this.getMaxFiles());
        writer.writeDoubleValue("maxSizeMb", this.getMaxSizeMb());
        writer.writeIntegerValue("minFiles", this.getMinFiles());
        writer.writeBooleanValue("multiple", this.getMultiple());
        writer.writeAdditionalData(eu.tillor.sdk.internal.Json.nodeValues(this.getAdditionalData()));
    }
    /**
     * Sets the accept property value. The accept property
     * @param value Value to set for the accept property.
     */
    public void setAccept(@jakarta.annotation.Nullable final java.util.List<String> value) {
        this.accept = value;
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
     * Sets the maxFiles property value. The maxFiles property
     * @param value Value to set for the maxFiles property.
     */
    public void setMaxFiles(@jakarta.annotation.Nullable final Integer value) {
        this.maxFiles = value;
    }
    /**
     * Sets the maxSizeMb property value. The maxSizeMb property
     * @param value Value to set for the maxSizeMb property.
     */
    public void setMaxSizeMb(@jakarta.annotation.Nullable final Double value) {
        this.maxSizeMb = value;
    }
    /**
     * Sets the minFiles property value. The minFiles property
     * @param value Value to set for the minFiles property.
     */
    public void setMinFiles(@jakarta.annotation.Nullable final Integer value) {
        this.minFiles = value;
    }
    /**
     * Sets the multiple property value. The multiple property
     * @param value Value to set for the multiple property.
     */
    public void setMultiple(@jakarta.annotation.Nullable final Boolean value) {
        this.multiple = value;
    }
}
