package eu.tillor.sdk.generated.landing.contact;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class ContactPostRequestBody implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The captchaToken property
     */
    private String captchaToken;
    /**
     * The email property
     */
    private String email;
    /**
     * The journey property
     */
    private ContactPostRequestBodyJourney journey;
    /**
     * The message property
     */
    private String message;
    /**
     * The name property
     */
    private String name;
    /**
     * The phone property
     */
    private String phone;
    /**
     * The pricingQuery property
     */
    private String pricingQuery;
    /**
     * The privacyAcknowledged property
     */
    private Boolean privacyAcknowledged;
    /**
     * Instantiates a new {@link ContactPostRequestBody} and sets the default values.
     */
    public ContactPostRequestBody() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link ContactPostRequestBody}
     */
    @jakarta.annotation.Nonnull
    public static ContactPostRequestBody createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new ContactPostRequestBody();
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
     * Gets the captchaToken property value. The captchaToken property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCaptchaToken() {
        return this.captchaToken;
    }
    /**
     * Gets the email property value. The email property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getEmail() {
        return this.email;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(8);
        deserializerMap.put("captchaToken", (n) -> { this.setCaptchaToken(n.getStringValue()); });
        deserializerMap.put("email", (n) -> { this.setEmail(n.getStringValue()); });
        deserializerMap.put("journey", (n) -> { this.setJourney(n.getObjectValue(ContactPostRequestBodyJourney::createFromDiscriminatorValue)); });
        deserializerMap.put("message", (n) -> { this.setMessage(n.getStringValue()); });
        deserializerMap.put("name", (n) -> { this.setName(n.getStringValue()); });
        deserializerMap.put("phone", (n) -> { this.setPhone(n.getStringValue()); });
        deserializerMap.put("pricingQuery", (n) -> { this.setPricingQuery(n.getStringValue()); });
        deserializerMap.put("privacyAcknowledged", (n) -> { this.setPrivacyAcknowledged(n.getBooleanValue()); });
        return deserializerMap;
    }
    /**
     * Gets the journey property value. The journey property
     * @return a {@link ContactPostRequestBodyJourney}
     */
    @jakarta.annotation.Nullable
    public ContactPostRequestBodyJourney getJourney() {
        return this.journey;
    }
    /**
     * Gets the message property value. The message property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getMessage() {
        return this.message;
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
     * Gets the phone property value. The phone property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getPhone() {
        return this.phone;
    }
    /**
     * Gets the pricingQuery property value. The pricingQuery property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getPricingQuery() {
        return this.pricingQuery;
    }
    /**
     * Gets the privacyAcknowledged property value. The privacyAcknowledged property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getPrivacyAcknowledged() {
        return this.privacyAcknowledged;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("captchaToken", this.getCaptchaToken());
        writer.writeStringValue("email", this.getEmail());
        writer.writeObjectValue("journey", this.getJourney());
        writer.writeStringValue("message", this.getMessage());
        writer.writeStringValue("name", this.getName());
        writer.writeStringValue("phone", this.getPhone());
        writer.writeStringValue("pricingQuery", this.getPricingQuery());
        writer.writeBooleanValue("privacyAcknowledged", this.getPrivacyAcknowledged());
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
     * Sets the captchaToken property value. The captchaToken property
     * @param value Value to set for the captchaToken property.
     */
    public void setCaptchaToken(@jakarta.annotation.Nullable final String value) {
        this.captchaToken = value;
    }
    /**
     * Sets the email property value. The email property
     * @param value Value to set for the email property.
     */
    public void setEmail(@jakarta.annotation.Nullable final String value) {
        this.email = value;
    }
    /**
     * Sets the journey property value. The journey property
     * @param value Value to set for the journey property.
     */
    public void setJourney(@jakarta.annotation.Nullable final ContactPostRequestBodyJourney value) {
        this.journey = value;
    }
    /**
     * Sets the message property value. The message property
     * @param value Value to set for the message property.
     */
    public void setMessage(@jakarta.annotation.Nullable final String value) {
        this.message = value;
    }
    /**
     * Sets the name property value. The name property
     * @param value Value to set for the name property.
     */
    public void setName(@jakarta.annotation.Nullable final String value) {
        this.name = value;
    }
    /**
     * Sets the phone property value. The phone property
     * @param value Value to set for the phone property.
     */
    public void setPhone(@jakarta.annotation.Nullable final String value) {
        this.phone = value;
    }
    /**
     * Sets the pricingQuery property value. The pricingQuery property
     * @param value Value to set for the pricingQuery property.
     */
    public void setPricingQuery(@jakarta.annotation.Nullable final String value) {
        this.pricingQuery = value;
    }
    /**
     * Sets the privacyAcknowledged property value. The privacyAcknowledged property
     * @param value Value to set for the privacyAcknowledged property.
     */
    public void setPrivacyAcknowledged(@jakarta.annotation.Nullable final Boolean value) {
        this.privacyAcknowledged = value;
    }
}
