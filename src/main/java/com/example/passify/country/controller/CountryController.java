package com.example.passify.country.controller;

import com.example.passify.country.model.dto.CountryRequest;
import com.example.passify.country.model.dto.CountryResponse;
import com.example.passify.country.model.entity.Continent;
import com.example.passify.country.service.CountryService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/countries")
public class CountryController {

    @Autowired
    private CountryService countryService;

    @GetMapping
    public ResponseEntity<List<CountryResponse>> getAllCountries(@RequestParam(required = false) Continent continent, @RequestParam(required = false) String name, Pageable pageable) {
        if (continent != null && name != null) {
            return ResponseEntity.ok(countryService.getCountriesByContinentAndName(continent, name, pageable));
        }

        if (continent != null) {
            return ResponseEntity.ok(countryService.getCountriesByContinent(continent, pageable));
        }

        if (name != null) {
            return ResponseEntity.ok(countryService.searchCountries(name, pageable));
        }

        return ResponseEntity.ok(countryService.getAllCountries(pageable));
    }

    @GetMapping("/{id}")
    public ResponseEntity<CountryResponse> getCountryById(@PathVariable Long id) {
        return ResponseEntity.ok(countryService.getCountryById(id));
    }

    @PostMapping
    public ResponseEntity<CountryResponse> createCountry(@Valid @RequestBody CountryRequest request) {
        CountryResponse created = countryService.createCountry(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CountryResponse> updateCountry(@PathVariable Long id,
                                                         @Valid @RequestBody CountryRequest request) {
        return ResponseEntity.ok(countryService.updateCountry(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCountry(@PathVariable Long id) {
        countryService.deleteCountry(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/search")
    public ResponseEntity<List<CountryResponse>> searchCountries(@RequestParam String name) {
        return ResponseEntity.ok(countryService.searchCountries(name));
    }

    @GetMapping("/top-population")
    public ResponseEntity<List<CountryResponse>> getTopPopulated() {
        return ResponseEntity.ok(countryService.getTopPopulatedCountries());
    }

    @GetMapping("/count")
    public ResponseEntity<Long> countByContinent(@RequestParam Continent continent) {
        return ResponseEntity.ok(countryService.countByContinent(continent));
    }
}