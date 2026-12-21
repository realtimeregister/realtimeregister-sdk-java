# com.realtimeregister:realtimeregister-java

The Java client of the [Realtime Register API](https://realtimeregister.com/docs/api/): domains,
contacts, DNS, SSL certificates, processes and the rest, as typed methods on one client.

- API version: 2.18.0

## Installation

Requires Java 17 or newer: the jar is built for Java 17 whichever JDK builds it. Its module
name is `com.realtimeregister`.

It depends on okhttp, gson and [JSpecify](https://jspecify.dev)'s annotations
(`org.jspecify:jspecify`), which say what can be null; see [Nullability](#nullability).

> **Beta.** This is a 0.x version: its surface can still change from one minor version to the
> next. Pin the minor: Maven takes exactly the version you write, so move to a new minor
> deliberately rather than through a version range.

From Maven Central:

```xml
<dependency>
  <groupId>com.realtimeregister</groupId>
  <artifactId>realtimeregister-java</artifactId>
  <version>0.1.0</version>
</dependency>
```

## Getting started

`RealtimeRegisterClient` is the one entry point, with a method per part of the api:
`client.domains()`, `client.contacts()`, `client.processes()`, ... Build it with the api key and
the customer it acts for. The key comes from the environment, never from code.

```java
import com.realtimeregister.ApiEnvironment;
import com.realtimeregister.RealtimeRegisterClient;
import com.realtimeregister.model.Domain;

RealtimeRegisterClient client = RealtimeRegisterClient.builder(System.getenv("RTR_API_KEY"))
        .customer(System.getenv("RTR_CUSTOMER"))
        .environment(ApiEnvironment.OTE) // the test environment; leave it out for production
        .build();

Domain domain = client.domains().getDomain("example.com");
System.out.println(domain.getDomainName() + " expires " + domain.getExpiryDate());
```

The builder also takes the deadlines (`readTimeout`, `commandTimeout`, `exportTimeout`,
`connectTimeout`, each a `Duration`), a `cache` for reference data and `configureHttp` for
the http client underneath; see below. The deadlines default to a minute for a read, five
minutes for a command, an hour for an export and ten seconds for the connection.
`commandTimeout` is how long a command (any non-GET) waits for the api's answer; okhttp's
own write timeout, for sending the request, stays at its default and is set through
`configureHttp`. A key holding a control character - a newline it was read from a file with,
say - is refused with an `IllegalArgumentException`
when the client is built, with a message that leaves the key out.

**One client, one customer.** The customer is client configuration, not an argument: the
operations under `/customers/{customer}/...` take none, and a command that carries a
customer in its body has the client's filled in when you leave it unset. To act for another
customer, build a second client.

Every error the api answers with, and every call it does not answer, is an `ApiException`,
which is unchecked, so it reaches you from an iterator, a
stream or a future as it is; see [Errors](#errors).

### Nullability

Both packages are `@NullMarked` with [JSpecify](https://jspecify.dev): a type is non-null
unless it says `@Nullable`. An optional property's getter is `@Nullable`, and so is a
required one the api declares nullable; so are an optional parameter, `getProcessId()`,
`getResult()` and `ApiException.getModel()`. Kotlin reads them as `String?` and `String`, and
a checker such as NullAway or IntelliJ's holds you to them. A required property of a model
you build yourself reads null until you set it.

## Listings

Every listing takes its query as one `ListingParams`, started from the listing's filter
class: `DomainFilter.params()` for `listDomains`. `ListingParams.none()` sends nothing and
leaves every default to the api.

```java
import com.realtimeregister.ListingParams;
import com.realtimeregister.model.Domain;
import com.realtimeregister.model.DomainFilter;
import com.realtimeregister.model.DomainOrder;
import com.realtimeregister.model.DomainsList;
import java.util.List;

// one page
DomainsList page = client.domains().listDomains(DomainFilter.params()
        .filter(DomainFilter.tld.eq("com"))
        .order(DomainOrder.expiryDate)
        .limit(10)
        .build());

// how many a listing matches, without reading any
long matching = client.domains().countDomains(List.of(DomainFilter.tld.eq("com")));

// every entity, page after page, each page requested when the one before is used up
for (Domain each : client.domains().listDomainsAll(DomainFilter.params().limit(100).build())) {
    System.out.println(each.getDomainName());
}

// or the pages themselves: only the first asks the api for the total
for (DomainsList each : client.domains().listDomainsPages(ListingParams.none())) {
    System.out.println(each.getEntities().size() + " of " + each.getPagination().getTotal());
}
```

Each listing also has `listDomainsWithHttpInfo` (the status and the headers with the page)
and `listDomainsAsync` (a `CompletableFuture`).

**Paging is not a snapshot.** The page and entity iterators send one request per page, so a
record created, deleted or moved while you walk can come back twice or not at all. When the
result has to be complete, take the export instead: one request, read as it arrives.

## Selecting fields and exporting

A `fields` selection asks the api for some properties only. A selection answers with its own
type, `SparseDomain` beside `Domain`, in which every property may be absent and reads null;
the full models keep the guarantees the api gives. Each entity has a class of the names it
can select, `DomainFields`.

An export is one request for every matching record, read as it arrives and never held
whole. It always names its fields: a row is a selection, never the whole model.
`exportDomains` hands the rows over as a `Stream<SparseDomain>`, which holds its connection
until it is closed, so open it in a try-with-resources. `exportDomainsTo` copies the answer
into an `OutputStream` as the api sent it - for a file or a pipe - and returns how many bytes
it wrote.

```java
import com.realtimeregister.ExportParams;
import com.realtimeregister.Filter;
import com.realtimeregister.model.DomainFields;
import com.realtimeregister.model.DomainFilter;
import com.realtimeregister.model.SparseDomain;
import com.realtimeregister.model.SparseDomainsList;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.stream.Stream;

List<Filter.Selected<DomainFields>> fields = List.of(DomainFields.domainName, DomainFields.expiryDate);
SparseDomain sparse = client.domains().getDomainSparse("example.com", fields);
SparseDomainsList sparsePage = client.domains().listDomainsSparse(fields, DomainFilter.params().limit(10).build());

ExportParams<DomainFilter> dotCom = DomainFilter.exportParams().filter(DomainFilter.tld.eq("com")).build();
try (Stream<SparseDomain> rows = client.domains().exportDomains(fields, dotCom)) {
    rows.forEach(row -> System.out.println(row.getDomainName() + " " + row.getExpiryDate()));
}

try (OutputStream file = Files.newOutputStream(Path.of("domains.json"))) {
    long written = client.domains().exportDomainsTo(file, fields, ExportParams.none());
}
```

## Commands

A command sends only what you set: a property left unset stays off the wire, one with a
default in the api too (the api applies it; the getter's documentation names it).

A command that starts a process returns a `ProcessResponse`: the answer as `getResult()`,
the process id as `getProcessId()` (null when the api sent none), and `isAsync()`, true when
the api only accepted the command and a notification follows. `cancelProcess` and
`retrieveDnsZone` answer without a body or a process id, so theirs has a null `getResult()`
and `getProcessId()`, and `isAsync()` tells whether the api only accepted the command.

```java
import com.realtimeregister.ProcessResponse;
import com.realtimeregister.model.CreateDomainCommand;
import com.realtimeregister.model.CreateDomainResponse;

CreateDomainCommand command = new CreateDomainCommand()
        .registrant("mycontact")
        .period(12);
ProcessResponse<CreateDomainResponse> created = client.domains().createDomain("example.com", command);
if (created.isAsync()) {
    System.out.println("accepted as process " + created.getProcessId());
} else {
    System.out.println("expires " + created.getResult().getExpiryDate());
}
```

Every operation also has an `*Async` form that returns a `CompletableFuture` of the same
answer, and a `*WithHttpInfo` form that returns an `ApiResponse` with the status and the
headers. What the client builds on an operation - `*Sparse`, `*AsQuote`, `*Cached`, `count*`,
`*Pages`, `*All`, `export*` - has no `*Async` form, and of those only `*Sparse` and `*AsQuote`
have a `*WithHttpInfo` form.

```java
import java.util.concurrent.CompletableFuture;

CompletableFuture<ProcessResponse<CreateDomainResponse>> pending =
        client.domains().createDomainAsync("example.org", command);
pending.thenAccept(answer -> System.out.println("process " + answer.getProcessId()));
```

**Bytes are bytes.** The api carries binary content base64 encoded; this client hands it to
you as `byte[]`. `downloadCertificate` returns the certificate
itself, decoded, in the `CertificateFormat` you ask for: a zip archive for `ZIP`, PEM text for
`CRT`, `CSR`, `PKCS7`, `CA_BUNDLE` and `FULLCHAIN`, a json array for `CA`.

```java
import com.realtimeregister.model.CertificateFormat;
import java.nio.file.Files;
import java.nio.file.Path;

byte[] zip = client.ssl().downloadCertificate(5002000549L, CertificateFormat.ZIP);
Files.write(Path.of("certificate.zip"), zip);
```

## Consenting to a charge

Some charges need explicit consent, such as a premium domain or a registrant change:
without it the api refuses the command with a `BillableAcknowledgmentNeededException`. You
consent by sending a quote's lines back as the command's `billables`. The quote comes from
the command's `*AsQuote` form, which prices the command without running it, or from the
error. `RealtimeRegisterClient.commandBillables` turns a quote into billables: it keeps the
product, action and quantity of each line, as the api refuses anything else, and leaves out
a line whose action this client does not know.

```java
import com.realtimeregister.ApiException.BillableAcknowledgmentNeededException;
import com.realtimeregister.model.Quote;
import com.realtimeregister.model.UpdateDomainCommand;

// from a quote, before the command
Quote quote = client.domains().createDomainAsQuote("example.com", command).getQuote();
command.setBillables(RealtimeRegisterClient.commandBillables(quote));
client.domains().createDomain("example.com", command);

// or from the error, sending the same command again
UpdateDomainCommand update = new UpdateDomainCommand().registrant("newcontact");
try {
    client.domains().updateDomain("example.com", update);
} catch (BillableAcknowledgmentNeededException error) {
    update.setBillables(RealtimeRegisterClient.commandBillables(error.getModel().getQuote()));
    client.domains().updateDomain("example.com", update);
}
```

## Filtering

A listing's filter is a list of conditions, each sent as one query parameter in the order
given, so the same field can carry two conditions, which the api combines with AND. Each
listing has a filter class (`DomainFilter` for `listDomains`, `ContactFilter` for
`listContacts`, ...) with a typed handle per field and a method per operator its type
allows, and an order class (`DomainOrder`). They fit their own listing only: the compiler
refuses a `ContactFilter` condition on `listDomains`.

```java
import com.realtimeregister.model.DomainFilter;
import com.realtimeregister.model.DomainOrder;
import com.realtimeregister.model.DomainStatus;
import com.realtimeregister.model.DomainsList;
import java.time.OffsetDateTime;

// domainName:not_like=a%&domainName:not_like=b%&status:in=OK,CLIENT_HOLD&expiryDate:lt=2026-01-01T00:00:00Z
DomainsList filtered = client.domains().listDomains(DomainFilter.params()
        .filter(DomainFilter.domainName.notLike("a%"),
                DomainFilter.domainName.notLike("b%"),
                DomainFilter.status.isIn(DomainStatus.OK, DomainStatus.CLIENT_HOLD),
                DomainFilter.expiryDate.lt(OffsetDateTime.parse("2026-01-01T01:00:00+01:00")))
        // a field the class does not have, or a name only known as text
        .filter(DomainFilter.field("customField").eq("x"))
        .order(DomainOrder.expiryDateDesc, DomainOrder.fromText("-customField"))
        .build());
```

`filter(...)` and `order(...)` append. A name only known as text goes through
`DomainFilter.field(name)`, `DomainOrder.fromText(name)` (a leading `-` sorts descending) and
`DomainFields.fromText(name)`. `NotificationFields` holds what every notification has, not the
fields of its subtypes.

The handle formats the value: a number in decimal, a boolean as `true`/`false`, an enum as
the api spells it, an `OffsetDateTime` in UTC with a `Z`, to the second, with milliseconds
only when there are any. The operators per kind of field:

| handle | methods |
| --- | --- |
| `Filter.TextField` (and a filter class's `field(name)`) | `eq ne like notLike gt lt gte lte isIn notIn isNull notNull` |
| `Filter.NumberField<T>` | `eq ne gt lt gte lte isIn notIn isNull notNull` |
| `Filter.TimeField` | `eq gt lt gte lte isNull notNull` |
| `Filter.BooleanField` | `eq ne isNull notNull` |
| `Filter.EnumField<E>` | `eq ne like notLike isIn notIn isNull notNull` (`like`/`notLike` take a pattern string) |

`eq` sends `field=value`, every other operator `field:operator=value`; `isIn`/`notIn` send
their values as one comma-separated value, and `isNull`/`notNull` send `true`. A condition
the api would misread is refused with an `IllegalArgumentException` when it is built, before
anything is sent: a field name that is not ASCII letters, an empty `isIn`/`notIn`, one of
their values containing a comma (the api splits on commas), or a null value.

## Errors

An error the api sends throws as its type, on any status: `ObjectExistsException`,
`ValidationException`, `ProviderUnavailableException`, ... - each nested in `ApiException`
and extending it, with the type's own details on `getModel()`. A type this client does not
know yet is the plain `ApiException`, whose `getModel()` is the `SrsError` with its type and
message. Every `ApiException` carries the failed process's `getProcessId()` too (null when
the api failed before it started one).

When nothing answered - the connection failed, or a deadline passed - the call throws an
`ApiException.TransportException`, whose `getCode()` is 0 and whose cause is the
`IOException`.

A call the client refuses before anything is sent - a required argument left null, an
`UNRECOGNIZED` enum value, an empty `fields` selection - throws an
`IllegalArgumentException`, not an `ApiException`.

```java
import com.realtimeregister.ApiException;
import com.realtimeregister.ApiException.ObjectExistsException;
import com.realtimeregister.model.ObjectExists;

try {
    client.domains().createDomain("example.com", command);
} catch (ObjectExistsException error) {
    ObjectExists exists = error.getModel();
    System.out.println("already there: " + exists.getIdentifier());
} catch (ApiException.TransportException error) {
    System.out.println("no answer: " + error.getCause());
} catch (ApiException error) {
    System.out.println(error.getMessage() + ", process " + error.getProcessId());
}
```

A value this client does not know yet - an enum value the api added later - reads as the
enum's `UNRECOGNIZED` member instead of failing the answer. It is something to read, not to
send: a request that carries `UNRECOGNIZED` is refused before it is sent.

## Untyped values

A process reads as the type its `commandType` maps to - a `CreateDomainProcess`, whose
`getCommand()` is the `CreateDomainCommand` that started it - and a notification as the type
its `eventType` maps to, with a typed `getPayload()`. A type this client does not know yet
reads as the base, `ProcessInfo` or `Notification`. The body of a notification delivered
to your webhook reads the same way with `Notification.fromJson(body)`, the one json entry
point the client has: the rest of its json plumbing is internal. A process that failed after
the api accepted its command has its error in `getError()`, read as the type its `type` maps
to - an `ObjectExists`, the details an `ObjectExistsException` carries - or the base for a
type added later.

A few values the api leaves untyped - the `infoProcess` answer, and the command of a process
of a type this client does not know - are `Object`: a json object is a `Map<String, Object>`,
a list a `List<Object>`, and a number a `Long` when it is integral and a `Double` otherwise.

```java
import com.realtimeregister.model.CreateDomainProcess;
import com.realtimeregister.model.ObjectExists;
import com.realtimeregister.model.ProcessInfo;
import java.util.Map;

ProcessInfo process = client.processes().getProcess(5002134197L);
if (process instanceof CreateDomainProcess createProcess) {
    System.out.println(createProcess.getCommand().getRegistrant());
} else if (process.getCommand() instanceof Map<?, ?> fields) {
    System.out.println(fields.get("period"));
}
if (process.getError() instanceof ObjectExists exists) {
    System.out.println(exists.getIdentifier());
}
```

## When a command's answer is lost

A command (POST, PUT, PATCH, DELETE) is sent once. If its answer is lost - the connection
fails, or the deadline passes, after the request went out - the call throws an
`ApiException.TransportException` and the client does not send it again: the api may
already have acted on it, and a second `createDomain` or `renewDomain` is a second charge. To
find out, list the processes for that object created since just before the call, and
continue from the process found - or send the command again if there is none:

```java
import com.realtimeregister.ApiException;
import com.realtimeregister.model.ProcessFilter;
import com.realtimeregister.model.ProcessesList;
import java.time.OffsetDateTime;

// a minute early, so a clock that runs ahead of the api's does not hide the process
OffsetDateTime sentAt = OffsetDateTime.now().minusMinutes(1);
try {
    client.domains().createDomain("example.com", command);
} catch (ApiException.TransportException lost) {
    ProcessesList found = client.processes().listProcesses(ProcessFilter.params()
            .filter(ProcessFilter.type.eq("domain"),
                    ProcessFilter.identifier.eq("example.com"),
                    ProcessFilter.action.eq("create"),
                    ProcessFilter.createdDate.gte(sentAt))
            .build());
    if (found.getEntities().isEmpty()) {
        System.out.println("never ran: send it again");
    } else {
        System.out.println("running as process " + found.getEntities().get(0).getId());
    }
}
```

A read (GET) may be sent again when its connection fails; a command never is.

## When the api is busy

The api runs only so many of a customer's commands at the same time. When that many are
running and the short queue that waits for one of them to finish is full too, it turns the
next command away with `429 Too Many Requests`, before running it. The call throws
`ApiException.TooManyRequestsException`: nothing was done and no process was started
(`getProcessId()` is null), so the same call is safe to send again once one of the
customer's running commands has finished. The client neither waits nor sends a request
again on its own, for a read either.

```java
try {
    client.domains().createDomain("example.com", command);
} catch (ApiException.TooManyRequestsException busy) {
    System.out.println("busy: send it again once a running command has finished");
}
```

## Logging, a proxy or a test double

`configureHttp` hands you the builder of the http client (okhttp) before the client is built:
add an interceptor for a logger or a test double, or set a proxy. The client does not read
`HTTPS_PROXY` or `NO_PROXY`: okhttp asks java's `ProxySelector`, which follows the
`https.proxyHost` and `http.nonProxyHosts` system properties. The client's own interceptor
runs after yours and has the last word on the deadline, and a command still goes out on a
client that does not retry. The request an interceptor sees holds the api key. `debug(true)`
logs every request and answer, with the api key left out.

```java
import java.net.InetSocketAddress;
import java.net.Proxy;

RealtimeRegisterClient proxied = RealtimeRegisterClient.builder(System.getenv("RTR_API_KEY"))
        .customer(System.getenv("RTR_CUSTOMER"))
        .configureHttp(http -> http
                .proxy(new Proxy(Proxy.Type.HTTP, new InetSocketAddress("proxy.internal", 3128)))
                .addInterceptor(chain -> {
                    okhttp3.Response response = chain.proceed(chain.request());
                    System.out.println(chain.request().url() + " " + response.code());
                    return response;
                }))
        .build();
```

## Caching reference data

Reference data that seldom changes - TLD metadata, brand locales, countries, providers,
registry accounts, price lists, SSL products, validation categories - has a `*Cached` form
that answers from a cache for as long as the api says the data holds (a day for most, half
an hour for provider downtime windows). The plain form always asks the api.

```java
import com.realtimeregister.CacheProvider;
import com.realtimeregister.model.TldInfo;

TldInfo info = client.providers().infoTldCached("com");
info = client.providers().infoTldCached("com"); // answered from the cache, no request
```

Each client has its own cache, in memory unless you give it another one: anything that
implements `CacheProvider` (`get(key)` and `put(key, value, ttl)` over strings), such as a
shared redis, through the builder's `cache(...)`. `CacheProvider.inMemory()` is the default;
give two clients the same one to share it. The key starts with the api's address and the
client's customer, so a shared store keeps one environment's and one customer's answers
apart. The customer is an identifier, not a secret: that separates tenants in a store you
control, and is no boundary against someone who can read the store. The stored value is the
answer's model written back as json, so changing a returned model does not change the cache.

```java
CacheProvider shared = CacheProvider.inMemory();
RealtimeRegisterClient cached = RealtimeRegisterClient.builder(System.getenv("RTR_API_KEY"))
        .customer(System.getenv("RTR_CUSTOMER"))
        .cache(shared)
        .build();
```

## IsProxy

The [IsProxy interface](https://realtimeregister.com/docs/api/isproxy/) is the fastest way to
check many domain names. It is a protocol of its own on a host of its own, so it has a client
of its own. A session stays open between calls, because opening one is what costs the time:
end it with `close()`, or with a try-with-resources block. An `IsProxy` can be shared between
threads.

```java
import com.realtimeregister.IsProxy;
import com.realtimeregister.IsProxyDomain;
import java.util.List;

try (IsProxy isProxy = new IsProxy("is.yoursrs.com", System.getenv("RTR_API_KEY"))) {
    IsProxyDomain result = isProxy.check("example", "com");
    System.out.println(result.getDomain() + (result.isAvailable() ? " is available" : " is not available"));

    // these go out together, and the api answers them side by side
    isProxy.enable("premium");
    for (IsProxyDomain each : isProxy.checkMany("example", List.of("nl", "com", "net", "org"))) {
        System.out.println(each.getDomain() + " " + each.getStatus() + " " + each.getExtras().getOrDefault("price", ""));
    }
}
```

Every session is encrypted: `STARTTLS`, a certificate verified against the host, and only
then the key. A server that refuses, no session, an answer that cannot be read and a wait
past the read deadline: each throws an `IsProxyConnectionException`, an `IOException`. A
status this client does not know yet is kept as `getStatus()` gives it. The `reason`
function adds why a name is invalid to `getExtras()`, where the api gives one. The test
environment is `is.yoursrs-ote.com`.

## Source

This client is generated from the API description, and published from
<https://github.com/realtimeregister/realtimeregister-sdk-java>: report issues there.
