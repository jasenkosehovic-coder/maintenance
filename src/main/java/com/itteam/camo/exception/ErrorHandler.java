package com.itteam.camo.exception;

import com.itteam.camo.dto.ResponseFactory;
import com.itteam.camo.dto.UnifiedResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.time.LocalDateTime;
import java.util.Collections;

@ControllerAdvice
public class ErrorHandler {

    private static final Logger log = LoggerFactory.getLogger(ErrorHandler.class);

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<UnifiedResponse<ErrorResponse>> resourceNotFoundExceptionHandler(ResourceNotFoundException ex) {
        HttpStatus status = HttpStatus.NOT_FOUND;
        log.error("ResourceNotFoundException: {}", ex.getMessage(), ex);
        return ResponseFactory.getResponse(ErrorResponse.builder()
                .timeStamp(LocalDateTime.now())
                .status(status.value())
                .error(status.getReasonPhrase())
                .trace(ex.getClass().getTypeName())
                .messages(Collections.singletonList(ex.getLocalizedMessage()))
                .exception(ex.getMessage()).build(), status);
    }

    @ExceptionHandler(ResourceExistsException.class)
    public ResponseEntity<UnifiedResponse<ErrorResponse>> resourceExistsExceptionHandler(ResourceExistsException ex) {
        HttpStatus status = HttpStatus.CONFLICT;
        log.error("ResourceExistsException: {}", ex.getMessage(), ex);
        return ResponseFactory.getResponse(ErrorResponse.builder()
                .timeStamp(LocalDateTime.now())
                .status(status.value())
                .error(status.getReasonPhrase())
                .trace(ex.getClass().getTypeName())
                .messages(Collections.singletonList(ex.getLocalizedMessage()))
                .exception(ex.getMessage()).build(), status);
    }

    @ExceptionHandler(UnauthorizedException.class)
    public ResponseEntity<UnifiedResponse<ErrorResponse>> unauthorizedExceptionHandler(UnauthorizedException ex) {
        HttpStatus status = HttpStatus.UNAUTHORIZED;
        log.warn("UnauthorizedException: {}", ex.getMessage());
        return ResponseFactory.getResponse(ErrorResponse.builder()
                .timeStamp(LocalDateTime.now())
                .status(status.value())
                .error(status.getReasonPhrase())
                .trace(ex.getClass().getTypeName())
                .messages(Collections.singletonList(ex.getLocalizedMessage()))
                .exception(ex.getMessage()).build(), status);
    }

    @ExceptionHandler(BadCredentialsException.class)
    public ResponseEntity<UnifiedResponse<ErrorResponse>> badCredentialsExceptionHandler(BadCredentialsException ex) {
        HttpStatus status = HttpStatus.NOT_FOUND;
        log.warn("BadCredentialsException: {}", ex.getMessage());
        return ResponseFactory.getResponse(ErrorResponse.builder()
            .timeStamp(LocalDateTime.now())
            .status(status.value())
            .error(status.getReasonPhrase())
            .trace(ex.getClass().getTypeName())
            .messages(Collections.singletonList(ex.getLocalizedMessage()))
            .exception(ex.getMessage()).build(), status);
    }

    @ExceptionHandler(AuthorizationFailedException.class)
    public ResponseEntity<UnifiedResponse<ErrorResponse>> authorizationExceptionHandler(AuthorizationFailedException ex) {
        HttpStatus status = HttpStatus.UNAUTHORIZED;
        log.warn("AuthorizationFailedException: {}", ex.getMessage());
        return ResponseFactory.getResponse(ErrorResponse.builder()
            .timeStamp(LocalDateTime.now())
            .status(status.value())
            .error(status.getReasonPhrase())
            .trace(ex.getClass().getTypeName())
            .messages(Collections.singletonList(ex.getLocalizedMessage()))
            .exception(ex.getMessage()).build(), status);
    }

    @ExceptionHandler(AuthenticationFailedException.class)
    public ResponseEntity<UnifiedResponse<ErrorResponse>> authenticationExceptionHandler(AuthenticationFailedException ex) {
        HttpStatus status = HttpStatus.NOT_FOUND;
        log.warn("AuthenticationFailedException: {}", ex.getMessage());
        return ResponseFactory.getResponse(ErrorResponse.builder()
            .timeStamp(LocalDateTime.now())
            .status(status.value())
            .error(status.getReasonPhrase())
            .trace(ex.getClass().getTypeName())
            .messages(Collections.singletonList(ex.getLocalizedMessage()))
            .exception(ex.getMessage()).build(), status);
    }

