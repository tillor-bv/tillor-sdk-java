package eu.tillor.sdk.generated.models;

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
public class EventLogWithRelationsTerrain implements AdditionalDataHolder, Parsable {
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
    private EventLogWithRelationsTerrainGeoJson geoJson;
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
     * Instantiates a new {@link EventLogWithRelationsTerrain} and sets the default values.
     */
    public EventLogWithRelationsTerrain() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link EventLogWithRelationsTerrain}
     */
    @jakarta.annotation.Nonnull
    public static EventLogWithRelationsTerrain createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new EventLogWithRelationsTerrain();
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
        deserializerMap.put("geoJson", (n) -> { this.setGeoJson(n.getObjectValue(EventLogWithRelationsTerrainGeoJson::createFromDiscriminatorValue)); });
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
     * @return a {@link EventLogWithRelationsTerrainGeoJson}
     */
    @jakarta.annotation.Nullable
    public EventLogWithRelationsTerrainGeoJson getGeoJson() {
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
    public void setGeoJson(@jakarta.annotation.Nullable final EventLogWithRelationsTerrainGeoJson value) {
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
     * Composed type wrapper for classes {@link EventLogWithRelationsTerrainGeoJsonMember1}, {@link EventLogWithRelationsTerrainGeoJsonMember2}, {@link EventLogWithRelationsTerrainGeoJsonMember3}, {@link EventLogWithRelationsTerrainGeoJsonMember4}, {@link EventLogWithRelationsTerrainGeoJsonMember5}, {@link EventLogWithRelationsTerrainGeoJsonMember6}, {@link EventLogWithRelationsTerrainGeoJsonMember7}, {@link EventLogWithRelationsTerrainGeoJsonMember8}, {@link EventLogWithRelationsTerrainGeoJsonMember9}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class EventLogWithRelationsTerrainGeoJson implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link EventLogWithRelationsTerrainGeoJsonMember1}
         */
        private EventLogWithRelationsTerrainGeoJsonMember1 eventLogWithRelationsTerrainGeoJsonMember1;
        /**
         * Composed type representation for type {@link EventLogWithRelationsTerrainGeoJsonMember2}
         */
        private EventLogWithRelationsTerrainGeoJsonMember2 eventLogWithRelationsTerrainGeoJsonMember2;
        /**
         * Composed type representation for type {@link EventLogWithRelationsTerrainGeoJsonMember3}
         */
        private EventLogWithRelationsTerrainGeoJsonMember3 eventLogWithRelationsTerrainGeoJsonMember3;
        /**
         * Composed type representation for type {@link EventLogWithRelationsTerrainGeoJsonMember4}
         */
        private EventLogWithRelationsTerrainGeoJsonMember4 eventLogWithRelationsTerrainGeoJsonMember4;
        /**
         * Composed type representation for type {@link EventLogWithRelationsTerrainGeoJsonMember5}
         */
        private EventLogWithRelationsTerrainGeoJsonMember5 eventLogWithRelationsTerrainGeoJsonMember5;
        /**
         * Composed type representation for type {@link EventLogWithRelationsTerrainGeoJsonMember6}
         */
        private EventLogWithRelationsTerrainGeoJsonMember6 eventLogWithRelationsTerrainGeoJsonMember6;
        /**
         * Composed type representation for type {@link EventLogWithRelationsTerrainGeoJsonMember7}
         */
        private EventLogWithRelationsTerrainGeoJsonMember7 eventLogWithRelationsTerrainGeoJsonMember7;
        /**
         * Composed type representation for type {@link EventLogWithRelationsTerrainGeoJsonMember8}
         */
        private EventLogWithRelationsTerrainGeoJsonMember8 eventLogWithRelationsTerrainGeoJsonMember8;
        /**
         * Composed type representation for type {@link EventLogWithRelationsTerrainGeoJsonMember9}
         */
        private EventLogWithRelationsTerrainGeoJsonMember9 eventLogWithRelationsTerrainGeoJsonMember9;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link EventLogWithRelationsTerrainGeoJson}
         */
        @jakarta.annotation.Nonnull
        public static EventLogWithRelationsTerrainGeoJson createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final EventLogWithRelationsTerrainGeoJson result = new EventLogWithRelationsTerrainGeoJson();
            result.setEventLogWithRelationsTerrainGeoJsonMember1(new EventLogWithRelationsTerrainGeoJsonMember1());
            result.setEventLogWithRelationsTerrainGeoJsonMember2(new EventLogWithRelationsTerrainGeoJsonMember2());
            result.setEventLogWithRelationsTerrainGeoJsonMember3(new EventLogWithRelationsTerrainGeoJsonMember3());
            result.setEventLogWithRelationsTerrainGeoJsonMember4(new EventLogWithRelationsTerrainGeoJsonMember4());
            result.setEventLogWithRelationsTerrainGeoJsonMember5(new EventLogWithRelationsTerrainGeoJsonMember5());
            result.setEventLogWithRelationsTerrainGeoJsonMember6(new EventLogWithRelationsTerrainGeoJsonMember6());
            result.setEventLogWithRelationsTerrainGeoJsonMember7(new EventLogWithRelationsTerrainGeoJsonMember7());
            result.setEventLogWithRelationsTerrainGeoJsonMember8(new EventLogWithRelationsTerrainGeoJsonMember8());
            result.setEventLogWithRelationsTerrainGeoJsonMember9(new EventLogWithRelationsTerrainGeoJsonMember9());
            return result;
        }
        /**
         * Gets the EventLogWithRelations_terrain_geoJsonMember1 property value. Composed type representation for type {@link EventLogWithRelationsTerrainGeoJsonMember1}
         * @return a {@link EventLogWithRelationsTerrainGeoJsonMember1}
         */
        @jakarta.annotation.Nullable
        public EventLogWithRelationsTerrainGeoJsonMember1 getEventLogWithRelationsTerrainGeoJsonMember1() {
            return this.eventLogWithRelationsTerrainGeoJsonMember1;
        }
        /**
         * Gets the EventLogWithRelations_terrain_geoJsonMember2 property value. Composed type representation for type {@link EventLogWithRelationsTerrainGeoJsonMember2}
         * @return a {@link EventLogWithRelationsTerrainGeoJsonMember2}
         */
        @jakarta.annotation.Nullable
        public EventLogWithRelationsTerrainGeoJsonMember2 getEventLogWithRelationsTerrainGeoJsonMember2() {
            return this.eventLogWithRelationsTerrainGeoJsonMember2;
        }
        /**
         * Gets the EventLogWithRelations_terrain_geoJsonMember3 property value. Composed type representation for type {@link EventLogWithRelationsTerrainGeoJsonMember3}
         * @return a {@link EventLogWithRelationsTerrainGeoJsonMember3}
         */
        @jakarta.annotation.Nullable
        public EventLogWithRelationsTerrainGeoJsonMember3 getEventLogWithRelationsTerrainGeoJsonMember3() {
            return this.eventLogWithRelationsTerrainGeoJsonMember3;
        }
        /**
         * Gets the EventLogWithRelations_terrain_geoJsonMember4 property value. Composed type representation for type {@link EventLogWithRelationsTerrainGeoJsonMember4}
         * @return a {@link EventLogWithRelationsTerrainGeoJsonMember4}
         */
        @jakarta.annotation.Nullable
        public EventLogWithRelationsTerrainGeoJsonMember4 getEventLogWithRelationsTerrainGeoJsonMember4() {
            return this.eventLogWithRelationsTerrainGeoJsonMember4;
        }
        /**
         * Gets the EventLogWithRelations_terrain_geoJsonMember5 property value. Composed type representation for type {@link EventLogWithRelationsTerrainGeoJsonMember5}
         * @return a {@link EventLogWithRelationsTerrainGeoJsonMember5}
         */
        @jakarta.annotation.Nullable
        public EventLogWithRelationsTerrainGeoJsonMember5 getEventLogWithRelationsTerrainGeoJsonMember5() {
            return this.eventLogWithRelationsTerrainGeoJsonMember5;
        }
        /**
         * Gets the EventLogWithRelations_terrain_geoJsonMember6 property value. Composed type representation for type {@link EventLogWithRelationsTerrainGeoJsonMember6}
         * @return a {@link EventLogWithRelationsTerrainGeoJsonMember6}
         */
        @jakarta.annotation.Nullable
        public EventLogWithRelationsTerrainGeoJsonMember6 getEventLogWithRelationsTerrainGeoJsonMember6() {
            return this.eventLogWithRelationsTerrainGeoJsonMember6;
        }
        /**
         * Gets the EventLogWithRelations_terrain_geoJsonMember7 property value. Composed type representation for type {@link EventLogWithRelationsTerrainGeoJsonMember7}
         * @return a {@link EventLogWithRelationsTerrainGeoJsonMember7}
         */
        @jakarta.annotation.Nullable
        public EventLogWithRelationsTerrainGeoJsonMember7 getEventLogWithRelationsTerrainGeoJsonMember7() {
            return this.eventLogWithRelationsTerrainGeoJsonMember7;
        }
        /**
         * Gets the EventLogWithRelations_terrain_geoJsonMember8 property value. Composed type representation for type {@link EventLogWithRelationsTerrainGeoJsonMember8}
         * @return a {@link EventLogWithRelationsTerrainGeoJsonMember8}
         */
        @jakarta.annotation.Nullable
        public EventLogWithRelationsTerrainGeoJsonMember8 getEventLogWithRelationsTerrainGeoJsonMember8() {
            return this.eventLogWithRelationsTerrainGeoJsonMember8;
        }
        /**
         * Gets the EventLogWithRelations_terrain_geoJsonMember9 property value. Composed type representation for type {@link EventLogWithRelationsTerrainGeoJsonMember9}
         * @return a {@link EventLogWithRelationsTerrainGeoJsonMember9}
         */
        @jakarta.annotation.Nullable
        public EventLogWithRelationsTerrainGeoJsonMember9 getEventLogWithRelationsTerrainGeoJsonMember9() {
            return this.eventLogWithRelationsTerrainGeoJsonMember9;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getEventLogWithRelationsTerrainGeoJsonMember1() != null || this.getEventLogWithRelationsTerrainGeoJsonMember2() != null || this.getEventLogWithRelationsTerrainGeoJsonMember3() != null || this.getEventLogWithRelationsTerrainGeoJsonMember4() != null || this.getEventLogWithRelationsTerrainGeoJsonMember5() != null || this.getEventLogWithRelationsTerrainGeoJsonMember6() != null || this.getEventLogWithRelationsTerrainGeoJsonMember7() != null || this.getEventLogWithRelationsTerrainGeoJsonMember8() != null || this.getEventLogWithRelationsTerrainGeoJsonMember9() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getEventLogWithRelationsTerrainGeoJsonMember1(), this.getEventLogWithRelationsTerrainGeoJsonMember2(), this.getEventLogWithRelationsTerrainGeoJsonMember3(), this.getEventLogWithRelationsTerrainGeoJsonMember4(), this.getEventLogWithRelationsTerrainGeoJsonMember5(), this.getEventLogWithRelationsTerrainGeoJsonMember6(), this.getEventLogWithRelationsTerrainGeoJsonMember7(), this.getEventLogWithRelationsTerrainGeoJsonMember8(), this.getEventLogWithRelationsTerrainGeoJsonMember9());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getEventLogWithRelationsTerrainGeoJsonMember1(), this.getEventLogWithRelationsTerrainGeoJsonMember2(), this.getEventLogWithRelationsTerrainGeoJsonMember3(), this.getEventLogWithRelationsTerrainGeoJsonMember4(), this.getEventLogWithRelationsTerrainGeoJsonMember5(), this.getEventLogWithRelationsTerrainGeoJsonMember6(), this.getEventLogWithRelationsTerrainGeoJsonMember7(), this.getEventLogWithRelationsTerrainGeoJsonMember8(), this.getEventLogWithRelationsTerrainGeoJsonMember9());
        }
        /**
         * Sets the EventLogWithRelations_terrain_geoJsonMember1 property value. Composed type representation for type {@link EventLogWithRelationsTerrainGeoJsonMember1}
         * @param value Value to set for the EventLogWithRelations_terrain_geoJsonMember1 property.
         */
        public void setEventLogWithRelationsTerrainGeoJsonMember1(@jakarta.annotation.Nullable final EventLogWithRelationsTerrainGeoJsonMember1 value) {
            this.eventLogWithRelationsTerrainGeoJsonMember1 = value;
        }
        /**
         * Sets the EventLogWithRelations_terrain_geoJsonMember2 property value. Composed type representation for type {@link EventLogWithRelationsTerrainGeoJsonMember2}
         * @param value Value to set for the EventLogWithRelations_terrain_geoJsonMember2 property.
         */
        public void setEventLogWithRelationsTerrainGeoJsonMember2(@jakarta.annotation.Nullable final EventLogWithRelationsTerrainGeoJsonMember2 value) {
            this.eventLogWithRelationsTerrainGeoJsonMember2 = value;
        }
        /**
         * Sets the EventLogWithRelations_terrain_geoJsonMember3 property value. Composed type representation for type {@link EventLogWithRelationsTerrainGeoJsonMember3}
         * @param value Value to set for the EventLogWithRelations_terrain_geoJsonMember3 property.
         */
        public void setEventLogWithRelationsTerrainGeoJsonMember3(@jakarta.annotation.Nullable final EventLogWithRelationsTerrainGeoJsonMember3 value) {
            this.eventLogWithRelationsTerrainGeoJsonMember3 = value;
        }
        /**
         * Sets the EventLogWithRelations_terrain_geoJsonMember4 property value. Composed type representation for type {@link EventLogWithRelationsTerrainGeoJsonMember4}
         * @param value Value to set for the EventLogWithRelations_terrain_geoJsonMember4 property.
         */
        public void setEventLogWithRelationsTerrainGeoJsonMember4(@jakarta.annotation.Nullable final EventLogWithRelationsTerrainGeoJsonMember4 value) {
            this.eventLogWithRelationsTerrainGeoJsonMember4 = value;
        }
        /**
         * Sets the EventLogWithRelations_terrain_geoJsonMember5 property value. Composed type representation for type {@link EventLogWithRelationsTerrainGeoJsonMember5}
         * @param value Value to set for the EventLogWithRelations_terrain_geoJsonMember5 property.
         */
        public void setEventLogWithRelationsTerrainGeoJsonMember5(@jakarta.annotation.Nullable final EventLogWithRelationsTerrainGeoJsonMember5 value) {
            this.eventLogWithRelationsTerrainGeoJsonMember5 = value;
        }
        /**
         * Sets the EventLogWithRelations_terrain_geoJsonMember6 property value. Composed type representation for type {@link EventLogWithRelationsTerrainGeoJsonMember6}
         * @param value Value to set for the EventLogWithRelations_terrain_geoJsonMember6 property.
         */
        public void setEventLogWithRelationsTerrainGeoJsonMember6(@jakarta.annotation.Nullable final EventLogWithRelationsTerrainGeoJsonMember6 value) {
            this.eventLogWithRelationsTerrainGeoJsonMember6 = value;
        }
        /**
         * Sets the EventLogWithRelations_terrain_geoJsonMember7 property value. Composed type representation for type {@link EventLogWithRelationsTerrainGeoJsonMember7}
         * @param value Value to set for the EventLogWithRelations_terrain_geoJsonMember7 property.
         */
        public void setEventLogWithRelationsTerrainGeoJsonMember7(@jakarta.annotation.Nullable final EventLogWithRelationsTerrainGeoJsonMember7 value) {
            this.eventLogWithRelationsTerrainGeoJsonMember7 = value;
        }
        /**
         * Sets the EventLogWithRelations_terrain_geoJsonMember8 property value. Composed type representation for type {@link EventLogWithRelationsTerrainGeoJsonMember8}
         * @param value Value to set for the EventLogWithRelations_terrain_geoJsonMember8 property.
         */
        public void setEventLogWithRelationsTerrainGeoJsonMember8(@jakarta.annotation.Nullable final EventLogWithRelationsTerrainGeoJsonMember8 value) {
            this.eventLogWithRelationsTerrainGeoJsonMember8 = value;
        }
        /**
         * Sets the EventLogWithRelations_terrain_geoJsonMember9 property value. Composed type representation for type {@link EventLogWithRelationsTerrainGeoJsonMember9}
         * @param value Value to set for the EventLogWithRelations_terrain_geoJsonMember9 property.
         */
        public void setEventLogWithRelationsTerrainGeoJsonMember9(@jakarta.annotation.Nullable final EventLogWithRelationsTerrainGeoJsonMember9 value) {
            this.eventLogWithRelationsTerrainGeoJsonMember9 = value;
        }
    }
}
