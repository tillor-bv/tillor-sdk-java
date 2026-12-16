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
public class NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9 implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The hideAfterSeconds property
     */
    private Integer hideAfterSeconds;
    /**
     * The id property
     */
    private String id;
    /**
     * The items property
     */
    private java.util.List<NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9Items> items;
    /**
     * The label property
     */
    private String label;
    /**
     * The layout property
     */
    private NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9Layout layout;
    /**
     * The size property
     */
    private NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9Size size;
    /**
     * The type property
     */
    private String type;
    /**
     * The visibility property
     */
    private NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9Visibility visibility;
    /**
     * Instantiates a new {@link NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9} and sets the default values.
     */
    public NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9}
     */
    @jakarta.annotation.Nonnull
    public static NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9 createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9();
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(8);
        deserializerMap.put("hideAfterSeconds", (n) -> { this.setHideAfterSeconds(n.getIntegerValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("items", (n) -> { this.setItems(n.getCollectionOfObjectValues(NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9Items::createFromDiscriminatorValue)); });
        deserializerMap.put("label", (n) -> { this.setLabel(n.getStringValue()); });
        deserializerMap.put("layout", (n) -> { this.setLayout(n.getEnumValue(NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9Layout::forValue)); });
        deserializerMap.put("size", (n) -> { this.setSize(n.getEnumValue(NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9Size::forValue)); });
        deserializerMap.put("type", (n) -> { this.setType(n.getStringValue()); });
        deserializerMap.put("visibility", (n) -> { this.setVisibility(n.getEnumValue(NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9Visibility::forValue)); });
        return deserializerMap;
    }
    /**
     * Gets the hideAfterSeconds property value. The hideAfterSeconds property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getHideAfterSeconds() {
        return this.hideAfterSeconds;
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
     * Gets the items property value. The items property
     * @return a {@link java.util.List<NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9Items>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9Items> getItems() {
        return this.items;
    }
    /**
     * Gets the label property value. The label property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getLabel() {
        return this.label;
    }
    /**
     * Gets the layout property value. The layout property
     * @return a {@link NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9Layout}
     */
    @jakarta.annotation.Nullable
    public NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9Layout getLayout() {
        return this.layout;
    }
    /**
     * Gets the size property value. The size property
     * @return a {@link NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9Size}
     */
    @jakarta.annotation.Nullable
    public NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9Size getSize() {
        return this.size;
    }
    /**
     * Gets the type property value. The type property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getType() {
        return this.type;
    }
    /**
     * Gets the visibility property value. The visibility property
     * @return a {@link NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9Visibility}
     */
    @jakarta.annotation.Nullable
    public NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9Visibility getVisibility() {
        return this.visibility;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeIntegerValue("hideAfterSeconds", this.getHideAfterSeconds());
        writer.writeStringValue("id", this.getId());
        writer.writeCollectionOfObjectValues("items", this.getItems());
        writer.writeStringValue("label", this.getLabel());
        writer.writeEnumValue("layout", this.getLayout());
        writer.writeEnumValue("size", this.getSize());
        writer.writeStringValue("type", this.getType());
        writer.writeEnumValue("visibility", this.getVisibility());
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
     * Sets the hideAfterSeconds property value. The hideAfterSeconds property
     * @param value Value to set for the hideAfterSeconds property.
     */
    public void setHideAfterSeconds(@jakarta.annotation.Nullable final Integer value) {
        this.hideAfterSeconds = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the items property value. The items property
     * @param value Value to set for the items property.
     */
    public void setItems(@jakarta.annotation.Nullable final java.util.List<NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9Items> value) {
        this.items = value;
    }
    /**
     * Sets the label property value. The label property
     * @param value Value to set for the label property.
     */
    public void setLabel(@jakarta.annotation.Nullable final String value) {
        this.label = value;
    }
    /**
     * Sets the layout property value. The layout property
     * @param value Value to set for the layout property.
     */
    public void setLayout(@jakarta.annotation.Nullable final NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9Layout value) {
        this.layout = value;
    }
    /**
     * Sets the size property value. The size property
     * @param value Value to set for the size property.
     */
    public void setSize(@jakarta.annotation.Nullable final NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9Size value) {
        this.size = value;
    }
    /**
     * Sets the type property value. The type property
     * @param value Value to set for the type property.
     */
    public void setType(@jakarta.annotation.Nullable final String value) {
        this.type = value;
    }
    /**
     * Sets the visibility property value. The visibility property
     * @param value Value to set for the visibility property.
     */
    public void setVisibility(@jakarta.annotation.Nullable final NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9Visibility value) {
        this.visibility = value;
    }
    /**
     * Composed type wrapper for classes {@link NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9ItemsMember1}, {@link NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9ItemsMember2}, {@link NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9ItemsMember3}, {@link NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9ItemsMember4}, {@link NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9ItemsMember5}, {@link NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9ItemsMember6}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9Items implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9ItemsMember1}
         */
        private NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9ItemsMember1 nativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9ItemsMember1;
        /**
         * Composed type representation for type {@link NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9ItemsMember2}
         */
        private NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9ItemsMember2 nativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9ItemsMember2;
        /**
         * Composed type representation for type {@link NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9ItemsMember3}
         */
        private NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9ItemsMember3 nativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9ItemsMember3;
        /**
         * Composed type representation for type {@link NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9ItemsMember4}
         */
        private NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9ItemsMember4 nativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9ItemsMember4;
        /**
         * Composed type representation for type {@link NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9ItemsMember5}
         */
        private NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9ItemsMember5 nativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9ItemsMember5;
        /**
         * Composed type representation for type {@link NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9ItemsMember6}
         */
        private NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9ItemsMember6 nativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9ItemsMember6;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9Items}
         */
        @jakarta.annotation.Nonnull
        public static NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9Items createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9Items result = new NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9Items();
            result.setNativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9ItemsMember1(new NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9ItemsMember1());
            result.setNativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9ItemsMember2(new NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9ItemsMember2());
            result.setNativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9ItemsMember3(new NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9ItemsMember3());
            result.setNativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9ItemsMember4(new NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9ItemsMember4());
            result.setNativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9ItemsMember5(new NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9ItemsMember5());
            result.setNativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9ItemsMember6(new NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9ItemsMember6());
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getNativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9ItemsMember1() != null || this.getNativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9ItemsMember2() != null || this.getNativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9ItemsMember3() != null || this.getNativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9ItemsMember4() != null || this.getNativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9ItemsMember5() != null || this.getNativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9ItemsMember6() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getNativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9ItemsMember1(), this.getNativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9ItemsMember2(), this.getNativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9ItemsMember3(), this.getNativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9ItemsMember4(), this.getNativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9ItemsMember5(), this.getNativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9ItemsMember6());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the NativeDevicesPatchRequestBody_config_homeLayout_itemsMember9_itemsMember1 property value. Composed type representation for type {@link NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9ItemsMember1}
         * @return a {@link NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9ItemsMember1}
         */
        @jakarta.annotation.Nullable
        public NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9ItemsMember1 getNativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9ItemsMember1() {
            return this.nativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9ItemsMember1;
        }
        /**
         * Gets the NativeDevicesPatchRequestBody_config_homeLayout_itemsMember9_itemsMember2 property value. Composed type representation for type {@link NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9ItemsMember2}
         * @return a {@link NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9ItemsMember2}
         */
        @jakarta.annotation.Nullable
        public NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9ItemsMember2 getNativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9ItemsMember2() {
            return this.nativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9ItemsMember2;
        }
        /**
         * Gets the NativeDevicesPatchRequestBody_config_homeLayout_itemsMember9_itemsMember3 property value. Composed type representation for type {@link NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9ItemsMember3}
         * @return a {@link NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9ItemsMember3}
         */
        @jakarta.annotation.Nullable
        public NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9ItemsMember3 getNativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9ItemsMember3() {
            return this.nativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9ItemsMember3;
        }
        /**
         * Gets the NativeDevicesPatchRequestBody_config_homeLayout_itemsMember9_itemsMember4 property value. Composed type representation for type {@link NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9ItemsMember4}
         * @return a {@link NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9ItemsMember4}
         */
        @jakarta.annotation.Nullable
        public NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9ItemsMember4 getNativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9ItemsMember4() {
            return this.nativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9ItemsMember4;
        }
        /**
         * Gets the NativeDevicesPatchRequestBody_config_homeLayout_itemsMember9_itemsMember5 property value. Composed type representation for type {@link NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9ItemsMember5}
         * @return a {@link NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9ItemsMember5}
         */
        @jakarta.annotation.Nullable
        public NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9ItemsMember5 getNativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9ItemsMember5() {
            return this.nativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9ItemsMember5;
        }
        /**
         * Gets the NativeDevicesPatchRequestBody_config_homeLayout_itemsMember9_itemsMember6 property value. Composed type representation for type {@link NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9ItemsMember6}
         * @return a {@link NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9ItemsMember6}
         */
        @jakarta.annotation.Nullable
        public NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9ItemsMember6 getNativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9ItemsMember6() {
            return this.nativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9ItemsMember6;
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getNativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9ItemsMember1(), this.getNativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9ItemsMember2(), this.getNativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9ItemsMember3(), this.getNativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9ItemsMember4(), this.getNativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9ItemsMember5(), this.getNativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9ItemsMember6());
        }
        /**
         * Sets the NativeDevicesPatchRequestBody_config_homeLayout_itemsMember9_itemsMember1 property value. Composed type representation for type {@link NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9ItemsMember1}
         * @param value Value to set for the NativeDevicesPatchRequestBody_config_homeLayout_itemsMember9_itemsMember1 property.
         */
        public void setNativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9ItemsMember1(@jakarta.annotation.Nullable final NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9ItemsMember1 value) {
            this.nativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9ItemsMember1 = value;
        }
        /**
         * Sets the NativeDevicesPatchRequestBody_config_homeLayout_itemsMember9_itemsMember2 property value. Composed type representation for type {@link NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9ItemsMember2}
         * @param value Value to set for the NativeDevicesPatchRequestBody_config_homeLayout_itemsMember9_itemsMember2 property.
         */
        public void setNativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9ItemsMember2(@jakarta.annotation.Nullable final NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9ItemsMember2 value) {
            this.nativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9ItemsMember2 = value;
        }
        /**
         * Sets the NativeDevicesPatchRequestBody_config_homeLayout_itemsMember9_itemsMember3 property value. Composed type representation for type {@link NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9ItemsMember3}
         * @param value Value to set for the NativeDevicesPatchRequestBody_config_homeLayout_itemsMember9_itemsMember3 property.
         */
        public void setNativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9ItemsMember3(@jakarta.annotation.Nullable final NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9ItemsMember3 value) {
            this.nativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9ItemsMember3 = value;
        }
        /**
         * Sets the NativeDevicesPatchRequestBody_config_homeLayout_itemsMember9_itemsMember4 property value. Composed type representation for type {@link NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9ItemsMember4}
         * @param value Value to set for the NativeDevicesPatchRequestBody_config_homeLayout_itemsMember9_itemsMember4 property.
         */
        public void setNativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9ItemsMember4(@jakarta.annotation.Nullable final NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9ItemsMember4 value) {
            this.nativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9ItemsMember4 = value;
        }
        /**
         * Sets the NativeDevicesPatchRequestBody_config_homeLayout_itemsMember9_itemsMember5 property value. Composed type representation for type {@link NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9ItemsMember5}
         * @param value Value to set for the NativeDevicesPatchRequestBody_config_homeLayout_itemsMember9_itemsMember5 property.
         */
        public void setNativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9ItemsMember5(@jakarta.annotation.Nullable final NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9ItemsMember5 value) {
            this.nativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9ItemsMember5 = value;
        }
        /**
         * Sets the NativeDevicesPatchRequestBody_config_homeLayout_itemsMember9_itemsMember6 property value. Composed type representation for type {@link NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9ItemsMember6}
         * @param value Value to set for the NativeDevicesPatchRequestBody_config_homeLayout_itemsMember9_itemsMember6 property.
         */
        public void setNativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9ItemsMember6(@jakarta.annotation.Nullable final NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9ItemsMember6 value) {
            this.nativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember9ItemsMember6 = value;
        }
    }
}
