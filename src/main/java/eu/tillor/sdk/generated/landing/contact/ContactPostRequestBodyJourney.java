package eu.tillor.sdk.generated.landing.contact;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class ContactPostRequestBodyJourney implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The entryReferrer property
     */
    private String entryReferrer;
    /**
     * The entryUrl property
     */
    private String entryUrl;
    /**
     * The pages property
     */
    private java.util.List<String> pages;
    /**
     * Instantiates a new {@link ContactPostRequestBodyJourney} and sets the default values.
     */
    public ContactPostRequestBodyJourney() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link ContactPostRequestBodyJourney}
     */
    @jakarta.annotation.Nonnull
    public static ContactPostRequestBodyJourney createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new ContactPostRequestBodyJourney();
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
     * Gets the entryReferrer property value. The entryReferrer property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getEntryReferrer() {
        return this.entryReferrer;
    }
    /**
     * Gets the entryUrl property value. The entryUrl property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getEntryUrl() {
        return this.entryUrl;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(3);
        deserializerMap.put("entryReferrer", (n) -> { this.setEntryReferrer(n.getStringValue()); });
        deserializerMap.put("entryUrl", (n) -> { this.setEntryUrl(n.getStringValue()); });
        deserializerMap.put("pages", (n) -> { this.setPages(n.getCollectionOfPrimitiveValues(String.class)); });
        return deserializerMap;
    }
    /**
     * Gets the pages property value. The pages property
     * @return a {@link java.util.List<String>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<String> getPages() {
        return this.pages;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("entryReferrer", this.getEntryReferrer());
        writer.writeStringValue("entryUrl", this.getEntryUrl());
        writer.writeCollectionOfPrimitiveValues("pages", this.getPages());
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
     * Sets the entryReferrer property value. The entryReferrer property
     * @param value Value to set for the entryReferrer property.
     */
    public void setEntryReferrer(@jakarta.annotation.Nullable final String value) {
        this.entryReferrer = value;
    }
    /**
     * Sets the entryUrl property value. The entryUrl property
     * @param value Value to set for the entryUrl property.
     */
    public void setEntryUrl(@jakarta.annotation.Nullable final String value) {
        this.entryUrl = value;
    }
    /**
     * Sets the pages property value. The pages property
     * @param value Value to set for the pages property.
     */
    public void setPages(@jakarta.annotation.Nullable final java.util.List<String> value) {
        this.pages = value;
    }
}
