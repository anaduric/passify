package com.example.passify.trip.service;

import com.example.passify.exception.ResourceNotFoundException;
import com.example.passify.trip.mapper.TripMapper;
import com.example.passify.trip.model.dto.TripRequest;
import com.example.passify.trip.model.dto.TripResponse;
import com.example.passify.trip.model.entity.Status;
import com.example.passify.trip.model.entity.Trip;
import com.example.passify.trip.repository.TripRepository;
import com.example.passify.user.model.entity.User;
import com.example.passify.user.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TripService {

    @Autowired
    private TripRepository repository;

    @Autowired
    private TripMapper mapper;

    @Autowired
    private UserRepository userRepository;

    public List<TripResponse> getAllTrips(Pageable pageable) {
        return mapper.toResponseList(repository.findAll(pageable).getContent());
    }

    public TripResponse getTripById(Long id) {
        Trip trip = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(id));
        return mapper.toResponse(trip);
    }

    public List<TripResponse> getTripsByUser(Long userId) {
        return mapper.toResponseList(repository.findByUserId(userId));
    }

    public List<TripResponse> getTripsByStatus(Status status, Pageable pageable) {
        return mapper.toResponseList(repository.findByStatus(status, pageable).getContent());
    }

    public List<TripResponse> searchTrips(String title) {
        return mapper.toResponseList(repository.findByTitleContainingIgnoreCase(title));
    }

    public TripResponse createTrip(TripRequest request) {
        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new ResourceNotFoundException(request.getUserId()));

        Trip trip = mapper.toEntity(request);
        trip.setUser(user);

        return mapper.toResponse(repository.save(trip));
    }

    public TripResponse updateTrip(Long id, TripRequest request) {
        Trip trip = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(id));

        trip.setTitle(request.getTitle());
        trip.setDescription(request.getDescription());
        trip.setStartDate(request.getStartDate());
        trip.setEndDate(request.getEndDate());
        trip.setStatus(request.getStatus());
        trip.setBudget(request.getBudget());
        trip.setCurrency(request.getCurrency());

        return mapper.toResponse(repository.save(trip));
    }

    public void deleteTrip(Long id) {
        if (!repository.existsById(id)) throw new ResourceNotFoundException(id);
        repository.deleteById(id);
    }

    public List<TripResponse> getTripsByUserAndStatus(Long userId, Status status, Pageable pageable) {
        return mapper.toResponseList(repository.findByUserIdAndStatus(userId, status, pageable).getContent());
    }
}