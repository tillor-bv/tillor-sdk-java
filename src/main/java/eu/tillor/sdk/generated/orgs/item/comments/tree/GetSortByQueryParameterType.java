package eu.tillor.sdk.generated.orgs.item.comments.tree;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum GetSortByQueryParameterType implements ValuedEnum {
    Id("id"),
    Content("content"),
    SanitizedContent("sanitizedContent"),
    Style("style"),
    Pinned("pinned"),
    InboundEmailId("inboundEmailId"),
    CreatedAt("createdAt"),
    UpdatedAt("updatedAt"),
    ResolvedAt("resolvedAt"),
    ResolvedById("resolvedById"),
    CustomerId("customerId"),
    InvoiceId("invoiceId"),
    ReservationId("reservationId"),
    PaymentId("paymentId"),
    TerrainId("terrainId"),
    MeterId("meterId"),
    PaymentReportId("paymentReportId"),
    TaskId("taskId"),
    CreatedById("createdById"),
    ParentId("parentId");
    public final String value;
    GetSortByQueryParameterType(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static GetSortByQueryParameterType forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "id": return Id;
            case "content": return Content;
            case "sanitizedContent": return SanitizedContent;
            case "style": return Style;
            case "pinned": return Pinned;
            case "inboundEmailId": return InboundEmailId;
            case "createdAt": return CreatedAt;
            case "updatedAt": return UpdatedAt;
            case "resolvedAt": return ResolvedAt;
            case "resolvedById": return ResolvedById;
            case "customerId": return CustomerId;
            case "invoiceId": return InvoiceId;
            case "reservationId": return ReservationId;
            case "paymentId": return PaymentId;
            case "terrainId": return TerrainId;
            case "meterId": return MeterId;
            case "paymentReportId": return PaymentReportId;
            case "taskId": return TaskId;
            case "createdById": return CreatedById;
            case "parentId": return ParentId;
            default: return null;
        }
    }
}
