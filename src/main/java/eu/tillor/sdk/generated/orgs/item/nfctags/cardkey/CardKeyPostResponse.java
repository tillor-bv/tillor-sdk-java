package eu.tillor.sdk.generated.orgs.item.nfctags.cardkey;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import com.microsoft.kiota.serialization.UntypedNode;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class CardKeyPostResponse implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The cardKeyHex property
     */
    private Object cardKeyHex;
    /**
     * The factoryKeyHex property
     */
    private Object factoryKeyHex;
    /**
     * The keyScheme property
     */
    private String keyScheme;
    /**
     * The keyVersion property
     */
    private Integer keyVersion;
    /**
     * The previousCardKeyHexes property
     */
    private Object previousCardKeyHexes;
    /**
     * The uid property
     */
    private String uid;
    /**
     * Instantiates a new {@link CardKeyPostResponse} and sets the default values.
     */
    public CardKeyPostResponse() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CardKeyPostResponse}
     */
    @jakarta.annotation.Nonnull
    public static CardKeyPostResponse createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CardKeyPostResponse();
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
     * @return a {@link Object}: a Map, List, String, Number, Boolean or null
     */
    @jakarta.annotation.Nullable
    public Object getCardKeyHex() {
        return this.cardKeyHex;
    }
    /**
     * Gets the factoryKeyHex property value. The factoryKeyHex property
     * @return a {@link Object}: a Map, List, String, Number, Boolean or null
     */
    @jakarta.annotation.Nullable
    public Object getFactoryKeyHex() {
        return this.factoryKeyHex;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(6);
        deserializerMap.put("cardKeyHex", (n) -> { this.setCardKeyHex(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        deserializerMap.put("factoryKeyHex", (n) -> { this.setFactoryKeyHex(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        deserializerMap.put("keyScheme", (n) -> { this.setKeyScheme(n.getStringValue()); });
        deserializerMap.put("keyVersion", (n) -> { this.setKeyVersion(n.getIntegerValue()); });
        deserializerMap.put("previousCardKeyHexes", (n) -> { this.setPreviousCardKeyHexes(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        deserializerMap.put("uid", (n) -> { this.setUid(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the keyScheme property value. The keyScheme property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getKeyScheme() {
        return this.keyScheme;
    }
    /**
     * Gets the keyVersion property value. The keyVersion property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getKeyVersion() {
        return this.keyVersion;
    }
    /**
     * Gets the previousCardKeyHexes property value. The previousCardKeyHexes property
     * @return a {@link Object}: a Map, List, String, Number, Boolean or null
     */
    @jakarta.annotation.Nullable
    public Object getPreviousCardKeyHexes() {
        return this.previousCardKeyHexes;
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
        writer.writeObjectValue("cardKeyHex", eu.tillor.sdk.internal.Json.toNode(this.getCardKeyHex()));
        writer.writeObjectValue("factoryKeyHex", eu.tillor.sdk.internal.Json.toNode(this.getFactoryKeyHex()));
        writer.writeStringValue("keyScheme", this.getKeyScheme());
        writer.writeIntegerValue("keyVersion", this.getKeyVersion());
        writer.writeObjectValue("previousCardKeyHexes", eu.tillor.sdk.internal.Json.toNode(this.getPreviousCardKeyHexes()));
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
    public void setCardKeyHex(@jakarta.annotation.Nullable final Object value) {
        this.cardKeyHex = value;
    }
    /**
     * Sets the factoryKeyHex property value. The factoryKeyHex property
     * @param value Value to set for the factoryKeyHex property.
     */
    public void setFactoryKeyHex(@jakarta.annotation.Nullable final Object value) {
        this.factoryKeyHex = value;
    }
    /**
     * Sets the keyScheme property value. The keyScheme property
     * @param value Value to set for the keyScheme property.
     */
    public void setKeyScheme(@jakarta.annotation.Nullable final String value) {
        this.keyScheme = value;
    }
    /**
     * Sets the keyVersion property value. The keyVersion property
     * @param value Value to set for the keyVersion property.
     */
    public void setKeyVersion(@jakarta.annotation.Nullable final Integer value) {
        this.keyVersion = value;
    }
    /**
     * Sets the previousCardKeyHexes property value. The previousCardKeyHexes property
     * @param value Value to set for the previousCardKeyHexes property.
     */
    public void setPreviousCardKeyHexes(@jakarta.annotation.Nullable final Object value) {
        this.previousCardKeyHexes = value;
    }
    /**
     * Sets the uid property value. The uid property
     * @param value Value to set for the uid property.
     */
    public void setUid(@jakarta.annotation.Nullable final String value) {
        this.uid = value;
    }
}
