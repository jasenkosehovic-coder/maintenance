package com.itteam.camo.exception;

import java.util.ArrayList;
import java.util.List;

public class InvalidDataException extends RuntimeException {
    private List<String> errorMessages;

    public InvalidDataException(final String message) {
        super(message);
        errorMessages = new ArrayList<>(List.of(message));
    }

    public InvalidDataException(final String message, final List<String> errorMessages) {
        super(message);
        this.errorMessages = errorMessages;
    }

    public List<String> getErrorMessages() {
        return errorMessages;
    }

    public void setErrorMessages(List<String> errorMessages) {
        this.errorMessages = errorMessages;
    }

}
