package com.example.passify.review.controller;

import com.example.passify.review.model.dto.ReviewRequest;
import com.example.passify.review.model.dto.ReviewResponse;
import com.example.passify.review.service.ReviewService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reviews")
public class ReviewController {

    @Autowired
    private ReviewService reviewService;

    @GetMapping
    public ResponseEntity<List<ReviewResponse>> getAllReviews(@RequestParam(required = false) Long countryId, @RequestParam(required = false) Integer rating, Pageable pageable) {
        if (countryId != null && rating != null) {
            return ResponseEntity.ok(reviewService.getReviewsByCountryAndRating(countryId, rating, pageable));
        }
        if (countryId != null) {
            return ResponseEntity.ok(reviewService.getReviewsByCountry(countryId, pageable));
        }
        return ResponseEntity.ok(reviewService.getAllReviews(pageable));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ReviewResponse> getReviewById(@PathVariable Long id) {
        return ResponseEntity.ok(reviewService.getReviewById(id));
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<ReviewResponse>> getReviewsByUser(@PathVariable Long userId) {
        return ResponseEntity.ok(reviewService.getReviewsByUser(userId));
    }

    @GetMapping("/country/{countryId}")
    public ResponseEntity<List<ReviewResponse>> getReviewsByCountry(@PathVariable Long countryId) {
        return ResponseEntity.ok(reviewService.getReviewsByCountry(countryId));
    }

    @PostMapping
    public ResponseEntity<ReviewResponse> createReview(@Valid @RequestBody ReviewRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(reviewService.createReview(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ReviewResponse> updateReview(@PathVariable Long id,
                                                       @Valid @RequestBody ReviewRequest request) {
        return ResponseEntity.ok(reviewService.updateReview(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteReview(@PathVariable Long id) {
        reviewService.deleteReview(id);
        return ResponseEntity.noContent().build();
    }
}