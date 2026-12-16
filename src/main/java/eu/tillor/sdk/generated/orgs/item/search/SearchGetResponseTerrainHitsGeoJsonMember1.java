package eu.tillor.sdk.generated.orgs.item.search;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.ComposedTypeWrapper;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.ParseNodeHelper;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class SearchGetResponseTerrainHitsGeoJsonMember1 implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The geometries property
     */
    private java.util.List<SearchGetResponseTerrainHitsGeoJsonMember1Geometries> geometries;
    /**
     * The type property
     */
    private String type;
    /**
     * Instantiates a new {@link SearchGetResponseTerrainHitsGeoJsonMember1} and sets the default values.
     */
    public SearchGetResponseTerrainHitsGeoJsonMember1() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link SearchGetResponseTerrainHitsGeoJsonMember1}
     */
    @jakarta.annotation.Nonnull
    public static SearchGetResponseTerrainHitsGeoJsonMember1 createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new SearchGetResponseTerrainHitsGeoJsonMember1();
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
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(2);
        deserializerMap.put("geometries", (n) -> { this.setGeometries(n.getCollectionOfObjectValues(SearchGetResponseTerrainHitsGeoJsonMember1Geometries::createFromDiscriminatorValue)); });
        deserializerMap.put("type", (n) -> { this.setType(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the geometries property value. The geometries property
     * @return a {@link java.util.List<SearchGetResponseTerrainHitsGeoJsonMember1Geometries>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<SearchGetResponseTerrainHitsGeoJsonMember1Geometries> getGeometries() {
        return this.geometries;
    }
    /**
     * Gets the type property value. The type property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getType() {
        return this.type;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeCollectionOfObjectValues("geometries", this.getGeometries());
        writer.writeStringValue("type", this.getType());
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
     * Sets the geometries property value. The geometries property
     * @param value Value to set for the geometries property.
     */
    public void setGeometries(@jakarta.annotation.Nullable final java.util.List<SearchGetResponseTerrainHitsGeoJsonMember1Geometries> value) {
        this.geometries = value;
    }
    /**
     * Sets the type property value. The type property
     * @param value Value to set for the type property.
     */
    public void setType(@jakarta.annotation.Nullable final String value) {
        this.type = value;
    }
    /**
     * Composed type wrapper for classes {@link SearchGetResponseTerrainHitsGeoJsonMember1GeometriesMember1}, {@link SearchGetResponseTerrainHitsGeoJsonMember1GeometriesMember2}, {@link SearchGetResponseTerrainHitsGeoJsonMember1GeometriesMember3}, {@link SearchGetResponseTerrainHitsGeoJsonMember1GeometriesMember4}, {@link SearchGetResponseTerrainHitsGeoJsonMember1GeometriesMember5}, {@link SearchGetResponseTerrainHitsGeoJsonMember1GeometriesMember6}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class SearchGetResponseTerrainHitsGeoJsonMember1Geometries implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link SearchGetResponseTerrainHitsGeoJsonMember1GeometriesMember1}
         */
        private SearchGetResponseTerrainHitsGeoJsonMember1GeometriesMember1 searchGetResponseTerrainHitsGeoJsonMember1GeometriesMember1;
        /**
         * Composed type representation for type {@link SearchGetResponseTerrainHitsGeoJsonMember1GeometriesMember2}
         */
        private SearchGetResponseTerrainHitsGeoJsonMember1GeometriesMember2 searchGetResponseTerrainHitsGeoJsonMember1GeometriesMember2;
        /**
         * Composed type representation for type {@link SearchGetResponseTerrainHitsGeoJsonMember1GeometriesMember3}
         */
        private SearchGetResponseTerrainHitsGeoJsonMember1GeometriesMember3 searchGetResponseTerrainHitsGeoJsonMember1GeometriesMember3;
        /**
         * Composed type representation for type {@link SearchGetResponseTerrainHitsGeoJsonMember1GeometriesMember4}
         */
        private SearchGetResponseTerrainHitsGeoJsonMember1GeometriesMember4 searchGetResponseTerrainHitsGeoJsonMember1GeometriesMember4;
        /**
         * Composed type representation for type {@link SearchGetResponseTerrainHitsGeoJsonMember1GeometriesMember5}
         */
        private SearchGetResponseTerrainHitsGeoJsonMember1GeometriesMember5 searchGetResponseTerrainHitsGeoJsonMember1GeometriesMember5;
        /**
         * Composed type representation for type {@link SearchGetResponseTerrainHitsGeoJsonMember1GeometriesMember6}
         */
        private SearchGetResponseTerrainHitsGeoJsonMember1GeometriesMember6 searchGetResponseTerrainHitsGeoJsonMember1GeometriesMember6;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link SearchGetResponseTerrainHitsGeoJsonMember1Geometries}
         */
        @jakarta.annotation.Nonnull
        public static SearchGetResponseTerrainHitsGeoJsonMember1Geometries createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final SearchGetResponseTerrainHitsGeoJsonMember1Geometries result = new SearchGetResponseTerrainHitsGeoJsonMember1Geometries();
            result.setSearchGetResponseTerrainHitsGeoJsonMember1GeometriesMember1(new SearchGetResponseTerrainHitsGeoJsonMember1GeometriesMember1());
            result.setSearchGetResponseTerrainHitsGeoJsonMember1GeometriesMember2(new SearchGetResponseTerrainHitsGeoJsonMember1GeometriesMember2());
            result.setSearchGetResponseTerrainHitsGeoJsonMember1GeometriesMember3(new SearchGetResponseTerrainHitsGeoJsonMember1GeometriesMember3());
            result.setSearchGetResponseTerrainHitsGeoJsonMember1GeometriesMember4(new SearchGetResponseTerrainHitsGeoJsonMember1GeometriesMember4());
            result.setSearchGetResponseTerrainHitsGeoJsonMember1GeometriesMember5(new SearchGetResponseTerrainHitsGeoJsonMember1GeometriesMember5());
            result.setSearchGetResponseTerrainHitsGeoJsonMember1GeometriesMember6(new SearchGetResponseTerrainHitsGeoJsonMember1GeometriesMember6());
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getSearchGetResponseTerrainHitsGeoJsonMember1GeometriesMember1() != null || this.getSearchGetResponseTerrainHitsGeoJsonMember1GeometriesMember2() != null || this.getSearchGetResponseTerrainHitsGeoJsonMember1GeometriesMember3() != null || this.getSearchGetResponseTerrainHitsGeoJsonMember1GeometriesMember4() != null || this.getSearchGetResponseTerrainHitsGeoJsonMember1GeometriesMember5() != null || this.getSearchGetResponseTerrainHitsGeoJsonMember1GeometriesMember6() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getSearchGetResponseTerrainHitsGeoJsonMember1GeometriesMember1(), this.getSearchGetResponseTerrainHitsGeoJsonMember1GeometriesMember2(), this.getSearchGetResponseTerrainHitsGeoJsonMember1GeometriesMember3(), this.getSearchGetResponseTerrainHitsGeoJsonMember1GeometriesMember4(), this.getSearchGetResponseTerrainHitsGeoJsonMember1GeometriesMember5(), this.getSearchGetResponseTerrainHitsGeoJsonMember1GeometriesMember6());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the searchGetResponse_terrain_hits_geoJsonMember1_geometriesMember1 property value. Composed type representation for type {@link SearchGetResponseTerrainHitsGeoJsonMember1GeometriesMember1}
         * @return a {@link SearchGetResponseTerrainHitsGeoJsonMember1GeometriesMember1}
         */
        @jakarta.annotation.Nullable
        public SearchGetResponseTerrainHitsGeoJsonMember1GeometriesMember1 getSearchGetResponseTerrainHitsGeoJsonMember1GeometriesMember1() {
            return this.searchGetResponseTerrainHitsGeoJsonMember1GeometriesMember1;
        }
        /**
         * Gets the searchGetResponse_terrain_hits_geoJsonMember1_geometriesMember2 property value. Composed type representation for type {@link SearchGetResponseTerrainHitsGeoJsonMember1GeometriesMember2}
         * @return a {@link SearchGetResponseTerrainHitsGeoJsonMember1GeometriesMember2}
         */
        @jakarta.annotation.Nullable
        public SearchGetResponseTerrainHitsGeoJsonMember1GeometriesMember2 getSearchGetResponseTerrainHitsGeoJsonMember1GeometriesMember2() {
            return this.searchGetResponseTerrainHitsGeoJsonMember1GeometriesMember2;
        }
        /**
         * Gets the searchGetResponse_terrain_hits_geoJsonMember1_geometriesMember3 property value. Composed type representation for type {@link SearchGetResponseTerrainHitsGeoJsonMember1GeometriesMember3}
         * @return a {@link SearchGetResponseTerrainHitsGeoJsonMember1GeometriesMember3}
         */
        @jakarta.annotation.Nullable
        public SearchGetResponseTerrainHitsGeoJsonMember1GeometriesMember3 getSearchGetResponseTerrainHitsGeoJsonMember1GeometriesMember3() {
            return this.searchGetResponseTerrainHitsGeoJsonMember1GeometriesMember3;
        }
        /**
         * Gets the searchGetResponse_terrain_hits_geoJsonMember1_geometriesMember4 property value. Composed type representation for type {@link SearchGetResponseTerrainHitsGeoJsonMember1GeometriesMember4}
         * @return a {@link SearchGetResponseTerrainHitsGeoJsonMember1GeometriesMember4}
         */
        @jakarta.annotation.Nullable
        public SearchGetResponseTerrainHitsGeoJsonMember1GeometriesMember4 getSearchGetResponseTerrainHitsGeoJsonMember1GeometriesMember4() {
            return this.searchGetResponseTerrainHitsGeoJsonMember1GeometriesMember4;
        }
        /**
         * Gets the searchGetResponse_terrain_hits_geoJsonMember1_geometriesMember5 property value. Composed type representation for type {@link SearchGetResponseTerrainHitsGeoJsonMember1GeometriesMember5}
         * @return a {@link SearchGetResponseTerrainHitsGeoJsonMember1GeometriesMember5}
         */
        @jakarta.annotation.Nullable
        public SearchGetResponseTerrainHitsGeoJsonMember1GeometriesMember5 getSearchGetResponseTerrainHitsGeoJsonMember1GeometriesMember5() {
            return this.searchGetResponseTerrainHitsGeoJsonMember1GeometriesMember5;
        }
        /**
         * Gets the searchGetResponse_terrain_hits_geoJsonMember1_geometriesMember6 property value. Composed type representation for type {@link SearchGetResponseTerrainHitsGeoJsonMember1GeometriesMember6}
         * @return a {@link SearchGetResponseTerrainHitsGeoJsonMember1GeometriesMember6}
         */
        @jakarta.annotation.Nullable
        public SearchGetResponseTerrainHitsGeoJsonMember1GeometriesMember6 getSearchGetResponseTerrainHitsGeoJsonMember1GeometriesMember6() {
            return this.searchGetResponseTerrainHitsGeoJsonMember1GeometriesMember6;
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getSearchGetResponseTerrainHitsGeoJsonMember1GeometriesMember1(), this.getSearchGetResponseTerrainHitsGeoJsonMember1GeometriesMember2(), this.getSearchGetResponseTerrainHitsGeoJsonMember1GeometriesMember3(), this.getSearchGetResponseTerrainHitsGeoJsonMember1GeometriesMember4(), this.getSearchGetResponseTerrainHitsGeoJsonMember1GeometriesMember5(), this.getSearchGetResponseTerrainHitsGeoJsonMember1GeometriesMember6());
        }
        /**
         * Sets the searchGetResponse_terrain_hits_geoJsonMember1_geometriesMember1 property value. Composed type representation for type {@link SearchGetResponseTerrainHitsGeoJsonMember1GeometriesMember1}
         * @param value Value to set for the searchGetResponse_terrain_hits_geoJsonMember1_geometriesMember1 property.
         */
        public void setSearchGetResponseTerrainHitsGeoJsonMember1GeometriesMember1(@jakarta.annotation.Nullable final SearchGetResponseTerrainHitsGeoJsonMember1GeometriesMember1 value) {
            this.searchGetResponseTerrainHitsGeoJsonMember1GeometriesMember1 = value;
        }
        /**
         * Sets the searchGetResponse_terrain_hits_geoJsonMember1_geometriesMember2 property value. Composed type representation for type {@link SearchGetResponseTerrainHitsGeoJsonMember1GeometriesMember2}
         * @param value Value to set for the searchGetResponse_terrain_hits_geoJsonMember1_geometriesMember2 property.
         */
        public void setSearchGetResponseTerrainHitsGeoJsonMember1GeometriesMember2(@jakarta.annotation.Nullable final SearchGetResponseTerrainHitsGeoJsonMember1GeometriesMember2 value) {
            this.searchGetResponseTerrainHitsGeoJsonMember1GeometriesMember2 = value;
        }
        /**
         * Sets the searchGetResponse_terrain_hits_geoJsonMember1_geometriesMember3 property value. Composed type representation for type {@link SearchGetResponseTerrainHitsGeoJsonMember1GeometriesMember3}
         * @param value Value to set for the searchGetResponse_terrain_hits_geoJsonMember1_geometriesMember3 property.
         */
        public void setSearchGetResponseTerrainHitsGeoJsonMember1GeometriesMember3(@jakarta.annotation.Nullable final SearchGetResponseTerrainHitsGeoJsonMember1GeometriesMember3 value) {
            this.searchGetResponseTerrainHitsGeoJsonMember1GeometriesMember3 = value;
        }
        /**
         * Sets the searchGetResponse_terrain_hits_geoJsonMember1_geometriesMember4 property value. Composed type representation for type {@link SearchGetResponseTerrainHitsGeoJsonMember1GeometriesMember4}
         * @param value Value to set for the searchGetResponse_terrain_hits_geoJsonMember1_geometriesMember4 property.
         */
        public void setSearchGetResponseTerrainHitsGeoJsonMember1GeometriesMember4(@jakarta.annotation.Nullable final SearchGetResponseTerrainHitsGeoJsonMember1GeometriesMember4 value) {
            this.searchGetResponseTerrainHitsGeoJsonMember1GeometriesMember4 = value;
        }
        /**
         * Sets the searchGetResponse_terrain_hits_geoJsonMember1_geometriesMember5 property value. Composed type representation for type {@link SearchGetResponseTerrainHitsGeoJsonMember1GeometriesMember5}
         * @param value Value to set for the searchGetResponse_terrain_hits_geoJsonMember1_geometriesMember5 property.
         */
        public void setSearchGetResponseTerrainHitsGeoJsonMember1GeometriesMember5(@jakarta.annotation.Nullable final SearchGetResponseTerrainHitsGeoJsonMember1GeometriesMember5 value) {
            this.searchGetResponseTerrainHitsGeoJsonMember1GeometriesMember5 = value;
        }
        /**
         * Sets the searchGetResponse_terrain_hits_geoJsonMember1_geometriesMember6 property value. Composed type representation for type {@link SearchGetResponseTerrainHitsGeoJsonMember1GeometriesMember6}
         * @param value Value to set for the searchGetResponse_terrain_hits_geoJsonMember1_geometriesMember6 property.
         */
        public void setSearchGetResponseTerrainHitsGeoJsonMember1GeometriesMember6(@jakarta.annotation.Nullable final SearchGetResponseTerrainHitsGeoJsonMember1GeometriesMember6 value) {
            this.searchGetResponseTerrainHitsGeoJsonMember1GeometriesMember6 = value;
        }
    }
}
