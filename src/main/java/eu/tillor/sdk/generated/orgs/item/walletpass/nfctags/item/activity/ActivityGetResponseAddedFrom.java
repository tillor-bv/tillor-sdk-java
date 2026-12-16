package eu.tillor.sdk.generated.orgs.item.walletpass.nfctags.item.activity;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.ComposedTypeWrapper;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.ParseNodeHelper;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class ActivityGetResponseAddedFrom implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The brand property
     */
    private ActivityGetResponseAddedFromBrand brand;
    /**
     * The browser property
     */
    private ActivityGetResponseAddedFromBrowser browser;
    /**
     * The model property
     */
    private ActivityGetResponseAddedFromModel model;
    /**
     * The occurredAt property
     */
    private OffsetDateTime occurredAt;
    /**
     * The osVersion property
     */
    private ActivityGetResponseAddedFromOsVersion osVersion;
    /**
     * The platform property
     */
    private ActivityGetResponseAddedFromPlatform platform;
    /**
     * The provider property
     */
    private ActivityGetResponseAddedFromProvider provider;
    /**
     * Instantiates a new {@link ActivityGetResponseAddedFrom} and sets the default values.
     */
    public ActivityGetResponseAddedFrom() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link ActivityGetResponseAddedFrom}
     */
    @jakarta.annotation.Nonnull
    public static ActivityGetResponseAddedFrom createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new ActivityGetResponseAddedFrom();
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
     * Gets the brand property value. The brand property
     * @return a {@link ActivityGetResponseAddedFromBrand}
     */
    @jakarta.annotation.Nullable
    public ActivityGetResponseAddedFromBrand getBrand() {
        return this.brand;
    }
    /**
     * Gets the browser property value. The browser property
     * @return a {@link ActivityGetResponseAddedFromBrowser}
     */
    @jakarta.annotation.Nullable
    public ActivityGetResponseAddedFromBrowser getBrowser() {
        return this.browser;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(7);
        deserializerMap.put("brand", (n) -> { this.setBrand(n.getObjectValue(ActivityGetResponseAddedFromBrand::createFromDiscriminatorValue)); });
        deserializerMap.put("browser", (n) -> { this.setBrowser(n.getObjectValue(ActivityGetResponseAddedFromBrowser::createFromDiscriminatorValue)); });
        deserializerMap.put("model", (n) -> { this.setModel(n.getObjectValue(ActivityGetResponseAddedFromModel::createFromDiscriminatorValue)); });
        deserializerMap.put("occurredAt", (n) -> { this.setOccurredAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("osVersion", (n) -> { this.setOsVersion(n.getObjectValue(ActivityGetResponseAddedFromOsVersion::createFromDiscriminatorValue)); });
        deserializerMap.put("platform", (n) -> { this.setPlatform(n.getObjectValue(ActivityGetResponseAddedFromPlatform::createFromDiscriminatorValue)); });
        deserializerMap.put("provider", (n) -> { this.setProvider(n.getEnumValue(ActivityGetResponseAddedFromProvider::forValue)); });
        return deserializerMap;
    }
    /**
     * Gets the model property value. The model property
     * @return a {@link ActivityGetResponseAddedFromModel}
     */
    @jakarta.annotation.Nullable
    public ActivityGetResponseAddedFromModel getModel() {
        return this.model;
    }
    /**
     * Gets the occurredAt property value. The occurredAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getOccurredAt() {
        return this.occurredAt;
    }
    /**
     * Gets the osVersion property value. The osVersion property
     * @return a {@link ActivityGetResponseAddedFromOsVersion}
     */
    @jakarta.annotation.Nullable
    public ActivityGetResponseAddedFromOsVersion getOsVersion() {
        return this.osVersion;
    }
    /**
     * Gets the platform property value. The platform property
     * @return a {@link ActivityGetResponseAddedFromPlatform}
     */
    @jakarta.annotation.Nullable
    public ActivityGetResponseAddedFromPlatform getPlatform() {
        return this.platform;
    }
    /**
     * Gets the provider property value. The provider property
     * @return a {@link ActivityGetResponseAddedFromProvider}
     */
    @jakarta.annotation.Nullable
    public ActivityGetResponseAddedFromProvider getProvider() {
        return this.provider;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("brand", this.getBrand());
        writer.writeObjectValue("browser", this.getBrowser());
        writer.writeObjectValue("model", this.getModel());
        writer.writeOffsetDateTimeValue("occurredAt", this.getOccurredAt());
        writer.writeObjectValue("osVersion", this.getOsVersion());
        writer.writeObjectValue("platform", this.getPlatform());
        writer.writeEnumValue("provider", this.getProvider());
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
     * Sets the brand property value. The brand property
     * @param value Value to set for the brand property.
     */
    public void setBrand(@jakarta.annotation.Nullable final ActivityGetResponseAddedFromBrand value) {
        this.brand = value;
    }
    /**
     * Sets the browser property value. The browser property
     * @param value Value to set for the browser property.
     */
    public void setBrowser(@jakarta.annotation.Nullable final ActivityGetResponseAddedFromBrowser value) {
        this.browser = value;
    }
    /**
     * Sets the model property value. The model property
     * @param value Value to set for the model property.
     */
    public void setModel(@jakarta.annotation.Nullable final ActivityGetResponseAddedFromModel value) {
        this.model = value;
    }
    /**
     * Sets the occurredAt property value. The occurredAt property
     * @param value Value to set for the occurredAt property.
     */
    public void setOccurredAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.occurredAt = value;
    }
    /**
     * Sets the osVersion property value. The osVersion property
     * @param value Value to set for the osVersion property.
     */
    public void setOsVersion(@jakarta.annotation.Nullable final ActivityGetResponseAddedFromOsVersion value) {
        this.osVersion = value;
    }
    /**
     * Sets the platform property value. The platform property
     * @param value Value to set for the platform property.
     */
    public void setPlatform(@jakarta.annotation.Nullable final ActivityGetResponseAddedFromPlatform value) {
        this.platform = value;
    }
    /**
     * Sets the provider property value. The provider property
     * @param value Value to set for the provider property.
     */
    public void setProvider(@jakarta.annotation.Nullable final ActivityGetResponseAddedFromProvider value) {
        this.provider = value;
    }
    /**
     * Composed type wrapper for classes {@link ActivityGetResponseAddedFromBrandMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class ActivityGetResponseAddedFromBrand implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link ActivityGetResponseAddedFromBrandMember1}
         */
        private ActivityGetResponseAddedFromBrandMember1 activityGetResponseAddedFromBrandMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link ActivityGetResponseAddedFromBrand}
         */
        @jakarta.annotation.Nonnull
        public static ActivityGetResponseAddedFromBrand createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final ActivityGetResponseAddedFromBrand result = new ActivityGetResponseAddedFromBrand();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setActivityGetResponseAddedFromBrandMember1(new ActivityGetResponseAddedFromBrandMember1());
            }
            return result;
        }
        /**
         * Gets the activityGetResponse_addedFrom_brandMember1 property value. Composed type representation for type {@link ActivityGetResponseAddedFromBrandMember1}
         * @return a {@link ActivityGetResponseAddedFromBrandMember1}
         */
        @jakarta.annotation.Nullable
        public ActivityGetResponseAddedFromBrandMember1 getActivityGetResponseAddedFromBrandMember1() {
            return this.activityGetResponseAddedFromBrandMember1;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getActivityGetResponseAddedFromBrandMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getActivityGetResponseAddedFromBrandMember1());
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
                writer.writeObjectValue(null, this.getActivityGetResponseAddedFromBrandMember1());
            }
        }
        /**
         * Sets the activityGetResponse_addedFrom_brandMember1 property value. Composed type representation for type {@link ActivityGetResponseAddedFromBrandMember1}
         * @param value Value to set for the activityGetResponse_addedFrom_brandMember1 property.
         */
        public void setActivityGetResponseAddedFromBrandMember1(@jakarta.annotation.Nullable final ActivityGetResponseAddedFromBrandMember1 value) {
            this.activityGetResponseAddedFromBrandMember1 = value;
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
     * Composed type wrapper for classes {@link ActivityGetResponseAddedFromBrowserMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class ActivityGetResponseAddedFromBrowser implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link ActivityGetResponseAddedFromBrowserMember1}
         */
        private ActivityGetResponseAddedFromBrowserMember1 activityGetResponseAddedFromBrowserMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link ActivityGetResponseAddedFromBrowser}
         */
        @jakarta.annotation.Nonnull
        public static ActivityGetResponseAddedFromBrowser createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final ActivityGetResponseAddedFromBrowser result = new ActivityGetResponseAddedFromBrowser();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setActivityGetResponseAddedFromBrowserMember1(new ActivityGetResponseAddedFromBrowserMember1());
            }
            return result;
        }
        /**
         * Gets the activityGetResponse_addedFrom_browserMember1 property value. Composed type representation for type {@link ActivityGetResponseAddedFromBrowserMember1}
         * @return a {@link ActivityGetResponseAddedFromBrowserMember1}
         */
        @jakarta.annotation.Nullable
        public ActivityGetResponseAddedFromBrowserMember1 getActivityGetResponseAddedFromBrowserMember1() {
            return this.activityGetResponseAddedFromBrowserMember1;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getActivityGetResponseAddedFromBrowserMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getActivityGetResponseAddedFromBrowserMember1());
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
                writer.writeObjectValue(null, this.getActivityGetResponseAddedFromBrowserMember1());
            }
        }
        /**
         * Sets the activityGetResponse_addedFrom_browserMember1 property value. Composed type representation for type {@link ActivityGetResponseAddedFromBrowserMember1}
         * @param value Value to set for the activityGetResponse_addedFrom_browserMember1 property.
         */
        public void setActivityGetResponseAddedFromBrowserMember1(@jakarta.annotation.Nullable final ActivityGetResponseAddedFromBrowserMember1 value) {
            this.activityGetResponseAddedFromBrowserMember1 = value;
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
     * Composed type wrapper for classes {@link ActivityGetResponseAddedFromModelMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class ActivityGetResponseAddedFromModel implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link ActivityGetResponseAddedFromModelMember1}
         */
        private ActivityGetResponseAddedFromModelMember1 activityGetResponseAddedFromModelMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link ActivityGetResponseAddedFromModel}
         */
        @jakarta.annotation.Nonnull
        public static ActivityGetResponseAddedFromModel createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final ActivityGetResponseAddedFromModel result = new ActivityGetResponseAddedFromModel();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setActivityGetResponseAddedFromModelMember1(new ActivityGetResponseAddedFromModelMember1());
            }
            return result;
        }
        /**
         * Gets the activityGetResponse_addedFrom_modelMember1 property value. Composed type representation for type {@link ActivityGetResponseAddedFromModelMember1}
         * @return a {@link ActivityGetResponseAddedFromModelMember1}
         */
        @jakarta.annotation.Nullable
        public ActivityGetResponseAddedFromModelMember1 getActivityGetResponseAddedFromModelMember1() {
            return this.activityGetResponseAddedFromModelMember1;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getActivityGetResponseAddedFromModelMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getActivityGetResponseAddedFromModelMember1());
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
                writer.writeObjectValue(null, this.getActivityGetResponseAddedFromModelMember1());
            }
        }
        /**
         * Sets the activityGetResponse_addedFrom_modelMember1 property value. Composed type representation for type {@link ActivityGetResponseAddedFromModelMember1}
         * @param value Value to set for the activityGetResponse_addedFrom_modelMember1 property.
         */
        public void setActivityGetResponseAddedFromModelMember1(@jakarta.annotation.Nullable final ActivityGetResponseAddedFromModelMember1 value) {
            this.activityGetResponseAddedFromModelMember1 = value;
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
     * Composed type wrapper for classes {@link ActivityGetResponseAddedFromOsVersionMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class ActivityGetResponseAddedFromOsVersion implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link ActivityGetResponseAddedFromOsVersionMember1}
         */
        private ActivityGetResponseAddedFromOsVersionMember1 activityGetResponseAddedFromOsVersionMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link ActivityGetResponseAddedFromOsVersion}
         */
        @jakarta.annotation.Nonnull
        public static ActivityGetResponseAddedFromOsVersion createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final ActivityGetResponseAddedFromOsVersion result = new ActivityGetResponseAddedFromOsVersion();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setActivityGetResponseAddedFromOsVersionMember1(new ActivityGetResponseAddedFromOsVersionMember1());
            }
            return result;
        }
        /**
         * Gets the activityGetResponse_addedFrom_osVersionMember1 property value. Composed type representation for type {@link ActivityGetResponseAddedFromOsVersionMember1}
         * @return a {@link ActivityGetResponseAddedFromOsVersionMember1}
         */
        @jakarta.annotation.Nullable
        public ActivityGetResponseAddedFromOsVersionMember1 getActivityGetResponseAddedFromOsVersionMember1() {
            return this.activityGetResponseAddedFromOsVersionMember1;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getActivityGetResponseAddedFromOsVersionMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getActivityGetResponseAddedFromOsVersionMember1());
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
                writer.writeObjectValue(null, this.getActivityGetResponseAddedFromOsVersionMember1());
            }
        }
        /**
         * Sets the activityGetResponse_addedFrom_osVersionMember1 property value. Composed type representation for type {@link ActivityGetResponseAddedFromOsVersionMember1}
         * @param value Value to set for the activityGetResponse_addedFrom_osVersionMember1 property.
         */
        public void setActivityGetResponseAddedFromOsVersionMember1(@jakarta.annotation.Nullable final ActivityGetResponseAddedFromOsVersionMember1 value) {
            this.activityGetResponseAddedFromOsVersionMember1 = value;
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
     * Composed type wrapper for classes {@link ActivityGetResponseAddedFromPlatformMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class ActivityGetResponseAddedFromPlatform implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link ActivityGetResponseAddedFromPlatformMember1}
         */
        private ActivityGetResponseAddedFromPlatformMember1 activityGetResponseAddedFromPlatformMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link ActivityGetResponseAddedFromPlatform}
         */
        @jakarta.annotation.Nonnull
        public static ActivityGetResponseAddedFromPlatform createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final ActivityGetResponseAddedFromPlatform result = new ActivityGetResponseAddedFromPlatform();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setActivityGetResponseAddedFromPlatformMember1(new ActivityGetResponseAddedFromPlatformMember1());
            }
            return result;
        }
        /**
         * Gets the activityGetResponse_addedFrom_platformMember1 property value. Composed type representation for type {@link ActivityGetResponseAddedFromPlatformMember1}
         * @return a {@link ActivityGetResponseAddedFromPlatformMember1}
         */
        @jakarta.annotation.Nullable
        public ActivityGetResponseAddedFromPlatformMember1 getActivityGetResponseAddedFromPlatformMember1() {
            return this.activityGetResponseAddedFromPlatformMember1;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getActivityGetResponseAddedFromPlatformMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getActivityGetResponseAddedFromPlatformMember1());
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
                writer.writeObjectValue(null, this.getActivityGetResponseAddedFromPlatformMember1());
            }
        }
        /**
         * Sets the activityGetResponse_addedFrom_platformMember1 property value. Composed type representation for type {@link ActivityGetResponseAddedFromPlatformMember1}
         * @param value Value to set for the activityGetResponse_addedFrom_platformMember1 property.
         */
        public void setActivityGetResponseAddedFromPlatformMember1(@jakarta.annotation.Nullable final ActivityGetResponseAddedFromPlatformMember1 value) {
            this.activityGetResponseAddedFromPlatformMember1 = value;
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
