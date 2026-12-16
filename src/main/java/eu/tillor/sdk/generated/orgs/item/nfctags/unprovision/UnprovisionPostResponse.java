package eu.tillor.sdk.generated.orgs.item.nfctags.unprovision;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class UnprovisionPostResponse implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The alreadyUnprovisioned property
     */
    private Boolean alreadyUnprovisioned;
    /**
     * The tagId property
     */
    private String tagId;
    /**
     * Instantiates a new {@link UnprovisionPostResponse} and sets the default values.
     */
    public UnprovisionPostResponse() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link UnprovisionPostResponse}
     */
    @jakarta.annotation.Nonnull
    public static UnprovisionPostResponse createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new UnprovisionPostResponse();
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
     * Gets the alreadyUnprovisioned property value. The alreadyUnprovisioned property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getAlreadyUnprovisioned() {
        return this.alreadyUnprovisioned;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(2);
        deserializerMap.put("alreadyUnprovisioned", (n) -> { this.setAlreadyUnprovisioned(n.getBooleanValue()); });
        deserializerMap.put("tagId", (n) -> { this.setTagId(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the tagId property value. The tagId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getTagId() {
        return this.tagId;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeBooleanValue("alreadyUnprovisioned", this.getAlreadyUnprovisioned());
        writer.writeStringValue("tagId", this.getTagId());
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
     * Sets the alreadyUnprovisioned property value. The alreadyUnprovisioned property
     * @param value Value to set for the alreadyUnprovisioned property.
     */
    public void setAlreadyUnprovisioned(@jakarta.annotation.Nullable final Boolean value) {
        this.alreadyUnprovisioned = value;
    }
    /**
     * Sets the tagId property value. The tagId property
     * @param value Value to set for the tagId property.
     */
    public void setTagId(@jakarta.annotation.Nullable final String value) {
        this.tagId = value;
    }
}
