package com.example.passify.review.repository;

import com.example.passify.review.model.entity.Review;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReviewRepository extends JpaRepository<Review, Long> {
    List<Review> findByUserId(Long userId);
    List<Review> findByCountryId(Long countryId);
    boolean existsByUserIdAndCountryId(Long userId, Long countryId);
    List<Review> findByCountryIdOrderByCreatedAtDesc(Long countryId);
}