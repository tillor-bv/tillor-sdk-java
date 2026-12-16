package eu.tillor.sdk.generated.orgs.item.notificationinbox.markread;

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
public class MarkReadPostRequestBody implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * Items to mark read; null marks every unread item of the caller.
     */
    private MarkReadPostRequestBodyIds ids;
    /**
     * Instantiates a new {@link MarkReadPostRequestBody} and sets the default values.
     */
    public MarkReadPostRequestBody() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link MarkReadPostRequestBody}
     */
    @jakarta.annotation.Nonnull
    public static MarkReadPostRequestBody createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new MarkReadPostRequestBody();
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
        deserializerMap.put("ids", (n) -> { this.setIds(n.getObjectValue(MarkReadPostRequestBodyIds::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the ids property value. Items to mark read; null marks every unread item of the caller.
     * @return a {@link MarkReadPostRequestBodyIds}
     */
    @jakarta.annotation.Nullable
    public MarkReadPostRequestBodyIds getIds() {
        return this.ids;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("ids", this.getIds());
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
     * Sets the ids property value. Items to mark read; null marks every unread item of the caller.
     * @param value Value to set for the ids property.
     */
    public void setIds(@jakarta.annotation.Nullable final MarkReadPostRequestBodyIds value) {
        this.ids = value;
    }
    /**
     * Composed type wrapper for classes {@link java.util.List<String>}, {@link MarkReadPostRequestBodyIdsMember1}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class MarkReadPostRequestBodyIds implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link MarkReadPostRequestBodyIdsMember1}
         */
        private MarkReadPostRequestBodyIdsMember1 markReadPostRequestBodyIdsMember1;
        /**
         * Composed type representation for type {@link java.util.List<String>}
         */
        private java.util.List<String> string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link MarkReadPostRequestBodyIds}
         */
        @jakarta.annotation.Nonnull
        public static MarkReadPostRequestBodyIds createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final MarkReadPostRequestBodyIds result = new MarkReadPostRequestBodyIds();
            if (parseNode.getCollectionOfPrimitiveValues(String.class) != null) {
                result.setString(parseNode.getCollectionOfPrimitiveValues(String.class));
            } else {
                result.setMarkReadPostRequestBodyIdsMember1(new MarkReadPostRequestBodyIdsMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getMarkReadPostRequestBodyIdsMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getMarkReadPostRequestBodyIdsMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the markReadPostRequestBody_idsMember1 property value. Composed type representation for type {@link MarkReadPostRequestBodyIdsMember1}
         * @return a {@link MarkReadPostRequestBodyIdsMember1}
         */
        @jakarta.annotation.Nullable
        public MarkReadPostRequestBodyIdsMember1 getMarkReadPostRequestBodyIdsMember1() {
            return this.markReadPostRequestBodyIdsMember1;
        }
        /**
         * Gets the string property value. Composed type representation for type {@link java.util.List<String>}
         * @return a {@link java.util.List<String>}
         */
        @jakarta.annotation.Nullable
        public java.util.List<String> getString() {
            return this.string;
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            if (this.getString() != null) {
                writer.writeCollectionOfPrimitiveValues(null, this.getString());
            } else {
                writer.writeObjectValue(null, this.getMarkReadPostRequestBodyIdsMember1());
            }
        }
        /**
         * Sets the markReadPostRequestBody_idsMember1 property value. Composed type representation for type {@link MarkReadPostRequestBodyIdsMember1}
         * @param value Value to set for the markReadPostRequestBody_idsMember1 property.
         */
        public void setMarkReadPostRequestBodyIdsMember1(@jakarta.annotation.Nullable final MarkReadPostRequestBodyIdsMember1 value) {
            this.markReadPostRequestBodyIdsMember1 = value;
        }
        /**
         * Sets the string property value. Composed type representation for type {@link java.util.List<String>}
         * @param value Value to set for the string property.
         */
        public void setString(@jakarta.annotation.Nullable final java.util.List<String> value) {
            this.string = value;
        }
    }
}