    @ExceptionHandler(ReportExportException.class)
    public ResponseEntity<UnifiedResponse<ErrorResponse>> resourceReportExceptionHandler(ReportExportException ex) {
        HttpStatus status = HttpStatus.EXPECTATION_FAILED;
        log.error("ReportExportException: {}", ex.getMessage(), ex);
        return ResponseFactory.getResponse(ErrorResponse.builder()
                .timeStamp(LocalDateTime.now())
                .status(status.value())
                .error(status.getReasonPhrase())
                .trace(ex.getClass().getTypeName())
                .messages(Collections.singletonList(ex.getLocalizedMessage()))
                .exception(ex.getMessage()).build(), status);
    }

    @ExceptionHandler(BusinessRuleException.class)
    public ResponseEntity<UnifiedResponse<ErrorResponse>> resourceBusinessRoleExceptionHandler(BusinessRuleException ex) {
        HttpStatus status = HttpStatus.NOT_ACCEPTABLE;
        log.error("BusinessRuleException: {}", ex.getErrorMessages());
        return ResponseFactory.getResponse(ErrorResponse.builder()
                .timeStamp(LocalDateTime.now())
                .status(status.value())
                .error(status.getReasonPhrase())
                .trace(ex.getClass().getTypeName())
                .messages(ex.getErrorMessages())
                .exception(ex.getMessage()).build(), status);
    }

    @ExceptionHandler(BadRequestException.class)
    public ResponseEntity<UnifiedResponse<ErrorResponse>> resourceBadRequestExceptionHandler(BadRequestException ex) {
        HttpStatus status = HttpStatus.BAD_REQUEST;
        log.error("BadRequestException: {}", ex.getMessage(), ex);
        return ResponseFactory.getResponse(ErrorResponse.builder()
                .timeStamp(LocalDateTime.now())
                .status(status.value())
                .error(status.getReasonPhrase())
                .trace(ex.getClass().getTypeName())
                .messages(Collections.singletonList(ex.getLocalizedMessage()))
                .exception(ex.getMessage()).build(), status);
    }

    @ExceptionHandler(NoContentFoundException.class)
    public ResponseEntity<UnifiedResponse<ErrorResponse>> noContentFoundExceptionHandler(NoContentFoundException ex) {
        HttpStatus status = HttpStatus.NOT_FOUND;
        log.error("NoContentFoundException: {}", ex.getErrorMessages());
        return ResponseFactory.getResponse(ErrorResponse.builder()
                .timeStamp(LocalDateTime.now())
                .status(status.value())
                .error(status.getReasonPhrase())
                .trace(ex.getClass().getTypeName())
                .messages(ex.getErrorMessages())
                .exception(ex.getMessage()).build(), status);
    }

    @ExceptionHandler(ParseException.class)
    public ResponseEntity<UnifiedResponse<ErrorResponse>> resourceParamExceptionHandler(ParseException ex) {
        HttpStatus status = HttpStatus.NOT_ACCEPTABLE;
        log.error("ParseException: {}", ex.getMessage(), ex);
        return ResponseFactory.getResponse(ErrorResponse.builder()
                .timeStamp(LocalDateTime.now())
                .status(status.value())
                .error(status.getReasonPhrase())
                .trace(ex.getClass().getTypeName())
                .messages(Collections.singletonList(ex.getLocalizedMessage()))
                .exception(ex.getMessage()).build(), status);
    }

    @ExceptionHandler(FileUploadException.class)
    public ResponseEntity<UnifiedResponse<ErrorResponse>> resourceParamExceptionHandler(FileUploadException ex) {
        HttpStatus status = HttpStatus.NOT_ACCEPTABLE;
        log.error("FileUploadException: {}", ex.getMessage(), ex);
        return ResponseFactory.getResponse(ErrorResponse.builder()
                .timeStamp(LocalDateTime.now())
                .status(status.value())
                .error(status.getReasonPhrase())
                .trace(ex.getClass().getTypeName())
                .messages(ex.getErrorMessages())
                .exception(ex.getLocalizedMessage()).build(), status);
    }


