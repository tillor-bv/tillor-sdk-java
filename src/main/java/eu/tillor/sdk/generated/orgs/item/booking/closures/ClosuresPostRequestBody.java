package eu.tillor.sdk.generated.orgs.item.booking.closures;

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
public class ClosuresPostRequestBody implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The endDate property
     */
    private String endDate;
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
    private ClosuresPostRequestBodyTerrainTypeId terrainTypeId;
    /**
     * Instantiates a new {@link ClosuresPostRequestBody} and sets the default values.
     */
    public ClosuresPostRequestBody() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link ClosuresPostRequestBody}
     */
    @jakarta.annotation.Nonnull
    public static ClosuresPostRequestBody createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new ClosuresPostRequestBody();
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(4);
        deserializerMap.put("endDate", (n) -> { this.setEndDate(n.getStringValue()); });
        deserializerMap.put("name", (n) -> { this.setName(n.getStringValue()); });
        deserializerMap.put("startDate", (n) -> { this.setStartDate(n.getStringValue()); });
        deserializerMap.put("terrainTypeId", (n) -> { this.setTerrainTypeId(n.getObjectValue(ClosuresPostRequestBodyTerrainTypeId::createFromDiscriminatorValue)); });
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
     * Gets the startDate property value. The startDate property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getStartDate() {
        return this.startDate;
    }
    /**
     * Gets the terrainTypeId property value. The terrainTypeId property
     * @return a {@link ClosuresPostRequestBodyTerrainTypeId}
     */
    @jakarta.annotation.Nullable
    public ClosuresPostRequestBodyTerrainTypeId getTerrainTypeId() {
        return this.terrainTypeId;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("endDate", this.getEndDate());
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
    public void setTerrainTypeId(@jakarta.annotation.Nullable final ClosuresPostRequestBodyTerrainTypeId value) {
        this.terrainTypeId = value;
    }
    /**
     * Composed type wrapper for classes {@link ClosuresPostRequestBodyTerrainTypeIdMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class ClosuresPostRequestBodyTerrainTypeId implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link ClosuresPostRequestBodyTerrainTypeIdMember1}
         */
        private ClosuresPostRequestBodyTerrainTypeIdMember1 closuresPostRequestBodyTerrainTypeIdMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link ClosuresPostRequestBodyTerrainTypeId}
         */
        @jakarta.annotation.Nonnull
        public static ClosuresPostRequestBodyTerrainTypeId createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final ClosuresPostRequestBodyTerrainTypeId result = new ClosuresPostRequestBodyTerrainTypeId();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setClosuresPostRequestBodyTerrainTypeIdMember1(new ClosuresPostRequestBodyTerrainTypeIdMember1());
            }
            return result;
        }
        /**
         * Gets the closuresPostRequestBody_terrainTypeIdMember1 property value. Composed type representation for type {@link ClosuresPostRequestBodyTerrainTypeIdMember1}
         * @return a {@link ClosuresPostRequestBodyTerrainTypeIdMember1}
         */
        @jakarta.annotation.Nullable
        public ClosuresPostRequestBodyTerrainTypeIdMember1 getClosuresPostRequestBodyTerrainTypeIdMember1() {
            return this.closuresPostRequestBodyTerrainTypeIdMember1;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getClosuresPostRequestBodyTerrainTypeIdMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getClosuresPostRequestBodyTerrainTypeIdMember1());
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
                writer.writeObjectValue(null, this.getClosuresPostRequestBodyTerrainTypeIdMember1());
            }
        }
        /**
         * Sets the closuresPostRequestBody_terrainTypeIdMember1 property value. Composed type representation for type {@link ClosuresPostRequestBodyTerrainTypeIdMember1}
         * @param value Value to set for the closuresPostRequestBody_terrainTypeIdMember1 property.
         */
        public void setClosuresPostRequestBodyTerrainTypeIdMember1(@jakarta.annotation.Nullable final ClosuresPostRequestBodyTerrainTypeIdMember1 value) {
            this.closuresPostRequestBodyTerrainTypeIdMember1 = value;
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
