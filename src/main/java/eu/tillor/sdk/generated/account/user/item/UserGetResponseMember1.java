package eu.tillor.sdk.generated.account.user.item;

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
public class UserGetResponseMember1 implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The email property
     */
    private UserGetResponseMember1Email email;
    /**
     * The id property
     */
    private String id;
    /**
     * The image property
     */
    private UserGetResponseMember1Image image;
    /**
     * The name property
     */
    private UserGetResponseMember1Name name;
    /**
     * Instantiates a new {@link UserGetResponseMember1} and sets the default values.
     */
    public UserGetResponseMember1() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link UserGetResponseMember1}
     */
    @jakarta.annotation.Nonnull
    public static UserGetResponseMember1 createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new UserGetResponseMember1();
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
     * Gets the email property value. The email property
     * @return a {@link UserGetResponseMember1Email}
     */
    @jakarta.annotation.Nullable
    public UserGetResponseMember1Email getEmail() {
        return this.email;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(4);
        deserializerMap.put("email", (n) -> { this.setEmail(n.getObjectValue(UserGetResponseMember1Email::createFromDiscriminatorValue)); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("image", (n) -> { this.setImage(n.getObjectValue(UserGetResponseMember1Image::createFromDiscriminatorValue)); });
        deserializerMap.put("name", (n) -> { this.setName(n.getObjectValue(UserGetResponseMember1Name::createFromDiscriminatorValue)); });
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
     * Gets the image property value. The image property
     * @return a {@link UserGetResponseMember1Image}
     */
    @jakarta.annotation.Nullable
    public UserGetResponseMember1Image getImage() {
        return this.image;
    }
    /**
     * Gets the name property value. The name property
     * @return a {@link UserGetResponseMember1Name}
     */
    @jakarta.annotation.Nullable
    public UserGetResponseMember1Name getName() {
        return this.name;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("email", this.getEmail());
        writer.writeStringValue("id", this.getId());
        writer.writeObjectValue("image", this.getImage());
        writer.writeObjectValue("name", this.getName());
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
     * Sets the email property value. The email property
     * @param value Value to set for the email property.
     */
    public void setEmail(@jakarta.annotation.Nullable final UserGetResponseMember1Email value) {
        this.email = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the image property value. The image property
     * @param value Value to set for the image property.
     */
    public void setImage(@jakarta.annotation.Nullable final UserGetResponseMember1Image value) {
        this.image = value;
    }
    /**
     * Sets the name property value. The name property
     * @param value Value to set for the name property.
     */
    public void setName(@jakarta.annotation.Nullable final UserGetResponseMember1Name value) {
        this.name = value;
    }
    /**
     * Composed type wrapper for classes {@link String}, {@link UserGetResponseMember1EmailMember1}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class UserGetResponseMember1Email implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Composed type representation for type {@link UserGetResponseMember1EmailMember1}
         */
        private UserGetResponseMember1EmailMember1 userGetResponseMember1EmailMember1;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link UserGetResponseMember1Email}
         */
        @jakarta.annotation.Nonnull
        public static UserGetResponseMember1Email createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final UserGetResponseMember1Email result = new UserGetResponseMember1Email();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setUserGetResponseMember1EmailMember1(new UserGetResponseMember1EmailMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getUserGetResponseMember1EmailMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getUserGetResponseMember1EmailMember1());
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
         * Gets the UserGetResponseMember1_emailMember1 property value. Composed type representation for type {@link UserGetResponseMember1EmailMember1}
         * @return a {@link UserGetResponseMember1EmailMember1}
         */
        @jakarta.annotation.Nullable
        public UserGetResponseMember1EmailMember1 getUserGetResponseMember1EmailMember1() {
            return this.userGetResponseMember1EmailMember1;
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
                writer.writeObjectValue(null, this.getUserGetResponseMember1EmailMember1());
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
         * Sets the UserGetResponseMember1_emailMember1 property value. Composed type representation for type {@link UserGetResponseMember1EmailMember1}
         * @param value Value to set for the UserGetResponseMember1_emailMember1 property.
         */
        public void setUserGetResponseMember1EmailMember1(@jakarta.annotation.Nullable final UserGetResponseMember1EmailMember1 value) {
            this.userGetResponseMember1EmailMember1 = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link String}, {@link UserGetResponseMember1ImageMember1}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class UserGetResponseMember1Image implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Composed type representation for type {@link UserGetResponseMember1ImageMember1}
         */
        private UserGetResponseMember1ImageMember1 userGetResponseMember1ImageMember1;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link UserGetResponseMember1Image}
         */
        @jakarta.annotation.Nonnull
        public static UserGetResponseMember1Image createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final UserGetResponseMember1Image result = new UserGetResponseMember1Image();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setUserGetResponseMember1ImageMember1(new UserGetResponseMember1ImageMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getUserGetResponseMember1ImageMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getUserGetResponseMember1ImageMember1());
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
         * Gets the UserGetResponseMember1_imageMember1 property value. Composed type representation for type {@link UserGetResponseMember1ImageMember1}
         * @return a {@link UserGetResponseMember1ImageMember1}
         */
        @jakarta.annotation.Nullable
        public UserGetResponseMember1ImageMember1 getUserGetResponseMember1ImageMember1() {
            return this.userGetResponseMember1ImageMember1;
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
                writer.writeObjectValue(null, this.getUserGetResponseMember1ImageMember1());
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
         * Sets the UserGetResponseMember1_imageMember1 property value. Composed type representation for type {@link UserGetResponseMember1ImageMember1}
         * @param value Value to set for the UserGetResponseMember1_imageMember1 property.
         */
        public void setUserGetResponseMember1ImageMember1(@jakarta.annotation.Nullable final UserGetResponseMember1ImageMember1 value) {
            this.userGetResponseMember1ImageMember1 = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link String}, {@link UserGetResponseMember1NameMember1}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class UserGetResponseMember1Name implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Composed type representation for type {@link UserGetResponseMember1NameMember1}
         */
        private UserGetResponseMember1NameMember1 userGetResponseMember1NameMember1;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link UserGetResponseMember1Name}
         */
        @jakarta.annotation.Nonnull
        public static UserGetResponseMember1Name createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final UserGetResponseMember1Name result = new UserGetResponseMember1Name();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setUserGetResponseMember1NameMember1(new UserGetResponseMember1NameMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getUserGetResponseMember1NameMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getUserGetResponseMember1NameMember1());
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
         * Gets the UserGetResponseMember1_nameMember1 property value. Composed type representation for type {@link UserGetResponseMember1NameMember1}
         * @return a {@link UserGetResponseMember1NameMember1}
         */
        @jakarta.annotation.Nullable
        public UserGetResponseMember1NameMember1 getUserGetResponseMember1NameMember1() {
            return this.userGetResponseMember1NameMember1;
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
                writer.writeObjectValue(null, this.getUserGetResponseMember1NameMember1());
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
         * Sets the UserGetResponseMember1_nameMember1 property value. Composed type representation for type {@link UserGetResponseMember1NameMember1}
         * @param value Value to set for the UserGetResponseMember1_nameMember1 property.
         */
        public void setUserGetResponseMember1NameMember1(@jakarta.annotation.Nullable final UserGetResponseMember1NameMember1 value) {
            this.userGetResponseMember1NameMember1 = value;
        }
    }
}
