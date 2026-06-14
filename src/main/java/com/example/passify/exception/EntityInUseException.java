package com.example.passify.exception;

public class EntityInUseException extends RuntimeException {
    public EntityInUseException(String entityName, String reason) {
        super(entityName + " kann nicht gelöscht werden: " + reason);
    }
}