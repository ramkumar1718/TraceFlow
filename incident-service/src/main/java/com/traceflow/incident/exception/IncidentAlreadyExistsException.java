package com.traceflow.incident.exception;

public class IncidentAlreadyExistsException extends RuntimeException {

    public IncidentAlreadyExistsException(String message) {
        super(message);
    }
}