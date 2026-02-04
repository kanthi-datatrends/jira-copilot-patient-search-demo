package com.healthcare.patientsearch.exception;

/**
 * Exception thrown when search criteria are invalid.
 * SCRUM-5: Implement Patient Search Functionality
 */
public class InvalidSearchException extends RuntimeException {
    
    public InvalidSearchException(String message) {
        super(message);
    }
    
    public InvalidSearchException(String message, Throwable cause) {
        super(message, cause);
    }
}
