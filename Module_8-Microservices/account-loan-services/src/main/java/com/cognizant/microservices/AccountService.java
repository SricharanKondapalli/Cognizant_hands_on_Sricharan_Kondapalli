package com.cognizant.microservices;

public class AccountService {
    public String getAccountDetails(String number) {
        return "{ 'accountNumber': '" + number + "', 'type': 'Savings', 'balance': 54000.00 }";
    }
}
