package com.example.passify.exception;

public class VisaNotRequiredException extends RuntimeException {
    public VisaNotRequiredException(Long fromCountryId, Long toCountryId) {
        super("Für diese Länder-Kombination wird kein Visum benötigt: "
                + fromCountryId + " → " + toCountryId);
    }
}