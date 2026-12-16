package eu.tillor.sdk.generated.orgs.item.customers.item.communicationsettings;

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
public class CommunicationSettingsPatchRequestBody implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * When enabled, inbound calls from this customer&apos;s phone number are rejected by the Voys call plan (NAK) so they end up in voicemail.
     */
    private Boolean autoVoicemailCalls;
    /**
     * Voys account number, internal extension, or phone number. Inbound calls from this customer&apos;s phone are routed here. Null disables static routing.
     */
    private CommunicationSettingsPatchRequestBodyStaticCallDestination staticCallDestination;
    /**
     * Instantiates a new {@link CommunicationSettingsPatchRequestBody} and sets the default values.
     */
    public CommunicationSettingsPatchRequestBody() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CommunicationSettingsPatchRequestBody}
     */
    @jakarta.annotation.Nonnull
    public static CommunicationSettingsPatchRequestBody createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CommunicationSettingsPatchRequestBody();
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
     * Gets the autoVoicemailCalls property value. When enabled, inbound calls from this customer&apos;s phone number are rejected by the Voys call plan (NAK) so they end up in voicemail.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getAutoVoicemailCalls() {
        return this.autoVoicemailCalls;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(2);
        deserializerMap.put("autoVoicemailCalls", (n) -> { this.setAutoVoicemailCalls(n.getBooleanValue()); });
        deserializerMap.put("staticCallDestination", (n) -> { this.setStaticCallDestination(n.getObjectValue(CommunicationSettingsPatchRequestBodyStaticCallDestination::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the staticCallDestination property value. Voys account number, internal extension, or phone number. Inbound calls from this customer&apos;s phone are routed here. Null disables static routing.
     * @return a {@link CommunicationSettingsPatchRequestBodyStaticCallDestination}
     */
    @jakarta.annotation.Nullable
    public CommunicationSettingsPatchRequestBodyStaticCallDestination getStaticCallDestination() {
        return this.staticCallDestination;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeBooleanValue("autoVoicemailCalls", this.getAutoVoicemailCalls());
        writer.writeObjectValue("staticCallDestination", this.getStaticCallDestination());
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
     * Sets the autoVoicemailCalls property value. When enabled, inbound calls from this customer&apos;s phone number are rejected by the Voys call plan (NAK) so they end up in voicemail.
     * @param value Value to set for the autoVoicemailCalls property.
     */
    public void setAutoVoicemailCalls(@jakarta.annotation.Nullable final Boolean value) {
        this.autoVoicemailCalls = value;
    }
    /**
     * Sets the staticCallDestination property value. Voys account number, internal extension, or phone number. Inbound calls from this customer&apos;s phone are routed here. Null disables static routing.
     * @param value Value to set for the staticCallDestination property.
     */
    public void setStaticCallDestination(@jakarta.annotation.Nullable final CommunicationSettingsPatchRequestBodyStaticCallDestination value) {
        this.staticCallDestination = value;
    }
    /**
     * Composed type wrapper for classes {@link CommunicationSettingsPatchRequestBodyStaticCallDestinationMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class CommunicationSettingsPatchRequestBodyStaticCallDestination implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link CommunicationSettingsPatchRequestBodyStaticCallDestinationMember1}
         */
        private CommunicationSettingsPatchRequestBodyStaticCallDestinationMember1 communicationSettingsPatchRequestBodyStaticCallDestinationMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link CommunicationSettingsPatchRequestBodyStaticCallDestination}
         */
        @jakarta.annotation.Nonnull
        public static CommunicationSettingsPatchRequestBodyStaticCallDestination createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final CommunicationSettingsPatchRequestBodyStaticCallDestination result = new CommunicationSettingsPatchRequestBodyStaticCallDestination();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setCommunicationSettingsPatchRequestBodyStaticCallDestinationMember1(new CommunicationSettingsPatchRequestBodyStaticCallDestinationMember1());
            }
            return result;
        }
        /**
         * Gets the communicationSettingsPatchRequestBody_staticCallDestinationMember1 property value. Composed type representation for type {@link CommunicationSettingsPatchRequestBodyStaticCallDestinationMember1}
         * @return a {@link CommunicationSettingsPatchRequestBodyStaticCallDestinationMember1}
         */
        @jakarta.annotation.Nullable
        public CommunicationSettingsPatchRequestBodyStaticCallDestinationMember1 getCommunicationSettingsPatchRequestBodyStaticCallDestinationMember1() {
            return this.communicationSettingsPatchRequestBodyStaticCallDestinationMember1;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getCommunicationSettingsPatchRequestBodyStaticCallDestinationMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getCommunicationSettingsPatchRequestBodyStaticCallDestinationMember1());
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
                writer.writeObjectValue(null, this.getCommunicationSettingsPatchRequestBodyStaticCallDestinationMember1());
            }
        }
        /**
         * Sets the communicationSettingsPatchRequestBody_staticCallDestinationMember1 property value. Composed type representation for type {@link CommunicationSettingsPatchRequestBodyStaticCallDestinationMember1}
         * @param value Value to set for the communicationSettingsPatchRequestBody_staticCallDestinationMember1 property.
         */
        public void setCommunicationSettingsPatchRequestBodyStaticCallDestinationMember1(@jakarta.annotation.Nullable final CommunicationSettingsPatchRequestBodyStaticCallDestinationMember1 value) {
            this.communicationSettingsPatchRequestBodyStaticCallDestinationMember1 = value;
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
