package eu.tillor.sdk.generated.orgs.item.metercabinets;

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
public class MeterCabinetsPostRequestBody implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The description property
     */
    private MeterCabinetsPostRequestBodyDescription description;
    /**
     * The name property
     */
    private String name;
    /**
     * The terrainId property
     */
    private MeterCabinetsPostRequestBodyTerrainId terrainId;
    /**
     * Instantiates a new {@link MeterCabinetsPostRequestBody} and sets the default values.
     */
    public MeterCabinetsPostRequestBody() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link MeterCabinetsPostRequestBody}
     */
    @jakarta.annotation.Nonnull
    public static MeterCabinetsPostRequestBody createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new MeterCabinetsPostRequestBody();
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
     * @return a {@link MeterCabinetsPostRequestBodyDescription}
     */
    @jakarta.annotation.Nullable
    public MeterCabinetsPostRequestBodyDescription getDescription() {
        return this.description;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(3);
        deserializerMap.put("description", (n) -> { this.setDescription(n.getObjectValue(MeterCabinetsPostRequestBodyDescription::createFromDiscriminatorValue)); });
        deserializerMap.put("name", (n) -> { this.setName(n.getStringValue()); });
        deserializerMap.put("terrainId", (n) -> { this.setTerrainId(n.getObjectValue(MeterCabinetsPostRequestBodyTerrainId::createFromDiscriminatorValue)); });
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
     * @return a {@link MeterCabinetsPostRequestBodyTerrainId}
     */
    @jakarta.annotation.Nullable
    public MeterCabinetsPostRequestBodyTerrainId getTerrainId() {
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
    public void setDescription(@jakarta.annotation.Nullable final MeterCabinetsPostRequestBodyDescription value) {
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
    public void setTerrainId(@jakarta.annotation.Nullable final MeterCabinetsPostRequestBodyTerrainId value) {
        this.terrainId = value;
    }
    /**
     * Composed type wrapper for classes {@link MeterCabinetsPostRequestBodyDescriptionMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class MeterCabinetsPostRequestBodyDescription implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link MeterCabinetsPostRequestBodyDescriptionMember1}
         */
        private MeterCabinetsPostRequestBodyDescriptionMember1 meterCabinetsPostRequestBodyDescriptionMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link MeterCabinetsPostRequestBodyDescription}
         */
        @jakarta.annotation.Nonnull
        public static MeterCabinetsPostRequestBodyDescription createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final MeterCabinetsPostRequestBodyDescription result = new MeterCabinetsPostRequestBodyDescription();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setMeterCabinetsPostRequestBodyDescriptionMember1(new MeterCabinetsPostRequestBodyDescriptionMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getMeterCabinetsPostRequestBodyDescriptionMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getMeterCabinetsPostRequestBodyDescriptionMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the meterCabinetsPostRequestBody_descriptionMember1 property value. Composed type representation for type {@link MeterCabinetsPostRequestBodyDescriptionMember1}
         * @return a {@link MeterCabinetsPostRequestBodyDescriptionMember1}
         */
        @jakarta.annotation.Nullable
        public MeterCabinetsPostRequestBodyDescriptionMember1 getMeterCabinetsPostRequestBodyDescriptionMember1() {
            return this.meterCabinetsPostRequestBodyDescriptionMember1;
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
                writer.writeObjectValue(null, this.getMeterCabinetsPostRequestBodyDescriptionMember1());
            }
        }
        /**
         * Sets the meterCabinetsPostRequestBody_descriptionMember1 property value. Composed type representation for type {@link MeterCabinetsPostRequestBodyDescriptionMember1}
         * @param value Value to set for the meterCabinetsPostRequestBody_descriptionMember1 property.
         */
        public void setMeterCabinetsPostRequestBodyDescriptionMember1(@jakarta.annotation.Nullable final MeterCabinetsPostRequestBodyDescriptionMember1 value) {
            this.meterCabinetsPostRequestBodyDescriptionMember1 = value;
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
     * Composed type wrapper for classes {@link MeterCabinetsPostRequestBodyTerrainIdMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class MeterCabinetsPostRequestBodyTerrainId implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link MeterCabinetsPostRequestBodyTerrainIdMember1}
         */
        private MeterCabinetsPostRequestBodyTerrainIdMember1 meterCabinetsPostRequestBodyTerrainIdMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link MeterCabinetsPostRequestBodyTerrainId}
         */
        @jakarta.annotation.Nonnull
        public static MeterCabinetsPostRequestBodyTerrainId createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final MeterCabinetsPostRequestBodyTerrainId result = new MeterCabinetsPostRequestBodyTerrainId();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setMeterCabinetsPostRequestBodyTerrainIdMember1(new MeterCabinetsPostRequestBodyTerrainIdMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getMeterCabinetsPostRequestBodyTerrainIdMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getMeterCabinetsPostRequestBodyTerrainIdMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the meterCabinetsPostRequestBody_terrainIdMember1 property value. Composed type representation for type {@link MeterCabinetsPostRequestBodyTerrainIdMember1}
         * @return a {@link MeterCabinetsPostRequestBodyTerrainIdMember1}
         */
        @jakarta.annotation.Nullable
        public MeterCabinetsPostRequestBodyTerrainIdMember1 getMeterCabinetsPostRequestBodyTerrainIdMember1() {
            return this.meterCabinetsPostRequestBodyTerrainIdMember1;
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
                writer.writeObjectValue(null, this.getMeterCabinetsPostRequestBodyTerrainIdMember1());
            }
        }
        /**
         * Sets the meterCabinetsPostRequestBody_terrainIdMember1 property value. Composed type representation for type {@link MeterCabinetsPostRequestBodyTerrainIdMember1}
         * @param value Value to set for the meterCabinetsPostRequestBody_terrainIdMember1 property.
         */
        public void setMeterCabinetsPostRequestBodyTerrainIdMember1(@jakarta.annotation.Nullable final MeterCabinetsPostRequestBodyTerrainIdMember1 value) {
            this.meterCabinetsPostRequestBodyTerrainIdMember1 = value;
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
