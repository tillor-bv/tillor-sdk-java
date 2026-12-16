package eu.tillor.sdk.generated.orgs.item.nfctags.registerprovision;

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
public class RegisterProvisionPostRequestBody implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The cardKeyHex property
     */
    private String cardKeyHex;
    /**
     * The cardProtection property
     */
    private RegisterProvisionPostRequestBodyCardProtection cardProtection;
    /**
     * The installationId property
     */
    private String installationId;
    /**
     * The ndefUrl property
     */
    private RegisterProvisionPostRequestBodyNdefUrl ndefUrl;
    /**
     * The provisionOutcome property
     */
    private RegisterProvisionPostRequestBodyProvisionOutcome provisionOutcome;
    /**
     * The provisionSource property
     */
    private RegisterProvisionPostRequestBodyProvisionSource provisionSource;
    /**
     * The uid property
     */
    private String uid;
    /**
     * Instantiates a new {@link RegisterProvisionPostRequestBody} and sets the default values.
     */
    public RegisterProvisionPostRequestBody() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link RegisterProvisionPostRequestBody}
     */
    @jakarta.annotation.Nonnull
    public static RegisterProvisionPostRequestBody createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new RegisterProvisionPostRequestBody();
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
     * Gets the cardKeyHex property value. The cardKeyHex property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCardKeyHex() {
        return this.cardKeyHex;
    }
    /**
     * Gets the cardProtection property value. The cardProtection property
     * @return a {@link RegisterProvisionPostRequestBodyCardProtection}
     */
    @jakarta.annotation.Nullable
    public RegisterProvisionPostRequestBodyCardProtection getCardProtection() {
        return this.cardProtection;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(7);
        deserializerMap.put("cardKeyHex", (n) -> { this.setCardKeyHex(n.getStringValue()); });
        deserializerMap.put("cardProtection", (n) -> { this.setCardProtection(n.getEnumValue(RegisterProvisionPostRequestBodyCardProtection::forValue)); });
        deserializerMap.put("installationId", (n) -> { this.setInstallationId(n.getStringValue()); });
        deserializerMap.put("ndefUrl", (n) -> { this.setNdefUrl(n.getObjectValue(RegisterProvisionPostRequestBodyNdefUrl::createFromDiscriminatorValue)); });
        deserializerMap.put("provisionOutcome", (n) -> { this.setProvisionOutcome(n.getEnumValue(RegisterProvisionPostRequestBodyProvisionOutcome::forValue)); });
        deserializerMap.put("provisionSource", (n) -> { this.setProvisionSource(n.getEnumValue(RegisterProvisionPostRequestBodyProvisionSource::forValue)); });
        deserializerMap.put("uid", (n) -> { this.setUid(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the installationId property value. The installationId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getInstallationId() {
        return this.installationId;
    }
    /**
     * Gets the ndefUrl property value. The ndefUrl property
     * @return a {@link RegisterProvisionPostRequestBodyNdefUrl}
     */
    @jakarta.annotation.Nullable
    public RegisterProvisionPostRequestBodyNdefUrl getNdefUrl() {
        return this.ndefUrl;
    }
    /**
     * Gets the provisionOutcome property value. The provisionOutcome property
     * @return a {@link RegisterProvisionPostRequestBodyProvisionOutcome}
     */
    @jakarta.annotation.Nullable
    public RegisterProvisionPostRequestBodyProvisionOutcome getProvisionOutcome() {
        return this.provisionOutcome;
    }
    /**
     * Gets the provisionSource property value. The provisionSource property
     * @return a {@link RegisterProvisionPostRequestBodyProvisionSource}
     */
    @jakarta.annotation.Nullable
    public RegisterProvisionPostRequestBodyProvisionSource getProvisionSource() {
        return this.provisionSource;
    }
    /**
     * Gets the uid property value. The uid property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getUid() {
        return this.uid;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("cardKeyHex", this.getCardKeyHex());
        writer.writeEnumValue("cardProtection", this.getCardProtection());
        writer.writeStringValue("installationId", this.getInstallationId());
        writer.writeObjectValue("ndefUrl", this.getNdefUrl());
        writer.writeEnumValue("provisionOutcome", this.getProvisionOutcome());
        writer.writeEnumValue("provisionSource", this.getProvisionSource());
        writer.writeStringValue("uid", this.getUid());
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
     * Sets the cardKeyHex property value. The cardKeyHex property
     * @param value Value to set for the cardKeyHex property.
     */
    public void setCardKeyHex(@jakarta.annotation.Nullable final String value) {
        this.cardKeyHex = value;
    }
    /**
     * Sets the cardProtection property value. The cardProtection property
     * @param value Value to set for the cardProtection property.
     */
    public void setCardProtection(@jakarta.annotation.Nullable final RegisterProvisionPostRequestBodyCardProtection value) {
        this.cardProtection = value;
    }
    /**
     * Sets the installationId property value. The installationId property
     * @param value Value to set for the installationId property.
     */
    public void setInstallationId(@jakarta.annotation.Nullable final String value) {
        this.installationId = value;
    }
    /**
     * Sets the ndefUrl property value. The ndefUrl property
     * @param value Value to set for the ndefUrl property.
     */
    public void setNdefUrl(@jakarta.annotation.Nullable final RegisterProvisionPostRequestBodyNdefUrl value) {
        this.ndefUrl = value;
    }
    /**
     * Sets the provisionOutcome property value. The provisionOutcome property
     * @param value Value to set for the provisionOutcome property.
     */
    public void setProvisionOutcome(@jakarta.annotation.Nullable final RegisterProvisionPostRequestBodyProvisionOutcome value) {
        this.provisionOutcome = value;
    }
    /**
     * Sets the provisionSource property value. The provisionSource property
     * @param value Value to set for the provisionSource property.
     */
    public void setProvisionSource(@jakarta.annotation.Nullable final RegisterProvisionPostRequestBodyProvisionSource value) {
        this.provisionSource = value;
    }
    /**
     * Sets the uid property value. The uid property
     * @param value Value to set for the uid property.
     */
    public void setUid(@jakarta.annotation.Nullable final String value) {
        this.uid = value;
    }
    /**
     * Composed type wrapper for classes {@link RegisterProvisionPostRequestBodyNdefUrlMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class RegisterProvisionPostRequestBodyNdefUrl implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link RegisterProvisionPostRequestBodyNdefUrlMember1}
         */
        private RegisterProvisionPostRequestBodyNdefUrlMember1 registerProvisionPostRequestBodyNdefUrlMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link RegisterProvisionPostRequestBodyNdefUrl}
         */
        @jakarta.annotation.Nonnull
        public static RegisterProvisionPostRequestBodyNdefUrl createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final RegisterProvisionPostRequestBodyNdefUrl result = new RegisterProvisionPostRequestBodyNdefUrl();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setRegisterProvisionPostRequestBodyNdefUrlMember1(new RegisterProvisionPostRequestBodyNdefUrlMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getRegisterProvisionPostRequestBodyNdefUrlMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getRegisterProvisionPostRequestBodyNdefUrlMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the registerProvisionPostRequestBody_ndefUrlMember1 property value. Composed type representation for type {@link RegisterProvisionPostRequestBodyNdefUrlMember1}
         * @return a {@link RegisterProvisionPostRequestBodyNdefUrlMember1}
         */
        @jakarta.annotation.Nullable
        public RegisterProvisionPostRequestBodyNdefUrlMember1 getRegisterProvisionPostRequestBodyNdefUrlMember1() {
            return this.registerProvisionPostRequestBodyNdefUrlMember1;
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
                writer.writeObjectValue(null, this.getRegisterProvisionPostRequestBodyNdefUrlMember1());
            }
        }
        /**
         * Sets the registerProvisionPostRequestBody_ndefUrlMember1 property value. Composed type representation for type {@link RegisterProvisionPostRequestBodyNdefUrlMember1}
         * @param value Value to set for the registerProvisionPostRequestBody_ndefUrlMember1 property.
         */
        public void setRegisterProvisionPostRequestBodyNdefUrlMember1(@jakarta.annotation.Nullable final RegisterProvisionPostRequestBodyNdefUrlMember1 value) {
            this.registerProvisionPostRequestBodyNdefUrlMember1 = value;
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
