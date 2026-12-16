package eu.tillor.sdk.generated.orgs.item.taskviews.favorite;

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
public class FavoriteGetResponse implements AdditionalDataHolder, Parsable {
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
    private FavoriteGetResponseDefinition definition;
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
    private FavoriteGetResponseKind kind;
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
    private FavoriteGetResponseScope scope;
    /**
     * The sortOrder property
     */
    private Double sortOrder;
    /**
     * The updatedAt property
     */
    private OffsetDateTime updatedAt;
    /**
     * Instantiates a new {@link FavoriteGetResponse} and sets the default values.
     */
    public FavoriteGetResponse() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link FavoriteGetResponse}
     */
    @jakarta.annotation.Nonnull
    public static FavoriteGetResponse createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new FavoriteGetResponse();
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
     * @return a {@link FavoriteGetResponseDefinition}
     */
    @jakarta.annotation.Nullable
    public FavoriteGetResponseDefinition getDefinition() {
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
        deserializerMap.put("definition", (n) -> { this.setDefinition(n.getObjectValue(FavoriteGetResponseDefinition::createFromDiscriminatorValue)); });
        deserializerMap.put("description", (n) -> { this.setDescription(n.getStringValue()); });
        deserializerMap.put("icon", (n) -> { this.setIcon(n.getStringValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("kind", (n) -> { this.setKind(n.getEnumValue(FavoriteGetResponseKind::forValue)); });
        deserializerMap.put("name", (n) -> { this.setName(n.getStringValue()); });
        deserializerMap.put("ownerId", (n) -> { this.setOwnerId(n.getStringValue()); });
        deserializerMap.put("scope", (n) -> { this.setScope(n.getEnumValue(FavoriteGetResponseScope::forValue)); });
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
     * @return a {@link FavoriteGetResponseKind}
     */
    @jakarta.annotation.Nullable
    public FavoriteGetResponseKind getKind() {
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
     * @return a {@link FavoriteGetResponseScope}
     */
    @jakarta.annotation.Nullable
    public FavoriteGetResponseScope getScope() {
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
    public void setDefinition(@jakarta.annotation.Nullable final FavoriteGetResponseDefinition value) {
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
    public void setKind(@jakarta.annotation.Nullable final FavoriteGetResponseKind value) {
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
    public void setScope(@jakarta.annotation.Nullable final FavoriteGetResponseScope value) {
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
     * Composed type wrapper for classes {@link FavoriteGetResponseDefinitionMember1}, {@link FavoriteGetResponseDefinitionMember2}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class FavoriteGetResponseDefinition implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link FavoriteGetResponseDefinitionMember1}
         */
        private FavoriteGetResponseDefinitionMember1 favoriteGetResponseDefinitionMember1;
        /**
         * Composed type representation for type {@link FavoriteGetResponseDefinitionMember2}
         */
        private FavoriteGetResponseDefinitionMember2 favoriteGetResponseDefinitionMember2;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link FavoriteGetResponseDefinition}
         */
        @jakarta.annotation.Nonnull
        public static FavoriteGetResponseDefinition createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final FavoriteGetResponseDefinition result = new FavoriteGetResponseDefinition();
            result.setFavoriteGetResponseDefinitionMember1(new FavoriteGetResponseDefinitionMember1());
            result.setFavoriteGetResponseDefinitionMember2(new FavoriteGetResponseDefinitionMember2());
            return result;
        }
        /**
         * Gets the favoriteGetResponse_definitionMember1 property value. Composed type representation for type {@link FavoriteGetResponseDefinitionMember1}
         * @return a {@link FavoriteGetResponseDefinitionMember1}
         */
        @jakarta.annotation.Nullable
        public FavoriteGetResponseDefinitionMember1 getFavoriteGetResponseDefinitionMember1() {
            return this.favoriteGetResponseDefinitionMember1;
        }
        /**
         * Gets the favoriteGetResponse_definitionMember2 property value. Composed type representation for type {@link FavoriteGetResponseDefinitionMember2}
         * @return a {@link FavoriteGetResponseDefinitionMember2}
         */
        @jakarta.annotation.Nullable
        public FavoriteGetResponseDefinitionMember2 getFavoriteGetResponseDefinitionMember2() {
            return this.favoriteGetResponseDefinitionMember2;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getFavoriteGetResponseDefinitionMember1() != null || this.getFavoriteGetResponseDefinitionMember2() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getFavoriteGetResponseDefinitionMember1(), this.getFavoriteGetResponseDefinitionMember2());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getFavoriteGetResponseDefinitionMember1(), this.getFavoriteGetResponseDefinitionMember2());
        }
        /**
         * Sets the favoriteGetResponse_definitionMember1 property value. Composed type representation for type {@link FavoriteGetResponseDefinitionMember1}
         * @param value Value to set for the favoriteGetResponse_definitionMember1 property.
         */
        public void setFavoriteGetResponseDefinitionMember1(@jakarta.annotation.Nullable final FavoriteGetResponseDefinitionMember1 value) {
            this.favoriteGetResponseDefinitionMember1 = value;
        }
        /**
         * Sets the favoriteGetResponse_definitionMember2 property value. Composed type representation for type {@link FavoriteGetResponseDefinitionMember2}
         * @param value Value to set for the favoriteGetResponse_definitionMember2 property.
         */
        public void setFavoriteGetResponseDefinitionMember2(@jakarta.annotation.Nullable final FavoriteGetResponseDefinitionMember2 value) {
            this.favoriteGetResponseDefinitionMember2 = value;
        }
    }
}
