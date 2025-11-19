package com.itteam.camo.service;

import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class UserContextService {

    private final Map<String, Map<String, String>> userPlaceholders = new ConcurrentHashMap<>();

    private String getCurrentUserOib() {
        return "";
    }

    public void updatePlaceholder(String key, String value) {
        userPlaceholders
                .computeIfAbsent(getCurrentUserOib(), k -> new ConcurrentHashMap<>())
                .put(key, value);
    }

    public void updatePlaceholder(String key, String value, String oib) {
        userPlaceholders
                .computeIfAbsent(oib, k -> new ConcurrentHashMap<>())
                .put(key, value);
    }


    public Map<String, String> getPlaceholdersByUser() {
        return userPlaceholders.getOrDefault(getCurrentUserOib(), Map.of());
    }

    public Map<String, String> getPlaceholdersByOib(String oib) {
        return userPlaceholders.getOrDefault(oib, Map.of());
    }

    public String getPlaceholderByKey(String key) {
        Map<String, String> placeholders = userPlaceholders.getOrDefault(getCurrentUserOib(), Map.of());
        return placeholders.get(key);
    }

    public void clearUserPlaceholder() {
        userPlaceholders.remove(getCurrentUserOib());
    }
}