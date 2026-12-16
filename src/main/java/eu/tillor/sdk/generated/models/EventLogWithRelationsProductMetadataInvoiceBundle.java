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
public class EventLogWithRelationsProductMetadataInvoiceBundle implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The steps property
     */
    private java.util.List<EventLogWithRelationsProductMetadataInvoiceBundleSteps> steps;
    /**
     * The version property
     */
    private Integer version;
    /**
     * Instantiates a new {@link EventLogWithRelationsProductMetadataInvoiceBundle} and sets the default values.
     */
    public EventLogWithRelationsProductMetadataInvoiceBundle() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link EventLogWithRelationsProductMetadataInvoiceBundle}
     */
    @jakarta.annotation.Nonnull
    public static EventLogWithRelationsProductMetadataInvoiceBundle createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new EventLogWithRelationsProductMetadataInvoiceBundle();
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
        deserializerMap.put("steps", (n) -> { this.setSteps(n.getCollectionOfObjectValues(EventLogWithRelationsProductMetadataInvoiceBundleSteps::createFromDiscriminatorValue)); });
        deserializerMap.put("version", (n) -> { this.setVersion(n.getIntegerValue()); });
        return deserializerMap;
    }
    /**
     * Gets the steps property value. The steps property
     * @return a {@link java.util.List<EventLogWithRelationsProductMetadataInvoiceBundleSteps>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<EventLogWithRelationsProductMetadataInvoiceBundleSteps> getSteps() {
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
    public void setSteps(@jakarta.annotation.Nullable final java.util.List<EventLogWithRelationsProductMetadataInvoiceBundleSteps> value) {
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
     * Composed type wrapper for classes {@link EventLogWithRelationsProductMetadataInvoiceBundleStepsMember1}, {@link EventLogWithRelationsProductMetadataInvoiceBundleStepsMember2}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class EventLogWithRelationsProductMetadataInvoiceBundleSteps implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link EventLogWithRelationsProductMetadataInvoiceBundleStepsMember1}
         */
        private EventLogWithRelationsProductMetadataInvoiceBundleStepsMember1 eventLogWithRelationsProductMetadataInvoiceBundleStepsMember1;
        /**
         * Composed type representation for type {@link EventLogWithRelationsProductMetadataInvoiceBundleStepsMember2}
         */
        private EventLogWithRelationsProductMetadataInvoiceBundleStepsMember2 eventLogWithRelationsProductMetadataInvoiceBundleStepsMember2;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link EventLogWithRelationsProductMetadataInvoiceBundleSteps}
         */
        @jakarta.annotation.Nonnull
        public static EventLogWithRelationsProductMetadataInvoiceBundleSteps createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final EventLogWithRelationsProductMetadataInvoiceBundleSteps result = new EventLogWithRelationsProductMetadataInvoiceBundleSteps();
            result.setEventLogWithRelationsProductMetadataInvoiceBundleStepsMember1(new EventLogWithRelationsProductMetadataInvoiceBundleStepsMember1());
            result.setEventLogWithRelationsProductMetadataInvoiceBundleStepsMember2(new EventLogWithRelationsProductMetadataInvoiceBundleStepsMember2());
            return result;
        }
        /**
         * Gets the EventLogWithRelations_product_metadata_invoiceBundle_stepsMember1 property value. Composed type representation for type {@link EventLogWithRelationsProductMetadataInvoiceBundleStepsMember1}
         * @return a {@link EventLogWithRelationsProductMetadataInvoiceBundleStepsMember1}
         */
        @jakarta.annotation.Nullable
        public EventLogWithRelationsProductMetadataInvoiceBundleStepsMember1 getEventLogWithRelationsProductMetadataInvoiceBundleStepsMember1() {
            return this.eventLogWithRelationsProductMetadataInvoiceBundleStepsMember1;
        }
        /**
         * Gets the EventLogWithRelations_product_metadata_invoiceBundle_stepsMember2 property value. Composed type representation for type {@link EventLogWithRelationsProductMetadataInvoiceBundleStepsMember2}
         * @return a {@link EventLogWithRelationsProductMetadataInvoiceBundleStepsMember2}
         */
        @jakarta.annotation.Nullable
        public EventLogWithRelationsProductMetadataInvoiceBundleStepsMember2 getEventLogWithRelationsProductMetadataInvoiceBundleStepsMember2() {
            return this.eventLogWithRelationsProductMetadataInvoiceBundleStepsMember2;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getEventLogWithRelationsProductMetadataInvoiceBundleStepsMember1() != null || this.getEventLogWithRelationsProductMetadataInvoiceBundleStepsMember2() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getEventLogWithRelationsProductMetadataInvoiceBundleStepsMember1(), this.getEventLogWithRelationsProductMetadataInvoiceBundleStepsMember2());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getEventLogWithRelationsProductMetadataInvoiceBundleStepsMember1(), this.getEventLogWithRelationsProductMetadataInvoiceBundleStepsMember2());
        }
        /**
         * Sets the EventLogWithRelations_product_metadata_invoiceBundle_stepsMember1 property value. Composed type representation for type {@link EventLogWithRelationsProductMetadataInvoiceBundleStepsMember1}
         * @param value Value to set for the EventLogWithRelations_product_metadata_invoiceBundle_stepsMember1 property.
         */
        public void setEventLogWithRelationsProductMetadataInvoiceBundleStepsMember1(@jakarta.annotation.Nullable final EventLogWithRelationsProductMetadataInvoiceBundleStepsMember1 value) {
            this.eventLogWithRelationsProductMetadataInvoiceBundleStepsMember1 = value;
        }
        /**
         * Sets the EventLogWithRelations_product_metadata_invoiceBundle_stepsMember2 property value. Composed type representation for type {@link EventLogWithRelationsProductMetadataInvoiceBundleStepsMember2}
         * @param value Value to set for the EventLogWithRelations_product_metadata_invoiceBundle_stepsMember2 property.
         */
        public void setEventLogWithRelationsProductMetadataInvoiceBundleStepsMember2(@jakarta.annotation.Nullable final EventLogWithRelationsProductMetadataInvoiceBundleStepsMember2 value) {
            this.eventLogWithRelationsProductMetadataInvoiceBundleStepsMember2 = value;
        }
    }
}
