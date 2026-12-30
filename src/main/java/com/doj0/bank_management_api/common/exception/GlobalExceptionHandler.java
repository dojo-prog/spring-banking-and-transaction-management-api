package com.doj0.bank_management_api.common.exception;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.FieldError;
import org.springframework.web.HttpMediaTypeNotSupportedException;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingRequestHeaderException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.servlet.resource.NoResourceFoundException;

import com.doj0.bank_management_api.common.dto.response.ErrorResponse;
import com.doj0.bank_management_api.common.exception.custom.BankManagementException;
import com.doj0.bank_management_api.common.exception.custom.BusinessRuleException;
import com.doj0.bank_management_api.common.exception.custom.ConflictException;
import com.doj0.bank_management_api.common.exception.custom.ForbiddenException;
import com.doj0.bank_management_api.common.exception.custom.InvalidRequestException;
import com.doj0.bank_management_api.common.exception.custom.OperationFailedException;
import com.doj0.bank_management_api.common.exception.custom.ResourceNotFoundException;
import com.doj0.bank_management_api.common.exception.custom.UnauthorizedException;
import com.doj0.bank_management_api.common.exception.db.DatabaseExceptionTranslator;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import lombok.RequiredArgsConstructor;

@RestControllerAdvice
@RequiredArgsConstructor
public class GlobalExceptionHandler {

    private final DatabaseExceptionTranslator dbExTranslator;

    
    // Database Exception Handler

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ErrorResponse> handleDatabaseExceptions(
        DataIntegrityViolationException ex,
        HttpServletRequest req
    ) {
        RuntimeException translated = dbExTranslator.translate(ex);

        return sendErrorRes(
            translated,
            resolveStatus(translated),
            req,
            null
        );
    }


    // Validation Exception Handlers

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidationException(
        MethodArgumentNotValidException ex,
        HttpServletRequest req
    ) {

        Map<String, String> fieldErrors = ex.getBindingResult()
            .getFieldErrors()
            .stream()
            .collect(Collectors.toMap(
                FieldError::getField,
                FieldError::getDefaultMessage,
                (existing, replacment) -> existing
            ));

        return sendErrorRes(
            ex,
            HttpStatus.BAD_REQUEST,
            req,
            fieldErrors
        );
    }

    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<ErrorResponse> handleConstraintViolation(
        ConstraintViolationException ex,
        HttpServletRequest req
    ) {

        Map<String, String> fieldErrors = ex.getConstraintViolations()
            .stream()
            .collect(Collectors.toMap(
                violation -> violation.getPropertyPath().toString(),
                ConstraintViolation::getMessage,
                (existing, replacment) -> existing
            ));

        return sendErrorRes(
            ex,
            HttpStatus.BAD_REQUEST,
            req,
            fieldErrors
        );
    }


    // Request Exception Handlers

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ErrorResponse> handleUnreadableMessage(
        HttpMessageNotReadableException ex,
        HttpServletRequest req
    ) {
        return sendErrorRes(
            ex,
            HttpStatus.BAD_REQUEST,
            req,
            null
        );
    }

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<ErrorResponse> handleTypeMismatch(
        MethodArgumentTypeMismatchException ex,
        HttpServletRequest req
    ) {
        return sendErrorRes(
            ex,
            HttpStatus.BAD_REQUEST,
            req,
            null
        );
    }

    @ExceptionHandler(MissingServletRequestParameterException.class)
    public ResponseEntity<ErrorResponse> handleMissingParameter(
        MissingServletRequestParameterException ex,
        HttpServletRequest req
    ) {
        return sendErrorRes(
            ex,
            HttpStatus.BAD_REQUEST,
            req,
            null
        );
    }

    @ExceptionHandler(MissingRequestHeaderException.class)
    public ResponseEntity<ErrorResponse> handleMissingHeader(
        MissingRequestHeaderException ex,
        HttpServletRequest req
    ) {
        return sendErrorRes(
            ex,
            HttpStatus.BAD_REQUEST,
            req,
            null
        );
    }

    @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
    public ResponseEntity<ErrorResponse> handleMethodNotSupported(
        HttpRequestMethodNotSupportedException ex,
        HttpServletRequest req
    ) {
        return sendErrorRes(
            ex,
            HttpStatus.METHOD_NOT_ALLOWED,
            req,
            null
        );
    }

