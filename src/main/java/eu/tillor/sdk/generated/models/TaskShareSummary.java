package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class TaskShareSummary implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The createdAt property
     */
    private OffsetDateTime createdAt;
    /**
     * The id property
     */
    private String id;
    /**
     * The kind property
     */
    private TaskShareSummaryKind kind;
    /**
     * The owner property
     */
    private TaskShareSummaryOwner owner;
    /**
     * The revokedAt property
     */
    private OffsetDateTime revokedAt;
    /**
     * The viewId property
     */
    private String viewId;
    /**
     * The viewName property
     */
    private String viewName;
    /**
     * Instantiates a new {@link TaskShareSummary} and sets the default values.
     */
    public TaskShareSummary() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link TaskShareSummary}
     */
    @jakarta.annotation.Nonnull
    public static TaskShareSummary createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new TaskShareSummary();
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(7);
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("kind", (n) -> { this.setKind(n.getEnumValue(TaskShareSummaryKind::forValue)); });
        deserializerMap.put("owner", (n) -> { this.setOwner(n.getObjectValue(TaskShareSummaryOwner::createFromDiscriminatorValue)); });
        deserializerMap.put("revokedAt", (n) -> { this.setRevokedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("viewId", (n) -> { this.setViewId(n.getStringValue()); });
        deserializerMap.put("viewName", (n) -> { this.setViewName(n.getStringValue()); });
        return deserializerMap;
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
     * Gets the kind property value. The kind property
     * @return a {@link TaskShareSummaryKind}
     */
    @jakarta.annotation.Nullable
    public TaskShareSummaryKind getKind() {
        return this.kind;
    }
    /**
     * Gets the owner property value. The owner property
     * @return a {@link TaskShareSummaryOwner}
     */
    @jakarta.annotation.Nullable
    public TaskShareSummaryOwner getOwner() {
        return this.owner;
    }
    /**
     * Gets the revokedAt property value. The revokedAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getRevokedAt() {
        return this.revokedAt;
    }
    /**
     * Gets the viewId property value. The viewId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getViewId() {
        return this.viewId;
    }
    /**
     * Gets the viewName property value. The viewName property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getViewName() {
        return this.viewName;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeOffsetDateTimeValue("createdAt", this.getCreatedAt());
        writer.writeStringValue("id", this.getId());
        writer.writeEnumValue("kind", this.getKind());
        writer.writeObjectValue("owner", this.getOwner());
        writer.writeOffsetDateTimeValue("revokedAt", this.getRevokedAt());
        writer.writeStringValue("viewId", this.getViewId());
        writer.writeStringValue("viewName", this.getViewName());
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
     * Sets the createdAt property value. The createdAt property
     * @param value Value to set for the createdAt property.
     */
    public void setCreatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.createdAt = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the kind property value. The kind property
     * @param value Value to set for the kind property.
     */
    public void setKind(@jakarta.annotation.Nullable final TaskShareSummaryKind value) {
        this.kind = value;
    }
    /**
     * Sets the owner property value. The owner property
     * @param value Value to set for the owner property.
     */
    public void setOwner(@jakarta.annotation.Nullable final TaskShareSummaryOwner value) {
        this.owner = value;
    }
    /**
     * Sets the revokedAt property value. The revokedAt property
     * @param value Value to set for the revokedAt property.
     */
    public void setRevokedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.revokedAt = value;
    }
    /**
     * Sets the viewId property value. The viewId property
     * @param value Value to set for the viewId property.
     */
    public void setViewId(@jakarta.annotation.Nullable final String value) {
        this.viewId = value;
    }
    /**
     * Sets the viewName property value. The viewName property
     * @param value Value to set for the viewName property.
     */
    public void setViewName(@jakarta.annotation.Nullable final String value) {
        this.viewName = value;
    }
}
