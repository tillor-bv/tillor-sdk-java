package eu.tillor.sdk.generated.orgs.item.paymentreports.item.exporttoaccounting;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class ExportToAccountingPostResponse implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The apiUrl property
     */
    private String apiUrl;
    /**
     * The publicAccessToken property
     */
    private String publicAccessToken;
    /**
     * The runId property
     */
    private String runId;
    /**
     * Instantiates a new {@link ExportToAccountingPostResponse} and sets the default values.
     */
    public ExportToAccountingPostResponse() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link ExportToAccountingPostResponse}
     */
    @jakarta.annotation.Nonnull
    public static ExportToAccountingPostResponse createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new ExportToAccountingPostResponse();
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
     * Gets the apiUrl property value. The apiUrl property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getApiUrl() {
        return this.apiUrl;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(3);
        deserializerMap.put("apiUrl", (n) -> { this.setApiUrl(n.getStringValue()); });
        deserializerMap.put("publicAccessToken", (n) -> { this.setPublicAccessToken(n.getStringValue()); });
        deserializerMap.put("runId", (n) -> { this.setRunId(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the publicAccessToken property value. The publicAccessToken property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getPublicAccessToken() {
        return this.publicAccessToken;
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
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("apiUrl", this.getApiUrl());
        writer.writeStringValue("publicAccessToken", this.getPublicAccessToken());
        writer.writeStringValue("runId", this.getRunId());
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
     * Sets the apiUrl property value. The apiUrl property
     * @param value Value to set for the apiUrl property.
     */
    public void setApiUrl(@jakarta.annotation.Nullable final String value) {
        this.apiUrl = value;
    }
    /**
     * Sets the publicAccessToken property value. The publicAccessToken property
     * @param value Value to set for the publicAccessToken property.
     */
    public void setPublicAccessToken(@jakarta.annotation.Nullable final String value) {
        this.publicAccessToken = value;
    }
    /**
     * Sets the runId property value. The runId property
     * @param value Value to set for the runId property.
     */
    public void setRunId(@jakarta.annotation.Nullable final String value) {
        this.runId = value;
    }
}
