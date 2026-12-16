package eu.tillor.sdk.generated.orgs.item.customfields.definitions.item;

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
public class DefinitionsPatchRequestBody implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The definition property
     */
    private DefinitionsPatchRequestBodyDefinition definition;
    /**
     * The readAccess property
     */
    private DefinitionsPatchRequestBodyReadAccess readAccess;
    /**
     * The writeAccess property
     */
    private DefinitionsPatchRequestBodyWriteAccess writeAccess;
    /**
     * Instantiates a new {@link DefinitionsPatchRequestBody} and sets the default values.
     */
    public DefinitionsPatchRequestBody() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link DefinitionsPatchRequestBody}
     */
    @jakarta.annotation.Nonnull
    public static DefinitionsPatchRequestBody createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new DefinitionsPatchRequestBody();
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
     * @return a {@link DefinitionsPatchRequestBodyDefinition}
     */
    @jakarta.annotation.Nullable
    public DefinitionsPatchRequestBodyDefinition getDefinition() {
        return this.definition;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(3);
        deserializerMap.put("definition", (n) -> { this.setDefinition(n.getObjectValue(DefinitionsPatchRequestBodyDefinition::createFromDiscriminatorValue)); });
        deserializerMap.put("readAccess", (n) -> { this.setReadAccess(n.getObjectValue(DefinitionsPatchRequestBodyReadAccess::createFromDiscriminatorValue)); });
        deserializerMap.put("writeAccess", (n) -> { this.setWriteAccess(n.getObjectValue(DefinitionsPatchRequestBodyWriteAccess::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the readAccess property value. The readAccess property
     * @return a {@link DefinitionsPatchRequestBodyReadAccess}
     */
    @jakarta.annotation.Nullable
    public DefinitionsPatchRequestBodyReadAccess getReadAccess() {
        return this.readAccess;
    }
    /**
     * Gets the writeAccess property value. The writeAccess property
     * @return a {@link DefinitionsPatchRequestBodyWriteAccess}
     */
    @jakarta.annotation.Nullable
    public DefinitionsPatchRequestBodyWriteAccess getWriteAccess() {
        return this.writeAccess;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("definition", this.getDefinition());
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
    public void setDefinition(@jakarta.annotation.Nullable final DefinitionsPatchRequestBodyDefinition value) {
        this.definition = value;
    }
    /**
     * Sets the readAccess property value. The readAccess property
     * @param value Value to set for the readAccess property.
     */
    public void setReadAccess(@jakarta.annotation.Nullable final DefinitionsPatchRequestBodyReadAccess value) {
        this.readAccess = value;
    }
    /**
     * Sets the writeAccess property value. The writeAccess property
     * @param value Value to set for the writeAccess property.
     */
    public void setWriteAccess(@jakarta.annotation.Nullable final DefinitionsPatchRequestBodyWriteAccess value) {
        this.writeAccess = value;
    }
    /**
     * Composed type wrapper for classes {@link DefinitionsPatchRequestBodyDefinitionMember10}, {@link DefinitionsPatchRequestBodyDefinitionMember11}, {@link DefinitionsPatchRequestBodyDefinitionMember12}, {@link DefinitionsPatchRequestBodyDefinitionMember13}, {@link DefinitionsPatchRequestBodyDefinitionMember1}, {@link DefinitionsPatchRequestBodyDefinitionMember2}, {@link DefinitionsPatchRequestBodyDefinitionMember3}, {@link DefinitionsPatchRequestBodyDefinitionMember4}, {@link DefinitionsPatchRequestBodyDefinitionMember5}, {@link DefinitionsPatchRequestBodyDefinitionMember6}, {@link DefinitionsPatchRequestBodyDefinitionMember7}, {@link DefinitionsPatchRequestBodyDefinitionMember8}, {@link DefinitionsPatchRequestBodyDefinitionMember9}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class DefinitionsPatchRequestBodyDefinition implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link DefinitionsPatchRequestBodyDefinitionMember1}
         */
        private DefinitionsPatchRequestBodyDefinitionMember1 definitionsPatchRequestBodyDefinitionMember1;
        /**
         * Composed type representation for type {@link DefinitionsPatchRequestBodyDefinitionMember10}
         */
        private DefinitionsPatchRequestBodyDefinitionMember10 definitionsPatchRequestBodyDefinitionMember10;
        /**
         * Composed type representation for type {@link DefinitionsPatchRequestBodyDefinitionMember11}
         */
        private DefinitionsPatchRequestBodyDefinitionMember11 definitionsPatchRequestBodyDefinitionMember11;
        /**
         * Composed type representation for type {@link DefinitionsPatchRequestBodyDefinitionMember12}
         */
        private DefinitionsPatchRequestBodyDefinitionMember12 definitionsPatchRequestBodyDefinitionMember12;
        /**
         * Composed type representation for type {@link DefinitionsPatchRequestBodyDefinitionMember13}
         */
        private DefinitionsPatchRequestBodyDefinitionMember13 definitionsPatchRequestBodyDefinitionMember13;
        /**
         * Composed type representation for type {@link DefinitionsPatchRequestBodyDefinitionMember2}
         */
        private DefinitionsPatchRequestBodyDefinitionMember2 definitionsPatchRequestBodyDefinitionMember2;
        /**
         * Composed type representation for type {@link DefinitionsPatchRequestBodyDefinitionMember3}
         */
        private DefinitionsPatchRequestBodyDefinitionMember3 definitionsPatchRequestBodyDefinitionMember3;
        /**
         * Composed type representation for type {@link DefinitionsPatchRequestBodyDefinitionMember4}
         */
        private DefinitionsPatchRequestBodyDefinitionMember4 definitionsPatchRequestBodyDefinitionMember4;
        /**
         * Composed type representation for type {@link DefinitionsPatchRequestBodyDefinitionMember5}
         */
        private DefinitionsPatchRequestBodyDefinitionMember5 definitionsPatchRequestBodyDefinitionMember5;
        /**
         * Composed type representation for type {@link DefinitionsPatchRequestBodyDefinitionMember6}
         */
        private DefinitionsPatchRequestBodyDefinitionMember6 definitionsPatchRequestBodyDefinitionMember6;
        /**
         * Composed type representation for type {@link DefinitionsPatchRequestBodyDefinitionMember7}
         */
        private DefinitionsPatchRequestBodyDefinitionMember7 definitionsPatchRequestBodyDefinitionMember7;
        /**
         * Composed type representation for type {@link DefinitionsPatchRequestBodyDefinitionMember8}
         */
        private DefinitionsPatchRequestBodyDefinitionMember8 definitionsPatchRequestBodyDefinitionMember8;
        /**
         * Composed type representation for type {@link DefinitionsPatchRequestBodyDefinitionMember9}
         */
        private DefinitionsPatchRequestBodyDefinitionMember9 definitionsPatchRequestBodyDefinitionMember9;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link DefinitionsPatchRequestBodyDefinition}
         */
        @jakarta.annotation.Nonnull
        public static DefinitionsPatchRequestBodyDefinition createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final DefinitionsPatchRequestBodyDefinition result = new DefinitionsPatchRequestBodyDefinition();
            result.setDefinitionsPatchRequestBodyDefinitionMember1(new DefinitionsPatchRequestBodyDefinitionMember1());
            result.setDefinitionsPatchRequestBodyDefinitionMember10(new DefinitionsPatchRequestBodyDefinitionMember10());
            result.setDefinitionsPatchRequestBodyDefinitionMember11(new DefinitionsPatchRequestBodyDefinitionMember11());
            result.setDefinitionsPatchRequestBodyDefinitionMember12(new DefinitionsPatchRequestBodyDefinitionMember12());
            result.setDefinitionsPatchRequestBodyDefinitionMember13(new DefinitionsPatchRequestBodyDefinitionMember13());
            result.setDefinitionsPatchRequestBodyDefinitionMember2(new DefinitionsPatchRequestBodyDefinitionMember2());
            result.setDefinitionsPatchRequestBodyDefinitionMember3(new DefinitionsPatchRequestBodyDefinitionMember3());
            result.setDefinitionsPatchRequestBodyDefinitionMember4(new DefinitionsPatchRequestBodyDefinitionMember4());
            result.setDefinitionsPatchRequestBodyDefinitionMember5(new DefinitionsPatchRequestBodyDefinitionMember5());
            result.setDefinitionsPatchRequestBodyDefinitionMember6(new DefinitionsPatchRequestBodyDefinitionMember6());
            result.setDefinitionsPatchRequestBodyDefinitionMember7(new DefinitionsPatchRequestBodyDefinitionMember7());
            result.setDefinitionsPatchRequestBodyDefinitionMember8(new DefinitionsPatchRequestBodyDefinitionMember8());
            result.setDefinitionsPatchRequestBodyDefinitionMember9(new DefinitionsPatchRequestBodyDefinitionMember9());
            return result;
        }
        /**
         * Gets the DefinitionsPatchRequestBody_definitionMember1 property value. Composed type representation for type {@link DefinitionsPatchRequestBodyDefinitionMember1}
         * @return a {@link DefinitionsPatchRequestBodyDefinitionMember1}
         */
        @jakarta.annotation.Nullable
        public DefinitionsPatchRequestBodyDefinitionMember1 getDefinitionsPatchRequestBodyDefinitionMember1() {
            return this.definitionsPatchRequestBodyDefinitionMember1;
        }
        /**
         * Gets the DefinitionsPatchRequestBody_definitionMember10 property value. Composed type representation for type {@link DefinitionsPatchRequestBodyDefinitionMember10}
         * @return a {@link DefinitionsPatchRequestBodyDefinitionMember10}
         */
        @jakarta.annotation.Nullable
        public DefinitionsPatchRequestBodyDefinitionMember10 getDefinitionsPatchRequestBodyDefinitionMember10() {
            return this.definitionsPatchRequestBodyDefinitionMember10;
        }
        /**
         * Gets the DefinitionsPatchRequestBody_definitionMember11 property value. Composed type representation for type {@link DefinitionsPatchRequestBodyDefinitionMember11}
         * @return a {@link DefinitionsPatchRequestBodyDefinitionMember11}
         */
        @jakarta.annotation.Nullable
        public DefinitionsPatchRequestBodyDefinitionMember11 getDefinitionsPatchRequestBodyDefinitionMember11() {
            return this.definitionsPatchRequestBodyDefinitionMember11;
        }
        /**
         * Gets the DefinitionsPatchRequestBody_definitionMember12 property value. Composed type representation for type {@link DefinitionsPatchRequestBodyDefinitionMember12}
         * @return a {@link DefinitionsPatchRequestBodyDefinitionMember12}
         */
        @jakarta.annotation.Nullable
        public DefinitionsPatchRequestBodyDefinitionMember12 getDefinitionsPatchRequestBodyDefinitionMember12() {
            return this.definitionsPatchRequestBodyDefinitionMember12;
        }
        /**
         * Gets the DefinitionsPatchRequestBody_definitionMember13 property value. Composed type representation for type {@link DefinitionsPatchRequestBodyDefinitionMember13}
         * @return a {@link DefinitionsPatchRequestBodyDefinitionMember13}
         */
        @jakarta.annotation.Nullable
        public DefinitionsPatchRequestBodyDefinitionMember13 getDefinitionsPatchRequestBodyDefinitionMember13() {
            return this.definitionsPatchRequestBodyDefinitionMember13;
        }
        /**
         * Gets the DefinitionsPatchRequestBody_definitionMember2 property value. Composed type representation for type {@link DefinitionsPatchRequestBodyDefinitionMember2}
         * @return a {@link DefinitionsPatchRequestBodyDefinitionMember2}
         */
        @jakarta.annotation.Nullable
        public DefinitionsPatchRequestBodyDefinitionMember2 getDefinitionsPatchRequestBodyDefinitionMember2() {
            return this.definitionsPatchRequestBodyDefinitionMember2;
        }
        /**
         * Gets the DefinitionsPatchRequestBody_definitionMember3 property value. Composed type representation for type {@link DefinitionsPatchRequestBodyDefinitionMember3}
         * @return a {@link DefinitionsPatchRequestBodyDefinitionMember3}
         */
        @jakarta.annotation.Nullable
        public DefinitionsPatchRequestBodyDefinitionMember3 getDefinitionsPatchRequestBodyDefinitionMember3() {
            return this.definitionsPatchRequestBodyDefinitionMember3;
        }
        /**
         * Gets the DefinitionsPatchRequestBody_definitionMember4 property value. Composed type representation for type {@link DefinitionsPatchRequestBodyDefinitionMember4}
         * @return a {@link DefinitionsPatchRequestBodyDefinitionMember4}
         */
        @jakarta.annotation.Nullable
        public DefinitionsPatchRequestBodyDefinitionMember4 getDefinitionsPatchRequestBodyDefinitionMember4() {
            return this.definitionsPatchRequestBodyDefinitionMember4;
        }
        /**
         * Gets the DefinitionsPatchRequestBody_definitionMember5 property value. Composed type representation for type {@link DefinitionsPatchRequestBodyDefinitionMember5}
         * @return a {@link DefinitionsPatchRequestBodyDefinitionMember5}
         */
        @jakarta.annotation.Nullable
        public DefinitionsPatchRequestBodyDefinitionMember5 getDefinitionsPatchRequestBodyDefinitionMember5() {
            return this.definitionsPatchRequestBodyDefinitionMember5;
        }
        /**
         * Gets the DefinitionsPatchRequestBody_definitionMember6 property value. Composed type representation for type {@link DefinitionsPatchRequestBodyDefinitionMember6}
         * @return a {@link DefinitionsPatchRequestBodyDefinitionMember6}
         */
        @jakarta.annotation.Nullable
        public DefinitionsPatchRequestBodyDefinitionMember6 getDefinitionsPatchRequestBodyDefinitionMember6() {
            return this.definitionsPatchRequestBodyDefinitionMember6;
        }
        /**
         * Gets the DefinitionsPatchRequestBody_definitionMember7 property value. Composed type representation for type {@link DefinitionsPatchRequestBodyDefinitionMember7}
         * @return a {@link DefinitionsPatchRequestBodyDefinitionMember7}
         */
        @jakarta.annotation.Nullable
        public DefinitionsPatchRequestBodyDefinitionMember7 getDefinitionsPatchRequestBodyDefinitionMember7() {
            return this.definitionsPatchRequestBodyDefinitionMember7;
        }
        /**
         * Gets the DefinitionsPatchRequestBody_definitionMember8 property value. Composed type representation for type {@link DefinitionsPatchRequestBodyDefinitionMember8}
         * @return a {@link DefinitionsPatchRequestBodyDefinitionMember8}
         */
        @jakarta.annotation.Nullable
        public DefinitionsPatchRequestBodyDefinitionMember8 getDefinitionsPatchRequestBodyDefinitionMember8() {
            return this.definitionsPatchRequestBodyDefinitionMember8;
        }
        /**
         * Gets the DefinitionsPatchRequestBody_definitionMember9 property value. Composed type representation for type {@link DefinitionsPatchRequestBodyDefinitionMember9}
         * @return a {@link DefinitionsPatchRequestBodyDefinitionMember9}
         */
        @jakarta.annotation.Nullable
        public DefinitionsPatchRequestBodyDefinitionMember9 getDefinitionsPatchRequestBodyDefinitionMember9() {
            return this.definitionsPatchRequestBodyDefinitionMember9;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getDefinitionsPatchRequestBodyDefinitionMember1() != null || this.getDefinitionsPatchRequestBodyDefinitionMember10() != null || this.getDefinitionsPatchRequestBodyDefinitionMember11() != null || this.getDefinitionsPatchRequestBodyDefinitionMember12() != null || this.getDefinitionsPatchRequestBodyDefinitionMember13() != null || this.getDefinitionsPatchRequestBodyDefinitionMember2() != null || this.getDefinitionsPatchRequestBodyDefinitionMember3() != null || this.getDefinitionsPatchRequestBodyDefinitionMember4() != null || this.getDefinitionsPatchRequestBodyDefinitionMember5() != null || this.getDefinitionsPatchRequestBodyDefinitionMember6() != null || this.getDefinitionsPatchRequestBodyDefinitionMember7() != null || this.getDefinitionsPatchRequestBodyDefinitionMember8() != null || this.getDefinitionsPatchRequestBodyDefinitionMember9() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getDefinitionsPatchRequestBodyDefinitionMember1(), this.getDefinitionsPatchRequestBodyDefinitionMember10(), this.getDefinitionsPatchRequestBodyDefinitionMember11(), this.getDefinitionsPatchRequestBodyDefinitionMember12(), this.getDefinitionsPatchRequestBodyDefinitionMember13(), this.getDefinitionsPatchRequestBodyDefinitionMember2(), this.getDefinitionsPatchRequestBodyDefinitionMember3(), this.getDefinitionsPatchRequestBodyDefinitionMember4(), this.getDefinitionsPatchRequestBodyDefinitionMember5(), this.getDefinitionsPatchRequestBodyDefinitionMember6(), this.getDefinitionsPatchRequestBodyDefinitionMember7(), this.getDefinitionsPatchRequestBodyDefinitionMember8(), this.getDefinitionsPatchRequestBodyDefinitionMember9());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getDefinitionsPatchRequestBodyDefinitionMember1(), this.getDefinitionsPatchRequestBodyDefinitionMember10(), this.getDefinitionsPatchRequestBodyDefinitionMember11(), this.getDefinitionsPatchRequestBodyDefinitionMember12(), this.getDefinitionsPatchRequestBodyDefinitionMember13(), this.getDefinitionsPatchRequestBodyDefinitionMember2(), this.getDefinitionsPatchRequestBodyDefinitionMember3(), this.getDefinitionsPatchRequestBodyDefinitionMember4(), this.getDefinitionsPatchRequestBodyDefinitionMember5(), this.getDefinitionsPatchRequestBodyDefinitionMember6(), this.getDefinitionsPatchRequestBodyDefinitionMember7(), this.getDefinitionsPatchRequestBodyDefinitionMember8(), this.getDefinitionsPatchRequestBodyDefinitionMember9());
        }
        /**
         * Sets the DefinitionsPatchRequestBody_definitionMember1 property value. Composed type representation for type {@link DefinitionsPatchRequestBodyDefinitionMember1}
         * @param value Value to set for the DefinitionsPatchRequestBody_definitionMember1 property.
         */
        public void setDefinitionsPatchRequestBodyDefinitionMember1(@jakarta.annotation.Nullable final DefinitionsPatchRequestBodyDefinitionMember1 value) {
            this.definitionsPatchRequestBodyDefinitionMember1 = value;
        }
        /**
         * Sets the DefinitionsPatchRequestBody_definitionMember10 property value. Composed type representation for type {@link DefinitionsPatchRequestBodyDefinitionMember10}
         * @param value Value to set for the DefinitionsPatchRequestBody_definitionMember10 property.
         */
        public void setDefinitionsPatchRequestBodyDefinitionMember10(@jakarta.annotation.Nullable final DefinitionsPatchRequestBodyDefinitionMember10 value) {
            this.definitionsPatchRequestBodyDefinitionMember10 = value;
        }
        /**
         * Sets the DefinitionsPatchRequestBody_definitionMember11 property value. Composed type representation for type {@link DefinitionsPatchRequestBodyDefinitionMember11}
         * @param value Value to set for the DefinitionsPatchRequestBody_definitionMember11 property.
         */
        public void setDefinitionsPatchRequestBodyDefinitionMember11(@jakarta.annotation.Nullable final DefinitionsPatchRequestBodyDefinitionMember11 value) {
            this.definitionsPatchRequestBodyDefinitionMember11 = value;
        }
        /**
         * Sets the DefinitionsPatchRequestBody_definitionMember12 property value. Composed type representation for type {@link DefinitionsPatchRequestBodyDefinitionMember12}
         * @param value Value to set for the DefinitionsPatchRequestBody_definitionMember12 property.
         */
        public void setDefinitionsPatchRequestBodyDefinitionMember12(@jakarta.annotation.Nullable final DefinitionsPatchRequestBodyDefinitionMember12 value) {
            this.definitionsPatchRequestBodyDefinitionMember12 = value;
        }
        /**
         * Sets the DefinitionsPatchRequestBody_definitionMember13 property value. Composed type representation for type {@link DefinitionsPatchRequestBodyDefinitionMember13}
         * @param value Value to set for the DefinitionsPatchRequestBody_definitionMember13 property.
         */
        public void setDefinitionsPatchRequestBodyDefinitionMember13(@jakarta.annotation.Nullable final DefinitionsPatchRequestBodyDefinitionMember13 value) {
            this.definitionsPatchRequestBodyDefinitionMember13 = value;
        }
        /**
         * Sets the DefinitionsPatchRequestBody_definitionMember2 property value. Composed type representation for type {@link DefinitionsPatchRequestBodyDefinitionMember2}
         * @param value Value to set for the DefinitionsPatchRequestBody_definitionMember2 property.
         */
        public void setDefinitionsPatchRequestBodyDefinitionMember2(@jakarta.annotation.Nullable final DefinitionsPatchRequestBodyDefinitionMember2 value) {
            this.definitionsPatchRequestBodyDefinitionMember2 = value;
        }
        /**
         * Sets the DefinitionsPatchRequestBody_definitionMember3 property value. Composed type representation for type {@link DefinitionsPatchRequestBodyDefinitionMember3}
         * @param value Value to set for the DefinitionsPatchRequestBody_definitionMember3 property.
         */
        public void setDefinitionsPatchRequestBodyDefinitionMember3(@jakarta.annotation.Nullable final DefinitionsPatchRequestBodyDefinitionMember3 value) {
            this.definitionsPatchRequestBodyDefinitionMember3 = value;
        }
        /**
         * Sets the DefinitionsPatchRequestBody_definitionMember4 property value. Composed type representation for type {@link DefinitionsPatchRequestBodyDefinitionMember4}
         * @param value Value to set for the DefinitionsPatchRequestBody_definitionMember4 property.
         */
        public void setDefinitionsPatchRequestBodyDefinitionMember4(@jakarta.annotation.Nullable final DefinitionsPatchRequestBodyDefinitionMember4 value) {
            this.definitionsPatchRequestBodyDefinitionMember4 = value;
        }
        /**
         * Sets the DefinitionsPatchRequestBody_definitionMember5 property value. Composed type representation for type {@link DefinitionsPatchRequestBodyDefinitionMember5}
         * @param value Value to set for the DefinitionsPatchRequestBody_definitionMember5 property.
         */
        public void setDefinitionsPatchRequestBodyDefinitionMember5(@jakarta.annotation.Nullable final DefinitionsPatchRequestBodyDefinitionMember5 value) {
            this.definitionsPatchRequestBodyDefinitionMember5 = value;
        }
        /**
         * Sets the DefinitionsPatchRequestBody_definitionMember6 property value. Composed type representation for type {@link DefinitionsPatchRequestBodyDefinitionMember6}
         * @param value Value to set for the DefinitionsPatchRequestBody_definitionMember6 property.
         */
        public void setDefinitionsPatchRequestBodyDefinitionMember6(@jakarta.annotation.Nullable final DefinitionsPatchRequestBodyDefinitionMember6 value) {
            this.definitionsPatchRequestBodyDefinitionMember6 = value;
        }
        /**
         * Sets the DefinitionsPatchRequestBody_definitionMember7 property value. Composed type representation for type {@link DefinitionsPatchRequestBodyDefinitionMember7}
         * @param value Value to set for the DefinitionsPatchRequestBody_definitionMember7 property.
         */
        public void setDefinitionsPatchRequestBodyDefinitionMember7(@jakarta.annotation.Nullable final DefinitionsPatchRequestBodyDefinitionMember7 value) {
            this.definitionsPatchRequestBodyDefinitionMember7 = value;
        }
        /**
         * Sets the DefinitionsPatchRequestBody_definitionMember8 property value. Composed type representation for type {@link DefinitionsPatchRequestBodyDefinitionMember8}
         * @param value Value to set for the DefinitionsPatchRequestBody_definitionMember8 property.
         */
        public void setDefinitionsPatchRequestBodyDefinitionMember8(@jakarta.annotation.Nullable final DefinitionsPatchRequestBodyDefinitionMember8 value) {
            this.definitionsPatchRequestBodyDefinitionMember8 = value;
        }
        /**
         * Sets the DefinitionsPatchRequestBody_definitionMember9 property value. Composed type representation for type {@link DefinitionsPatchRequestBodyDefinitionMember9}
         * @param value Value to set for the DefinitionsPatchRequestBody_definitionMember9 property.
         */
        public void setDefinitionsPatchRequestBodyDefinitionMember9(@jakarta.annotation.Nullable final DefinitionsPatchRequestBodyDefinitionMember9 value) {
            this.definitionsPatchRequestBodyDefinitionMember9 = value;
        }
    }
}
