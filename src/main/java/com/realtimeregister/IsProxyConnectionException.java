package com.realtimeregister;

import java.io.IOException;

/**
 * No session with IsProxy, or no answer on it that can be read. No api error: IsProxy is no part of
 * the rest api, and this is no ApiException.
 */
public class IsProxyConnectionException extends IOException {
    private static final long serialVersionUID = 1L;

    public IsProxyConnectionException(String message) {
        super(message);
    }

    public IsProxyConnectionException(String message, Throwable cause) {
        super(message, cause);
    }
}
