package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.ComposedTypeWrapper;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class MandateAgreementWithCustomerAndMandateAndSignedDocumentSignedDocumentUserMetadataMember1 implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The aiSuggestedCustomerId property
     */
    private String aiSuggestedCustomerId;
    /**
     * The aiSuggestedCustomerSimilarity property
     */
    private Double aiSuggestedCustomerSimilarity;
    /**
     * The aiSuggestedInsuranceExpirationDate property
     */
    private MandateAgreementWithCustomerAndMandateAndSignedDocumentSignedDocumentUserMetadataMember1AiSuggestedInsuranceExpirationDate aiSuggestedInsuranceExpirationDate;
    /**
     * The comments property
     */
    private String comments;
    /**
     * The documentType property
     */
    private String documentType;
    /**
     * The insuranceExpiryDate property
     */
    private MandateAgreementWithCustomerAndMandateAndSignedDocumentSignedDocumentUserMetadataMember1InsuranceExpiryDate insuranceExpiryDate;
    /**
     * Instantiates a new {@link MandateAgreementWithCustomerAndMandateAndSignedDocumentSignedDocumentUserMetadataMember1} and sets the default values.
     */
    public MandateAgreementWithCustomerAndMandateAndSignedDocumentSignedDocumentUserMetadataMember1() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link MandateAgreementWithCustomerAndMandateAndSignedDocumentSignedDocumentUserMetadataMember1}
     */
    @jakarta.annotation.Nonnull
    public static MandateAgreementWithCustomerAndMandateAndSignedDocumentSignedDocumentUserMetadataMember1 createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new MandateAgreementWithCustomerAndMandateAndSignedDocumentSignedDocumentUserMetadataMember1();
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
     * Gets the aiSuggestedCustomerId property value. The aiSuggestedCustomerId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getAiSuggestedCustomerId() {
        return this.aiSuggestedCustomerId;
    }
    /**
     * Gets the aiSuggestedCustomerSimilarity property value. The aiSuggestedCustomerSimilarity property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getAiSuggestedCustomerSimilarity() {
        return this.aiSuggestedCustomerSimilarity;
    }
    /**
     * Gets the aiSuggestedInsuranceExpirationDate property value. The aiSuggestedInsuranceExpirationDate property
     * @return a {@link MandateAgreementWithCustomerAndMandateAndSignedDocumentSignedDocumentUserMetadataMember1AiSuggestedInsuranceExpirationDate}
     */
    @jakarta.annotation.Nullable
    public MandateAgreementWithCustomerAndMandateAndSignedDocumentSignedDocumentUserMetadataMember1AiSuggestedInsuranceExpirationDate getAiSuggestedInsuranceExpirationDate() {
        return this.aiSuggestedInsuranceExpirationDate;
    }
    /**
     * Gets the comments property value. The comments property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getComments() {
        return this.comments;
    }
    /**
     * Gets the documentType property value. The documentType property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getDocumentType() {
        return this.documentType;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(6);
        deserializerMap.put("aiSuggestedCustomerId", (n) -> { this.setAiSuggestedCustomerId(n.getStringValue()); });
        deserializerMap.put("aiSuggestedCustomerSimilarity", (n) -> { this.setAiSuggestedCustomerSimilarity(n.getDoubleValue()); });
        deserializerMap.put("aiSuggestedInsuranceExpirationDate", (n) -> { this.setAiSuggestedInsuranceExpirationDate(n.getObjectValue(MandateAgreementWithCustomerAndMandateAndSignedDocumentSignedDocumentUserMetadataMember1AiSuggestedInsuranceExpirationDate::createFromDiscriminatorValue)); });
        deserializerMap.put("comments", (n) -> { this.setComments(n.getStringValue()); });
        deserializerMap.put("documentType", (n) -> { this.setDocumentType(n.getStringValue()); });
        deserializerMap.put("insuranceExpiryDate", (n) -> { this.setInsuranceExpiryDate(n.getObjectValue(MandateAgreementWithCustomerAndMandateAndSignedDocumentSignedDocumentUserMetadataMember1InsuranceExpiryDate::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the insuranceExpiryDate property value. The insuranceExpiryDate property
     * @return a {@link MandateAgreementWithCustomerAndMandateAndSignedDocumentSignedDocumentUserMetadataMember1InsuranceExpiryDate}
     */
    @jakarta.annotation.Nullable
    public MandateAgreementWithCustomerAndMandateAndSignedDocumentSignedDocumentUserMetadataMember1InsuranceExpiryDate getInsuranceExpiryDate() {
        return this.insuranceExpiryDate;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("aiSuggestedCustomerId", this.getAiSuggestedCustomerId());
        writer.writeDoubleValue("aiSuggestedCustomerSimilarity", this.getAiSuggestedCustomerSimilarity());
        writer.writeObjectValue("aiSuggestedInsuranceExpirationDate", this.getAiSuggestedInsuranceExpirationDate());
        writer.writeStringValue("comments", this.getComments());
        writer.writeStringValue("documentType", this.getDocumentType());
        writer.writeObjectValue("insuranceExpiryDate", this.getInsuranceExpiryDate());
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
     * Sets the aiSuggestedCustomerId property value. The aiSuggestedCustomerId property
     * @param value Value to set for the aiSuggestedCustomerId property.
     */
    public void setAiSuggestedCustomerId(@jakarta.annotation.Nullable final String value) {
        this.aiSuggestedCustomerId = value;
    }
    /**
     * Sets the aiSuggestedCustomerSimilarity property value. The aiSuggestedCustomerSimilarity property
     * @param value Value to set for the aiSuggestedCustomerSimilarity property.
     */
    public void setAiSuggestedCustomerSimilarity(@jakarta.annotation.Nullable final Double value) {
        this.aiSuggestedCustomerSimilarity = value;
    }
    /**
     * Sets the aiSuggestedInsuranceExpirationDate property value. The aiSuggestedInsuranceExpirationDate property
     * @param value Value to set for the aiSuggestedInsuranceExpirationDate property.
     */
    public void setAiSuggestedInsuranceExpirationDate(@jakarta.annotation.Nullable final MandateAgreementWithCustomerAndMandateAndSignedDocumentSignedDocumentUserMetadataMember1AiSuggestedInsuranceExpirationDate value) {
        this.aiSuggestedInsuranceExpirationDate = value;
    }
    /**
     * Sets the comments property value. The comments property
     * @param value Value to set for the comments property.
     */
    public void setComments(@jakarta.annotation.Nullable final String value) {
        this.comments = value;
    }
    /**
     * Sets the documentType property value. The documentType property
     * @param value Value to set for the documentType property.
     */
    public void setDocumentType(@jakarta.annotation.Nullable final String value) {
        this.documentType = value;
    }
    /**
     * Sets the insuranceExpiryDate property value. The insuranceExpiryDate property
     * @param value Value to set for the insuranceExpiryDate property.
     */
    public void setInsuranceExpiryDate(@jakarta.annotation.Nullable final MandateAgreementWithCustomerAndMandateAndSignedDocumentSignedDocumentUserMetadataMember1InsuranceExpiryDate value) {
        this.insuranceExpiryDate = value;
    }
    /**
     * Composed type wrapper for classes {@link OffsetDateTime}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class MandateAgreementWithCustomerAndMandateAndSignedDocumentSignedDocumentUserMetadataMember1AiSuggestedInsuranceExpirationDate implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link OffsetDateTime}
         */
        private OffsetDateTime dateTimeOffset;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link MandateAgreementWithCustomerAndMandateAndSignedDocumentSignedDocumentUserMetadataMember1AiSuggestedInsuranceExpirationDate}
         */
        @jakarta.annotation.Nonnull
        public static MandateAgreementWithCustomerAndMandateAndSignedDocumentSignedDocumentUserMetadataMember1AiSuggestedInsuranceExpirationDate createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final MandateAgreementWithCustomerAndMandateAndSignedDocumentSignedDocumentUserMetadataMember1AiSuggestedInsuranceExpirationDate result = new MandateAgreementWithCustomerAndMandateAndSignedDocumentSignedDocumentUserMetadataMember1AiSuggestedInsuranceExpirationDate();
            if (parseNode.getOffsetDateTimeValue() != null) {
                result.setDateTimeOffset(parseNode.getOffsetDateTimeValue());
            } else if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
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
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            if (this.getDateTimeOffset() != null) {
                writer.writeOffsetDateTimeValue(null, this.getDateTimeOffset());
            } else if (this.getString() != null) {
                writer.writeStringValue(null, this.getString());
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
         * Sets the string property value. Composed type representation for type {@link String}
         * @param value Value to set for the string property.
         */
        public void setString(@jakarta.annotation.Nullable final String value) {
            this.string = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link OffsetDateTime}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class MandateAgreementWithCustomerAndMandateAndSignedDocumentSignedDocumentUserMetadataMember1InsuranceExpiryDate implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link OffsetDateTime}
         */
        private OffsetDateTime dateTimeOffset;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link MandateAgreementWithCustomerAndMandateAndSignedDocumentSignedDocumentUserMetadataMember1InsuranceExpiryDate}
         */
        @jakarta.annotation.Nonnull
        public static MandateAgreementWithCustomerAndMandateAndSignedDocumentSignedDocumentUserMetadataMember1InsuranceExpiryDate createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final MandateAgreementWithCustomerAndMandateAndSignedDocumentSignedDocumentUserMetadataMember1InsuranceExpiryDate result = new MandateAgreementWithCustomerAndMandateAndSignedDocumentSignedDocumentUserMetadataMember1InsuranceExpiryDate();
            if (parseNode.getOffsetDateTimeValue() != null) {
                result.setDateTimeOffset(parseNode.getOffsetDateTimeValue());
            } else if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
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
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            if (this.getDateTimeOffset() != null) {
                writer.writeOffsetDateTimeValue(null, this.getDateTimeOffset());
            } else if (this.getString() != null) {
                writer.writeStringValue(null, this.getString());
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
         * Sets the string property value. Composed type representation for type {@link String}
         * @param value Value to set for the string property.
         */
        public void setString(@jakarta.annotation.Nullable final String value) {
            this.string = value;
        }
    }
}
