package eu.tillor.sdk.generated.models;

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
public class NfcTagWithRelations implements AdditionalDataHolder, Parsable {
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
     * Only in the response when the request has `include=auditLogs`.
     */
    private java.util.List<AuditLog> auditLogs;
    /**
     * Only in the response when the request has `include=authorizedGroups`.
     */
    private java.util.List<NfcTagWithRelationsAuthorizedGroups> authorizedGroups;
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
     * Only in the response when the request has `include=customer`.
     */
    private NfcTagWithRelationsCustomer customer;
    /**
     * The customerId property
     */
    private String customerId;
    /**
     * The displayName property
     */
    private String displayName;
    /**
     * Only in the response when the request has `include=eventLogs`.
     */
    private java.util.List<EventLog> eventLogs;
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
     * Only in the response when the request has `include=physicalCheckReceipts`.
     */
    private java.util.List<NfcTagWithRelationsPhysicalCheckReceipts> physicalCheckReceipts;
    /**
     * Only in the response when the request has `include=transactions`.
     */
    private java.util.List<NfcTagTransaction> transactions;
    /**
     * The type property
     */
    private NfcTagWithRelationsType type;
    /**
     * The uid property
     */
    private String uid;
    /**
     * The updatedAt property
     */
    private OffsetDateTime updatedAt;
    /**
     * Only in the response when the request has `include=walletPasses`.
     */
    private java.util.List<WalletPass> walletPasses;
    /**
     * Instantiates a new {@link NfcTagWithRelations} and sets the default values.
     */
    public NfcTagWithRelations() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link NfcTagWithRelations}
     */
    @jakarta.annotation.Nonnull
    public static NfcTagWithRelations createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new NfcTagWithRelations();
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
     * Gets the auditLogs property value. Only in the response when the request has `include=auditLogs`.
     * @return a {@link java.util.List<AuditLog>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<AuditLog> getAuditLogs() {
        return this.auditLogs;
    }
    /**
     * Gets the authorizedGroups property value. Only in the response when the request has `include=authorizedGroups`.
     * @return a {@link java.util.List<NfcTagWithRelationsAuthorizedGroups>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<NfcTagWithRelationsAuthorizedGroups> getAuthorizedGroups() {
        return this.authorizedGroups;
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
     * Gets the customer property value. Only in the response when the request has `include=customer`.
     * @return a {@link NfcTagWithRelationsCustomer}
     */
    @jakarta.annotation.Nullable
    public NfcTagWithRelationsCustomer getCustomer() {
        return this.customer;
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
     * Gets the displayName property value. The displayName property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getDisplayName() {
        return this.displayName;
    }
    /**
     * Gets the eventLogs property value. Only in the response when the request has `include=eventLogs`.
     * @return a {@link java.util.List<EventLog>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<EventLog> getEventLogs() {
        return this.eventLogs;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(23);
        deserializerMap.put("activatedFrom", (n) -> { this.setActivatedFrom(n.getOffsetDateTimeValue()); });
        deserializerMap.put("activatedUntil", (n) -> { this.setActivatedUntil(n.getOffsetDateTimeValue()); });
        deserializerMap.put("auditLogs", (n) -> { this.setAuditLogs(n.getCollectionOfObjectValues(AuditLog::createFromDiscriminatorValue)); });
        deserializerMap.put("authorizedGroups", (n) -> { this.setAuthorizedGroups(n.getCollectionOfObjectValues(NfcTagWithRelationsAuthorizedGroups::createFromDiscriminatorValue)); });
        deserializerMap.put("balance", (n) -> { this.setBalance(n.getDoubleValue()); });
        deserializerMap.put("blockedAt", (n) -> { this.setBlockedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("customer", (n) -> { this.setCustomer(n.getObjectValue(NfcTagWithRelationsCustomer::createFromDiscriminatorValue)); });
        deserializerMap.put("customerId", (n) -> { this.setCustomerId(n.getStringValue()); });
        deserializerMap.put("displayName", (n) -> { this.setDisplayName(n.getStringValue()); });
        deserializerMap.put("eventLogs", (n) -> { this.setEventLogs(n.getCollectionOfObjectValues(EventLog::createFromDiscriminatorValue)); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("metadata", (n) -> { this.setMetadata(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        deserializerMap.put("ndefUrl", (n) -> { this.setNdefUrl(n.getStringValue()); });
        deserializerMap.put("ndefUrlSeenAt", (n) -> { this.setNdefUrlSeenAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("physicalBalance", (n) -> { this.setPhysicalBalance(n.getDoubleValue()); });
        deserializerMap.put("physicalCheckReceipts", (n) -> { this.setPhysicalCheckReceipts(n.getCollectionOfObjectValues(NfcTagWithRelationsPhysicalCheckReceipts::createFromDiscriminatorValue)); });
        deserializerMap.put("physicalCheckedAt", (n) -> { this.setPhysicalCheckedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("transactions", (n) -> { this.setTransactions(n.getCollectionOfObjectValues(NfcTagTransaction::createFromDiscriminatorValue)); });
        deserializerMap.put("type", (n) -> { this.setType(n.getEnumValue(NfcTagWithRelationsType::forValue)); });
        deserializerMap.put("uid", (n) -> { this.setUid(n.getStringValue()); });
        deserializerMap.put("updatedAt", (n) -> { this.setUpdatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("walletPasses", (n) -> { this.setWalletPasses(n.getCollectionOfObjectValues(WalletPass::createFromDiscriminatorValue)); });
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
     * Gets the physicalCheckReceipts property value. Only in the response when the request has `include=physicalCheckReceipts`.
     * @return a {@link java.util.List<NfcTagWithRelationsPhysicalCheckReceipts>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<NfcTagWithRelationsPhysicalCheckReceipts> getPhysicalCheckReceipts() {
        return this.physicalCheckReceipts;
    }
    /**
     * Gets the transactions property value. Only in the response when the request has `include=transactions`.
     * @return a {@link java.util.List<NfcTagTransaction>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<NfcTagTransaction> getTransactions() {
        return this.transactions;
    }
    /**
     * Gets the type property value. The type property
     * @return a {@link NfcTagWithRelationsType}
     */
    @jakarta.annotation.Nullable
    public NfcTagWithRelationsType getType() {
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
     * Gets the walletPasses property value. Only in the response when the request has `include=walletPasses`.
     * @return a {@link java.util.List<WalletPass>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<WalletPass> getWalletPasses() {
        return this.walletPasses;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeOffsetDateTimeValue("activatedFrom", this.getActivatedFrom());
        writer.writeOffsetDateTimeValue("activatedUntil", this.getActivatedUntil());
        writer.writeCollectionOfObjectValues("auditLogs", this.getAuditLogs());
        writer.writeCollectionOfObjectValues("authorizedGroups", this.getAuthorizedGroups());
        writer.writeDoubleValue("balance", this.getBalance());
        writer.writeOffsetDateTimeValue("blockedAt", this.getBlockedAt());
        writer.writeOffsetDateTimeValue("createdAt", this.getCreatedAt());
        writer.writeObjectValue("customer", this.getCustomer());
        writer.writeStringValue("customerId", this.getCustomerId());
        writer.writeStringValue("displayName", this.getDisplayName());
        writer.writeCollectionOfObjectValues("eventLogs", this.getEventLogs());
        writer.writeStringValue("id", this.getId());
        writer.writeObjectValue("metadata", eu.tillor.sdk.internal.Json.toNode(this.getMetadata()));
        writer.writeStringValue("ndefUrl", this.getNdefUrl());
        writer.writeOffsetDateTimeValue("ndefUrlSeenAt", this.getNdefUrlSeenAt());
        writer.writeDoubleValue("physicalBalance", this.getPhysicalBalance());
        writer.writeOffsetDateTimeValue("physicalCheckedAt", this.getPhysicalCheckedAt());
        writer.writeCollectionOfObjectValues("physicalCheckReceipts", this.getPhysicalCheckReceipts());
        writer.writeCollectionOfObjectValues("transactions", this.getTransactions());
        writer.writeEnumValue("type", this.getType());
        writer.writeStringValue("uid", this.getUid());
        writer.writeOffsetDateTimeValue("updatedAt", this.getUpdatedAt());
        writer.writeCollectionOfObjectValues("walletPasses", this.getWalletPasses());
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
     * Sets the auditLogs property value. Only in the response when the request has `include=auditLogs`.
     * @param value Value to set for the auditLogs property.
     */
    public void setAuditLogs(@jakarta.annotation.Nullable final java.util.List<AuditLog> value) {
        this.auditLogs = value;
    }
    /**
     * Sets the authorizedGroups property value. Only in the response when the request has `include=authorizedGroups`.
     * @param value Value to set for the authorizedGroups property.
     */
    public void setAuthorizedGroups(@jakarta.annotation.Nullable final java.util.List<NfcTagWithRelationsAuthorizedGroups> value) {
        this.authorizedGroups = value;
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
     * Sets the customer property value. Only in the response when the request has `include=customer`.
     * @param value Value to set for the customer property.
     */
    public void setCustomer(@jakarta.annotation.Nullable final NfcTagWithRelationsCustomer value) {
        this.customer = value;
    }
    /**
     * Sets the customerId property value. The customerId property
     * @param value Value to set for the customerId property.
     */
    public void setCustomerId(@jakarta.annotation.Nullable final String value) {
        this.customerId = value;
    }
    /**
     * Sets the displayName property value. The displayName property
     * @param value Value to set for the displayName property.
     */
    public void setDisplayName(@jakarta.annotation.Nullable final String value) {
        this.displayName = value;
    }
    /**
     * Sets the eventLogs property value. Only in the response when the request has `include=eventLogs`.
     * @param value Value to set for the eventLogs property.
     */
    public void setEventLogs(@jakarta.annotation.Nullable final java.util.List<EventLog> value) {
        this.eventLogs = value;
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
     * Sets the physicalCheckReceipts property value. Only in the response when the request has `include=physicalCheckReceipts`.
     * @param value Value to set for the physicalCheckReceipts property.
     */
    public void setPhysicalCheckReceipts(@jakarta.annotation.Nullable final java.util.List<NfcTagWithRelationsPhysicalCheckReceipts> value) {
        this.physicalCheckReceipts = value;
    }
    /**
     * Sets the transactions property value. Only in the response when the request has `include=transactions`.
     * @param value Value to set for the transactions property.
     */
    public void setTransactions(@jakarta.annotation.Nullable final java.util.List<NfcTagTransaction> value) {
        this.transactions = value;
    }
    /**
     * Sets the type property value. The type property
     * @param value Value to set for the type property.
     */
    public void setType(@jakarta.annotation.Nullable final NfcTagWithRelationsType value) {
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
     * Sets the walletPasses property value. Only in the response when the request has `include=walletPasses`.
     * @param value Value to set for the walletPasses property.
     */
    public void setWalletPasses(@jakarta.annotation.Nullable final java.util.List<WalletPass> value) {
        this.walletPasses = value;
    }
}
