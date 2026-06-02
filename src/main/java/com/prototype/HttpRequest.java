package com.prototype;

import java.util.HashMap;
import java.util.Map;

public abstract class HttpRequest implements Prototype<HttpRequest> {
    private String url;
    private Map<String, String> headers;
    private Map<String, String> queryParams;

    protected HttpRequest(String url) {
        this.url = url;
        this.headers = new HashMap<>();
        this.queryParams = new HashMap<>();
    }

    protected HttpRequest(HttpRequest source) {
        if (source == null) {
            throw new IllegalArgumentException("Source request cannot be null for cloning");
        }
        this.url = source.url;
        this.headers = source.headers != null ? new HashMap<>(source.headers) : new HashMap<>();
        this.queryParams = source.queryParams != null ? new HashMap<>(source.queryParams) : new HashMap<>();
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public Map<String, String> getHeaders() {
        return headers;
    }

    public void setHeaders(Map<String, String> headers) {
        this.headers = headers != null ? new HashMap<>(headers) : new HashMap<>();
    }

    public Map<String, String> getQueryParams() {
        return queryParams;
    }

    public void setQueryParams(Map<String, String> queryParams) {
        this.queryParams = queryParams != null ? new HashMap<>(queryParams) : new HashMap<>();
    }

    @Override
    public abstract HttpRequest clone();
}
