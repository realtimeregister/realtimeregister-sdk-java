package com.realtimeregister;

/** Where a client sends its requests. {@link #OTE} is the test environment, with keys of its own. */
public final class ApiEnvironment {
    /** The api itself. */
    public static final ApiEnvironment PRODUCTION = new ApiEnvironment("https://api.yoursrs.com/v2");

    /** The test environment. */
    public static final ApiEnvironment OTE = new ApiEnvironment("https://api.yoursrs-ote.com/v2");

    private final String baseUrl;

    private ApiEnvironment(String baseUrl) {
        this.baseUrl = baseUrl;
    }

    /**
     * For tests that point the client at a local server.
     *
     * @param baseUrl the server's base url
     * @return an environment at that url
     */
    public static ApiEnvironment at(String baseUrl) {
        return new ApiEnvironment(baseUrl);
    }

    /** @return the environment's base url */
    public String baseUrl() {
        return baseUrl;
    }
}
