package eu.tillor.sdk.generated.orgs.item.organization.users;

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
public class Users implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The email property
     */
    private UsersEmail email;
    /**
     * The id property
     */
    private String id;
    /**
     * The image property
     */
    private UsersImage image;
    /**
     * The name property
     */
    private UsersName name;
    /**
     * The phone property
     */
    private UsersPhone phone;
    /**
     * Instantiates a new {@link Users} and sets the default values.
     */
    public Users() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link Users}
     */
    @jakarta.annotation.Nonnull
    public static Users createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new Users();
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
     * @return a {@link UsersEmail}
     */
    @jakarta.annotation.Nullable
    public UsersEmail getEmail() {
        return this.email;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(5);
        deserializerMap.put("email", (n) -> { this.setEmail(n.getObjectValue(UsersEmail::createFromDiscriminatorValue)); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("image", (n) -> { this.setImage(n.getObjectValue(UsersImage::createFromDiscriminatorValue)); });
        deserializerMap.put("name", (n) -> { this.setName(n.getObjectValue(UsersName::createFromDiscriminatorValue)); });
        deserializerMap.put("phone", (n) -> { this.setPhone(n.getObjectValue(UsersPhone::createFromDiscriminatorValue)); });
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
     * @return a {@link UsersImage}
     */
    @jakarta.annotation.Nullable
    public UsersImage getImage() {
        return this.image;
    }
    /**
     * Gets the name property value. The name property
     * @return a {@link UsersName}
     */
    @jakarta.annotation.Nullable
    public UsersName getName() {
        return this.name;
    }
    /**
     * Gets the phone property value. The phone property
     * @return a {@link UsersPhone}
     */
    @jakarta.annotation.Nullable
    public UsersPhone getPhone() {
        return this.phone;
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
        writer.writeObjectValue("phone", this.getPhone());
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
    public void setEmail(@jakarta.annotation.Nullable final UsersEmail value) {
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
    public void setImage(@jakarta.annotation.Nullable final UsersImage value) {
        this.image = value;
    }
    /**
     * Sets the name property value. The name property
     * @param value Value to set for the name property.
     */
    public void setName(@jakarta.annotation.Nullable final UsersName value) {
        this.name = value;
    }
    /**
     * Sets the phone property value. The phone property
     * @param value Value to set for the phone property.
     */
    public void setPhone(@jakarta.annotation.Nullable final UsersPhone value) {
        this.phone = value;
    }
    /**
     * Composed type wrapper for classes {@link String}, {@link UsersEmailMember1}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class UsersEmail implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Composed type representation for type {@link UsersEmailMember1}
         */
        private UsersEmailMember1 usersEmailMember1;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link UsersEmail}
         */
        @jakarta.annotation.Nonnull
        public static UsersEmail createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final UsersEmail result = new UsersEmail();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setUsersEmailMember1(new UsersEmailMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getUsersEmailMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getUsersEmailMember1());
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
         * Gets the users_emailMember1 property value. Composed type representation for type {@link UsersEmailMember1}
         * @return a {@link UsersEmailMember1}
         */
        @jakarta.annotation.Nullable
        public UsersEmailMember1 getUsersEmailMember1() {
            return this.usersEmailMember1;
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
                writer.writeObjectValue(null, this.getUsersEmailMember1());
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
         * Sets the users_emailMember1 property value. Composed type representation for type {@link UsersEmailMember1}
         * @param value Value to set for the users_emailMember1 property.
         */
        public void setUsersEmailMember1(@jakarta.annotation.Nullable final UsersEmailMember1 value) {
            this.usersEmailMember1 = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link String}, {@link UsersImageMember1}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class UsersImage implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Composed type representation for type {@link UsersImageMember1}
         */
        private UsersImageMember1 usersImageMember1;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link UsersImage}
         */
        @jakarta.annotation.Nonnull
        public static UsersImage createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final UsersImage result = new UsersImage();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setUsersImageMember1(new UsersImageMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getUsersImageMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getUsersImageMember1());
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
         * Gets the users_imageMember1 property value. Composed type representation for type {@link UsersImageMember1}
         * @return a {@link UsersImageMember1}
         */
        @jakarta.annotation.Nullable
        public UsersImageMember1 getUsersImageMember1() {
            return this.usersImageMember1;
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
                writer.writeObjectValue(null, this.getUsersImageMember1());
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
         * Sets the users_imageMember1 property value. Composed type representation for type {@link UsersImageMember1}
         * @param value Value to set for the users_imageMember1 property.
         */
        public void setUsersImageMember1(@jakarta.annotation.Nullable final UsersImageMember1 value) {
            this.usersImageMember1 = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link String}, {@link UsersNameMember1}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class UsersName implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Composed type representation for type {@link UsersNameMember1}
         */
        private UsersNameMember1 usersNameMember1;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link UsersName}
         */
        @jakarta.annotation.Nonnull
        public static UsersName createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final UsersName result = new UsersName();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setUsersNameMember1(new UsersNameMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getUsersNameMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getUsersNameMember1());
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
         * Gets the users_nameMember1 property value. Composed type representation for type {@link UsersNameMember1}
         * @return a {@link UsersNameMember1}
         */
        @jakarta.annotation.Nullable
        public UsersNameMember1 getUsersNameMember1() {
            return this.usersNameMember1;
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
                writer.writeObjectValue(null, this.getUsersNameMember1());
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
         * Sets the users_nameMember1 property value. Composed type representation for type {@link UsersNameMember1}
         * @param value Value to set for the users_nameMember1 property.
         */
        public void setUsersNameMember1(@jakarta.annotation.Nullable final UsersNameMember1 value) {
            this.usersNameMember1 = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link String}, {@link UsersPhoneMember1}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class UsersPhone implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Composed type representation for type {@link UsersPhoneMember1}
         */
        private UsersPhoneMember1 usersPhoneMember1;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link UsersPhone}
         */
        @jakarta.annotation.Nonnull
        public static UsersPhone createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final UsersPhone result = new UsersPhone();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setUsersPhoneMember1(new UsersPhoneMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getUsersPhoneMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getUsersPhoneMember1());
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
         * Gets the users_phoneMember1 property value. Composed type representation for type {@link UsersPhoneMember1}
         * @return a {@link UsersPhoneMember1}
         */
        @jakarta.annotation.Nullable
        public UsersPhoneMember1 getUsersPhoneMember1() {
            return this.usersPhoneMember1;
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
                writer.writeObjectValue(null, this.getUsersPhoneMember1());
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
         * Sets the users_phoneMember1 property value. Composed type representation for type {@link UsersPhoneMember1}
         * @param value Value to set for the users_phoneMember1 property.
         */
        public void setUsersPhoneMember1(@jakarta.annotation.Nullable final UsersPhoneMember1 value) {
            this.usersPhoneMember1 = value;
        }
    }
}
