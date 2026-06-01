package com.example.passify.country.repository;

import com.example.passify.country.model.entity.Continent;
import com.example.passify.country.model.entity.Country;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CountryRepository extends JpaRepository<Country, Long> {
    List<Country> findByNameContainingIgnoreCase(String partialName);
    List<Country> findTop5ByOrderByPopulationDesc();
    long countByContinent(Continent continent);
}
