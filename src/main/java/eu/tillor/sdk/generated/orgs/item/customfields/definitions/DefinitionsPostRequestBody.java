package eu.tillor.sdk.generated.orgs.item.customfields.definitions;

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
public class DefinitionsPostRequestBody implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The definition property
     */
    private DefinitionsPostRequestBodyDefinition definition;
    /**
     * The entity property
     */
    private DefinitionsPostRequestBodyEntity entity;
    /**
     * The readAccess property
     */
    private DefinitionsPostRequestBodyReadAccess readAccess;
    /**
     * The writeAccess property
     */
    private DefinitionsPostRequestBodyWriteAccess writeAccess;
    /**
     * Instantiates a new {@link DefinitionsPostRequestBody} and sets the default values.
     */
    public DefinitionsPostRequestBody() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link DefinitionsPostRequestBody}
     */
    @jakarta.annotation.Nonnull
    public static DefinitionsPostRequestBody createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new DefinitionsPostRequestBody();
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
     * Gets the definition property value. The definition property
     * @return a {@link DefinitionsPostRequestBodyDefinition}
     */
    @jakarta.annotation.Nullable
    public DefinitionsPostRequestBodyDefinition getDefinition() {
        return this.definition;
    }
    /**
     * Gets the entity property value. The entity property
     * @return a {@link DefinitionsPostRequestBodyEntity}
     */
    @jakarta.annotation.Nullable
    public DefinitionsPostRequestBodyEntity getEntity() {
        return this.entity;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(4);
        deserializerMap.put("definition", (n) -> { this.setDefinition(n.getObjectValue(DefinitionsPostRequestBodyDefinition::createFromDiscriminatorValue)); });
        deserializerMap.put("entity", (n) -> { this.setEntity(n.getEnumValue(DefinitionsPostRequestBodyEntity::forValue)); });
        deserializerMap.put("readAccess", (n) -> { this.setReadAccess(n.getObjectValue(DefinitionsPostRequestBodyReadAccess::createFromDiscriminatorValue)); });
        deserializerMap.put("writeAccess", (n) -> { this.setWriteAccess(n.getObjectValue(DefinitionsPostRequestBodyWriteAccess::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the readAccess property value. The readAccess property
     * @return a {@link DefinitionsPostRequestBodyReadAccess}
     */
    @jakarta.annotation.Nullable
    public DefinitionsPostRequestBodyReadAccess getReadAccess() {
        return this.readAccess;
    }
    /**
     * Gets the writeAccess property value. The writeAccess property
     * @return a {@link DefinitionsPostRequestBodyWriteAccess}
     */
    @jakarta.annotation.Nullable
    public DefinitionsPostRequestBodyWriteAccess getWriteAccess() {
        return this.writeAccess;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("definition", this.getDefinition());
        writer.writeEnumValue("entity", this.getEntity());
        writer.writeObjectValue("readAccess", this.getReadAccess());
        writer.writeObjectValue("writeAccess", this.getWriteAccess());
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
     * Sets the definition property value. The definition property
     * @param value Value to set for the definition property.
     */
    public void setDefinition(@jakarta.annotation.Nullable final DefinitionsPostRequestBodyDefinition value) {
        this.definition = value;
    }
    /**
     * Sets the entity property value. The entity property
     * @param value Value to set for the entity property.
     */
    public void setEntity(@jakarta.annotation.Nullable final DefinitionsPostRequestBodyEntity value) {
        this.entity = value;
    }
    /**
     * Sets the readAccess property value. The readAccess property
     * @param value Value to set for the readAccess property.
     */
    public void setReadAccess(@jakarta.annotation.Nullable final DefinitionsPostRequestBodyReadAccess value) {
        this.readAccess = value;
    }
    /**
     * Sets the writeAccess property value. The writeAccess property
     * @param value Value to set for the writeAccess property.
     */
    public void setWriteAccess(@jakarta.annotation.Nullable final DefinitionsPostRequestBodyWriteAccess value) {
        this.writeAccess = value;
    }
    /**
     * Composed type wrapper for classes {@link DefinitionsPostRequestBodyDefinitionMember10}, {@link DefinitionsPostRequestBodyDefinitionMember11}, {@link DefinitionsPostRequestBodyDefinitionMember12}, {@link DefinitionsPostRequestBodyDefinitionMember13}, {@link DefinitionsPostRequestBodyDefinitionMember1}, {@link DefinitionsPostRequestBodyDefinitionMember2}, {@link DefinitionsPostRequestBodyDefinitionMember3}, {@link DefinitionsPostRequestBodyDefinitionMember4}, {@link DefinitionsPostRequestBodyDefinitionMember5}, {@link DefinitionsPostRequestBodyDefinitionMember6}, {@link DefinitionsPostRequestBodyDefinitionMember7}, {@link DefinitionsPostRequestBodyDefinitionMember8}, {@link DefinitionsPostRequestBodyDefinitionMember9}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class DefinitionsPostRequestBodyDefinition implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link DefinitionsPostRequestBodyDefinitionMember1}
         */
        private DefinitionsPostRequestBodyDefinitionMember1 definitionsPostRequestBodyDefinitionMember1;
        /**
         * Composed type representation for type {@link DefinitionsPostRequestBodyDefinitionMember10}
         */
        private DefinitionsPostRequestBodyDefinitionMember10 definitionsPostRequestBodyDefinitionMember10;
        /**
         * Composed type representation for type {@link DefinitionsPostRequestBodyDefinitionMember11}
         */
        private DefinitionsPostRequestBodyDefinitionMember11 definitionsPostRequestBodyDefinitionMember11;
        /**
         * Composed type representation for type {@link DefinitionsPostRequestBodyDefinitionMember12}
         */
        private DefinitionsPostRequestBodyDefinitionMember12 definitionsPostRequestBodyDefinitionMember12;
        /**
         * Composed type representation for type {@link DefinitionsPostRequestBodyDefinitionMember13}
         */
        private DefinitionsPostRequestBodyDefinitionMember13 definitionsPostRequestBodyDefinitionMember13;
        /**
         * Composed type representation for type {@link DefinitionsPostRequestBodyDefinitionMember2}
         */
        private DefinitionsPostRequestBodyDefinitionMember2 definitionsPostRequestBodyDefinitionMember2;
        /**
         * Composed type representation for type {@link DefinitionsPostRequestBodyDefinitionMember3}
         */
        private DefinitionsPostRequestBodyDefinitionMember3 definitionsPostRequestBodyDefinitionMember3;
        /**
         * Composed type representation for type {@link DefinitionsPostRequestBodyDefinitionMember4}
         */
        private DefinitionsPostRequestBodyDefinitionMember4 definitionsPostRequestBodyDefinitionMember4;
        /**
         * Composed type representation for type {@link DefinitionsPostRequestBodyDefinitionMember5}
         */
        private DefinitionsPostRequestBodyDefinitionMember5 definitionsPostRequestBodyDefinitionMember5;
        /**
         * Composed type representation for type {@link DefinitionsPostRequestBodyDefinitionMember6}
         */
        private DefinitionsPostRequestBodyDefinitionMember6 definitionsPostRequestBodyDefinitionMember6;
        /**
         * Composed type representation for type {@link DefinitionsPostRequestBodyDefinitionMember7}
         */
        private DefinitionsPostRequestBodyDefinitionMember7 definitionsPostRequestBodyDefinitionMember7;
        /**
         * Composed type representation for type {@link DefinitionsPostRequestBodyDefinitionMember8}
         */
        private DefinitionsPostRequestBodyDefinitionMember8 definitionsPostRequestBodyDefinitionMember8;
        /**
         * Composed type representation for type {@link DefinitionsPostRequestBodyDefinitionMember9}
         */
        private DefinitionsPostRequestBodyDefinitionMember9 definitionsPostRequestBodyDefinitionMember9;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link DefinitionsPostRequestBodyDefinition}
         */
        @jakarta.annotation.Nonnull
        public static DefinitionsPostRequestBodyDefinition createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final DefinitionsPostRequestBodyDefinition result = new DefinitionsPostRequestBodyDefinition();
            result.setDefinitionsPostRequestBodyDefinitionMember1(new DefinitionsPostRequestBodyDefinitionMember1());
            result.setDefinitionsPostRequestBodyDefinitionMember10(new DefinitionsPostRequestBodyDefinitionMember10());
            result.setDefinitionsPostRequestBodyDefinitionMember11(new DefinitionsPostRequestBodyDefinitionMember11());
            result.setDefinitionsPostRequestBodyDefinitionMember12(new DefinitionsPostRequestBodyDefinitionMember12());
            result.setDefinitionsPostRequestBodyDefinitionMember13(new DefinitionsPostRequestBodyDefinitionMember13());
            result.setDefinitionsPostRequestBodyDefinitionMember2(new DefinitionsPostRequestBodyDefinitionMember2());
            result.setDefinitionsPostRequestBodyDefinitionMember3(new DefinitionsPostRequestBodyDefinitionMember3());
            result.setDefinitionsPostRequestBodyDefinitionMember4(new DefinitionsPostRequestBodyDefinitionMember4());
            result.setDefinitionsPostRequestBodyDefinitionMember5(new DefinitionsPostRequestBodyDefinitionMember5());
            result.setDefinitionsPostRequestBodyDefinitionMember6(new DefinitionsPostRequestBodyDefinitionMember6());
            result.setDefinitionsPostRequestBodyDefinitionMember7(new DefinitionsPostRequestBodyDefinitionMember7());
            result.setDefinitionsPostRequestBodyDefinitionMember8(new DefinitionsPostRequestBodyDefinitionMember8());
            result.setDefinitionsPostRequestBodyDefinitionMember9(new DefinitionsPostRequestBodyDefinitionMember9());
            return result;
        }
        /**
         * Gets the definitionsPostRequestBody_definitionMember1 property value. Composed type representation for type {@link DefinitionsPostRequestBodyDefinitionMember1}
         * @return a {@link DefinitionsPostRequestBodyDefinitionMember1}
         */
        @jakarta.annotation.Nullable
        public DefinitionsPostRequestBodyDefinitionMember1 getDefinitionsPostRequestBodyDefinitionMember1() {
            return this.definitionsPostRequestBodyDefinitionMember1;
        }
        /**
         * Gets the definitionsPostRequestBody_definitionMember10 property value. Composed type representation for type {@link DefinitionsPostRequestBodyDefinitionMember10}
         * @return a {@link DefinitionsPostRequestBodyDefinitionMember10}
         */
        @jakarta.annotation.Nullable
        public DefinitionsPostRequestBodyDefinitionMember10 getDefinitionsPostRequestBodyDefinitionMember10() {
            return this.definitionsPostRequestBodyDefinitionMember10;
        }
        /**
         * Gets the definitionsPostRequestBody_definitionMember11 property value. Composed type representation for type {@link DefinitionsPostRequestBodyDefinitionMember11}
         * @return a {@link DefinitionsPostRequestBodyDefinitionMember11}
         */
        @jakarta.annotation.Nullable
        public DefinitionsPostRequestBodyDefinitionMember11 getDefinitionsPostRequestBodyDefinitionMember11() {
            return this.definitionsPostRequestBodyDefinitionMember11;
        }
        /**
         * Gets the definitionsPostRequestBody_definitionMember12 property value. Composed type representation for type {@link DefinitionsPostRequestBodyDefinitionMember12}
         * @return a {@link DefinitionsPostRequestBodyDefinitionMember12}
         */
        @jakarta.annotation.Nullable
        public DefinitionsPostRequestBodyDefinitionMember12 getDefinitionsPostRequestBodyDefinitionMember12() {
            return this.definitionsPostRequestBodyDefinitionMember12;
        }
        /**
         * Gets the definitionsPostRequestBody_definitionMember13 property value. Composed type representation for type {@link DefinitionsPostRequestBodyDefinitionMember13}
         * @return a {@link DefinitionsPostRequestBodyDefinitionMember13}
         */
        @jakarta.annotation.Nullable
        public DefinitionsPostRequestBodyDefinitionMember13 getDefinitionsPostRequestBodyDefinitionMember13() {
            return this.definitionsPostRequestBodyDefinitionMember13;
        }
        /**
         * Gets the definitionsPostRequestBody_definitionMember2 property value. Composed type representation for type {@link DefinitionsPostRequestBodyDefinitionMember2}
         * @return a {@link DefinitionsPostRequestBodyDefinitionMember2}
         */
        @jakarta.annotation.Nullable
        public DefinitionsPostRequestBodyDefinitionMember2 getDefinitionsPostRequestBodyDefinitionMember2() {
            return this.definitionsPostRequestBodyDefinitionMember2;
        }
        /**
         * Gets the definitionsPostRequestBody_definitionMember3 property value. Composed type representation for type {@link DefinitionsPostRequestBodyDefinitionMember3}
         * @return a {@link DefinitionsPostRequestBodyDefinitionMember3}
         */
        @jakarta.annotation.Nullable
        public DefinitionsPostRequestBodyDefinitionMember3 getDefinitionsPostRequestBodyDefinitionMember3() {
            return this.definitionsPostRequestBodyDefinitionMember3;
        }
        /**
         * Gets the definitionsPostRequestBody_definitionMember4 property value. Composed type representation for type {@link DefinitionsPostRequestBodyDefinitionMember4}
         * @return a {@link DefinitionsPostRequestBodyDefinitionMember4}
         */
        @jakarta.annotation.Nullable
        public DefinitionsPostRequestBodyDefinitionMember4 getDefinitionsPostRequestBodyDefinitionMember4() {
            return this.definitionsPostRequestBodyDefinitionMember4;
        }
        /**
         * Gets the definitionsPostRequestBody_definitionMember5 property value. Composed type representation for type {@link DefinitionsPostRequestBodyDefinitionMember5}
         * @return a {@link DefinitionsPostRequestBodyDefinitionMember5}
         */
        @jakarta.annotation.Nullable
        public DefinitionsPostRequestBodyDefinitionMember5 getDefinitionsPostRequestBodyDefinitionMember5() {
            return this.definitionsPostRequestBodyDefinitionMember5;
        }
        /**
         * Gets the definitionsPostRequestBody_definitionMember6 property value. Composed type representation for type {@link DefinitionsPostRequestBodyDefinitionMember6}
         * @return a {@link DefinitionsPostRequestBodyDefinitionMember6}
         */
        @jakarta.annotation.Nullable
        public DefinitionsPostRequestBodyDefinitionMember6 getDefinitionsPostRequestBodyDefinitionMember6() {
            return this.definitionsPostRequestBodyDefinitionMember6;
        }
        /**
         * Gets the definitionsPostRequestBody_definitionMember7 property value. Composed type representation for type {@link DefinitionsPostRequestBodyDefinitionMember7}
         * @return a {@link DefinitionsPostRequestBodyDefinitionMember7}
         */
        @jakarta.annotation.Nullable
        public DefinitionsPostRequestBodyDefinitionMember7 getDefinitionsPostRequestBodyDefinitionMember7() {
            return this.definitionsPostRequestBodyDefinitionMember7;
        }
        /**
         * Gets the definitionsPostRequestBody_definitionMember8 property value. Composed type representation for type {@link DefinitionsPostRequestBodyDefinitionMember8}
         * @return a {@link DefinitionsPostRequestBodyDefinitionMember8}
         */
        @jakarta.annotation.Nullable
        public DefinitionsPostRequestBodyDefinitionMember8 getDefinitionsPostRequestBodyDefinitionMember8() {
            return this.definitionsPostRequestBodyDefinitionMember8;
        }
        /**
         * Gets the definitionsPostRequestBody_definitionMember9 property value. Composed type representation for type {@link DefinitionsPostRequestBodyDefinitionMember9}
         * @return a {@link DefinitionsPostRequestBodyDefinitionMember9}
         */
        @jakarta.annotation.Nullable
        public DefinitionsPostRequestBodyDefinitionMember9 getDefinitionsPostRequestBodyDefinitionMember9() {
            return this.definitionsPostRequestBodyDefinitionMember9;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getDefinitionsPostRequestBodyDefinitionMember1() != null || this.getDefinitionsPostRequestBodyDefinitionMember10() != null || this.getDefinitionsPostRequestBodyDefinitionMember11() != null || this.getDefinitionsPostRequestBodyDefinitionMember12() != null || this.getDefinitionsPostRequestBodyDefinitionMember13() != null || this.getDefinitionsPostRequestBodyDefinitionMember2() != null || this.getDefinitionsPostRequestBodyDefinitionMember3() != null || this.getDefinitionsPostRequestBodyDefinitionMember4() != null || this.getDefinitionsPostRequestBodyDefinitionMember5() != null || this.getDefinitionsPostRequestBodyDefinitionMember6() != null || this.getDefinitionsPostRequestBodyDefinitionMember7() != null || this.getDefinitionsPostRequestBodyDefinitionMember8() != null || this.getDefinitionsPostRequestBodyDefinitionMember9() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getDefinitionsPostRequestBodyDefinitionMember1(), this.getDefinitionsPostRequestBodyDefinitionMember10(), this.getDefinitionsPostRequestBodyDefinitionMember11(), this.getDefinitionsPostRequestBodyDefinitionMember12(), this.getDefinitionsPostRequestBodyDefinitionMember13(), this.getDefinitionsPostRequestBodyDefinitionMember2(), this.getDefinitionsPostRequestBodyDefinitionMember3(), this.getDefinitionsPostRequestBodyDefinitionMember4(), this.getDefinitionsPostRequestBodyDefinitionMember5(), this.getDefinitionsPostRequestBodyDefinitionMember6(), this.getDefinitionsPostRequestBodyDefinitionMember7(), this.getDefinitionsPostRequestBodyDefinitionMember8(), this.getDefinitionsPostRequestBodyDefinitionMember9());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getDefinitionsPostRequestBodyDefinitionMember1(), this.getDefinitionsPostRequestBodyDefinitionMember10(), this.getDefinitionsPostRequestBodyDefinitionMember11(), this.getDefinitionsPostRequestBodyDefinitionMember12(), this.getDefinitionsPostRequestBodyDefinitionMember13(), this.getDefinitionsPostRequestBodyDefinitionMember2(), this.getDefinitionsPostRequestBodyDefinitionMember3(), this.getDefinitionsPostRequestBodyDefinitionMember4(), this.getDefinitionsPostRequestBodyDefinitionMember5(), this.getDefinitionsPostRequestBodyDefinitionMember6(), this.getDefinitionsPostRequestBodyDefinitionMember7(), this.getDefinitionsPostRequestBodyDefinitionMember8(), this.getDefinitionsPostRequestBodyDefinitionMember9());
        }
        /**
         * Sets the definitionsPostRequestBody_definitionMember1 property value. Composed type representation for type {@link DefinitionsPostRequestBodyDefinitionMember1}
         * @param value Value to set for the definitionsPostRequestBody_definitionMember1 property.
         */
        public void setDefinitionsPostRequestBodyDefinitionMember1(@jakarta.annotation.Nullable final DefinitionsPostRequestBodyDefinitionMember1 value) {
            this.definitionsPostRequestBodyDefinitionMember1 = value;
        }
        /**
         * Sets the definitionsPostRequestBody_definitionMember10 property value. Composed type representation for type {@link DefinitionsPostRequestBodyDefinitionMember10}
         * @param value Value to set for the definitionsPostRequestBody_definitionMember10 property.
         */
        public void setDefinitionsPostRequestBodyDefinitionMember10(@jakarta.annotation.Nullable final DefinitionsPostRequestBodyDefinitionMember10 value) {
            this.definitionsPostRequestBodyDefinitionMember10 = value;
        }
        /**
         * Sets the definitionsPostRequestBody_definitionMember11 property value. Composed type representation for type {@link DefinitionsPostRequestBodyDefinitionMember11}
         * @param value Value to set for the definitionsPostRequestBody_definitionMember11 property.
         */
        public void setDefinitionsPostRequestBodyDefinitionMember11(@jakarta.annotation.Nullable final DefinitionsPostRequestBodyDefinitionMember11 value) {
            this.definitionsPostRequestBodyDefinitionMember11 = value;
        }
        /**
         * Sets the definitionsPostRequestBody_definitionMember12 property value. Composed type representation for type {@link DefinitionsPostRequestBodyDefinitionMember12}
         * @param value Value to set for the definitionsPostRequestBody_definitionMember12 property.
         */
        public void setDefinitionsPostRequestBodyDefinitionMember12(@jakarta.annotation.Nullable final DefinitionsPostRequestBodyDefinitionMember12 value) {
            this.definitionsPostRequestBodyDefinitionMember12 = value;
        }
        /**
         * Sets the definitionsPostRequestBody_definitionMember13 property value. Composed type representation for type {@link DefinitionsPostRequestBodyDefinitionMember13}
         * @param value Value to set for the definitionsPostRequestBody_definitionMember13 property.
         */
        public void setDefinitionsPostRequestBodyDefinitionMember13(@jakarta.annotation.Nullable final DefinitionsPostRequestBodyDefinitionMember13 value) {
            this.definitionsPostRequestBodyDefinitionMember13 = value;
        }
        /**
         * Sets the definitionsPostRequestBody_definitionMember2 property value. Composed type representation for type {@link DefinitionsPostRequestBodyDefinitionMember2}
         * @param value Value to set for the definitionsPostRequestBody_definitionMember2 property.
         */
        public void setDefinitionsPostRequestBodyDefinitionMember2(@jakarta.annotation.Nullable final DefinitionsPostRequestBodyDefinitionMember2 value) {
            this.definitionsPostRequestBodyDefinitionMember2 = value;
        }
        /**
         * Sets the definitionsPostRequestBody_definitionMember3 property value. Composed type representation for type {@link DefinitionsPostRequestBodyDefinitionMember3}
         * @param value Value to set for the definitionsPostRequestBody_definitionMember3 property.
         */
        public void setDefinitionsPostRequestBodyDefinitionMember3(@jakarta.annotation.Nullable final DefinitionsPostRequestBodyDefinitionMember3 value) {
            this.definitionsPostRequestBodyDefinitionMember3 = value;
        }
        /**
         * Sets the definitionsPostRequestBody_definitionMember4 property value. Composed type representation for type {@link DefinitionsPostRequestBodyDefinitionMember4}
         * @param value Value to set for the definitionsPostRequestBody_definitionMember4 property.
         */
        public void setDefinitionsPostRequestBodyDefinitionMember4(@jakarta.annotation.Nullable final DefinitionsPostRequestBodyDefinitionMember4 value) {
            this.definitionsPostRequestBodyDefinitionMember4 = value;
        }
        /**
         * Sets the definitionsPostRequestBody_definitionMember5 property value. Composed type representation for type {@link DefinitionsPostRequestBodyDefinitionMember5}
         * @param value Value to set for the definitionsPostRequestBody_definitionMember5 property.
         */
        public void setDefinitionsPostRequestBodyDefinitionMember5(@jakarta.annotation.Nullable final DefinitionsPostRequestBodyDefinitionMember5 value) {
            this.definitionsPostRequestBodyDefinitionMember5 = value;
        }
        /**
         * Sets the definitionsPostRequestBody_definitionMember6 property value. Composed type representation for type {@link DefinitionsPostRequestBodyDefinitionMember6}
         * @param value Value to set for the definitionsPostRequestBody_definitionMember6 property.
         */
        public void setDefinitionsPostRequestBodyDefinitionMember6(@jakarta.annotation.Nullable final DefinitionsPostRequestBodyDefinitionMember6 value) {
            this.definitionsPostRequestBodyDefinitionMember6 = value;
        }
        /**
         * Sets the definitionsPostRequestBody_definitionMember7 property value. Composed type representation for type {@link DefinitionsPostRequestBodyDefinitionMember7}
         * @param value Value to set for the definitionsPostRequestBody_definitionMember7 property.
         */
        public void setDefinitionsPostRequestBodyDefinitionMember7(@jakarta.annotation.Nullable final DefinitionsPostRequestBodyDefinitionMember7 value) {
            this.definitionsPostRequestBodyDefinitionMember7 = value;
        }
        /**
         * Sets the definitionsPostRequestBody_definitionMember8 property value. Composed type representation for type {@link DefinitionsPostRequestBodyDefinitionMember8}
         * @param value Value to set for the definitionsPostRequestBody_definitionMember8 property.
         */
        public void setDefinitionsPostRequestBodyDefinitionMember8(@jakarta.annotation.Nullable final DefinitionsPostRequestBodyDefinitionMember8 value) {
            this.definitionsPostRequestBodyDefinitionMember8 = value;
        }
        /**
         * Sets the definitionsPostRequestBody_definitionMember9 property value. Composed type representation for type {@link DefinitionsPostRequestBodyDefinitionMember9}
         * @param value Value to set for the definitionsPostRequestBody_definitionMember9 property.
         */
        public void setDefinitionsPostRequestBodyDefinitionMember9(@jakarta.annotation.Nullable final DefinitionsPostRequestBodyDefinitionMember9 value) {
            this.definitionsPostRequestBodyDefinitionMember9 = value;
        }
    }
}
