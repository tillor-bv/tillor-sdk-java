package eu.tillor.sdk.generated.orgs.item.customers.item.documents;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum GetSortByQueryParameterType implements ValuedEnum {
    Id("id"),
    CustomerId("customerId"),
    Name("name"),
    Status("status"),
    UserMetadata("userMetadata"),
    CustomFields("customFields"),
    ExternalId("externalId"),
    Source("source"),
    Key("key"),
    PreviewKey("previewKey"),
    StorageClass("storageClass"),
    VersionId("versionId"),
    ContentType("contentType"),
    Size("size"),
    Etag("etag"),
    Sha256("sha256"),
    Filename("filename"),
    Extension("extension"),
    CreatedAt("createdAt"),
    UpdatedAt("updatedAt"),
    Metadata("metadata");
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
            case "customerId": return CustomerId;
            case "name": return Name;
            case "status": return Status;
            case "userMetadata": return UserMetadata;
            case "customFields": return CustomFields;
            case "externalId": return ExternalId;
            case "source": return Source;
            case "key": return Key;
            case "previewKey": return PreviewKey;
            case "storageClass": return StorageClass;
            case "versionId": return VersionId;
            case "contentType": return ContentType;
            case "size": return Size;
            case "etag": return Etag;
            case "sha256": return Sha256;
            case "filename": return Filename;
            case "extension": return Extension;
            case "createdAt": return CreatedAt;
            case "updatedAt": return UpdatedAt;
            case "metadata": return Metadata;
            default: return null;
        }
    }
}
