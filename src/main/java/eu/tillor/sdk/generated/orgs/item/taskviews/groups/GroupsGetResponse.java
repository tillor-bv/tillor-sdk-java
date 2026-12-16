package eu.tillor.sdk.generated.orgs.item.taskviews.groups;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import eu.tillor.sdk.generated.models.GetAllTasksViewDefinition;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class GroupsGetResponse implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The definition property
     */
    private GetAllTasksViewDefinition definition;
    /**
     * The groups property
     */
    private java.util.List<GroupsGetResponseGroups> groups;
    /**
     * The hiddenTaskTotal property
     */
    private Double hiddenTaskTotal;
    /**
     * The taskPoolTotal property
     */
    private Double taskPoolTotal;
    /**
     * The view property
     */
    private GroupsGetResponseView view;
    /**
     * Instantiates a new {@link GroupsGetResponse} and sets the default values.
     */
    public GroupsGetResponse() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link GroupsGetResponse}
     */
    @jakarta.annotation.Nonnull
    public static GroupsGetResponse createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new GroupsGetResponse();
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
     * Gets the definition property value. The definition property
     * @return a {@link GetAllTasksViewDefinition}
     */
    @jakarta.annotation.Nullable
    public GetAllTasksViewDefinition getDefinition() {
        return this.definition;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(5);
        deserializerMap.put("definition", (n) -> { this.setDefinition(n.getObjectValue(GetAllTasksViewDefinition::createFromDiscriminatorValue)); });
        deserializerMap.put("groups", (n) -> { this.setGroups(n.getCollectionOfObjectValues(GroupsGetResponseGroups::createFromDiscriminatorValue)); });
        deserializerMap.put("hiddenTaskTotal", (n) -> { this.setHiddenTaskTotal(n.getDoubleValue()); });
        deserializerMap.put("taskPoolTotal", (n) -> { this.setTaskPoolTotal(n.getDoubleValue()); });
        deserializerMap.put("view", (n) -> { this.setView(n.getObjectValue(GroupsGetResponseView::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the groups property value. The groups property
     * @return a {@link java.util.List<GroupsGetResponseGroups>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<GroupsGetResponseGroups> getGroups() {
        return this.groups;
    }
    /**
     * Gets the hiddenTaskTotal property value. The hiddenTaskTotal property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getHiddenTaskTotal() {
        return this.hiddenTaskTotal;
    }
    /**
     * Gets the taskPoolTotal property value. The taskPoolTotal property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getTaskPoolTotal() {
        return this.taskPoolTotal;
    }
    /**
     * Gets the view property value. The view property
     * @return a {@link GroupsGetResponseView}
     */
    @jakarta.annotation.Nullable
    public GroupsGetResponseView getView() {
        return this.view;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("definition", this.getDefinition());
        writer.writeCollectionOfObjectValues("groups", this.getGroups());
        writer.writeDoubleValue("hiddenTaskTotal", this.getHiddenTaskTotal());
        writer.writeDoubleValue("taskPoolTotal", this.getTaskPoolTotal());
        writer.writeObjectValue("view", this.getView());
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
     * Sets the definition property value. The definition property
     * @param value Value to set for the definition property.
     */
    public void setDefinition(@jakarta.annotation.Nullable final GetAllTasksViewDefinition value) {
        this.definition = value;
    }
    /**
     * Sets the groups property value. The groups property
     * @param value Value to set for the groups property.
     */
    public void setGroups(@jakarta.annotation.Nullable final java.util.List<GroupsGetResponseGroups> value) {
        this.groups = value;
    }
    /**
     * Sets the hiddenTaskTotal property value. The hiddenTaskTotal property
     * @param value Value to set for the hiddenTaskTotal property.
     */
    public void setHiddenTaskTotal(@jakarta.annotation.Nullable final Double value) {
        this.hiddenTaskTotal = value;
    }
    /**
     * Sets the taskPoolTotal property value. The taskPoolTotal property
     * @param value Value to set for the taskPoolTotal property.
     */
    public void setTaskPoolTotal(@jakarta.annotation.Nullable final Double value) {
        this.taskPoolTotal = value;
    }
    /**
     * Sets the view property value. The view property
     * @param value Value to set for the view property.
     */
    public void setView(@jakarta.annotation.Nullable final GroupsGetResponseView value) {
        this.view = value;
    }
}
