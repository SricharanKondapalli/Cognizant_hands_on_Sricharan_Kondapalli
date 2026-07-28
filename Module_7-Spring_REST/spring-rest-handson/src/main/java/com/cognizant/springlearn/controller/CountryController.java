package com.cognizant.springlearn.controller;

import com.cognizant.springlearn.model.Country;
import java.util.*;

public class CountryController {
    private List<Country> countries = Arrays.asList(
        new Country("IN", "India"),
        new Country("US", "United States"),
        new Country("DE", "Germany"),
        new Country("JP", "Japan")
    );

    public String sayHello() {
        return "Hello World RESTful Web Service!";
    }

    public List<Country> getAllCountries() {
        return countries;
    }

    public Country getCountryByCode(String code) {
        return countries.stream()
                .filter(c -> c.getCode().equalsIgnoreCase(code))
                .findFirst()
                .orElse(null);
    }
}
