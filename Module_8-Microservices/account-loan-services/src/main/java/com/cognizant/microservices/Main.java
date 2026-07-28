package com.cognizant.microservices;

public class Main {
    public static void main(String[] args) {
        System.out.println("==================================================");
        System.out.println("MICROSERVICES WITH API GATEWAY (ACCOUNT & LOAN)");
        System.out.println("==================================================");

        ApiGateway gateway = new ApiGateway();

        System.out.println("\n1. Requesting Account Microservice:");
        String accRes = gateway.routeRequest("/accounts", "ACC001928");
        System.out.println("Response: " + accRes);

        System.out.println("\n2. Requesting Loan Microservice:");
        String loanRes = gateway.routeRequest("/loans", "LN998877");
        System.out.println("Response: " + loanRes);

        System.out.println("\nAccount and Loan Microservices Execution Completed Successfully!");
    }
}
