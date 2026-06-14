package com.example.passify.trip.service;

import com.example.passify.activity_log.model.entity.Action;
import com.example.passify.activity_log.service.ActivityLogService;
import com.example.passify.config.SecurityUtils;
import com.example.passify.exception.EntityInUseException;
import com.example.passify.exception.ResourceNotFoundException;
import com.example.passify.trip.mapper.TripMapper;
import com.example.passify.trip.model.dto.TripRequest;
import com.example.passify.trip.model.dto.TripResponse;
import com.example.passify.trip.model.entity.Status;
import com.example.passify.trip.model.entity.Trip;
import com.example.passify.trip.repository.TripRepository;
import com.example.passify.trip_entry.repository.TripEntryRepository;
import com.example.passify.user.model.entity.User;
import com.example.passify.user.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import com.example.passify.exception.UnauthorizedAccessException;

import java.util.List;

@Service
public class TripService {

    @Autowired
    private TripRepository repository;

    @Autowired
    private TripMapper mapper;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private SecurityUtils securityUtils;

    @Autowired
    private ActivityLogService activityLogService;

    @Autowired
    private TripEntryRepository tripEntryRepository;

    public List<TripResponse> getAllTrips(Status status, Long userId, Pageable pageable) {
        Long currentUserId = securityUtils.isAdmin() ? userId : securityUtils.getCurrentUserId();

        if (currentUserId != null && status != null) {
            return getTripsByUserAndStatus(currentUserId, status, pageable);
        }

        if (status != null) {
            if (securityUtils.getCurrentUserId() != null && !securityUtils.isAdmin()) {
                return getTripsByUserAndStatus(securityUtils.getCurrentUserId(), status, pageable);
            }
            return getTripsByStatus(status, pageable);
        }

        if (currentUserId != null) {
            return mapper.toResponseList(repository.findByUserId(currentUserId));
        }

        if (securityUtils.getCurrentUserId() != null && !securityUtils.isAdmin()) {
            return mapper.toResponseList(repository.findByUserId(securityUtils.getCurrentUserId()));
        }
        return mapper.toResponseList(repository.findAll(pageable).getContent());
    }

    public TripResponse getTripById(Long id) {
        Trip trip = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(id));

        if (securityUtils.getCurrentUserId() != null && !securityUtils.isAdmin() && !trip.getUser().getId().equals(securityUtils.getCurrentUserId())) {
            throw new UnauthorizedAccessException("Sicherheitsverletzung: Du darfst diesen Trip nicht einsehen!");
        }

        return mapper.toResponse(trip);
    }

    public List<TripResponse> getTripsByUser(Long userId) {
        if (securityUtils.getCurrentUserId() != null && !securityUtils.isAdmin() && !securityUtils.getCurrentUserId().equals(userId)) {
            throw new UnauthorizedAccessException("Sicherheitsverletzung: Du darfst die Trips eines anderen Users nicht einsehen!");
        }

        return mapper.toResponseList(repository.findByUserId(userId));
    }

    public List<TripResponse> getTripsByStatus(Status status, Pageable pageable) {
        if (securityUtils.getCurrentUserId() != null && !securityUtils.isAdmin()) {
            throw new UnauthorizedAccessException("Sicherheitsverletzung: Nur Admins dürfen globale Statusabfragen machen!");
        }

        return mapper.toResponseList(repository.findByStatus(status, pageable).getContent());
    }

    public List<TripResponse> searchTrips(String title) {
        return mapper.toResponseList(repository.findByTitleContainingIgnoreCase(title));
    }

    public TripResponse createTrip(TripRequest request) {
        if (securityUtils.getCurrentUserId() != null && !request.getUserId().equals(securityUtils.getCurrentUserId())) {
            throw new UnauthorizedAccessException("Sicherheitsverletzung: Du darfst keine Trips für andere User erstellen!");
        }

        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new ResourceNotFoundException(request.getUserId()));

        Trip trip = mapper.toEntity(request);
        trip.setUser(user);

        Trip saved = repository.save(trip);

        activityLogService.log(securityUtils.getCurrentUserId(), Action.CREATED, "Trips", String.valueOf(saved.getId()));

        return mapper.toResponse(saved);
    }

    public TripResponse updateTrip(Long id, TripRequest request) {
        Trip trip = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(id));

        if (securityUtils.getCurrentUserId() != null && !securityUtils.isAdmin() && !trip.getUser().getId().equals(securityUtils.getCurrentUserId())) {
            throw new UnauthorizedAccessException("Sicherheitsverletzung: Du darfst diesen Trip nicht bearbeiten!");
        }

        trip.setTitle(request.getTitle());
        trip.setDescription(request.getDescription());
        trip.setStartDate(request.getStartDate());
        trip.setEndDate(request.getEndDate());
        trip.setStatus(request.getStatus());
        trip.setBudget(request.getBudget());
        trip.setCurrency(request.getCurrency());

        Trip saved = repository.save(trip);

        activityLogService.log(securityUtils.getCurrentUserId(), Action.UPDATED, "Trips", String.valueOf(saved.getId()));

        return mapper.toResponse(saved);
    }

    public void deleteTrip(Long id) {
        Trip trip = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(id));

        if (securityUtils.getCurrentUserId() != null && !securityUtils.isAdmin()) {
            throw new UnauthorizedAccessException("Sicherheitsverletzung: Als Benutzer darfst du keine Trips löschen. Bitte storniere den Trip stattdessen durch eine Statusänderung!");
        }

        if (tripEntryRepository.existsByTripId(id))
            throw new EntityInUseException("Trip", "Es existieren noch TripEntries für diesen Trip!");

        repository.deleteById(id);

        activityLogService.log(securityUtils.getCurrentUserId(), Action.DELETED, "Trips", String.valueOf(id));
    }

    public List<TripResponse> getTripsByUserAndStatus(Long userId, Status status, Pageable pageable) {
        return mapper.toResponseList(repository.findByUserIdAndStatus(userId, status, pageable).getContent());
    }
}