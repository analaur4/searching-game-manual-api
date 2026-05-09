package org.com.searching.game.manual.api.exception.handler;

import org.com.searching.game.manual.api.exception.NotFoundModelException;
import org.com.searching.game.manual.api.exception.OllamaBadRequestException;
import org.com.searching.game.manual.api.exception.OllamaUnavailableException;
import org.com.searching.game.manual.api.exception.TimeoutException;
import org.com.searching.game.manual.api.exception.UnexpectErrorException;
import org.com.searching.game.manual.api.exception.model.ApiError;
import org.com.searching.game.manual.api.exception.model.ApiValidationErrorResponse;
import org.com.searching.game.manual.api.exception.model.FieldErrorResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.List;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(NotFoundModelException.class)
    public ResponseEntity<ApiError> notFoundException(RuntimeException runtimeException) {
        final ApiError apiError = ApiError.builder()
                .code(HttpStatus.NOT_FOUND.value())
                .status(HttpStatus.NOT_FOUND.name())
                .errors(List.of(runtimeException.getMessage()))
                .build();

        return new ResponseEntity<>(apiError, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler({UnexpectErrorException.class, OllamaUnavailableException.class})
    public ResponseEntity<ApiError> unexpectedErrorException(RuntimeException runtimeException) {
        final ApiError apiError = ApiError.builder()
                .code(HttpStatus.INTERNAL_SERVER_ERROR.value())
                .status(HttpStatus.INTERNAL_SERVER_ERROR.name())
                .errors(List.of(runtimeException.getMessage()))
                .build();

        return new ResponseEntity<>(apiError, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @ExceptionHandler(TimeoutException.class)
    public ResponseEntity<ApiError> timeoutException(RuntimeException runtimeException) {
        final ApiError apiError = ApiError.builder()
                .code(HttpStatus.REQUEST_TIMEOUT.value())
                .status(HttpStatus.REQUEST_TIMEOUT.name())
                .errors(List.of(runtimeException.getMessage()))
                .build();

        return new ResponseEntity<>(apiError, HttpStatus.REQUEST_TIMEOUT);
    }

    @ExceptionHandler(OllamaBadRequestException.class)
    public ResponseEntity<ApiError> badRequestException(RuntimeException runtimeException) {
        ApiError apiError = ApiError.builder()
                .code(HttpStatus.BAD_REQUEST.value())
                .status(HttpStatus.BAD_REQUEST.name())
                .errors(List.of(runtimeException.getMessage()))
                .build();

        return new ResponseEntity<>(apiError, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiValidationErrorResponse> handleValidation(
            MethodArgumentNotValidException exception
    ) {
        List<FieldErrorResponse> fields = exception.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(error -> new FieldErrorResponse(
                        error.getField(),
                        error.getRejectedValue(),
                        error.getDefaultMessage()
                ))
                .toList();

        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(new ApiValidationErrorResponse(
                        400,
                        "VALIDATION_ERROR",
                        "Validation failed for one or more fields",
                        fields
                ));
    }
}
