package eu.tillor.sdk.generated.orgs.item.nfctags.cardkey;

import com.microsoft.kiota.BaseRequestBuilder;
import com.microsoft.kiota.BaseRequestConfiguration;
import com.microsoft.kiota.HttpMethod;
import com.microsoft.kiota.RequestAdapter;
import com.microsoft.kiota.RequestInformation;
import com.microsoft.kiota.RequestOption;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParsableFactory;
import eu.tillor.sdk.generated.models.ConflictError;
import eu.tillor.sdk.generated.models.TillorError;
import eu.tillor.sdk.generated.models.TooManyRequestsError;
import eu.tillor.sdk.generated.models.UnprocessableContentError;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /orgs/{organizationId}/nfc-tags/card-key
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class CardKeyRequestBuilder extends BaseRequestBuilder {
    /**
     * Instantiates a new {@link CardKeyRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public CardKeyRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/nfc-tags/card-key", pathParameters);
    }
    /**
     * Instantiates a new {@link CardKeyRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public CardKeyRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/nfc-tags/card-key", rawUrl);
    }
    /**
     * Returns the diversified Ultralight C key of one registered card of the organization under its current master, plus the NXP factory key. Needs nfc-tags:pos:charge or nfc-tags:pos:top-up, or nfc-tags:read from a signed-in person (an API key with only nfc-tags:read is refused). With nfc-tags:pos:provision the UID may be a blank card that is not registered yet, and previousCardKeyHexes holds the card keys under older masters so the card can be re-keyed; for everyone else it is empty. 60 requests per minute per session for POS roles, and 20 for read-only balance checks.
     * @param body The request body
     * @return a {@link CardKeyPostResponse}
     * @throws TillorError When receiving a 400 status code
     * @throws TillorError When receiving a 401 status code
     * @throws TillorError When receiving a 403 status code
     * @throws TillorError When receiving a 404 status code
     * @throws ConflictError When receiving a 409 status code
     * @throws TillorError When receiving a 410 status code
     * @throws TillorError When receiving a 416 status code
     * @throws UnprocessableContentError When receiving a 422 status code
     * @throws TooManyRequestsError When receiving a 429 status code
     * @throws TillorError When receiving a 500 status code
     * @throws TillorError When receiving a 503 status code
     */
    @jakarta.annotation.Nullable
    public CardKeyPostResponse post(@jakarta.annotation.Nonnull final CardKeyPostRequestBody body) {
        return post(body, null);
    }
    /**
     * Returns the diversified Ultralight C key of one registered card of the organization under its current master, plus the NXP factory key. Needs nfc-tags:pos:charge or nfc-tags:pos:top-up, or nfc-tags:read from a signed-in person (an API key with only nfc-tags:read is refused). With nfc-tags:pos:provision the UID may be a blank card that is not registered yet, and previousCardKeyHexes holds the card keys under older masters so the card can be re-keyed; for everyone else it is empty. 60 requests per minute per session for POS roles, and 20 for read-only balance checks.
     * @param body The request body
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link CardKeyPostResponse}
     * @throws TillorError When receiving a 400 status code
     * @throws TillorError When receiving a 401 status code
     * @throws TillorError When receiving a 403 status code
     * @throws TillorError When receiving a 404 status code
     * @throws ConflictError When receiving a 409 status code
     * @throws TillorError When receiving a 410 status code
     * @throws TillorError When receiving a 416 status code
     * @throws UnprocessableContentError When receiving a 422 status code
     * @throws TooManyRequestsError When receiving a 429 status code
     * @throws TillorError When receiving a 500 status code
     * @throws TillorError When receiving a 503 status code
     */
    @jakarta.annotation.Nullable
    public CardKeyPostResponse post(@jakarta.annotation.Nonnull final CardKeyPostRequestBody body, @jakarta.annotation.Nullable final java.util.function.Consumer<PostRequestConfiguration> requestConfiguration) {
        Objects.requireNonNull(body);
        final RequestInformation requestInfo = toPostRequestInformation(body, requestConfiguration);
        final HashMap<String, ParsableFactory<? extends Parsable>> errorMapping = new HashMap<String, ParsableFactory<? extends Parsable>>();
        errorMapping.put("400", TillorError::createFromDiscriminatorValue);
        errorMapping.put("401", TillorError::createFromDiscriminatorValue);
        errorMapping.put("403", TillorError::createFromDiscriminatorValue);
        errorMapping.put("404", TillorError::createFromDiscriminatorValue);
        errorMapping.put("409", ConflictError::createFromDiscriminatorValue);
        errorMapping.put("410", TillorError::createFromDiscriminatorValue);
        errorMapping.put("416", TillorError::createFromDiscriminatorValue);
        errorMapping.put("422", UnprocessableContentError::createFromDiscriminatorValue);
        errorMapping.put("429", TooManyRequestsError::createFromDiscriminatorValue);
        errorMapping.put("500", TillorError::createFromDiscriminatorValue);
        errorMapping.put("503", TillorError::createFromDiscriminatorValue);
        return this.requestAdapter.send(requestInfo, errorMapping, CardKeyPostResponse::createFromDiscriminatorValue);
    }
    /**
     * Returns the diversified Ultralight C key of one registered card of the organization under its current master, plus the NXP factory key. Needs nfc-tags:pos:charge or nfc-tags:pos:top-up, or nfc-tags:read from a signed-in person (an API key with only nfc-tags:read is refused). With nfc-tags:pos:provision the UID may be a blank card that is not registered yet, and previousCardKeyHexes holds the card keys under older masters so the card can be re-keyed; for everyone else it is empty. 60 requests per minute per session for POS roles, and 20 for read-only balance checks.
     * @param body The request body
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toPostRequestInformation(@jakarta.annotation.Nonnull final CardKeyPostRequestBody body) {
        return toPostRequestInformation(body, null);
    }
    /**
     * Returns the diversified Ultralight C key of one registered card of the organization under its current master, plus the NXP factory key. Needs nfc-tags:pos:charge or nfc-tags:pos:top-up, or nfc-tags:read from a signed-in person (an API key with only nfc-tags:read is refused). With nfc-tags:pos:provision the UID may be a blank card that is not registered yet, and previousCardKeyHexes holds the card keys under older masters so the card can be re-keyed; for everyone else it is empty. 60 requests per minute per session for POS roles, and 20 for read-only balance checks.
     * @param body The request body
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toPostRequestInformation(@jakarta.annotation.Nonnull final CardKeyPostRequestBody body, @jakarta.annotation.Nullable final java.util.function.Consumer<PostRequestConfiguration> requestConfiguration) {
        Objects.requireNonNull(body);
        final RequestInformation requestInfo = new RequestInformation(HttpMethod.POST, urlTemplate, pathParameters);
        requestInfo.configure(requestConfiguration, PostRequestConfiguration::new);
        requestInfo.headers.tryAdd("Accept", "application/json");
        requestInfo.setContentFromParsable(requestAdapter, "application/json", body);
        return requestInfo;
    }
    /**
     * Returns a request builder with the provided arbitrary URL. Using this method means any other path or query parameters are ignored.
     * @param rawUrl The raw URL to use for the request builder.
     * @return a {@link CardKeyRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public CardKeyRequestBuilder withUrl(@jakarta.annotation.Nonnull final String rawUrl) {
        Objects.requireNonNull(rawUrl);
        return new CardKeyRequestBuilder(rawUrl, requestAdapter);
    }
    /**
     * Configuration for the request such as headers, query parameters, and middleware options.
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public class PostRequestConfiguration extends BaseRequestConfiguration {
    }
}
