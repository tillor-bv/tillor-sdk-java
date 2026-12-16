package eu.tillor.sdk.generated.orgs.item.reservationgroups.item;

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
public class WithReservationGroupPatchRequestBody implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The name property
     */
    private WithReservationGroupPatchRequestBodyName name;
    /**
     * The note property
     */
    private WithReservationGroupPatchRequestBodyNote note;
    /**
     * Instantiates a new {@link WithReservationGroupPatchRequestBody} and sets the default values.
     */
    public WithReservationGroupPatchRequestBody() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link WithReservationGroupPatchRequestBody}
     */
    @jakarta.annotation.Nonnull
    public static WithReservationGroupPatchRequestBody createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new WithReservationGroupPatchRequestBody();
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
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(2);
        deserializerMap.put("name", (n) -> { this.setName(n.getObjectValue(WithReservationGroupPatchRequestBodyName::createFromDiscriminatorValue)); });
        deserializerMap.put("note", (n) -> { this.setNote(n.getObjectValue(WithReservationGroupPatchRequestBodyNote::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the name property value. The name property
     * @return a {@link WithReservationGroupPatchRequestBodyName}
     */
    @jakarta.annotation.Nullable
    public WithReservationGroupPatchRequestBodyName getName() {
        return this.name;
    }
    /**
     * Gets the note property value. The note property
     * @return a {@link WithReservationGroupPatchRequestBodyNote}
     */
    @jakarta.annotation.Nullable
    public WithReservationGroupPatchRequestBodyNote getNote() {
        return this.note;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("name", this.getName());
        writer.writeObjectValue("note", this.getNote());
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
     * Sets the name property value. The name property
     * @param value Value to set for the name property.
     */
    public void setName(@jakarta.annotation.Nullable final WithReservationGroupPatchRequestBodyName value) {
        this.name = value;
    }
    /**
     * Sets the note property value. The note property
     * @param value Value to set for the note property.
     */
    public void setNote(@jakarta.annotation.Nullable final WithReservationGroupPatchRequestBodyNote value) {
        this.note = value;
    }
    /**
     * Composed type wrapper for classes {@link String}, {@link WithReservationGroupPatchRequestBodyNameMember1}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class WithReservationGroupPatchRequestBodyName implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Composed type representation for type {@link WithReservationGroupPatchRequestBodyNameMember1}
         */
        private WithReservationGroupPatchRequestBodyNameMember1 withReservationGroupPatchRequestBodyNameMember1;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link WithReservationGroupPatchRequestBodyName}
         */
        @jakarta.annotation.Nonnull
        public static WithReservationGroupPatchRequestBodyName createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final WithReservationGroupPatchRequestBodyName result = new WithReservationGroupPatchRequestBodyName();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setWithReservationGroupPatchRequestBodyNameMember1(new WithReservationGroupPatchRequestBodyNameMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getWithReservationGroupPatchRequestBodyNameMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getWithReservationGroupPatchRequestBodyNameMember1());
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
         * Gets the WithReservationGroupPatchRequestBody_nameMember1 property value. Composed type representation for type {@link WithReservationGroupPatchRequestBodyNameMember1}
         * @return a {@link WithReservationGroupPatchRequestBodyNameMember1}
         */
        @jakarta.annotation.Nullable
        public WithReservationGroupPatchRequestBodyNameMember1 getWithReservationGroupPatchRequestBodyNameMember1() {
            return this.withReservationGroupPatchRequestBodyNameMember1;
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
                writer.writeObjectValue(null, this.getWithReservationGroupPatchRequestBodyNameMember1());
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
         * Sets the WithReservationGroupPatchRequestBody_nameMember1 property value. Composed type representation for type {@link WithReservationGroupPatchRequestBodyNameMember1}
         * @param value Value to set for the WithReservationGroupPatchRequestBody_nameMember1 property.
         */
        public void setWithReservationGroupPatchRequestBodyNameMember1(@jakarta.annotation.Nullable final WithReservationGroupPatchRequestBodyNameMember1 value) {
            this.withReservationGroupPatchRequestBodyNameMember1 = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link String}, {@link WithReservationGroupPatchRequestBodyNoteMember1}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class WithReservationGroupPatchRequestBodyNote implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Composed type representation for type {@link WithReservationGroupPatchRequestBodyNoteMember1}
         */
        private WithReservationGroupPatchRequestBodyNoteMember1 withReservationGroupPatchRequestBodyNoteMember1;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link WithReservationGroupPatchRequestBodyNote}
         */
        @jakarta.annotation.Nonnull
        public static WithReservationGroupPatchRequestBodyNote createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final WithReservationGroupPatchRequestBodyNote result = new WithReservationGroupPatchRequestBodyNote();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setWithReservationGroupPatchRequestBodyNoteMember1(new WithReservationGroupPatchRequestBodyNoteMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getWithReservationGroupPatchRequestBodyNoteMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getWithReservationGroupPatchRequestBodyNoteMember1());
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
         * Gets the WithReservationGroupPatchRequestBody_noteMember1 property value. Composed type representation for type {@link WithReservationGroupPatchRequestBodyNoteMember1}
         * @return a {@link WithReservationGroupPatchRequestBodyNoteMember1}
         */
        @jakarta.annotation.Nullable
        public WithReservationGroupPatchRequestBodyNoteMember1 getWithReservationGroupPatchRequestBodyNoteMember1() {
            return this.withReservationGroupPatchRequestBodyNoteMember1;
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
                writer.writeObjectValue(null, this.getWithReservationGroupPatchRequestBodyNoteMember1());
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
         * Sets the WithReservationGroupPatchRequestBody_noteMember1 property value. Composed type representation for type {@link WithReservationGroupPatchRequestBodyNoteMember1}
         * @param value Value to set for the WithReservationGroupPatchRequestBody_noteMember1 property.
         */
        public void setWithReservationGroupPatchRequestBodyNoteMember1(@jakarta.annotation.Nullable final WithReservationGroupPatchRequestBodyNoteMember1 value) {
            this.withReservationGroupPatchRequestBodyNoteMember1 = value;
        }
    }
}
