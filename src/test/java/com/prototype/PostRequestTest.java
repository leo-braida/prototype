package com.prototype;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class PostRequestTest {

    @Test
    @DisplayName("Should successfully create a POST request and verify initial properties")
    void testCreatePostRequest() {
        PostRequest request = new PostRequest("https://api.example.com/users", "{\"name\": \"Alice\"}");
        
        assertEquals("https://api.example.com/users", request.getUrl());
        assertEquals("{\"name\": \"Alice\"}", request.getBody());
        assertNotNull(request.getHeaders());
        assertNotNull(request.getQueryParams());
        assertTrue(request.getHeaders().isEmpty());
        assertTrue(request.getQueryParams().isEmpty());
    }

    @Test
    @DisplayName("Should clone POST request yielding a distinct instance with matching values")
    void testClonePostRequestInstanceEquality() {
        PostRequest original = new PostRequest("https://api.example.com/users", "{\"name\": \"Alice\"}");
        
        Map<String, String> headers = new HashMap<>();
        headers.put("Content-Type", "application/json");
        original.setHeaders(headers);

        Map<String, String> queryParams = new HashMap<>();
        queryParams.put("sendEmail", "true");
        original.setQueryParams(queryParams);

        PostRequest cloned = original.clone();

        assertNotSame(original, cloned);
        assertEquals(original.getUrl(), cloned.getUrl());
        assertEquals(original.getBody(), cloned.getBody());
        assertEquals(original.getHeaders(), cloned.getHeaders());
        assertEquals(original.getQueryParams(), cloned.getQueryParams());
    }

    @Test
    @DisplayName("Should perform deep copy of headers and query parameters on POST request")
    void testDeepCopyCollectionsOnPost() {
        PostRequest original = new PostRequest("https://api.example.com/users", "{\"name\": \"Alice\"}");
        original.getHeaders().put("Content-Type", "application/json");
        original.getQueryParams().put("sendEmail", "true");

        PostRequest cloned = original.clone();
        
        cloned.getHeaders().put("Content-Type", "text/plain");
        cloned.getQueryParams().put("sendEmail", "false");

        assertEquals("application/json", original.getHeaders().get("Content-Type"));
        assertEquals("true", original.getQueryParams().get("sendEmail"));

        assertEquals("text/plain", cloned.getHeaders().get("Content-Type"));
        assertEquals("false", cloned.getQueryParams().get("sendEmail"));
    }

    @Test
    @DisplayName("Should support modifying POST body independently on original and clone")
    void testIndependentBodyModification() {
        PostRequest original = new PostRequest("https://api.example.com/users", "{\"name\": \"Alice\"}");
        PostRequest cloned = original.clone();

        cloned.setBody("{\"name\": \"Bob\"}");

        assertEquals("{\"name\": \"Alice\"}", original.getBody());
        assertEquals("{\"name\": \"Bob\"}", cloned.getBody());
    }

    @Test
    @DisplayName("Should gracefully handle null body by cloning successfully and allowing mutations")
    void testNullBodyHandling() {
        PostRequest original = new PostRequest("https://api.example.com/users", null);
        
        PostRequest cloned = original.clone();
        
        assertNull(cloned.getBody());
        
        cloned.setBody("new body");
        assertNull(original.getBody());
        assertEquals("new body", cloned.getBody());
    }
}
