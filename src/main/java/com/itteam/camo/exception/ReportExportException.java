package com.itteam.camo.exception;

public class ReportExportException extends RuntimeException {

    public ReportExportException() {
        super();
    }

    public ReportExportException(String message) {
        super(message);
    }

    public ReportExportException(String message, Throwable cause) {
        super(message, cause);
    }

    public ReportExportException(Throwable cause) {
        super(cause);
    }

}