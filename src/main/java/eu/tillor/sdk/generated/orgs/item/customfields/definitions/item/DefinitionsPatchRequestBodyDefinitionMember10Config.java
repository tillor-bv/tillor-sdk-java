package eu.tillor.sdk.generated.orgs.item.customfields.definitions.item;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.ComposedTypeWrapper;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import com.microsoft.kiota.serialization.UntypedNode;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class DefinitionsPatchRequestBodyDefinitionMember10Config implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The columns property
     */
    private DefinitionsPatchRequestBodyDefinitionMember10ConfigColumns columns;
    /**
     * The display property
     */
    private DefinitionsPatchRequestBodyDefinitionMember10ConfigDisplay display;
    /**
     * The fields property
     */
    private Object fields;
    /**
     * The overflow property
     */
    private DefinitionsPatchRequestBodyDefinitionMember10ConfigOverflow overflow;
    /**
     * The separator property
     */
    private Boolean separator;
    /**
     * The showTitle property
     */
    private Boolean showTitle;
    /**
     * Instantiates a new {@link DefinitionsPatchRequestBodyDefinitionMember10Config} and sets the default values.
     */
    public DefinitionsPatchRequestBodyDefinitionMember10Config() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link DefinitionsPatchRequestBodyDefinitionMember10Config}
     */
    @jakarta.annotation.Nonnull
    public static DefinitionsPatchRequestBodyDefinitionMember10Config createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new DefinitionsPatchRequestBodyDefinitionMember10Config();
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
     * Gets the columns property value. The columns property
     * @return a {@link DefinitionsPatchRequestBodyDefinitionMember10ConfigColumns}
     */
    @jakarta.annotation.Nullable
    public DefinitionsPatchRequestBodyDefinitionMember10ConfigColumns getColumns() {
        return this.columns;
    }
    /**
     * Gets the display property value. The display property
     * @return a {@link DefinitionsPatchRequestBodyDefinitionMember10ConfigDisplay}
     */
    @jakarta.annotation.Nullable
    public DefinitionsPatchRequestBodyDefinitionMember10ConfigDisplay getDisplay() {
        return this.display;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(6);
        deserializerMap.put("columns", (n) -> { this.setColumns(n.getObjectValue(DefinitionsPatchRequestBodyDefinitionMember10ConfigColumns::createFromDiscriminatorValue)); });
        deserializerMap.put("display", (n) -> { this.setDisplay(n.getEnumValue(DefinitionsPatchRequestBodyDefinitionMember10ConfigDisplay::forValue)); });
        deserializerMap.put("fields", (n) -> { this.setFields(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        deserializerMap.put("overflow", (n) -> { this.setOverflow(n.getEnumValue(DefinitionsPatchRequestBodyDefinitionMember10ConfigOverflow::forValue)); });
        deserializerMap.put("separator", (n) -> { this.setSeparator(n.getBooleanValue()); });
        deserializerMap.put("showTitle", (n) -> { this.setShowTitle(n.getBooleanValue()); });
        return deserializerMap;
    }
    /**
     * Gets the fields property value. The fields property
     * @return a {@link Object}: a Map, List, String, Number, Boolean or null
     */
    @jakarta.annotation.Nullable
    public Object getFields() {
        return this.fields;
    }
    /**
     * Gets the overflow property value. The overflow property
     * @return a {@link DefinitionsPatchRequestBodyDefinitionMember10ConfigOverflow}
     */
    @jakarta.annotation.Nullable
    public DefinitionsPatchRequestBodyDefinitionMember10ConfigOverflow getOverflow() {
        return this.overflow;
    }
    /**
     * Gets the separator property value. The separator property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getSeparator() {
        return this.separator;
    }
    /**
     * Gets the showTitle property value. The showTitle property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getShowTitle() {
        return this.showTitle;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("columns", this.getColumns());
        writer.writeEnumValue("display", this.getDisplay());
        writer.writeObjectValue("fields", eu.tillor.sdk.internal.Json.toNode(this.getFields()));
        writer.writeEnumValue("overflow", this.getOverflow());
        writer.writeBooleanValue("separator", this.getSeparator());
        writer.writeBooleanValue("showTitle", this.getShowTitle());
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
     * Sets the columns property value. The columns property
     * @param value Value to set for the columns property.
     */
    public void setColumns(@jakarta.annotation.Nullable final DefinitionsPatchRequestBodyDefinitionMember10ConfigColumns value) {
        this.columns = value;
    }
    /**
     * Sets the display property value. The display property
     * @param value Value to set for the display property.
     */
    public void setDisplay(@jakarta.annotation.Nullable final DefinitionsPatchRequestBodyDefinitionMember10ConfigDisplay value) {
        this.display = value;
    }
    /**
     * Sets the fields property value. The fields property
     * @param value Value to set for the fields property.
     */
    public void setFields(@jakarta.annotation.Nullable final Object value) {
        this.fields = value;
    }
    /**
     * Sets the overflow property value. The overflow property
     * @param value Value to set for the overflow property.
     */
    public void setOverflow(@jakarta.annotation.Nullable final DefinitionsPatchRequestBodyDefinitionMember10ConfigOverflow value) {
        this.overflow = value;
    }
    /**
     * Sets the separator property value. The separator property
     * @param value Value to set for the separator property.
     */
    public void setSeparator(@jakarta.annotation.Nullable final Boolean value) {
        this.separator = value;
    }
    /**
     * Sets the showTitle property value. The showTitle property
     * @param value Value to set for the showTitle property.
     */
    public void setShowTitle(@jakarta.annotation.Nullable final Boolean value) {
        this.showTitle = value;
    }
    /**
     * Composed type wrapper for classes {@link Integer}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class DefinitionsPatchRequestBodyDefinitionMember10ConfigColumns implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link Integer}
         */
        private Integer integer;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link DefinitionsPatchRequestBodyDefinitionMember10ConfigColumns}
         */
        @jakarta.annotation.Nonnull
        public static DefinitionsPatchRequestBodyDefinitionMember10ConfigColumns createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final DefinitionsPatchRequestBodyDefinitionMember10ConfigColumns result = new DefinitionsPatchRequestBodyDefinitionMember10ConfigColumns();
            if (parseNode.getIntegerValue() != null) {
                result.setInteger(parseNode.getIntegerValue());
            }
            return result;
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
         * Gets the integer property value. Composed type representation for type {@link Integer}
         * @return a {@link Integer}
         */
        @jakarta.annotation.Nullable
        public Integer getInteger() {
            return this.integer;
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            if (this.getInteger() != null) {
                writer.writeIntegerValue(null, this.getInteger());
            }
        }
        /**
         * Sets the integer property value. Composed type representation for type {@link Integer}
         * @param value Value to set for the integer property.
         */
        public void setInteger(@jakarta.annotation.Nullable final Integer value) {
            this.integer = value;
        }
    }
}
