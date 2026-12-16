package eu.tillor.sdk.generated.orgs.item.nfctags.registerprovision;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.ComposedTypeWrapper;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.ParseNodeHelper;
import com.microsoft.kiota.serialization.SerializationWriter;
import com.microsoft.kiota.serialization.UntypedNode;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class RegisterProvisionPostResponseTag implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The balance property
     */
    private Double balance;
    /**
     * The blockedAt property
     */
    private RegisterProvisionPostResponseTagBlockedAt blockedAt;
    /**
     * The createdAt property
     */
    private OffsetDateTime createdAt;
    /**
     * The customerId property
     */
    private RegisterProvisionPostResponseTagCustomerId customerId;
    /**
     * The displayName property
     */
    private RegisterProvisionPostResponseTagDisplayName displayName;
    /**
     * The id property
     */
    private String id;
    /**
     * The metadata property
     */
    private Object metadata;
    /**
     * The uid property
     */
    private String uid;
    /**
     * The updatedAt property
     */
    private OffsetDateTime updatedAt;
    /**
     * Instantiates a new {@link RegisterProvisionPostResponseTag} and sets the default values.
     */
    public RegisterProvisionPostResponseTag() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link RegisterProvisionPostResponseTag}
     */
    @jakarta.annotation.Nonnull
    public static RegisterProvisionPostResponseTag createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new RegisterProvisionPostResponseTag();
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
     * Gets the balance property value. The balance property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getBalance() {
        return this.balance;
    }
    /**
     * Gets the blockedAt property value. The blockedAt property
     * @return a {@link RegisterProvisionPostResponseTagBlockedAt}
     */
    @jakarta.annotation.Nullable
    public RegisterProvisionPostResponseTagBlockedAt getBlockedAt() {
        return this.blockedAt;
    }
    /**
     * Gets the createdAt property value. The createdAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getCreatedAt() {
        return this.createdAt;
    }
    /**
     * Gets the customerId property value. The customerId property
     * @return a {@link RegisterProvisionPostResponseTagCustomerId}
     */
    @jakarta.annotation.Nullable
    public RegisterProvisionPostResponseTagCustomerId getCustomerId() {
        return this.customerId;
    }
    /**
     * Gets the displayName property value. The displayName property
     * @return a {@link RegisterProvisionPostResponseTagDisplayName}
     */
    @jakarta.annotation.Nullable
    public RegisterProvisionPostResponseTagDisplayName getDisplayName() {
        return this.displayName;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(9);
        deserializerMap.put("balance", (n) -> { this.setBalance(n.getDoubleValue()); });
        deserializerMap.put("blockedAt", (n) -> { this.setBlockedAt(n.getObjectValue(RegisterProvisionPostResponseTagBlockedAt::createFromDiscriminatorValue)); });
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("customerId", (n) -> { this.setCustomerId(n.getObjectValue(RegisterProvisionPostResponseTagCustomerId::createFromDiscriminatorValue)); });
        deserializerMap.put("displayName", (n) -> { this.setDisplayName(n.getObjectValue(RegisterProvisionPostResponseTagDisplayName::createFromDiscriminatorValue)); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("metadata", (n) -> { this.setMetadata(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        deserializerMap.put("uid", (n) -> { this.setUid(n.getStringValue()); });
        deserializerMap.put("updatedAt", (n) -> { this.setUpdatedAt(n.getOffsetDateTimeValue()); });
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
     * Gets the metadata property value. The metadata property
     * @return a {@link Object}: a Map, List, String, Number, Boolean or null
     */
    @jakarta.annotation.Nullable
    public Object getMetadata() {
        return this.metadata;
    }
    /**
     * Gets the uid property value. The uid property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getUid() {
        return this.uid;
    }
    /**
     * Gets the updatedAt property value. The updatedAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getUpdatedAt() {
        return this.updatedAt;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeDoubleValue("balance", this.getBalance());
        writer.writeObjectValue("blockedAt", this.getBlockedAt());
        writer.writeOffsetDateTimeValue("createdAt", this.getCreatedAt());
        writer.writeObjectValue("customerId", this.getCustomerId());
        writer.writeObjectValue("displayName", this.getDisplayName());
        writer.writeStringValue("id", this.getId());
        writer.writeObjectValue("metadata", eu.tillor.sdk.internal.Json.toNode(this.getMetadata()));
        writer.writeStringValue("uid", this.getUid());
        writer.writeOffsetDateTimeValue("updatedAt", this.getUpdatedAt());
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
     * Sets the balance property value. The balance property
     * @param value Value to set for the balance property.
     */
    public void setBalance(@jakarta.annotation.Nullable final Double value) {
        this.balance = value;
    }
    /**
     * Sets the blockedAt property value. The blockedAt property
     * @param value Value to set for the blockedAt property.
     */
    public void setBlockedAt(@jakarta.annotation.Nullable final RegisterProvisionPostResponseTagBlockedAt value) {
        this.blockedAt = value;
    }
    /**
     * Sets the createdAt property value. The createdAt property
     * @param value Value to set for the createdAt property.
     */
    public void setCreatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.createdAt = value;
    }
    /**
     * Sets the customerId property value. The customerId property
     * @param value Value to set for the customerId property.
     */
    public void setCustomerId(@jakarta.annotation.Nullable final RegisterProvisionPostResponseTagCustomerId value) {
        this.customerId = value;
    }
    /**
     * Sets the displayName property value. The displayName property
     * @param value Value to set for the displayName property.
     */
    public void setDisplayName(@jakarta.annotation.Nullable final RegisterProvisionPostResponseTagDisplayName value) {
        this.displayName = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the metadata property value. The metadata property
     * @param value Value to set for the metadata property.
     */
    public void setMetadata(@jakarta.annotation.Nullable final Object value) {
        this.metadata = value;
    }
    /**
     * Sets the uid property value. The uid property
     * @param value Value to set for the uid property.
     */
    public void setUid(@jakarta.annotation.Nullable final String value) {
        this.uid = value;
    }
    /**
     * Sets the updatedAt property value. The updatedAt property
     * @param value Value to set for the updatedAt property.
     */
    public void setUpdatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.updatedAt = value;
    }
    /**
     * Composed type wrapper for classes {@link OffsetDateTime}, {@link RegisterProvisionPostResponseTagBlockedAtMember1}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class RegisterProvisionPostResponseTagBlockedAt implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link OffsetDateTime}
         */
        private OffsetDateTime dateTimeOffset;
        /**
         * Composed type representation for type {@link RegisterProvisionPostResponseTagBlockedAtMember1}
         */
        private RegisterProvisionPostResponseTagBlockedAtMember1 registerProvisionPostResponseTagBlockedAtMember1;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link RegisterProvisionPostResponseTagBlockedAt}
         */
        @jakarta.annotation.Nonnull
        public static RegisterProvisionPostResponseTagBlockedAt createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final RegisterProvisionPostResponseTagBlockedAt result = new RegisterProvisionPostResponseTagBlockedAt();
            if (parseNode.getOffsetDateTimeValue() != null) {
                result.setDateTimeOffset(parseNode.getOffsetDateTimeValue());
            } else {
                result.setRegisterProvisionPostResponseTagBlockedAtMember1(new RegisterProvisionPostResponseTagBlockedAtMember1());
            }
            return result;
        }
        /**
         * Gets the DateTimeOffset property value. Composed type representation for type {@link OffsetDateTime}
         * @return a {@link OffsetDateTime}
         */
        @jakarta.annotation.Nullable
        public OffsetDateTime getDateTimeOffset() {
            return this.dateTimeOffset;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getRegisterProvisionPostResponseTagBlockedAtMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getRegisterProvisionPostResponseTagBlockedAtMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the registerProvisionPostResponse_tag_blockedAtMember1 property value. Composed type representation for type {@link RegisterProvisionPostResponseTagBlockedAtMember1}
         * @return a {@link RegisterProvisionPostResponseTagBlockedAtMember1}
         */
        @jakarta.annotation.Nullable
        public RegisterProvisionPostResponseTagBlockedAtMember1 getRegisterProvisionPostResponseTagBlockedAtMember1() {
            return this.registerProvisionPostResponseTagBlockedAtMember1;
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            if (this.getDateTimeOffset() != null) {
                writer.writeOffsetDateTimeValue(null, this.getDateTimeOffset());
            } else {
                writer.writeObjectValue(null, this.getRegisterProvisionPostResponseTagBlockedAtMember1());
            }
        }
        /**
         * Sets the DateTimeOffset property value. Composed type representation for type {@link OffsetDateTime}
         * @param value Value to set for the DateTimeOffset property.
         */
        public void setDateTimeOffset(@jakarta.annotation.Nullable final OffsetDateTime value) {
            this.dateTimeOffset = value;
        }
        /**
         * Sets the registerProvisionPostResponse_tag_blockedAtMember1 property value. Composed type representation for type {@link RegisterProvisionPostResponseTagBlockedAtMember1}
         * @param value Value to set for the registerProvisionPostResponse_tag_blockedAtMember1 property.
         */
        public void setRegisterProvisionPostResponseTagBlockedAtMember1(@jakarta.annotation.Nullable final RegisterProvisionPostResponseTagBlockedAtMember1 value) {
            this.registerProvisionPostResponseTagBlockedAtMember1 = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link RegisterProvisionPostResponseTagCustomerIdMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class RegisterProvisionPostResponseTagCustomerId implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link RegisterProvisionPostResponseTagCustomerIdMember1}
         */
        private RegisterProvisionPostResponseTagCustomerIdMember1 registerProvisionPostResponseTagCustomerIdMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link RegisterProvisionPostResponseTagCustomerId}
         */
        @jakarta.annotation.Nonnull
        public static RegisterProvisionPostResponseTagCustomerId createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final RegisterProvisionPostResponseTagCustomerId result = new RegisterProvisionPostResponseTagCustomerId();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setRegisterProvisionPostResponseTagCustomerIdMember1(new RegisterProvisionPostResponseTagCustomerIdMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getRegisterProvisionPostResponseTagCustomerIdMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getRegisterProvisionPostResponseTagCustomerIdMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the registerProvisionPostResponse_tag_customerIdMember1 property value. Composed type representation for type {@link RegisterProvisionPostResponseTagCustomerIdMember1}
         * @return a {@link RegisterProvisionPostResponseTagCustomerIdMember1}
         */
        @jakarta.annotation.Nullable
        public RegisterProvisionPostResponseTagCustomerIdMember1 getRegisterProvisionPostResponseTagCustomerIdMember1() {
            return this.registerProvisionPostResponseTagCustomerIdMember1;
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
                writer.writeObjectValue(null, this.getRegisterProvisionPostResponseTagCustomerIdMember1());
            }
        }
        /**
         * Sets the registerProvisionPostResponse_tag_customerIdMember1 property value. Composed type representation for type {@link RegisterProvisionPostResponseTagCustomerIdMember1}
         * @param value Value to set for the registerProvisionPostResponse_tag_customerIdMember1 property.
         */
        public void setRegisterProvisionPostResponseTagCustomerIdMember1(@jakarta.annotation.Nullable final RegisterProvisionPostResponseTagCustomerIdMember1 value) {
            this.registerProvisionPostResponseTagCustomerIdMember1 = value;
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
     * Composed type wrapper for classes {@link RegisterProvisionPostResponseTagDisplayNameMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class RegisterProvisionPostResponseTagDisplayName implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link RegisterProvisionPostResponseTagDisplayNameMember1}
         */
        private RegisterProvisionPostResponseTagDisplayNameMember1 registerProvisionPostResponseTagDisplayNameMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link RegisterProvisionPostResponseTagDisplayName}
         */
        @jakarta.annotation.Nonnull
        public static RegisterProvisionPostResponseTagDisplayName createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final RegisterProvisionPostResponseTagDisplayName result = new RegisterProvisionPostResponseTagDisplayName();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setRegisterProvisionPostResponseTagDisplayNameMember1(new RegisterProvisionPostResponseTagDisplayNameMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getRegisterProvisionPostResponseTagDisplayNameMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getRegisterProvisionPostResponseTagDisplayNameMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the registerProvisionPostResponse_tag_displayNameMember1 property value. Composed type representation for type {@link RegisterProvisionPostResponseTagDisplayNameMember1}
         * @return a {@link RegisterProvisionPostResponseTagDisplayNameMember1}
         */
        @jakarta.annotation.Nullable
        public RegisterProvisionPostResponseTagDisplayNameMember1 getRegisterProvisionPostResponseTagDisplayNameMember1() {
            return this.registerProvisionPostResponseTagDisplayNameMember1;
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
                writer.writeObjectValue(null, this.getRegisterProvisionPostResponseTagDisplayNameMember1());
            }
        }
        /**
         * Sets the registerProvisionPostResponse_tag_displayNameMember1 property value. Composed type representation for type {@link RegisterProvisionPostResponseTagDisplayNameMember1}
         * @param value Value to set for the registerProvisionPostResponse_tag_displayNameMember1 property.
         */
        public void setRegisterProvisionPostResponseTagDisplayNameMember1(@jakarta.annotation.Nullable final RegisterProvisionPostResponseTagDisplayNameMember1 value) {
            this.registerProvisionPostResponseTagDisplayNameMember1 = value;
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
