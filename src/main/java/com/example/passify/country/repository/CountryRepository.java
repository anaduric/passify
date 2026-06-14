package com.example.passify.country.repository;

import com.example.passify.country.model.entity.Continent;
import com.example.passify.country.model.entity.Country;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CountryRepository extends JpaRepository<Country, Long> {
    List<Country> findByNameContainingIgnoreCase(String partialName);

    List<Country> findTop5ByOrderByPopulationDesc();

    long countByContinent(Continent continent);

    Page<Country> findByContinent(Continent continent, Pageable pageable);

    Page<Country> findByNameContainingIgnoreCase(String name, Pageable pageable);

    Page<Country> findByContinentAndNameContainingIgnoreCase(Continent continent, String name, Pageable pageable);
}
