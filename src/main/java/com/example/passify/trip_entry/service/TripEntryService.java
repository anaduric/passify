package com.example.passify.trip_entry.service;

import com.example.passify.country.model.entity.Country;
import com.example.passify.country.repository.CountryRepository;
import com.example.passify.exception.ResourceNotFoundException;
import com.example.passify.trip.model.entity.Trip;
import com.example.passify.trip.repository.TripRepository;
import com.example.passify.trip_entry.mapper.TripEntryMapper;
import com.example.passify.trip_entry.model.dto.TripEntryRequest;
import com.example.passify.trip_entry.model.dto.TripEntryResponse;
import com.example.passify.trip_entry.model.entity.TripEntry;
import com.example.passify.trip_entry.repository.TripEntryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TripEntryService {

    @Autowired
    private TripEntryRepository repository;

    @Autowired
    private TripEntryMapper mapper;

    @Autowired
    private TripRepository tripRepository;

    @Autowired
    private CountryRepository countryRepository;

    public List<TripEntryResponse> getEntriesByTrip(Long tripId) {
        return mapper.toResponseList(repository.findByTripId(tripId));
    }

    public TripEntryResponse getEntryById(Long id) {
        TripEntry entry = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(id));
        return mapper.toResponse(entry);
    }

    public TripEntryResponse createEntry(TripEntryRequest request) {
        Trip trip = tripRepository.findById(request.getTripId())
                .orElseThrow(() -> new ResourceNotFoundException(request.getTripId()));

        Country country = countryRepository.findById(request.getCountryId())
                .orElseThrow(() -> new ResourceNotFoundException(request.getCountryId()));

        TripEntry entry = mapper.toEntity(request);
        entry.setTrip(trip);
        entry.setCountry(country);

        return mapper.toResponse(repository.save(entry));
    }

    public TripEntryResponse updateEntry(Long id, TripEntryRequest request) {
        TripEntry entry = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(id));

        Country country = countryRepository.findById(request.getCountryId())
                .orElseThrow(() -> new ResourceNotFoundException(request.getCountryId()));

        entry.setCountry(country);
        entry.setArrival(request.getArrival());
        entry.setDeparture(request.getDeparture());
        entry.setPurpose(request.getPurpose());
        entry.setActualCost(request.getActualCost());
        entry.setNotes(request.getNotes());

        return mapper.toResponse(repository.save(entry));
    }

    public void deleteEntry(Long id) {
        if (!repository.existsById(id)) throw new ResourceNotFoundException(id);
        repository.deleteById(id);
    }
}