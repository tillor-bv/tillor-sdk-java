package eu.tillor.sdk.generated.orgs.item.nativedevices.item;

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
public class NativeDevicesPatchRequestBodyConfigHomeLayout implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The items property
     */
    private java.util.List<NativeDevicesPatchRequestBodyConfigHomeLayoutItems> items;
    /**
     * The version property
     */
    private Integer version;
    /**
     * Instantiates a new {@link NativeDevicesPatchRequestBodyConfigHomeLayout} and sets the default values.
     */
    public NativeDevicesPatchRequestBodyConfigHomeLayout() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link NativeDevicesPatchRequestBodyConfigHomeLayout}
     */
    @jakarta.annotation.Nonnull
    public static NativeDevicesPatchRequestBodyConfigHomeLayout createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new NativeDevicesPatchRequestBodyConfigHomeLayout();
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
        deserializerMap.put("items", (n) -> { this.setItems(n.getCollectionOfObjectValues(NativeDevicesPatchRequestBodyConfigHomeLayoutItems::createFromDiscriminatorValue)); });
        deserializerMap.put("version", (n) -> { this.setVersion(n.getIntegerValue()); });
        return deserializerMap;
    }
    /**
     * Gets the items property value. The items property
     * @return a {@link java.util.List<NativeDevicesPatchRequestBodyConfigHomeLayoutItems>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<NativeDevicesPatchRequestBodyConfigHomeLayoutItems> getItems() {
        return this.items;
    }
    /**
     * Gets the version property value. The version property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getVersion() {
        return this.version;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeCollectionOfObjectValues("items", this.getItems());
        writer.writeIntegerValue("version", this.getVersion());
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
     * Sets the items property value. The items property
     * @param value Value to set for the items property.
     */
    public void setItems(@jakarta.annotation.Nullable final java.util.List<NativeDevicesPatchRequestBodyConfigHomeLayoutItems> value) {
        this.items = value;
    }
    /**
     * Sets the version property value. The version property
     * @param value Value to set for the version property.
     */
    public void setVersion(@jakarta.annotation.Nullable final Integer value) {
        this.version = value;
    }
    /**
     * Composed type wrapper for classes {@link NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember1}, {@link NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember2}, {@link NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember3}, {@link NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember4}, {@link NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember5}, {@link NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember6}, {@link NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember7}, {@link NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember8}, {@link NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class NativeDevicesPatchRequestBodyConfigHomeLayoutItems implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember1}
         */
        private NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember1 nativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember1;
        /**
         * Composed type representation for type {@link NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember2}
         */
        private NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember2 nativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember2;
        /**
         * Composed type representation for type {@link NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember3}
         */
        private NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember3 nativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember3;
        /**
         * Composed type representation for type {@link NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember4}
         */
        private NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember4 nativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember4;
        /**
         * Composed type representation for type {@link NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember5}
         */
        private NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember5 nativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember5;
        /**
         * Composed type representation for type {@link NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember6}
         */
        private NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember6 nativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember6;
        /**
         * Composed type representation for type {@link NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember7}
         */
        private NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember7 nativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember7;
        /**
         * Composed type representation for type {@link NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember8}
         */
        private NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember8 nativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember8;
        /**
         * Composed type representation for type {@link NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9}
         */
        private NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9 nativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link NativeDevicesPatchRequestBodyConfigHomeLayoutItems}
         */
        @jakarta.annotation.Nonnull
        public static NativeDevicesPatchRequestBodyConfigHomeLayoutItems createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final NativeDevicesPatchRequestBodyConfigHomeLayoutItems result = new NativeDevicesPatchRequestBodyConfigHomeLayoutItems();
            result.setNativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember1(new NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember1());
            result.setNativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember2(new NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember2());
            result.setNativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember3(new NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember3());
            result.setNativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember4(new NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember4());
            result.setNativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember5(new NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember5());
            result.setNativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember6(new NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember6());
            result.setNativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember7(new NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember7());
            result.setNativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember8(new NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember8());
            result.setNativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9(new NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9());
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getNativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember1() != null || this.getNativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember2() != null || this.getNativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember3() != null || this.getNativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember4() != null || this.getNativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember5() != null || this.getNativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember6() != null || this.getNativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember7() != null || this.getNativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember8() != null || this.getNativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getNativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember1(), this.getNativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember2(), this.getNativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember3(), this.getNativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember4(), this.getNativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember5(), this.getNativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember6(), this.getNativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember7(), this.getNativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember8(), this.getNativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the NativeDevicesPatchRequestBody_config_homeLayout_itemsMember1 property value. Composed type representation for type {@link NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember1}
         * @return a {@link NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember1}
         */
        @jakarta.annotation.Nullable
        public NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember1 getNativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember1() {
            return this.nativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember1;
        }
        /**
         * Gets the NativeDevicesPatchRequestBody_config_homeLayout_itemsMember2 property value. Composed type representation for type {@link NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember2}
         * @return a {@link NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember2}
         */
        @jakarta.annotation.Nullable
        public NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember2 getNativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember2() {
            return this.nativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember2;
        }
        /**
         * Gets the NativeDevicesPatchRequestBody_config_homeLayout_itemsMember3 property value. Composed type representation for type {@link NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember3}
         * @return a {@link NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember3}
         */
        @jakarta.annotation.Nullable
        public NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember3 getNativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember3() {
            return this.nativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember3;
        }
        /**
         * Gets the NativeDevicesPatchRequestBody_config_homeLayout_itemsMember4 property value. Composed type representation for type {@link NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember4}
         * @return a {@link NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember4}
         */
        @jakarta.annotation.Nullable
        public NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember4 getNativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember4() {
            return this.nativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember4;
        }
        /**
         * Gets the NativeDevicesPatchRequestBody_config_homeLayout_itemsMember5 property value. Composed type representation for type {@link NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember5}
         * @return a {@link NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember5}
         */
        @jakarta.annotation.Nullable
        public NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember5 getNativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember5() {
            return this.nativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember5;
        }
        /**
         * Gets the NativeDevicesPatchRequestBody_config_homeLayout_itemsMember6 property value. Composed type representation for type {@link NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember6}
         * @return a {@link NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember6}
         */
        @jakarta.annotation.Nullable
        public NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember6 getNativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember6() {
            return this.nativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember6;
        }
        /**
         * Gets the NativeDevicesPatchRequestBody_config_homeLayout_itemsMember7 property value. Composed type representation for type {@link NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember7}
         * @return a {@link NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember7}
         */
        @jakarta.annotation.Nullable
        public NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember7 getNativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember7() {
            return this.nativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember7;
        }
        /**
         * Gets the NativeDevicesPatchRequestBody_config_homeLayout_itemsMember8 property value. Composed type representation for type {@link NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember8}
         * @return a {@link NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember8}
         */
        @jakarta.annotation.Nullable
        public NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember8 getNativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember8() {
            return this.nativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember8;
        }
        /**
         * Gets the NativeDevicesPatchRequestBody_config_homeLayout_itemsMember9 property value. Composed type representation for type {@link NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9}
         * @return a {@link NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9}
         */
        @jakarta.annotation.Nullable
        public NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9 getNativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9() {
            return this.nativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9;
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getNativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember1(), this.getNativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember2(), this.getNativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember3(), this.getNativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember4(), this.getNativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember5(), this.getNativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember6(), this.getNativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember7(), this.getNativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember8(), this.getNativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9());
        }
        /**
         * Sets the NativeDevicesPatchRequestBody_config_homeLayout_itemsMember1 property value. Composed type representation for type {@link NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember1}
         * @param value Value to set for the NativeDevicesPatchRequestBody_config_homeLayout_itemsMember1 property.
         */
        public void setNativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember1(@jakarta.annotation.Nullable final NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember1 value) {
            this.nativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember1 = value;
        }
        /**
         * Sets the NativeDevicesPatchRequestBody_config_homeLayout_itemsMember2 property value. Composed type representation for type {@link NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember2}
         * @param value Value to set for the NativeDevicesPatchRequestBody_config_homeLayout_itemsMember2 property.
         */
        public void setNativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember2(@jakarta.annotation.Nullable final NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember2 value) {
            this.nativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember2 = value;
        }
        /**
         * Sets the NativeDevicesPatchRequestBody_config_homeLayout_itemsMember3 property value. Composed type representation for type {@link NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember3}
         * @param value Value to set for the NativeDevicesPatchRequestBody_config_homeLayout_itemsMember3 property.
         */
        public void setNativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember3(@jakarta.annotation.Nullable final NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember3 value) {
            this.nativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember3 = value;
        }
        /**
         * Sets the NativeDevicesPatchRequestBody_config_homeLayout_itemsMember4 property value. Composed type representation for type {@link NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember4}
         * @param value Value to set for the NativeDevicesPatchRequestBody_config_homeLayout_itemsMember4 property.
         */
        public void setNativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember4(@jakarta.annotation.Nullable final NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember4 value) {
            this.nativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember4 = value;
        }
        /**
         * Sets the NativeDevicesPatchRequestBody_config_homeLayout_itemsMember5 property value. Composed type representation for type {@link NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember5}
         * @param value Value to set for the NativeDevicesPatchRequestBody_config_homeLayout_itemsMember5 property.
         */
        public void setNativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember5(@jakarta.annotation.Nullable final NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember5 value) {
            this.nativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember5 = value;
        }
        /**
         * Sets the NativeDevicesPatchRequestBody_config_homeLayout_itemsMember6 property value. Composed type representation for type {@link NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember6}
         * @param value Value to set for the NativeDevicesPatchRequestBody_config_homeLayout_itemsMember6 property.
         */
        public void setNativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember6(@jakarta.annotation.Nullable final NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember6 value) {
            this.nativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember6 = value;
        }
        /**
         * Sets the NativeDevicesPatchRequestBody_config_homeLayout_itemsMember7 property value. Composed type representation for type {@link NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember7}
         * @param value Value to set for the NativeDevicesPatchRequestBody_config_homeLayout_itemsMember7 property.
         */
        public void setNativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember7(@jakarta.annotation.Nullable final NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember7 value) {
            this.nativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember7 = value;
        }
        /**
         * Sets the NativeDevicesPatchRequestBody_config_homeLayout_itemsMember8 property value. Composed type representation for type {@link NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember8}
         * @param value Value to set for the NativeDevicesPatchRequestBody_config_homeLayout_itemsMember8 property.
         */
        public void setNativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember8(@jakarta.annotation.Nullable final NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember8 value) {
            this.nativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember8 = value;
        }
        /**
         * Sets the NativeDevicesPatchRequestBody_config_homeLayout_itemsMember9 property value. Composed type representation for type {@link NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9}
         * @param value Value to set for the NativeDevicesPatchRequestBody_config_homeLayout_itemsMember9 property.
         */
        public void setNativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9(@jakarta.annotation.Nullable final NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9 value) {
            this.nativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9 = value;
        }
    }
}
