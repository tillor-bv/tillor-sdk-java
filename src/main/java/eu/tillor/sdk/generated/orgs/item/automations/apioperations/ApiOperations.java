package eu.tillor.sdk.generated.orgs.item.automations.apioperations;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class ApiOperations implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The body property
     */
    private String body;
    /**
     * The bodyFields property
     */
    private java.util.List<ApiOperationsBodyFields> bodyFields;
    /**
     * The method property
     */
    private ApiOperationsMethod method;
    /**
     * The parameters property
     */
    private java.util.List<ApiOperationsParameters> parameters;
    /**
     * The path property
     */
    private String path;
    /**
     * The responseFields property
     */
    private java.util.List<ApiOperationsResponseFields> responseFields;
    /**
     * The summary property
     */
    private String summary;
    /**
     * The tag property
     */
    private String tag;
    /**
     * Instantiates a new {@link ApiOperations} and sets the default values.
     */
    public ApiOperations() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link ApiOperations}
     */
    @jakarta.annotation.Nonnull
    public static ApiOperations createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new ApiOperations();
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
     * Gets the body property value. The body property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getBody() {
        return this.body;
    }
    /**
     * Gets the bodyFields property value. The bodyFields property
     * @return a {@link java.util.List<ApiOperationsBodyFields>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<ApiOperationsBodyFields> getBodyFields() {
        return this.bodyFields;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(8);
        deserializerMap.put("body", (n) -> { this.setBody(n.getStringValue()); });
        deserializerMap.put("bodyFields", (n) -> { this.setBodyFields(n.getCollectionOfObjectValues(ApiOperationsBodyFields::createFromDiscriminatorValue)); });
        deserializerMap.put("method", (n) -> { this.setMethod(n.getEnumValue(ApiOperationsMethod::forValue)); });
        deserializerMap.put("parameters", (n) -> { this.setParameters(n.getCollectionOfObjectValues(ApiOperationsParameters::createFromDiscriminatorValue)); });
        deserializerMap.put("path", (n) -> { this.setPath(n.getStringValue()); });
        deserializerMap.put("responseFields", (n) -> { this.setResponseFields(n.getCollectionOfObjectValues(ApiOperationsResponseFields::createFromDiscriminatorValue)); });
        deserializerMap.put("summary", (n) -> { this.setSummary(n.getStringValue()); });
        deserializerMap.put("tag", (n) -> { this.setTag(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the method property value. The method property
     * @return a {@link ApiOperationsMethod}
     */
    @jakarta.annotation.Nullable
    public ApiOperationsMethod getMethod() {
        return this.method;
    }
    /**
     * Gets the parameters property value. The parameters property
     * @return a {@link java.util.List<ApiOperationsParameters>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<ApiOperationsParameters> getParameters() {
        return this.parameters;
    }
    /**
     * Gets the path property value. The path property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getPath() {
        return this.path;
    }
    /**
     * Gets the responseFields property value. The responseFields property
     * @return a {@link java.util.List<ApiOperationsResponseFields>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<ApiOperationsResponseFields> getResponseFields() {
        return this.responseFields;
    }
    /**
     * Gets the summary property value. The summary property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getSummary() {
        return this.summary;
    }
    /**
     * Gets the tag property value. The tag property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getTag() {
        return this.tag;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("body", this.getBody());
        writer.writeCollectionOfObjectValues("bodyFields", this.getBodyFields());
        writer.writeEnumValue("method", this.getMethod());
        writer.writeCollectionOfObjectValues("parameters", this.getParameters());
        writer.writeStringValue("path", this.getPath());
        writer.writeCollectionOfObjectValues("responseFields", this.getResponseFields());
        writer.writeStringValue("summary", this.getSummary());
        writer.writeStringValue("tag", this.getTag());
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
     * Sets the body property value. The body property
     * @param value Value to set for the body property.
     */
    public void setBody(@jakarta.annotation.Nullable final String value) {
        this.body = value;
    }
    /**
     * Sets the bodyFields property value. The bodyFields property
     * @param value Value to set for the bodyFields property.
     */
    public void setBodyFields(@jakarta.annotation.Nullable final java.util.List<ApiOperationsBodyFields> value) {
        this.bodyFields = value;
    }
    /**
     * Sets the method property value. The method property
     * @param value Value to set for the method property.
     */
    public void setMethod(@jakarta.annotation.Nullable final ApiOperationsMethod value) {
        this.method = value;
    }
    /**
     * Sets the parameters property value. The parameters property
     * @param value Value to set for the parameters property.
     */
    public void setParameters(@jakarta.annotation.Nullable final java.util.List<ApiOperationsParameters> value) {
        this.parameters = value;
    }
    /**
     * Sets the path property value. The path property
     * @param value Value to set for the path property.
     */
    public void setPath(@jakarta.annotation.Nullable final String value) {
        this.path = value;
    }
    /**
     * Sets the responseFields property value. The responseFields property
     * @param value Value to set for the responseFields property.
     */
    public void setResponseFields(@jakarta.annotation.Nullable final java.util.List<ApiOperationsResponseFields> value) {
        this.responseFields = value;
    }
    /**
     * Sets the summary property value. The summary property
     * @param value Value to set for the summary property.
     */
    public void setSummary(@jakarta.annotation.Nullable final String value) {
        this.summary = value;
    }
    /**
     * Sets the tag property value. The tag property
     * @param value Value to set for the tag property.
     */
    public void setTag(@jakarta.annotation.Nullable final String value) {
        this.tag = value;
    }
}
