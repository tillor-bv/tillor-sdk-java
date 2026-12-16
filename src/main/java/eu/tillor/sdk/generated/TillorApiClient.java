package eu.tillor.sdk.generated;

import com.microsoft.kiota.ApiClientBuilder;
import com.microsoft.kiota.BaseRequestBuilder;
import com.microsoft.kiota.RequestAdapter;
import com.microsoft.kiota.serialization.FormParseNodeFactory;
import com.microsoft.kiota.serialization.FormSerializationWriterFactory;
import com.microsoft.kiota.serialization.JsonParseNodeFactory;
import com.microsoft.kiota.serialization.JsonSerializationWriterFactory;
import com.microsoft.kiota.serialization.MultipartSerializationWriterFactory;
import com.microsoft.kiota.serialization.ParseNodeFactoryRegistry;
import com.microsoft.kiota.serialization.SerializationWriterFactoryRegistry;
import com.microsoft.kiota.serialization.TextParseNodeFactory;
import com.microsoft.kiota.serialization.TextSerializationWriterFactory;
import eu.tillor.sdk.generated.account.AccountRequestBuilder;
import eu.tillor.sdk.generated.apikeys.ApiKeysRequestBuilder;
import eu.tillor.sdk.generated.landing.LandingRequestBuilder;
import eu.tillor.sdk.generated.mapescaped.MapRequestBuilder;
import eu.tillor.sdk.generated.oauthclients.OauthClientsRequestBuilder;
import eu.tillor.sdk.generated.organizations.OrganizationsRequestBuilder;
import eu.tillor.sdk.generated.orgs.OrgsRequestBuilder;
import eu.tillor.sdk.generated.storage.StorageRequestBuilder;
import eu.tillor.sdk.generated.translations.TranslationsRequestBuilder;
import java.util.HashMap;
import java.util.Objects;
/**
 * The main entry point of the SDK, exposes the configuration and the fluent API.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class TillorApiClient extends BaseRequestBuilder {
    /**
     * The account property
     * @return a {@link AccountRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public AccountRequestBuilder account() {
        return new AccountRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The apiKeys property
     * @return a {@link ApiKeysRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ApiKeysRequestBuilder apiKeys() {
        return new ApiKeysRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The landing property
     * @return a {@link LandingRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public LandingRequestBuilder landing() {
        return new LandingRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The map property
     * @return a {@link MapRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public MapRequestBuilder mapEscaped() {
        return new MapRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The oauthClients property
     * @return a {@link OauthClientsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public OauthClientsRequestBuilder oauthClients() {
        return new OauthClientsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The organizations property
     * @return a {@link OrganizationsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public OrganizationsRequestBuilder organizations() {
        return new OrganizationsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The orgs property
     * @return a {@link OrgsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public OrgsRequestBuilder orgs() {
        return new OrgsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The storage property
     * @return a {@link StorageRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public StorageRequestBuilder storage() {
        return new StorageRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The translations property
     * @return a {@link TranslationsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public TranslationsRequestBuilder translations() {
        return new TranslationsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Instantiates a new {@link TillorApiClient} and sets the default values.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public TillorApiClient(@jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}");
        this.pathParameters = new HashMap<>();
        ApiClientBuilder.registerDefaultSerializer(() -> new JsonSerializationWriterFactory());
        ApiClientBuilder.registerDefaultSerializer(() -> new TextSerializationWriterFactory());
        ApiClientBuilder.registerDefaultSerializer(() -> new FormSerializationWriterFactory());
        ApiClientBuilder.registerDefaultSerializer(() -> new MultipartSerializationWriterFactory());
        ApiClientBuilder.registerDefaultDeserializer(() -> new JsonParseNodeFactory());
        ApiClientBuilder.registerDefaultDeserializer(() -> new FormParseNodeFactory());
        ApiClientBuilder.registerDefaultDeserializer(() -> new TextParseNodeFactory());
        if (requestAdapter.getBaseUrl() == null || requestAdapter.getBaseUrl().isEmpty()) {
            requestAdapter.setBaseUrl("https://api.tillor.eu");
        }
        pathParameters.put("baseurl", requestAdapter.getBaseUrl());
    }
}
