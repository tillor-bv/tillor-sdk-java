package eu.tillor.sdk.generated.orgs.item.terrains;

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
public class TerrainsPostRequestBody implements AdditionalDataHolder, Parsable {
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
    private TerrainsPostRequestBodyCustomFields customFields;
    /**
     * The description property
     */
    private String description;
    /**
     * The geoJson property
     */
    private TerrainsPostRequestBodyGeoJson geoJson;
    /**
     * The name property
     */
    private String name;
    /**
     * The terrainTypeId property
     */
    private TerrainsPostRequestBodyTerrainTypeId terrainTypeId;
    /**
     * Instantiates a new {@link TerrainsPostRequestBody} and sets the default values.
     */
    public TerrainsPostRequestBody() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link TerrainsPostRequestBody}
     */
    @jakarta.annotation.Nonnull
    public static TerrainsPostRequestBody createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new TerrainsPostRequestBody();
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
     * @return a {@link TerrainsPostRequestBodyCustomFields}
     */
    @jakarta.annotation.Nullable
    public TerrainsPostRequestBodyCustomFields getCustomFields() {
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
        deserializerMap.put("customFields", (n) -> { this.setCustomFields(n.getObjectValue(TerrainsPostRequestBodyCustomFields::createFromDiscriminatorValue)); });
        deserializerMap.put("description", (n) -> { this.setDescription(n.getStringValue()); });
        deserializerMap.put("geoJson", (n) -> { this.setGeoJson(n.getObjectValue(TerrainsPostRequestBodyGeoJson::createFromDiscriminatorValue)); });
        deserializerMap.put("name", (n) -> { this.setName(n.getStringValue()); });
        deserializerMap.put("terrainTypeId", (n) -> { this.setTerrainTypeId(n.getObjectValue(TerrainsPostRequestBodyTerrainTypeId::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the geoJson property value. The geoJson property
     * @return a {@link TerrainsPostRequestBodyGeoJson}
     */
    @jakarta.annotation.Nullable
    public TerrainsPostRequestBodyGeoJson getGeoJson() {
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
     * @return a {@link TerrainsPostRequestBodyTerrainTypeId}
     */
    @jakarta.annotation.Nullable
    public TerrainsPostRequestBodyTerrainTypeId getTerrainTypeId() {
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
    public void setCustomFields(@jakarta.annotation.Nullable final TerrainsPostRequestBodyCustomFields value) {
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
    public void setGeoJson(@jakarta.annotation.Nullable final TerrainsPostRequestBodyGeoJson value) {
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
    public void setTerrainTypeId(@jakarta.annotation.Nullable final TerrainsPostRequestBodyTerrainTypeId value) {
        this.terrainTypeId = value;
    }
    /**
     * Composed type wrapper for classes {@link TerrainsPostRequestBodyGeoJsonMember1}, {@link TerrainsPostRequestBodyGeoJsonMember2}, {@link TerrainsPostRequestBodyGeoJsonMember3}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class TerrainsPostRequestBodyGeoJson implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link TerrainsPostRequestBodyGeoJsonMember1}
         */
        private TerrainsPostRequestBodyGeoJsonMember1 terrainsPostRequestBodyGeoJsonMember1;
        /**
         * Composed type representation for type {@link TerrainsPostRequestBodyGeoJsonMember2}
         */
        private TerrainsPostRequestBodyGeoJsonMember2 terrainsPostRequestBodyGeoJsonMember2;
        /**
         * Composed type representation for type {@link TerrainsPostRequestBodyGeoJsonMember3}
         */
        private TerrainsPostRequestBodyGeoJsonMember3 terrainsPostRequestBodyGeoJsonMember3;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link TerrainsPostRequestBodyGeoJson}
         */
        @jakarta.annotation.Nonnull
        public static TerrainsPostRequestBodyGeoJson createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final TerrainsPostRequestBodyGeoJson result = new TerrainsPostRequestBodyGeoJson();
            result.setTerrainsPostRequestBodyGeoJsonMember1(new TerrainsPostRequestBodyGeoJsonMember1());
            result.setTerrainsPostRequestBodyGeoJsonMember2(new TerrainsPostRequestBodyGeoJsonMember2());
            result.setTerrainsPostRequestBodyGeoJsonMember3(new TerrainsPostRequestBodyGeoJsonMember3());
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getTerrainsPostRequestBodyGeoJsonMember1() != null || this.getTerrainsPostRequestBodyGeoJsonMember2() != null || this.getTerrainsPostRequestBodyGeoJsonMember3() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getTerrainsPostRequestBodyGeoJsonMember1(), this.getTerrainsPostRequestBodyGeoJsonMember2(), this.getTerrainsPostRequestBodyGeoJsonMember3());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the terrainsPostRequestBody_geoJsonMember1 property value. Composed type representation for type {@link TerrainsPostRequestBodyGeoJsonMember1}
         * @return a {@link TerrainsPostRequestBodyGeoJsonMember1}
         */
        @jakarta.annotation.Nullable
        public TerrainsPostRequestBodyGeoJsonMember1 getTerrainsPostRequestBodyGeoJsonMember1() {
            return this.terrainsPostRequestBodyGeoJsonMember1;
        }
        /**
         * Gets the terrainsPostRequestBody_geoJsonMember2 property value. Composed type representation for type {@link TerrainsPostRequestBodyGeoJsonMember2}
         * @return a {@link TerrainsPostRequestBodyGeoJsonMember2}
         */
        @jakarta.annotation.Nullable
        public TerrainsPostRequestBodyGeoJsonMember2 getTerrainsPostRequestBodyGeoJsonMember2() {
            return this.terrainsPostRequestBodyGeoJsonMember2;
        }
        /**
         * Gets the terrainsPostRequestBody_geoJsonMember3 property value. Composed type representation for type {@link TerrainsPostRequestBodyGeoJsonMember3}
         * @return a {@link TerrainsPostRequestBodyGeoJsonMember3}
         */
        @jakarta.annotation.Nullable
        public TerrainsPostRequestBodyGeoJsonMember3 getTerrainsPostRequestBodyGeoJsonMember3() {
            return this.terrainsPostRequestBodyGeoJsonMember3;
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getTerrainsPostRequestBodyGeoJsonMember1(), this.getTerrainsPostRequestBodyGeoJsonMember2(), this.getTerrainsPostRequestBodyGeoJsonMember3());
        }
        /**
         * Sets the terrainsPostRequestBody_geoJsonMember1 property value. Composed type representation for type {@link TerrainsPostRequestBodyGeoJsonMember1}
         * @param value Value to set for the terrainsPostRequestBody_geoJsonMember1 property.
         */
        public void setTerrainsPostRequestBodyGeoJsonMember1(@jakarta.annotation.Nullable final TerrainsPostRequestBodyGeoJsonMember1 value) {
            this.terrainsPostRequestBodyGeoJsonMember1 = value;
        }
        /**
         * Sets the terrainsPostRequestBody_geoJsonMember2 property value. Composed type representation for type {@link TerrainsPostRequestBodyGeoJsonMember2}
         * @param value Value to set for the terrainsPostRequestBody_geoJsonMember2 property.
         */
        public void setTerrainsPostRequestBodyGeoJsonMember2(@jakarta.annotation.Nullable final TerrainsPostRequestBodyGeoJsonMember2 value) {
            this.terrainsPostRequestBodyGeoJsonMember2 = value;
        }
        /**
         * Sets the terrainsPostRequestBody_geoJsonMember3 property value. Composed type representation for type {@link TerrainsPostRequestBodyGeoJsonMember3}
         * @param value Value to set for the terrainsPostRequestBody_geoJsonMember3 property.
         */
        public void setTerrainsPostRequestBodyGeoJsonMember3(@jakarta.annotation.Nullable final TerrainsPostRequestBodyGeoJsonMember3 value) {
            this.terrainsPostRequestBodyGeoJsonMember3 = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link String}, {@link TerrainsPostRequestBodyTerrainTypeIdMember1}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class TerrainsPostRequestBodyTerrainTypeId implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Composed type representation for type {@link TerrainsPostRequestBodyTerrainTypeIdMember1}
         */
        private TerrainsPostRequestBodyTerrainTypeIdMember1 terrainsPostRequestBodyTerrainTypeIdMember1;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link TerrainsPostRequestBodyTerrainTypeId}
         */
        @jakarta.annotation.Nonnull
        public static TerrainsPostRequestBodyTerrainTypeId createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final TerrainsPostRequestBodyTerrainTypeId result = new TerrainsPostRequestBodyTerrainTypeId();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setTerrainsPostRequestBodyTerrainTypeIdMember1(new TerrainsPostRequestBodyTerrainTypeIdMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getTerrainsPostRequestBodyTerrainTypeIdMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getTerrainsPostRequestBodyTerrainTypeIdMember1());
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
         * Gets the terrainsPostRequestBody_terrainTypeIdMember1 property value. Composed type representation for type {@link TerrainsPostRequestBodyTerrainTypeIdMember1}
         * @return a {@link TerrainsPostRequestBodyTerrainTypeIdMember1}
         */
        @jakarta.annotation.Nullable
        public TerrainsPostRequestBodyTerrainTypeIdMember1 getTerrainsPostRequestBodyTerrainTypeIdMember1() {
            return this.terrainsPostRequestBodyTerrainTypeIdMember1;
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
                writer.writeObjectValue(null, this.getTerrainsPostRequestBodyTerrainTypeIdMember1());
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
         * Sets the terrainsPostRequestBody_terrainTypeIdMember1 property value. Composed type representation for type {@link TerrainsPostRequestBodyTerrainTypeIdMember1}
         * @param value Value to set for the terrainsPostRequestBody_terrainTypeIdMember1 property.
         */
        public void setTerrainsPostRequestBodyTerrainTypeIdMember1(@jakarta.annotation.Nullable final TerrainsPostRequestBodyTerrainTypeIdMember1 value) {
            this.terrainsPostRequestBodyTerrainTypeIdMember1 = value;
        }
    }
}
