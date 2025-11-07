package com.itteam.camo.exception;

public class HashMissmatchException extends RuntimeException {

    public HashMissmatchException() {
        super();
    }

    public HashMissmatchException(String message) {
        super(message);
    }

    public HashMissmatchException(String message, Throwable cause) {
        super(message, cause);
    }

    public HashMissmatchException(Throwable cause) {
        super(cause);
    }
}