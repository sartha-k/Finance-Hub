package com.examly.springapp.exceptions;

public class SavingsPlanNotFoundException extends RuntimeException {

    public SavingsPlanNotFoundException(String message) {
        super(message);
    }
    
}
