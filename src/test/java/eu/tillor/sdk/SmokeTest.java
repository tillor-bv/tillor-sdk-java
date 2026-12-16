package eu.tillor.sdk;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;
import eu.tillor.sdk.generated.orgs.item.customers.CustomersPostRequestBody;
import eu.tillor.sdk.generated.models.PaymentGroupWithRelations;
import eu.tillor.sdk.internal.ClientContext;
import eu.tillor.sdk.resources.InvoicesResource;
import eu.tillor.sdk.resources.PaymentGroupsResource;
import eu.tillor.sdk.generated.orgs.item.paymentgroups.PaymentGroupsPostRequestBody;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.time.Instant;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Function;
import java.util.stream.Collectors;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class SmokeTest {
    record Seen(String method, String path, String rawQuery, Map<String, List<String>> query, Map<String, List<String>> headers, String body) {
        String header(String name) {
            return headers.entrySet().stream().filter(e -> e.getKey().equalsIgnoreCase(name)).map(e -> e.getValue().get(0)).findFirst().orElse(null);
        }

        String q(String name) {
            List<String> v = query.get(name);
            return v == null ? null : v.get(0);
        }
    }

    record Answer(int status, String body, Map<String, String> headers) {
        static Answer json(int status, String body) {
            return new Answer(status, body, Map.of());
        }
    }

    private HttpServer server;
    private final List<Seen> seen = new CopyOnWriteArrayList<>();
    private volatile Function<Seen, Answer> handler = s -> Answer.json(200, "{}");
    private String baseUrl;
    private static final RetryOptions FAST = new RetryOptions(3, Duration.ofMillis(1), Duration.ofMillis(5), Duration.ofSeconds(60));

    @BeforeEach
    void start() throws IOException {
        server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.setExecutor(Executors.newCachedThreadPool());
        server.createContext("/", this::handle);
        server.start();
        baseUrl = "http://127.0.0.1:" + server.getAddress().getPort();
    }

    @AfterEach
    void stop() {
        server.stop(0);
    }

    private void handle(HttpExchange ex) throws IOException {
        Map<String, List<String>> query = new LinkedHashMap<>();
        String raw = ex.getRequestURI().getRawQuery();
        if (raw != null) {
            for (String pair : raw.split("&")) {
                String[] kv = pair.split("=", 2);
                query.computeIfAbsent(URLDecoder.decode(kv[0], StandardCharsets.UTF_8), k -> new ArrayList<>())
                        .add(kv.length > 1 ? URLDecoder.decode(kv[1], StandardCharsets.UTF_8) : "");
            }
        }
        Seen s = new Seen(ex.getRequestMethod(), ex.getRequestURI().getPath(), raw, query, ex.getRequestHeaders(), new String(ex.getRequestBody().readAllBytes(), StandardCharsets.UTF_8));
        seen.add(s);
        Answer a = handler.apply(s);
        if (a == null) return; // never answer: lets a timeout happen
        byte[] bytes = a.body().getBytes(StandardCharsets.UTF_8);
        ex.getResponseHeaders().add("Content-Type", "application/json");
        a.headers().forEach((k, v) -> ex.getResponseHeaders().add(k, v));
        ex.sendResponseHeaders(a.status(), bytes.length);
        ex.getResponseBody().write(bytes);
        ex.close();
    }

    private static String meta(int page, int pageCount) {
        return String.format("{\"page\":%d,\"limit\":2,\"total\":%d,\"pageCount\":%d,\"from\":0,\"to\":0,\"durationMs\":1,\"hasNextPage\":%s,\"hasPreviousPage\":%s,\"nextPage\":%s,\"previousPage\":%s}",
                page, pageCount * 2, pageCount, page < pageCount, page > 1, page < pageCount ? String.valueOf(page + 1) : "null", page > 1 ? String.valueOf(page - 1) : "null");
    }

    private static String error(int status, String code, String message, String domainCode, String extra) {
        return String.format("{\"defined\":true,\"code\":\"%s\",\"status\":%d,\"message\":\"%s\",\"data\":{\"traceId\":\"t-1\",\"spanId\":\"s-1\"%s%s}}",
                code, status, message, domainCode == null ? "" : ",\"domainCode\":\"" + domainCode + "\"", extra);
    }

    private Tillor client(String organization) {
        return Tillor.builder().apiKey("key_test").organization(organization).baseUrl(baseUrl).retry(FAST).build();
    }

    @Test
    void listsPaymentGroupsWithIncludeAndWithStatsOnASlug() {
        handler = s -> Answer.json(200, "{\"items\":[{\"id\":\"pg_1\",\"status\":\"OPEN\"}],\"meta\":" + meta(1, 1) + "}");
        Page<?> page = client("camping-de-vlasaard").paymentGroups().page(q -> {
            q.include = List.of(PaymentGroupsResource.ListQuery.Include.Invoice, PaymentGroupsResource.ListQuery.Include.Payments);
            q.withStats = true;
            q.limit = 2;
        });
        assertEquals(1, page.getItems().size());
        Seen s = seen.get(0);
        assertEquals("/orgs/camping-de-vlasaard/payment-groups", s.path());
        assertEquals("limit=2&include=invoice&include=payments&withStats=true", s.rawQuery());
        assertEquals("true", s.q("withStats"));
        assertEquals("key_test", s.header("x-api-key"));
        assertTrue(s.header("User-Agent").startsWith("tillor-sdk-java/"));
    }

    @Test
    void iteratesEveryPageAndStopsEarlyWithAStream() {
        handler = s -> {
            int page = s.q("page") == null ? 1 : Integer.parseInt(s.q("page"));
            return Answer.json(200, String.format("{\"items\":[{\"id\":\"c%da\"},{\"id\":\"c%db\"}],\"meta\":%s}", page, page, meta(page, 3)));
        };
        Tillor tillor = client("org_1");
        List<String> ids = new ArrayList<>();
        for (var c : tillor.customers().iterate(q -> { q.search = "jan"; q.limit = 2; })) ids.add(c.getId());
        assertEquals(List.of("c1a", "c1b", "c2a", "c2b", "c3a", "c3b"), ids);
        assertEquals(Arrays.asList(null, "2", "3"), seen.stream().map(s -> s.q("page")).collect(Collectors.toList()));
        assertTrue(seen.stream().allMatch(s -> "jan".equals(s.q("search"))));

        seen.clear();
        assertEquals(3, tillor.customers().iterate(q -> q.limit = 2).stream().limit(3).count());
        assertEquals(2, seen.size());
    }

    @Test
    void throwsTillorApiExceptionWithDomainCodeAndOrganization() {
        handler = s -> Answer.json(409, error(409, "CONFLICT", "Group is assigned", "PAYMENT_GROUP_ASSIGNED", ""));
        Tillor tillor = Tillor.builder().apiKey("k").baseUrl(baseUrl).build();
        TillorApiException e = assertThrows(TillorApiException.class, () -> tillor.organization("org_7").paymentGroups().delete("pg_1"));
        assertEquals(409, e.getStatusCode());
        assertEquals("CONFLICT", e.getCode());
        assertEquals("Group is assigned", e.getTitle());
        assertEquals("PAYMENT_GROUP_ASSIGNED", e.getDomainCode());
        assertEquals("t-1", e.getTraceId());
        assertEquals("org_7", e.getOrganizationId());
    }

    @Test
    void exposesValidationIssuesAndTheFirstField() {
        handler = s -> Answer.json(400, error(400, "BAD_REQUEST", "Input validation failed", null, ",\"issues\":[{\"path\":[\"email\"],\"message\":\"Invalid email\"}]"));
        CustomersPostRequestBody body = new CustomersPostRequestBody();
        body.setFirstName("A");
        TillorApiException e = assertThrows(TillorApiException.class, () -> client("o").customers().create(body));
        assertEquals("email", e.getField());
    }

    @Test
    void retriesAGetOn429HonouringRetryAfter() {
        AtomicInteger calls = new AtomicInteger();
        List<Duration> delays = new CopyOnWriteArrayList<>();
        handler = s -> calls.incrementAndGet() == 1
                ? new Answer(429, error(429, "TOO_MANY_REQUESTS", "slow down", null, ""), Map.of("Retry-After", "0"))
                : Answer.json(200, "{\"id\":\"pg_1\"}");
        Tillor tillor = Tillor.builder().apiKey("k").organization("o").baseUrl(baseUrl).retry(FAST).hooks(new TillorHooks() {
            @Override
            public void onRetry(RetryEvent event) {
                delays.add(event.delay());
            }
        }).build();
        assertEquals("pg_1", tillor.paymentGroups().get("pg_1").getId());
        assertEquals(2, calls.get());
        assertEquals(List.of(Duration.ZERO), delays);
    }

    @Test
    void doesNotRetryAPostWithoutAnIdempotencyKeyAndDoesWithOne() {
        handler = s -> Answer.json(503, error(503, "SERVICE_UNAVAILABLE", "down", null, ""));
        Tillor tillor = client("o");
        assertThrows(TillorApiException.class, () -> tillor.paymentGroups().create(new PaymentGroupsPostRequestBody()));
        assertEquals(1, seen.size());
        seen.clear();
        assertThrows(TillorApiException.class, () -> tillor.paymentGroups().create(new PaymentGroupsPostRequestBody(), RequestOptions.builder().idempotencyKey("abc").build()));
        assertEquals(4, seen.size());
        assertEquals("abc", seen.get(0).header("Idempotency-Key"));
    }

    @Test
    void failsFastWithoutAnOrganization() {
        assertThrows(TillorConfigurationException.class, () -> client(null).customers().page(q -> {}));
        assertEquals(0, seen.size());
    }

    @Test
    void scopedClientsCarryTheirOwnOrganizationAndCredentials() throws Exception {
        handler = s -> Answer.json(200, "{\"items\":[],\"meta\":" + meta(1, 1) + "}");
        Tillor tillor = client("org_a");
        Tillor tenant = tillor.organization("org_b", TillorCredentials.accessToken("tok_b"));
        Thread t = new Thread(() -> tenant.customers().page(q -> {}));
        t.start();
        tillor.customers().page(q -> {});
        t.join();
        Map<String, Seen> byPath = seen.stream().collect(Collectors.toMap(Seen::path, s -> s));
        assertEquals("key_test", byPath.get("/orgs/org_a/customers").header("x-api-key"));
        assertEquals("Bearer tok_b", byPath.get("/orgs/org_b/customers").header("Authorization"));
        assertNull(byPath.get("/orgs/org_b/customers").header("x-api-key"));
        assertEquals("org_a", tillor.getOrganizationId());
    }

    @Test
    void credentialProviderIsCachedPerOrganizationAndRefreshedOnceOn401() {
        List<String> asked = new CopyOnWriteArrayList<>();
        AtomicInteger generation = new AtomicInteger();
        Tillor tillor = Tillor.builder().baseUrl(baseUrl).credentials((org, force) -> {
            asked.add(org + ":" + force);
            return new AccessToken(org + "-" + (force ? generation.incrementAndGet() : 0), Instant.now().plusSeconds(3600));
        }).build();
        handler = s -> "Bearer org_x-0".equals(s.header("Authorization"))
                ? Answer.json(401, error(401, "UNAUTHORIZED", "expired", null, ""))
                : Answer.json(200, "{\"items\":[],\"meta\":" + meta(1, 1) + "}");
        tillor.organization("org_y").customers().page(q -> {});
        tillor.organization("org_y").customers().page(q -> {});
        tillor.organization("org_x").paymentGroups().page(q -> {});
        assertEquals(List.of("org_y:false", "org_x:false", "org_x:true"), asked);
        assertEquals("Bearer org_x-1", seen.get(seen.size() - 1).header("Authorization"));
    }

    @Test
    void timesOutRetriesAndThrowsTillorConnectionException() {
        handler = s -> null;
        Tillor tillor = Tillor.builder().apiKey("k").organization("o").baseUrl(baseUrl).timeout(Duration.ofMillis(200))
                .retry(new RetryOptions(1, Duration.ofMillis(1), Duration.ofMillis(5), Duration.ofSeconds(60))).build();
        TillorConnectionException e = assertThrows(TillorConnectionException.class, () -> tillor.paymentGroups().get("pg_1"));
        assertTrue(e.isTimedOut());
        assertEquals(2, seen.size());
    }

    @Test
    void uploadsADocumentAsMultipart() {
        handler = s -> Answer.json(200, "{\"id\":\"doc_1\"}");
        Map<String, Object> form = new LinkedHashMap<>();
        form.put("file", FileInput.of("%PDF-1.7".getBytes(StandardCharsets.UTF_8), "contract.pdf", "application/pdf"));
        form.put("customerId", "cus_1");
        client("o").documents().upload(form);
        Seen s = seen.get(0);
        assertEquals("/orgs/o/documents/upload", s.path());
        assertTrue(s.header("Content-Type").startsWith("multipart/form-data"));
        assertTrue(s.body().contains("filename=\"contract.pdf\""), s.body());
        assertTrue(s.body().contains("%PDF-1.7"));
        assertTrue(s.body().contains("cus_1"));
    }

    @Test
    void connectionErrorsAreTypedToo() {
        Tillor tillor = Tillor.builder().apiKey("k").organization("o").baseUrl("http://127.0.0.1:1").retry(new RetryOptions(0, Duration.ZERO, Duration.ZERO, Duration.ZERO)).build();
        assertInstanceOf(TillorConnectionException.class, assertThrows(TillorException.class, () -> tillor.paymentGroups().get("pg_1")));
    }

    @Test
    void followsARedirectToTheFileWithoutSendingCredentialsToItsHost() throws IOException {
        List<Map<String, List<String>>> storageSeen = new CopyOnWriteArrayList<>();
        HttpServer storage = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        storage.createContext("/", ex -> {
            storageSeen.add(new LinkedHashMap<>(ex.getRequestHeaders()));
            ex.getResponseHeaders().add("Content-Type", "application/pdf");
            ex.sendResponseHeaders(200, 8);
            ex.getResponseBody().write("%PDF-1.7".getBytes(StandardCharsets.UTF_8));
            ex.close();
        });
        storage.start();
        try {
            String location = "http://127.0.0.1:" + storage.getAddress().getPort() + "/doc_1.pdf?sig=abc";
            handler = s -> new Answer(307, "", Map.of("Location", location));
            Tillor tillor = Tillor.builder().apiKey("secret_key").organization("o").baseUrl(baseUrl).retry(FAST).build();
            Tillor ownClient = Tillor.builder().apiKey("secret_key").organization("o").baseUrl(baseUrl).retry(FAST).httpClient(new okhttp3.OkHttpClient()).build();
            for (Tillor t : List.of(tillor, ownClient)) {
                try (java.io.InputStream file = t.documents().getPdf("doc_1")) {
                    assertEquals("%PDF-1.7", new String(file.readAllBytes(), StandardCharsets.UTF_8));
                }
            }
            assertEquals("secret_key", seen.get(0).header("x-api-key"));
            assertEquals(2, storageSeen.size());
            for (Map<String, List<String>> hop : storageSeen) {
                assertTrue(hop.keySet().stream().noneMatch(k -> k.equalsIgnoreCase("x-api-key") || k.equalsIgnoreCase("Authorization")), hop.toString());
            }
        } finally {
            storage.stop(0);
        }
    }

    @Test
    void sendsAMetadataFilterInBracketNotation() {
        handler = s -> Answer.json(200, "{\"items\":[],\"meta\":" + meta(1, 1) + "}");
        client("o").paymentGroups().page(q -> {
            q.metadata = Map.of("externalShiftId", "shift 1/2");
            q.limit = 5;
        });
        assertEquals("/orgs/o/payment-groups", seen.get(0).path());
        assertEquals("limit=5&metadata[externalShiftId]=shift%201%2F2", seen.get(0).rawQuery());
    }

    @Test
    void sendsEnumInFiltersDateRangesAndNull() {
        handler = s -> Answer.json(200, "{\"items\":[],\"meta\":" + meta(1, 1) + "}");
        client("o").invoices().page(q -> {
            q.paymentStatus = Filter.in(InvoicesResource.ListQuery.PaymentStatus.UNPAID, InvoicesResource.ListQuery.PaymentStatus.PARTIALLY_PAID);
            q.createdAt = Filter.range(OffsetDateTime.parse("2026-01-01T00:00:00+01:00"), OffsetDateTime.parse("2026-02-01T00:00:00Z"));
        });
        assertEquals("paymentStatus[in][0]=UNPAID&paymentStatus[in][1]=PARTIALLY_PAID&createdAt[from]=2025-12-31T23%3A00%3A00Z&createdAt[to]=2026-02-01T00%3A00%3A00Z",
                seen.get(0).rawQuery());

        seen.clear();
        client("o").paymentGroups().page(q -> {
            q.invoiceId = Filter.isNull();
            q.status = Filter.of(PaymentGroupsResource.ListQuery.Status.OPEN);
            q.metadata = new LinkedHashMap<>(Map.of("closed", false));
            q.metadata.put("note", null);
            q.page = 2;
        });
        assertEquals("page=2&invoiceId=null&status=OPEN&metadata[closed]=false&metadata[note]=null", seen.get(0).rawQuery());
    }

    @Test
    void refusesAQueryValueItCannotSendInsteadOfDroppingIt() {
        TillorConfigurationException empty = assertThrows(TillorConfigurationException.class, () -> client("o").paymentGroups().page(q -> q.status = Filter.of(Map.of("in", List.of()))));
        assertTrue(empty.getMessage().contains("status"), empty.getMessage());
        assertThrows(TillorConfigurationException.class, () -> client("o").paymentGroups().page(q -> q.metadata = Map.of("a[b]", "x")));
        assertThrows(TillorConfigurationException.class, () -> client("o").paymentGroups().page(q -> q.metadata = Map.of("n", Double.NaN)));
        assertThrows(TillorConfigurationException.class, () -> client("o").paymentGroups().page(q -> q.metadata = Map.of("o", new Object())));
        assertEquals(0, seen.size());
    }

    @Test
    void leavesOutAnEmptyIncludeList() {
        handler = s -> Answer.json(200, "{\"items\":[],\"meta\":" + meta(1, 1) + "}");
        client("o").paymentGroups().page(q -> {
            q.include = List.of();
            q.limit = 5;
        });
        assertEquals("limit=5", seen.get(0).rawQuery());
    }

    @Test
    void returnsTheRedirectTargetOfALocationOperationWithoutFollowingIt() {
        ClientContext ctx = client("o").context();
        ClientContext.Operation op = new ClientContext.Operation("walletPass.google", "GET", true, true, new String[] {"id"}, "organizationId");
        java.util.function.Function<String, String> run = id -> ctx.send(op, new String[] {id},
                (a, p) -> new eu.tillor.sdk.generated.orgs.item.walletpass.accessmethods.item.google.GoogleRequestBuilder(p, a),
                (b, c) -> ctx.location(b.toGetRequestInformation(rc -> c.accept(rc)), ClientContext.errors("404", (com.microsoft.kiota.serialization.ParsableFactory<?>) eu.tillor.sdk.generated.models.TillorError::createFromDiscriminatorValue)),
                null, null);

        handler = s -> new Answer(302, "", Map.of("Location", "https://pay.google.com/gp/v/save/eyJhbGciOi"));
        assertEquals("https://pay.google.com/gp/v/save/eyJhbGciOi", run.apply("am_1"));
        assertEquals(1, seen.size());
        assertEquals("/orgs/o/wallet-pass/access-methods/am_1/google", seen.get(0).path());

        handler = s -> new Answer(302, "", Map.of("Location", "/api/wallet/landing?x=1"));
        assertEquals(baseUrl + "/api/wallet/landing?x=1", run.apply("am_1"));

        handler = s -> Answer.json(404, error(404, "NOT_FOUND", "No such pass", "ACCESS_METHOD_NOT_FOUND", ""));
        TillorApiException e = assertThrows(TillorApiException.class, () -> run.apply("am_x"));
        assertEquals(404, e.getStatusCode());
        assertEquals("ACCESS_METHOD_NOT_FOUND", e.getDomainCode());
    }

    @Test
    void takesTheBaseUrlAsTheApiRoot() {
        assertEquals("https://api.tillor.eu", Tillor.Builder.normalizeBaseUrl("https://api.tillor.eu/"));
        assertEquals("https://tillor.eu/api", Tillor.Builder.normalizeBaseUrl("https://tillor.eu/api/"));
        assertEquals("https://tillor.eu/api", Tillor.Builder.normalizeBaseUrl("https://tillor.eu"));
        assertEquals("https://staging.tillor.eu/api", Tillor.Builder.normalizeBaseUrl("https://staging.tillor.eu/api"));
        assertEquals("https://tillor.test", Tillor.Builder.normalizeBaseUrl("https://tillor.test"));
    }

    @Test
    void returnsFreeFormJsonAsPlainJavaValues() {
        handler = s -> Answer.json(200, "{\"id\":\"pg_1\",\"metadata\":{\"externalShiftId\":\"s1\",\"count\":2,\"rate\":1.5,\"tags\":[\"a\",null],\"nested\":{\"ok\":true}},\"extra\":{\"x\":1}}");
        PaymentGroupWithRelations group = client("o").paymentGroups().get("pg_1");
        assertInstanceOf(Map.class, group.getMetadata());
        Map<?, ?> metadata = (Map<?, ?>) group.getMetadata();
        assertEquals("s1", metadata.get("externalShiftId"));
        assertEquals(2L, metadata.get("count"));
        assertEquals(1.5, metadata.get("rate"));
        assertEquals(Arrays.asList("a", null), metadata.get("tags"));
        assertEquals(Map.of("ok", true), metadata.get("nested"));
        assertEquals(Map.of("x", 1L), group.getAdditionalData().get("extra"));
    }

    @Test
    void acceptsABaseUrlWithAPath() {
        handler = s -> Answer.json(200, "{\"items\":[],\"meta\":" + meta(1, 1) + "}");
        for (String base : List.of(baseUrl + "/api", baseUrl + "/api/")) {
            seen.clear();
            Tillor.builder().apiKey("k").organization("o").baseUrl(base).build().paymentGroups().page(q -> q.limit = 1);
            assertEquals("/api/orgs/o/payment-groups", seen.get(0).path());
            assertEquals("k", seen.get(0).header("x-api-key"));
        }
        assertThrows(TillorConfigurationException.class, () -> Tillor.builder().apiKey("k").baseUrl("not a url").build());
    }

    @Test
    void writesPlainJavaValuesInARequestBody() {
        handler = s -> Answer.json(200, "{\"id\":\"pg_1\"}");
        PaymentGroupsPostRequestBody body = new PaymentGroupsPostRequestBody();
        body.setName("Shift 1");
        var metadata = new eu.tillor.sdk.generated.orgs.item.paymentgroups.PaymentGroupsPostRequestBodyMetadata();
        metadata.getAdditionalData().put("externalShiftId", "s1");
        metadata.getAdditionalData().put("lines", List.of(Map.of("n", 1)));
        body.setMetadata(metadata);
        client("o").paymentGroups().create(body);
        assertTrue(seen.get(0).body().contains("\"externalShiftId\":\"s1\""), seen.get(0).body());
        assertTrue(seen.get(0).body().contains("\"lines\":[{\"n\":1}]"), seen.get(0).body());
    }

    @Test
    void readmeFilterExamplesRun() {
        handler = s -> Answer.json(200, "{\"items\":[],\"meta\":" + meta(1, 1) + "}");
        Tillor tillor = client("o");
        String shiftId = "s1";
        tillor.paymentGroups().page(q -> q.metadata = Map.of("externalShiftId", shiftId));
        tillor.invoices().page(q -> {
            q.paymentStatus = Filter.in(InvoicesResource.ListQuery.PaymentStatus.UNPAID, InvoicesResource.ListQuery.PaymentStatus.PARTIALLY_PAID);
            q.createdAt = Filter.range(OffsetDateTime.parse("2026-01-01T00:00:00Z"), null);
        });
        tillor.customers().page(q -> q.lastName = Filter.contains("peet").with("mode", "insensitive"));
        tillor.paymentGroups().page(q -> q.invoiceId = Filter.isNull());
        tillor.customers().page(q -> q.status = Filter.of(eu.tillor.sdk.resources.CustomersResource.ListQuery.Status.VIP));
        assertEquals(List.of(
                "metadata[externalShiftId]=s1",
                "paymentStatus[in][0]=UNPAID&paymentStatus[in][1]=PARTIALLY_PAID&createdAt[from]=2026-01-01T00%3A00%3A00Z",
                "lastName[contains]=peet&lastName[mode]=insensitive",
                "invoiceId=null",
                "status=VIP"), seen.stream().map(Seen::rawQuery).collect(Collectors.toList()));
    }
}
