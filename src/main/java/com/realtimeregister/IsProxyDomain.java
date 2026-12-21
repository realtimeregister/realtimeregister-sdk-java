package com.realtimeregister;

import java.util.Collections;
import java.util.Map;

/** What IsProxy answers for one domain name. */
public final class IsProxyDomain {
    public static final String STATUS_ERROR = "error";
    public static final String STATUS_AVAILABLE = "available";
    public static final String STATUS_NOT_AVAILABLE = "not available";
    public static final String STATUS_INVALID_DOMAIN = "invalid domain";

    private final String domain;
    private final String status;
    private final Map<String, String> extras;

    /** @param extras what a function added: type, price and currency with premium, reason with reason */
    public IsProxyDomain(String domain, String status, Map<String, String> extras) {
        this.domain = domain;
        this.status = status;
        this.extras = Collections.unmodifiableMap(extras);
    }

    public String getDomain() {
        return domain;
    }

    public String getStatus() {
        return status;
    }

    public Map<String, String> getExtras() {
        return extras;
    }

    public boolean isAvailable() {
        return STATUS_AVAILABLE.equals(status);
    }

    public boolean isNotAvailable() {
        return STATUS_NOT_AVAILABLE.equals(status);
    }

    public boolean isInvalid() {
        return STATUS_INVALID_DOMAIN.equals(status);
    }

    public boolean isError() {
        return STATUS_ERROR.equals(status);
    }
}
