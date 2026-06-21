package com.flashsale.common.util;

import org.springframework.stereotype.Component;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class CacheUtil {
    private static final Map<String, Object> cache = new ConcurrentHashMap<>();

    public void set(String key, Object value) {
        cache.put(key, value);
    }

    public Object get(String key) {
        return cache.get(key);
    }

    public Boolean delete(String key) {
        return cache.remove(key) != null;
    }

    public Boolean setIfAbsent(String key, Object value) {
        return cache.putIfAbsent(key, value) == null;
    }
}
