package com.example.passify.review.model.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ReviewResponse {
    private Long id;
    private Long userId;
    private String userFirstName;
    private String userLastName;
    private Long countryId;
    private String countryName;
    private Integer rating;
    private String title;
    private String content;
    private LocalDate visitedAt;
    private LocalDateTime createdAt;
}