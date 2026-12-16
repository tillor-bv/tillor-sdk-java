package eu.tillor.sdk.generated.orgs.item.nativedevices.item;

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
public class NativeDevicesPatchRequestBody implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The alertsEnabled property
     */
    private Boolean alertsEnabled;
    /**
     * The config property
     */
    private NativeDevicesPatchRequestBodyConfig config;
    /**
     * The kind property
     */
    private NativeDevicesPatchRequestBodyKind kind;
    /**
     * The label property
     */
    private NativeDevicesPatchRequestBodyLabel label;
    /**
     * Instantiates a new {@link NativeDevicesPatchRequestBody} and sets the default values.
     */
    public NativeDevicesPatchRequestBody() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link NativeDevicesPatchRequestBody}
     */
    @jakarta.annotation.Nonnull
    public static NativeDevicesPatchRequestBody createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new NativeDevicesPatchRequestBody();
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
     * Gets the alertsEnabled property value. The alertsEnabled property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getAlertsEnabled() {
        return this.alertsEnabled;
    }
    /**
     * Gets the config property value. The config property
     * @return a {@link NativeDevicesPatchRequestBodyConfig}
     */
    @jakarta.annotation.Nullable
    public NativeDevicesPatchRequestBodyConfig getConfig() {
        return this.config;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(4);
        deserializerMap.put("alertsEnabled", (n) -> { this.setAlertsEnabled(n.getBooleanValue()); });
        deserializerMap.put("config", (n) -> { this.setConfig(n.getObjectValue(NativeDevicesPatchRequestBodyConfig::createFromDiscriminatorValue)); });
        deserializerMap.put("kind", (n) -> { this.setKind(n.getEnumValue(NativeDevicesPatchRequestBodyKind::forValue)); });
        deserializerMap.put("label", (n) -> { this.setLabel(n.getObjectValue(NativeDevicesPatchRequestBodyLabel::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the kind property value. The kind property
     * @return a {@link NativeDevicesPatchRequestBodyKind}
     */
    @jakarta.annotation.Nullable
    public NativeDevicesPatchRequestBodyKind getKind() {
        return this.kind;
    }
    /**
     * Gets the label property value. The label property
     * @return a {@link NativeDevicesPatchRequestBodyLabel}
     */
    @jakarta.annotation.Nullable
    public NativeDevicesPatchRequestBodyLabel getLabel() {
        return this.label;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeBooleanValue("alertsEnabled", this.getAlertsEnabled());
        writer.writeObjectValue("config", this.getConfig());
        writer.writeEnumValue("kind", this.getKind());
        writer.writeObjectValue("label", this.getLabel());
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
     * Sets the alertsEnabled property value. The alertsEnabled property
     * @param value Value to set for the alertsEnabled property.
     */
    public void setAlertsEnabled(@jakarta.annotation.Nullable final Boolean value) {
        this.alertsEnabled = value;
    }
    /**
     * Sets the config property value. The config property
     * @param value Value to set for the config property.
     */
    public void setConfig(@jakarta.annotation.Nullable final NativeDevicesPatchRequestBodyConfig value) {
        this.config = value;
    }
    /**
     * Sets the kind property value. The kind property
     * @param value Value to set for the kind property.
     */
    public void setKind(@jakarta.annotation.Nullable final NativeDevicesPatchRequestBodyKind value) {
        this.kind = value;
    }
    /**
     * Sets the label property value. The label property
     * @param value Value to set for the label property.
     */
    public void setLabel(@jakarta.annotation.Nullable final NativeDevicesPatchRequestBodyLabel value) {
        this.label = value;
    }
    /**
     * Composed type wrapper for classes {@link NativeDevicesPatchRequestBodyLabelMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class NativeDevicesPatchRequestBodyLabel implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link NativeDevicesPatchRequestBodyLabelMember1}
         */
        private NativeDevicesPatchRequestBodyLabelMember1 nativeDevicesPatchRequestBodyLabelMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link NativeDevicesPatchRequestBodyLabel}
         */
        @jakarta.annotation.Nonnull
        public static NativeDevicesPatchRequestBodyLabel createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final NativeDevicesPatchRequestBodyLabel result = new NativeDevicesPatchRequestBodyLabel();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setNativeDevicesPatchRequestBodyLabelMember1(new NativeDevicesPatchRequestBodyLabelMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getNativeDevicesPatchRequestBodyLabelMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getNativeDevicesPatchRequestBodyLabelMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the NativeDevicesPatchRequestBody_labelMember1 property value. Composed type representation for type {@link NativeDevicesPatchRequestBodyLabelMember1}
         * @return a {@link NativeDevicesPatchRequestBodyLabelMember1}
         */
        @jakarta.annotation.Nullable
        public NativeDevicesPatchRequestBodyLabelMember1 getNativeDevicesPatchRequestBodyLabelMember1() {
            return this.nativeDevicesPatchRequestBodyLabelMember1;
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
                writer.writeObjectValue(null, this.getNativeDevicesPatchRequestBodyLabelMember1());
            }
        }
        /**
         * Sets the NativeDevicesPatchRequestBody_labelMember1 property value. Composed type representation for type {@link NativeDevicesPatchRequestBodyLabelMember1}
         * @param value Value to set for the NativeDevicesPatchRequestBody_labelMember1 property.
         */
        public void setNativeDevicesPatchRequestBodyLabelMember1(@jakarta.annotation.Nullable final NativeDevicesPatchRequestBodyLabelMember1 value) {
            this.nativeDevicesPatchRequestBodyLabelMember1 = value;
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
