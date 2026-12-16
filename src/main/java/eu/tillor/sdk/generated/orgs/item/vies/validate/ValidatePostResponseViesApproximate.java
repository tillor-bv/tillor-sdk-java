package eu.tillor.sdk.generated.orgs.item.vies.validate;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class ValidatePostResponseViesApproximate implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The city property
     */
    private String city;
    /**
     * The companyType property
     */
    private String companyType;
    /**
     * The matchCity property
     */
    private Double matchCity;
    /**
     * The matchCompanyType property
     */
    private Double matchCompanyType;
    /**
     * The matchName property
     */
    private Double matchName;
    /**
     * The matchPostalCode property
     */
    private Double matchPostalCode;
    /**
     * The matchStreet property
     */
    private Double matchStreet;
    /**
     * The name property
     */
    private String name;
    /**
     * The postalCode property
     */
    private String postalCode;
    /**
     * The street property
     */
    private String street;
    /**
     * Instantiates a new {@link ValidatePostResponseViesApproximate} and sets the default values.
     */
    public ValidatePostResponseViesApproximate() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link ValidatePostResponseViesApproximate}
     */
    @jakarta.annotation.Nonnull
    public static ValidatePostResponseViesApproximate createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new ValidatePostResponseViesApproximate();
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
     * Gets the city property value. The city property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCity() {
        return this.city;
    }
    /**
     * Gets the companyType property value. The companyType property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCompanyType() {
        return this.companyType;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(10);
        deserializerMap.put("city", (n) -> { this.setCity(n.getStringValue()); });
        deserializerMap.put("companyType", (n) -> { this.setCompanyType(n.getStringValue()); });
        deserializerMap.put("matchCity", (n) -> { this.setMatchCity(n.getDoubleValue()); });
        deserializerMap.put("matchCompanyType", (n) -> { this.setMatchCompanyType(n.getDoubleValue()); });
        deserializerMap.put("matchName", (n) -> { this.setMatchName(n.getDoubleValue()); });
        deserializerMap.put("matchPostalCode", (n) -> { this.setMatchPostalCode(n.getDoubleValue()); });
        deserializerMap.put("matchStreet", (n) -> { this.setMatchStreet(n.getDoubleValue()); });
        deserializerMap.put("name", (n) -> { this.setName(n.getStringValue()); });
        deserializerMap.put("postalCode", (n) -> { this.setPostalCode(n.getStringValue()); });
        deserializerMap.put("street", (n) -> { this.setStreet(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the matchCity property value. The matchCity property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getMatchCity() {
        return this.matchCity;
    }
    /**
     * Gets the matchCompanyType property value. The matchCompanyType property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getMatchCompanyType() {
        return this.matchCompanyType;
    }
    /**
     * Gets the matchName property value. The matchName property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getMatchName() {
        return this.matchName;
    }
    /**
     * Gets the matchPostalCode property value. The matchPostalCode property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getMatchPostalCode() {
        return this.matchPostalCode;
    }
    /**
     * Gets the matchStreet property value. The matchStreet property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getMatchStreet() {
        return this.matchStreet;
    }
    /**
     * Gets the name property value. The name property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getName() {
        return this.name;
    }
    /**
     * Gets the postalCode property value. The postalCode property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getPostalCode() {
        return this.postalCode;
    }
    /**
     * Gets the street property value. The street property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getStreet() {
        return this.street;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("city", this.getCity());
        writer.writeStringValue("companyType", this.getCompanyType());
        writer.writeDoubleValue("matchCity", this.getMatchCity());
        writer.writeDoubleValue("matchCompanyType", this.getMatchCompanyType());
        writer.writeDoubleValue("matchName", this.getMatchName());
        writer.writeDoubleValue("matchPostalCode", this.getMatchPostalCode());
        writer.writeDoubleValue("matchStreet", this.getMatchStreet());
        writer.writeStringValue("name", this.getName());
        writer.writeStringValue("postalCode", this.getPostalCode());
        writer.writeStringValue("street", this.getStreet());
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
     * Sets the city property value. The city property
     * @param value Value to set for the city property.
     */
    public void setCity(@jakarta.annotation.Nullable final String value) {
        this.city = value;
    }
    /**
     * Sets the companyType property value. The companyType property
     * @param value Value to set for the companyType property.
     */
    public void setCompanyType(@jakarta.annotation.Nullable final String value) {
        this.companyType = value;
    }
    /**
     * Sets the matchCity property value. The matchCity property
     * @param value Value to set for the matchCity property.
     */
    public void setMatchCity(@jakarta.annotation.Nullable final Double value) {
        this.matchCity = value;
    }
    /**
     * Sets the matchCompanyType property value. The matchCompanyType property
     * @param value Value to set for the matchCompanyType property.
     */
    public void setMatchCompanyType(@jakarta.annotation.Nullable final Double value) {
        this.matchCompanyType = value;
    }
    /**
     * Sets the matchName property value. The matchName property
     * @param value Value to set for the matchName property.
     */
    public void setMatchName(@jakarta.annotation.Nullable final Double value) {
        this.matchName = value;
    }
    /**
     * Sets the matchPostalCode property value. The matchPostalCode property
     * @param value Value to set for the matchPostalCode property.
     */
    public void setMatchPostalCode(@jakarta.annotation.Nullable final Double value) {
        this.matchPostalCode = value;
    }
    /**
     * Sets the matchStreet property value. The matchStreet property
     * @param value Value to set for the matchStreet property.
     */
    public void setMatchStreet(@jakarta.annotation.Nullable final Double value) {
        this.matchStreet = value;
    }
    /**
     * Sets the name property value. The name property
     * @param value Value to set for the name property.
     */
    public void setName(@jakarta.annotation.Nullable final String value) {
        this.name = value;
    }
    /**
     * Sets the postalCode property value. The postalCode property
     * @param value Value to set for the postalCode property.
     */
    public void setPostalCode(@jakarta.annotation.Nullable final String value) {
        this.postalCode = value;
    }
    /**
     * Sets the street property value. The street property
     * @param value Value to set for the street property.
     */
    public void setStreet(@jakarta.annotation.Nullable final String value) {
        this.street = value;
    }
}
