package eu.tillor.sdk.generated.orgs.item.taskviews.item;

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
public class PatchRequestBodyDefinitionLanes implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The color property
     */
    private PatchRequestBodyDefinitionLanesColor color;
    /**
     * The id property
     */
    private String id;
    /**
     * The name property
     */
    private String name;
    /**
     * Instantiates a new {@link PatchRequestBodyDefinitionLanes} and sets the default values.
     */
    public PatchRequestBodyDefinitionLanes() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link PatchRequestBodyDefinitionLanes}
     */
    @jakarta.annotation.Nonnull
    public static PatchRequestBodyDefinitionLanes createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new PatchRequestBodyDefinitionLanes();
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
     * @return a {@link PatchRequestBodyDefinitionLanesColor}
     */
    @jakarta.annotation.Nullable
    public PatchRequestBodyDefinitionLanesColor getColor() {
        return this.color;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(3);
        deserializerMap.put("color", (n) -> { this.setColor(n.getObjectValue(PatchRequestBodyDefinitionLanesColor::createFromDiscriminatorValue)); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("name", (n) -> { this.setName(n.getStringValue()); });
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
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("color", this.getColor());
        writer.writeStringValue("id", this.getId());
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
    public void setColor(@jakarta.annotation.Nullable final PatchRequestBodyDefinitionLanesColor value) {
        this.color = value;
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
     * Composed type wrapper for classes {@link PatchRequestBodyDefinitionLanesColorMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class PatchRequestBodyDefinitionLanesColor implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link PatchRequestBodyDefinitionLanesColorMember1}
         */
        private PatchRequestBodyDefinitionLanesColorMember1 patchRequestBodyDefinitionLanesColorMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link PatchRequestBodyDefinitionLanesColor}
         */
        @jakarta.annotation.Nonnull
        public static PatchRequestBodyDefinitionLanesColor createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final PatchRequestBodyDefinitionLanesColor result = new PatchRequestBodyDefinitionLanesColor();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setPatchRequestBodyDefinitionLanesColorMember1(new PatchRequestBodyDefinitionLanesColorMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getPatchRequestBodyDefinitionLanesColorMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getPatchRequestBodyDefinitionLanesColorMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the PatchRequestBody_definition_lanes_colorMember1 property value. Composed type representation for type {@link PatchRequestBodyDefinitionLanesColorMember1}
         * @return a {@link PatchRequestBodyDefinitionLanesColorMember1}
         */
        @jakarta.annotation.Nullable
        public PatchRequestBodyDefinitionLanesColorMember1 getPatchRequestBodyDefinitionLanesColorMember1() {
            return this.patchRequestBodyDefinitionLanesColorMember1;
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
                writer.writeObjectValue(null, this.getPatchRequestBodyDefinitionLanesColorMember1());
            }
        }
        /**
         * Sets the PatchRequestBody_definition_lanes_colorMember1 property value. Composed type representation for type {@link PatchRequestBodyDefinitionLanesColorMember1}
         * @param value Value to set for the PatchRequestBody_definition_lanes_colorMember1 property.
         */
        public void setPatchRequestBodyDefinitionLanesColorMember1(@jakarta.annotation.Nullable final PatchRequestBodyDefinitionLanesColorMember1 value) {
            this.patchRequestBodyDefinitionLanesColorMember1 = value;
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
