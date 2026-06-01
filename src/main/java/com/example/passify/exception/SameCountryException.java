package com.example.passify.exception;

public class SameCountryException extends RuntimeException {
    public SameCountryException() {
        super("Von-Land und Ziel-Land dürfen nicht gleich sein!");
    }
}