package eu.tillor.sdk.generated.orgs.item.taskviews.groups;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.ComposedTypeWrapper;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.ParseNodeHelper;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class GroupsGetResponseView implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The color property
     */
    private String color;
    /**
     * The createdAt property
     */
    private OffsetDateTime createdAt;
    /**
     * The definition property
     */
    private GroupsGetResponseViewDefinition definition;
    /**
     * The description property
     */
    private String description;
    /**
     * The icon property
     */
    private String icon;
    /**
     * The id property
     */
    private String id;
    /**
     * The kind property
     */
    private GroupsGetResponseViewKind kind;
    /**
     * The name property
     */
    private String name;
    /**
     * The ownerId property
     */
    private String ownerId;
    /**
     * The scope property
     */
    private GroupsGetResponseViewScope scope;
    /**
     * The sortOrder property
     */
    private Double sortOrder;
    /**
     * The updatedAt property
     */
    private OffsetDateTime updatedAt;
    /**
     * Instantiates a new {@link GroupsGetResponseView} and sets the default values.
     */
    public GroupsGetResponseView() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link GroupsGetResponseView}
     */
    @jakarta.annotation.Nonnull
    public static GroupsGetResponseView createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new GroupsGetResponseView();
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
     * Gets the createdAt property value. The createdAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getCreatedAt() {
        return this.createdAt;
    }
    /**
     * Gets the definition property value. The definition property
     * @return a {@link GroupsGetResponseViewDefinition}
     */
    @jakarta.annotation.Nullable
    public GroupsGetResponseViewDefinition getDefinition() {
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(12);
        deserializerMap.put("color", (n) -> { this.setColor(n.getStringValue()); });
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("definition", (n) -> { this.setDefinition(n.getObjectValue(GroupsGetResponseViewDefinition::createFromDiscriminatorValue)); });
        deserializerMap.put("description", (n) -> { this.setDescription(n.getStringValue()); });
        deserializerMap.put("icon", (n) -> { this.setIcon(n.getStringValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("kind", (n) -> { this.setKind(n.getEnumValue(GroupsGetResponseViewKind::forValue)); });
        deserializerMap.put("name", (n) -> { this.setName(n.getStringValue()); });
        deserializerMap.put("ownerId", (n) -> { this.setOwnerId(n.getStringValue()); });
        deserializerMap.put("scope", (n) -> { this.setScope(n.getEnumValue(GroupsGetResponseViewScope::forValue)); });
        deserializerMap.put("sortOrder", (n) -> { this.setSortOrder(n.getDoubleValue()); });
        deserializerMap.put("updatedAt", (n) -> { this.setUpdatedAt(n.getOffsetDateTimeValue()); });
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
     * Gets the id property value. The id property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getId() {
        return this.id;
    }
    /**
     * Gets the kind property value. The kind property
     * @return a {@link GroupsGetResponseViewKind}
     */
    @jakarta.annotation.Nullable
    public GroupsGetResponseViewKind getKind() {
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
     * Gets the ownerId property value. The ownerId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getOwnerId() {
        return this.ownerId;
    }
    /**
     * Gets the scope property value. The scope property
     * @return a {@link GroupsGetResponseViewScope}
     */
    @jakarta.annotation.Nullable
    public GroupsGetResponseViewScope getScope() {
        return this.scope;
    }
    /**
     * Gets the sortOrder property value. The sortOrder property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getSortOrder() {
        return this.sortOrder;
    }
    /**
     * Gets the updatedAt property value. The updatedAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getUpdatedAt() {
        return this.updatedAt;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("color", this.getColor());
        writer.writeOffsetDateTimeValue("createdAt", this.getCreatedAt());
        writer.writeObjectValue("definition", this.getDefinition());
        writer.writeStringValue("description", this.getDescription());
        writer.writeStringValue("icon", this.getIcon());
        writer.writeStringValue("id", this.getId());
        writer.writeEnumValue("kind", this.getKind());
        writer.writeStringValue("name", this.getName());
        writer.writeStringValue("ownerId", this.getOwnerId());
        writer.writeEnumValue("scope", this.getScope());
        writer.writeDoubleValue("sortOrder", this.getSortOrder());
        writer.writeOffsetDateTimeValue("updatedAt", this.getUpdatedAt());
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
     * Sets the createdAt property value. The createdAt property
     * @param value Value to set for the createdAt property.
     */
    public void setCreatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.createdAt = value;
    }
    /**
     * Sets the definition property value. The definition property
     * @param value Value to set for the definition property.
     */
    public void setDefinition(@jakarta.annotation.Nullable final GroupsGetResponseViewDefinition value) {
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
    public void setKind(@jakarta.annotation.Nullable final GroupsGetResponseViewKind value) {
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
     * Sets the ownerId property value. The ownerId property
     * @param value Value to set for the ownerId property.
     */
    public void setOwnerId(@jakarta.annotation.Nullable final String value) {
        this.ownerId = value;
    }
    /**
     * Sets the scope property value. The scope property
     * @param value Value to set for the scope property.
     */
    public void setScope(@jakarta.annotation.Nullable final GroupsGetResponseViewScope value) {
        this.scope = value;
    }
    /**
     * Sets the sortOrder property value. The sortOrder property
     * @param value Value to set for the sortOrder property.
     */
    public void setSortOrder(@jakarta.annotation.Nullable final Double value) {
        this.sortOrder = value;
    }
    /**
     * Sets the updatedAt property value. The updatedAt property
     * @param value Value to set for the updatedAt property.
     */
    public void setUpdatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.updatedAt = value;
    }
    /**
     * Composed type wrapper for classes {@link GroupsGetResponseViewDefinitionMember1}, {@link GroupsGetResponseViewDefinitionMember2}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class GroupsGetResponseViewDefinition implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link GroupsGetResponseViewDefinitionMember1}
         */
        private GroupsGetResponseViewDefinitionMember1 groupsGetResponseViewDefinitionMember1;
        /**
         * Composed type representation for type {@link GroupsGetResponseViewDefinitionMember2}
         */
        private GroupsGetResponseViewDefinitionMember2 groupsGetResponseViewDefinitionMember2;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link GroupsGetResponseViewDefinition}
         */
        @jakarta.annotation.Nonnull
        public static GroupsGetResponseViewDefinition createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final GroupsGetResponseViewDefinition result = new GroupsGetResponseViewDefinition();
            result.setGroupsGetResponseViewDefinitionMember1(new GroupsGetResponseViewDefinitionMember1());
            result.setGroupsGetResponseViewDefinitionMember2(new GroupsGetResponseViewDefinitionMember2());
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getGroupsGetResponseViewDefinitionMember1() != null || this.getGroupsGetResponseViewDefinitionMember2() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getGroupsGetResponseViewDefinitionMember1(), this.getGroupsGetResponseViewDefinitionMember2());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the groupsGetResponse_view_definitionMember1 property value. Composed type representation for type {@link GroupsGetResponseViewDefinitionMember1}
         * @return a {@link GroupsGetResponseViewDefinitionMember1}
         */
        @jakarta.annotation.Nullable
        public GroupsGetResponseViewDefinitionMember1 getGroupsGetResponseViewDefinitionMember1() {
            return this.groupsGetResponseViewDefinitionMember1;
        }
        /**
         * Gets the groupsGetResponse_view_definitionMember2 property value. Composed type representation for type {@link GroupsGetResponseViewDefinitionMember2}
         * @return a {@link GroupsGetResponseViewDefinitionMember2}
         */
        @jakarta.annotation.Nullable
        public GroupsGetResponseViewDefinitionMember2 getGroupsGetResponseViewDefinitionMember2() {
            return this.groupsGetResponseViewDefinitionMember2;
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getGroupsGetResponseViewDefinitionMember1(), this.getGroupsGetResponseViewDefinitionMember2());
        }
        /**
         * Sets the groupsGetResponse_view_definitionMember1 property value. Composed type representation for type {@link GroupsGetResponseViewDefinitionMember1}
         * @param value Value to set for the groupsGetResponse_view_definitionMember1 property.
         */
        public void setGroupsGetResponseViewDefinitionMember1(@jakarta.annotation.Nullable final GroupsGetResponseViewDefinitionMember1 value) {
            this.groupsGetResponseViewDefinitionMember1 = value;
        }
        /**
         * Sets the groupsGetResponse_view_definitionMember2 property value. Composed type representation for type {@link GroupsGetResponseViewDefinitionMember2}
         * @param value Value to set for the groupsGetResponse_view_definitionMember2 property.
         */
        public void setGroupsGetResponseViewDefinitionMember2(@jakarta.annotation.Nullable final GroupsGetResponseViewDefinitionMember2 value) {
            this.groupsGetResponseViewDefinitionMember2 = value;
        }
    }
}
