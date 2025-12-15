package com.itteam.camo.service;

import static com.itteam.camo.constants.Const.*;

import com.itteam.camo.entites.Users;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class UserContextService {

    private final Map<String, Map<String, String>> userPlaceholders = new ConcurrentHashMap<>();

    private String getCurrentUser() {
        var authentication = SecurityContextHolder.getContext().getAuthentication();
        return authentication != null ? authentication.getName() : "anonymous";
    }

    public void updatePlaceholder(String key, String value) {
        userPlaceholders
                .computeIfAbsent(getCurrentUser(), k -> new ConcurrentHashMap<>())
                .put(key, value);
    }

    public void updatePlaceholder(String key, String value, String user) {
        userPlaceholders
                .computeIfAbsent(user, k -> new ConcurrentHashMap<>())
                .put(key, value);
    }

    public void setPlaceholder(Users user) {
        String username = user.getUserName();
        updatePlaceholder(USER_NAME, username, username);
        updatePlaceholder(FIRST_NAME, user.getUserFirstName(), username);
        updatePlaceholder(LAST_NAME, user.getUserLastName(), username);
        updatePlaceholder(USER_ID, user.getUserId().toString(), username);
    }

    public Map<String, String> getPlaceholdersByUser() {
        return userPlaceholders.getOrDefault(getCurrentUser(), Map.of());
    }

    public Map<String, String> getPlaceholdersByOib(String oib) {
        return userPlaceholders.getOrDefault(oib, Map.of());
    }

    public String getPlaceholderByKey(String key) {
        Map<String, String> placeholders = userPlaceholders.getOrDefault(getCurrentUser(), Map.of());
        return placeholders.get(key);
    }

    public void clearUserPlaceholder(String userName) {
        userPlaceholders.remove(userName);
    }

    public void clearUserPlaceholder() {
        userPlaceholders.remove(getCurrentUser());
    }
}
