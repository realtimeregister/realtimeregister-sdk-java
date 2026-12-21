package com.realtimeregister;

import java.time.Duration;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.function.Consumer;
import org.jspecify.annotations.Nullable;

/**
 * The Realtime Register api: one accessor per group of operations, each built once and shared.
 *
 * <pre>{@code
 * RealtimeRegisterClient client = RealtimeRegisterClient.builder(System.getenv("RTR_API_KEY"))
 *         .customer("widgets")
 *         .build();
 * Domain domain = client.domains().getDomain("example.com");
 * }</pre>
 *
 * <p>A client talks to production unless it is built for {@link ApiEnvironment#OTE}, the test
 * environment, which has keys of its own. It sends the key as the
 * {@code Authorization: ApiKey <key>} header; the key is the caller's to supply, never
 * baked in. A client is safe to share between threads.
 */
public final class RealtimeRegisterClient {
    private final AcmeApi acme;
    private final BrandsApi brands;
    private final ContactsApi contacts;
    private final DnsApi dns;
    private final DomainsApi domains;
    private final FinancialApi financial;
    private final HostsApi hosts;
    private final NotificationsApi notifications;
    private final ProcessesApi processes;
    private final ProvidersApi providers;
    private final SitelockApi sitelock;
    private final SslApi ssl;

    /**
     * The deadline for a read - any GET that is not an export. One minute.
     *
     * <p>okhttp's read timeout is an idle deadline between bytes, not a ceiling on the
     * whole transfer, so a response that is still arriving is never interrupted.
     */
    public static final Duration DEFAULT_READ_TIMEOUT = Duration.ofMinutes(1);

    /**
     * The deadline for a command - POST, PUT, PATCH, DELETE - waiting for the api's answer.
     * Five minutes, because a command can be doing real work at a registry rather than just
     * answering.
     */
    public static final Duration DEFAULT_COMMAND_TIMEOUT = Duration.ofMinutes(5);

    /**
     * The deadline for a streamed export. One hour: an export is every matching record in
     * one response, and how long that takes is the size of the estate, not a sign of
     * trouble.
     */
    public static final Duration DEFAULT_EXPORT_TIMEOUT = Duration.ofHours(1);

    /** How long to wait for the connection itself. Ten seconds. */
    public static final Duration DEFAULT_CONNECT_TIMEOUT = Duration.ofSeconds(10);

    private final ApiEnvironment environment;

    private RealtimeRegisterClient(Builder settings) {
        // refused before anything is built; every request checks its headers again where
        // it is built
        if (settings.apiKey == null || settings.apiKey.isEmpty()) {
            throw new IllegalArgumentException("an api key is required");
        }
        Extras.checkApiKey(settings.apiKey);
        this.environment = settings.environment;
        final Duration readTimeout = settings.readTimeout;
        final Duration commandTimeout = settings.commandTimeout;
        final Duration exportTimeout = settings.exportTimeout;
        // OkHttp keeps an idle dispatcher thread for a minute, and the program alive with it:
        // one that used an async call would end that long after its answer
        okhttp3.OkHttpClient.Builder builder = new okhttp3.OkHttpClient.Builder()
                .dispatcher(new okhttp3.Dispatcher(new java.util.concurrent.ThreadPoolExecutor(
                        0, Integer.MAX_VALUE, 2, java.util.concurrent.TimeUnit.SECONDS,
                        new java.util.concurrent.SynchronousQueue<>())))
                .connectTimeout(settings.connectTimeout)
                .readTimeout(readTimeout);
        settings.http.accept(builder);
        // The deadline is chosen per call: a command by its method, an export by the tag its
        // request carries. Added after the caller's interceptors, so it runs after them and
        // has the last word.
        builder.addInterceptor(chain -> {
            okhttp3.Request request = chain.request();
            Duration deadline = readTimeout;
            if (!"GET".equalsIgnoreCase(request.method())) {
                deadline = commandTimeout;
            } else if (request.tag(ApiClient.Export.class) != null) {
                deadline = exportTimeout;
            }
            return chain.withReadTimeout((int) deadline.toMillis(), java.util.concurrent.TimeUnit.MILLISECONDS)
                    .proceed(request);
        });
        if (settings.debug) {
            okhttp3.logging.HttpLoggingInterceptor logging = new okhttp3.logging.HttpLoggingInterceptor();
            logging.setLevel(okhttp3.logging.HttpLoggingInterceptor.Level.BODY);
            // logging a body reads all of it into memory first, and an export is streamed so
            // that it never is: its headers are logged, its rows are not
            okhttp3.logging.HttpLoggingInterceptor exports = new okhttp3.logging.HttpLoggingInterceptor();
            exports.setLevel(okhttp3.logging.HttpLoggingInterceptor.Level.HEADERS);
            // debug output ends up in logs, CI output and support tickets; the api key must not
            logging.redactHeader("Authorization");
            exports.redactHeader("Authorization");
            builder.addInterceptor(chain -> ("true".equals(chain.request().url().queryParameter("export")) ? exports : logging).intercept(chain));
        }
        // every path this client builds starts with a slash of its own, so one on the end of
        // the url would send the request to `//domains`, which an api answers 404.
        // The customer a third of this api is scoped to is client-level configuration, not a
        // per-call argument: a client speaks for one customer.
        ApiClient client = new ApiClient(builder.build(), settings.environment.baseUrl().replaceAll("/+$", ""),
                settings.apiKey, settings.customer, settings.cache != null ? settings.cache : CacheProvider.inMemory());
        acme = new AcmeApi(client);
        brands = new BrandsApi(client);
        contacts = new ContactsApi(client);
        dns = new DnsApi(client);
        domains = new DomainsApi(client);
        financial = new FinancialApi(client);
        hosts = new HostsApi(client);
        notifications = new NotificationsApi(client);
        processes = new ProcessesApi(client);
        providers = new ProvidersApi(client);
        sitelock = new SitelockApi(client);
        ssl = new SslApi(client);
    }

