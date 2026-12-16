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
/**
 * Only in the response when the request has `include=tillieKnowledgeSource`.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class AttachmentWithRelationsTillieKnowledgeSource implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The crawlState property
     */
    private Object crawlState;
    /**
     * The createdAt property
     */
    private OffsetDateTime createdAt;
    /**
     * The createdById property
     */
    private String createdById;
    /**
     * The enabled property
     */
    private Boolean enabled;
    /**
     * The excludePaths property
     */
    private java.util.List<String> excludePaths;
    /**
     * The id property
     */
    private String id;
    /**
     * The ignoreRobotsTxt property
     */
    private Boolean ignoreRobotsTxt;
    /**
     * The includePaths property
     */
    private java.util.List<String> includePaths;
    /**
     * The languages property
     */
    private java.util.List<String> languages;
    /**
     * The lastCheckedAt property
     */
    private OffsetDateTime lastCheckedAt;
    /**
     * The lastErrorCode property
     */
    private String lastErrorCode;
    /**
     * The lastErrorDetail property
     */
    private String lastErrorDetail;
    /**
     * The lastFullCrawlAt property
     */
    private OffsetDateTime lastFullCrawlAt;
    /**
     * The lastIndexedAt property
     */
    private OffsetDateTime lastIndexedAt;
    /**
     * The maxPages property
     */
    private Double maxPages;
    /**
     * The name property
     */
    private String name;
    /**
     * The noteBody property
     */
    private String noteBody;
    /**
     * The pageCount property
     */
    private Double pageCount;
    /**
     * The pagesDiscovered property
     */
    private Double pagesDiscovered;
    /**
     * The pagesFailed property
     */
    private Double pagesFailed;
    /**
     * The pagesProcessed property
     */
    private Double pagesProcessed;
    /**
     * The pagesSkipped property
     */
    private Double pagesSkipped;
    /**
     * The pinned property
     */
    private Boolean pinned;
    /**
     * The runId property
     */
    private String runId;
    /**
     * The runStartedAt property
     */
    private OffsetDateTime runStartedAt;
    /**
     * The status property
     */
    private AttachmentWithRelationsTillieKnowledgeSourceStatus status;
    /**
     * The type property
     */
    private AttachmentWithRelationsTillieKnowledgeSourceType type;
    /**
     * The updatedAt property
     */
    private OffsetDateTime updatedAt;
    /**
     * The url property
     */
    private String url;
    /**
     * Instantiates a new {@link AttachmentWithRelationsTillieKnowledgeSource} and sets the default values.
     */
    public AttachmentWithRelationsTillieKnowledgeSource() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link AttachmentWithRelationsTillieKnowledgeSource}
     */
    @jakarta.annotation.Nonnull
    public static AttachmentWithRelationsTillieKnowledgeSource createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new AttachmentWithRelationsTillieKnowledgeSource();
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
     * Gets the crawlState property value. The crawlState property
     * @return a {@link Object}: a Map, List, String, Number, Boolean or null
     */
    @jakarta.annotation.Nullable
    public Object getCrawlState() {
        return this.crawlState;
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
     * Gets the createdById property value. The createdById property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCreatedById() {
        return this.createdById;
    }
    /**
     * Gets the enabled property value. The enabled property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getEnabled() {
        return this.enabled;
    }
    /**
     * Gets the excludePaths property value. The excludePaths property
     * @return a {@link java.util.List<String>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<String> getExcludePaths() {
        return this.excludePaths;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(29);
        deserializerMap.put("crawlState", (n) -> { this.setCrawlState(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("createdById", (n) -> { this.setCreatedById(n.getStringValue()); });
        deserializerMap.put("enabled", (n) -> { this.setEnabled(n.getBooleanValue()); });
        deserializerMap.put("excludePaths", (n) -> { this.setExcludePaths(n.getCollectionOfPrimitiveValues(String.class)); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("ignoreRobotsTxt", (n) -> { this.setIgnoreRobotsTxt(n.getBooleanValue()); });
        deserializerMap.put("includePaths", (n) -> { this.setIncludePaths(n.getCollectionOfPrimitiveValues(String.class)); });
        deserializerMap.put("languages", (n) -> { this.setLanguages(n.getCollectionOfPrimitiveValues(String.class)); });
        deserializerMap.put("lastCheckedAt", (n) -> { this.setLastCheckedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("lastErrorCode", (n) -> { this.setLastErrorCode(n.getStringValue()); });
        deserializerMap.put("lastErrorDetail", (n) -> { this.setLastErrorDetail(n.getStringValue()); });
        deserializerMap.put("lastFullCrawlAt", (n) -> { this.setLastFullCrawlAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("lastIndexedAt", (n) -> { this.setLastIndexedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("maxPages", (n) -> { this.setMaxPages(n.getDoubleValue()); });
        deserializerMap.put("name", (n) -> { this.setName(n.getStringValue()); });
        deserializerMap.put("noteBody", (n) -> { this.setNoteBody(n.getStringValue()); });
        deserializerMap.put("pageCount", (n) -> { this.setPageCount(n.getDoubleValue()); });
        deserializerMap.put("pagesDiscovered", (n) -> { this.setPagesDiscovered(n.getDoubleValue()); });
        deserializerMap.put("pagesFailed", (n) -> { this.setPagesFailed(n.getDoubleValue()); });
        deserializerMap.put("pagesProcessed", (n) -> { this.setPagesProcessed(n.getDoubleValue()); });
        deserializerMap.put("pagesSkipped", (n) -> { this.setPagesSkipped(n.getDoubleValue()); });
        deserializerMap.put("pinned", (n) -> { this.setPinned(n.getBooleanValue()); });
        deserializerMap.put("runId", (n) -> { this.setRunId(n.getStringValue()); });
        deserializerMap.put("runStartedAt", (n) -> { this.setRunStartedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("status", (n) -> { this.setStatus(n.getEnumValue(AttachmentWithRelationsTillieKnowledgeSourceStatus::forValue)); });
        deserializerMap.put("type", (n) -> { this.setType(n.getEnumValue(AttachmentWithRelationsTillieKnowledgeSourceType::forValue)); });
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
     * Gets the ignoreRobotsTxt property value. The ignoreRobotsTxt property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getIgnoreRobotsTxt() {
        return this.ignoreRobotsTxt;
    }
    /**
     * Gets the includePaths property value. The includePaths property
     * @return a {@link java.util.List<String>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<String> getIncludePaths() {
        return this.includePaths;
    }
    /**
     * Gets the languages property value. The languages property
     * @return a {@link java.util.List<String>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<String> getLanguages() {
        return this.languages;
    }
    /**
     * Gets the lastCheckedAt property value. The lastCheckedAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getLastCheckedAt() {
        return this.lastCheckedAt;
    }
    /**
     * Gets the lastErrorCode property value. The lastErrorCode property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getLastErrorCode() {
        return this.lastErrorCode;
    }
    /**
     * Gets the lastErrorDetail property value. The lastErrorDetail property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getLastErrorDetail() {
        return this.lastErrorDetail;
    }
    /**
     * Gets the lastFullCrawlAt property value. The lastFullCrawlAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getLastFullCrawlAt() {
        return this.lastFullCrawlAt;
    }
    /**
     * Gets the lastIndexedAt property value. The lastIndexedAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getLastIndexedAt() {
        return this.lastIndexedAt;
    }
    /**
     * Gets the maxPages property value. The maxPages property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getMaxPages() {
        return this.maxPages;
    }
    /**
     * Gets the name property value. The name property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getName() {
        return this.name;
    }
    /**
     * Gets the noteBody property value. The noteBody property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getNoteBody() {
        return this.noteBody;
    }
    /**
     * Gets the pageCount property value. The pageCount property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getPageCount() {
        return this.pageCount;
    }
    /**
     * Gets the pagesDiscovered property value. The pagesDiscovered property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getPagesDiscovered() {
        return this.pagesDiscovered;
    }
    /**
     * Gets the pagesFailed property value. The pagesFailed property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getPagesFailed() {
        return this.pagesFailed;
    }
    /**
     * Gets the pagesProcessed property value. The pagesProcessed property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getPagesProcessed() {
        return this.pagesProcessed;
    }
    /**
     * Gets the pagesSkipped property value. The pagesSkipped property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getPagesSkipped() {
        return this.pagesSkipped;
    }
    /**
     * Gets the pinned property value. The pinned property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getPinned() {
        return this.pinned;
    }
    /**
     * Gets the runId property value. The runId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getRunId() {
        return this.runId;
    }
    /**
     * Gets the runStartedAt property value. The runStartedAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getRunStartedAt() {
        return this.runStartedAt;
    }
    /**
     * Gets the status property value. The status property
     * @return a {@link AttachmentWithRelationsTillieKnowledgeSourceStatus}
     */
    @jakarta.annotation.Nullable
    public AttachmentWithRelationsTillieKnowledgeSourceStatus getStatus() {
        return this.status;
    }
    /**
     * Gets the type property value. The type property
     * @return a {@link AttachmentWithRelationsTillieKnowledgeSourceType}
     */
    @jakarta.annotation.Nullable
    public AttachmentWithRelationsTillieKnowledgeSourceType getType() {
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
        writer.writeObjectValue("crawlState", eu.tillor.sdk.internal.Json.toNode(this.getCrawlState()));
        writer.writeOffsetDateTimeValue("createdAt", this.getCreatedAt());
        writer.writeStringValue("createdById", this.getCreatedById());
        writer.writeBooleanValue("enabled", this.getEnabled());
        writer.writeCollectionOfPrimitiveValues("excludePaths", this.getExcludePaths());
        writer.writeStringValue("id", this.getId());
        writer.writeBooleanValue("ignoreRobotsTxt", this.getIgnoreRobotsTxt());
        writer.writeCollectionOfPrimitiveValues("includePaths", this.getIncludePaths());
        writer.writeCollectionOfPrimitiveValues("languages", this.getLanguages());
        writer.writeOffsetDateTimeValue("lastCheckedAt", this.getLastCheckedAt());
        writer.writeStringValue("lastErrorCode", this.getLastErrorCode());
        writer.writeStringValue("lastErrorDetail", this.getLastErrorDetail());
        writer.writeOffsetDateTimeValue("lastFullCrawlAt", this.getLastFullCrawlAt());
        writer.writeOffsetDateTimeValue("lastIndexedAt", this.getLastIndexedAt());
        writer.writeDoubleValue("maxPages", this.getMaxPages());
        writer.writeStringValue("name", this.getName());
        writer.writeStringValue("noteBody", this.getNoteBody());
        writer.writeDoubleValue("pageCount", this.getPageCount());
        writer.writeDoubleValue("pagesDiscovered", this.getPagesDiscovered());
        writer.writeDoubleValue("pagesFailed", this.getPagesFailed());
        writer.writeDoubleValue("pagesProcessed", this.getPagesProcessed());
        writer.writeDoubleValue("pagesSkipped", this.getPagesSkipped());
        writer.writeBooleanValue("pinned", this.getPinned());
        writer.writeStringValue("runId", this.getRunId());
        writer.writeOffsetDateTimeValue("runStartedAt", this.getRunStartedAt());
        writer.writeEnumValue("status", this.getStatus());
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
     * Sets the crawlState property value. The crawlState property
     * @param value Value to set for the crawlState property.
     */
    public void setCrawlState(@jakarta.annotation.Nullable final Object value) {
        this.crawlState = value;
    }
    /**
     * Sets the createdAt property value. The createdAt property
     * @param value Value to set for the createdAt property.
     */
    public void setCreatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.createdAt = value;
    }
    /**
     * Sets the createdById property value. The createdById property
     * @param value Value to set for the createdById property.
     */
    public void setCreatedById(@jakarta.annotation.Nullable final String value) {
        this.createdById = value;
    }
    /**
     * Sets the enabled property value. The enabled property
     * @param value Value to set for the enabled property.
     */
    public void setEnabled(@jakarta.annotation.Nullable final Boolean value) {
        this.enabled = value;
    }
    /**
     * Sets the excludePaths property value. The excludePaths property
     * @param value Value to set for the excludePaths property.
     */
    public void setExcludePaths(@jakarta.annotation.Nullable final java.util.List<String> value) {
        this.excludePaths = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the ignoreRobotsTxt property value. The ignoreRobotsTxt property
     * @param value Value to set for the ignoreRobotsTxt property.
     */
    public void setIgnoreRobotsTxt(@jakarta.annotation.Nullable final Boolean value) {
        this.ignoreRobotsTxt = value;
    }
    /**
     * Sets the includePaths property value. The includePaths property
     * @param value Value to set for the includePaths property.
     */
    public void setIncludePaths(@jakarta.annotation.Nullable final java.util.List<String> value) {
        this.includePaths = value;
    }
    /**
     * Sets the languages property value. The languages property
     * @param value Value to set for the languages property.
     */
    public void setLanguages(@jakarta.annotation.Nullable final java.util.List<String> value) {
        this.languages = value;
    }
    /**
     * Sets the lastCheckedAt property value. The lastCheckedAt property
     * @param value Value to set for the lastCheckedAt property.
     */
    public void setLastCheckedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.lastCheckedAt = value;
    }
    /**
     * Sets the lastErrorCode property value. The lastErrorCode property
     * @param value Value to set for the lastErrorCode property.
     */
    public void setLastErrorCode(@jakarta.annotation.Nullable final String value) {
        this.lastErrorCode = value;
    }
    /**
     * Sets the lastErrorDetail property value. The lastErrorDetail property
     * @param value Value to set for the lastErrorDetail property.
     */
    public void setLastErrorDetail(@jakarta.annotation.Nullable final String value) {
        this.lastErrorDetail = value;
    }
    /**
     * Sets the lastFullCrawlAt property value. The lastFullCrawlAt property
     * @param value Value to set for the lastFullCrawlAt property.
     */
    public void setLastFullCrawlAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.lastFullCrawlAt = value;
    }
    /**
     * Sets the lastIndexedAt property value. The lastIndexedAt property
     * @param value Value to set for the lastIndexedAt property.
     */
    public void setLastIndexedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.lastIndexedAt = value;
    }
    /**
     * Sets the maxPages property value. The maxPages property
     * @param value Value to set for the maxPages property.
     */
    public void setMaxPages(@jakarta.annotation.Nullable final Double value) {
        this.maxPages = value;
    }
    /**
     * Sets the name property value. The name property
     * @param value Value to set for the name property.
     */
    public void setName(@jakarta.annotation.Nullable final String value) {
        this.name = value;
    }
    /**
     * Sets the noteBody property value. The noteBody property
     * @param value Value to set for the noteBody property.
     */
    public void setNoteBody(@jakarta.annotation.Nullable final String value) {
        this.noteBody = value;
    }
    /**
     * Sets the pageCount property value. The pageCount property
     * @param value Value to set for the pageCount property.
     */
    public void setPageCount(@jakarta.annotation.Nullable final Double value) {
        this.pageCount = value;
    }
    /**
     * Sets the pagesDiscovered property value. The pagesDiscovered property
     * @param value Value to set for the pagesDiscovered property.
     */
    public void setPagesDiscovered(@jakarta.annotation.Nullable final Double value) {
        this.pagesDiscovered = value;
    }
    /**
     * Sets the pagesFailed property value. The pagesFailed property
     * @param value Value to set for the pagesFailed property.
     */
    public void setPagesFailed(@jakarta.annotation.Nullable final Double value) {
        this.pagesFailed = value;
    }
    /**
     * Sets the pagesProcessed property value. The pagesProcessed property
     * @param value Value to set for the pagesProcessed property.
     */
    public void setPagesProcessed(@jakarta.annotation.Nullable final Double value) {
        this.pagesProcessed = value;
    }
    /**
     * Sets the pagesSkipped property value. The pagesSkipped property
     * @param value Value to set for the pagesSkipped property.
     */
    public void setPagesSkipped(@jakarta.annotation.Nullable final Double value) {
        this.pagesSkipped = value;
    }
    /**
     * Sets the pinned property value. The pinned property
     * @param value Value to set for the pinned property.
     */
    public void setPinned(@jakarta.annotation.Nullable final Boolean value) {
        this.pinned = value;
    }
    /**
     * Sets the runId property value. The runId property
     * @param value Value to set for the runId property.
     */
    public void setRunId(@jakarta.annotation.Nullable final String value) {
        this.runId = value;
    }
    /**
     * Sets the runStartedAt property value. The runStartedAt property
     * @param value Value to set for the runStartedAt property.
     */
    public void setRunStartedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.runStartedAt = value;
    }
    /**
     * Sets the status property value. The status property
     * @param value Value to set for the status property.
     */
    public void setStatus(@jakarta.annotation.Nullable final AttachmentWithRelationsTillieKnowledgeSourceStatus value) {
        this.status = value;
    }
    /**
     * Sets the type property value. The type property
     * @param value Value to set for the type property.
     */
    public void setType(@jakarta.annotation.Nullable final AttachmentWithRelationsTillieKnowledgeSourceType value) {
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
