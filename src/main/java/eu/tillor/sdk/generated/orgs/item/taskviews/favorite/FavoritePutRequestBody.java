package eu.tillor.sdk.generated.orgs.item.taskviews.favorite;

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
public class FavoritePutRequestBody implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The viewId property
     */
    private FavoritePutRequestBodyViewId viewId;
    /**
     * Instantiates a new {@link FavoritePutRequestBody} and sets the default values.
     */
    public FavoritePutRequestBody() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link FavoritePutRequestBody}
     */
    @jakarta.annotation.Nonnull
    public static FavoritePutRequestBody createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new FavoritePutRequestBody();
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
        deserializerMap.put("viewId", (n) -> { this.setViewId(n.getObjectValue(FavoritePutRequestBodyViewId::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the viewId property value. The viewId property
     * @return a {@link FavoritePutRequestBodyViewId}
     */
    @jakarta.annotation.Nullable
    public FavoritePutRequestBodyViewId getViewId() {
        return this.viewId;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("viewId", this.getViewId());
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
     * Sets the viewId property value. The viewId property
     * @param value Value to set for the viewId property.
     */
    public void setViewId(@jakarta.annotation.Nullable final FavoritePutRequestBodyViewId value) {
        this.viewId = value;
    }
    /**
     * Composed type wrapper for classes {@link FavoritePutRequestBodyViewIdMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class FavoritePutRequestBodyViewId implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link FavoritePutRequestBodyViewIdMember1}
         */
        private FavoritePutRequestBodyViewIdMember1 favoritePutRequestBodyViewIdMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link FavoritePutRequestBodyViewId}
         */
        @jakarta.annotation.Nonnull
        public static FavoritePutRequestBodyViewId createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final FavoritePutRequestBodyViewId result = new FavoritePutRequestBodyViewId();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setFavoritePutRequestBodyViewIdMember1(new FavoritePutRequestBodyViewIdMember1());
            }
            return result;
        }
        /**
         * Gets the favoritePutRequestBody_viewIdMember1 property value. Composed type representation for type {@link FavoritePutRequestBodyViewIdMember1}
         * @return a {@link FavoritePutRequestBodyViewIdMember1}
         */
        @jakarta.annotation.Nullable
        public FavoritePutRequestBodyViewIdMember1 getFavoritePutRequestBodyViewIdMember1() {
            return this.favoritePutRequestBodyViewIdMember1;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getFavoritePutRequestBodyViewIdMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getFavoritePutRequestBodyViewIdMember1());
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
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            if (this.getString() != null) {
                writer.writeStringValue(null, this.getString());
            } else {
                writer.writeObjectValue(null, this.getFavoritePutRequestBodyViewIdMember1());
            }
        }
        /**
         * Sets the favoritePutRequestBody_viewIdMember1 property value. Composed type representation for type {@link FavoritePutRequestBodyViewIdMember1}
         * @param value Value to set for the favoritePutRequestBody_viewIdMember1 property.
         */
        public void setFavoritePutRequestBodyViewIdMember1(@jakarta.annotation.Nullable final FavoritePutRequestBodyViewIdMember1 value) {
            this.favoritePutRequestBodyViewIdMember1 = value;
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
