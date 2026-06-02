package com.prototype;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class RequestRegistryTest {

    @Test
    @DisplayName("Should register templates and retrieve clones that do not share identity")
    void testRegistryReturnsClones() {
        RequestRegistry registry = new RequestRegistry();

        GetRequest getTemplate = new GetRequest("https://api.example.com/template-get");
        getTemplate.getHeaders().put("Authorization", "Bearer template-token");
        
        PostRequest postTemplate = new PostRequest("https://api.example.com/template-post", "{}");
        postTemplate.getHeaders().put("Content-Type", "application/json");

        registry.register("standard-get", getTemplate);
        registry.register("standard-post", postTemplate);

        HttpRequest clonedGet = registry.get("standard-get");
        HttpRequest clonedPost = registry.get("standard-post");

        assertNotNull(clonedGet);
        assertNotNull(clonedPost);

        assertNotSame(getTemplate, clonedGet);
        assertNotSame(postTemplate, clonedPost);

        assertTrue(clonedGet instanceof GetRequest);
        assertEquals("https://api.example.com/template-get", clonedGet.getUrl());
        assertEquals("Bearer template-token", clonedGet.getHeaders().get("Authorization"));

        assertTrue(clonedPost instanceof PostRequest);
        assertEquals("https://api.example.com/template-post", clonedPost.getUrl());
        assertEquals("application/json", clonedPost.getHeaders().get("Content-Type"));
        assertEquals("{}", ((PostRequest) clonedPost).getBody());
    }

    @Test
    @DisplayName("Should ensure mutating a retrieved clone does not impact the registry template")
    void testMutatingCloneDoesNotAffectRegistryTemplate() {
        RequestRegistry registry = new RequestRegistry();

        GetRequest getTemplate = new GetRequest("https://api.example.com/template-get");
        getTemplate.getHeaders().put("Accept", "application/json");
        registry.register("standard-get", getTemplate);

        HttpRequest firstClone = registry.get("standard-get");
        firstClone.setUrl("https://api.example.com/mutated");
        firstClone.getHeaders().put("Accept", "text/html");

        HttpRequest secondClone = registry.get("standard-get");
        assertEquals("https://api.example.com/template-get", secondClone.getUrl());
        assertEquals("application/json", secondClone.getHeaders().get("Accept"));
    }

    @Test
    @DisplayName("Should throw IllegalArgumentException when getting a key that does not exist")
    void testGetNonExistentKeyThrowsException() {
        RequestRegistry registry = new RequestRegistry();

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            registry.get("non-existent");
        });

        assertEquals("No request template registered with key: non-existent", exception.getMessage());
    }

    @Test
    @DisplayName("Should throw IllegalArgumentException when registering a null template or null key")
    void testNullRegistrationValidation() {
        RequestRegistry registry = new RequestRegistry();

        assertThrows(IllegalArgumentException.class, () -> {
            registry.register(null, new GetRequest("https://api.example.com"));
        }, "Should throw for null key");

        assertThrows(IllegalArgumentException.class, () -> {
            registry.register("test", null);
        }, "Should throw for null request");
    }
}
