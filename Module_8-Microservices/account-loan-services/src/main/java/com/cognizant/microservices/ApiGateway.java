package com.cognizant.microservices;

public class ApiGateway {
    private AccountService accountService = new AccountService();
    private LoanService loanService = new LoanService();

    public String routeRequest(String path, String id) {
        System.out.println("[API Gateway] Routing request -> Path: " + path);
        if ("/accounts".equalsIgnoreCase(path)) {
            return accountService.getAccountDetails(id);
        } else if ("/loans".equalsIgnoreCase(path)) {
            return loanService.getLoanDetails(id);
        }
        return "404 Not Found";
    }
}
