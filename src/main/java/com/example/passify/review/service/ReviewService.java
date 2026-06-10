package com.example.passify.review.service;

import com.example.passify.country.model.entity.Country;
import com.example.passify.country.repository.CountryRepository;
import com.example.passify.exception.DuplicateReviewException;
import com.example.passify.exception.ResourceNotFoundException;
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

        return mapper.toResponse(repository.save(review));
    }

    public ReviewResponse updateReview(Long id, ReviewRequest request) {
        Review review = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(id));

        review.setRating(request.getRating());
        review.setTitle(request.getTitle());
        review.setContent(request.getContent());
        review.setVisitedAt(request.getVisitedAt());

        return mapper.toResponse(repository.save(review));
    }

    public void deleteReview(Long id) {
        if (!repository.existsById(id)) throw new ResourceNotFoundException(id);
        repository.deleteById(id);
    }

    public List<ReviewResponse> getReviewsByCountry(Long countryId, Pageable pageable) {
        return mapper.toResponseList(repository.findByCountryId(countryId, pageable).getContent());
    }

    public List<ReviewResponse> getReviewsByCountryAndRating(Long countryId, Integer rating, Pageable pageable) {
        return mapper.toResponseList(repository.findByCountryIdAndRating(countryId, rating, pageable).getContent());
    }
}