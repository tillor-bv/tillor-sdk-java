package eu.tillor.sdk.generated.orgs.item.booking.catalog;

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
public class CatalogGetResponseClosures implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The endDate property
     */
    private String endDate;
    /**
     * The id property
     */
    private String id;
    /**
     * The name property
     */
    private String name;
    /**
     * The startDate property
     */
    private String startDate;
    /**
     * The terrainTypeId property
     */
    private CatalogGetResponseClosuresTerrainTypeId terrainTypeId;
    /**
     * Instantiates a new {@link CatalogGetResponseClosures} and sets the default values.
     */
    public CatalogGetResponseClosures() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CatalogGetResponseClosures}
     */
    @jakarta.annotation.Nonnull
    public static CatalogGetResponseClosures createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CatalogGetResponseClosures();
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
     * Gets the endDate property value. The endDate property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getEndDate() {
        return this.endDate;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(5);
        deserializerMap.put("endDate", (n) -> { this.setEndDate(n.getStringValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("name", (n) -> { this.setName(n.getStringValue()); });
        deserializerMap.put("startDate", (n) -> { this.setStartDate(n.getStringValue()); });
        deserializerMap.put("terrainTypeId", (n) -> { this.setTerrainTypeId(n.getObjectValue(CatalogGetResponseClosuresTerrainTypeId::createFromDiscriminatorValue)); });
        return deserializerMap;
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
     * Gets the name property value. The name property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getName() {
        return this.name;
    }
    /**
     * Gets the startDate property value. The startDate property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getStartDate() {
        return this.startDate;
    }
    /**
     * Gets the terrainTypeId property value. The terrainTypeId property
     * @return a {@link CatalogGetResponseClosuresTerrainTypeId}
     */
    @jakarta.annotation.Nullable
    public CatalogGetResponseClosuresTerrainTypeId getTerrainTypeId() {
        return this.terrainTypeId;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("endDate", this.getEndDate());
        writer.writeStringValue("id", this.getId());
        writer.writeStringValue("name", this.getName());
        writer.writeStringValue("startDate", this.getStartDate());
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
     * Sets the endDate property value. The endDate property
     * @param value Value to set for the endDate property.
     */
    public void setEndDate(@jakarta.annotation.Nullable final String value) {
        this.endDate = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the name property value. The name property
     * @param value Value to set for the name property.
     */
    public void setName(@jakarta.annotation.Nullable final String value) {
        this.name = value;
    }
    /**
     * Sets the startDate property value. The startDate property
     * @param value Value to set for the startDate property.
     */
    public void setStartDate(@jakarta.annotation.Nullable final String value) {
        this.startDate = value;
    }
    /**
     * Sets the terrainTypeId property value. The terrainTypeId property
     * @param value Value to set for the terrainTypeId property.
     */
    public void setTerrainTypeId(@jakarta.annotation.Nullable final CatalogGetResponseClosuresTerrainTypeId value) {
        this.terrainTypeId = value;
    }
    /**
     * Composed type wrapper for classes {@link CatalogGetResponseClosuresTerrainTypeIdMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class CatalogGetResponseClosuresTerrainTypeId implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link CatalogGetResponseClosuresTerrainTypeIdMember1}
         */
        private CatalogGetResponseClosuresTerrainTypeIdMember1 catalogGetResponseClosuresTerrainTypeIdMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link CatalogGetResponseClosuresTerrainTypeId}
         */
        @jakarta.annotation.Nonnull
        public static CatalogGetResponseClosuresTerrainTypeId createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final CatalogGetResponseClosuresTerrainTypeId result = new CatalogGetResponseClosuresTerrainTypeId();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setCatalogGetResponseClosuresTerrainTypeIdMember1(new CatalogGetResponseClosuresTerrainTypeIdMember1());
            }
            return result;
        }
        /**
         * Gets the catalogGetResponse_closures_terrainTypeIdMember1 property value. Composed type representation for type {@link CatalogGetResponseClosuresTerrainTypeIdMember1}
         * @return a {@link CatalogGetResponseClosuresTerrainTypeIdMember1}
         */
        @jakarta.annotation.Nullable
        public CatalogGetResponseClosuresTerrainTypeIdMember1 getCatalogGetResponseClosuresTerrainTypeIdMember1() {
            return this.catalogGetResponseClosuresTerrainTypeIdMember1;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getCatalogGetResponseClosuresTerrainTypeIdMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getCatalogGetResponseClosuresTerrainTypeIdMember1());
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
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            if (this.getString() != null) {
                writer.writeStringValue(null, this.getString());
            } else {
                writer.writeObjectValue(null, this.getCatalogGetResponseClosuresTerrainTypeIdMember1());
            }
        }
        /**
         * Sets the catalogGetResponse_closures_terrainTypeIdMember1 property value. Composed type representation for type {@link CatalogGetResponseClosuresTerrainTypeIdMember1}
         * @param value Value to set for the catalogGetResponse_closures_terrainTypeIdMember1 property.
         */
        public void setCatalogGetResponseClosuresTerrainTypeIdMember1(@jakarta.annotation.Nullable final CatalogGetResponseClosuresTerrainTypeIdMember1 value) {
            this.catalogGetResponseClosuresTerrainTypeIdMember1 = value;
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
