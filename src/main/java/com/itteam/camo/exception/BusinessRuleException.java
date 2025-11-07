package com.itteam.camo.exception;

import java.util.ArrayList;
import java.util.List;

public class BusinessRuleException extends RuntimeException {

    private List<String> errorMessages;

    public BusinessRuleException(final String message) {
        super(message);
        errorMessages = new ArrayList<>(List.of(message));
    }

    public BusinessRuleException(final String message, final Throwable ex) {
        super(message, ex);
        errorMessages = new ArrayList<>(List.of(message));
    }

    public BusinessRuleException(final List<String> errorMessages) {
        this.errorMessages = errorMessages;
    }

    public BusinessRuleException(final String message, final List<String> errorMessages) {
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
