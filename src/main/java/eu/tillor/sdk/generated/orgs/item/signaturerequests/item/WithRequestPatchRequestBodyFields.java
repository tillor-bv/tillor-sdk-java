package eu.tillor.sdk.generated.orgs.item.signaturerequests.item;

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
public class WithRequestPatchRequestBodyFields implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The height property
     */
    private Double height;
    /**
     * The kind property
     */
    private WithRequestPatchRequestBodyFieldsKind kind;
    /**
     * The label property
     */
    private WithRequestPatchRequestBodyFieldsLabel label;
    /**
     * The page property
     */
    private Integer page;
    /**
     * The pageHeightPt property
     */
    private Double pageHeightPt;
    /**
     * The pageWidthPt property
     */
    private Double pageWidthPt;
    /**
     * The required property
     */
    private Boolean required;
    /**
     * The signerKey property
     */
    private String signerKey;
    /**
     * The width property
     */
    private Double width;
    /**
     * The x property
     */
    private Double x;
    /**
     * The y property
     */
    private Double y;
    /**
     * Instantiates a new {@link WithRequestPatchRequestBodyFields} and sets the default values.
     */
    public WithRequestPatchRequestBodyFields() {
        this.setAdditionalData(new HashMap<>());
        this.setRequired(true);
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link WithRequestPatchRequestBodyFields}
     */
    @jakarta.annotation.Nonnull
    public static WithRequestPatchRequestBodyFields createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new WithRequestPatchRequestBodyFields();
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(11);
        deserializerMap.put("height", (n) -> { this.setHeight(n.getDoubleValue()); });
        deserializerMap.put("kind", (n) -> { this.setKind(n.getEnumValue(WithRequestPatchRequestBodyFieldsKind::forValue)); });
        deserializerMap.put("label", (n) -> { this.setLabel(n.getObjectValue(WithRequestPatchRequestBodyFieldsLabel::createFromDiscriminatorValue)); });
        deserializerMap.put("page", (n) -> { this.setPage(n.getIntegerValue()); });
        deserializerMap.put("pageHeightPt", (n) -> { this.setPageHeightPt(n.getDoubleValue()); });
        deserializerMap.put("pageWidthPt", (n) -> { this.setPageWidthPt(n.getDoubleValue()); });
        deserializerMap.put("required", (n) -> { this.setRequired(n.getBooleanValue()); });
        deserializerMap.put("signerKey", (n) -> { this.setSignerKey(n.getStringValue()); });
        deserializerMap.put("width", (n) -> { this.setWidth(n.getDoubleValue()); });
        deserializerMap.put("x", (n) -> { this.setX(n.getDoubleValue()); });
        deserializerMap.put("y", (n) -> { this.setY(n.getDoubleValue()); });
        return deserializerMap;
    }
    /**
     * Gets the height property value. The height property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getHeight() {
        return this.height;
    }
    /**
     * Gets the kind property value. The kind property
     * @return a {@link WithRequestPatchRequestBodyFieldsKind}
     */
    @jakarta.annotation.Nullable
    public WithRequestPatchRequestBodyFieldsKind getKind() {
        return this.kind;
    }
    /**
     * Gets the label property value. The label property
     * @return a {@link WithRequestPatchRequestBodyFieldsLabel}
     */
    @jakarta.annotation.Nullable
    public WithRequestPatchRequestBodyFieldsLabel getLabel() {
        return this.label;
    }
    /**
     * Gets the page property value. The page property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getPage() {
        return this.page;
    }
    /**
     * Gets the pageHeightPt property value. The pageHeightPt property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getPageHeightPt() {
        return this.pageHeightPt;
    }
    /**
     * Gets the pageWidthPt property value. The pageWidthPt property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getPageWidthPt() {
        return this.pageWidthPt;
    }
    /**
     * Gets the required property value. The required property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getRequired() {
        return this.required;
    }
    /**
     * Gets the signerKey property value. The signerKey property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getSignerKey() {
        return this.signerKey;
    }
    /**
     * Gets the width property value. The width property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getWidth() {
        return this.width;
    }
    /**
     * Gets the x property value. The x property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getX() {
        return this.x;
    }
    /**
     * Gets the y property value. The y property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getY() {
        return this.y;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeDoubleValue("height", this.getHeight());
        writer.writeEnumValue("kind", this.getKind());
        writer.writeObjectValue("label", this.getLabel());
        writer.writeIntegerValue("page", this.getPage());
        writer.writeDoubleValue("pageHeightPt", this.getPageHeightPt());
        writer.writeDoubleValue("pageWidthPt", this.getPageWidthPt());
        writer.writeBooleanValue("required", this.getRequired());
        writer.writeStringValue("signerKey", this.getSignerKey());
        writer.writeDoubleValue("width", this.getWidth());
        writer.writeDoubleValue("x", this.getX());
        writer.writeDoubleValue("y", this.getY());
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
     * Sets the height property value. The height property
     * @param value Value to set for the height property.
     */
    public void setHeight(@jakarta.annotation.Nullable final Double value) {
        this.height = value;
    }
    /**
     * Sets the kind property value. The kind property
     * @param value Value to set for the kind property.
     */
    public void setKind(@jakarta.annotation.Nullable final WithRequestPatchRequestBodyFieldsKind value) {
        this.kind = value;
    }
    /**
     * Sets the label property value. The label property
     * @param value Value to set for the label property.
     */
    public void setLabel(@jakarta.annotation.Nullable final WithRequestPatchRequestBodyFieldsLabel value) {
        this.label = value;
    }
    /**
     * Sets the page property value. The page property
     * @param value Value to set for the page property.
     */
    public void setPage(@jakarta.annotation.Nullable final Integer value) {
        this.page = value;
    }
    /**
     * Sets the pageHeightPt property value. The pageHeightPt property
     * @param value Value to set for the pageHeightPt property.
     */
    public void setPageHeightPt(@jakarta.annotation.Nullable final Double value) {
        this.pageHeightPt = value;
    }
    /**
     * Sets the pageWidthPt property value. The pageWidthPt property
     * @param value Value to set for the pageWidthPt property.
     */
    public void setPageWidthPt(@jakarta.annotation.Nullable final Double value) {
        this.pageWidthPt = value;
    }
    /**
     * Sets the required property value. The required property
     * @param value Value to set for the required property.
     */
    public void setRequired(@jakarta.annotation.Nullable final Boolean value) {
        this.required = value;
    }
    /**
     * Sets the signerKey property value. The signerKey property
     * @param value Value to set for the signerKey property.
     */
    public void setSignerKey(@jakarta.annotation.Nullable final String value) {
        this.signerKey = value;
    }
    /**
     * Sets the width property value. The width property
     * @param value Value to set for the width property.
     */
    public void setWidth(@jakarta.annotation.Nullable final Double value) {
        this.width = value;
    }
    /**
     * Sets the x property value. The x property
     * @param value Value to set for the x property.
     */
    public void setX(@jakarta.annotation.Nullable final Double value) {
        this.x = value;
    }
    /**
     * Sets the y property value. The y property
     * @param value Value to set for the y property.
     */
    public void setY(@jakarta.annotation.Nullable final Double value) {
        this.y = value;
    }
    /**
     * Composed type wrapper for classes {@link String}, {@link WithRequestPatchRequestBodyFieldsLabelMember1}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class WithRequestPatchRequestBodyFieldsLabel implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Composed type representation for type {@link WithRequestPatchRequestBodyFieldsLabelMember1}
         */
        private WithRequestPatchRequestBodyFieldsLabelMember1 withRequestPatchRequestBodyFieldsLabelMember1;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link WithRequestPatchRequestBodyFieldsLabel}
         */
        @jakarta.annotation.Nonnull
        public static WithRequestPatchRequestBodyFieldsLabel createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final WithRequestPatchRequestBodyFieldsLabel result = new WithRequestPatchRequestBodyFieldsLabel();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setWithRequestPatchRequestBodyFieldsLabelMember1(new WithRequestPatchRequestBodyFieldsLabelMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getWithRequestPatchRequestBodyFieldsLabelMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getWithRequestPatchRequestBodyFieldsLabelMember1());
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
         * Gets the WithRequestPatchRequestBody_fields_labelMember1 property value. Composed type representation for type {@link WithRequestPatchRequestBodyFieldsLabelMember1}
         * @return a {@link WithRequestPatchRequestBodyFieldsLabelMember1}
         */
        @jakarta.annotation.Nullable
        public WithRequestPatchRequestBodyFieldsLabelMember1 getWithRequestPatchRequestBodyFieldsLabelMember1() {
            return this.withRequestPatchRequestBodyFieldsLabelMember1;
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
                writer.writeObjectValue(null, this.getWithRequestPatchRequestBodyFieldsLabelMember1());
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
         * Sets the WithRequestPatchRequestBody_fields_labelMember1 property value. Composed type representation for type {@link WithRequestPatchRequestBodyFieldsLabelMember1}
         * @param value Value to set for the WithRequestPatchRequestBody_fields_labelMember1 property.
         */
        public void setWithRequestPatchRequestBodyFieldsLabelMember1(@jakarta.annotation.Nullable final WithRequestPatchRequestBodyFieldsLabelMember1 value) {
            this.withRequestPatchRequestBodyFieldsLabelMember1 = value;
        }
    }
}
