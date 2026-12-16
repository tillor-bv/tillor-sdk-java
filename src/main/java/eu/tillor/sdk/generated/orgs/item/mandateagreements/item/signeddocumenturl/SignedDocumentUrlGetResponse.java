package eu.tillor.sdk.generated.orgs.item.mandateagreements.item.signeddocumenturl;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.ComposedTypeWrapper;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.ParseNodeHelper;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class SignedDocumentUrlGetResponse implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The url property
     */
    private SignedDocumentUrlGetResponseUrl url;
    /**
     * Instantiates a new {@link SignedDocumentUrlGetResponse} and sets the default values.
     */
    public SignedDocumentUrlGetResponse() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link SignedDocumentUrlGetResponse}
     */
    @jakarta.annotation.Nonnull
    public static SignedDocumentUrlGetResponse createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new SignedDocumentUrlGetResponse();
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
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(1);
        deserializerMap.put("url", (n) -> { this.setUrl(n.getObjectValue(SignedDocumentUrlGetResponseUrl::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the url property value. The url property
     * @return a {@link SignedDocumentUrlGetResponseUrl}
     */
    @jakarta.annotation.Nullable
    public SignedDocumentUrlGetResponseUrl getUrl() {
        return this.url;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("url", this.getUrl());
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
     * Sets the url property value. The url property
     * @param value Value to set for the url property.
     */
    public void setUrl(@jakarta.annotation.Nullable final SignedDocumentUrlGetResponseUrl value) {
        this.url = value;
    }
    /**
     * Composed type wrapper for classes {@link SignedDocumentUrlGetResponseUrlMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class SignedDocumentUrlGetResponseUrl implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link SignedDocumentUrlGetResponseUrlMember1}
         */
        private SignedDocumentUrlGetResponseUrlMember1 signedDocumentUrlGetResponseUrlMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link SignedDocumentUrlGetResponseUrl}
         */
        @jakarta.annotation.Nonnull
        public static SignedDocumentUrlGetResponseUrl createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final SignedDocumentUrlGetResponseUrl result = new SignedDocumentUrlGetResponseUrl();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setSignedDocumentUrlGetResponseUrlMember1(new SignedDocumentUrlGetResponseUrlMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getSignedDocumentUrlGetResponseUrlMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getSignedDocumentUrlGetResponseUrlMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the signedDocumentUrlGetResponse_urlMember1 property value. Composed type representation for type {@link SignedDocumentUrlGetResponseUrlMember1}
         * @return a {@link SignedDocumentUrlGetResponseUrlMember1}
         */
        @jakarta.annotation.Nullable
        public SignedDocumentUrlGetResponseUrlMember1 getSignedDocumentUrlGetResponseUrlMember1() {
            return this.signedDocumentUrlGetResponseUrlMember1;
        }
        /**
         * Gets the string property value. Composed type representation for type {@link String}
         * @return a {@link String}
         */
        @jakarta.annotation.Nullable
        public String getString() {
            return this.string;
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            if (this.getString() != null) {
                writer.writeStringValue(null, this.getString());
            } else {
                writer.writeObjectValue(null, this.getSignedDocumentUrlGetResponseUrlMember1());
            }
        }
        /**
         * Sets the signedDocumentUrlGetResponse_urlMember1 property value. Composed type representation for type {@link SignedDocumentUrlGetResponseUrlMember1}
         * @param value Value to set for the signedDocumentUrlGetResponse_urlMember1 property.
         */
        public void setSignedDocumentUrlGetResponseUrlMember1(@jakarta.annotation.Nullable final SignedDocumentUrlGetResponseUrlMember1 value) {
            this.signedDocumentUrlGetResponseUrlMember1 = value;
        }
        /**
         * Sets the string property value. Composed type representation for type {@link String}
         * @param value Value to set for the string property.
         */
        public void setString(@jakarta.annotation.Nullable final String value) {
            this.string = value;
        }
    }
}