    @ExceptionHandler(HttpMediaTypeNotSupportedException.class)
    public ResponseEntity<ErrorResponse> handleMediaTypeNotSupported(
        HttpMediaTypeNotSupportedException ex,
        HttpServletRequest req
    ) {
        return sendErrorRes(
            ex,
            HttpStatus.UNSUPPORTED_MEDIA_TYPE,
            req,
            null
        );
    }

    @ExceptionHandler(NoResourceFoundException.class)
    public ResponseEntity<ErrorResponse> handleNoResourceFound(
        NoResourceFoundException ex,
        HttpServletRequest req
    ) {
        return sendErrorRes(
            ex,
            HttpStatus.NOT_FOUND,
            req,
            null
        );
    }


    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleResourceNotFound(
        ResourceNotFoundException ex,
        HttpServletRequest req
    ) {
        return sendErrorRes(
            ex,
            HttpStatus.NOT_FOUND,
            req,
            null
        );
    }

    @ExceptionHandler(InvalidRequestException.class)
    public ResponseEntity<ErrorResponse> handleInvalidRequest(
        InvalidRequestException ex,
        HttpServletRequest req
    ) {
        return sendErrorRes(
            ex,
            HttpStatus.BAD_REQUEST,
            req,
            null
        );
    }

    @ExceptionHandler(UnauthorizedException.class)
    public ResponseEntity<ErrorResponse> handleUnauthorized(
        UnauthorizedException ex,
        HttpServletRequest req
    ) {
        return sendErrorRes(
            ex,
            HttpStatus.UNAUTHORIZED,
            req,
            null
        );
    }

    @ExceptionHandler(ForbiddenException.class)
    public ResponseEntity<ErrorResponse> handleForbidden(
        ForbiddenException ex,
        HttpServletRequest req
    ) {
        return sendErrorRes(
            ex,
            HttpStatus.FORBIDDEN,
            req,
            null
        );
    }

    @ExceptionHandler(ConflictException.class)
    public ResponseEntity<ErrorResponse> handleConflict(
        ConflictException ex,
        HttpServletRequest req
    ) {
        return sendErrorRes(
            ex,
            HttpStatus.CONFLICT,
            req,
            null
        );
    }

    @ExceptionHandler(BusinessRuleException.class)
    public ResponseEntity<ErrorResponse> handleBusinessRule(
        BusinessRuleException ex,
        HttpServletRequest req
    ) {
        return sendErrorRes(
            ex,
            HttpStatus.UNPROCESSABLE_CONTENT,
            req,
            null
        );
    }

    @ExceptionHandler(OperationFailedException.class)
    public ResponseEntity<ErrorResponse> handleOperationFailed(
        OperationFailedException ex,
        HttpServletRequest req
    ) {
        return sendErrorRes(
            ex,
            HttpStatus.INTERNAL_SERVER_ERROR,
            req,
            null
        );
    }

    @ExceptionHandler(BankManagementException.class)
    public ResponseEntity<ErrorResponse> handleBankManagementException(
        BankManagementException ex,
        HttpServletRequest req
    ) {
        return sendErrorRes(
            ex,
            resolveStatus(ex),
            req,
            null
        );
    }

    // Helper

    private ResponseEntity<ErrorResponse> sendErrorRes(
        Exception ex,
        HttpStatus status,
        HttpServletRequest req,
        Map<String, String> fieldErrors
    ) {

        return ResponseEntity.status(status).body(
            new com.doj0.bank_management_api.common.dto.response.ErrorResponse(
                LocalDateTime.now(),
                status.value(),
                status.getReasonPhrase(),
                ex.getMessage(),
                fieldErrors
            )
        );
    }

    private HttpStatus resolveStatus(Throwable ex) {
        if (ex instanceof ResourceNotFoundException) {
            return HttpStatus.NOT_FOUND;
        }
        if (ex instanceof InvalidRequestException) {
            return HttpStatus.BAD_REQUEST;
        }
        if (ex instanceof UnauthorizedException) {
            return HttpStatus.UNAUTHORIZED;
        }
        if (ex instanceof ForbiddenException) {
            return HttpStatus.FORBIDDEN;
        }
        if (ex instanceof ConflictException) {
            return HttpStatus.CONFLICT;
        }
        if (ex instanceof BusinessRuleException) {
            return HttpStatus.UNPROCESSABLE_CONTENT;
        }
        if (ex instanceof OperationFailedException) {
            return HttpStatus.INTERNAL_SERVER_ERROR;
        }
        if (ex instanceof BankManagementException) {
            return HttpStatus.INTERNAL_SERVER_ERROR;
        }
        return HttpStatus.BAD_REQUEST;
    }
}

