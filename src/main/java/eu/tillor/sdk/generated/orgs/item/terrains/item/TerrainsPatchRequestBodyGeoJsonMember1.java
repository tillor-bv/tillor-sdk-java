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
public class TerrainsPatchRequestBodyGeoJsonMember1 implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The geometries property
     */
    private java.util.List<TerrainsPatchRequestBodyGeoJsonMember1Geometries> geometries;
    /**
     * The type property
     */
    private String type;
    /**
     * Instantiates a new {@link TerrainsPatchRequestBodyGeoJsonMember1} and sets the default values.
     */
    public TerrainsPatchRequestBodyGeoJsonMember1() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link TerrainsPatchRequestBodyGeoJsonMember1}
     */
    @jakarta.annotation.Nonnull
    public static TerrainsPatchRequestBodyGeoJsonMember1 createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new TerrainsPatchRequestBodyGeoJsonMember1();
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
        deserializerMap.put("geometries", (n) -> { this.setGeometries(n.getCollectionOfObjectValues(TerrainsPatchRequestBodyGeoJsonMember1Geometries::createFromDiscriminatorValue)); });
        deserializerMap.put("type", (n) -> { this.setType(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the geometries property value. The geometries property
     * @return a {@link java.util.List<TerrainsPatchRequestBodyGeoJsonMember1Geometries>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<TerrainsPatchRequestBodyGeoJsonMember1Geometries> getGeometries() {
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
    public void setGeometries(@jakarta.annotation.Nullable final java.util.List<TerrainsPatchRequestBodyGeoJsonMember1Geometries> value) {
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
     * Composed type wrapper for classes {@link TerrainsPatchRequestBodyGeoJsonMember1GeometriesMember1}, {@link TerrainsPatchRequestBodyGeoJsonMember1GeometriesMember2}, {@link TerrainsPatchRequestBodyGeoJsonMember1GeometriesMember3}, {@link TerrainsPatchRequestBodyGeoJsonMember1GeometriesMember4}, {@link TerrainsPatchRequestBodyGeoJsonMember1GeometriesMember5}, {@link TerrainsPatchRequestBodyGeoJsonMember1GeometriesMember6}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class TerrainsPatchRequestBodyGeoJsonMember1Geometries implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link TerrainsPatchRequestBodyGeoJsonMember1GeometriesMember1}
         */
        private TerrainsPatchRequestBodyGeoJsonMember1GeometriesMember1 terrainsPatchRequestBodyGeoJsonMember1GeometriesMember1;
        /**
         * Composed type representation for type {@link TerrainsPatchRequestBodyGeoJsonMember1GeometriesMember2}
         */
        private TerrainsPatchRequestBodyGeoJsonMember1GeometriesMember2 terrainsPatchRequestBodyGeoJsonMember1GeometriesMember2;
        /**
         * Composed type representation for type {@link TerrainsPatchRequestBodyGeoJsonMember1GeometriesMember3}
         */
        private TerrainsPatchRequestBodyGeoJsonMember1GeometriesMember3 terrainsPatchRequestBodyGeoJsonMember1GeometriesMember3;
        /**
         * Composed type representation for type {@link TerrainsPatchRequestBodyGeoJsonMember1GeometriesMember4}
         */
        private TerrainsPatchRequestBodyGeoJsonMember1GeometriesMember4 terrainsPatchRequestBodyGeoJsonMember1GeometriesMember4;
        /**
         * Composed type representation for type {@link TerrainsPatchRequestBodyGeoJsonMember1GeometriesMember5}
         */
        private TerrainsPatchRequestBodyGeoJsonMember1GeometriesMember5 terrainsPatchRequestBodyGeoJsonMember1GeometriesMember5;
        /**
         * Composed type representation for type {@link TerrainsPatchRequestBodyGeoJsonMember1GeometriesMember6}
         */
        private TerrainsPatchRequestBodyGeoJsonMember1GeometriesMember6 terrainsPatchRequestBodyGeoJsonMember1GeometriesMember6;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link TerrainsPatchRequestBodyGeoJsonMember1Geometries}
         */
        @jakarta.annotation.Nonnull
        public static TerrainsPatchRequestBodyGeoJsonMember1Geometries createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final TerrainsPatchRequestBodyGeoJsonMember1Geometries result = new TerrainsPatchRequestBodyGeoJsonMember1Geometries();
            result.setTerrainsPatchRequestBodyGeoJsonMember1GeometriesMember1(new TerrainsPatchRequestBodyGeoJsonMember1GeometriesMember1());
            result.setTerrainsPatchRequestBodyGeoJsonMember1GeometriesMember2(new TerrainsPatchRequestBodyGeoJsonMember1GeometriesMember2());
            result.setTerrainsPatchRequestBodyGeoJsonMember1GeometriesMember3(new TerrainsPatchRequestBodyGeoJsonMember1GeometriesMember3());
            result.setTerrainsPatchRequestBodyGeoJsonMember1GeometriesMember4(new TerrainsPatchRequestBodyGeoJsonMember1GeometriesMember4());
            result.setTerrainsPatchRequestBodyGeoJsonMember1GeometriesMember5(new TerrainsPatchRequestBodyGeoJsonMember1GeometriesMember5());
            result.setTerrainsPatchRequestBodyGeoJsonMember1GeometriesMember6(new TerrainsPatchRequestBodyGeoJsonMember1GeometriesMember6());
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getTerrainsPatchRequestBodyGeoJsonMember1GeometriesMember1() != null || this.getTerrainsPatchRequestBodyGeoJsonMember1GeometriesMember2() != null || this.getTerrainsPatchRequestBodyGeoJsonMember1GeometriesMember3() != null || this.getTerrainsPatchRequestBodyGeoJsonMember1GeometriesMember4() != null || this.getTerrainsPatchRequestBodyGeoJsonMember1GeometriesMember5() != null || this.getTerrainsPatchRequestBodyGeoJsonMember1GeometriesMember6() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getTerrainsPatchRequestBodyGeoJsonMember1GeometriesMember1(), this.getTerrainsPatchRequestBodyGeoJsonMember1GeometriesMember2(), this.getTerrainsPatchRequestBodyGeoJsonMember1GeometriesMember3(), this.getTerrainsPatchRequestBodyGeoJsonMember1GeometriesMember4(), this.getTerrainsPatchRequestBodyGeoJsonMember1GeometriesMember5(), this.getTerrainsPatchRequestBodyGeoJsonMember1GeometriesMember6());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the TerrainsPatchRequestBody_geoJsonMember1_geometriesMember1 property value. Composed type representation for type {@link TerrainsPatchRequestBodyGeoJsonMember1GeometriesMember1}
         * @return a {@link TerrainsPatchRequestBodyGeoJsonMember1GeometriesMember1}
         */
        @jakarta.annotation.Nullable
        public TerrainsPatchRequestBodyGeoJsonMember1GeometriesMember1 getTerrainsPatchRequestBodyGeoJsonMember1GeometriesMember1() {
            return this.terrainsPatchRequestBodyGeoJsonMember1GeometriesMember1;
        }
        /**
         * Gets the TerrainsPatchRequestBody_geoJsonMember1_geometriesMember2 property value. Composed type representation for type {@link TerrainsPatchRequestBodyGeoJsonMember1GeometriesMember2}
         * @return a {@link TerrainsPatchRequestBodyGeoJsonMember1GeometriesMember2}
         */
        @jakarta.annotation.Nullable
        public TerrainsPatchRequestBodyGeoJsonMember1GeometriesMember2 getTerrainsPatchRequestBodyGeoJsonMember1GeometriesMember2() {
            return this.terrainsPatchRequestBodyGeoJsonMember1GeometriesMember2;
        }
        /**
         * Gets the TerrainsPatchRequestBody_geoJsonMember1_geometriesMember3 property value. Composed type representation for type {@link TerrainsPatchRequestBodyGeoJsonMember1GeometriesMember3}
         * @return a {@link TerrainsPatchRequestBodyGeoJsonMember1GeometriesMember3}
         */
        @jakarta.annotation.Nullable
        public TerrainsPatchRequestBodyGeoJsonMember1GeometriesMember3 getTerrainsPatchRequestBodyGeoJsonMember1GeometriesMember3() {
            return this.terrainsPatchRequestBodyGeoJsonMember1GeometriesMember3;
        }
        /**
         * Gets the TerrainsPatchRequestBody_geoJsonMember1_geometriesMember4 property value. Composed type representation for type {@link TerrainsPatchRequestBodyGeoJsonMember1GeometriesMember4}
         * @return a {@link TerrainsPatchRequestBodyGeoJsonMember1GeometriesMember4}
         */
        @jakarta.annotation.Nullable
        public TerrainsPatchRequestBodyGeoJsonMember1GeometriesMember4 getTerrainsPatchRequestBodyGeoJsonMember1GeometriesMember4() {
            return this.terrainsPatchRequestBodyGeoJsonMember1GeometriesMember4;
        }
        /**
         * Gets the TerrainsPatchRequestBody_geoJsonMember1_geometriesMember5 property value. Composed type representation for type {@link TerrainsPatchRequestBodyGeoJsonMember1GeometriesMember5}
         * @return a {@link TerrainsPatchRequestBodyGeoJsonMember1GeometriesMember5}
         */
        @jakarta.annotation.Nullable
        public TerrainsPatchRequestBodyGeoJsonMember1GeometriesMember5 getTerrainsPatchRequestBodyGeoJsonMember1GeometriesMember5() {
            return this.terrainsPatchRequestBodyGeoJsonMember1GeometriesMember5;
        }
        /**
         * Gets the TerrainsPatchRequestBody_geoJsonMember1_geometriesMember6 property value. Composed type representation for type {@link TerrainsPatchRequestBodyGeoJsonMember1GeometriesMember6}
         * @return a {@link TerrainsPatchRequestBodyGeoJsonMember1GeometriesMember6}
         */
        @jakarta.annotation.Nullable
        public TerrainsPatchRequestBodyGeoJsonMember1GeometriesMember6 getTerrainsPatchRequestBodyGeoJsonMember1GeometriesMember6() {
            return this.terrainsPatchRequestBodyGeoJsonMember1GeometriesMember6;
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getTerrainsPatchRequestBodyGeoJsonMember1GeometriesMember1(), this.getTerrainsPatchRequestBodyGeoJsonMember1GeometriesMember2(), this.getTerrainsPatchRequestBodyGeoJsonMember1GeometriesMember3(), this.getTerrainsPatchRequestBodyGeoJsonMember1GeometriesMember4(), this.getTerrainsPatchRequestBodyGeoJsonMember1GeometriesMember5(), this.getTerrainsPatchRequestBodyGeoJsonMember1GeometriesMember6());
        }
        /**
         * Sets the TerrainsPatchRequestBody_geoJsonMember1_geometriesMember1 property value. Composed type representation for type {@link TerrainsPatchRequestBodyGeoJsonMember1GeometriesMember1}
         * @param value Value to set for the TerrainsPatchRequestBody_geoJsonMember1_geometriesMember1 property.
         */
        public void setTerrainsPatchRequestBodyGeoJsonMember1GeometriesMember1(@jakarta.annotation.Nullable final TerrainsPatchRequestBodyGeoJsonMember1GeometriesMember1 value) {
            this.terrainsPatchRequestBodyGeoJsonMember1GeometriesMember1 = value;
        }
        /**
         * Sets the TerrainsPatchRequestBody_geoJsonMember1_geometriesMember2 property value. Composed type representation for type {@link TerrainsPatchRequestBodyGeoJsonMember1GeometriesMember2}
         * @param value Value to set for the TerrainsPatchRequestBody_geoJsonMember1_geometriesMember2 property.
         */
        public void setTerrainsPatchRequestBodyGeoJsonMember1GeometriesMember2(@jakarta.annotation.Nullable final TerrainsPatchRequestBodyGeoJsonMember1GeometriesMember2 value) {
            this.terrainsPatchRequestBodyGeoJsonMember1GeometriesMember2 = value;
        }
        /**
         * Sets the TerrainsPatchRequestBody_geoJsonMember1_geometriesMember3 property value. Composed type representation for type {@link TerrainsPatchRequestBodyGeoJsonMember1GeometriesMember3}
         * @param value Value to set for the TerrainsPatchRequestBody_geoJsonMember1_geometriesMember3 property.
         */
        public void setTerrainsPatchRequestBodyGeoJsonMember1GeometriesMember3(@jakarta.annotation.Nullable final TerrainsPatchRequestBodyGeoJsonMember1GeometriesMember3 value) {
            this.terrainsPatchRequestBodyGeoJsonMember1GeometriesMember3 = value;
        }
        /**
         * Sets the TerrainsPatchRequestBody_geoJsonMember1_geometriesMember4 property value. Composed type representation for type {@link TerrainsPatchRequestBodyGeoJsonMember1GeometriesMember4}
         * @param value Value to set for the TerrainsPatchRequestBody_geoJsonMember1_geometriesMember4 property.
         */
        public void setTerrainsPatchRequestBodyGeoJsonMember1GeometriesMember4(@jakarta.annotation.Nullable final TerrainsPatchRequestBodyGeoJsonMember1GeometriesMember4 value) {
            this.terrainsPatchRequestBodyGeoJsonMember1GeometriesMember4 = value;
        }
        /**
         * Sets the TerrainsPatchRequestBody_geoJsonMember1_geometriesMember5 property value. Composed type representation for type {@link TerrainsPatchRequestBodyGeoJsonMember1GeometriesMember5}
         * @param value Value to set for the TerrainsPatchRequestBody_geoJsonMember1_geometriesMember5 property.
         */
        public void setTerrainsPatchRequestBodyGeoJsonMember1GeometriesMember5(@jakarta.annotation.Nullable final TerrainsPatchRequestBodyGeoJsonMember1GeometriesMember5 value) {
            this.terrainsPatchRequestBodyGeoJsonMember1GeometriesMember5 = value;
        }
        /**
         * Sets the TerrainsPatchRequestBody_geoJsonMember1_geometriesMember6 property value. Composed type representation for type {@link TerrainsPatchRequestBodyGeoJsonMember1GeometriesMember6}
         * @param value Value to set for the TerrainsPatchRequestBody_geoJsonMember1_geometriesMember6 property.
         */
        public void setTerrainsPatchRequestBodyGeoJsonMember1GeometriesMember6(@jakarta.annotation.Nullable final TerrainsPatchRequestBodyGeoJsonMember1GeometriesMember6 value) {
            this.terrainsPatchRequestBodyGeoJsonMember1GeometriesMember6 = value;
        }
    }
}
