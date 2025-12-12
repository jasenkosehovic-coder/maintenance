package com.itteam.camo.security;

import com.itteam.camo.config.JwtConfigProperties;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class LoginAttemptService {

  private final JwtConfigProperties jwtConfigProperties;

  private final Map<String, Integer> attemptsCache = new ConcurrentHashMap<>();
  private final Map<String, Long> lockTimeCache = new ConcurrentHashMap<>();

  public LoginAttemptService(JwtConfigProperties jwtConfigProperties) {
    this.jwtConfigProperties = jwtConfigProperties;
  }

  private String getKey(String username, String ip) {
    return ip + ":" + username;
  }

  public void loginFailed(String username, String ip) {
    String key = getKey(username, ip);
    attemptsCache.merge(key, 1, Integer::sum);

    if (attemptsCache.get(key) >= jwtConfigProperties.getMaxAttempt()) {
      lockTimeCache.put(key, System.currentTimeMillis());
    }
  }

  public void loginSucceeded(String username, String ip) {
    String key = getKey(username, ip);
    attemptsCache.remove(key);
    lockTimeCache.remove(key);
  }

  public boolean isBlocked(String username, String ip) {
    String key = getKey(username, ip);

    if (!lockTimeCache.containsKey(key)) {
      return false;
    }
    long lockTime = lockTimeCache.get(key);
    if (System.currentTimeMillis() - lockTime > jwtConfigProperties.getLockTime()) {
      lockTimeCache.remove(key);
      attemptsCache.remove(key);
      return false;
    }
    return true;
  }
}