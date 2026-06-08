package com.example.passify.exception;

public class DuplicateReviewException extends RuntimeException {
  public DuplicateReviewException(Long userId, Long countryId) {
    super("User " + userId + " hat Land " + countryId + " bereits bewertet!");
  }
}