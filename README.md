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
var first = tillor.customers().page(q -> q.status = "ACTIVE");
var second = first.nextPage();                  // null on the last page

for (var customer : tillor.customers().iterate(q -> q.status = "ACTIVE")) {
    System.out.println(customer.getId());
}
var ten = tillor.customers().iterate().stream().limit(10).toList();
```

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

Credentials go only to the API's own host, never to the host a redirect points at (signed
download URLs).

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
- The nightly workflow `.forgejo/workflows/regen.yml` does the same, and when the SDK changed it
  bumps the minor version, builds, runs the smoke tests and opens a pull request from
  `regen/openapi`.

## Releasing

Releases are manual: push a tag `vX.Y.Z` on Forgejo that matches the version in the repo
(`node codegen/version.mjs --lang java` prints it). `.forgejo/workflows/release.yml` then
signs the jar, sources and javadoc and uploads them to the Maven Central Portal (`autoPublish` off). The owner presses Publish on central.sonatype.com.

| Secret | What |
|---|---|
| `MAVEN_CENTRAL_USERNAME` | Central Portal user token, username part |
| `MAVEN_CENTRAL_PASSWORD` | Central Portal user token, password part |
| `GPG_PRIVATE_KEY` | ASCII-armored private key that signs the artifacts (public key on keys.openpgp.org) |
| `GPG_PASSPHRASE` | Its passphrase |

The workflow fails with the name of the missing secret when one is not set.
