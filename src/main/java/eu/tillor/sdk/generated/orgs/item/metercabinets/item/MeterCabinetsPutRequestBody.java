package eu.tillor.sdk.generated.orgs.item.metercabinets.item;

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
public class MeterCabinetsPutRequestBody implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The description property
     */
    private MeterCabinetsPutRequestBodyDescription description;
    /**
     * The name property
     */
    private String name;
    /**
     * The terrainId property
     */
    private MeterCabinetsPutRequestBodyTerrainId terrainId;
    /**
     * Instantiates a new {@link MeterCabinetsPutRequestBody} and sets the default values.
     */
    public MeterCabinetsPutRequestBody() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link MeterCabinetsPutRequestBody}
     */
    @jakarta.annotation.Nonnull
    public static MeterCabinetsPutRequestBody createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new MeterCabinetsPutRequestBody();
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
     * Gets the description property value. The description property
     * @return a {@link MeterCabinetsPutRequestBodyDescription}
     */
    @jakarta.annotation.Nullable
    public MeterCabinetsPutRequestBodyDescription getDescription() {
        return this.description;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(3);
        deserializerMap.put("description", (n) -> { this.setDescription(n.getObjectValue(MeterCabinetsPutRequestBodyDescription::createFromDiscriminatorValue)); });
        deserializerMap.put("name", (n) -> { this.setName(n.getStringValue()); });
        deserializerMap.put("terrainId", (n) -> { this.setTerrainId(n.getObjectValue(MeterCabinetsPutRequestBodyTerrainId::createFromDiscriminatorValue)); });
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
     * @return a {@link MeterCabinetsPutRequestBodyTerrainId}
     */
    @jakarta.annotation.Nullable
    public MeterCabinetsPutRequestBodyTerrainId getTerrainId() {
        return this.terrainId;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("description", this.getDescription());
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
     * Sets the description property value. The description property
     * @param value Value to set for the description property.
     */
    public void setDescription(@jakarta.annotation.Nullable final MeterCabinetsPutRequestBodyDescription value) {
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
     * Sets the terrainId property value. The terrainId property
     * @param value Value to set for the terrainId property.
     */
    public void setTerrainId(@jakarta.annotation.Nullable final MeterCabinetsPutRequestBodyTerrainId value) {
        this.terrainId = value;
    }
    /**
     * Composed type wrapper for classes {@link MeterCabinetsPutRequestBodyDescriptionMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class MeterCabinetsPutRequestBodyDescription implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link MeterCabinetsPutRequestBodyDescriptionMember1}
         */
        private MeterCabinetsPutRequestBodyDescriptionMember1 meterCabinetsPutRequestBodyDescriptionMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link MeterCabinetsPutRequestBodyDescription}
         */
        @jakarta.annotation.Nonnull
        public static MeterCabinetsPutRequestBodyDescription createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final MeterCabinetsPutRequestBodyDescription result = new MeterCabinetsPutRequestBodyDescription();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setMeterCabinetsPutRequestBodyDescriptionMember1(new MeterCabinetsPutRequestBodyDescriptionMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getMeterCabinetsPutRequestBodyDescriptionMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getMeterCabinetsPutRequestBodyDescriptionMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the MeterCabinetsPutRequestBody_descriptionMember1 property value. Composed type representation for type {@link MeterCabinetsPutRequestBodyDescriptionMember1}
         * @return a {@link MeterCabinetsPutRequestBodyDescriptionMember1}
         */
        @jakarta.annotation.Nullable
        public MeterCabinetsPutRequestBodyDescriptionMember1 getMeterCabinetsPutRequestBodyDescriptionMember1() {
            return this.meterCabinetsPutRequestBodyDescriptionMember1;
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
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            if (this.getString() != null) {
                writer.writeStringValue(null, this.getString());
            } else {
                writer.writeObjectValue(null, this.getMeterCabinetsPutRequestBodyDescriptionMember1());
            }
        }
        /**
         * Sets the MeterCabinetsPutRequestBody_descriptionMember1 property value. Composed type representation for type {@link MeterCabinetsPutRequestBodyDescriptionMember1}
         * @param value Value to set for the MeterCabinetsPutRequestBody_descriptionMember1 property.
         */
        public void setMeterCabinetsPutRequestBodyDescriptionMember1(@jakarta.annotation.Nullable final MeterCabinetsPutRequestBodyDescriptionMember1 value) {
            this.meterCabinetsPutRequestBodyDescriptionMember1 = value;
        }
        /**
         * Sets the string property value. Composed type representation for type {@link String}
         * @param value Value to set for the string property.
         */
        public void setString(@jakarta.annotation.Nullable final String value) {
            this.string = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link MeterCabinetsPutRequestBodyTerrainIdMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class MeterCabinetsPutRequestBodyTerrainId implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link MeterCabinetsPutRequestBodyTerrainIdMember1}
         */
        private MeterCabinetsPutRequestBodyTerrainIdMember1 meterCabinetsPutRequestBodyTerrainIdMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link MeterCabinetsPutRequestBodyTerrainId}
         */
        @jakarta.annotation.Nonnull
        public static MeterCabinetsPutRequestBodyTerrainId createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final MeterCabinetsPutRequestBodyTerrainId result = new MeterCabinetsPutRequestBodyTerrainId();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setMeterCabinetsPutRequestBodyTerrainIdMember1(new MeterCabinetsPutRequestBodyTerrainIdMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getMeterCabinetsPutRequestBodyTerrainIdMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getMeterCabinetsPutRequestBodyTerrainIdMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the MeterCabinetsPutRequestBody_terrainIdMember1 property value. Composed type representation for type {@link MeterCabinetsPutRequestBodyTerrainIdMember1}
         * @return a {@link MeterCabinetsPutRequestBodyTerrainIdMember1}
         */
        @jakarta.annotation.Nullable
        public MeterCabinetsPutRequestBodyTerrainIdMember1 getMeterCabinetsPutRequestBodyTerrainIdMember1() {
            return this.meterCabinetsPutRequestBodyTerrainIdMember1;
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
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            if (this.getString() != null) {
                writer.writeStringValue(null, this.getString());
            } else {
                writer.writeObjectValue(null, this.getMeterCabinetsPutRequestBodyTerrainIdMember1());
            }
        }
        /**
         * Sets the MeterCabinetsPutRequestBody_terrainIdMember1 property value. Composed type representation for type {@link MeterCabinetsPutRequestBodyTerrainIdMember1}
         * @param value Value to set for the MeterCabinetsPutRequestBody_terrainIdMember1 property.
         */
        public void setMeterCabinetsPutRequestBodyTerrainIdMember1(@jakarta.annotation.Nullable final MeterCabinetsPutRequestBodyTerrainIdMember1 value) {
            this.meterCabinetsPutRequestBodyTerrainIdMember1 = value;
        }
        /**
         * Sets the string property value. Composed type representation for type {@link String}
         * @param value Value to set for the string property.
         */
        public void setString(@jakarta.annotation.Nullable final String value) {
            this.string = value;
        }
    }
}
