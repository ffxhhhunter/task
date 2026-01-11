package app.exception.handler;

import app.exception.WrongInternalTokenException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(WrongInternalTokenException.class)
    public ResponseEntity<Void> handleWrongInternalToken() {
        return ResponseEntity
                .status(HttpStatus.FORBIDDEN)
                .build();
    }
}
