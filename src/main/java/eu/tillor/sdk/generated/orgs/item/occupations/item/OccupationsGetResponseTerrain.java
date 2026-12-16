package eu.tillor.sdk.generated.orgs.item.occupations.item;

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
/**
 * Only in the response when the request has `include=terrain`.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class OccupationsGetResponseTerrain implements AdditionalDataHolder, Parsable {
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
    private OccupationsGetResponseTerrainGeoJson geoJson;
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
     * The surfaceArea property
     */
    private Double surfaceArea;
    /**
     * The terrainTypeId property
     */
    private String terrainTypeId;
    /**
     * The updatedAt property
     */
    private OffsetDateTime updatedAt;
    /**
     * Instantiates a new {@link OccupationsGetResponseTerrain} and sets the default values.
     */
    public OccupationsGetResponseTerrain() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link OccupationsGetResponseTerrain}
     */
    @jakarta.annotation.Nonnull
    public static OccupationsGetResponseTerrain createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new OccupationsGetResponseTerrain();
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(12);
        deserializerMap.put("bookable", (n) -> { this.setBookable(n.getBooleanValue()); });
        deserializerMap.put("calculatedTariff", (n) -> { this.setCalculatedTariff(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("customFields", (n) -> { this.setCustomFields(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        deserializerMap.put("description", (n) -> { this.setDescription(n.getStringValue()); });
        deserializerMap.put("geoJson", (n) -> { this.setGeoJson(n.getObjectValue(OccupationsGetResponseTerrainGeoJson::createFromDiscriminatorValue)); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("metadata", (n) -> { this.setMetadata(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        deserializerMap.put("name", (n) -> { this.setName(n.getStringValue()); });
        deserializerMap.put("surfaceArea", (n) -> { this.setSurfaceArea(n.getDoubleValue()); });
        deserializerMap.put("terrainTypeId", (n) -> { this.setTerrainTypeId(n.getStringValue()); });
        deserializerMap.put("updatedAt", (n) -> { this.setUpdatedAt(n.getOffsetDateTimeValue()); });
        return deserializerMap;
    }
    /**
     * Gets the geoJson property value. The geoJson property
     * @return a {@link OccupationsGetResponseTerrainGeoJson}
     */
    @jakarta.annotation.Nullable
    public OccupationsGetResponseTerrainGeoJson getGeoJson() {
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
        writer.writeBooleanValue("bookable", this.getBookable());
        writer.writeObjectValue("calculatedTariff", eu.tillor.sdk.internal.Json.toNode(this.getCalculatedTariff()));
        writer.writeOffsetDateTimeValue("createdAt", this.getCreatedAt());
        writer.writeObjectValue("customFields", eu.tillor.sdk.internal.Json.toNode(this.getCustomFields()));
        writer.writeStringValue("description", this.getDescription());
        writer.writeObjectValue("geoJson", this.getGeoJson());
        writer.writeStringValue("id", this.getId());
        writer.writeObjectValue("metadata", eu.tillor.sdk.internal.Json.toNode(this.getMetadata()));
        writer.writeStringValue("name", this.getName());
        writer.writeDoubleValue("surfaceArea", this.getSurfaceArea());
        writer.writeStringValue("terrainTypeId", this.getTerrainTypeId());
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
    public void setGeoJson(@jakarta.annotation.Nullable final OccupationsGetResponseTerrainGeoJson value) {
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
     * Sets the updatedAt property value. The updatedAt property
     * @param value Value to set for the updatedAt property.
     */
    public void setUpdatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.updatedAt = value;
    }
    /**
     * Composed type wrapper for classes {@link OccupationsGetResponseTerrainGeoJsonMember1}, {@link OccupationsGetResponseTerrainGeoJsonMember2}, {@link OccupationsGetResponseTerrainGeoJsonMember3}, {@link OccupationsGetResponseTerrainGeoJsonMember4}, {@link OccupationsGetResponseTerrainGeoJsonMember5}, {@link OccupationsGetResponseTerrainGeoJsonMember6}, {@link OccupationsGetResponseTerrainGeoJsonMember7}, {@link OccupationsGetResponseTerrainGeoJsonMember8}, {@link OccupationsGetResponseTerrainGeoJsonMember9}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class OccupationsGetResponseTerrainGeoJson implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link OccupationsGetResponseTerrainGeoJsonMember1}
         */
        private OccupationsGetResponseTerrainGeoJsonMember1 occupationsGetResponseTerrainGeoJsonMember1;
        /**
         * Composed type representation for type {@link OccupationsGetResponseTerrainGeoJsonMember2}
         */
        private OccupationsGetResponseTerrainGeoJsonMember2 occupationsGetResponseTerrainGeoJsonMember2;
        /**
         * Composed type representation for type {@link OccupationsGetResponseTerrainGeoJsonMember3}
         */
        private OccupationsGetResponseTerrainGeoJsonMember3 occupationsGetResponseTerrainGeoJsonMember3;
        /**
         * Composed type representation for type {@link OccupationsGetResponseTerrainGeoJsonMember4}
         */
        private OccupationsGetResponseTerrainGeoJsonMember4 occupationsGetResponseTerrainGeoJsonMember4;
        /**
         * Composed type representation for type {@link OccupationsGetResponseTerrainGeoJsonMember5}
         */
        private OccupationsGetResponseTerrainGeoJsonMember5 occupationsGetResponseTerrainGeoJsonMember5;
        /**
         * Composed type representation for type {@link OccupationsGetResponseTerrainGeoJsonMember6}
         */
        private OccupationsGetResponseTerrainGeoJsonMember6 occupationsGetResponseTerrainGeoJsonMember6;
        /**
         * Composed type representation for type {@link OccupationsGetResponseTerrainGeoJsonMember7}
         */
        private OccupationsGetResponseTerrainGeoJsonMember7 occupationsGetResponseTerrainGeoJsonMember7;
        /**
         * Composed type representation for type {@link OccupationsGetResponseTerrainGeoJsonMember8}
         */
        private OccupationsGetResponseTerrainGeoJsonMember8 occupationsGetResponseTerrainGeoJsonMember8;
        /**
         * Composed type representation for type {@link OccupationsGetResponseTerrainGeoJsonMember9}
         */
        private OccupationsGetResponseTerrainGeoJsonMember9 occupationsGetResponseTerrainGeoJsonMember9;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link OccupationsGetResponseTerrainGeoJson}
         */
        @jakarta.annotation.Nonnull
        public static OccupationsGetResponseTerrainGeoJson createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final OccupationsGetResponseTerrainGeoJson result = new OccupationsGetResponseTerrainGeoJson();
            result.setOccupationsGetResponseTerrainGeoJsonMember1(new OccupationsGetResponseTerrainGeoJsonMember1());
            result.setOccupationsGetResponseTerrainGeoJsonMember2(new OccupationsGetResponseTerrainGeoJsonMember2());
            result.setOccupationsGetResponseTerrainGeoJsonMember3(new OccupationsGetResponseTerrainGeoJsonMember3());
            result.setOccupationsGetResponseTerrainGeoJsonMember4(new OccupationsGetResponseTerrainGeoJsonMember4());
            result.setOccupationsGetResponseTerrainGeoJsonMember5(new OccupationsGetResponseTerrainGeoJsonMember5());
            result.setOccupationsGetResponseTerrainGeoJsonMember6(new OccupationsGetResponseTerrainGeoJsonMember6());
            result.setOccupationsGetResponseTerrainGeoJsonMember7(new OccupationsGetResponseTerrainGeoJsonMember7());
            result.setOccupationsGetResponseTerrainGeoJsonMember8(new OccupationsGetResponseTerrainGeoJsonMember8());
            result.setOccupationsGetResponseTerrainGeoJsonMember9(new OccupationsGetResponseTerrainGeoJsonMember9());
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getOccupationsGetResponseTerrainGeoJsonMember1() != null || this.getOccupationsGetResponseTerrainGeoJsonMember2() != null || this.getOccupationsGetResponseTerrainGeoJsonMember3() != null || this.getOccupationsGetResponseTerrainGeoJsonMember4() != null || this.getOccupationsGetResponseTerrainGeoJsonMember5() != null || this.getOccupationsGetResponseTerrainGeoJsonMember6() != null || this.getOccupationsGetResponseTerrainGeoJsonMember7() != null || this.getOccupationsGetResponseTerrainGeoJsonMember8() != null || this.getOccupationsGetResponseTerrainGeoJsonMember9() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getOccupationsGetResponseTerrainGeoJsonMember1(), this.getOccupationsGetResponseTerrainGeoJsonMember2(), this.getOccupationsGetResponseTerrainGeoJsonMember3(), this.getOccupationsGetResponseTerrainGeoJsonMember4(), this.getOccupationsGetResponseTerrainGeoJsonMember5(), this.getOccupationsGetResponseTerrainGeoJsonMember6(), this.getOccupationsGetResponseTerrainGeoJsonMember7(), this.getOccupationsGetResponseTerrainGeoJsonMember8(), this.getOccupationsGetResponseTerrainGeoJsonMember9());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the OccupationsGetResponse_terrain_geoJsonMember1 property value. Composed type representation for type {@link OccupationsGetResponseTerrainGeoJsonMember1}
         * @return a {@link OccupationsGetResponseTerrainGeoJsonMember1}
         */
        @jakarta.annotation.Nullable
        public OccupationsGetResponseTerrainGeoJsonMember1 getOccupationsGetResponseTerrainGeoJsonMember1() {
            return this.occupationsGetResponseTerrainGeoJsonMember1;
        }
        /**
         * Gets the OccupationsGetResponse_terrain_geoJsonMember2 property value. Composed type representation for type {@link OccupationsGetResponseTerrainGeoJsonMember2}
         * @return a {@link OccupationsGetResponseTerrainGeoJsonMember2}
         */
        @jakarta.annotation.Nullable
        public OccupationsGetResponseTerrainGeoJsonMember2 getOccupationsGetResponseTerrainGeoJsonMember2() {
            return this.occupationsGetResponseTerrainGeoJsonMember2;
        }
        /**
         * Gets the OccupationsGetResponse_terrain_geoJsonMember3 property value. Composed type representation for type {@link OccupationsGetResponseTerrainGeoJsonMember3}
         * @return a {@link OccupationsGetResponseTerrainGeoJsonMember3}
         */
        @jakarta.annotation.Nullable
        public OccupationsGetResponseTerrainGeoJsonMember3 getOccupationsGetResponseTerrainGeoJsonMember3() {
            return this.occupationsGetResponseTerrainGeoJsonMember3;
        }
        /**
         * Gets the OccupationsGetResponse_terrain_geoJsonMember4 property value. Composed type representation for type {@link OccupationsGetResponseTerrainGeoJsonMember4}
         * @return a {@link OccupationsGetResponseTerrainGeoJsonMember4}
         */
        @jakarta.annotation.Nullable
        public OccupationsGetResponseTerrainGeoJsonMember4 getOccupationsGetResponseTerrainGeoJsonMember4() {
            return this.occupationsGetResponseTerrainGeoJsonMember4;
        }
        /**
         * Gets the OccupationsGetResponse_terrain_geoJsonMember5 property value. Composed type representation for type {@link OccupationsGetResponseTerrainGeoJsonMember5}
         * @return a {@link OccupationsGetResponseTerrainGeoJsonMember5}
         */
        @jakarta.annotation.Nullable
        public OccupationsGetResponseTerrainGeoJsonMember5 getOccupationsGetResponseTerrainGeoJsonMember5() {
            return this.occupationsGetResponseTerrainGeoJsonMember5;
        }
        /**
         * Gets the OccupationsGetResponse_terrain_geoJsonMember6 property value. Composed type representation for type {@link OccupationsGetResponseTerrainGeoJsonMember6}
         * @return a {@link OccupationsGetResponseTerrainGeoJsonMember6}
         */
        @jakarta.annotation.Nullable
        public OccupationsGetResponseTerrainGeoJsonMember6 getOccupationsGetResponseTerrainGeoJsonMember6() {
            return this.occupationsGetResponseTerrainGeoJsonMember6;
        }
        /**
         * Gets the OccupationsGetResponse_terrain_geoJsonMember7 property value. Composed type representation for type {@link OccupationsGetResponseTerrainGeoJsonMember7}
         * @return a {@link OccupationsGetResponseTerrainGeoJsonMember7}
         */
        @jakarta.annotation.Nullable
        public OccupationsGetResponseTerrainGeoJsonMember7 getOccupationsGetResponseTerrainGeoJsonMember7() {
            return this.occupationsGetResponseTerrainGeoJsonMember7;
        }
        /**
         * Gets the OccupationsGetResponse_terrain_geoJsonMember8 property value. Composed type representation for type {@link OccupationsGetResponseTerrainGeoJsonMember8}
         * @return a {@link OccupationsGetResponseTerrainGeoJsonMember8}
         */
        @jakarta.annotation.Nullable
        public OccupationsGetResponseTerrainGeoJsonMember8 getOccupationsGetResponseTerrainGeoJsonMember8() {
            return this.occupationsGetResponseTerrainGeoJsonMember8;
        }
        /**
         * Gets the OccupationsGetResponse_terrain_geoJsonMember9 property value. Composed type representation for type {@link OccupationsGetResponseTerrainGeoJsonMember9}
         * @return a {@link OccupationsGetResponseTerrainGeoJsonMember9}
         */
        @jakarta.annotation.Nullable
        public OccupationsGetResponseTerrainGeoJsonMember9 getOccupationsGetResponseTerrainGeoJsonMember9() {
            return this.occupationsGetResponseTerrainGeoJsonMember9;
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getOccupationsGetResponseTerrainGeoJsonMember1(), this.getOccupationsGetResponseTerrainGeoJsonMember2(), this.getOccupationsGetResponseTerrainGeoJsonMember3(), this.getOccupationsGetResponseTerrainGeoJsonMember4(), this.getOccupationsGetResponseTerrainGeoJsonMember5(), this.getOccupationsGetResponseTerrainGeoJsonMember6(), this.getOccupationsGetResponseTerrainGeoJsonMember7(), this.getOccupationsGetResponseTerrainGeoJsonMember8(), this.getOccupationsGetResponseTerrainGeoJsonMember9());
        }
        /**
         * Sets the OccupationsGetResponse_terrain_geoJsonMember1 property value. Composed type representation for type {@link OccupationsGetResponseTerrainGeoJsonMember1}
         * @param value Value to set for the OccupationsGetResponse_terrain_geoJsonMember1 property.
         */
        public void setOccupationsGetResponseTerrainGeoJsonMember1(@jakarta.annotation.Nullable final OccupationsGetResponseTerrainGeoJsonMember1 value) {
            this.occupationsGetResponseTerrainGeoJsonMember1 = value;
        }
        /**
         * Sets the OccupationsGetResponse_terrain_geoJsonMember2 property value. Composed type representation for type {@link OccupationsGetResponseTerrainGeoJsonMember2}
         * @param value Value to set for the OccupationsGetResponse_terrain_geoJsonMember2 property.
         */
        public void setOccupationsGetResponseTerrainGeoJsonMember2(@jakarta.annotation.Nullable final OccupationsGetResponseTerrainGeoJsonMember2 value) {
            this.occupationsGetResponseTerrainGeoJsonMember2 = value;
        }
        /**
         * Sets the OccupationsGetResponse_terrain_geoJsonMember3 property value. Composed type representation for type {@link OccupationsGetResponseTerrainGeoJsonMember3}
         * @param value Value to set for the OccupationsGetResponse_terrain_geoJsonMember3 property.
         */
        public void setOccupationsGetResponseTerrainGeoJsonMember3(@jakarta.annotation.Nullable final OccupationsGetResponseTerrainGeoJsonMember3 value) {
            this.occupationsGetResponseTerrainGeoJsonMember3 = value;
        }
        /**
         * Sets the OccupationsGetResponse_terrain_geoJsonMember4 property value. Composed type representation for type {@link OccupationsGetResponseTerrainGeoJsonMember4}
         * @param value Value to set for the OccupationsGetResponse_terrain_geoJsonMember4 property.
         */
        public void setOccupationsGetResponseTerrainGeoJsonMember4(@jakarta.annotation.Nullable final OccupationsGetResponseTerrainGeoJsonMember4 value) {
            this.occupationsGetResponseTerrainGeoJsonMember4 = value;
        }
        /**
         * Sets the OccupationsGetResponse_terrain_geoJsonMember5 property value. Composed type representation for type {@link OccupationsGetResponseTerrainGeoJsonMember5}
         * @param value Value to set for the OccupationsGetResponse_terrain_geoJsonMember5 property.
         */
        public void setOccupationsGetResponseTerrainGeoJsonMember5(@jakarta.annotation.Nullable final OccupationsGetResponseTerrainGeoJsonMember5 value) {
            this.occupationsGetResponseTerrainGeoJsonMember5 = value;
        }
        /**
         * Sets the OccupationsGetResponse_terrain_geoJsonMember6 property value. Composed type representation for type {@link OccupationsGetResponseTerrainGeoJsonMember6}
         * @param value Value to set for the OccupationsGetResponse_terrain_geoJsonMember6 property.
         */
        public void setOccupationsGetResponseTerrainGeoJsonMember6(@jakarta.annotation.Nullable final OccupationsGetResponseTerrainGeoJsonMember6 value) {
            this.occupationsGetResponseTerrainGeoJsonMember6 = value;
        }
        /**
         * Sets the OccupationsGetResponse_terrain_geoJsonMember7 property value. Composed type representation for type {@link OccupationsGetResponseTerrainGeoJsonMember7}
         * @param value Value to set for the OccupationsGetResponse_terrain_geoJsonMember7 property.
         */
        public void setOccupationsGetResponseTerrainGeoJsonMember7(@jakarta.annotation.Nullable final OccupationsGetResponseTerrainGeoJsonMember7 value) {
            this.occupationsGetResponseTerrainGeoJsonMember7 = value;
        }
        /**
         * Sets the OccupationsGetResponse_terrain_geoJsonMember8 property value. Composed type representation for type {@link OccupationsGetResponseTerrainGeoJsonMember8}
         * @param value Value to set for the OccupationsGetResponse_terrain_geoJsonMember8 property.
         */
        public void setOccupationsGetResponseTerrainGeoJsonMember8(@jakarta.annotation.Nullable final OccupationsGetResponseTerrainGeoJsonMember8 value) {
            this.occupationsGetResponseTerrainGeoJsonMember8 = value;
        }
        /**
         * Sets the OccupationsGetResponse_terrain_geoJsonMember9 property value. Composed type representation for type {@link OccupationsGetResponseTerrainGeoJsonMember9}
         * @param value Value to set for the OccupationsGetResponse_terrain_geoJsonMember9 property.
         */
        public void setOccupationsGetResponseTerrainGeoJsonMember9(@jakarta.annotation.Nullable final OccupationsGetResponseTerrainGeoJsonMember9 value) {
            this.occupationsGetResponseTerrainGeoJsonMember9 = value;
        }
    }
}
