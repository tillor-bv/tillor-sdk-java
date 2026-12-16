package eu.tillor.sdk.generated.orgs.item.signaturerequests.signers.item.tabletsession;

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
public class TabletSessionPostResponse implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The requestTitle property
     */
    private String requestTitle;
    /**
     * The signerName property
     */
    private String signerName;
    /**
     * The signerRole property
     */
    private TabletSessionPostResponseSignerRole signerRole;
    /**
     * The url property
     */
    private String url;
    /**
     * Instantiates a new {@link TabletSessionPostResponse} and sets the default values.
     */
    public TabletSessionPostResponse() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link TabletSessionPostResponse}
     */
    @jakarta.annotation.Nonnull
    public static TabletSessionPostResponse createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new TabletSessionPostResponse();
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(4);
        deserializerMap.put("requestTitle", (n) -> { this.setRequestTitle(n.getStringValue()); });
        deserializerMap.put("signerName", (n) -> { this.setSignerName(n.getStringValue()); });
        deserializerMap.put("signerRole", (n) -> { this.setSignerRole(n.getObjectValue(TabletSessionPostResponseSignerRole::createFromDiscriminatorValue)); });
        deserializerMap.put("url", (n) -> { this.setUrl(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the requestTitle property value. The requestTitle property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getRequestTitle() {
        return this.requestTitle;
    }
    /**
     * Gets the signerName property value. The signerName property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getSignerName() {
        return this.signerName;
    }
    /**
     * Gets the signerRole property value. The signerRole property
     * @return a {@link TabletSessionPostResponseSignerRole}
     */
    @jakarta.annotation.Nullable
    public TabletSessionPostResponseSignerRole getSignerRole() {
        return this.signerRole;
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
        writer.writeStringValue("requestTitle", this.getRequestTitle());
        writer.writeStringValue("signerName", this.getSignerName());
        writer.writeObjectValue("signerRole", this.getSignerRole());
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
     * Sets the requestTitle property value. The requestTitle property
     * @param value Value to set for the requestTitle property.
     */
    public void setRequestTitle(@jakarta.annotation.Nullable final String value) {
        this.requestTitle = value;
    }
    /**
     * Sets the signerName property value. The signerName property
     * @param value Value to set for the signerName property.
     */
    public void setSignerName(@jakarta.annotation.Nullable final String value) {
        this.signerName = value;
    }
    /**
     * Sets the signerRole property value. The signerRole property
     * @param value Value to set for the signerRole property.
     */
    public void setSignerRole(@jakarta.annotation.Nullable final TabletSessionPostResponseSignerRole value) {
        this.signerRole = value;
    }
    /**
     * Sets the url property value. The url property
     * @param value Value to set for the url property.
     */
    public void setUrl(@jakarta.annotation.Nullable final String value) {
        this.url = value;
    }
    /**
     * Composed type wrapper for classes {@link String}, {@link TabletSessionPostResponseSignerRoleMember1}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class TabletSessionPostResponseSignerRole implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Composed type representation for type {@link TabletSessionPostResponseSignerRoleMember1}
         */
        private TabletSessionPostResponseSignerRoleMember1 tabletSessionPostResponseSignerRoleMember1;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link TabletSessionPostResponseSignerRole}
         */
        @jakarta.annotation.Nonnull
        public static TabletSessionPostResponseSignerRole createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final TabletSessionPostResponseSignerRole result = new TabletSessionPostResponseSignerRole();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setTabletSessionPostResponseSignerRoleMember1(new TabletSessionPostResponseSignerRoleMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getTabletSessionPostResponseSignerRoleMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getTabletSessionPostResponseSignerRoleMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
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
         * Gets the tabletSessionPostResponse_signerRoleMember1 property value. Composed type representation for type {@link TabletSessionPostResponseSignerRoleMember1}
         * @return a {@link TabletSessionPostResponseSignerRoleMember1}
         */
        @jakarta.annotation.Nullable
        public TabletSessionPostResponseSignerRoleMember1 getTabletSessionPostResponseSignerRoleMember1() {
            return this.tabletSessionPostResponseSignerRoleMember1;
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
                writer.writeObjectValue(null, this.getTabletSessionPostResponseSignerRoleMember1());
            }
        }
        /**
         * Sets the string property value. Composed type representation for type {@link String}
         * @param value Value to set for the string property.
         */
        public void setString(@jakarta.annotation.Nullable final String value) {
            this.string = value;
        }
        /**
         * Sets the tabletSessionPostResponse_signerRoleMember1 property value. Composed type representation for type {@link TabletSessionPostResponseSignerRoleMember1}
         * @param value Value to set for the tabletSessionPostResponse_signerRoleMember1 property.
         */
        public void setTabletSessionPostResponseSignerRoleMember1(@jakarta.annotation.Nullable final TabletSessionPostResponseSignerRoleMember1 value) {
            this.tabletSessionPostResponseSignerRoleMember1 = value;
        }
    }
}
