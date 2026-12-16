package eu.tillor.sdk.generated.orgs.item.accessmethods.item.sendnotification;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class SendNotificationPostRequestBody implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The sendEmail property
     */
    private Boolean sendEmail;
    /**
     * The sendPost property
     */
    private Boolean sendPost;
    /**
     * The sendPostRegisteredWithReceipt property
     */
    private Boolean sendPostRegisteredWithReceipt;
    /**
     * The sendSms property
     */
    private Boolean sendSms;
    /**
     * The sendWhatsApp property
     */
    private Boolean sendWhatsApp;
    /**
     * Instantiates a new {@link SendNotificationPostRequestBody} and sets the default values.
     */
    public SendNotificationPostRequestBody() {
        this.setAdditionalData(new HashMap<>());
        this.setSendEmail(true);
        this.setSendPost(false);
        this.setSendPostRegisteredWithReceipt(false);
        this.setSendSms(false);
        this.setSendWhatsApp(false);
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link SendNotificationPostRequestBody}
     */
    @jakarta.annotation.Nonnull
    public static SendNotificationPostRequestBody createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new SendNotificationPostRequestBody();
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
        deserializerMap.put("sendEmail", (n) -> { this.setSendEmail(n.getBooleanValue()); });
        deserializerMap.put("sendPost", (n) -> { this.setSendPost(n.getBooleanValue()); });
        deserializerMap.put("sendPostRegisteredWithReceipt", (n) -> { this.setSendPostRegisteredWithReceipt(n.getBooleanValue()); });
        deserializerMap.put("sendSms", (n) -> { this.setSendSms(n.getBooleanValue()); });
        deserializerMap.put("sendWhatsApp", (n) -> { this.setSendWhatsApp(n.getBooleanValue()); });
        return deserializerMap;
    }
    /**
     * Gets the sendEmail property value. The sendEmail property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getSendEmail() {
        return this.sendEmail;
    }
    /**
     * Gets the sendPost property value. The sendPost property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getSendPost() {
        return this.sendPost;
    }
    /**
     * Gets the sendPostRegisteredWithReceipt property value. The sendPostRegisteredWithReceipt property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getSendPostRegisteredWithReceipt() {
        return this.sendPostRegisteredWithReceipt;
    }
    /**
     * Gets the sendSms property value. The sendSms property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getSendSms() {
        return this.sendSms;
    }
    /**
     * Gets the sendWhatsApp property value. The sendWhatsApp property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getSendWhatsApp() {
        return this.sendWhatsApp;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeBooleanValue("sendEmail", this.getSendEmail());
        writer.writeBooleanValue("sendPost", this.getSendPost());
        writer.writeBooleanValue("sendPostRegisteredWithReceipt", this.getSendPostRegisteredWithReceipt());
        writer.writeBooleanValue("sendSms", this.getSendSms());
        writer.writeBooleanValue("sendWhatsApp", this.getSendWhatsApp());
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
     * Sets the sendEmail property value. The sendEmail property
     * @param value Value to set for the sendEmail property.
     */
    public void setSendEmail(@jakarta.annotation.Nullable final Boolean value) {
        this.sendEmail = value;
    }
    /**
     * Sets the sendPost property value. The sendPost property
     * @param value Value to set for the sendPost property.
     */
    public void setSendPost(@jakarta.annotation.Nullable final Boolean value) {
        this.sendPost = value;
    }
    /**
     * Sets the sendPostRegisteredWithReceipt property value. The sendPostRegisteredWithReceipt property
     * @param value Value to set for the sendPostRegisteredWithReceipt property.
     */
    public void setSendPostRegisteredWithReceipt(@jakarta.annotation.Nullable final Boolean value) {
        this.sendPostRegisteredWithReceipt = value;
    }
    /**
     * Sets the sendSms property value. The sendSms property
     * @param value Value to set for the sendSms property.
     */
    public void setSendSms(@jakarta.annotation.Nullable final Boolean value) {
        this.sendSms = value;
    }
    /**
     * Sets the sendWhatsApp property value. The sendWhatsApp property
     * @param value Value to set for the sendWhatsApp property.
     */
    public void setSendWhatsApp(@jakarta.annotation.Nullable final Boolean value) {
        this.sendWhatsApp = value;
    }
}
