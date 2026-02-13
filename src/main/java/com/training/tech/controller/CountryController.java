package com.training.tech.controller;

import com.training.tech.model.Country;
import com.training.tech.repository.CountryRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api")
public class CountryController {
    private final CountryRepository countryRepository;

    public CountryController(CountryRepository countryRepository) {
        this.countryRepository = countryRepository;
    }

    @GetMapping("/countries")
    public ResponseEntity<List<Country>> getAllCountries() {
        List<Country> countries = new ArrayList<>();
        countryRepository.findAll().forEach(countries::add);
        return new ResponseEntity<>(countries, HttpStatus.OK);
    }

    @PostMapping("/country")
    public ResponseEntity<Country> createCountry(@RequestBody Country countryDto) {
        Country country = countryRepository.save(new Country(countryDto.getCountryName()));
        return new ResponseEntity<>(country, HttpStatus.CREATED);
    }
}
