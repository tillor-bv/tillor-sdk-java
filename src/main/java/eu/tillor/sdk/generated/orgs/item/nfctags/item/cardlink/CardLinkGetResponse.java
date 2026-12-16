package eu.tillor.sdk.generated.orgs.item.nfctags.item.cardlink;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class CardLinkGetResponse implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The ndefUrl property
     */
    private String ndefUrl;
    /**
     * The ndefUrlSeenAt property
     */
    private OffsetDateTime ndefUrlSeenAt;
    /**
     * The personalUrl property
     */
    private String personalUrl;
    /**
     * Instantiates a new {@link CardLinkGetResponse} and sets the default values.
     */
    public CardLinkGetResponse() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CardLinkGetResponse}
     */
    @jakarta.annotation.Nonnull
    public static CardLinkGetResponse createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CardLinkGetResponse();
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(3);
        deserializerMap.put("ndefUrl", (n) -> { this.setNdefUrl(n.getStringValue()); });
        deserializerMap.put("ndefUrlSeenAt", (n) -> { this.setNdefUrlSeenAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("personalUrl", (n) -> { this.setPersonalUrl(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the ndefUrl property value. The ndefUrl property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getNdefUrl() {
        return this.ndefUrl;
    }
    /**
     * Gets the ndefUrlSeenAt property value. The ndefUrlSeenAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getNdefUrlSeenAt() {
        return this.ndefUrlSeenAt;
    }
    /**
     * Gets the personalUrl property value. The personalUrl property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getPersonalUrl() {
        return this.personalUrl;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("ndefUrl", this.getNdefUrl());
        writer.writeOffsetDateTimeValue("ndefUrlSeenAt", this.getNdefUrlSeenAt());
        writer.writeStringValue("personalUrl", this.getPersonalUrl());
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
     * Sets the ndefUrl property value. The ndefUrl property
     * @param value Value to set for the ndefUrl property.
     */
    public void setNdefUrl(@jakarta.annotation.Nullable final String value) {
        this.ndefUrl = value;
    }
    /**
     * Sets the ndefUrlSeenAt property value. The ndefUrlSeenAt property
     * @param value Value to set for the ndefUrlSeenAt property.
     */
    public void setNdefUrlSeenAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.ndefUrlSeenAt = value;
    }
    /**
     * Sets the personalUrl property value. The personalUrl property
     * @param value Value to set for the personalUrl property.
     */
    public void setPersonalUrl(@jakarta.annotation.Nullable final String value) {
        this.personalUrl = value;
    }
}
