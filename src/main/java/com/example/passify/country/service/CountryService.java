package com.example.passify.country.service;

import com.example.passify.country.mapper.CountryMapper;
import com.example.passify.country.model.dto.CountryRequest;
import com.example.passify.country.model.dto.CountryResponse;
import com.example.passify.country.model.entity.Continent;
import com.example.passify.country.model.entity.Country;
import com.example.passify.country.repository.CountryRepository;
import com.example.passify.exception.ResourceNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CountryService {
    @Autowired
    private CountryRepository repository;

    @Autowired
    private CountryMapper mapper;

    public List<CountryResponse> getAllCountries(Pageable pageable) {
        return mapper.toResponseList(repository.findAll(pageable).getContent());
    }

    public CountryResponse getCountryById(Long id) {
        Country country = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(id));
        return mapper.toResponse(country);
    }

    public CountryResponse createCountry(CountryRequest request) {
        Country entity = mapper.toEntity(request);
        Country country = repository.save(entity);
        return mapper.toResponse(country);
    }

    public CountryResponse updateCountry(Long id, CountryRequest request) {
        Country country = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(id));

        country.setName(request.getName());
        country.setIsoCode(request.getIsoCode());
        country.setCapital(request.getCapital());
        country.setContinent(request.getContinent());
        country.setCurrency(request.getCurrency());
        country.setLanguage(request.getLanguage());
        country.setFlagUrl(request.getFlagUrl());
        country.setPopulation(request.getPopulation());

        Country saved = repository.save(country);
        return mapper.toResponse(saved);
    }

    public void deleteCountry(Long id) {
        if(!repository.existsById(id)) throw  new ResourceNotFoundException(id);
        repository.deleteById(id);
    }

    public List<CountryResponse> searchCountries(String name) {
        List<Country> countries = repository.findByNameContainingIgnoreCase(name);
        return mapper.toResponseList(countries);
    }

    public List<CountryResponse> getTopPopulatedCountries() {
        List<Country> countries = repository.findTop5ByOrderByPopulationDesc();
        return mapper.toResponseList(countries);
    }

    public long countByContinent(Continent continent) {
        return repository.countByContinent(continent);
    }

    public List<CountryResponse> getCountriesByContinentAndName(Continent continent, String name, Pageable pageable) {
        return mapper.toResponseList(
                repository.findByContinentAndNameContainingIgnoreCase(continent, name, pageable).getContent()
        );
    }

    public List<CountryResponse> getCountriesByContinent(Continent continent, Pageable pageable) {
        return mapper.toResponseList(repository.findByContinent(continent, pageable).getContent());
    }

    public List<CountryResponse> searchCountries(String name, Pageable pageable) {
        return mapper.toResponseList(repository.findByNameContainingIgnoreCase(name, pageable).getContent());
    }

}
