package eu.tillor.sdk.generated.orgs.item.taskviews;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class TaskViewsPostRequestBody implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The color property
     */
    private TaskViewsPostRequestBodyColor color;
    /**
     * The definition property
     */
    private TaskViewsPostRequestBodyDefinition definition;
    /**
     * The description property
     */
    private String description;
    /**
     * The icon property
     */
    private String icon;
    /**
     * The kind property
     */
    private TaskViewsPostRequestBodyKind kind;
    /**
     * The name property
     */
    private String name;
    /**
     * The scope property
     */
    private TaskViewsPostRequestBodyScope scope;
    /**
     * The sharedWithGroupIds property
     */
    private java.util.List<String> sharedWithGroupIds;
    /**
     * The sharedWithIds property
     */
    private java.util.List<String> sharedWithIds;
    /**
     * The taskIds property
     */
    private java.util.List<String> taskIds;
    /**
     * Instantiates a new {@link TaskViewsPostRequestBody} and sets the default values.
     */
    public TaskViewsPostRequestBody() {
        this.setAdditionalData(new HashMap<>());
        this.setKind(TaskViewsPostRequestBodyKind.forValue("SMART"));
        this.setScope(TaskViewsPostRequestBodyScope.forValue("PERSONAL"));
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link TaskViewsPostRequestBody}
     */
    @jakarta.annotation.Nonnull
    public static TaskViewsPostRequestBody createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new TaskViewsPostRequestBody();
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
     * Gets the color property value. The color property
     * @return a {@link TaskViewsPostRequestBodyColor}
     */
    @jakarta.annotation.Nullable
    public TaskViewsPostRequestBodyColor getColor() {
        return this.color;
    }
    /**
     * Gets the definition property value. The definition property
     * @return a {@link TaskViewsPostRequestBodyDefinition}
     */
    @jakarta.annotation.Nullable
    public TaskViewsPostRequestBodyDefinition getDefinition() {
        return this.definition;
    }
    /**
     * Gets the description property value. The description property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getDescription() {
        return this.description;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(10);
        deserializerMap.put("color", (n) -> { this.setColor(n.getEnumValue(TaskViewsPostRequestBodyColor::forValue)); });
        deserializerMap.put("definition", (n) -> { this.setDefinition(n.getObjectValue(TaskViewsPostRequestBodyDefinition::createFromDiscriminatorValue)); });
        deserializerMap.put("description", (n) -> { this.setDescription(n.getStringValue()); });
        deserializerMap.put("icon", (n) -> { this.setIcon(n.getStringValue()); });
        deserializerMap.put("kind", (n) -> { this.setKind(n.getEnumValue(TaskViewsPostRequestBodyKind::forValue)); });
        deserializerMap.put("name", (n) -> { this.setName(n.getStringValue()); });
        deserializerMap.put("scope", (n) -> { this.setScope(n.getEnumValue(TaskViewsPostRequestBodyScope::forValue)); });
        deserializerMap.put("sharedWithGroupIds", (n) -> { this.setSharedWithGroupIds(n.getCollectionOfPrimitiveValues(String.class)); });
        deserializerMap.put("sharedWithIds", (n) -> { this.setSharedWithIds(n.getCollectionOfPrimitiveValues(String.class)); });
        deserializerMap.put("taskIds", (n) -> { this.setTaskIds(n.getCollectionOfPrimitiveValues(String.class)); });
        return deserializerMap;
    }
    /**
     * Gets the icon property value. The icon property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getIcon() {
        return this.icon;
    }
    /**
     * Gets the kind property value. The kind property
     * @return a {@link TaskViewsPostRequestBodyKind}
     */
    @jakarta.annotation.Nullable
    public TaskViewsPostRequestBodyKind getKind() {
        return this.kind;
    }
    /**
     * Gets the name property value. The name property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getName() {
        return this.name;
    }
    /**
     * Gets the scope property value. The scope property
     * @return a {@link TaskViewsPostRequestBodyScope}
     */
    @jakarta.annotation.Nullable
    public TaskViewsPostRequestBodyScope getScope() {
        return this.scope;
    }
    /**
     * Gets the sharedWithGroupIds property value. The sharedWithGroupIds property
     * @return a {@link java.util.List<String>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<String> getSharedWithGroupIds() {
        return this.sharedWithGroupIds;
    }
    /**
     * Gets the sharedWithIds property value. The sharedWithIds property
     * @return a {@link java.util.List<String>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<String> getSharedWithIds() {
        return this.sharedWithIds;
    }
    /**
     * Gets the taskIds property value. The taskIds property
     * @return a {@link java.util.List<String>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<String> getTaskIds() {
        return this.taskIds;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeEnumValue("color", this.getColor());
        writer.writeObjectValue("definition", this.getDefinition());
        writer.writeStringValue("description", this.getDescription());
        writer.writeStringValue("icon", this.getIcon());
        writer.writeEnumValue("kind", this.getKind());
        writer.writeStringValue("name", this.getName());
        writer.writeEnumValue("scope", this.getScope());
        writer.writeCollectionOfPrimitiveValues("sharedWithGroupIds", this.getSharedWithGroupIds());
        writer.writeCollectionOfPrimitiveValues("sharedWithIds", this.getSharedWithIds());
        writer.writeCollectionOfPrimitiveValues("taskIds", this.getTaskIds());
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
     * Sets the color property value. The color property
     * @param value Value to set for the color property.
     */
    public void setColor(@jakarta.annotation.Nullable final TaskViewsPostRequestBodyColor value) {
        this.color = value;
    }
    /**
     * Sets the definition property value. The definition property
     * @param value Value to set for the definition property.
     */
    public void setDefinition(@jakarta.annotation.Nullable final TaskViewsPostRequestBodyDefinition value) {
        this.definition = value;
    }
    /**
     * Sets the description property value. The description property
     * @param value Value to set for the description property.
     */
    public void setDescription(@jakarta.annotation.Nullable final String value) {
        this.description = value;
    }
    /**
     * Sets the icon property value. The icon property
     * @param value Value to set for the icon property.
     */
    public void setIcon(@jakarta.annotation.Nullable final String value) {
        this.icon = value;
    }
    /**
     * Sets the kind property value. The kind property
     * @param value Value to set for the kind property.
     */
    public void setKind(@jakarta.annotation.Nullable final TaskViewsPostRequestBodyKind value) {
        this.kind = value;
    }
    /**
     * Sets the name property value. The name property
     * @param value Value to set for the name property.
     */
    public void setName(@jakarta.annotation.Nullable final String value) {
        this.name = value;
    }
    /**
     * Sets the scope property value. The scope property
     * @param value Value to set for the scope property.
     */
    public void setScope(@jakarta.annotation.Nullable final TaskViewsPostRequestBodyScope value) {
        this.scope = value;
    }
    /**
     * Sets the sharedWithGroupIds property value. The sharedWithGroupIds property
     * @param value Value to set for the sharedWithGroupIds property.
     */
    public void setSharedWithGroupIds(@jakarta.annotation.Nullable final java.util.List<String> value) {
        this.sharedWithGroupIds = value;
    }
    /**
     * Sets the sharedWithIds property value. The sharedWithIds property
     * @param value Value to set for the sharedWithIds property.
     */
    public void setSharedWithIds(@jakarta.annotation.Nullable final java.util.List<String> value) {
        this.sharedWithIds = value;
    }
    /**
     * Sets the taskIds property value. The taskIds property
     * @param value Value to set for the taskIds property.
     */
    public void setTaskIds(@jakarta.annotation.Nullable final java.util.List<String> value) {
        this.taskIds = value;
    }
}