    @ExceptionHandler(FileDeletionException.class)
    public ResponseEntity<UnifiedResponse<ErrorResponse>> resourceParamExceptionHandler(FileDeletionException ex) {
        HttpStatus status = HttpStatus.NOT_ACCEPTABLE;
        log.error("FileDeletionException: {}", ex.getMessage(), ex);
        return ResponseFactory.getResponse(ErrorResponse.builder()
                .timeStamp(LocalDateTime.now())
                .status(status.value())
                .error(status.getReasonPhrase())
                .trace(ex.getClass().getTypeName())
                .messages(Collections.singletonList(ex.getLocalizedMessage()))
                .exception(ex.getMessage()).build(), status);
    }

    @ExceptionHandler(InvalidDataException.class)
    public ResponseEntity<UnifiedResponse<ErrorResponse>> invalidDataExceptionHandler(InvalidDataException ex) {
        HttpStatus status = HttpStatus.NOT_ACCEPTABLE;
        log.error("InvalidDataException: {}", ex.getMessage(), ex);
        return ResponseFactory.getResponse(ErrorResponse.builder()
                .timeStamp(LocalDateTime.now())
                .status(status.value())
                .error(status.getReasonPhrase())
                .trace(ex.getClass().getTypeName())
                .messages(ex.getErrorMessages())
                .exception(ex.getLocalizedMessage()).build(), status);
    }

    @ExceptionHandler(HashMissmatchException.class)
    public ResponseEntity<UnifiedResponse<ErrorResponse>> resourceHashMissmatchExceptionHandler(HashMissmatchException ex) {
        HttpStatus status = HttpStatus.NOT_ACCEPTABLE;
        log.error("HashMissmatchException: {}", ex.getMessage(), ex);
        return ResponseFactory.getResponse(ErrorResponse.builder()
                .timeStamp(LocalDateTime.now())
                .status(status.value())
                .error(status.getReasonPhrase())
                .trace(ex.getClass().getTypeName())
                .messages(Collections.singletonList(ex.getLocalizedMessage()))
                .exception(ex.getMessage()).build(), status);
    }

    @ExceptionHandler(ConversionException.class)
    public ResponseEntity<UnifiedResponse<ErrorResponse>> resourceConversionExceptionHandler(ConversionException ex) {
        HttpStatus status = HttpStatus.NOT_ACCEPTABLE;
        log.error("ConversionException: {}", ex.getMessage(), ex);
        return ResponseFactory.getResponse(ErrorResponse.builder()
                .timeStamp(LocalDateTime.now())
                .status(status.value())
                .error(status.getReasonPhrase())
                .trace(ex.getClass().getTypeName())
                .messages(Collections.singletonList(ex.getLocalizedMessage()))
                .exception(ex.getMessage()).build(), status);
    }

    @ExceptionHandler(HttpErrorException.class)
    public ResponseEntity<UnifiedResponse<ErrorResponse>> resourceHttpErrorExceptionHandler(HttpErrorException ex) {
        HttpStatus status = HttpStatus.valueOf(ex.getStatusCode());
        log.error("HttpErrorException: {}", ex.getMessage(), ex);
        return ResponseFactory.getResponse(ErrorResponse.builder()
                .timeStamp(LocalDateTime.now())
                .status(status.value())
                .error(status.getReasonPhrase())
                .trace(ex.getClass().getTypeName())
                .messages(ex.getErrorMessages())
                .exception(ex.getLocalizedMessage()).build(), status);
    }

    @ExceptionHandler(ForbiddenException.class)
    public ResponseEntity<UnifiedResponse<ErrorResponse>> resourceForbiddenExceptionHandler(ForbiddenException ex) {
        HttpStatus status = HttpStatus.FORBIDDEN;
        log.error("ForbiddenException: {}", ex.getMessage(), ex);
        return ResponseFactory.getResponse(ErrorResponse.builder()
                .timeStamp(LocalDateTime.now())
                .status(status.value())
                .error(status.getReasonPhrase())
                .trace(ex.getClass().getTypeName())
                .messages(Collections.singletonList(ex.getLocalizedMessage()))
                .exception(ex.getMessage()).build(), status);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<UnifiedResponse<ErrorResponse>> generalExceptionHandler(Exception ex) {
        log.error("Exception:: greška: {}", ex.getMessage(), ex);
        HttpStatus status = HttpStatus.INTERNAL_SERVER_ERROR;
        return ResponseFactory.getResponse(ErrorResponse.builder()
                .timeStamp(LocalDateTime.now())
                .status(status.value())
                .error(status.getReasonPhrase())
                .trace(ex.getClass().getTypeName())
                .messages(Collections.singletonList(ex.getLocalizedMessage()))
                .exception(ex.getMessage()).build(), status);
    }
}