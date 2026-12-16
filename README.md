# Tillor SDK for Java

The official client for the [Tillor API](https://docs.tillor.eu/ontwikkelaars), generated from
the public OpenAPI spec. Typed requests and responses, one exception type, auto-pagination,
retries and per-organization clients.

## Install

Maven:

```xml
<dependency>
  <groupId>eu.tillor</groupId>
  <artifactId>tillor-java</artifactId>
  <version>0.1.0</version>
</dependency>
```

Gradle: `implementation("eu.tillor:tillor-java:0.1.0")`. Java 17 or newer.

## Quick start

```java
Tillor tillor = Tillor.builder().apiKey(System.getenv("TILLOR_API_KEY")).organization("camping-de-wilg").build();
var page = tillor.customers().page(q -> { q.search = "Peeters"; q.limit = 25; });
```

`organization` takes the organization's id or its slug.

`baseUrl` is the API root, the part of the URL before `/orgs/...`. It defaults to
`https://api.tillor.eu`; `https://tillor.eu/api` works too. For any other host (staging, a local
server, a proxy) pass the whole root including its path, e.g. `Tillor.builder().baseUrl("https://tillor.test/api")`: the SDK adds nothing to it, so
`https://tillor.test` calls `https://tillor.test/orgs/...`. The one shortcut is the bare
`https://tillor.eu`, which gets the `/api` the site serves the API under. A trailing slash is ignored;
a query or fragment is refused.

## Organizations and credentials

Every organization-scoped call needs an organization: set a default on the client, or make a
scoped client. A call without one throws `TillorConfigurationException` before any request is sent.

```java
Tillor wilg = tillor.organization("camping-de-wilg");
var invoice = wilg.invoices().get("inv_123");
```

Scoped clients are immutable and share one connection pool. For an integration that acts for
many organizations with OAuth, give each its own token, or a callback the SDK calls per
organization (cached until it expires, called again once on a 401):

```java
Tillor tenant = tillor.organization(orgId, TillorCredentials.accessToken(tokenFor(orgId)));

Tillor platform = Tillor.builder()
    .credentials((organizationId, forceRefresh) -> tokens.get(organizationId, forceRefresh))
    .build();
```

## Pagination

```java
var first = tillor.customers().page(q -> q.status = Filter.of(CustomersResource.ListQuery.Status.VIP));
var second = first.nextPage();                  // null on the last page

for (var customer : tillor.customers().iterate(q -> q.search = "Peeters")) {
    System.out.println(customer.getId());
}
var ten = tillor.customers().iterate().stream().limit(10).toList();
```

## Filters

Every list and get call takes a lambda that fills its query object (`PaymentGroupsResource.ListQuery`,
...), whose fields are typed from the API spec. Fields that accept more than one shape take a
`Filter`; each field's Javadoc lists the shapes and its enum holds the values.

```java
import eu.tillor.sdk.Filter;
import eu.tillor.sdk.resources.InvoicesResource.ListQuery.PaymentStatus;

tillor.paymentGroups().page(q -> q.metadata = Map.of("externalShiftId", shiftId));
// ?metadata[externalShiftId]=...
tillor.invoices().page(q -> {
    q.paymentStatus = Filter.in(PaymentStatus.UNPAID, PaymentStatus.PARTIALLY_PAID);
    q.createdAt = Filter.range(OffsetDateTime.parse("2026-01-01T00:00:00Z"), null);
});
// ?paymentStatus[in][0]=UNPAID&paymentStatus[in][1]=PARTIALLY_PAID&createdAt[from]=2026-01-01T00%3A00%3A00Z
tillor.customers().page(q -> q.lastName = Filter.contains("peet").with("mode", "insensitive"));
tillor.paymentGroups().page(q -> q.invoiceId = Filter.isNull());   // ?invoiceId=null
```

A value the query string cannot carry (an empty filter list, a key with `[` or `]`, NaN, an object
the SDK does not know) throws `TillorConfigurationException` before the request; nothing is left out
silently. An empty `include` or `fields` list is left out, since it only asks for nothing extra; an
empty filter list throws, because leaving a filter out would widen the result.

Free-form JSON fields (`metadata`, `customFields`, ...) come back as plain Java values: a
`Map<String, Object>` for an object, `List<Object>` for an array, `String`, `Long` or `Double`,
`Boolean` and `null`. The same goes for unknown properties in `getAdditionalData()`.

## Errors

```java
try {
    tillor.paymentGroups().delete("pg_1");
} catch (TillorApiException e) {
    System.out.println(e.getStatusCode() + " " + e.getDomainCode() + " " + e.getTitle() + " " + e.getTraceId() + " " + e.getOrganizationId());
}
```

`getDomainCode()` names the specific error and stays stable across messages; `getField()` and
`getIssues()` describe a validation error; `getTraceId()` is what Tillor support asks for.
Network failures and timeouts throw `TillorConnectionException` (`isTimedOut()`), setup mistakes
`TillorConfigurationException`.

## Retries, timeouts and hooks

GET, HEAD, PUT and DELETE are retried on 429, 500, 502, 503, 504 and network errors, with
exponential backoff and full jitter; `Retry-After` is honoured up to 60 s. Defaults: 3 retries,
30 s per attempt. Set them with `Tillor.builder().retry(...)`, `.timeout(...)` and `.hooks(...)`,
or per call:

```java
tillor.payments().create(body, RequestOptions.builder().idempotencyKey(UUID.randomUUID().toString()).build());
```

> The Tillor API does not deduplicate on `Idempotency-Key` yet. Passing one makes the SDK retry a POST or PATCH, so a request that reached the server before the connection dropped can run twice. Only pass it where a duplicate is harmless.

An operation the API answers with a redirect (a document's PDF or download) follows it and returns
the file: `try (InputStream pdf = tillor.documents().getPdf(documentId)) { … }`. Credentials go only to the API's own host, never to the host a
redirect points at (signed download URLs). An operation whose redirect leads to a page meant for a browser (marked `x-tillor-sdk.redirect: "location"` in the spec) is not followed: it returns the URL the redirect points at, as a string. The SDK follows redirects
itself and turns OkHttp's own redirect following off, also on an `OkHttpClient` you pass in.

Building from source needs about 6 GB for the compiler: the generated client is large.

## How this SDK is made

Everything under `src/main/java/eu/tillor/sdk/generated/` and `src/main/java/eu/tillor/sdk/resources/` is generated; do not edit it by hand.

- `codegen/` holds the generator setup, identical in all four Tillor SDK repos: the pinned
  [Kiota](https://github.com/microsoft/kiota) version (1.39.0, checked by SHA-256), the spec
  check and the facade emitter for each language.
- `openapi/openapi.json` is the spec the code was generated from.
- `node codegen/generate.mjs --lang java` regenerates from https://tillor.eu/api/openapi.json
  (`--spec <file>` for a local copy). Node.js 20 or newer. The run stops with a list when the spec
  has a shape the generator cannot handle; that is fixed in the spec, never patched here.
- `.forgejo/workflows/sync.yml` keeps the SDK in step with the API on its own (see Releasing).

## Releasing

Releases are automatic; nobody tags by hand. `.forgejo/workflows/sync.yml` runs every hour (and on
demand) and compares https://tillor.eu/api/openapi.json with `openapi/openapi.json`. When the spec
changed it:

1. regenerates the code with the pinned Kiota (`node codegen/sync.mjs apply --lang java`);
2. bumps the version: while the SDK is 0.x, minor when [oasdiff](https://github.com/oasdiff/oasdiff)
   finds a breaking change and patch otherwise (`node codegen/version.mjs --lang java` prints it);
3. adds an entry to `CHANGELOG.md`;
4. builds and runs the tests, then commits `sync with API spec <hash>`, tags `vX.Y.Z` and pushes both;
5. signs the jar, sources and javadoc and uploads them to the Maven Central Portal, which publishes them once validation passes (`autoPublish`); the job waits until they are published.

A failing build or test leaves no commit and no tag. One sync runs at a time. A finished release gets
a Forgejo release on its tag; a tag without one (a publish that failed halfway) is published again
on the next run. A version in the repo that has no tag yet (the first release) is tagged and
published the same way. A change to the SDK's own code without a spec change does not release by
itself.

| Secret | What |
|---|---|
| `MAVEN_CENTRAL_USERNAME` | Central Portal user token, username part |
| `MAVEN_CENTRAL_PASSWORD` | Central Portal user token, password part |
| `GPG_PRIVATE_KEY` | ASCII-armored private key that signs the artifacts (public key on keys.openpgp.org) |
| `GPG_PASSPHRASE` | Its passphrase |

A secret that is missing or rejected fails the job in its first steps, before anything is committed, tagged or published.
