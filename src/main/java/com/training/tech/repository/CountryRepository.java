package com.training.tech.repository;

import com.training.tech.model.Country;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CountryRepository extends JpaRepository<Country, Long> {
    ;
}
