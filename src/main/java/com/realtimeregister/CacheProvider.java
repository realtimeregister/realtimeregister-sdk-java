package com.realtimeregister;

import java.time.Duration;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.jspecify.annotations.Nullable;

/**
 * Where a client's {@code *Cached} methods keep their answers: strings in, strings out. Each
 * client has one of its own, in memory, unless it is built with another:
 *
 * <pre>{@code
 * RealtimeRegisterClient client = RealtimeRegisterClient.builder(apiKey)
 *         .cache(new RedisCache(redis))
 *         .build();
 * }</pre>
 *
 * <p>Keys start with the api's base url and the client's customer handle, so one store can
 * serve several clients and keep their answers apart. The customer handle is an
 * identifier, not a secret: it keeps tenants apart in a store you control, it does not
 * protect one from a party who can read that store.
 */
public interface CacheProvider {

    /**
     * The value stored under {@code key}, or null when there is none or it expired.
     *
     * @param key the cache key
     * @return the value, or null
     */
    @Nullable String get(String key);

    /**
     * Stores {@code value} under {@code key} for {@code ttl}.
     *
     * @param key the cache key
     * @param value the serialized answer
     * @param ttl how long the answer may be served, as the api declares for the operation
     */
    void put(String key, String value, Duration ttl);

    /**
     * A new, empty store in this process's memory, the default. It holds every key it is
     * given until it expires: the cached operations answer reference data, so there are
     * few.
     *
     * @return the store
     */
    static CacheProvider inMemory() {
        return new CacheProvider() {
            private final ConcurrentHashMap<String, Map.Entry<Long, String>> entries = new ConcurrentHashMap<>();

            @Override
            public @Nullable String get(String key) {
                Map.Entry<Long, String> entry = entries.get(key);
                if (entry == null) {
                    return null;
                }
                if (System.nanoTime() - entry.getKey() >= 0) {
                    entries.remove(key, entry);
                    return null;
                }
                return entry.getValue();
            }

            @Override
            public void put(String key, String value, Duration ttl) {
                entries.put(key, Map.entry(System.nanoTime() + ttl.toNanos(), value));
            }
        };
    }

}
