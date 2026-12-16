package eu.tillor.sdk.generated.orgs.item.terraintypes;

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
public class TerrainTypesPostRequestBody implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The color property
     */
    private TerrainTypesPostRequestBodyColor color;
    /**
     * The description property
     */
    private TerrainTypesPostRequestBodyDescription description;
    /**
     * The name property
     */
    private String name;
    /**
     * Instantiates a new {@link TerrainTypesPostRequestBody} and sets the default values.
     */
    public TerrainTypesPostRequestBody() {
        this.setAdditionalData(new HashMap<>());
        this.setColor(TerrainTypesPostRequestBodyColor.forValue("blue"));
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link TerrainTypesPostRequestBody}
     */
    @jakarta.annotation.Nonnull
    public static TerrainTypesPostRequestBody createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new TerrainTypesPostRequestBody();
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
     * Gets the color property value. The color property
     * @return a {@link TerrainTypesPostRequestBodyColor}
     */
    @jakarta.annotation.Nullable
    public TerrainTypesPostRequestBodyColor getColor() {
        return this.color;
    }
    /**
     * Gets the description property value. The description property
     * @return a {@link TerrainTypesPostRequestBodyDescription}
     */
    @jakarta.annotation.Nullable
    public TerrainTypesPostRequestBodyDescription getDescription() {
        return this.description;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(3);
        deserializerMap.put("color", (n) -> { this.setColor(n.getEnumValue(TerrainTypesPostRequestBodyColor::forValue)); });
        deserializerMap.put("description", (n) -> { this.setDescription(n.getObjectValue(TerrainTypesPostRequestBodyDescription::createFromDiscriminatorValue)); });
        deserializerMap.put("name", (n) -> { this.setName(n.getStringValue()); });
        return deserializerMap;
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
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeEnumValue("color", this.getColor());
        writer.writeObjectValue("description", this.getDescription());
        writer.writeStringValue("name", this.getName());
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
     * Sets the color property value. The color property
     * @param value Value to set for the color property.
     */
    public void setColor(@jakarta.annotation.Nullable final TerrainTypesPostRequestBodyColor value) {
        this.color = value;
    }
    /**
     * Sets the description property value. The description property
     * @param value Value to set for the description property.
     */
    public void setDescription(@jakarta.annotation.Nullable final TerrainTypesPostRequestBodyDescription value) {
        this.description = value;
    }
    /**
     * Sets the name property value. The name property
     * @param value Value to set for the name property.
     */
    public void setName(@jakarta.annotation.Nullable final String value) {
        this.name = value;
    }
    /**
     * Composed type wrapper for classes {@link String}, {@link TerrainTypesPostRequestBodyDescriptionMember1}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class TerrainTypesPostRequestBodyDescription implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Composed type representation for type {@link TerrainTypesPostRequestBodyDescriptionMember1}
         */
        private TerrainTypesPostRequestBodyDescriptionMember1 terrainTypesPostRequestBodyDescriptionMember1;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link TerrainTypesPostRequestBodyDescription}
         */
        @jakarta.annotation.Nonnull
        public static TerrainTypesPostRequestBodyDescription createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final TerrainTypesPostRequestBodyDescription result = new TerrainTypesPostRequestBodyDescription();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setTerrainTypesPostRequestBodyDescriptionMember1(new TerrainTypesPostRequestBodyDescriptionMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getTerrainTypesPostRequestBodyDescriptionMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getTerrainTypesPostRequestBodyDescriptionMember1());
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
         * Gets the terrainTypesPostRequestBody_descriptionMember1 property value. Composed type representation for type {@link TerrainTypesPostRequestBodyDescriptionMember1}
         * @return a {@link TerrainTypesPostRequestBodyDescriptionMember1}
         */
        @jakarta.annotation.Nullable
        public TerrainTypesPostRequestBodyDescriptionMember1 getTerrainTypesPostRequestBodyDescriptionMember1() {
            return this.terrainTypesPostRequestBodyDescriptionMember1;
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
                writer.writeObjectValue(null, this.getTerrainTypesPostRequestBodyDescriptionMember1());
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
         * Sets the terrainTypesPostRequestBody_descriptionMember1 property value. Composed type representation for type {@link TerrainTypesPostRequestBodyDescriptionMember1}
         * @param value Value to set for the terrainTypesPostRequestBody_descriptionMember1 property.
         */
        public void setTerrainTypesPostRequestBodyDescriptionMember1(@jakarta.annotation.Nullable final TerrainTypesPostRequestBodyDescriptionMember1 value) {
            this.terrainTypesPostRequestBodyDescriptionMember1 = value;
        }
    }
}
