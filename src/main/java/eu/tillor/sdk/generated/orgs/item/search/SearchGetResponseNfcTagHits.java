package eu.tillor.sdk.generated.orgs.item.search;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import com.microsoft.kiota.serialization.UntypedNode;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class SearchGetResponseNfcTagHits implements AdditionalDataHolder, Parsable {
    /**
     * The activatedFrom property
     */
    private OffsetDateTime activatedFrom;
    /**
     * The activatedUntil property
     */
    private OffsetDateTime activatedUntil;
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The balance property
     */
    private Double balance;
    /**
     * The blockedAt property
     */
    private OffsetDateTime blockedAt;
    /**
     * The createdAt property
     */
    private OffsetDateTime createdAt;
    /**
     * The customerId property
     */
    private String customerId;
    /**
     * The description property
     */
    private String description;
    /**
     * The displayName property
     */
    private String displayName;
    /**
     * The id property
     */
    private String id;
    /**
     * The metadata property
     */
    private Object metadata;
    /**
     * The ndefUrl property
     */
    private String ndefUrl;
    /**
     * The ndefUrlSeenAt property
     */
    private OffsetDateTime ndefUrlSeenAt;
    /**
     * The physicalBalance property
     */
    private Double physicalBalance;
    /**
     * The physicalCheckedAt property
     */
    private OffsetDateTime physicalCheckedAt;
    /**
     * The score property
     */
    private Double score;
    /**
     * The title property
     */
    private String title;
    /**
     * The type property
     */
    private SearchGetResponseNfcTagHitsType type;
    /**
     * The uid property
     */
    private String uid;
    /**
     * The updatedAt property
     */
    private OffsetDateTime updatedAt;
    /**
     * The url property
     */
    private String url;
    /**
     * Instantiates a new {@link SearchGetResponseNfcTagHits} and sets the default values.
     */
    public SearchGetResponseNfcTagHits() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link SearchGetResponseNfcTagHits}
     */
    @jakarta.annotation.Nonnull
    public static SearchGetResponseNfcTagHits createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new SearchGetResponseNfcTagHits();
    }
    /**
     * Gets the activatedFrom property value. The activatedFrom property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getActivatedFrom() {
        return this.activatedFrom;
    }
    /**
     * Gets the activatedUntil property value. The activatedUntil property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getActivatedUntil() {
        return this.activatedUntil;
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
     * Gets the balance property value. The balance property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getBalance() {
        return this.balance;
    }
    /**
     * Gets the blockedAt property value. The blockedAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getBlockedAt() {
        return this.blockedAt;
    }
    /**
     * Gets the createdAt property value. The createdAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getCreatedAt() {
        return this.createdAt;
    }
    /**
     * Gets the customerId property value. The customerId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCustomerId() {
        return this.customerId;
    }
    /**
     * Gets the description property value. The description property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getDescription() {
        return this.description;
    }
    /**
     * Gets the displayName property value. The displayName property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getDisplayName() {
        return this.displayName;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(20);
        deserializerMap.put("activatedFrom", (n) -> { this.setActivatedFrom(n.getOffsetDateTimeValue()); });
        deserializerMap.put("activatedUntil", (n) -> { this.setActivatedUntil(n.getOffsetDateTimeValue()); });
        deserializerMap.put("balance", (n) -> { this.setBalance(n.getDoubleValue()); });
        deserializerMap.put("blockedAt", (n) -> { this.setBlockedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("customerId", (n) -> { this.setCustomerId(n.getStringValue()); });
        deserializerMap.put("description", (n) -> { this.setDescription(n.getStringValue()); });
        deserializerMap.put("displayName", (n) -> { this.setDisplayName(n.getStringValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("metadata", (n) -> { this.setMetadata(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        deserializerMap.put("ndefUrl", (n) -> { this.setNdefUrl(n.getStringValue()); });
        deserializerMap.put("ndefUrlSeenAt", (n) -> { this.setNdefUrlSeenAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("physicalBalance", (n) -> { this.setPhysicalBalance(n.getDoubleValue()); });
        deserializerMap.put("physicalCheckedAt", (n) -> { this.setPhysicalCheckedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("score", (n) -> { this.setScore(n.getDoubleValue()); });
        deserializerMap.put("title", (n) -> { this.setTitle(n.getStringValue()); });
        deserializerMap.put("type", (n) -> { this.setType(n.getEnumValue(SearchGetResponseNfcTagHitsType::forValue)); });
        deserializerMap.put("uid", (n) -> { this.setUid(n.getStringValue()); });
        deserializerMap.put("updatedAt", (n) -> { this.setUpdatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("url", (n) -> { this.setUrl(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the id property value. The id property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getId() {
        return this.id;
    }
    /**
     * Gets the metadata property value. The metadata property
     * @return a {@link Object}: a Map, List, String, Number, Boolean or null
     */
    @jakarta.annotation.Nullable
    public Object getMetadata() {
        return this.metadata;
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
     * Gets the physicalBalance property value. The physicalBalance property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getPhysicalBalance() {
        return this.physicalBalance;
    }
    /**
     * Gets the physicalCheckedAt property value. The physicalCheckedAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getPhysicalCheckedAt() {
        return this.physicalCheckedAt;
    }
    /**
     * Gets the score property value. The score property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getScore() {
        return this.score;
    }
    /**
     * Gets the title property value. The title property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getTitle() {
        return this.title;
    }
    /**
     * Gets the type property value. The type property
     * @return a {@link SearchGetResponseNfcTagHitsType}
     */
    @jakarta.annotation.Nullable
    public SearchGetResponseNfcTagHitsType getType() {
        return this.type;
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
     * Gets the updatedAt property value. The updatedAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getUpdatedAt() {
        return this.updatedAt;
    }
    /**
     * Gets the url property value. The url property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getUrl() {
        return this.url;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeOffsetDateTimeValue("activatedFrom", this.getActivatedFrom());
        writer.writeOffsetDateTimeValue("activatedUntil", this.getActivatedUntil());
        writer.writeDoubleValue("balance", this.getBalance());
        writer.writeOffsetDateTimeValue("blockedAt", this.getBlockedAt());
        writer.writeOffsetDateTimeValue("createdAt", this.getCreatedAt());
        writer.writeStringValue("customerId", this.getCustomerId());
        writer.writeStringValue("description", this.getDescription());
        writer.writeStringValue("displayName", this.getDisplayName());
        writer.writeStringValue("id", this.getId());
        writer.writeObjectValue("metadata", eu.tillor.sdk.internal.Json.toNode(this.getMetadata()));
        writer.writeStringValue("ndefUrl", this.getNdefUrl());
        writer.writeOffsetDateTimeValue("ndefUrlSeenAt", this.getNdefUrlSeenAt());
        writer.writeDoubleValue("physicalBalance", this.getPhysicalBalance());
        writer.writeOffsetDateTimeValue("physicalCheckedAt", this.getPhysicalCheckedAt());
        writer.writeDoubleValue("score", this.getScore());
        writer.writeStringValue("title", this.getTitle());
        writer.writeEnumValue("type", this.getType());
        writer.writeStringValue("uid", this.getUid());
        writer.writeOffsetDateTimeValue("updatedAt", this.getUpdatedAt());
        writer.writeStringValue("url", this.getUrl());
        writer.writeAdditionalData(eu.tillor.sdk.internal.Json.nodeValues(this.getAdditionalData()));
    }
    /**
     * Sets the activatedFrom property value. The activatedFrom property
     * @param value Value to set for the activatedFrom property.
     */
    public void setActivatedFrom(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.activatedFrom = value;
    }
    /**
     * Sets the activatedUntil property value. The activatedUntil property
     * @param value Value to set for the activatedUntil property.
     */
    public void setActivatedUntil(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.activatedUntil = value;
    }
    /**
     * Sets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @param value Value to set for the AdditionalData property.
     */
    public void setAdditionalData(@jakarta.annotation.Nullable final Map<String, Object> value) {
        this.additionalData = value;
    }
    /**
     * Sets the balance property value. The balance property
     * @param value Value to set for the balance property.
     */
    public void setBalance(@jakarta.annotation.Nullable final Double value) {
        this.balance = value;
    }
    /**
     * Sets the blockedAt property value. The blockedAt property
     * @param value Value to set for the blockedAt property.
     */
    public void setBlockedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.blockedAt = value;
    }
    /**
     * Sets the createdAt property value. The createdAt property
     * @param value Value to set for the createdAt property.
     */
    public void setCreatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.createdAt = value;
    }
    /**
     * Sets the customerId property value. The customerId property
     * @param value Value to set for the customerId property.
     */
    public void setCustomerId(@jakarta.annotation.Nullable final String value) {
        this.customerId = value;
    }
    /**
     * Sets the description property value. The description property
     * @param value Value to set for the description property.
     */
    public void setDescription(@jakarta.annotation.Nullable final String value) {
        this.description = value;
    }
    /**
     * Sets the displayName property value. The displayName property
     * @param value Value to set for the displayName property.
     */
    public void setDisplayName(@jakarta.annotation.Nullable final String value) {
        this.displayName = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the metadata property value. The metadata property
     * @param value Value to set for the metadata property.
     */
    public void setMetadata(@jakarta.annotation.Nullable final Object value) {
        this.metadata = value;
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
     * Sets the physicalBalance property value. The physicalBalance property
     * @param value Value to set for the physicalBalance property.
     */
    public void setPhysicalBalance(@jakarta.annotation.Nullable final Double value) {
        this.physicalBalance = value;
    }
    /**
     * Sets the physicalCheckedAt property value. The physicalCheckedAt property
     * @param value Value to set for the physicalCheckedAt property.
     */
    public void setPhysicalCheckedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.physicalCheckedAt = value;
    }
    /**
     * Sets the score property value. The score property
     * @param value Value to set for the score property.
     */
    public void setScore(@jakarta.annotation.Nullable final Double value) {
        this.score = value;
    }
    /**
     * Sets the title property value. The title property
     * @param value Value to set for the title property.
     */
    public void setTitle(@jakarta.annotation.Nullable final String value) {
        this.title = value;
    }
    /**
     * Sets the type property value. The type property
     * @param value Value to set for the type property.
     */
    public void setType(@jakarta.annotation.Nullable final SearchGetResponseNfcTagHitsType value) {
        this.type = value;
    }
    /**
     * Sets the uid property value. The uid property
     * @param value Value to set for the uid property.
     */
    public void setUid(@jakarta.annotation.Nullable final String value) {
        this.uid = value;
    }
    /**
     * Sets the updatedAt property value. The updatedAt property
     * @param value Value to set for the updatedAt property.
     */
    public void setUpdatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.updatedAt = value;
    }
    /**
     * Sets the url property value. The url property
     * @param value Value to set for the url property.
     */
    public void setUrl(@jakarta.annotation.Nullable final String value) {
        this.url = value;
    }
}
