package eu.tillor.sdk.generated.orgs.item.reservations.item.extras;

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
public class ExtrasPostRequestBody implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The bookingExtraId property
     */
    private String bookingExtraId;
    /**
     * The endsOn property
     */
    private ExtrasPostRequestBodyEndsOn endsOn;
    /**
     * The id property
     */
    private String id;
    /**
     * The name property
     */
    private String name;
    /**
     * The note property
     */
    private String note;
    /**
     * The quantity property
     */
    private Integer quantity;
    /**
     * The startsOn property
     */
    private ExtrasPostRequestBodyStartsOn startsOn;
    /**
     * The taxPercentage property
     */
    private Double taxPercentage;
    /**
     * The unit property
     */
    private ExtrasPostRequestBodyUnit unit;
    /**
     * The unitPrice property
     */
    private Double unitPrice;
    /**
     * Instantiates a new {@link ExtrasPostRequestBody} and sets the default values.
     */
    public ExtrasPostRequestBody() {
        this.setAdditionalData(new HashMap<>());
        this.setQuantity(1);
        this.setTaxPercentage(21d);
        this.setUnit(ExtrasPostRequestBodyUnit.forValue("PER_STAY"));
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link ExtrasPostRequestBody}
     */
    @jakarta.annotation.Nonnull
    public static ExtrasPostRequestBody createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new ExtrasPostRequestBody();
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
     * Gets the bookingExtraId property value. The bookingExtraId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getBookingExtraId() {
        return this.bookingExtraId;
    }
    /**
     * Gets the endsOn property value. The endsOn property
     * @return a {@link ExtrasPostRequestBodyEndsOn}
     */
    @jakarta.annotation.Nullable
    public ExtrasPostRequestBodyEndsOn getEndsOn() {
        return this.endsOn;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(10);
        deserializerMap.put("bookingExtraId", (n) -> { this.setBookingExtraId(n.getStringValue()); });
        deserializerMap.put("endsOn", (n) -> { this.setEndsOn(n.getObjectValue(ExtrasPostRequestBodyEndsOn::createFromDiscriminatorValue)); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("name", (n) -> { this.setName(n.getStringValue()); });
        deserializerMap.put("note", (n) -> { this.setNote(n.getStringValue()); });
        deserializerMap.put("quantity", (n) -> { this.setQuantity(n.getIntegerValue()); });
        deserializerMap.put("startsOn", (n) -> { this.setStartsOn(n.getObjectValue(ExtrasPostRequestBodyStartsOn::createFromDiscriminatorValue)); });
        deserializerMap.put("taxPercentage", (n) -> { this.setTaxPercentage(n.getDoubleValue()); });
        deserializerMap.put("unit", (n) -> { this.setUnit(n.getEnumValue(ExtrasPostRequestBodyUnit::forValue)); });
        deserializerMap.put("unitPrice", (n) -> { this.setUnitPrice(n.getDoubleValue()); });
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
     * Gets the name property value. The name property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getName() {
        return this.name;
    }
    /**
     * Gets the note property value. The note property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getNote() {
        return this.note;
    }
    /**
     * Gets the quantity property value. The quantity property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getQuantity() {
        return this.quantity;
    }
    /**
     * Gets the startsOn property value. The startsOn property
     * @return a {@link ExtrasPostRequestBodyStartsOn}
     */
    @jakarta.annotation.Nullable
    public ExtrasPostRequestBodyStartsOn getStartsOn() {
        return this.startsOn;
    }
    /**
     * Gets the taxPercentage property value. The taxPercentage property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getTaxPercentage() {
        return this.taxPercentage;
    }
    /**
     * Gets the unit property value. The unit property
     * @return a {@link ExtrasPostRequestBodyUnit}
     */
    @jakarta.annotation.Nullable
    public ExtrasPostRequestBodyUnit getUnit() {
        return this.unit;
    }
    /**
     * Gets the unitPrice property value. The unitPrice property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getUnitPrice() {
        return this.unitPrice;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("bookingExtraId", this.getBookingExtraId());
        writer.writeObjectValue("endsOn", this.getEndsOn());
        writer.writeStringValue("id", this.getId());
        writer.writeStringValue("name", this.getName());
        writer.writeStringValue("note", this.getNote());
        writer.writeIntegerValue("quantity", this.getQuantity());
        writer.writeObjectValue("startsOn", this.getStartsOn());
        writer.writeDoubleValue("taxPercentage", this.getTaxPercentage());
        writer.writeEnumValue("unit", this.getUnit());
        writer.writeDoubleValue("unitPrice", this.getUnitPrice());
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
     * Sets the bookingExtraId property value. The bookingExtraId property
     * @param value Value to set for the bookingExtraId property.
     */
    public void setBookingExtraId(@jakarta.annotation.Nullable final String value) {
        this.bookingExtraId = value;
    }
    /**
     * Sets the endsOn property value. The endsOn property
     * @param value Value to set for the endsOn property.
     */
    public void setEndsOn(@jakarta.annotation.Nullable final ExtrasPostRequestBodyEndsOn value) {
        this.endsOn = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the name property value. The name property
     * @param value Value to set for the name property.
     */
    public void setName(@jakarta.annotation.Nullable final String value) {
        this.name = value;
    }
    /**
     * Sets the note property value. The note property
     * @param value Value to set for the note property.
     */
    public void setNote(@jakarta.annotation.Nullable final String value) {
        this.note = value;
    }
    /**
     * Sets the quantity property value. The quantity property
     * @param value Value to set for the quantity property.
     */
    public void setQuantity(@jakarta.annotation.Nullable final Integer value) {
        this.quantity = value;
    }
    /**
     * Sets the startsOn property value. The startsOn property
     * @param value Value to set for the startsOn property.
     */
    public void setStartsOn(@jakarta.annotation.Nullable final ExtrasPostRequestBodyStartsOn value) {
        this.startsOn = value;
    }
    /**
     * Sets the taxPercentage property value. The taxPercentage property
     * @param value Value to set for the taxPercentage property.
     */
    public void setTaxPercentage(@jakarta.annotation.Nullable final Double value) {
        this.taxPercentage = value;
    }
    /**
     * Sets the unit property value. The unit property
     * @param value Value to set for the unit property.
     */
    public void setUnit(@jakarta.annotation.Nullable final ExtrasPostRequestBodyUnit value) {
        this.unit = value;
    }
    /**
     * Sets the unitPrice property value. The unitPrice property
     * @param value Value to set for the unitPrice property.
     */
    public void setUnitPrice(@jakarta.annotation.Nullable final Double value) {
        this.unitPrice = value;
    }
    /**
     * Composed type wrapper for classes {@link ExtrasPostRequestBodyEndsOnMember1}, {@link OffsetDateTime}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class ExtrasPostRequestBodyEndsOn implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link OffsetDateTime}
         */
        private OffsetDateTime dateTimeOffset;
        /**
         * Composed type representation for type {@link ExtrasPostRequestBodyEndsOnMember1}
         */
        private ExtrasPostRequestBodyEndsOnMember1 extrasPostRequestBodyEndsOnMember1;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link ExtrasPostRequestBodyEndsOn}
         */
        @jakarta.annotation.Nonnull
        public static ExtrasPostRequestBodyEndsOn createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final ExtrasPostRequestBodyEndsOn result = new ExtrasPostRequestBodyEndsOn();
            if (parseNode.getOffsetDateTimeValue() != null) {
                result.setDateTimeOffset(parseNode.getOffsetDateTimeValue());
            } else {
                result.setExtrasPostRequestBodyEndsOnMember1(new ExtrasPostRequestBodyEndsOnMember1());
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
         * Gets the extrasPostRequestBody_endsOnMember1 property value. Composed type representation for type {@link ExtrasPostRequestBodyEndsOnMember1}
         * @return a {@link ExtrasPostRequestBodyEndsOnMember1}
         */
        @jakarta.annotation.Nullable
        public ExtrasPostRequestBodyEndsOnMember1 getExtrasPostRequestBodyEndsOnMember1() {
            return this.extrasPostRequestBodyEndsOnMember1;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getExtrasPostRequestBodyEndsOnMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getExtrasPostRequestBodyEndsOnMember1());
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
                writer.writeObjectValue(null, this.getExtrasPostRequestBodyEndsOnMember1());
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
         * Sets the extrasPostRequestBody_endsOnMember1 property value. Composed type representation for type {@link ExtrasPostRequestBodyEndsOnMember1}
         * @param value Value to set for the extrasPostRequestBody_endsOnMember1 property.
         */
        public void setExtrasPostRequestBodyEndsOnMember1(@jakarta.annotation.Nullable final ExtrasPostRequestBodyEndsOnMember1 value) {
            this.extrasPostRequestBodyEndsOnMember1 = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link ExtrasPostRequestBodyStartsOnMember1}, {@link OffsetDateTime}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class ExtrasPostRequestBodyStartsOn implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link OffsetDateTime}
         */
        private OffsetDateTime dateTimeOffset;
        /**
         * Composed type representation for type {@link ExtrasPostRequestBodyStartsOnMember1}
         */
        private ExtrasPostRequestBodyStartsOnMember1 extrasPostRequestBodyStartsOnMember1;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link ExtrasPostRequestBodyStartsOn}
         */
        @jakarta.annotation.Nonnull
        public static ExtrasPostRequestBodyStartsOn createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final ExtrasPostRequestBodyStartsOn result = new ExtrasPostRequestBodyStartsOn();
            if (parseNode.getOffsetDateTimeValue() != null) {
                result.setDateTimeOffset(parseNode.getOffsetDateTimeValue());
            } else {
                result.setExtrasPostRequestBodyStartsOnMember1(new ExtrasPostRequestBodyStartsOnMember1());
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
         * Gets the extrasPostRequestBody_startsOnMember1 property value. Composed type representation for type {@link ExtrasPostRequestBodyStartsOnMember1}
         * @return a {@link ExtrasPostRequestBodyStartsOnMember1}
         */
        @jakarta.annotation.Nullable
        public ExtrasPostRequestBodyStartsOnMember1 getExtrasPostRequestBodyStartsOnMember1() {
            return this.extrasPostRequestBodyStartsOnMember1;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getExtrasPostRequestBodyStartsOnMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getExtrasPostRequestBodyStartsOnMember1());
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
                writer.writeObjectValue(null, this.getExtrasPostRequestBodyStartsOnMember1());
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
         * Sets the extrasPostRequestBody_startsOnMember1 property value. Composed type representation for type {@link ExtrasPostRequestBodyStartsOnMember1}
         * @param value Value to set for the extrasPostRequestBody_startsOnMember1 property.
         */
        public void setExtrasPostRequestBodyStartsOnMember1(@jakarta.annotation.Nullable final ExtrasPostRequestBodyStartsOnMember1 value) {
            this.extrasPostRequestBodyStartsOnMember1 = value;
        }
    }
}
