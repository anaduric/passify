package com.example.passify.wishlist.repository;

import com.example.passify.wishlist.model.entity.Priority;
import com.example.passify.wishlist.model.entity.Wishlist;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface WishlistRepository extends JpaRepository<Wishlist, Long> {
    List<Wishlist> findByUserId(Long userId);

    List<Wishlist> findByUserIdAndPriority(Long userId, Priority priority);

    List<Wishlist> findByUserIdAndTargetYear(Long userId, Integer targetYear);

    boolean existsByUserIdAndCountryId(Long userId, Long countryId);

    boolean existsByCountryId(Long id);

    boolean existsByUserId(Long id);
}