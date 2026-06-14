package com.example.passify.trip_entry.service;

import com.example.passify.activity_log.model.entity.Action;
import com.example.passify.activity_log.service.ActivityLogService;
import com.example.passify.config.SecurityUtils;
import com.example.passify.country.model.entity.Country;
import com.example.passify.country.repository.CountryRepository;
import com.example.passify.exception.ResourceNotFoundException;
import com.example.passify.exception.UnauthorizedAccessException;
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

    @Autowired
    private SecurityUtils securityUtils;

    @Autowired
    private ActivityLogService activityLogService;

    public List<TripEntryResponse> getEntriesByTrip(Long tripId) {
        Trip trip = tripRepository.findById(tripId)
                .orElseThrow(() -> new ResourceNotFoundException(tripId));

        if (securityUtils.getCurrentUserId() != null &&
                !securityUtils.isAdmin() &&
                !trip.getUser().getId().equals(securityUtils.getCurrentUserId())) {
            throw new UnauthorizedAccessException("Sicherheitsverletzung: Du bist nicht berechtigt, die Einträge dieses Trips einzusehen!");
        }

        return mapper.toResponseList(repository.findByTripId(tripId));
    }

    public TripEntryResponse getEntryById(Long tripId, Long id) {
        TripEntry entry = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(id));

        if (securityUtils.getCurrentUserId() != null &&
                !securityUtils.isAdmin() &&
                !entry.getTrip().getUser().getId().equals(securityUtils.getCurrentUserId())) {
            throw new UnauthorizedAccessException("Sicherheitsverletzung: Du hast keine Berechtigung für diesen Reiseeintrag!");
        }

        if (!entry.getTrip().getId().equals(tripId)) {
            throw new UnauthorizedAccessException("Pfad-Konflikt: Dieser Reiseeintrag gehört nicht zum angegebenen Trip-Pfad /trips/" + tripId);
        }

        return mapper.toResponse(entry);
    }

    public TripEntryResponse createEntry(TripEntryRequest request) {
        Trip trip = tripRepository.findById(request.getTripId())
                .orElseThrow(() -> new ResourceNotFoundException(request.getTripId()));

        if (securityUtils.getCurrentUserId() != null &&
                !securityUtils.isAdmin() &&
                !trip.getUser().getId().equals(securityUtils.getCurrentUserId())) {
            throw new UnauthorizedAccessException("Sicherheitsverletzung: Du darfst keine Einträge für fremde Trips erstellen!");
        }

        Country country = countryRepository.findById(request.getCountryId())
                .orElseThrow(() -> new ResourceNotFoundException(request.getCountryId()));

        TripEntry entry = mapper.toEntity(request);
        entry.setTrip(trip);
        entry.setCountry(country);

        TripEntry saved = repository.save(entry);
        activityLogService.log(securityUtils.getCurrentUserId(), Action.CREATED, "TripEntries", String.valueOf(saved.getId()));

        return mapper.toResponse(saved);
    }

    public TripEntryResponse updateEntry(Long tripId, Long id, TripEntryRequest request) {
        TripEntry entry = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(id));

        if (securityUtils.getCurrentUserId() != null &&
                !securityUtils.isAdmin() &&
                !entry.getTrip().getUser().getId().equals(securityUtils.getCurrentUserId())) {
            throw new UnauthorizedAccessException("Sicherheitsverletzung: Du darfst diesen Reiseeintrag nicht bearbeiten!");
        }

        if (!entry.getTrip().getId().equals(tripId)) {
            throw new UnauthorizedAccessException("Pfad-Konflikt: Dieser Reiseeintrag gehört nicht zum angegebenen Trip-Pfad /trips/" + tripId);
        }

        Country country = countryRepository.findById(request.getCountryId())
                .orElseThrow(() -> new ResourceNotFoundException(request.getCountryId()));

        entry.setCountry(country);
        entry.setArrival(request.getArrival());
        entry.setDeparture(request.getDeparture());
        entry.setPurpose(request.getPurpose());
        entry.setActualCost(request.getActualCost());
        entry.setNotes(request.getNotes());

        TripEntry saved = repository.save(entry);
        activityLogService.log(securityUtils.getCurrentUserId(), Action.UPDATED, "TripEntries", String.valueOf(saved.getId()));

        return mapper.toResponse(saved);
    }

    public void deleteEntry(Long tripId, Long id) {
        TripEntry entry = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(id));

        if (securityUtils.getCurrentUserId() != null &&
                !securityUtils.isAdmin() &&
                !entry.getTrip().getUser().getId().equals(securityUtils.getCurrentUserId())) {
            throw new UnauthorizedAccessException("Sicherheitsverletzung: Du darfst diesen Reiseeintrag nicht löschen!");
        }

        if (!entry.getTrip().getId().equals(tripId)) {
            throw new UnauthorizedAccessException("Pfad-Konflikt: Dieser Reiseeintrag gehört nicht zum angegebenen Trip-Pfad /trips/" + tripId);
        }

        repository.delete(entry);
        activityLogService.log(securityUtils.getCurrentUserId(), Action.DELETED, "TripEntries", String.valueOf(id));
    }
}