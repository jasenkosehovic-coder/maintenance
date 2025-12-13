package com.itteam.camo.exception;

import java.io.Serial;

public class RegistrationFormException extends RuntimeException {

    @Serial
    private static final long serialVersionUID = -1L;

    public RegistrationFormException(String message) {
        super(message);
    }
}