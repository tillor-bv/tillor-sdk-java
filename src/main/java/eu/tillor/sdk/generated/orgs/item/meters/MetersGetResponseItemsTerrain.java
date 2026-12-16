package eu.tillor.sdk.generated.orgs.item.meters;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.ComposedTypeWrapper;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.ParseNodeHelper;
import com.microsoft.kiota.serialization.SerializationWriter;
import com.microsoft.kiota.serialization.UntypedNode;
import eu.tillor.sdk.generated.models.OccupationWithCustomer;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * Only in the response when the request has `include=terrain`.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class MetersGetResponseItemsTerrain implements AdditionalDataHolder, Parsable {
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
    private MetersGetResponseItemsTerrainGeoJson geoJson;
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
     * The occupations property
     */
    private java.util.List<OccupationWithCustomer> occupations;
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
     * Instantiates a new {@link MetersGetResponseItemsTerrain} and sets the default values.
     */
    public MetersGetResponseItemsTerrain() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link MetersGetResponseItemsTerrain}
     */
    @jakarta.annotation.Nonnull
    public static MetersGetResponseItemsTerrain createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new MetersGetResponseItemsTerrain();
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
        deserializerMap.put("geoJson", (n) -> { this.setGeoJson(n.getObjectValue(MetersGetResponseItemsTerrainGeoJson::createFromDiscriminatorValue)); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("metadata", (n) -> { this.setMetadata(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        deserializerMap.put("name", (n) -> { this.setName(n.getStringValue()); });
        deserializerMap.put("occupations", (n) -> { this.setOccupations(n.getCollectionOfObjectValues(OccupationWithCustomer::createFromDiscriminatorValue)); });
        deserializerMap.put("surfaceArea", (n) -> { this.setSurfaceArea(n.getDoubleValue()); });
        deserializerMap.put("terrainTypeId", (n) -> { this.setTerrainTypeId(n.getStringValue()); });
        deserializerMap.put("updatedAt", (n) -> { this.setUpdatedAt(n.getOffsetDateTimeValue()); });
        return deserializerMap;
    }
    /**
     * Gets the geoJson property value. The geoJson property
     * @return a {@link MetersGetResponseItemsTerrainGeoJson}
     */
    @jakarta.annotation.Nullable
    public MetersGetResponseItemsTerrainGeoJson getGeoJson() {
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
     * Gets the occupations property value. The occupations property
     * @return a {@link java.util.List<OccupationWithCustomer>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<OccupationWithCustomer> getOccupations() {
        return this.occupations;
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
        writer.writeCollectionOfObjectValues("occupations", this.getOccupations());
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
    public void setGeoJson(@jakarta.annotation.Nullable final MetersGetResponseItemsTerrainGeoJson value) {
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
     * Sets the occupations property value. The occupations property
     * @param value Value to set for the occupations property.
     */
    public void setOccupations(@jakarta.annotation.Nullable final java.util.List<OccupationWithCustomer> value) {
        this.occupations = value;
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
     * Composed type wrapper for classes {@link MetersGetResponseItemsTerrainGeoJsonMember1}, {@link MetersGetResponseItemsTerrainGeoJsonMember2}, {@link MetersGetResponseItemsTerrainGeoJsonMember3}, {@link MetersGetResponseItemsTerrainGeoJsonMember4}, {@link MetersGetResponseItemsTerrainGeoJsonMember5}, {@link MetersGetResponseItemsTerrainGeoJsonMember6}, {@link MetersGetResponseItemsTerrainGeoJsonMember7}, {@link MetersGetResponseItemsTerrainGeoJsonMember8}, {@link MetersGetResponseItemsTerrainGeoJsonMember9}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class MetersGetResponseItemsTerrainGeoJson implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link MetersGetResponseItemsTerrainGeoJsonMember1}
         */
        private MetersGetResponseItemsTerrainGeoJsonMember1 metersGetResponseItemsTerrainGeoJsonMember1;
        /**
         * Composed type representation for type {@link MetersGetResponseItemsTerrainGeoJsonMember2}
         */
        private MetersGetResponseItemsTerrainGeoJsonMember2 metersGetResponseItemsTerrainGeoJsonMember2;
        /**
         * Composed type representation for type {@link MetersGetResponseItemsTerrainGeoJsonMember3}
         */
        private MetersGetResponseItemsTerrainGeoJsonMember3 metersGetResponseItemsTerrainGeoJsonMember3;
        /**
         * Composed type representation for type {@link MetersGetResponseItemsTerrainGeoJsonMember4}
         */
        private MetersGetResponseItemsTerrainGeoJsonMember4 metersGetResponseItemsTerrainGeoJsonMember4;
        /**
         * Composed type representation for type {@link MetersGetResponseItemsTerrainGeoJsonMember5}
         */
        private MetersGetResponseItemsTerrainGeoJsonMember5 metersGetResponseItemsTerrainGeoJsonMember5;
        /**
         * Composed type representation for type {@link MetersGetResponseItemsTerrainGeoJsonMember6}
         */
        private MetersGetResponseItemsTerrainGeoJsonMember6 metersGetResponseItemsTerrainGeoJsonMember6;
        /**
         * Composed type representation for type {@link MetersGetResponseItemsTerrainGeoJsonMember7}
         */
        private MetersGetResponseItemsTerrainGeoJsonMember7 metersGetResponseItemsTerrainGeoJsonMember7;
        /**
         * Composed type representation for type {@link MetersGetResponseItemsTerrainGeoJsonMember8}
         */
        private MetersGetResponseItemsTerrainGeoJsonMember8 metersGetResponseItemsTerrainGeoJsonMember8;
        /**
         * Composed type representation for type {@link MetersGetResponseItemsTerrainGeoJsonMember9}
         */
        private MetersGetResponseItemsTerrainGeoJsonMember9 metersGetResponseItemsTerrainGeoJsonMember9;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link MetersGetResponseItemsTerrainGeoJson}
         */
        @jakarta.annotation.Nonnull
        public static MetersGetResponseItemsTerrainGeoJson createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final MetersGetResponseItemsTerrainGeoJson result = new MetersGetResponseItemsTerrainGeoJson();
            result.setMetersGetResponseItemsTerrainGeoJsonMember1(new MetersGetResponseItemsTerrainGeoJsonMember1());
            result.setMetersGetResponseItemsTerrainGeoJsonMember2(new MetersGetResponseItemsTerrainGeoJsonMember2());
            result.setMetersGetResponseItemsTerrainGeoJsonMember3(new MetersGetResponseItemsTerrainGeoJsonMember3());
            result.setMetersGetResponseItemsTerrainGeoJsonMember4(new MetersGetResponseItemsTerrainGeoJsonMember4());
            result.setMetersGetResponseItemsTerrainGeoJsonMember5(new MetersGetResponseItemsTerrainGeoJsonMember5());
            result.setMetersGetResponseItemsTerrainGeoJsonMember6(new MetersGetResponseItemsTerrainGeoJsonMember6());
            result.setMetersGetResponseItemsTerrainGeoJsonMember7(new MetersGetResponseItemsTerrainGeoJsonMember7());
            result.setMetersGetResponseItemsTerrainGeoJsonMember8(new MetersGetResponseItemsTerrainGeoJsonMember8());
            result.setMetersGetResponseItemsTerrainGeoJsonMember9(new MetersGetResponseItemsTerrainGeoJsonMember9());
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getMetersGetResponseItemsTerrainGeoJsonMember1() != null || this.getMetersGetResponseItemsTerrainGeoJsonMember2() != null || this.getMetersGetResponseItemsTerrainGeoJsonMember3() != null || this.getMetersGetResponseItemsTerrainGeoJsonMember4() != null || this.getMetersGetResponseItemsTerrainGeoJsonMember5() != null || this.getMetersGetResponseItemsTerrainGeoJsonMember6() != null || this.getMetersGetResponseItemsTerrainGeoJsonMember7() != null || this.getMetersGetResponseItemsTerrainGeoJsonMember8() != null || this.getMetersGetResponseItemsTerrainGeoJsonMember9() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getMetersGetResponseItemsTerrainGeoJsonMember1(), this.getMetersGetResponseItemsTerrainGeoJsonMember2(), this.getMetersGetResponseItemsTerrainGeoJsonMember3(), this.getMetersGetResponseItemsTerrainGeoJsonMember4(), this.getMetersGetResponseItemsTerrainGeoJsonMember5(), this.getMetersGetResponseItemsTerrainGeoJsonMember6(), this.getMetersGetResponseItemsTerrainGeoJsonMember7(), this.getMetersGetResponseItemsTerrainGeoJsonMember8(), this.getMetersGetResponseItemsTerrainGeoJsonMember9());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the metersGetResponse_items_terrain_geoJsonMember1 property value. Composed type representation for type {@link MetersGetResponseItemsTerrainGeoJsonMember1}
         * @return a {@link MetersGetResponseItemsTerrainGeoJsonMember1}
         */
        @jakarta.annotation.Nullable
        public MetersGetResponseItemsTerrainGeoJsonMember1 getMetersGetResponseItemsTerrainGeoJsonMember1() {
            return this.metersGetResponseItemsTerrainGeoJsonMember1;
        }
        /**
         * Gets the metersGetResponse_items_terrain_geoJsonMember2 property value. Composed type representation for type {@link MetersGetResponseItemsTerrainGeoJsonMember2}
         * @return a {@link MetersGetResponseItemsTerrainGeoJsonMember2}
         */
        @jakarta.annotation.Nullable
        public MetersGetResponseItemsTerrainGeoJsonMember2 getMetersGetResponseItemsTerrainGeoJsonMember2() {
            return this.metersGetResponseItemsTerrainGeoJsonMember2;
        }
        /**
         * Gets the metersGetResponse_items_terrain_geoJsonMember3 property value. Composed type representation for type {@link MetersGetResponseItemsTerrainGeoJsonMember3}
         * @return a {@link MetersGetResponseItemsTerrainGeoJsonMember3}
         */
        @jakarta.annotation.Nullable
        public MetersGetResponseItemsTerrainGeoJsonMember3 getMetersGetResponseItemsTerrainGeoJsonMember3() {
            return this.metersGetResponseItemsTerrainGeoJsonMember3;
        }
        /**
         * Gets the metersGetResponse_items_terrain_geoJsonMember4 property value. Composed type representation for type {@link MetersGetResponseItemsTerrainGeoJsonMember4}
         * @return a {@link MetersGetResponseItemsTerrainGeoJsonMember4}
         */
        @jakarta.annotation.Nullable
        public MetersGetResponseItemsTerrainGeoJsonMember4 getMetersGetResponseItemsTerrainGeoJsonMember4() {
            return this.metersGetResponseItemsTerrainGeoJsonMember4;
        }
        /**
         * Gets the metersGetResponse_items_terrain_geoJsonMember5 property value. Composed type representation for type {@link MetersGetResponseItemsTerrainGeoJsonMember5}
         * @return a {@link MetersGetResponseItemsTerrainGeoJsonMember5}
         */
        @jakarta.annotation.Nullable
        public MetersGetResponseItemsTerrainGeoJsonMember5 getMetersGetResponseItemsTerrainGeoJsonMember5() {
            return this.metersGetResponseItemsTerrainGeoJsonMember5;
        }
        /**
         * Gets the metersGetResponse_items_terrain_geoJsonMember6 property value. Composed type representation for type {@link MetersGetResponseItemsTerrainGeoJsonMember6}
         * @return a {@link MetersGetResponseItemsTerrainGeoJsonMember6}
         */
        @jakarta.annotation.Nullable
        public MetersGetResponseItemsTerrainGeoJsonMember6 getMetersGetResponseItemsTerrainGeoJsonMember6() {
            return this.metersGetResponseItemsTerrainGeoJsonMember6;
        }
        /**
         * Gets the metersGetResponse_items_terrain_geoJsonMember7 property value. Composed type representation for type {@link MetersGetResponseItemsTerrainGeoJsonMember7}
         * @return a {@link MetersGetResponseItemsTerrainGeoJsonMember7}
         */
        @jakarta.annotation.Nullable
        public MetersGetResponseItemsTerrainGeoJsonMember7 getMetersGetResponseItemsTerrainGeoJsonMember7() {
            return this.metersGetResponseItemsTerrainGeoJsonMember7;
        }
        /**
         * Gets the metersGetResponse_items_terrain_geoJsonMember8 property value. Composed type representation for type {@link MetersGetResponseItemsTerrainGeoJsonMember8}
         * @return a {@link MetersGetResponseItemsTerrainGeoJsonMember8}
         */
        @jakarta.annotation.Nullable
        public MetersGetResponseItemsTerrainGeoJsonMember8 getMetersGetResponseItemsTerrainGeoJsonMember8() {
            return this.metersGetResponseItemsTerrainGeoJsonMember8;
        }
        /**
         * Gets the metersGetResponse_items_terrain_geoJsonMember9 property value. Composed type representation for type {@link MetersGetResponseItemsTerrainGeoJsonMember9}
         * @return a {@link MetersGetResponseItemsTerrainGeoJsonMember9}
         */
        @jakarta.annotation.Nullable
        public MetersGetResponseItemsTerrainGeoJsonMember9 getMetersGetResponseItemsTerrainGeoJsonMember9() {
            return this.metersGetResponseItemsTerrainGeoJsonMember9;
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getMetersGetResponseItemsTerrainGeoJsonMember1(), this.getMetersGetResponseItemsTerrainGeoJsonMember2(), this.getMetersGetResponseItemsTerrainGeoJsonMember3(), this.getMetersGetResponseItemsTerrainGeoJsonMember4(), this.getMetersGetResponseItemsTerrainGeoJsonMember5(), this.getMetersGetResponseItemsTerrainGeoJsonMember6(), this.getMetersGetResponseItemsTerrainGeoJsonMember7(), this.getMetersGetResponseItemsTerrainGeoJsonMember8(), this.getMetersGetResponseItemsTerrainGeoJsonMember9());
        }
        /**
         * Sets the metersGetResponse_items_terrain_geoJsonMember1 property value. Composed type representation for type {@link MetersGetResponseItemsTerrainGeoJsonMember1}
         * @param value Value to set for the metersGetResponse_items_terrain_geoJsonMember1 property.
         */
        public void setMetersGetResponseItemsTerrainGeoJsonMember1(@jakarta.annotation.Nullable final MetersGetResponseItemsTerrainGeoJsonMember1 value) {
            this.metersGetResponseItemsTerrainGeoJsonMember1 = value;
        }
        /**
         * Sets the metersGetResponse_items_terrain_geoJsonMember2 property value. Composed type representation for type {@link MetersGetResponseItemsTerrainGeoJsonMember2}
         * @param value Value to set for the metersGetResponse_items_terrain_geoJsonMember2 property.
         */
        public void setMetersGetResponseItemsTerrainGeoJsonMember2(@jakarta.annotation.Nullable final MetersGetResponseItemsTerrainGeoJsonMember2 value) {
            this.metersGetResponseItemsTerrainGeoJsonMember2 = value;
        }
        /**
         * Sets the metersGetResponse_items_terrain_geoJsonMember3 property value. Composed type representation for type {@link MetersGetResponseItemsTerrainGeoJsonMember3}
         * @param value Value to set for the metersGetResponse_items_terrain_geoJsonMember3 property.
         */
        public void setMetersGetResponseItemsTerrainGeoJsonMember3(@jakarta.annotation.Nullable final MetersGetResponseItemsTerrainGeoJsonMember3 value) {
            this.metersGetResponseItemsTerrainGeoJsonMember3 = value;
        }
        /**
         * Sets the metersGetResponse_items_terrain_geoJsonMember4 property value. Composed type representation for type {@link MetersGetResponseItemsTerrainGeoJsonMember4}
         * @param value Value to set for the metersGetResponse_items_terrain_geoJsonMember4 property.
         */
        public void setMetersGetResponseItemsTerrainGeoJsonMember4(@jakarta.annotation.Nullable final MetersGetResponseItemsTerrainGeoJsonMember4 value) {
            this.metersGetResponseItemsTerrainGeoJsonMember4 = value;
        }
        /**
         * Sets the metersGetResponse_items_terrain_geoJsonMember5 property value. Composed type representation for type {@link MetersGetResponseItemsTerrainGeoJsonMember5}
         * @param value Value to set for the metersGetResponse_items_terrain_geoJsonMember5 property.
         */
        public void setMetersGetResponseItemsTerrainGeoJsonMember5(@jakarta.annotation.Nullable final MetersGetResponseItemsTerrainGeoJsonMember5 value) {
            this.metersGetResponseItemsTerrainGeoJsonMember5 = value;
        }
        /**
         * Sets the metersGetResponse_items_terrain_geoJsonMember6 property value. Composed type representation for type {@link MetersGetResponseItemsTerrainGeoJsonMember6}
         * @param value Value to set for the metersGetResponse_items_terrain_geoJsonMember6 property.
         */
        public void setMetersGetResponseItemsTerrainGeoJsonMember6(@jakarta.annotation.Nullable final MetersGetResponseItemsTerrainGeoJsonMember6 value) {
            this.metersGetResponseItemsTerrainGeoJsonMember6 = value;
        }
        /**
         * Sets the metersGetResponse_items_terrain_geoJsonMember7 property value. Composed type representation for type {@link MetersGetResponseItemsTerrainGeoJsonMember7}
         * @param value Value to set for the metersGetResponse_items_terrain_geoJsonMember7 property.
         */
        public void setMetersGetResponseItemsTerrainGeoJsonMember7(@jakarta.annotation.Nullable final MetersGetResponseItemsTerrainGeoJsonMember7 value) {
            this.metersGetResponseItemsTerrainGeoJsonMember7 = value;
        }
        /**
         * Sets the metersGetResponse_items_terrain_geoJsonMember8 property value. Composed type representation for type {@link MetersGetResponseItemsTerrainGeoJsonMember8}
         * @param value Value to set for the metersGetResponse_items_terrain_geoJsonMember8 property.
         */
        public void setMetersGetResponseItemsTerrainGeoJsonMember8(@jakarta.annotation.Nullable final MetersGetResponseItemsTerrainGeoJsonMember8 value) {
            this.metersGetResponseItemsTerrainGeoJsonMember8 = value;
        }
        /**
         * Sets the metersGetResponse_items_terrain_geoJsonMember9 property value. Composed type representation for type {@link MetersGetResponseItemsTerrainGeoJsonMember9}
         * @param value Value to set for the metersGetResponse_items_terrain_geoJsonMember9 property.
         */
        public void setMetersGetResponseItemsTerrainGeoJsonMember9(@jakarta.annotation.Nullable final MetersGetResponseItemsTerrainGeoJsonMember9 value) {
            this.metersGetResponseItemsTerrainGeoJsonMember9 = value;
        }
    }
}
