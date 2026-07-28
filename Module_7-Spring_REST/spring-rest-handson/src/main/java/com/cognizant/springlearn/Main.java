package com.cognizant.springlearn;

import com.cognizant.springlearn.controller.CountryController;
import com.cognizant.springlearn.model.Country;

public class Main {
    public static void main(String[] args) {
        System.out.println("=================================================");
        System.out.println("SPRING REST USING SPRING BOOT 3 HANDS-ON");
        System.out.println("=================================================");
        
        CountryController controller = new CountryController();

        System.out.println("\n1. GET /hello response:");
        System.out.println(controller.sayHello());

        System.out.println("\n2. GET /countries response:");
        controller.getAllCountries().forEach(c -> System.out.println(c));

        System.out.println("\n3. GET /countries/IN response:");
        Country in = controller.getCountryByCode("IN");
        System.out.println("Country Details: " + in);

        System.out.println("\n4. GET /countries/US response:");
        Country us = controller.getCountryByCode("US");
        System.out.println("Country Details: " + us);

        System.out.println("\nSpring REST Service Execution Completed Successfully!");
    }
}
