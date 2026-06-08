package com.example.passify.exception;

public class PassportNotBelongToUserException extends RuntimeException {
  public PassportNotBelongToUserException(Long passportId, Long userId) {
    super("Pass " + passportId + " gehört nicht zu User " + userId + "!");
  }
}