package com.mahdibou.aiAgent.security;

import java.util.Set;

public record CurrentUser(
        String subject,
        String email,
        String username,
        Set<String> roles
) {
    public boolean hasRole(String role) {
        return roles != null && roles.contains(role);
    }
}
