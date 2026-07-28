package com.cognizant.jwt;

public class AuthenticationService {
    private JwtUtil jwtUtil = new JwtUtil();

    public String authenticate(String username, String password) {
        if ("admin".equals(username) && "pwd123".equals(password)) {
            return jwtUtil.generateToken(username);
        }
        throw new RuntimeException("Invalid credentials!");
    }

    public boolean verifyToken(String token, String username) {
        return jwtUtil.validateToken(token, username);
    }
}
