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
public class PhysicalCheckPostRequestBody implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The checkId property
     */
    private String checkId;
    /**
     * The installationId property
     */
    private String installationId;
    /**
     * The ndefUrl property
     */
    private PhysicalCheckPostRequestBodyNdefUrl ndefUrl;
    /**
     * The occurredAt property
     */
    private OffsetDateTime occurredAt;
    /**
     * The outcome property
     */
    private PhysicalCheckPostRequestBodyOutcome outcome;
    /**
     * The physicalBalance property
     */
    private Double physicalBalance;
    /**
     * The physicalBalanceBefore property
     */
    private Double physicalBalanceBefore;
    /**
     * The tag property
     */
    private String tag;
    /**
     * Instantiates a new {@link PhysicalCheckPostRequestBody} and sets the default values.
     */
    public PhysicalCheckPostRequestBody() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link PhysicalCheckPostRequestBody}
     */
    @jakarta.annotation.Nonnull
    public static PhysicalCheckPostRequestBody createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new PhysicalCheckPostRequestBody();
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
     * Gets the checkId property value. The checkId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCheckId() {
        return this.checkId;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(8);
        deserializerMap.put("checkId", (n) -> { this.setCheckId(n.getStringValue()); });
        deserializerMap.put("installationId", (n) -> { this.setInstallationId(n.getStringValue()); });
        deserializerMap.put("ndefUrl", (n) -> { this.setNdefUrl(n.getObjectValue(PhysicalCheckPostRequestBodyNdefUrl::createFromDiscriminatorValue)); });
        deserializerMap.put("occurredAt", (n) -> { this.setOccurredAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("outcome", (n) -> { this.setOutcome(n.getEnumValue(PhysicalCheckPostRequestBodyOutcome::forValue)); });
        deserializerMap.put("physicalBalance", (n) -> { this.setPhysicalBalance(n.getDoubleValue()); });
        deserializerMap.put("physicalBalanceBefore", (n) -> { this.setPhysicalBalanceBefore(n.getDoubleValue()); });
        deserializerMap.put("tag", (n) -> { this.setTag(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the installationId property value. The installationId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getInstallationId() {
        return this.installationId;
    }
    /**
     * Gets the ndefUrl property value. The ndefUrl property
     * @return a {@link PhysicalCheckPostRequestBodyNdefUrl}
     */
    @jakarta.annotation.Nullable
    public PhysicalCheckPostRequestBodyNdefUrl getNdefUrl() {
        return this.ndefUrl;
    }
    /**
     * Gets the occurredAt property value. The occurredAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getOccurredAt() {
        return this.occurredAt;
    }
    /**
     * Gets the outcome property value. The outcome property
     * @return a {@link PhysicalCheckPostRequestBodyOutcome}
     */
    @jakarta.annotation.Nullable
    public PhysicalCheckPostRequestBodyOutcome getOutcome() {
        return this.outcome;
    }
    /**
     * Gets the physicalBalance property value. The physicalBalance property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getPhysicalBalance() {
        return this.physicalBalance;
    }
    /**
     * Gets the physicalBalanceBefore property value. The physicalBalanceBefore property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getPhysicalBalanceBefore() {
        return this.physicalBalanceBefore;
    }
    /**
     * Gets the tag property value. The tag property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getTag() {
        return this.tag;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("checkId", this.getCheckId());
        writer.writeStringValue("installationId", this.getInstallationId());
        writer.writeObjectValue("ndefUrl", this.getNdefUrl());
        writer.writeOffsetDateTimeValue("occurredAt", this.getOccurredAt());
        writer.writeEnumValue("outcome", this.getOutcome());
        writer.writeDoubleValue("physicalBalance", this.getPhysicalBalance());
        writer.writeDoubleValue("physicalBalanceBefore", this.getPhysicalBalanceBefore());
        writer.writeStringValue("tag", this.getTag());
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
     * Sets the checkId property value. The checkId property
     * @param value Value to set for the checkId property.
     */
    public void setCheckId(@jakarta.annotation.Nullable final String value) {
        this.checkId = value;
    }
    /**
     * Sets the installationId property value. The installationId property
     * @param value Value to set for the installationId property.
     */
    public void setInstallationId(@jakarta.annotation.Nullable final String value) {
        this.installationId = value;
    }
    /**
     * Sets the ndefUrl property value. The ndefUrl property
     * @param value Value to set for the ndefUrl property.
     */
    public void setNdefUrl(@jakarta.annotation.Nullable final PhysicalCheckPostRequestBodyNdefUrl value) {
        this.ndefUrl = value;
    }
    /**
     * Sets the occurredAt property value. The occurredAt property
     * @param value Value to set for the occurredAt property.
     */
    public void setOccurredAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.occurredAt = value;
    }
    /**
     * Sets the outcome property value. The outcome property
     * @param value Value to set for the outcome property.
     */
    public void setOutcome(@jakarta.annotation.Nullable final PhysicalCheckPostRequestBodyOutcome value) {
        this.outcome = value;
    }
    /**
     * Sets the physicalBalance property value. The physicalBalance property
     * @param value Value to set for the physicalBalance property.
     */
    public void setPhysicalBalance(@jakarta.annotation.Nullable final Double value) {
        this.physicalBalance = value;
    }
    /**
     * Sets the physicalBalanceBefore property value. The physicalBalanceBefore property
     * @param value Value to set for the physicalBalanceBefore property.
     */
    public void setPhysicalBalanceBefore(@jakarta.annotation.Nullable final Double value) {
        this.physicalBalanceBefore = value;
    }
    /**
     * Sets the tag property value. The tag property
     * @param value Value to set for the tag property.
     */
    public void setTag(@jakarta.annotation.Nullable final String value) {
        this.tag = value;
    }
    /**
     * Composed type wrapper for classes {@link PhysicalCheckPostRequestBodyNdefUrlMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class PhysicalCheckPostRequestBodyNdefUrl implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link PhysicalCheckPostRequestBodyNdefUrlMember1}
         */
        private PhysicalCheckPostRequestBodyNdefUrlMember1 physicalCheckPostRequestBodyNdefUrlMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link PhysicalCheckPostRequestBodyNdefUrl}
         */
        @jakarta.annotation.Nonnull
        public static PhysicalCheckPostRequestBodyNdefUrl createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final PhysicalCheckPostRequestBodyNdefUrl result = new PhysicalCheckPostRequestBodyNdefUrl();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setPhysicalCheckPostRequestBodyNdefUrlMember1(new PhysicalCheckPostRequestBodyNdefUrlMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getPhysicalCheckPostRequestBodyNdefUrlMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getPhysicalCheckPostRequestBodyNdefUrlMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the physicalCheckPostRequestBody_ndefUrlMember1 property value. Composed type representation for type {@link PhysicalCheckPostRequestBodyNdefUrlMember1}
         * @return a {@link PhysicalCheckPostRequestBodyNdefUrlMember1}
         */
        @jakarta.annotation.Nullable
        public PhysicalCheckPostRequestBodyNdefUrlMember1 getPhysicalCheckPostRequestBodyNdefUrlMember1() {
            return this.physicalCheckPostRequestBodyNdefUrlMember1;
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
                writer.writeObjectValue(null, this.getPhysicalCheckPostRequestBodyNdefUrlMember1());
            }
        }
        /**
         * Sets the physicalCheckPostRequestBody_ndefUrlMember1 property value. Composed type representation for type {@link PhysicalCheckPostRequestBodyNdefUrlMember1}
         * @param value Value to set for the physicalCheckPostRequestBody_ndefUrlMember1 property.
         */
        public void setPhysicalCheckPostRequestBodyNdefUrlMember1(@jakarta.annotation.Nullable final PhysicalCheckPostRequestBodyNdefUrlMember1 value) {
            this.physicalCheckPostRequestBodyNdefUrlMember1 = value;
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
