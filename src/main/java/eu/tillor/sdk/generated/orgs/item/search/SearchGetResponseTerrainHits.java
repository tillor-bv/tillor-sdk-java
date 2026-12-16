package eu.tillor.sdk.generated.orgs.item.search;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.ComposedTypeWrapper;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.ParseNodeHelper;
import com.microsoft.kiota.serialization.SerializationWriter;
import com.microsoft.kiota.serialization.UntypedNode;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class SearchGetResponseTerrainHits implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The bookable property
     */
    private Boolean bookable;
    /**
     * The calculatedTariff property
     */
    private Object calculatedTariff;
    /**
     * The createdAt property
     */
    private OffsetDateTime createdAt;
    /**
     * The customFields property
     */
    private Object customFields;
    /**
     * The description property
     */
    private String description;
    /**
     * The geoJson property
     */
    private SearchGetResponseTerrainHitsGeoJson geoJson;
    /**
     * The id property
     */
    private String id;
    /**
     * The metadata property
     */
    private Object metadata;
    /**
     * The name property
     */
    private String name;
    /**
     * The score property
     */
    private Double score;
    /**
     * The surfaceArea property
     */
    private Double surfaceArea;
    /**
     * The terrainTypeId property
     */
    private String terrainTypeId;
    /**
     * The title property
     */
    private String title;
    /**
     * The updatedAt property
     */
    private OffsetDateTime updatedAt;
    /**
     * The url property
     */
    private String url;
    /**
     * Instantiates a new {@link SearchGetResponseTerrainHits} and sets the default values.
     */
    public SearchGetResponseTerrainHits() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link SearchGetResponseTerrainHits}
     */
    @jakarta.annotation.Nonnull
    public static SearchGetResponseTerrainHits createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new SearchGetResponseTerrainHits();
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
     * Gets the bookable property value. The bookable property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getBookable() {
        return this.bookable;
    }
    /**
     * Gets the calculatedTariff property value. The calculatedTariff property
     * @return a {@link Object}: a Map, List, String, Number, Boolean or null
     */
    @jakarta.annotation.Nullable
    public Object getCalculatedTariff() {
        return this.calculatedTariff;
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
     * Gets the customFields property value. The customFields property
     * @return a {@link Object}: a Map, List, String, Number, Boolean or null
     */
    @jakarta.annotation.Nullable
    public Object getCustomFields() {
        return this.customFields;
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(15);
        deserializerMap.put("bookable", (n) -> { this.setBookable(n.getBooleanValue()); });
        deserializerMap.put("calculatedTariff", (n) -> { this.setCalculatedTariff(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("customFields", (n) -> { this.setCustomFields(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        deserializerMap.put("description", (n) -> { this.setDescription(n.getStringValue()); });
        deserializerMap.put("geoJson", (n) -> { this.setGeoJson(n.getObjectValue(SearchGetResponseTerrainHitsGeoJson::createFromDiscriminatorValue)); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("metadata", (n) -> { this.setMetadata(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        deserializerMap.put("name", (n) -> { this.setName(n.getStringValue()); });
        deserializerMap.put("score", (n) -> { this.setScore(n.getDoubleValue()); });
        deserializerMap.put("surfaceArea", (n) -> { this.setSurfaceArea(n.getDoubleValue()); });
        deserializerMap.put("terrainTypeId", (n) -> { this.setTerrainTypeId(n.getStringValue()); });
        deserializerMap.put("title", (n) -> { this.setTitle(n.getStringValue()); });
        deserializerMap.put("updatedAt", (n) -> { this.setUpdatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("url", (n) -> { this.setUrl(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the geoJson property value. The geoJson property
     * @return a {@link SearchGetResponseTerrainHitsGeoJson}
     */
    @jakarta.annotation.Nullable
    public SearchGetResponseTerrainHitsGeoJson getGeoJson() {
        return this.geoJson;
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
     * Gets the metadata property value. The metadata property
     * @return a {@link Object}: a Map, List, String, Number, Boolean or null
     */
    @jakarta.annotation.Nullable
    public Object getMetadata() {
        return this.metadata;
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
     * Gets the score property value. The score property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getScore() {
        return this.score;
    }
    /**
     * Gets the surfaceArea property value. The surfaceArea property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getSurfaceArea() {
        return this.surfaceArea;
    }
    /**
     * Gets the terrainTypeId property value. The terrainTypeId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getTerrainTypeId() {
        return this.terrainTypeId;
    }
    /**
     * Gets the title property value. The title property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getTitle() {
        return this.title;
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
     * Gets the url property value. The url property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getUrl() {
        return this.url;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeBooleanValue("bookable", this.getBookable());
        writer.writeObjectValue("calculatedTariff", eu.tillor.sdk.internal.Json.toNode(this.getCalculatedTariff()));
        writer.writeOffsetDateTimeValue("createdAt", this.getCreatedAt());
        writer.writeObjectValue("customFields", eu.tillor.sdk.internal.Json.toNode(this.getCustomFields()));
        writer.writeStringValue("description", this.getDescription());
        writer.writeObjectValue("geoJson", this.getGeoJson());
        writer.writeStringValue("id", this.getId());
        writer.writeObjectValue("metadata", eu.tillor.sdk.internal.Json.toNode(this.getMetadata()));
        writer.writeStringValue("name", this.getName());
        writer.writeDoubleValue("score", this.getScore());
        writer.writeDoubleValue("surfaceArea", this.getSurfaceArea());
        writer.writeStringValue("terrainTypeId", this.getTerrainTypeId());
        writer.writeStringValue("title", this.getTitle());
        writer.writeOffsetDateTimeValue("updatedAt", this.getUpdatedAt());
        writer.writeStringValue("url", this.getUrl());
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
     * Sets the bookable property value. The bookable property
     * @param value Value to set for the bookable property.
     */
    public void setBookable(@jakarta.annotation.Nullable final Boolean value) {
        this.bookable = value;
    }
    /**
     * Sets the calculatedTariff property value. The calculatedTariff property
     * @param value Value to set for the calculatedTariff property.
     */
    public void setCalculatedTariff(@jakarta.annotation.Nullable final Object value) {
        this.calculatedTariff = value;
    }
    /**
     * Sets the createdAt property value. The createdAt property
     * @param value Value to set for the createdAt property.
     */
    public void setCreatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.createdAt = value;
    }
    /**
     * Sets the customFields property value. The customFields property
     * @param value Value to set for the customFields property.
     */
    public void setCustomFields(@jakarta.annotation.Nullable final Object value) {
        this.customFields = value;
    }
    /**
     * Sets the description property value. The description property
     * @param value Value to set for the description property.
     */
    public void setDescription(@jakarta.annotation.Nullable final String value) {
        this.description = value;
    }
    /**
     * Sets the geoJson property value. The geoJson property
     * @param value Value to set for the geoJson property.
     */
    public void setGeoJson(@jakarta.annotation.Nullable final SearchGetResponseTerrainHitsGeoJson value) {
        this.geoJson = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the metadata property value. The metadata property
     * @param value Value to set for the metadata property.
     */
    public void setMetadata(@jakarta.annotation.Nullable final Object value) {
        this.metadata = value;
    }
    /**
     * Sets the name property value. The name property
     * @param value Value to set for the name property.
     */
    public void setName(@jakarta.annotation.Nullable final String value) {
        this.name = value;
    }
    /**
     * Sets the score property value. The score property
     * @param value Value to set for the score property.
     */
    public void setScore(@jakarta.annotation.Nullable final Double value) {
        this.score = value;
    }
    /**
     * Sets the surfaceArea property value. The surfaceArea property
     * @param value Value to set for the surfaceArea property.
     */
    public void setSurfaceArea(@jakarta.annotation.Nullable final Double value) {
        this.surfaceArea = value;
    }
    /**
     * Sets the terrainTypeId property value. The terrainTypeId property
     * @param value Value to set for the terrainTypeId property.
     */
    public void setTerrainTypeId(@jakarta.annotation.Nullable final String value) {
        this.terrainTypeId = value;
    }
    /**
     * Sets the title property value. The title property
     * @param value Value to set for the title property.
     */
    public void setTitle(@jakarta.annotation.Nullable final String value) {
        this.title = value;
    }
    /**
     * Sets the updatedAt property value. The updatedAt property
     * @param value Value to set for the updatedAt property.
     */
    public void setUpdatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.updatedAt = value;
    }
    /**
     * Sets the url property value. The url property
     * @param value Value to set for the url property.
     */
    public void setUrl(@jakarta.annotation.Nullable final String value) {
        this.url = value;
    }
    /**
     * Composed type wrapper for classes {@link SearchGetResponseTerrainHitsGeoJsonMember1}, {@link SearchGetResponseTerrainHitsGeoJsonMember2}, {@link SearchGetResponseTerrainHitsGeoJsonMember3}, {@link SearchGetResponseTerrainHitsGeoJsonMember4}, {@link SearchGetResponseTerrainHitsGeoJsonMember5}, {@link SearchGetResponseTerrainHitsGeoJsonMember6}, {@link SearchGetResponseTerrainHitsGeoJsonMember7}, {@link SearchGetResponseTerrainHitsGeoJsonMember8}, {@link SearchGetResponseTerrainHitsGeoJsonMember9}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class SearchGetResponseTerrainHitsGeoJson implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link SearchGetResponseTerrainHitsGeoJsonMember1}
         */
        private SearchGetResponseTerrainHitsGeoJsonMember1 searchGetResponseTerrainHitsGeoJsonMember1;
        /**
         * Composed type representation for type {@link SearchGetResponseTerrainHitsGeoJsonMember2}
         */
        private SearchGetResponseTerrainHitsGeoJsonMember2 searchGetResponseTerrainHitsGeoJsonMember2;
        /**
         * Composed type representation for type {@link SearchGetResponseTerrainHitsGeoJsonMember3}
         */
        private SearchGetResponseTerrainHitsGeoJsonMember3 searchGetResponseTerrainHitsGeoJsonMember3;
        /**
         * Composed type representation for type {@link SearchGetResponseTerrainHitsGeoJsonMember4}
         */
        private SearchGetResponseTerrainHitsGeoJsonMember4 searchGetResponseTerrainHitsGeoJsonMember4;
        /**
         * Composed type representation for type {@link SearchGetResponseTerrainHitsGeoJsonMember5}
         */
        private SearchGetResponseTerrainHitsGeoJsonMember5 searchGetResponseTerrainHitsGeoJsonMember5;
        /**
         * Composed type representation for type {@link SearchGetResponseTerrainHitsGeoJsonMember6}
         */
        private SearchGetResponseTerrainHitsGeoJsonMember6 searchGetResponseTerrainHitsGeoJsonMember6;
        /**
         * Composed type representation for type {@link SearchGetResponseTerrainHitsGeoJsonMember7}
         */
        private SearchGetResponseTerrainHitsGeoJsonMember7 searchGetResponseTerrainHitsGeoJsonMember7;
        /**
         * Composed type representation for type {@link SearchGetResponseTerrainHitsGeoJsonMember8}
         */
        private SearchGetResponseTerrainHitsGeoJsonMember8 searchGetResponseTerrainHitsGeoJsonMember8;
        /**
         * Composed type representation for type {@link SearchGetResponseTerrainHitsGeoJsonMember9}
         */
        private SearchGetResponseTerrainHitsGeoJsonMember9 searchGetResponseTerrainHitsGeoJsonMember9;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link SearchGetResponseTerrainHitsGeoJson}
         */
        @jakarta.annotation.Nonnull
        public static SearchGetResponseTerrainHitsGeoJson createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final SearchGetResponseTerrainHitsGeoJson result = new SearchGetResponseTerrainHitsGeoJson();
            result.setSearchGetResponseTerrainHitsGeoJsonMember1(new SearchGetResponseTerrainHitsGeoJsonMember1());
            result.setSearchGetResponseTerrainHitsGeoJsonMember2(new SearchGetResponseTerrainHitsGeoJsonMember2());
            result.setSearchGetResponseTerrainHitsGeoJsonMember3(new SearchGetResponseTerrainHitsGeoJsonMember3());
            result.setSearchGetResponseTerrainHitsGeoJsonMember4(new SearchGetResponseTerrainHitsGeoJsonMember4());
            result.setSearchGetResponseTerrainHitsGeoJsonMember5(new SearchGetResponseTerrainHitsGeoJsonMember5());
            result.setSearchGetResponseTerrainHitsGeoJsonMember6(new SearchGetResponseTerrainHitsGeoJsonMember6());
            result.setSearchGetResponseTerrainHitsGeoJsonMember7(new SearchGetResponseTerrainHitsGeoJsonMember7());
            result.setSearchGetResponseTerrainHitsGeoJsonMember8(new SearchGetResponseTerrainHitsGeoJsonMember8());
            result.setSearchGetResponseTerrainHitsGeoJsonMember9(new SearchGetResponseTerrainHitsGeoJsonMember9());
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getSearchGetResponseTerrainHitsGeoJsonMember1() != null || this.getSearchGetResponseTerrainHitsGeoJsonMember2() != null || this.getSearchGetResponseTerrainHitsGeoJsonMember3() != null || this.getSearchGetResponseTerrainHitsGeoJsonMember4() != null || this.getSearchGetResponseTerrainHitsGeoJsonMember5() != null || this.getSearchGetResponseTerrainHitsGeoJsonMember6() != null || this.getSearchGetResponseTerrainHitsGeoJsonMember7() != null || this.getSearchGetResponseTerrainHitsGeoJsonMember8() != null || this.getSearchGetResponseTerrainHitsGeoJsonMember9() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getSearchGetResponseTerrainHitsGeoJsonMember1(), this.getSearchGetResponseTerrainHitsGeoJsonMember2(), this.getSearchGetResponseTerrainHitsGeoJsonMember3(), this.getSearchGetResponseTerrainHitsGeoJsonMember4(), this.getSearchGetResponseTerrainHitsGeoJsonMember5(), this.getSearchGetResponseTerrainHitsGeoJsonMember6(), this.getSearchGetResponseTerrainHitsGeoJsonMember7(), this.getSearchGetResponseTerrainHitsGeoJsonMember8(), this.getSearchGetResponseTerrainHitsGeoJsonMember9());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the searchGetResponse_terrain_hits_geoJsonMember1 property value. Composed type representation for type {@link SearchGetResponseTerrainHitsGeoJsonMember1}
         * @return a {@link SearchGetResponseTerrainHitsGeoJsonMember1}
         */
        @jakarta.annotation.Nullable
        public SearchGetResponseTerrainHitsGeoJsonMember1 getSearchGetResponseTerrainHitsGeoJsonMember1() {
            return this.searchGetResponseTerrainHitsGeoJsonMember1;
        }
        /**
         * Gets the searchGetResponse_terrain_hits_geoJsonMember2 property value. Composed type representation for type {@link SearchGetResponseTerrainHitsGeoJsonMember2}
         * @return a {@link SearchGetResponseTerrainHitsGeoJsonMember2}
         */
        @jakarta.annotation.Nullable
        public SearchGetResponseTerrainHitsGeoJsonMember2 getSearchGetResponseTerrainHitsGeoJsonMember2() {
            return this.searchGetResponseTerrainHitsGeoJsonMember2;
        }
        /**
         * Gets the searchGetResponse_terrain_hits_geoJsonMember3 property value. Composed type representation for type {@link SearchGetResponseTerrainHitsGeoJsonMember3}
         * @return a {@link SearchGetResponseTerrainHitsGeoJsonMember3}
         */
        @jakarta.annotation.Nullable
        public SearchGetResponseTerrainHitsGeoJsonMember3 getSearchGetResponseTerrainHitsGeoJsonMember3() {
            return this.searchGetResponseTerrainHitsGeoJsonMember3;
        }
        /**
         * Gets the searchGetResponse_terrain_hits_geoJsonMember4 property value. Composed type representation for type {@link SearchGetResponseTerrainHitsGeoJsonMember4}
         * @return a {@link SearchGetResponseTerrainHitsGeoJsonMember4}
         */
        @jakarta.annotation.Nullable
        public SearchGetResponseTerrainHitsGeoJsonMember4 getSearchGetResponseTerrainHitsGeoJsonMember4() {
            return this.searchGetResponseTerrainHitsGeoJsonMember4;
        }
        /**
         * Gets the searchGetResponse_terrain_hits_geoJsonMember5 property value. Composed type representation for type {@link SearchGetResponseTerrainHitsGeoJsonMember5}
         * @return a {@link SearchGetResponseTerrainHitsGeoJsonMember5}
         */
        @jakarta.annotation.Nullable
        public SearchGetResponseTerrainHitsGeoJsonMember5 getSearchGetResponseTerrainHitsGeoJsonMember5() {
            return this.searchGetResponseTerrainHitsGeoJsonMember5;
        }
        /**
         * Gets the searchGetResponse_terrain_hits_geoJsonMember6 property value. Composed type representation for type {@link SearchGetResponseTerrainHitsGeoJsonMember6}
         * @return a {@link SearchGetResponseTerrainHitsGeoJsonMember6}
         */
        @jakarta.annotation.Nullable
        public SearchGetResponseTerrainHitsGeoJsonMember6 getSearchGetResponseTerrainHitsGeoJsonMember6() {
            return this.searchGetResponseTerrainHitsGeoJsonMember6;
        }
        /**
         * Gets the searchGetResponse_terrain_hits_geoJsonMember7 property value. Composed type representation for type {@link SearchGetResponseTerrainHitsGeoJsonMember7}
         * @return a {@link SearchGetResponseTerrainHitsGeoJsonMember7}
         */
        @jakarta.annotation.Nullable
        public SearchGetResponseTerrainHitsGeoJsonMember7 getSearchGetResponseTerrainHitsGeoJsonMember7() {
            return this.searchGetResponseTerrainHitsGeoJsonMember7;
        }
        /**
         * Gets the searchGetResponse_terrain_hits_geoJsonMember8 property value. Composed type representation for type {@link SearchGetResponseTerrainHitsGeoJsonMember8}
         * @return a {@link SearchGetResponseTerrainHitsGeoJsonMember8}
         */
        @jakarta.annotation.Nullable
        public SearchGetResponseTerrainHitsGeoJsonMember8 getSearchGetResponseTerrainHitsGeoJsonMember8() {
            return this.searchGetResponseTerrainHitsGeoJsonMember8;
        }
        /**
         * Gets the searchGetResponse_terrain_hits_geoJsonMember9 property value. Composed type representation for type {@link SearchGetResponseTerrainHitsGeoJsonMember9}
         * @return a {@link SearchGetResponseTerrainHitsGeoJsonMember9}
         */
        @jakarta.annotation.Nullable
        public SearchGetResponseTerrainHitsGeoJsonMember9 getSearchGetResponseTerrainHitsGeoJsonMember9() {
            return this.searchGetResponseTerrainHitsGeoJsonMember9;
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getSearchGetResponseTerrainHitsGeoJsonMember1(), this.getSearchGetResponseTerrainHitsGeoJsonMember2(), this.getSearchGetResponseTerrainHitsGeoJsonMember3(), this.getSearchGetResponseTerrainHitsGeoJsonMember4(), this.getSearchGetResponseTerrainHitsGeoJsonMember5(), this.getSearchGetResponseTerrainHitsGeoJsonMember6(), this.getSearchGetResponseTerrainHitsGeoJsonMember7(), this.getSearchGetResponseTerrainHitsGeoJsonMember8(), this.getSearchGetResponseTerrainHitsGeoJsonMember9());
        }
        /**
         * Sets the searchGetResponse_terrain_hits_geoJsonMember1 property value. Composed type representation for type {@link SearchGetResponseTerrainHitsGeoJsonMember1}
         * @param value Value to set for the searchGetResponse_terrain_hits_geoJsonMember1 property.
         */
        public void setSearchGetResponseTerrainHitsGeoJsonMember1(@jakarta.annotation.Nullable final SearchGetResponseTerrainHitsGeoJsonMember1 value) {
            this.searchGetResponseTerrainHitsGeoJsonMember1 = value;
        }
        /**
         * Sets the searchGetResponse_terrain_hits_geoJsonMember2 property value. Composed type representation for type {@link SearchGetResponseTerrainHitsGeoJsonMember2}
         * @param value Value to set for the searchGetResponse_terrain_hits_geoJsonMember2 property.
         */
        public void setSearchGetResponseTerrainHitsGeoJsonMember2(@jakarta.annotation.Nullable final SearchGetResponseTerrainHitsGeoJsonMember2 value) {
            this.searchGetResponseTerrainHitsGeoJsonMember2 = value;
        }
        /**
         * Sets the searchGetResponse_terrain_hits_geoJsonMember3 property value. Composed type representation for type {@link SearchGetResponseTerrainHitsGeoJsonMember3}
         * @param value Value to set for the searchGetResponse_terrain_hits_geoJsonMember3 property.
         */
        public void setSearchGetResponseTerrainHitsGeoJsonMember3(@jakarta.annotation.Nullable final SearchGetResponseTerrainHitsGeoJsonMember3 value) {
            this.searchGetResponseTerrainHitsGeoJsonMember3 = value;
        }
        /**
         * Sets the searchGetResponse_terrain_hits_geoJsonMember4 property value. Composed type representation for type {@link SearchGetResponseTerrainHitsGeoJsonMember4}
         * @param value Value to set for the searchGetResponse_terrain_hits_geoJsonMember4 property.
         */
        public void setSearchGetResponseTerrainHitsGeoJsonMember4(@jakarta.annotation.Nullable final SearchGetResponseTerrainHitsGeoJsonMember4 value) {
            this.searchGetResponseTerrainHitsGeoJsonMember4 = value;
        }
        /**
         * Sets the searchGetResponse_terrain_hits_geoJsonMember5 property value. Composed type representation for type {@link SearchGetResponseTerrainHitsGeoJsonMember5}
         * @param value Value to set for the searchGetResponse_terrain_hits_geoJsonMember5 property.
         */
        public void setSearchGetResponseTerrainHitsGeoJsonMember5(@jakarta.annotation.Nullable final SearchGetResponseTerrainHitsGeoJsonMember5 value) {
            this.searchGetResponseTerrainHitsGeoJsonMember5 = value;
        }
        /**
         * Sets the searchGetResponse_terrain_hits_geoJsonMember6 property value. Composed type representation for type {@link SearchGetResponseTerrainHitsGeoJsonMember6}
         * @param value Value to set for the searchGetResponse_terrain_hits_geoJsonMember6 property.
         */
        public void setSearchGetResponseTerrainHitsGeoJsonMember6(@jakarta.annotation.Nullable final SearchGetResponseTerrainHitsGeoJsonMember6 value) {
            this.searchGetResponseTerrainHitsGeoJsonMember6 = value;
        }
        /**
         * Sets the searchGetResponse_terrain_hits_geoJsonMember7 property value. Composed type representation for type {@link SearchGetResponseTerrainHitsGeoJsonMember7}
         * @param value Value to set for the searchGetResponse_terrain_hits_geoJsonMember7 property.
         */
        public void setSearchGetResponseTerrainHitsGeoJsonMember7(@jakarta.annotation.Nullable final SearchGetResponseTerrainHitsGeoJsonMember7 value) {
            this.searchGetResponseTerrainHitsGeoJsonMember7 = value;
        }
        /**
         * Sets the searchGetResponse_terrain_hits_geoJsonMember8 property value. Composed type representation for type {@link SearchGetResponseTerrainHitsGeoJsonMember8}
         * @param value Value to set for the searchGetResponse_terrain_hits_geoJsonMember8 property.
         */
        public void setSearchGetResponseTerrainHitsGeoJsonMember8(@jakarta.annotation.Nullable final SearchGetResponseTerrainHitsGeoJsonMember8 value) {
            this.searchGetResponseTerrainHitsGeoJsonMember8 = value;
        }
        /**
         * Sets the searchGetResponse_terrain_hits_geoJsonMember9 property value. Composed type representation for type {@link SearchGetResponseTerrainHitsGeoJsonMember9}
         * @param value Value to set for the searchGetResponse_terrain_hits_geoJsonMember9 property.
         */
        public void setSearchGetResponseTerrainHitsGeoJsonMember9(@jakarta.annotation.Nullable final SearchGetResponseTerrainHitsGeoJsonMember9 value) {
            this.searchGetResponseTerrainHitsGeoJsonMember9 = value;
        }
    }
}
