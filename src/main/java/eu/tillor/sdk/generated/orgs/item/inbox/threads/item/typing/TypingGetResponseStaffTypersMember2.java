package eu.tillor.sdk.generated.orgs.item.inbox.threads.item.typing;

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
public class TypingGetResponseStaffTypersMember2 implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The image property
     */
    private TypingGetResponseStaffTypersMember2Image image;
    /**
     * The kind property
     */
    private String kind;
    /**
     * The name property
     */
    private TypingGetResponseStaffTypersMember2Name name;
    /**
     * The userId property
     */
    private String userId;
    /**
     * Instantiates a new {@link TypingGetResponseStaffTypersMember2} and sets the default values.
     */
    public TypingGetResponseStaffTypersMember2() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link TypingGetResponseStaffTypersMember2}
     */
    @jakarta.annotation.Nonnull
    public static TypingGetResponseStaffTypersMember2 createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new TypingGetResponseStaffTypersMember2();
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(4);
        deserializerMap.put("image", (n) -> { this.setImage(n.getObjectValue(TypingGetResponseStaffTypersMember2Image::createFromDiscriminatorValue)); });
        deserializerMap.put("kind", (n) -> { this.setKind(n.getStringValue()); });
        deserializerMap.put("name", (n) -> { this.setName(n.getObjectValue(TypingGetResponseStaffTypersMember2Name::createFromDiscriminatorValue)); });
        deserializerMap.put("userId", (n) -> { this.setUserId(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the image property value. The image property
     * @return a {@link TypingGetResponseStaffTypersMember2Image}
     */
    @jakarta.annotation.Nullable
    public TypingGetResponseStaffTypersMember2Image getImage() {
        return this.image;
    }
    /**
     * Gets the kind property value. The kind property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getKind() {
        return this.kind;
    }
    /**
     * Gets the name property value. The name property
     * @return a {@link TypingGetResponseStaffTypersMember2Name}
     */
    @jakarta.annotation.Nullable
    public TypingGetResponseStaffTypersMember2Name getName() {
        return this.name;
    }
    /**
     * Gets the userId property value. The userId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getUserId() {
        return this.userId;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("image", this.getImage());
        writer.writeStringValue("kind", this.getKind());
        writer.writeObjectValue("name", this.getName());
        writer.writeStringValue("userId", this.getUserId());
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
     * Sets the image property value. The image property
     * @param value Value to set for the image property.
     */
    public void setImage(@jakarta.annotation.Nullable final TypingGetResponseStaffTypersMember2Image value) {
        this.image = value;
    }
    /**
     * Sets the kind property value. The kind property
     * @param value Value to set for the kind property.
     */
    public void setKind(@jakarta.annotation.Nullable final String value) {
        this.kind = value;
    }
    /**
     * Sets the name property value. The name property
     * @param value Value to set for the name property.
     */
    public void setName(@jakarta.annotation.Nullable final TypingGetResponseStaffTypersMember2Name value) {
        this.name = value;
    }
    /**
     * Sets the userId property value. The userId property
     * @param value Value to set for the userId property.
     */
    public void setUserId(@jakarta.annotation.Nullable final String value) {
        this.userId = value;
    }
    /**
     * Composed type wrapper for classes {@link String}, {@link TypingGetResponseStaffTypersMember2ImageMember1}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class TypingGetResponseStaffTypersMember2Image implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Composed type representation for type {@link TypingGetResponseStaffTypersMember2ImageMember1}
         */
        private TypingGetResponseStaffTypersMember2ImageMember1 typingGetResponseStaffTypersMember2ImageMember1;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link TypingGetResponseStaffTypersMember2Image}
         */
        @jakarta.annotation.Nonnull
        public static TypingGetResponseStaffTypersMember2Image createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final TypingGetResponseStaffTypersMember2Image result = new TypingGetResponseStaffTypersMember2Image();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setTypingGetResponseStaffTypersMember2ImageMember1(new TypingGetResponseStaffTypersMember2ImageMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getTypingGetResponseStaffTypersMember2ImageMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getTypingGetResponseStaffTypersMember2ImageMember1());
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
         * Gets the typingGetResponse_staffTypersMember2_imageMember1 property value. Composed type representation for type {@link TypingGetResponseStaffTypersMember2ImageMember1}
         * @return a {@link TypingGetResponseStaffTypersMember2ImageMember1}
         */
        @jakarta.annotation.Nullable
        public TypingGetResponseStaffTypersMember2ImageMember1 getTypingGetResponseStaffTypersMember2ImageMember1() {
            return this.typingGetResponseStaffTypersMember2ImageMember1;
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
                writer.writeObjectValue(null, this.getTypingGetResponseStaffTypersMember2ImageMember1());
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
         * Sets the typingGetResponse_staffTypersMember2_imageMember1 property value. Composed type representation for type {@link TypingGetResponseStaffTypersMember2ImageMember1}
         * @param value Value to set for the typingGetResponse_staffTypersMember2_imageMember1 property.
         */
        public void setTypingGetResponseStaffTypersMember2ImageMember1(@jakarta.annotation.Nullable final TypingGetResponseStaffTypersMember2ImageMember1 value) {
            this.typingGetResponseStaffTypersMember2ImageMember1 = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link String}, {@link TypingGetResponseStaffTypersMember2NameMember1}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class TypingGetResponseStaffTypersMember2Name implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Composed type representation for type {@link TypingGetResponseStaffTypersMember2NameMember1}
         */
        private TypingGetResponseStaffTypersMember2NameMember1 typingGetResponseStaffTypersMember2NameMember1;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link TypingGetResponseStaffTypersMember2Name}
         */
        @jakarta.annotation.Nonnull
        public static TypingGetResponseStaffTypersMember2Name createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final TypingGetResponseStaffTypersMember2Name result = new TypingGetResponseStaffTypersMember2Name();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setTypingGetResponseStaffTypersMember2NameMember1(new TypingGetResponseStaffTypersMember2NameMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getTypingGetResponseStaffTypersMember2NameMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getTypingGetResponseStaffTypersMember2NameMember1());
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
         * Gets the typingGetResponse_staffTypersMember2_nameMember1 property value. Composed type representation for type {@link TypingGetResponseStaffTypersMember2NameMember1}
         * @return a {@link TypingGetResponseStaffTypersMember2NameMember1}
         */
        @jakarta.annotation.Nullable
        public TypingGetResponseStaffTypersMember2NameMember1 getTypingGetResponseStaffTypersMember2NameMember1() {
            return this.typingGetResponseStaffTypersMember2NameMember1;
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
                writer.writeObjectValue(null, this.getTypingGetResponseStaffTypersMember2NameMember1());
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
         * Sets the typingGetResponse_staffTypersMember2_nameMember1 property value. Composed type representation for type {@link TypingGetResponseStaffTypersMember2NameMember1}
         * @param value Value to set for the typingGetResponse_staffTypersMember2_nameMember1 property.
         */
        public void setTypingGetResponseStaffTypersMember2NameMember1(@jakarta.annotation.Nullable final TypingGetResponseStaffTypersMember2NameMember1 value) {
            this.typingGetResponseStaffTypersMember2NameMember1 = value;
        }
    }
}
