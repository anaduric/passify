package com.example.passify.exception;

public class DuplicateWishlistEntryException extends RuntimeException {
  public DuplicateWishlistEntryException(Long userId, Long countryId) {
    super("User " + userId + " hat Land " + countryId + " bereits auf der Wunschliste!");
  }
}