package com.db.data.exception;

import com.db.data.error.ErrorDetails;
import com.db.data.error.ErrorResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.UUID;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(JobApplicationException.class)
    public ResponseEntity<ErrorResponse> handleJobApplicationException(JobApplicationException ex) {
        ErrorDetails details = ErrorDetails.builder()
                .code(ex.getCode())
                .title(ex.getTitle())
                .httpCode(ex.getStatusCode())
                .message(ex.getMessage())
                .build();

        return new ResponseEntity<>(generateErrorResponse(details), ex.getStatusCode());
    }

    @ExceptionHandler(JobVacancyException.class)
    public ResponseEntity<ErrorResponse> handleJobVacancyException(JobVacancyException ex) {
        ErrorDetails details = ErrorDetails.builder()
                .code(ex.getCode())
                .title(ex.getTitle())
                .httpCode(ex.getStatusCode())
                .message(ex.getMessage())
                .build();

        return new ResponseEntity<>(generateErrorResponse(details), ex.getStatusCode());
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGenericException(Exception ex) {
        ErrorDetails details = ErrorDetails.builder()
                .code("400")
                .title("Failure")
                .httpCode(HttpStatus.BAD_REQUEST)
                .message(ex.getMessage())
                .build();

        return new ResponseEntity<>(generateErrorResponse(details), HttpStatus.BAD_REQUEST);
    }


    private ErrorResponse generateErrorResponse(ErrorDetails errorDetails){
        UUID uuid  = UUID.randomUUID();
        return ErrorResponse.builder()
                .errorAt(LocalDateTime.now())
                .errorId(uuid.toString())
                .errorLocation("my-db-service")
                .error(errorDetails)
                .build();
    }
}

