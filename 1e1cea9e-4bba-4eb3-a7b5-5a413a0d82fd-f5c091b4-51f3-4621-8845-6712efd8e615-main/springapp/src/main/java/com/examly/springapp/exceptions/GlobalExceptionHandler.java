package com.examly.springapp.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<String> handleUserNotFound(UserNotFoundException userNotFoundException) {
        return new ResponseEntity<>(userNotFoundException.getMessage(),HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(UserAlreadyExistsException.class)
    public ResponseEntity<String> handleUserAlreadyExists(UserAlreadyExistsException userAlreadyExistsException) {
        return new ResponseEntity<>(userAlreadyExistsException.getMessage(),HttpStatus.CONFLICT);
    }

    @ExceptionHandler(InvalidCredentialsException.class)
    public ResponseEntity<String> handleInvalidCredentials(InvalidCredentialsException invalidCredentialsException) {
        return new ResponseEntity<>(invalidCredentialsException.getMessage(),HttpStatus.UNAUTHORIZED);
    }

    @ExceptionHandler(SavingsPlanNotFoundException.class)
    public ResponseEntity<String> handleSavingsPlanNotFound(SavingsPlanNotFoundException savingsPlanNotFoundException) {
        return new ResponseEntity<>(savingsPlanNotFoundException.getMessage(),HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(PlanApplicationNotFoundException.class)
    public ResponseEntity<String> handlePlanApplicationNotFound(PlanApplicationNotFoundException exception) {
        return new ResponseEntity<>(exception.getMessage(),HttpStatus.NOT_FOUND);
    }
    

    @ExceptionHandler(FeedbackNotFoundException.class)
    public ResponseEntity<String> handleFeedbackNotFound(FeedbackNotFoundException feeedbackNotFoundException) {
        return new ResponseEntity<>(feeedbackNotFoundException.getMessage(),HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<String> handleGeneralException(Exception exception) {

    exception.printStackTrace();

    return new ResponseEntity<>(
            exception.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR
    );
}
}