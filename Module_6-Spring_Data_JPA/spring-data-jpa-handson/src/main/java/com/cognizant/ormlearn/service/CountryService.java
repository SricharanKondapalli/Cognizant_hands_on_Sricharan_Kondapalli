package com.cognizant.ormlearn.service;

import com.cognizant.ormlearn.model.Country;
import com.cognizant.ormlearn.repository.CountryRepository;
import java.util.List;

public class CountryService {
    private CountryRepository countryRepository = new CountryRepository();

    public List<Country> getAllCountries() {
        return countryRepository.findAll();
    }

    public Country findCountryByCode(String countryCode) {
        return countryRepository.findById(countryCode).orElse(null);
    }

    public void addCountry(Country country) {
        countryRepository.save(country);
    }

    public void deleteCountry(String countryCode) {
        countryRepository.deleteById(countryCode);
    }
}
