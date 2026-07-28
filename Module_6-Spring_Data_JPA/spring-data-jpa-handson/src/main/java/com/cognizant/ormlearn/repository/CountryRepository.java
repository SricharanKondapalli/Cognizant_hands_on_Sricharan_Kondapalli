package com.cognizant.ormlearn.repository;

import com.cognizant.ormlearn.model.Country;
import java.util.*;

public class CountryRepository {
    private Map<String, Country> db = new HashMap<>();

    public CountryRepository() {
        db.put("IN", new Country("IN", "India"));
        db.put("US", new Country("US", "United States"));
        db.put("DE", new Country("DE", "Germany"));
        db.put("JP", new Country("JP", "Japan"));
    }

    public List<Country> findAll() {
        return new ArrayList<>(db.values());
    }

    public Optional<Country> findById(String code) {
        return Optional.ofNullable(db.get(code));
    }

    public Country save(Country country) {
        db.put(country.getCode(), country);
        return country;
    }

    public void deleteById(String code) {
        db.remove(code);
    }
}
