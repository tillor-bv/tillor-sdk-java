package eu.tillor.sdk.generated.orgs.item.walletpass.nfctags.item.activity;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class ActivityGetResponse implements AdditionalDataHolder, Parsable {
    /**
     * The addedFrom property
     */
    private java.util.List<ActivityGetResponseAddedFrom> addedFrom;
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The apple property
     */
    private ActivityGetResponseApple apple;
    /**
     * The google property
     */
    private ActivityGetResponseGoogle google;
    /**
     * The lastTap property
     */
    private ActivityGetResponseLastTap lastTap;
    /**
     * Instantiates a new {@link ActivityGetResponse} and sets the default values.
     */
    public ActivityGetResponse() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link ActivityGetResponse}
     */
    @jakarta.annotation.Nonnull
    public static ActivityGetResponse createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new ActivityGetResponse();
    }
    /**
     * Gets the addedFrom property value. The addedFrom property
     * @return a {@link java.util.List<ActivityGetResponseAddedFrom>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<ActivityGetResponseAddedFrom> getAddedFrom() {
        return this.addedFrom;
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
     * Gets the apple property value. The apple property
     * @return a {@link ActivityGetResponseApple}
     */
    @jakarta.annotation.Nullable
    public ActivityGetResponseApple getApple() {
        return this.apple;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(4);
        deserializerMap.put("addedFrom", (n) -> { this.setAddedFrom(n.getCollectionOfObjectValues(ActivityGetResponseAddedFrom::createFromDiscriminatorValue)); });
        deserializerMap.put("apple", (n) -> { this.setApple(n.getObjectValue(ActivityGetResponseApple::createFromDiscriminatorValue)); });
        deserializerMap.put("google", (n) -> { this.setGoogle(n.getObjectValue(ActivityGetResponseGoogle::createFromDiscriminatorValue)); });
        deserializerMap.put("lastTap", (n) -> { this.setLastTap(n.getObjectValue(ActivityGetResponseLastTap::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the google property value. The google property
     * @return a {@link ActivityGetResponseGoogle}
     */
    @jakarta.annotation.Nullable
    public ActivityGetResponseGoogle getGoogle() {
        return this.google;
    }
    /**
     * Gets the lastTap property value. The lastTap property
     * @return a {@link ActivityGetResponseLastTap}
     */
    @jakarta.annotation.Nullable
    public ActivityGetResponseLastTap getLastTap() {
        return this.lastTap;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeCollectionOfObjectValues("addedFrom", this.getAddedFrom());
        writer.writeObjectValue("apple", this.getApple());
        writer.writeObjectValue("google", this.getGoogle());
        writer.writeObjectValue("lastTap", this.getLastTap());
        writer.writeAdditionalData(eu.tillor.sdk.internal.Json.nodeValues(this.getAdditionalData()));
    }
    /**
     * Sets the addedFrom property value. The addedFrom property
     * @param value Value to set for the addedFrom property.
     */
    public void setAddedFrom(@jakarta.annotation.Nullable final java.util.List<ActivityGetResponseAddedFrom> value) {
        this.addedFrom = value;
    }
    /**
     * Sets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @param value Value to set for the AdditionalData property.
     */
    public void setAdditionalData(@jakarta.annotation.Nullable final Map<String, Object> value) {
        this.additionalData = value;
    }
    /**
     * Sets the apple property value. The apple property
     * @param value Value to set for the apple property.
     */
    public void setApple(@jakarta.annotation.Nullable final ActivityGetResponseApple value) {
        this.apple = value;
    }
    /**
     * Sets the google property value. The google property
     * @param value Value to set for the google property.
     */
    public void setGoogle(@jakarta.annotation.Nullable final ActivityGetResponseGoogle value) {
        this.google = value;
    }
    /**
     * Sets the lastTap property value. The lastTap property
     * @param value Value to set for the lastTap property.
     */
    public void setLastTap(@jakarta.annotation.Nullable final ActivityGetResponseLastTap value) {
        this.lastTap = value;
    }
}
