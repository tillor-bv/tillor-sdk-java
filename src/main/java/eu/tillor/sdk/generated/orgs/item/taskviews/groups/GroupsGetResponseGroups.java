package eu.tillor.sdk.generated.orgs.item.taskviews.groups;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import eu.tillor.sdk.generated.models.TaskWithRelations;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class GroupsGetResponseGroups implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The color property
     */
    private String color;
    /**
     * The icon property
     */
    private String icon;
    /**
     * The key property
     */
    private String key;
    /**
     * The kind property
     */
    private GroupsGetResponseGroupsKind kind;
    /**
     * The label property
     */
    private String label;
    /**
     * The sortable property
     */
    private Boolean sortable;
    /**
     * The tasks property
     */
    private java.util.List<TaskWithRelations> tasks;
    /**
     * The total property
     */
    private Double total;
    /**
     * Instantiates a new {@link GroupsGetResponseGroups} and sets the default values.
     */
    public GroupsGetResponseGroups() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link GroupsGetResponseGroups}
     */
    @jakarta.annotation.Nonnull
    public static GroupsGetResponseGroups createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new GroupsGetResponseGroups();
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
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getColor() {
        return this.color;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(8);
        deserializerMap.put("color", (n) -> { this.setColor(n.getStringValue()); });
        deserializerMap.put("icon", (n) -> { this.setIcon(n.getStringValue()); });
        deserializerMap.put("key", (n) -> { this.setKey(n.getStringValue()); });
        deserializerMap.put("kind", (n) -> { this.setKind(n.getEnumValue(GroupsGetResponseGroupsKind::forValue)); });
        deserializerMap.put("label", (n) -> { this.setLabel(n.getStringValue()); });
        deserializerMap.put("sortable", (n) -> { this.setSortable(n.getBooleanValue()); });
        deserializerMap.put("tasks", (n) -> { this.setTasks(n.getCollectionOfObjectValues(TaskWithRelations::createFromDiscriminatorValue)); });
        deserializerMap.put("total", (n) -> { this.setTotal(n.getDoubleValue()); });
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
     * Gets the key property value. The key property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getKey() {
        return this.key;
    }
    /**
     * Gets the kind property value. The kind property
     * @return a {@link GroupsGetResponseGroupsKind}
     */
    @jakarta.annotation.Nullable
    public GroupsGetResponseGroupsKind getKind() {
        return this.kind;
    }
    /**
     * Gets the label property value. The label property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getLabel() {
        return this.label;
    }
    /**
     * Gets the sortable property value. The sortable property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getSortable() {
        return this.sortable;
    }
    /**
     * Gets the tasks property value. The tasks property
     * @return a {@link java.util.List<TaskWithRelations>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<TaskWithRelations> getTasks() {
        return this.tasks;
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
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("color", this.getColor());
        writer.writeStringValue("icon", this.getIcon());
        writer.writeStringValue("key", this.getKey());
        writer.writeEnumValue("kind", this.getKind());
        writer.writeStringValue("label", this.getLabel());
        writer.writeBooleanValue("sortable", this.getSortable());
        writer.writeCollectionOfObjectValues("tasks", this.getTasks());
        writer.writeDoubleValue("total", this.getTotal());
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
    public void setColor(@jakarta.annotation.Nullable final String value) {
        this.color = value;
    }
    /**
     * Sets the icon property value. The icon property
     * @param value Value to set for the icon property.
     */
    public void setIcon(@jakarta.annotation.Nullable final String value) {
        this.icon = value;
    }
    /**
     * Sets the key property value. The key property
     * @param value Value to set for the key property.
     */
    public void setKey(@jakarta.annotation.Nullable final String value) {
        this.key = value;
    }
    /**
     * Sets the kind property value. The kind property
     * @param value Value to set for the kind property.
     */
    public void setKind(@jakarta.annotation.Nullable final GroupsGetResponseGroupsKind value) {
        this.kind = value;
    }
    /**
     * Sets the label property value. The label property
     * @param value Value to set for the label property.
     */
    public void setLabel(@jakarta.annotation.Nullable final String value) {
        this.label = value;
    }
    /**
     * Sets the sortable property value. The sortable property
     * @param value Value to set for the sortable property.
     */
    public void setSortable(@jakarta.annotation.Nullable final Boolean value) {
        this.sortable = value;
    }
    /**
     * Sets the tasks property value. The tasks property
     * @param value Value to set for the tasks property.
     */
    public void setTasks(@jakarta.annotation.Nullable final java.util.List<TaskWithRelations> value) {
        this.tasks = value;
    }
    /**
     * Sets the total property value. The total property
     * @param value Value to set for the total property.
     */
    public void setTotal(@jakarta.annotation.Nullable final Double value) {
        this.total = value;
    }
}
