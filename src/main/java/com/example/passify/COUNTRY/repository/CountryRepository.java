package com.example.passify.COUNTRY.repository;

import com.example.passify.COUNTRY.model.entity.Continent;
import com.example.passify.COUNTRY.model.entity.Country;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CountryRepository extends JpaRepository<Country, Long> {
    List<Country> findByNameContainingIgnoreCase(String partialName);
    List<Country> findTop5ByOrderByPopulationDesc();
    long countByContinent(Continent continent);
}
