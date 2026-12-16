package eu.tillor.sdk.generated.orgs.item.ledgeropeningbalances.importescaped;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class ImportPostResponse implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The created property
     */
    private Double created;
    /**
     * The skipped property
     */
    private Double skipped;
    /**
     * The unchanged property
     */
    private Double unchanged;
    /**
     * The updated property
     */
    private Double updated;
    /**
     * Instantiates a new {@link ImportPostResponse} and sets the default values.
     */
    public ImportPostResponse() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link ImportPostResponse}
     */
    @jakarta.annotation.Nonnull
    public static ImportPostResponse createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new ImportPostResponse();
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
     * Gets the created property value. The created property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getCreated() {
        return this.created;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(4);
        deserializerMap.put("created", (n) -> { this.setCreated(n.getDoubleValue()); });
        deserializerMap.put("skipped", (n) -> { this.setSkipped(n.getDoubleValue()); });
        deserializerMap.put("unchanged", (n) -> { this.setUnchanged(n.getDoubleValue()); });
        deserializerMap.put("updated", (n) -> { this.setUpdated(n.getDoubleValue()); });
        return deserializerMap;
    }
    /**
     * Gets the skipped property value. The skipped property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getSkipped() {
        return this.skipped;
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
     * Gets the updated property value. The updated property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getUpdated() {
        return this.updated;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeDoubleValue("created", this.getCreated());
        writer.writeDoubleValue("skipped", this.getSkipped());
        writer.writeDoubleValue("unchanged", this.getUnchanged());
        writer.writeDoubleValue("updated", this.getUpdated());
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
     * Sets the created property value. The created property
     * @param value Value to set for the created property.
     */
    public void setCreated(@jakarta.annotation.Nullable final Double value) {
        this.created = value;
    }
    /**
     * Sets the skipped property value. The skipped property
     * @param value Value to set for the skipped property.
     */
    public void setSkipped(@jakarta.annotation.Nullable final Double value) {
        this.skipped = value;
    }
    /**
     * Sets the unchanged property value. The unchanged property
     * @param value Value to set for the unchanged property.
     */
    public void setUnchanged(@jakarta.annotation.Nullable final Double value) {
        this.unchanged = value;
    }
    /**
     * Sets the updated property value. The updated property
     * @param value Value to set for the updated property.
     */
    public void setUpdated(@jakarta.annotation.Nullable final Double value) {
        this.updated = value;
    }
}
