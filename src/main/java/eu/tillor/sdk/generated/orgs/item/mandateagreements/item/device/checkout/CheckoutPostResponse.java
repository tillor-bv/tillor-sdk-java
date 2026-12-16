package eu.tillor.sdk.generated.orgs.item.mandateagreements.item.device.checkout;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class CheckoutPostResponse implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The mobileAppUrl property
     */
    private String mobileAppUrl;
    /**
     * The paymentId property
     */
    private String paymentId;
    /**
     * The paymentUrl property
     */
    private String paymentUrl;
    /**
     * The qrCode property
     */
    private CheckoutPostResponseQrCode qrCode;
    /**
     * The returnUrl property
     */
    private String returnUrl;
    /**
     * Instantiates a new {@link CheckoutPostResponse} and sets the default values.
     */
    public CheckoutPostResponse() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CheckoutPostResponse}
     */
    @jakarta.annotation.Nonnull
    public static CheckoutPostResponse createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CheckoutPostResponse();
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(5);
        deserializerMap.put("mobileAppUrl", (n) -> { this.setMobileAppUrl(n.getStringValue()); });
        deserializerMap.put("paymentId", (n) -> { this.setPaymentId(n.getStringValue()); });
        deserializerMap.put("paymentUrl", (n) -> { this.setPaymentUrl(n.getStringValue()); });
        deserializerMap.put("qrCode", (n) -> { this.setQrCode(n.getObjectValue(CheckoutPostResponseQrCode::createFromDiscriminatorValue)); });
        deserializerMap.put("returnUrl", (n) -> { this.setReturnUrl(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the mobileAppUrl property value. The mobileAppUrl property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getMobileAppUrl() {
        return this.mobileAppUrl;
    }
    /**
     * Gets the paymentId property value. The paymentId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getPaymentId() {
        return this.paymentId;
    }
    /**
     * Gets the paymentUrl property value. The paymentUrl property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getPaymentUrl() {
        return this.paymentUrl;
    }
    /**
     * Gets the qrCode property value. The qrCode property
     * @return a {@link CheckoutPostResponseQrCode}
     */
    @jakarta.annotation.Nullable
    public CheckoutPostResponseQrCode getQrCode() {
        return this.qrCode;
    }
    /**
     * Gets the returnUrl property value. The returnUrl property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getReturnUrl() {
        return this.returnUrl;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("mobileAppUrl", this.getMobileAppUrl());
        writer.writeStringValue("paymentId", this.getPaymentId());
        writer.writeStringValue("paymentUrl", this.getPaymentUrl());
        writer.writeObjectValue("qrCode", this.getQrCode());
        writer.writeStringValue("returnUrl", this.getReturnUrl());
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
     * Sets the mobileAppUrl property value. The mobileAppUrl property
     * @param value Value to set for the mobileAppUrl property.
     */
    public void setMobileAppUrl(@jakarta.annotation.Nullable final String value) {
        this.mobileAppUrl = value;
    }
    /**
     * Sets the paymentId property value. The paymentId property
     * @param value Value to set for the paymentId property.
     */
    public void setPaymentId(@jakarta.annotation.Nullable final String value) {
        this.paymentId = value;
    }
    /**
     * Sets the paymentUrl property value. The paymentUrl property
     * @param value Value to set for the paymentUrl property.
     */
    public void setPaymentUrl(@jakarta.annotation.Nullable final String value) {
        this.paymentUrl = value;
    }
    /**
     * Sets the qrCode property value. The qrCode property
     * @param value Value to set for the qrCode property.
     */
    public void setQrCode(@jakarta.annotation.Nullable final CheckoutPostResponseQrCode value) {
        this.qrCode = value;
    }
    /**
     * Sets the returnUrl property value. The returnUrl property
     * @param value Value to set for the returnUrl property.
     */
    public void setReturnUrl(@jakarta.annotation.Nullable final String value) {
        this.returnUrl = value;
    }
}
