package eu.tillor.sdk.generated.orgs.item.nfctags.tap;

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
public class TapPostRequestBody implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The amount property
     */
    private Double amount;
    /**
     * The cardBalance property
     */
    private Double cardBalance;
    /**
     * The description property
     */
    private TapPostRequestBodyDescription description;
    /**
     * The installationId property
     */
    private String installationId;
    /**
     * The occurredAt property
     */
    private OffsetDateTime occurredAt;
    /**
     * The requiresCardWrite property
     */
    private Boolean requiresCardWrite;
    /**
     * The tag property
     */
    private String tag;
    /**
     * The tapId property
     */
    private String tapId;
    /**
     * The transactionId property
     */
    private String transactionId;
    /**
     * Instantiates a new {@link TapPostRequestBody} and sets the default values.
     */
    public TapPostRequestBody() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link TapPostRequestBody}
     */
    @jakarta.annotation.Nonnull
    public static TapPostRequestBody createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new TapPostRequestBody();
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
     * Gets the amount property value. The amount property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getAmount() {
        return this.amount;
    }
    /**
     * Gets the cardBalance property value. The cardBalance property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getCardBalance() {
        return this.cardBalance;
    }
    /**
     * Gets the description property value. The description property
     * @return a {@link TapPostRequestBodyDescription}
     */
    @jakarta.annotation.Nullable
    public TapPostRequestBodyDescription getDescription() {
        return this.description;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(9);
        deserializerMap.put("amount", (n) -> { this.setAmount(n.getDoubleValue()); });
        deserializerMap.put("cardBalance", (n) -> { this.setCardBalance(n.getDoubleValue()); });
        deserializerMap.put("description", (n) -> { this.setDescription(n.getObjectValue(TapPostRequestBodyDescription::createFromDiscriminatorValue)); });
        deserializerMap.put("installationId", (n) -> { this.setInstallationId(n.getStringValue()); });
        deserializerMap.put("occurredAt", (n) -> { this.setOccurredAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("requiresCardWrite", (n) -> { this.setRequiresCardWrite(n.getBooleanValue()); });
        deserializerMap.put("tag", (n) -> { this.setTag(n.getStringValue()); });
        deserializerMap.put("tapId", (n) -> { this.setTapId(n.getStringValue()); });
        deserializerMap.put("transactionId", (n) -> { this.setTransactionId(n.getStringValue()); });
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
     * Gets the occurredAt property value. The occurredAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getOccurredAt() {
        return this.occurredAt;
    }
    /**
     * Gets the requiresCardWrite property value. The requiresCardWrite property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getRequiresCardWrite() {
        return this.requiresCardWrite;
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
     * Gets the tapId property value. The tapId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getTapId() {
        return this.tapId;
    }
    /**
     * Gets the transactionId property value. The transactionId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getTransactionId() {
        return this.transactionId;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeDoubleValue("amount", this.getAmount());
        writer.writeDoubleValue("cardBalance", this.getCardBalance());
        writer.writeObjectValue("description", this.getDescription());
        writer.writeStringValue("installationId", this.getInstallationId());
        writer.writeOffsetDateTimeValue("occurredAt", this.getOccurredAt());
        writer.writeBooleanValue("requiresCardWrite", this.getRequiresCardWrite());
        writer.writeStringValue("tag", this.getTag());
        writer.writeStringValue("tapId", this.getTapId());
        writer.writeStringValue("transactionId", this.getTransactionId());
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
     * Sets the amount property value. The amount property
     * @param value Value to set for the amount property.
     */
    public void setAmount(@jakarta.annotation.Nullable final Double value) {
        this.amount = value;
    }
    /**
     * Sets the cardBalance property value. The cardBalance property
     * @param value Value to set for the cardBalance property.
     */
    public void setCardBalance(@jakarta.annotation.Nullable final Double value) {
        this.cardBalance = value;
    }
    /**
     * Sets the description property value. The description property
     * @param value Value to set for the description property.
     */
    public void setDescription(@jakarta.annotation.Nullable final TapPostRequestBodyDescription value) {
        this.description = value;
    }
    /**
     * Sets the installationId property value. The installationId property
     * @param value Value to set for the installationId property.
     */
    public void setInstallationId(@jakarta.annotation.Nullable final String value) {
        this.installationId = value;
    }
    /**
     * Sets the occurredAt property value. The occurredAt property
     * @param value Value to set for the occurredAt property.
     */
    public void setOccurredAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.occurredAt = value;
    }
    /**
     * Sets the requiresCardWrite property value. The requiresCardWrite property
     * @param value Value to set for the requiresCardWrite property.
     */
    public void setRequiresCardWrite(@jakarta.annotation.Nullable final Boolean value) {
        this.requiresCardWrite = value;
    }
    /**
     * Sets the tag property value. The tag property
     * @param value Value to set for the tag property.
     */
    public void setTag(@jakarta.annotation.Nullable final String value) {
        this.tag = value;
    }
    /**
     * Sets the tapId property value. The tapId property
     * @param value Value to set for the tapId property.
     */
    public void setTapId(@jakarta.annotation.Nullable final String value) {
        this.tapId = value;
    }
    /**
     * Sets the transactionId property value. The transactionId property
     * @param value Value to set for the transactionId property.
     */
    public void setTransactionId(@jakarta.annotation.Nullable final String value) {
        this.transactionId = value;
    }
    /**
     * Composed type wrapper for classes {@link String}, {@link TapPostRequestBodyDescriptionMember1}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class TapPostRequestBodyDescription implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Composed type representation for type {@link TapPostRequestBodyDescriptionMember1}
         */
        private TapPostRequestBodyDescriptionMember1 tapPostRequestBodyDescriptionMember1;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link TapPostRequestBodyDescription}
         */
        @jakarta.annotation.Nonnull
        public static TapPostRequestBodyDescription createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final TapPostRequestBodyDescription result = new TapPostRequestBodyDescription();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setTapPostRequestBodyDescriptionMember1(new TapPostRequestBodyDescriptionMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getTapPostRequestBodyDescriptionMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getTapPostRequestBodyDescriptionMember1());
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
         * Gets the tapPostRequestBody_descriptionMember1 property value. Composed type representation for type {@link TapPostRequestBodyDescriptionMember1}
         * @return a {@link TapPostRequestBodyDescriptionMember1}
         */
        @jakarta.annotation.Nullable
        public TapPostRequestBodyDescriptionMember1 getTapPostRequestBodyDescriptionMember1() {
            return this.tapPostRequestBodyDescriptionMember1;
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
                writer.writeObjectValue(null, this.getTapPostRequestBodyDescriptionMember1());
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
         * Sets the tapPostRequestBody_descriptionMember1 property value. Composed type representation for type {@link TapPostRequestBodyDescriptionMember1}
         * @param value Value to set for the tapPostRequestBody_descriptionMember1 property.
         */
        public void setTapPostRequestBodyDescriptionMember1(@jakarta.annotation.Nullable final TapPostRequestBodyDescriptionMember1 value) {
            this.tapPostRequestBodyDescriptionMember1 = value;
        }
    }
}
