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
public class TerrainsPatchRequestBody implements AdditionalDataHolder, Parsable {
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
    private TerrainsPatchRequestBodyCustomFields customFields;
    /**
     * The description property
     */
    private String description;
    /**
     * The geoJson property
     */
    private TerrainsPatchRequestBodyGeoJson geoJson;
    /**
     * The name property
     */
    private String name;
    /**
     * The terrainTypeId property
     */
    private TerrainsPatchRequestBodyTerrainTypeId terrainTypeId;
    /**
     * Instantiates a new {@link TerrainsPatchRequestBody} and sets the default values.
     */
    public TerrainsPatchRequestBody() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link TerrainsPatchRequestBody}
     */
    @jakarta.annotation.Nonnull
    public static TerrainsPatchRequestBody createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new TerrainsPatchRequestBody();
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
     * @return a {@link TerrainsPatchRequestBodyCustomFields}
     */
    @jakarta.annotation.Nullable
    public TerrainsPatchRequestBodyCustomFields getCustomFields() {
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
        deserializerMap.put("customFields", (n) -> { this.setCustomFields(n.getObjectValue(TerrainsPatchRequestBodyCustomFields::createFromDiscriminatorValue)); });
        deserializerMap.put("description", (n) -> { this.setDescription(n.getStringValue()); });
        deserializerMap.put("geoJson", (n) -> { this.setGeoJson(n.getObjectValue(TerrainsPatchRequestBodyGeoJson::createFromDiscriminatorValue)); });
        deserializerMap.put("name", (n) -> { this.setName(n.getStringValue()); });
        deserializerMap.put("terrainTypeId", (n) -> { this.setTerrainTypeId(n.getObjectValue(TerrainsPatchRequestBodyTerrainTypeId::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the geoJson property value. The geoJson property
     * @return a {@link TerrainsPatchRequestBodyGeoJson}
     */
    @jakarta.annotation.Nullable
    public TerrainsPatchRequestBodyGeoJson getGeoJson() {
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
     * @return a {@link TerrainsPatchRequestBodyTerrainTypeId}
     */
    @jakarta.annotation.Nullable
    public TerrainsPatchRequestBodyTerrainTypeId getTerrainTypeId() {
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
    public void setCustomFields(@jakarta.annotation.Nullable final TerrainsPatchRequestBodyCustomFields value) {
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
    public void setGeoJson(@jakarta.annotation.Nullable final TerrainsPatchRequestBodyGeoJson value) {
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
    public void setTerrainTypeId(@jakarta.annotation.Nullable final TerrainsPatchRequestBodyTerrainTypeId value) {
        this.terrainTypeId = value;
    }
    /**
     * Composed type wrapper for classes {@link TerrainsPatchRequestBodyGeoJsonMember1}, {@link TerrainsPatchRequestBodyGeoJsonMember2}, {@link TerrainsPatchRequestBodyGeoJsonMember3}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class TerrainsPatchRequestBodyGeoJson implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link TerrainsPatchRequestBodyGeoJsonMember1}
         */
        private TerrainsPatchRequestBodyGeoJsonMember1 terrainsPatchRequestBodyGeoJsonMember1;
        /**
         * Composed type representation for type {@link TerrainsPatchRequestBodyGeoJsonMember2}
         */
        private TerrainsPatchRequestBodyGeoJsonMember2 terrainsPatchRequestBodyGeoJsonMember2;
        /**
         * Composed type representation for type {@link TerrainsPatchRequestBodyGeoJsonMember3}
         */
        private TerrainsPatchRequestBodyGeoJsonMember3 terrainsPatchRequestBodyGeoJsonMember3;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link TerrainsPatchRequestBodyGeoJson}
         */
        @jakarta.annotation.Nonnull
        public static TerrainsPatchRequestBodyGeoJson createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final TerrainsPatchRequestBodyGeoJson result = new TerrainsPatchRequestBodyGeoJson();
            result.setTerrainsPatchRequestBodyGeoJsonMember1(new TerrainsPatchRequestBodyGeoJsonMember1());
            result.setTerrainsPatchRequestBodyGeoJsonMember2(new TerrainsPatchRequestBodyGeoJsonMember2());
            result.setTerrainsPatchRequestBodyGeoJsonMember3(new TerrainsPatchRequestBodyGeoJsonMember3());
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getTerrainsPatchRequestBodyGeoJsonMember1() != null || this.getTerrainsPatchRequestBodyGeoJsonMember2() != null || this.getTerrainsPatchRequestBodyGeoJsonMember3() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getTerrainsPatchRequestBodyGeoJsonMember1(), this.getTerrainsPatchRequestBodyGeoJsonMember2(), this.getTerrainsPatchRequestBodyGeoJsonMember3());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the TerrainsPatchRequestBody_geoJsonMember1 property value. Composed type representation for type {@link TerrainsPatchRequestBodyGeoJsonMember1}
         * @return a {@link TerrainsPatchRequestBodyGeoJsonMember1}
         */
        @jakarta.annotation.Nullable
        public TerrainsPatchRequestBodyGeoJsonMember1 getTerrainsPatchRequestBodyGeoJsonMember1() {
            return this.terrainsPatchRequestBodyGeoJsonMember1;
        }
        /**
         * Gets the TerrainsPatchRequestBody_geoJsonMember2 property value. Composed type representation for type {@link TerrainsPatchRequestBodyGeoJsonMember2}
         * @return a {@link TerrainsPatchRequestBodyGeoJsonMember2}
         */
        @jakarta.annotation.Nullable
        public TerrainsPatchRequestBodyGeoJsonMember2 getTerrainsPatchRequestBodyGeoJsonMember2() {
            return this.terrainsPatchRequestBodyGeoJsonMember2;
        }
        /**
         * Gets the TerrainsPatchRequestBody_geoJsonMember3 property value. Composed type representation for type {@link TerrainsPatchRequestBodyGeoJsonMember3}
         * @return a {@link TerrainsPatchRequestBodyGeoJsonMember3}
         */
        @jakarta.annotation.Nullable
        public TerrainsPatchRequestBodyGeoJsonMember3 getTerrainsPatchRequestBodyGeoJsonMember3() {
            return this.terrainsPatchRequestBodyGeoJsonMember3;
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getTerrainsPatchRequestBodyGeoJsonMember1(), this.getTerrainsPatchRequestBodyGeoJsonMember2(), this.getTerrainsPatchRequestBodyGeoJsonMember3());
        }
        /**
         * Sets the TerrainsPatchRequestBody_geoJsonMember1 property value. Composed type representation for type {@link TerrainsPatchRequestBodyGeoJsonMember1}
         * @param value Value to set for the TerrainsPatchRequestBody_geoJsonMember1 property.
         */
        public void setTerrainsPatchRequestBodyGeoJsonMember1(@jakarta.annotation.Nullable final TerrainsPatchRequestBodyGeoJsonMember1 value) {
            this.terrainsPatchRequestBodyGeoJsonMember1 = value;
        }
        /**
         * Sets the TerrainsPatchRequestBody_geoJsonMember2 property value. Composed type representation for type {@link TerrainsPatchRequestBodyGeoJsonMember2}
         * @param value Value to set for the TerrainsPatchRequestBody_geoJsonMember2 property.
         */
        public void setTerrainsPatchRequestBodyGeoJsonMember2(@jakarta.annotation.Nullable final TerrainsPatchRequestBodyGeoJsonMember2 value) {
            this.terrainsPatchRequestBodyGeoJsonMember2 = value;
        }
        /**
         * Sets the TerrainsPatchRequestBody_geoJsonMember3 property value. Composed type representation for type {@link TerrainsPatchRequestBodyGeoJsonMember3}
         * @param value Value to set for the TerrainsPatchRequestBody_geoJsonMember3 property.
         */
        public void setTerrainsPatchRequestBodyGeoJsonMember3(@jakarta.annotation.Nullable final TerrainsPatchRequestBodyGeoJsonMember3 value) {
            this.terrainsPatchRequestBodyGeoJsonMember3 = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link String}, {@link TerrainsPatchRequestBodyTerrainTypeIdMember1}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class TerrainsPatchRequestBodyTerrainTypeId implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Composed type representation for type {@link TerrainsPatchRequestBodyTerrainTypeIdMember1}
         */
        private TerrainsPatchRequestBodyTerrainTypeIdMember1 terrainsPatchRequestBodyTerrainTypeIdMember1;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link TerrainsPatchRequestBodyTerrainTypeId}
         */
        @jakarta.annotation.Nonnull
        public static TerrainsPatchRequestBodyTerrainTypeId createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final TerrainsPatchRequestBodyTerrainTypeId result = new TerrainsPatchRequestBodyTerrainTypeId();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setTerrainsPatchRequestBodyTerrainTypeIdMember1(new TerrainsPatchRequestBodyTerrainTypeIdMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getTerrainsPatchRequestBodyTerrainTypeIdMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getTerrainsPatchRequestBodyTerrainTypeIdMember1());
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
         * Gets the TerrainsPatchRequestBody_terrainTypeIdMember1 property value. Composed type representation for type {@link TerrainsPatchRequestBodyTerrainTypeIdMember1}
         * @return a {@link TerrainsPatchRequestBodyTerrainTypeIdMember1}
         */
        @jakarta.annotation.Nullable
        public TerrainsPatchRequestBodyTerrainTypeIdMember1 getTerrainsPatchRequestBodyTerrainTypeIdMember1() {
            return this.terrainsPatchRequestBodyTerrainTypeIdMember1;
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
                writer.writeObjectValue(null, this.getTerrainsPatchRequestBodyTerrainTypeIdMember1());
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
         * Sets the TerrainsPatchRequestBody_terrainTypeIdMember1 property value. Composed type representation for type {@link TerrainsPatchRequestBodyTerrainTypeIdMember1}
         * @param value Value to set for the TerrainsPatchRequestBody_terrainTypeIdMember1 property.
         */
        public void setTerrainsPatchRequestBodyTerrainTypeIdMember1(@jakarta.annotation.Nullable final TerrainsPatchRequestBodyTerrainTypeIdMember1 value) {
            this.terrainsPatchRequestBodyTerrainTypeIdMember1 = value;
        }
    }
}
