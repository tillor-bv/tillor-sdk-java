package eu.tillor.sdk.generated.orgs.item.walletpass.nfctags.item.links;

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
public class LinksGetResponse implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The appleUrl property
     */
    private LinksGetResponseAppleUrl appleUrl;
    /**
     * The googleUrl property
     */
    private LinksGetResponseGoogleUrl googleUrl;
    /**
     * The personalUrl property
     */
    private String personalUrl;
    /**
     * Instantiates a new {@link LinksGetResponse} and sets the default values.
     */
    public LinksGetResponse() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link LinksGetResponse}
     */
    @jakarta.annotation.Nonnull
    public static LinksGetResponse createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new LinksGetResponse();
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
     * Gets the appleUrl property value. The appleUrl property
     * @return a {@link LinksGetResponseAppleUrl}
     */
    @jakarta.annotation.Nullable
    public LinksGetResponseAppleUrl getAppleUrl() {
        return this.appleUrl;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(3);
        deserializerMap.put("appleUrl", (n) -> { this.setAppleUrl(n.getObjectValue(LinksGetResponseAppleUrl::createFromDiscriminatorValue)); });
        deserializerMap.put("googleUrl", (n) -> { this.setGoogleUrl(n.getObjectValue(LinksGetResponseGoogleUrl::createFromDiscriminatorValue)); });
        deserializerMap.put("personalUrl", (n) -> { this.setPersonalUrl(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the googleUrl property value. The googleUrl property
     * @return a {@link LinksGetResponseGoogleUrl}
     */
    @jakarta.annotation.Nullable
    public LinksGetResponseGoogleUrl getGoogleUrl() {
        return this.googleUrl;
    }
    /**
     * Gets the personalUrl property value. The personalUrl property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getPersonalUrl() {
        return this.personalUrl;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("appleUrl", this.getAppleUrl());
        writer.writeObjectValue("googleUrl", this.getGoogleUrl());
        writer.writeStringValue("personalUrl", this.getPersonalUrl());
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
     * Sets the appleUrl property value. The appleUrl property
     * @param value Value to set for the appleUrl property.
     */
    public void setAppleUrl(@jakarta.annotation.Nullable final LinksGetResponseAppleUrl value) {
        this.appleUrl = value;
    }
    /**
     * Sets the googleUrl property value. The googleUrl property
     * @param value Value to set for the googleUrl property.
     */
    public void setGoogleUrl(@jakarta.annotation.Nullable final LinksGetResponseGoogleUrl value) {
        this.googleUrl = value;
    }
    /**
     * Sets the personalUrl property value. The personalUrl property
     * @param value Value to set for the personalUrl property.
     */
    public void setPersonalUrl(@jakarta.annotation.Nullable final String value) {
        this.personalUrl = value;
    }
    /**
     * Composed type wrapper for classes {@link LinksGetResponseAppleUrlMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class LinksGetResponseAppleUrl implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link LinksGetResponseAppleUrlMember1}
         */
        private LinksGetResponseAppleUrlMember1 linksGetResponseAppleUrlMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link LinksGetResponseAppleUrl}
         */
        @jakarta.annotation.Nonnull
        public static LinksGetResponseAppleUrl createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final LinksGetResponseAppleUrl result = new LinksGetResponseAppleUrl();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setLinksGetResponseAppleUrlMember1(new LinksGetResponseAppleUrlMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getLinksGetResponseAppleUrlMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getLinksGetResponseAppleUrlMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the linksGetResponse_appleUrlMember1 property value. Composed type representation for type {@link LinksGetResponseAppleUrlMember1}
         * @return a {@link LinksGetResponseAppleUrlMember1}
         */
        @jakarta.annotation.Nullable
        public LinksGetResponseAppleUrlMember1 getLinksGetResponseAppleUrlMember1() {
            return this.linksGetResponseAppleUrlMember1;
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
                writer.writeObjectValue(null, this.getLinksGetResponseAppleUrlMember1());
            }
        }
        /**
         * Sets the linksGetResponse_appleUrlMember1 property value. Composed type representation for type {@link LinksGetResponseAppleUrlMember1}
         * @param value Value to set for the linksGetResponse_appleUrlMember1 property.
         */
        public void setLinksGetResponseAppleUrlMember1(@jakarta.annotation.Nullable final LinksGetResponseAppleUrlMember1 value) {
            this.linksGetResponseAppleUrlMember1 = value;
        }
        /**
         * Sets the string property value. Composed type representation for type {@link String}
         * @param value Value to set for the string property.
         */
        public void setString(@jakarta.annotation.Nullable final String value) {
            this.string = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link LinksGetResponseGoogleUrlMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class LinksGetResponseGoogleUrl implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link LinksGetResponseGoogleUrlMember1}
         */
        private LinksGetResponseGoogleUrlMember1 linksGetResponseGoogleUrlMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link LinksGetResponseGoogleUrl}
         */
        @jakarta.annotation.Nonnull
        public static LinksGetResponseGoogleUrl createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final LinksGetResponseGoogleUrl result = new LinksGetResponseGoogleUrl();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setLinksGetResponseGoogleUrlMember1(new LinksGetResponseGoogleUrlMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getLinksGetResponseGoogleUrlMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getLinksGetResponseGoogleUrlMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the linksGetResponse_googleUrlMember1 property value. Composed type representation for type {@link LinksGetResponseGoogleUrlMember1}
         * @return a {@link LinksGetResponseGoogleUrlMember1}
         */
        @jakarta.annotation.Nullable
        public LinksGetResponseGoogleUrlMember1 getLinksGetResponseGoogleUrlMember1() {
            return this.linksGetResponseGoogleUrlMember1;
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
                writer.writeObjectValue(null, this.getLinksGetResponseGoogleUrlMember1());
            }
        }
        /**
         * Sets the linksGetResponse_googleUrlMember1 property value. Composed type representation for type {@link LinksGetResponseGoogleUrlMember1}
         * @param value Value to set for the linksGetResponse_googleUrlMember1 property.
         */
        public void setLinksGetResponseGoogleUrlMember1(@jakarta.annotation.Nullable final LinksGetResponseGoogleUrlMember1 value) {
            this.linksGetResponseGoogleUrlMember1 = value;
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
