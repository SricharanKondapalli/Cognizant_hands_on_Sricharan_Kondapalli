package com.cognizant.microservices;

public class LoanService {
    public String getLoanDetails(String number) {
        return "{ 'loanNumber': '" + number + "', 'type': 'Home Loan', 'amount': 2500000.00 }";
    }
}
