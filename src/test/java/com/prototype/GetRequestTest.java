package com.prototype;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class GetRequestTest {

    @Test
    @DisplayName("Should successfully create a GET request and verify initial properties")
    void testCreateGetRequest() {
        GetRequest request = new GetRequest("https://api.example.com/users");
        
        assertEquals("https://api.example.com/users", request.getUrl());
        assertNotNull(request.getHeaders());
        assertNotNull(request.getQueryParams());
        assertTrue(request.getHeaders().isEmpty());
        assertTrue(request.getQueryParams().isEmpty());
    }

    @Test
    @DisplayName("Should clone GET request yielding a distinct instance with matching values")
    void testCloneGetRequestInstanceEquality() {
        GetRequest original = new GetRequest("https://api.example.com/users");
        
        Map<String, String> headers = new HashMap<>();
        headers.put("Accept", "application/json");
        headers.put("User-Agent", "PostmanClone");
        original.setHeaders(headers);

        Map<String, String> queryParams = new HashMap<>();
        queryParams.put("page", "1");
        queryParams.put("limit", "10");
        original.setQueryParams(queryParams);

        GetRequest cloned = original.clone();

        assertNotSame(original, cloned);
        assertEquals(original.getUrl(), cloned.getUrl());
        assertEquals(original.getHeaders(), cloned.getHeaders());
        assertEquals(original.getQueryParams(), cloned.getQueryParams());
    }

    @Test
    @DisplayName("Should perform a deep copy of headers so mutations do not leak between original and clone")
    void testDeepCopyHeaders() {
        GetRequest original = new GetRequest("https://api.example.com/users");
        original.getHeaders().put("Authorization", "Bearer token-123");

        GetRequest cloned = original.clone();
        
        cloned.getHeaders().put("Authorization", "Bearer mutated-token");
        cloned.getHeaders().put("X-Custom", "added-to-cloned");

        assertEquals("Bearer token-123", original.getHeaders().get("Authorization"));
        assertFalse(original.getHeaders().containsKey("X-Custom"));

        assertEquals("Bearer mutated-token", cloned.getHeaders().get("Authorization"));
        assertTrue(cloned.getHeaders().containsKey("X-Custom"));
    }

    @Test
    @DisplayName("Should perform a deep copy of query parameters so mutations do not leak between original and clone")
    void testDeepCopyQueryParams() {
        GetRequest original = new GetRequest("https://api.example.com/users");
        original.getQueryParams().put("search", "active");

        GetRequest cloned = original.clone();

        cloned.getQueryParams().put("search", "inactive");
        cloned.getQueryParams().put("sort", "asc");

        assertEquals("active", original.getQueryParams().get("search"));
        assertFalse(original.getQueryParams().containsKey("sort"));

        assertEquals("inactive", cloned.getQueryParams().get("search"));
        assertTrue(cloned.getQueryParams().containsKey("sort"));
    }

    @Test
    @DisplayName("Should gracefully handle null collections by initializing empty maps during clone")
    void testNullCollectionsHandling() {
        GetRequest original = new GetRequest("https://api.example.com/users");
        original.setHeaders(null);
        original.setQueryParams(null);

        GetRequest cloned = original.clone();

        assertNotNull(cloned.getHeaders());
        assertNotNull(cloned.getQueryParams());
        assertTrue(cloned.getHeaders().isEmpty());
        assertTrue(cloned.getQueryParams().isEmpty());
        
        assertDoesNotThrow(() -> cloned.getHeaders().put("Content-Type", "application/json"));
        assertDoesNotThrow(() -> cloned.getQueryParams().put("q", "test"));
    }

    @Test
    @DisplayName("Should support modifying URL independently on original and clone")
    void testIndependentUrlModification() {
        GetRequest original = new GetRequest("https://api.example.com/v1");
        GetRequest cloned = original.clone();

        cloned.setUrl("https://api.example.com/v2");

        assertEquals("https://api.example.com/v1", original.getUrl());
        assertEquals("https://api.example.com/v2", cloned.getUrl());
    }
}
