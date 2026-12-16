package eu.tillor.sdk.generated.orgs.item.vies.validate;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class ValidatePostResponse implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The address property
     */
    private String address;
    /**
     * The isValid property
     */
    private Boolean isValid;
    /**
     * The name property
     */
    private String name;
    /**
     * The originalVatNumber property
     */
    private String originalVatNumber;
    /**
     * The parsedAddress property
     */
    private ValidatePostResponseParsedAddress parsedAddress;
    /**
     * The requestDate property
     */
    private String requestDate;
    /**
     * The requestIdentifier property
     */
    private String requestIdentifier;
    /**
     * The userError property
     */
    private String userError;
    /**
     * The vatNumber property
     */
    private String vatNumber;
    /**
     * The viesApproximate property
     */
    private ValidatePostResponseViesApproximate viesApproximate;
    /**
     * Instantiates a new {@link ValidatePostResponse} and sets the default values.
     */
    public ValidatePostResponse() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link ValidatePostResponse}
     */
    @jakarta.annotation.Nonnull
    public static ValidatePostResponse createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new ValidatePostResponse();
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
     * Gets the address property value. The address property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getAddress() {
        return this.address;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(10);
        deserializerMap.put("address", (n) -> { this.setAddress(n.getStringValue()); });
        deserializerMap.put("isValid", (n) -> { this.setIsValid(n.getBooleanValue()); });
        deserializerMap.put("name", (n) -> { this.setName(n.getStringValue()); });
        deserializerMap.put("originalVatNumber", (n) -> { this.setOriginalVatNumber(n.getStringValue()); });
        deserializerMap.put("parsedAddress", (n) -> { this.setParsedAddress(n.getObjectValue(ValidatePostResponseParsedAddress::createFromDiscriminatorValue)); });
        deserializerMap.put("requestDate", (n) -> { this.setRequestDate(n.getStringValue()); });
        deserializerMap.put("requestIdentifier", (n) -> { this.setRequestIdentifier(n.getStringValue()); });
        deserializerMap.put("userError", (n) -> { this.setUserError(n.getStringValue()); });
        deserializerMap.put("vatNumber", (n) -> { this.setVatNumber(n.getStringValue()); });
        deserializerMap.put("viesApproximate", (n) -> { this.setViesApproximate(n.getObjectValue(ValidatePostResponseViesApproximate::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the isValid property value. The isValid property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getIsValid() {
        return this.isValid;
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
     * Gets the originalVatNumber property value. The originalVatNumber property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getOriginalVatNumber() {
        return this.originalVatNumber;
    }
    /**
     * Gets the parsedAddress property value. The parsedAddress property
     * @return a {@link ValidatePostResponseParsedAddress}
     */
    @jakarta.annotation.Nullable
    public ValidatePostResponseParsedAddress getParsedAddress() {
        return this.parsedAddress;
    }
    /**
     * Gets the requestDate property value. The requestDate property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getRequestDate() {
        return this.requestDate;
    }
    /**
     * Gets the requestIdentifier property value. The requestIdentifier property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getRequestIdentifier() {
        return this.requestIdentifier;
    }
    /**
     * Gets the userError property value. The userError property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getUserError() {
        return this.userError;
    }
    /**
     * Gets the vatNumber property value. The vatNumber property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getVatNumber() {
        return this.vatNumber;
    }
    /**
     * Gets the viesApproximate property value. The viesApproximate property
     * @return a {@link ValidatePostResponseViesApproximate}
     */
    @jakarta.annotation.Nullable
    public ValidatePostResponseViesApproximate getViesApproximate() {
        return this.viesApproximate;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("address", this.getAddress());
        writer.writeBooleanValue("isValid", this.getIsValid());
        writer.writeStringValue("name", this.getName());
        writer.writeStringValue("originalVatNumber", this.getOriginalVatNumber());
        writer.writeObjectValue("parsedAddress", this.getParsedAddress());
        writer.writeStringValue("requestDate", this.getRequestDate());
        writer.writeStringValue("requestIdentifier", this.getRequestIdentifier());
        writer.writeStringValue("userError", this.getUserError());
        writer.writeStringValue("vatNumber", this.getVatNumber());
        writer.writeObjectValue("viesApproximate", this.getViesApproximate());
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
     * Sets the address property value. The address property
     * @param value Value to set for the address property.
     */
    public void setAddress(@jakarta.annotation.Nullable final String value) {
        this.address = value;
    }
    /**
     * Sets the isValid property value. The isValid property
     * @param value Value to set for the isValid property.
     */
    public void setIsValid(@jakarta.annotation.Nullable final Boolean value) {
        this.isValid = value;
    }
    /**
     * Sets the name property value. The name property
     * @param value Value to set for the name property.
     */
    public void setName(@jakarta.annotation.Nullable final String value) {
        this.name = value;
    }
    /**
     * Sets the originalVatNumber property value. The originalVatNumber property
     * @param value Value to set for the originalVatNumber property.
     */
    public void setOriginalVatNumber(@jakarta.annotation.Nullable final String value) {
        this.originalVatNumber = value;
    }
    /**
     * Sets the parsedAddress property value. The parsedAddress property
     * @param value Value to set for the parsedAddress property.
     */
    public void setParsedAddress(@jakarta.annotation.Nullable final ValidatePostResponseParsedAddress value) {
        this.parsedAddress = value;
    }
    /**
     * Sets the requestDate property value. The requestDate property
     * @param value Value to set for the requestDate property.
     */
    public void setRequestDate(@jakarta.annotation.Nullable final String value) {
        this.requestDate = value;
    }
    /**
     * Sets the requestIdentifier property value. The requestIdentifier property
     * @param value Value to set for the requestIdentifier property.
     */
    public void setRequestIdentifier(@jakarta.annotation.Nullable final String value) {
        this.requestIdentifier = value;
    }
    /**
     * Sets the userError property value. The userError property
     * @param value Value to set for the userError property.
     */
    public void setUserError(@jakarta.annotation.Nullable final String value) {
        this.userError = value;
    }
    /**
     * Sets the vatNumber property value. The vatNumber property
     * @param value Value to set for the vatNumber property.
     */
    public void setVatNumber(@jakarta.annotation.Nullable final String value) {
        this.vatNumber = value;
    }
    /**
     * Sets the viesApproximate property value. The viesApproximate property
     * @param value Value to set for the viesApproximate property.
     */
    public void setViesApproximate(@jakarta.annotation.Nullable final ValidatePostResponseViesApproximate value) {
        this.viesApproximate = value;
    }
}
