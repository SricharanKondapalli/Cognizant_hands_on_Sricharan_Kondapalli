package com.cognizant.jwt;

public class Main {
    public static void main(String[] args) {
        System.out.println("==================================================");
        System.out.println("AUTHENTICATION SERVICE - JWT TOKEN GENERATION");
        System.out.println("==================================================");

        AuthenticationService authService = new AuthenticationService();
        String username = "admin";
        String password = "pwd123";

        System.out.println("Authenticating User: " + username);
        String token = authService.authenticate(username, password);

        System.out.println("\nGenerated JWT Bearer Token:");
        System.out.println(token);

        System.out.println("\nValidating JWT Token Signature...");
        boolean isValid = authService.verifyToken(token, username);
        System.out.println("Is JWT Token Valid? " + isValid);

        System.out.println("\nJWT Authentication Service Execution Completed Successfully!");
    }
}
