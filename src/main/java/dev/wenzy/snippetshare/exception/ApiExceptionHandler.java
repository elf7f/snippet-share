package dev.wenzy.snippetshare.exception;

import dev.wenzy.snippetshare.controller.SnippetApiController;
import dev.wenzy.snippetshare.dto.ErrorResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice(assignableTypes = SnippetApiController.class)
public class ApiExceptionHandler {

    @ExceptionHandler(SnippetNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleNotFound(SnippetNotFoundException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(new ErrorResponse("SNIPPET_NOT_FOUND", "Snippet does not exist."));
    }

    @ExceptionHandler(SnippetExpiredException.class)
    public ResponseEntity<ErrorResponse> handleExpired(SnippetExpiredException ex) {
        return ResponseEntity.status(HttpStatus.GONE)
                .body(new ErrorResponse("SNIPPET_EXPIRED", "Snippet has expired."));
    }

    @ExceptionHandler(InvalidExpireOptionException.class)
    public ResponseEntity<ErrorResponse> handleInvalidExpire(InvalidExpireOptionException ex) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(new ErrorResponse("INVALID_EXPIRE_OPTION", ex.getMessage()));
    }

    @ExceptionHandler(InvalidLanguageException.class)
    public ResponseEntity<ErrorResponse> handleInvalidLanguage(InvalidLanguageException ex) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(new ErrorResponse("INVALID_LANGUAGE", ex.getMessage()));
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidation(MethodArgumentNotValidException ex) {
        String message = ex.getBindingResult().getFieldErrors().stream()
                .findFirst()
                .map(error -> error.getField() + " " + error.getDefaultMessage())
                .orElse("Request validation failed");

        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(new ErrorResponse("VALIDATION_FAILED", message));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleFallback(Exception ex) {
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(new ErrorResponse("INTERNAL_ERROR", "Unexpected server error."));
    }
}
