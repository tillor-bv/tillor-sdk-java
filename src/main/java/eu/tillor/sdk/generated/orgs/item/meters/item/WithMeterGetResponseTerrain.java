package eu.tillor.sdk.generated.orgs.item.meters.item;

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
public class WithMeterGetResponseTerrain implements AdditionalDataHolder, Parsable {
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
    private WithMeterGetResponseTerrainGeoJson geoJson;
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
     * Instantiates a new {@link WithMeterGetResponseTerrain} and sets the default values.
     */
    public WithMeterGetResponseTerrain() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link WithMeterGetResponseTerrain}
     */
    @jakarta.annotation.Nonnull
    public static WithMeterGetResponseTerrain createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new WithMeterGetResponseTerrain();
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
        deserializerMap.put("geoJson", (n) -> { this.setGeoJson(n.getObjectValue(WithMeterGetResponseTerrainGeoJson::createFromDiscriminatorValue)); });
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
     * @return a {@link WithMeterGetResponseTerrainGeoJson}
     */
    @jakarta.annotation.Nullable
    public WithMeterGetResponseTerrainGeoJson getGeoJson() {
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
    public void setGeoJson(@jakarta.annotation.Nullable final WithMeterGetResponseTerrainGeoJson value) {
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
     * Composed type wrapper for classes {@link WithMeterGetResponseTerrainGeoJsonMember1}, {@link WithMeterGetResponseTerrainGeoJsonMember2}, {@link WithMeterGetResponseTerrainGeoJsonMember3}, {@link WithMeterGetResponseTerrainGeoJsonMember4}, {@link WithMeterGetResponseTerrainGeoJsonMember5}, {@link WithMeterGetResponseTerrainGeoJsonMember6}, {@link WithMeterGetResponseTerrainGeoJsonMember7}, {@link WithMeterGetResponseTerrainGeoJsonMember8}, {@link WithMeterGetResponseTerrainGeoJsonMember9}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class WithMeterGetResponseTerrainGeoJson implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link WithMeterGetResponseTerrainGeoJsonMember1}
         */
        private WithMeterGetResponseTerrainGeoJsonMember1 withMeterGetResponseTerrainGeoJsonMember1;
        /**
         * Composed type representation for type {@link WithMeterGetResponseTerrainGeoJsonMember2}
         */
        private WithMeterGetResponseTerrainGeoJsonMember2 withMeterGetResponseTerrainGeoJsonMember2;
        /**
         * Composed type representation for type {@link WithMeterGetResponseTerrainGeoJsonMember3}
         */
        private WithMeterGetResponseTerrainGeoJsonMember3 withMeterGetResponseTerrainGeoJsonMember3;
        /**
         * Composed type representation for type {@link WithMeterGetResponseTerrainGeoJsonMember4}
         */
        private WithMeterGetResponseTerrainGeoJsonMember4 withMeterGetResponseTerrainGeoJsonMember4;
        /**
         * Composed type representation for type {@link WithMeterGetResponseTerrainGeoJsonMember5}
         */
        private WithMeterGetResponseTerrainGeoJsonMember5 withMeterGetResponseTerrainGeoJsonMember5;
        /**
         * Composed type representation for type {@link WithMeterGetResponseTerrainGeoJsonMember6}
         */
        private WithMeterGetResponseTerrainGeoJsonMember6 withMeterGetResponseTerrainGeoJsonMember6;
        /**
         * Composed type representation for type {@link WithMeterGetResponseTerrainGeoJsonMember7}
         */
        private WithMeterGetResponseTerrainGeoJsonMember7 withMeterGetResponseTerrainGeoJsonMember7;
        /**
         * Composed type representation for type {@link WithMeterGetResponseTerrainGeoJsonMember8}
         */
        private WithMeterGetResponseTerrainGeoJsonMember8 withMeterGetResponseTerrainGeoJsonMember8;
        /**
         * Composed type representation for type {@link WithMeterGetResponseTerrainGeoJsonMember9}
         */
        private WithMeterGetResponseTerrainGeoJsonMember9 withMeterGetResponseTerrainGeoJsonMember9;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link WithMeterGetResponseTerrainGeoJson}
         */
        @jakarta.annotation.Nonnull
        public static WithMeterGetResponseTerrainGeoJson createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final WithMeterGetResponseTerrainGeoJson result = new WithMeterGetResponseTerrainGeoJson();
            result.setWithMeterGetResponseTerrainGeoJsonMember1(new WithMeterGetResponseTerrainGeoJsonMember1());
            result.setWithMeterGetResponseTerrainGeoJsonMember2(new WithMeterGetResponseTerrainGeoJsonMember2());
            result.setWithMeterGetResponseTerrainGeoJsonMember3(new WithMeterGetResponseTerrainGeoJsonMember3());
            result.setWithMeterGetResponseTerrainGeoJsonMember4(new WithMeterGetResponseTerrainGeoJsonMember4());
            result.setWithMeterGetResponseTerrainGeoJsonMember5(new WithMeterGetResponseTerrainGeoJsonMember5());
            result.setWithMeterGetResponseTerrainGeoJsonMember6(new WithMeterGetResponseTerrainGeoJsonMember6());
            result.setWithMeterGetResponseTerrainGeoJsonMember7(new WithMeterGetResponseTerrainGeoJsonMember7());
            result.setWithMeterGetResponseTerrainGeoJsonMember8(new WithMeterGetResponseTerrainGeoJsonMember8());
            result.setWithMeterGetResponseTerrainGeoJsonMember9(new WithMeterGetResponseTerrainGeoJsonMember9());
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getWithMeterGetResponseTerrainGeoJsonMember1() != null || this.getWithMeterGetResponseTerrainGeoJsonMember2() != null || this.getWithMeterGetResponseTerrainGeoJsonMember3() != null || this.getWithMeterGetResponseTerrainGeoJsonMember4() != null || this.getWithMeterGetResponseTerrainGeoJsonMember5() != null || this.getWithMeterGetResponseTerrainGeoJsonMember6() != null || this.getWithMeterGetResponseTerrainGeoJsonMember7() != null || this.getWithMeterGetResponseTerrainGeoJsonMember8() != null || this.getWithMeterGetResponseTerrainGeoJsonMember9() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getWithMeterGetResponseTerrainGeoJsonMember1(), this.getWithMeterGetResponseTerrainGeoJsonMember2(), this.getWithMeterGetResponseTerrainGeoJsonMember3(), this.getWithMeterGetResponseTerrainGeoJsonMember4(), this.getWithMeterGetResponseTerrainGeoJsonMember5(), this.getWithMeterGetResponseTerrainGeoJsonMember6(), this.getWithMeterGetResponseTerrainGeoJsonMember7(), this.getWithMeterGetResponseTerrainGeoJsonMember8(), this.getWithMeterGetResponseTerrainGeoJsonMember9());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the WithMeterGetResponse_terrain_geoJsonMember1 property value. Composed type representation for type {@link WithMeterGetResponseTerrainGeoJsonMember1}
         * @return a {@link WithMeterGetResponseTerrainGeoJsonMember1}
         */
        @jakarta.annotation.Nullable
        public WithMeterGetResponseTerrainGeoJsonMember1 getWithMeterGetResponseTerrainGeoJsonMember1() {
            return this.withMeterGetResponseTerrainGeoJsonMember1;
        }
        /**
         * Gets the WithMeterGetResponse_terrain_geoJsonMember2 property value. Composed type representation for type {@link WithMeterGetResponseTerrainGeoJsonMember2}
         * @return a {@link WithMeterGetResponseTerrainGeoJsonMember2}
         */
        @jakarta.annotation.Nullable
        public WithMeterGetResponseTerrainGeoJsonMember2 getWithMeterGetResponseTerrainGeoJsonMember2() {
            return this.withMeterGetResponseTerrainGeoJsonMember2;
        }
        /**
         * Gets the WithMeterGetResponse_terrain_geoJsonMember3 property value. Composed type representation for type {@link WithMeterGetResponseTerrainGeoJsonMember3}
         * @return a {@link WithMeterGetResponseTerrainGeoJsonMember3}
         */
        @jakarta.annotation.Nullable
        public WithMeterGetResponseTerrainGeoJsonMember3 getWithMeterGetResponseTerrainGeoJsonMember3() {
            return this.withMeterGetResponseTerrainGeoJsonMember3;
        }
        /**
         * Gets the WithMeterGetResponse_terrain_geoJsonMember4 property value. Composed type representation for type {@link WithMeterGetResponseTerrainGeoJsonMember4}
         * @return a {@link WithMeterGetResponseTerrainGeoJsonMember4}
         */
        @jakarta.annotation.Nullable
        public WithMeterGetResponseTerrainGeoJsonMember4 getWithMeterGetResponseTerrainGeoJsonMember4() {
            return this.withMeterGetResponseTerrainGeoJsonMember4;
        }
        /**
         * Gets the WithMeterGetResponse_terrain_geoJsonMember5 property value. Composed type representation for type {@link WithMeterGetResponseTerrainGeoJsonMember5}
         * @return a {@link WithMeterGetResponseTerrainGeoJsonMember5}
         */
        @jakarta.annotation.Nullable
        public WithMeterGetResponseTerrainGeoJsonMember5 getWithMeterGetResponseTerrainGeoJsonMember5() {
            return this.withMeterGetResponseTerrainGeoJsonMember5;
        }
        /**
         * Gets the WithMeterGetResponse_terrain_geoJsonMember6 property value. Composed type representation for type {@link WithMeterGetResponseTerrainGeoJsonMember6}
         * @return a {@link WithMeterGetResponseTerrainGeoJsonMember6}
         */
        @jakarta.annotation.Nullable
        public WithMeterGetResponseTerrainGeoJsonMember6 getWithMeterGetResponseTerrainGeoJsonMember6() {
            return this.withMeterGetResponseTerrainGeoJsonMember6;
        }
        /**
         * Gets the WithMeterGetResponse_terrain_geoJsonMember7 property value. Composed type representation for type {@link WithMeterGetResponseTerrainGeoJsonMember7}
         * @return a {@link WithMeterGetResponseTerrainGeoJsonMember7}
         */
        @jakarta.annotation.Nullable
        public WithMeterGetResponseTerrainGeoJsonMember7 getWithMeterGetResponseTerrainGeoJsonMember7() {
            return this.withMeterGetResponseTerrainGeoJsonMember7;
        }
        /**
         * Gets the WithMeterGetResponse_terrain_geoJsonMember8 property value. Composed type representation for type {@link WithMeterGetResponseTerrainGeoJsonMember8}
         * @return a {@link WithMeterGetResponseTerrainGeoJsonMember8}
         */
        @jakarta.annotation.Nullable
        public WithMeterGetResponseTerrainGeoJsonMember8 getWithMeterGetResponseTerrainGeoJsonMember8() {
            return this.withMeterGetResponseTerrainGeoJsonMember8;
        }
        /**
         * Gets the WithMeterGetResponse_terrain_geoJsonMember9 property value. Composed type representation for type {@link WithMeterGetResponseTerrainGeoJsonMember9}
         * @return a {@link WithMeterGetResponseTerrainGeoJsonMember9}
         */
        @jakarta.annotation.Nullable
        public WithMeterGetResponseTerrainGeoJsonMember9 getWithMeterGetResponseTerrainGeoJsonMember9() {
            return this.withMeterGetResponseTerrainGeoJsonMember9;
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getWithMeterGetResponseTerrainGeoJsonMember1(), this.getWithMeterGetResponseTerrainGeoJsonMember2(), this.getWithMeterGetResponseTerrainGeoJsonMember3(), this.getWithMeterGetResponseTerrainGeoJsonMember4(), this.getWithMeterGetResponseTerrainGeoJsonMember5(), this.getWithMeterGetResponseTerrainGeoJsonMember6(), this.getWithMeterGetResponseTerrainGeoJsonMember7(), this.getWithMeterGetResponseTerrainGeoJsonMember8(), this.getWithMeterGetResponseTerrainGeoJsonMember9());
        }
        /**
         * Sets the WithMeterGetResponse_terrain_geoJsonMember1 property value. Composed type representation for type {@link WithMeterGetResponseTerrainGeoJsonMember1}
         * @param value Value to set for the WithMeterGetResponse_terrain_geoJsonMember1 property.
         */
        public void setWithMeterGetResponseTerrainGeoJsonMember1(@jakarta.annotation.Nullable final WithMeterGetResponseTerrainGeoJsonMember1 value) {
            this.withMeterGetResponseTerrainGeoJsonMember1 = value;
        }
        /**
         * Sets the WithMeterGetResponse_terrain_geoJsonMember2 property value. Composed type representation for type {@link WithMeterGetResponseTerrainGeoJsonMember2}
         * @param value Value to set for the WithMeterGetResponse_terrain_geoJsonMember2 property.
         */
        public void setWithMeterGetResponseTerrainGeoJsonMember2(@jakarta.annotation.Nullable final WithMeterGetResponseTerrainGeoJsonMember2 value) {
            this.withMeterGetResponseTerrainGeoJsonMember2 = value;
        }
        /**
         * Sets the WithMeterGetResponse_terrain_geoJsonMember3 property value. Composed type representation for type {@link WithMeterGetResponseTerrainGeoJsonMember3}
         * @param value Value to set for the WithMeterGetResponse_terrain_geoJsonMember3 property.
         */
        public void setWithMeterGetResponseTerrainGeoJsonMember3(@jakarta.annotation.Nullable final WithMeterGetResponseTerrainGeoJsonMember3 value) {
            this.withMeterGetResponseTerrainGeoJsonMember3 = value;
        }
        /**
         * Sets the WithMeterGetResponse_terrain_geoJsonMember4 property value. Composed type representation for type {@link WithMeterGetResponseTerrainGeoJsonMember4}
         * @param value Value to set for the WithMeterGetResponse_terrain_geoJsonMember4 property.
         */
        public void setWithMeterGetResponseTerrainGeoJsonMember4(@jakarta.annotation.Nullable final WithMeterGetResponseTerrainGeoJsonMember4 value) {
            this.withMeterGetResponseTerrainGeoJsonMember4 = value;
        }
        /**
         * Sets the WithMeterGetResponse_terrain_geoJsonMember5 property value. Composed type representation for type {@link WithMeterGetResponseTerrainGeoJsonMember5}
         * @param value Value to set for the WithMeterGetResponse_terrain_geoJsonMember5 property.
         */
        public void setWithMeterGetResponseTerrainGeoJsonMember5(@jakarta.annotation.Nullable final WithMeterGetResponseTerrainGeoJsonMember5 value) {
            this.withMeterGetResponseTerrainGeoJsonMember5 = value;
        }
        /**
         * Sets the WithMeterGetResponse_terrain_geoJsonMember6 property value. Composed type representation for type {@link WithMeterGetResponseTerrainGeoJsonMember6}
         * @param value Value to set for the WithMeterGetResponse_terrain_geoJsonMember6 property.
         */
        public void setWithMeterGetResponseTerrainGeoJsonMember6(@jakarta.annotation.Nullable final WithMeterGetResponseTerrainGeoJsonMember6 value) {
            this.withMeterGetResponseTerrainGeoJsonMember6 = value;
        }
        /**
         * Sets the WithMeterGetResponse_terrain_geoJsonMember7 property value. Composed type representation for type {@link WithMeterGetResponseTerrainGeoJsonMember7}
         * @param value Value to set for the WithMeterGetResponse_terrain_geoJsonMember7 property.
         */
        public void setWithMeterGetResponseTerrainGeoJsonMember7(@jakarta.annotation.Nullable final WithMeterGetResponseTerrainGeoJsonMember7 value) {
            this.withMeterGetResponseTerrainGeoJsonMember7 = value;
        }
        /**
         * Sets the WithMeterGetResponse_terrain_geoJsonMember8 property value. Composed type representation for type {@link WithMeterGetResponseTerrainGeoJsonMember8}
         * @param value Value to set for the WithMeterGetResponse_terrain_geoJsonMember8 property.
         */
        public void setWithMeterGetResponseTerrainGeoJsonMember8(@jakarta.annotation.Nullable final WithMeterGetResponseTerrainGeoJsonMember8 value) {
            this.withMeterGetResponseTerrainGeoJsonMember8 = value;
        }
        /**
         * Sets the WithMeterGetResponse_terrain_geoJsonMember9 property value. Composed type representation for type {@link WithMeterGetResponseTerrainGeoJsonMember9}
         * @param value Value to set for the WithMeterGetResponse_terrain_geoJsonMember9 property.
         */
        public void setWithMeterGetResponseTerrainGeoJsonMember9(@jakarta.annotation.Nullable final WithMeterGetResponseTerrainGeoJsonMember9 value) {
            this.withMeterGetResponseTerrainGeoJsonMember9 = value;
        }
    }
}
