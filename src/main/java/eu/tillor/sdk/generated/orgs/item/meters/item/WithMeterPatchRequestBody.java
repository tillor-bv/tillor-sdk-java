package eu.tillor.sdk.generated.orgs.item.meters.item;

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
public class WithMeterPatchRequestBody implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The customFields property
     */
    private WithMeterPatchRequestBodyCustomFields customFields;
    /**
     * The icyMetadata property
     */
    private WithMeterPatchRequestBodyIcyMetadata icyMetadata;
    /**
     * The meterCabinetId property
     */
    private WithMeterPatchRequestBodyMeterCabinetId meterCabinetId;
    /**
     * The name property
     */
    private String name;
    /**
     * The provider property
     */
    private WithMeterPatchRequestBodyProvider provider;
    /**
     * The serial property
     */
    private String serial;
    /**
     * The tillorEm300Metadata property
     */
    private WithMeterPatchRequestBodyTillorEm300Metadata tillorEm300Metadata;
    /**
     * The tillorHydrodigitMetadata property
     */
    private WithMeterPatchRequestBodyTillorHydrodigitMetadata tillorHydrodigitMetadata;
    /**
     * The type property
     */
    private WithMeterPatchRequestBodyType type;
    /**
     * Instantiates a new {@link WithMeterPatchRequestBody} and sets the default values.
     */
    public WithMeterPatchRequestBody() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link WithMeterPatchRequestBody}
     */
    @jakarta.annotation.Nonnull
    public static WithMeterPatchRequestBody createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new WithMeterPatchRequestBody();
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
     * Gets the customFields property value. The customFields property
     * @return a {@link WithMeterPatchRequestBodyCustomFields}
     */
    @jakarta.annotation.Nullable
    public WithMeterPatchRequestBodyCustomFields getCustomFields() {
        return this.customFields;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(9);
        deserializerMap.put("customFields", (n) -> { this.setCustomFields(n.getObjectValue(WithMeterPatchRequestBodyCustomFields::createFromDiscriminatorValue)); });
        deserializerMap.put("icyMetadata", (n) -> { this.setIcyMetadata(n.getObjectValue(WithMeterPatchRequestBodyIcyMetadata::createFromDiscriminatorValue)); });
        deserializerMap.put("meterCabinetId", (n) -> { this.setMeterCabinetId(n.getObjectValue(WithMeterPatchRequestBodyMeterCabinetId::createFromDiscriminatorValue)); });
        deserializerMap.put("name", (n) -> { this.setName(n.getStringValue()); });
        deserializerMap.put("provider", (n) -> { this.setProvider(n.getEnumValue(WithMeterPatchRequestBodyProvider::forValue)); });
        deserializerMap.put("serial", (n) -> { this.setSerial(n.getStringValue()); });
        deserializerMap.put("tillorEm300Metadata", (n) -> { this.setTillorEm300Metadata(n.getObjectValue(WithMeterPatchRequestBodyTillorEm300Metadata::createFromDiscriminatorValue)); });
        deserializerMap.put("tillorHydrodigitMetadata", (n) -> { this.setTillorHydrodigitMetadata(n.getObjectValue(WithMeterPatchRequestBodyTillorHydrodigitMetadata::createFromDiscriminatorValue)); });
        deserializerMap.put("type", (n) -> { this.setType(n.getEnumValue(WithMeterPatchRequestBodyType::forValue)); });
        return deserializerMap;
    }
    /**
     * Gets the icyMetadata property value. The icyMetadata property
     * @return a {@link WithMeterPatchRequestBodyIcyMetadata}
     */
    @jakarta.annotation.Nullable
    public WithMeterPatchRequestBodyIcyMetadata getIcyMetadata() {
        return this.icyMetadata;
    }
    /**
     * Gets the meterCabinetId property value. The meterCabinetId property
     * @return a {@link WithMeterPatchRequestBodyMeterCabinetId}
     */
    @jakarta.annotation.Nullable
    public WithMeterPatchRequestBodyMeterCabinetId getMeterCabinetId() {
        return this.meterCabinetId;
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
     * Gets the provider property value. The provider property
     * @return a {@link WithMeterPatchRequestBodyProvider}
     */
    @jakarta.annotation.Nullable
    public WithMeterPatchRequestBodyProvider getProvider() {
        return this.provider;
    }
    /**
     * Gets the serial property value. The serial property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getSerial() {
        return this.serial;
    }
    /**
     * Gets the tillorEm300Metadata property value. The tillorEm300Metadata property
     * @return a {@link WithMeterPatchRequestBodyTillorEm300Metadata}
     */
    @jakarta.annotation.Nullable
    public WithMeterPatchRequestBodyTillorEm300Metadata getTillorEm300Metadata() {
        return this.tillorEm300Metadata;
    }
    /**
     * Gets the tillorHydrodigitMetadata property value. The tillorHydrodigitMetadata property
     * @return a {@link WithMeterPatchRequestBodyTillorHydrodigitMetadata}
     */
    @jakarta.annotation.Nullable
    public WithMeterPatchRequestBodyTillorHydrodigitMetadata getTillorHydrodigitMetadata() {
        return this.tillorHydrodigitMetadata;
    }
    /**
     * Gets the type property value. The type property
     * @return a {@link WithMeterPatchRequestBodyType}
     */
    @jakarta.annotation.Nullable
    public WithMeterPatchRequestBodyType getType() {
        return this.type;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("customFields", this.getCustomFields());
        writer.writeObjectValue("icyMetadata", this.getIcyMetadata());
        writer.writeObjectValue("meterCabinetId", this.getMeterCabinetId());
        writer.writeStringValue("name", this.getName());
        writer.writeEnumValue("provider", this.getProvider());
        writer.writeStringValue("serial", this.getSerial());
        writer.writeObjectValue("tillorEm300Metadata", this.getTillorEm300Metadata());
        writer.writeObjectValue("tillorHydrodigitMetadata", this.getTillorHydrodigitMetadata());
        writer.writeEnumValue("type", this.getType());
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
     * Sets the customFields property value. The customFields property
     * @param value Value to set for the customFields property.
     */
    public void setCustomFields(@jakarta.annotation.Nullable final WithMeterPatchRequestBodyCustomFields value) {
        this.customFields = value;
    }
    /**
     * Sets the icyMetadata property value. The icyMetadata property
     * @param value Value to set for the icyMetadata property.
     */
    public void setIcyMetadata(@jakarta.annotation.Nullable final WithMeterPatchRequestBodyIcyMetadata value) {
        this.icyMetadata = value;
    }
    /**
     * Sets the meterCabinetId property value. The meterCabinetId property
     * @param value Value to set for the meterCabinetId property.
     */
    public void setMeterCabinetId(@jakarta.annotation.Nullable final WithMeterPatchRequestBodyMeterCabinetId value) {
        this.meterCabinetId = value;
    }
    /**
     * Sets the name property value. The name property
     * @param value Value to set for the name property.
     */
    public void setName(@jakarta.annotation.Nullable final String value) {
        this.name = value;
    }
    /**
     * Sets the provider property value. The provider property
     * @param value Value to set for the provider property.
     */
    public void setProvider(@jakarta.annotation.Nullable final WithMeterPatchRequestBodyProvider value) {
        this.provider = value;
    }
    /**
     * Sets the serial property value. The serial property
     * @param value Value to set for the serial property.
     */
    public void setSerial(@jakarta.annotation.Nullable final String value) {
        this.serial = value;
    }
    /**
     * Sets the tillorEm300Metadata property value. The tillorEm300Metadata property
     * @param value Value to set for the tillorEm300Metadata property.
     */
    public void setTillorEm300Metadata(@jakarta.annotation.Nullable final WithMeterPatchRequestBodyTillorEm300Metadata value) {
        this.tillorEm300Metadata = value;
    }
    /**
     * Sets the tillorHydrodigitMetadata property value. The tillorHydrodigitMetadata property
     * @param value Value to set for the tillorHydrodigitMetadata property.
     */
    public void setTillorHydrodigitMetadata(@jakarta.annotation.Nullable final WithMeterPatchRequestBodyTillorHydrodigitMetadata value) {
        this.tillorHydrodigitMetadata = value;
    }
    /**
     * Sets the type property value. The type property
     * @param value Value to set for the type property.
     */
    public void setType(@jakarta.annotation.Nullable final WithMeterPatchRequestBodyType value) {
        this.type = value;
    }
    /**
     * Composed type wrapper for classes {@link String}, {@link WithMeterPatchRequestBodyMeterCabinetIdMember1}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class WithMeterPatchRequestBodyMeterCabinetId implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Composed type representation for type {@link WithMeterPatchRequestBodyMeterCabinetIdMember1}
         */
        private WithMeterPatchRequestBodyMeterCabinetIdMember1 withMeterPatchRequestBodyMeterCabinetIdMember1;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link WithMeterPatchRequestBodyMeterCabinetId}
         */
        @jakarta.annotation.Nonnull
        public static WithMeterPatchRequestBodyMeterCabinetId createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final WithMeterPatchRequestBodyMeterCabinetId result = new WithMeterPatchRequestBodyMeterCabinetId();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setWithMeterPatchRequestBodyMeterCabinetIdMember1(new WithMeterPatchRequestBodyMeterCabinetIdMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getWithMeterPatchRequestBodyMeterCabinetIdMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getWithMeterPatchRequestBodyMeterCabinetIdMember1());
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
         * Gets the WithMeterPatchRequestBody_meterCabinetIdMember1 property value. Composed type representation for type {@link WithMeterPatchRequestBodyMeterCabinetIdMember1}
         * @return a {@link WithMeterPatchRequestBodyMeterCabinetIdMember1}
         */
        @jakarta.annotation.Nullable
        public WithMeterPatchRequestBodyMeterCabinetIdMember1 getWithMeterPatchRequestBodyMeterCabinetIdMember1() {
            return this.withMeterPatchRequestBodyMeterCabinetIdMember1;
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
                writer.writeObjectValue(null, this.getWithMeterPatchRequestBodyMeterCabinetIdMember1());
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
         * Sets the WithMeterPatchRequestBody_meterCabinetIdMember1 property value. Composed type representation for type {@link WithMeterPatchRequestBodyMeterCabinetIdMember1}
         * @param value Value to set for the WithMeterPatchRequestBody_meterCabinetIdMember1 property.
         */
        public void setWithMeterPatchRequestBodyMeterCabinetIdMember1(@jakarta.annotation.Nullable final WithMeterPatchRequestBodyMeterCabinetIdMember1 value) {
            this.withMeterPatchRequestBodyMeterCabinetIdMember1 = value;
        }
    }
}
