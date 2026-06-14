package com.example.passify.review.service;

import com.example.passify.activity_log.model.entity.Action;
import com.example.passify.activity_log.service.ActivityLogService;
import com.example.passify.config.SecurityUtils;
import com.example.passify.country.model.entity.Country;
import com.example.passify.country.repository.CountryRepository;
import com.example.passify.exception.DuplicateReviewException;
import com.example.passify.exception.ResourceNotFoundException;
import com.example.passify.exception.UnauthorizedAccessException;
import com.example.passify.review.mapper.ReviewMapper;
import com.example.passify.review.model.dto.ReviewRequest;
import com.example.passify.review.model.dto.ReviewResponse;
import com.example.passify.review.model.entity.Review;
import com.example.passify.review.repository.ReviewRepository;
import com.example.passify.user.model.entity.User;
import com.example.passify.user.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ReviewService {

    @Autowired
    private ReviewRepository repository;

    @Autowired
    private ReviewMapper mapper;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private CountryRepository countryRepository;

    @Autowired
    private ActivityLogService activityLogService;

    @Autowired
    private SecurityUtils securityUtils;

    public List<ReviewResponse> getAllReviews(Pageable pageable) {
        return mapper.toResponseList(repository.findAll(pageable).getContent());
    }

    public ReviewResponse getReviewById(Long id) {
        Review review = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(id));
        return mapper.toResponse(review);
    }

    public List<ReviewResponse> getReviewsByUser(Long userId) {
        return mapper.toResponseList(repository.findByUserId(userId));
    }

    public List<ReviewResponse> getReviewsByCountry(Long countryId) {
        return mapper.toResponseList(repository.findByCountryIdOrderByCreatedAtDesc(countryId));
    }

    public ReviewResponse createReview(ReviewRequest request) {
        if (securityUtils.getCurrentUserId() != null && !securityUtils.isAdmin() && !request.getUserId().equals(securityUtils.getCurrentUserId())) {
            throw new UnauthorizedAccessException("Sicherheitsverletzung: Du darfst keine Reviews im Namen eines anderen Users erstellen!");
        }

        if (repository.existsByUserIdAndCountryId(request.getUserId(), request.getCountryId())) {
            throw new DuplicateReviewException(request.getUserId(), request.getCountryId());
        }

        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new ResourceNotFoundException(request.getUserId()));

        Country country = countryRepository.findById(request.getCountryId())
                .orElseThrow(() -> new ResourceNotFoundException(request.getCountryId()));

        Review review = mapper.toEntity(request);
        review.setUser(user);
        review.setCountry(country);
        review.setCreatedAt(LocalDateTime.now());

        Review saved = repository.save(review);

        activityLogService.log(securityUtils.getCurrentUserId(), Action.CREATED, "Reviews", String.valueOf(saved.getId()));

        return mapper.toResponse(saved);
    }

    public ReviewResponse updateReview(Long id, ReviewRequest request) {
        Review review = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(id));

        if (!securityUtils.isAdmin() && !review.getUser().getId().equals(securityUtils.getCurrentUserId())) {
            throw new UnauthorizedAccessException("Du bist nicht berechtigt, dieses Review zu bearbeiten!");
        }

        review.setRating(request.getRating());
        review.setTitle(request.getTitle());
        review.setContent(request.getContent());
        review.setVisitedAt(request.getVisitedAt());

        Review saved = repository.save(review);

        activityLogService.log(securityUtils.getCurrentUserId(), Action.UPDATED, "Reviews", String.valueOf(saved.getId()));

        return mapper.toResponse(saved);
    }

    public void deleteReview(Long id) {
        Review review = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(id));

        if (!securityUtils.isAdmin() && !review.getUser().getId().equals(securityUtils.getCurrentUserId())) {
            throw new UnauthorizedAccessException("Du bist nicht berechtigt, dieses Review zu löschen!");
        }

        repository.deleteById(id);

        activityLogService.log(securityUtils.getCurrentUserId(), Action.DELETED, "Reviews", String.valueOf(id));
    }

    public List<ReviewResponse> getReviewsByCountry(Long countryId, Pageable pageable) {
        return mapper.toResponseList(repository.findByCountryId(countryId, pageable).getContent());
    }

    public List<ReviewResponse> getReviewsByCountryAndRating(Long countryId, Integer rating, Pageable pageable) {
        return mapper.toResponseList(repository.findByCountryIdAndRating(countryId, rating, pageable).getContent());
    }
}