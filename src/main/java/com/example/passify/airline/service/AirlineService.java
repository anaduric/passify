package com.example.passify.airline.service;

import com.example.passify.airline.mapper.AirlineMapper;
import com.example.passify.airline.model.dto.AirlineRequest;
import com.example.passify.airline.model.dto.AirlineResponse;
import com.example.passify.airline.model.entity.Airline;
import com.example.passify.airline.repository.AirlineRepository;
import com.example.passify.country.model.entity.Country;
import com.example.passify.country.repository.CountryRepository;
import com.example.passify.exception.ResourceNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AirlineService {

    @Autowired
    private AirlineRepository repository;

    @Autowired
    private AirlineMapper mapper;

    @Autowired
    private CountryRepository countryRepository;

    public List<AirlineResponse> getAllAirlines() {
        return mapper.toResponseList(repository.findAll());
    }

    public AirlineResponse getAirlineById(Long id) {
        Airline airline = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(id));
        return mapper.toResponse(airline);
    }

    public AirlineResponse getByIataCode(String iataCode) {
        Airline airline = repository.findByIataCode(iataCode)
                .orElseThrow(() -> new ResourceNotFoundException(0L));
        return mapper.toResponse(airline);
    }

    public List<AirlineResponse> getAirlinesByCountry(Long countryId) {
        return mapper.toResponseList(repository.findByCountryId(countryId));
    }

    public List<AirlineResponse> getActiveAirlines() {
        return mapper.toResponseList(repository.findByIsActive(true));
    }

    public AirlineResponse createAirline(AirlineRequest request) {
        Country country = countryRepository.findById(request.getCountryId())
                .orElseThrow(() -> new ResourceNotFoundException(request.getCountryId()));

        Airline airline = mapper.toEntity(request);
        airline.setCountry(country);

        return mapper.toResponse(repository.save(airline));
    }

    public AirlineResponse updateAirline(Long id, AirlineRequest request) {
        Airline airline = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(id));

        Country country = countryRepository.findById(request.getCountryId())
                .orElseThrow(() -> new ResourceNotFoundException(request.getCountryId()));

        airline.setCountry(country);
        airline.setName(request.getName());
        airline.setIataCode(request.getIataCode());
        airline.setIsActive(request.getIsActive());

        return mapper.toResponse(repository.save(airline));
    }

    public void deleteAirline(Long id) {
        if (!repository.existsById(id)) throw new ResourceNotFoundException(id);
        repository.deleteById(id);
    }
}