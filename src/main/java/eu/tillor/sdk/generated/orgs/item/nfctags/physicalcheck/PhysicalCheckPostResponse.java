package eu.tillor.sdk.generated.orgs.item.nfctags.physicalcheck;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.ComposedTypeWrapper;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.ParseNodeHelper;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class PhysicalCheckPostResponse implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The balance property
     */
    private Double balance;
    /**
     * The personalUrl property
     */
    private String personalUrl;
    /**
     * The physicalBalance property
     */
    private PhysicalCheckPostResponsePhysicalBalance physicalBalance;
    /**
     * The physicalCheckedAt property
     */
    private PhysicalCheckPostResponsePhysicalCheckedAt physicalCheckedAt;
    /**
     * Instantiates a new {@link PhysicalCheckPostResponse} and sets the default values.
     */
    public PhysicalCheckPostResponse() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link PhysicalCheckPostResponse}
     */
    @jakarta.annotation.Nonnull
    public static PhysicalCheckPostResponse createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new PhysicalCheckPostResponse();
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
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(4);
        deserializerMap.put("balance", (n) -> { this.setBalance(n.getDoubleValue()); });
        deserializerMap.put("personalUrl", (n) -> { this.setPersonalUrl(n.getStringValue()); });
        deserializerMap.put("physicalBalance", (n) -> { this.setPhysicalBalance(n.getObjectValue(PhysicalCheckPostResponsePhysicalBalance::createFromDiscriminatorValue)); });
        deserializerMap.put("physicalCheckedAt", (n) -> { this.setPhysicalCheckedAt(n.getObjectValue(PhysicalCheckPostResponsePhysicalCheckedAt::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the personalUrl property value. The personalUrl property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getPersonalUrl() {
        return this.personalUrl;
    }
    /**
     * Gets the physicalBalance property value. The physicalBalance property
     * @return a {@link PhysicalCheckPostResponsePhysicalBalance}
     */
    @jakarta.annotation.Nullable
    public PhysicalCheckPostResponsePhysicalBalance getPhysicalBalance() {
        return this.physicalBalance;
    }
    /**
     * Gets the physicalCheckedAt property value. The physicalCheckedAt property
     * @return a {@link PhysicalCheckPostResponsePhysicalCheckedAt}
     */
    @jakarta.annotation.Nullable
    public PhysicalCheckPostResponsePhysicalCheckedAt getPhysicalCheckedAt() {
        return this.physicalCheckedAt;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeDoubleValue("balance", this.getBalance());
        writer.writeStringValue("personalUrl", this.getPersonalUrl());
        writer.writeObjectValue("physicalBalance", this.getPhysicalBalance());
        writer.writeObjectValue("physicalCheckedAt", this.getPhysicalCheckedAt());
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
     * Sets the personalUrl property value. The personalUrl property
     * @param value Value to set for the personalUrl property.
     */
    public void setPersonalUrl(@jakarta.annotation.Nullable final String value) {
        this.personalUrl = value;
    }
    /**
     * Sets the physicalBalance property value. The physicalBalance property
     * @param value Value to set for the physicalBalance property.
     */
    public void setPhysicalBalance(@jakarta.annotation.Nullable final PhysicalCheckPostResponsePhysicalBalance value) {
        this.physicalBalance = value;
    }
    /**
     * Sets the physicalCheckedAt property value. The physicalCheckedAt property
     * @param value Value to set for the physicalCheckedAt property.
     */
    public void setPhysicalCheckedAt(@jakarta.annotation.Nullable final PhysicalCheckPostResponsePhysicalCheckedAt value) {
        this.physicalCheckedAt = value;
    }
    /**
     * Composed type wrapper for classes {@link Double}, {@link PhysicalCheckPostResponsePhysicalBalanceMember1}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class PhysicalCheckPostResponsePhysicalBalance implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link Double}
         */
        private Double doubleEscaped;
        /**
         * Composed type representation for type {@link PhysicalCheckPostResponsePhysicalBalanceMember1}
         */
        private PhysicalCheckPostResponsePhysicalBalanceMember1 physicalCheckPostResponsePhysicalBalanceMember1;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link PhysicalCheckPostResponsePhysicalBalance}
         */
        @jakarta.annotation.Nonnull
        public static PhysicalCheckPostResponsePhysicalBalance createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final PhysicalCheckPostResponsePhysicalBalance result = new PhysicalCheckPostResponsePhysicalBalance();
            if (parseNode.getDoubleValue() != null) {
                result.setDouble(parseNode.getDoubleValue());
            } else {
                result.setPhysicalCheckPostResponsePhysicalBalanceMember1(new PhysicalCheckPostResponsePhysicalBalanceMember1());
            }
            return result;
        }
        /**
         * Gets the double property value. Composed type representation for type {@link Double}
         * @return a {@link Double}
         */
        @jakarta.annotation.Nullable
        public Double getDouble() {
            return this.doubleEscaped;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getPhysicalCheckPostResponsePhysicalBalanceMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getPhysicalCheckPostResponsePhysicalBalanceMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the physicalCheckPostResponse_physicalBalanceMember1 property value. Composed type representation for type {@link PhysicalCheckPostResponsePhysicalBalanceMember1}
         * @return a {@link PhysicalCheckPostResponsePhysicalBalanceMember1}
         */
        @jakarta.annotation.Nullable
        public PhysicalCheckPostResponsePhysicalBalanceMember1 getPhysicalCheckPostResponsePhysicalBalanceMember1() {
            return this.physicalCheckPostResponsePhysicalBalanceMember1;
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            if (this.getDouble() != null) {
                writer.writeDoubleValue(null, this.getDouble());
            } else {
                writer.writeObjectValue(null, this.getPhysicalCheckPostResponsePhysicalBalanceMember1());
            }
        }
        /**
         * Sets the double property value. Composed type representation for type {@link Double}
         * @param value Value to set for the double property.
         */
        public void setDouble(@jakarta.annotation.Nullable final Double value) {
            this.doubleEscaped = value;
        }
        /**
         * Sets the physicalCheckPostResponse_physicalBalanceMember1 property value. Composed type representation for type {@link PhysicalCheckPostResponsePhysicalBalanceMember1}
         * @param value Value to set for the physicalCheckPostResponse_physicalBalanceMember1 property.
         */
        public void setPhysicalCheckPostResponsePhysicalBalanceMember1(@jakarta.annotation.Nullable final PhysicalCheckPostResponsePhysicalBalanceMember1 value) {
            this.physicalCheckPostResponsePhysicalBalanceMember1 = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link OffsetDateTime}, {@link PhysicalCheckPostResponsePhysicalCheckedAtMember1}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class PhysicalCheckPostResponsePhysicalCheckedAt implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link OffsetDateTime}
         */
        private OffsetDateTime dateTimeOffset;
        /**
         * Composed type representation for type {@link PhysicalCheckPostResponsePhysicalCheckedAtMember1}
         */
        private PhysicalCheckPostResponsePhysicalCheckedAtMember1 physicalCheckPostResponsePhysicalCheckedAtMember1;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link PhysicalCheckPostResponsePhysicalCheckedAt}
         */
        @jakarta.annotation.Nonnull
        public static PhysicalCheckPostResponsePhysicalCheckedAt createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final PhysicalCheckPostResponsePhysicalCheckedAt result = new PhysicalCheckPostResponsePhysicalCheckedAt();
            if (parseNode.getOffsetDateTimeValue() != null) {
                result.setDateTimeOffset(parseNode.getOffsetDateTimeValue());
            } else {
                result.setPhysicalCheckPostResponsePhysicalCheckedAtMember1(new PhysicalCheckPostResponsePhysicalCheckedAtMember1());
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
            if (this.getPhysicalCheckPostResponsePhysicalCheckedAtMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getPhysicalCheckPostResponsePhysicalCheckedAtMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the physicalCheckPostResponse_physicalCheckedAtMember1 property value. Composed type representation for type {@link PhysicalCheckPostResponsePhysicalCheckedAtMember1}
         * @return a {@link PhysicalCheckPostResponsePhysicalCheckedAtMember1}
         */
        @jakarta.annotation.Nullable
        public PhysicalCheckPostResponsePhysicalCheckedAtMember1 getPhysicalCheckPostResponsePhysicalCheckedAtMember1() {
            return this.physicalCheckPostResponsePhysicalCheckedAtMember1;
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
                writer.writeObjectValue(null, this.getPhysicalCheckPostResponsePhysicalCheckedAtMember1());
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
         * Sets the physicalCheckPostResponse_physicalCheckedAtMember1 property value. Composed type representation for type {@link PhysicalCheckPostResponsePhysicalCheckedAtMember1}
         * @param value Value to set for the physicalCheckPostResponse_physicalCheckedAtMember1 property.
         */
        public void setPhysicalCheckPostResponsePhysicalCheckedAtMember1(@jakarta.annotation.Nullable final PhysicalCheckPostResponsePhysicalCheckedAtMember1 value) {
            this.physicalCheckPostResponsePhysicalCheckedAtMember1 = value;
        }
    }
}