    /**
     * Starts a client for one api key; {@link Builder#build()} makes it.
     *
     * @param apiKey the api key, as the api issued it
     * @return a builder with every other setting at its default
     */
    public static Builder builder(String apiKey) {
        return new Builder(apiKey);
    }

    /**
     * The Acme operations.
     *
     * @return the Acme operations, the same instance on every call
     */
    public AcmeApi acme() {
        return acme;
    }

    /**
     * The Brands operations.
     *
     * @return the Brands operations, the same instance on every call
     */
    public BrandsApi brands() {
        return brands;
    }

    /**
     * The Contacts operations.
     *
     * @return the Contacts operations, the same instance on every call
     */
    public ContactsApi contacts() {
        return contacts;
    }

    /**
     * The Dns operations.
     *
     * @return the Dns operations, the same instance on every call
     */
    public DnsApi dns() {
        return dns;
    }

    /**
     * The Domains operations.
     *
     * @return the Domains operations, the same instance on every call
     */
    public DomainsApi domains() {
        return domains;
    }

    /**
     * The Financial operations.
     *
     * @return the Financial operations, the same instance on every call
     */
    public FinancialApi financial() {
        return financial;
    }

    /**
     * The Hosts operations.
     *
     * @return the Hosts operations, the same instance on every call
     */
    public HostsApi hosts() {
        return hosts;
    }

    /**
     * The Notifications operations.
     *
     * @return the Notifications operations, the same instance on every call
     */
    public NotificationsApi notifications() {
        return notifications;
    }

    /**
     * The Processes operations.
     *
     * @return the Processes operations, the same instance on every call
     */
    public ProcessesApi processes() {
        return processes;
    }

    /**
     * The Providers operations.
     *
     * @return the Providers operations, the same instance on every call
     */
    public ProvidersApi providers() {
        return providers;
    }

    /**
     * The Sitelock operations.
     *
     * @return the Sitelock operations, the same instance on every call
     */
    public SitelockApi sitelock() {
        return sitelock;
    }

    /**
     * The Ssl operations.
     *
     * @return the Ssl operations, the same instance on every call
     */
    public SslApi ssl() {
        return ssl;
    }

    /**
     * Where this client sends its requests.
     *
     * @return the environment it was built for
     */
    public ApiEnvironment environment() {
        return environment;
    }

    /**
     * A quote's lines as a command's {@code billables}, in the quote's order, to consent to
     * its charges. Only product, action and quantity: the api refuses a command's billable
     * with anything else. A line whose action this client does not know cannot be sent back
     * and is left out; the api then asks again, it never charges more.
     *
     * <pre>{@code
     * command.setBillables(RealtimeRegisterClient.commandBillables(quote));
     * }</pre>
     *
     * @param quote the quote the api answered, from a {@code *AsQuote} call or a
     *     {@code BillableAcknowledgmentNeededException}
     * @return the lines to send with the command
     */
    public static Set<com.realtimeregister.model.CommandBillable> commandBillables(com.realtimeregister.model.Quote quote) {
        Set<com.realtimeregister.model.CommandBillable> billables = new LinkedHashSet<>();
        if (quote.getBillables() == null) {
            return billables;
        }
        for (com.realtimeregister.model.QuoteBillable line : quote.getBillables()) {
            if (line.getAction() != com.realtimeregister.model.BillableAction.UNRECOGNIZED) {
                billables.add(new com.realtimeregister.model.CommandBillable()
                        .product(line.getProduct()).action(line.getAction()).quantity(line.getQuantity()));
            }
        }
        return billables;
    }

    /** The settings of a {@link RealtimeRegisterClient}; every one but the key has a default. */
    public static final class Builder {
        private final String apiKey;
        private @Nullable String customer;
        private ApiEnvironment environment = ApiEnvironment.PRODUCTION;
        private Duration readTimeout = DEFAULT_READ_TIMEOUT;
        private Duration commandTimeout = DEFAULT_COMMAND_TIMEOUT;
        private Duration exportTimeout = DEFAULT_EXPORT_TIMEOUT;
        private Duration connectTimeout = DEFAULT_CONNECT_TIMEOUT;
        private Consumer<okhttp3.OkHttpClient.Builder> http = builder -> { };
        private @Nullable CacheProvider cache;
        private boolean debug;

