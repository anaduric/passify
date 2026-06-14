package com.example.passify.passport.repository;

import com.example.passify.passport.model.entity.Passport;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface PassportRepository extends JpaRepository<Passport, Long> {
    List<Passport> findByUserId(Long userId);

    List<Passport> findByCountryId(Long countryId);

    List<Passport> findByExpiryDateBefore(LocalDate date);

    boolean existsByCountryId(Long id);

    boolean existsByUserId(Long id);
}