package eu.tillor.sdk.generated.orgs.item.organizationsettings.openinghours.overview;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class OverviewGetResponse implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The schedules property
     */
    private java.util.List<OverviewGetResponseSchedules> schedules;
    /**
     * The timeZone property
     */
    private String timeZone;
    /**
     * The today property
     */
    private String today;
    /**
     * Dates from today through the next six days that deviate from their weekly schedule (an exception that changes the hours, or a public holiday the park is open on), in date order.
     */
    private java.util.List<OverviewGetResponseUpcoming> upcoming;
    /**
     * Instantiates a new {@link OverviewGetResponse} and sets the default values.
     */
    public OverviewGetResponse() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link OverviewGetResponse}
     */
    @jakarta.annotation.Nonnull
    public static OverviewGetResponse createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new OverviewGetResponse();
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(4);
        deserializerMap.put("schedules", (n) -> { this.setSchedules(n.getCollectionOfObjectValues(OverviewGetResponseSchedules::createFromDiscriminatorValue)); });
        deserializerMap.put("timeZone", (n) -> { this.setTimeZone(n.getStringValue()); });
        deserializerMap.put("today", (n) -> { this.setToday(n.getStringValue()); });
        deserializerMap.put("upcoming", (n) -> { this.setUpcoming(n.getCollectionOfObjectValues(OverviewGetResponseUpcoming::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the schedules property value. The schedules property
     * @return a {@link java.util.List<OverviewGetResponseSchedules>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<OverviewGetResponseSchedules> getSchedules() {
        return this.schedules;
    }
    /**
     * Gets the timeZone property value. The timeZone property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getTimeZone() {
        return this.timeZone;
    }
    /**
     * Gets the today property value. The today property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getToday() {
        return this.today;
    }
    /**
     * Gets the upcoming property value. Dates from today through the next six days that deviate from their weekly schedule (an exception that changes the hours, or a public holiday the park is open on), in date order.
     * @return a {@link java.util.List<OverviewGetResponseUpcoming>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<OverviewGetResponseUpcoming> getUpcoming() {
        return this.upcoming;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeCollectionOfObjectValues("schedules", this.getSchedules());
        writer.writeStringValue("timeZone", this.getTimeZone());
        writer.writeStringValue("today", this.getToday());
        writer.writeCollectionOfObjectValues("upcoming", this.getUpcoming());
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
     * Sets the schedules property value. The schedules property
     * @param value Value to set for the schedules property.
     */
    public void setSchedules(@jakarta.annotation.Nullable final java.util.List<OverviewGetResponseSchedules> value) {
        this.schedules = value;
    }
    /**
     * Sets the timeZone property value. The timeZone property
     * @param value Value to set for the timeZone property.
     */
    public void setTimeZone(@jakarta.annotation.Nullable final String value) {
        this.timeZone = value;
    }
    /**
     * Sets the today property value. The today property
     * @param value Value to set for the today property.
     */
    public void setToday(@jakarta.annotation.Nullable final String value) {
        this.today = value;
    }
    /**
     * Sets the upcoming property value. Dates from today through the next six days that deviate from their weekly schedule (an exception that changes the hours, or a public holiday the park is open on), in date order.
     * @param value Value to set for the upcoming property.
     */
    public void setUpcoming(@jakarta.annotation.Nullable final java.util.List<OverviewGetResponseUpcoming> value) {
        this.upcoming = value;
    }
}
