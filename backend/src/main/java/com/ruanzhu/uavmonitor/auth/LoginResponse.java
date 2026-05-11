package com.ruanzhu.uavmonitor.auth;

public record LoginResponse(String token, String username, long expiresAt) {
}
