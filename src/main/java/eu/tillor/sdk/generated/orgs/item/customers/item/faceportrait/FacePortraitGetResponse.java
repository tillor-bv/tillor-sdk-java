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
public class FacePortraitGetResponse implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The scan property
     */
    private FacePortraitGetResponseScan scan;
    /**
     * Instantiates a new {@link FacePortraitGetResponse} and sets the default values.
     */
    public FacePortraitGetResponse() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link FacePortraitGetResponse}
     */
    @jakarta.annotation.Nonnull
    public static FacePortraitGetResponse createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new FacePortraitGetResponse();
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
        deserializerMap.put("scan", (n) -> { this.setScan(n.getObjectValue(FacePortraitGetResponseScan::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the scan property value. The scan property
     * @return a {@link FacePortraitGetResponseScan}
     */
    @jakarta.annotation.Nullable
    public FacePortraitGetResponseScan getScan() {
        return this.scan;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("scan", this.getScan());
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
     * Sets the scan property value. The scan property
     * @param value Value to set for the scan property.
     */
    public void setScan(@jakarta.annotation.Nullable final FacePortraitGetResponseScan value) {
        this.scan = value;
    }
    /**
     * Composed type wrapper for classes {@link FacePortraitGetResponseScanMember1}, {@link FacePortraitGetResponseScanMember2}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class FacePortraitGetResponseScan implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link FacePortraitGetResponseScanMember1}
         */
        private FacePortraitGetResponseScanMember1 facePortraitGetResponseScanMember1;
        /**
         * Composed type representation for type {@link FacePortraitGetResponseScanMember2}
         */
        private FacePortraitGetResponseScanMember2 facePortraitGetResponseScanMember2;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link FacePortraitGetResponseScan}
         */
        @jakarta.annotation.Nonnull
        public static FacePortraitGetResponseScan createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final FacePortraitGetResponseScan result = new FacePortraitGetResponseScan();
            result.setFacePortraitGetResponseScanMember1(new FacePortraitGetResponseScanMember1());
            result.setFacePortraitGetResponseScanMember2(new FacePortraitGetResponseScanMember2());
            return result;
        }
        /**
         * Gets the facePortraitGetResponse_scanMember1 property value. Composed type representation for type {@link FacePortraitGetResponseScanMember1}
         * @return a {@link FacePortraitGetResponseScanMember1}
         */
        @jakarta.annotation.Nullable
        public FacePortraitGetResponseScanMember1 getFacePortraitGetResponseScanMember1() {
            return this.facePortraitGetResponseScanMember1;
        }
        /**
         * Gets the facePortraitGetResponse_scanMember2 property value. Composed type representation for type {@link FacePortraitGetResponseScanMember2}
         * @return a {@link FacePortraitGetResponseScanMember2}
         */
        @jakarta.annotation.Nullable
        public FacePortraitGetResponseScanMember2 getFacePortraitGetResponseScanMember2() {
            return this.facePortraitGetResponseScanMember2;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getFacePortraitGetResponseScanMember1() != null || this.getFacePortraitGetResponseScanMember2() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getFacePortraitGetResponseScanMember1(), this.getFacePortraitGetResponseScanMember2());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getFacePortraitGetResponseScanMember1(), this.getFacePortraitGetResponseScanMember2());
        }
        /**
         * Sets the facePortraitGetResponse_scanMember1 property value. Composed type representation for type {@link FacePortraitGetResponseScanMember1}
         * @param value Value to set for the facePortraitGetResponse_scanMember1 property.
         */
        public void setFacePortraitGetResponseScanMember1(@jakarta.annotation.Nullable final FacePortraitGetResponseScanMember1 value) {
            this.facePortraitGetResponseScanMember1 = value;
        }
        /**
         * Sets the facePortraitGetResponse_scanMember2 property value. Composed type representation for type {@link FacePortraitGetResponseScanMember2}
         * @param value Value to set for the facePortraitGetResponse_scanMember2 property.
         */
        public void setFacePortraitGetResponseScanMember2(@jakarta.annotation.Nullable final FacePortraitGetResponseScanMember2 value) {
            this.facePortraitGetResponseScanMember2 = value;
        }
    }
}