        private Builder(String apiKey) {
            this.apiKey = apiKey;
        }

        /**
         * The customer handle the client speaks for: the operations scoped to a customer
         * fill it in themselves. Without one, those operations refuse to send; null leaves
         * it unset.
         *
         * @param customer the customer handle, or null for none
         * @return this builder
         */
        public Builder customer(@Nullable String customer) {
            this.customer = customer;
            return this;
        }

        /**
         * Where the client sends its requests: {@link ApiEnvironment#PRODUCTION}, the default,
         * or {@link ApiEnvironment#OTE}.
         *
         * @param environment the environment
         * @return this builder
         */
        public Builder environment(ApiEnvironment environment) {
            this.environment = java.util.Objects.requireNonNull(environment, "environment");
            return this;
        }

        /**
         * The deadline for a GET that is not an export; {@link #DEFAULT_READ_TIMEOUT} unless set.
         *
         * @param timeout the longest wait between two bytes of the answer
         * @return this builder
         * @throws IllegalArgumentException when the deadline is negative or longer than about 24.8 days
         */
        public Builder readTimeout(Duration timeout) {
            this.readTimeout = deadline(timeout);
            return this;
        }

        /**
         * The deadline for a command - any POST, PUT, PATCH or DELETE - waiting for the api's
         * answer, applied as okhttp's read timeout for that call;
         * {@link #DEFAULT_COMMAND_TIMEOUT} unless set.
         *
         * <p>okhttp's own write timeout, for sending the request, stays at its default and can
         * be set through {@link #configureHttp(Consumer)}.
         *
         * @param timeout the longest wait between two bytes of the answer
         * @return this builder
         * @throws IllegalArgumentException when the deadline is negative or longer than about 24.8 days
         */
        public Builder commandTimeout(Duration timeout) {
            this.commandTimeout = deadline(timeout);
            return this;
        }

        /**
         * The deadline for a streamed export; {@link #DEFAULT_EXPORT_TIMEOUT} unless set.
         *
         * @param timeout the longest wait between two bytes of the answer
         * @return this builder
         * @throws IllegalArgumentException when the deadline is negative or longer than about 24.8 days
         */
        public Builder exportTimeout(Duration timeout) {
            this.exportTimeout = deadline(timeout);
            return this;
        }

        /**
         * How long to wait for the connection; {@link #DEFAULT_CONNECT_TIMEOUT} unless set.
         *
         * @param timeout the longest wait for a connection
         * @return this builder
         * @throws IllegalArgumentException when the deadline is negative or longer than about 24.8 days
         */
        public Builder connectTimeout(Duration timeout) {
            this.connectTimeout = deadline(timeout);
            return this;
        }

        /**
         * Adds to the okhttp client the requests go out on: an interceptor for logging or a
         * test double, a proxy, a connection pool. The deadlines above are applied after it
         * and win, and a command still goes out on a connection of its own that is never
         * retried.
         *
         * @param customizer receives the okhttp builder before the client is built
         * @return this builder
         */
        public Builder configureHttp(Consumer<okhttp3.OkHttpClient.Builder> customizer) {
            this.http = java.util.Objects.requireNonNull(customizer, "customizer");
            return this;
        }

        /**
         * Where the {@code *Cached} methods keep their answers. Unless set, the client has a
         * store of its own in memory ({@link CacheProvider#inMemory()}).
         *
         * @param cache the store, shared by as many clients as you like
         * @return this builder
         */
        public Builder cache(CacheProvider cache) {
            this.cache = java.util.Objects.requireNonNull(cache, "cache");
            return this;
        }

        /**
         * Logs every request and answer, headers and bodies, through
         * {@code java.util.logging}. The api key is left out.
         *
         * @param debug whether to log
         * @return this builder
         */
        public Builder debug(boolean debug) {
            this.debug = debug;
            return this;
        }

        /**
         * A deadline okhttp can hold: zero, for none, up to {@link Integer#MAX_VALUE}
         * milliseconds (about 24.8 days), which is what okhttp counts a deadline in.
         */
        private static Duration deadline(Duration timeout) {
            java.util.Objects.requireNonNull(timeout, "timeout");
            if (timeout.isNegative() || timeout.compareTo(Duration.ofMillis(Integer.MAX_VALUE)) > 0) {
                throw new IllegalArgumentException("a deadline is zero, for none, up to " + Integer.MAX_VALUE
                        + " milliseconds (about 24.8 days), got " + timeout);
            }
            return timeout;
        }

        /**
         * Builds the client.
         *
         * @return the client
         * @throws IllegalArgumentException when the api key is missing or holds a control
         *     character, such as the newline a key read from a file keeps
         */
        public RealtimeRegisterClient build() {
            return new RealtimeRegisterClient(this);
        }
    }
}
