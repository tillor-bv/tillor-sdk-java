package eu.tillor.sdk.generated.orgs.item.customers.item.faceportrait;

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
public class FacePortraitGetResponseScanMember1 implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The facePictureS3Key property
     */
    private FacePortraitGetResponseScanMember1FacePictureS3Key facePictureS3Key;
    /**
     * The id property
     */
    private String id;
    /**
     * Instantiates a new {@link FacePortraitGetResponseScanMember1} and sets the default values.
     */
    public FacePortraitGetResponseScanMember1() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link FacePortraitGetResponseScanMember1}
     */
    @jakarta.annotation.Nonnull
    public static FacePortraitGetResponseScanMember1 createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new FacePortraitGetResponseScanMember1();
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
     * Gets the facePictureS3Key property value. The facePictureS3Key property
     * @return a {@link FacePortraitGetResponseScanMember1FacePictureS3Key}
     */
    @jakarta.annotation.Nullable
    public FacePortraitGetResponseScanMember1FacePictureS3Key getFacePictureS3Key() {
        return this.facePictureS3Key;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(2);
        deserializerMap.put("facePictureS3Key", (n) -> { this.setFacePictureS3Key(n.getObjectValue(FacePortraitGetResponseScanMember1FacePictureS3Key::createFromDiscriminatorValue)); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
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
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("facePictureS3Key", this.getFacePictureS3Key());
        writer.writeStringValue("id", this.getId());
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
     * Sets the facePictureS3Key property value. The facePictureS3Key property
     * @param value Value to set for the facePictureS3Key property.
     */
    public void setFacePictureS3Key(@jakarta.annotation.Nullable final FacePortraitGetResponseScanMember1FacePictureS3Key value) {
        this.facePictureS3Key = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Composed type wrapper for classes {@link FacePortraitGetResponseScanMember1FacePictureS3KeyMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class FacePortraitGetResponseScanMember1FacePictureS3Key implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link FacePortraitGetResponseScanMember1FacePictureS3KeyMember1}
         */
        private FacePortraitGetResponseScanMember1FacePictureS3KeyMember1 facePortraitGetResponseScanMember1FacePictureS3KeyMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link FacePortraitGetResponseScanMember1FacePictureS3Key}
         */
        @jakarta.annotation.Nonnull
        public static FacePortraitGetResponseScanMember1FacePictureS3Key createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final FacePortraitGetResponseScanMember1FacePictureS3Key result = new FacePortraitGetResponseScanMember1FacePictureS3Key();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setFacePortraitGetResponseScanMember1FacePictureS3KeyMember1(new FacePortraitGetResponseScanMember1FacePictureS3KeyMember1());
            }
            return result;
        }
        /**
         * Gets the facePortraitGetResponse_scanMember1_facePictureS3KeyMember1 property value. Composed type representation for type {@link FacePortraitGetResponseScanMember1FacePictureS3KeyMember1}
         * @return a {@link FacePortraitGetResponseScanMember1FacePictureS3KeyMember1}
         */
        @jakarta.annotation.Nullable
        public FacePortraitGetResponseScanMember1FacePictureS3KeyMember1 getFacePortraitGetResponseScanMember1FacePictureS3KeyMember1() {
            return this.facePortraitGetResponseScanMember1FacePictureS3KeyMember1;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getFacePortraitGetResponseScanMember1FacePictureS3KeyMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getFacePortraitGetResponseScanMember1FacePictureS3KeyMember1());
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
                writer.writeObjectValue(null, this.getFacePortraitGetResponseScanMember1FacePictureS3KeyMember1());
            }
        }
        /**
         * Sets the facePortraitGetResponse_scanMember1_facePictureS3KeyMember1 property value. Composed type representation for type {@link FacePortraitGetResponseScanMember1FacePictureS3KeyMember1}
         * @param value Value to set for the facePortraitGetResponse_scanMember1_facePictureS3KeyMember1 property.
         */
        public void setFacePortraitGetResponseScanMember1FacePictureS3KeyMember1(@jakarta.annotation.Nullable final FacePortraitGetResponseScanMember1FacePictureS3KeyMember1 value) {
            this.facePortraitGetResponseScanMember1FacePictureS3KeyMember1 = value;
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
