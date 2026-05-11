package com.ruanzhu.uavmonitor.auth;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class AuthService {

    private final Map<String, SessionInfo> sessions = new ConcurrentHashMap<>();

    @Value("${app.auth.username:admin}")
    private String configuredUsername;

    @Value("${app.auth.password:123456}")
    private String configuredPassword;

    public LoginResponse login(LoginRequest request) {
        if (!configuredUsername.equals(request.username()) || !configuredPassword.equals(request.password())) {
            throw new IllegalArgumentException("\u8d26\u53f7\u6216\u5bc6\u7801\u9519\u8bef");
        }
        String token = UUID.randomUUID().toString().replace("-", "");
        long expiresAt = Instant.now().plus(12, ChronoUnit.HOURS).toEpochMilli();
        sessions.put(token, new SessionInfo(configuredUsername, expiresAt));
        return new LoginResponse(token, configuredUsername, expiresAt);
    }

    public String resolveUsername(String token) {
        cleanupExpired();
        SessionInfo info = sessions.get(token);
        if (info == null || info.expiresAt() < Instant.now().toEpochMilli()) {
            return null;
        }
        return info.username();
    }

    public void logout(String token) {
        if (token != null && !token.isBlank()) {
            sessions.remove(token);
        }
    }

    private void cleanupExpired() {
        long now = Instant.now().toEpochMilli();
        sessions.entrySet().removeIf(entry -> entry.getValue().expiresAt() < now);
    }

    private record SessionInfo(String username, long expiresAt) {
    }
}
