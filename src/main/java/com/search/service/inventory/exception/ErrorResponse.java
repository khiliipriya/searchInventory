package com.search.service.inventory.exception;

public class ErrorResponse {

    private String error;
    private String message;

    // Default constructor
    public ErrorResponse() {
    }

    // Parameterized constructor
    public ErrorResponse(String error, String message) {
        this.error = error;
        this.message = message;
    }

    // Getter & Setter for error
    public String getError() {
        return error;
    }

    public void setError(String error) {
        this.error = error;
    }

    // Getter & Setter for message
    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}