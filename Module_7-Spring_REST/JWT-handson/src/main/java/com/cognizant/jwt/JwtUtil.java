package com.cognizant.jwt;

import java.util.Base64;
import java.util.Date;

public class JwtUtil {
    private static final String SECRET_KEY = "CognizantDeepSkillingSecretKeyForJWTAuth";

    public String generateToken(String username) {
        long now = System.currentTimeMillis();
        long exp = now + 3600000;
        String header = Base64.getUrlEncoder().withoutPadding().encodeToString("{\"alg\":\"HS256\",\"typ\":\"JWT\"}".getBytes());
        String payload = Base64.getUrlEncoder().withoutPadding().encodeToString(("{\"sub\":\"" + username + "\",\"iat\":" + now + ",\"exp\":" + exp + "}").getBytes());
        String signature = Base64.getUrlEncoder().withoutPadding().encodeToString((header + "." + payload + "." + SECRET_KEY).getBytes());
        return header + "." + payload + "." + signature;
    }

    public boolean validateToken(String token, String username) {
        if (token == null || !token.contains(".")) return false;
        String[] parts = token.split("\\.");
        if (parts.length != 3) return false;
        String expectedSig = Base64.getUrlEncoder().withoutPadding().encodeToString((parts[0] + "." + parts[1] + "." + SECRET_KEY).getBytes());
        return expectedSig.equals(parts[2]);
    }
}
