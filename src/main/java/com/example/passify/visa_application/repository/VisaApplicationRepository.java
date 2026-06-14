package com.example.passify.visa_application.repository;

import com.example.passify.visa_application.model.entity.ApplicationStatus;
import com.example.passify.visa_application.model.entity.VisaApplication;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface VisaApplicationRepository extends JpaRepository<VisaApplication, Long> {
    List<VisaApplication> findByUserId(Long userId);

    List<VisaApplication> findByStatus(ApplicationStatus status);

    List<VisaApplication> findByUserIdAndStatus(Long userId, ApplicationStatus status);

    List<VisaApplication> findByStatusAndExpiryDateBefore(ApplicationStatus status, LocalDate date);

    boolean existsByUserId(Long id);
}