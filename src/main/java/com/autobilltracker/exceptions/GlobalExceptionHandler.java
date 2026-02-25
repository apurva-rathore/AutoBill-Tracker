package com.autobilltracker.exceptions;

import com.autobilltracker.exceptions.custom.BadRequestException;
import com.autobilltracker.exceptions.custom.InvalidSubscriptionRequestException;
import com.autobilltracker.exceptions.custom.PasswordMismatchException;
import com.autobilltracker.exceptions.custom.ResouceNotFoundException;
import com.autobilltracker.records.ResponseRecord;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.time.LocalDateTime;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(value = IllegalArgumentException.class)
    public ResponseEntity<?> handleIllegalArgumentException(IllegalArgumentException exception, HttpServletRequest request){
        return buildError(HttpStatus.BAD_REQUEST,
                exception.getMessage());
    }

    @ExceptionHandler(BadRequestException.class)
    public ResponseEntity<?> handleBadRequestException(BadRequestException exception,HttpServletRequest request){
        return buildError(HttpStatus.BAD_REQUEST,
        exception.getMessage());
    }

    @ExceptionHandler(value = ResouceNotFoundException.class)
    public ResponseEntity<?> handleResouceNotFoundException (ResouceNotFoundException exception, HttpServletRequest request){
        return buildError(HttpStatus.NOT_FOUND,
                exception.getMessage()
                );
    }

    @ExceptionHandler(value = InvalidSubscriptionRequestException.class)
    public ResponseEntity<?> handleInvalidSubscriptionRequestException (InvalidSubscriptionRequestException exception, HttpServletRequest request){
        return buildError(HttpStatus.BAD_REQUEST,
                exception.getMessage());
    }

    @ExceptionHandler(value = PasswordMismatchException.class)
    public ResponseEntity<?> handlePasswordMismatchException (PasswordMismatchException exception){
        return buildError(HttpStatus.BAD_REQUEST,
                exception.getMessage());
    }

    private ResponseEntity<ResponseRecord> buildError(HttpStatus status, String message) {
        return new ResponseEntity<>(
                new ResponseRecord(
                status.value(),
                message,
                null,
                null,
                LocalDateTime.now())
                ,status);
    }
}
