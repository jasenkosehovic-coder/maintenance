package com.itteam.camo.exception;

import java.util.ArrayList;
import java.util.List;

public class HttpErrorException extends RuntimeException {

    private List<String> errorMessages;
    private int statusCode;

    public HttpErrorException() {
        super();
    }

    public HttpErrorException(String message) {
        super(message);
        errorMessages = new ArrayList<>(List.of(message));
    }

    public HttpErrorException(String message, Throwable cause) {
        super(message, cause);
    }

    public HttpErrorException(Throwable cause) {
        super(cause);
    }

    public HttpErrorException(final String message, final List<String> errorMessages, final int statusCode) {
        super(message);
        this.errorMessages = errorMessages;
        this.statusCode = statusCode;
    }

    public List<String> getErrorMessages() {
        return errorMessages;
    }

    public void setErrorMessages(List<String> errorMessages) {
        this.errorMessages = errorMessages;
    }

    public int getStatusCode() {
        return statusCode;
    }
}