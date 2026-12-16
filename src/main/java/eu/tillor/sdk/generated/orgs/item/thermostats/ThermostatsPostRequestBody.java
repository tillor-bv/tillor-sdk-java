package eu.tillor.sdk.generated.orgs.item.thermostats;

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
public class ThermostatsPostRequestBody implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The devEui property
     */
    private String devEui;
    /**
     * The name property
     */
    private String name;
    /**
     * The terrainId property
     */
    private ThermostatsPostRequestBodyTerrainId terrainId;
    /**
     * Instantiates a new {@link ThermostatsPostRequestBody} and sets the default values.
     */
    public ThermostatsPostRequestBody() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link ThermostatsPostRequestBody}
     */
    @jakarta.annotation.Nonnull
    public static ThermostatsPostRequestBody createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new ThermostatsPostRequestBody();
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
     * Gets the devEui property value. The devEui property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getDevEui() {
        return this.devEui;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(3);
        deserializerMap.put("devEui", (n) -> { this.setDevEui(n.getStringValue()); });
        deserializerMap.put("name", (n) -> { this.setName(n.getStringValue()); });
        deserializerMap.put("terrainId", (n) -> { this.setTerrainId(n.getObjectValue(ThermostatsPostRequestBodyTerrainId::createFromDiscriminatorValue)); });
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
     * Gets the terrainId property value. The terrainId property
     * @return a {@link ThermostatsPostRequestBodyTerrainId}
     */
    @jakarta.annotation.Nullable
    public ThermostatsPostRequestBodyTerrainId getTerrainId() {
        return this.terrainId;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("devEui", this.getDevEui());
        writer.writeStringValue("name", this.getName());
        writer.writeObjectValue("terrainId", this.getTerrainId());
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
     * Sets the devEui property value. The devEui property
     * @param value Value to set for the devEui property.
     */
    public void setDevEui(@jakarta.annotation.Nullable final String value) {
        this.devEui = value;
    }
    /**
     * Sets the name property value. The name property
     * @param value Value to set for the name property.
     */
    public void setName(@jakarta.annotation.Nullable final String value) {
        this.name = value;
    }
    /**
     * Sets the terrainId property value. The terrainId property
     * @param value Value to set for the terrainId property.
     */
    public void setTerrainId(@jakarta.annotation.Nullable final ThermostatsPostRequestBodyTerrainId value) {
        this.terrainId = value;
    }
    /**
     * Composed type wrapper for classes {@link String}, {@link ThermostatsPostRequestBodyTerrainIdMember1}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class ThermostatsPostRequestBodyTerrainId implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Composed type representation for type {@link ThermostatsPostRequestBodyTerrainIdMember1}
         */
        private ThermostatsPostRequestBodyTerrainIdMember1 thermostatsPostRequestBodyTerrainIdMember1;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link ThermostatsPostRequestBodyTerrainId}
         */
        @jakarta.annotation.Nonnull
        public static ThermostatsPostRequestBodyTerrainId createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final ThermostatsPostRequestBodyTerrainId result = new ThermostatsPostRequestBodyTerrainId();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setThermostatsPostRequestBodyTerrainIdMember1(new ThermostatsPostRequestBodyTerrainIdMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getThermostatsPostRequestBodyTerrainIdMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getThermostatsPostRequestBodyTerrainIdMember1());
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
         * Gets the thermostatsPostRequestBody_terrainIdMember1 property value. Composed type representation for type {@link ThermostatsPostRequestBodyTerrainIdMember1}
         * @return a {@link ThermostatsPostRequestBodyTerrainIdMember1}
         */
        @jakarta.annotation.Nullable
        public ThermostatsPostRequestBodyTerrainIdMember1 getThermostatsPostRequestBodyTerrainIdMember1() {
            return this.thermostatsPostRequestBodyTerrainIdMember1;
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
                writer.writeObjectValue(null, this.getThermostatsPostRequestBodyTerrainIdMember1());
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
         * Sets the thermostatsPostRequestBody_terrainIdMember1 property value. Composed type representation for type {@link ThermostatsPostRequestBodyTerrainIdMember1}
         * @param value Value to set for the thermostatsPostRequestBody_terrainIdMember1 property.
         */
        public void setThermostatsPostRequestBodyTerrainIdMember1(@jakarta.annotation.Nullable final ThermostatsPostRequestBodyTerrainIdMember1 value) {
            this.thermostatsPostRequestBodyTerrainIdMember1 = value;
        }
    }
}
