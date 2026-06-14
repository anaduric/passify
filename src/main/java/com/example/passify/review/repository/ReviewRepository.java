package com.example.passify.review.repository;

import com.example.passify.review.model.entity.Review;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

@Repository
public interface ReviewRepository extends JpaRepository<Review, Long> {
    List<Review> findByUserId(Long userId);

    boolean existsByUserIdAndCountryId(Long userId, Long countryId);

    List<Review> findByCountryIdOrderByCreatedAtDesc(Long countryId);

    Page<Review> findByCountryId(Long countryId, Pageable pageable);

    Page<Review> findByCountryIdAndRating(Long countryId, Integer rating, Pageable pageable);

    @Query("SELECT r.country.name as countryName, AVG(r.rating) as averageRating, COUNT(r) as reviewCount " +
            "FROM Review r GROUP BY r.country.name ORDER BY averageRating DESC")
    List<Map<String, Object>> findTopRatedCountries();

    boolean existsByCountryId(Long id);

    boolean existsByUserId(Long id);
}