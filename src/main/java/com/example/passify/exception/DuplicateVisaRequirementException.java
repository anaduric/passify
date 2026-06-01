package com.example.passify.exception;

public class DuplicateVisaRequirementException extends RuntimeException {
    public DuplicateVisaRequirementException(Long fromCountryId, Long toCountryId) {
        super("Visa-Anforderung für diese Länder-Kombination existiert bereits: "
                + fromCountryId + " → " + toCountryId);
    }
}