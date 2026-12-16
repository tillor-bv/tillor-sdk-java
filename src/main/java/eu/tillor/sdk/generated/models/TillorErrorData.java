package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import com.microsoft.kiota.serialization.UntypedNode;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class TillorErrorData implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The specific error, stable across messages (4xx only).
     */
    private String domainCode;
    /**
     * What was wrong with the input (400 only).
     */
    private Object issues;
    /**
     * The spanId property
     */
    private String spanId;
    /**
     * The traceId property
     */
    private String traceId;
    /**
     * Instantiates a new {@link TillorErrorData} and sets the default values.
     */
    public TillorErrorData() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link TillorErrorData}
     */
    @jakarta.annotation.Nonnull
    public static TillorErrorData createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new TillorErrorData();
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
     * Gets the domainCode property value. The specific error, stable across messages (4xx only).
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getDomainCode() {
        return this.domainCode;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(4);
        deserializerMap.put("domainCode", (n) -> { this.setDomainCode(n.getStringValue()); });
        deserializerMap.put("issues", (n) -> { this.setIssues(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        deserializerMap.put("spanId", (n) -> { this.setSpanId(n.getStringValue()); });
        deserializerMap.put("traceId", (n) -> { this.setTraceId(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the issues property value. What was wrong with the input (400 only).
     * @return a {@link Object}: a Map, List, String, Number, Boolean or null
     */
    @jakarta.annotation.Nullable
    public Object getIssues() {
        return this.issues;
    }
    /**
     * Gets the spanId property value. The spanId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getSpanId() {
        return this.spanId;
    }
    /**
     * Gets the traceId property value. The traceId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getTraceId() {
        return this.traceId;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("domainCode", this.getDomainCode());
        writer.writeObjectValue("issues", eu.tillor.sdk.internal.Json.toNode(this.getIssues()));
        writer.writeStringValue("spanId", this.getSpanId());
        writer.writeStringValue("traceId", this.getTraceId());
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
     * Sets the domainCode property value. The specific error, stable across messages (4xx only).
     * @param value Value to set for the domainCode property.
     */
    public void setDomainCode(@jakarta.annotation.Nullable final String value) {
        this.domainCode = value;
    }
    /**
     * Sets the issues property value. What was wrong with the input (400 only).
     * @param value Value to set for the issues property.
     */
    public void setIssues(@jakarta.annotation.Nullable final Object value) {
        this.issues = value;
    }
    /**
     * Sets the spanId property value. The spanId property
     * @param value Value to set for the spanId property.
     */
    public void setSpanId(@jakarta.annotation.Nullable final String value) {
        this.spanId = value;
    }
    /**
     * Sets the traceId property value. The traceId property
     * @param value Value to set for the traceId property.
     */
    public void setTraceId(@jakarta.annotation.Nullable final String value) {
        this.traceId = value;
    }
}
