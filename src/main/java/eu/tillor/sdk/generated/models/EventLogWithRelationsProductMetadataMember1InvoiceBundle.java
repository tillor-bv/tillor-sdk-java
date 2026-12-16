package eu.tillor.sdk.generated.models;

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
public class EventLogWithRelationsProductMetadataMember1InvoiceBundle implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The steps property
     */
    private java.util.List<EventLogWithRelationsProductMetadataMember1InvoiceBundleSteps> steps;
    /**
     * The version property
     */
    private Integer version;
    /**
     * Instantiates a new {@link EventLogWithRelationsProductMetadataMember1InvoiceBundle} and sets the default values.
     */
    public EventLogWithRelationsProductMetadataMember1InvoiceBundle() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link EventLogWithRelationsProductMetadataMember1InvoiceBundle}
     */
    @jakarta.annotation.Nonnull
    public static EventLogWithRelationsProductMetadataMember1InvoiceBundle createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new EventLogWithRelationsProductMetadataMember1InvoiceBundle();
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(2);
        deserializerMap.put("steps", (n) -> { this.setSteps(n.getCollectionOfObjectValues(EventLogWithRelationsProductMetadataMember1InvoiceBundleSteps::createFromDiscriminatorValue)); });
        deserializerMap.put("version", (n) -> { this.setVersion(n.getIntegerValue()); });
        return deserializerMap;
    }
    /**
     * Gets the steps property value. The steps property
     * @return a {@link java.util.List<EventLogWithRelationsProductMetadataMember1InvoiceBundleSteps>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<EventLogWithRelationsProductMetadataMember1InvoiceBundleSteps> getSteps() {
        return this.steps;
    }
    /**
     * Gets the version property value. The version property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getVersion() {
        return this.version;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeCollectionOfObjectValues("steps", this.getSteps());
        writer.writeIntegerValue("version", this.getVersion());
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
     * Sets the steps property value. The steps property
     * @param value Value to set for the steps property.
     */
    public void setSteps(@jakarta.annotation.Nullable final java.util.List<EventLogWithRelationsProductMetadataMember1InvoiceBundleSteps> value) {
        this.steps = value;
    }
    /**
     * Sets the version property value. The version property
     * @param value Value to set for the version property.
     */
    public void setVersion(@jakarta.annotation.Nullable final Integer value) {
        this.version = value;
    }
    /**
     * Composed type wrapper for classes {@link EventLogWithRelationsProductMetadataMember1InvoiceBundleStepsMember1}, {@link EventLogWithRelationsProductMetadataMember1InvoiceBundleStepsMember2}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class EventLogWithRelationsProductMetadataMember1InvoiceBundleSteps implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link EventLogWithRelationsProductMetadataMember1InvoiceBundleStepsMember1}
         */
        private EventLogWithRelationsProductMetadataMember1InvoiceBundleStepsMember1 eventLogWithRelationsProductMetadataMember1InvoiceBundleStepsMember1;
        /**
         * Composed type representation for type {@link EventLogWithRelationsProductMetadataMember1InvoiceBundleStepsMember2}
         */
        private EventLogWithRelationsProductMetadataMember1InvoiceBundleStepsMember2 eventLogWithRelationsProductMetadataMember1InvoiceBundleStepsMember2;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link EventLogWithRelationsProductMetadataMember1InvoiceBundleSteps}
         */
        @jakarta.annotation.Nonnull
        public static EventLogWithRelationsProductMetadataMember1InvoiceBundleSteps createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final EventLogWithRelationsProductMetadataMember1InvoiceBundleSteps result = new EventLogWithRelationsProductMetadataMember1InvoiceBundleSteps();
            result.setEventLogWithRelationsProductMetadataMember1InvoiceBundleStepsMember1(new EventLogWithRelationsProductMetadataMember1InvoiceBundleStepsMember1());
            result.setEventLogWithRelationsProductMetadataMember1InvoiceBundleStepsMember2(new EventLogWithRelationsProductMetadataMember1InvoiceBundleStepsMember2());
            return result;
        }
        /**
         * Gets the EventLogWithRelations_product_metadataMember1_invoiceBundle_stepsMember1 property value. Composed type representation for type {@link EventLogWithRelationsProductMetadataMember1InvoiceBundleStepsMember1}
         * @return a {@link EventLogWithRelationsProductMetadataMember1InvoiceBundleStepsMember1}
         */
        @jakarta.annotation.Nullable
        public EventLogWithRelationsProductMetadataMember1InvoiceBundleStepsMember1 getEventLogWithRelationsProductMetadataMember1InvoiceBundleStepsMember1() {
            return this.eventLogWithRelationsProductMetadataMember1InvoiceBundleStepsMember1;
        }
        /**
         * Gets the EventLogWithRelations_product_metadataMember1_invoiceBundle_stepsMember2 property value. Composed type representation for type {@link EventLogWithRelationsProductMetadataMember1InvoiceBundleStepsMember2}
         * @return a {@link EventLogWithRelationsProductMetadataMember1InvoiceBundleStepsMember2}
         */
        @jakarta.annotation.Nullable
        public EventLogWithRelationsProductMetadataMember1InvoiceBundleStepsMember2 getEventLogWithRelationsProductMetadataMember1InvoiceBundleStepsMember2() {
            return this.eventLogWithRelationsProductMetadataMember1InvoiceBundleStepsMember2;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getEventLogWithRelationsProductMetadataMember1InvoiceBundleStepsMember1() != null || this.getEventLogWithRelationsProductMetadataMember1InvoiceBundleStepsMember2() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getEventLogWithRelationsProductMetadataMember1InvoiceBundleStepsMember1(), this.getEventLogWithRelationsProductMetadataMember1InvoiceBundleStepsMember2());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getEventLogWithRelationsProductMetadataMember1InvoiceBundleStepsMember1(), this.getEventLogWithRelationsProductMetadataMember1InvoiceBundleStepsMember2());
        }
        /**
         * Sets the EventLogWithRelations_product_metadataMember1_invoiceBundle_stepsMember1 property value. Composed type representation for type {@link EventLogWithRelationsProductMetadataMember1InvoiceBundleStepsMember1}
         * @param value Value to set for the EventLogWithRelations_product_metadataMember1_invoiceBundle_stepsMember1 property.
         */
        public void setEventLogWithRelationsProductMetadataMember1InvoiceBundleStepsMember1(@jakarta.annotation.Nullable final EventLogWithRelationsProductMetadataMember1InvoiceBundleStepsMember1 value) {
            this.eventLogWithRelationsProductMetadataMember1InvoiceBundleStepsMember1 = value;
        }
        /**
         * Sets the EventLogWithRelations_product_metadataMember1_invoiceBundle_stepsMember2 property value. Composed type representation for type {@link EventLogWithRelationsProductMetadataMember1InvoiceBundleStepsMember2}
         * @param value Value to set for the EventLogWithRelations_product_metadataMember1_invoiceBundle_stepsMember2 property.
         */
        public void setEventLogWithRelationsProductMetadataMember1InvoiceBundleStepsMember2(@jakarta.annotation.Nullable final EventLogWithRelationsProductMetadataMember1InvoiceBundleStepsMember2 value) {
            this.eventLogWithRelationsProductMetadataMember1InvoiceBundleStepsMember2 = value;
        }
    }
}
