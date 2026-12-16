package eu.tillor.sdk.generated.orgs.item.scim.groups.details;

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
public class DetailsPostRequestBodyGroups implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The description property
     */
    private DetailsPostRequestBodyGroupsDescription description;
    /**
     * The externalId property
     */
    private String externalId;
    /**
     * The groupTypes property
     */
    private java.util.List<String> groupTypes;
    /**
     * The hasTeam property
     */
    private Boolean hasTeam;
    /**
     * The mail property
     */
    private DetailsPostRequestBodyGroupsMail mail;
    /**
     * The mailEnabled property
     */
    private DetailsPostRequestBodyGroupsMailEnabled mailEnabled;
    /**
     * The onPremisesSyncEnabled property
     */
    private DetailsPostRequestBodyGroupsOnPremisesSyncEnabled onPremisesSyncEnabled;
    /**
     * The securityEnabled property
     */
    private DetailsPostRequestBodyGroupsSecurityEnabled securityEnabled;
    /**
     * Instantiates a new {@link DetailsPostRequestBodyGroups} and sets the default values.
     */
    public DetailsPostRequestBodyGroups() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link DetailsPostRequestBodyGroups}
     */
    @jakarta.annotation.Nonnull
    public static DetailsPostRequestBodyGroups createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new DetailsPostRequestBodyGroups();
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
     * Gets the description property value. The description property
     * @return a {@link DetailsPostRequestBodyGroupsDescription}
     */
    @jakarta.annotation.Nullable
    public DetailsPostRequestBodyGroupsDescription getDescription() {
        return this.description;
    }
    /**
     * Gets the externalId property value. The externalId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getExternalId() {
        return this.externalId;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(8);
        deserializerMap.put("description", (n) -> { this.setDescription(n.getObjectValue(DetailsPostRequestBodyGroupsDescription::createFromDiscriminatorValue)); });
        deserializerMap.put("externalId", (n) -> { this.setExternalId(n.getStringValue()); });
        deserializerMap.put("groupTypes", (n) -> { this.setGroupTypes(n.getCollectionOfPrimitiveValues(String.class)); });
        deserializerMap.put("hasTeam", (n) -> { this.setHasTeam(n.getBooleanValue()); });
        deserializerMap.put("mail", (n) -> { this.setMail(n.getObjectValue(DetailsPostRequestBodyGroupsMail::createFromDiscriminatorValue)); });
        deserializerMap.put("mailEnabled", (n) -> { this.setMailEnabled(n.getObjectValue(DetailsPostRequestBodyGroupsMailEnabled::createFromDiscriminatorValue)); });
        deserializerMap.put("onPremisesSyncEnabled", (n) -> { this.setOnPremisesSyncEnabled(n.getObjectValue(DetailsPostRequestBodyGroupsOnPremisesSyncEnabled::createFromDiscriminatorValue)); });
        deserializerMap.put("securityEnabled", (n) -> { this.setSecurityEnabled(n.getObjectValue(DetailsPostRequestBodyGroupsSecurityEnabled::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the groupTypes property value. The groupTypes property
     * @return a {@link java.util.List<String>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<String> getGroupTypes() {
        return this.groupTypes;
    }
    /**
     * Gets the hasTeam property value. The hasTeam property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getHasTeam() {
        return this.hasTeam;
    }
    /**
     * Gets the mail property value. The mail property
     * @return a {@link DetailsPostRequestBodyGroupsMail}
     */
    @jakarta.annotation.Nullable
    public DetailsPostRequestBodyGroupsMail getMail() {
        return this.mail;
    }
    /**
     * Gets the mailEnabled property value. The mailEnabled property
     * @return a {@link DetailsPostRequestBodyGroupsMailEnabled}
     */
    @jakarta.annotation.Nullable
    public DetailsPostRequestBodyGroupsMailEnabled getMailEnabled() {
        return this.mailEnabled;
    }
    /**
     * Gets the onPremisesSyncEnabled property value. The onPremisesSyncEnabled property
     * @return a {@link DetailsPostRequestBodyGroupsOnPremisesSyncEnabled}
     */
    @jakarta.annotation.Nullable
    public DetailsPostRequestBodyGroupsOnPremisesSyncEnabled getOnPremisesSyncEnabled() {
        return this.onPremisesSyncEnabled;
    }
    /**
     * Gets the securityEnabled property value. The securityEnabled property
     * @return a {@link DetailsPostRequestBodyGroupsSecurityEnabled}
     */
    @jakarta.annotation.Nullable
    public DetailsPostRequestBodyGroupsSecurityEnabled getSecurityEnabled() {
        return this.securityEnabled;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("description", this.getDescription());
        writer.writeStringValue("externalId", this.getExternalId());
        writer.writeCollectionOfPrimitiveValues("groupTypes", this.getGroupTypes());
        writer.writeBooleanValue("hasTeam", this.getHasTeam());
        writer.writeObjectValue("mail", this.getMail());
        writer.writeObjectValue("mailEnabled", this.getMailEnabled());
        writer.writeObjectValue("onPremisesSyncEnabled", this.getOnPremisesSyncEnabled());
        writer.writeObjectValue("securityEnabled", this.getSecurityEnabled());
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
     * Sets the description property value. The description property
     * @param value Value to set for the description property.
     */
    public void setDescription(@jakarta.annotation.Nullable final DetailsPostRequestBodyGroupsDescription value) {
        this.description = value;
    }
    /**
     * Sets the externalId property value. The externalId property
     * @param value Value to set for the externalId property.
     */
    public void setExternalId(@jakarta.annotation.Nullable final String value) {
        this.externalId = value;
    }
    /**
     * Sets the groupTypes property value. The groupTypes property
     * @param value Value to set for the groupTypes property.
     */
    public void setGroupTypes(@jakarta.annotation.Nullable final java.util.List<String> value) {
        this.groupTypes = value;
    }
    /**
     * Sets the hasTeam property value. The hasTeam property
     * @param value Value to set for the hasTeam property.
     */
    public void setHasTeam(@jakarta.annotation.Nullable final Boolean value) {
        this.hasTeam = value;
    }
    /**
     * Sets the mail property value. The mail property
     * @param value Value to set for the mail property.
     */
    public void setMail(@jakarta.annotation.Nullable final DetailsPostRequestBodyGroupsMail value) {
        this.mail = value;
    }
    /**
     * Sets the mailEnabled property value. The mailEnabled property
     * @param value Value to set for the mailEnabled property.
     */
    public void setMailEnabled(@jakarta.annotation.Nullable final DetailsPostRequestBodyGroupsMailEnabled value) {
        this.mailEnabled = value;
    }
    /**
     * Sets the onPremisesSyncEnabled property value. The onPremisesSyncEnabled property
     * @param value Value to set for the onPremisesSyncEnabled property.
     */
    public void setOnPremisesSyncEnabled(@jakarta.annotation.Nullable final DetailsPostRequestBodyGroupsOnPremisesSyncEnabled value) {
        this.onPremisesSyncEnabled = value;
    }
    /**
     * Sets the securityEnabled property value. The securityEnabled property
     * @param value Value to set for the securityEnabled property.
     */
    public void setSecurityEnabled(@jakarta.annotation.Nullable final DetailsPostRequestBodyGroupsSecurityEnabled value) {
        this.securityEnabled = value;
    }
    /**
     * Composed type wrapper for classes {@link DetailsPostRequestBodyGroupsDescriptionMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class DetailsPostRequestBodyGroupsDescription implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link DetailsPostRequestBodyGroupsDescriptionMember1}
         */
        private DetailsPostRequestBodyGroupsDescriptionMember1 detailsPostRequestBodyGroupsDescriptionMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link DetailsPostRequestBodyGroupsDescription}
         */
        @jakarta.annotation.Nonnull
        public static DetailsPostRequestBodyGroupsDescription createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final DetailsPostRequestBodyGroupsDescription result = new DetailsPostRequestBodyGroupsDescription();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setDetailsPostRequestBodyGroupsDescriptionMember1(new DetailsPostRequestBodyGroupsDescriptionMember1());
            }
            return result;
        }
        /**
         * Gets the detailsPostRequestBody_groups_descriptionMember1 property value. Composed type representation for type {@link DetailsPostRequestBodyGroupsDescriptionMember1}
         * @return a {@link DetailsPostRequestBodyGroupsDescriptionMember1}
         */
        @jakarta.annotation.Nullable
        public DetailsPostRequestBodyGroupsDescriptionMember1 getDetailsPostRequestBodyGroupsDescriptionMember1() {
            return this.detailsPostRequestBodyGroupsDescriptionMember1;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getDetailsPostRequestBodyGroupsDescriptionMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getDetailsPostRequestBodyGroupsDescriptionMember1());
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
                writer.writeObjectValue(null, this.getDetailsPostRequestBodyGroupsDescriptionMember1());
            }
        }
        /**
         * Sets the detailsPostRequestBody_groups_descriptionMember1 property value. Composed type representation for type {@link DetailsPostRequestBodyGroupsDescriptionMember1}
         * @param value Value to set for the detailsPostRequestBody_groups_descriptionMember1 property.
         */
        public void setDetailsPostRequestBodyGroupsDescriptionMember1(@jakarta.annotation.Nullable final DetailsPostRequestBodyGroupsDescriptionMember1 value) {
            this.detailsPostRequestBodyGroupsDescriptionMember1 = value;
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
     * Composed type wrapper for classes {@link DetailsPostRequestBodyGroupsMailMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class DetailsPostRequestBodyGroupsMail implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link DetailsPostRequestBodyGroupsMailMember1}
         */
        private DetailsPostRequestBodyGroupsMailMember1 detailsPostRequestBodyGroupsMailMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link DetailsPostRequestBodyGroupsMail}
         */
        @jakarta.annotation.Nonnull
        public static DetailsPostRequestBodyGroupsMail createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final DetailsPostRequestBodyGroupsMail result = new DetailsPostRequestBodyGroupsMail();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setDetailsPostRequestBodyGroupsMailMember1(new DetailsPostRequestBodyGroupsMailMember1());
            }
            return result;
        }
        /**
         * Gets the detailsPostRequestBody_groups_mailMember1 property value. Composed type representation for type {@link DetailsPostRequestBodyGroupsMailMember1}
         * @return a {@link DetailsPostRequestBodyGroupsMailMember1}
         */
        @jakarta.annotation.Nullable
        public DetailsPostRequestBodyGroupsMailMember1 getDetailsPostRequestBodyGroupsMailMember1() {
            return this.detailsPostRequestBodyGroupsMailMember1;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getDetailsPostRequestBodyGroupsMailMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getDetailsPostRequestBodyGroupsMailMember1());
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
                writer.writeObjectValue(null, this.getDetailsPostRequestBodyGroupsMailMember1());
            }
        }
        /**
         * Sets the detailsPostRequestBody_groups_mailMember1 property value. Composed type representation for type {@link DetailsPostRequestBodyGroupsMailMember1}
         * @param value Value to set for the detailsPostRequestBody_groups_mailMember1 property.
         */
        public void setDetailsPostRequestBodyGroupsMailMember1(@jakarta.annotation.Nullable final DetailsPostRequestBodyGroupsMailMember1 value) {
            this.detailsPostRequestBodyGroupsMailMember1 = value;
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
     * Composed type wrapper for classes {@link Boolean}, {@link DetailsPostRequestBodyGroupsMailEnabledMember1}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class DetailsPostRequestBodyGroupsMailEnabled implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link Boolean}
         */
        private Boolean booleanEscaped;
        /**
         * Composed type representation for type {@link DetailsPostRequestBodyGroupsMailEnabledMember1}
         */
        private DetailsPostRequestBodyGroupsMailEnabledMember1 detailsPostRequestBodyGroupsMailEnabledMember1;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link DetailsPostRequestBodyGroupsMailEnabled}
         */
        @jakarta.annotation.Nonnull
        public static DetailsPostRequestBodyGroupsMailEnabled createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final DetailsPostRequestBodyGroupsMailEnabled result = new DetailsPostRequestBodyGroupsMailEnabled();
            if (parseNode.getBooleanValue() != null) {
                result.setBoolean(parseNode.getBooleanValue());
            } else {
                result.setDetailsPostRequestBodyGroupsMailEnabledMember1(new DetailsPostRequestBodyGroupsMailEnabledMember1());
            }
            return result;
        }
        /**
         * Gets the boolean property value. Composed type representation for type {@link Boolean}
         * @return a {@link Boolean}
         */
        @jakarta.annotation.Nullable
        public Boolean getBoolean() {
            return this.booleanEscaped;
        }
        /**
         * Gets the detailsPostRequestBody_groups_mailEnabledMember1 property value. Composed type representation for type {@link DetailsPostRequestBodyGroupsMailEnabledMember1}
         * @return a {@link DetailsPostRequestBodyGroupsMailEnabledMember1}
         */
        @jakarta.annotation.Nullable
        public DetailsPostRequestBodyGroupsMailEnabledMember1 getDetailsPostRequestBodyGroupsMailEnabledMember1() {
            return this.detailsPostRequestBodyGroupsMailEnabledMember1;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getDetailsPostRequestBodyGroupsMailEnabledMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getDetailsPostRequestBodyGroupsMailEnabledMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            if (this.getBoolean() != null) {
                writer.writeBooleanValue(null, this.getBoolean());
            } else {
                writer.writeObjectValue(null, this.getDetailsPostRequestBodyGroupsMailEnabledMember1());
            }
        }
        /**
         * Sets the boolean property value. Composed type representation for type {@link Boolean}
         * @param value Value to set for the boolean property.
         */
        public void setBoolean(@jakarta.annotation.Nullable final Boolean value) {
            this.booleanEscaped = value;
        }
        /**
         * Sets the detailsPostRequestBody_groups_mailEnabledMember1 property value. Composed type representation for type {@link DetailsPostRequestBodyGroupsMailEnabledMember1}
         * @param value Value to set for the detailsPostRequestBody_groups_mailEnabledMember1 property.
         */
        public void setDetailsPostRequestBodyGroupsMailEnabledMember1(@jakarta.annotation.Nullable final DetailsPostRequestBodyGroupsMailEnabledMember1 value) {
            this.detailsPostRequestBodyGroupsMailEnabledMember1 = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link Boolean}, {@link DetailsPostRequestBodyGroupsOnPremisesSyncEnabledMember1}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class DetailsPostRequestBodyGroupsOnPremisesSyncEnabled implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link Boolean}
         */
        private Boolean booleanEscaped;
        /**
         * Composed type representation for type {@link DetailsPostRequestBodyGroupsOnPremisesSyncEnabledMember1}
         */
        private DetailsPostRequestBodyGroupsOnPremisesSyncEnabledMember1 detailsPostRequestBodyGroupsOnPremisesSyncEnabledMember1;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link DetailsPostRequestBodyGroupsOnPremisesSyncEnabled}
         */
        @jakarta.annotation.Nonnull
        public static DetailsPostRequestBodyGroupsOnPremisesSyncEnabled createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final DetailsPostRequestBodyGroupsOnPremisesSyncEnabled result = new DetailsPostRequestBodyGroupsOnPremisesSyncEnabled();
            if (parseNode.getBooleanValue() != null) {
                result.setBoolean(parseNode.getBooleanValue());
            } else {
                result.setDetailsPostRequestBodyGroupsOnPremisesSyncEnabledMember1(new DetailsPostRequestBodyGroupsOnPremisesSyncEnabledMember1());
            }
            return result;
        }
        /**
         * Gets the boolean property value. Composed type representation for type {@link Boolean}
         * @return a {@link Boolean}
         */
        @jakarta.annotation.Nullable
        public Boolean getBoolean() {
            return this.booleanEscaped;
        }
        /**
         * Gets the detailsPostRequestBody_groups_onPremisesSyncEnabledMember1 property value. Composed type representation for type {@link DetailsPostRequestBodyGroupsOnPremisesSyncEnabledMember1}
         * @return a {@link DetailsPostRequestBodyGroupsOnPremisesSyncEnabledMember1}
         */
        @jakarta.annotation.Nullable
        public DetailsPostRequestBodyGroupsOnPremisesSyncEnabledMember1 getDetailsPostRequestBodyGroupsOnPremisesSyncEnabledMember1() {
            return this.detailsPostRequestBodyGroupsOnPremisesSyncEnabledMember1;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getDetailsPostRequestBodyGroupsOnPremisesSyncEnabledMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getDetailsPostRequestBodyGroupsOnPremisesSyncEnabledMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            if (this.getBoolean() != null) {
                writer.writeBooleanValue(null, this.getBoolean());
            } else {
                writer.writeObjectValue(null, this.getDetailsPostRequestBodyGroupsOnPremisesSyncEnabledMember1());
            }
        }
        /**
         * Sets the boolean property value. Composed type representation for type {@link Boolean}
         * @param value Value to set for the boolean property.
         */
        public void setBoolean(@jakarta.annotation.Nullable final Boolean value) {
            this.booleanEscaped = value;
        }
        /**
         * Sets the detailsPostRequestBody_groups_onPremisesSyncEnabledMember1 property value. Composed type representation for type {@link DetailsPostRequestBodyGroupsOnPremisesSyncEnabledMember1}
         * @param value Value to set for the detailsPostRequestBody_groups_onPremisesSyncEnabledMember1 property.
         */
        public void setDetailsPostRequestBodyGroupsOnPremisesSyncEnabledMember1(@jakarta.annotation.Nullable final DetailsPostRequestBodyGroupsOnPremisesSyncEnabledMember1 value) {
            this.detailsPostRequestBodyGroupsOnPremisesSyncEnabledMember1 = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link Boolean}, {@link DetailsPostRequestBodyGroupsSecurityEnabledMember1}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class DetailsPostRequestBodyGroupsSecurityEnabled implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link Boolean}
         */
        private Boolean booleanEscaped;
        /**
         * Composed type representation for type {@link DetailsPostRequestBodyGroupsSecurityEnabledMember1}
         */
        private DetailsPostRequestBodyGroupsSecurityEnabledMember1 detailsPostRequestBodyGroupsSecurityEnabledMember1;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link DetailsPostRequestBodyGroupsSecurityEnabled}
         */
        @jakarta.annotation.Nonnull
        public static DetailsPostRequestBodyGroupsSecurityEnabled createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final DetailsPostRequestBodyGroupsSecurityEnabled result = new DetailsPostRequestBodyGroupsSecurityEnabled();
            if (parseNode.getBooleanValue() != null) {
                result.setBoolean(parseNode.getBooleanValue());
            } else {
                result.setDetailsPostRequestBodyGroupsSecurityEnabledMember1(new DetailsPostRequestBodyGroupsSecurityEnabledMember1());
            }
            return result;
        }
        /**
         * Gets the boolean property value. Composed type representation for type {@link Boolean}
         * @return a {@link Boolean}
         */
        @jakarta.annotation.Nullable
        public Boolean getBoolean() {
            return this.booleanEscaped;
        }
        /**
         * Gets the detailsPostRequestBody_groups_securityEnabledMember1 property value. Composed type representation for type {@link DetailsPostRequestBodyGroupsSecurityEnabledMember1}
         * @return a {@link DetailsPostRequestBodyGroupsSecurityEnabledMember1}
         */
        @jakarta.annotation.Nullable
        public DetailsPostRequestBodyGroupsSecurityEnabledMember1 getDetailsPostRequestBodyGroupsSecurityEnabledMember1() {
            return this.detailsPostRequestBodyGroupsSecurityEnabledMember1;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getDetailsPostRequestBodyGroupsSecurityEnabledMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getDetailsPostRequestBodyGroupsSecurityEnabledMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            if (this.getBoolean() != null) {
                writer.writeBooleanValue(null, this.getBoolean());
            } else {
                writer.writeObjectValue(null, this.getDetailsPostRequestBodyGroupsSecurityEnabledMember1());
            }
        }
        /**
         * Sets the boolean property value. Composed type representation for type {@link Boolean}
         * @param value Value to set for the boolean property.
         */
        public void setBoolean(@jakarta.annotation.Nullable final Boolean value) {
            this.booleanEscaped = value;
        }
        /**
         * Sets the detailsPostRequestBody_groups_securityEnabledMember1 property value. Composed type representation for type {@link DetailsPostRequestBodyGroupsSecurityEnabledMember1}
         * @param value Value to set for the detailsPostRequestBody_groups_securityEnabledMember1 property.
         */
        public void setDetailsPostRequestBodyGroupsSecurityEnabledMember1(@jakarta.annotation.Nullable final DetailsPostRequestBodyGroupsSecurityEnabledMember1 value) {
            this.detailsPostRequestBodyGroupsSecurityEnabledMember1 = value;
        }
    }
}
