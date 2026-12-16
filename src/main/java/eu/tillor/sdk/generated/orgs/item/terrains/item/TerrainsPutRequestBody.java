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
public class TerrainsPutRequestBody implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The bookable property
     */
    private Boolean bookable;
    /**
     * The customFields property
     */
    private TerrainsPutRequestBodyCustomFields customFields;
    /**
     * The description property
     */
    private String description;
    /**
     * The geoJson property
     */
    private TerrainsPutRequestBodyGeoJson geoJson;
    /**
     * The name property
     */
    private String name;
    /**
     * The terrainTypeId property
     */
    private TerrainsPutRequestBodyTerrainTypeId terrainTypeId;
    /**
     * Instantiates a new {@link TerrainsPutRequestBody} and sets the default values.
     */
    public TerrainsPutRequestBody() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link TerrainsPutRequestBody}
     */
    @jakarta.annotation.Nonnull
    public static TerrainsPutRequestBody createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new TerrainsPutRequestBody();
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
     * Gets the customFields property value. The customFields property
     * @return a {@link TerrainsPutRequestBodyCustomFields}
     */
    @jakarta.annotation.Nullable
    public TerrainsPutRequestBodyCustomFields getCustomFields() {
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(6);
        deserializerMap.put("bookable", (n) -> { this.setBookable(n.getBooleanValue()); });
        deserializerMap.put("customFields", (n) -> { this.setCustomFields(n.getObjectValue(TerrainsPutRequestBodyCustomFields::createFromDiscriminatorValue)); });
        deserializerMap.put("description", (n) -> { this.setDescription(n.getStringValue()); });
        deserializerMap.put("geoJson", (n) -> { this.setGeoJson(n.getObjectValue(TerrainsPutRequestBodyGeoJson::createFromDiscriminatorValue)); });
        deserializerMap.put("name", (n) -> { this.setName(n.getStringValue()); });
        deserializerMap.put("terrainTypeId", (n) -> { this.setTerrainTypeId(n.getObjectValue(TerrainsPutRequestBodyTerrainTypeId::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the geoJson property value. The geoJson property
     * @return a {@link TerrainsPutRequestBodyGeoJson}
     */
    @jakarta.annotation.Nullable
    public TerrainsPutRequestBodyGeoJson getGeoJson() {
        return this.geoJson;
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
     * Gets the terrainTypeId property value. The terrainTypeId property
     * @return a {@link TerrainsPutRequestBodyTerrainTypeId}
     */
    @jakarta.annotation.Nullable
    public TerrainsPutRequestBodyTerrainTypeId getTerrainTypeId() {
        return this.terrainTypeId;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeBooleanValue("bookable", this.getBookable());
        writer.writeObjectValue("customFields", this.getCustomFields());
        writer.writeStringValue("description", this.getDescription());
        writer.writeObjectValue("geoJson", this.getGeoJson());
        writer.writeStringValue("name", this.getName());
        writer.writeObjectValue("terrainTypeId", this.getTerrainTypeId());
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
     * Sets the customFields property value. The customFields property
     * @param value Value to set for the customFields property.
     */
    public void setCustomFields(@jakarta.annotation.Nullable final TerrainsPutRequestBodyCustomFields value) {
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
    public void setGeoJson(@jakarta.annotation.Nullable final TerrainsPutRequestBodyGeoJson value) {
        this.geoJson = value;
    }
    /**
     * Sets the name property value. The name property
     * @param value Value to set for the name property.
     */
    public void setName(@jakarta.annotation.Nullable final String value) {
        this.name = value;
    }
    /**
     * Sets the terrainTypeId property value. The terrainTypeId property
     * @param value Value to set for the terrainTypeId property.
     */
    public void setTerrainTypeId(@jakarta.annotation.Nullable final TerrainsPutRequestBodyTerrainTypeId value) {
        this.terrainTypeId = value;
    }
    /**
     * Composed type wrapper for classes {@link TerrainsPutRequestBodyGeoJsonMember1}, {@link TerrainsPutRequestBodyGeoJsonMember2}, {@link TerrainsPutRequestBodyGeoJsonMember3}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class TerrainsPutRequestBodyGeoJson implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link TerrainsPutRequestBodyGeoJsonMember1}
         */
        private TerrainsPutRequestBodyGeoJsonMember1 terrainsPutRequestBodyGeoJsonMember1;
        /**
         * Composed type representation for type {@link TerrainsPutRequestBodyGeoJsonMember2}
         */
        private TerrainsPutRequestBodyGeoJsonMember2 terrainsPutRequestBodyGeoJsonMember2;
        /**
         * Composed type representation for type {@link TerrainsPutRequestBodyGeoJsonMember3}
         */
        private TerrainsPutRequestBodyGeoJsonMember3 terrainsPutRequestBodyGeoJsonMember3;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link TerrainsPutRequestBodyGeoJson}
         */
        @jakarta.annotation.Nonnull
        public static TerrainsPutRequestBodyGeoJson createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final TerrainsPutRequestBodyGeoJson result = new TerrainsPutRequestBodyGeoJson();
            result.setTerrainsPutRequestBodyGeoJsonMember1(new TerrainsPutRequestBodyGeoJsonMember1());
            result.setTerrainsPutRequestBodyGeoJsonMember2(new TerrainsPutRequestBodyGeoJsonMember2());
            result.setTerrainsPutRequestBodyGeoJsonMember3(new TerrainsPutRequestBodyGeoJsonMember3());
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getTerrainsPutRequestBodyGeoJsonMember1() != null || this.getTerrainsPutRequestBodyGeoJsonMember2() != null || this.getTerrainsPutRequestBodyGeoJsonMember3() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getTerrainsPutRequestBodyGeoJsonMember1(), this.getTerrainsPutRequestBodyGeoJsonMember2(), this.getTerrainsPutRequestBodyGeoJsonMember3());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the TerrainsPutRequestBody_geoJsonMember1 property value. Composed type representation for type {@link TerrainsPutRequestBodyGeoJsonMember1}
         * @return a {@link TerrainsPutRequestBodyGeoJsonMember1}
         */
        @jakarta.annotation.Nullable
        public TerrainsPutRequestBodyGeoJsonMember1 getTerrainsPutRequestBodyGeoJsonMember1() {
            return this.terrainsPutRequestBodyGeoJsonMember1;
        }
        /**
         * Gets the TerrainsPutRequestBody_geoJsonMember2 property value. Composed type representation for type {@link TerrainsPutRequestBodyGeoJsonMember2}
         * @return a {@link TerrainsPutRequestBodyGeoJsonMember2}
         */
        @jakarta.annotation.Nullable
        public TerrainsPutRequestBodyGeoJsonMember2 getTerrainsPutRequestBodyGeoJsonMember2() {
            return this.terrainsPutRequestBodyGeoJsonMember2;
        }
        /**
         * Gets the TerrainsPutRequestBody_geoJsonMember3 property value. Composed type representation for type {@link TerrainsPutRequestBodyGeoJsonMember3}
         * @return a {@link TerrainsPutRequestBodyGeoJsonMember3}
         */
        @jakarta.annotation.Nullable
        public TerrainsPutRequestBodyGeoJsonMember3 getTerrainsPutRequestBodyGeoJsonMember3() {
            return this.terrainsPutRequestBodyGeoJsonMember3;
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getTerrainsPutRequestBodyGeoJsonMember1(), this.getTerrainsPutRequestBodyGeoJsonMember2(), this.getTerrainsPutRequestBodyGeoJsonMember3());
        }
        /**
         * Sets the TerrainsPutRequestBody_geoJsonMember1 property value. Composed type representation for type {@link TerrainsPutRequestBodyGeoJsonMember1}
         * @param value Value to set for the TerrainsPutRequestBody_geoJsonMember1 property.
         */
        public void setTerrainsPutRequestBodyGeoJsonMember1(@jakarta.annotation.Nullable final TerrainsPutRequestBodyGeoJsonMember1 value) {
            this.terrainsPutRequestBodyGeoJsonMember1 = value;
        }
        /**
         * Sets the TerrainsPutRequestBody_geoJsonMember2 property value. Composed type representation for type {@link TerrainsPutRequestBodyGeoJsonMember2}
         * @param value Value to set for the TerrainsPutRequestBody_geoJsonMember2 property.
         */
        public void setTerrainsPutRequestBodyGeoJsonMember2(@jakarta.annotation.Nullable final TerrainsPutRequestBodyGeoJsonMember2 value) {
            this.terrainsPutRequestBodyGeoJsonMember2 = value;
        }
        /**
         * Sets the TerrainsPutRequestBody_geoJsonMember3 property value. Composed type representation for type {@link TerrainsPutRequestBodyGeoJsonMember3}
         * @param value Value to set for the TerrainsPutRequestBody_geoJsonMember3 property.
         */
        public void setTerrainsPutRequestBodyGeoJsonMember3(@jakarta.annotation.Nullable final TerrainsPutRequestBodyGeoJsonMember3 value) {
            this.terrainsPutRequestBodyGeoJsonMember3 = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link String}, {@link TerrainsPutRequestBodyTerrainTypeIdMember1}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class TerrainsPutRequestBodyTerrainTypeId implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Composed type representation for type {@link TerrainsPutRequestBodyTerrainTypeIdMember1}
         */
        private TerrainsPutRequestBodyTerrainTypeIdMember1 terrainsPutRequestBodyTerrainTypeIdMember1;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link TerrainsPutRequestBodyTerrainTypeId}
         */
        @jakarta.annotation.Nonnull
        public static TerrainsPutRequestBodyTerrainTypeId createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final TerrainsPutRequestBodyTerrainTypeId result = new TerrainsPutRequestBodyTerrainTypeId();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setTerrainsPutRequestBodyTerrainTypeIdMember1(new TerrainsPutRequestBodyTerrainTypeIdMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getTerrainsPutRequestBodyTerrainTypeIdMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getTerrainsPutRequestBodyTerrainTypeIdMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the string property value. Composed type representation for type {@link String}
         * @return a {@link String}
         */
        @jakarta.annotation.Nullable
        public String getString() {
            return this.string;
        }
        /**
         * Gets the TerrainsPutRequestBody_terrainTypeIdMember1 property value. Composed type representation for type {@link TerrainsPutRequestBodyTerrainTypeIdMember1}
         * @return a {@link TerrainsPutRequestBodyTerrainTypeIdMember1}
         */
        @jakarta.annotation.Nullable
        public TerrainsPutRequestBodyTerrainTypeIdMember1 getTerrainsPutRequestBodyTerrainTypeIdMember1() {
            return this.terrainsPutRequestBodyTerrainTypeIdMember1;
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            if (this.getString() != null) {
                writer.writeStringValue(null, this.getString());
            } else {
                writer.writeObjectValue(null, this.getTerrainsPutRequestBodyTerrainTypeIdMember1());
            }
        }
        /**
         * Sets the string property value. Composed type representation for type {@link String}
         * @param value Value to set for the string property.
         */
        public void setString(@jakarta.annotation.Nullable final String value) {
            this.string = value;
        }
        /**
         * Sets the TerrainsPutRequestBody_terrainTypeIdMember1 property value. Composed type representation for type {@link TerrainsPutRequestBodyTerrainTypeIdMember1}
         * @param value Value to set for the TerrainsPutRequestBody_terrainTypeIdMember1 property.
         */
        public void setTerrainsPutRequestBodyTerrainTypeIdMember1(@jakarta.annotation.Nullable final TerrainsPutRequestBodyTerrainTypeIdMember1 value) {
            this.terrainsPutRequestBodyTerrainTypeIdMember1 = value;
        }
    }
}
