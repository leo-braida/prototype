package com.prototype;

import java.util.HashMap;
import java.util.Map;

public class RequestRegistry {
    private final Map<String, HttpRequest> templates;

    public RequestRegistry() {
        this.templates = new HashMap<>();
    }

    public void register(String key, HttpRequest request) {
        if (key == null) {
            throw new IllegalArgumentException("Registry key cannot be null");
        }
        if (request == null) {
            throw new IllegalArgumentException("Registered template request cannot be null");
        }
        templates.put(key, request);
    }

    public HttpRequest get(String key) {
        if (key == null || !templates.containsKey(key)) {
            throw new IllegalArgumentException("No request template registered with key: " + key);
        }
        return templates.get(key).clone();
    }
}
