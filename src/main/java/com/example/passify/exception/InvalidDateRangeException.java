package com.example.passify.exception;

public class InvalidDateRangeException extends RuntimeException {
    public InvalidDateRangeException() {
        super("Das Startdatum darf nicht nach dem Enddatum liegen!");
    }
}