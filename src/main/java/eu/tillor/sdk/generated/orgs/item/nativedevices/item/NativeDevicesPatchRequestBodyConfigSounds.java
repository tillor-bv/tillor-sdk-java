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
public class NativeDevicesPatchRequestBodyConfigSounds implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The batteryLow property
     */
    private NativeDevicesPatchRequestBodyConfigSoundsBatteryLow batteryLow;
    /**
     * The birthday property
     */
    private NativeDevicesPatchRequestBodyConfigSoundsBirthday birthday;
    /**
     * The invoicePaid property
     */
    private NativeDevicesPatchRequestBodyConfigSoundsInvoicePaid invoicePaid;
    /**
     * The nfcFail property
     */
    private NativeDevicesPatchRequestBodyConfigSoundsNfcFail nfcFail;
    /**
     * The nfcSuccess property
     */
    private NativeDevicesPatchRequestBodyConfigSoundsNfcSuccess nfcSuccess;
    /**
     * The pdfReceived property
     */
    private NativeDevicesPatchRequestBodyConfigSoundsPdfReceived pdfReceived;
    /**
     * The updateComplete property
     */
    private NativeDevicesPatchRequestBodyConfigSoundsUpdateComplete updateComplete;
    /**
     * Instantiates a new {@link NativeDevicesPatchRequestBodyConfigSounds} and sets the default values.
     */
    public NativeDevicesPatchRequestBodyConfigSounds() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link NativeDevicesPatchRequestBodyConfigSounds}
     */
    @jakarta.annotation.Nonnull
    public static NativeDevicesPatchRequestBodyConfigSounds createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new NativeDevicesPatchRequestBodyConfigSounds();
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
     * Gets the batteryLow property value. The batteryLow property
     * @return a {@link NativeDevicesPatchRequestBodyConfigSoundsBatteryLow}
     */
    @jakarta.annotation.Nullable
    public NativeDevicesPatchRequestBodyConfigSoundsBatteryLow getBatteryLow() {
        return this.batteryLow;
    }
    /**
     * Gets the birthday property value. The birthday property
     * @return a {@link NativeDevicesPatchRequestBodyConfigSoundsBirthday}
     */
    @jakarta.annotation.Nullable
    public NativeDevicesPatchRequestBodyConfigSoundsBirthday getBirthday() {
        return this.birthday;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(7);
        deserializerMap.put("batteryLow", (n) -> { this.setBatteryLow(n.getObjectValue(NativeDevicesPatchRequestBodyConfigSoundsBatteryLow::createFromDiscriminatorValue)); });
        deserializerMap.put("birthday", (n) -> { this.setBirthday(n.getObjectValue(NativeDevicesPatchRequestBodyConfigSoundsBirthday::createFromDiscriminatorValue)); });
        deserializerMap.put("invoicePaid", (n) -> { this.setInvoicePaid(n.getObjectValue(NativeDevicesPatchRequestBodyConfigSoundsInvoicePaid::createFromDiscriminatorValue)); });
        deserializerMap.put("nfcFail", (n) -> { this.setNfcFail(n.getObjectValue(NativeDevicesPatchRequestBodyConfigSoundsNfcFail::createFromDiscriminatorValue)); });
        deserializerMap.put("nfcSuccess", (n) -> { this.setNfcSuccess(n.getObjectValue(NativeDevicesPatchRequestBodyConfigSoundsNfcSuccess::createFromDiscriminatorValue)); });
        deserializerMap.put("pdfReceived", (n) -> { this.setPdfReceived(n.getObjectValue(NativeDevicesPatchRequestBodyConfigSoundsPdfReceived::createFromDiscriminatorValue)); });
        deserializerMap.put("updateComplete", (n) -> { this.setUpdateComplete(n.getObjectValue(NativeDevicesPatchRequestBodyConfigSoundsUpdateComplete::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the invoicePaid property value. The invoicePaid property
     * @return a {@link NativeDevicesPatchRequestBodyConfigSoundsInvoicePaid}
     */
    @jakarta.annotation.Nullable
    public NativeDevicesPatchRequestBodyConfigSoundsInvoicePaid getInvoicePaid() {
        return this.invoicePaid;
    }
    /**
     * Gets the nfcFail property value. The nfcFail property
     * @return a {@link NativeDevicesPatchRequestBodyConfigSoundsNfcFail}
     */
    @jakarta.annotation.Nullable
    public NativeDevicesPatchRequestBodyConfigSoundsNfcFail getNfcFail() {
        return this.nfcFail;
    }
    /**
     * Gets the nfcSuccess property value. The nfcSuccess property
     * @return a {@link NativeDevicesPatchRequestBodyConfigSoundsNfcSuccess}
     */
    @jakarta.annotation.Nullable
    public NativeDevicesPatchRequestBodyConfigSoundsNfcSuccess getNfcSuccess() {
        return this.nfcSuccess;
    }
    /**
     * Gets the pdfReceived property value. The pdfReceived property
     * @return a {@link NativeDevicesPatchRequestBodyConfigSoundsPdfReceived}
     */
    @jakarta.annotation.Nullable
    public NativeDevicesPatchRequestBodyConfigSoundsPdfReceived getPdfReceived() {
        return this.pdfReceived;
    }
    /**
     * Gets the updateComplete property value. The updateComplete property
     * @return a {@link NativeDevicesPatchRequestBodyConfigSoundsUpdateComplete}
     */
    @jakarta.annotation.Nullable
    public NativeDevicesPatchRequestBodyConfigSoundsUpdateComplete getUpdateComplete() {
        return this.updateComplete;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("batteryLow", this.getBatteryLow());
        writer.writeObjectValue("birthday", this.getBirthday());
        writer.writeObjectValue("invoicePaid", this.getInvoicePaid());
        writer.writeObjectValue("nfcFail", this.getNfcFail());
        writer.writeObjectValue("nfcSuccess", this.getNfcSuccess());
        writer.writeObjectValue("pdfReceived", this.getPdfReceived());
        writer.writeObjectValue("updateComplete", this.getUpdateComplete());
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
     * Sets the batteryLow property value. The batteryLow property
     * @param value Value to set for the batteryLow property.
     */
    public void setBatteryLow(@jakarta.annotation.Nullable final NativeDevicesPatchRequestBodyConfigSoundsBatteryLow value) {
        this.batteryLow = value;
    }
    /**
     * Sets the birthday property value. The birthday property
     * @param value Value to set for the birthday property.
     */
    public void setBirthday(@jakarta.annotation.Nullable final NativeDevicesPatchRequestBodyConfigSoundsBirthday value) {
        this.birthday = value;
    }
    /**
     * Sets the invoicePaid property value. The invoicePaid property
     * @param value Value to set for the invoicePaid property.
     */
    public void setInvoicePaid(@jakarta.annotation.Nullable final NativeDevicesPatchRequestBodyConfigSoundsInvoicePaid value) {
        this.invoicePaid = value;
    }
    /**
     * Sets the nfcFail property value. The nfcFail property
     * @param value Value to set for the nfcFail property.
     */
    public void setNfcFail(@jakarta.annotation.Nullable final NativeDevicesPatchRequestBodyConfigSoundsNfcFail value) {
        this.nfcFail = value;
    }
    /**
     * Sets the nfcSuccess property value. The nfcSuccess property
     * @param value Value to set for the nfcSuccess property.
     */
    public void setNfcSuccess(@jakarta.annotation.Nullable final NativeDevicesPatchRequestBodyConfigSoundsNfcSuccess value) {
        this.nfcSuccess = value;
    }
    /**
     * Sets the pdfReceived property value. The pdfReceived property
     * @param value Value to set for the pdfReceived property.
     */
    public void setPdfReceived(@jakarta.annotation.Nullable final NativeDevicesPatchRequestBodyConfigSoundsPdfReceived value) {
        this.pdfReceived = value;
    }
    /**
     * Sets the updateComplete property value. The updateComplete property
     * @param value Value to set for the updateComplete property.
     */
    public void setUpdateComplete(@jakarta.annotation.Nullable final NativeDevicesPatchRequestBodyConfigSoundsUpdateComplete value) {
        this.updateComplete = value;
    }
    /**
     * Composed type wrapper for classes {@link NativeDevicesPatchRequestBodyConfigSoundsBatteryLowMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class NativeDevicesPatchRequestBodyConfigSoundsBatteryLow implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link NativeDevicesPatchRequestBodyConfigSoundsBatteryLowMember1}
         */
        private NativeDevicesPatchRequestBodyConfigSoundsBatteryLowMember1 nativeDevicesPatchRequestBodyConfigSoundsBatteryLowMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link NativeDevicesPatchRequestBodyConfigSoundsBatteryLow}
         */
        @jakarta.annotation.Nonnull
        public static NativeDevicesPatchRequestBodyConfigSoundsBatteryLow createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final NativeDevicesPatchRequestBodyConfigSoundsBatteryLow result = new NativeDevicesPatchRequestBodyConfigSoundsBatteryLow();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setNativeDevicesPatchRequestBodyConfigSoundsBatteryLowMember1(new NativeDevicesPatchRequestBodyConfigSoundsBatteryLowMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getNativeDevicesPatchRequestBodyConfigSoundsBatteryLowMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getNativeDevicesPatchRequestBodyConfigSoundsBatteryLowMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the NativeDevicesPatchRequestBody_config_sounds_batteryLowMember1 property value. Composed type representation for type {@link NativeDevicesPatchRequestBodyConfigSoundsBatteryLowMember1}
         * @return a {@link NativeDevicesPatchRequestBodyConfigSoundsBatteryLowMember1}
         */
        @jakarta.annotation.Nullable
        public NativeDevicesPatchRequestBodyConfigSoundsBatteryLowMember1 getNativeDevicesPatchRequestBodyConfigSoundsBatteryLowMember1() {
            return this.nativeDevicesPatchRequestBodyConfigSoundsBatteryLowMember1;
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
                writer.writeObjectValue(null, this.getNativeDevicesPatchRequestBodyConfigSoundsBatteryLowMember1());
            }
        }
        /**
         * Sets the NativeDevicesPatchRequestBody_config_sounds_batteryLowMember1 property value. Composed type representation for type {@link NativeDevicesPatchRequestBodyConfigSoundsBatteryLowMember1}
         * @param value Value to set for the NativeDevicesPatchRequestBody_config_sounds_batteryLowMember1 property.
         */
        public void setNativeDevicesPatchRequestBodyConfigSoundsBatteryLowMember1(@jakarta.annotation.Nullable final NativeDevicesPatchRequestBodyConfigSoundsBatteryLowMember1 value) {
            this.nativeDevicesPatchRequestBodyConfigSoundsBatteryLowMember1 = value;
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
     * Composed type wrapper for classes {@link NativeDevicesPatchRequestBodyConfigSoundsBirthdayMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class NativeDevicesPatchRequestBodyConfigSoundsBirthday implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link NativeDevicesPatchRequestBodyConfigSoundsBirthdayMember1}
         */
        private NativeDevicesPatchRequestBodyConfigSoundsBirthdayMember1 nativeDevicesPatchRequestBodyConfigSoundsBirthdayMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link NativeDevicesPatchRequestBodyConfigSoundsBirthday}
         */
        @jakarta.annotation.Nonnull
        public static NativeDevicesPatchRequestBodyConfigSoundsBirthday createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final NativeDevicesPatchRequestBodyConfigSoundsBirthday result = new NativeDevicesPatchRequestBodyConfigSoundsBirthday();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setNativeDevicesPatchRequestBodyConfigSoundsBirthdayMember1(new NativeDevicesPatchRequestBodyConfigSoundsBirthdayMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getNativeDevicesPatchRequestBodyConfigSoundsBirthdayMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getNativeDevicesPatchRequestBodyConfigSoundsBirthdayMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the NativeDevicesPatchRequestBody_config_sounds_birthdayMember1 property value. Composed type representation for type {@link NativeDevicesPatchRequestBodyConfigSoundsBirthdayMember1}
         * @return a {@link NativeDevicesPatchRequestBodyConfigSoundsBirthdayMember1}
         */
        @jakarta.annotation.Nullable
        public NativeDevicesPatchRequestBodyConfigSoundsBirthdayMember1 getNativeDevicesPatchRequestBodyConfigSoundsBirthdayMember1() {
            return this.nativeDevicesPatchRequestBodyConfigSoundsBirthdayMember1;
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
                writer.writeObjectValue(null, this.getNativeDevicesPatchRequestBodyConfigSoundsBirthdayMember1());
            }
        }
        /**
         * Sets the NativeDevicesPatchRequestBody_config_sounds_birthdayMember1 property value. Composed type representation for type {@link NativeDevicesPatchRequestBodyConfigSoundsBirthdayMember1}
         * @param value Value to set for the NativeDevicesPatchRequestBody_config_sounds_birthdayMember1 property.
         */
        public void setNativeDevicesPatchRequestBodyConfigSoundsBirthdayMember1(@jakarta.annotation.Nullable final NativeDevicesPatchRequestBodyConfigSoundsBirthdayMember1 value) {
            this.nativeDevicesPatchRequestBodyConfigSoundsBirthdayMember1 = value;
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
     * Composed type wrapper for classes {@link NativeDevicesPatchRequestBodyConfigSoundsInvoicePaidMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class NativeDevicesPatchRequestBodyConfigSoundsInvoicePaid implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link NativeDevicesPatchRequestBodyConfigSoundsInvoicePaidMember1}
         */
        private NativeDevicesPatchRequestBodyConfigSoundsInvoicePaidMember1 nativeDevicesPatchRequestBodyConfigSoundsInvoicePaidMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link NativeDevicesPatchRequestBodyConfigSoundsInvoicePaid}
         */
        @jakarta.annotation.Nonnull
        public static NativeDevicesPatchRequestBodyConfigSoundsInvoicePaid createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final NativeDevicesPatchRequestBodyConfigSoundsInvoicePaid result = new NativeDevicesPatchRequestBodyConfigSoundsInvoicePaid();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setNativeDevicesPatchRequestBodyConfigSoundsInvoicePaidMember1(new NativeDevicesPatchRequestBodyConfigSoundsInvoicePaidMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getNativeDevicesPatchRequestBodyConfigSoundsInvoicePaidMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getNativeDevicesPatchRequestBodyConfigSoundsInvoicePaidMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the NativeDevicesPatchRequestBody_config_sounds_invoicePaidMember1 property value. Composed type representation for type {@link NativeDevicesPatchRequestBodyConfigSoundsInvoicePaidMember1}
         * @return a {@link NativeDevicesPatchRequestBodyConfigSoundsInvoicePaidMember1}
         */
        @jakarta.annotation.Nullable
        public NativeDevicesPatchRequestBodyConfigSoundsInvoicePaidMember1 getNativeDevicesPatchRequestBodyConfigSoundsInvoicePaidMember1() {
            return this.nativeDevicesPatchRequestBodyConfigSoundsInvoicePaidMember1;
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
                writer.writeObjectValue(null, this.getNativeDevicesPatchRequestBodyConfigSoundsInvoicePaidMember1());
            }
        }
        /**
         * Sets the NativeDevicesPatchRequestBody_config_sounds_invoicePaidMember1 property value. Composed type representation for type {@link NativeDevicesPatchRequestBodyConfigSoundsInvoicePaidMember1}
         * @param value Value to set for the NativeDevicesPatchRequestBody_config_sounds_invoicePaidMember1 property.
         */
        public void setNativeDevicesPatchRequestBodyConfigSoundsInvoicePaidMember1(@jakarta.annotation.Nullable final NativeDevicesPatchRequestBodyConfigSoundsInvoicePaidMember1 value) {
            this.nativeDevicesPatchRequestBodyConfigSoundsInvoicePaidMember1 = value;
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
     * Composed type wrapper for classes {@link NativeDevicesPatchRequestBodyConfigSoundsNfcFailMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class NativeDevicesPatchRequestBodyConfigSoundsNfcFail implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link NativeDevicesPatchRequestBodyConfigSoundsNfcFailMember1}
         */
        private NativeDevicesPatchRequestBodyConfigSoundsNfcFailMember1 nativeDevicesPatchRequestBodyConfigSoundsNfcFailMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link NativeDevicesPatchRequestBodyConfigSoundsNfcFail}
         */
        @jakarta.annotation.Nonnull
        public static NativeDevicesPatchRequestBodyConfigSoundsNfcFail createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final NativeDevicesPatchRequestBodyConfigSoundsNfcFail result = new NativeDevicesPatchRequestBodyConfigSoundsNfcFail();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setNativeDevicesPatchRequestBodyConfigSoundsNfcFailMember1(new NativeDevicesPatchRequestBodyConfigSoundsNfcFailMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getNativeDevicesPatchRequestBodyConfigSoundsNfcFailMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getNativeDevicesPatchRequestBodyConfigSoundsNfcFailMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the NativeDevicesPatchRequestBody_config_sounds_nfcFailMember1 property value. Composed type representation for type {@link NativeDevicesPatchRequestBodyConfigSoundsNfcFailMember1}
         * @return a {@link NativeDevicesPatchRequestBodyConfigSoundsNfcFailMember1}
         */
        @jakarta.annotation.Nullable
        public NativeDevicesPatchRequestBodyConfigSoundsNfcFailMember1 getNativeDevicesPatchRequestBodyConfigSoundsNfcFailMember1() {
            return this.nativeDevicesPatchRequestBodyConfigSoundsNfcFailMember1;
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
                writer.writeObjectValue(null, this.getNativeDevicesPatchRequestBodyConfigSoundsNfcFailMember1());
            }
        }
        /**
         * Sets the NativeDevicesPatchRequestBody_config_sounds_nfcFailMember1 property value. Composed type representation for type {@link NativeDevicesPatchRequestBodyConfigSoundsNfcFailMember1}
         * @param value Value to set for the NativeDevicesPatchRequestBody_config_sounds_nfcFailMember1 property.
         */
        public void setNativeDevicesPatchRequestBodyConfigSoundsNfcFailMember1(@jakarta.annotation.Nullable final NativeDevicesPatchRequestBodyConfigSoundsNfcFailMember1 value) {
            this.nativeDevicesPatchRequestBodyConfigSoundsNfcFailMember1 = value;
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
     * Composed type wrapper for classes {@link NativeDevicesPatchRequestBodyConfigSoundsNfcSuccessMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class NativeDevicesPatchRequestBodyConfigSoundsNfcSuccess implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link NativeDevicesPatchRequestBodyConfigSoundsNfcSuccessMember1}
         */
        private NativeDevicesPatchRequestBodyConfigSoundsNfcSuccessMember1 nativeDevicesPatchRequestBodyConfigSoundsNfcSuccessMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link NativeDevicesPatchRequestBodyConfigSoundsNfcSuccess}
         */
        @jakarta.annotation.Nonnull
        public static NativeDevicesPatchRequestBodyConfigSoundsNfcSuccess createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final NativeDevicesPatchRequestBodyConfigSoundsNfcSuccess result = new NativeDevicesPatchRequestBodyConfigSoundsNfcSuccess();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setNativeDevicesPatchRequestBodyConfigSoundsNfcSuccessMember1(new NativeDevicesPatchRequestBodyConfigSoundsNfcSuccessMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getNativeDevicesPatchRequestBodyConfigSoundsNfcSuccessMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getNativeDevicesPatchRequestBodyConfigSoundsNfcSuccessMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the NativeDevicesPatchRequestBody_config_sounds_nfcSuccessMember1 property value. Composed type representation for type {@link NativeDevicesPatchRequestBodyConfigSoundsNfcSuccessMember1}
         * @return a {@link NativeDevicesPatchRequestBodyConfigSoundsNfcSuccessMember1}
         */
        @jakarta.annotation.Nullable
        public NativeDevicesPatchRequestBodyConfigSoundsNfcSuccessMember1 getNativeDevicesPatchRequestBodyConfigSoundsNfcSuccessMember1() {
            return this.nativeDevicesPatchRequestBodyConfigSoundsNfcSuccessMember1;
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
                writer.writeObjectValue(null, this.getNativeDevicesPatchRequestBodyConfigSoundsNfcSuccessMember1());
            }
        }
        /**
         * Sets the NativeDevicesPatchRequestBody_config_sounds_nfcSuccessMember1 property value. Composed type representation for type {@link NativeDevicesPatchRequestBodyConfigSoundsNfcSuccessMember1}
         * @param value Value to set for the NativeDevicesPatchRequestBody_config_sounds_nfcSuccessMember1 property.
         */
        public void setNativeDevicesPatchRequestBodyConfigSoundsNfcSuccessMember1(@jakarta.annotation.Nullable final NativeDevicesPatchRequestBodyConfigSoundsNfcSuccessMember1 value) {
            this.nativeDevicesPatchRequestBodyConfigSoundsNfcSuccessMember1 = value;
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
     * Composed type wrapper for classes {@link NativeDevicesPatchRequestBodyConfigSoundsPdfReceivedMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class NativeDevicesPatchRequestBodyConfigSoundsPdfReceived implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link NativeDevicesPatchRequestBodyConfigSoundsPdfReceivedMember1}
         */
        private NativeDevicesPatchRequestBodyConfigSoundsPdfReceivedMember1 nativeDevicesPatchRequestBodyConfigSoundsPdfReceivedMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link NativeDevicesPatchRequestBodyConfigSoundsPdfReceived}
         */
        @jakarta.annotation.Nonnull
        public static NativeDevicesPatchRequestBodyConfigSoundsPdfReceived createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final NativeDevicesPatchRequestBodyConfigSoundsPdfReceived result = new NativeDevicesPatchRequestBodyConfigSoundsPdfReceived();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setNativeDevicesPatchRequestBodyConfigSoundsPdfReceivedMember1(new NativeDevicesPatchRequestBodyConfigSoundsPdfReceivedMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getNativeDevicesPatchRequestBodyConfigSoundsPdfReceivedMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getNativeDevicesPatchRequestBodyConfigSoundsPdfReceivedMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the NativeDevicesPatchRequestBody_config_sounds_pdfReceivedMember1 property value. Composed type representation for type {@link NativeDevicesPatchRequestBodyConfigSoundsPdfReceivedMember1}
         * @return a {@link NativeDevicesPatchRequestBodyConfigSoundsPdfReceivedMember1}
         */
        @jakarta.annotation.Nullable
        public NativeDevicesPatchRequestBodyConfigSoundsPdfReceivedMember1 getNativeDevicesPatchRequestBodyConfigSoundsPdfReceivedMember1() {
            return this.nativeDevicesPatchRequestBodyConfigSoundsPdfReceivedMember1;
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
                writer.writeObjectValue(null, this.getNativeDevicesPatchRequestBodyConfigSoundsPdfReceivedMember1());
            }
        }
        /**
         * Sets the NativeDevicesPatchRequestBody_config_sounds_pdfReceivedMember1 property value. Composed type representation for type {@link NativeDevicesPatchRequestBodyConfigSoundsPdfReceivedMember1}
         * @param value Value to set for the NativeDevicesPatchRequestBody_config_sounds_pdfReceivedMember1 property.
         */
        public void setNativeDevicesPatchRequestBodyConfigSoundsPdfReceivedMember1(@jakarta.annotation.Nullable final NativeDevicesPatchRequestBodyConfigSoundsPdfReceivedMember1 value) {
            this.nativeDevicesPatchRequestBodyConfigSoundsPdfReceivedMember1 = value;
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
     * Composed type wrapper for classes {@link NativeDevicesPatchRequestBodyConfigSoundsUpdateCompleteMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class NativeDevicesPatchRequestBodyConfigSoundsUpdateComplete implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link NativeDevicesPatchRequestBodyConfigSoundsUpdateCompleteMember1}
         */
        private NativeDevicesPatchRequestBodyConfigSoundsUpdateCompleteMember1 nativeDevicesPatchRequestBodyConfigSoundsUpdateCompleteMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link NativeDevicesPatchRequestBodyConfigSoundsUpdateComplete}
         */
        @jakarta.annotation.Nonnull
        public static NativeDevicesPatchRequestBodyConfigSoundsUpdateComplete createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final NativeDevicesPatchRequestBodyConfigSoundsUpdateComplete result = new NativeDevicesPatchRequestBodyConfigSoundsUpdateComplete();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setNativeDevicesPatchRequestBodyConfigSoundsUpdateCompleteMember1(new NativeDevicesPatchRequestBodyConfigSoundsUpdateCompleteMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getNativeDevicesPatchRequestBodyConfigSoundsUpdateCompleteMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getNativeDevicesPatchRequestBodyConfigSoundsUpdateCompleteMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the NativeDevicesPatchRequestBody_config_sounds_updateCompleteMember1 property value. Composed type representation for type {@link NativeDevicesPatchRequestBodyConfigSoundsUpdateCompleteMember1}
         * @return a {@link NativeDevicesPatchRequestBodyConfigSoundsUpdateCompleteMember1}
         */
        @jakarta.annotation.Nullable
        public NativeDevicesPatchRequestBodyConfigSoundsUpdateCompleteMember1 getNativeDevicesPatchRequestBodyConfigSoundsUpdateCompleteMember1() {
            return this.nativeDevicesPatchRequestBodyConfigSoundsUpdateCompleteMember1;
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
                writer.writeObjectValue(null, this.getNativeDevicesPatchRequestBodyConfigSoundsUpdateCompleteMember1());
            }
        }
        /**
         * Sets the NativeDevicesPatchRequestBody_config_sounds_updateCompleteMember1 property value. Composed type representation for type {@link NativeDevicesPatchRequestBodyConfigSoundsUpdateCompleteMember1}
         * @param value Value to set for the NativeDevicesPatchRequestBody_config_sounds_updateCompleteMember1 property.
         */
        public void setNativeDevicesPatchRequestBodyConfigSoundsUpdateCompleteMember1(@jakarta.annotation.Nullable final NativeDevicesPatchRequestBodyConfigSoundsUpdateCompleteMember1 value) {
            this.nativeDevicesPatchRequestBodyConfigSoundsUpdateCompleteMember1 = value;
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
