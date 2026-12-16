package eu.tillor.sdk.generated.orgs.item.customfields;

import com.microsoft.kiota.BaseRequestBuilder;
import com.microsoft.kiota.RequestAdapter;
import eu.tillor.sdk.generated.orgs.item.customfields.definitions.DefinitionsRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.customfields.enums.EnumsRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.customfields.references.ReferencesRequestBuilder;
import java.util.HashMap;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /orgs/{organizationId}/custom-fields
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class CustomFieldsRequestBuilder extends BaseRequestBuilder {
    /**
     * The definitions property
     * @return a {@link DefinitionsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public DefinitionsRequestBuilder definitions() {
        return new DefinitionsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The enums property
     * @return a {@link EnumsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public EnumsRequestBuilder enums() {
        return new EnumsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The references property
     * @return a {@link ReferencesRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ReferencesRequestBuilder references() {
        return new ReferencesRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Instantiates a new {@link CustomFieldsRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public CustomFieldsRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/custom-fields", pathParameters);
    }
    /**
     * Instantiates a new {@link CustomFieldsRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public CustomFieldsRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/custom-fields", rawUrl);
    }
}
