package eu.tillor.sdk.generated.orgs.item.customfields.definitions.item.convert.preview;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class PreviewGetResponse implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The converted property
     */
    private Double converted;
    /**
     * The dependents property
     */
    private java.util.List<PreviewGetResponseDependents> dependents;
    /**
     * The failed property
     */
    private Double failed;
    /**
     * The failures property
     */
    private java.util.List<PreviewGetResponseFailures> failures;
    /**
     * The from property
     */
    private PreviewGetResponseFrom from;
    /**
     * The newOptions property
     */
    private java.util.List<String> newOptions;
    /**
     * The to property
     */
    private PreviewGetResponseTo to;
    /**
     * The total property
     */
    private Double total;
    /**
     * The unchanged property
     */
    private Double unchanged;
    /**
     * Instantiates a new {@link PreviewGetResponse} and sets the default values.
     */
    public PreviewGetResponse() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link PreviewGetResponse}
     */
    @jakarta.annotation.Nonnull
    public static PreviewGetResponse createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new PreviewGetResponse();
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
     * Gets the converted property value. The converted property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getConverted() {
        return this.converted;
    }
    /**
     * Gets the dependents property value. The dependents property
     * @return a {@link java.util.List<PreviewGetResponseDependents>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<PreviewGetResponseDependents> getDependents() {
        return this.dependents;
    }
    /**
     * Gets the failed property value. The failed property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getFailed() {
        return this.failed;
    }
    /**
     * Gets the failures property value. The failures property
     * @return a {@link java.util.List<PreviewGetResponseFailures>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<PreviewGetResponseFailures> getFailures() {
        return this.failures;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(9);
        deserializerMap.put("converted", (n) -> { this.setConverted(n.getDoubleValue()); });
        deserializerMap.put("dependents", (n) -> { this.setDependents(n.getCollectionOfObjectValues(PreviewGetResponseDependents::createFromDiscriminatorValue)); });
        deserializerMap.put("failed", (n) -> { this.setFailed(n.getDoubleValue()); });
        deserializerMap.put("failures", (n) -> { this.setFailures(n.getCollectionOfObjectValues(PreviewGetResponseFailures::createFromDiscriminatorValue)); });
        deserializerMap.put("from", (n) -> { this.setFrom(n.getEnumValue(PreviewGetResponseFrom::forValue)); });
        deserializerMap.put("newOptions", (n) -> { this.setNewOptions(n.getCollectionOfPrimitiveValues(String.class)); });
        deserializerMap.put("to", (n) -> { this.setTo(n.getEnumValue(PreviewGetResponseTo::forValue)); });
        deserializerMap.put("total", (n) -> { this.setTotal(n.getDoubleValue()); });
        deserializerMap.put("unchanged", (n) -> { this.setUnchanged(n.getDoubleValue()); });
        return deserializerMap;
    }
    /**
     * Gets the from property value. The from property
     * @return a {@link PreviewGetResponseFrom}
     */
    @jakarta.annotation.Nullable
    public PreviewGetResponseFrom getFrom() {
        return this.from;
    }
    /**
     * Gets the newOptions property value. The newOptions property
     * @return a {@link java.util.List<String>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<String> getNewOptions() {
        return this.newOptions;
    }
    /**
     * Gets the to property value. The to property
     * @return a {@link PreviewGetResponseTo}
     */
    @jakarta.annotation.Nullable
    public PreviewGetResponseTo getTo() {
        return this.to;
    }
    /**
     * Gets the total property value. The total property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getTotal() {
        return this.total;
    }
    /**
     * Gets the unchanged property value. The unchanged property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getUnchanged() {
        return this.unchanged;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeDoubleValue("converted", this.getConverted());
        writer.writeCollectionOfObjectValues("dependents", this.getDependents());
        writer.writeDoubleValue("failed", this.getFailed());
        writer.writeCollectionOfObjectValues("failures", this.getFailures());
        writer.writeEnumValue("from", this.getFrom());
        writer.writeCollectionOfPrimitiveValues("newOptions", this.getNewOptions());
        writer.writeEnumValue("to", this.getTo());
        writer.writeDoubleValue("total", this.getTotal());
        writer.writeDoubleValue("unchanged", this.getUnchanged());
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
     * Sets the converted property value. The converted property
     * @param value Value to set for the converted property.
     */
    public void setConverted(@jakarta.annotation.Nullable final Double value) {
        this.converted = value;
    }
    /**
     * Sets the dependents property value. The dependents property
     * @param value Value to set for the dependents property.
     */
    public void setDependents(@jakarta.annotation.Nullable final java.util.List<PreviewGetResponseDependents> value) {
        this.dependents = value;
    }
    /**
     * Sets the failed property value. The failed property
     * @param value Value to set for the failed property.
     */
    public void setFailed(@jakarta.annotation.Nullable final Double value) {
        this.failed = value;
    }
    /**
     * Sets the failures property value. The failures property
     * @param value Value to set for the failures property.
     */
    public void setFailures(@jakarta.annotation.Nullable final java.util.List<PreviewGetResponseFailures> value) {
        this.failures = value;
    }
    /**
     * Sets the from property value. The from property
     * @param value Value to set for the from property.
     */
    public void setFrom(@jakarta.annotation.Nullable final PreviewGetResponseFrom value) {
        this.from = value;
    }
    /**
     * Sets the newOptions property value. The newOptions property
     * @param value Value to set for the newOptions property.
     */
    public void setNewOptions(@jakarta.annotation.Nullable final java.util.List<String> value) {
        this.newOptions = value;
    }
    /**
     * Sets the to property value. The to property
     * @param value Value to set for the to property.
     */
    public void setTo(@jakarta.annotation.Nullable final PreviewGetResponseTo value) {
        this.to = value;
    }
    /**
     * Sets the total property value. The total property
     * @param value Value to set for the total property.
     */
    public void setTotal(@jakarta.annotation.Nullable final Double value) {
        this.total = value;
    }
    /**
     * Sets the unchanged property value. The unchanged property
     * @param value Value to set for the unchanged property.
     */
    public void setUnchanged(@jakarta.annotation.Nullable final Double value) {
        this.unchanged = value;
    }
}
