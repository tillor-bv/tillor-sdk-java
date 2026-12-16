package eu.tillor.sdk.generated.orgs.item.customfields.definitions.item;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class DefinitionsPatchRequestBodyDefinitionMember6Config implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The errorMessage property
     */
    private String errorMessage;
    /**
     * The max property
     */
    private String max;
    /**
     * The min property
     */
    private String min;
    /**
     * The notInFuture property
     */
    private Boolean notInFuture;
    /**
     * The notInPast property
     */
    private Boolean notInPast;
    /**
     * The placeholder property
     */
    private String placeholder;
    /**
     * The withinDays property
     */
    private Integer withinDays;
    /**
     * Instantiates a new {@link DefinitionsPatchRequestBodyDefinitionMember6Config} and sets the default values.
     */
    public DefinitionsPatchRequestBodyDefinitionMember6Config() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link DefinitionsPatchRequestBodyDefinitionMember6Config}
     */
    @jakarta.annotation.Nonnull
    public static DefinitionsPatchRequestBodyDefinitionMember6Config createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new DefinitionsPatchRequestBodyDefinitionMember6Config();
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(7);
        deserializerMap.put("errorMessage", (n) -> { this.setErrorMessage(n.getStringValue()); });
        deserializerMap.put("max", (n) -> { this.setMax(n.getStringValue()); });
        deserializerMap.put("min", (n) -> { this.setMin(n.getStringValue()); });
        deserializerMap.put("notInFuture", (n) -> { this.setNotInFuture(n.getBooleanValue()); });
        deserializerMap.put("notInPast", (n) -> { this.setNotInPast(n.getBooleanValue()); });
        deserializerMap.put("placeholder", (n) -> { this.setPlaceholder(n.getStringValue()); });
        deserializerMap.put("withinDays", (n) -> { this.setWithinDays(n.getIntegerValue()); });
        return deserializerMap;
    }
    /**
     * Gets the max property value. The max property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getMax() {
        return this.max;
    }
    /**
     * Gets the min property value. The min property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getMin() {
        return this.min;
    }
    /**
     * Gets the notInFuture property value. The notInFuture property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getNotInFuture() {
        return this.notInFuture;
    }
    /**
     * Gets the notInPast property value. The notInPast property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getNotInPast() {
        return this.notInPast;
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
     * Gets the withinDays property value. The withinDays property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getWithinDays() {
        return this.withinDays;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("errorMessage", this.getErrorMessage());
        writer.writeStringValue("max", this.getMax());
        writer.writeStringValue("min", this.getMin());
        writer.writeBooleanValue("notInFuture", this.getNotInFuture());
        writer.writeBooleanValue("notInPast", this.getNotInPast());
        writer.writeStringValue("placeholder", this.getPlaceholder());
        writer.writeIntegerValue("withinDays", this.getWithinDays());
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
     * Sets the max property value. The max property
     * @param value Value to set for the max property.
     */
    public void setMax(@jakarta.annotation.Nullable final String value) {
        this.max = value;
    }
    /**
     * Sets the min property value. The min property
     * @param value Value to set for the min property.
     */
    public void setMin(@jakarta.annotation.Nullable final String value) {
        this.min = value;
    }
    /**
     * Sets the notInFuture property value. The notInFuture property
     * @param value Value to set for the notInFuture property.
     */
    public void setNotInFuture(@jakarta.annotation.Nullable final Boolean value) {
        this.notInFuture = value;
    }
    /**
     * Sets the notInPast property value. The notInPast property
     * @param value Value to set for the notInPast property.
     */
    public void setNotInPast(@jakarta.annotation.Nullable final Boolean value) {
        this.notInPast = value;
    }
    /**
     * Sets the placeholder property value. The placeholder property
     * @param value Value to set for the placeholder property.
     */
    public void setPlaceholder(@jakarta.annotation.Nullable final String value) {
        this.placeholder = value;
    }
    /**
     * Sets the withinDays property value. The withinDays property
     * @param value Value to set for the withinDays property.
     */
    public void setWithinDays(@jakarta.annotation.Nullable final Integer value) {
        this.withinDays = value;
    }
}
