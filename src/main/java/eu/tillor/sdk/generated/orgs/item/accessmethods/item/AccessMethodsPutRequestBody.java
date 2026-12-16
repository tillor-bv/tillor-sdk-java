package eu.tillor.sdk.generated.orgs.item.accessmethods.item;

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
public class AccessMethodsPutRequestBody implements Parsable {
    /**
     * The autoConvertToLpr property
     */
    private Boolean autoConvertToLpr;
    /**
     * The brand property
     */
    private AccessMethodsPutRequestBodyBrand brand;
    /**
     * The color property
     */
    private AccessMethodsPutRequestBodyColor color;
    /**
     * The comments property
     */
    private AccessMethodsPutRequestBodyComments comments;
    /**
     * The customFields property
     */
    private AccessMethodsPutRequestBodyCustomFields customFields;
    /**
     * The doNotAutoExtend property
     */
    private Boolean doNotAutoExtend;
    /**
     * The model property
     */
    private AccessMethodsPutRequestBodyModel model;
    /**
     * The periodFrom property
     */
    private AccessMethodsPutRequestBodyPeriodFrom periodFrom;
    /**
     * The periodTo property
     */
    private AccessMethodsPutRequestBodyPeriodTo periodTo;
    /**
     * The status property
     */
    private AccessMethodsPutRequestBodyStatus status;
    /**
     * The value property
     */
    private String value;
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link AccessMethodsPutRequestBody}
     */
    @jakarta.annotation.Nonnull
    public static AccessMethodsPutRequestBody createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new AccessMethodsPutRequestBody();
    }
    /**
     * Gets the autoConvertToLpr property value. The autoConvertToLpr property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getAutoConvertToLpr() {
        return this.autoConvertToLpr;
    }
    /**
     * Gets the brand property value. The brand property
     * @return a {@link AccessMethodsPutRequestBodyBrand}
     */
    @jakarta.annotation.Nullable
    public AccessMethodsPutRequestBodyBrand getBrand() {
        return this.brand;
    }
    /**
     * Gets the color property value. The color property
     * @return a {@link AccessMethodsPutRequestBodyColor}
     */
    @jakarta.annotation.Nullable
    public AccessMethodsPutRequestBodyColor getColor() {
        return this.color;
    }
    /**
     * Gets the comments property value. The comments property
     * @return a {@link AccessMethodsPutRequestBodyComments}
     */
    @jakarta.annotation.Nullable
    public AccessMethodsPutRequestBodyComments getComments() {
        return this.comments;
    }
    /**
     * Gets the customFields property value. The customFields property
     * @return a {@link AccessMethodsPutRequestBodyCustomFields}
     */
    @jakarta.annotation.Nullable
    public AccessMethodsPutRequestBodyCustomFields getCustomFields() {
        return this.customFields;
    }
    /**
     * Gets the doNotAutoExtend property value. The doNotAutoExtend property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getDoNotAutoExtend() {
        return this.doNotAutoExtend;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(11);
        deserializerMap.put("autoConvertToLpr", (n) -> { this.setAutoConvertToLpr(n.getBooleanValue()); });
        deserializerMap.put("brand", (n) -> { this.setBrand(n.getObjectValue(AccessMethodsPutRequestBodyBrand::createFromDiscriminatorValue)); });
        deserializerMap.put("color", (n) -> { this.setColor(n.getObjectValue(AccessMethodsPutRequestBodyColor::createFromDiscriminatorValue)); });
        deserializerMap.put("comments", (n) -> { this.setComments(n.getObjectValue(AccessMethodsPutRequestBodyComments::createFromDiscriminatorValue)); });
        deserializerMap.put("customFields", (n) -> { this.setCustomFields(n.getObjectValue(AccessMethodsPutRequestBodyCustomFields::createFromDiscriminatorValue)); });
        deserializerMap.put("doNotAutoExtend", (n) -> { this.setDoNotAutoExtend(n.getBooleanValue()); });
        deserializerMap.put("model", (n) -> { this.setModel(n.getObjectValue(AccessMethodsPutRequestBodyModel::createFromDiscriminatorValue)); });
        deserializerMap.put("periodFrom", (n) -> { this.setPeriodFrom(n.getObjectValue(AccessMethodsPutRequestBodyPeriodFrom::createFromDiscriminatorValue)); });
        deserializerMap.put("periodTo", (n) -> { this.setPeriodTo(n.getObjectValue(AccessMethodsPutRequestBodyPeriodTo::createFromDiscriminatorValue)); });
        deserializerMap.put("status", (n) -> { this.setStatus(n.getEnumValue(AccessMethodsPutRequestBodyStatus::forValue)); });
        deserializerMap.put("value", (n) -> { this.setValue(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the model property value. The model property
     * @return a {@link AccessMethodsPutRequestBodyModel}
     */
    @jakarta.annotation.Nullable
    public AccessMethodsPutRequestBodyModel getModel() {
        return this.model;
    }
    /**
     * Gets the periodFrom property value. The periodFrom property
     * @return a {@link AccessMethodsPutRequestBodyPeriodFrom}
     */
    @jakarta.annotation.Nullable
    public AccessMethodsPutRequestBodyPeriodFrom getPeriodFrom() {
        return this.periodFrom;
    }
    /**
     * Gets the periodTo property value. The periodTo property
     * @return a {@link AccessMethodsPutRequestBodyPeriodTo}
     */
    @jakarta.annotation.Nullable
    public AccessMethodsPutRequestBodyPeriodTo getPeriodTo() {
        return this.periodTo;
    }
    /**
     * Gets the status property value. The status property
     * @return a {@link AccessMethodsPutRequestBodyStatus}
     */
    @jakarta.annotation.Nullable
    public AccessMethodsPutRequestBodyStatus getStatus() {
        return this.status;
    }
    /**
     * Gets the value property value. The value property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getValue() {
        return this.value;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeBooleanValue("autoConvertToLpr", this.getAutoConvertToLpr());
        writer.writeObjectValue("brand", this.getBrand());
        writer.writeObjectValue("color", this.getColor());
        writer.writeObjectValue("comments", this.getComments());
        writer.writeObjectValue("customFields", this.getCustomFields());
        writer.writeBooleanValue("doNotAutoExtend", this.getDoNotAutoExtend());
        writer.writeObjectValue("model", this.getModel());
        writer.writeObjectValue("periodFrom", this.getPeriodFrom());
        writer.writeObjectValue("periodTo", this.getPeriodTo());
        writer.writeEnumValue("status", this.getStatus());
        writer.writeStringValue("value", this.getValue());
    }
    /**
     * Sets the autoConvertToLpr property value. The autoConvertToLpr property
     * @param value Value to set for the autoConvertToLpr property.
     */
    public void setAutoConvertToLpr(@jakarta.annotation.Nullable final Boolean value) {
        this.autoConvertToLpr = value;
    }
    /**
     * Sets the brand property value. The brand property
     * @param value Value to set for the brand property.
     */
    public void setBrand(@jakarta.annotation.Nullable final AccessMethodsPutRequestBodyBrand value) {
        this.brand = value;
    }
    /**
     * Sets the color property value. The color property
     * @param value Value to set for the color property.
     */
    public void setColor(@jakarta.annotation.Nullable final AccessMethodsPutRequestBodyColor value) {
        this.color = value;
    }
    /**
     * Sets the comments property value. The comments property
     * @param value Value to set for the comments property.
     */
    public void setComments(@jakarta.annotation.Nullable final AccessMethodsPutRequestBodyComments value) {
        this.comments = value;
    }
    /**
     * Sets the customFields property value. The customFields property
     * @param value Value to set for the customFields property.
     */
    public void setCustomFields(@jakarta.annotation.Nullable final AccessMethodsPutRequestBodyCustomFields value) {
        this.customFields = value;
    }
    /**
     * Sets the doNotAutoExtend property value. The doNotAutoExtend property
     * @param value Value to set for the doNotAutoExtend property.
     */
    public void setDoNotAutoExtend(@jakarta.annotation.Nullable final Boolean value) {
        this.doNotAutoExtend = value;
    }
    /**
     * Sets the model property value. The model property
     * @param value Value to set for the model property.
     */
    public void setModel(@jakarta.annotation.Nullable final AccessMethodsPutRequestBodyModel value) {
        this.model = value;
    }
    /**
     * Sets the periodFrom property value. The periodFrom property
     * @param value Value to set for the periodFrom property.
     */
    public void setPeriodFrom(@jakarta.annotation.Nullable final AccessMethodsPutRequestBodyPeriodFrom value) {
        this.periodFrom = value;
    }
    /**
     * Sets the periodTo property value. The periodTo property
     * @param value Value to set for the periodTo property.
     */
    public void setPeriodTo(@jakarta.annotation.Nullable final AccessMethodsPutRequestBodyPeriodTo value) {
        this.periodTo = value;
    }
    /**
     * Sets the status property value. The status property
     * @param value Value to set for the status property.
     */
    public void setStatus(@jakarta.annotation.Nullable final AccessMethodsPutRequestBodyStatus value) {
        this.status = value;
    }
    /**
     * Sets the value property value. The value property
     * @param value Value to set for the value property.
     */
    public void setValue(@jakarta.annotation.Nullable final String value) {
        this.value = value;
    }
    /**
     * Composed type wrapper for classes {@link AccessMethodsPutRequestBodyBrandMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class AccessMethodsPutRequestBodyBrand implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link AccessMethodsPutRequestBodyBrandMember1}
         */
        private AccessMethodsPutRequestBodyBrandMember1 accessMethodsPutRequestBodyBrandMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link AccessMethodsPutRequestBodyBrand}
         */
        @jakarta.annotation.Nonnull
        public static AccessMethodsPutRequestBodyBrand createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final AccessMethodsPutRequestBodyBrand result = new AccessMethodsPutRequestBodyBrand();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setAccessMethodsPutRequestBodyBrandMember1(new AccessMethodsPutRequestBodyBrandMember1());
            }
            return result;
        }
        /**
         * Gets the AccessMethodsPutRequestBody_brandMember1 property value. Composed type representation for type {@link AccessMethodsPutRequestBodyBrandMember1}
         * @return a {@link AccessMethodsPutRequestBodyBrandMember1}
         */
        @jakarta.annotation.Nullable
        public AccessMethodsPutRequestBodyBrandMember1 getAccessMethodsPutRequestBodyBrandMember1() {
            return this.accessMethodsPutRequestBodyBrandMember1;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getAccessMethodsPutRequestBodyBrandMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getAccessMethodsPutRequestBodyBrandMember1());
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
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            if (this.getString() != null) {
                writer.writeStringValue(null, this.getString());
            } else {
                writer.writeObjectValue(null, this.getAccessMethodsPutRequestBodyBrandMember1());
            }
        }
        /**
         * Sets the AccessMethodsPutRequestBody_brandMember1 property value. Composed type representation for type {@link AccessMethodsPutRequestBodyBrandMember1}
         * @param value Value to set for the AccessMethodsPutRequestBody_brandMember1 property.
         */
        public void setAccessMethodsPutRequestBodyBrandMember1(@jakarta.annotation.Nullable final AccessMethodsPutRequestBodyBrandMember1 value) {
            this.accessMethodsPutRequestBodyBrandMember1 = value;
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
     * Composed type wrapper for classes {@link AccessMethodsPutRequestBodyColorMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class AccessMethodsPutRequestBodyColor implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link AccessMethodsPutRequestBodyColorMember1}
         */
        private AccessMethodsPutRequestBodyColorMember1 accessMethodsPutRequestBodyColorMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link AccessMethodsPutRequestBodyColor}
         */
        @jakarta.annotation.Nonnull
        public static AccessMethodsPutRequestBodyColor createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final AccessMethodsPutRequestBodyColor result = new AccessMethodsPutRequestBodyColor();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setAccessMethodsPutRequestBodyColorMember1(new AccessMethodsPutRequestBodyColorMember1());
            }
            return result;
        }
        /**
         * Gets the AccessMethodsPutRequestBody_colorMember1 property value. Composed type representation for type {@link AccessMethodsPutRequestBodyColorMember1}
         * @return a {@link AccessMethodsPutRequestBodyColorMember1}
         */
        @jakarta.annotation.Nullable
        public AccessMethodsPutRequestBodyColorMember1 getAccessMethodsPutRequestBodyColorMember1() {
            return this.accessMethodsPutRequestBodyColorMember1;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getAccessMethodsPutRequestBodyColorMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getAccessMethodsPutRequestBodyColorMember1());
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
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            if (this.getString() != null) {
                writer.writeStringValue(null, this.getString());
            } else {
                writer.writeObjectValue(null, this.getAccessMethodsPutRequestBodyColorMember1());
            }
        }
        /**
         * Sets the AccessMethodsPutRequestBody_colorMember1 property value. Composed type representation for type {@link AccessMethodsPutRequestBodyColorMember1}
         * @param value Value to set for the AccessMethodsPutRequestBody_colorMember1 property.
         */
        public void setAccessMethodsPutRequestBodyColorMember1(@jakarta.annotation.Nullable final AccessMethodsPutRequestBodyColorMember1 value) {
            this.accessMethodsPutRequestBodyColorMember1 = value;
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
     * Composed type wrapper for classes {@link AccessMethodsPutRequestBodyCommentsMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class AccessMethodsPutRequestBodyComments implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link AccessMethodsPutRequestBodyCommentsMember1}
         */
        private AccessMethodsPutRequestBodyCommentsMember1 accessMethodsPutRequestBodyCommentsMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link AccessMethodsPutRequestBodyComments}
         */
        @jakarta.annotation.Nonnull
        public static AccessMethodsPutRequestBodyComments createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final AccessMethodsPutRequestBodyComments result = new AccessMethodsPutRequestBodyComments();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setAccessMethodsPutRequestBodyCommentsMember1(new AccessMethodsPutRequestBodyCommentsMember1());
            }
            return result;
        }
        /**
         * Gets the AccessMethodsPutRequestBody_commentsMember1 property value. Composed type representation for type {@link AccessMethodsPutRequestBodyCommentsMember1}
         * @return a {@link AccessMethodsPutRequestBodyCommentsMember1}
         */
        @jakarta.annotation.Nullable
        public AccessMethodsPutRequestBodyCommentsMember1 getAccessMethodsPutRequestBodyCommentsMember1() {
            return this.accessMethodsPutRequestBodyCommentsMember1;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getAccessMethodsPutRequestBodyCommentsMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getAccessMethodsPutRequestBodyCommentsMember1());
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
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            if (this.getString() != null) {
                writer.writeStringValue(null, this.getString());
            } else {
                writer.writeObjectValue(null, this.getAccessMethodsPutRequestBodyCommentsMember1());
            }
        }
        /**
         * Sets the AccessMethodsPutRequestBody_commentsMember1 property value. Composed type representation for type {@link AccessMethodsPutRequestBodyCommentsMember1}
         * @param value Value to set for the AccessMethodsPutRequestBody_commentsMember1 property.
         */
        public void setAccessMethodsPutRequestBodyCommentsMember1(@jakarta.annotation.Nullable final AccessMethodsPutRequestBodyCommentsMember1 value) {
            this.accessMethodsPutRequestBodyCommentsMember1 = value;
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
     * Composed type wrapper for classes {@link AccessMethodsPutRequestBodyModelMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class AccessMethodsPutRequestBodyModel implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link AccessMethodsPutRequestBodyModelMember1}
         */
        private AccessMethodsPutRequestBodyModelMember1 accessMethodsPutRequestBodyModelMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link AccessMethodsPutRequestBodyModel}
         */
        @jakarta.annotation.Nonnull
        public static AccessMethodsPutRequestBodyModel createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final AccessMethodsPutRequestBodyModel result = new AccessMethodsPutRequestBodyModel();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setAccessMethodsPutRequestBodyModelMember1(new AccessMethodsPutRequestBodyModelMember1());
            }
            return result;
        }
        /**
         * Gets the AccessMethodsPutRequestBody_modelMember1 property value. Composed type representation for type {@link AccessMethodsPutRequestBodyModelMember1}
         * @return a {@link AccessMethodsPutRequestBodyModelMember1}
         */
        @jakarta.annotation.Nullable
        public AccessMethodsPutRequestBodyModelMember1 getAccessMethodsPutRequestBodyModelMember1() {
            return this.accessMethodsPutRequestBodyModelMember1;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getAccessMethodsPutRequestBodyModelMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getAccessMethodsPutRequestBodyModelMember1());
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
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            if (this.getString() != null) {
                writer.writeStringValue(null, this.getString());
            } else {
                writer.writeObjectValue(null, this.getAccessMethodsPutRequestBodyModelMember1());
            }
        }
        /**
         * Sets the AccessMethodsPutRequestBody_modelMember1 property value. Composed type representation for type {@link AccessMethodsPutRequestBodyModelMember1}
         * @param value Value to set for the AccessMethodsPutRequestBody_modelMember1 property.
         */
        public void setAccessMethodsPutRequestBodyModelMember1(@jakarta.annotation.Nullable final AccessMethodsPutRequestBodyModelMember1 value) {
            this.accessMethodsPutRequestBodyModelMember1 = value;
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
     * Composed type wrapper for classes {@link AccessMethodsPutRequestBodyPeriodFromMember1}, {@link OffsetDateTime}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class AccessMethodsPutRequestBodyPeriodFrom implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link AccessMethodsPutRequestBodyPeriodFromMember1}
         */
        private AccessMethodsPutRequestBodyPeriodFromMember1 accessMethodsPutRequestBodyPeriodFromMember1;
        /**
         * Composed type representation for type {@link OffsetDateTime}
         */
        private OffsetDateTime dateTimeOffset;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link AccessMethodsPutRequestBodyPeriodFrom}
         */
        @jakarta.annotation.Nonnull
        public static AccessMethodsPutRequestBodyPeriodFrom createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final AccessMethodsPutRequestBodyPeriodFrom result = new AccessMethodsPutRequestBodyPeriodFrom();
            if (parseNode.getOffsetDateTimeValue() != null) {
                result.setDateTimeOffset(parseNode.getOffsetDateTimeValue());
            } else {
                result.setAccessMethodsPutRequestBodyPeriodFromMember1(new AccessMethodsPutRequestBodyPeriodFromMember1());
            }
            return result;
        }
        /**
         * Gets the AccessMethodsPutRequestBody_periodFromMember1 property value. Composed type representation for type {@link AccessMethodsPutRequestBodyPeriodFromMember1}
         * @return a {@link AccessMethodsPutRequestBodyPeriodFromMember1}
         */
        @jakarta.annotation.Nullable
        public AccessMethodsPutRequestBodyPeriodFromMember1 getAccessMethodsPutRequestBodyPeriodFromMember1() {
            return this.accessMethodsPutRequestBodyPeriodFromMember1;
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
            if (this.getAccessMethodsPutRequestBodyPeriodFromMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getAccessMethodsPutRequestBodyPeriodFromMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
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
                writer.writeObjectValue(null, this.getAccessMethodsPutRequestBodyPeriodFromMember1());
            }
        }
        /**
         * Sets the AccessMethodsPutRequestBody_periodFromMember1 property value. Composed type representation for type {@link AccessMethodsPutRequestBodyPeriodFromMember1}
         * @param value Value to set for the AccessMethodsPutRequestBody_periodFromMember1 property.
         */
        public void setAccessMethodsPutRequestBodyPeriodFromMember1(@jakarta.annotation.Nullable final AccessMethodsPutRequestBodyPeriodFromMember1 value) {
            this.accessMethodsPutRequestBodyPeriodFromMember1 = value;
        }
        /**
         * Sets the DateTimeOffset property value. Composed type representation for type {@link OffsetDateTime}
         * @param value Value to set for the DateTimeOffset property.
         */
        public void setDateTimeOffset(@jakarta.annotation.Nullable final OffsetDateTime value) {
            this.dateTimeOffset = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link AccessMethodsPutRequestBodyPeriodToMember1}, {@link OffsetDateTime}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class AccessMethodsPutRequestBodyPeriodTo implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link AccessMethodsPutRequestBodyPeriodToMember1}
         */
        private AccessMethodsPutRequestBodyPeriodToMember1 accessMethodsPutRequestBodyPeriodToMember1;
        /**
         * Composed type representation for type {@link OffsetDateTime}
         */
        private OffsetDateTime dateTimeOffset;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link AccessMethodsPutRequestBodyPeriodTo}
         */
        @jakarta.annotation.Nonnull
        public static AccessMethodsPutRequestBodyPeriodTo createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final AccessMethodsPutRequestBodyPeriodTo result = new AccessMethodsPutRequestBodyPeriodTo();
            if (parseNode.getOffsetDateTimeValue() != null) {
                result.setDateTimeOffset(parseNode.getOffsetDateTimeValue());
            } else {
                result.setAccessMethodsPutRequestBodyPeriodToMember1(new AccessMethodsPutRequestBodyPeriodToMember1());
            }
            return result;
        }
        /**
         * Gets the AccessMethodsPutRequestBody_periodToMember1 property value. Composed type representation for type {@link AccessMethodsPutRequestBodyPeriodToMember1}
         * @return a {@link AccessMethodsPutRequestBodyPeriodToMember1}
         */
        @jakarta.annotation.Nullable
        public AccessMethodsPutRequestBodyPeriodToMember1 getAccessMethodsPutRequestBodyPeriodToMember1() {
            return this.accessMethodsPutRequestBodyPeriodToMember1;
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
            if (this.getAccessMethodsPutRequestBodyPeriodToMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getAccessMethodsPutRequestBodyPeriodToMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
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
                writer.writeObjectValue(null, this.getAccessMethodsPutRequestBodyPeriodToMember1());
            }
        }
        /**
         * Sets the AccessMethodsPutRequestBody_periodToMember1 property value. Composed type representation for type {@link AccessMethodsPutRequestBodyPeriodToMember1}
         * @param value Value to set for the AccessMethodsPutRequestBody_periodToMember1 property.
         */
        public void setAccessMethodsPutRequestBodyPeriodToMember1(@jakarta.annotation.Nullable final AccessMethodsPutRequestBodyPeriodToMember1 value) {
            this.accessMethodsPutRequestBodyPeriodToMember1 = value;
        }
        /**
         * Sets the DateTimeOffset property value. Composed type representation for type {@link OffsetDateTime}
         * @param value Value to set for the DateTimeOffset property.
         */
        public void setDateTimeOffset(@jakarta.annotation.Nullable final OffsetDateTime value) {
            this.dateTimeOffset = value;
        }
    }
}
