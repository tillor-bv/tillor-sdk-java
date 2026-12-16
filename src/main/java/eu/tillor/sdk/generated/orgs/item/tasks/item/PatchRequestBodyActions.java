package eu.tillor.sdk.generated.orgs.item.tasks.item;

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
public class PatchRequestBodyActions implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The automationId property
     */
    private PatchRequestBodyActionsAutomationId automationId;
    /**
     * The color property
     */
    private PatchRequestBodyActionsColor color;
    /**
     * The confirmDescription property
     */
    private PatchRequestBodyActionsConfirmDescription confirmDescription;
    /**
     * The confirmLevel property
     */
    private PatchRequestBodyActionsConfirmLevel confirmLevel;
    /**
     * The confirmTitle property
     */
    private PatchRequestBodyActionsConfirmTitle confirmTitle;
    /**
     * The icon property
     */
    private PatchRequestBodyActionsIcon icon;
    /**
     * The id property
     */
    private String id;
    /**
     * The key property
     */
    private PatchRequestBodyActionsKey key;
    /**
     * The label property
     */
    private String label;
    /**
     * The requiresConfirmation property
     */
    private Boolean requiresConfirmation;
    /**
     * The requiresNote property
     */
    private Boolean requiresNote;
    /**
     * The tone property
     */
    private PatchRequestBodyActionsTone tone;
    /**
     * Instantiates a new {@link PatchRequestBodyActions} and sets the default values.
     */
    public PatchRequestBodyActions() {
        this.setAdditionalData(new HashMap<>());
        this.setRequiresConfirmation(false);
        this.setRequiresNote(false);
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link PatchRequestBodyActions}
     */
    @jakarta.annotation.Nonnull
    public static PatchRequestBodyActions createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new PatchRequestBodyActions();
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
     * Gets the automationId property value. The automationId property
     * @return a {@link PatchRequestBodyActionsAutomationId}
     */
    @jakarta.annotation.Nullable
    public PatchRequestBodyActionsAutomationId getAutomationId() {
        return this.automationId;
    }
    /**
     * Gets the color property value. The color property
     * @return a {@link PatchRequestBodyActionsColor}
     */
    @jakarta.annotation.Nullable
    public PatchRequestBodyActionsColor getColor() {
        return this.color;
    }
    /**
     * Gets the confirmDescription property value. The confirmDescription property
     * @return a {@link PatchRequestBodyActionsConfirmDescription}
     */
    @jakarta.annotation.Nullable
    public PatchRequestBodyActionsConfirmDescription getConfirmDescription() {
        return this.confirmDescription;
    }
    /**
     * Gets the confirmLevel property value. The confirmLevel property
     * @return a {@link PatchRequestBodyActionsConfirmLevel}
     */
    @jakarta.annotation.Nullable
    public PatchRequestBodyActionsConfirmLevel getConfirmLevel() {
        return this.confirmLevel;
    }
    /**
     * Gets the confirmTitle property value. The confirmTitle property
     * @return a {@link PatchRequestBodyActionsConfirmTitle}
     */
    @jakarta.annotation.Nullable
    public PatchRequestBodyActionsConfirmTitle getConfirmTitle() {
        return this.confirmTitle;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(12);
        deserializerMap.put("automationId", (n) -> { this.setAutomationId(n.getObjectValue(PatchRequestBodyActionsAutomationId::createFromDiscriminatorValue)); });
        deserializerMap.put("color", (n) -> { this.setColor(n.getEnumValue(PatchRequestBodyActionsColor::forValue)); });
        deserializerMap.put("confirmDescription", (n) -> { this.setConfirmDescription(n.getObjectValue(PatchRequestBodyActionsConfirmDescription::createFromDiscriminatorValue)); });
        deserializerMap.put("confirmLevel", (n) -> { this.setConfirmLevel(n.getObjectValue(PatchRequestBodyActionsConfirmLevel::createFromDiscriminatorValue)); });
        deserializerMap.put("confirmTitle", (n) -> { this.setConfirmTitle(n.getObjectValue(PatchRequestBodyActionsConfirmTitle::createFromDiscriminatorValue)); });
        deserializerMap.put("icon", (n) -> { this.setIcon(n.getObjectValue(PatchRequestBodyActionsIcon::createFromDiscriminatorValue)); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("key", (n) -> { this.setKey(n.getObjectValue(PatchRequestBodyActionsKey::createFromDiscriminatorValue)); });
        deserializerMap.put("label", (n) -> { this.setLabel(n.getStringValue()); });
        deserializerMap.put("requiresConfirmation", (n) -> { this.setRequiresConfirmation(n.getBooleanValue()); });
        deserializerMap.put("requiresNote", (n) -> { this.setRequiresNote(n.getBooleanValue()); });
        deserializerMap.put("tone", (n) -> { this.setTone(n.getEnumValue(PatchRequestBodyActionsTone::forValue)); });
        return deserializerMap;
    }
    /**
     * Gets the icon property value. The icon property
     * @return a {@link PatchRequestBodyActionsIcon}
     */
    @jakarta.annotation.Nullable
    public PatchRequestBodyActionsIcon getIcon() {
        return this.icon;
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
     * Gets the key property value. The key property
     * @return a {@link PatchRequestBodyActionsKey}
     */
    @jakarta.annotation.Nullable
    public PatchRequestBodyActionsKey getKey() {
        return this.key;
    }
    /**
     * Gets the label property value. The label property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getLabel() {
        return this.label;
    }
    /**
     * Gets the requiresConfirmation property value. The requiresConfirmation property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getRequiresConfirmation() {
        return this.requiresConfirmation;
    }
    /**
     * Gets the requiresNote property value. The requiresNote property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getRequiresNote() {
        return this.requiresNote;
    }
    /**
     * Gets the tone property value. The tone property
     * @return a {@link PatchRequestBodyActionsTone}
     */
    @jakarta.annotation.Nullable
    public PatchRequestBodyActionsTone getTone() {
        return this.tone;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("automationId", this.getAutomationId());
        writer.writeEnumValue("color", this.getColor());
        writer.writeObjectValue("confirmDescription", this.getConfirmDescription());
        writer.writeObjectValue("confirmLevel", this.getConfirmLevel());
        writer.writeObjectValue("confirmTitle", this.getConfirmTitle());
        writer.writeObjectValue("icon", this.getIcon());
        writer.writeStringValue("id", this.getId());
        writer.writeObjectValue("key", this.getKey());
        writer.writeStringValue("label", this.getLabel());
        writer.writeBooleanValue("requiresConfirmation", this.getRequiresConfirmation());
        writer.writeBooleanValue("requiresNote", this.getRequiresNote());
        writer.writeEnumValue("tone", this.getTone());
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
     * Sets the automationId property value. The automationId property
     * @param value Value to set for the automationId property.
     */
    public void setAutomationId(@jakarta.annotation.Nullable final PatchRequestBodyActionsAutomationId value) {
        this.automationId = value;
    }
    /**
     * Sets the color property value. The color property
     * @param value Value to set for the color property.
     */
    public void setColor(@jakarta.annotation.Nullable final PatchRequestBodyActionsColor value) {
        this.color = value;
    }
    /**
     * Sets the confirmDescription property value. The confirmDescription property
     * @param value Value to set for the confirmDescription property.
     */
    public void setConfirmDescription(@jakarta.annotation.Nullable final PatchRequestBodyActionsConfirmDescription value) {
        this.confirmDescription = value;
    }
    /**
     * Sets the confirmLevel property value. The confirmLevel property
     * @param value Value to set for the confirmLevel property.
     */
    public void setConfirmLevel(@jakarta.annotation.Nullable final PatchRequestBodyActionsConfirmLevel value) {
        this.confirmLevel = value;
    }
    /**
     * Sets the confirmTitle property value. The confirmTitle property
     * @param value Value to set for the confirmTitle property.
     */
    public void setConfirmTitle(@jakarta.annotation.Nullable final PatchRequestBodyActionsConfirmTitle value) {
        this.confirmTitle = value;
    }
    /**
     * Sets the icon property value. The icon property
     * @param value Value to set for the icon property.
     */
    public void setIcon(@jakarta.annotation.Nullable final PatchRequestBodyActionsIcon value) {
        this.icon = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the key property value. The key property
     * @param value Value to set for the key property.
     */
    public void setKey(@jakarta.annotation.Nullable final PatchRequestBodyActionsKey value) {
        this.key = value;
    }
    /**
     * Sets the label property value. The label property
     * @param value Value to set for the label property.
     */
    public void setLabel(@jakarta.annotation.Nullable final String value) {
        this.label = value;
    }
    /**
     * Sets the requiresConfirmation property value. The requiresConfirmation property
     * @param value Value to set for the requiresConfirmation property.
     */
    public void setRequiresConfirmation(@jakarta.annotation.Nullable final Boolean value) {
        this.requiresConfirmation = value;
    }
    /**
     * Sets the requiresNote property value. The requiresNote property
     * @param value Value to set for the requiresNote property.
     */
    public void setRequiresNote(@jakarta.annotation.Nullable final Boolean value) {
        this.requiresNote = value;
    }
    /**
     * Sets the tone property value. The tone property
     * @param value Value to set for the tone property.
     */
    public void setTone(@jakarta.annotation.Nullable final PatchRequestBodyActionsTone value) {
        this.tone = value;
    }
    /**
     * Composed type wrapper for classes {@link PatchRequestBodyActionsAutomationIdMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class PatchRequestBodyActionsAutomationId implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link PatchRequestBodyActionsAutomationIdMember1}
         */
        private PatchRequestBodyActionsAutomationIdMember1 patchRequestBodyActionsAutomationIdMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link PatchRequestBodyActionsAutomationId}
         */
        @jakarta.annotation.Nonnull
        public static PatchRequestBodyActionsAutomationId createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final PatchRequestBodyActionsAutomationId result = new PatchRequestBodyActionsAutomationId();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setPatchRequestBodyActionsAutomationIdMember1(new PatchRequestBodyActionsAutomationIdMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getPatchRequestBodyActionsAutomationIdMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getPatchRequestBodyActionsAutomationIdMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the PatchRequestBody_actions_automationIdMember1 property value. Composed type representation for type {@link PatchRequestBodyActionsAutomationIdMember1}
         * @return a {@link PatchRequestBodyActionsAutomationIdMember1}
         */
        @jakarta.annotation.Nullable
        public PatchRequestBodyActionsAutomationIdMember1 getPatchRequestBodyActionsAutomationIdMember1() {
            return this.patchRequestBodyActionsAutomationIdMember1;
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
                writer.writeObjectValue(null, this.getPatchRequestBodyActionsAutomationIdMember1());
            }
        }
        /**
         * Sets the PatchRequestBody_actions_automationIdMember1 property value. Composed type representation for type {@link PatchRequestBodyActionsAutomationIdMember1}
         * @param value Value to set for the PatchRequestBody_actions_automationIdMember1 property.
         */
        public void setPatchRequestBodyActionsAutomationIdMember1(@jakarta.annotation.Nullable final PatchRequestBodyActionsAutomationIdMember1 value) {
            this.patchRequestBodyActionsAutomationIdMember1 = value;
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
     * Composed type wrapper for classes {@link PatchRequestBodyActionsConfirmDescriptionMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class PatchRequestBodyActionsConfirmDescription implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link PatchRequestBodyActionsConfirmDescriptionMember1}
         */
        private PatchRequestBodyActionsConfirmDescriptionMember1 patchRequestBodyActionsConfirmDescriptionMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link PatchRequestBodyActionsConfirmDescription}
         */
        @jakarta.annotation.Nonnull
        public static PatchRequestBodyActionsConfirmDescription createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final PatchRequestBodyActionsConfirmDescription result = new PatchRequestBodyActionsConfirmDescription();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setPatchRequestBodyActionsConfirmDescriptionMember1(new PatchRequestBodyActionsConfirmDescriptionMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getPatchRequestBodyActionsConfirmDescriptionMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getPatchRequestBodyActionsConfirmDescriptionMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the PatchRequestBody_actions_confirmDescriptionMember1 property value. Composed type representation for type {@link PatchRequestBodyActionsConfirmDescriptionMember1}
         * @return a {@link PatchRequestBodyActionsConfirmDescriptionMember1}
         */
        @jakarta.annotation.Nullable
        public PatchRequestBodyActionsConfirmDescriptionMember1 getPatchRequestBodyActionsConfirmDescriptionMember1() {
            return this.patchRequestBodyActionsConfirmDescriptionMember1;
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
                writer.writeObjectValue(null, this.getPatchRequestBodyActionsConfirmDescriptionMember1());
            }
        }
        /**
         * Sets the PatchRequestBody_actions_confirmDescriptionMember1 property value. Composed type representation for type {@link PatchRequestBodyActionsConfirmDescriptionMember1}
         * @param value Value to set for the PatchRequestBody_actions_confirmDescriptionMember1 property.
         */
        public void setPatchRequestBodyActionsConfirmDescriptionMember1(@jakarta.annotation.Nullable final PatchRequestBodyActionsConfirmDescriptionMember1 value) {
            this.patchRequestBodyActionsConfirmDescriptionMember1 = value;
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
     * Composed type wrapper for classes {@link PatchRequestBodyActionsConfirmLevelMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class PatchRequestBodyActionsConfirmLevel implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link PatchRequestBodyActionsConfirmLevelMember1}
         */
        private PatchRequestBodyActionsConfirmLevelMember1 patchRequestBodyActionsConfirmLevelMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link PatchRequestBodyActionsConfirmLevel}
         */
        @jakarta.annotation.Nonnull
        public static PatchRequestBodyActionsConfirmLevel createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final PatchRequestBodyActionsConfirmLevel result = new PatchRequestBodyActionsConfirmLevel();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setPatchRequestBodyActionsConfirmLevelMember1(new PatchRequestBodyActionsConfirmLevelMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getPatchRequestBodyActionsConfirmLevelMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getPatchRequestBodyActionsConfirmLevelMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the PatchRequestBody_actions_confirmLevelMember1 property value. Composed type representation for type {@link PatchRequestBodyActionsConfirmLevelMember1}
         * @return a {@link PatchRequestBodyActionsConfirmLevelMember1}
         */
        @jakarta.annotation.Nullable
        public PatchRequestBodyActionsConfirmLevelMember1 getPatchRequestBodyActionsConfirmLevelMember1() {
            return this.patchRequestBodyActionsConfirmLevelMember1;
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
                writer.writeObjectValue(null, this.getPatchRequestBodyActionsConfirmLevelMember1());
            }
        }
        /**
         * Sets the PatchRequestBody_actions_confirmLevelMember1 property value. Composed type representation for type {@link PatchRequestBodyActionsConfirmLevelMember1}
         * @param value Value to set for the PatchRequestBody_actions_confirmLevelMember1 property.
         */
        public void setPatchRequestBodyActionsConfirmLevelMember1(@jakarta.annotation.Nullable final PatchRequestBodyActionsConfirmLevelMember1 value) {
            this.patchRequestBodyActionsConfirmLevelMember1 = value;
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
     * Composed type wrapper for classes {@link PatchRequestBodyActionsConfirmTitleMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class PatchRequestBodyActionsConfirmTitle implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link PatchRequestBodyActionsConfirmTitleMember1}
         */
        private PatchRequestBodyActionsConfirmTitleMember1 patchRequestBodyActionsConfirmTitleMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link PatchRequestBodyActionsConfirmTitle}
         */
        @jakarta.annotation.Nonnull
        public static PatchRequestBodyActionsConfirmTitle createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final PatchRequestBodyActionsConfirmTitle result = new PatchRequestBodyActionsConfirmTitle();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setPatchRequestBodyActionsConfirmTitleMember1(new PatchRequestBodyActionsConfirmTitleMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getPatchRequestBodyActionsConfirmTitleMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getPatchRequestBodyActionsConfirmTitleMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the PatchRequestBody_actions_confirmTitleMember1 property value. Composed type representation for type {@link PatchRequestBodyActionsConfirmTitleMember1}
         * @return a {@link PatchRequestBodyActionsConfirmTitleMember1}
         */
        @jakarta.annotation.Nullable
        public PatchRequestBodyActionsConfirmTitleMember1 getPatchRequestBodyActionsConfirmTitleMember1() {
            return this.patchRequestBodyActionsConfirmTitleMember1;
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
                writer.writeObjectValue(null, this.getPatchRequestBodyActionsConfirmTitleMember1());
            }
        }
        /**
         * Sets the PatchRequestBody_actions_confirmTitleMember1 property value. Composed type representation for type {@link PatchRequestBodyActionsConfirmTitleMember1}
         * @param value Value to set for the PatchRequestBody_actions_confirmTitleMember1 property.
         */
        public void setPatchRequestBodyActionsConfirmTitleMember1(@jakarta.annotation.Nullable final PatchRequestBodyActionsConfirmTitleMember1 value) {
            this.patchRequestBodyActionsConfirmTitleMember1 = value;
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
     * Composed type wrapper for classes {@link PatchRequestBodyActionsIconMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class PatchRequestBodyActionsIcon implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link PatchRequestBodyActionsIconMember1}
         */
        private PatchRequestBodyActionsIconMember1 patchRequestBodyActionsIconMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link PatchRequestBodyActionsIcon}
         */
        @jakarta.annotation.Nonnull
        public static PatchRequestBodyActionsIcon createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final PatchRequestBodyActionsIcon result = new PatchRequestBodyActionsIcon();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setPatchRequestBodyActionsIconMember1(new PatchRequestBodyActionsIconMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getPatchRequestBodyActionsIconMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getPatchRequestBodyActionsIconMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the PatchRequestBody_actions_iconMember1 property value. Composed type representation for type {@link PatchRequestBodyActionsIconMember1}
         * @return a {@link PatchRequestBodyActionsIconMember1}
         */
        @jakarta.annotation.Nullable
        public PatchRequestBodyActionsIconMember1 getPatchRequestBodyActionsIconMember1() {
            return this.patchRequestBodyActionsIconMember1;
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
                writer.writeObjectValue(null, this.getPatchRequestBodyActionsIconMember1());
            }
        }
        /**
         * Sets the PatchRequestBody_actions_iconMember1 property value. Composed type representation for type {@link PatchRequestBodyActionsIconMember1}
         * @param value Value to set for the PatchRequestBody_actions_iconMember1 property.
         */
        public void setPatchRequestBodyActionsIconMember1(@jakarta.annotation.Nullable final PatchRequestBodyActionsIconMember1 value) {
            this.patchRequestBodyActionsIconMember1 = value;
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
     * Composed type wrapper for classes {@link PatchRequestBodyActionsKeyMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class PatchRequestBodyActionsKey implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link PatchRequestBodyActionsKeyMember1}
         */
        private PatchRequestBodyActionsKeyMember1 patchRequestBodyActionsKeyMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link PatchRequestBodyActionsKey}
         */
        @jakarta.annotation.Nonnull
        public static PatchRequestBodyActionsKey createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final PatchRequestBodyActionsKey result = new PatchRequestBodyActionsKey();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setPatchRequestBodyActionsKeyMember1(new PatchRequestBodyActionsKeyMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getPatchRequestBodyActionsKeyMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getPatchRequestBodyActionsKeyMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the PatchRequestBody_actions_keyMember1 property value. Composed type representation for type {@link PatchRequestBodyActionsKeyMember1}
         * @return a {@link PatchRequestBodyActionsKeyMember1}
         */
        @jakarta.annotation.Nullable
        public PatchRequestBodyActionsKeyMember1 getPatchRequestBodyActionsKeyMember1() {
            return this.patchRequestBodyActionsKeyMember1;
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
                writer.writeObjectValue(null, this.getPatchRequestBodyActionsKeyMember1());
            }
        }
        /**
         * Sets the PatchRequestBody_actions_keyMember1 property value. Composed type representation for type {@link PatchRequestBodyActionsKeyMember1}
         * @param value Value to set for the PatchRequestBody_actions_keyMember1 property.
         */
        public void setPatchRequestBodyActionsKeyMember1(@jakarta.annotation.Nullable final PatchRequestBodyActionsKeyMember1 value) {
            this.patchRequestBodyActionsKeyMember1 = value;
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
