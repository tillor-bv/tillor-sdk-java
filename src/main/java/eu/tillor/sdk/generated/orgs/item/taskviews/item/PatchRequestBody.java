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
public class PatchRequestBody implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The color property
     */
    private PatchRequestBodyColor color;
    /**
     * The definition property
     */
    private PatchRequestBodyDefinition definition;
    /**
     * The description property
     */
    private PatchRequestBodyDescription description;
    /**
     * The icon property
     */
    private PatchRequestBodyIcon icon;
    /**
     * The kind property
     */
    private PatchRequestBodyKind kind;
    /**
     * The name property
     */
    private String name;
    /**
     * The scope property
     */
    private PatchRequestBodyScope scope;
    /**
     * The sharedWithGroupIds property
     */
    private java.util.List<String> sharedWithGroupIds;
    /**
     * The sharedWithIds property
     */
    private java.util.List<String> sharedWithIds;
    /**
     * Instantiates a new {@link PatchRequestBody} and sets the default values.
     */
    public PatchRequestBody() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link PatchRequestBody}
     */
    @jakarta.annotation.Nonnull
    public static PatchRequestBody createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new PatchRequestBody();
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
     * @return a {@link PatchRequestBodyColor}
     */
    @jakarta.annotation.Nullable
    public PatchRequestBodyColor getColor() {
        return this.color;
    }
    /**
     * Gets the definition property value. The definition property
     * @return a {@link PatchRequestBodyDefinition}
     */
    @jakarta.annotation.Nullable
    public PatchRequestBodyDefinition getDefinition() {
        return this.definition;
    }
    /**
     * Gets the description property value. The description property
     * @return a {@link PatchRequestBodyDescription}
     */
    @jakarta.annotation.Nullable
    public PatchRequestBodyDescription getDescription() {
        return this.description;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(9);
        deserializerMap.put("color", (n) -> { this.setColor(n.getObjectValue(PatchRequestBodyColor::createFromDiscriminatorValue)); });
        deserializerMap.put("definition", (n) -> { this.setDefinition(n.getObjectValue(PatchRequestBodyDefinition::createFromDiscriminatorValue)); });
        deserializerMap.put("description", (n) -> { this.setDescription(n.getObjectValue(PatchRequestBodyDescription::createFromDiscriminatorValue)); });
        deserializerMap.put("icon", (n) -> { this.setIcon(n.getObjectValue(PatchRequestBodyIcon::createFromDiscriminatorValue)); });
        deserializerMap.put("kind", (n) -> { this.setKind(n.getEnumValue(PatchRequestBodyKind::forValue)); });
        deserializerMap.put("name", (n) -> { this.setName(n.getStringValue()); });
        deserializerMap.put("scope", (n) -> { this.setScope(n.getEnumValue(PatchRequestBodyScope::forValue)); });
        deserializerMap.put("sharedWithGroupIds", (n) -> { this.setSharedWithGroupIds(n.getCollectionOfPrimitiveValues(String.class)); });
        deserializerMap.put("sharedWithIds", (n) -> { this.setSharedWithIds(n.getCollectionOfPrimitiveValues(String.class)); });
        return deserializerMap;
    }
    /**
     * Gets the icon property value. The icon property
     * @return a {@link PatchRequestBodyIcon}
     */
    @jakarta.annotation.Nullable
    public PatchRequestBodyIcon getIcon() {
        return this.icon;
    }
    /**
     * Gets the kind property value. The kind property
     * @return a {@link PatchRequestBodyKind}
     */
    @jakarta.annotation.Nullable
    public PatchRequestBodyKind getKind() {
        return this.kind;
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
     * Gets the scope property value. The scope property
     * @return a {@link PatchRequestBodyScope}
     */
    @jakarta.annotation.Nullable
    public PatchRequestBodyScope getScope() {
        return this.scope;
    }
    /**
     * Gets the sharedWithGroupIds property value. The sharedWithGroupIds property
     * @return a {@link java.util.List<String>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<String> getSharedWithGroupIds() {
        return this.sharedWithGroupIds;
    }
    /**
     * Gets the sharedWithIds property value. The sharedWithIds property
     * @return a {@link java.util.List<String>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<String> getSharedWithIds() {
        return this.sharedWithIds;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("color", this.getColor());
        writer.writeObjectValue("definition", this.getDefinition());
        writer.writeObjectValue("description", this.getDescription());
        writer.writeObjectValue("icon", this.getIcon());
        writer.writeEnumValue("kind", this.getKind());
        writer.writeStringValue("name", this.getName());
        writer.writeEnumValue("scope", this.getScope());
        writer.writeCollectionOfPrimitiveValues("sharedWithGroupIds", this.getSharedWithGroupIds());
        writer.writeCollectionOfPrimitiveValues("sharedWithIds", this.getSharedWithIds());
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
    public void setColor(@jakarta.annotation.Nullable final PatchRequestBodyColor value) {
        this.color = value;
    }
    /**
     * Sets the definition property value. The definition property
     * @param value Value to set for the definition property.
     */
    public void setDefinition(@jakarta.annotation.Nullable final PatchRequestBodyDefinition value) {
        this.definition = value;
    }
    /**
     * Sets the description property value. The description property
     * @param value Value to set for the description property.
     */
    public void setDescription(@jakarta.annotation.Nullable final PatchRequestBodyDescription value) {
        this.description = value;
    }
    /**
     * Sets the icon property value. The icon property
     * @param value Value to set for the icon property.
     */
    public void setIcon(@jakarta.annotation.Nullable final PatchRequestBodyIcon value) {
        this.icon = value;
    }
    /**
     * Sets the kind property value. The kind property
     * @param value Value to set for the kind property.
     */
    public void setKind(@jakarta.annotation.Nullable final PatchRequestBodyKind value) {
        this.kind = value;
    }
    /**
     * Sets the name property value. The name property
     * @param value Value to set for the name property.
     */
    public void setName(@jakarta.annotation.Nullable final String value) {
        this.name = value;
    }
    /**
     * Sets the scope property value. The scope property
     * @param value Value to set for the scope property.
     */
    public void setScope(@jakarta.annotation.Nullable final PatchRequestBodyScope value) {
        this.scope = value;
    }
    /**
     * Sets the sharedWithGroupIds property value. The sharedWithGroupIds property
     * @param value Value to set for the sharedWithGroupIds property.
     */
    public void setSharedWithGroupIds(@jakarta.annotation.Nullable final java.util.List<String> value) {
        this.sharedWithGroupIds = value;
    }
    /**
     * Sets the sharedWithIds property value. The sharedWithIds property
     * @param value Value to set for the sharedWithIds property.
     */
    public void setSharedWithIds(@jakarta.annotation.Nullable final java.util.List<String> value) {
        this.sharedWithIds = value;
    }
    /**
     * Composed type wrapper for classes {@link PatchRequestBodyColorMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class PatchRequestBodyColor implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link PatchRequestBodyColorMember1}
         */
        private PatchRequestBodyColorMember1 patchRequestBodyColorMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link PatchRequestBodyColor}
         */
        @jakarta.annotation.Nonnull
        public static PatchRequestBodyColor createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final PatchRequestBodyColor result = new PatchRequestBodyColor();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setPatchRequestBodyColorMember1(new PatchRequestBodyColorMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getPatchRequestBodyColorMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getPatchRequestBodyColorMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the PatchRequestBody_colorMember1 property value. Composed type representation for type {@link PatchRequestBodyColorMember1}
         * @return a {@link PatchRequestBodyColorMember1}
         */
        @jakarta.annotation.Nullable
        public PatchRequestBodyColorMember1 getPatchRequestBodyColorMember1() {
            return this.patchRequestBodyColorMember1;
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
                writer.writeObjectValue(null, this.getPatchRequestBodyColorMember1());
            }
        }
        /**
         * Sets the PatchRequestBody_colorMember1 property value. Composed type representation for type {@link PatchRequestBodyColorMember1}
         * @param value Value to set for the PatchRequestBody_colorMember1 property.
         */
        public void setPatchRequestBodyColorMember1(@jakarta.annotation.Nullable final PatchRequestBodyColorMember1 value) {
            this.patchRequestBodyColorMember1 = value;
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
     * Composed type wrapper for classes {@link PatchRequestBodyDescriptionMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class PatchRequestBodyDescription implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link PatchRequestBodyDescriptionMember1}
         */
        private PatchRequestBodyDescriptionMember1 patchRequestBodyDescriptionMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link PatchRequestBodyDescription}
         */
        @jakarta.annotation.Nonnull
        public static PatchRequestBodyDescription createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final PatchRequestBodyDescription result = new PatchRequestBodyDescription();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setPatchRequestBodyDescriptionMember1(new PatchRequestBodyDescriptionMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getPatchRequestBodyDescriptionMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getPatchRequestBodyDescriptionMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the PatchRequestBody_descriptionMember1 property value. Composed type representation for type {@link PatchRequestBodyDescriptionMember1}
         * @return a {@link PatchRequestBodyDescriptionMember1}
         */
        @jakarta.annotation.Nullable
        public PatchRequestBodyDescriptionMember1 getPatchRequestBodyDescriptionMember1() {
            return this.patchRequestBodyDescriptionMember1;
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
                writer.writeObjectValue(null, this.getPatchRequestBodyDescriptionMember1());
            }
        }
        /**
         * Sets the PatchRequestBody_descriptionMember1 property value. Composed type representation for type {@link PatchRequestBodyDescriptionMember1}
         * @param value Value to set for the PatchRequestBody_descriptionMember1 property.
         */
        public void setPatchRequestBodyDescriptionMember1(@jakarta.annotation.Nullable final PatchRequestBodyDescriptionMember1 value) {
            this.patchRequestBodyDescriptionMember1 = value;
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
     * Composed type wrapper for classes {@link PatchRequestBodyIconMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class PatchRequestBodyIcon implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link PatchRequestBodyIconMember1}
         */
        private PatchRequestBodyIconMember1 patchRequestBodyIconMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link PatchRequestBodyIcon}
         */
        @jakarta.annotation.Nonnull
        public static PatchRequestBodyIcon createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final PatchRequestBodyIcon result = new PatchRequestBodyIcon();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setPatchRequestBodyIconMember1(new PatchRequestBodyIconMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getPatchRequestBodyIconMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getPatchRequestBodyIconMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the PatchRequestBody_iconMember1 property value. Composed type representation for type {@link PatchRequestBodyIconMember1}
         * @return a {@link PatchRequestBodyIconMember1}
         */
        @jakarta.annotation.Nullable
        public PatchRequestBodyIconMember1 getPatchRequestBodyIconMember1() {
            return this.patchRequestBodyIconMember1;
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
                writer.writeObjectValue(null, this.getPatchRequestBodyIconMember1());
            }
        }
        /**
         * Sets the PatchRequestBody_iconMember1 property value. Composed type representation for type {@link PatchRequestBodyIconMember1}
         * @param value Value to set for the PatchRequestBody_iconMember1 property.
         */
        public void setPatchRequestBodyIconMember1(@jakarta.annotation.Nullable final PatchRequestBodyIconMember1 value) {
            this.patchRequestBodyIconMember1 = value;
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
