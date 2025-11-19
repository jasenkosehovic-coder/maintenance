package com.itteam.camo.exception;

import java.util.List;

public class FileUploadException extends RuntimeException {

    private List<String> errorMessages;

    public FileUploadException() {
        super();
    }

    public FileUploadException(String message) {
        super(message);
    }

    public FileUploadException(String message, Throwable cause) {
        super(message, cause);
    }

    public FileUploadException(String message, List<String> errorMessages) {
        super(message);
        this.errorMessages = errorMessages;
    }

    public FileUploadException(Throwable cause) {
        super(cause);
    }

    public List<String> getErrorMessages() {
        return errorMessages;
    }
}
