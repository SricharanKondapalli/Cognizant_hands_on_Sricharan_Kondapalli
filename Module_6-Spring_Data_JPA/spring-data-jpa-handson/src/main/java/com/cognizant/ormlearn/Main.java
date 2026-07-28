package com.cognizant.ormlearn;

import com.cognizant.ormlearn.model.Country;
import com.cognizant.ormlearn.service.CountryService;

public class Main {
    public static void main(String[] args) {
        System.out.println("===============================================================");
        System.out.println("SPRING DATA JPA - QUICK EXAMPLE & CONCEPT DIFFERENCES");
        System.out.println("===============================================================");
        System.out.println("1. JPA: Specification (JSR 338) defining standard ORM interfaces.");
        System.out.println("2. Hibernate: Popular ORM tool implementing the JPA specification.");
        System.out.println("3. Spring Data JPA: High-level abstraction layer over Hibernate.");
        System.out.println("===============================================================\n");

        CountryService countryService = new CountryService();

        System.out.println("--- 1. Fetching All Countries ---");
        countryService.getAllCountries().forEach(c -> System.out.println(c));

        System.out.println("\n--- 2. Finding Country By Code ('IN') ---");
        Country india = countryService.findCountryByCode("IN");
        System.out.println("Found: " + india);

        System.out.println("\n--- 3. Adding New Country ('FR', 'France') ---");
        countryService.addCountry(new Country("FR", "France"));
        System.out.println("All Countries after addition:");
        countryService.getAllCountries().forEach(c -> System.out.println(c));

        System.out.println("\n--- 4. Deleting Country ('DE') ---");
        countryService.deleteCountry("DE");
        System.out.println("All Countries after deletion:");
        countryService.getAllCountries().forEach(c -> System.out.println(c));
        
        System.out.println("\nSpring Data JPA Operations Completed Successfully!");
    }
}
