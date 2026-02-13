package com.training.tech.controller;

import com.training.tech.exception.ResourceNotFoundException;
import com.training.tech.model.City;
import com.training.tech.repository.CityRepository;
import com.training.tech.repository.CountryRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class CityController {

    private final CountryRepository countryRepository;
    private final CityRepository cityRepository;

    public CityController(CountryRepository countryRepository, CityRepository cityRepository) {
        this.countryRepository = countryRepository;
        this.cityRepository = cityRepository;
    }

    @PostMapping("/countries/{countryId}/cities")
    public ResponseEntity<City> createCity(@PathVariable(value = "countryId") Long countryId,
                                           @RequestBody City cityRequest) {
        City city = countryRepository.findById(countryId).map(country -> {
            cityRequest.setCountry(country);
            return cityRepository.save(cityRequest);
        }).orElseThrow(() -> new ResourceNotFoundException("Not found country with id = " + countryId));

        return new ResponseEntity<>(city, HttpStatus.CREATED);
    }
}
