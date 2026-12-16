package eu.tillor.sdk.generated.orgs.item.notifications.external.item;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class ExternalPatchRequestBodyEmail implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * Attachment metadata only  file contents are not stored.
     */
    private java.util.List<ExternalPatchRequestBodyEmailAttachments> attachments;
    /**
     * The body property
     */
    private String body;
    /**
     * The from property
     */
    private String from;
    /**
     * HTML as the recipient received it. Sanitised on write: scripts, forms, embeds and event handlers are removed.
     */
    private String htmlBody;
    /**
     * The subject property
     */
    private String subject;
    /**
     * The to property
     */
    private String to;
    /**
     * Instantiates a new {@link ExternalPatchRequestBodyEmail} and sets the default values.
     */
    public ExternalPatchRequestBodyEmail() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link ExternalPatchRequestBodyEmail}
     */
    @jakarta.annotation.Nonnull
    public static ExternalPatchRequestBodyEmail createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new ExternalPatchRequestBodyEmail();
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
     * Gets the attachments property value. Attachment metadata only  file contents are not stored.
     * @return a {@link java.util.List<ExternalPatchRequestBodyEmailAttachments>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<ExternalPatchRequestBodyEmailAttachments> getAttachments() {
        return this.attachments;
    }
    /**
     * Gets the body property value. The body property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getBody() {
        return this.body;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(6);
        deserializerMap.put("attachments", (n) -> { this.setAttachments(n.getCollectionOfObjectValues(ExternalPatchRequestBodyEmailAttachments::createFromDiscriminatorValue)); });
        deserializerMap.put("body", (n) -> { this.setBody(n.getStringValue()); });
        deserializerMap.put("from", (n) -> { this.setFrom(n.getStringValue()); });
        deserializerMap.put("htmlBody", (n) -> { this.setHtmlBody(n.getStringValue()); });
        deserializerMap.put("subject", (n) -> { this.setSubject(n.getStringValue()); });
        deserializerMap.put("to", (n) -> { this.setTo(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the from property value. The from property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getFrom() {
        return this.from;
    }
    /**
     * Gets the htmlBody property value. HTML as the recipient received it. Sanitised on write: scripts, forms, embeds and event handlers are removed.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getHtmlBody() {
        return this.htmlBody;
    }
    /**
     * Gets the subject property value. The subject property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getSubject() {
        return this.subject;
    }
    /**
     * Gets the to property value. The to property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getTo() {
        return this.to;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeCollectionOfObjectValues("attachments", this.getAttachments());
        writer.writeStringValue("body", this.getBody());
        writer.writeStringValue("from", this.getFrom());
        writer.writeStringValue("htmlBody", this.getHtmlBody());
        writer.writeStringValue("subject", this.getSubject());
        writer.writeStringValue("to", this.getTo());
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
     * Sets the attachments property value. Attachment metadata only  file contents are not stored.
     * @param value Value to set for the attachments property.
     */
    public void setAttachments(@jakarta.annotation.Nullable final java.util.List<ExternalPatchRequestBodyEmailAttachments> value) {
        this.attachments = value;
    }
    /**
     * Sets the body property value. The body property
     * @param value Value to set for the body property.
     */
    public void setBody(@jakarta.annotation.Nullable final String value) {
        this.body = value;
    }
    /**
     * Sets the from property value. The from property
     * @param value Value to set for the from property.
     */
    public void setFrom(@jakarta.annotation.Nullable final String value) {
        this.from = value;
    }
    /**
     * Sets the htmlBody property value. HTML as the recipient received it. Sanitised on write: scripts, forms, embeds and event handlers are removed.
     * @param value Value to set for the htmlBody property.
     */
    public void setHtmlBody(@jakarta.annotation.Nullable final String value) {
        this.htmlBody = value;
    }
    /**
     * Sets the subject property value. The subject property
     * @param value Value to set for the subject property.
     */
    public void setSubject(@jakarta.annotation.Nullable final String value) {
        this.subject = value;
    }
    /**
     * Sets the to property value. The to property
     * @param value Value to set for the to property.
     */
    public void setTo(@jakarta.annotation.Nullable final String value) {
        this.to = value;
    }
}
