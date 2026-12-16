package eu.tillor.sdk.generated.orgs.item.inbox.threads.item.generateaidraftreply;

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
public class GenerateAiDraftReplyPostResponse implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The reason property
     */
    private String reason;
    /**
     * The reply property
     */
    private GenerateAiDraftReplyPostResponseReply reply;
    /**
     * Instantiates a new {@link GenerateAiDraftReplyPostResponse} and sets the default values.
     */
    public GenerateAiDraftReplyPostResponse() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link GenerateAiDraftReplyPostResponse}
     */
    @jakarta.annotation.Nonnull
    public static GenerateAiDraftReplyPostResponse createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new GenerateAiDraftReplyPostResponse();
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(2);
        deserializerMap.put("reason", (n) -> { this.setReason(n.getStringValue()); });
        deserializerMap.put("reply", (n) -> { this.setReply(n.getObjectValue(GenerateAiDraftReplyPostResponseReply::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the reason property value. The reason property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getReason() {
        return this.reason;
    }
    /**
     * Gets the reply property value. The reply property
     * @return a {@link GenerateAiDraftReplyPostResponseReply}
     */
    @jakarta.annotation.Nullable
    public GenerateAiDraftReplyPostResponseReply getReply() {
        return this.reply;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("reason", this.getReason());
        writer.writeObjectValue("reply", this.getReply());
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
     * Sets the reason property value. The reason property
     * @param value Value to set for the reason property.
     */
    public void setReason(@jakarta.annotation.Nullable final String value) {
        this.reason = value;
    }
    /**
     * Sets the reply property value. The reply property
     * @param value Value to set for the reply property.
     */
    public void setReply(@jakarta.annotation.Nullable final GenerateAiDraftReplyPostResponseReply value) {
        this.reply = value;
    }
    /**
     * Composed type wrapper for classes {@link GenerateAiDraftReplyPostResponseReplyMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class GenerateAiDraftReplyPostResponseReply implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link GenerateAiDraftReplyPostResponseReplyMember1}
         */
        private GenerateAiDraftReplyPostResponseReplyMember1 generateAiDraftReplyPostResponseReplyMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link GenerateAiDraftReplyPostResponseReply}
         */
        @jakarta.annotation.Nonnull
        public static GenerateAiDraftReplyPostResponseReply createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final GenerateAiDraftReplyPostResponseReply result = new GenerateAiDraftReplyPostResponseReply();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setGenerateAiDraftReplyPostResponseReplyMember1(new GenerateAiDraftReplyPostResponseReplyMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getGenerateAiDraftReplyPostResponseReplyMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getGenerateAiDraftReplyPostResponseReplyMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the generateAiDraftReplyPostResponse_replyMember1 property value. Composed type representation for type {@link GenerateAiDraftReplyPostResponseReplyMember1}
         * @return a {@link GenerateAiDraftReplyPostResponseReplyMember1}
         */
        @jakarta.annotation.Nullable
        public GenerateAiDraftReplyPostResponseReplyMember1 getGenerateAiDraftReplyPostResponseReplyMember1() {
            return this.generateAiDraftReplyPostResponseReplyMember1;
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
                writer.writeObjectValue(null, this.getGenerateAiDraftReplyPostResponseReplyMember1());
            }
        }
        /**
         * Sets the generateAiDraftReplyPostResponse_replyMember1 property value. Composed type representation for type {@link GenerateAiDraftReplyPostResponseReplyMember1}
         * @param value Value to set for the generateAiDraftReplyPostResponse_replyMember1 property.
         */
        public void setGenerateAiDraftReplyPostResponseReplyMember1(@jakarta.annotation.Nullable final GenerateAiDraftReplyPostResponseReplyMember1 value) {
            this.generateAiDraftReplyPostResponseReplyMember1 = value;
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
