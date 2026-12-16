package eu.tillor.sdk.generated.orgs.item.automations.item.versions;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class Versions implements AdditionalDataHolder, Parsable {
    /**
     * The actorKind property
     */
    private VersionsActorKind actorKind;
    /**
     * The added property
     */
    private Double added;
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The author property
     */
    private String author;
    /**
     * The changed property
     */
    private Double changed;
    /**
     * The createdAt property
     */
    private OffsetDateTime createdAt;
    /**
     * The first property
     */
    private Boolean first;
    /**
     * The id property
     */
    private String id;
    /**
     * The rearranged property
     */
    private Boolean rearranged;
    /**
     * The removed property
     */
    private Double removed;
    /**
     * The stepCount property
     */
    private Double stepCount;
    /**
     * Instantiates a new {@link Versions} and sets the default values.
     */
    public Versions() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link Versions}
     */
    @jakarta.annotation.Nonnull
    public static Versions createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new Versions();
    }
    /**
     * Gets the actorKind property value. The actorKind property
     * @return a {@link VersionsActorKind}
     */
    @jakarta.annotation.Nullable
    public VersionsActorKind getActorKind() {
        return this.actorKind;
    }
    /**
     * Gets the added property value. The added property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getAdded() {
        return this.added;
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
     * Gets the author property value. The author property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getAuthor() {
        return this.author;
    }
    /**
     * Gets the changed property value. The changed property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getChanged() {
        return this.changed;
    }
    /**
     * Gets the createdAt property value. The createdAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getCreatedAt() {
        return this.createdAt;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(10);
        deserializerMap.put("actorKind", (n) -> { this.setActorKind(n.getEnumValue(VersionsActorKind::forValue)); });
        deserializerMap.put("added", (n) -> { this.setAdded(n.getDoubleValue()); });
        deserializerMap.put("author", (n) -> { this.setAuthor(n.getStringValue()); });
        deserializerMap.put("changed", (n) -> { this.setChanged(n.getDoubleValue()); });
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("first", (n) -> { this.setFirst(n.getBooleanValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("rearranged", (n) -> { this.setRearranged(n.getBooleanValue()); });
        deserializerMap.put("removed", (n) -> { this.setRemoved(n.getDoubleValue()); });
        deserializerMap.put("stepCount", (n) -> { this.setStepCount(n.getDoubleValue()); });
        return deserializerMap;
    }
    /**
     * Gets the first property value. The first property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getFirst() {
        return this.first;
    }
    /**
     * Gets the id property value. The id property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getId() {
        return this.id;
    }
    /**
     * Gets the rearranged property value. The rearranged property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getRearranged() {
        return this.rearranged;
    }
    /**
     * Gets the removed property value. The removed property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getRemoved() {
        return this.removed;
    }
    /**
     * Gets the stepCount property value. The stepCount property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getStepCount() {
        return this.stepCount;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeEnumValue("actorKind", this.getActorKind());
        writer.writeDoubleValue("added", this.getAdded());
        writer.writeStringValue("author", this.getAuthor());
        writer.writeDoubleValue("changed", this.getChanged());
        writer.writeOffsetDateTimeValue("createdAt", this.getCreatedAt());
        writer.writeBooleanValue("first", this.getFirst());
        writer.writeStringValue("id", this.getId());
        writer.writeBooleanValue("rearranged", this.getRearranged());
        writer.writeDoubleValue("removed", this.getRemoved());
        writer.writeDoubleValue("stepCount", this.getStepCount());
        writer.writeAdditionalData(eu.tillor.sdk.internal.Json.nodeValues(this.getAdditionalData()));
    }
    /**
     * Sets the actorKind property value. The actorKind property
     * @param value Value to set for the actorKind property.
     */
    public void setActorKind(@jakarta.annotation.Nullable final VersionsActorKind value) {
        this.actorKind = value;
    }
    /**
     * Sets the added property value. The added property
     * @param value Value to set for the added property.
     */
    public void setAdded(@jakarta.annotation.Nullable final Double value) {
        this.added = value;
    }
    /**
     * Sets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @param value Value to set for the AdditionalData property.
     */
    public void setAdditionalData(@jakarta.annotation.Nullable final Map<String, Object> value) {
        this.additionalData = value;
    }
    /**
     * Sets the author property value. The author property
     * @param value Value to set for the author property.
     */
    public void setAuthor(@jakarta.annotation.Nullable final String value) {
        this.author = value;
    }
    /**
     * Sets the changed property value. The changed property
     * @param value Value to set for the changed property.
     */
    public void setChanged(@jakarta.annotation.Nullable final Double value) {
        this.changed = value;
    }
    /**
     * Sets the createdAt property value. The createdAt property
     * @param value Value to set for the createdAt property.
     */
    public void setCreatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.createdAt = value;
    }
    /**
     * Sets the first property value. The first property
     * @param value Value to set for the first property.
     */
    public void setFirst(@jakarta.annotation.Nullable final Boolean value) {
        this.first = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the rearranged property value. The rearranged property
     * @param value Value to set for the rearranged property.
     */
    public void setRearranged(@jakarta.annotation.Nullable final Boolean value) {
        this.rearranged = value;
    }
    /**
     * Sets the removed property value. The removed property
     * @param value Value to set for the removed property.
     */
    public void setRemoved(@jakarta.annotation.Nullable final Double value) {
        this.removed = value;
    }
    /**
     * Sets the stepCount property value. The stepCount property
     * @param value Value to set for the stepCount property.
     */
    public void setStepCount(@jakarta.annotation.Nullable final Double value) {
        this.stepCount = value;
    }
}
