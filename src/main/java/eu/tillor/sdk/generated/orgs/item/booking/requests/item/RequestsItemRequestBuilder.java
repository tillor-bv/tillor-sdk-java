package eu.tillor.sdk.generated.orgs.item.booking.requests.item;

import com.microsoft.kiota.BaseRequestBuilder;
import com.microsoft.kiota.RequestAdapter;
import eu.tillor.sdk.generated.orgs.item.booking.requests.item.cancellationrequest.CancellationRequestRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.booking.requests.item.confirm.ConfirmRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.booking.requests.item.decline.DeclineRequestBuilder;
import java.util.HashMap;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /orgs/{organizationId}/booking/requests/{id}
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class RequestsItemRequestBuilder extends BaseRequestBuilder {
    /**
     * The cancellationRequest property
     * @return a {@link CancellationRequestRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public CancellationRequestRequestBuilder cancellationRequest() {
        return new CancellationRequestRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The confirm property
     * @return a {@link ConfirmRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ConfirmRequestBuilder confirm() {
        return new ConfirmRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The decline property
     * @return a {@link DeclineRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public DeclineRequestBuilder decline() {
        return new DeclineRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Instantiates a new {@link RequestsItemRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public RequestsItemRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/booking/requests/{id}", pathParameters);
    }
    /**
     * Instantiates a new {@link RequestsItemRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public RequestsItemRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/booking/requests/{id}", rawUrl);
    }
}
