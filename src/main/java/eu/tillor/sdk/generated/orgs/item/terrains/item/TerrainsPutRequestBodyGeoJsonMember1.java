package eu.tillor.sdk.generated.orgs.item.terrains.item;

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
public class TerrainsPutRequestBodyGeoJsonMember1 implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The geometries property
     */
    private java.util.List<TerrainsPutRequestBodyGeoJsonMember1Geometries> geometries;
    /**
     * The type property
     */
    private String type;
    /**
     * Instantiates a new {@link TerrainsPutRequestBodyGeoJsonMember1} and sets the default values.
     */
    public TerrainsPutRequestBodyGeoJsonMember1() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link TerrainsPutRequestBodyGeoJsonMember1}
     */
    @jakarta.annotation.Nonnull
    public static TerrainsPutRequestBodyGeoJsonMember1 createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new TerrainsPutRequestBodyGeoJsonMember1();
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
        deserializerMap.put("geometries", (n) -> { this.setGeometries(n.getCollectionOfObjectValues(TerrainsPutRequestBodyGeoJsonMember1Geometries::createFromDiscriminatorValue)); });
        deserializerMap.put("type", (n) -> { this.setType(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the geometries property value. The geometries property
     * @return a {@link java.util.List<TerrainsPutRequestBodyGeoJsonMember1Geometries>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<TerrainsPutRequestBodyGeoJsonMember1Geometries> getGeometries() {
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
    public void setGeometries(@jakarta.annotation.Nullable final java.util.List<TerrainsPutRequestBodyGeoJsonMember1Geometries> value) {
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
     * Composed type wrapper for classes {@link TerrainsPutRequestBodyGeoJsonMember1GeometriesMember1}, {@link TerrainsPutRequestBodyGeoJsonMember1GeometriesMember2}, {@link TerrainsPutRequestBodyGeoJsonMember1GeometriesMember3}, {@link TerrainsPutRequestBodyGeoJsonMember1GeometriesMember4}, {@link TerrainsPutRequestBodyGeoJsonMember1GeometriesMember5}, {@link TerrainsPutRequestBodyGeoJsonMember1GeometriesMember6}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class TerrainsPutRequestBodyGeoJsonMember1Geometries implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link TerrainsPutRequestBodyGeoJsonMember1GeometriesMember1}
         */
        private TerrainsPutRequestBodyGeoJsonMember1GeometriesMember1 terrainsPutRequestBodyGeoJsonMember1GeometriesMember1;
        /**
         * Composed type representation for type {@link TerrainsPutRequestBodyGeoJsonMember1GeometriesMember2}
         */
        private TerrainsPutRequestBodyGeoJsonMember1GeometriesMember2 terrainsPutRequestBodyGeoJsonMember1GeometriesMember2;
        /**
         * Composed type representation for type {@link TerrainsPutRequestBodyGeoJsonMember1GeometriesMember3}
         */
        private TerrainsPutRequestBodyGeoJsonMember1GeometriesMember3 terrainsPutRequestBodyGeoJsonMember1GeometriesMember3;
        /**
         * Composed type representation for type {@link TerrainsPutRequestBodyGeoJsonMember1GeometriesMember4}
         */
        private TerrainsPutRequestBodyGeoJsonMember1GeometriesMember4 terrainsPutRequestBodyGeoJsonMember1GeometriesMember4;
        /**
         * Composed type representation for type {@link TerrainsPutRequestBodyGeoJsonMember1GeometriesMember5}
         */
        private TerrainsPutRequestBodyGeoJsonMember1GeometriesMember5 terrainsPutRequestBodyGeoJsonMember1GeometriesMember5;
        /**
         * Composed type representation for type {@link TerrainsPutRequestBodyGeoJsonMember1GeometriesMember6}
         */
        private TerrainsPutRequestBodyGeoJsonMember1GeometriesMember6 terrainsPutRequestBodyGeoJsonMember1GeometriesMember6;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link TerrainsPutRequestBodyGeoJsonMember1Geometries}
         */
        @jakarta.annotation.Nonnull
        public static TerrainsPutRequestBodyGeoJsonMember1Geometries createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final TerrainsPutRequestBodyGeoJsonMember1Geometries result = new TerrainsPutRequestBodyGeoJsonMember1Geometries();
            result.setTerrainsPutRequestBodyGeoJsonMember1GeometriesMember1(new TerrainsPutRequestBodyGeoJsonMember1GeometriesMember1());
            result.setTerrainsPutRequestBodyGeoJsonMember1GeometriesMember2(new TerrainsPutRequestBodyGeoJsonMember1GeometriesMember2());
            result.setTerrainsPutRequestBodyGeoJsonMember1GeometriesMember3(new TerrainsPutRequestBodyGeoJsonMember1GeometriesMember3());
            result.setTerrainsPutRequestBodyGeoJsonMember1GeometriesMember4(new TerrainsPutRequestBodyGeoJsonMember1GeometriesMember4());
            result.setTerrainsPutRequestBodyGeoJsonMember1GeometriesMember5(new TerrainsPutRequestBodyGeoJsonMember1GeometriesMember5());
            result.setTerrainsPutRequestBodyGeoJsonMember1GeometriesMember6(new TerrainsPutRequestBodyGeoJsonMember1GeometriesMember6());
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getTerrainsPutRequestBodyGeoJsonMember1GeometriesMember1() != null || this.getTerrainsPutRequestBodyGeoJsonMember1GeometriesMember2() != null || this.getTerrainsPutRequestBodyGeoJsonMember1GeometriesMember3() != null || this.getTerrainsPutRequestBodyGeoJsonMember1GeometriesMember4() != null || this.getTerrainsPutRequestBodyGeoJsonMember1GeometriesMember5() != null || this.getTerrainsPutRequestBodyGeoJsonMember1GeometriesMember6() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getTerrainsPutRequestBodyGeoJsonMember1GeometriesMember1(), this.getTerrainsPutRequestBodyGeoJsonMember1GeometriesMember2(), this.getTerrainsPutRequestBodyGeoJsonMember1GeometriesMember3(), this.getTerrainsPutRequestBodyGeoJsonMember1GeometriesMember4(), this.getTerrainsPutRequestBodyGeoJsonMember1GeometriesMember5(), this.getTerrainsPutRequestBodyGeoJsonMember1GeometriesMember6());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the TerrainsPutRequestBody_geoJsonMember1_geometriesMember1 property value. Composed type representation for type {@link TerrainsPutRequestBodyGeoJsonMember1GeometriesMember1}
         * @return a {@link TerrainsPutRequestBodyGeoJsonMember1GeometriesMember1}
         */
        @jakarta.annotation.Nullable
        public TerrainsPutRequestBodyGeoJsonMember1GeometriesMember1 getTerrainsPutRequestBodyGeoJsonMember1GeometriesMember1() {
            return this.terrainsPutRequestBodyGeoJsonMember1GeometriesMember1;
        }
        /**
         * Gets the TerrainsPutRequestBody_geoJsonMember1_geometriesMember2 property value. Composed type representation for type {@link TerrainsPutRequestBodyGeoJsonMember1GeometriesMember2}
         * @return a {@link TerrainsPutRequestBodyGeoJsonMember1GeometriesMember2}
         */
        @jakarta.annotation.Nullable
        public TerrainsPutRequestBodyGeoJsonMember1GeometriesMember2 getTerrainsPutRequestBodyGeoJsonMember1GeometriesMember2() {
            return this.terrainsPutRequestBodyGeoJsonMember1GeometriesMember2;
        }
        /**
         * Gets the TerrainsPutRequestBody_geoJsonMember1_geometriesMember3 property value. Composed type representation for type {@link TerrainsPutRequestBodyGeoJsonMember1GeometriesMember3}
         * @return a {@link TerrainsPutRequestBodyGeoJsonMember1GeometriesMember3}
         */
        @jakarta.annotation.Nullable
        public TerrainsPutRequestBodyGeoJsonMember1GeometriesMember3 getTerrainsPutRequestBodyGeoJsonMember1GeometriesMember3() {
            return this.terrainsPutRequestBodyGeoJsonMember1GeometriesMember3;
        }
        /**
         * Gets the TerrainsPutRequestBody_geoJsonMember1_geometriesMember4 property value. Composed type representation for type {@link TerrainsPutRequestBodyGeoJsonMember1GeometriesMember4}
         * @return a {@link TerrainsPutRequestBodyGeoJsonMember1GeometriesMember4}
         */
        @jakarta.annotation.Nullable
        public TerrainsPutRequestBodyGeoJsonMember1GeometriesMember4 getTerrainsPutRequestBodyGeoJsonMember1GeometriesMember4() {
            return this.terrainsPutRequestBodyGeoJsonMember1GeometriesMember4;
        }
        /**
         * Gets the TerrainsPutRequestBody_geoJsonMember1_geometriesMember5 property value. Composed type representation for type {@link TerrainsPutRequestBodyGeoJsonMember1GeometriesMember5}
         * @return a {@link TerrainsPutRequestBodyGeoJsonMember1GeometriesMember5}
         */
        @jakarta.annotation.Nullable
        public TerrainsPutRequestBodyGeoJsonMember1GeometriesMember5 getTerrainsPutRequestBodyGeoJsonMember1GeometriesMember5() {
            return this.terrainsPutRequestBodyGeoJsonMember1GeometriesMember5;
        }
        /**
         * Gets the TerrainsPutRequestBody_geoJsonMember1_geometriesMember6 property value. Composed type representation for type {@link TerrainsPutRequestBodyGeoJsonMember1GeometriesMember6}
         * @return a {@link TerrainsPutRequestBodyGeoJsonMember1GeometriesMember6}
         */
        @jakarta.annotation.Nullable
        public TerrainsPutRequestBodyGeoJsonMember1GeometriesMember6 getTerrainsPutRequestBodyGeoJsonMember1GeometriesMember6() {
            return this.terrainsPutRequestBodyGeoJsonMember1GeometriesMember6;
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getTerrainsPutRequestBodyGeoJsonMember1GeometriesMember1(), this.getTerrainsPutRequestBodyGeoJsonMember1GeometriesMember2(), this.getTerrainsPutRequestBodyGeoJsonMember1GeometriesMember3(), this.getTerrainsPutRequestBodyGeoJsonMember1GeometriesMember4(), this.getTerrainsPutRequestBodyGeoJsonMember1GeometriesMember5(), this.getTerrainsPutRequestBodyGeoJsonMember1GeometriesMember6());
        }
        /**
         * Sets the TerrainsPutRequestBody_geoJsonMember1_geometriesMember1 property value. Composed type representation for type {@link TerrainsPutRequestBodyGeoJsonMember1GeometriesMember1}
         * @param value Value to set for the TerrainsPutRequestBody_geoJsonMember1_geometriesMember1 property.
         */
        public void setTerrainsPutRequestBodyGeoJsonMember1GeometriesMember1(@jakarta.annotation.Nullable final TerrainsPutRequestBodyGeoJsonMember1GeometriesMember1 value) {
            this.terrainsPutRequestBodyGeoJsonMember1GeometriesMember1 = value;
        }
        /**
         * Sets the TerrainsPutRequestBody_geoJsonMember1_geometriesMember2 property value. Composed type representation for type {@link TerrainsPutRequestBodyGeoJsonMember1GeometriesMember2}
         * @param value Value to set for the TerrainsPutRequestBody_geoJsonMember1_geometriesMember2 property.
         */
        public void setTerrainsPutRequestBodyGeoJsonMember1GeometriesMember2(@jakarta.annotation.Nullable final TerrainsPutRequestBodyGeoJsonMember1GeometriesMember2 value) {
            this.terrainsPutRequestBodyGeoJsonMember1GeometriesMember2 = value;
        }
        /**
         * Sets the TerrainsPutRequestBody_geoJsonMember1_geometriesMember3 property value. Composed type representation for type {@link TerrainsPutRequestBodyGeoJsonMember1GeometriesMember3}
         * @param value Value to set for the TerrainsPutRequestBody_geoJsonMember1_geometriesMember3 property.
         */
        public void setTerrainsPutRequestBodyGeoJsonMember1GeometriesMember3(@jakarta.annotation.Nullable final TerrainsPutRequestBodyGeoJsonMember1GeometriesMember3 value) {
            this.terrainsPutRequestBodyGeoJsonMember1GeometriesMember3 = value;
        }
        /**
         * Sets the TerrainsPutRequestBody_geoJsonMember1_geometriesMember4 property value. Composed type representation for type {@link TerrainsPutRequestBodyGeoJsonMember1GeometriesMember4}
         * @param value Value to set for the TerrainsPutRequestBody_geoJsonMember1_geometriesMember4 property.
         */
        public void setTerrainsPutRequestBodyGeoJsonMember1GeometriesMember4(@jakarta.annotation.Nullable final TerrainsPutRequestBodyGeoJsonMember1GeometriesMember4 value) {
            this.terrainsPutRequestBodyGeoJsonMember1GeometriesMember4 = value;
        }
        /**
         * Sets the TerrainsPutRequestBody_geoJsonMember1_geometriesMember5 property value. Composed type representation for type {@link TerrainsPutRequestBodyGeoJsonMember1GeometriesMember5}
         * @param value Value to set for the TerrainsPutRequestBody_geoJsonMember1_geometriesMember5 property.
         */
        public void setTerrainsPutRequestBodyGeoJsonMember1GeometriesMember5(@jakarta.annotation.Nullable final TerrainsPutRequestBodyGeoJsonMember1GeometriesMember5 value) {
            this.terrainsPutRequestBodyGeoJsonMember1GeometriesMember5 = value;
        }
        /**
         * Sets the TerrainsPutRequestBody_geoJsonMember1_geometriesMember6 property value. Composed type representation for type {@link TerrainsPutRequestBodyGeoJsonMember1GeometriesMember6}
         * @param value Value to set for the TerrainsPutRequestBody_geoJsonMember1_geometriesMember6 property.
         */
        public void setTerrainsPutRequestBodyGeoJsonMember1GeometriesMember6(@jakarta.annotation.Nullable final TerrainsPutRequestBodyGeoJsonMember1GeometriesMember6 value) {
            this.terrainsPutRequestBodyGeoJsonMember1GeometriesMember6 = value;
        }
    }
}
