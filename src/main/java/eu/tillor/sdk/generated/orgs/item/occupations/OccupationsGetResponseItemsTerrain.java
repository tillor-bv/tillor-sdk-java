package eu.tillor.sdk.generated.orgs.item.occupations;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.ComposedTypeWrapper;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.ParseNodeHelper;
import com.microsoft.kiota.serialization.SerializationWriter;
import com.microsoft.kiota.serialization.UntypedNode;
import eu.tillor.sdk.generated.models.Meter;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * Only in the response when the request has `include=terrain`.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class OccupationsGetResponseItemsTerrain implements AdditionalDataHolder, Parsable {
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
    private OccupationsGetResponseItemsTerrainGeoJson geoJson;
    /**
     * The id property
     */
    private String id;
    /**
     * The metadata property
     */
    private Object metadata;
    /**
     * The meters property
     */
    private java.util.List<Meter> meters;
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
     * Instantiates a new {@link OccupationsGetResponseItemsTerrain} and sets the default values.
     */
    public OccupationsGetResponseItemsTerrain() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link OccupationsGetResponseItemsTerrain}
     */
    @jakarta.annotation.Nonnull
    public static OccupationsGetResponseItemsTerrain createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new OccupationsGetResponseItemsTerrain();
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(13);
        deserializerMap.put("bookable", (n) -> { this.setBookable(n.getBooleanValue()); });
        deserializerMap.put("calculatedTariff", (n) -> { this.setCalculatedTariff(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("customFields", (n) -> { this.setCustomFields(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        deserializerMap.put("description", (n) -> { this.setDescription(n.getStringValue()); });
        deserializerMap.put("geoJson", (n) -> { this.setGeoJson(n.getObjectValue(OccupationsGetResponseItemsTerrainGeoJson::createFromDiscriminatorValue)); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("metadata", (n) -> { this.setMetadata(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        deserializerMap.put("meters", (n) -> { this.setMeters(n.getCollectionOfObjectValues(Meter::createFromDiscriminatorValue)); });
        deserializerMap.put("name", (n) -> { this.setName(n.getStringValue()); });
        deserializerMap.put("surfaceArea", (n) -> { this.setSurfaceArea(n.getDoubleValue()); });
        deserializerMap.put("terrainTypeId", (n) -> { this.setTerrainTypeId(n.getStringValue()); });
        deserializerMap.put("updatedAt", (n) -> { this.setUpdatedAt(n.getOffsetDateTimeValue()); });
        return deserializerMap;
    }
    /**
     * Gets the geoJson property value. The geoJson property
     * @return a {@link OccupationsGetResponseItemsTerrainGeoJson}
     */
    @jakarta.annotation.Nullable
    public OccupationsGetResponseItemsTerrainGeoJson getGeoJson() {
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
     * Gets the meters property value. The meters property
     * @return a {@link java.util.List<Meter>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<Meter> getMeters() {
        return this.meters;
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
        writer.writeCollectionOfObjectValues("meters", this.getMeters());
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
    public void setGeoJson(@jakarta.annotation.Nullable final OccupationsGetResponseItemsTerrainGeoJson value) {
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
     * Sets the meters property value. The meters property
     * @param value Value to set for the meters property.
     */
    public void setMeters(@jakarta.annotation.Nullable final java.util.List<Meter> value) {
        this.meters = value;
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
     * Composed type wrapper for classes {@link OccupationsGetResponseItemsTerrainGeoJsonMember1}, {@link OccupationsGetResponseItemsTerrainGeoJsonMember2}, {@link OccupationsGetResponseItemsTerrainGeoJsonMember3}, {@link OccupationsGetResponseItemsTerrainGeoJsonMember4}, {@link OccupationsGetResponseItemsTerrainGeoJsonMember5}, {@link OccupationsGetResponseItemsTerrainGeoJsonMember6}, {@link OccupationsGetResponseItemsTerrainGeoJsonMember7}, {@link OccupationsGetResponseItemsTerrainGeoJsonMember8}, {@link OccupationsGetResponseItemsTerrainGeoJsonMember9}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class OccupationsGetResponseItemsTerrainGeoJson implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link OccupationsGetResponseItemsTerrainGeoJsonMember1}
         */
        private OccupationsGetResponseItemsTerrainGeoJsonMember1 occupationsGetResponseItemsTerrainGeoJsonMember1;
        /**
         * Composed type representation for type {@link OccupationsGetResponseItemsTerrainGeoJsonMember2}
         */
        private OccupationsGetResponseItemsTerrainGeoJsonMember2 occupationsGetResponseItemsTerrainGeoJsonMember2;
        /**
         * Composed type representation for type {@link OccupationsGetResponseItemsTerrainGeoJsonMember3}
         */
        private OccupationsGetResponseItemsTerrainGeoJsonMember3 occupationsGetResponseItemsTerrainGeoJsonMember3;
        /**
         * Composed type representation for type {@link OccupationsGetResponseItemsTerrainGeoJsonMember4}
         */
        private OccupationsGetResponseItemsTerrainGeoJsonMember4 occupationsGetResponseItemsTerrainGeoJsonMember4;
        /**
         * Composed type representation for type {@link OccupationsGetResponseItemsTerrainGeoJsonMember5}
         */
        private OccupationsGetResponseItemsTerrainGeoJsonMember5 occupationsGetResponseItemsTerrainGeoJsonMember5;
        /**
         * Composed type representation for type {@link OccupationsGetResponseItemsTerrainGeoJsonMember6}
         */
        private OccupationsGetResponseItemsTerrainGeoJsonMember6 occupationsGetResponseItemsTerrainGeoJsonMember6;
        /**
         * Composed type representation for type {@link OccupationsGetResponseItemsTerrainGeoJsonMember7}
         */
        private OccupationsGetResponseItemsTerrainGeoJsonMember7 occupationsGetResponseItemsTerrainGeoJsonMember7;
        /**
         * Composed type representation for type {@link OccupationsGetResponseItemsTerrainGeoJsonMember8}
         */
        private OccupationsGetResponseItemsTerrainGeoJsonMember8 occupationsGetResponseItemsTerrainGeoJsonMember8;
        /**
         * Composed type representation for type {@link OccupationsGetResponseItemsTerrainGeoJsonMember9}
         */
        private OccupationsGetResponseItemsTerrainGeoJsonMember9 occupationsGetResponseItemsTerrainGeoJsonMember9;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link OccupationsGetResponseItemsTerrainGeoJson}
         */
        @jakarta.annotation.Nonnull
        public static OccupationsGetResponseItemsTerrainGeoJson createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final OccupationsGetResponseItemsTerrainGeoJson result = new OccupationsGetResponseItemsTerrainGeoJson();
            result.setOccupationsGetResponseItemsTerrainGeoJsonMember1(new OccupationsGetResponseItemsTerrainGeoJsonMember1());
            result.setOccupationsGetResponseItemsTerrainGeoJsonMember2(new OccupationsGetResponseItemsTerrainGeoJsonMember2());
            result.setOccupationsGetResponseItemsTerrainGeoJsonMember3(new OccupationsGetResponseItemsTerrainGeoJsonMember3());
            result.setOccupationsGetResponseItemsTerrainGeoJsonMember4(new OccupationsGetResponseItemsTerrainGeoJsonMember4());
            result.setOccupationsGetResponseItemsTerrainGeoJsonMember5(new OccupationsGetResponseItemsTerrainGeoJsonMember5());
            result.setOccupationsGetResponseItemsTerrainGeoJsonMember6(new OccupationsGetResponseItemsTerrainGeoJsonMember6());
            result.setOccupationsGetResponseItemsTerrainGeoJsonMember7(new OccupationsGetResponseItemsTerrainGeoJsonMember7());
            result.setOccupationsGetResponseItemsTerrainGeoJsonMember8(new OccupationsGetResponseItemsTerrainGeoJsonMember8());
            result.setOccupationsGetResponseItemsTerrainGeoJsonMember9(new OccupationsGetResponseItemsTerrainGeoJsonMember9());
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getOccupationsGetResponseItemsTerrainGeoJsonMember1() != null || this.getOccupationsGetResponseItemsTerrainGeoJsonMember2() != null || this.getOccupationsGetResponseItemsTerrainGeoJsonMember3() != null || this.getOccupationsGetResponseItemsTerrainGeoJsonMember4() != null || this.getOccupationsGetResponseItemsTerrainGeoJsonMember5() != null || this.getOccupationsGetResponseItemsTerrainGeoJsonMember6() != null || this.getOccupationsGetResponseItemsTerrainGeoJsonMember7() != null || this.getOccupationsGetResponseItemsTerrainGeoJsonMember8() != null || this.getOccupationsGetResponseItemsTerrainGeoJsonMember9() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getOccupationsGetResponseItemsTerrainGeoJsonMember1(), this.getOccupationsGetResponseItemsTerrainGeoJsonMember2(), this.getOccupationsGetResponseItemsTerrainGeoJsonMember3(), this.getOccupationsGetResponseItemsTerrainGeoJsonMember4(), this.getOccupationsGetResponseItemsTerrainGeoJsonMember5(), this.getOccupationsGetResponseItemsTerrainGeoJsonMember6(), this.getOccupationsGetResponseItemsTerrainGeoJsonMember7(), this.getOccupationsGetResponseItemsTerrainGeoJsonMember8(), this.getOccupationsGetResponseItemsTerrainGeoJsonMember9());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the occupationsGetResponse_items_terrain_geoJsonMember1 property value. Composed type representation for type {@link OccupationsGetResponseItemsTerrainGeoJsonMember1}
         * @return a {@link OccupationsGetResponseItemsTerrainGeoJsonMember1}
         */
        @jakarta.annotation.Nullable
        public OccupationsGetResponseItemsTerrainGeoJsonMember1 getOccupationsGetResponseItemsTerrainGeoJsonMember1() {
            return this.occupationsGetResponseItemsTerrainGeoJsonMember1;
        }
        /**
         * Gets the occupationsGetResponse_items_terrain_geoJsonMember2 property value. Composed type representation for type {@link OccupationsGetResponseItemsTerrainGeoJsonMember2}
         * @return a {@link OccupationsGetResponseItemsTerrainGeoJsonMember2}
         */
        @jakarta.annotation.Nullable
        public OccupationsGetResponseItemsTerrainGeoJsonMember2 getOccupationsGetResponseItemsTerrainGeoJsonMember2() {
            return this.occupationsGetResponseItemsTerrainGeoJsonMember2;
        }
        /**
         * Gets the occupationsGetResponse_items_terrain_geoJsonMember3 property value. Composed type representation for type {@link OccupationsGetResponseItemsTerrainGeoJsonMember3}
         * @return a {@link OccupationsGetResponseItemsTerrainGeoJsonMember3}
         */
        @jakarta.annotation.Nullable
        public OccupationsGetResponseItemsTerrainGeoJsonMember3 getOccupationsGetResponseItemsTerrainGeoJsonMember3() {
            return this.occupationsGetResponseItemsTerrainGeoJsonMember3;
        }
        /**
         * Gets the occupationsGetResponse_items_terrain_geoJsonMember4 property value. Composed type representation for type {@link OccupationsGetResponseItemsTerrainGeoJsonMember4}
         * @return a {@link OccupationsGetResponseItemsTerrainGeoJsonMember4}
         */
        @jakarta.annotation.Nullable
        public OccupationsGetResponseItemsTerrainGeoJsonMember4 getOccupationsGetResponseItemsTerrainGeoJsonMember4() {
            return this.occupationsGetResponseItemsTerrainGeoJsonMember4;
        }
        /**
         * Gets the occupationsGetResponse_items_terrain_geoJsonMember5 property value. Composed type representation for type {@link OccupationsGetResponseItemsTerrainGeoJsonMember5}
         * @return a {@link OccupationsGetResponseItemsTerrainGeoJsonMember5}
         */
        @jakarta.annotation.Nullable
        public OccupationsGetResponseItemsTerrainGeoJsonMember5 getOccupationsGetResponseItemsTerrainGeoJsonMember5() {
            return this.occupationsGetResponseItemsTerrainGeoJsonMember5;
        }
        /**
         * Gets the occupationsGetResponse_items_terrain_geoJsonMember6 property value. Composed type representation for type {@link OccupationsGetResponseItemsTerrainGeoJsonMember6}
         * @return a {@link OccupationsGetResponseItemsTerrainGeoJsonMember6}
         */
        @jakarta.annotation.Nullable
        public OccupationsGetResponseItemsTerrainGeoJsonMember6 getOccupationsGetResponseItemsTerrainGeoJsonMember6() {
            return this.occupationsGetResponseItemsTerrainGeoJsonMember6;
        }
        /**
         * Gets the occupationsGetResponse_items_terrain_geoJsonMember7 property value. Composed type representation for type {@link OccupationsGetResponseItemsTerrainGeoJsonMember7}
         * @return a {@link OccupationsGetResponseItemsTerrainGeoJsonMember7}
         */
        @jakarta.annotation.Nullable
        public OccupationsGetResponseItemsTerrainGeoJsonMember7 getOccupationsGetResponseItemsTerrainGeoJsonMember7() {
            return this.occupationsGetResponseItemsTerrainGeoJsonMember7;
        }
        /**
         * Gets the occupationsGetResponse_items_terrain_geoJsonMember8 property value. Composed type representation for type {@link OccupationsGetResponseItemsTerrainGeoJsonMember8}
         * @return a {@link OccupationsGetResponseItemsTerrainGeoJsonMember8}
         */
        @jakarta.annotation.Nullable
        public OccupationsGetResponseItemsTerrainGeoJsonMember8 getOccupationsGetResponseItemsTerrainGeoJsonMember8() {
            return this.occupationsGetResponseItemsTerrainGeoJsonMember8;
        }
        /**
         * Gets the occupationsGetResponse_items_terrain_geoJsonMember9 property value. Composed type representation for type {@link OccupationsGetResponseItemsTerrainGeoJsonMember9}
         * @return a {@link OccupationsGetResponseItemsTerrainGeoJsonMember9}
         */
        @jakarta.annotation.Nullable
        public OccupationsGetResponseItemsTerrainGeoJsonMember9 getOccupationsGetResponseItemsTerrainGeoJsonMember9() {
            return this.occupationsGetResponseItemsTerrainGeoJsonMember9;
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getOccupationsGetResponseItemsTerrainGeoJsonMember1(), this.getOccupationsGetResponseItemsTerrainGeoJsonMember2(), this.getOccupationsGetResponseItemsTerrainGeoJsonMember3(), this.getOccupationsGetResponseItemsTerrainGeoJsonMember4(), this.getOccupationsGetResponseItemsTerrainGeoJsonMember5(), this.getOccupationsGetResponseItemsTerrainGeoJsonMember6(), this.getOccupationsGetResponseItemsTerrainGeoJsonMember7(), this.getOccupationsGetResponseItemsTerrainGeoJsonMember8(), this.getOccupationsGetResponseItemsTerrainGeoJsonMember9());
        }
        /**
         * Sets the occupationsGetResponse_items_terrain_geoJsonMember1 property value. Composed type representation for type {@link OccupationsGetResponseItemsTerrainGeoJsonMember1}
         * @param value Value to set for the occupationsGetResponse_items_terrain_geoJsonMember1 property.
         */
        public void setOccupationsGetResponseItemsTerrainGeoJsonMember1(@jakarta.annotation.Nullable final OccupationsGetResponseItemsTerrainGeoJsonMember1 value) {
            this.occupationsGetResponseItemsTerrainGeoJsonMember1 = value;
        }
        /**
         * Sets the occupationsGetResponse_items_terrain_geoJsonMember2 property value. Composed type representation for type {@link OccupationsGetResponseItemsTerrainGeoJsonMember2}
         * @param value Value to set for the occupationsGetResponse_items_terrain_geoJsonMember2 property.
         */
        public void setOccupationsGetResponseItemsTerrainGeoJsonMember2(@jakarta.annotation.Nullable final OccupationsGetResponseItemsTerrainGeoJsonMember2 value) {
            this.occupationsGetResponseItemsTerrainGeoJsonMember2 = value;
        }
        /**
         * Sets the occupationsGetResponse_items_terrain_geoJsonMember3 property value. Composed type representation for type {@link OccupationsGetResponseItemsTerrainGeoJsonMember3}
         * @param value Value to set for the occupationsGetResponse_items_terrain_geoJsonMember3 property.
         */
        public void setOccupationsGetResponseItemsTerrainGeoJsonMember3(@jakarta.annotation.Nullable final OccupationsGetResponseItemsTerrainGeoJsonMember3 value) {
            this.occupationsGetResponseItemsTerrainGeoJsonMember3 = value;
        }
        /**
         * Sets the occupationsGetResponse_items_terrain_geoJsonMember4 property value. Composed type representation for type {@link OccupationsGetResponseItemsTerrainGeoJsonMember4}
         * @param value Value to set for the occupationsGetResponse_items_terrain_geoJsonMember4 property.
         */
        public void setOccupationsGetResponseItemsTerrainGeoJsonMember4(@jakarta.annotation.Nullable final OccupationsGetResponseItemsTerrainGeoJsonMember4 value) {
            this.occupationsGetResponseItemsTerrainGeoJsonMember4 = value;
        }
        /**
         * Sets the occupationsGetResponse_items_terrain_geoJsonMember5 property value. Composed type representation for type {@link OccupationsGetResponseItemsTerrainGeoJsonMember5}
         * @param value Value to set for the occupationsGetResponse_items_terrain_geoJsonMember5 property.
         */
        public void setOccupationsGetResponseItemsTerrainGeoJsonMember5(@jakarta.annotation.Nullable final OccupationsGetResponseItemsTerrainGeoJsonMember5 value) {
            this.occupationsGetResponseItemsTerrainGeoJsonMember5 = value;
        }
        /**
         * Sets the occupationsGetResponse_items_terrain_geoJsonMember6 property value. Composed type representation for type {@link OccupationsGetResponseItemsTerrainGeoJsonMember6}
         * @param value Value to set for the occupationsGetResponse_items_terrain_geoJsonMember6 property.
         */
        public void setOccupationsGetResponseItemsTerrainGeoJsonMember6(@jakarta.annotation.Nullable final OccupationsGetResponseItemsTerrainGeoJsonMember6 value) {
            this.occupationsGetResponseItemsTerrainGeoJsonMember6 = value;
        }
        /**
         * Sets the occupationsGetResponse_items_terrain_geoJsonMember7 property value. Composed type representation for type {@link OccupationsGetResponseItemsTerrainGeoJsonMember7}
         * @param value Value to set for the occupationsGetResponse_items_terrain_geoJsonMember7 property.
         */
        public void setOccupationsGetResponseItemsTerrainGeoJsonMember7(@jakarta.annotation.Nullable final OccupationsGetResponseItemsTerrainGeoJsonMember7 value) {
            this.occupationsGetResponseItemsTerrainGeoJsonMember7 = value;
        }
        /**
         * Sets the occupationsGetResponse_items_terrain_geoJsonMember8 property value. Composed type representation for type {@link OccupationsGetResponseItemsTerrainGeoJsonMember8}
         * @param value Value to set for the occupationsGetResponse_items_terrain_geoJsonMember8 property.
         */
        public void setOccupationsGetResponseItemsTerrainGeoJsonMember8(@jakarta.annotation.Nullable final OccupationsGetResponseItemsTerrainGeoJsonMember8 value) {
            this.occupationsGetResponseItemsTerrainGeoJsonMember8 = value;
        }
        /**
         * Sets the occupationsGetResponse_items_terrain_geoJsonMember9 property value. Composed type representation for type {@link OccupationsGetResponseItemsTerrainGeoJsonMember9}
         * @param value Value to set for the occupationsGetResponse_items_terrain_geoJsonMember9 property.
         */
        public void setOccupationsGetResponseItemsTerrainGeoJsonMember9(@jakarta.annotation.Nullable final OccupationsGetResponseItemsTerrainGeoJsonMember9 value) {
            this.occupationsGetResponseItemsTerrainGeoJsonMember9 = value;
        }
    }
}
