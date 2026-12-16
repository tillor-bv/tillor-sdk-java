package eu.tillor.sdk.generated.orgs.item.search;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class SearchGetResponseInvoiceHits implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The amountOutstanding property
     */
    private Double amountOutstanding;
    /**
     * The amountPaid property
     */
    private Double amountPaid;
    /**
     * The amountSubtotal property
     */
    private Double amountSubtotal;
    /**
     * The amountTax property
     */
    private Double amountTax;
    /**
     * The amountTotal property
     */
    private Double amountTotal;
    /**
     * The bookedById property
     */
    private String bookedById;
    /**
     * The createdAt property
     */
    private OffsetDateTime createdAt;
    /**
     * The currency property
     */
    private String currency;
    /**
     * The customerId property
     */
    private String customerId;
    /**
     * The description property
     */
    private String description;
    /**
     * The displayId property
     */
    private String displayId;
    /**
     * The dueDate property
     */
    private OffsetDateTime dueDate;
    /**
     * The excludeFromAutomatedReminders property
     */
    private Boolean excludeFromAutomatedReminders;
    /**
     * The excludeFromAutomatedRemindersUntil property
     */
    private OffsetDateTime excludeFromAutomatedRemindersUntil;
    /**
     * The id property
     */
    private String id;
    /**
     * The internalNote property
     */
    private String internalNote;
    /**
     * The invoiceDate property
     */
    private OffsetDateTime invoiceDate;
    /**
     * The mandateCollectionScheduledAt property
     */
    private OffsetDateTime mandateCollectionScheduledAt;
    /**
     * The mandateId property
     */
    private String mandateId;
    /**
     * The note property
     */
    private String note;
    /**
     * The originalDisplayId property
     */
    private String originalDisplayId;
    /**
     * The paidDate property
     */
    private OffsetDateTime paidDate;
    /**
     * The paymentStatus property
     */
    private SearchGetResponseInvoiceHitsPaymentStatus paymentStatus;
    /**
     * The peppolDocumentId property
     */
    private String peppolDocumentId;
    /**
     * The peppolProvider property
     */
    private SearchGetResponseInvoiceHitsPeppolProvider peppolProvider;
    /**
     * The peppolUblFolder property
     */
    private String peppolUblFolder;
    /**
     * The peppolUblKey property
     */
    private String peppolUblKey;
    /**
     * The reversedFromInvoiceId property
     */
    private String reversedFromInvoiceId;
    /**
     * The score property
     */
    private Double score;
    /**
     * The status property
     */
    private SearchGetResponseInvoiceHitsStatus status;
    /**
     * The structuredCommunication property
     */
    private String structuredCommunication;
    /**
     * The title property
     */
    private String title;
    /**
     * The type property
     */
    private SearchGetResponseInvoiceHitsType type;
    /**
     * The updatedAt property
     */
    private OffsetDateTime updatedAt;
    /**
     * The url property
     */
    private String url;
    /**
     * Instantiates a new {@link SearchGetResponseInvoiceHits} and sets the default values.
     */
    public SearchGetResponseInvoiceHits() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link SearchGetResponseInvoiceHits}
     */
    @jakarta.annotation.Nonnull
    public static SearchGetResponseInvoiceHits createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new SearchGetResponseInvoiceHits();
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
     * Gets the amountOutstanding property value. The amountOutstanding property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getAmountOutstanding() {
        return this.amountOutstanding;
    }
    /**
     * Gets the amountPaid property value. The amountPaid property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getAmountPaid() {
        return this.amountPaid;
    }
    /**
     * Gets the amountSubtotal property value. The amountSubtotal property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getAmountSubtotal() {
        return this.amountSubtotal;
    }
    /**
     * Gets the amountTax property value. The amountTax property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getAmountTax() {
        return this.amountTax;
    }
    /**
     * Gets the amountTotal property value. The amountTotal property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getAmountTotal() {
        return this.amountTotal;
    }
    /**
     * Gets the bookedById property value. The bookedById property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getBookedById() {
        return this.bookedById;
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
     * Gets the currency property value. The currency property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCurrency() {
        return this.currency;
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
     * Gets the displayId property value. The displayId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getDisplayId() {
        return this.displayId;
    }
    /**
     * Gets the dueDate property value. The dueDate property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getDueDate() {
        return this.dueDate;
    }
    /**
     * Gets the excludeFromAutomatedReminders property value. The excludeFromAutomatedReminders property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getExcludeFromAutomatedReminders() {
        return this.excludeFromAutomatedReminders;
    }
    /**
     * Gets the excludeFromAutomatedRemindersUntil property value. The excludeFromAutomatedRemindersUntil property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getExcludeFromAutomatedRemindersUntil() {
        return this.excludeFromAutomatedRemindersUntil;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(35);
        deserializerMap.put("amountOutstanding", (n) -> { this.setAmountOutstanding(n.getDoubleValue()); });
        deserializerMap.put("amountPaid", (n) -> { this.setAmountPaid(n.getDoubleValue()); });
        deserializerMap.put("amountSubtotal", (n) -> { this.setAmountSubtotal(n.getDoubleValue()); });
        deserializerMap.put("amountTax", (n) -> { this.setAmountTax(n.getDoubleValue()); });
        deserializerMap.put("amountTotal", (n) -> { this.setAmountTotal(n.getDoubleValue()); });
        deserializerMap.put("bookedById", (n) -> { this.setBookedById(n.getStringValue()); });
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("currency", (n) -> { this.setCurrency(n.getStringValue()); });
        deserializerMap.put("customerId", (n) -> { this.setCustomerId(n.getStringValue()); });
        deserializerMap.put("description", (n) -> { this.setDescription(n.getStringValue()); });
        deserializerMap.put("displayId", (n) -> { this.setDisplayId(n.getStringValue()); });
        deserializerMap.put("dueDate", (n) -> { this.setDueDate(n.getOffsetDateTimeValue()); });
        deserializerMap.put("excludeFromAutomatedReminders", (n) -> { this.setExcludeFromAutomatedReminders(n.getBooleanValue()); });
        deserializerMap.put("excludeFromAutomatedRemindersUntil", (n) -> { this.setExcludeFromAutomatedRemindersUntil(n.getOffsetDateTimeValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("internalNote", (n) -> { this.setInternalNote(n.getStringValue()); });
        deserializerMap.put("invoiceDate", (n) -> { this.setInvoiceDate(n.getOffsetDateTimeValue()); });
        deserializerMap.put("mandateCollectionScheduledAt", (n) -> { this.setMandateCollectionScheduledAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("mandateId", (n) -> { this.setMandateId(n.getStringValue()); });
        deserializerMap.put("note", (n) -> { this.setNote(n.getStringValue()); });
        deserializerMap.put("originalDisplayId", (n) -> { this.setOriginalDisplayId(n.getStringValue()); });
        deserializerMap.put("paidDate", (n) -> { this.setPaidDate(n.getOffsetDateTimeValue()); });
        deserializerMap.put("paymentStatus", (n) -> { this.setPaymentStatus(n.getEnumValue(SearchGetResponseInvoiceHitsPaymentStatus::forValue)); });
        deserializerMap.put("peppolDocumentId", (n) -> { this.setPeppolDocumentId(n.getStringValue()); });
        deserializerMap.put("peppolProvider", (n) -> { this.setPeppolProvider(n.getEnumValue(SearchGetResponseInvoiceHitsPeppolProvider::forValue)); });
        deserializerMap.put("peppolUblFolder", (n) -> { this.setPeppolUblFolder(n.getStringValue()); });
        deserializerMap.put("peppolUblKey", (n) -> { this.setPeppolUblKey(n.getStringValue()); });
        deserializerMap.put("reversedFromInvoiceId", (n) -> { this.setReversedFromInvoiceId(n.getStringValue()); });
        deserializerMap.put("score", (n) -> { this.setScore(n.getDoubleValue()); });
        deserializerMap.put("status", (n) -> { this.setStatus(n.getEnumValue(SearchGetResponseInvoiceHitsStatus::forValue)); });
        deserializerMap.put("structuredCommunication", (n) -> { this.setStructuredCommunication(n.getStringValue()); });
        deserializerMap.put("title", (n) -> { this.setTitle(n.getStringValue()); });
        deserializerMap.put("type", (n) -> { this.setType(n.getEnumValue(SearchGetResponseInvoiceHitsType::forValue)); });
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
     * Gets the internalNote property value. The internalNote property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getInternalNote() {
        return this.internalNote;
    }
    /**
     * Gets the invoiceDate property value. The invoiceDate property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getInvoiceDate() {
        return this.invoiceDate;
    }
    /**
     * Gets the mandateCollectionScheduledAt property value. The mandateCollectionScheduledAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getMandateCollectionScheduledAt() {
        return this.mandateCollectionScheduledAt;
    }
    /**
     * Gets the mandateId property value. The mandateId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getMandateId() {
        return this.mandateId;
    }
    /**
     * Gets the note property value. The note property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getNote() {
        return this.note;
    }
    /**
     * Gets the originalDisplayId property value. The originalDisplayId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getOriginalDisplayId() {
        return this.originalDisplayId;
    }
    /**
     * Gets the paidDate property value. The paidDate property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getPaidDate() {
        return this.paidDate;
    }
    /**
     * Gets the paymentStatus property value. The paymentStatus property
     * @return a {@link SearchGetResponseInvoiceHitsPaymentStatus}
     */
    @jakarta.annotation.Nullable
    public SearchGetResponseInvoiceHitsPaymentStatus getPaymentStatus() {
        return this.paymentStatus;
    }
    /**
     * Gets the peppolDocumentId property value. The peppolDocumentId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getPeppolDocumentId() {
        return this.peppolDocumentId;
    }
    /**
     * Gets the peppolProvider property value. The peppolProvider property
     * @return a {@link SearchGetResponseInvoiceHitsPeppolProvider}
     */
    @jakarta.annotation.Nullable
    public SearchGetResponseInvoiceHitsPeppolProvider getPeppolProvider() {
        return this.peppolProvider;
    }
    /**
     * Gets the peppolUblFolder property value. The peppolUblFolder property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getPeppolUblFolder() {
        return this.peppolUblFolder;
    }
    /**
     * Gets the peppolUblKey property value. The peppolUblKey property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getPeppolUblKey() {
        return this.peppolUblKey;
    }
    /**
     * Gets the reversedFromInvoiceId property value. The reversedFromInvoiceId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getReversedFromInvoiceId() {
        return this.reversedFromInvoiceId;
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
     * Gets the status property value. The status property
     * @return a {@link SearchGetResponseInvoiceHitsStatus}
     */
    @jakarta.annotation.Nullable
    public SearchGetResponseInvoiceHitsStatus getStatus() {
        return this.status;
    }
    /**
     * Gets the structuredCommunication property value. The structuredCommunication property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getStructuredCommunication() {
        return this.structuredCommunication;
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
     * @return a {@link SearchGetResponseInvoiceHitsType}
     */
    @jakarta.annotation.Nullable
    public SearchGetResponseInvoiceHitsType getType() {
        return this.type;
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
        writer.writeDoubleValue("amountOutstanding", this.getAmountOutstanding());
        writer.writeDoubleValue("amountPaid", this.getAmountPaid());
        writer.writeDoubleValue("amountSubtotal", this.getAmountSubtotal());
        writer.writeDoubleValue("amountTax", this.getAmountTax());
        writer.writeDoubleValue("amountTotal", this.getAmountTotal());
        writer.writeStringValue("bookedById", this.getBookedById());
        writer.writeOffsetDateTimeValue("createdAt", this.getCreatedAt());
        writer.writeStringValue("currency", this.getCurrency());
        writer.writeStringValue("customerId", this.getCustomerId());
        writer.writeStringValue("description", this.getDescription());
        writer.writeStringValue("displayId", this.getDisplayId());
        writer.writeOffsetDateTimeValue("dueDate", this.getDueDate());
        writer.writeBooleanValue("excludeFromAutomatedReminders", this.getExcludeFromAutomatedReminders());
        writer.writeOffsetDateTimeValue("excludeFromAutomatedRemindersUntil", this.getExcludeFromAutomatedRemindersUntil());
        writer.writeStringValue("id", this.getId());
        writer.writeStringValue("internalNote", this.getInternalNote());
        writer.writeOffsetDateTimeValue("invoiceDate", this.getInvoiceDate());
        writer.writeOffsetDateTimeValue("mandateCollectionScheduledAt", this.getMandateCollectionScheduledAt());
        writer.writeStringValue("mandateId", this.getMandateId());
        writer.writeStringValue("note", this.getNote());
        writer.writeStringValue("originalDisplayId", this.getOriginalDisplayId());
        writer.writeOffsetDateTimeValue("paidDate", this.getPaidDate());
        writer.writeEnumValue("paymentStatus", this.getPaymentStatus());
        writer.writeStringValue("peppolDocumentId", this.getPeppolDocumentId());
        writer.writeEnumValue("peppolProvider", this.getPeppolProvider());
        writer.writeStringValue("peppolUblFolder", this.getPeppolUblFolder());
        writer.writeStringValue("peppolUblKey", this.getPeppolUblKey());
        writer.writeStringValue("reversedFromInvoiceId", this.getReversedFromInvoiceId());
        writer.writeDoubleValue("score", this.getScore());
        writer.writeEnumValue("status", this.getStatus());
        writer.writeStringValue("structuredCommunication", this.getStructuredCommunication());
        writer.writeStringValue("title", this.getTitle());
        writer.writeEnumValue("type", this.getType());
        writer.writeOffsetDateTimeValue("updatedAt", this.getUpdatedAt());
        writer.writeStringValue("url", this.getUrl());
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
     * Sets the amountOutstanding property value. The amountOutstanding property
     * @param value Value to set for the amountOutstanding property.
     */
    public void setAmountOutstanding(@jakarta.annotation.Nullable final Double value) {
        this.amountOutstanding = value;
    }
    /**
     * Sets the amountPaid property value. The amountPaid property
     * @param value Value to set for the amountPaid property.
     */
    public void setAmountPaid(@jakarta.annotation.Nullable final Double value) {
        this.amountPaid = value;
    }
    /**
     * Sets the amountSubtotal property value. The amountSubtotal property
     * @param value Value to set for the amountSubtotal property.
     */
    public void setAmountSubtotal(@jakarta.annotation.Nullable final Double value) {
        this.amountSubtotal = value;
    }
    /**
     * Sets the amountTax property value. The amountTax property
     * @param value Value to set for the amountTax property.
     */
    public void setAmountTax(@jakarta.annotation.Nullable final Double value) {
        this.amountTax = value;
    }
    /**
     * Sets the amountTotal property value. The amountTotal property
     * @param value Value to set for the amountTotal property.
     */
    public void setAmountTotal(@jakarta.annotation.Nullable final Double value) {
        this.amountTotal = value;
    }
    /**
     * Sets the bookedById property value. The bookedById property
     * @param value Value to set for the bookedById property.
     */
    public void setBookedById(@jakarta.annotation.Nullable final String value) {
        this.bookedById = value;
    }
    /**
     * Sets the createdAt property value. The createdAt property
     * @param value Value to set for the createdAt property.
     */
    public void setCreatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.createdAt = value;
    }
    /**
     * Sets the currency property value. The currency property
     * @param value Value to set for the currency property.
     */
    public void setCurrency(@jakarta.annotation.Nullable final String value) {
        this.currency = value;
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
     * Sets the displayId property value. The displayId property
     * @param value Value to set for the displayId property.
     */
    public void setDisplayId(@jakarta.annotation.Nullable final String value) {
        this.displayId = value;
    }
    /**
     * Sets the dueDate property value. The dueDate property
     * @param value Value to set for the dueDate property.
     */
    public void setDueDate(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.dueDate = value;
    }
    /**
     * Sets the excludeFromAutomatedReminders property value. The excludeFromAutomatedReminders property
     * @param value Value to set for the excludeFromAutomatedReminders property.
     */
    public void setExcludeFromAutomatedReminders(@jakarta.annotation.Nullable final Boolean value) {
        this.excludeFromAutomatedReminders = value;
    }
    /**
     * Sets the excludeFromAutomatedRemindersUntil property value. The excludeFromAutomatedRemindersUntil property
     * @param value Value to set for the excludeFromAutomatedRemindersUntil property.
     */
    public void setExcludeFromAutomatedRemindersUntil(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.excludeFromAutomatedRemindersUntil = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the internalNote property value. The internalNote property
     * @param value Value to set for the internalNote property.
     */
    public void setInternalNote(@jakarta.annotation.Nullable final String value) {
        this.internalNote = value;
    }
    /**
     * Sets the invoiceDate property value. The invoiceDate property
     * @param value Value to set for the invoiceDate property.
     */
    public void setInvoiceDate(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.invoiceDate = value;
    }
    /**
     * Sets the mandateCollectionScheduledAt property value. The mandateCollectionScheduledAt property
     * @param value Value to set for the mandateCollectionScheduledAt property.
     */
    public void setMandateCollectionScheduledAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.mandateCollectionScheduledAt = value;
    }
    /**
     * Sets the mandateId property value. The mandateId property
     * @param value Value to set for the mandateId property.
     */
    public void setMandateId(@jakarta.annotation.Nullable final String value) {
        this.mandateId = value;
    }
    /**
     * Sets the note property value. The note property
     * @param value Value to set for the note property.
     */
    public void setNote(@jakarta.annotation.Nullable final String value) {
        this.note = value;
    }
    /**
     * Sets the originalDisplayId property value. The originalDisplayId property
     * @param value Value to set for the originalDisplayId property.
     */
    public void setOriginalDisplayId(@jakarta.annotation.Nullable final String value) {
        this.originalDisplayId = value;
    }
    /**
     * Sets the paidDate property value. The paidDate property
     * @param value Value to set for the paidDate property.
     */
    public void setPaidDate(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.paidDate = value;
    }
    /**
     * Sets the paymentStatus property value. The paymentStatus property
     * @param value Value to set for the paymentStatus property.
     */
    public void setPaymentStatus(@jakarta.annotation.Nullable final SearchGetResponseInvoiceHitsPaymentStatus value) {
        this.paymentStatus = value;
    }
    /**
     * Sets the peppolDocumentId property value. The peppolDocumentId property
     * @param value Value to set for the peppolDocumentId property.
     */
    public void setPeppolDocumentId(@jakarta.annotation.Nullable final String value) {
        this.peppolDocumentId = value;
    }
    /**
     * Sets the peppolProvider property value. The peppolProvider property
     * @param value Value to set for the peppolProvider property.
     */
    public void setPeppolProvider(@jakarta.annotation.Nullable final SearchGetResponseInvoiceHitsPeppolProvider value) {
        this.peppolProvider = value;
    }
    /**
     * Sets the peppolUblFolder property value. The peppolUblFolder property
     * @param value Value to set for the peppolUblFolder property.
     */
    public void setPeppolUblFolder(@jakarta.annotation.Nullable final String value) {
        this.peppolUblFolder = value;
    }
    /**
     * Sets the peppolUblKey property value. The peppolUblKey property
     * @param value Value to set for the peppolUblKey property.
     */
    public void setPeppolUblKey(@jakarta.annotation.Nullable final String value) {
        this.peppolUblKey = value;
    }
    /**
     * Sets the reversedFromInvoiceId property value. The reversedFromInvoiceId property
     * @param value Value to set for the reversedFromInvoiceId property.
     */
    public void setReversedFromInvoiceId(@jakarta.annotation.Nullable final String value) {
        this.reversedFromInvoiceId = value;
    }
    /**
     * Sets the score property value. The score property
     * @param value Value to set for the score property.
     */
    public void setScore(@jakarta.annotation.Nullable final Double value) {
        this.score = value;
    }
    /**
     * Sets the status property value. The status property
     * @param value Value to set for the status property.
     */
    public void setStatus(@jakarta.annotation.Nullable final SearchGetResponseInvoiceHitsStatus value) {
        this.status = value;
    }
    /**
     * Sets the structuredCommunication property value. The structuredCommunication property
     * @param value Value to set for the structuredCommunication property.
     */
    public void setStructuredCommunication(@jakarta.annotation.Nullable final String value) {
        this.structuredCommunication = value;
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
    public void setType(@jakarta.annotation.Nullable final SearchGetResponseInvoiceHitsType value) {
        this.type = value;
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
